package com.expedia.bookings.utils.networklogging;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.EventListener;
import org.jetbrains.annotations.NotNull;

/* compiled from: NetworkCallLoggingEventListenerFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/utils/networklogging/NetworkCallLoggingEventListenerFactory;", "Lokhttp3/EventListener$Factory;", "networkCallLoggingUtils", "Lcom/expedia/bookings/utils/networklogging/NetworkCallLoggingUtils;", "<init>", "(Lcom/expedia/bookings/utils/networklogging/NetworkCallLoggingUtils;)V", "create", "Lokhttp3/EventListener;", "call", "Lokhttp3/Call;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class NetworkCallLoggingEventListenerFactory implements EventListener.Factory {
    public static final int $stable = 8;

    @NotNull
    private final NetworkCallLoggingUtils networkCallLoggingUtils;

    public NetworkCallLoggingEventListenerFactory(@NotNull NetworkCallLoggingUtils networkCallLoggingUtils) {
        Intrinsics.checkNotNullParameter(networkCallLoggingUtils, "networkCallLoggingUtils");
        this.networkCallLoggingUtils = networkCallLoggingUtils;
    }

    @Override // okhttp3.EventListener.Factory
    @NotNull
    public EventListener create(@NotNull Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        return this.networkCallLoggingUtils.getEventListenerForCall(call);
    }
}
