package io.ably.lib.realtime;

import io.ably.lib.http.BasePaginatedQuery;
import io.ably.lib.http.HttpCore;
import io.ably.lib.http.HttpUtils;
import io.ably.lib.realtime.CompletionListener;
import io.ably.lib.transport.ConnectionManager;
import io.ably.lib.types.AblyException;
import io.ably.lib.types.AsyncPaginatedResult;
import io.ably.lib.types.Callback;
import io.ably.lib.types.ErrorInfo;
import io.ably.lib.types.PaginatedResult;
import io.ably.lib.types.Param;
import io.ably.lib.types.PresenceMessage;
import io.ably.lib.types.PresenceSerializer;
import io.ably.lib.types.ProtocolMessage;
import io.ably.lib.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes11.dex */
public class Presence {
    public static final String GET_CLIENTID = "clientId";
    public static final String GET_CONNECTIONID = "connectionId";
    public static final String GET_WAITFORSYNC = "waitForSync";
    private static final String TAG = Channel.class.getName();
    private final Channel channel;
    private String currentSyncChannelSerial;
    private final PresenceMap internalPresence;
    private final Multicaster listeners;
    private final PresenceMap presence;
    private boolean syncAsResultOfAttach;
    public boolean syncComplete;
    private final EnumMap<PresenceMessage.Action, Multicaster> eventListeners = new EnumMap<>(PresenceMessage.Action.class);
    private final List<QueuedPresence> pendingPresence = new ArrayList();

