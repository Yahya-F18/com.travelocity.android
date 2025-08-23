package p714wr;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsClientActionFragment.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0018B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0018\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lwr/j5;", "Lma/m0;", "", "__typename", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lwr/j5$a;", "onFlightsCreditSelectionAction", "Lwr/kc;", "flightsResourceLinkAction", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lwr/j5$a;Lwr/kc;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "Lwr/j5$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lwr/j5$a;", "g", "Lwr/kc;", "b", "()Lwr/kc;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.j5, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsClientActionFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final OnFlightsCreditSelectionAction onFlightsCreditSelectionAction;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final FlightsResourceLinkAction flightsResourceLinkAction;

    /* compiled from: FlightsClientActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lwr/j5$a;", "", "", UrlParamsAndKeys.obidParam, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.j5$a, reason: from toString */
    public static final /* data */ class OnFlightsCreditSelectionAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String originalBookingId;

        public OnFlightsCreditSelectionAction(@NotNull String originalBookingId) {
            Intrinsics.checkNotNullParameter(originalBookingId, "originalBookingId");
            this.originalBookingId = originalBookingId;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getOriginalBookingId() {
            return this.originalBookingId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnFlightsCreditSelectionAction) && Intrinsics.m123810e(this.originalBookingId, ((OnFlightsCreditSelectionAction) other).originalBookingId);
        }

        public int hashCode() {
            return this.originalBookingId.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnFlightsCreditSelectionAction(originalBookingId=" + this.originalBookingId + ")";
        }
    }

    public FlightsClientActionFragment(@NotNull String __typename, String str, OnFlightsCreditSelectionAction onFlightsCreditSelectionAction, FlightsResourceLinkAction flightsResourceLinkAction) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.accessibility = str;
        this.onFlightsCreditSelectionAction = onFlightsCreditSelectionAction;
        this.flightsResourceLinkAction = flightsResourceLinkAction;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: b, reason: from getter */
    public final FlightsResourceLinkAction getFlightsResourceLinkAction() {
        return this.flightsResourceLinkAction;
    }

    /* renamed from: c, reason: from getter */
    public final OnFlightsCreditSelectionAction getOnFlightsCreditSelectionAction() {
        return this.onFlightsCreditSelectionAction;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsClientActionFragment)) {
            return false;
        }
        FlightsClientActionFragment flightsClientActionFragment = (FlightsClientActionFragment) other;
        return Intrinsics.m123810e(this.__typename, flightsClientActionFragment.__typename) && Intrinsics.m123810e(this.accessibility, flightsClientActionFragment.accessibility) && Intrinsics.m123810e(this.onFlightsCreditSelectionAction, flightsClientActionFragment.onFlightsCreditSelectionAction) && Intrinsics.m123810e(this.flightsResourceLinkAction, flightsClientActionFragment.flightsResourceLinkAction);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        String str = this.accessibility;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        OnFlightsCreditSelectionAction onFlightsCreditSelectionAction = this.onFlightsCreditSelectionAction;
        int iHashCode3 = (iHashCode2 + (onFlightsCreditSelectionAction == null ? 0 : onFlightsCreditSelectionAction.hashCode())) * 31;
        FlightsResourceLinkAction flightsResourceLinkAction = this.flightsResourceLinkAction;
        return iHashCode3 + (flightsResourceLinkAction != null ? flightsResourceLinkAction.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsClientActionFragment(__typename=" + this.__typename + ", accessibility=" + this.accessibility + ", onFlightsCreditSelectionAction=" + this.onFlightsCreditSelectionAction + ", flightsResourceLinkAction=" + this.flightsResourceLinkAction + ")";
    }
}
