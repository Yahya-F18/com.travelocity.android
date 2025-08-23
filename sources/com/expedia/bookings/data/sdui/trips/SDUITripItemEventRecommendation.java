package com.expedia.bookings.data.sdui.trips;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66281s2;
import rw3.C66302x2;

/* compiled from: SDUITripItemEventRecommendation.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002&%B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J(\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0016J\u0010\u0010\u001b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u0016R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b$\u0010\u0016¨\u0006'"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripItemEventRecommendation;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsComposableElement;", "", "tripItemId", "tripViewId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripItemEventRecommendation;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/data/sdui/trips/SDUITripItemEventRecommendation;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTripItemId", "getTripViewId", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUITripItemEventRecommendation implements SDUITripsComposableElement {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final String tripItemId;
    private final String tripViewId;

    /* compiled from: SDUITripItemEventRecommendation.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripItemEventRecommendation$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripItemEventRecommendation;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUITripItemEventRecommendation> serializer() {
            return SDUITripItemEventRecommendation$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUITripItemEventRecommendation(int i14, String str, String str2, C66281s2 c66281s2) {
        if (3 != (i14 & 3)) {
            C66206d2.m207664a(i14, 3, SDUITripItemEventRecommendation$$serializer.INSTANCE.getDescriptor());
        }
        this.tripItemId = str;
        this.tripViewId = str2;
    }

    public static /* synthetic */ SDUITripItemEventRecommendation copy$default(SDUITripItemEventRecommendation sDUITripItemEventRecommendation, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUITripItemEventRecommendation.tripItemId;
        }
        if ((i14 & 2) != 0) {
            str2 = sDUITripItemEventRecommendation.tripViewId;
        }
        return sDUITripItemEventRecommendation.copy(str, str2);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUITripItemEventRecommendation self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        C66302x2 c66302x2 = C66302x2.f265857a;
        output.mo196987z(serialDesc, 0, c66302x2, self.tripItemId);
        output.mo196987z(serialDesc, 1, c66302x2, self.tripViewId);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTripItemId() {
        return this.tripItemId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTripViewId() {
        return this.tripViewId;
    }

    @NotNull
    public final SDUITripItemEventRecommendation copy(String tripItemId, String tripViewId) {
        return new SDUITripItemEventRecommendation(tripItemId, tripViewId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUITripItemEventRecommendation)) {
            return false;
        }
        SDUITripItemEventRecommendation sDUITripItemEventRecommendation = (SDUITripItemEventRecommendation) other;
        return Intrinsics.m123810e(this.tripItemId, sDUITripItemEventRecommendation.tripItemId) && Intrinsics.m123810e(this.tripViewId, sDUITripItemEventRecommendation.tripViewId);
    }

    public final String getTripItemId() {
        return this.tripItemId;
    }

    public final String getTripViewId() {
        return this.tripViewId;
    }

    public int hashCode() {
        String str = this.tripItemId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.tripViewId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUITripItemEventRecommendation(tripItemId=" + this.tripItemId + ", tripViewId=" + this.tripViewId + ")";
    }

    public SDUITripItemEventRecommendation(String str, String str2) {
        this.tripItemId = str;
        this.tripViewId = str2;
    }
}
