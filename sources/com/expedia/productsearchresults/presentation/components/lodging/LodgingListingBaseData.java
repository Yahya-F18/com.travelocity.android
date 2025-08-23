package com.expedia.productsearchresults.presentation.components.lodging;

import br2.InterfaceC6925j;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.PropertySearchCriteriaInput;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import s72.UISPrimePageIdentity;
import td2.LodgingPropertiesInputState;

/* compiled from: LodgingListBaseDataProvider.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JF\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b)\u0010\u0013R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010*\u001a\u0004\b+\u0010\u0015R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010,\u001a\u0004\b-\u0010\u0017¨\u0006."}, m122960d2 = {"Lcom/expedia/productsearchresults/presentation/components/lodging/LodgingListingBaseData;", "", "Ltd2/b;", "propertiesInputState", "Lmd0/w23;", "propertySearchCriteriaInput", "Lmd0/ge3;", "shoppingSearchCriteriaInput", "Lbr2/j;", "sortAndFilterFooterProvider", "Ls72/s;", "uisPrimePageIdentity", "<init>", "(Ltd2/b;Lmd0/w23;Lmd0/ge3;Lbr2/j;Ls72/s;)V", "component1", "()Ltd2/b;", "component2", "()Lmd0/w23;", "component3", "()Lmd0/ge3;", "component4", "()Lbr2/j;", "component5", "()Ls72/s;", "copy", "(Ltd2/b;Lmd0/w23;Lmd0/ge3;Lbr2/j;Ls72/s;)Lcom/expedia/productsearchresults/presentation/components/lodging/LodgingListingBaseData;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ltd2/b;", "getPropertiesInputState", "Lmd0/w23;", "getPropertySearchCriteriaInput", "Lmd0/ge3;", "getShoppingSearchCriteriaInput", "Lbr2/j;", "getSortAndFilterFooterProvider", "Ls72/s;", "getUisPrimePageIdentity", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class LodgingListingBaseData {
    public static final int $stable = 8;

    @NotNull
    private final LodgingPropertiesInputState propertiesInputState;
    private final PropertySearchCriteriaInput propertySearchCriteriaInput;
    private final ShoppingSearchCriteriaInput shoppingSearchCriteriaInput;

    @NotNull
    private final InterfaceC6925j sortAndFilterFooterProvider;

    @NotNull
    private final UISPrimePageIdentity uisPrimePageIdentity;

    public LodgingListingBaseData(@NotNull LodgingPropertiesInputState propertiesInputState, PropertySearchCriteriaInput propertySearchCriteriaInput, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, @NotNull InterfaceC6925j sortAndFilterFooterProvider, @NotNull UISPrimePageIdentity uisPrimePageIdentity) {
        Intrinsics.checkNotNullParameter(propertiesInputState, "propertiesInputState");
        Intrinsics.checkNotNullParameter(sortAndFilterFooterProvider, "sortAndFilterFooterProvider");
        Intrinsics.checkNotNullParameter(uisPrimePageIdentity, "uisPrimePageIdentity");
        this.propertiesInputState = propertiesInputState;
        this.propertySearchCriteriaInput = propertySearchCriteriaInput;
        this.shoppingSearchCriteriaInput = shoppingSearchCriteriaInput;
        this.sortAndFilterFooterProvider = sortAndFilterFooterProvider;
        this.uisPrimePageIdentity = uisPrimePageIdentity;
    }

    public static /* synthetic */ LodgingListingBaseData copy$default(LodgingListingBaseData lodgingListingBaseData, LodgingPropertiesInputState lodgingPropertiesInputState, PropertySearchCriteriaInput propertySearchCriteriaInput, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, InterfaceC6925j interfaceC6925j, UISPrimePageIdentity uISPrimePageIdentity, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            lodgingPropertiesInputState = lodgingListingBaseData.propertiesInputState;
        }
        if ((i14 & 2) != 0) {
            propertySearchCriteriaInput = lodgingListingBaseData.propertySearchCriteriaInput;
        }
        if ((i14 & 4) != 0) {
            shoppingSearchCriteriaInput = lodgingListingBaseData.shoppingSearchCriteriaInput;
        }
        if ((i14 & 8) != 0) {
            interfaceC6925j = lodgingListingBaseData.sortAndFilterFooterProvider;
        }
        if ((i14 & 16) != 0) {
            uISPrimePageIdentity = lodgingListingBaseData.uisPrimePageIdentity;
        }
        UISPrimePageIdentity uISPrimePageIdentity2 = uISPrimePageIdentity;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInput2 = shoppingSearchCriteriaInput;
        return lodgingListingBaseData.copy(lodgingPropertiesInputState, propertySearchCriteriaInput, shoppingSearchCriteriaInput2, interfaceC6925j, uISPrimePageIdentity2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final LodgingPropertiesInputState getPropertiesInputState() {
        return this.propertiesInputState;
    }

    /* renamed from: component2, reason: from getter */
    public final PropertySearchCriteriaInput getPropertySearchCriteriaInput() {
        return this.propertySearchCriteriaInput;
    }

    /* renamed from: component3, reason: from getter */
    public final ShoppingSearchCriteriaInput getShoppingSearchCriteriaInput() {
        return this.shoppingSearchCriteriaInput;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final InterfaceC6925j getSortAndFilterFooterProvider() {
        return this.sortAndFilterFooterProvider;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final UISPrimePageIdentity getUisPrimePageIdentity() {
        return this.uisPrimePageIdentity;
    }

    @NotNull
    public final LodgingListingBaseData copy(@NotNull LodgingPropertiesInputState propertiesInputState, PropertySearchCriteriaInput propertySearchCriteriaInput, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, @NotNull InterfaceC6925j sortAndFilterFooterProvider, @NotNull UISPrimePageIdentity uisPrimePageIdentity) {
        Intrinsics.checkNotNullParameter(propertiesInputState, "propertiesInputState");
        Intrinsics.checkNotNullParameter(sortAndFilterFooterProvider, "sortAndFilterFooterProvider");
        Intrinsics.checkNotNullParameter(uisPrimePageIdentity, "uisPrimePageIdentity");
        return new LodgingListingBaseData(propertiesInputState, propertySearchCriteriaInput, shoppingSearchCriteriaInput, sortAndFilterFooterProvider, uisPrimePageIdentity);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingListingBaseData)) {
            return false;
        }
        LodgingListingBaseData lodgingListingBaseData = (LodgingListingBaseData) other;
        return Intrinsics.m123810e(this.propertiesInputState, lodgingListingBaseData.propertiesInputState) && Intrinsics.m123810e(this.propertySearchCriteriaInput, lodgingListingBaseData.propertySearchCriteriaInput) && Intrinsics.m123810e(this.shoppingSearchCriteriaInput, lodgingListingBaseData.shoppingSearchCriteriaInput) && Intrinsics.m123810e(this.sortAndFilterFooterProvider, lodgingListingBaseData.sortAndFilterFooterProvider) && Intrinsics.m123810e(this.uisPrimePageIdentity, lodgingListingBaseData.uisPrimePageIdentity);
    }

    @NotNull
    public final LodgingPropertiesInputState getPropertiesInputState() {
        return this.propertiesInputState;
    }

    public final PropertySearchCriteriaInput getPropertySearchCriteriaInput() {
        return this.propertySearchCriteriaInput;
    }

    public final ShoppingSearchCriteriaInput getShoppingSearchCriteriaInput() {
        return this.shoppingSearchCriteriaInput;
    }

    @NotNull
    public final InterfaceC6925j getSortAndFilterFooterProvider() {
        return this.sortAndFilterFooterProvider;
    }

    @NotNull
    public final UISPrimePageIdentity getUisPrimePageIdentity() {
        return this.uisPrimePageIdentity;
    }

    public int hashCode() {
        int iHashCode = this.propertiesInputState.hashCode() * 31;
        PropertySearchCriteriaInput propertySearchCriteriaInput = this.propertySearchCriteriaInput;
        int iHashCode2 = (iHashCode + (propertySearchCriteriaInput == null ? 0 : propertySearchCriteriaInput.hashCode())) * 31;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInput = this.shoppingSearchCriteriaInput;
        return ((((iHashCode2 + (shoppingSearchCriteriaInput != null ? shoppingSearchCriteriaInput.hashCode() : 0)) * 31) + this.sortAndFilterFooterProvider.hashCode()) * 31) + this.uisPrimePageIdentity.hashCode();
    }

    @NotNull
    public String toString() {
        return "LodgingListingBaseData(propertiesInputState=" + this.propertiesInputState + ", propertySearchCriteriaInput=" + this.propertySearchCriteriaInput + ", shoppingSearchCriteriaInput=" + this.shoppingSearchCriteriaInput + ", sortAndFilterFooterProvider=" + this.sortAndFilterFooterProvider + ", uisPrimePageIdentity=" + this.uisPrimePageIdentity + ")";
    }
}
