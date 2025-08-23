package it2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s30.TripsCoachmark;

/* compiled from: CoachmarkSignals.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lit2/d;", "", "", "pageName", "Ls30/w4;", "tripsCoachMark", "<init>", "(Ljava/lang/String;Ls30/w4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/w4;", "getTripsCoachMark", "()Ls30/w4;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: it2.d, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class HideCoachMarkData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String pageName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final TripsCoachmark tripsCoachMark;

    public HideCoachMarkData(@NotNull String pageName, @NotNull TripsCoachmark tripsCoachMark) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(tripsCoachMark, "tripsCoachMark");
        this.pageName = pageName;
        this.tripsCoachMark = tripsCoachMark;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getPageName() {
        return this.pageName;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HideCoachMarkData)) {
            return false;
        }
        HideCoachMarkData hideCoachMarkData = (HideCoachMarkData) other;
        return Intrinsics.m123810e(this.pageName, hideCoachMarkData.pageName) && Intrinsics.m123810e(this.tripsCoachMark, hideCoachMarkData.tripsCoachMark);
    }

    public int hashCode() {
        return (this.pageName.hashCode() * 31) + this.tripsCoachMark.hashCode();
    }

    @NotNull
    public String toString() {
        return "HideCoachMarkData(pageName=" + this.pageName + ", tripsCoachMark=" + this.tripsCoachMark + ")";
    }
}
