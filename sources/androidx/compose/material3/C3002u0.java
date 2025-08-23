package androidx.compose.material3;

import androidx.compose.animation.AbstractC1840u;
import androidx.compose.animation.AbstractC1844w;
import androidx.compose.animation.C1836s;
import androidx.compose.foundation.text.selection.SelectionColors;
import androidx.compose.p019ui.graphics.Color;
import androidx.view.C1502b;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ju3.C38171b;
import kotlin.C76914j;
import kotlin.C76969y1;
import kotlin.CubicBezierEasing;
import kotlin.InterfaceC76931n0;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p394l0.C42545f;
import p396l2.C42753b;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.EnumC42771t;
import p437n2.C53612b;

/* compiled from: SearchBar.android.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a)\u0010\u0005\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001aD\u0010\u000e\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002H\u0002ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001aN\u0010\u0013\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0002H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\"\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017\"\u001a\u0010\u001e\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u0012\u0004\b\u001c\u0010\u001d\"\u001a\u0010\"\u001a\u00020\u00198\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010!\"\u001a\u0010%\u001a\u00020\u00198\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010\u001b\u001a\u0004\b$\u0010!\"\u0014\u0010'\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\u001b\"\u001a\u0010)\u001a\u00020\u00198\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b(\u0010!\"\u0014\u0010*\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001b\"\u0014\u0010+\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001b\"\u0014\u0010,\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010\u001b\"\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/\"\u0014\u00102\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010/\"\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105\"\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00105\"\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00105\"\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020;038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u00105\"\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020;038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u00105\"\u0014\u0010C\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010B\"\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010F\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006K²\u0006\f\u0010I\u001a\u00020H8\nX\u008a\u0084\u0002²\u0006\f\u0010J\u001a\u00020H8\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/activity/b;", "currentBackEvent", "", "progress", "finalBackProgress", PhoneLaunchActivity.TAG, "(Landroidx/activity/b;FF)F", "Ll2/b;", "constraints", "", "minMargin", "Ll2/t;", "layoutDirection", "predictiveBackMultiplier", "g", "(JILandroidx/activity/b;Ll2/t;FF)I", "firstBackEvent", OTUXParamsKeys.OT_UX_HEIGHT, "maxOffsetY", "h", "(JILandroidx/activity/b;Landroidx/activity/b;IIF)I", "Landroidx/compose/material3/p1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/material3/p1;", "UnspecifiedTextFieldColors", "Ll2/h;", "b", "F", "getSearchBarCornerRadius$annotations", "()V", "SearchBarCornerRadius", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getDockedExpandedTableMinHeight", "()F", "DockedExpandedTableMinHeight", "d", "getSearchBarMinWidth", "SearchBarMinWidth", "e", "SearchBarMaxWidth", "i", "SearchBarVerticalPadding", "SearchBarIconOffsetX", "SearchBarPredictiveBackMinMargin", "SearchBarPredictiveBackMaxOffsetY", "Lv/x;", "j", "Lv/x;", "AnimationEnterEasing", "k", "AnimationExitEasing", "Lv/n0;", "l", "Lv/n0;", "AnimationEnterFloatSpec", "m", "AnimationExitFloatSpec", "n", "AnimationPredictiveBackExitFloatSpec", "Ll2/r;", "o", "AnimationEnterSizeSpec", "p", "AnimationExitSizeSpec", "Landroidx/compose/animation/u;", "q", "Landroidx/compose/animation/u;", "DockedEnterTransition", "Landroidx/compose/animation/w;", "r", "Landroidx/compose/animation/w;", "DockedExitTransition", "", "useFullScreenShape", "showContent", "material3_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material3.u0 */
/* loaded from: classes.dex */
public final class C3002u0 {

    /* renamed from: a */
    @NotNull
    public static final C2989p1 f17479a;

    /* renamed from: b */
    public static final float f17480b;

    /* renamed from: c */
    public static final float f17481c;

    /* renamed from: d */
    public static final float f17482d;

    /* renamed from: e */
    public static final float f17483e;

    /* renamed from: f */
    public static final float f17484f;

    /* renamed from: g */
    public static final float f17485g;

    /* renamed from: h */
    public static final float f17486h;

    /* renamed from: i */
    public static final float f17487i;

    /* renamed from: j */
    @NotNull
    public static final CubicBezierEasing f17488j;

    /* renamed from: k */
    @NotNull
    public static final CubicBezierEasing f17489k;

    /* renamed from: l */
    @NotNull
    public static final InterfaceC76931n0<Float> f17490l;

    /* renamed from: m */
    @NotNull
    public static final InterfaceC76931n0<Float> f17491m;

    /* renamed from: n */
    @NotNull
    public static final InterfaceC76931n0<Float> f17492n;

    /* renamed from: o */
    @NotNull
    public static final InterfaceC76931n0<C42769r> f17493o;

