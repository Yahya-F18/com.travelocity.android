package h81;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductPresented.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b)\b\u0087\b\u0018\u0000 @2\u00020\u0001:\u0001ABO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R*\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?¨\u0006B"}, m122960d2 = {"Lh81/l;", "Lcom/eg/clickstream/schema_v5/Event;", "Lh81/e;", "event", "Lh81/f;", "experience", "", "Lh81/k;", "productList", "Lh81/a;", "additionalContext", "Lh81/c;", "categoryList", "Lh81/n;", "saveToTrip", "<init>", "(Lh81/e;Lh81/f;[Lh81/k;Lh81/a;[Lh81/c;Lh81/n;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lh81/e;", "getEvent", "()Lh81/e;", "setEvent", "(Lh81/e;)V", "e", "Lh81/f;", "getExperience", "()Lh81/f;", "setExperience", "(Lh81/f;)V", PhoneLaunchActivity.TAG, "[Lh81/k;", "getProductList", "()[Lh81/k;", "setProductList", "([Lh81/k;)V", "g", "Lh81/a;", "getAdditionalContext", "()Lh81/a;", "setAdditionalContext", "(Lh81/a;)V", "h", "[Lh81/c;", "getCategoryList", "()[Lh81/c;", "setCategoryList", "([Lh81/c;)V", "i", "Lh81/n;", "getSaveToTrip", "()Lh81/n;", "setSaveToTrip", "(Lh81/n;)V", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h81.l, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class ProductPresented implements Event {

    /* renamed from: k */
    public static final int f118476k = 8;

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
    public AdditionalContext additionalContext;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("category_list")
    public CategoryListItem[] categoryList;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("save_to_trip")
    public SaveToTrip saveToTrip;

    public ProductPresented(@NotNull Event event, @NotNull Experience experience, @NotNull ProductListItem[] productList, AdditionalContext additionalContext, CategoryListItem[] categoryListItemArr, SaveToTrip saveToTrip) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(productList, "productList");
        this.event = event;
        this.experience = experience;
        this.productList = productList;
        this.additionalContext = additionalContext;
        this.categoryList = categoryListItemArr;
        this.saveToTrip = saveToTrip;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductPresented)) {
            return false;
        }
        ProductPresented productPresented = (ProductPresented) other;
        return Intrinsics.m123810e(this.event, productPresented.event) && Intrinsics.m123810e(this.experience, productPresented.experience) && Intrinsics.m123810e(this.productList, productPresented.productList) && Intrinsics.m123810e(this.additionalContext, productPresented.additionalContext) && Intrinsics.m123810e(this.categoryList, productPresented.categoryList) && Intrinsics.m123810e(this.saveToTrip, productPresented.saveToTrip);
    }

    public int hashCode() {
        int iHashCode = ((((this.event.hashCode() * 31) + this.experience.hashCode()) * 31) + Arrays.hashCode(this.productList)) * 31;
        AdditionalContext additionalContext = this.additionalContext;
        int iHashCode2 = (iHashCode + (additionalContext == null ? 0 : additionalContext.hashCode())) * 31;
        CategoryListItem[] categoryListItemArr = this.categoryList;
        int iHashCode3 = (iHashCode2 + (categoryListItemArr == null ? 0 : Arrays.hashCode(categoryListItemArr))) * 31;
        SaveToTrip saveToTrip = this.saveToTrip;
        return iHashCode3 + (saveToTrip != null ? saveToTrip.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ProductPresented(event=" + this.event + ", experience=" + this.experience + ", productList=" + Arrays.toString(this.productList) + ", additionalContext=" + this.additionalContext + ", categoryList=" + Arrays.toString(this.categoryList) + ", saveToTrip=" + this.saveToTrip + ")";
    }
}
