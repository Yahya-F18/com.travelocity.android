package yq2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yq2.AbstractC85949c;

/* compiled from: CompareTableUIState.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0081\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJB\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lyq2/b;", "", "", "showCompareTable", "showTableError", "showContentLoading", "reloadTable", "Lyq2/c;", "uiAction", "<init>", "(ZZZZLyq2/c;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZZZZLyq2/c;)Lyq2/b;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "b", "e", "d", "getReloadTable", "Lyq2/c;", PhoneLaunchActivity.TAG, "()Lyq2/c;", "shopping-compare_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yq2.b, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class CompareTableState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean showCompareTable;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean showTableError;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean showContentLoading;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean reloadTable;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC85949c uiAction;

    public CompareTableState() {
        this(false, false, false, false, null, 31, null);
    }

    /* renamed from: b */
    public static /* synthetic */ CompareTableState m269863b(CompareTableState compareTableState, boolean z14, boolean z15, boolean z16, boolean z17, AbstractC85949c abstractC85949c, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = compareTableState.showCompareTable;
        }
        if ((i14 & 2) != 0) {
            z15 = compareTableState.showTableError;
        }
        if ((i14 & 4) != 0) {
            z16 = compareTableState.showContentLoading;
        }
        if ((i14 & 8) != 0) {
            z17 = compareTableState.reloadTable;
        }
        if ((i14 & 16) != 0) {
            abstractC85949c = compareTableState.uiAction;
        }
        AbstractC85949c abstractC85949c2 = abstractC85949c;
        boolean z18 = z16;
        return compareTableState.m269864a(z14, z15, z18, z17, abstractC85949c2);
    }

    @NotNull
    /* renamed from: a */
    public final CompareTableState m269864a(boolean showCompareTable, boolean showTableError, boolean showContentLoading, boolean reloadTable, @NotNull AbstractC85949c uiAction) {
        Intrinsics.checkNotNullParameter(uiAction, "uiAction");
        return new CompareTableState(showCompareTable, showTableError, showContentLoading, reloadTable, uiAction);
    }

    /* renamed from: c, reason: from getter */
    public final boolean getShowCompareTable() {
        return this.showCompareTable;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getShowContentLoading() {
        return this.showContentLoading;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getShowTableError() {
        return this.showTableError;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CompareTableState)) {
            return false;
        }
        CompareTableState compareTableState = (CompareTableState) other;
        return this.showCompareTable == compareTableState.showCompareTable && this.showTableError == compareTableState.showTableError && this.showContentLoading == compareTableState.showContentLoading && this.reloadTable == compareTableState.reloadTable && Intrinsics.m123810e(this.uiAction, compareTableState.uiAction);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final AbstractC85949c getUiAction() {
        return this.uiAction;
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.showCompareTable) * 31) + Boolean.hashCode(this.showTableError)) * 31) + Boolean.hashCode(this.showContentLoading)) * 31) + Boolean.hashCode(this.reloadTable)) * 31) + this.uiAction.hashCode();
    }

    @NotNull
    public String toString() {
        return "CompareTableState(showCompareTable=" + this.showCompareTable + ", showTableError=" + this.showTableError + ", showContentLoading=" + this.showContentLoading + ", reloadTable=" + this.reloadTable + ", uiAction=" + this.uiAction + ")";
    }

    public CompareTableState(boolean z14, boolean z15, boolean z16, boolean z17, @NotNull AbstractC85949c uiAction) {
        Intrinsics.checkNotNullParameter(uiAction, "uiAction");
        this.showCompareTable = z14;
        this.showTableError = z15;
        this.showContentLoading = z16;
        this.reloadTable = z17;
        this.uiAction = uiAction;
    }

    public /* synthetic */ CompareTableState(boolean z14, boolean z15, boolean z16, boolean z17, AbstractC85949c abstractC85949c, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? false : z15, (i14 & 4) != 0 ? true : z16, (i14 & 8) != 0 ? false : z17, (i14 & 16) != 0 ? AbstractC85949c.a.f354450a : abstractC85949c);
    }
}
