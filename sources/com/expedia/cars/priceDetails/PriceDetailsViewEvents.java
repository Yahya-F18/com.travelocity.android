package com.expedia.cars.priceDetails;

import com.expedia.cars.data.details.CarActionableItem;
import com.expedia.cars.data.details.PriceSummary;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tl.CarAnalytics;

/* compiled from: PriceDetailsState.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/cars/priceDetails/PriceDetailsViewEvents;", "", "<init>", "()V", "SendAnalytics", "FirePrepareCheckoutMutation", "HideNoInternetDialogue", "HideErrorDialogue", "Lcom/expedia/cars/priceDetails/PriceDetailsViewEvents$FirePrepareCheckoutMutation;", "Lcom/expedia/cars/priceDetails/PriceDetailsViewEvents$HideErrorDialogue;", "Lcom/expedia/cars/priceDetails/PriceDetailsViewEvents$HideNoInternetDialogue;", "Lcom/expedia/cars/priceDetails/PriceDetailsViewEvents$SendAnalytics;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class PriceDetailsViewEvents {
    public static final int $stable = 0;

    /* compiled from: PriceDetailsState.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/cars/priceDetails/PriceDetailsViewEvents$FirePrepareCheckoutMutation;", "Lcom/expedia/cars/priceDetails/PriceDetailsViewEvents;", "carDetailsOfferToken", "", "carDetailsPriceSummary", "Lcom/expedia/cars/data/details/PriceSummary;", "carReserveAction", "Lcom/expedia/cars/data/details/CarActionableItem;", "<init>", "(Ljava/lang/String;Lcom/expedia/cars/data/details/PriceSummary;Lcom/expedia/cars/data/details/CarActionableItem;)V", "getCarDetailsOfferToken", "()Ljava/lang/String;", "getCarDetailsPriceSummary", "()Lcom/expedia/cars/data/details/PriceSummary;", "getCarReserveAction", "()Lcom/expedia/cars/data/details/CarActionableItem;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class FirePrepareCheckoutMutation extends PriceDetailsViewEvents {
        public static final int $stable = 8;
        private final String carDetailsOfferToken;

        @NotNull
        private final PriceSummary carDetailsPriceSummary;
        private final CarActionableItem carReserveAction;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FirePrepareCheckoutMutation(String str, @NotNull PriceSummary carDetailsPriceSummary, CarActionableItem carActionableItem) {
            super(null);
            Intrinsics.checkNotNullParameter(carDetailsPriceSummary, "carDetailsPriceSummary");
            this.carDetailsOfferToken = str;
            this.carDetailsPriceSummary = carDetailsPriceSummary;
            this.carReserveAction = carActionableItem;
        }

        public static /* synthetic */ FirePrepareCheckoutMutation copy$default(FirePrepareCheckoutMutation firePrepareCheckoutMutation, String str, PriceSummary priceSummary, CarActionableItem carActionableItem, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = firePrepareCheckoutMutation.carDetailsOfferToken;
            }
            if ((i14 & 2) != 0) {
                priceSummary = firePrepareCheckoutMutation.carDetailsPriceSummary;
            }
            if ((i14 & 4) != 0) {
                carActionableItem = firePrepareCheckoutMutation.carReserveAction;
            }
            return firePrepareCheckoutMutation.copy(str, priceSummary, carActionableItem);
        }

        /* renamed from: component1, reason: from getter */
        public final String getCarDetailsOfferToken() {
            return this.carDetailsOfferToken;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final PriceSummary getCarDetailsPriceSummary() {
            return this.carDetailsPriceSummary;
        }

        /* renamed from: component3, reason: from getter */
        public final CarActionableItem getCarReserveAction() {
            return this.carReserveAction;
        }

        @NotNull
        public final FirePrepareCheckoutMutation copy(String carDetailsOfferToken, @NotNull PriceSummary carDetailsPriceSummary, CarActionableItem carReserveAction) {
            Intrinsics.checkNotNullParameter(carDetailsPriceSummary, "carDetailsPriceSummary");
            return new FirePrepareCheckoutMutation(carDetailsOfferToken, carDetailsPriceSummary, carReserveAction);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FirePrepareCheckoutMutation)) {
                return false;
            }
            FirePrepareCheckoutMutation firePrepareCheckoutMutation = (FirePrepareCheckoutMutation) other;
            return Intrinsics.m123810e(this.carDetailsOfferToken, firePrepareCheckoutMutation.carDetailsOfferToken) && Intrinsics.m123810e(this.carDetailsPriceSummary, firePrepareCheckoutMutation.carDetailsPriceSummary) && Intrinsics.m123810e(this.carReserveAction, firePrepareCheckoutMutation.carReserveAction);
        }

        public final String getCarDetailsOfferToken() {
            return this.carDetailsOfferToken;
        }

        @NotNull
        public final PriceSummary getCarDetailsPriceSummary() {
            return this.carDetailsPriceSummary;
        }

        public final CarActionableItem getCarReserveAction() {
            return this.carReserveAction;
        }

        public int hashCode() {
            String str = this.carDetailsOfferToken;
            int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.carDetailsPriceSummary.hashCode()) * 31;
            CarActionableItem carActionableItem = this.carReserveAction;
            return iHashCode + (carActionableItem != null ? carActionableItem.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FirePrepareCheckoutMutation(carDetailsOfferToken=" + this.carDetailsOfferToken + ", carDetailsPriceSummary=" + this.carDetailsPriceSummary + ", carReserveAction=" + this.carReserveAction + ")";
        }
    }

    /* compiled from: PriceDetailsState.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/cars/priceDetails/PriceDetailsViewEvents$HideErrorDialogue;", "Lcom/expedia/cars/priceDetails/PriceDetailsViewEvents;", "showErrorDialogue", "", "<init>", "(Z)V", "getShowErrorDialogue", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class HideErrorDialogue extends PriceDetailsViewEvents {
        public static final int $stable = 0;
        private final boolean showErrorDialogue;

        public HideErrorDialogue() {
            this(false, 1, null);
        }

        public static /* synthetic */ HideErrorDialogue copy$default(HideErrorDialogue hideErrorDialogue, boolean z14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                z14 = hideErrorDialogue.showErrorDialogue;
            }
            return hideErrorDialogue.copy(z14);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getShowErrorDialogue() {
            return this.showErrorDialogue;
        }

        @NotNull
        public final HideErrorDialogue copy(boolean showErrorDialogue) {
            return new HideErrorDialogue(showErrorDialogue);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HideErrorDialogue) && this.showErrorDialogue == ((HideErrorDialogue) other).showErrorDialogue;
        }

        public final boolean getShowErrorDialogue() {
            return this.showErrorDialogue;
        }

        public int hashCode() {
            return Boolean.hashCode(this.showErrorDialogue);
        }

        @NotNull
        public String toString() {
            return "HideErrorDialogue(showErrorDialogue=" + this.showErrorDialogue + ")";
        }

        public HideErrorDialogue(boolean z14) {
            super(null);
            this.showErrorDialogue = z14;
        }

        public /* synthetic */ HideErrorDialogue(boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? false : z14);
        }
    }

    /* compiled from: PriceDetailsState.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/cars/priceDetails/PriceDetailsViewEvents$HideNoInternetDialogue;", "Lcom/expedia/cars/priceDetails/PriceDetailsViewEvents;", "showNoInternetDialogue", "", "<init>", "(Z)V", "getShowNoInternetDialogue", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class HideNoInternetDialogue extends PriceDetailsViewEvents {
        public static final int $stable = 0;
        private final boolean showNoInternetDialogue;

        public HideNoInternetDialogue() {
            this(false, 1, null);
        }

        public static /* synthetic */ HideNoInternetDialogue copy$default(HideNoInternetDialogue hideNoInternetDialogue, boolean z14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                z14 = hideNoInternetDialogue.showNoInternetDialogue;
            }
            return hideNoInternetDialogue.copy(z14);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getShowNoInternetDialogue() {
            return this.showNoInternetDialogue;
        }

        @NotNull
        public final HideNoInternetDialogue copy(boolean showNoInternetDialogue) {
            return new HideNoInternetDialogue(showNoInternetDialogue);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HideNoInternetDialogue) && this.showNoInternetDialogue == ((HideNoInternetDialogue) other).showNoInternetDialogue;
        }

        public final boolean getShowNoInternetDialogue() {
            return this.showNoInternetDialogue;
        }

        public int hashCode() {
            return Boolean.hashCode(this.showNoInternetDialogue);
        }

        @NotNull
        public String toString() {
            return "HideNoInternetDialogue(showNoInternetDialogue=" + this.showNoInternetDialogue + ")";
        }

        public HideNoInternetDialogue(boolean z14) {
            super(null);
            this.showNoInternetDialogue = z14;
        }

        public /* synthetic */ HideNoInternetDialogue(boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? false : z14);
        }
    }

    /* compiled from: PriceDetailsState.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/cars/priceDetails/PriceDetailsViewEvents$SendAnalytics;", "Lcom/expedia/cars/priceDetails/PriceDetailsViewEvents;", "Ltl/j;", "carAnalytics", "<init>", "(Ltl/j;)V", "component1", "()Ltl/j;", "copy", "(Ltl/j;)Lcom/expedia/cars/priceDetails/PriceDetailsViewEvents$SendAnalytics;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ltl/j;", "getCarAnalytics", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class SendAnalytics extends PriceDetailsViewEvents {
        public static final int $stable = CarAnalytics.f294720g;
        private final CarAnalytics carAnalytics;

        public SendAnalytics(CarAnalytics carAnalytics) {
            super(null);
            this.carAnalytics = carAnalytics;
        }

        public static /* synthetic */ SendAnalytics copy$default(SendAnalytics sendAnalytics, CarAnalytics carAnalytics, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                carAnalytics = sendAnalytics.carAnalytics;
            }
            return sendAnalytics.copy(carAnalytics);
        }

        /* renamed from: component1, reason: from getter */
        public final CarAnalytics getCarAnalytics() {
            return this.carAnalytics;
        }

        @NotNull
        public final SendAnalytics copy(CarAnalytics carAnalytics) {
            return new SendAnalytics(carAnalytics);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SendAnalytics) && Intrinsics.m123810e(this.carAnalytics, ((SendAnalytics) other).carAnalytics);
        }

        public final CarAnalytics getCarAnalytics() {
            return this.carAnalytics;
        }

        public int hashCode() {
            CarAnalytics carAnalytics = this.carAnalytics;
            if (carAnalytics == null) {
                return 0;
            }
            return carAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "SendAnalytics(carAnalytics=" + this.carAnalytics + ")";
        }
    }

    public /* synthetic */ PriceDetailsViewEvents(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private PriceDetailsViewEvents() {
    }
}
