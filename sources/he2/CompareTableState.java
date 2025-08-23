package he2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: CompareTableStateManager.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\u0013\"\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lhe2/d;", "", "", "isTableOpen", "viewModelCleanSkipped", "<init>", "(ZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "b", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Z)V", "d", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: he2.d, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class CompareTableState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public boolean isTableOpen;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public boolean viewModelCleanSkipped;

    /* JADX WARN: Illegal instructions before constructor call */
    public CompareTableState() {
        boolean z14 = false;
        this(z14, z14, 3, null);
    }

    /* renamed from: a, reason: from getter */
    public final boolean getViewModelCleanSkipped() {
        return this.viewModelCleanSkipped;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getIsTableOpen() {
        return this.isTableOpen;
    }

    /* renamed from: c */
    public final void m94679c(boolean z14) {
        this.isTableOpen = z14;
    }

    /* renamed from: d */
    public final void m94680d(boolean z14) {
        this.viewModelCleanSkipped = z14;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CompareTableState)) {
            return false;
        }
        CompareTableState compareTableState = (CompareTableState) other;
        return this.isTableOpen == compareTableState.isTableOpen && this.viewModelCleanSkipped == compareTableState.viewModelCleanSkipped;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.isTableOpen) * 31) + Boolean.hashCode(this.viewModelCleanSkipped);
    }

    @NotNull
    public String toString() {
        return "CompareTableState(isTableOpen=" + this.isTableOpen + ", viewModelCleanSkipped=" + this.viewModelCleanSkipped + ")";
    }

    public CompareTableState(boolean z14, boolean z15) {
        this.isTableOpen = z14;
        this.viewModelCleanSkipped = z15;
    }

    public /* synthetic */ CompareTableState(boolean z14, boolean z15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? false : z15);
    }
}
