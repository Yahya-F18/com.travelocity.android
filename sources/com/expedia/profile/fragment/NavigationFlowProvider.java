package com.expedia.profile.fragment;

import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import com.expedia.bookings.androidcommon.dagger.ActivityScope;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.profile.utils.ProfileNavigation;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: NavigationFlowProvider.kt */
@ActivityScope
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/profile/fragment/NavigationFlowProvider;", "", "<init>", "()V", "Law3/d0;", "Lcom/expedia/profile/utils/ProfileNavigation;", CancelUrlParams.flow, "Law3/d0;", "getFlow", "()Law3/d0;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class NavigationFlowProvider {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5595d0<ProfileNavigation> flow = C5609k0.m25715b(0, 0, null, 7, null);

    @NotNull
    public final InterfaceC5595d0<ProfileNavigation> getFlow() {
        return this.flow;
    }
}
