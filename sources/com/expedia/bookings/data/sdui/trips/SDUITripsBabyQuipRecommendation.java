package com.expedia.bookings.data.sdui.trips;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.z04;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66234j0;
import rw3.C66281s2;
import rw3.C66302x2;

/* compiled from: SDUITripsBabyQuipRecommendation.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002,+B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ2\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0018J\u0010\u0010\u001f\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u0018R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010&\u001a\u0004\b(\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b*\u0010\u001b¨\u0006-"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsBabyQuipRecommendation;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsComposableElement;", "", "tripEncodedItemId", "tripViewId", "Lmd0/z04;", "tripsScreen", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/z04;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lmd0/z04;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsBabyQuipRecommendation;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lmd0/z04;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lmd0/z04;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsBabyQuipRecommendation;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTripEncodedItemId", "getTripViewId", "Lmd0/z04;", "getTripsScreen", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUITripsBabyQuipRecommendation implements SDUITripsComposableElement {
    private final String tripEncodedItemId;
    private final String tripViewId;

    @NotNull
    private final z04 tripsScreen;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {null, null, C66234j0.m207739b("com.bex.graphqlmodels.type.TripsScreen", z04.values())};

    /* compiled from: SDUITripsBabyQuipRecommendation.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsBabyQuipRecommendation$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsBabyQuipRecommendation;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUITripsBabyQuipRecommendation> serializer() {
            return SDUITripsBabyQuipRecommendation$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUITripsBabyQuipRecommendation(int i14, String str, String str2, z04 z04Var, C66281s2 c66281s2) {
        if (7 != (i14 & 7)) {
            C66206d2.m207664a(i14, 7, SDUITripsBabyQuipRecommendation$$serializer.INSTANCE.getDescriptor());
        }
        this.tripEncodedItemId = str;
        this.tripViewId = str2;
        this.tripsScreen = z04Var;
    }

    public static /* synthetic */ SDUITripsBabyQuipRecommendation copy$default(SDUITripsBabyQuipRecommendation sDUITripsBabyQuipRecommendation, String str, String str2, z04 z04Var, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUITripsBabyQuipRecommendation.tripEncodedItemId;
        }
        if ((i14 & 2) != 0) {
            str2 = sDUITripsBabyQuipRecommendation.tripViewId;
        }
        if ((i14 & 4) != 0) {
            z04Var = sDUITripsBabyQuipRecommendation.tripsScreen;
        }
        return sDUITripsBabyQuipRecommendation.copy(str, str2, z04Var);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUITripsBabyQuipRecommendation self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        C66302x2 c66302x2 = C66302x2.f265857a;
        output.mo196987z(serialDesc, 0, c66302x2, self.tripEncodedItemId);
        output.mo196987z(serialDesc, 1, c66302x2, self.tripViewId);
        output.mo196976o(serialDesc, 2, interfaceC56343dArr[2], self.tripsScreen);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTripEncodedItemId() {
        return this.tripEncodedItemId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTripViewId() {
        return this.tripViewId;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final z04 getTripsScreen() {
        return this.tripsScreen;
    }

    @NotNull
    public final SDUITripsBabyQuipRecommendation copy(String tripEncodedItemId, String tripViewId, @NotNull z04 tripsScreen) {
        Intrinsics.checkNotNullParameter(tripsScreen, "tripsScreen");
        return new SDUITripsBabyQuipRecommendation(tripEncodedItemId, tripViewId, tripsScreen);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUITripsBabyQuipRecommendation)) {
            return false;
        }
        SDUITripsBabyQuipRecommendation sDUITripsBabyQuipRecommendation = (SDUITripsBabyQuipRecommendation) other;
        return Intrinsics.m123810e(this.tripEncodedItemId, sDUITripsBabyQuipRecommendation.tripEncodedItemId) && Intrinsics.m123810e(this.tripViewId, sDUITripsBabyQuipRecommendation.tripViewId) && this.tripsScreen == sDUITripsBabyQuipRecommendation.tripsScreen;
    }

    public final String getTripEncodedItemId() {
        return this.tripEncodedItemId;
    }

    public final String getTripViewId() {
        return this.tripViewId;
    }

    @NotNull
    public final z04 getTripsScreen() {
        return this.tripsScreen;
    }

    public int hashCode() {
        String str = this.tripEncodedItemId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.tripViewId;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.tripsScreen.hashCode();
    }

    @NotNull
    public String toString() {
        return "SDUITripsBabyQuipRecommendation(tripEncodedItemId=" + this.tripEncodedItemId + ", tripViewId=" + this.tripViewId + ", tripsScreen=" + this.tripsScreen + ")";
    }

    public SDUITripsBabyQuipRecommendation(String str, String str2, @NotNull z04 tripsScreen) {
        Intrinsics.checkNotNullParameter(tripsScreen, "tripsScreen");
        this.tripEncodedItemId = str;
        this.tripViewId = str2;
        this.tripsScreen = tripsScreen;
    }
}
