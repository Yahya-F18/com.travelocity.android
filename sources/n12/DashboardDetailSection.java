package n12;

import com.eg.sharedui.NoTestCoverageGenerated;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SweepstakesDashboardData.kt */
@NoTestCoverageGenerated
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Ln12/a;", "", "", "description", "entriesHeading", "", "Ln12/e;", "sweepstakesActions", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: n12.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class DashboardDetailSection {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String description;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String entriesHeading;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<SweepstakesAction> sweepstakesActions;

    public DashboardDetailSection(@NotNull String description, @NotNull String entriesHeading, @NotNull List<SweepstakesAction> sweepstakesActions) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(entriesHeading, "entriesHeading");
        Intrinsics.checkNotNullParameter(sweepstakesActions, "sweepstakesActions");
        this.description = description;
        this.entriesHeading = entriesHeading;
        this.sweepstakesActions = sweepstakesActions;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getEntriesHeading() {
        return this.entriesHeading;
    }

    @NotNull
    /* renamed from: c */
    public final List<SweepstakesAction> m167926c() {
        return this.sweepstakesActions;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DashboardDetailSection)) {
            return false;
        }
        DashboardDetailSection dashboardDetailSection = (DashboardDetailSection) other;
        return Intrinsics.m123810e(this.description, dashboardDetailSection.description) && Intrinsics.m123810e(this.entriesHeading, dashboardDetailSection.entriesHeading) && Intrinsics.m123810e(this.sweepstakesActions, dashboardDetailSection.sweepstakesActions);
    }

    public int hashCode() {
        return (((this.description.hashCode() * 31) + this.entriesHeading.hashCode()) * 31) + this.sweepstakesActions.hashCode();
    }

    @NotNull
    public String toString() {
        return "DashboardDetailSection(description=" + this.description + ", entriesHeading=" + this.entriesHeading + ", sweepstakesActions=" + this.sweepstakesActions + ")";
    }
}
