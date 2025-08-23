package n12;

import com.eg.sharedui.NoTestCoverageGenerated;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import o12.SpannableText;
import org.jetbrains.annotations.NotNull;
import t12.SweepstakesSignUpData;

/* compiled from: SweepstakesDashboardData.kt */
@NoTestCoverageGenerated
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0018\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001f\u001a\u0004\b\u001c\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b#\u0010%\u001a\u0004\b!\u0010&¨\u0006'"}, m122960d2 = {"Ln12/h;", "", "Ln12/b;", "imageSection", "Ln12/a;", "detailSection", "Lo12/b;", "footer", "Lt12/b;", "signUpScreen", "Lke/l;", "impressionAnalytics", "<init>", "(Ln12/b;Ln12/a;Lo12/b;Lt12/b;Lke/l;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln12/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ln12/b;", "b", "Ln12/a;", "()Ln12/a;", "Lo12/b;", "()Lo12/b;", "d", "Lt12/b;", "e", "()Lt12/b;", "Lke/l;", "()Lke/l;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: n12.h, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class SweepstakesDashboardData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final DashboardImageSection imageSection;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final DashboardDetailSection detailSection;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final SpannableText footer;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final SweepstakesSignUpData signUpScreen;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final ClientSideAnalytics impressionAnalytics;

    public SweepstakesDashboardData(@NotNull DashboardImageSection imageSection, @NotNull DashboardDetailSection detailSection, SpannableText spannableText, SweepstakesSignUpData sweepstakesSignUpData, @NotNull ClientSideAnalytics impressionAnalytics) {
        Intrinsics.checkNotNullParameter(imageSection, "imageSection");
        Intrinsics.checkNotNullParameter(detailSection, "detailSection");
        Intrinsics.checkNotNullParameter(impressionAnalytics, "impressionAnalytics");
        this.imageSection = imageSection;
        this.detailSection = detailSection;
        this.footer = spannableText;
        this.signUpScreen = sweepstakesSignUpData;
        this.impressionAnalytics = impressionAnalytics;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final DashboardDetailSection getDetailSection() {
        return this.detailSection;
    }

    /* renamed from: b, reason: from getter */
    public final SpannableText getFooter() {
        return this.footer;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final DashboardImageSection getImageSection() {
        return this.imageSection;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final ClientSideAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    /* renamed from: e, reason: from getter */
    public final SweepstakesSignUpData getSignUpScreen() {
        return this.signUpScreen;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SweepstakesDashboardData)) {
            return false;
        }
        SweepstakesDashboardData sweepstakesDashboardData = (SweepstakesDashboardData) other;
        return Intrinsics.m123810e(this.imageSection, sweepstakesDashboardData.imageSection) && Intrinsics.m123810e(this.detailSection, sweepstakesDashboardData.detailSection) && Intrinsics.m123810e(this.footer, sweepstakesDashboardData.footer) && Intrinsics.m123810e(this.signUpScreen, sweepstakesDashboardData.signUpScreen) && Intrinsics.m123810e(this.impressionAnalytics, sweepstakesDashboardData.impressionAnalytics);
    }

    public int hashCode() {
        int iHashCode = ((this.imageSection.hashCode() * 31) + this.detailSection.hashCode()) * 31;
        SpannableText spannableText = this.footer;
        int iHashCode2 = (iHashCode + (spannableText == null ? 0 : spannableText.hashCode())) * 31;
        SweepstakesSignUpData sweepstakesSignUpData = this.signUpScreen;
        return ((iHashCode2 + (sweepstakesSignUpData != null ? sweepstakesSignUpData.hashCode() : 0)) * 31) + this.impressionAnalytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "SweepstakesDashboardData(imageSection=" + this.imageSection + ", detailSection=" + this.detailSection + ", footer=" + this.footer + ", signUpScreen=" + this.signUpScreen + ", impressionAnalytics=" + this.impressionAnalytics + ")";
    }
}
