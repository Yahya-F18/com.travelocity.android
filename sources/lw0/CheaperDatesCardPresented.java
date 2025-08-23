package lw0;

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

/* compiled from: CheaperDatesCardPresented.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b$\b\u0087\b\u0018\u0000 82\u00020\u0001:\u00029:BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R*\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u0006;"}, m122960d2 = {"Llw0/b;", "Lcom/eg/clickstream/schema_v5/Event;", "Llw0/c;", "event", "Llw0/d;", "experience", "Llw0/a;", "additionalContext", "Llw0/g;", "searchRequest", "", "Llw0/f;", "productList", "<init>", "(Llw0/c;Llw0/d;Llw0/a;Llw0/g;[Llw0/f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Llw0/c;", "getEvent", "()Llw0/c;", "setEvent", "(Llw0/c;)V", "e", "Llw0/d;", "getExperience", "()Llw0/d;", "setExperience", "(Llw0/d;)V", PhoneLaunchActivity.TAG, "Llw0/a;", "getAdditionalContext", "()Llw0/a;", "setAdditionalContext", "(Llw0/a;)V", "g", "Llw0/g;", "getSearchRequest", "()Llw0/g;", "setSearchRequest", "(Llw0/g;)V", "h", "[Llw0/f;", "getProductList", "()[Llw0/f;", "setProductList", "([Llw0/f;)V", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lw0.b, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class CheaperDatesCardPresented implements Event {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: j */
    public static final int f182713j = 8;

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
    public AdditionalContext additionalContext;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("search_request")
    public SearchRequest searchRequest;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("product_list")
    public ProductListItem[] productList;

    /* compiled from: CheaperDatesCardPresented.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\u00002\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0018R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0019R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001aR\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001bR\u001e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Llw0/b$a;", "", "Llw0/c;", "event", "Llw0/d;", "experience", "<init>", "(Llw0/c;Llw0/d;)V", "Llw0/a;", "additionalContext", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Llw0/a;)Llw0/b$a;", "Llw0/g;", "searchRequest", "d", "(Llw0/g;)Llw0/b$a;", "", "Llw0/f;", "productList", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "([Llw0/f;)Llw0/b$a;", "Llw0/b;", "b", "()Llw0/b;", "Llw0/c;", "Llw0/d;", "Llw0/a;", "Llw0/g;", "e", "[Llw0/f;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lw0.b$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public Event event;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public Experience experience;

        /* renamed from: c, reason: from kotlin metadata */
        public AdditionalContext additionalContext;

        /* renamed from: d, reason: from kotlin metadata */
        public SearchRequest searchRequest;

        /* renamed from: e, reason: from kotlin metadata */
        public ProductListItem[] productList;

        public a(@NotNull Event event, @NotNull Experience experience) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(experience, "experience");
            this.event = event;
            this.experience = experience;
        }

        @NotNull
        /* renamed from: a */
        public final a m143307a(AdditionalContext additionalContext) {
            this.additionalContext = additionalContext;
            return this;
        }

        @NotNull
        /* renamed from: b */
        public final CheaperDatesCardPresented m143308b() {
            return new CheaperDatesCardPresented(this.event, this.experience, this.additionalContext, this.searchRequest, this.productList);
        }

        @NotNull
        /* renamed from: c */
        public final a m143309c(ProductListItem[] productList) {
            this.productList = productList;
            return this;
        }

        @NotNull
        /* renamed from: d */
        public final a m143310d(SearchRequest searchRequest) {
            this.searchRequest = searchRequest;
            return this;
        }
    }

    /* compiled from: CheaperDatesCardPresented.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Llw0/b$b;", "", "<init>", "()V", "Llw0/c;", "event", "Llw0/d;", "experience", "Llw0/b$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Llw0/c;Llw0/d;)Llw0/b$a;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lw0.b$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final a m143311a(@NotNull Event event, @NotNull Experience experience) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(experience, "experience");
            return new a(event, experience);
        }

        public Companion() {
        }
    }

    public CheaperDatesCardPresented(@NotNull Event event, @NotNull Experience experience, AdditionalContext additionalContext, SearchRequest searchRequest, ProductListItem[] productListItemArr) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        this.event = event;
        this.experience = experience;
        this.additionalContext = additionalContext;
        this.searchRequest = searchRequest;
        this.productList = productListItemArr;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheaperDatesCardPresented)) {
            return false;
        }
        CheaperDatesCardPresented cheaperDatesCardPresented = (CheaperDatesCardPresented) other;
        return Intrinsics.m123810e(this.event, cheaperDatesCardPresented.event) && Intrinsics.m123810e(this.experience, cheaperDatesCardPresented.experience) && Intrinsics.m123810e(this.additionalContext, cheaperDatesCardPresented.additionalContext) && Intrinsics.m123810e(this.searchRequest, cheaperDatesCardPresented.searchRequest) && Intrinsics.m123810e(this.productList, cheaperDatesCardPresented.productList);
    }

    public int hashCode() {
        int iHashCode = ((this.event.hashCode() * 31) + this.experience.hashCode()) * 31;
        AdditionalContext additionalContext = this.additionalContext;
        int iHashCode2 = (iHashCode + (additionalContext == null ? 0 : additionalContext.hashCode())) * 31;
        SearchRequest searchRequest = this.searchRequest;
        int iHashCode3 = (iHashCode2 + (searchRequest == null ? 0 : searchRequest.hashCode())) * 31;
        ProductListItem[] productListItemArr = this.productList;
        return iHashCode3 + (productListItemArr != null ? Arrays.hashCode(productListItemArr) : 0);
    }

    @NotNull
    public String toString() {
        return "CheaperDatesCardPresented(event=" + this.event + ", experience=" + this.experience + ", additionalContext=" + this.additionalContext + ", searchRequest=" + this.searchRequest + ", productList=" + Arrays.toString(this.productList) + ")";
    }
}
