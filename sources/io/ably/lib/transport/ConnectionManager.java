package io.ably.lib.transport;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import io.ably.lib.debug.DebugOptions;
import io.ably.lib.http.HttpHelpers;
import io.ably.lib.realtime.AblyRealtime;
import io.ably.lib.realtime.Channel;
import io.ably.lib.realtime.CompletionListener;
import io.ably.lib.realtime.Connection;
import io.ably.lib.realtime.ConnectionState;
import io.ably.lib.realtime.ConnectionStateListener;
import io.ably.lib.rest.Auth;
import io.ably.lib.transport.ITransport;
import io.ably.lib.transport.NetworkConnectivity;
import io.ably.lib.types.AblyException;
import io.ably.lib.types.ClientOptions;
import io.ably.lib.types.ConnectionDetails;
import io.ably.lib.types.ErrorInfo;
import io.ably.lib.types.ProtocolMessage;
import io.ably.lib.types.ProtocolSerializer;
import io.ably.lib.util.Log;
import io.ably.lib.util.PlatformAgentProvider;
import io.ably.lib.util.ReconnectionStrategy;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes11.dex */
public class ConnectionManager implements ITransport.ConnectListener {
    private static final long HEARTBEAT_TIMEOUT = 5000;
    private static final String INTERNET_CHECK_OK = "yes";
    private static final String INTERNET_CHECK_URL = "https://internet-up.ably-realtime.com/is-the-internet-up.txt";
    private static final String TAG = "io.ably.lib.transport.ConnectionManager";
    final AblyRealtime ably;
    private final Channels channels;
    private final Connection connection;
    private long connectionStateTtl;
    private CMConnectivityListener connectivityListener;
    private State currentState;
    private int disconnectedRetryAttempt;
    private Thread handlerThread;
    private final Hosts hosts;
    private long lastActivity;
    private String lastUsedHost;
    long maxIdleInterval;
    private long msgSerial;
    private ConnectParams pendingConnect;
    private final PlatformAgentProvider platformAgentProvider;
    private final DebugOptions.RawProtocolListener protocolListener;
    private ErrorInfo stateError;
    private final Map<ConnectionState, State> states;
    private boolean suppressRetry;
    private long suspendTime;
    private ITransport transport;
    private final ITransport.Factory transportFactory;
    static ErrorInfo REASON_CLOSED = new ErrorInfo("Can't attach when not in an active state", 200, Constants.LX_LAST_PAGE_INDEX);
    static ErrorInfo REASON_DISCONNECTED = new ErrorInfo("Connection temporarily unavailable", 503, 80003);
    static ErrorInfo REASON_SUSPENDED = new ErrorInfo("Connection unavailable", 503, 80002);
    static ErrorInfo REASON_FAILED = new ErrorInfo("Connection failed", 400, 80000);
    static ErrorInfo REASON_REFUSED = new ErrorInfo("Access refused", Constants.LX_NEW_SEARCH_PARAMS_RESULT_CODE, 40100);
    static ErrorInfo REASON_TOO_BIG = new ErrorInfo("Connection closed; message too large", 400, 40000);
    final ExecutorService singleThreadExecutor = Executors.newSingleThreadExecutor();
    private final List<QueuedMessage> queuedMessages = new ArrayList();
    private final PendingMessageQueue pendingMessages = new PendingMessageQueue(this, 0 == true ? 1 : 0);
    private final HashSet<Object> heartbeatWaiters = new HashSet<>();
    private final ActionQueue actionQueue = new ActionQueue(0 == true ? 1 : 0);

