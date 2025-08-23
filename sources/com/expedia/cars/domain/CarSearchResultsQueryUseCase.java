package com.expedia.cars.domain;

import com.expedia.cars.domain.PaginationInteractor;
import com.expedia.cars.network.search.CarPagingSource;
import com.expedia.cars.network.search.CarsSearchRepository;
import com.expedia.cars.utils.Navigation;
import com.expedia.flights.shared.FlightsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.PrimaryCarCriteriaInput;
import md0.ShoppingContextInput;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p401l7.C43173k0;
import p579rl.CarsSearchResultsQuery;

/* compiled from: CarSearchResultsQueryUseCase.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00122\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001:\u0002\u0013\u0012B\u0011\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/cars/domain/CarSearchResultsQueryUseCase;", "Lcom/expedia/cars/domain/PaginationInteractor;", "Lcom/expedia/cars/domain/CarSearchResultsQueryUseCase$Parameters;", "Lrl/g$j;", "Lrl/g$q;", "Lcom/expedia/cars/network/search/CarsSearchRepository;", "carsSearchRepository", "<init>", "(Lcom/expedia/cars/network/search/CarsSearchRepository;)V", Navigation.CAR_SEARCH_PARAMS, "Lcom/expedia/cars/network/search/CarPagingSource;", "doWork", "(Lcom/expedia/cars/domain/CarSearchResultsQueryUseCase$Parameters;)Lcom/expedia/cars/network/search/CarPagingSource;", "Lcom/expedia/cars/network/search/CarsSearchRepository;", "Ll7/k0;", "getPagingConfig", "()Ll7/k0;", "pagingConfig", "Companion", "Parameters", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarSearchResultsQueryUseCase extends PaginationInteractor<Parameters, CarsSearchResultsQuery.CarSearchListing, CarsSearchResultsQuery.Data> {
    private static final int CARS_SEARCH_RESULT_INITIAL_PAGE_SIZE = 25;
    private static final int CARS_SEARCH_RESULT_PAGE_SIZE = 25;
    private static final int CARS_SEARCH_RESULT_PREFETCH_DISTANCE = 5;

    @NotNull
    private final CarsSearchRepository carsSearchRepository;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private static final C43173k0 PAGING_CONFIG = new C43173k0(25, 5, false, 25, 0, 0, 52, null);

    /* compiled from: CarSearchResultsQueryUseCase.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000b¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/cars/domain/CarSearchResultsQueryUseCase$Companion;", "", "<init>", "()V", "Ll7/k0;", "PAGING_CONFIG", "Ll7/k0;", "getPAGING_CONFIG", "()Ll7/k0;", "", "CARS_SEARCH_RESULT_PAGE_SIZE", "I", "CARS_SEARCH_RESULT_INITIAL_PAGE_SIZE", "CARS_SEARCH_RESULT_PREFETCH_DISTANCE", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final C43173k0 getPAGING_CONFIG() {
            return CarSearchResultsQueryUseCase.PAGING_CONFIG;
        }

        private Companion() {
        }
    }

    public CarSearchResultsQueryUseCase(@NotNull CarsSearchRepository carsSearchRepository) {
        Intrinsics.checkNotNullParameter(carsSearchRepository, "carsSearchRepository");
        this.carsSearchRepository = carsSearchRepository;
    }

    @Override // com.expedia.cars.domain.PaginationInteractor
    @NotNull
    public C43173k0 getPagingConfig() {
        return PAGING_CONFIG;
    }

    @Override // com.expedia.cars.domain.PaginationInteractor
    @NotNull
    public CarPagingSource<CarsSearchResultsQuery.CarSearchListing, CarsSearchResultsQuery.Data> doWork(@NotNull Parameters params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return this.carsSearchRepository.carSearchResultsData(params);
    }

    /* compiled from: CarSearchResultsQueryUseCase.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J0\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b\u001f\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b!\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010\u0010¨\u0006$"}, m122960d2 = {"Lcom/expedia/cars/domain/CarSearchResultsQueryUseCase$Parameters;", "Lcom/expedia/cars/domain/PaginationInteractor$Parameters;", "Lrl/g$j;", "Lmd0/wv2;", "primaryCarCriteriaInput", "Lmd0/ge3;", "shoppingSearchCriteriaInput", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "<init>", "(Lmd0/wv2;Lmd0/ge3;Lmd0/db3;)V", "component1", "()Lmd0/wv2;", "component2", "()Lmd0/ge3;", "component3", "()Lmd0/db3;", "copy", "(Lmd0/wv2;Lmd0/ge3;Lmd0/db3;)Lcom/expedia/cars/domain/CarSearchResultsQueryUseCase$Parameters;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd0/wv2;", "getPrimaryCarCriteriaInput", "Lmd0/ge3;", "getShoppingSearchCriteriaInput", "Lmd0/db3;", "getShoppingContext", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Parameters implements PaginationInteractor.Parameters<CarsSearchResultsQuery.CarSearchListing> {
        public static final int $stable = 8;

        @NotNull
        private final PrimaryCarCriteriaInput primaryCarCriteriaInput;
        private final ShoppingContextInput shoppingContext;

        @NotNull
        private final ShoppingSearchCriteriaInput shoppingSearchCriteriaInput;

        public Parameters(@NotNull PrimaryCarCriteriaInput primaryCarCriteriaInput, @NotNull ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, ShoppingContextInput shoppingContextInput) {
            Intrinsics.checkNotNullParameter(primaryCarCriteriaInput, "primaryCarCriteriaInput");
            Intrinsics.checkNotNullParameter(shoppingSearchCriteriaInput, "shoppingSearchCriteriaInput");
            this.primaryCarCriteriaInput = primaryCarCriteriaInput;
            this.shoppingSearchCriteriaInput = shoppingSearchCriteriaInput;
            this.shoppingContext = shoppingContextInput;
        }

        public static /* synthetic */ Parameters copy$default(Parameters parameters, PrimaryCarCriteriaInput primaryCarCriteriaInput, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, ShoppingContextInput shoppingContextInput, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                primaryCarCriteriaInput = parameters.primaryCarCriteriaInput;
            }
            if ((i14 & 2) != 0) {
                shoppingSearchCriteriaInput = parameters.shoppingSearchCriteriaInput;
            }
            if ((i14 & 4) != 0) {
                shoppingContextInput = parameters.shoppingContext;
            }
            return parameters.copy(primaryCarCriteriaInput, shoppingSearchCriteriaInput, shoppingContextInput);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final PrimaryCarCriteriaInput getPrimaryCarCriteriaInput() {
            return this.primaryCarCriteriaInput;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final ShoppingSearchCriteriaInput getShoppingSearchCriteriaInput() {
            return this.shoppingSearchCriteriaInput;
        }

        /* renamed from: component3, reason: from getter */
        public final ShoppingContextInput getShoppingContext() {
            return this.shoppingContext;
        }

        @NotNull
        public final Parameters copy(@NotNull PrimaryCarCriteriaInput primaryCarCriteriaInput, @NotNull ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, ShoppingContextInput shoppingContext) {
            Intrinsics.checkNotNullParameter(primaryCarCriteriaInput, "primaryCarCriteriaInput");
            Intrinsics.checkNotNullParameter(shoppingSearchCriteriaInput, "shoppingSearchCriteriaInput");
            return new Parameters(primaryCarCriteriaInput, shoppingSearchCriteriaInput, shoppingContext);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Parameters)) {
                return false;
            }
            Parameters parameters = (Parameters) other;
            return Intrinsics.m123810e(this.primaryCarCriteriaInput, parameters.primaryCarCriteriaInput) && Intrinsics.m123810e(this.shoppingSearchCriteriaInput, parameters.shoppingSearchCriteriaInput) && Intrinsics.m123810e(this.shoppingContext, parameters.shoppingContext);
        }

        @NotNull
        public final PrimaryCarCriteriaInput getPrimaryCarCriteriaInput() {
            return this.primaryCarCriteriaInput;
        }

        public final ShoppingContextInput getShoppingContext() {
            return this.shoppingContext;
        }

        @NotNull
        public final ShoppingSearchCriteriaInput getShoppingSearchCriteriaInput() {
            return this.shoppingSearchCriteriaInput;
        }

        public int hashCode() {
            int iHashCode = ((this.primaryCarCriteriaInput.hashCode() * 31) + this.shoppingSearchCriteriaInput.hashCode()) * 31;
            ShoppingContextInput shoppingContextInput = this.shoppingContext;
            return iHashCode + (shoppingContextInput == null ? 0 : shoppingContextInput.hashCode());
        }

        @NotNull
        public String toString() {
            return "Parameters(primaryCarCriteriaInput=" + this.primaryCarCriteriaInput + ", shoppingSearchCriteriaInput=" + this.shoppingSearchCriteriaInput + ", shoppingContext=" + this.shoppingContext + ")";
        }

        public /* synthetic */ Parameters(PrimaryCarCriteriaInput primaryCarCriteriaInput, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, ShoppingContextInput shoppingContextInput, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(primaryCarCriteriaInput, shoppingSearchCriteriaInput, (i14 & 4) != 0 ? null : shoppingContextInput);
        }
    }
}
