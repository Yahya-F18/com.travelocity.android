package bp2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p689w1.EnumC78664a;

/* compiled from: FlexibleDatesIncludeWeekendExtData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ0\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lbp2/e;", "", "Lw1/a;", "lastIncludeWeekendState", "", "includeWeekendEnabled", "isIncludeWeekendForciblyPrevSelection", "<init>", "(Lw1/a;Ljava/lang/Boolean;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lw1/a;Ljava/lang/Boolean;Z)Lbp2/e;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lw1/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lw1/a;", "b", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "Z", "d", "()Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bp2.e, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class FlexibleDatesIncludeWeekendExtData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC78664a lastIncludeWeekendState;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Boolean includeWeekendEnabled;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean isIncludeWeekendForciblyPrevSelection;

    public FlexibleDatesIncludeWeekendExtData() {
        this(null, null, false, 7, null);
    }

    @NotNull
    /* renamed from: a */
    public final FlexibleDatesIncludeWeekendExtData m29466a(@NotNull EnumC78664a lastIncludeWeekendState, Boolean includeWeekendEnabled, boolean isIncludeWeekendForciblyPrevSelection) {
        Intrinsics.checkNotNullParameter(lastIncludeWeekendState, "lastIncludeWeekendState");
        return new FlexibleDatesIncludeWeekendExtData(lastIncludeWeekendState, includeWeekendEnabled, isIncludeWeekendForciblyPrevSelection);
    }

    /* renamed from: b, reason: from getter */
    public final Boolean getIncludeWeekendEnabled() {
        return this.includeWeekendEnabled;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EnumC78664a getLastIncludeWeekendState() {
        return this.lastIncludeWeekendState;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getIsIncludeWeekendForciblyPrevSelection() {
        return this.isIncludeWeekendForciblyPrevSelection;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlexibleDatesIncludeWeekendExtData)) {
            return false;
        }
        FlexibleDatesIncludeWeekendExtData flexibleDatesIncludeWeekendExtData = (FlexibleDatesIncludeWeekendExtData) other;
        return this.lastIncludeWeekendState == flexibleDatesIncludeWeekendExtData.lastIncludeWeekendState && Intrinsics.m123810e(this.includeWeekendEnabled, flexibleDatesIncludeWeekendExtData.includeWeekendEnabled) && this.isIncludeWeekendForciblyPrevSelection == flexibleDatesIncludeWeekendExtData.isIncludeWeekendForciblyPrevSelection;
    }

    public int hashCode() {
        int iHashCode = this.lastIncludeWeekendState.hashCode() * 31;
        Boolean bool = this.includeWeekendEnabled;
        return ((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31) + Boolean.hashCode(this.isIncludeWeekendForciblyPrevSelection);
    }

    @NotNull
    public String toString() {
        return "FlexibleDatesIncludeWeekendExtData(lastIncludeWeekendState=" + this.lastIncludeWeekendState + ", includeWeekendEnabled=" + this.includeWeekendEnabled + ", isIncludeWeekendForciblyPrevSelection=" + this.isIncludeWeekendForciblyPrevSelection + ")";
    }

    public FlexibleDatesIncludeWeekendExtData(@NotNull EnumC78664a lastIncludeWeekendState, Boolean bool, boolean z14) {
        Intrinsics.checkNotNullParameter(lastIncludeWeekendState, "lastIncludeWeekendState");
        this.lastIncludeWeekendState = lastIncludeWeekendState;
        this.includeWeekendEnabled = bool;
        this.isIncludeWeekendForciblyPrevSelection = z14;
    }

    public /* synthetic */ FlexibleDatesIncludeWeekendExtData(EnumC78664a enumC78664a, Boolean bool, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? EnumC78664a.Off : enumC78664a, (i14 & 2) != 0 ? null : bool, (i14 & 4) != 0 ? false : z14);
    }
}
