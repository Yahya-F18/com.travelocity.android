package d62;

import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.FlightsJourneyCriteriaInput;
import md0.FlightsSearchComponentCriteriaInput;
import md0.FlightsSearchContextInput;
import md0.FlightsToastContextInput;
import md0.FlightsTravelerDetailsInput;
import md0.InsuranceCriteriaInput;
import md0.PaginationInput;
import md0.ShoppingContextInput;
import md0.ShoppingSearchCriteriaInput;
import md0.b41;
import md0.i91;
import md0.n61;
import org.jetbrains.annotations.NotNull;
import p584rr.FlightListingsLoadedQuery;
import p584rr.FlightListingsLoadingQuery;

/* compiled from: FlightListingSearchQueryCreator.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0001\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m122960d2 = {"Ld62/a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: d62.a */
/* loaded from: classes19.dex */
public final class C21290a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: FlightListingSearchQueryCreator.kt */
    @Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u008d\u0001\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001e\u0010\u001fJg\u0010#\u001a\u00020\"2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b#\u0010$¨\u0006%"}, m122960d2 = {"Ld62/a$a;", "", "<init>", "()V", "Lmd0/u40;", "contextInput", "", "Lmd0/j51;", "journeyCriteria", "Lmd0/qd1;", "travelerDetails", "Lmd0/ge3;", "shoppingSearchCriteria", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lmd0/fm2;", "searchPagination", "Lmd0/b41;", "faresSeparationType", "Lmd0/o91;", "flightsSearchContext", "Lmd0/hq1;", "insuranceCriteria", "Lmd0/n61;", "flightsListingsViewType", "Lmd0/md1;", "toastContext", "Lmd0/m91;", "flightsSearchComponentCriteriaInput", "Lrr/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/u40;Ljava/util/List;Ljava/util/List;Lmd0/ge3;Lmd0/db3;Lmd0/fm2;Lmd0/b41;Lmd0/o91;Lmd0/hq1;Lmd0/n61;Lmd0/md1;Lmd0/m91;)Lrr/a;", "Lmd0/i91;", "queryState", "Lrr/b;", "b", "(Lmd0/u40;Ljava/util/List;Ljava/util/List;Lmd0/db3;Lmd0/o91;Lmd0/hq1;Lmd0/ge3;Lmd0/i91;)Lrr/b;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: d62.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final FlightListingsLoadedQuery m62523a(@NotNull ContextInput contextInput, @NotNull List<FlightsJourneyCriteriaInput> journeyCriteria, List<FlightsTravelerDetailsInput> travelerDetails, ShoppingSearchCriteriaInput shoppingSearchCriteria, ShoppingContextInput shoppingContext, PaginationInput searchPagination, b41 faresSeparationType, FlightsSearchContextInput flightsSearchContext, InsuranceCriteriaInput insuranceCriteria, n61 flightsListingsViewType, FlightsToastContextInput toastContext, FlightsSearchComponentCriteriaInput flightsSearchComponentCriteriaInput) {
            Intrinsics.checkNotNullParameter(contextInput, "contextInput");
            Intrinsics.checkNotNullParameter(journeyCriteria, "journeyCriteria");
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            return new FlightListingsLoadedQuery(contextInput, journeyCriteria, companion.m146519c(travelerDetails), companion.m146519c(shoppingSearchCriteria), companion.m146519c(shoppingContext), companion.m146519c(searchPagination), companion.m146519c(faresSeparationType), companion.m146519c(flightsSearchContext), companion.m146519c(insuranceCriteria), companion.m146519c(flightsListingsViewType), companion.m146519c(toastContext), companion.m146519c(flightsSearchComponentCriteriaInput), null, null, 12288, null);
        }

        @NotNull
        /* renamed from: b */
        public final FlightListingsLoadingQuery m62524b(@NotNull ContextInput contextInput, @NotNull List<FlightsJourneyCriteriaInput> journeyCriteria, List<FlightsTravelerDetailsInput> travelerDetails, ShoppingContextInput shoppingContext, FlightsSearchContextInput flightsSearchContext, InsuranceCriteriaInput insuranceCriteria, ShoppingSearchCriteriaInput shoppingSearchCriteria, i91 queryState) {
            Intrinsics.checkNotNullParameter(contextInput, "contextInput");
            Intrinsics.checkNotNullParameter(journeyCriteria, "journeyCriteria");
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            return new FlightListingsLoadingQuery(contextInput, journeyCriteria, companion.m146519c(travelerDetails), companion.m146519c(shoppingSearchCriteria), companion.m146519c(shoppingContext), companion.m146519c(flightsSearchContext), companion.m146519c(insuranceCriteria), companion.m146519c(queryState));
        }

        public Companion() {
        }
    }
}
