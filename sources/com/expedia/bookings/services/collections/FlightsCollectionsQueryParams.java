package com.expedia.bookings.services.collections;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.CollectionPaginationContextInput;
import md0.PageContextInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsCollectionsRemoteDataSource.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b.\b\u0086\b\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001eJ\u0010\u0010 \u001a\u00020\fHÆ\u0003¢\u0006\u0004\b \u0010\u001eJ\u0010\u0010!\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b!\u0010\u001eJ\u0010\u0010\"\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\"\u0010\u001eJ~\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\u0011\u001a\u00020\fHÆ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b%\u0010\u0015J\u0010\u0010&\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010)\u001a\u00020\f2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u0015R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010-\u001a\u0004\b.\u0010\u0017R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010/\u001a\u0004\b0\u0010\u0019R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u00101\u001a\u0004\b2\u0010\u001bR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000b\u00101\u001a\u0004\b3\u0010\u001bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u00104\u001a\u0004\b5\u0010\u001eR\u0017\u0010\u000e\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u000e\u00104\u001a\u0004\b6\u0010\u001eR\u0017\u0010\u000f\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u000f\u00104\u001a\u0004\b7\u0010\u001eR\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0010\u00104\u001a\u0004\b8\u0010\u001eR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0011\u00104\u001a\u0004\b9\u0010\u001e¨\u0006:"}, m122960d2 = {"Lcom/expedia/bookings/services/collections/FlightsCollectionsQueryParams;", "", "", "collectionId", "Lma/w0;", "Lmd0/wl2;", "pageContext", "Lmd0/u10;", "paginationContext", "", "collectionGroupsPageSize", "collectionItemsPerGroupPageSize", "", "hideCollectionHeaderTitle", "hideCollectionHeaderSubTitle", "hideCollectionHeaderDescription", "hideCollectionTermsAndConditions", "hideCollectionSummary", "<init>", "(Ljava/lang/String;Lma/w0;Lmd0/u10;Ljava/lang/Integer;Ljava/lang/Integer;ZZZZZ)V", "component1", "()Ljava/lang/String;", "component2", "()Lma/w0;", "component3", "()Lmd0/u10;", "component4", "()Ljava/lang/Integer;", "component5", "component6", "()Z", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Lma/w0;Lmd0/u10;Ljava/lang/Integer;Ljava/lang/Integer;ZZZZZ)Lcom/expedia/bookings/services/collections/FlightsCollectionsQueryParams;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCollectionId", "Lma/w0;", "getPageContext", "Lmd0/u10;", "getPaginationContext", "Ljava/lang/Integer;", "getCollectionGroupsPageSize", "getCollectionItemsPerGroupPageSize", "Z", "getHideCollectionHeaderTitle", "getHideCollectionHeaderSubTitle", "getHideCollectionHeaderDescription", "getHideCollectionTermsAndConditions", "getHideCollectionSummary", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FlightsCollectionsQueryParams {
    private final Integer collectionGroupsPageSize;

    @NotNull
    private final String collectionId;
    private final Integer collectionItemsPerGroupPageSize;
    private final boolean hideCollectionHeaderDescription;
    private final boolean hideCollectionHeaderSubTitle;
    private final boolean hideCollectionHeaderTitle;
    private final boolean hideCollectionSummary;
    private final boolean hideCollectionTermsAndConditions;

    @NotNull
    private final AbstractC46506w0<PageContextInput> pageContext;

    @NotNull
    private final CollectionPaginationContextInput paginationContext;

    public FlightsCollectionsQueryParams(@NotNull String collectionId, @NotNull AbstractC46506w0<PageContextInput> pageContext, @NotNull CollectionPaginationContextInput paginationContext, Integer num, Integer num2, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18) {
        Intrinsics.checkNotNullParameter(collectionId, "collectionId");
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        Intrinsics.checkNotNullParameter(paginationContext, "paginationContext");
        this.collectionId = collectionId;
        this.pageContext = pageContext;
        this.paginationContext = paginationContext;
        this.collectionGroupsPageSize = num;
        this.collectionItemsPerGroupPageSize = num2;
        this.hideCollectionHeaderTitle = z14;
        this.hideCollectionHeaderSubTitle = z15;
        this.hideCollectionHeaderDescription = z16;
        this.hideCollectionTermsAndConditions = z17;
        this.hideCollectionSummary = z18;
    }

    public static /* synthetic */ FlightsCollectionsQueryParams copy$default(FlightsCollectionsQueryParams flightsCollectionsQueryParams, String str, AbstractC46506w0 abstractC46506w0, CollectionPaginationContextInput collectionPaginationContextInput, Integer num, Integer num2, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = flightsCollectionsQueryParams.collectionId;
        }
        if ((i14 & 2) != 0) {
            abstractC46506w0 = flightsCollectionsQueryParams.pageContext;
        }
        if ((i14 & 4) != 0) {
            collectionPaginationContextInput = flightsCollectionsQueryParams.paginationContext;
        }
        if ((i14 & 8) != 0) {
            num = flightsCollectionsQueryParams.collectionGroupsPageSize;
        }
        if ((i14 & 16) != 0) {
            num2 = flightsCollectionsQueryParams.collectionItemsPerGroupPageSize;
        }
        if ((i14 & 32) != 0) {
            z14 = flightsCollectionsQueryParams.hideCollectionHeaderTitle;
        }
        if ((i14 & 64) != 0) {
            z15 = flightsCollectionsQueryParams.hideCollectionHeaderSubTitle;
        }
        if ((i14 & 128) != 0) {
            z16 = flightsCollectionsQueryParams.hideCollectionHeaderDescription;
        }
        if ((i14 & 256) != 0) {
            z17 = flightsCollectionsQueryParams.hideCollectionTermsAndConditions;
        }
        if ((i14 & 512) != 0) {
            z18 = flightsCollectionsQueryParams.hideCollectionSummary;
        }
        boolean z19 = z17;
        boolean z24 = z18;
        boolean z25 = z15;
        boolean z26 = z16;
        Integer num3 = num2;
        boolean z27 = z14;
        return flightsCollectionsQueryParams.copy(str, abstractC46506w0, collectionPaginationContextInput, num, num3, z27, z25, z26, z19, z24);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getCollectionId() {
        return this.collectionId;
    }

    /* renamed from: component10, reason: from getter */
    public final boolean getHideCollectionSummary() {
        return this.hideCollectionSummary;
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
    public final boolean getHideCollectionHeaderTitle() {
        return this.hideCollectionHeaderTitle;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getHideCollectionHeaderSubTitle() {
        return this.hideCollectionHeaderSubTitle;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getHideCollectionHeaderDescription() {
        return this.hideCollectionHeaderDescription;
    }

    /* renamed from: component9, reason: from getter */
    public final boolean getHideCollectionTermsAndConditions() {
        return this.hideCollectionTermsAndConditions;
    }

    @NotNull
    public final FlightsCollectionsQueryParams copy(@NotNull String collectionId, @NotNull AbstractC46506w0<PageContextInput> pageContext, @NotNull CollectionPaginationContextInput paginationContext, Integer collectionGroupsPageSize, Integer collectionItemsPerGroupPageSize, boolean hideCollectionHeaderTitle, boolean hideCollectionHeaderSubTitle, boolean hideCollectionHeaderDescription, boolean hideCollectionTermsAndConditions, boolean hideCollectionSummary) {
        Intrinsics.checkNotNullParameter(collectionId, "collectionId");
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        Intrinsics.checkNotNullParameter(paginationContext, "paginationContext");
        return new FlightsCollectionsQueryParams(collectionId, pageContext, paginationContext, collectionGroupsPageSize, collectionItemsPerGroupPageSize, hideCollectionHeaderTitle, hideCollectionHeaderSubTitle, hideCollectionHeaderDescription, hideCollectionTermsAndConditions, hideCollectionSummary);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsCollectionsQueryParams)) {
            return false;
        }
        FlightsCollectionsQueryParams flightsCollectionsQueryParams = (FlightsCollectionsQueryParams) other;
        return Intrinsics.m123810e(this.collectionId, flightsCollectionsQueryParams.collectionId) && Intrinsics.m123810e(this.pageContext, flightsCollectionsQueryParams.pageContext) && Intrinsics.m123810e(this.paginationContext, flightsCollectionsQueryParams.paginationContext) && Intrinsics.m123810e(this.collectionGroupsPageSize, flightsCollectionsQueryParams.collectionGroupsPageSize) && Intrinsics.m123810e(this.collectionItemsPerGroupPageSize, flightsCollectionsQueryParams.collectionItemsPerGroupPageSize) && this.hideCollectionHeaderTitle == flightsCollectionsQueryParams.hideCollectionHeaderTitle && this.hideCollectionHeaderSubTitle == flightsCollectionsQueryParams.hideCollectionHeaderSubTitle && this.hideCollectionHeaderDescription == flightsCollectionsQueryParams.hideCollectionHeaderDescription && this.hideCollectionTermsAndConditions == flightsCollectionsQueryParams.hideCollectionTermsAndConditions && this.hideCollectionSummary == flightsCollectionsQueryParams.hideCollectionSummary;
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

    public final boolean getHideCollectionHeaderDescription() {
        return this.hideCollectionHeaderDescription;
    }

    public final boolean getHideCollectionHeaderSubTitle() {
        return this.hideCollectionHeaderSubTitle;
    }

    public final boolean getHideCollectionHeaderTitle() {
        return this.hideCollectionHeaderTitle;
    }

    public final boolean getHideCollectionSummary() {
        return this.hideCollectionSummary;
    }

    public final boolean getHideCollectionTermsAndConditions() {
        return this.hideCollectionTermsAndConditions;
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
        return ((((((((((iHashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31) + Boolean.hashCode(this.hideCollectionHeaderTitle)) * 31) + Boolean.hashCode(this.hideCollectionHeaderSubTitle)) * 31) + Boolean.hashCode(this.hideCollectionHeaderDescription)) * 31) + Boolean.hashCode(this.hideCollectionTermsAndConditions)) * 31) + Boolean.hashCode(this.hideCollectionSummary);
    }

    @NotNull
    public String toString() {
        return "FlightsCollectionsQueryParams(collectionId=" + this.collectionId + ", pageContext=" + this.pageContext + ", paginationContext=" + this.paginationContext + ", collectionGroupsPageSize=" + this.collectionGroupsPageSize + ", collectionItemsPerGroupPageSize=" + this.collectionItemsPerGroupPageSize + ", hideCollectionHeaderTitle=" + this.hideCollectionHeaderTitle + ", hideCollectionHeaderSubTitle=" + this.hideCollectionHeaderSubTitle + ", hideCollectionHeaderDescription=" + this.hideCollectionHeaderDescription + ", hideCollectionTermsAndConditions=" + this.hideCollectionTermsAndConditions + ", hideCollectionSummary=" + this.hideCollectionSummary + ")";
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ FlightsCollectionsQueryParams(java.lang.String r12, ma.AbstractC46506w0 r13, md0.CollectionPaginationContextInput r14, java.lang.Integer r15, java.lang.Integer r16, boolean r17, boolean r18, boolean r19, boolean r20, boolean r21, int r22, kotlin.jvm.internal.DefaultConstructorMarker r23) {
        /*
            r11 = this;
            r0 = r22
            r1 = r0 & 2
            if (r1 == 0) goto L8
            ma.w0$a r13 = ma.AbstractC46506w0.a.f186573b
        L8:
            r2 = r13
            r13 = r0 & 32
            r1 = 0
            if (r13 == 0) goto L10
            r6 = r1
            goto L12
        L10:
            r6 = r17
        L12:
            r13 = r0 & 64
            if (r13 == 0) goto L18
            r7 = r1
            goto L1a
        L18:
            r7 = r18
        L1a:
            r13 = r0 & 128(0x80, float:1.794E-43)
            if (r13 == 0) goto L20
            r8 = r1
            goto L22
        L20:
            r8 = r19
        L22:
            r13 = r0 & 256(0x100, float:3.59E-43)
            if (r13 == 0) goto L28
            r9 = r1
            goto L2a
        L28:
            r9 = r20
        L2a:
            r13 = r0 & 512(0x200, float:7.175E-43)
            if (r13 == 0) goto L36
            r10 = r1
            r0 = r11
            r3 = r14
            r4 = r15
            r5 = r16
            r1 = r12
            goto L3e
        L36:
            r10 = r21
            r0 = r11
            r1 = r12
            r3 = r14
            r4 = r15
            r5 = r16
        L3e:
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.services.collections.FlightsCollectionsQueryParams.<init>(java.lang.String, ma.w0, md0.u10, java.lang.Integer, java.lang.Integer, boolean, boolean, boolean, boolean, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
