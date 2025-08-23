package com.expedia.profile.utils;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import com.expedia.bookings.androidcommon.dagger.ActivityScope;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ScreenLoaderFlowProvider.kt */
@ActivityScope
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/profile/utils/ScreenLoaderFlowProviderImpl;", "Lcom/expedia/profile/utils/ScreenLoaderFlowProvider;", "<init>", "()V", "Law3/e0;", "", CancelUrlParams.flow, "Law3/e0;", "getFlow", "()Law3/e0;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ScreenLoaderFlowProviderImpl implements ScreenLoaderFlowProvider {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<Boolean> flow = C5629u0.m25784a(Boolean.FALSE);

    @Override // com.expedia.profile.utils.ScreenLoaderFlowProvider
    @NotNull
    public InterfaceC5597e0<Boolean> getFlow() {
        return this.flow;
    }
}
