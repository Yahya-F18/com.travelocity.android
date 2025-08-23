package io.ably.lib.realtime;

import io.ably.lib.types.ErrorInfo;
import java.util.Iterator;

/* loaded from: classes11.dex */
public interface ChannelStateListener {

    public static class Filter implements ChannelStateListener {
        ChannelStateListener listener;
        ChannelState state;

        public Filter(ChannelState channelState, ChannelStateListener channelStateListener) {
            this.state = channelState;
            this.listener = channelStateListener;
        }

        @Override // io.ably.lib.realtime.ChannelStateListener
        public void onChannelStateChanged(ChannelStateChange channelStateChange) {
            if (channelStateChange.current == this.state) {
                this.listener.onChannelStateChanged(channelStateChange);
            }
        }
    }

    public static class Multicaster extends io.ably.lib.util.Multicaster<ChannelStateListener> implements ChannelStateListener {
        public Multicaster() {
            super(new ChannelStateListener[0]);
        }

        @Override // io.ably.lib.realtime.ChannelStateListener
        public void onChannelStateChanged(ChannelStateChange channelStateChange) {
            Iterator<ChannelStateListener> it = getMembers().iterator();
            while (it.hasNext()) {
                try {
                    it.next().onChannelStateChanged(channelStateChange);
                } catch (Throwable unused) {
                }
            }
        }
    }

    void onChannelStateChanged(ChannelStateChange channelStateChange);

    public static class ChannelStateChange {
        public final ChannelState current;
        public final ChannelEvent event;
        public final ChannelState previous;
        public final ErrorInfo reason;
        public final boolean resumed;

        public ChannelStateChange(ChannelState channelState, ChannelState channelState2, ErrorInfo errorInfo, boolean z14) {
            this.event = channelState.getChannelEvent();
            this.current = channelState;
            this.previous = channelState2;
            this.reason = errorInfo;
            this.resumed = z14;
        }

        public static ChannelStateChange createUpdateEvent(ErrorInfo errorInfo, boolean z14) {
            return new ChannelStateChange(errorInfo, z14);
        }

        private ChannelStateChange(ErrorInfo errorInfo, boolean z14) {
            this.event = ChannelEvent.update;
            ChannelState channelState = ChannelState.attached;
            this.previous = channelState;
            this.current = channelState;
            this.reason = errorInfo;
            this.resumed = z14;
        }
    }
}
