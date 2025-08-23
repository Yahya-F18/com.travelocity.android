package com.expedia.bookings.sdui.bottomSheet;

import aw3.InterfaceC5605i0;
import com.expedia.bookings.androidcommon.socialshare.StateShareParams;
import com.expedia.trips.provider.TripInviteProvider;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsInviteActionHandler.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J(\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/sdui/bottomSheet/TripsInviteActionHandler;", "", "Lcom/expedia/trips/provider/TripInviteProvider;", "tripInviteProvider", "<init>", "(Lcom/expedia/trips/provider/TripInviteProvider;)V", "", "tripId", "pageName", "customerPlacementId", "", "callCreateTripInvite", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/trips/provider/TripInviteProvider;", "getTripInviteProvider", "()Lcom/expedia/trips/provider/TripInviteProvider;", "Law3/i0;", "Lcom/expedia/bookings/androidcommon/socialshare/StateShareParams;", "tripInviteShareData", "Law3/i0;", "getTripInviteShareData", "()Law3/i0;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public class TripsInviteActionHandler {
    public static final int $stable = 8;

    @NotNull
    private final TripInviteProvider tripInviteProvider;

    @NotNull
    private final InterfaceC5605i0<StateShareParams> tripInviteShareData;

    public TripsInviteActionHandler(@NotNull TripInviteProvider tripInviteProvider) {
        Intrinsics.checkNotNullParameter(tripInviteProvider, "tripInviteProvider");
        this.tripInviteProvider = tripInviteProvider;
        this.tripInviteShareData = tripInviteProvider.getTripsShareData();
    }

    public final Object callCreateTripInvite(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Continuation<? super Unit> continuation) {
        Object objCreateTripInvite = this.tripInviteProvider.createTripInvite(str, null, AbstractC46506w0.INSTANCE.m146518b(null), str2, str3, continuation);
        return objCreateTripInvite == C23268a.m68194g() ? objCreateTripInvite : Unit.f159932a;
    }

    @NotNull
    public final TripInviteProvider getTripInviteProvider() {
        return this.tripInviteProvider;
    }

    @NotNull
    public InterfaceC5605i0<StateShareParams> getTripInviteShareData() {
        return this.tripInviteShareData;
    }
}
