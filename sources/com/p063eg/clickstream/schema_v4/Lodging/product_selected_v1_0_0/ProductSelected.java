package com.p063eg.clickstream.schema_v4.Lodging.product_selected_v1_0_0;

import com.p063eg.clickstream.schema_v4.Event;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductSelected.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u0000 42\u00020\u0001:\u000234B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003¢\u0006\u0002\u0010\u001cJ\t\u0010(\u001a\u00020\fHÆ\u0003JF\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001¢\u0006\u0002\u0010*J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u000202HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR&\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u00065"}, m122960d2 = {"Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/ProductSelected;", "Lcom/eg/clickstream/schema_v4/Event;", "event", "Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/Event;", "identifiers", "Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/Identifiers;", "experience", "Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/Experience;", "productList", "", "Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/ProductListItem;", "searchRequest", "Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/SearchRequest;", "<init>", "(Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/Event;Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/Identifiers;Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/Experience;[Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/ProductListItem;Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/SearchRequest;)V", "getEvent", "()Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/Event;", "setEvent", "(Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/Event;)V", "getIdentifiers", "()Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/Identifiers;", "setIdentifiers", "(Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/Identifiers;)V", "getExperience", "()Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/Experience;", "setExperience", "(Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/Experience;)V", "getProductList", "()[Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/ProductListItem;", "setProductList", "([Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/ProductListItem;)V", "[Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/ProductListItem;", "getSearchRequest", "()Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/SearchRequest;", "setSearchRequest", "(Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/SearchRequest;)V", "component1", "component2", "component3", "component4", "component5", "copy", "(Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/Event;Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/Identifiers;Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/Experience;[Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/ProductListItem;Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/SearchRequest;)Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/ProductSelected;", "equals", "", "other", "", "hashCode", "", "toString", "", "Builder", "Companion", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final /* data */ class ProductSelected implements Event {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @InterfaceC55851c("event")
    @NotNull
    private Event event;

    @InterfaceC55851c("experience")
    @NotNull
    private Experience experience;

    @InterfaceC55851c("identifiers")
    @NotNull
    private Identifiers identifiers;

    @InterfaceC55851c("product_list")
    @NotNull
    private ProductListItem[] productList;

    @InterfaceC55851c("search_request")
    @NotNull
    private SearchRequest searchRequest;

    /* compiled from: ProductSelected.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B7\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u000e\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0003J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u0019\u0010\b\u001a\u00020\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\u0010\u0010J\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000fR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m122960d2 = {"Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/ProductSelected$Builder;", "", "event", "Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/Event;", "identifiers", "Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/Identifiers;", "experience", "Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/Experience;", "productList", "", "Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/ProductListItem;", "searchRequest", "Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/SearchRequest;", "<init>", "(Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/Event;Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/Identifiers;Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/Experience;[Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/ProductListItem;Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/SearchRequest;)V", "[Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/ProductListItem;", "([Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/ProductListItem;)Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/ProductSelected$Builder;", "build", "Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/ProductSelected;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Builder {

        @NotNull
        private Event event;

        @NotNull
        private Experience experience;

        @NotNull
        private Identifiers identifiers;

        @NotNull
        private ProductListItem[] productList;

        @NotNull
        private SearchRequest searchRequest;

        public Builder(@NotNull Event event, @NotNull Identifiers identifiers, @NotNull Experience experience, @NotNull ProductListItem[] productList, @NotNull SearchRequest searchRequest) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(identifiers, "identifiers");
            Intrinsics.checkNotNullParameter(experience, "experience");
            Intrinsics.checkNotNullParameter(productList, "productList");
            Intrinsics.checkNotNullParameter(searchRequest, "searchRequest");
            this.event = event;
            this.identifiers = identifiers;
            this.experience = experience;
            this.productList = productList;
            this.searchRequest = searchRequest;
        }

        @NotNull
        public final ProductSelected build() {
            return new ProductSelected(this.event, this.identifiers, this.experience, this.productList, this.searchRequest);
        }

        @NotNull
        public final Builder event(@NotNull Event event) {
            Intrinsics.checkNotNullParameter(event, "event");
            this.event = event;
            return this;
        }

        @NotNull
        public final Builder experience(@NotNull Experience experience) {
            Intrinsics.checkNotNullParameter(experience, "experience");
            this.experience = experience;
            return this;
        }

        @NotNull
        public final Builder identifiers(@NotNull Identifiers identifiers) {
            Intrinsics.checkNotNullParameter(identifiers, "identifiers");
            this.identifiers = identifiers;
            return this;
        }

        @NotNull
        public final Builder productList(@NotNull ProductListItem[] productList) {
            Intrinsics.checkNotNullParameter(productList, "productList");
            this.productList = productList;
            return this;
        }

        @NotNull
        public final Builder searchRequest(@NotNull SearchRequest searchRequest) {
            Intrinsics.checkNotNullParameter(searchRequest, "searchRequest");
            this.searchRequest = searchRequest;
            return this;
        }
    }

    /* compiled from: ProductSelected.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/ProductSelected$Companion;", "", "<init>", "()V", "builder", "Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/ProductSelected$Builder;", "event", "Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/Event;", "identifiers", "Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/Identifiers;", "experience", "Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/Experience;", "productList", "", "Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/ProductListItem;", "searchRequest", "Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/SearchRequest;", "(Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/Event;Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/Identifiers;Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/Experience;[Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/ProductListItem;Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/SearchRequest;)Lcom/eg/clickstream/schema_v4/Lodging/product_selected_v1_0_0/ProductSelected$Builder;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Builder builder(@NotNull Event event, @NotNull Identifiers identifiers, @NotNull Experience experience, @NotNull ProductListItem[] productList, @NotNull SearchRequest searchRequest) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(identifiers, "identifiers");
            Intrinsics.checkNotNullParameter(experience, "experience");
            Intrinsics.checkNotNullParameter(productList, "productList");
            Intrinsics.checkNotNullParameter(searchRequest, "searchRequest");
            return new Builder(event, identifiers, experience, productList, searchRequest);
        }

        private Companion() {
        }
    }

    public ProductSelected(@NotNull Event event, @NotNull Identifiers identifiers, @NotNull Experience experience, @NotNull ProductListItem[] productList, @NotNull SearchRequest searchRequest) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(identifiers, "identifiers");
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(productList, "productList");
        Intrinsics.checkNotNullParameter(searchRequest, "searchRequest");
        this.event = event;
        this.identifiers = identifiers;
        this.experience = experience;
        this.productList = productList;
        this.searchRequest = searchRequest;
    }

    @JvmStatic
    @NotNull
    public static final Builder builder(@NotNull Event event, @NotNull Identifiers identifiers, @NotNull Experience experience, @NotNull ProductListItem[] productListItemArr, @NotNull SearchRequest searchRequest) {
        return INSTANCE.builder(event, identifiers, experience, productListItemArr, searchRequest);
    }

    public static /* synthetic */ ProductSelected copy$default(ProductSelected productSelected, Event event, Identifiers identifiers, Experience experience, ProductListItem[] productListItemArr, SearchRequest searchRequest, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            event = productSelected.event;
        }
        if ((i14 & 2) != 0) {
            identifiers = productSelected.identifiers;
        }
        if ((i14 & 4) != 0) {
            experience = productSelected.experience;
        }
        if ((i14 & 8) != 0) {
            productListItemArr = productSelected.productList;
        }
        if ((i14 & 16) != 0) {
            searchRequest = productSelected.searchRequest;
        }
        SearchRequest searchRequest2 = searchRequest;
        Experience experience2 = experience;
        return productSelected.copy(event, identifiers, experience2, productListItemArr, searchRequest2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Event getEvent() {
        return this.event;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Identifiers getIdentifiers() {
        return this.identifiers;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final Experience getExperience() {
        return this.experience;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final ProductListItem[] getProductList() {
        return this.productList;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final SearchRequest getSearchRequest() {
        return this.searchRequest;
    }

    @NotNull
    public final ProductSelected copy(@NotNull Event event, @NotNull Identifiers identifiers, @NotNull Experience experience, @NotNull ProductListItem[] productList, @NotNull SearchRequest searchRequest) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(identifiers, "identifiers");
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(productList, "productList");
        Intrinsics.checkNotNullParameter(searchRequest, "searchRequest");
        return new ProductSelected(event, identifiers, experience, productList, searchRequest);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductSelected)) {
            return false;
        }
        ProductSelected productSelected = (ProductSelected) other;
        return Intrinsics.m123810e(this.event, productSelected.event) && Intrinsics.m123810e(this.identifiers, productSelected.identifiers) && Intrinsics.m123810e(this.experience, productSelected.experience) && Intrinsics.m123810e(this.productList, productSelected.productList) && Intrinsics.m123810e(this.searchRequest, productSelected.searchRequest);
    }

    @NotNull
    public final Event getEvent() {
        return this.event;
    }

    @NotNull
    public final Experience getExperience() {
        return this.experience;
    }

    @NotNull
    public final Identifiers getIdentifiers() {
        return this.identifiers;
    }

    @NotNull
    public final ProductListItem[] getProductList() {
        return this.productList;
    }

    @NotNull
    public final SearchRequest getSearchRequest() {
        return this.searchRequest;
    }

    public int hashCode() {
        return (((((((this.event.hashCode() * 31) + this.identifiers.hashCode()) * 31) + this.experience.hashCode()) * 31) + Arrays.hashCode(this.productList)) * 31) + this.searchRequest.hashCode();
    }

    public final void setEvent(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, "<set-?>");
        this.event = event;
    }

    public final void setExperience(@NotNull Experience experience) {
        Intrinsics.checkNotNullParameter(experience, "<set-?>");
        this.experience = experience;
    }

    public final void setIdentifiers(@NotNull Identifiers identifiers) {
        Intrinsics.checkNotNullParameter(identifiers, "<set-?>");
        this.identifiers = identifiers;
    }

    public final void setProductList(@NotNull ProductListItem[] productListItemArr) {
        Intrinsics.checkNotNullParameter(productListItemArr, "<set-?>");
        this.productList = productListItemArr;
    }

    public final void setSearchRequest(@NotNull SearchRequest searchRequest) {
        Intrinsics.checkNotNullParameter(searchRequest, "<set-?>");
        this.searchRequest = searchRequest;
    }

    @NotNull
    public String toString() {
        return "ProductSelected(event=" + this.event + ", identifiers=" + this.identifiers + ", experience=" + this.experience + ", productList=" + Arrays.toString(this.productList) + ", searchRequest=" + this.searchRequest + ")";
    }
}
