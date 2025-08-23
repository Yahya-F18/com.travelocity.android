package kr2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsBasicRemovablePill;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SortAndFilterSignalPayload.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0081\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lkr2/b;", "Lkr2/d;", "", "deselectionSignalId", "Lge/o0;", "filter", "<init>", "(Ljava/lang/String;Lge/o0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/o0;", "()Lge/o0;", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kr2.b, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class SelectedFilterPillPayload implements InterfaceC41584d {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String deselectionSignalId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EgdsBasicRemovablePill filter;

    public SelectedFilterPillPayload(String str, @NotNull EgdsBasicRemovablePill filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        this.deselectionSignalId = str;
        this.filter = filter;
    }

    /* renamed from: a, reason: from getter */
    public final String getDeselectionSignalId() {
        return this.deselectionSignalId;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EgdsBasicRemovablePill getFilter() {
        return this.filter;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectedFilterPillPayload)) {
            return false;
        }
        SelectedFilterPillPayload selectedFilterPillPayload = (SelectedFilterPillPayload) other;
        return Intrinsics.m123810e(this.deselectionSignalId, selectedFilterPillPayload.deselectionSignalId) && Intrinsics.m123810e(this.filter, selectedFilterPillPayload.filter);
    }

    public int hashCode() {
        String str = this.deselectionSignalId;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.filter.hashCode();
    }

    @NotNull
    public String toString() {
        return "SelectedFilterPillPayload(deselectionSignalId=" + this.deselectionSignalId + ", filter=" + this.filter + ")";
    }
}
