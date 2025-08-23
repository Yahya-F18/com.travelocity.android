package androidx.compose.material3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p394l0.C42563x;
import p724x1.TextStyle;

/* compiled from: Typography.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010!R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010!R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001f\u001a\u0004\b&\u0010!R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b'\u0010!R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001f\u001a\u0004\b(\u0010!R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001f\u001a\u0004\b)\u0010!R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001f\u001a\u0004\b*\u0010!R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\u001f\u001a\u0004\b+\u0010!R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010\u001f\u001a\u0004\b\u001e\u0010!R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010\u001f\u001a\u0004\b\"\u0010!R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010\u001f\u001a\u0004\b$\u0010!R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\u001f\u001a\u0004\b,\u0010!R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010\u001f\u001a\u0004\b-\u0010!R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010\u001f\u001a\u0004\b.\u0010!¨\u0006/"}, m122960d2 = {"Landroidx/compose/material3/w1;", "", "Lx1/v0;", "displayLarge", "displayMedium", "displaySmall", "headlineLarge", "headlineMedium", "headlineSmall", "titleLarge", "titleMedium", "titleSmall", "bodyLarge", "bodyMedium", "bodySmall", "labelLarge", "labelMedium", "labelSmall", "<init>", "(Lx1/v0;Lx1/v0;Lx1/v0;Lx1/v0;Lx1/v0;Lx1/v0;Lx1/v0;Lx1/v0;Lx1/v0;Lx1/v0;Lx1/v0;Lx1/v0;Lx1/v0;Lx1/v0;Lx1/v0;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lx1/v0;", "d", "()Lx1/v0;", "b", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "i", "m", "n", "o", "j", "k", "l", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.material3.w1, reason: from toString */
/* loaded from: classes.dex */
public final class Typography {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final TextStyle displayLarge;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final TextStyle displayMedium;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final TextStyle displaySmall;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final TextStyle headlineLarge;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final TextStyle headlineMedium;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final TextStyle headlineSmall;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final TextStyle titleLarge;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final TextStyle titleMedium;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final TextStyle titleSmall;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final TextStyle bodyLarge;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final TextStyle bodyMedium;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final TextStyle bodySmall;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final TextStyle labelLarge;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final TextStyle labelMedium;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @NotNull
    public final TextStyle labelSmall;

