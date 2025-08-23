package y13;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.compose.foundation.shape.C2327c;
import androidx.compose.material.C2835x1;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21067m;
import p396l2.EnumC42771t;
import p423m3.C46079q1;

/* compiled from: DeviceConfigHelper.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0003\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\u0006\u001a#\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\bH\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u000f\u0010\u000e\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u000e\u0010\u0002¨\u0006\u000f"}, m122960d2 = {"", "d", "(Landroidx/compose/runtime/a;I)Z", PhoneLaunchActivity.TAG, "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/runtime/a;I)V", "b", "", "clipWidthScale", "clipHeightScale", "Landroidx/compose/foundation/shape/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FFLandroidx/compose/runtime/a;II)Landroidx/compose/foundation/shape/c;", "e", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y13.c */
/* loaded from: classes3.dex */
public final class C84664c {

    /* compiled from: DeviceConfigHelper.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Landroidx/compose/ui/graphics/l1;", "Ld1/m;", "size", "Ll2/t;", "path", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/graphics/l1;JLl2/t;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: y13.c$a */
    public static final class a extends Lambda implements Function3<InterfaceC3195l1, C21067m, EnumC42771t, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f348626d;

        /* renamed from: e */
        public final /* synthetic */ float f348627e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f14, float f15) {
            super(3);
            this.f348626d = f14;
            this.f348627e = f15;
        }

        /* renamed from: a */
        public final void m266453a(@NotNull InterfaceC3195l1 $receiver, long j14, @NotNull EnumC42771t path) {
            Intrinsics.checkNotNullParameter($receiver, "$this$$receiver");
            Intrinsics.checkNotNullParameter(path, "path");
            float fM61966g = C21067m.m61966g(j14) * this.f348626d;
            float fM61968i = C21067m.m61968i(j14) * this.f348627e;
            $receiver.mo13464a(0.0f, 0.0f);
            $receiver.mo13465b(fM61968i, 0.0f);
            $receiver.mo13465b(fM61968i, fM61966g);
            $receiver.mo13465b(0.0f, fM61966g);
            $receiver.close();
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3195l1 interfaceC3195l1, C21067m c21067m, EnumC42771t enumC42771t) {
            m266453a(interfaceC3195l1, c21067m.getPackedValue(), enumC42771t);
            return Unit.f159932a;
        }
    }

    /* compiled from: DeviceConfigHelper.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: y13.c$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f348628d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i14) {
            super(2);
            this.f348628d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C84664c.m266448b(interfaceC3048a, C53512x1.m167679a(this.f348628d | 1));
        }
    }

    /* compiled from: DeviceConfigHelper.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: y13.c$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f348629d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i14) {
            super(2);
            this.f348629d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C84664c.m266449c(interfaceC3048a, C53512x1.m167679a(this.f348629d | 1));
        }
    }

    @NotNull
    /* renamed from: a */
    public static final C2327c m266447a(float f14, float f15, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12197N(2127437636);
        if ((i15 & 1) != 0) {
            f14 = 1.0f;
        }
        if ((i15 & 2) != 0) {
            f15 = 1.0f;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(2127437636, i14, -1, "com.eg.universal_login.ui.helper.clipShapeBy (DeviceConfigHelper.kt:80)");
        }
        interfaceC3048a.mo12197N(2092000779);
        boolean z14 = ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12277w(f15)) || (i14 & 48) == 32) | ((((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12277w(f14)) || (i14 & 6) == 4);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new a(f15, f14);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12221Z();
        C2327c c2327c = new C2327c((Function3) objMo12199O);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return c2327c;
    }

    /* renamed from: b */
    public static final void m266448b(InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(564858857);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(564858857, i14, -1, "com.eg.universal_login.ui.helper.disableFullScreen (DeviceConfigHelper.kt:63)");
            }
            View view = (View) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
            if (!view.isInEditMode()) {
                Context context = view.getContext();
                Activity activity = context instanceof Activity ? (Activity) context : null;
                Window window = activity != null ? activity.getWindow() : null;
                if (window != null) {
                    C46079q1.m145380b(window, true);
                    window.setStatusBarColor(ColorKt.m279789toArgb8_81llA(C2835x1.f15803a.m11305a(interfaceC3048aMo12172C, C2835x1.f15804b).m11277c()));
                    if (Build.VERSION.SDK_INT >= 30) {
                        window.setDecorFitsSystemWindows(true);
                    } else {
                        window.getDecorView().setSystemUiVisibility(0);
                    }
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(i14));
        }
    }

    /* renamed from: c */
    public static final void m266449c(InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-791999776);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-791999776, i14, -1, "com.eg.universal_login.ui.helper.enableFullScreen (DeviceConfigHelper.kt:41)");
            }
            View view = (View) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
            if (!view.isInEditMode()) {
                Context context = view.getContext();
                Activity activity = context instanceof Activity ? (Activity) context : null;
                Window window = activity != null ? activity.getWindow() : null;
                if (window != null) {
                    C46079q1.m145380b(window, false);
                    window.setStatusBarColor(ColorKt.m279789toArgb8_81llA(Color.INSTANCE.m13137g()));
                    if (Build.VERSION.SDK_INT >= 30) {
                        window.setDecorFitsSystemWindows(false);
                    } else {
                        window.getDecorView().setSystemUiVisibility(1792);
                    }
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new c(i14));
        }
    }

    /* renamed from: d */
    public static final boolean m266450d(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-2123372717);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2123372717, i14, -1, "com.eg.universal_login.ui.helper.isLandscape (DeviceConfigHelper.kt:26)");
        }
        boolean z14 = ((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getConfiguration().orientation == 2;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return z14;
    }

    /* renamed from: e */
    public static final boolean m266451e(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-1736765765);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1736765765, i14, -1, "com.eg.universal_login.ui.helper.isSmallScreen (DeviceConfigHelper.kt:96)");
        }
        boolean z14 = ((Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenHeightDp < 600;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return z14;
    }

    /* renamed from: f */
    public static final boolean m266452f(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-1743913384);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1743913384, i14, -1, "com.eg.universal_login.ui.helper.isTablet (DeviceConfigHelper.kt:33)");
        }
        boolean z14 = (((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getConfiguration().screenLayout & 15) >= 3;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return z14;
    }
}
