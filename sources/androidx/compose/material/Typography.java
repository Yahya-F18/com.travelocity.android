package androidx.compose.material;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.AbstractC7402n;
import kotlin.FontWeight;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42774w;
import p724x1.TextStyle;

/* compiled from: Typography.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001Bq\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011B\u0095\u0001\b\u0016\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010 \u001a\u0004\b(\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010 \u001a\u0004\b)\u0010\"R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010 \u001a\u0004\b*\u0010\"R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010 \u001a\u0004\b+\u0010\"R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010 \u001a\u0004\b,\u0010\"R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010 \u001a\u0004\b\u001f\u0010\"R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010 \u001a\u0004\b#\u0010\"R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010 \u001a\u0004\b%\u0010\"R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010 \u001a\u0004\b'\u0010\"R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u0010 \u001a\u0004\b0\u0010\"¨\u00061"}, m122960d2 = {"Landroidx/compose/material/c4;", "", "Lx1/v0;", "h1", "h2", "h3", "h4", "h5", "h6", "subtitle1", "subtitle2", "body1", "body2", "button", "caption", "overline", "<init>", "(Lx1/v0;Lx1/v0;Lx1/v0;Lx1/v0;Lx1/v0;Lx1/v0;Lx1/v0;Lx1/v0;Lx1/v0;Lx1/v0;Lx1/v0;Lx1/v0;Lx1/v0;)V", "Lc2/n;", "defaultFontFamily", "(Lc2/n;Lx1/v0;Lx1/v0;Lx1/v0;Lx1/v0;Lx1/v0;Lx1/v0;Lx1/v0;Lx1/v0;Lx1/v0;Lx1/v0;Lx1/v0;Lx1/v0;Lx1/v0;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lx1/v0;", "getH1", "()Lx1/v0;", "b", "getH2", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "d", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "m", "getOverline", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.material.c4, reason: from toString */
/* loaded from: classes.dex */
public final class Typography {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final TextStyle h1;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final TextStyle h2;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final TextStyle h3;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final TextStyle h4;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final TextStyle h5;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final TextStyle h6;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final TextStyle subtitle1;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final TextStyle subtitle2;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final TextStyle body1;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final TextStyle body2;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final TextStyle button;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final TextStyle caption;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final TextStyle overline;