    /* renamed from: io.ably.lib.realtime.Presence$2 */
    public static /* synthetic */ class C350942 {
        static final /* synthetic */ int[] $SwitchMap$io$ably$lib$realtime$ChannelState;
        static final /* synthetic */ int[] $SwitchMap$io$ably$lib$types$PresenceMessage$Action;

        static {
            int[] iArr = new int[ChannelState.values().length];
            $SwitchMap$io$ably$lib$realtime$ChannelState = iArr;
            try {
                iArr[ChannelState.initialized.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$ably$lib$realtime$ChannelState[ChannelState.attaching.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$ably$lib$realtime$ChannelState[ChannelState.attached.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[PresenceMessage.Action.values().length];
            $SwitchMap$io$ably$lib$types$PresenceMessage$Action = iArr2;
            try {
                iArr2[PresenceMessage.Action.enter.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$io$ably$lib$types$PresenceMessage$Action[PresenceMessage.Action.update.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$io$ably$lib$types$PresenceMessage$Action[PresenceMessage.Action.present.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$io$ably$lib$types$PresenceMessage$Action[PresenceMessage.Action.leave.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$io$ably$lib$types$PresenceMessage$Action[PresenceMessage.Action.absent.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public static class Multicaster extends io.ably.lib.util.Multicaster<PresenceListener> implements PresenceListener {
        private Multicaster() {
            super(new PresenceListener[0]);
        }

        @Override // io.ably.lib.realtime.Presence.PresenceListener
        public void onPresenceMessage(PresenceMessage presenceMessage) {
            Iterator<PresenceListener> it = getMembers().iterator();
            while (it.hasNext()) {
                try {
                    it.next().onPresenceMessage(presenceMessage);
                } catch (Throwable unused) {
                }
            }
        }
    }

    public interface PresenceListener {
        void onPresenceMessage(PresenceMessage presenceMessage);
    }

    public class PresenceMap {
        private final HashMap<String, PresenceMessage> members;
        private Collection<String> residualMembers;
        private boolean syncInProgress;

        private PresenceMap() {
            this.members = new HashMap<>();
        }

        public synchronized void clear() {
            this.members.clear();
            Collection<String> collection = this.residualMembers;
            if (collection != null) {
                collection.clear();
            }
        }

        public synchronized List<PresenceMessage> endSync() {
            ArrayList arrayList;
            try {
                Log.m104750v(Presence.TAG, "endSync(); channel = " + Presence.this.channel.name + "; syncInProgress = " + this.syncInProgress);
                arrayList = new ArrayList();
                if (this.syncInProgress) {
                    Iterator<Map.Entry<String, PresenceMessage>> it = this.members.entrySet().iterator();
                    while (it.hasNext()) {
                        if (it.next().getValue().action == PresenceMessage.Action.absent) {
                            it.remove();
                        }
                    }
                    Iterator<String> it4 = this.residualMembers.iterator();
                    while (it4.hasNext()) {
                        PresenceMessage presenceMessageRemove = this.members.remove(it4.next());
                        if (presenceMessageRemove != null) {
                            arrayList.add((PresenceMessage) presenceMessageRemove.clone());
                        }
                    }
                    this.residualMembers = null;
                    this.syncInProgress = false;
                }
                Presence.this.syncComplete = true;
                notifyAll();
            } catch (Throwable th4) {
                throw th4;
            }
            return arrayList;
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0044  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public synchronized java.util.Collection<io.ably.lib.types.PresenceMessage> get(io.ably.lib.types.Param[] r13) throws io.ably.lib.types.AblyException, java.lang.InterruptedException {
            /*
                r12 = this;
                monitor-enter(r12)
                int r0 = r13.length     // Catch: java.lang.Throwable -> L2d
                r1 = 0
                r2 = 0
                r3 = 1
                r5 = r1
                r4 = r2
                r6 = r3
            L8:
                if (r5 >= r0) goto L5f
                r7 = r13[r5]     // Catch: java.lang.Throwable -> L2d
                java.lang.String r8 = r7.key     // Catch: java.lang.Throwable -> L2d
                int r9 = r8.hashCode()     // Catch: java.lang.Throwable -> L2d
                r10 = -485951537(0xffffffffe308f7cf, float:-2.5266137E21)
                r11 = 2
                if (r9 == r10) goto L3a
                r10 = 908408390(0x36253646, float:2.4618507E-6)
                if (r9 == r10) goto L30
                r10 = 1923106969(0x72a04899, float:6.349487E30)
                if (r9 == r10) goto L23
                goto L44
            L23:
                java.lang.String r9 = "connectionId"
                boolean r8 = r8.equals(r9)     // Catch: java.lang.Throwable -> L2d
                if (r8 == 0) goto L44
                r8 = r11
                goto L45
            L2d:
                r13 = move-exception
                goto L9f
            L30:
                java.lang.String r9 = "clientId"
                boolean r8 = r8.equals(r9)     // Catch: java.lang.Throwable -> L2d
                if (r8 == 0) goto L44
                r8 = r3
                goto L45
            L3a:
                java.lang.String r9 = "waitForSync"
                boolean r8 = r8.equals(r9)     // Catch: java.lang.Throwable -> L2d
                if (r8 == 0) goto L44
                r8 = r1
                goto L45
            L44:
                r8 = -1
            L45:
                if (r8 == 0) goto L52
                if (r8 == r3) goto L4f
                if (r8 == r11) goto L4c
                goto L5c
            L4c:
                java.lang.String r4 = r7.value     // Catch: java.lang.Throwable -> L2d
                goto L5c
            L4f:
                java.lang.String r2 = r7.value     // Catch: java.lang.Throwable -> L2d
                goto L5c
            L52:
                java.lang.String r6 = r7.value     // Catch: java.lang.Throwable -> L2d
                java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)     // Catch: java.lang.Throwable -> L2d
                boolean r6 = r6.booleanValue()     // Catch: java.lang.Throwable -> L2d
            L5c:
                int r5 = r5 + 1
                goto L8
            L5f:
                java.util.HashSet r13 = new java.util.HashSet     // Catch: java.lang.Throwable -> L2d
                r13.<init>()     // Catch: java.lang.Throwable -> L2d
                if (r6 == 0) goto L69
                r12.waitForSync()     // Catch: java.lang.Throwable -> L2d
            L69:
                java.util.HashMap<java.lang.String, io.ably.lib.types.PresenceMessage> r0 = r12.members     // Catch: java.lang.Throwable -> L2d
                java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L2d
                java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L2d
            L73:
                boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L2d
                if (r1 == 0) goto L9d
                java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L2d
                java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch: java.lang.Throwable -> L2d
                java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> L2d
                io.ably.lib.types.PresenceMessage r1 = (io.ably.lib.types.PresenceMessage) r1     // Catch: java.lang.Throwable -> L2d
                if (r2 == 0) goto L8f
                java.lang.String r3 = r1.clientId     // Catch: java.lang.Throwable -> L2d
                boolean r3 = r3.equals(r2)     // Catch: java.lang.Throwable -> L2d
                if (r3 == 0) goto L73
            L8f:
                if (r4 == 0) goto L99
                java.lang.String r3 = r1.connectionId     // Catch: java.lang.Throwable -> L2d
                boolean r3 = r3.equals(r4)     // Catch: java.lang.Throwable -> L2d
                if (r3 == 0) goto L73
            L99:
                r13.add(r1)     // Catch: java.lang.Throwable -> L2d
                goto L73
            L9d:
                monitor-exit(r12)
                return r13
            L9f:
                monitor-exit(r12)     // Catch: java.lang.Throwable -> L2d
                throw r13
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ably.lib.realtime.Presence.PresenceMap.get(io.ably.lib.types.Param[]):java.util.Collection");
        }

        public synchronized boolean hasNewerItem(String str, PresenceMessage presenceMessage) {
            try {
                PresenceMessage presenceMessage2 = this.members.get(str);
                if (presenceMessage2 == null) {
                    return false;
                }
                String str2 = presenceMessage.connectionId;
                if (str2 == null || presenceMessage2.connectionId == null || (presenceMessage.f133623id.startsWith(str2) && presenceMessage2.f133623id.startsWith(presenceMessage2.connectionId))) {
                    String[] strArrSplit = presenceMessage.f133623id.split(":", 3);
                    String[] strArrSplit2 = presenceMessage2.f133623id.split(":", 3);
                    if (strArrSplit.length < 3 || strArrSplit2.length < 3) {
                        return false;
                    }
                    try {
                        long jLongValue = Long.valueOf(strArrSplit[1]).longValue();
                        long jLongValue2 = Long.valueOf(strArrSplit[2]).longValue();
                        long jLongValue3 = Long.valueOf(strArrSplit2[1]).longValue();
                        long jLongValue4 = Long.valueOf(strArrSplit2[2]).longValue();
                        if (jLongValue3 > jLongValue || (jLongValue3 == jLongValue && jLongValue4 >= jLongValue2)) {
                            z = true;
                        }
                        return z;
                    } catch (NumberFormatException unused) {
                        return false;
                    }
                }
                return presenceMessage2.timestamp >= presenceMessage.timestamp;
            } catch (Throwable th4) {
                throw th4;
            }
        }

        public synchronized boolean put(PresenceMessage presenceMessage) {
            try {
                String strMemberKey = presenceMessage.memberKey();
                Collection<String> collection = this.residualMembers;
                if (collection != null) {
                    collection.remove(strMemberKey);
                }
                if (hasNewerItem(strMemberKey, presenceMessage)) {
                    return false;
                }
                this.members.put(strMemberKey, presenceMessage);
                return true;
            } catch (Throwable th4) {
                throw th4;
            }
        }

        public synchronized boolean remove(PresenceMessage presenceMessage) {
            String strMemberKey = presenceMessage.memberKey();
            if (hasNewerItem(strMemberKey, presenceMessage)) {
                return false;
            }
            PresenceMessage presenceMessageRemove = this.members.remove(strMemberKey);
            if (presenceMessageRemove != null) {
                if (presenceMessageRemove.action == PresenceMessage.Action.absent) {
                    return false;
                }
            }
            return true;
        }

        public synchronized void replaceMembersIfNeeded(String str) {
            Iterator<Map.Entry<String, PresenceMessage>> it = this.members.entrySet().iterator();
            while (it.hasNext()) {
                String key = it.next().getKey();
                if (!key.contains(str)) {
                    PresenceMessage presenceMessage = Presence.this.internalPresence.members.get(key);
                    presenceMessage.connectionId = str;
                    Presence.this.internalPresence.members.put(key, presenceMessage);
                }
            }
        }

        public synchronized void startSync() {
            Log.m104750v(Presence.TAG, "startSync(); channel = " + Presence.this.channel.name + "; syncInProgress = " + this.syncInProgress);
            if (!this.syncInProgress) {
                this.residualMembers = new HashSet(this.members.keySet());
                this.syncInProgress = true;
            }
        }

        public synchronized Collection<PresenceMessage> values() {
            try {
            } catch (AblyException | InterruptedException unused) {
                return null;
            }
            return values(false);
        }

        public synchronized void waitForSync() throws AblyException, InterruptedException {
            String str;
            int i14;
            boolean z14;
            while (Presence.this.channel.state == ChannelState.attaching) {
                try {
                    wait();
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            boolean z15 = false;
            if (Presence.this.channel.state == ChannelState.attached) {
                do {
                    z14 = !this.syncInProgress && Presence.this.syncComplete;
                    if (!z14) {
                        wait();
                    }
                } while (!z14);
                z15 = z14;
            }
            if (Presence.this.channel.state == ChannelState.suspended) {
                str = String.format(Locale.ROOT, "Channel %s: presence state is out of sync due to the channel being in a SUSPENDED state", Presence.this.channel.name);
                i14 = 91005;
            } else if (!z15) {
                str = String.format(Locale.ROOT, "Channel %s: cannot get presence state because channel is in invalid state", Presence.this.channel.name);
                i14 = 90001;
            }
            Log.m104750v(Presence.TAG, str);
            throw AblyException.fromErrorInfo(new ErrorInfo(str, i14));
        }

        public synchronized Collection<PresenceMessage> values(boolean z14) throws AblyException, InterruptedException {
            HashSet hashSet;
            try {
                hashSet = new HashSet();
                if (z14) {
                    waitForSync();
                }
                hashSet.addAll(this.members.values());
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    if (((PresenceMessage) it.next()).action == PresenceMessage.Action.absent) {
                        it.remove();
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
            return hashSet;
        }
    }

    public static class QueuedPresence {
        public CompletionListener listener;
        public PresenceMessage msg;

        public QueuedPresence(PresenceMessage presenceMessage, CompletionListener completionListener) {
            this.msg = presenceMessage;
            this.listener = completionListener;
        }
    }

    public Presence(Channel channel) {
        this.listeners = new Multicaster();
        this.presence = new PresenceMap();
        this.internalPresence = new PresenceMap();
        this.channel = channel;
    }

    private void broadcastPresence(PresenceMessage[] presenceMessageArr) {
        for (PresenceMessage presenceMessage : presenceMessageArr) {
            this.listeners.onPresenceMessage(presenceMessage);
            Multicaster multicaster = this.eventListeners.get(presenceMessage.action);
            if (multicaster != null) {
                multicaster.onPresenceMessage(presenceMessage);
            }
        }
    }

    private void endSyncAndEmitLeaves() {
        this.currentSyncChannelSerial = null;
        List<PresenceMessage> listEndSync = this.presence.endSync();
        for (PresenceMessage presenceMessage : listEndSync) {
            presenceMessage.action = PresenceMessage.Action.leave;
            presenceMessage.f133623id = null;
            presenceMessage.timestamp = System.currentTimeMillis();
        }
        broadcastPresence((PresenceMessage[]) listEndSync.toArray(new PresenceMessage[listEndSync.size()]));
        if (this.syncAsResultOfAttach) {
            this.syncAsResultOfAttach = false;
            for (PresenceMessage presenceMessage2 : this.internalPresence.values()) {
                if (this.presence.put(presenceMessage2)) {
                    final String str = presenceMessage2.clientId;
                    try {
                        PresenceMessage presenceMessage3 = new PresenceMessage();
                        presenceMessage3.clientId = presenceMessage2.clientId;
                        presenceMessage3.data = presenceMessage2.data;
                        presenceMessage3.action = PresenceMessage.Action.enter;
                        updatePresence(presenceMessage3, new CompletionListener() { // from class: io.ably.lib.realtime.Presence.1
                            @Override // io.ably.lib.realtime.CompletionListener
                            public void onError(ErrorInfo errorInfo) {
                                String str2 = String.format(Locale.ROOT, "Cannot automatically re-enter %s on channel %s (%s)", str, Presence.this.channel.name, errorInfo.message);
                                Log.m104746e(Presence.TAG, str2);
                                Presence.this.channel.emitUpdate(new ErrorInfo(str2, 91004), true);
                            }

                            @Override // io.ably.lib.realtime.CompletionListener
                            public void onSuccess() {
                            }
                        });
                    } catch (AblyException e14) {
                        String str2 = String.format(Locale.ROOT, "Cannot automatically re-enter %s on channel %s (%s)", str, this.channel.name, e14.errorInfo.message);
                        Log.m104746e(TAG, str2);
                        this.channel.emitUpdate(new ErrorInfo(str2, 91004), true);
                    }
                }
            }
            this.internalPresence.clear();
        }
    }

    private void failQueuedMessages(ErrorInfo errorInfo) {
        Log.m104750v(TAG, "failQueuedMessages()");
        Iterator<QueuedPresence> it = this.pendingPresence.iterator();
        while (it.hasNext()) {
            CompletionListener completionListener = it.next().listener;
            if (completionListener != null) {
                try {
                    completionListener.onError(errorInfo);
                } catch (Throwable th4) {
                    Log.m104747e(TAG, "failQueuedMessages(): Unexpected exception calling listener", th4);
                }
            }
        }
        this.pendingPresence.clear();
    }

    private BasePaginatedQuery.ResultRequest<PresenceMessage> historyImpl(Param[] paramArr) {
        try {
            Param[] paramArrReplacePlaceholderParams = ChannelBase.replacePlaceholderParams(this.channel, paramArr);
            Channel channel = this.channel;
            AblyRealtime ablyRealtime = channel.ably;
            HttpCore.BodyHandler<PresenceMessage> presenceResponseHandler = PresenceSerializer.getPresenceResponseHandler(channel.options);
            return new BasePaginatedQuery(ablyRealtime.http, this.channel.basePath + "/presence/history", HttpUtils.defaultAcceptHeaders(ablyRealtime.options.useBinaryProtocol), paramArrReplacePlaceholderParams, presenceResponseHandler).get();
        } catch (AblyException e14) {
            return new BasePaginatedQuery.ResultRequest.Failed(e14);
        }
    }

    private void implicitAttachOnSubscribe(CompletionListener completionListener) throws AblyException {
        Channel channel = this.channel;
        if (channel.state != ChannelState.failed) {
            channel.attach(completionListener);
        } else {
            String str = String.format(Locale.ROOT, "Channel %s: subscribe in FAILED channel state", channel.name);
            Log.m104750v(TAG, str);
            throw AblyException.fromErrorInfo(new ErrorInfo(str, 90001));
        }
    }

    private void sendQueuedMessages() {
        CompletionListener completionListener;
        Log.m104750v(TAG, "sendQueuedMessages()");
        AblyRealtime ablyRealtime = this.channel.ably;
        boolean z14 = ablyRealtime.options.queueMessages;
        ConnectionManager connectionManager = ablyRealtime.connection.connectionManager;
        int size = this.pendingPresence.size();
        if (size == 0) {
            return;
        }
        ProtocolMessage protocolMessage = new ProtocolMessage(ProtocolMessage.Action.presence, this.channel.name);
        Iterator<QueuedPresence> it = this.pendingPresence.iterator();
        PresenceMessage[] presenceMessageArr = new PresenceMessage[size];
        protocolMessage.presence = presenceMessageArr;
        int i14 = 0;
        if (size == 1) {
            QueuedPresence next = it.next();
            presenceMessageArr[0] = next.msg;
            completionListener = next.listener;
        } else {
            CompletionListener.Multicaster multicaster = new CompletionListener.Multicaster(new CompletionListener[0]);
            while (it.hasNext()) {
                QueuedPresence next2 = it.next();
                int i15 = i14 + 1;
                presenceMessageArr[i14] = next2.msg;
                CompletionListener completionListener2 = next2.listener;
                if (completionListener2 != null) {
                    multicaster.add(completionListener2);
                }
                i14 = i15;
            }
            boolean zIsEmpty = multicaster.isEmpty();
            completionListener = multicaster;
            if (zIsEmpty) {
                completionListener = null;
            }
        }
        this.pendingPresence.clear();
        try {
            connectionManager.send(protocolMessage, z14, completionListener);
        } catch (AblyException e14) {
            Log.m104747e(TAG, "sendQueuedMessages(): Unexpected exception sending message", e14);
            if (completionListener != null) {
                completionListener.onError(e14.errorInfo);
            }
        }
    }

    private void subscribeImpl(PresenceMessage.Action action, PresenceListener presenceListener) {
        Multicaster multicaster = this.eventListeners.get(action);
        if (multicaster == null) {
            multicaster = new Multicaster();
            this.eventListeners.put((EnumMap<PresenceMessage.Action, Multicaster>) action, (PresenceMessage.Action) multicaster);
        }
        multicaster.add(presenceListener);
    }

    private void unsubscribeImpl(PresenceMessage.Action action, PresenceListener presenceListener) {
        Multicaster multicaster = this.eventListeners.get(action);
        if (multicaster != null) {
            multicaster.remove(presenceListener);
            if (multicaster.isEmpty()) {
                this.eventListeners.remove(action);
            }
        }
    }

    public void addPendingPresence(PresenceMessage presenceMessage, CompletionListener completionListener) {
        synchronized (this.channel) {
            this.pendingPresence.add(new QueuedPresence(presenceMessage, completionListener));
        }
    }

    public void enter(Object obj, CompletionListener completionListener) throws AblyException {
        Log.m104750v(TAG, "enter(); channel = " + this.channel.name);
        updatePresence(new PresenceMessage(PresenceMessage.Action.enter, null, obj), completionListener);
    }

    public void enterClient(String str) throws AblyException {
        enterClient(str, null);
    }

    public synchronized PresenceMessage[] get(Param... paramArr) throws AblyException {
        Collection<PresenceMessage> collection;
        Channel channel = this.channel;
        if (channel.state == ChannelState.failed) {
            throw AblyException.fromErrorInfo(new ErrorInfo("channel operation failed (invalid channel state)", 90001));
        }
        channel.attach();
        try {
            collection = this.presence.get(paramArr);
        } catch (InterruptedException e14) {
            Log.m104750v(TAG, String.format(Locale.ROOT, "Channel %s: get() operation interrupted", this.channel.name));
            throw AblyException.fromThrowable(e14);
        }
        return (PresenceMessage[]) collection.toArray(new PresenceMessage[collection.size()]);
    }

    public PaginatedResult<PresenceMessage> history(Param[] paramArr) throws AblyException {
        return historyImpl(paramArr).sync();
    }

    public void historyAsync(Param[] paramArr, Callback<AsyncPaginatedResult<PresenceMessage>> callback) {
        historyImpl(paramArr).async(callback);
    }

    public void leave(Object obj, CompletionListener completionListener) throws AblyException {
        Log.m104750v(TAG, "leave(); channel = " + this.channel.name);
        updatePresence(new PresenceMessage(PresenceMessage.Action.leave, null, obj), completionListener);
    }

    public void leaveClient(String str) throws AblyException {
        leaveClient(str, null);
    }

    public void setAttached(boolean z14, String str) {
        if (z14) {
            this.internalPresence.replaceMembersIfNeeded(str);
        }
        this.presence.startSync();
        this.syncAsResultOfAttach = true;
        if (!z14) {
            endSyncAndEmitLeaves();
        }
        sendQueuedMessages();
    }

    public void setDetached(ErrorInfo errorInfo) {
        synchronized (this.presence) {
            this.presence.notifyAll();
        }
        failQueuedMessages(errorInfo);
        this.presence.clear();
        this.internalPresence.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c1 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setPresence(io.ably.lib.types.PresenceMessage[] r9, boolean r10, java.lang.String r11) {
        /*
            r8 = this;
            java.lang.String r0 = io.ably.lib.realtime.Presence.TAG
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "setPresence(); channel = "
            r1.append(r2)
            io.ably.lib.realtime.Channel r2 = r8.channel
            java.lang.String r2 = r2.name
            r1.append(r2)
            java.lang.String r2 = "; broadcast = "
            r1.append(r2)
            r1.append(r10)
            java.lang.String r2 = "; syncChannelSerial = "
            r1.append(r2)
            r1.append(r11)
            java.lang.String r1 = r1.toString()
            io.ably.lib.util.Log.m104750v(r0, r1)
            r0 = 0
            r1 = 1
            if (r11 == 0) goto L63
            r2 = 58
            int r2 = r11.indexOf(r2)
            if (r2 < 0) goto L3b
            java.lang.String r3 = r11.substring(r0, r2)
            goto L3c
        L3b:
            r3 = r11
        L3c:
            io.ably.lib.realtime.Presence$PresenceMap r4 = r8.presence
            boolean r4 = io.ably.lib.realtime.Presence.PresenceMap.access$200(r4)
            if (r4 == 0) goto L51
            java.lang.String r4 = r8.currentSyncChannelSerial
            if (r4 == 0) goto L51
            boolean r4 = r4.equals(r3)
            if (r4 != 0) goto L51
            r8.endSyncAndEmitLeaves()
        L51:
            java.lang.String r2 = r11.substring(r2)
            int r4 = r2.length()
            if (r4 <= r1) goto L64
            io.ably.lib.realtime.Presence$PresenceMap r4 = r8.presence
            r4.startSync()
            r8.currentSyncChannelSerial = r3
            goto L64
        L63:
            r2 = 0
        L64:
            int r3 = r9.length
        L65:
            if (r0 >= r3) goto Lc4
            r4 = r9[r0]
            java.lang.String r5 = r4.connectionId
            io.ably.lib.realtime.Channel r6 = r8.channel
            io.ably.lib.realtime.AblyRealtime r6 = r6.ably
            io.ably.lib.realtime.Connection r6 = r6.connection
            java.lang.String r6 = r6.f133614id
            boolean r5 = r5.equals(r6)
            int[] r6 = io.ably.lib.realtime.Presence.C350942.$SwitchMap$io$ably$lib$types$PresenceMessage$Action
            io.ably.lib.types.PresenceMessage$Action r7 = r4.action
            int r7 = r7.ordinal()
            r6 = r6[r7]
            if (r6 == r1) goto L9f
            r7 = 2
            if (r6 == r7) goto L9f
            r7 = 3
            if (r6 == r7) goto L9d
            r7 = 4
            if (r6 == r7) goto L8e
            r6 = r10
            goto Lb8
        L8e:
            io.ably.lib.realtime.Presence$PresenceMap r6 = r8.presence
            boolean r6 = r6.remove(r4)
            r6 = r6 & r10
            if (r5 == 0) goto Lb8
            io.ably.lib.realtime.Presence$PresenceMap r5 = r8.internalPresence
            r5.remove(r4)
            goto Lb8
        L9d:
            r6 = r4
            goto La9
        L9f:
            java.lang.Object r6 = r4.clone()
            io.ably.lib.types.PresenceMessage r6 = (io.ably.lib.types.PresenceMessage) r6
            io.ably.lib.types.PresenceMessage$Action r7 = io.ably.lib.types.PresenceMessage.Action.present
            r6.action = r7
        La9:
            io.ably.lib.realtime.Presence$PresenceMap r7 = r8.presence
            boolean r7 = r7.put(r6)
            r7 = r7 & r10
            if (r5 == 0) goto Lb7
            io.ably.lib.realtime.Presence$PresenceMap r5 = r8.internalPresence
            r5.put(r6)
        Lb7:
            r6 = r7
        Lb8:
            if (r6 == 0) goto Lc1
            io.ably.lib.types.PresenceMessage[] r4 = new io.ably.lib.types.PresenceMessage[]{r4}
            r8.broadcastPresence(r4)
        Lc1:
            int r0 = r0 + 1
            goto L65
        Lc4:
            if (r11 == 0) goto Lce
            int r9 = r2.length()
            if (r9 > r1) goto Lcd
            goto Lce
        Lcd:
            return
        Lce:
            r8.endSyncAndEmitLeaves()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ably.lib.realtime.Presence.setPresence(io.ably.lib.types.PresenceMessage[], boolean, java.lang.String):void");
    }

    public void setSuspended(ErrorInfo errorInfo) {
        synchronized (this.presence) {
            this.presence.notifyAll();
        }
        failQueuedMessages(errorInfo);
    }

    public void subscribe(PresenceListener presenceListener, CompletionListener completionListener) throws AblyException {
        implicitAttachOnSubscribe(completionListener);
        this.listeners.add(presenceListener);
    }

    public void unsubscribe(PresenceListener presenceListener) {
        this.listeners.remove(presenceListener);
        Iterator<Multicaster> it = this.eventListeners.values().iterator();
        while (it.hasNext()) {
            it.next().remove(presenceListener);
        }
    }

    public void update(Object obj, CompletionListener completionListener) throws AblyException {
        Log.m104750v(TAG, "update(); channel = " + this.channel.name);
        updatePresence(new PresenceMessage(PresenceMessage.Action.update, null, obj), completionListener);
    }

    public void updateClient(String str) throws AblyException {
        updateClient(str, null);
    }

    public void updatePresence(PresenceMessage presenceMessage, CompletionListener completionListener) throws AblyException {
        Log.m104750v(TAG, "updatePresence(); channel = " + this.channel.name);
        AblyRealtime ablyRealtime = this.channel.ably;
        try {
            ablyRealtime.auth.checkClientId(presenceMessage, false, ablyRealtime.connection.state == ConnectionState.connected);
            presenceMessage.encode(null);
            synchronized (this.channel) {
                try {
                    int i14 = C350942.$SwitchMap$io$ably$lib$realtime$ChannelState[this.channel.state.ordinal()];
                    if (i14 == 1) {
                        this.channel.attach();
                    } else if (i14 != 2) {
                        if (i14 != 3) {
                            throw AblyException.fromErrorInfo(new ErrorInfo("Unable to enter presence channel in detached or failed state", 400, 91001));
                        }
                        ProtocolMessage protocolMessage = new ProtocolMessage(ProtocolMessage.Action.presence, this.channel.name);
                        protocolMessage.presence = new PresenceMessage[]{presenceMessage};
                        ablyRealtime.connection.connectionManager.send(protocolMessage, ablyRealtime.options.queueMessages, completionListener);
                    }
                    this.pendingPresence.add(new QueuedPresence(presenceMessage, completionListener));
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        } catch (AblyException e14) {
            if (completionListener != null) {
                completionListener.onError(e14.errorInfo);
            }
        }
    }

    public void enterClient(String str, Object obj) throws AblyException {
        enterClient(str, obj, null);
    }

    public void leaveClient(String str, Object obj) throws AblyException {
        leaveClient(str, obj, null);
    }

    public void updateClient(String str, Object obj) throws AblyException {
        updateClient(str, obj, null);
    }

    public void enterClient(String str, Object obj, CompletionListener completionListener) throws AblyException {
        if (str == null) {
            String str2 = String.format(Locale.ROOT, "Channel %s: unable to enter presence channel (null clientId specified)", this.channel.name);
            Log.m104750v(TAG, str2);
            if (completionListener != null) {
                completionListener.onError(new ErrorInfo(str2, 40000));
                return;
            }
        }
        Log.m104750v(TAG, "enterClient(); channel = " + this.channel.name + "; clientId = " + str);
        updatePresence(new PresenceMessage(PresenceMessage.Action.enter, str, obj), completionListener);
    }

    public void leave(CompletionListener completionListener) throws AblyException {
        leave(null, completionListener);
    }

    public void leaveClient(String str, Object obj, CompletionListener completionListener) throws AblyException {
        if (str == null) {
            String str2 = String.format(Locale.ROOT, "Channel %s: unable to leave presence channel (null clientId specified)", this.channel.name);
            Log.m104750v(TAG, str2);
            if (completionListener != null) {
                completionListener.onError(new ErrorInfo(str2, 40000));
                return;
            }
        }
        Log.m104750v(TAG, "leaveClient(); channel = " + this.channel.name + "; clientId = " + str);
        updatePresence(new PresenceMessage(PresenceMessage.Action.leave, str, obj), completionListener);
    }

    public void subscribe(PresenceListener presenceListener) throws AblyException {
        subscribe(presenceListener, (CompletionListener) null);
    }

    public void updateClient(String str, Object obj, CompletionListener completionListener) throws AblyException {
        if (str == null) {
            String str2 = String.format(Locale.ROOT, "Channel %s: unable to update presence channel (null clientId specified)", this.channel.name);
            Log.m104750v(TAG, str2);
            if (completionListener != null) {
                completionListener.onError(new ErrorInfo(str2, 40000));
                return;
            }
        }
        Log.m104750v(TAG, "updateClient(); channel = " + this.channel.name + "; clientId = " + str);
        updatePresence(new PresenceMessage(PresenceMessage.Action.update, str, obj), completionListener);
    }

    public void subscribe(PresenceMessage.Action action, PresenceListener presenceListener, CompletionListener completionListener) throws AblyException {
        implicitAttachOnSubscribe(completionListener);
        subscribeImpl(action, presenceListener);
    }

    public void unsubscribe(PresenceMessage.Action action, PresenceListener presenceListener) {
        unsubscribeImpl(action, presenceListener);
    }

    public void unsubscribe(EnumSet<PresenceMessage.Action> enumSet, PresenceListener presenceListener) {
        Iterator<PresenceMessage.Action> it = enumSet.iterator();
        while (it.hasNext()) {
            unsubscribeImpl(it.next(), presenceListener);
        }
    }

    public void subscribe(PresenceMessage.Action action, PresenceListener presenceListener) throws AblyException {
        subscribe(action, presenceListener, (CompletionListener) null);
    }

    public void subscribe(EnumSet<PresenceMessage.Action> enumSet, PresenceListener presenceListener, CompletionListener completionListener) throws AblyException {
        implicitAttachOnSubscribe(completionListener);
        Iterator<PresenceMessage.Action> it = enumSet.iterator();
        while (it.hasNext()) {
            subscribeImpl(it.next(), presenceListener);
        }
    }

    public void unsubscribe() {
        this.listeners.clear();
        this.eventListeners.clear();
    }

    public synchronized PresenceMessage[] get(boolean z14) throws AblyException {
        return get(new Param(GET_WAITFORSYNC, String.valueOf(z14)));
    }

    public synchronized PresenceMessage[] get(String str, boolean z14) throws AblyException {
        return get(new Param(GET_WAITFORSYNC, String.valueOf(z14)), new Param(GET_CLIENTID, str));
    }

    public void subscribe(EnumSet<PresenceMessage.Action> enumSet, PresenceListener presenceListener) throws AblyException {
        subscribe(enumSet, presenceListener, (CompletionListener) null);
    }
}
