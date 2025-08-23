package io.ably.lib.realtime;

import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import io.ably.lib.http.BasePaginatedQuery;
import io.ably.lib.http.HttpCore;
import io.ably.lib.http.HttpUtils;
import io.ably.lib.realtime.ChannelStateListener;
import io.ably.lib.transport.ConnectionManager;
import io.ably.lib.transport.Defaults;
import io.ably.lib.types.AblyException;
import io.ably.lib.types.AsyncPaginatedResult;
import io.ably.lib.types.Callback;
import io.ably.lib.types.ChannelMode;
import io.ably.lib.types.ChannelOptions;
import io.ably.lib.types.ChannelProperties;
import io.ably.lib.types.DecodingContext;
import io.ably.lib.types.DeltaExtras;
import io.ably.lib.types.ErrorInfo;
import io.ably.lib.types.Message;
import io.ably.lib.types.MessageDecodeException;
import io.ably.lib.types.MessageExtras;
import io.ably.lib.types.MessageSerializer;
import io.ably.lib.types.PaginatedResult;
import io.ably.lib.types.Param;
import io.ably.lib.types.PresenceMessage;
import io.ably.lib.types.ProtocolMessage;
import io.ably.lib.util.CollectionUtils;
import io.ably.lib.util.EventEmitter;
import io.ably.lib.util.Log;
import io.ably.lib.util.Multicaster;
import io.ably.lib.util.ReconnectionStrategy;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes11.dex */
public abstract class ChannelBase extends EventEmitter<ChannelEvent, ChannelStateListener> {
    private static final String KEY_FROM_SERIAL = "fromSerial";
    private static final String KEY_UNTIL_ATTACH = "untilAttach";
    static ErrorInfo REASON_NOT_ATTACHED = new ErrorInfo("Channel not attached", 400, 90001);
    private static final String TAG = Channel.class.getName();
    final AblyRealtime ably;
    private boolean attachResume;
    private Timer attachTimer;
    final String basePath;
    private boolean decodeFailureRecoveryInProgress;
    private final DecodingContext decodingContext;
    private String lastPayloadMessageId;
    private String lastPayloadProtocolMessageChannelSerial;
    private Set<ChannelMode> modes;
    public final String name;
    ChannelOptions options;
    private Map<String, String> params;
    private AttachRequest pendingAttachRequest;
    private DetachRequest pendingDetachRequest;
    public final Presence presence;
    public ErrorInfo reason;
    private Timer reattachTimer;
    public ChannelState state;
    String syncChannelSerial;
    public ChannelProperties properties = new ChannelProperties();
    private int retryCount = 0;
    private MessageMulticaster listeners = new MessageMulticaster();
    private HashMap<String, MessageMulticaster> eventListeners = new HashMap<>();

