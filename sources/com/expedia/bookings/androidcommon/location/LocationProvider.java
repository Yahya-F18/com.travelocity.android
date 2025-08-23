package com.expedia.bookings.androidcommon.location;

import android.location.Location;
import aw3.InterfaceC5625s0;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: LocationProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H¦@¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H¦@¢\u0006\u0004\b\u0007\u0010\u0005R\u001c\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/location/LocationProvider;", "", "Lkotlin/Result;", "Landroid/location/Location;", "fetchLastLocation-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchLastLocation", "getCurrentLocation-IoAF18A", "getCurrentLocation", "Law3/s0;", "getLastLocation", "()Law3/s0;", "lastLocation", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface LocationProvider {
    /* renamed from: fetchLastLocation-IoAF18A, reason: not valid java name */
    Object mo279861fetchLastLocationIoAF18A(@NotNull Continuation<? super Result<? extends Location>> continuation);

    /* renamed from: getCurrentLocation-IoAF18A, reason: not valid java name */
    Object mo279862getCurrentLocationIoAF18A(@NotNull Continuation<? super Result<? extends Location>> continuation);

    @NotNull
    InterfaceC5625s0<Location> getLastLocation();
}
