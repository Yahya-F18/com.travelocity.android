package com.expedia.trips.provider;

import aw3.InterfaceC5605i0;
import com.expedia.bookings.androidcommon.socialshare.StateShareParams;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import ma.AbstractC46506w0;
import md0.zl2;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripInviteProvider.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JJ\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004H¦@¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH&¢\u0006\u0004\b\u000f\u0010\u0003J\u0019\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/trips/provider/TripInviteProvider;", "", "<init>", "()V", "", "tripId", "filter", "Lma/w0;", "Lmd0/zl2;", "location", "pageName", "customerPlacementId", "", "createTripInvite", "(Ljava/lang/String;Ljava/lang/String;Lma/w0;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onClear", "error", "logErrorToTelemetry", "(Ljava/lang/String;)V", "Law3/i0;", "Lcom/expedia/bookings/androidcommon/socialshare/StateShareParams;", "getTripsShareData", "()Law3/i0;", "tripsShareData", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public abstract class TripInviteProvider {
    public static final int $stable = 0;

    public static /* synthetic */ Object createTripInvite$default(TripInviteProvider tripInviteProvider, String str, String str2, AbstractC46506w0 abstractC46506w0, String str3, String str4, Continuation continuation, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createTripInvite");
        }
        if ((i14 & 8) != 0) {
            str3 = null;
        }
        if ((i14 & 16) != 0) {
            str4 = null;
        }
        return tripInviteProvider.createTripInvite(str, str2, abstractC46506w0, str3, str4, continuation);
    }

    public abstract Object createTripInvite(@NotNull String str, String str2, @NotNull AbstractC46506w0<? extends zl2> abstractC46506w0, String str3, String str4, @NotNull Continuation<? super Unit> continuation);

    @NotNull
    public abstract InterfaceC5605i0<StateShareParams> getTripsShareData();

    public abstract void logErrorToTelemetry(String error);

    public abstract void onClear();
}