    /* renamed from: io.ably.lib.realtime.ChannelBase$7 */
    public static /* synthetic */ class C350927 {
        static final /* synthetic */ int[] $SwitchMap$io$ably$lib$realtime$ChannelState;
        static final /* synthetic */ int[] $SwitchMap$io$ably$lib$types$ProtocolMessage$Action;

        static {
            int[] iArr = new int[ProtocolMessage.Action.values().length];
            $SwitchMap$io$ably$lib$types$ProtocolMessage$Action = iArr;
            try {
                iArr[ProtocolMessage.Action.attached.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$ably$lib$types$ProtocolMessage$Action[ProtocolMessage.Action.detach.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$ably$lib$types$ProtocolMessage$Action[ProtocolMessage.Action.detached.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$ably$lib$types$ProtocolMessage$Action[ProtocolMessage.Action.message.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$io$ably$lib$types$ProtocolMessage$Action[ProtocolMessage.Action.presence.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$io$ably$lib$types$ProtocolMessage$Action[ProtocolMessage.Action.sync.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$io$ably$lib$types$ProtocolMessage$Action[ProtocolMessage.Action.error.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr2 = new int[ChannelState.values().length];
            $SwitchMap$io$ably$lib$realtime$ChannelState = iArr2;
            try {
                iArr2[ChannelState.attaching.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$io$ably$lib$realtime$ChannelState[ChannelState.detaching.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$io$ably$lib$realtime$ChannelState[ChannelState.attached.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$io$ably$lib$realtime$ChannelState[ChannelState.initialized.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$io$ably$lib$realtime$ChannelState[ChannelState.detached.ordinal()] = 5;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$io$ably$lib$realtime$ChannelState[ChannelState.failed.ordinal()] = 6;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$io$ably$lib$realtime$ChannelState[ChannelState.suspended.ordinal()] = 7;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    public static class AttachRequest {
        final CompletionListener completionListener;
        final boolean forceReattach;

        private AttachRequest(boolean z14, CompletionListener completionListener) {
            this.forceReattach = z14;
            this.completionListener = completionListener;
        }
    }

    public class ChannelStateCompletionListener implements ChannelStateListener {
        private CompletionListener completionListener;
        private final ChannelState failureState;
        private final ChannelState successState;

        public ChannelStateCompletionListener(CompletionListener completionListener, ChannelState channelState, ChannelState channelState2) {
            this.completionListener = completionListener;
            this.successState = channelState;
            this.failureState = channelState2;
        }

        @Override // io.ably.lib.realtime.ChannelStateListener
        public void onChannelStateChanged(ChannelStateListener.ChannelStateChange channelStateChange) {
            if (channelStateChange.current.equals(this.successState)) {
                ChannelBase.this.off(this);
                this.completionListener.onSuccess();
            } else if (channelStateChange.current.equals(this.failureState)) {
                ChannelBase.this.off(this);
                this.completionListener.onError(ChannelBase.this.reason);
            }
        }
    }

    public static class DetachRequest {
        final CompletionListener completionListener;

        private DetachRequest(CompletionListener completionListener) {
            this.completionListener = completionListener;
        }
    }

    public static class FailedMessage {
        ConnectionManager.QueuedMessage msg;
        ErrorInfo reason;

        public FailedMessage(ConnectionManager.QueuedMessage queuedMessage, ErrorInfo errorInfo) {
            this.msg = queuedMessage;
            this.reason = errorInfo;
        }
    }

    public interface MessageListener {
        void onMessage(Message message);
    }

    public static class MessageMulticaster extends Multicaster<MessageListener> implements MessageListener {
        private MessageMulticaster() {
            super(new MessageListener[0]);
        }

        @Override // io.ably.lib.realtime.ChannelBase.MessageListener
        public void onMessage(Message message) {
            Iterator<MessageListener> it = getMembers().iterator();
            while (it.hasNext()) {
                try {
                    it.next().onMessage(message);
                } catch (Throwable th4) {
                    Log.m104747e(ChannelBase.TAG, "Unexpected exception calling listener", th4);
                }
            }
        }
    }

    public ChannelBase(AblyRealtime ablyRealtime, String str, ChannelOptions channelOptions) throws AblyException {
        Log.m104750v(TAG, "RealtimeChannel(); channel = " + str);
        this.ably = ablyRealtime;
        this.name = str;
        this.basePath = "/channels/" + HttpUtils.encodeURIComponent(str);
        setOptions(channelOptions);
        this.presence = new Presence((Channel) this);
        this.attachResume = false;
        this.state = ChannelState.initialized;
        this.decodingContext = new DecodingContext();
    }

    private void attachImpl(boolean z14, CompletionListener completionListener) throws AblyException {
        String str = TAG;
        Log.m104750v(str, "attach(); channel = " + this.name);
        if (!z14) {
            int i14 = C350927.$SwitchMap$io$ably$lib$realtime$ChannelState[this.state.ordinal()];
            if (i14 == 1) {
                if (completionListener != null) {
                    m104742on(new ChannelStateCompletionListener(completionListener, ChannelState.attached, ChannelState.failed));
                    return;
                }
                return;
            } else if (i14 == 2) {
                this.pendingAttachRequest = new AttachRequest(z14, completionListener);
                return;
            } else if (i14 == 3) {
                callCompletionListenerSuccess(completionListener);
                return;
            }
        }
        ConnectionManager connectionManager = this.ably.connection.connectionManager;
        if (!connectionManager.isActive()) {
            throw AblyException.fromErrorInfo(connectionManager.getStateErrorInfo());
        }
        Log.m104750v(str, "attach(); channel = " + this.name + "; sending ATTACH request");
        ProtocolMessage protocolMessage = new ProtocolMessage(ProtocolMessage.Action.attach, this.name);
        ChannelOptions channelOptions = this.options;
        if (channelOptions != null) {
            if (channelOptions.hasParams()) {
                protocolMessage.params = CollectionUtils.copy(this.options.params);
            }
            if (this.options.hasModes()) {
                protocolMessage.setFlags(this.options.getModeFlags());
            }
        }
        if (this.decodeFailureRecoveryInProgress) {
            protocolMessage.channelSerial = this.lastPayloadProtocolMessageChannelSerial;
        }
        if (completionListener != null) {
            m104742on(new ChannelStateCompletionListener(completionListener, ChannelState.attached, ChannelState.failed));
        }
        if (this.attachResume) {
            protocolMessage.setFlag(ProtocolMessage.Flag.attach_resume);
        }
        setState(ChannelState.attaching, null);
        connectionManager.send(protocolMessage, true, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void attachWithTimeout(CompletionListener completionListener) throws AblyException {
        attachWithTimeout(false, completionListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void callCompletionListenerError(CompletionListener completionListener, ErrorInfo errorInfo) {
        if (completionListener != null) {
            try {
                completionListener.onError(errorInfo);
            } catch (Throwable th4) {
                Log.m104747e(TAG, "Unexpected exception calling CompletionListener", th4);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void callCompletionListenerSuccess(CompletionListener completionListener) {
        if (completionListener != null) {
            try {
                completionListener.onSuccess();
            } catch (Throwable th4) {
                Log.m104747e(TAG, "Unexpected exception calling CompletionListener", th4);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void clearAttachTimers() {
        Timer[] timerArr = {this.attachTimer, this.reattachTimer};
        this.reattachTimer = null;
        this.attachTimer = null;
        for (int i14 = 0; i14 < 2; i14++) {
            Timer timer = timerArr[i14];
            if (timer != null) {
                timer.cancel();
                timer.purge();
            }
        }
    }

    private void detachImpl(CompletionListener completionListener) throws AblyException {
        Log.m104750v(TAG, "detach(); channel = " + this.name);
        int i14 = C350927.$SwitchMap$io$ably$lib$realtime$ChannelState[this.state.ordinal()];
        if (i14 == 1) {
            this.pendingDetachRequest = new DetachRequest(completionListener);
            return;
        }
        if (i14 == 2) {
            if (completionListener != null) {
                m104742on(new ChannelStateCompletionListener(completionListener, ChannelState.detached, ChannelState.failed));
            }
        } else {
            if (i14 == 4 || i14 == 5) {
                callCompletionListenerSuccess(completionListener);
                return;
            }
            ConnectionManager connectionManager = this.ably.connection.connectionManager;
            if (!connectionManager.isActive()) {
                throw AblyException.fromErrorInfo(connectionManager.getStateErrorInfo());
            }
            ProtocolMessage protocolMessage = new ProtocolMessage(ProtocolMessage.Action.detach, this.name);
            if (completionListener != null) {
                m104742on(new ChannelStateCompletionListener(completionListener, ChannelState.detached, ChannelState.failed));
            }
            this.attachResume = false;
            setState(ChannelState.detaching, null);
            connectionManager.send(protocolMessage, true, null);
        }
    }

    private synchronized void detachWithTimeout(final CompletionListener completionListener) {
        final ChannelState channelState = this.state;
        try {
            final Timer timer = new Timer();
            this.attachTimer = timer;
            try {
                detachImpl(new CompletionListener() { // from class: io.ably.lib.realtime.ChannelBase.4
                    @Override // io.ably.lib.realtime.CompletionListener
                    public void onError(ErrorInfo errorInfo) {
                        ChannelBase.this.clearAttachTimers();
                        ChannelBase.callCompletionListenerError(completionListener, errorInfo);
                    }

                    @Override // io.ably.lib.realtime.CompletionListener
                    public void onSuccess() {
                        ChannelBase.this.clearAttachTimers();
                        ChannelBase.callCompletionListenerSuccess(completionListener);
                    }
                });
            } catch (AblyException unused) {
                this.attachTimer = null;
            }
            Timer timer2 = this.attachTimer;
            if (timer2 == null) {
                return;
            }
            timer2.schedule(new TimerTask() { // from class: io.ably.lib.realtime.ChannelBase.5
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    synchronized (ChannelBase.this) {
                        try {
                            if (timer != ChannelBase.this.attachTimer) {
                                return;
                            }
                            ChannelBase.this.attachTimer = null;
                            if (ChannelBase.this.state == ChannelState.detaching) {
                                ErrorInfo errorInfo = new ErrorInfo("Detach operation timed out", 90007);
                                ChannelBase.callCompletionListenerError(completionListener, errorInfo);
                                ChannelBase.this.setState(channelState, errorInfo);
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                }
            }, Defaults.realtimeRequestTimeout);
        } catch (Throwable th4) {
            callCompletionListenerError(completionListener, ErrorInfo.fromThrowable(th4));
        }
    }

    private BasePaginatedQuery.ResultRequest<Message> historyImpl(Param[] paramArr) {
        try {
            Param[] paramArrReplacePlaceholderParams = replacePlaceholderParams((Channel) this, paramArr);
            HttpCore.BodyHandler<Message> messageResponseHandler = MessageSerializer.getMessageResponseHandler(this.options);
            return new BasePaginatedQuery(this.ably.http, this.basePath + "/history", HttpUtils.defaultAcceptHeaders(this.ably.options.useBinaryProtocol), paramArrReplacePlaceholderParams, messageResponseHandler).get();
        } catch (AblyException e14) {
            return new BasePaginatedQuery.ResultRequest.Failed(e14);
        }
    }

    private void onMessage(ProtocolMessage protocolMessage) {
        String str = TAG;
        Log.m104750v(str, "onMessage(); channel = " + this.name);
        Message[] messageArr = protocolMessage.messages;
        Message message = messageArr[0];
        Message message2 = messageArr[messageArr.length - 1];
        MessageExtras messageExtras = message.extras;
        DeltaExtras delta = messageExtras == null ? null : messageExtras.getDelta();
        if (delta != null && !delta.getFrom().equals(this.lastPayloadMessageId)) {
            Log.m104746e(str, String.format(Locale.ROOT, "Delta message decode failure - previous message not available. Message id = %s, channel = %s", message.f133623id, this.name));
            startDecodeFailureRecovery();
            return;
        }
        int i14 = 0;
        while (i14 < messageArr.length) {
            Message message3 = messageArr[i14];
            if (message3.connectionId == null) {
                message3.connectionId = protocolMessage.connectionId;
            }
            if (message3.timestamp == 0) {
                message3.timestamp = protocolMessage.timestamp;
            }
            if (message3.f133623id == null) {
                message3.f133623id = protocolMessage.f133624id + ':' + i14;
            }
            try {
                message3.decode(this.options, this.decodingContext);
            } catch (MessageDecodeException e14) {
                ErrorInfo errorInfo = e14.errorInfo;
                if (errorInfo.code == 40018) {
                    Log.m104746e(TAG, String.format(Locale.ROOT, "Delta message decode failure - %s. Message id = %s, channel = %s", errorInfo.message, message3.f133623id, this.name));
                    startDecodeFailureRecovery();
                    while (true) {
                        i14++;
                        if (i14 >= messageArr.length) {
                            return;
                        }
                        String str2 = messageArr[i14].f133623id;
                        if (str2 == null) {
                            str2 = protocolMessage.f133624id + ':' + i14;
                        }
                        Log.m104750v(TAG, String.format(Locale.ROOT, "Delta recovery in progress - message skipped. Message id = %s, channel = %s", str2, this.name));
                    }
                } else {
                    Log.m104746e(TAG, String.format(Locale.ROOT, "Message decode failure - %s. Message id = %s, channel = %s", errorInfo.message, message3.f133623id, this.name));
                }
            }
            MessageMulticaster messageMulticaster = this.eventListeners.get(message3.name);
            if (messageMulticaster != null) {
                messageMulticaster.onMessage(message3);
            }
            i14++;
        }
        this.lastPayloadMessageId = message2.f133623id;
        this.lastPayloadProtocolMessageChannelSerial = protocolMessage.channelSerial;
        for (Message message4 : messageArr) {
            this.listeners.onMessage(message4);
        }
    }

    private void onPresence(ProtocolMessage protocolMessage, String str) {
        Log.m104750v(TAG, "onPresence(); channel = " + this.name + "; syncChannelSerial = " + str);
        PresenceMessage[] presenceMessageArr = protocolMessage.presence;
        for (int i14 = 0; i14 < presenceMessageArr.length; i14++) {
            PresenceMessage presenceMessage = presenceMessageArr[i14];
            try {
                presenceMessage.decode(this.options);
            } catch (MessageDecodeException e14) {
                Log.m104746e(TAG, String.format(Locale.ROOT, "%s on channel %s", e14.errorInfo.message, this.name));
            }
            if (presenceMessage.connectionId == null) {
                presenceMessage.connectionId = protocolMessage.connectionId;
            }
            if (presenceMessage.timestamp == 0) {
                presenceMessage.timestamp = protocolMessage.timestamp;
            }
            if (presenceMessage.f133623id == null) {
                presenceMessage.f133623id = protocolMessage.f133624id + ':' + i14;
            }
        }
        this.presence.setPresence(presenceMessageArr, true, str);
    }

    private void onSync(ProtocolMessage protocolMessage) {
        Log.m104750v(TAG, "onSync(); channel = " + this.name);
        if (protocolMessage.presence != null) {
            String str = protocolMessage.channelSerial;
            this.syncChannelSerial = str;
            onPresence(protocolMessage, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void reattachAfterTimeout() {
        try {
            final Timer timer = new Timer();
            this.reattachTimer = timer;
            this.retryCount = this.retryCount + 1;
            this.reattachTimer.schedule(new TimerTask() { // from class: io.ably.lib.realtime.ChannelBase.3
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    synchronized (ChannelBase.this) {
                        try {
                            if (timer != ChannelBase.this.reattachTimer) {
                                return;
                            }
                            ChannelBase.this.reattachTimer = null;
                            ChannelBase channelBase = ChannelBase.this;
                            if (channelBase.state == ChannelState.suspended) {
                                try {
                                    channelBase.attachWithTimeout(null);
                                } catch (AblyException e14) {
                                    Log.m104747e(ChannelBase.TAG, "Reattach channel failed; channel = " + ChannelBase.this.name, e14);
                                }
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                }
            }, ReconnectionStrategy.getRetryTime(this.ably.options.channelRetryTimeout, r1));
        } catch (Throwable unused) {
        }
    }

    public static Param[] replacePlaceholderParams(Channel channel, Param[] paramArr) throws AblyException {
        if (paramArr == null) {
            return null;
        }
        HashSet hashSet = new HashSet();
        for (Param param : paramArr) {
            if (!KEY_UNTIL_ATTACH.equals(param.key)) {
                hashSet.add(param);
            } else if (InterfaceC20301b.a.f69438p.equalsIgnoreCase(param.value)) {
                if (channel.state != ChannelState.attached) {
                    throw AblyException.fromErrorInfo(new ErrorInfo("option untilAttach requires the channel to be attached", 40000, 400));
                }
                hashSet.add(new Param(KEY_FROM_SERIAL, channel.properties.attachSerial));
            } else if (!"false".equalsIgnoreCase(param.value)) {
                throw AblyException.fromErrorInfo(new ErrorInfo("option untilAttach is invalid. \"true\" or \"false\" expected", 40000, 400));
            }
        }
        return (Param[]) hashSet.toArray(new Param[hashSet.size()]);
    }

    private void setAttached(ProtocolMessage protocolMessage) {
        clearAttachTimers();
        boolean zHasFlag = protocolMessage.hasFlag(ProtocolMessage.Flag.resumed);
        String str = TAG;
        Log.m104750v(str, "setAttached(); channel = " + this.name + ", resumed = " + zHasFlag);
        this.properties.attachSerial = protocolMessage.channelSerial;
        this.params = protocolMessage.params;
        this.modes = ChannelMode.toSet(protocolMessage.flags);
        ChannelState channelState = this.state;
        ChannelState channelState2 = ChannelState.attached;
        if (channelState == channelState2) {
            Log.m104750v(str, String.format(Locale.ROOT, "Server initiated attach for channel %s", this.name));
            emitUpdate(null, zHasFlag);
        } else {
            this.attachResume = true;
            setState(channelState2, protocolMessage.error, zHasFlag);
            this.presence.setAttached(protocolMessage.hasFlag(ProtocolMessage.Flag.has_presence), this.ably.connection.f133614id);
        }
    }

    private void setDetached(ErrorInfo errorInfo) {
        clearAttachTimers();
        Log.m104750v(TAG, "setDetached(); channel = " + this.name);
        this.presence.setDetached(errorInfo);
        setState(ChannelState.detached, errorInfo);
    }

    private void setFailed(ErrorInfo errorInfo) {
        clearAttachTimers();
        Log.m104750v(TAG, "setFailed(); channel = " + this.name);
        this.presence.setDetached(errorInfo);
        this.attachResume = false;
        setState(ChannelState.failed, errorInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setState(ChannelState channelState, ErrorInfo errorInfo) {
        setState(channelState, errorInfo, false, true);
    }

    private void startDecodeFailureRecovery() {
        if (this.decodeFailureRecoveryInProgress) {
            return;
        }
        Log.m104752w(TAG, "Starting delta decode failure recovery process");
        this.decodeFailureRecoveryInProgress = true;
        attach(true, new CompletionListener() { // from class: io.ably.lib.realtime.ChannelBase.6
            @Override // io.ably.lib.realtime.CompletionListener
            public void onError(ErrorInfo errorInfo) {
                ChannelBase.this.decodeFailureRecoveryInProgress = false;
            }

            @Override // io.ably.lib.realtime.CompletionListener
            public void onSuccess() {
                ChannelBase.this.decodeFailureRecoveryInProgress = false;
            }
        });
    }

    private void subscribeImpl(String str, MessageListener messageListener) throws AblyException {
        MessageMulticaster messageMulticaster = this.eventListeners.get(str);
        if (messageMulticaster == null) {
            messageMulticaster = new MessageMulticaster();
            this.eventListeners.put(str, messageMulticaster);
        }
        messageMulticaster.add(messageListener);
    }

    private void unsubscribeImpl(String str, MessageListener messageListener) {
        MessageMulticaster messageMulticaster = this.eventListeners.get(str);
        if (messageMulticaster != null) {
            messageMulticaster.remove(messageListener);
            if (messageMulticaster.isEmpty()) {
                this.eventListeners.remove(str);
            }
        }
    }

    public void attach() throws AblyException {
        attach(null);
    }

    public void detach() throws AblyException {
        detach(null);
    }

    public void emit(ChannelState channelState, ChannelStateListener.ChannelStateChange channelStateChange) {
        super.emit((ChannelBase) channelState.getChannelEvent(), channelStateChange);
    }

    public void emitUpdate(ErrorInfo errorInfo, boolean z14) {
        if (this.state == ChannelState.attached) {
            emit((ChannelBase) ChannelEvent.update, ChannelStateListener.ChannelStateChange.createUpdateEvent(errorInfo, z14));
        }
    }

    public ChannelMode[] getModes() {
        Set<ChannelMode> set = this.modes;
        return (ChannelMode[]) set.toArray(new ChannelMode[set.size()]);
    }

    public Map<String, String> getParams() {
        return CollectionUtils.copy(this.params);
    }

    public PaginatedResult<Message> history(Param[] paramArr) throws AblyException {
        return historyImpl(paramArr).sync();
    }

    public void historyAsync(Param[] paramArr, Callback<AsyncPaginatedResult<Message>> callback) {
        historyImpl(paramArr).async(callback);
    }

    /* renamed from: on */
    public void m104738on(ChannelState channelState, ChannelStateListener channelStateListener) {
        super.m104743on((ChannelBase) channelState.getChannelEvent(), (ChannelEvent) channelStateListener);
    }

    public void onChannelMessage(ProtocolMessage protocolMessage) {
        switch (C350927.$SwitchMap$io$ably$lib$types$ProtocolMessage$Action[protocolMessage.action.ordinal()]) {
            case 1:
                setAttached(protocolMessage);
                break;
            case 2:
            case 3:
                int i14 = C350927.$SwitchMap$io$ably$lib$realtime$ChannelState[this.state.ordinal()];
                if (i14 == 1) {
                    Log.m104750v(TAG, String.format(Locale.ROOT, "Server initiated detach for channel %s whilst attaching; moving to suspended", this.name));
                    setSuspended(protocolMessage.error, true);
                    reattachAfterTimeout();
                    break;
                } else if (i14 == 2) {
                    ErrorInfo errorInfo = protocolMessage.error;
                    if (errorInfo == null) {
                        errorInfo = REASON_NOT_ATTACHED;
                    }
                    setDetached(errorInfo);
                    break;
                } else if (i14 == 3) {
                    ErrorInfo errorInfo2 = protocolMessage.error;
                    if (errorInfo2 == null) {
                        errorInfo2 = REASON_NOT_ATTACHED;
                    }
                    setDetached(errorInfo2);
                    Log.m104750v(TAG, String.format(Locale.ROOT, "Server initiated detach for channel %s; attempting reattach", this.name));
                    try {
                        attachWithTimeout(null);
                        break;
                    } catch (AblyException e14) {
                        Log.m104747e(TAG, "Attempting reattach threw exception", e14);
                        setDetached(e14.errorInfo);
                        return;
                    }
                }
                break;
            case 4:
                if (this.state == ChannelState.attached) {
                    onMessage(protocolMessage);
                    break;
                } else {
                    String str = this.decodeFailureRecoveryInProgress ? "Delta recovery in progress - message skipped." : "Message skipped on a channel that is not ATTACHED.";
                    for (Message message : protocolMessage.messages) {
                        Log.m104750v(TAG, String.format(str + " Message id = %s, channel = %s", message.f133623id, this.name));
                    }
                    break;
                }
            case 5:
                onPresence(protocolMessage, null);
                break;
            case 6:
                onSync(protocolMessage);
                break;
            case 7:
                setFailed(protocolMessage.error);
                break;
            default:
                Log.m104746e(TAG, "onChannelMessage(): Unexpected message action (" + protocolMessage.action + ")");
                break;
        }
    }

    public void once(ChannelState channelState, ChannelStateListener channelStateListener) {
        super.once((ChannelBase) channelState.getChannelEvent(), (ChannelEvent) channelStateListener);
    }

    public void publish(String str, Object obj) throws AblyException {
        publish(str, obj, null);
    }

    public void setConnected(boolean z14) {
        if (z14) {
            attach(true, null);
            return;
        }
        if (this.state == ChannelState.suspended) {
            try {
                attachWithTimeout(null);
            } catch (AblyException e14) {
                Log.m104747e(TAG, "setConnected(): Unable to initiate attach; channel = " + this.name, e14);
            }
        }
    }

    public void setConnectionClosed(ErrorInfo errorInfo) {
        clearAttachTimers();
        ChannelState channelState = this.state;
        if (channelState == ChannelState.attached || channelState == ChannelState.attaching) {
            setDetached(errorInfo);
        }
    }

    public void setConnectionFailed(ErrorInfo errorInfo) {
        clearAttachTimers();
        ChannelState channelState = this.state;
        if (channelState == ChannelState.attached || channelState == ChannelState.attaching) {
            setFailed(errorInfo);
        }
    }

    public void setOptions(ChannelOptions channelOptions) throws AblyException {
        setOptions(channelOptions, null);
    }

    public synchronized void setSuspended(ErrorInfo errorInfo, boolean z14) {
        try {
            clearAttachTimers();
            ChannelState channelState = this.state;
            if (channelState == ChannelState.attached || channelState == ChannelState.attaching) {
                Log.m104750v(TAG, "setSuspended(); channel = " + this.name);
                this.presence.setSuspended(errorInfo);
                setState(ChannelState.suspended, errorInfo, false, z14);
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    public boolean shouldReattachToSetOptions(ChannelOptions channelOptions) {
        ChannelState channelState = this.state;
        if (channelState == ChannelState.attached || channelState == ChannelState.attaching) {
            return channelOptions.hasModes() || channelOptions.hasParams();
        }
        return false;
    }

    public synchronized void subscribe(MessageListener messageListener) throws AblyException {
        Log.m104750v(TAG, "subscribe(); channel = " + this.name);
        this.listeners.add(messageListener);
        attach();
    }

    public void sync() throws AblyException {
        Log.m104750v(TAG, "sync(); channel = " + this.name);
        int i14 = C350927.$SwitchMap$io$ably$lib$realtime$ChannelState[this.state.ordinal()];
        if (i14 == 2 || i14 == 4 || i14 == 5) {
            throw AblyException.fromErrorInfo(new ErrorInfo("Unable to sync to channel; not attached", 40000));
        }
        ConnectionManager connectionManager = this.ably.connection.connectionManager;
        if (!connectionManager.isActive()) {
            throw AblyException.fromErrorInfo(connectionManager.getStateErrorInfo());
        }
        ProtocolMessage protocolMessage = new ProtocolMessage(ProtocolMessage.Action.sync, this.name);
        protocolMessage.channelSerial = this.syncChannelSerial;
        connectionManager.send(protocolMessage, true, null);
    }

    public synchronized void transferQueuedPresenceMessages(List<ConnectionManager.QueuedMessage> list) {
        this.state = ChannelState.attaching;
        if (list != null) {
            for (ConnectionManager.QueuedMessage queuedMessage : list) {
                PresenceMessage[] presenceMessageArr = queuedMessage.msg.presence;
                if (presenceMessageArr != null && presenceMessageArr.length > 0) {
                    for (PresenceMessage presenceMessage : presenceMessageArr) {
                        this.presence.addPendingPresence(presenceMessage, queuedMessage.listener);
                    }
                }
            }
        }
    }

    public synchronized void unsubscribe() {
        Log.m104750v(TAG, "unsubscribe(); channel = " + this.name);
        this.listeners.clear();
        this.eventListeners.clear();
    }

    private synchronized void attachWithTimeout(boolean z14, final CompletionListener completionListener) {
        try {
            final Timer timer = new Timer();
            this.attachTimer = timer;
            try {
                attachImpl(z14, new CompletionListener() { // from class: io.ably.lib.realtime.ChannelBase.1
                    @Override // io.ably.lib.realtime.CompletionListener
                    public void onError(ErrorInfo errorInfo) {
                        ChannelBase.this.clearAttachTimers();
                        ChannelBase.callCompletionListenerError(completionListener, errorInfo);
                    }

                    @Override // io.ably.lib.realtime.CompletionListener
                    public void onSuccess() {
                        ChannelBase.this.clearAttachTimers();
                        ChannelBase.callCompletionListenerSuccess(completionListener);
                    }
                });
            } catch (AblyException e14) {
                this.attachTimer = null;
                callCompletionListenerError(completionListener, e14.errorInfo);
            }
            Timer timer2 = this.attachTimer;
            if (timer2 == null) {
                return;
            }
            timer2.schedule(new TimerTask() { // from class: io.ably.lib.realtime.ChannelBase.2
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    String str = String.format(Locale.ROOT, "Attach timed out for channel %s", ChannelBase.this.name);
                    Log.m104750v(ChannelBase.TAG, str);
                    synchronized (ChannelBase.this) {
                        try {
                            if (ChannelBase.this.attachTimer != timer) {
                                return;
                            }
                            ChannelBase.this.attachTimer = null;
                            ChannelBase channelBase = ChannelBase.this;
                            if (channelBase.state == ChannelState.attaching) {
                                channelBase.setSuspended(new ErrorInfo(str, 90007), true);
                                ChannelBase.this.reattachAfterTimeout();
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                }
            }, Defaults.realtimeRequestTimeout);
        } catch (Throwable th4) {
            callCompletionListenerError(completionListener, ErrorInfo.fromThrowable(th4));
        }
    }

    private void setState(ChannelState channelState, ErrorInfo errorInfo, boolean z14) {
        setState(channelState, errorInfo, z14, true);
    }

    @Override // io.ably.lib.util.EventEmitter
    public void apply(ChannelStateListener channelStateListener, ChannelEvent channelEvent, Object... objArr) {
        try {
            channelStateListener.onChannelStateChanged((ChannelStateListener.ChannelStateChange) objArr[0]);
        } catch (Throwable th4) {
            Log.m104747e(TAG, "Unexpected exception calling ChannelStateListener", th4);
        }
    }

    public void attach(CompletionListener completionListener) throws AblyException {
        attach(false, completionListener);
    }

    public void detach(CompletionListener completionListener) throws AblyException {
        clearAttachTimers();
        detachWithTimeout(completionListener);
    }

    public void publish(Message message) throws AblyException {
        publish(message, (CompletionListener) null);
    }

    public void setOptions(ChannelOptions channelOptions, CompletionListener completionListener) throws AblyException {
        this.options = channelOptions;
        if (shouldReattachToSetOptions(channelOptions)) {
            attach(true, completionListener);
        } else {
            callCompletionListenerSuccess(completionListener);
        }
    }

    private void setState(ChannelState channelState, ErrorInfo errorInfo, boolean z14, boolean z15) {
        ChannelStateListener.ChannelStateChange channelStateChange;
        String str = TAG;
        Log.m104750v(str, "setState(): channel = " + this.name + "; setting " + channelState);
        synchronized (this) {
            channelStateChange = new ChannelStateListener.ChannelStateChange(channelState, this.state, errorInfo, z14);
            this.state = channelStateChange.current;
            this.reason = channelStateChange.reason;
        }
        if (channelState != ChannelState.attaching && channelState != ChannelState.suspended) {
            this.retryCount = 0;
        }
        if (z15) {
            emit(channelState, channelStateChange);
        }
        if (channelState == ChannelState.detached && this.pendingAttachRequest != null) {
            Log.m104750v(str, "Pending attach request after detach- now reattaching channel:" + this.name);
            AttachRequest attachRequest = this.pendingAttachRequest;
            attach(attachRequest.forceReattach, attachRequest.completionListener);
            this.pendingAttachRequest = null;
            return;
        }
        if (channelState != ChannelState.attached || this.pendingDetachRequest == null) {
            return;
        }
        Log.m104750v(str, "Pending detach request after attach. Now detaching channel:" + this.name);
        try {
            detach(this.pendingDetachRequest.completionListener);
            this.pendingDetachRequest = null;
        } catch (AblyException e14) {
            Log.m104747e(TAG, "Channel failed to detach after attach:" + this.name, e14);
        }
    }

    public void attach(boolean z14, CompletionListener completionListener) {
        clearAttachTimers();
        attachWithTimeout(z14, completionListener);
    }

    public void publish(Message[] messageArr) throws AblyException {
        publish(messageArr, (CompletionListener) null);
    }

    public void publish(String str, Object obj, CompletionListener completionListener) throws AblyException {
        Log.m104750v(TAG, "publish(String, Object); channel = " + this.name + "; event = " + str);
        publish(new Message[]{new Message(str, obj)}, completionListener);
    }

    public synchronized void subscribe(String str, MessageListener messageListener) throws AblyException {
        Log.m104750v(TAG, "subscribe(); channel = " + this.name + "; event = " + str);
        subscribeImpl(str, messageListener);
        attach();
    }

    public synchronized void unsubscribe(MessageListener messageListener) {
        Log.m104750v(TAG, "unsubscribe(); channel = " + this.name);
        this.listeners.remove(messageListener);
        Iterator<MessageMulticaster> it = this.eventListeners.values().iterator();
        while (it.hasNext()) {
            it.next().remove(messageListener);
        }
    }

    public void publish(Message message, CompletionListener completionListener) throws AblyException {
        Log.m104750v(TAG, "publish(Message); channel = " + this.name + "; event = " + message.name);
        publish(new Message[]{message}, completionListener);
    }

    public synchronized void publish(Message[] messageArr, CompletionListener completionListener) throws AblyException {
        Log.m104750v(TAG, "publish(Message[]); channel = " + this.name);
        ConnectionManager connectionManager = this.ably.connection.connectionManager;
        ConnectionManager.State connectionState = connectionManager.getConnectionState();
        boolean z14 = this.ably.options.queueMessages;
        if (connectionManager.isActive() && (!connectionState.queueEvents || z14)) {
            boolean z15 = connectionState.sendEvents;
            try {
                for (Message message : messageArr) {
                    this.ably.auth.checkClientId(message, true, z15);
                    message.encode(this.options);
                }
                ProtocolMessage protocolMessage = new ProtocolMessage(ProtocolMessage.Action.message, this.name);
                protocolMessage.messages = messageArr;
                int i14 = C350927.$SwitchMap$io$ably$lib$realtime$ChannelState[this.state.ordinal()];
                if (i14 != 6 && i14 != 7) {
                    connectionManager.send(protocolMessage, z14, completionListener);
                } else {
                    throw AblyException.fromErrorInfo(new ErrorInfo("Unable to publish in failed or suspended state", 400, 40000));
                }
            } catch (AblyException e14) {
                callCompletionListenerError(completionListener, e14.errorInfo);
            }
        } else {
            throw AblyException.fromErrorInfo(connectionState.defaultErrorInfo);
        }
    }

    public synchronized void subscribe(String[] strArr, MessageListener messageListener) throws AblyException {
        try {
            Log.m104750v(TAG, "subscribe(); channel = " + this.name + "; (multiple events)");
            for (String str : strArr) {
                subscribeImpl(str, messageListener);
            }
            attach();
        } catch (Throwable th4) {
            throw th4;
        }
    }

    public synchronized void unsubscribe(String str, MessageListener messageListener) {
        Log.m104750v(TAG, "unsubscribe(); channel = " + this.name + "; event = " + str);
        unsubscribeImpl(str, messageListener);
    }

    public synchronized void unsubscribe(String[] strArr, MessageListener messageListener) {
        Log.m104750v(TAG, "unsubscribe(); channel = " + this.name + "; (multiple events)");
        for (String str : strArr) {
            unsubscribeImpl(str, messageListener);
        }
    }
}
