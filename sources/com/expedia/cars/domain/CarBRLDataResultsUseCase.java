package com.expedia.cars.domain;

import aw3.InterfaceC5604i;
import com.expedia.cars.network.search.CarsSearchRepository;
import com.expedia.cars.utils.Navigation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.ProductShoppingCriteriaInput;
import md0.SponsoredContentContextInput;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import x20.BrandResultsListingCarsAdQuery;

/* compiled from: CarBRLDataResultsUseCase.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001:\u0001\u000eB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/cars/domain/CarBRLDataResultsUseCase;", "", "Lcom/expedia/cars/network/search/CarsSearchRepository;", "carSearchRepository", "<init>", "(Lcom/expedia/cars/network/search/CarsSearchRepository;)V", "Lcom/expedia/cars/domain/CarBRLDataResultsUseCase$CarBRLRequest;", Navigation.CAR_SEARCH_PARAMS, "Law3/i;", "Luz2/d;", "Lx20/b$c;", "doWork", "(Lcom/expedia/cars/domain/CarBRLDataResultsUseCase$CarBRLRequest;)Law3/i;", "Lcom/expedia/cars/network/search/CarsSearchRepository;", "CarBRLRequest", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public class CarBRLDataResultsUseCase {
    public static final int $stable = 8;

    @NotNull
    private final CarsSearchRepository carSearchRepository;

    /* compiled from: CarBRLDataResultsUseCase.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/cars/domain/CarBRLDataResultsUseCase$CarBRLRequest;", "", "Lmd0/sl3;", "sponsoredContentContextInput", "Lmd0/ty2;", "productShoppingCriteriaInput", "<init>", "(Lmd0/sl3;Lmd0/ty2;)V", "component1", "()Lmd0/sl3;", "component2", "()Lmd0/ty2;", "copy", "(Lmd0/sl3;Lmd0/ty2;)Lcom/expedia/cars/domain/CarBRLDataResultsUseCase$CarBRLRequest;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd0/sl3;", "getSponsoredContentContextInput", "Lmd0/ty2;", "getProductShoppingCriteriaInput", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class CarBRLRequest {
        public static final int $stable = 8;
        private final ProductShoppingCriteriaInput productShoppingCriteriaInput;

        @NotNull
        private final SponsoredContentContextInput sponsoredContentContextInput;

        public CarBRLRequest(@NotNull SponsoredContentContextInput sponsoredContentContextInput, ProductShoppingCriteriaInput productShoppingCriteriaInput) {
            Intrinsics.checkNotNullParameter(sponsoredContentContextInput, "sponsoredContentContextInput");
            this.sponsoredContentContextInput = sponsoredContentContextInput;
            this.productShoppingCriteriaInput = productShoppingCriteriaInput;
        }

        public static /* synthetic */ CarBRLRequest copy$default(CarBRLRequest carBRLRequest, SponsoredContentContextInput sponsoredContentContextInput, ProductShoppingCriteriaInput productShoppingCriteriaInput, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                sponsoredContentContextInput = carBRLRequest.sponsoredContentContextInput;
            }
            if ((i14 & 2) != 0) {
                productShoppingCriteriaInput = carBRLRequest.productShoppingCriteriaInput;
            }
            return carBRLRequest.copy(sponsoredContentContextInput, productShoppingCriteriaInput);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final SponsoredContentContextInput getSponsoredContentContextInput() {
            return this.sponsoredContentContextInput;
        }

        /* renamed from: component2, reason: from getter */
        public final ProductShoppingCriteriaInput getProductShoppingCriteriaInput() {
            return this.productShoppingCriteriaInput;
        }

        @NotNull
        public final CarBRLRequest copy(@NotNull SponsoredContentContextInput sponsoredContentContextInput, ProductShoppingCriteriaInput productShoppingCriteriaInput) {
            Intrinsics.checkNotNullParameter(sponsoredContentContextInput, "sponsoredContentContextInput");
            return new CarBRLRequest(sponsoredContentContextInput, productShoppingCriteriaInput);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CarBRLRequest)) {
                return false;
            }
            CarBRLRequest carBRLRequest = (CarBRLRequest) other;
            return Intrinsics.m123810e(this.sponsoredContentContextInput, carBRLRequest.sponsoredContentContextInput) && Intrinsics.m123810e(this.productShoppingCriteriaInput, carBRLRequest.productShoppingCriteriaInput);
        }

        public final ProductShoppingCriteriaInput getProductShoppingCriteriaInput() {
            return this.productShoppingCriteriaInput;
        }

        @NotNull
        public final SponsoredContentContextInput getSponsoredContentContextInput() {
            return this.sponsoredContentContextInput;
        }

        public int hashCode() {
            int iHashCode = this.sponsoredContentContextInput.hashCode() * 31;
            ProductShoppingCriteriaInput productShoppingCriteriaInput = this.productShoppingCriteriaInput;
            return iHashCode + (productShoppingCriteriaInput == null ? 0 : productShoppingCriteriaInput.hashCode());
        }

        @NotNull
        public String toString() {
            return "CarBRLRequest(sponsoredContentContextInput=" + this.sponsoredContentContextInput + ", productShoppingCriteriaInput=" + this.productShoppingCriteriaInput + ")";
        }
    }

    public CarBRLDataResultsUseCase(@NotNull CarsSearchRepository carSearchRepository) {
        Intrinsics.checkNotNullParameter(carSearchRepository, "carSearchRepository");
        this.carSearchRepository = carSearchRepository;
    }

    @NotNull
    public final InterfaceC5604i<AbstractC76863d<BrandResultsListingCarsAdQuery.Data>> doWork(@NotNull CarBRLRequest params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return this.carSearchRepository.carBRLData(params.getSponsoredContentContextInput(), params.getProductShoppingCriteriaInput());
    }
}
