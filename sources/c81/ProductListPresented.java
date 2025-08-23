package c81;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductListPresented.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b$\b\u0087\b\u0018\u0000 82\u00020\u0001:\u00029:B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u0006;"}, m122960d2 = {"Lc81/g;", "Lcom/eg/clickstream/schema_v5/Event;", "Lc81/c;", "event", "Lc81/d;", "experience", "", "Lc81/f;", "productList", "Lc81/a;", "additionalContext", "Lc81/h;", "searchRequest", "<init>", "(Lc81/c;Lc81/d;[Lc81/f;Lc81/a;Lc81/h;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lc81/c;", "getEvent", "()Lc81/c;", "setEvent", "(Lc81/c;)V", "e", "Lc81/d;", "getExperience", "()Lc81/d;", "setExperience", "(Lc81/d;)V", PhoneLaunchActivity.TAG, "[Lc81/f;", "getProductList", "()[Lc81/f;", "setProductList", "([Lc81/f;)V", "g", "Lc81/a;", "getAdditionalContext", "()Lc81/a;", "setAdditionalContext", "(Lc81/a;)V", "h", "Lc81/h;", "getSearchRequest", "()Lc81/h;", "setSearchRequest", "(Lc81/h;)V", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c81.g, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class ProductListPresented implements Event {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: j */
    public static final int f39240j = 8;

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
    @InterfaceC55851c("search_request")
    public SearchRequest searchRequest;

    /* compiled from: ProductListPresented.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B/\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015R\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lc81/g$a;", "", "Lc81/c;", "event", "Lc81/d;", "experience", "", "Lc81/f;", "productList", "Lc81/a;", "additionalContext", "<init>", "(Lc81/c;Lc81/d;[Lc81/f;Lc81/a;)V", "Lc81/h;", "searchRequest", "b", "(Lc81/h;)Lc81/g$a;", "Lc81/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lc81/g;", "Lc81/c;", "Lc81/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "[Lc81/f;", "d", "Lc81/a;", "e", "Lc81/h;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c81.g$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public Event event;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public Experience experience;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public ProductListItem[] productList;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public AdditionalContext additionalContext;

        /* renamed from: e, reason: from kotlin metadata */
        public SearchRequest searchRequest;

        public a(@NotNull Event event, @NotNull Experience experience, @NotNull ProductListItem[] productList, @NotNull AdditionalContext additionalContext) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(experience, "experience");
            Intrinsics.checkNotNullParameter(productList, "productList");
            Intrinsics.checkNotNullParameter(additionalContext, "additionalContext");
            this.event = event;
            this.experience = experience;
            this.productList = productList;
            this.additionalContext = additionalContext;
        }

        @NotNull
        /* renamed from: a */
        public final ProductListPresented m31715a() {
            return new ProductListPresented(this.event, this.experience, this.productList, this.additionalContext, this.searchRequest);
        }

        @NotNull
        /* renamed from: b */
        public final a m31716b(SearchRequest searchRequest) {
            this.searchRequest = searchRequest;
            return this;
        }
    }

    /* compiled from: ProductListPresented.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lc81/g$b;", "", "<init>", "()V", "Lc81/c;", "event", "Lc81/d;", "experience", "", "Lc81/f;", "productList", "Lc81/a;", "additionalContext", "Lc81/g$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lc81/c;Lc81/d;[Lc81/f;Lc81/a;)Lc81/g$a;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c81.g$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final a m31717a(@NotNull Event event, @NotNull Experience experience, @NotNull ProductListItem[] productList, @NotNull AdditionalContext additionalContext) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(experience, "experience");
            Intrinsics.checkNotNullParameter(productList, "productList");
            Intrinsics.checkNotNullParameter(additionalContext, "additionalContext");
            return new a(event, experience, productList, additionalContext);
        }

        public Companion() {
        }
    }

    public ProductListPresented(@NotNull Event event, @NotNull Experience experience, @NotNull ProductListItem[] productList, @NotNull AdditionalContext additionalContext, SearchRequest searchRequest) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(productList, "productList");
        Intrinsics.checkNotNullParameter(additionalContext, "additionalContext");
        this.event = event;
        this.experience = experience;
        this.productList = productList;
        this.additionalContext = additionalContext;
        this.searchRequest = searchRequest;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductListPresented)) {
            return false;
        }
        ProductListPresented productListPresented = (ProductListPresented) other;
        return Intrinsics.m123810e(this.event, productListPresented.event) && Intrinsics.m123810e(this.experience, productListPresented.experience) && Intrinsics.m123810e(this.productList, productListPresented.productList) && Intrinsics.m123810e(this.additionalContext, productListPresented.additionalContext) && Intrinsics.m123810e(this.searchRequest, productListPresented.searchRequest);
    }

    public int hashCode() {
        int iHashCode = ((((((this.event.hashCode() * 31) + this.experience.hashCode()) * 31) + Arrays.hashCode(this.productList)) * 31) + this.additionalContext.hashCode()) * 31;
        SearchRequest searchRequest = this.searchRequest;
        return iHashCode + (searchRequest == null ? 0 : searchRequest.hashCode());
    }

    @NotNull
    public String toString() {
        return "ProductListPresented(event=" + this.event + ", experience=" + this.experience + ", productList=" + Arrays.toString(this.productList) + ", additionalContext=" + this.additionalContext + ", searchRequest=" + this.searchRequest + ")";
    }
}
