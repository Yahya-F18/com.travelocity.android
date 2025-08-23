package e12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ForceUpgradeScreenModel.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, m122960d2 = {"Le12/a;", "", "", "buttonAppUpgradeTitle", "buttonAppUpgradeAnalytics", "buttonAppUpgradeContentDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e12.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class AppUpgradeButton {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String buttonAppUpgradeTitle;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String buttonAppUpgradeAnalytics;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String buttonAppUpgradeContentDescription;

    public AppUpgradeButton(@NotNull String buttonAppUpgradeTitle, @NotNull String buttonAppUpgradeAnalytics, @NotNull String buttonAppUpgradeContentDescription) {
        Intrinsics.checkNotNullParameter(buttonAppUpgradeTitle, "buttonAppUpgradeTitle");
        Intrinsics.checkNotNullParameter(buttonAppUpgradeAnalytics, "buttonAppUpgradeAnalytics");
        Intrinsics.checkNotNullParameter(buttonAppUpgradeContentDescription, "buttonAppUpgradeContentDescription");
        this.buttonAppUpgradeTitle = buttonAppUpgradeTitle;
        this.buttonAppUpgradeAnalytics = buttonAppUpgradeAnalytics;
        this.buttonAppUpgradeContentDescription = buttonAppUpgradeContentDescription;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getButtonAppUpgradeAnalytics() {
        return this.buttonAppUpgradeAnalytics;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getButtonAppUpgradeContentDescription() {
        return this.buttonAppUpgradeContentDescription;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getButtonAppUpgradeTitle() {
        return this.buttonAppUpgradeTitle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppUpgradeButton)) {
            return false;
        }
        AppUpgradeButton appUpgradeButton = (AppUpgradeButton) other;
        return Intrinsics.m123810e(this.buttonAppUpgradeTitle, appUpgradeButton.buttonAppUpgradeTitle) && Intrinsics.m123810e(this.buttonAppUpgradeAnalytics, appUpgradeButton.buttonAppUpgradeAnalytics) && Intrinsics.m123810e(this.buttonAppUpgradeContentDescription, appUpgradeButton.buttonAppUpgradeContentDescription);
    }

    public int hashCode() {
        return (((this.buttonAppUpgradeTitle.hashCode() * 31) + this.buttonAppUpgradeAnalytics.hashCode()) * 31) + this.buttonAppUpgradeContentDescription.hashCode();
    }

    @NotNull
    public String toString() {
        return "AppUpgradeButton(buttonAppUpgradeTitle=" + this.buttonAppUpgradeTitle + ", buttonAppUpgradeAnalytics=" + this.buttonAppUpgradeAnalytics + ", buttonAppUpgradeContentDescription=" + this.buttonAppUpgradeContentDescription + ")";
    }
}