    public Typography() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final TextStyle getBodyLarge() {
        return this.bodyLarge;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final TextStyle getBodyMedium() {
        return this.bodyMedium;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final TextStyle getBodySmall() {
        return this.bodySmall;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final TextStyle getDisplayLarge() {
        return this.displayLarge;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final TextStyle getDisplayMedium() {
        return this.displayMedium;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Typography)) {
            return false;
        }
        Typography typography = (Typography) other;
        return Intrinsics.m123810e(this.displayLarge, typography.displayLarge) && Intrinsics.m123810e(this.displayMedium, typography.displayMedium) && Intrinsics.m123810e(this.displaySmall, typography.displaySmall) && Intrinsics.m123810e(this.headlineLarge, typography.headlineLarge) && Intrinsics.m123810e(this.headlineMedium, typography.headlineMedium) && Intrinsics.m123810e(this.headlineSmall, typography.headlineSmall) && Intrinsics.m123810e(this.titleLarge, typography.titleLarge) && Intrinsics.m123810e(this.titleMedium, typography.titleMedium) && Intrinsics.m123810e(this.titleSmall, typography.titleSmall) && Intrinsics.m123810e(this.bodyLarge, typography.bodyLarge) && Intrinsics.m123810e(this.bodyMedium, typography.bodyMedium) && Intrinsics.m123810e(this.bodySmall, typography.bodySmall) && Intrinsics.m123810e(this.labelLarge, typography.labelLarge) && Intrinsics.m123810e(this.labelMedium, typography.labelMedium) && Intrinsics.m123810e(this.labelSmall, typography.labelSmall);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final TextStyle getDisplaySmall() {
        return this.displaySmall;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final TextStyle getHeadlineLarge() {
        return this.headlineLarge;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final TextStyle getHeadlineMedium() {
        return this.headlineMedium;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((this.displayLarge.hashCode() * 31) + this.displayMedium.hashCode()) * 31) + this.displaySmall.hashCode()) * 31) + this.headlineLarge.hashCode()) * 31) + this.headlineMedium.hashCode()) * 31) + this.headlineSmall.hashCode()) * 31) + this.titleLarge.hashCode()) * 31) + this.titleMedium.hashCode()) * 31) + this.titleSmall.hashCode()) * 31) + this.bodyLarge.hashCode()) * 31) + this.bodyMedium.hashCode()) * 31) + this.bodySmall.hashCode()) * 31) + this.labelLarge.hashCode()) * 31) + this.labelMedium.hashCode()) * 31) + this.labelSmall.hashCode();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final TextStyle getHeadlineSmall() {
        return this.headlineSmall;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final TextStyle getLabelLarge() {
        return this.labelLarge;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final TextStyle getLabelMedium() {
        return this.labelMedium;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final TextStyle getLabelSmall() {
        return this.labelSmall;
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final TextStyle getTitleLarge() {
        return this.titleLarge;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final TextStyle getTitleMedium() {
        return this.titleMedium;
    }

    @NotNull
    /* renamed from: o, reason: from getter */
    public final TextStyle getTitleSmall() {
        return this.titleSmall;
    }

    @NotNull
    public String toString() {
        return "Typography(displayLarge=" + this.displayLarge + ", displayMedium=" + this.displayMedium + ",displaySmall=" + this.displaySmall + ", headlineLarge=" + this.headlineLarge + ", headlineMedium=" + this.headlineMedium + ", headlineSmall=" + this.headlineSmall + ", titleLarge=" + this.titleLarge + ", titleMedium=" + this.titleMedium + ", titleSmall=" + this.titleSmall + ", bodyLarge=" + this.bodyLarge + ", bodyMedium=" + this.bodyMedium + ", bodySmall=" + this.bodySmall + ", labelLarge=" + this.labelLarge + ", labelMedium=" + this.labelMedium + ", labelSmall=" + this.labelSmall + ')';
    }

    public Typography(@NotNull TextStyle textStyle, @NotNull TextStyle textStyle2, @NotNull TextStyle textStyle3, @NotNull TextStyle textStyle4, @NotNull TextStyle textStyle5, @NotNull TextStyle textStyle6, @NotNull TextStyle textStyle7, @NotNull TextStyle textStyle8, @NotNull TextStyle textStyle9, @NotNull TextStyle textStyle10, @NotNull TextStyle textStyle11, @NotNull TextStyle textStyle12, @NotNull TextStyle textStyle13, @NotNull TextStyle textStyle14, @NotNull TextStyle textStyle15) {
        this.displayLarge = textStyle;
        this.displayMedium = textStyle2;
        this.displaySmall = textStyle3;
        this.headlineLarge = textStyle4;
        this.headlineMedium = textStyle5;
        this.headlineSmall = textStyle6;
        this.titleLarge = textStyle7;
        this.titleMedium = textStyle8;
        this.titleSmall = textStyle9;
        this.bodyLarge = textStyle10;
        this.bodyMedium = textStyle11;
        this.bodySmall = textStyle12;
        this.labelLarge = textStyle13;
        this.labelMedium = textStyle14;
        this.labelSmall = textStyle15;
    }

    public /* synthetic */ Typography(TextStyle textStyle, TextStyle textStyle2, TextStyle textStyle3, TextStyle textStyle4, TextStyle textStyle5, TextStyle textStyle6, TextStyle textStyle7, TextStyle textStyle8, TextStyle textStyle9, TextStyle textStyle10, TextStyle textStyle11, TextStyle textStyle12, TextStyle textStyle13, TextStyle textStyle14, TextStyle textStyle15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? C42563x.f169679a.m134136d() : textStyle, (i14 & 2) != 0 ? C42563x.f169679a.m134137e() : textStyle2, (i14 & 4) != 0 ? C42563x.f169679a.m134138f() : textStyle3, (i14 & 8) != 0 ? C42563x.f169679a.m134139g() : textStyle4, (i14 & 16) != 0 ? C42563x.f169679a.m134140h() : textStyle5, (i14 & 32) != 0 ? C42563x.f169679a.m134141i() : textStyle6, (i14 & 64) != 0 ? C42563x.f169679a.m134145m() : textStyle7, (i14 & 128) != 0 ? C42563x.f169679a.m134146n() : textStyle8, (i14 & 256) != 0 ? C42563x.f169679a.m134147o() : textStyle9, (i14 & 512) != 0 ? C42563x.f169679a.m134133a() : textStyle10, (i14 & 1024) != 0 ? C42563x.f169679a.m134134b() : textStyle11, (i14 & 2048) != 0 ? C42563x.f169679a.m134135c() : textStyle12, (i14 & 4096) != 0 ? C42563x.f169679a.m134142j() : textStyle13, (i14 & Segment.SIZE) != 0 ? C42563x.f169679a.m134143k() : textStyle14, (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? C42563x.f169679a.m134144l() : textStyle15);
    }
}
