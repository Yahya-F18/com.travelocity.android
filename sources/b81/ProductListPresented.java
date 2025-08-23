package b81;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductListPresented.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b#\b\u0087\b\u0018\u0000 82\u00020\u0001:\u00019B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R*\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u0006:"}, m122960d2 = {"Lb81/h;", "Lcom/eg/clickstream/schema_v5/Event;", "Lb81/d;", "event", "Lb81/e;", "experience", "", "Lb81/g;", "productList", "Lb81/a;", "additionalContext", "Lb81/c;", "categoryList", "<init>", "(Lb81/d;Lb81/e;[Lb81/g;Lb81/a;[Lb81/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lb81/d;", "getEvent", "()Lb81/d;", "setEvent", "(Lb81/d;)V", "e", "Lb81/e;", "getExperience", "()Lb81/e;", "setExperience", "(Lb81/e;)V", PhoneLaunchActivity.TAG, "[Lb81/g;", "getProductList", "()[Lb81/g;", "setProductList", "([Lb81/g;)V", "g", "Lb81/a;", "getAdditionalContext", "()Lb81/a;", "setAdditionalContext", "(Lb81/a;)V", "h", "[Lb81/c;", "getCategoryList", "()[Lb81/c;", "setCategoryList", "([Lb81/c;)V", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b81.h, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class ProductListPresented implements Event {

    /* renamed from: j */
    public static final int f32335j = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("event")
    @NotNull
    public Event event;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("experience")
    @NotNull
    public Experience experience;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("product_list")
    @NotNull
    public ProductListItem[] productList;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("additional_context")
    @NotNull
    public AdditionalContext additionalContext;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("category_list")
    public CategoryListItem[] categoryList;

    public ProductListPresented(@NotNull Event event, @NotNull Experience experience, @NotNull ProductListItem[] productList, @NotNull AdditionalContext additionalContext, CategoryListItem[] categoryListItemArr) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(productList, "productList");
        Intrinsics.checkNotNullParameter(additionalContext, "additionalContext");
        this.event = event;
        this.experience = experience;
        this.productList = productList;
        this.additionalContext = additionalContext;
        this.categoryList = categoryListItemArr;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductListPresented)) {
            return false;
        }
        ProductListPresented productListPresented = (ProductListPresented) other;
        return Intrinsics.m123810e(this.event, productListPresented.event) && Intrinsics.m123810e(this.experience, productListPresented.experience) && Intrinsics.m123810e(this.productList, productListPresented.productList) && Intrinsics.m123810e(this.additionalContext, productListPresented.additionalContext) && Intrinsics.m123810e(this.categoryList, productListPresented.categoryList);
    }

    public int hashCode() {
        int iHashCode = ((((((this.event.hashCode() * 31) + this.experience.hashCode()) * 31) + Arrays.hashCode(this.productList)) * 31) + this.additionalContext.hashCode()) * 31;
        CategoryListItem[] categoryListItemArr = this.categoryList;
        return iHashCode + (categoryListItemArr == null ? 0 : Arrays.hashCode(categoryListItemArr));
    }

    @NotNull
    public String toString() {
        return "ProductListPresented(event=" + this.event + ", experience=" + this.experience + ", productList=" + Arrays.toString(this.productList) + ", additionalContext=" + this.additionalContext + ", categoryList=" + Arrays.toString(this.categoryList) + ")";
    }
}