    /* renamed from: io.ably.lib.transport.ConnectionManager$1 */
    public static /* synthetic */ class C351031 {
        static final /* synthetic */ int[] $SwitchMap$io$ably$lib$realtime$ConnectionState;
        static final /* synthetic */ int[] $SwitchMap$io$ably$lib$types$ProtocolMessage$Action;

        static {
            int[] iArr = new int[ProtocolMessage.Action.values().length];
            $SwitchMap$io$ably$lib$types$ProtocolMessage$Action = iArr;
            try {
                iArr[ProtocolMessage.Action.heartbeat.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$ably$lib$types$ProtocolMessage$Action[ProtocolMessage.Action.error.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$ably$lib$types$ProtocolMessage$Action[ProtocolMessage.Action.connected.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$ably$lib$types$ProtocolMessage$Action[ProtocolMessage.Action.disconnect.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$io$ably$lib$types$ProtocolMessage$Action[ProtocolMessage.Action.disconnected.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$io$ably$lib$types$ProtocolMessage$Action[ProtocolMessage.Action.closed.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$io$ably$lib$types$ProtocolMessage$Action[ProtocolMessage.Action.ack.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$io$ably$lib$types$ProtocolMessage$Action[ProtocolMessage.Action.nack.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$io$ably$lib$types$ProtocolMessage$Action[ProtocolMessage.Action.auth.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            int[] iArr2 = new int[ConnectionState.values().length];
            $SwitchMap$io$ably$lib$realtime$ConnectionState = iArr2;
            try {
                iArr2[ConnectionState.connected.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$io$ably$lib$realtime$ConnectionState[ConnectionState.connecting.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$io$ably$lib$realtime$ConnectionState[ConnectionState.disconnected.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public interface Action extends Runnable {
    }

    public class ActionHandler implements Runnable {
        public ActionHandler() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StateIndication stateIndicationOnTimeout;
            while (true) {
                synchronized (ConnectionManager.this) {
                    while (true) {
                        try {
                            if (ConnectionManager.this.actionQueue.size() != 0) {
                                break;
                            }
                            if (ConnectionManager.this.currentState.terminal) {
                                ConnectionManager.this.handlerThread = null;
                                ConnectionManager.this.stopConnectivityListener();
                                return;
                            }
                            ConnectionManager connectionManager = ConnectionManager.this;
                            connectionManager.tryWait(connectionManager.currentState.timeout);
                            Action actionPeek = ConnectionManager.this.actionQueue.peek();
                            if (actionPeek != null) {
                                Log.m104744d(ConnectionManager.TAG, "Wait ended by action: " + actionPeek.toString());
                                break;
                            }
                            if (!ConnectionManager.this.suppressRetry && (stateIndicationOnTimeout = ConnectionManager.this.currentState.onTimeout()) != null) {
                                ConnectionManager.this.requestState(stateIndicationOnTimeout);
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                }
                while (true) {
                    Action actionPoll = ConnectionManager.this.actionQueue.poll();
                    if (actionPoll != null) {
                        try {
                            actionPoll.run();
                        } catch (Exception e14) {
                            Log.m104747e(ConnectionManager.TAG, "Action invocation failed with exception: action = " + actionPoll.toString(), e14);
                        }
                    }
                }
            }
        }
    }

    public static class ActionQueue extends ArrayDeque<Action> {
        private ActionQueue() {
        }

        @Override // java.util.ArrayDeque, java.util.AbstractCollection, java.util.Collection, java.util.Deque
        public synchronized int size() {
            return super.size();
        }

        public /* synthetic */ ActionQueue(C351031 c351031) {
            this();
        }

        @Override // java.util.ArrayDeque, java.util.AbstractCollection, java.util.Collection, java.util.Deque, java.util.Queue
        public synchronized boolean add(Action action) {
            return super.add((ActionQueue) action);
        }

        @Override // java.util.ArrayDeque, java.util.Deque, java.util.Queue
        public synchronized Action peek() {
            return (Action) super.peek();
        }

        @Override // java.util.ArrayDeque, java.util.Deque, java.util.Queue
        public synchronized Action poll() {
            return (Action) super.poll();
        }
    }

    public class CMConnectivityListener implements NetworkConnectivity.NetworkConnectivityListener {
        private CMConnectivityListener() {
        }

        @Override // io.ably.lib.transport.NetworkConnectivity.NetworkConnectivityListener
        public void onNetworkAvailable() {
            ConnectionManager connectionManager = ConnectionManager.this;
            ConnectionState connectionState = connectionManager.getConnectionState().state;
            Log.m104748i(ConnectionManager.TAG, "onNetworkAvailable(): currentState = " + connectionState.name());
            if (connectionState == ConnectionState.disconnected || connectionState == ConnectionState.suspended) {
                Log.m104748i(ConnectionManager.TAG, "onNetworkAvailable(): initiating reconnect");
                connectionManager.connect();
            }
        }

        @Override // io.ably.lib.transport.NetworkConnectivity.NetworkConnectivityListener
        public void onNetworkUnavailable(ErrorInfo errorInfo) {
            ConnectionManager connectionManager = ConnectionManager.this;
            ConnectionState connectionState = connectionManager.getConnectionState().state;
            Log.m104748i(ConnectionManager.TAG, "onNetworkUnavailable(); currentState = " + connectionState.name() + "; reason = " + errorInfo.toString());
            if (connectionState == ConnectionState.connected || connectionState == ConnectionState.connecting) {
                Log.m104748i(ConnectionManager.TAG, "onNetworkUnavailable(): closing connected transport");
                connectionManager.requestState(new StateIndication(ConnectionState.disconnected, errorInfo));
            }
        }

        public /* synthetic */ CMConnectivityListener(ConnectionManager connectionManager, C351031 c351031) {
            this();
        }
    }

    public interface Channels {
        void onMessage(ProtocolMessage protocolMessage);

        void suspendAll(ErrorInfo errorInfo, boolean z14);

        void transferToChannels(List<QueuedMessage> list);

        Iterable<Channel> values();
    }

    public class Closed extends State {
        public Closed() {
            super(ConnectionState.closed, false, false, true, 0L, ConnectionManager.REASON_CLOSED);
        }

        @Override // io.ably.lib.transport.ConnectionManager.State
        public void enactForChannel(StateIndication stateIndication, ConnectionStateListener.ConnectionStateChange connectionStateChange, Channel channel) {
            channel.setConnectionClosed(ConnectionManager.REASON_CLOSED);
        }

        @Override // io.ably.lib.transport.ConnectionManager.State
        public StateIndication validateTransition(StateIndication stateIndication) {
            if (stateIndication.state == ConnectionState.connecting) {
                return stateIndication;
            }
            return null;
        }
    }

    public class Closing extends State {
        public Closing() {
            super(ConnectionState.closing, false, false, false, Defaults.TIMEOUT_CONNECT, ConnectionManager.REASON_CLOSED);
        }

        @Override // io.ably.lib.transport.ConnectionManager.State
        public void enact(StateIndication stateIndication, ConnectionStateListener.ConnectionStateChange connectionStateChange) {
            super.enact(stateIndication, connectionStateChange);
            if (ConnectionManager.this.closeImpl()) {
                ConnectionManager connectionManager = ConnectionManager.this;
                connectionManager.addAction(connectionManager.new AsynchronousStateChangeAction(ConnectionState.closed));
            }
        }

        @Override // io.ably.lib.transport.ConnectionManager.State
        public StateIndication onTimeout() {
            return new StateIndication(ConnectionState.closed);
        }

        @Override // io.ably.lib.transport.ConnectionManager.State
        public StateIndication validateTransition(StateIndication stateIndication) {
            ConnectionState connectionState = stateIndication.state;
            if (connectionState == this.state) {
                return null;
            }
            return (connectionState == ConnectionState.disconnected || connectionState == ConnectionState.suspended) ? new StateIndication(ConnectionState.closed) : stateIndication;
        }
    }

    public class ConnectParams extends ITransport.TransportParams {
        public ConnectParams(ClientOptions clientOptions, PlatformAgentProvider platformAgentProvider) {
            super(clientOptions, platformAgentProvider);
            this.connectionKey = ConnectionManager.this.connection.key;
            this.connectionSerial = String.valueOf(ConnectionManager.this.connection.serial);
            this.port = Defaults.getPort(clientOptions);
        }
    }

    public class Connected extends State {
        public Connected() {
            super(ConnectionState.connected, false, true, false, 0L, null);
        }

        @Override // io.ably.lib.transport.ConnectionManager.State
        public void enact(StateIndication stateIndication, ConnectionStateListener.ConnectionStateChange connectionStateChange) {
            super.enact(stateIndication, connectionStateChange);
            ConnectionManager.this.pendingConnect = null;
        }

        @Override // io.ably.lib.transport.ConnectionManager.State
        public void enactForChannel(StateIndication stateIndication, ConnectionStateListener.ConnectionStateChange connectionStateChange, Channel channel) {
            channel.setConnected(stateIndication.reattachOnResumeFailure);
        }

        @Override // io.ably.lib.transport.ConnectionManager.State
        public StateIndication validateTransition(StateIndication stateIndication) {
            if (stateIndication.state != this.state) {
                return stateIndication;
            }
            ConnectionManager connectionManager = ConnectionManager.this;
            connectionManager.addAction(connectionManager.new UpdateAction(null));
            return null;
        }
    }

    public class ConnectionWaiter implements ConnectionStateListener {
        private ConnectionStateListener.ConnectionStateChange change;
        private boolean closed;

        public /* synthetic */ ConnectionWaiter(ConnectionManager connectionManager, C351031 c351031) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void close() {
            if (this.closed) {
                return;
            }
            this.closed = true;
            ConnectionManager.this.connection.off(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized ErrorInfo waitForChange() {
            ErrorInfo errorInfo;
            if (this.closed) {
                throw new IllegalStateException("Already closed.");
            }
            Log.m104744d(ConnectionManager.TAG, "ConnectionWaiter.waitFor()");
            if (this.change == null) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                }
            }
            Log.m104744d(ConnectionManager.TAG, "ConnectionWaiter.waitFor done: currentState=" + ConnectionManager.this.currentState + ")");
            errorInfo = this.change.reason;
            this.change = null;
            return errorInfo;
        }

        @Override // io.ably.lib.realtime.ConnectionStateListener
        public synchronized void onConnectionStateChanged(ConnectionStateListener.ConnectionStateChange connectionStateChange) {
            this.change = connectionStateChange;
            notify();
        }

        private ConnectionWaiter() {
            this.closed = false;
            ConnectionManager.this.connection.m104742on(this);
        }
    }

    public class Failed extends State {
        public Failed() {
            super(ConnectionState.failed, false, false, true, 0L, ConnectionManager.REASON_FAILED);
        }

        @Override // io.ably.lib.transport.ConnectionManager.State
        public void enact(StateIndication stateIndication, ConnectionStateListener.ConnectionStateChange connectionStateChange) {
            super.enact(stateIndication, connectionStateChange);
            ConnectionManager.this.clearTransport();
        }

        @Override // io.ably.lib.transport.ConnectionManager.State
        public void enactForChannel(StateIndication stateIndication, ConnectionStateListener.ConnectionStateChange connectionStateChange, Channel channel) {
            channel.setConnectionFailed(stateIndication.reason);
        }

        @Override // io.ably.lib.transport.ConnectionManager.State
        public StateIndication validateTransition(StateIndication stateIndication) {
            if (stateIndication.state == ConnectionState.connecting) {
                return stateIndication;
            }
            return null;
        }
    }

    public class HeartbeatWaiter extends Thread {
        private final CompletionListener listener;

        public HeartbeatWaiter(CompletionListener completionListener) {
            this.listener = completionListener;
        }

        private boolean clear() {
            boolean zRemove = ConnectionManager.this.heartbeatWaiters.remove(this);
            if (zRemove) {
                interrupt();
            }
            return zRemove;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void onError(ErrorInfo errorInfo) {
            clear();
            CompletionListener completionListener = this.listener;
            if (completionListener != null) {
                completionListener.onError(errorInfo);
            }
        }

        private void onSuccess() {
            clear();
            CompletionListener completionListener = this.listener;
            if (completionListener != null) {
                completionListener.onSuccess();
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            boolean zClear;
            synchronized (ConnectionManager.this.heartbeatWaiters) {
                try {
                    ConnectionManager.this.heartbeatWaiters.wait(ConnectionManager.HEARTBEAT_TIMEOUT);
                } catch (InterruptedException unused) {
                }
                zClear = clear();
            }
            if (zClear) {
                onError(new ErrorInfo("Timed out waiting for heartbeat response", 50000, TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY));
            } else {
                onSuccess();
            }
        }
    }

    public class Initialized extends State {
        public Initialized() {
            super(ConnectionState.initialized, true, false, false, 0L, null);
        }

        @Override // io.ably.lib.transport.ConnectionManager.State
        public StateIndication validateTransition(StateIndication stateIndication) {
            if (stateIndication.state == this.state) {
                return null;
            }
            return stateIndication;
        }
    }

    public static class QueuedMessage {
        public final CompletionListener listener;
        public final ProtocolMessage msg;

        public QueuedMessage(ProtocolMessage protocolMessage, CompletionListener completionListener) {
            this.msg = protocolMessage;
            this.listener = completionListener;
        }
    }

    public class ReauthAction implements Action {
        private ReauthAction() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ConnectionManager.this.handleReauth();
        }

        public /* synthetic */ ReauthAction(ConnectionManager connectionManager, C351031 c351031) {
            this();
        }
    }

    public abstract class StateChangeAction {
        protected ConnectionStateListener.ConnectionStateChange change;
        protected final StateIndication stateIndication;
        protected final ITransport transport;

        public StateChangeAction(ITransport iTransport, StateIndication stateIndication) {
            this.transport = iTransport;
            this.stateIndication = stateIndication;
        }

        public void enactState() {
            ConnectionStateListener.ConnectionStateChange connectionStateChange = this.change;
            if (connectionStateChange != null) {
                if (connectionStateChange.current != connectionStateChange.previous) {
                    ConnectionManager.this.connection.onConnectionStateChange(this.change);
                }
                ((State) ConnectionManager.this.states.get(this.stateIndication.state)).enact(this.stateIndication, this.change);
                if (ConnectionManager.this.currentState.terminal) {
                    ConnectionManager.this.clearTransport();
                }
            }
        }

        public void setState() {
            this.change = ConnectionManager.this.setState(this.transport, this.stateIndication);
        }
    }

    public static class StateIndication {
        final String currentHost;
        final String fallback;
        final ErrorInfo reason;
        final boolean reattachOnResumeFailure;
        final ConnectionState state;

        public StateIndication(ConnectionState connectionState) {
            this(connectionState, null);
        }

        public StateIndication(ConnectionState connectionState, ErrorInfo errorInfo) {
            this(connectionState, errorInfo, null, null);
        }

        public StateIndication(ConnectionState connectionState, ErrorInfo errorInfo, String str, String str2) {
            this.state = connectionState;
            this.reason = errorInfo;
            this.fallback = str;
            this.currentHost = str2;
            this.reattachOnResumeFailure = false;
        }

        public StateIndication(ConnectionState connectionState, ErrorInfo errorInfo, String str, String str2, boolean z14) {
            this.state = connectionState;
            this.reason = errorInfo;
            this.fallback = str;
            this.currentHost = str2;
            this.reattachOnResumeFailure = z14;
        }
    }

    public class Suspended extends State {
        public Suspended() {
            super(ConnectionState.suspended, false, false, false, ConnectionManager.this.ably.options.suspendedRetryTimeout, ConnectionManager.REASON_SUSPENDED);
        }

        @Override // io.ably.lib.transport.ConnectionManager.State
        public void enactForChannel(StateIndication stateIndication, ConnectionStateListener.ConnectionStateChange connectionStateChange, Channel channel) {
            channel.setSuspended(this.defaultErrorInfo, true);
        }

        @Override // io.ably.lib.transport.ConnectionManager.State
        public StateIndication onTimeout() {
            return new StateIndication(ConnectionState.connecting);
        }

        @Override // io.ably.lib.transport.ConnectionManager.State
        public StateIndication validateTransition(StateIndication stateIndication) {
            ConnectionState connectionState = stateIndication.state;
            if (connectionState == this.state) {
                return null;
            }
            return connectionState == ConnectionState.closing ? new StateIndication(ConnectionState.closed) : stateIndication;
        }
    }

    public class SynchronousStateChangeAction extends StateChangeAction implements Action {
        public SynchronousStateChangeAction(ITransport iTransport, StateIndication stateIndication) {
            super(iTransport, stateIndication);
            setState();
        }

        @Override // java.lang.Runnable
        public void run() {
            enactState();
        }
    }

    public class UpdateAction implements Action {
        private final ErrorInfo reason;

        public UpdateAction(ErrorInfo errorInfo) {
            this.reason = errorInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            ConnectionManager.this.connection.emitUpdate(this.reason);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ConnectionManager(AblyRealtime ablyRealtime, Connection connection, Channels channels, PlatformAgentProvider platformAgentProvider) throws AblyException {
        ITransport.Factory factory;
        DebugOptions.RawProtocolListener rawProtocolListener = null;
        HashMap map = new HashMap();
        this.states = map;
        this.connectionStateTtl = Defaults.connectionStateTtl;
        this.maxIdleInterval = Defaults.maxIdleInterval;
        this.disconnectedRetryAttempt = 0;
        this.ably = ablyRealtime;
        this.connection = connection;
        this.channels = channels;
        this.platformAgentProvider = platformAgentProvider;
        ClientOptions clientOptions = ablyRealtime.options;
        this.hosts = new Hosts(clientOptions.realtimeHost, Defaults.HOST_REALTIME, clientOptions);
        if (clientOptions instanceof DebugOptions) {
            DebugOptions debugOptions = (DebugOptions) clientOptions;
            rawProtocolListener = debugOptions.protocolListener;
            factory = debugOptions.transportFactory;
        } else {
            factory = null;
        }
        this.protocolListener = rawProtocolListener;
        this.transportFactory = factory == null ? Defaults.TRANSPORT : factory;
        ConnectionState connectionState = ConnectionState.initialized;
        map.put(connectionState, new Initialized());
        map.put(ConnectionState.connecting, new Connecting());
        map.put(ConnectionState.connected, new Connected());
        map.put(ConnectionState.disconnected, new Disconnected());
        map.put(ConnectionState.suspended, new Suspended());
        map.put(ConnectionState.closing, new Closing());
        map.put(ConnectionState.closed, new Closed());
        map.put(ConnectionState.failed, new Failed());
        this.currentState = (State) map.get(connectionState);
        setSuspendTime();
    }

    /* renamed from: a */
    public static /* synthetic */ void m104741a(ConnectionManager connectionManager, ConnectionWaiter connectionWaiter, Auth.AuthUpdateResult authUpdateResult) {
        connectionManager.getClass();
        boolean z14 = true;
        while (z14) {
            ErrorInfo errorInfoWaitForChange = connectionWaiter.waitForChange();
            ConnectionState connectionState = connectionManager.currentState.state;
            int i14 = C351031.$SwitchMap$io$ably$lib$realtime$ConnectionState[connectionState.ordinal()];
            if (i14 == 1) {
                authUpdateResult.onUpdate(true, null);
                Log.m104750v(TAG, "onAuthUpdated: got connected");
            } else if (i14 == 2 || i14 == 3) {
                Log.m104750v(TAG, "onAuthUpdated: " + connectionState);
            } else {
                Log.m104750v(TAG, "onAuthUpdated: throwing exception");
                authUpdateResult.onUpdate(false, errorInfoWaitForChange);
            }
            z14 = false;
        }
        connectionWaiter.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void addAction(Action action) {
        this.actionQueue.add(action);
        notifyAll();
    }

    private void addPendingMessagesToQueuedMessages(boolean z14) {
        synchronized (this) {
            try {
                this.queuedMessages.addAll(0, this.pendingMessages.queue);
                if (z14) {
                    this.msgSerial = 0L;
                    this.pendingMessages.resetStartSerial(0);
                } else if (!this.pendingMessages.queue.isEmpty()) {
                    long jLongValue = ((QueuedMessage) this.pendingMessages.queue.get(0)).msg.msgSerial.longValue();
                    this.msgSerial = jLongValue;
                    this.pendingMessages.resetStartSerial((int) jLongValue);
                }
                this.pendingMessages.queue.clear();
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    private boolean checkConnectionStale() {
        if (this.lastActivity == 0 || System.currentTimeMillis() - this.lastActivity <= this.maxIdleInterval + this.connectionStateTtl) {
            return false;
        }
        if (this.connection.key == null) {
            return true;
        }
        Log.m104750v(TAG, "Clearing stale connection key to suppress resume");
        Connection connection = this.connection;
        connection.key = null;
        connection.recoveryKey = null;
        return true;
    }

    private StateIndication checkFallback(ErrorInfo errorInfo) {
        String fallback;
        if (this.pendingConnect == null || ((errorInfo != null && errorInfo.statusCode < 500) || !checkConnectivity() || (fallback = this.hosts.getFallback(this.pendingConnect.host)) == null)) {
            this.pendingConnect = null;
            return null;
        }
        Log.m104750v(TAG, "checkFallback: fallback to " + fallback);
        return new StateIndication(ConnectionState.connecting, null, fallback, this.pendingConnect.host);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized StateIndication checkSuspended(ErrorInfo errorInfo) {
        boolean z14;
        try {
            long jCurrentTimeMillis = this.suspendTime - System.currentTimeMillis();
            z14 = jCurrentTimeMillis <= 0;
            Log.m104750v(TAG, "checkSuspended: timeToSuspend = " + jCurrentTimeMillis + "ms; suspendMode = " + z14);
        } catch (Throwable th4) {
            throw th4;
        }
        return new StateIndication(z14 ? ConnectionState.suspended : ConnectionState.disconnected, errorInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTransport() {
        ITransport iTransport = this.transport;
        if (iTransport != null) {
            iTransport.close();
            this.transport = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean closeImpl() {
        if (this.transport == null) {
            return true;
        }
        try {
            Log.m104750v(TAG, "Requesting connection close");
            this.transport.send(new ProtocolMessage(ProtocolMessage.Action.close));
            return false;
        } catch (AblyException unused) {
            Log.m104750v(TAG, "Closing incomplete transport");
            clearTransport();
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void connectImpl(StateIndication stateIndication) {
        ITransport iTransport;
        String preferredHost = stateIndication.fallback;
        if (preferredHost == null) {
            preferredHost = this.hosts.getPreferredHost();
        }
        checkConnectionStale();
        ConnectParams connectParams = new ConnectParams(this.ably.options, this.platformAgentProvider);
        this.pendingConnect = connectParams;
        connectParams.host = preferredHost;
        this.lastUsedHost = preferredHost;
        try {
            ITransport transport = this.transportFactory.getTransport(connectParams, this);
            synchronized (this) {
                iTransport = this.transport;
                this.transport = transport;
            }
            if (iTransport != null) {
                iTransport.close();
            }
            transport.connect(this);
            DebugOptions.RawProtocolListener rawProtocolListener = this.protocolListener;
            if (rawProtocolListener != null) {
                rawProtocolListener.onRawConnectRequested(transport.getURL());
            }
        } catch (Exception e14) {
            Log.m104747e(getClass().getName(), "Unable to instance transport class", e14);
            throw new RuntimeException("Unable to instance transport class", e14);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void failQueuedMessages(ErrorInfo errorInfo) {
        synchronized (this) {
            try {
                Iterator<QueuedMessage> it = this.queuedMessages.iterator();
                while (it.hasNext()) {
                    CompletionListener completionListener = it.next().listener;
                    if (completionListener != null) {
                        try {
                            completionListener.onError(errorInfo);
                        } catch (Throwable th4) {
                            Log.m104747e(TAG, "failQueuedMessages(): Unexpected error calling listener", th4);
                        }
                    }
                }
                this.queuedMessages.clear();
                this.pendingMessages.fail(errorInfo);
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleReauth() {
        ErrorInfo errorInfo;
        if (this.currentState.state == ConnectionState.connected) {
            Log.m104750v(TAG, "Server initiated reauth");
            try {
                this.ably.auth.renew();
                errorInfo = null;
            } catch (AblyException e14) {
                errorInfo = e14.errorInfo;
            }
            if (this.currentState.state == ConnectionState.connected) {
                this.connection.emitUpdate(errorInfo);
            }
        }
    }

    private boolean isFatalError(ErrorInfo errorInfo) {
        if (errorInfo.code != 0) {
            if (isTokenError(errorInfo)) {
                return false;
            }
            int i14 = errorInfo.code;
            if (i14 >= 40000 && i14 < 50000) {
                return true;
            }
        }
        int i15 = errorInfo.statusCode;
        return i15 != 0 && i15 < 500;
    }

    private boolean isTokenError(ErrorInfo errorInfo) {
        int i14 = errorInfo.code;
        if (i14 < 40140 || i14 >= 40150) {
            return i14 == 80019 && errorInfo.statusCode == 401;
        }
        return true;
    }

    private void onAck(ProtocolMessage protocolMessage) {
        this.pendingMessages.ack(protocolMessage.msgSerial.longValue(), protocolMessage.count, protocolMessage.error);
    }

    private void onChannelMessage(ProtocolMessage protocolMessage) {
        Long l14 = protocolMessage.connectionSerial;
        if (l14 != null) {
            this.connection.serial = l14.longValue();
            Connection connection = this.connection;
            if (connection.key != null) {
                connection.recoveryKey = this.connection.key + ":" + protocolMessage.connectionSerial;
            }
        }
        this.channels.onMessage(protocolMessage);
    }

    private synchronized void onClosed(ProtocolMessage protocolMessage) {
        try {
            if (protocolMessage.error != null) {
                onError(protocolMessage);
            } else {
                this.connection.key = null;
                requestState(new StateIndication(ConnectionState.closed, null));
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    private synchronized void onConnected(ProtocolMessage protocolMessage) {
        try {
            ErrorInfo errorInfo = protocolMessage.error;
            Connection connection = this.connection;
            connection.reason = errorInfo;
            boolean z14 = false;
            if (connection.f133614id != null) {
                String str = TAG;
                Log.m104744d(str, "There was a connection resume");
                if (protocolMessage.connectionId.equals(this.connection.f133614id)) {
                    if (protocolMessage.error == null) {
                        Log.m104744d(str, "connection has reconnected and resumed successfully");
                    } else {
                        Log.m104744d(str, "connection resume success with non-fatal error: " + errorInfo.message);
                    }
                    addPendingMessagesToQueuedMessages(false);
                } else {
                    if (errorInfo != null) {
                        Log.m104744d(str, "connection resume failed with error: " + errorInfo.message);
                    } else {
                        Log.m104744d(str, "connection resume failed without error");
                    }
                    z14 = true;
                    addPendingMessagesToQueuedMessages(true);
                    this.channels.transferToChannels(removeAndGetQueuedPresenceMessages());
                }
            }
            boolean z15 = z14;
            Connection connection2 = this.connection;
            connection2.f133614id = protocolMessage.connectionId;
            Long l14 = protocolMessage.connectionSerial;
            if (l14 != null) {
                connection2.serial = l14.longValue();
                Connection connection3 = this.connection;
                if (connection3.key != null) {
                    connection3.recoveryKey = this.connection.key + ":" + protocolMessage.connectionSerial;
                }
            }
            ConnectionDetails connectionDetails = protocolMessage.connectionDetails;
            this.connection.key = connectionDetails.connectionKey;
            this.maxIdleInterval = connectionDetails.maxIdleInterval.longValue();
            this.connectionStateTtl = connectionDetails.connectionStateTtl.longValue();
            try {
                this.ably.auth.setClientId(connectionDetails.clientId);
                requestState(new StateIndication(ConnectionState.connected, errorInfo, null, null, z15));
            } catch (AblyException e14) {
                requestState(this.transport, new StateIndication(ConnectionState.failed, e14.errorInfo));
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    private synchronized void onDisconnected(ProtocolMessage protocolMessage) {
        try {
            ErrorInfo errorInfo = protocolMessage.error;
            if (errorInfo != null && isTokenError(errorInfo)) {
                this.ably.auth.onAuthError(errorInfo);
            }
            requestState(new StateIndication(ConnectionState.disconnected, errorInfo));
        } catch (Throwable th4) {
            throw th4;
        }
    }

    private synchronized void onError(ProtocolMessage protocolMessage) {
        try {
            this.connection.key = null;
            ErrorInfo errorInfo = protocolMessage.error;
            if (isTokenError(errorInfo)) {
                this.ably.auth.onAuthError(errorInfo);
            }
            requestState(this.transport, new StateIndication(isFatalError(errorInfo) ? ConnectionState.failed : ConnectionState.disconnected, errorInfo));
        } catch (Throwable th4) {
            throw th4;
        }
    }

    private void onHeartbeat(ProtocolMessage protocolMessage) {
        synchronized (this.heartbeatWaiters) {
            this.heartbeatWaiters.clear();
            this.heartbeatWaiters.notifyAll();
        }
    }

    private void onNack(ProtocolMessage protocolMessage) {
        this.pendingMessages.nack(protocolMessage.msgSerial.longValue(), protocolMessage.count, protocolMessage.error);
    }

    private synchronized List<QueuedMessage> removeAndGetQueuedPresenceMessages() {
        ArrayList arrayList;
        Iterator<QueuedMessage> it = this.queuedMessages.iterator();
        arrayList = new ArrayList();
        while (it.hasNext()) {
            QueuedMessage next = it.next();
            if (next.msg.presence != null) {
                arrayList.add(next);
                it.remove();
            }
        }
        return arrayList;
    }

    private void sendImpl(ProtocolMessage protocolMessage, CompletionListener completionListener) throws AblyException {
        if (this.transport == null) {
            Log.m104750v(TAG, "sendImpl(): Discarding message; transport unavailable");
            return;
        }
        if (ProtocolMessage.ackRequired(protocolMessage)) {
            long j14 = this.msgSerial;
            this.msgSerial = 1 + j14;
            protocolMessage.msgSerial = Long.valueOf(j14);
            this.pendingMessages.push(new QueuedMessage(protocolMessage, completionListener));
        }
        DebugOptions.RawProtocolListener rawProtocolListener = this.protocolListener;
        if (rawProtocolListener != null) {
            rawProtocolListener.onRawMessageSend(protocolMessage);
        }
        this.transport.send(protocolMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendQueuedMessages() {
        List<QueuedMessage> list;
        synchronized (this) {
            while (this.queuedMessages.size() > 0) {
                try {
                    try {
                        sendImpl(this.queuedMessages.get(0));
                        list = this.queuedMessages;
                    } catch (Throwable th4) {
                        this.queuedMessages.remove(0);
                        throw th4;
                    }
                } catch (AblyException e14) {
                    Log.m104747e(TAG, "sendQueuedMessages(): Unexpected error sending queued messages", e14);
                    list = this.queuedMessages;
                }
                list.remove(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized ConnectionStateListener.ConnectionStateChange setState(ITransport iTransport, StateIndication stateIndication) {
        if (iTransport != null) {
            if (iTransport != this.transport) {
                Log.m104750v(TAG, "setState: action received for superseded transport; discarding");
                return null;
            }
        }
        StateIndication stateIndicationValidateTransition = this.currentState.validateTransition(stateIndication);
        if (stateIndicationValidateTransition == null) {
            Log.m104750v(TAG, "setState(): not transitioning; not a valid transition " + stateIndication.state);
            return null;
        }
        ConnectionState connectionState = stateIndication.state;
        if (connectionState == ConnectionState.connected || connectionState == ConnectionState.suspended) {
            this.disconnectedRetryAttempt = 0;
        }
        ConnectionState connectionState2 = ConnectionState.disconnected;
        if (connectionState == connectionState2) {
            State state = this.states.get(connectionState2);
            long j14 = this.ably.options.disconnectedRetryTimeout;
            this.disconnectedRetryAttempt = this.disconnectedRetryAttempt + 1;
            state.timeout = ReconnectionStrategy.getRetryTime(j14, r2);
        }
        ConnectionState connectionState3 = stateIndicationValidateTransition.state;
        State state2 = this.states.get(connectionState3);
        ErrorInfo errorInfo = stateIndicationValidateTransition.reason;
        if (errorInfo == null) {
            errorInfo = state2.defaultErrorInfo;
        }
        ErrorInfo errorInfo2 = errorInfo;
        Log.m104750v(TAG, "setState(): setting " + state2.state + "; reason " + errorInfo2);
        ConnectionStateListener.ConnectionStateChange connectionStateChange = new ConnectionStateListener.ConnectionStateChange(this.currentState.state, connectionState3, state2.timeout, errorInfo2);
        this.currentState = state2;
        this.stateError = errorInfo2;
        return connectionStateChange;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void setSuspendTime() {
        this.suspendTime = System.currentTimeMillis() + this.connectionStateTtl;
    }

    private void startConnectivityListener() {
        this.connectivityListener = new CMConnectivityListener(this, null);
        this.ably.platform.getNetworkConnectivity().addListener(this.connectivityListener);
    }

    private synchronized void startup() {
        if (this.handlerThread == null) {
            Thread thread = new Thread(new ActionHandler());
            this.handlerThread = thread;
            thread.start();
            startConnectivityListener();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopConnectivityListener() {
        this.ably.platform.getNetworkConnectivity().removeListener(this.connectivityListener);
        this.connectivityListener = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tryWait(long j14) throws InterruptedException {
        try {
            if (j14 == 0) {
                wait();
            } else {
                wait(j14);
            }
        } catch (InterruptedException unused) {
        }
    }

    public boolean checkConnectivity() {
        try {
            return HttpHelpers.getUrlString(this.ably.httpCore, INTERNET_CHECK_URL).contains(INTERNET_CHECK_OK);
        } catch (AblyException unused) {
            return false;
        }
    }

    public void close() {
        requestState(ConnectionState.closing);
    }

    public synchronized void connect() {
        try {
            State state = this.currentState;
            if (state.terminal || state.state == ConnectionState.initialized) {
                startup();
            }
            requestState(ConnectionState.connecting);
        } catch (Throwable th4) {
            throw th4;
        }
    }

    public void disconnectAndSuppressRetries() {
        ITransport iTransport = this.transport;
        if (iTransport != null) {
            iTransport.close();
        }
        this.suppressRetry = true;
    }

    public synchronized State getConnectionState() {
        return this.currentState;
    }

    public String getHost() {
        return this.lastUsedHost;
    }

    public List<QueuedMessage> getPendingMessages() {
        return this.pendingMessages.queue;
    }

    public ErrorInfo getStateErrorInfo() {
        ErrorInfo errorInfo = this.stateError;
        return errorInfo != null ? errorInfo : this.currentState.defaultErrorInfo;
    }

    public boolean isActive() {
        State state = this.currentState;
        return state.queueEvents || state.sendEvents;
    }

    public void onAuthError(ErrorInfo errorInfo) {
        Log.m104748i(TAG, String.format(Locale.ROOT, "onAuthError: (%d) %s", Integer.valueOf(errorInfo.code), errorInfo.message));
        if (errorInfo.statusCode == 403) {
            this.connection.onConnectionStateChange(new ConnectionStateListener.ConnectionStateChange(this.connection.state, ConnectionState.failed, 0L, errorInfo));
            return;
        }
        int i14 = C351031.$SwitchMap$io$ably$lib$realtime$ConnectionState[this.currentState.state.ordinal()];
        if (i14 == 1) {
            addAction(new UpdateAction(errorInfo));
        } else if (i14 == 2 && this.transport != null) {
            requestState(new StateIndication(ConnectionState.disconnected, errorInfo));
        }
    }

    public void onAuthUpdated(String str, boolean z14) throws AblyException {
        ConnectionWaiter connectionWaiter = new ConnectionWaiter(this, null);
        try {
            int i14 = C351031.$SwitchMap$io$ably$lib$realtime$ConnectionState[this.currentState.state.ordinal()];
            if (i14 == 1) {
                try {
                    ProtocolMessage protocolMessage = new ProtocolMessage(ProtocolMessage.Action.auth);
                    protocolMessage.auth = new ProtocolMessage.AuthDetails(str);
                    send(protocolMessage, false, null);
                } catch (AblyException unused) {
                    Log.m104750v(TAG, "onAuthUpdated: closing transport after send failure");
                    this.transport.close();
                }
            } else if (i14 != 2) {
                connect();
            } else {
                Log.m104750v(TAG, "onAuthUpdated: closing connecting transport");
                requestState(new StateIndication(ConnectionState.disconnected, new ErrorInfo("Aborting incomplete connection with superseded auth params", 503, 80003), null, null));
                connect();
            }
            if (!z14) {
                connectionWaiter.close();
                return;
            }
            boolean z15 = true;
            while (z15) {
                ErrorInfo errorInfoWaitForChange = connectionWaiter.waitForChange();
                ConnectionState connectionState = this.currentState.state;
                int i15 = C351031.$SwitchMap$io$ably$lib$realtime$ConnectionState[connectionState.ordinal()];
                if (i15 != 1) {
                    if (i15 != 2 && i15 != 3) {
                        Log.m104750v(TAG, "onAuthUpdated: throwing exception");
                        throw AblyException.fromErrorInfo(errorInfoWaitForChange);
                    }
                    Log.m104750v(TAG, "onAuthUpdated: " + connectionState);
                } else {
                    Log.m104750v(TAG, "onAuthUpdated: got connected");
                    z15 = false;
                }
            }
            connectionWaiter.close();
        } catch (Throwable th4) {
            connectionWaiter.close();
            throw th4;
        }
    }

    public void onAuthUpdatedAsync(String str, final Auth.AuthUpdateResult authUpdateResult) {
        final ConnectionWaiter connectionWaiter = new ConnectionWaiter(this, null);
        int i14 = C351031.$SwitchMap$io$ably$lib$realtime$ConnectionState[this.currentState.state.ordinal()];
        if (i14 == 1) {
            try {
                ProtocolMessage protocolMessage = new ProtocolMessage(ProtocolMessage.Action.auth);
                protocolMessage.auth = new ProtocolMessage.AuthDetails(str);
                send(protocolMessage, false, null);
            } catch (AblyException unused) {
                Log.m104750v(TAG, "onAuthUpdated: closing transport after send failure");
                this.transport.close();
            }
        } else if (i14 != 2) {
            connect();
        } else {
            Log.m104750v(TAG, "onAuthUpdated: closing connecting transport");
            requestState(new StateIndication(ConnectionState.disconnected, new ErrorInfo("Aborting incomplete connection with superseded auth params", 503, 80003), null, null));
            connect();
        }
        this.singleThreadExecutor.execute(new Runnable() { // from class: io.ably.lib.transport.a
            @Override // java.lang.Runnable
            public final void run() {
                ConnectionManager.m104741a(this.f133618d, connectionWaiter, authUpdateResult);
            }
        });
    }

    public void onMessage(ITransport iTransport, ProtocolMessage protocolMessage) throws AblyException {
        if (iTransport == null || this.transport == iTransport) {
            if (Log.level <= 2) {
                Log.m104750v(TAG, "onMessage() (transport = " + iTransport + "): " + protocolMessage.action + ": " + new String(ProtocolSerializer.writeJSON(protocolMessage)));
            }
            try {
                DebugOptions.RawProtocolListener rawProtocolListener = this.protocolListener;
                if (rawProtocolListener != null) {
                    rawProtocolListener.onRawMessageRecv(protocolMessage);
                }
                switch (C351031.$SwitchMap$io$ably$lib$types$ProtocolMessage$Action[protocolMessage.action.ordinal()]) {
                    case 1:
                        onHeartbeat(protocolMessage);
                        return;
                    case 2:
                        ErrorInfo errorInfo = protocolMessage.error;
                        if (errorInfo == null) {
                            Log.m104746e(TAG, "onMessage(): ERROR message received (no error detail)");
                        } else {
                            Log.m104746e(TAG, "onMessage(): ERROR message received; message = " + errorInfo.message + "; code = " + errorInfo.code);
                        }
                        if (protocolMessage.channel != null) {
                            onChannelMessage(protocolMessage);
                            return;
                        } else {
                            onError(protocolMessage);
                            return;
                        }
                    case 3:
                        onConnected(protocolMessage);
                        return;
                    case 4:
                    case 5:
                        onDisconnected(protocolMessage);
                        return;
                    case 6:
                        onClosed(protocolMessage);
                        return;
                    case 7:
                        onAck(protocolMessage);
                        return;
                    case 8:
                        onNack(protocolMessage);
                        return;
                    case 9:
                        addAction(new ReauthAction(this, null));
                        return;
                    default:
                        onChannelMessage(protocolMessage);
                        return;
                }
            } catch (Exception e14) {
                throw AblyException.fromThrowable(e14);
            }
        }
    }

    @Override // io.ably.lib.transport.ITransport.ConnectListener
    public synchronized void onTransportAvailable(ITransport iTransport) {
        if (this.transport != iTransport) {
            Log.m104750v(TAG, "onTransportAvailable: ignoring connection event from superseded transport");
            return;
        }
        DebugOptions.RawProtocolListener rawProtocolListener = this.protocolListener;
        if (rawProtocolListener != null) {
            rawProtocolListener.onRawConnect(iTransport.getURL());
        }
    }

    @Override // io.ably.lib.transport.ITransport.ConnectListener
    public synchronized void onTransportUnavailable(ITransport iTransport, ErrorInfo errorInfo) {
        StateIndication stateIndicationCheckSuspended;
        String str = TAG;
        Log.m104750v(str, "onTransportUnavailable()");
        if (this.transport != iTransport) {
            Log.m104750v(str, "onTransportUnavailable: ignoring disconnection event from superseded transport");
            return;
        }
        if (this.currentState.state == ConnectionState.connected) {
            setSuspendTime();
        }
        StateIndication stateIndicationCheckFallback = checkFallback(errorInfo);
        if (stateIndicationCheckFallback != null) {
            requestState(stateIndicationCheckFallback);
            return;
        }
        if (errorInfo == null) {
            stateIndicationCheckSuspended = null;
        } else if (isFatalError(errorInfo)) {
            Log.m104746e(str, "onTransportUnavailable: unexpected transport error: " + errorInfo.message);
            stateIndicationCheckSuspended = new StateIndication(ConnectionState.failed, errorInfo);
        } else {
            if (isTokenError(errorInfo)) {
                this.ably.auth.onAuthError(errorInfo);
            }
            stateIndicationCheckSuspended = null;
        }
        if (stateIndicationCheckSuspended == null) {
            stateIndicationCheckSuspended = checkSuspended(errorInfo);
        }
        addAction(new SynchronousStateChangeAction(iTransport, stateIndicationCheckSuspended));
    }

    public void ping(CompletionListener completionListener) {
        HeartbeatWaiter heartbeatWaiter = new HeartbeatWaiter(completionListener);
        if (this.currentState.state != ConnectionState.connected) {
            heartbeatWaiter.onError(new ErrorInfo("Unable to ping service; not connected", 40000, 400));
            return;
        }
        synchronized (this.heartbeatWaiters) {
            this.heartbeatWaiters.add(heartbeatWaiter);
            heartbeatWaiter.start();
        }
        try {
            send(new ProtocolMessage(ProtocolMessage.Action.heartbeat), false, null);
        } catch (AblyException e14) {
            heartbeatWaiter.onError(e14.errorInfo);
        }
    }

    public void requestState(ConnectionState connectionState) {
        requestState(new StateIndication(connectionState, null));
    }

    public void send(ProtocolMessage protocolMessage, boolean z14, CompletionListener completionListener) throws AblyException {
        synchronized (this) {
            try {
                State state = this.currentState;
                if (state.sendEvents) {
                    sendImpl(protocolMessage, completionListener);
                } else {
                    if (!state.queueEvents || !z14) {
                        throw AblyException.fromErrorInfo(state.defaultErrorInfo);
                    }
                    this.queuedMessages.add(new QueuedMessage(protocolMessage, completionListener));
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public void setLastActivity(long j14) {
        this.lastActivity = j14;
    }

    public class AsynchronousStateChangeAction extends StateChangeAction implements Action {
        public AsynchronousStateChangeAction(ConnectionState connectionState) {
            super(null, new StateIndication(connectionState, null));
        }

        @Override // java.lang.Runnable
        public void run() {
            setState();
            enactState();
        }

        public AsynchronousStateChangeAction(ITransport iTransport, StateIndication stateIndication) {
            super(iTransport, stateIndication);
        }
    }

    public void requestState(StateIndication stateIndication) {
        requestState(null, stateIndication);
    }

    public class PendingMessageQueue {
        private ArrayList<QueuedMessage> queue;
        private long startSerial;

        private PendingMessageQueue() {
            this.startSerial = 0L;
            this.queue = new ArrayList<>();
        }

        public void ack(long j14, int i14, ErrorInfo errorInfo) {
            int i15;
            QueuedMessage[] queuedMessageArr;
            QueuedMessage[] queuedMessageArr2;
            synchronized (this) {
                try {
                    long j15 = this.startSerial;
                    if (j14 < j15) {
                        i14 -= (int) (j15 - j14);
                        if (i14 < 0) {
                            i14 = 0;
                        }
                        j14 = j15;
                    }
                    queuedMessageArr = null;
                    if (j14 > j15) {
                        int i16 = (int) (j14 - j15);
                        List<QueuedMessage> listSubList = this.queue.subList(0, i16);
                        queuedMessageArr2 = (QueuedMessage[]) listSubList.toArray(new QueuedMessage[i16]);
                        listSubList.clear();
                        this.startSerial = j14;
                    } else {
                        queuedMessageArr2 = null;
                    }
                    if (j14 == this.startSerial) {
                        List<QueuedMessage> listSubList2 = this.queue.subList(0, i14);
                        queuedMessageArr = (QueuedMessage[]) listSubList2.toArray(new QueuedMessage[i14]);
                        listSubList2.clear();
                        this.startSerial += i14;
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            if (queuedMessageArr2 != null) {
                if (errorInfo == null) {
                    errorInfo = new ErrorInfo("Unknown error", TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY, 50000);
                }
                for (QueuedMessage queuedMessage : queuedMessageArr2) {
                    try {
                        CompletionListener completionListener = queuedMessage.listener;
                        if (completionListener != null) {
                            completionListener.onError(errorInfo);
                        }
                    } catch (Throwable th5) {
                        Log.m104747e(ConnectionManager.TAG, "ack(): listener exception", th5);
                    }
                }
            }
            if (queuedMessageArr != null) {
                for (QueuedMessage queuedMessage2 : queuedMessageArr) {
                    try {
                        CompletionListener completionListener2 = queuedMessage2.listener;
                        if (completionListener2 != null) {
                            completionListener2.onSuccess();
                        }
                    } catch (Throwable th6) {
                        Log.m104747e(ConnectionManager.TAG, "ack(): listener exception", th6);
                    }
                }
            }
        }

        public synchronized void fail(ErrorInfo errorInfo) {
            try {
                Iterator<QueuedMessage> it = this.queue.iterator();
                while (it.hasNext()) {
                    CompletionListener completionListener = it.next().listener;
                    if (completionListener != null) {
                        completionListener.onError(errorInfo);
                    }
                }
                this.queue.clear();
            } catch (Throwable th4) {
                throw th4;
            }
        }

        public synchronized void nack(long j14, int i14, ErrorInfo errorInfo) {
            int i15;
            QueuedMessage[] queuedMessageArr;
            try {
                synchronized (this) {
                    long j15 = this.startSerial;
                    if (j14 != j15) {
                        i14 -= (int) (j15 - j14);
                    }
                    List<QueuedMessage> listSubList = this.queue.subList(0, i14);
                    queuedMessageArr = (QueuedMessage[]) listSubList.toArray(new QueuedMessage[i14]);
                    listSubList.clear();
                    this.startSerial += i14;
                }
            } catch (Throwable th4) {
                throw th4;
            }
            if (queuedMessageArr != null) {
                if (errorInfo == null) {
                    errorInfo = new ErrorInfo("Unknown error", TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY, 50000);
                }
                for (QueuedMessage queuedMessage : queuedMessageArr) {
                    try {
                        CompletionListener completionListener = queuedMessage.listener;
                        if (completionListener != null) {
                            completionListener.onError(errorInfo);
                        }
                    } catch (Throwable th5) {
                        Log.m104747e(ConnectionManager.TAG, "nack(): listener exception", th5);
                    }
                }
            }
        }

        public synchronized void push(QueuedMessage queuedMessage) {
            this.queue.add(queuedMessage);
        }

        public synchronized void reset(long j14, ErrorInfo errorInfo) {
            long j15 = this.startSerial;
            nack(j15, (int) (j14 - j15), errorInfo);
            this.startSerial = 0L;
        }

        public void resetStartSerial(int i14) {
            this.startSerial = i14;
        }

        public /* synthetic */ PendingMessageQueue(ConnectionManager connectionManager, C351031 c351031) {
            this();
        }
    }

    private synchronized void requestState(ITransport iTransport, StateIndication stateIndication) {
        Log.m104750v(TAG, "requestState(): requesting " + stateIndication.state + "; id = " + this.connection.f133614id);
        addAction(new AsynchronousStateChangeAction(iTransport, stateIndication));
    }

    private void sendImpl(QueuedMessage queuedMessage) throws AblyException {
        if (this.transport == null) {
            Log.m104750v(TAG, "sendImpl(): Discarding message; transport unavailable");
            return;
        }
        ProtocolMessage protocolMessage = queuedMessage.msg;
        if (ProtocolMessage.ackRequired(protocolMessage)) {
            long j14 = this.msgSerial;
            this.msgSerial = 1 + j14;
            protocolMessage.msgSerial = Long.valueOf(j14);
            this.pendingMessages.push(queuedMessage);
        }
        DebugOptions.RawProtocolListener rawProtocolListener = this.protocolListener;
        if (rawProtocolListener != null) {
            rawProtocolListener.onRawMessageSend(protocolMessage);
        }
        this.transport.send(protocolMessage);
    }

    public class Connecting extends State {
        public Connecting() {
            super(ConnectionState.connecting, true, false, false, Defaults.TIMEOUT_CONNECT, null);
        }

        @Override // io.ably.lib.transport.ConnectionManager.State
        public void enact(StateIndication stateIndication, ConnectionStateListener.ConnectionStateChange connectionStateChange) {
            super.enact(stateIndication, connectionStateChange);
            ConnectionManager.this.connectImpl(stateIndication);
        }

        @Override // io.ably.lib.transport.ConnectionManager.State
        public StateIndication onTimeout() {
            return ConnectionManager.this.checkSuspended(null);
        }

        @Override // io.ably.lib.transport.ConnectionManager.State
        public StateIndication validateTransition(StateIndication stateIndication) {
            return stateIndication;
        }
    }

    public class Disconnected extends State {
        public Disconnected() {
            super(ConnectionState.disconnected, true, false, false, ConnectionManager.this.ably.options.disconnectedRetryTimeout, ConnectionManager.REASON_DISCONNECTED);
        }

        @Override // io.ably.lib.transport.ConnectionManager.State
        public void enact(StateIndication stateIndication, ConnectionStateListener.ConnectionStateChange connectionStateChange) {
            super.enact(stateIndication, connectionStateChange);
            ConnectionManager.this.clearTransport();
            if (connectionStateChange.previous == ConnectionState.connected) {
                ConnectionManager.this.setSuspendTime();
                if (ConnectionManager.this.suppressRetry) {
                    return;
                }
                Log.m104750v(ConnectionManager.TAG, "Was previously connected, retrying immediately");
                ConnectionManager.this.requestState(ConnectionState.connecting);
            }
        }

        @Override // io.ably.lib.transport.ConnectionManager.State
        public StateIndication onTimeout() {
            return new StateIndication(ConnectionState.connecting);
        }

        @Override // io.ably.lib.transport.ConnectionManager.State
        public StateIndication validateTransition(StateIndication stateIndication) {
            ConnectionState connectionState = stateIndication.state;
            if (connectionState == this.state) {
                return null;
            }
            return connectionState == ConnectionState.closing ? new StateIndication(ConnectionState.closed) : stateIndication;
        }

        @Override // io.ably.lib.transport.ConnectionManager.State
        public void enactForChannel(StateIndication stateIndication, ConnectionStateListener.ConnectionStateChange connectionStateChange, Channel channel) {
        }
    }

    public abstract class State {
        public final ErrorInfo defaultErrorInfo;
        public final boolean queueEvents;
        public final boolean sendEvents;
        public final ConnectionState state;
        final boolean terminal;
        public long timeout;

        public State(ConnectionState connectionState, boolean z14, boolean z15, boolean z16, long j14, ErrorInfo errorInfo) {
            this.state = connectionState;
            this.queueEvents = z14;
            this.sendEvents = z15;
            this.terminal = z16;
            this.timeout = j14;
            this.defaultErrorInfo = errorInfo;
        }

        public void enact(StateIndication stateIndication, ConnectionStateListener.ConnectionStateChange connectionStateChange) {
            if (connectionStateChange != null) {
                if (this.sendEvents) {
                    ConnectionManager.this.sendQueuedMessages();
                } else if (!this.queueEvents) {
                    ConnectionManager.this.failQueuedMessages(stateIndication.reason);
                }
                Iterator<Channel> it = ConnectionManager.this.channels.values().iterator();
                while (it.hasNext()) {
                    enactForChannel(stateIndication, connectionStateChange, it.next());
                }
            }
        }

        public StateIndication onTimeout() {
            return null;
        }

        public abstract StateIndication validateTransition(StateIndication stateIndication);

        public void enactForChannel(StateIndication stateIndication, ConnectionStateListener.ConnectionStateChange connectionStateChange, Channel channel) {
        }
    }
}
