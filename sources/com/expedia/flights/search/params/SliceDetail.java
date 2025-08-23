package com.expedia.flights.search.params;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.PaginationInput;
import md0.b41;
import org.jetbrains.annotations.NotNull;

/* compiled from: SliceHolder.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ:\u0010\u0010\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000fJ\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001c\u0010\fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b\u001e\u0010\u000f¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/flights/search/params/SliceDetail;", "", "Lma/w0;", "Lmd0/fm2;", "paginationInput", "Lmd0/b41;", "faresSeparationType", "", "sliceIndex", "<init>", "(Lma/w0;Lma/w0;I)V", "component1", "()Lma/w0;", "component2", "component3", "()I", "copy", "(Lma/w0;Lma/w0;I)Lcom/expedia/flights/search/params/SliceDetail;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lma/w0;", "getPaginationInput", "getFaresSeparationType", "I", "getSliceIndex", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class SliceDetail {
    public static final int $stable = 8;

    @NotNull
    private final AbstractC46506w0<b41> faresSeparationType;

    @NotNull
    private final AbstractC46506w0<PaginationInput> paginationInput;
    private final int sliceIndex;

    public SliceDetail() {
        this(null, null, 0, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SliceDetail copy$default(SliceDetail sliceDetail, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            abstractC46506w0 = sliceDetail.paginationInput;
        }
        if ((i15 & 2) != 0) {
            abstractC46506w02 = sliceDetail.faresSeparationType;
        }
        if ((i15 & 4) != 0) {
            i14 = sliceDetail.sliceIndex;
        }
        return sliceDetail.copy(abstractC46506w0, abstractC46506w02, i14);
    }

    @NotNull
    public final AbstractC46506w0<PaginationInput> component1() {
        return this.paginationInput;
    }

    @NotNull
    public final AbstractC46506w0<b41> component2() {
        return this.faresSeparationType;
    }

    /* renamed from: component3, reason: from getter */
    public final int getSliceIndex() {
        return this.sliceIndex;
    }

    @NotNull
    public final SliceDetail copy(@NotNull AbstractC46506w0<PaginationInput> paginationInput, @NotNull AbstractC46506w0<? extends b41> faresSeparationType, int sliceIndex) {
        Intrinsics.checkNotNullParameter(paginationInput, "paginationInput");
        Intrinsics.checkNotNullParameter(faresSeparationType, "faresSeparationType");
        return new SliceDetail(paginationInput, faresSeparationType, sliceIndex);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SliceDetail)) {
            return false;
        }
        SliceDetail sliceDetail = (SliceDetail) other;
        return Intrinsics.m123810e(this.paginationInput, sliceDetail.paginationInput) && Intrinsics.m123810e(this.faresSeparationType, sliceDetail.faresSeparationType) && this.sliceIndex == sliceDetail.sliceIndex;
    }

    @NotNull
    public final AbstractC46506w0<b41> getFaresSeparationType() {
        return this.faresSeparationType;
    }

    @NotNull
    public final AbstractC46506w0<PaginationInput> getPaginationInput() {
        return this.paginationInput;
    }

    public final int getSliceIndex() {
        return this.sliceIndex;
    }

    public int hashCode() {
        return (((this.paginationInput.hashCode() * 31) + this.faresSeparationType.hashCode()) * 31) + Integer.hashCode(this.sliceIndex);
    }

    @NotNull
    public String toString() {
        return "SliceDetail(paginationInput=" + this.paginationInput + ", faresSeparationType=" + this.faresSeparationType + ", sliceIndex=" + this.sliceIndex + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SliceDetail(@NotNull AbstractC46506w0<PaginationInput> paginationInput, @NotNull AbstractC46506w0<? extends b41> faresSeparationType, int i14) {
        Intrinsics.checkNotNullParameter(paginationInput, "paginationInput");
        Intrinsics.checkNotNullParameter(faresSeparationType, "faresSeparationType");
        this.paginationInput = paginationInput;
        this.faresSeparationType = faresSeparationType;
        this.sliceIndex = i14;
    }

    public /* synthetic */ SliceDetail(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? AbstractC46506w0.INSTANCE.m146517a() : abstractC46506w0, (i15 & 2) != 0 ? AbstractC46506w0.INSTANCE.m146517a() : abstractC46506w02, (i15 & 4) != 0 ? 0 : i14);
    }
}
