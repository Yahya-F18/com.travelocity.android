package io.ably.lib.realtime;

import io.ably.lib.realtime.ChannelBase;
import io.ably.lib.types.AblyException;
import io.ably.lib.types.ChannelOptions;

/* loaded from: classes11.dex */
public class Channel extends ChannelBase {

    public interface MessageListener extends ChannelBase.MessageListener {
    }

    public Channel(AblyRealtime ablyRealtime, String str, ChannelOptions channelOptions) throws AblyException {
        super(ablyRealtime, str, channelOptions);
    }
}
