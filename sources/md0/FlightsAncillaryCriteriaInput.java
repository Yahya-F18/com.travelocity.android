package md0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsAncillaryCriteriaInput.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B¡\u0001\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u0002\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0002\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00070\u0002\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010 \u001a\u0004\b\"\u0010!R%\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u00028\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b#\u0010!R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00028\u0006¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b$\u0010!R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R%\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00070\u00028\u0006¢\u0006\f\n\u0004\b(\u0010 \u001a\u0004\b(\u0010!R\u001f\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00028\u0006¢\u0006\f\n\u0004\b)\u0010 \u001a\u0004\b)\u0010!R\u0017\u0010\u0012\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010\u0017R\u001f\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b,\u0010 \u001a\u0004\b,\u0010!¨\u0006-"}, m122960d2 = {"Lmd0/b01;", "", "Lma/w0;", "Lmd0/xk;", "ancillaryContent", "", "ancillaryId", "", "Lmd0/yk;", "ancillaryJourneySelections", "Lmd0/zk;", "ancillaryShoppingPath", "Lmd0/p01;", "ancillaryType", "Lmd0/ux0;", "flightAncillaryJourneySelections", "Lmd0/v21;", "flightsDetailComponentsCriteria", "journeyContinuationId", "selectedOfferToken", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lmd0/p01;Lma/w0;Lma/w0;Ljava/lang/String;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "Lmd0/p01;", "()Lmd0/p01;", PhoneLaunchActivity.TAG, "g", "h", "Ljava/lang/String;", "i", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.b01, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class FlightsAncillaryCriteriaInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<AncillaryContentInput> ancillaryContent;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> ancillaryId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<AncillaryJourneySelectionsInput>> ancillaryJourneySelections;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<EnumC51946zk> ancillaryShoppingPath;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final p01 ancillaryType;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<FlightAncillaryJourneySelectionInput>> flightAncillaryJourneySelections;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsDetailComponentsCriteriaInput> flightsDetailComponentsCriteria;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String journeyContinuationId;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> selectedOfferToken;

    /* JADX WARN: Multi-variable type inference failed */
    public FlightsAncillaryCriteriaInput(@NotNull AbstractC46506w0<AncillaryContentInput> ancillaryContent, @NotNull AbstractC46506w0<String> ancillaryId, @NotNull AbstractC46506w0<? extends List<AncillaryJourneySelectionsInput>> ancillaryJourneySelections, @NotNull AbstractC46506w0<? extends EnumC51946zk> ancillaryShoppingPath, @NotNull p01 ancillaryType, @NotNull AbstractC46506w0<? extends List<FlightAncillaryJourneySelectionInput>> flightAncillaryJourneySelections, @NotNull AbstractC46506w0<FlightsDetailComponentsCriteriaInput> flightsDetailComponentsCriteria, @NotNull String journeyContinuationId, @NotNull AbstractC46506w0<String> selectedOfferToken) {
        Intrinsics.checkNotNullParameter(ancillaryContent, "ancillaryContent");
        Intrinsics.checkNotNullParameter(ancillaryId, "ancillaryId");
        Intrinsics.checkNotNullParameter(ancillaryJourneySelections, "ancillaryJourneySelections");
        Intrinsics.checkNotNullParameter(ancillaryShoppingPath, "ancillaryShoppingPath");
        Intrinsics.checkNotNullParameter(ancillaryType, "ancillaryType");
        Intrinsics.checkNotNullParameter(flightAncillaryJourneySelections, "flightAncillaryJourneySelections");
        Intrinsics.checkNotNullParameter(flightsDetailComponentsCriteria, "flightsDetailComponentsCriteria");
        Intrinsics.checkNotNullParameter(journeyContinuationId, "journeyContinuationId");
        Intrinsics.checkNotNullParameter(selectedOfferToken, "selectedOfferToken");
        this.ancillaryContent = ancillaryContent;
        this.ancillaryId = ancillaryId;
        this.ancillaryJourneySelections = ancillaryJourneySelections;
        this.ancillaryShoppingPath = ancillaryShoppingPath;
        this.ancillaryType = ancillaryType;
        this.flightAncillaryJourneySelections = flightAncillaryJourneySelections;
        this.flightsDetailComponentsCriteria = flightsDetailComponentsCriteria;
        this.journeyContinuationId = journeyContinuationId;
        this.selectedOfferToken = selectedOfferToken;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<AncillaryContentInput> m147536a() {
        return this.ancillaryContent;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m147537b() {
        return this.ancillaryId;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<List<AncillaryJourneySelectionsInput>> m147538c() {
        return this.ancillaryJourneySelections;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<EnumC51946zk> m147539d() {
        return this.ancillaryShoppingPath;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final p01 getAncillaryType() {
        return this.ancillaryType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsAncillaryCriteriaInput)) {
            return false;
        }
        FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput = (FlightsAncillaryCriteriaInput) other;
        return Intrinsics.m123810e(this.ancillaryContent, flightsAncillaryCriteriaInput.ancillaryContent) && Intrinsics.m123810e(this.ancillaryId, flightsAncillaryCriteriaInput.ancillaryId) && Intrinsics.m123810e(this.ancillaryJourneySelections, flightsAncillaryCriteriaInput.ancillaryJourneySelections) && Intrinsics.m123810e(this.ancillaryShoppingPath, flightsAncillaryCriteriaInput.ancillaryShoppingPath) && this.ancillaryType == flightsAncillaryCriteriaInput.ancillaryType && Intrinsics.m123810e(this.flightAncillaryJourneySelections, flightsAncillaryCriteriaInput.flightAncillaryJourneySelections) && Intrinsics.m123810e(this.flightsDetailComponentsCriteria, flightsAncillaryCriteriaInput.flightsDetailComponentsCriteria) && Intrinsics.m123810e(this.journeyContinuationId, flightsAncillaryCriteriaInput.journeyContinuationId) && Intrinsics.m123810e(this.selectedOfferToken, flightsAncillaryCriteriaInput.selectedOfferToken);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<List<FlightAncillaryJourneySelectionInput>> m147541f() {
        return this.flightAncillaryJourneySelections;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<FlightsDetailComponentsCriteriaInput> m147542g() {
        return this.flightsDetailComponentsCriteria;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getJourneyContinuationId() {
        return this.journeyContinuationId;
    }

    public int hashCode() {
        return (((((((((((((((this.ancillaryContent.hashCode() * 31) + this.ancillaryId.hashCode()) * 31) + this.ancillaryJourneySelections.hashCode()) * 31) + this.ancillaryShoppingPath.hashCode()) * 31) + this.ancillaryType.hashCode()) * 31) + this.flightAncillaryJourneySelections.hashCode()) * 31) + this.flightsDetailComponentsCriteria.hashCode()) * 31) + this.journeyContinuationId.hashCode()) * 31) + this.selectedOfferToken.hashCode();
    }

    @NotNull
    /* renamed from: i */
    public final AbstractC46506w0<String> m147544i() {
        return this.selectedOfferToken;
    }

    @NotNull
    public String toString() {
        return "FlightsAncillaryCriteriaInput(ancillaryContent=" + this.ancillaryContent + ", ancillaryId=" + this.ancillaryId + ", ancillaryJourneySelections=" + this.ancillaryJourneySelections + ", ancillaryShoppingPath=" + this.ancillaryShoppingPath + ", ancillaryType=" + this.ancillaryType + ", flightAncillaryJourneySelections=" + this.flightAncillaryJourneySelections + ", flightsDetailComponentsCriteria=" + this.flightsDetailComponentsCriteria + ", journeyContinuationId=" + this.journeyContinuationId + ", selectedOfferToken=" + this.selectedOfferToken + ")";
    }

    public /* synthetic */ FlightsAncillaryCriteriaInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, p01 p01Var, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, String str, AbstractC46506w0 abstractC46506w07, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, p01Var, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 64) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06, str, (i14 & 256) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w07);
    }
}
