package td2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.PaginationInput;
import md0.ProductShoppingCriteriaInput;
import md0.PropertyMarketingInfoInput;
import md0.PropertySearchCriteriaInput;
import md0.PropertyShopOptionsInput;
import md0.ShoppingContextInput;
import org.jetbrains.annotations.NotNull;
import vz2.AbstractC78634e;

/* compiled from: LodgingPropertiesInputState.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011Jb\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eHÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b#\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b'\u00100\u001a\u0004\b,\u00101R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u001f\u00102\u001a\u0004\b%\u00103¨\u00064"}, m122960d2 = {"Ltd2/b;", "", "Lmd0/w23;", "propertySearchCriteria", "Lmd0/q13;", "marketing", "Lmd0/ty2;", "productShoppingCriteriaInput", "Lmd0/h33;", "propertyShopOptions", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lmd0/fm2;", "paginationInput", "Lvz2/e;", "batching", "<init>", "(Lmd0/w23;Lmd0/q13;Lmd0/ty2;Lmd0/h33;Lmd0/db3;Lmd0/fm2;Lvz2/e;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/w23;Lmd0/q13;Lmd0/ty2;Lmd0/h33;Lmd0/db3;Lmd0/fm2;Lvz2/e;)Ltd2/b;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd0/w23;", "g", "()Lmd0/w23;", "b", "Lmd0/q13;", "d", "()Lmd0/q13;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/ty2;", PhoneLaunchActivity.TAG, "()Lmd0/ty2;", "Lmd0/h33;", "h", "()Lmd0/h33;", "e", "Lmd0/db3;", "i", "()Lmd0/db3;", "Lmd0/fm2;", "()Lmd0/fm2;", "Lvz2/e;", "()Lvz2/e;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: td2.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class LodgingPropertiesInputState {

    /* renamed from: h */
    public static final int f289511h = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final PropertySearchCriteriaInput propertySearchCriteria;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final PropertyMarketingInfoInput marketing;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ProductShoppingCriteriaInput productShoppingCriteriaInput;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final PropertyShopOptionsInput propertyShopOptions;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ShoppingContextInput shoppingContext;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final PaginationInput paginationInput;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC78634e batching;

    public LodgingPropertiesInputState() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    /* renamed from: b */
    public static /* synthetic */ LodgingPropertiesInputState m225337b(LodgingPropertiesInputState lodgingPropertiesInputState, PropertySearchCriteriaInput propertySearchCriteriaInput, PropertyMarketingInfoInput propertyMarketingInfoInput, ProductShoppingCriteriaInput productShoppingCriteriaInput, PropertyShopOptionsInput h33Var, ShoppingContextInput shoppingContextInput, PaginationInput paginationInput, AbstractC78634e abstractC78634e, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            propertySearchCriteriaInput = lodgingPropertiesInputState.propertySearchCriteria;
        }
        if ((i14 & 2) != 0) {
            propertyMarketingInfoInput = lodgingPropertiesInputState.marketing;
        }
        if ((i14 & 4) != 0) {
            productShoppingCriteriaInput = lodgingPropertiesInputState.productShoppingCriteriaInput;
        }
        if ((i14 & 8) != 0) {
            h33Var = lodgingPropertiesInputState.propertyShopOptions;
        }
        if ((i14 & 16) != 0) {
            shoppingContextInput = lodgingPropertiesInputState.shoppingContext;
        }
        if ((i14 & 32) != 0) {
            paginationInput = lodgingPropertiesInputState.paginationInput;
        }
        if ((i14 & 64) != 0) {
            abstractC78634e = lodgingPropertiesInputState.batching;
        }
        PaginationInput paginationInput2 = paginationInput;
        AbstractC78634e abstractC78634e2 = abstractC78634e;
        ShoppingContextInput shoppingContextInput2 = shoppingContextInput;
        ProductShoppingCriteriaInput productShoppingCriteriaInput2 = productShoppingCriteriaInput;
        return lodgingPropertiesInputState.m225338a(propertySearchCriteriaInput, propertyMarketingInfoInput, productShoppingCriteriaInput2, h33Var, shoppingContextInput2, paginationInput2, abstractC78634e2);
    }

    @NotNull
    /* renamed from: a */
    public final LodgingPropertiesInputState m225338a(PropertySearchCriteriaInput propertySearchCriteria, PropertyMarketingInfoInput marketing, ProductShoppingCriteriaInput productShoppingCriteriaInput, PropertyShopOptionsInput propertyShopOptions, ShoppingContextInput shoppingContext, PaginationInput paginationInput, @NotNull AbstractC78634e batching) {
        Intrinsics.checkNotNullParameter(batching, "batching");
        return new LodgingPropertiesInputState(propertySearchCriteria, marketing, productShoppingCriteriaInput, propertyShopOptions, shoppingContext, paginationInput, batching);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final AbstractC78634e getBatching() {
        return this.batching;
    }

    /* renamed from: d, reason: from getter */
    public final PropertyMarketingInfoInput getMarketing() {
        return this.marketing;
    }

    /* renamed from: e, reason: from getter */
    public final PaginationInput getPaginationInput() {
        return this.paginationInput;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingPropertiesInputState)) {
            return false;
        }
        LodgingPropertiesInputState lodgingPropertiesInputState = (LodgingPropertiesInputState) other;
        return Intrinsics.m123810e(this.propertySearchCriteria, lodgingPropertiesInputState.propertySearchCriteria) && Intrinsics.m123810e(this.marketing, lodgingPropertiesInputState.marketing) && Intrinsics.m123810e(this.productShoppingCriteriaInput, lodgingPropertiesInputState.productShoppingCriteriaInput) && Intrinsics.m123810e(this.propertyShopOptions, lodgingPropertiesInputState.propertyShopOptions) && Intrinsics.m123810e(this.shoppingContext, lodgingPropertiesInputState.shoppingContext) && Intrinsics.m123810e(this.paginationInput, lodgingPropertiesInputState.paginationInput) && Intrinsics.m123810e(this.batching, lodgingPropertiesInputState.batching);
    }

    /* renamed from: f, reason: from getter */
    public final ProductShoppingCriteriaInput getProductShoppingCriteriaInput() {
        return this.productShoppingCriteriaInput;
    }

    /* renamed from: g, reason: from getter */
    public final PropertySearchCriteriaInput getPropertySearchCriteria() {
        return this.propertySearchCriteria;
    }

    /* renamed from: h, reason: from getter */
    public final PropertyShopOptionsInput getPropertyShopOptions() {
        return this.propertyShopOptions;
    }

    public int hashCode() {
        PropertySearchCriteriaInput propertySearchCriteriaInput = this.propertySearchCriteria;
        int iHashCode = (propertySearchCriteriaInput == null ? 0 : propertySearchCriteriaInput.hashCode()) * 31;
        PropertyMarketingInfoInput propertyMarketingInfoInput = this.marketing;
        int iHashCode2 = (iHashCode + (propertyMarketingInfoInput == null ? 0 : propertyMarketingInfoInput.hashCode())) * 31;
        ProductShoppingCriteriaInput productShoppingCriteriaInput = this.productShoppingCriteriaInput;
        int iHashCode3 = (iHashCode2 + (productShoppingCriteriaInput == null ? 0 : productShoppingCriteriaInput.hashCode())) * 31;
        PropertyShopOptionsInput h33Var = this.propertyShopOptions;
        int iHashCode4 = (iHashCode3 + (h33Var == null ? 0 : h33Var.hashCode())) * 31;
        ShoppingContextInput shoppingContextInput = this.shoppingContext;
        int iHashCode5 = (iHashCode4 + (shoppingContextInput == null ? 0 : shoppingContextInput.hashCode())) * 31;
        PaginationInput paginationInput = this.paginationInput;
        return ((iHashCode5 + (paginationInput != null ? paginationInput.hashCode() : 0)) * 31) + this.batching.hashCode();
    }

    /* renamed from: i, reason: from getter */
    public final ShoppingContextInput getShoppingContext() {
        return this.shoppingContext;
    }

    @NotNull
    public String toString() {
        return "LodgingPropertiesInputState(propertySearchCriteria=" + this.propertySearchCriteria + ", marketing=" + this.marketing + ", productShoppingCriteriaInput=" + this.productShoppingCriteriaInput + ", propertyShopOptions=" + this.propertyShopOptions + ", shoppingContext=" + this.shoppingContext + ", paginationInput=" + this.paginationInput + ", batching=" + this.batching + ")";
    }

    public LodgingPropertiesInputState(PropertySearchCriteriaInput propertySearchCriteriaInput, PropertyMarketingInfoInput propertyMarketingInfoInput, ProductShoppingCriteriaInput productShoppingCriteriaInput, PropertyShopOptionsInput h33Var, ShoppingContextInput shoppingContextInput, PaginationInput paginationInput, @NotNull AbstractC78634e batching) {
        Intrinsics.checkNotNullParameter(batching, "batching");
        this.propertySearchCriteria = propertySearchCriteriaInput;
        this.marketing = propertyMarketingInfoInput;
        this.productShoppingCriteriaInput = productShoppingCriteriaInput;
        this.propertyShopOptions = h33Var;
        this.shoppingContext = shoppingContextInput;
        this.paginationInput = paginationInput;
        this.batching = batching;
    }

    public /* synthetic */ LodgingPropertiesInputState(PropertySearchCriteriaInput propertySearchCriteriaInput, PropertyMarketingInfoInput propertyMarketingInfoInput, ProductShoppingCriteriaInput productShoppingCriteriaInput, PropertyShopOptionsInput h33Var, ShoppingContextInput shoppingContextInput, PaginationInput paginationInput, AbstractC78634e abstractC78634e, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : propertySearchCriteriaInput, (i14 & 2) != 0 ? null : propertyMarketingInfoInput, (i14 & 4) != 0 ? null : productShoppingCriteriaInput, (i14 & 8) != 0 ? null : h33Var, (i14 & 16) != 0 ? null : shoppingContextInput, (i14 & 32) != 0 ? null : paginationInput, (i14 & 64) != 0 ? AbstractC78634e.b.f322201b : abstractC78634e);
    }
}
