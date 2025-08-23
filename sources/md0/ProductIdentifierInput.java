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

/* compiled from: ProductIdentifierInput.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u0004\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0004\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011Jr\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0016\b\u0002\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u00042\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00042\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u000eHÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001d\u001a\u0004\b\u001e\u0010\u0015R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R%\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b#\u0010\"R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00048\u0006¢\u0006\f\n\u0004\b!\u0010 \u001a\u0004\b$\u0010\"R\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00048\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b%\u0010\"R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b$\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Lmd0/jx2;", "", "", "id", "Lma/w0;", "Lmd0/ox2;", "productLine", "", "Lmd0/h73;", "searchCriteriaSelections", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lmd0/mo3;", "travelSearchCriteria", "Lmd0/xh1;", "type", "<init>", "(Ljava/lang/String;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lmd0/xh1;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lmd0/xh1;)Lmd0/jx2;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lma/w0;", "d", "()Lma/w0;", "e", PhoneLaunchActivity.TAG, "g", "Lmd0/xh1;", "h", "()Lmd0/xh1;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.jx2, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class ProductIdentifierInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ox2> productLine;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<SearchCriteriaSelectionsInput>> searchCriteriaSelections;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ShoppingContextInput> shoppingContext;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<TravelSearchCriteriaInput> travelSearchCriteria;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final xh1 type;

    /* JADX WARN: Multi-variable type inference failed */
    public ProductIdentifierInput(@NotNull String id4, @NotNull AbstractC46506w0<? extends ox2> productLine, @NotNull AbstractC46506w0<? extends List<SearchCriteriaSelectionsInput>> searchCriteriaSelections, @NotNull AbstractC46506w0<ShoppingContextInput> shoppingContext, @NotNull AbstractC46506w0<TravelSearchCriteriaInput> travelSearchCriteria, @NotNull xh1 type) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(productLine, "productLine");
        Intrinsics.checkNotNullParameter(searchCriteriaSelections, "searchCriteriaSelections");
        Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
        Intrinsics.checkNotNullParameter(travelSearchCriteria, "travelSearchCriteria");
        Intrinsics.checkNotNullParameter(type, "type");
        this.id = id4;
        this.productLine = productLine;
        this.searchCriteriaSelections = searchCriteriaSelections;
        this.shoppingContext = shoppingContext;
        this.travelSearchCriteria = travelSearchCriteria;
        this.type = type;
    }

    /* renamed from: b */
    public static /* synthetic */ ProductIdentifierInput m152390b(ProductIdentifierInput productIdentifierInput, String str, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, xh1 xh1Var, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = productIdentifierInput.id;
        }
        if ((i14 & 2) != 0) {
            abstractC46506w0 = productIdentifierInput.productLine;
        }
        if ((i14 & 4) != 0) {
            abstractC46506w02 = productIdentifierInput.searchCriteriaSelections;
        }
        if ((i14 & 8) != 0) {
            abstractC46506w03 = productIdentifierInput.shoppingContext;
        }
        if ((i14 & 16) != 0) {
            abstractC46506w04 = productIdentifierInput.travelSearchCriteria;
        }
        if ((i14 & 32) != 0) {
            xh1Var = productIdentifierInput.type;
        }
        AbstractC46506w0 abstractC46506w05 = abstractC46506w04;
        xh1 xh1Var2 = xh1Var;
        return productIdentifierInput.m152391a(str, abstractC46506w0, abstractC46506w02, abstractC46506w03, abstractC46506w05, xh1Var2);
    }

    @NotNull
    /* renamed from: a */
    public final ProductIdentifierInput m152391a(@NotNull String id4, @NotNull AbstractC46506w0<? extends ox2> productLine, @NotNull AbstractC46506w0<? extends List<SearchCriteriaSelectionsInput>> searchCriteriaSelections, @NotNull AbstractC46506w0<ShoppingContextInput> shoppingContext, @NotNull AbstractC46506w0<TravelSearchCriteriaInput> travelSearchCriteria, @NotNull xh1 type) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(productLine, "productLine");
        Intrinsics.checkNotNullParameter(searchCriteriaSelections, "searchCriteriaSelections");
        Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
        Intrinsics.checkNotNullParameter(travelSearchCriteria, "travelSearchCriteria");
        Intrinsics.checkNotNullParameter(type, "type");
        return new ProductIdentifierInput(id4, productLine, searchCriteriaSelections, shoppingContext, travelSearchCriteria, type);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<ox2> m152393d() {
        return this.productLine;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<List<SearchCriteriaSelectionsInput>> m152394e() {
        return this.searchCriteriaSelections;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductIdentifierInput)) {
            return false;
        }
        ProductIdentifierInput productIdentifierInput = (ProductIdentifierInput) other;
        return Intrinsics.m123810e(this.id, productIdentifierInput.id) && Intrinsics.m123810e(this.productLine, productIdentifierInput.productLine) && Intrinsics.m123810e(this.searchCriteriaSelections, productIdentifierInput.searchCriteriaSelections) && Intrinsics.m123810e(this.shoppingContext, productIdentifierInput.shoppingContext) && Intrinsics.m123810e(this.travelSearchCriteria, productIdentifierInput.travelSearchCriteria) && this.type == productIdentifierInput.type;
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<ShoppingContextInput> m152395f() {
        return this.shoppingContext;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<TravelSearchCriteriaInput> m152396g() {
        return this.travelSearchCriteria;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final xh1 getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((((((this.id.hashCode() * 31) + this.productLine.hashCode()) * 31) + this.searchCriteriaSelections.hashCode()) * 31) + this.shoppingContext.hashCode()) * 31) + this.travelSearchCriteria.hashCode()) * 31) + this.type.hashCode();
    }

    @NotNull
    public String toString() {
        return "ProductIdentifierInput(id=" + this.id + ", productLine=" + this.productLine + ", searchCriteriaSelections=" + this.searchCriteriaSelections + ", shoppingContext=" + this.shoppingContext + ", travelSearchCriteria=" + this.travelSearchCriteria + ", type=" + this.type + ")";
    }

    public /* synthetic */ ProductIdentifierInput(String str, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, xh1 xh1Var, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, xh1Var);
    }
}
