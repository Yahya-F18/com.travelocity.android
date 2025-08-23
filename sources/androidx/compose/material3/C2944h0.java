package androidx.compose.material3;

import androidx.compose.p019ui.graphics.C3180h2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C76936o1;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import org.jetbrains.annotations.NotNull;
import p165d1.C21062h;
import p165d1.C21067m;
import p165d1.C21068n;
import p226f1.InterfaceC26244f;
import p394l0.C42550k;

/* compiled from: ProgressIndicator.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eR\u001d\u0010\u0013\u001a\u00020\u00068\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0018\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u001a\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u001d\u0010\u001d\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001c\u0010\u0017R&\u0010 \u001a\u00020\u00068GX\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u001e\u0010\u0010\u0012\u0004\b\u001f\u0010\u0003\u001a\u0004\b\u001e\u0010\u0012R&\u0010#\u001a\u00020\u00068GX\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b!\u0010\u0010\u0012\u0004\b\"\u0010\u0003\u001a\u0004\b\u0014\u0010\u0012R&\u0010'\u001a\u00020\u00068GX\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b$\u0010\u0010\u0012\u0004\b&\u0010\u0003\u001a\u0004\b%\u0010\u0012R\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020)0(8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u00100\u001a\u00020\b8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u000f\u0010/R\u0017\u00101\u001a\u00020\b8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u001b\u0010/\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00062"}, m122960d2 = {"Landroidx/compose/material3/h0;", "", "<init>", "()V", "Lf1/f;", "drawScope", "Ll2/h;", "stopSize", "Landroidx/compose/ui/graphics/Color;", "color", "Landroidx/compose/ui/graphics/h2;", "strokeCap", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lf1/f;FJI)V", "b", "F", "getCircularStrokeWidth-D9Ej5fM", "()F", "CircularStrokeWidth", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "d", "()I", "LinearStrokeCap", "getCircularDeterminateStrokeCap-KaPHkGw", "CircularDeterminateStrokeCap", "e", "getCircularIndeterminateStrokeCap-KaPHkGw", "CircularIndeterminateStrokeCap", PhoneLaunchActivity.TAG, "getLinearTrackStopIndicatorSize-D9Ej5fM$annotations", "LinearTrackStopIndicatorSize", "g", "getLinearIndicatorTrackGapSize-D9Ej5fM$annotations", "LinearIndicatorTrackGapSize", "h", "getCircularIndicatorTrackGapSize-D9Ej5fM", "getCircularIndicatorTrackGapSize-D9Ej5fM$annotations", "CircularIndicatorTrackGapSize", "Lv/o1;", "", "i", "Lv/o1;", "getProgressAnimationSpec", "()Lv/o1;", "ProgressAnimationSpec", "(Landroidx/compose/runtime/a;I)J", "linearColor", "linearTrackColor", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.material3.h0 */
/* loaded from: classes.dex */
public final class C2944h0 {

    /* renamed from: a */
    @NotNull
    public static final C2944h0 f16887a = new C2944h0();

    /* renamed from: b, reason: from kotlin metadata */
    public static final float CircularStrokeWidth;

    /* renamed from: c, reason: from kotlin metadata */
    public static final int LinearStrokeCap;

    /* renamed from: d, reason: from kotlin metadata */
    public static final int CircularDeterminateStrokeCap;

    /* renamed from: e, reason: from kotlin metadata */
    public static final int CircularIndeterminateStrokeCap;

    /* renamed from: f, reason: from kotlin metadata */
    public static final float LinearTrackStopIndicatorSize;

    /* renamed from: g, reason: from kotlin metadata */
    public static final float LinearIndicatorTrackGapSize;

    /* renamed from: h, reason: from kotlin metadata */
    public static final float CircularIndicatorTrackGapSize;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final C76936o1<Float> ProgressAnimationSpec;

    static {
        C42550k c42550k = C42550k.f169334a;
        CircularStrokeWidth = c42550k.m134014f();
        C3180h2.Companion companion = C3180h2.INSTANCE;
        LinearStrokeCap = companion.m13360b();
        CircularDeterminateStrokeCap = companion.m13360b();
        CircularIndeterminateStrokeCap = companion.m13360b();
        LinearTrackStopIndicatorSize = c42550k.m134012d();
        LinearIndicatorTrackGapSize = c42550k.m134010b();
        CircularIndicatorTrackGapSize = c42550k.m134010b();
        ProgressAnimationSpec = new C76936o1<>(1.0f, 50.0f, Float.valueOf(0.001f));
    }

    /* renamed from: a */
    public final void m11771a(@NotNull InterfaceC26244f drawScope, float stopSize, long color, int strokeCap) {
        float fMin = Math.min(drawScope.mo6765w1(stopSize), C21067m.m61966g(drawScope.mo77893d()));
        float fM61966g = (C21067m.m61966g(drawScope.mo77893d()) - fMin) / 2;
        if (!C3180h2.m13356e(strokeCap, C3180h2.INSTANCE.m13360b())) {
            InterfaceC26244f.m77888i1(drawScope, color, C21062h.m61909a((C21067m.m61968i(drawScope.mo77893d()) - fMin) - fM61966g, (C21067m.m61966g(drawScope.mo77893d()) - fMin) / 2.0f), C21068n.m61976a(fMin, fMin), 0.0f, null, null, 0, Constants.SWIPE_MIN_DISTANCE, null);
        } else {
            float f14 = fMin / 2.0f;
            InterfaceC26244f.m77887a1(drawScope, color, f14, C21062h.m61909a((C21067m.m61968i(drawScope.mo77893d()) - f14) - fM61966g, C21067m.m61966g(drawScope.mo77893d()) / 2.0f), 0.0f, null, null, 0, Constants.SWIPE_MIN_DISTANCE, null);
        }
    }

    @JvmName
    /* renamed from: b */
    public final long m11772b(InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-914312983, i14, -1, "androidx.compose.material3.ProgressIndicatorDefaults.<get-linearColor> (ProgressIndicator.kt:843)");
        }
        long jM11708f = C2937f.m11708f(C42550k.f169334a.m134009a(), interfaceC3048a, 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return jM11708f;
    }

    /* renamed from: c */
    public final float m11773c() {
        return LinearIndicatorTrackGapSize;
    }

    /* renamed from: d */
    public final int m11774d() {
        return LinearStrokeCap;
    }

    @JvmName
    /* renamed from: e */
    public final long m11775e(InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(1677541593, i14, -1, "androidx.compose.material3.ProgressIndicatorDefaults.<get-linearTrackColor> (ProgressIndicator.kt:851)");
        }
        long jM11708f = C2937f.m11708f(C42550k.f169334a.m134013e(), interfaceC3048a, 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return jM11708f;
    }

    /* renamed from: f */
    public final float m11776f() {
        return LinearTrackStopIndicatorSize;
    }
}
