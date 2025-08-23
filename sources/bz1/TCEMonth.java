package bz1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TCEModels.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, m122960d2 = {"Lbz1/a0;", "", "", "id", PillElement.JSON_PROPERTY_LABEL, "shortLabel", "selectedAnalytics", "unSelectedAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "getUnSelectedAnalytics", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bz1.a0, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class TCEMonth {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String shortLabel;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String selectedAnalytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String unSelectedAnalytics;

    public TCEMonth(@NotNull String id4, @NotNull String label, @NotNull String shortLabel, @NotNull String selectedAnalytics, @NotNull String unSelectedAnalytics) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(shortLabel, "shortLabel");
        Intrinsics.checkNotNullParameter(selectedAnalytics, "selectedAnalytics");
        Intrinsics.checkNotNullParameter(unSelectedAnalytics, "unSelectedAnalytics");
        this.id = id4;
        this.label = label;
        this.shortLabel = shortLabel;
        this.selectedAnalytics = selectedAnalytics;
        this.unSelectedAnalytics = unSelectedAnalytics;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getSelectedAnalytics() {
        return this.selectedAnalytics;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getShortLabel() {
        return this.shortLabel;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TCEMonth)) {
            return false;
        }
        TCEMonth tCEMonth = (TCEMonth) other;
        return Intrinsics.m123810e(this.id, tCEMonth.id) && Intrinsics.m123810e(this.label, tCEMonth.label) && Intrinsics.m123810e(this.shortLabel, tCEMonth.shortLabel) && Intrinsics.m123810e(this.selectedAnalytics, tCEMonth.selectedAnalytics) && Intrinsics.m123810e(this.unSelectedAnalytics, tCEMonth.unSelectedAnalytics);
    }

    public int hashCode() {
        return (((((((this.id.hashCode() * 31) + this.label.hashCode()) * 31) + this.shortLabel.hashCode()) * 31) + this.selectedAnalytics.hashCode()) * 31) + this.unSelectedAnalytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "TCEMonth(id=" + this.id + ", label=" + this.label + ", shortLabel=" + this.shortLabel + ", selectedAnalytics=" + this.selectedAnalytics + ", unSelectedAnalytics=" + this.unSelectedAnalytics + ")";
    }
}
