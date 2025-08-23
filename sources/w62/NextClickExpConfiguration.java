package w62;

import a72.PropertyTypesGridConfiguration;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.graphics.Color;
import b72.EnumC6126a;
import b72.StoriesSliderConfiguration;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.q33;
import md3.EnumC52075c;
import okhttp3.internal.http2.Http2;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import z62.VerticalPagerConfiguration;

/* compiled from: NextClickExpConfiguration.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b#\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014B©\u0001\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\r\u0012\u0006\u0010\u0016\u001a\u00020\r\u0012\u0006\u0010\u0017\u001a\u00020\r\u0012\u0006\u0010\u0018\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\u0019\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001a\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001a\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\b\b\u0002\u0010 \u001a\u00020\u001f\u0012\b\b\u0002\u0010!\u001a\u00020\u001f\u0012\b\b\u0002\u0010\"\u001a\u00020\u001f\u0012\b\b\u0002\u0010$\u001a\u00020#¢\u0006\u0004\b\u0013\u0010%J\u0010\u0010'\u001a\u00020&HÖ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020#HÖ\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010,\u001a\u00020\u001f2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b,\u0010-R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b8\u0010:\u001a\u0004\b;\u0010<R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b2\u0010?R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b0\u00103\u001a\u0004\b.\u00105R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b;\u0010@\u001a\u0004\bA\u0010BR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\b=\u0010ER\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\b6\u0010H¨\u0006I"}, m122960d2 = {"Lw62/i;", "", "Lmd0/q33;", "variant", "Landroidx/compose/foundation/layout/f1;", "themesGridPagePadding", "Lb72/b;", "sliderConfiguration", "Lz62/a;", "verticalPagerConfiguration", "La72/i;", "propertyTypesGridConfiguration", "contentPadding", "Ll2/h;", "gridItemsPadding", "Lmd3/c;", "textTheme", "", "slideDuration", "<init>", "(Lmd0/q33;Landroidx/compose/foundation/layout/f1;Lb72/b;Lz62/a;La72/i;Landroidx/compose/foundation/layout/f1;FLmd3/c;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "spaceBetweenIndicator", "indicatorHeight", "indicatorCorner", "indicatorBarPadding", "verticalPagerPadding", "Landroidx/compose/ui/graphics/Color;", "indicatorBackgroundColor", "indicatorProgressColor", "Lb72/a;", "pagerScrollMethod", "", "hideIndicators", "animatePageChange", "showBackButton", "", "propertyTypesGridSpan", "(Lmd0/q33;FFFLandroidx/compose/foundation/layout/f1;Landroidx/compose/foundation/layout/f1;Landroidx/compose/foundation/layout/f1;Landroidx/compose/foundation/layout/f1;FLmd3/c;JJJLb72/a;ZZZILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/q33;", PhoneLaunchActivity.TAG, "()Lmd0/q33;", "b", "Landroidx/compose/foundation/layout/f1;", "getThemesGridPagePadding", "()Landroidx/compose/foundation/layout/f1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lb72/b;", "d", "()Lb72/b;", "Lz62/a;", "g", "()Lz62/a;", "e", "La72/i;", "()La72/i;", "F", "getGridItemsPadding-D9Ej5fM", "()F", "h", "Lmd3/c;", "()Lmd3/c;", "i", "J", "()J", "global-navigation_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: w62.i, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class NextClickExpConfiguration {

    /* renamed from: j */
    public static final int f323871j = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final q33 variant;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC2006f1 themesGridPagePadding;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final StoriesSliderConfiguration sliderConfiguration;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final VerticalPagerConfiguration verticalPagerConfiguration;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final PropertyTypesGridConfiguration propertyTypesGridConfiguration;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC2006f1 contentPadding;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final float gridItemsPadding;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC52075c textTheme;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final long slideDuration;

    public /* synthetic */ NextClickExpConfiguration(q33 q33Var, float f14, float f15, float f16, InterfaceC2006f1 interfaceC2006f1, InterfaceC2006f1 interfaceC2006f12, InterfaceC2006f1 interfaceC2006f13, InterfaceC2006f1 interfaceC2006f14, float f17, EnumC52075c enumC52075c, long j14, long j15, long j16, EnumC6126a enumC6126a, boolean z14, boolean z15, boolean z16, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(q33Var, f14, f15, f16, interfaceC2006f1, interfaceC2006f12, interfaceC2006f13, interfaceC2006f14, f17, enumC52075c, j14, j15, j16, enumC6126a, z14, z15, z16, i14);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final InterfaceC2006f1 getContentPadding() {
        return this.contentPadding;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final PropertyTypesGridConfiguration getPropertyTypesGridConfiguration() {
        return this.propertyTypesGridConfiguration;
    }

    /* renamed from: c, reason: from getter */
    public final long getSlideDuration() {
        return this.slideDuration;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final StoriesSliderConfiguration getSliderConfiguration() {
        return this.sliderConfiguration;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final EnumC52075c getTextTheme() {
        return this.textTheme;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NextClickExpConfiguration)) {
            return false;
        }
        NextClickExpConfiguration nextClickExpConfiguration = (NextClickExpConfiguration) other;
        return this.variant == nextClickExpConfiguration.variant && Intrinsics.m123810e(this.themesGridPagePadding, nextClickExpConfiguration.themesGridPagePadding) && Intrinsics.m123810e(this.sliderConfiguration, nextClickExpConfiguration.sliderConfiguration) && Intrinsics.m123810e(this.verticalPagerConfiguration, nextClickExpConfiguration.verticalPagerConfiguration) && Intrinsics.m123810e(this.propertyTypesGridConfiguration, nextClickExpConfiguration.propertyTypesGridConfiguration) && Intrinsics.m123810e(this.contentPadding, nextClickExpConfiguration.contentPadding) && C42759h.m134764r(this.gridItemsPadding, nextClickExpConfiguration.gridItemsPadding) && this.textTheme == nextClickExpConfiguration.textTheme && this.slideDuration == nextClickExpConfiguration.slideDuration;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final q33 getVariant() {
        return this.variant;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final VerticalPagerConfiguration getVerticalPagerConfiguration() {
        return this.verticalPagerConfiguration;
    }

    public int hashCode() {
        return (((((((((((((((this.variant.hashCode() * 31) + this.themesGridPagePadding.hashCode()) * 31) + this.sliderConfiguration.hashCode()) * 31) + this.verticalPagerConfiguration.hashCode()) * 31) + this.propertyTypesGridConfiguration.hashCode()) * 31) + this.contentPadding.hashCode()) * 31) + C42759h.m134765t(this.gridItemsPadding)) * 31) + this.textTheme.hashCode()) * 31) + Long.hashCode(this.slideDuration);
    }

    @NotNull
    public String toString() {
        return "NextClickExpConfiguration(variant=" + this.variant + ", themesGridPagePadding=" + this.themesGridPagePadding + ", sliderConfiguration=" + this.sliderConfiguration + ", verticalPagerConfiguration=" + this.verticalPagerConfiguration + ", propertyTypesGridConfiguration=" + this.propertyTypesGridConfiguration + ", contentPadding=" + this.contentPadding + ", gridItemsPadding=" + C42759h.m134766u(this.gridItemsPadding) + ", textTheme=" + this.textTheme + ", slideDuration=" + this.slideDuration + ")";
    }

    public /* synthetic */ NextClickExpConfiguration(q33 q33Var, InterfaceC2006f1 interfaceC2006f1, StoriesSliderConfiguration c6127b, VerticalPagerConfiguration verticalPagerConfiguration, PropertyTypesGridConfiguration propertyTypesGridConfiguration, InterfaceC2006f1 interfaceC2006f12, float f14, EnumC52075c enumC52075c, long j14, DefaultConstructorMarker defaultConstructorMarker) {
        this(q33Var, interfaceC2006f1, c6127b, verticalPagerConfiguration, propertyTypesGridConfiguration, interfaceC2006f12, f14, enumC52075c, j14);
    }

    public NextClickExpConfiguration(q33 variant, InterfaceC2006f1 themesGridPagePadding, StoriesSliderConfiguration sliderConfiguration, VerticalPagerConfiguration verticalPagerConfiguration, PropertyTypesGridConfiguration propertyTypesGridConfiguration, InterfaceC2006f1 contentPadding, float f14, EnumC52075c textTheme, long j14) {
        Intrinsics.checkNotNullParameter(variant, "variant");
        Intrinsics.checkNotNullParameter(themesGridPagePadding, "themesGridPagePadding");
        Intrinsics.checkNotNullParameter(sliderConfiguration, "sliderConfiguration");
        Intrinsics.checkNotNullParameter(verticalPagerConfiguration, "verticalPagerConfiguration");
        Intrinsics.checkNotNullParameter(propertyTypesGridConfiguration, "propertyTypesGridConfiguration");
        Intrinsics.checkNotNullParameter(contentPadding, "contentPadding");
        Intrinsics.checkNotNullParameter(textTheme, "textTheme");
        this.variant = variant;
        this.themesGridPagePadding = themesGridPagePadding;
        this.sliderConfiguration = sliderConfiguration;
        this.verticalPagerConfiguration = verticalPagerConfiguration;
        this.propertyTypesGridConfiguration = propertyTypesGridConfiguration;
        this.contentPadding = contentPadding;
        this.gridItemsPadding = f14;
        this.textTheme = textTheme;
        this.slideDuration = j14;
    }

    public /* synthetic */ NextClickExpConfiguration(q33 q33Var, float f14, float f15, float f16, InterfaceC2006f1 interfaceC2006f1, InterfaceC2006f1 interfaceC2006f12, InterfaceC2006f1 interfaceC2006f13, InterfaceC2006f1 interfaceC2006f14, float f17, EnumC52075c enumC52075c, long j14, long j15, long j16, EnumC6126a enumC6126a, boolean z14, boolean z15, boolean z16, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(q33Var, f14, f15, f16, interfaceC2006f1, interfaceC2006f12, interfaceC2006f13, interfaceC2006f14, f17, (i15 & 512) != 0 ? EnumC52075c.f208134e : enumC52075c, (i15 & 1024) != 0 ? Color.m13120n(Color.INSTANCE.m13135e(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null) : j14, (i15 & 2048) != 0 ? Color.INSTANCE.m13133c() : j15, (i15 & 4096) != 0 ? 10000L : j16, enumC6126a, (i15 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? false : z14, (32768 & i15) != 0 ? true : z15, (65536 & i15) != 0 ? false : z16, (i15 & 131072) != 0 ? 2 : i14, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NextClickExpConfiguration(q33 variant, float f14, float f15, float f16, InterfaceC2006f1 indicatorBarPadding, InterfaceC2006f1 contentPadding, InterfaceC2006f1 verticalPagerPadding, InterfaceC2006f1 themesGridPagePadding, float f17, EnumC52075c textTheme, long j14, long j15, long j16, EnumC6126a pagerScrollMethod, boolean z14, boolean z15, boolean z16, int i14) {
        this(variant, themesGridPagePadding, new StoriesSliderConfiguration(f14, f15, f16, indicatorBarPadding, j14, j15, j16, pagerScrollMethod, z14, z15, null), new VerticalPagerConfiguration(verticalPagerPadding, j15, j14, pagerScrollMethod, z15, null), new PropertyTypesGridConfiguration(themesGridPagePadding, f17, z16, i14, null), contentPadding, f17, textTheme, j16, null);
        Intrinsics.checkNotNullParameter(variant, "variant");
        Intrinsics.checkNotNullParameter(indicatorBarPadding, "indicatorBarPadding");
        Intrinsics.checkNotNullParameter(contentPadding, "contentPadding");
        Intrinsics.checkNotNullParameter(verticalPagerPadding, "verticalPagerPadding");
        Intrinsics.checkNotNullParameter(themesGridPagePadding, "themesGridPagePadding");
        Intrinsics.checkNotNullParameter(textTheme, "textTheme");
        Intrinsics.checkNotNullParameter(pagerScrollMethod, "pagerScrollMethod");
    }
}
