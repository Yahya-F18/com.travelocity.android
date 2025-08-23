package y12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.mc2;
import org.jetbrains.annotations.NotNull;

/* compiled from: ModalConfig.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Ly12/k0;", "", "", "title", "closeLabel", "Lmd0/mc2;", "navType", "Ly12/n;", "analytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/mc2;Ly12/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lmd0/mc2;", "()Lmd0/mc2;", "d", "Ly12/n;", "getAnalytics", "()Ly12/n;", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y12.k0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ModalToolbar {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String closeLabel;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final mc2 navType;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ExperimentalAnalytics analytics;

    public ModalToolbar(@NotNull String title, @NotNull String closeLabel, @NotNull mc2 navType, ExperimentalAnalytics experimentalAnalytics) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(closeLabel, "closeLabel");
        Intrinsics.checkNotNullParameter(navType, "navType");
        this.title = title;
        this.closeLabel = closeLabel;
        this.navType = navType;
        this.analytics = experimentalAnalytics;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getCloseLabel() {
        return this.closeLabel;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final mc2 getNavType() {
        return this.navType;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModalToolbar)) {
            return false;
        }
        ModalToolbar modalToolbar = (ModalToolbar) other;
        return Intrinsics.m123810e(this.title, modalToolbar.title) && Intrinsics.m123810e(this.closeLabel, modalToolbar.closeLabel) && this.navType == modalToolbar.navType && Intrinsics.m123810e(this.analytics, modalToolbar.analytics);
    }

    public int hashCode() {
        int iHashCode = ((((this.title.hashCode() * 31) + this.closeLabel.hashCode()) * 31) + this.navType.hashCode()) * 31;
        ExperimentalAnalytics experimentalAnalytics = this.analytics;
        return iHashCode + (experimentalAnalytics == null ? 0 : experimentalAnalytics.hashCode());
    }

    @NotNull
    public String toString() {
        return "ModalToolbar(title=" + this.title + ", closeLabel=" + this.closeLabel + ", navType=" + this.navType + ", analytics=" + this.analytics + ")";
    }
}
