package k81;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductTripboardToggleSelected.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b)\b\u0087\b\u0018\u0000 @2\u00020\u0001:\u0001ABK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R*\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?¨\u0006B"}, m122960d2 = {"Lk81/j;", "Lcom/eg/clickstream/schema_v5/Event;", "Lk81/e;", "event", "Lk81/f;", "experience", "Lk81/a;", "additionalContext", "", "Lk81/i;", "productList", "Lk81/l;", "saveToTrip", "Lk81/c;", "categoryList", "<init>", "(Lk81/e;Lk81/f;Lk81/a;[Lk81/i;Lk81/l;[Lk81/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lk81/e;", "getEvent", "()Lk81/e;", "setEvent", "(Lk81/e;)V", "e", "Lk81/f;", "getExperience", "()Lk81/f;", "setExperience", "(Lk81/f;)V", PhoneLaunchActivity.TAG, "Lk81/a;", "getAdditionalContext", "()Lk81/a;", "setAdditionalContext", "(Lk81/a;)V", "g", "[Lk81/i;", "getProductList", "()[Lk81/i;", "setProductList", "([Lk81/i;)V", "h", "Lk81/l;", "getSaveToTrip", "()Lk81/l;", "setSaveToTrip", "(Lk81/l;)V", "i", "[Lk81/c;", "getCategoryList", "()[Lk81/c;", "setCategoryList", "([Lk81/c;)V", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: k81.j, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class ProductTripboardToggleSelected implements Event {

    /* renamed from: k */
    public static final int f150569k = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("event")
    @NotNull
    public Event event;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("experience")
    @NotNull
    public Experience experience;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("additional_context")
    @NotNull
    public AdditionalContext additionalContext;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("product_list")
    public ProductListItem[] productList;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("save_to_trip")
    @NotNull
    public SaveToTrip saveToTrip;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("category_list")
    public CategoryListItem[] categoryList;

    public ProductTripboardToggleSelected(@NotNull Event event, @NotNull Experience experience, @NotNull AdditionalContext additionalContext, ProductListItem[] productListItemArr, @NotNull SaveToTrip saveToTrip, CategoryListItem[] categoryListItemArr) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(additionalContext, "additionalContext");
        Intrinsics.checkNotNullParameter(saveToTrip, "saveToTrip");
        this.event = event;
        this.experience = experience;
        this.additionalContext = additionalContext;
        this.productList = productListItemArr;
        this.saveToTrip = saveToTrip;
        this.categoryList = categoryListItemArr;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductTripboardToggleSelected)) {
            return false;
        }
        ProductTripboardToggleSelected productTripboardToggleSelected = (ProductTripboardToggleSelected) other;
        return Intrinsics.m123810e(this.event, productTripboardToggleSelected.event) && Intrinsics.m123810e(this.experience, productTripboardToggleSelected.experience) && Intrinsics.m123810e(this.additionalContext, productTripboardToggleSelected.additionalContext) && Intrinsics.m123810e(this.productList, productTripboardToggleSelected.productList) && Intrinsics.m123810e(this.saveToTrip, productTripboardToggleSelected.saveToTrip) && Intrinsics.m123810e(this.categoryList, productTripboardToggleSelected.categoryList);
    }

    public int hashCode() {
        int iHashCode = ((((this.event.hashCode() * 31) + this.experience.hashCode()) * 31) + this.additionalContext.hashCode()) * 31;
        ProductListItem[] productListItemArr = this.productList;
        int iHashCode2 = (((iHashCode + (productListItemArr == null ? 0 : Arrays.hashCode(productListItemArr))) * 31) + this.saveToTrip.hashCode()) * 31;
        CategoryListItem[] categoryListItemArr = this.categoryList;
        return iHashCode2 + (categoryListItemArr != null ? Arrays.hashCode(categoryListItemArr) : 0);
    }

    @NotNull
    public String toString() {
        return "ProductTripboardToggleSelected(event=" + this.event + ", experience=" + this.experience + ", additionalContext=" + this.additionalContext + ", productList=" + Arrays.toString(this.productList) + ", saveToTrip=" + this.saveToTrip + ", categoryList=" + Arrays.toString(this.categoryList) + ")";
    }
}
