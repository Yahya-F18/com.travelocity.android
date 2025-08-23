package b72;

import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.graphics.Color;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: StoriesSliderConfiguration.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013Jt\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000fHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010!R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010!R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b(\u0010+\u001a\u0004\b-\u0010,R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b%\u0010+\u001a\u0004\b.\u0010,R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b#\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b-\u00102\u001a\u0004\b&\u00103R\u0017\u0010\u0011\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b0\u00102\u001a\u0004\b$\u00103¨\u00064"}, m122960d2 = {"Lb72/b;", "", "Ll2/h;", "spaceBetweenIndicator", "indicatorHeight", "indicatorCorner", "Landroidx/compose/foundation/layout/f1;", "indicatorBarPadding", "Landroidx/compose/ui/graphics/Color;", "indicatorBackgroundColor", "indicatorProgressColor", "", "slideDuration", "Lb72/a;", "pagerScrollMethod", "", "hideIndicators", "animatePageChange", "<init>", "(FFFLandroidx/compose/foundation/layout/f1;JJJLb72/a;ZZLkotlin/jvm/internal/DefaultConstructorMarker;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FFFLandroidx/compose/foundation/layout/f1;JJJLb72/a;ZZ)Lb72/b;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "F", "l", "()F", "b", "h", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "d", "Landroidx/compose/foundation/layout/f1;", PhoneLaunchActivity.TAG, "()Landroidx/compose/foundation/layout/f1;", "e", "J", "()J", "i", "k", "Lb72/a;", "j", "()Lb72/a;", "Z", "()Z", "global-navigation_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b72.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class StoriesSliderConfiguration {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float spaceBetweenIndicator;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float indicatorHeight;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final float indicatorCorner;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC2006f1 indicatorBarPadding;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final long indicatorBackgroundColor;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final long indicatorProgressColor;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final long slideDuration;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC6126a pagerScrollMethod;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final boolean hideIndicators;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final boolean animatePageChange;

    public /* synthetic */ StoriesSliderConfiguration(float f14, float f15, float f16, InterfaceC2006f1 interfaceC2006f1, long j14, long j15, long j16, EnumC6126a enumC6126a, boolean z14, boolean z15, DefaultConstructorMarker defaultConstructorMarker) {
        this(f14, f15, f16, interfaceC2006f1, j14, j15, j16, enumC6126a, z14, z15);
    }

    /* renamed from: b */
    public static /* synthetic */ StoriesSliderConfiguration m27198b(StoriesSliderConfiguration storiesSliderConfiguration, float f14, float f15, float f16, InterfaceC2006f1 interfaceC2006f1, long j14, long j15, long j16, EnumC6126a enumC6126a, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            f14 = storiesSliderConfiguration.spaceBetweenIndicator;
        }
        return storiesSliderConfiguration.m27199a(f14, (i14 & 2) != 0 ? storiesSliderConfiguration.indicatorHeight : f15, (i14 & 4) != 0 ? storiesSliderConfiguration.indicatorCorner : f16, (i14 & 8) != 0 ? storiesSliderConfiguration.indicatorBarPadding : interfaceC2006f1, (i14 & 16) != 0 ? storiesSliderConfiguration.indicatorBackgroundColor : j14, (i14 & 32) != 0 ? storiesSliderConfiguration.indicatorProgressColor : j15, (i14 & 64) != 0 ? storiesSliderConfiguration.slideDuration : j16, (i14 & 128) != 0 ? storiesSliderConfiguration.pagerScrollMethod : enumC6126a, (i14 & 256) != 0 ? storiesSliderConfiguration.hideIndicators : z14, (i14 & 512) != 0 ? storiesSliderConfiguration.animatePageChange : z15);
    }

    @NotNull
    /* renamed from: a */
    public final StoriesSliderConfiguration m27199a(float spaceBetweenIndicator, float indicatorHeight, float indicatorCorner, @NotNull InterfaceC2006f1 indicatorBarPadding, long indicatorBackgroundColor, long indicatorProgressColor, long slideDuration, @NotNull EnumC6126a pagerScrollMethod, boolean hideIndicators, boolean animatePageChange) {
        Intrinsics.checkNotNullParameter(indicatorBarPadding, "indicatorBarPadding");
        Intrinsics.checkNotNullParameter(pagerScrollMethod, "pagerScrollMethod");
        return new StoriesSliderConfiguration(spaceBetweenIndicator, indicatorHeight, indicatorCorner, indicatorBarPadding, indicatorBackgroundColor, indicatorProgressColor, slideDuration, pagerScrollMethod, hideIndicators, animatePageChange, null);
    }

    /* renamed from: c, reason: from getter */
    public final boolean getAnimatePageChange() {
        return this.animatePageChange;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getHideIndicators() {
        return this.hideIndicators;
    }

    /* renamed from: e, reason: from getter */
    public final long getIndicatorBackgroundColor() {
        return this.indicatorBackgroundColor;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoriesSliderConfiguration)) {
            return false;
        }
        StoriesSliderConfiguration storiesSliderConfiguration = (StoriesSliderConfiguration) other;
        return C42759h.m134764r(this.spaceBetweenIndicator, storiesSliderConfiguration.spaceBetweenIndicator) && C42759h.m134764r(this.indicatorHeight, storiesSliderConfiguration.indicatorHeight) && C42759h.m134764r(this.indicatorCorner, storiesSliderConfiguration.indicatorCorner) && Intrinsics.m123810e(this.indicatorBarPadding, storiesSliderConfiguration.indicatorBarPadding) && Color.m13122p(this.indicatorBackgroundColor, storiesSliderConfiguration.indicatorBackgroundColor) && Color.m13122p(this.indicatorProgressColor, storiesSliderConfiguration.indicatorProgressColor) && this.slideDuration == storiesSliderConfiguration.slideDuration && this.pagerScrollMethod == storiesSliderConfiguration.pagerScrollMethod && this.hideIndicators == storiesSliderConfiguration.hideIndicators && this.animatePageChange == storiesSliderConfiguration.animatePageChange;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final InterfaceC2006f1 getIndicatorBarPadding() {
        return this.indicatorBarPadding;
    }

    /* renamed from: g, reason: from getter */
    public final float getIndicatorCorner() {
        return this.indicatorCorner;
    }

    /* renamed from: h, reason: from getter */
    public final float getIndicatorHeight() {
        return this.indicatorHeight;
    }

    public int hashCode() {
        return (((((((((((((((((C42759h.m134765t(this.spaceBetweenIndicator) * 31) + C42759h.m134765t(this.indicatorHeight)) * 31) + C42759h.m134765t(this.indicatorCorner)) * 31) + this.indicatorBarPadding.hashCode()) * 31) + Color.m13128v(this.indicatorBackgroundColor)) * 31) + Color.m13128v(this.indicatorProgressColor)) * 31) + Long.hashCode(this.slideDuration)) * 31) + this.pagerScrollMethod.hashCode()) * 31) + Boolean.hashCode(this.hideIndicators)) * 31) + Boolean.hashCode(this.animatePageChange);
    }

    /* renamed from: i, reason: from getter */
    public final long getIndicatorProgressColor() {
        return this.indicatorProgressColor;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final EnumC6126a getPagerScrollMethod() {
        return this.pagerScrollMethod;
    }

    /* renamed from: k, reason: from getter */
    public final long getSlideDuration() {
        return this.slideDuration;
    }

    /* renamed from: l, reason: from getter */
    public final float getSpaceBetweenIndicator() {
        return this.spaceBetweenIndicator;
    }

    @NotNull
    public String toString() {
        return "StoriesSliderConfiguration(spaceBetweenIndicator=" + C42759h.m134766u(this.spaceBetweenIndicator) + ", indicatorHeight=" + C42759h.m134766u(this.indicatorHeight) + ", indicatorCorner=" + C42759h.m134766u(this.indicatorCorner) + ", indicatorBarPadding=" + this.indicatorBarPadding + ", indicatorBackgroundColor=" + Color.m13129w(this.indicatorBackgroundColor) + ", indicatorProgressColor=" + Color.m13129w(this.indicatorProgressColor) + ", slideDuration=" + this.slideDuration + ", pagerScrollMethod=" + this.pagerScrollMethod + ", hideIndicators=" + this.hideIndicators + ", animatePageChange=" + this.animatePageChange + ")";
    }

    public StoriesSliderConfiguration(float f14, float f15, float f16, InterfaceC2006f1 indicatorBarPadding, long j14, long j15, long j16, EnumC6126a pagerScrollMethod, boolean z14, boolean z15) {
        Intrinsics.checkNotNullParameter(indicatorBarPadding, "indicatorBarPadding");
        Intrinsics.checkNotNullParameter(pagerScrollMethod, "pagerScrollMethod");
        this.spaceBetweenIndicator = f14;
        this.indicatorHeight = f15;
        this.indicatorCorner = f16;
        this.indicatorBarPadding = indicatorBarPadding;
        this.indicatorBackgroundColor = j14;
        this.indicatorProgressColor = j15;
        this.slideDuration = j16;
        this.pagerScrollMethod = pagerScrollMethod;
        this.hideIndicators = z14;
        this.animatePageChange = z15;
    }
}
