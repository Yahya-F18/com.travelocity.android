package com.expedia.bookings.services.incentives;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.PageContextInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: IncentivesRemoteDataSource.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\f¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/services/incentives/CollectionCarouselQueryParams;", "", "", "collectionId", "Lma/w0;", "Lmd0/wl2;", "pageContext", "<init>", "(Ljava/lang/String;Lma/w0;)V", "component1", "()Ljava/lang/String;", "component2", "()Lma/w0;", "copy", "(Ljava/lang/String;Lma/w0;)Lcom/expedia/bookings/services/incentives/CollectionCarouselQueryParams;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCollectionId", "Lma/w0;", "getPageContext", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class CollectionCarouselQueryParams {

    @NotNull
    private final String collectionId;

    @NotNull
    private final AbstractC46506w0<PageContextInput> pageContext;

    /* JADX WARN: Multi-variable type inference failed */
    public CollectionCarouselQueryParams() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CollectionCarouselQueryParams copy$default(CollectionCarouselQueryParams collectionCarouselQueryParams, String str, AbstractC46506w0 abstractC46506w0, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = collectionCarouselQueryParams.collectionId;
        }
        if ((i14 & 2) != 0) {
            abstractC46506w0 = collectionCarouselQueryParams.pageContext;
        }
        return collectionCarouselQueryParams.copy(str, abstractC46506w0);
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
    public final CollectionCarouselQueryParams copy(@NotNull String collectionId, @NotNull AbstractC46506w0<PageContextInput> pageContext) {
        Intrinsics.checkNotNullParameter(collectionId, "collectionId");
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        return new CollectionCarouselQueryParams(collectionId, pageContext);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CollectionCarouselQueryParams)) {
            return false;
        }
        CollectionCarouselQueryParams collectionCarouselQueryParams = (CollectionCarouselQueryParams) other;
        return Intrinsics.m123810e(this.collectionId, collectionCarouselQueryParams.collectionId) && Intrinsics.m123810e(this.pageContext, collectionCarouselQueryParams.pageContext);
    }

    @NotNull
    public final String getCollectionId() {
        return this.collectionId;
    }

    @NotNull
    public final AbstractC46506w0<PageContextInput> getPageContext() {
        return this.pageContext;
    }

    public int hashCode() {
        return (this.collectionId.hashCode() * 31) + this.pageContext.hashCode();
    }

    @NotNull
    public String toString() {
        return "CollectionCarouselQueryParams(collectionId=" + this.collectionId + ", pageContext=" + this.pageContext + ")";
    }

    public CollectionCarouselQueryParams(@NotNull String collectionId, @NotNull AbstractC46506w0<PageContextInput> pageContext) {
        Intrinsics.checkNotNullParameter(collectionId, "collectionId");
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        this.collectionId = collectionId;
        this.pageContext = pageContext;
    }

    public /* synthetic */ CollectionCarouselQueryParams(String str, AbstractC46506w0 abstractC46506w0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? IncentivesRemoteDataSourceKt.DRIVABLE_DESTINATIONS : str, (i14 & 2) != 0 ? AbstractC46506w0.INSTANCE.m146517a() : abstractC46506w0);
    }
}
