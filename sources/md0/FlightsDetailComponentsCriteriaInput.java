package md0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsDetailComponentsCriteriaInput.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t\u0012\u0016\b\u0002\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00040\t\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\t\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0004\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\t¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010\u0016R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R%\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00040\t8\u0006¢\u0006\f\n\u0004\b)\u0010'\u001a\u0004\b)\u0010(R\u001f\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\t8\u0006¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b*\u0010(R\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00048\u0006¢\u0006\f\n\u0004\b+\u0010\"\u001a\u0004\b+\u0010#R\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\t8\u0006¢\u0006\f\n\u0004\b,\u0010'\u001a\u0004\b,\u0010(¨\u0006-"}, m122960d2 = {"Lmd0/v21;", "", "Lmd0/o91;", "flightsSearchContext", "", "Lmd0/j51;", "journeyCriteria", "", "journeyIdentifier", "Lma/w0;", "Lmd0/uc2;", "originalPrice", "Lmd0/df1;", "queryParams", "Lmd0/v91;", "searchPreferences", "Lmd0/qd1;", "travelerDetails", FlightsConstants.UPSELL_OFFER_TOKEN, "<init>", "(Lmd0/o91;Ljava/util/List;Ljava/lang/String;Lma/w0;Lma/w0;Lma/w0;Ljava/util/List;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/o91;", "()Lmd0/o91;", "b", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "d", "Lma/w0;", "()Lma/w0;", "e", PhoneLaunchActivity.TAG, "g", "h", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.v21, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class FlightsDetailComponentsCriteriaInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsSearchContextInput flightsSearchContext;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FlightsJourneyCriteriaInput> journeyCriteria;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String journeyIdentifier;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<MoneyInput> originalPrice;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<GraphQLPairInput>> queryParams;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsSearchPreferencesInput> searchPreferences;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FlightsTravelerDetailsInput> travelerDetails;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> upsellOfferToken;

    /* JADX WARN: Multi-variable type inference failed */
    public FlightsDetailComponentsCriteriaInput(@NotNull FlightsSearchContextInput flightsSearchContext, @NotNull List<FlightsJourneyCriteriaInput> journeyCriteria, @NotNull String journeyIdentifier, @NotNull AbstractC46506w0<MoneyInput> originalPrice, @NotNull AbstractC46506w0<? extends List<GraphQLPairInput>> queryParams, @NotNull AbstractC46506w0<FlightsSearchPreferencesInput> searchPreferences, @NotNull List<FlightsTravelerDetailsInput> travelerDetails, @NotNull AbstractC46506w0<String> upsellOfferToken) {
        Intrinsics.checkNotNullParameter(flightsSearchContext, "flightsSearchContext");
        Intrinsics.checkNotNullParameter(journeyCriteria, "journeyCriteria");
        Intrinsics.checkNotNullParameter(journeyIdentifier, "journeyIdentifier");
        Intrinsics.checkNotNullParameter(originalPrice, "originalPrice");
        Intrinsics.checkNotNullParameter(queryParams, "queryParams");
        Intrinsics.checkNotNullParameter(searchPreferences, "searchPreferences");
        Intrinsics.checkNotNullParameter(travelerDetails, "travelerDetails");
        Intrinsics.checkNotNullParameter(upsellOfferToken, "upsellOfferToken");
        this.flightsSearchContext = flightsSearchContext;
        this.journeyCriteria = journeyCriteria;
        this.journeyIdentifier = journeyIdentifier;
        this.originalPrice = originalPrice;
        this.queryParams = queryParams;
        this.searchPreferences = searchPreferences;
        this.travelerDetails = travelerDetails;
        this.upsellOfferToken = upsellOfferToken;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final FlightsSearchContextInput getFlightsSearchContext() {
        return this.flightsSearchContext;
    }

    @NotNull
    /* renamed from: b */
    public final List<FlightsJourneyCriteriaInput> m159502b() {
        return this.journeyCriteria;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getJourneyIdentifier() {
        return this.journeyIdentifier;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<MoneyInput> m159504d() {
        return this.originalPrice;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<List<GraphQLPairInput>> m159505e() {
        return this.queryParams;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsDetailComponentsCriteriaInput)) {
            return false;
        }
        FlightsDetailComponentsCriteriaInput flightsDetailComponentsCriteriaInput = (FlightsDetailComponentsCriteriaInput) other;
        return Intrinsics.m123810e(this.flightsSearchContext, flightsDetailComponentsCriteriaInput.flightsSearchContext) && Intrinsics.m123810e(this.journeyCriteria, flightsDetailComponentsCriteriaInput.journeyCriteria) && Intrinsics.m123810e(this.journeyIdentifier, flightsDetailComponentsCriteriaInput.journeyIdentifier) && Intrinsics.m123810e(this.originalPrice, flightsDetailComponentsCriteriaInput.originalPrice) && Intrinsics.m123810e(this.queryParams, flightsDetailComponentsCriteriaInput.queryParams) && Intrinsics.m123810e(this.searchPreferences, flightsDetailComponentsCriteriaInput.searchPreferences) && Intrinsics.m123810e(this.travelerDetails, flightsDetailComponentsCriteriaInput.travelerDetails) && Intrinsics.m123810e(this.upsellOfferToken, flightsDetailComponentsCriteriaInput.upsellOfferToken);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<FlightsSearchPreferencesInput> m159506f() {
        return this.searchPreferences;
    }

    @NotNull
    /* renamed from: g */
    public final List<FlightsTravelerDetailsInput> m159507g() {
        return this.travelerDetails;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC46506w0<String> m159508h() {
        return this.upsellOfferToken;
    }

    public int hashCode() {
        return (((((((((((((this.flightsSearchContext.hashCode() * 31) + this.journeyCriteria.hashCode()) * 31) + this.journeyIdentifier.hashCode()) * 31) + this.originalPrice.hashCode()) * 31) + this.queryParams.hashCode()) * 31) + this.searchPreferences.hashCode()) * 31) + this.travelerDetails.hashCode()) * 31) + this.upsellOfferToken.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsDetailComponentsCriteriaInput(flightsSearchContext=" + this.flightsSearchContext + ", journeyCriteria=" + this.journeyCriteria + ", journeyIdentifier=" + this.journeyIdentifier + ", originalPrice=" + this.originalPrice + ", queryParams=" + this.queryParams + ", searchPreferences=" + this.searchPreferences + ", travelerDetails=" + this.travelerDetails + ", upsellOfferToken=" + this.upsellOfferToken + ")";
    }

    public /* synthetic */ FlightsDetailComponentsCriteriaInput(FlightsSearchContextInput o91Var, List list, String str, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, List list2, AbstractC46506w0 abstractC46506w04, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(o91Var, list, str, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, list2, (i14 & 128) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04);
    }
}
