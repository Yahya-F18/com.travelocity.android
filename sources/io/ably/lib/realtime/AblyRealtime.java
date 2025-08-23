package io.ably.lib.realtime;

import io.ably.lib.realtime.ConnectionStateListener;
import io.ably.lib.rest.AblyRest;
import io.ably.lib.rest.Auth;
import io.ably.lib.transport.ConnectionManager;
import io.ably.lib.types.AblyException;
import io.ably.lib.types.ChannelOptions;
import io.ably.lib.types.ClientOptions;
import io.ably.lib.types.ErrorInfo;
import io.ably.lib.types.ProtocolMessage;
import io.ably.lib.types.ReadOnlyMap;
import io.ably.lib.util.InternalMap;
import io.ably.lib.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public class AblyRealtime extends AblyRest {
    private static final String TAG = "io.ably.lib.realtime.AblyRealtime";
    public final Channels channels;
    public final Connection connection;

    public interface Channels extends ReadOnlyMap<String, Channel> {
        Channel get(String str);

        Channel get(String str, ChannelOptions channelOptions) throws AblyException;

        void release(String str);
    }

    public class InternalChannels extends InternalMap<String, Channel> implements Channels, ConnectionManager.Channels {
        private InternalChannels() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clear() {
            this.map.clear();
        }

        @Override // io.ably.lib.realtime.AblyRealtime.Channels
        public Channel get(String str) {
            try {
                return get(str, null);
            } catch (AblyException unused) {
                return null;
            }
        }

        @Override // io.ably.lib.transport.ConnectionManager.Channels
        public void onMessage(ProtocolMessage protocolMessage) {
            Channel channel;
            String str = protocolMessage.channel;
            synchronized (this) {
                try {
                    channel = AblyRealtime.this.channels.containsKey(str) ? AblyRealtime.this.channels.get(str) : null;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            if (channel == null) {
                Log.m104746e(AblyRealtime.TAG, "Received channel message for non-existent channel");
            } else {
                channel.onChannelMessage(protocolMessage);
            }
        }

        @Override // io.ably.lib.realtime.AblyRealtime.Channels
        public void release(String str) {
            Channel channel = (Channel) this.map.remove(str);
            if (channel != null) {
                try {
                    channel.detach();
                } catch (AblyException e14) {
                    Log.m104747e(AblyRealtime.TAG, "Unexpected exception detaching channel; channelName = " + str, e14);
                }
            }
        }

        @Override // io.ably.lib.transport.ConnectionManager.Channels
        public void suspendAll(ErrorInfo errorInfo, boolean z14) {
            Iterator it = this.map.entrySet().iterator();
            while (it.hasNext()) {
                ((Channel) ((Map.Entry) it.next()).getValue()).setSuspended(errorInfo, z14);
            }
        }

        @Override // io.ably.lib.transport.ConnectionManager.Channels
        public void transferToChannels(List<ConnectionManager.QueuedMessage> list) {
            HashMap map = new HashMap();
            for (ConnectionManager.QueuedMessage queuedMessage : list) {
                String str = queuedMessage.msg.channel;
                if (!map.containsKey(str)) {
                    map.put(str, new ArrayList());
                }
                ((List) map.get(str)).add(queuedMessage);
            }
            Iterator it = this.map.entrySet().iterator();
            while (it.hasNext()) {
                Channel channel = (Channel) ((Map.Entry) it.next()).getValue();
                ChannelState channelState = channel.state;
                if (channelState == ChannelState.attaching || channelState == ChannelState.attached || channelState == ChannelState.suspended) {
                    Log.m104744d(AblyRealtime.TAG, "reAttach(); channel = " + channel.name);
                    if (map.containsKey(channel.name)) {
                        channel.transferQueuedPresenceMessages((List) map.get(channel.name));
                    } else {
                        channel.transferQueuedPresenceMessages(null);
                    }
                }
            }
        }

        @Override // io.ably.lib.realtime.AblyRealtime.Channels
        public Channel get(String str, ChannelOptions channelOptions) throws AblyException {
            Channel channel = new Channel(AblyRealtime.this, str, channelOptions);
            Channel channel2 = (Channel) this.map.putIfAbsent(str, channel);
            if (channel2 == null) {
                return channel;
            }
            if (channelOptions == null) {
                return channel2;
            }
            if (channel2.shouldReattachToSetOptions(channelOptions)) {
                throw AblyException.fromErrorInfo(new ErrorInfo("Channels.get() cannot be used to set channel options that would cause the channel to reattach. Please, use Channel.setOptions() instead.", 40000, 400));
            }
            channel2.setOptions(channelOptions);
            return channel2;
        }
    }

    public AblyRealtime(String str) throws AblyException {
        this(new ClientOptions(str));
    }

    @Override // io.ably.lib.rest.AblyBase, java.lang.AutoCloseable
    public void close() {
        try {
            super.close();
        } catch (Exception e14) {
            Log.m104747e(TAG, "There was an exception releasing client instance base resources.", e14);
        }
        this.connection.close();
    }

    public void connect() {
        this.connection.connect();
    }

    @Override // io.ably.lib.rest.AblyBase
    public void onAuthError(ErrorInfo errorInfo) {
        this.connection.connectionManager.onAuthError(errorInfo);
    }

    @Override // io.ably.lib.rest.AblyBase
    public void onAuthUpdated(String str, boolean z14) throws AblyException {
        this.connection.connectionManager.onAuthUpdated(str, z14);
    }

    @Override // io.ably.lib.rest.AblyBase
    public void onAuthUpdatedAsync(String str, Auth.AuthUpdateResult authUpdateResult) {
        this.connection.connectionManager.onAuthUpdatedAsync(str, authUpdateResult);
    }

    public AblyRealtime(ClientOptions clientOptions) throws AblyException {
        super(clientOptions);
        final InternalChannels internalChannels = new InternalChannels();
        this.channels = internalChannels;
        Connection connection = new Connection(this, internalChannels, this.platformAgentProvider);
        this.connection = connection;
        connection.m104743on((Connection) ConnectionEvent.closed, (ConnectionEvent) new ConnectionStateListener() { // from class: io.ably.lib.realtime.AblyRealtime.1
            @Override // io.ably.lib.realtime.ConnectionStateListener
            public void onConnectionStateChanged(ConnectionStateListener.ConnectionStateChange connectionStateChange) {
                internalChannels.clear();
            }
        });
        if (clientOptions.autoConnect) {
            connection.connect();
        }
    }
}
