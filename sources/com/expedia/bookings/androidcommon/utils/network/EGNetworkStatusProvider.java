package com.expedia.bookings.androidcommon.utils.network;

import aw3.InterfaceC5605i0;
import aw3.InterfaceC5625s0;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGNetworkStatusProvider.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\t¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/network/EGNetworkStatusProvider;", "", "Law3/s0;", "", "isOnline", "()Law3/s0;", "Law3/i0;", "", "getOnNetworkAvailable", "()Law3/i0;", "onNetworkAvailable", "getOnNetworkLost", "onNetworkLost", "getOnNetworkUnavailable", "onNetworkUnavailable", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface EGNetworkStatusProvider {
    @NotNull
    InterfaceC5605i0<Unit> getOnNetworkAvailable();

    @NotNull
    InterfaceC5605i0<Unit> getOnNetworkLost();

    @NotNull
    InterfaceC5605i0<Unit> getOnNetworkUnavailable();

    @NotNull
    InterfaceC5625s0<Boolean> isOnline();
}
