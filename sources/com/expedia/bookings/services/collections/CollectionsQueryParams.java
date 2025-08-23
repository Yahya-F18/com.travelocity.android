package com.expedia.bookings.services.collections;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.CollectionPaginationContextInput;
import md0.PageContextInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: CollectionsRemoteDataSource.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0018\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0014J\u0018\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0014J\u0018\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0014J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0014J\u0010\u0010\u001a\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u008e\u0001\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00042\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0012J\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\u00052\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0012R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b(\u0010\u0014R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b)\u0010\u0014R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b*\u0010\u0014R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b+\u0010\u0014R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010'\u001a\u0004\b,\u0010\u0014R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010'\u001a\u0004\b-\u0010\u0014R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010.\u001a\u0004\b/\u0010\u001b¨\u00060"}, m122960d2 = {"Lcom/expedia/bookings/services/collections/CollectionsQueryParams;", "", "", "collectionId", "Lma/w0;", "", "hideHeaderTitle", "hideHeaderSubtitle", "hideHeaderDescription", "hideSummary", "hideTermsAndConditions", "Lmd0/wl2;", "pageContext", "Lmd0/u10;", "paginationContext", "<init>", "(Ljava/lang/String;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lmd0/u10;)V", "component1", "()Ljava/lang/String;", "component2", "()Lma/w0;", "component3", "component4", "component5", "component6", "component7", "component8", "()Lmd0/u10;", "copy", "(Ljava/lang/String;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lmd0/u10;)Lcom/expedia/bookings/services/collections/CollectionsQueryParams;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCollectionId", "Lma/w0;", "getHideHeaderTitle", "getHideHeaderSubtitle", "getHideHeaderDescription", "getHideSummary", "getHideTermsAndConditions", "getPageContext", "Lmd0/u10;", "getPaginationContext", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class CollectionsQueryParams {

    @NotNull
    private final String collectionId;

    @NotNull
    private final AbstractC46506w0<Boolean> hideHeaderDescription;

    @NotNull
    private final AbstractC46506w0<Boolean> hideHeaderSubtitle;

    @NotNull
    private final AbstractC46506w0<Boolean> hideHeaderTitle;

    @NotNull
    private final AbstractC46506w0<Boolean> hideSummary;

    @NotNull
    private final AbstractC46506w0<Boolean> hideTermsAndConditions;

    @NotNull
    private final AbstractC46506w0<PageContextInput> pageContext;

    @NotNull
    private final CollectionPaginationContextInput paginationContext;

    public CollectionsQueryParams(@NotNull String collectionId, @NotNull AbstractC46506w0<Boolean> hideHeaderTitle, @NotNull AbstractC46506w0<Boolean> hideHeaderSubtitle, @NotNull AbstractC46506w0<Boolean> hideHeaderDescription, @NotNull AbstractC46506w0<Boolean> hideSummary, @NotNull AbstractC46506w0<Boolean> hideTermsAndConditions, @NotNull AbstractC46506w0<PageContextInput> pageContext, @NotNull CollectionPaginationContextInput paginationContext) {
        Intrinsics.checkNotNullParameter(collectionId, "collectionId");
        Intrinsics.checkNotNullParameter(hideHeaderTitle, "hideHeaderTitle");
        Intrinsics.checkNotNullParameter(hideHeaderSubtitle, "hideHeaderSubtitle");
        Intrinsics.checkNotNullParameter(hideHeaderDescription, "hideHeaderDescription");
        Intrinsics.checkNotNullParameter(hideSummary, "hideSummary");
        Intrinsics.checkNotNullParameter(hideTermsAndConditions, "hideTermsAndConditions");
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        Intrinsics.checkNotNullParameter(paginationContext, "paginationContext");
        this.collectionId = collectionId;
        this.hideHeaderTitle = hideHeaderTitle;
        this.hideHeaderSubtitle = hideHeaderSubtitle;
        this.hideHeaderDescription = hideHeaderDescription;
        this.hideSummary = hideSummary;
        this.hideTermsAndConditions = hideTermsAndConditions;
        this.pageContext = pageContext;
        this.paginationContext = paginationContext;
    }

    public static /* synthetic */ CollectionsQueryParams copy$default(CollectionsQueryParams collectionsQueryParams, String str, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, CollectionPaginationContextInput collectionPaginationContextInput, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = collectionsQueryParams.collectionId;
        }
        if ((i14 & 2) != 0) {
            abstractC46506w0 = collectionsQueryParams.hideHeaderTitle;
        }
        if ((i14 & 4) != 0) {
            abstractC46506w02 = collectionsQueryParams.hideHeaderSubtitle;
        }
        if ((i14 & 8) != 0) {
            abstractC46506w03 = collectionsQueryParams.hideHeaderDescription;
        }
        if ((i14 & 16) != 0) {
            abstractC46506w04 = collectionsQueryParams.hideSummary;
        }
        if ((i14 & 32) != 0) {
            abstractC46506w05 = collectionsQueryParams.hideTermsAndConditions;
        }
        if ((i14 & 64) != 0) {
            abstractC46506w06 = collectionsQueryParams.pageContext;
        }
        if ((i14 & 128) != 0) {
            collectionPaginationContextInput = collectionsQueryParams.paginationContext;
        }
        AbstractC46506w0 abstractC46506w07 = abstractC46506w06;
        CollectionPaginationContextInput collectionPaginationContextInput2 = collectionPaginationContextInput;
        AbstractC46506w0 abstractC46506w08 = abstractC46506w04;
        AbstractC46506w0 abstractC46506w09 = abstractC46506w05;
        return collectionsQueryParams.copy(str, abstractC46506w0, abstractC46506w02, abstractC46506w03, abstractC46506w08, abstractC46506w09, abstractC46506w07, collectionPaginationContextInput2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getCollectionId() {
        return this.collectionId;
    }

    @NotNull
    public final AbstractC46506w0<Boolean> component2() {
        return this.hideHeaderTitle;
    }

    @NotNull
    public final AbstractC46506w0<Boolean> component3() {
        return this.hideHeaderSubtitle;
    }

    @NotNull
    public final AbstractC46506w0<Boolean> component4() {
        return this.hideHeaderDescription;
    }

    @NotNull
    public final AbstractC46506w0<Boolean> component5() {
        return this.hideSummary;
    }

    @NotNull
    public final AbstractC46506w0<Boolean> component6() {
        return this.hideTermsAndConditions;
    }

    @NotNull
    public final AbstractC46506w0<PageContextInput> component7() {
        return this.pageContext;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final CollectionPaginationContextInput getPaginationContext() {
        return this.paginationContext;
    }

    @NotNull
    public final CollectionsQueryParams copy(@NotNull String collectionId, @NotNull AbstractC46506w0<Boolean> hideHeaderTitle, @NotNull AbstractC46506w0<Boolean> hideHeaderSubtitle, @NotNull AbstractC46506w0<Boolean> hideHeaderDescription, @NotNull AbstractC46506w0<Boolean> hideSummary, @NotNull AbstractC46506w0<Boolean> hideTermsAndConditions, @NotNull AbstractC46506w0<PageContextInput> pageContext, @NotNull CollectionPaginationContextInput paginationContext) {
        Intrinsics.checkNotNullParameter(collectionId, "collectionId");
        Intrinsics.checkNotNullParameter(hideHeaderTitle, "hideHeaderTitle");
        Intrinsics.checkNotNullParameter(hideHeaderSubtitle, "hideHeaderSubtitle");
        Intrinsics.checkNotNullParameter(hideHeaderDescription, "hideHeaderDescription");
        Intrinsics.checkNotNullParameter(hideSummary, "hideSummary");
        Intrinsics.checkNotNullParameter(hideTermsAndConditions, "hideTermsAndConditions");
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        Intrinsics.checkNotNullParameter(paginationContext, "paginationContext");
        return new CollectionsQueryParams(collectionId, hideHeaderTitle, hideHeaderSubtitle, hideHeaderDescription, hideSummary, hideTermsAndConditions, pageContext, paginationContext);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CollectionsQueryParams)) {
            return false;
        }
        CollectionsQueryParams collectionsQueryParams = (CollectionsQueryParams) other;
        return Intrinsics.m123810e(this.collectionId, collectionsQueryParams.collectionId) && Intrinsics.m123810e(this.hideHeaderTitle, collectionsQueryParams.hideHeaderTitle) && Intrinsics.m123810e(this.hideHeaderSubtitle, collectionsQueryParams.hideHeaderSubtitle) && Intrinsics.m123810e(this.hideHeaderDescription, collectionsQueryParams.hideHeaderDescription) && Intrinsics.m123810e(this.hideSummary, collectionsQueryParams.hideSummary) && Intrinsics.m123810e(this.hideTermsAndConditions, collectionsQueryParams.hideTermsAndConditions) && Intrinsics.m123810e(this.pageContext, collectionsQueryParams.pageContext) && Intrinsics.m123810e(this.paginationContext, collectionsQueryParams.paginationContext);
    }

    @NotNull
    public final String getCollectionId() {
        return this.collectionId;
    }

    @NotNull
    public final AbstractC46506w0<Boolean> getHideHeaderDescription() {
        return this.hideHeaderDescription;
    }

    @NotNull
    public final AbstractC46506w0<Boolean> getHideHeaderSubtitle() {
        return this.hideHeaderSubtitle;
    }

    @NotNull
    public final AbstractC46506w0<Boolean> getHideHeaderTitle() {
        return this.hideHeaderTitle;
    }

    @NotNull
    public final AbstractC46506w0<Boolean> getHideSummary() {
        return this.hideSummary;
    }

    @NotNull
    public final AbstractC46506w0<Boolean> getHideTermsAndConditions() {
        return this.hideTermsAndConditions;
    }

    @NotNull
    public final AbstractC46506w0<PageContextInput> getPageContext() {
        return this.pageContext;
    }

    @NotNull
    public final CollectionPaginationContextInput getPaginationContext() {
        return this.paginationContext;
    }

    public int hashCode() {
        return (((((((((((((this.collectionId.hashCode() * 31) + this.hideHeaderTitle.hashCode()) * 31) + this.hideHeaderSubtitle.hashCode()) * 31) + this.hideHeaderDescription.hashCode()) * 31) + this.hideSummary.hashCode()) * 31) + this.hideTermsAndConditions.hashCode()) * 31) + this.pageContext.hashCode()) * 31) + this.paginationContext.hashCode();
    }

    @NotNull
    public String toString() {
        return "CollectionsQueryParams(collectionId=" + this.collectionId + ", hideHeaderTitle=" + this.hideHeaderTitle + ", hideHeaderSubtitle=" + this.hideHeaderSubtitle + ", hideHeaderDescription=" + this.hideHeaderDescription + ", hideSummary=" + this.hideSummary + ", hideTermsAndConditions=" + this.hideTermsAndConditions + ", pageContext=" + this.pageContext + ", paginationContext=" + this.paginationContext + ")";
    }

    public /* synthetic */ CollectionsQueryParams(String str, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, CollectionPaginationContextInput collectionPaginationContextInput, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 64) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06, collectionPaginationContextInput);
    }
}