    public Typography(@NotNull TextStyle textStyle, @NotNull TextStyle textStyle2, @NotNull TextStyle textStyle3, @NotNull TextStyle textStyle4, @NotNull TextStyle textStyle5, @NotNull TextStyle textStyle6, @NotNull TextStyle textStyle7, @NotNull TextStyle textStyle8, @NotNull TextStyle textStyle9, @NotNull TextStyle textStyle10, @NotNull TextStyle textStyle11, @NotNull TextStyle textStyle12, @NotNull TextStyle textStyle13) {
        this.h1 = textStyle;
        this.h2 = textStyle2;
        this.h3 = textStyle3;
        this.h4 = textStyle4;
        this.h5 = textStyle5;
        this.h6 = textStyle6;
        this.subtitle1 = textStyle7;
        this.subtitle2 = textStyle8;
        this.body1 = textStyle9;
        this.body2 = textStyle10;
        this.button = textStyle11;
        this.caption = textStyle12;
        this.overline = textStyle13;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final TextStyle getBody1() {
        return this.body1;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final TextStyle getBody2() {
        return this.body2;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final TextStyle getButton() {
        return this.button;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final TextStyle getCaption() {
        return this.caption;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final TextStyle getH3() {
        return this.h3;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Typography)) {
            return false;
        }
        Typography typography = (Typography) other;
        return Intrinsics.m123810e(this.h1, typography.h1) && Intrinsics.m123810e(this.h2, typography.h2) && Intrinsics.m123810e(this.h3, typography.h3) && Intrinsics.m123810e(this.h4, typography.h4) && Intrinsics.m123810e(this.h5, typography.h5) && Intrinsics.m123810e(this.h6, typography.h6) && Intrinsics.m123810e(this.subtitle1, typography.subtitle1) && Intrinsics.m123810e(this.subtitle2, typography.subtitle2) && Intrinsics.m123810e(this.body1, typography.body1) && Intrinsics.m123810e(this.body2, typography.body2) && Intrinsics.m123810e(this.button, typography.button) && Intrinsics.m123810e(this.caption, typography.caption) && Intrinsics.m123810e(this.overline, typography.overline);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final TextStyle getH4() {
        return this.h4;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final TextStyle getH5() {
        return this.h5;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final TextStyle getH6() {
        return this.h6;
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.h1.hashCode() * 31) + this.h2.hashCode()) * 31) + this.h3.hashCode()) * 31) + this.h4.hashCode()) * 31) + this.h5.hashCode()) * 31) + this.h6.hashCode()) * 31) + this.subtitle1.hashCode()) * 31) + this.subtitle2.hashCode()) * 31) + this.body1.hashCode()) * 31) + this.body2.hashCode()) * 31) + this.button.hashCode()) * 31) + this.caption.hashCode()) * 31) + this.overline.hashCode();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final TextStyle getSubtitle1() {
        return this.subtitle1;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final TextStyle getSubtitle2() {
        return this.subtitle2;
    }

    @NotNull
    public String toString() {
        return "Typography(h1=" + this.h1 + ", h2=" + this.h2 + ", h3=" + this.h3 + ", h4=" + this.h4 + ", h5=" + this.h5 + ", h6=" + this.h6 + ", subtitle1=" + this.subtitle1 + ", subtitle2=" + this.subtitle2 + ", body1=" + this.body1 + ", body2=" + this.body2 + ", button=" + this.button + ", caption=" + this.caption + ", overline=" + this.overline + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Typography(AbstractC7402n abstractC7402n, TextStyle textStyle, TextStyle textStyle2, TextStyle textStyle3, TextStyle textStyle4, TextStyle textStyle5, TextStyle textStyle6, TextStyle textStyle7, TextStyle textStyle8, TextStyle textStyle9, TextStyle textStyle10, TextStyle textStyle11, TextStyle textStyle12, TextStyle textStyle13, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        TextStyle textStyleM257796c;
        TextStyle textStyleM257796c2;
        TextStyle textStyleM257796c3;
        TextStyle textStyleM257796c4;
        TextStyle textStyleM257796c5;
        TextStyle textStyleM257796c6;
        TextStyle textStyleM257796c7;
        TextStyle textStyleM257796c8;
        TextStyle textStyleM257796c9;
        TextStyle textStyleM257796c10;
        TextStyle textStyleM257796c11;
        TextStyle textStyleM257796c12;
        TextStyle textStyleM257796c13;
        AbstractC7402n abstractC7402nM31124a = (i14 & 1) != 0 ? AbstractC7402n.INSTANCE.m31124a() : abstractC7402n;
        if ((i14 & 2) != 0) {
            textStyleM257796c = TextStyle.m257796c(C2729d4.m10760b(), 0L, C42774w.m134876f(96), FontWeight.INSTANCE.m31076b(), null, null, null, null, C42774w.m134874d(-1.5d), null, null, null, 0L, null, null, null, 0, 0, C42774w.m134876f(112), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleM257796c = textStyle;
        }
        if ((i14 & 4) != 0) {
            textStyleM257796c2 = TextStyle.m257796c(C2729d4.m10760b(), 0L, C42774w.m134876f(60), FontWeight.INSTANCE.m31076b(), null, null, null, null, C42774w.m134874d(-0.5d), null, null, null, 0L, null, null, null, 0, 0, C42774w.m134876f(72), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleM257796c2 = textStyle2;
        }
        if ((i14 & 8) != 0) {
            textStyleM257796c3 = TextStyle.m257796c(C2729d4.m10760b(), 0L, C42774w.m134876f(48), FontWeight.INSTANCE.m31078d(), null, null, null, null, C42774w.m134876f(0), null, null, null, 0L, null, null, null, 0, 0, C42774w.m134876f(56), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleM257796c3 = textStyle3;
        }
        if ((i14 & 16) != 0) {
            textStyleM257796c4 = TextStyle.m257796c(C2729d4.m10760b(), 0L, C42774w.m134876f(34), FontWeight.INSTANCE.m31078d(), null, null, null, null, C42774w.m134874d(0.25d), null, null, null, 0L, null, null, null, 0, 0, C42774w.m134876f(36), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleM257796c4 = textStyle4;
        }
        if ((i14 & 32) != 0) {
            textStyleM257796c5 = TextStyle.m257796c(C2729d4.m10760b(), 0L, C42774w.m134876f(24), FontWeight.INSTANCE.m31078d(), null, null, null, null, C42774w.m134876f(0), null, null, null, 0L, null, null, null, 0, 0, C42774w.m134876f(24), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleM257796c5 = textStyle5;
        }
        if ((i14 & 64) != 0) {
            textStyleM257796c6 = TextStyle.m257796c(C2729d4.m10760b(), 0L, C42774w.m134876f(20), FontWeight.INSTANCE.m31077c(), null, null, null, null, C42774w.m134874d(0.15d), null, null, null, 0L, null, null, null, 0, 0, C42774w.m134876f(24), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleM257796c6 = textStyle6;
        }
        if ((i14 & 128) != 0) {
            textStyleM257796c7 = TextStyle.m257796c(C2729d4.m10760b(), 0L, C42774w.m134876f(16), FontWeight.INSTANCE.m31078d(), null, null, null, null, C42774w.m134874d(0.15d), null, null, null, 0L, null, null, null, 0, 0, C42774w.m134876f(24), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleM257796c7 = textStyle7;
        }
        if ((i14 & 256) != 0) {
            textStyleM257796c8 = TextStyle.m257796c(C2729d4.m10760b(), 0L, C42774w.m134876f(14), FontWeight.INSTANCE.m31077c(), null, null, null, null, C42774w.m134874d(0.1d), null, null, null, 0L, null, null, null, 0, 0, C42774w.m134876f(24), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleM257796c8 = textStyle8;
        }
        if ((i14 & 512) != 0) {
            textStyleM257796c9 = TextStyle.m257796c(C2729d4.m10760b(), 0L, C42774w.m134876f(16), FontWeight.INSTANCE.m31078d(), null, null, null, null, C42774w.m134874d(0.5d), null, null, null, 0L, null, null, null, 0, 0, C42774w.m134876f(24), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleM257796c9 = textStyle9;
        }
        if ((i14 & 1024) != 0) {
            textStyleM257796c10 = TextStyle.m257796c(C2729d4.m10760b(), 0L, C42774w.m134876f(14), FontWeight.INSTANCE.m31078d(), null, null, null, null, C42774w.m134874d(0.25d), null, null, null, 0L, null, null, null, 0, 0, C42774w.m134876f(20), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleM257796c10 = textStyle10;
        }
        if ((i14 & 2048) != 0) {
            textStyleM257796c11 = TextStyle.m257796c(C2729d4.m10760b(), 0L, C42774w.m134876f(14), FontWeight.INSTANCE.m31077c(), null, null, null, null, C42774w.m134874d(1.25d), null, null, null, 0L, null, null, null, 0, 0, C42774w.m134876f(16), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleM257796c11 = textStyle11;
        }
        if ((i14 & 4096) != 0) {
            textStyleM257796c12 = TextStyle.m257796c(C2729d4.m10760b(), 0L, C42774w.m134876f(12), FontWeight.INSTANCE.m31078d(), null, null, null, null, C42774w.m134874d(0.4d), null, null, null, 0L, null, null, null, 0, 0, C42774w.m134876f(16), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleM257796c12 = textStyle12;
        }
        if ((i14 & Segment.SIZE) != 0) {
            textStyleM257796c13 = TextStyle.m257796c(C2729d4.m10760b(), 0L, C42774w.m134876f(10), FontWeight.INSTANCE.m31078d(), null, null, null, null, C42774w.m134874d(1.5d), null, null, null, 0L, null, null, null, 0, 0, C42774w.m134876f(16), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleM257796c13 = textStyle13;
        }
        this(abstractC7402nM31124a, textStyleM257796c, textStyleM257796c2, textStyleM257796c3, textStyleM257796c4, textStyleM257796c5, textStyleM257796c6, textStyleM257796c7, textStyleM257796c8, textStyleM257796c9, textStyleM257796c10, textStyleM257796c11, textStyleM257796c12, textStyleM257796c13);
    }

    public Typography(@NotNull AbstractC7402n abstractC7402n, @NotNull TextStyle textStyle, @NotNull TextStyle textStyle2, @NotNull TextStyle textStyle3, @NotNull TextStyle textStyle4, @NotNull TextStyle textStyle5, @NotNull TextStyle textStyle6, @NotNull TextStyle textStyle7, @NotNull TextStyle textStyle8, @NotNull TextStyle textStyle9, @NotNull TextStyle textStyle10, @NotNull TextStyle textStyle11, @NotNull TextStyle textStyle12, @NotNull TextStyle textStyle13) {
        this(C2729d4.m10762d(textStyle, abstractC7402n), C2729d4.m10762d(textStyle2, abstractC7402n), C2729d4.m10762d(textStyle3, abstractC7402n), C2729d4.m10762d(textStyle4, abstractC7402n), C2729d4.m10762d(textStyle5, abstractC7402n), C2729d4.m10762d(textStyle6, abstractC7402n), C2729d4.m10762d(textStyle7, abstractC7402n), C2729d4.m10762d(textStyle8, abstractC7402n), C2729d4.m10762d(textStyle9, abstractC7402n), C2729d4.m10762d(textStyle10, abstractC7402n), C2729d4.m10762d(textStyle11, abstractC7402n), C2729d4.m10762d(textStyle12, abstractC7402n), C2729d4.m10762d(textStyle13, abstractC7402n));
    }
}
