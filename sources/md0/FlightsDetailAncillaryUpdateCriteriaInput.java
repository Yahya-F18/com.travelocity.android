package md0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsDetailAncillaryUpdateCriteriaInput.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00020\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0005\u0012\u0016\b\u0002\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00020\u0005\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R%\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00020\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00058\u0006¢\u0006\f\n\u0004\b$\u0010\"\u001a\u0004\b$\u0010#R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00058\u0006¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b%\u0010#R%\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00020\u00058\u0006¢\u0006\f\n\u0004\b&\u0010\"\u001a\u0004\b&\u0010#R\u001f\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00058\u0006¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b'\u0010#R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010\u0016R\u0017\u0010\u0012\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b*\u0010)\u001a\u0004\b*\u0010\u0016¨\u0006+"}, m122960d2 = {"Lmd0/u21;", "", "", "Lmd0/vz0;", "airAncillaryDetails", "Lma/w0;", "Lmd0/yk;", "ancillaryJourneySelections", "Lmd0/zk;", "ancillaryShoppingPath", "Lmd0/p01;", "ancillaryType", "Lmd0/ux0;", "flightAncillaryJourneySelections", "Lmd0/v21;", "flightsDetailComponentsCriteria", "", "journeyContinuationId", "journeyIdentifier", "<init>", "(Ljava/util/List;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "g", "Ljava/lang/String;", "h", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.u21, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class FlightsDetailAncillaryUpdateCriteriaInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FlightsAirAncillarySelectionDetailInput> airAncillaryDetails;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<AncillaryJourneySelectionsInput>> ancillaryJourneySelections;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<EnumC51946zk> ancillaryShoppingPath;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<p01> ancillaryType;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<FlightAncillaryJourneySelectionInput>> flightAncillaryJourneySelections;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsDetailComponentsCriteriaInput> flightsDetailComponentsCriteria;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String journeyContinuationId;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String journeyIdentifier;

    /* JADX WARN: Multi-variable type inference failed */
    public FlightsDetailAncillaryUpdateCriteriaInput(@NotNull List<FlightsAirAncillarySelectionDetailInput> airAncillaryDetails, @NotNull AbstractC46506w0<? extends List<AncillaryJourneySelectionsInput>> ancillaryJourneySelections, @NotNull AbstractC46506w0<? extends EnumC51946zk> ancillaryShoppingPath, @NotNull AbstractC46506w0<? extends p01> ancillaryType, @NotNull AbstractC46506w0<? extends List<FlightAncillaryJourneySelectionInput>> flightAncillaryJourneySelections, @NotNull AbstractC46506w0<FlightsDetailComponentsCriteriaInput> flightsDetailComponentsCriteria, @NotNull String journeyContinuationId, @NotNull String journeyIdentifier) {
        Intrinsics.checkNotNullParameter(airAncillaryDetails, "airAncillaryDetails");
        Intrinsics.checkNotNullParameter(ancillaryJourneySelections, "ancillaryJourneySelections");
        Intrinsics.checkNotNullParameter(ancillaryShoppingPath, "ancillaryShoppingPath");
        Intrinsics.checkNotNullParameter(ancillaryType, "ancillaryType");
        Intrinsics.checkNotNullParameter(flightAncillaryJourneySelections, "flightAncillaryJourneySelections");
        Intrinsics.checkNotNullParameter(flightsDetailComponentsCriteria, "flightsDetailComponentsCriteria");
        Intrinsics.checkNotNullParameter(journeyContinuationId, "journeyContinuationId");
        Intrinsics.checkNotNullParameter(journeyIdentifier, "journeyIdentifier");
        this.airAncillaryDetails = airAncillaryDetails;
        this.ancillaryJourneySelections = ancillaryJourneySelections;
        this.ancillaryShoppingPath = ancillaryShoppingPath;
        this.ancillaryType = ancillaryType;
        this.flightAncillaryJourneySelections = flightAncillaryJourneySelections;
        this.flightsDetailComponentsCriteria = flightsDetailComponentsCriteria;
        this.journeyContinuationId = journeyContinuationId;
        this.journeyIdentifier = journeyIdentifier;
    }

    @NotNull
    /* renamed from: a */
    public final List<FlightsAirAncillarySelectionDetailInput> m158903a() {
        return this.airAncillaryDetails;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<List<AncillaryJourneySelectionsInput>> m158904b() {
        return this.ancillaryJourneySelections;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<EnumC51946zk> m158905c() {
        return this.ancillaryShoppingPath;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<p01> m158906d() {
        return this.ancillaryType;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<List<FlightAncillaryJourneySelectionInput>> m158907e() {
        return this.flightAncillaryJourneySelections;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsDetailAncillaryUpdateCriteriaInput)) {
            return false;
        }
        FlightsDetailAncillaryUpdateCriteriaInput flightsDetailAncillaryUpdateCriteriaInput = (FlightsDetailAncillaryUpdateCriteriaInput) other;
        return Intrinsics.m123810e(this.airAncillaryDetails, flightsDetailAncillaryUpdateCriteriaInput.airAncillaryDetails) && Intrinsics.m123810e(this.ancillaryJourneySelections, flightsDetailAncillaryUpdateCriteriaInput.ancillaryJourneySelections) && Intrinsics.m123810e(this.ancillaryShoppingPath, flightsDetailAncillaryUpdateCriteriaInput.ancillaryShoppingPath) && Intrinsics.m123810e(this.ancillaryType, flightsDetailAncillaryUpdateCriteriaInput.ancillaryType) && Intrinsics.m123810e(this.flightAncillaryJourneySelections, flightsDetailAncillaryUpdateCriteriaInput.flightAncillaryJourneySelections) && Intrinsics.m123810e(this.flightsDetailComponentsCriteria, flightsDetailAncillaryUpdateCriteriaInput.flightsDetailComponentsCriteria) && Intrinsics.m123810e(this.journeyContinuationId, flightsDetailAncillaryUpdateCriteriaInput.journeyContinuationId) && Intrinsics.m123810e(this.journeyIdentifier, flightsDetailAncillaryUpdateCriteriaInput.journeyIdentifier);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<FlightsDetailComponentsCriteriaInput> m158908f() {
        return this.flightsDetailComponentsCriteria;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getJourneyContinuationId() {
        return this.journeyContinuationId;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getJourneyIdentifier() {
        return this.journeyIdentifier;
    }

    public int hashCode() {
        return (((((((((((((this.airAncillaryDetails.hashCode() * 31) + this.ancillaryJourneySelections.hashCode()) * 31) + this.ancillaryShoppingPath.hashCode()) * 31) + this.ancillaryType.hashCode()) * 31) + this.flightAncillaryJourneySelections.hashCode()) * 31) + this.flightsDetailComponentsCriteria.hashCode()) * 31) + this.journeyContinuationId.hashCode()) * 31) + this.journeyIdentifier.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsDetailAncillaryUpdateCriteriaInput(airAncillaryDetails=" + this.airAncillaryDetails + ", ancillaryJourneySelections=" + this.ancillaryJourneySelections + ", ancillaryShoppingPath=" + this.ancillaryShoppingPath + ", ancillaryType=" + this.ancillaryType + ", flightAncillaryJourneySelections=" + this.flightAncillaryJourneySelections + ", flightsDetailComponentsCriteria=" + this.flightsDetailComponentsCriteria + ", journeyContinuationId=" + this.journeyContinuationId + ", journeyIdentifier=" + this.journeyIdentifier + ")";
    }

    public /* synthetic */ FlightsDetailAncillaryUpdateCriteriaInput(List list, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, String str, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, str, str2);
    }
}
