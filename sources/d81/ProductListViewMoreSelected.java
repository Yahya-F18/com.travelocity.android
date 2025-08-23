package d81;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductListViewMoreSelected.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b#\b\u0087\b\u0018\u0000 82\u00020\u0001:\u00019B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u0006:"}, m122960d2 = {"Ld81/g;", "Lcom/eg/clickstream/schema_v5/Event;", "Ld81/c;", "event", "Ld81/d;", "experience", "Ld81/a;", "additionalContext", "", "Ld81/f;", "productList", "Ld81/h;", "searchRequest", "<init>", "(Ld81/c;Ld81/d;Ld81/a;[Ld81/f;Ld81/h;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ld81/c;", "getEvent", "()Ld81/c;", "setEvent", "(Ld81/c;)V", "e", "Ld81/d;", "getExperience", "()Ld81/d;", "setExperience", "(Ld81/d;)V", PhoneLaunchActivity.TAG, "Ld81/a;", "getAdditionalContext", "()Ld81/a;", "setAdditionalContext", "(Ld81/a;)V", "g", "[Ld81/f;", "getProductList", "()[Ld81/f;", "setProductList", "([Ld81/f;)V", "h", "Ld81/h;", "getSearchRequest", "()Ld81/h;", "setSearchRequest", "(Ld81/h;)V", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: d81.g, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class ProductListViewMoreSelected implements Event {

    /* renamed from: j */
    public static final int f73678j = 8;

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
    @NotNull
    public ProductListItem[] productList;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("search_request")
    public SearchRequest searchRequest;

    public ProductListViewMoreSelected(@NotNull Event event, @NotNull Experience experience, @NotNull AdditionalContext additionalContext, @NotNull ProductListItem[] productList, SearchRequest searchRequest) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(additionalContext, "additionalContext");
        Intrinsics.checkNotNullParameter(productList, "productList");
        this.event = event;
        this.experience = experience;
        this.additionalContext = additionalContext;
        this.productList = productList;
        this.searchRequest = searchRequest;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductListViewMoreSelected)) {
            return false;
        }
        ProductListViewMoreSelected productListViewMoreSelected = (ProductListViewMoreSelected) other;
        return Intrinsics.m123810e(this.event, productListViewMoreSelected.event) && Intrinsics.m123810e(this.experience, productListViewMoreSelected.experience) && Intrinsics.m123810e(this.additionalContext, productListViewMoreSelected.additionalContext) && Intrinsics.m123810e(this.productList, productListViewMoreSelected.productList) && Intrinsics.m123810e(this.searchRequest, productListViewMoreSelected.searchRequest);
    }

    public int hashCode() {
        int iHashCode = ((((((this.event.hashCode() * 31) + this.experience.hashCode()) * 31) + this.additionalContext.hashCode()) * 31) + Arrays.hashCode(this.productList)) * 31;
        SearchRequest searchRequest = this.searchRequest;
        return iHashCode + (searchRequest == null ? 0 : searchRequest.hashCode());
    }

    @NotNull
    public String toString() {
        return "ProductListViewMoreSelected(event=" + this.event + ", experience=" + this.experience + ", additionalContext=" + this.additionalContext + ", productList=" + Arrays.toString(this.productList) + ", searchRequest=" + this.searchRequest + ")";
    }
}
