package com.expedia.bookings.services.collections;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.CollectionPaginationContextInput;
import md0.PageContextInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesCollectionsRemoteDataSource.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\"\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJV\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\r\u001a\u00020\fHÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0011J\u0010\u0010\u001e\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010!\u001a\u00020\f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0011R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b&\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b(\u0010\u0015R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010)\u001a\u0004\b*\u0010\u0017R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010)\u001a\u0004\b+\u0010\u0017R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010,\u001a\u0004\b-\u0010\u001a¨\u0006."}, m122960d2 = {"Lcom/expedia/bookings/services/collections/PackagesCollectionsQueryParams;", "", "", "collectionId", "Lma/w0;", "Lmd0/wl2;", "pageContext", "Lmd0/u10;", "paginationContext", "", "collectionGroupsPageSize", "collectionItemsPerGroupPageSize", "", "hideCollectionHeaderSubTitle", "<init>", "(Ljava/lang/String;Lma/w0;Lmd0/u10;Ljava/lang/Integer;Ljava/lang/Integer;Z)V", "component1", "()Ljava/lang/String;", "component2", "()Lma/w0;", "component3", "()Lmd0/u10;", "component4", "()Ljava/lang/Integer;", "component5", "component6", "()Z", "copy", "(Ljava/lang/String;Lma/w0;Lmd0/u10;Ljava/lang/Integer;Ljava/lang/Integer;Z)Lcom/expedia/bookings/services/collections/PackagesCollectionsQueryParams;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCollectionId", "Lma/w0;", "getPageContext", "Lmd0/u10;", "getPaginationContext", "Ljava/lang/Integer;", "getCollectionGroupsPageSize", "getCollectionItemsPerGroupPageSize", "Z", "getHideCollectionHeaderSubTitle", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PackagesCollectionsQueryParams {
    private final Integer collectionGroupsPageSize;

    @NotNull
    private final String collectionId;
    private final Integer collectionItemsPerGroupPageSize;
    private final boolean hideCollectionHeaderSubTitle;

    @NotNull
    private final AbstractC46506w0<PageContextInput> pageContext;

    @NotNull
    private final CollectionPaginationContextInput paginationContext;

    public PackagesCollectionsQueryParams(@NotNull String collectionId, @NotNull AbstractC46506w0<PageContextInput> pageContext, @NotNull CollectionPaginationContextInput paginationContext, Integer num, Integer num2, boolean z14) {
        Intrinsics.checkNotNullParameter(collectionId, "collectionId");
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        Intrinsics.checkNotNullParameter(paginationContext, "paginationContext");
        this.collectionId = collectionId;
        this.pageContext = pageContext;
        this.paginationContext = paginationContext;
        this.collectionGroupsPageSize = num;
        this.collectionItemsPerGroupPageSize = num2;
        this.hideCollectionHeaderSubTitle = z14;
    }

    public static /* synthetic */ PackagesCollectionsQueryParams copy$default(PackagesCollectionsQueryParams packagesCollectionsQueryParams, String str, AbstractC46506w0 abstractC46506w0, CollectionPaginationContextInput collectionPaginationContextInput, Integer num, Integer num2, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = packagesCollectionsQueryParams.collectionId;
        }
        if ((i14 & 2) != 0) {
            abstractC46506w0 = packagesCollectionsQueryParams.pageContext;
        }
        if ((i14 & 4) != 0) {
            collectionPaginationContextInput = packagesCollectionsQueryParams.paginationContext;
        }
        if ((i14 & 8) != 0) {
            num = packagesCollectionsQueryParams.collectionGroupsPageSize;
        }
        if ((i14 & 16) != 0) {
            num2 = packagesCollectionsQueryParams.collectionItemsPerGroupPageSize;
        }
        if ((i14 & 32) != 0) {
            z14 = packagesCollectionsQueryParams.hideCollectionHeaderSubTitle;
        }
        Integer num3 = num2;
        boolean z15 = z14;
        return packagesCollectionsQueryParams.copy(str, abstractC46506w0, collectionPaginationContextInput, num, num3, z15);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getCollectionId() {
        return this.collectionId;
    }

    @NotNull
    public final AbstractC46506w0<PageContextInput> component2() {
        return this.pageContext;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final CollectionPaginationContextInput getPaginationContext() {
        return this.paginationContext;
    }

    /* renamed from: component4, reason: from getter */
    public final Integer getCollectionGroupsPageSize() {
        return this.collectionGroupsPageSize;
    }

    /* renamed from: component5, reason: from getter */
    public final Integer getCollectionItemsPerGroupPageSize() {
        return this.collectionItemsPerGroupPageSize;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getHideCollectionHeaderSubTitle() {
        return this.hideCollectionHeaderSubTitle;
    }

    @NotNull
    public final PackagesCollectionsQueryParams copy(@NotNull String collectionId, @NotNull AbstractC46506w0<PageContextInput> pageContext, @NotNull CollectionPaginationContextInput paginationContext, Integer collectionGroupsPageSize, Integer collectionItemsPerGroupPageSize, boolean hideCollectionHeaderSubTitle) {
        Intrinsics.checkNotNullParameter(collectionId, "collectionId");
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        Intrinsics.checkNotNullParameter(paginationContext, "paginationContext");
        return new PackagesCollectionsQueryParams(collectionId, pageContext, paginationContext, collectionGroupsPageSize, collectionItemsPerGroupPageSize, hideCollectionHeaderSubTitle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackagesCollectionsQueryParams)) {
            return false;
        }
        PackagesCollectionsQueryParams packagesCollectionsQueryParams = (PackagesCollectionsQueryParams) other;
        return Intrinsics.m123810e(this.collectionId, packagesCollectionsQueryParams.collectionId) && Intrinsics.m123810e(this.pageContext, packagesCollectionsQueryParams.pageContext) && Intrinsics.m123810e(this.paginationContext, packagesCollectionsQueryParams.paginationContext) && Intrinsics.m123810e(this.collectionGroupsPageSize, packagesCollectionsQueryParams.collectionGroupsPageSize) && Intrinsics.m123810e(this.collectionItemsPerGroupPageSize, packagesCollectionsQueryParams.collectionItemsPerGroupPageSize) && this.hideCollectionHeaderSubTitle == packagesCollectionsQueryParams.hideCollectionHeaderSubTitle;
    }

    public final Integer getCollectionGroupsPageSize() {
        return this.collectionGroupsPageSize;
    }

    @NotNull
    public final String getCollectionId() {
        return this.collectionId;
    }

    public final Integer getCollectionItemsPerGroupPageSize() {
        return this.collectionItemsPerGroupPageSize;
    }

    public final boolean getHideCollectionHeaderSubTitle() {
        return this.hideCollectionHeaderSubTitle;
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
        int iHashCode = ((((this.collectionId.hashCode() * 31) + this.pageContext.hashCode()) * 31) + this.paginationContext.hashCode()) * 31;
        Integer num = this.collectionGroupsPageSize;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.collectionItemsPerGroupPageSize;
        return ((iHashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31) + Boolean.hashCode(this.hideCollectionHeaderSubTitle);
    }

    @NotNull
    public String toString() {
        return "PackagesCollectionsQueryParams(collectionId=" + this.collectionId + ", pageContext=" + this.pageContext + ", paginationContext=" + this.paginationContext + ", collectionGroupsPageSize=" + this.collectionGroupsPageSize + ", collectionItemsPerGroupPageSize=" + this.collectionItemsPerGroupPageSize + ", hideCollectionHeaderSubTitle=" + this.hideCollectionHeaderSubTitle + ")";
    }

    public /* synthetic */ PackagesCollectionsQueryParams(String str, AbstractC46506w0 abstractC46506w0, CollectionPaginationContextInput collectionPaginationContextInput, Integer num, Integer num2, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, collectionPaginationContextInput, num, num2, (i14 & 32) != 0 ? false : z14);
    }
}