    /* renamed from: p */
    @NotNull
    public static final InterfaceC76931n0<C42769r> f17494p;

    /* renamed from: q */
    @NotNull
    public static final AbstractC1840u f17495q;

    /* renamed from: r */
    @NotNull
    public static final AbstractC1844w f17496r;

    static {
        Color.Companion companion = Color.INSTANCE;
        f17479a = new C2989p1(companion.m13138h(), companion.m13138h(), companion.m13138h(), companion.m13138h(), companion.m13138h(), companion.m13138h(), companion.m13138h(), companion.m13138h(), companion.m13138h(), companion.m13138h(), new SelectionColors(companion.m13138h(), companion.m13138h(), null), companion.m13138h(), companion.m13138h(), companion.m13138h(), companion.m13138h(), companion.m13138h(), companion.m13138h(), companion.m13138h(), companion.m13138h(), companion.m13138h(), companion.m13138h(), companion.m13138h(), companion.m13138h(), companion.m13138h(), companion.m13138h(), companion.m13138h(), companion.m13138h(), companion.m13138h(), companion.m13138h(), companion.m13138h(), companion.m13138h(), companion.m13138h(), companion.m13138h(), companion.m13138h(), companion.m13138h(), companion.m13138h(), companion.m13138h(), companion.m13138h(), companion.m13138h(), companion.m13138h(), companion.m13138h(), companion.m13138h(), companion.m13138h(), null);
        f17480b = C42759h.m134762p(C2999t0.f17454a.m12050a() / 2);
        f17481c = C42759h.m134762p(240);
        f17482d = C42759h.m134762p(360);
        f17483e = C42759h.m134762p(720);
        float f14 = 8;
        f17484f = C42759h.m134762p(f14);
        f17485g = C42759h.m134762p(4);
        f17486h = C42759h.m134762p(f14);
        f17487i = C42759h.m134762p(24);
        CubicBezierEasing cubicBezierEasingM133956a = C42545f.f169142a.m133956a();
        f17488j = cubicBezierEasingM133956a;
        CubicBezierEasing cubicBezierEasing = new CubicBezierEasing(0.0f, 1.0f, 0.0f, 1.0f);
        f17489k = cubicBezierEasing;
        C76969y1 c76969y1M240973m = C76914j.m240973m(600, 100, cubicBezierEasingM133956a);
        f17490l = c76969y1M240973m;
        C76969y1 c76969y1M240973m2 = C76914j.m240973m(350, 100, cubicBezierEasing);
        f17491m = c76969y1M240973m2;
        f17492n = C76914j.m240974n(350, 0, cubicBezierEasing, 2, null);
        C76969y1 c76969y1M240973m3 = C76914j.m240973m(600, 100, cubicBezierEasingM133956a);
        f17493o = c76969y1M240973m3;
        C76969y1 c76969y1M240973m4 = C76914j.m240973m(350, 100, cubicBezierEasing);
        f17494p = c76969y1M240973m4;
        f17495q = C1836s.m6522o(c76969y1M240973m, 0.0f, 2, null).m6605c(C1836s.m6520m(c76969y1M240973m3, null, false, null, 14, null));
        f17496r = C1836s.m6524q(c76969y1M240973m2, 0.0f, 2, null).m6615c(C1836s.m6487A(c76969y1M240973m4, null, false, null, 14, null));
    }

    /* renamed from: f */
    public static final float m12065f(C1502b c1502b, float f14, float f15) {
        if (c1502b == null) {
            return 0.0f;
        }
        if (Float.isNaN(f15)) {
            return 1.0f;
        }
        if (f15 <= 0.0f) {
            return 0.0f;
        }
        return f14 / f15;
    }

    /* renamed from: g */
    public static final int m12066g(long j14, int i14, C1502b c1502b, EnumC42771t enumC42771t, float f14, float f15) {
        if (c1502b == null || f15 == 0.0f) {
            return 0;
        }
        return C38171b.m114355d(((C42753b.m134727l(j14) * 0.05f) - i14) * (1 - f14) * f15 * (c1502b.getSwipeEdge() == 0 ? 1 : -1) * (enumC42771t == EnumC42771t.Ltr ? 1 : -1));
    }

    /* renamed from: h */
    public static final int m12067h(long j14, int i14, C1502b c1502b, C1502b c1502b2, int i15, int i16, float f14) {
        if (c1502b2 == null || c1502b == null || f14 == 0.0f) {
            return 0;
        }
        int iMin = Math.min(Math.max(0, ((C42753b.m134726k(j14) - i15) / 2) - i14), i16);
        float touchY = c1502b.getTouchY() - c1502b2.getTouchY();
        float fAbs = Math.abs(touchY) / C42753b.m134726k(j14);
        return C38171b.m114355d(C53612b.m168074c(0, iMin, fAbs) * f14 * Math.signum(touchY));
    }

    /* renamed from: i */
    public static final float m12068i() {
        return f17484f;
    }
}
