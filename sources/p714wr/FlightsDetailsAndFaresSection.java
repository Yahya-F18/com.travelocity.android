package p714wr;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsJourneyDetailsInformation;
import p415lq.FlightsMessagingCard;
import p415lq.TextWrapper;

/* compiled from: FlightsDetailsAndFaresSection.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\u001c\u0010+R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b\"\u00102¨\u00063"}, m122960d2 = {"Lwr/v6;", "Lma/m0;", "", "__typename", "Llq/bb;", "flightsMessagingCard", "Llq/f9;", "flightsJourneyDetailsInformation", "Lwr/f9;", "flightsJourneyHeaderInformation", "Lwr/ca;", "flightsJourneyWithDetails", "Lwr/w7;", "flightsFaresInformation", "Llq/ci;", "textWrapper", "<init>", "(Ljava/lang/String;Llq/bb;Llq/f9;Lwr/f9;Lwr/ca;Lwr/w7;Llq/ci;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "g", "e", "Llq/bb;", "()Llq/bb;", PhoneLaunchActivity.TAG, "Llq/f9;", "b", "()Llq/f9;", "Lwr/f9;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lwr/f9;", "h", "Lwr/ca;", "()Lwr/ca;", "i", "Lwr/w7;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwr/w7;", "j", "Llq/ci;", "()Llq/ci;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.v6, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsDetailsAndFaresSection implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final FlightsMessagingCard flightsMessagingCard;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final FlightsJourneyDetailsInformation flightsJourneyDetailsInformation;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final FlightsJourneyHeaderInformation flightsJourneyHeaderInformation;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final FlightsJourneyWithDetails flightsJourneyWithDetails;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final FlightsFaresInformation flightsFaresInformation;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final TextWrapper textWrapper;

    public FlightsDetailsAndFaresSection(@NotNull String __typename, FlightsMessagingCard flightsMessagingCard, FlightsJourneyDetailsInformation flightsJourneyDetailsInformation, FlightsJourneyHeaderInformation flightsJourneyHeaderInformation, FlightsJourneyWithDetails flightsJourneyWithDetails, FlightsFaresInformation flightsFaresInformation, TextWrapper textWrapper) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.flightsMessagingCard = flightsMessagingCard;
        this.flightsJourneyDetailsInformation = flightsJourneyDetailsInformation;
        this.flightsJourneyHeaderInformation = flightsJourneyHeaderInformation;
        this.flightsJourneyWithDetails = flightsJourneyWithDetails;
        this.flightsFaresInformation = flightsFaresInformation;
        this.textWrapper = textWrapper;
    }

    /* renamed from: a, reason: from getter */
    public final FlightsFaresInformation getFlightsFaresInformation() {
        return this.flightsFaresInformation;
    }

    /* renamed from: b, reason: from getter */
    public final FlightsJourneyDetailsInformation getFlightsJourneyDetailsInformation() {
        return this.flightsJourneyDetailsInformation;
    }

    /* renamed from: c, reason: from getter */
    public final FlightsJourneyHeaderInformation getFlightsJourneyHeaderInformation() {
        return this.flightsJourneyHeaderInformation;
    }

    /* renamed from: d, reason: from getter */
    public final FlightsJourneyWithDetails getFlightsJourneyWithDetails() {
        return this.flightsJourneyWithDetails;
    }

    /* renamed from: e, reason: from getter */
    public final FlightsMessagingCard getFlightsMessagingCard() {
        return this.flightsMessagingCard;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsDetailsAndFaresSection)) {
            return false;
        }
        FlightsDetailsAndFaresSection flightsDetailsAndFaresSection = (FlightsDetailsAndFaresSection) other;
        return Intrinsics.m123810e(this.__typename, flightsDetailsAndFaresSection.__typename) && Intrinsics.m123810e(this.flightsMessagingCard, flightsDetailsAndFaresSection.flightsMessagingCard) && Intrinsics.m123810e(this.flightsJourneyDetailsInformation, flightsDetailsAndFaresSection.flightsJourneyDetailsInformation) && Intrinsics.m123810e(this.flightsJourneyHeaderInformation, flightsDetailsAndFaresSection.flightsJourneyHeaderInformation) && Intrinsics.m123810e(this.flightsJourneyWithDetails, flightsDetailsAndFaresSection.flightsJourneyWithDetails) && Intrinsics.m123810e(this.flightsFaresInformation, flightsDetailsAndFaresSection.flightsFaresInformation) && Intrinsics.m123810e(this.textWrapper, flightsDetailsAndFaresSection.textWrapper);
    }

    /* renamed from: f, reason: from getter */
    public final TextWrapper getTextWrapper() {
        return this.textWrapper;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        FlightsMessagingCard flightsMessagingCard = this.flightsMessagingCard;
        int iHashCode2 = (iHashCode + (flightsMessagingCard == null ? 0 : flightsMessagingCard.hashCode())) * 31;
        FlightsJourneyDetailsInformation flightsJourneyDetailsInformation = this.flightsJourneyDetailsInformation;
        int iHashCode3 = (iHashCode2 + (flightsJourneyDetailsInformation == null ? 0 : flightsJourneyDetailsInformation.hashCode())) * 31;
        FlightsJourneyHeaderInformation flightsJourneyHeaderInformation = this.flightsJourneyHeaderInformation;
        int iHashCode4 = (iHashCode3 + (flightsJourneyHeaderInformation == null ? 0 : flightsJourneyHeaderInformation.hashCode())) * 31;
        FlightsJourneyWithDetails flightsJourneyWithDetails = this.flightsJourneyWithDetails;
        int iHashCode5 = (iHashCode4 + (flightsJourneyWithDetails == null ? 0 : flightsJourneyWithDetails.hashCode())) * 31;
        FlightsFaresInformation flightsFaresInformation = this.flightsFaresInformation;
        int iHashCode6 = (iHashCode5 + (flightsFaresInformation == null ? 0 : flightsFaresInformation.hashCode())) * 31;
        TextWrapper textWrapper = this.textWrapper;
        return iHashCode6 + (textWrapper != null ? textWrapper.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsDetailsAndFaresSection(__typename=" + this.__typename + ", flightsMessagingCard=" + this.flightsMessagingCard + ", flightsJourneyDetailsInformation=" + this.flightsJourneyDetailsInformation + ", flightsJourneyHeaderInformation=" + this.flightsJourneyHeaderInformation + ", flightsJourneyWithDetails=" + this.flightsJourneyWithDetails + ", flightsFaresInformation=" + this.flightsFaresInformation + ", textWrapper=" + this.textWrapper + ")";
    }
}
