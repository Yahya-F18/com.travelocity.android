package p415lq;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ErrorMessaging.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\"\u0010+R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b\u001c\u00102¨\u00063"}, m122960d2 = {"Llq/f1;", "Lma/m0;", "", "__typename", "Llq/yb;", "flightsNoFlightsFoundWithAirportMessaging", "Llq/r5;", "flightsErrorMessagingPresentationFields", "Llq/i2;", "flightsActionableErrorMessaging", "Llq/cc;", "flightsNoFlightsFoundWithFilterMessaging", "Llq/o5;", "flightsErrorInfoMessagingPresentationFragment", "Llq/rb;", "flightsNoFlightsFoundMessaging", "<init>", "(Ljava/lang/String;Llq/yb;Llq/r5;Llq/i2;Llq/cc;Llq/o5;Llq/rb;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "g", "e", "Llq/yb;", "()Llq/yb;", PhoneLaunchActivity.TAG, "Llq/r5;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Llq/r5;", "Llq/i2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Llq/i2;", "h", "Llq/cc;", "()Llq/cc;", "i", "Llq/o5;", "b", "()Llq/o5;", "j", "Llq/rb;", "()Llq/rb;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq.f1, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class ErrorMessaging implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final FlightsNoFlightsFoundWithAirportMessaging flightsNoFlightsFoundWithAirportMessaging;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsErrorMessagingPresentationFields flightsErrorMessagingPresentationFields;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final FlightsActionableErrorMessaging flightsActionableErrorMessaging;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final FlightsNoFlightsFoundWithFilterMessaging flightsNoFlightsFoundWithFilterMessaging;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final FlightsErrorInfoMessagingPresentationFragment flightsErrorInfoMessagingPresentationFragment;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final FlightsNoFlightsFoundMessaging flightsNoFlightsFoundMessaging;

    public ErrorMessaging(@NotNull String __typename, FlightsNoFlightsFoundWithAirportMessaging flightsNoFlightsFoundWithAirportMessaging, @NotNull FlightsErrorMessagingPresentationFields flightsErrorMessagingPresentationFields, FlightsActionableErrorMessaging flightsActionableErrorMessaging, FlightsNoFlightsFoundWithFilterMessaging flightsNoFlightsFoundWithFilterMessaging, FlightsErrorInfoMessagingPresentationFragment flightsErrorInfoMessagingPresentationFragment, FlightsNoFlightsFoundMessaging flightsNoFlightsFoundMessaging) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(flightsErrorMessagingPresentationFields, "flightsErrorMessagingPresentationFields");
        this.__typename = __typename;
        this.flightsNoFlightsFoundWithAirportMessaging = flightsNoFlightsFoundWithAirportMessaging;
        this.flightsErrorMessagingPresentationFields = flightsErrorMessagingPresentationFields;
        this.flightsActionableErrorMessaging = flightsActionableErrorMessaging;
        this.flightsNoFlightsFoundWithFilterMessaging = flightsNoFlightsFoundWithFilterMessaging;
        this.flightsErrorInfoMessagingPresentationFragment = flightsErrorInfoMessagingPresentationFragment;
        this.flightsNoFlightsFoundMessaging = flightsNoFlightsFoundMessaging;
    }

    /* renamed from: a, reason: from getter */
    public final FlightsActionableErrorMessaging getFlightsActionableErrorMessaging() {
        return this.flightsActionableErrorMessaging;
    }

    /* renamed from: b, reason: from getter */
    public final FlightsErrorInfoMessagingPresentationFragment getFlightsErrorInfoMessagingPresentationFragment() {
        return this.flightsErrorInfoMessagingPresentationFragment;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final FlightsErrorMessagingPresentationFields getFlightsErrorMessagingPresentationFields() {
        return this.flightsErrorMessagingPresentationFields;
    }

    /* renamed from: d, reason: from getter */
    public final FlightsNoFlightsFoundMessaging getFlightsNoFlightsFoundMessaging() {
        return this.flightsNoFlightsFoundMessaging;
    }

    /* renamed from: e, reason: from getter */
    public final FlightsNoFlightsFoundWithAirportMessaging getFlightsNoFlightsFoundWithAirportMessaging() {
        return this.flightsNoFlightsFoundWithAirportMessaging;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorMessaging)) {
            return false;
        }
        ErrorMessaging errorMessaging = (ErrorMessaging) other;
        return Intrinsics.m123810e(this.__typename, errorMessaging.__typename) && Intrinsics.m123810e(this.flightsNoFlightsFoundWithAirportMessaging, errorMessaging.flightsNoFlightsFoundWithAirportMessaging) && Intrinsics.m123810e(this.flightsErrorMessagingPresentationFields, errorMessaging.flightsErrorMessagingPresentationFields) && Intrinsics.m123810e(this.flightsActionableErrorMessaging, errorMessaging.flightsActionableErrorMessaging) && Intrinsics.m123810e(this.flightsNoFlightsFoundWithFilterMessaging, errorMessaging.flightsNoFlightsFoundWithFilterMessaging) && Intrinsics.m123810e(this.flightsErrorInfoMessagingPresentationFragment, errorMessaging.flightsErrorInfoMessagingPresentationFragment) && Intrinsics.m123810e(this.flightsNoFlightsFoundMessaging, errorMessaging.flightsNoFlightsFoundMessaging);
    }

    /* renamed from: f, reason: from getter */
    public final FlightsNoFlightsFoundWithFilterMessaging getFlightsNoFlightsFoundWithFilterMessaging() {
        return this.flightsNoFlightsFoundWithFilterMessaging;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        FlightsNoFlightsFoundWithAirportMessaging flightsNoFlightsFoundWithAirportMessaging = this.flightsNoFlightsFoundWithAirportMessaging;
        int iHashCode2 = (((iHashCode + (flightsNoFlightsFoundWithAirportMessaging == null ? 0 : flightsNoFlightsFoundWithAirportMessaging.hashCode())) * 31) + this.flightsErrorMessagingPresentationFields.hashCode()) * 31;
        FlightsActionableErrorMessaging flightsActionableErrorMessaging = this.flightsActionableErrorMessaging;
        int iHashCode3 = (iHashCode2 + (flightsActionableErrorMessaging == null ? 0 : flightsActionableErrorMessaging.hashCode())) * 31;
        FlightsNoFlightsFoundWithFilterMessaging flightsNoFlightsFoundWithFilterMessaging = this.flightsNoFlightsFoundWithFilterMessaging;
        int iHashCode4 = (iHashCode3 + (flightsNoFlightsFoundWithFilterMessaging == null ? 0 : flightsNoFlightsFoundWithFilterMessaging.hashCode())) * 31;
        FlightsErrorInfoMessagingPresentationFragment flightsErrorInfoMessagingPresentationFragment = this.flightsErrorInfoMessagingPresentationFragment;
        int iHashCode5 = (iHashCode4 + (flightsErrorInfoMessagingPresentationFragment == null ? 0 : flightsErrorInfoMessagingPresentationFragment.hashCode())) * 31;
        FlightsNoFlightsFoundMessaging flightsNoFlightsFoundMessaging = this.flightsNoFlightsFoundMessaging;
        return iHashCode5 + (flightsNoFlightsFoundMessaging != null ? flightsNoFlightsFoundMessaging.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ErrorMessaging(__typename=" + this.__typename + ", flightsNoFlightsFoundWithAirportMessaging=" + this.flightsNoFlightsFoundWithAirportMessaging + ", flightsErrorMessagingPresentationFields=" + this.flightsErrorMessagingPresentationFields + ", flightsActionableErrorMessaging=" + this.flightsActionableErrorMessaging + ", flightsNoFlightsFoundWithFilterMessaging=" + this.flightsNoFlightsFoundWithFilterMessaging + ", flightsErrorInfoMessagingPresentationFragment=" + this.flightsErrorInfoMessagingPresentationFragment + ", flightsNoFlightsFoundMessaging=" + this.flightsNoFlightsFoundMessaging + ")";
    }
}
