package com.p063eg.shareduicomponents.common.composable;

import android.view.View;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.AbstractC3050c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.p063eg.shareduicomponents.common.composable.C9068b;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: FullscreenOverlay.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001aA\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n²\u0006\u0012\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\nX\u008a\u0084\u0002"}, m122960d2 = {"", "extendOverStatusBar", "extendOverNavigationBar", "Lkotlin/Function0;", "", "onBackPressed", "content", "d", "(ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "currentContent", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.eg.shareduicomponents.common.composable.b */
/* loaded from: classes18.dex */
public final class C9068b {

    /* compiled from: FullscreenOverlay.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.common.composable.b$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<Function2<InterfaceC3048a, Integer, Unit>> f44718d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC53426d3<? extends Function2<? super InterfaceC3048a, ? super Integer, Unit>> interfaceC53426d3) {
            this.f44718d = interfaceC53426d3;
        }

        /* renamed from: a */
        public final void m35804a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1581712943, i14, -1, "com.eg.shareduicomponents.common.composable.FullScreenOverlay.<anonymous>.<anonymous>.<anonymous> (FullscreenOverlay.kt:77)");
            }
            C9068b.m35800f(this.f44718d).invoke(interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m35804a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"com/eg/shareduicomponents/common/composable/b$b", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.eg.shareduicomponents.common.composable.b$b */
    public static final class b implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ FullScreenLayout f44719a;

        public b(FullScreenLayout fullScreenLayout) {
            this.f44719a = fullScreenLayout;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            this.f44719a.m35792f();
        }
    }

    /* renamed from: d */
    public static final void m35798d(boolean z14, boolean z15, Function0<Unit> function0, @NotNull final Function2<? super InterfaceC3048a, ? super Integer, Unit> content, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(992984899);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i18 = i15 & 2;
        if (i18 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z15) ? 32 : 16;
        }
        int i19 = i15 & 4;
        if (i19 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(content) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                z14 = false;
            }
            if (i18 != 0) {
                z15 = false;
            }
            if (i19 != 0) {
                interfaceC3048aMo12172C.mo12271u(944250905);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: cq1.g0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C9068b.m35799e();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function0 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(992984899, i16, -1, "com.eg.shareduicomponents.common.composable.FullScreenOverlay (FullscreenOverlay.kt:64)");
            }
            View view = (View) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
            AbstractC3050c abstractC3050cM167448d = C53447i.m167448d(interfaceC3048aMo12172C, 0);
            InterfaceC53426d3 interfaceC53426d3M167631r = C53493s2.m167631r(content, interfaceC3048aMo12172C, (i16 >> 9) & 14);
            interfaceC3048aMo12172C.mo12271u(944258154);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            Object obj = objMo12199O2;
            if (objMo12199O2 == companion.m12453a()) {
                FullScreenLayout fullScreenLayout = new FullScreenLayout(view, z14, z15, function0);
                fullScreenLayout.m35793h(abstractC3050cM167448d, C76975c.m241306c(-1581712943, true, new a(interfaceC53426d3M167631r)));
                interfaceC3048aMo12172C.mo12187I(fullScreenLayout);
                obj = fullScreenLayout;
            }
            final FullScreenLayout fullScreenLayout2 = (FullScreenLayout) obj;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(944268079);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(fullScreenLayout2);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: com.eg.shareduicomponents.common.composable.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C9068b.m35801g(fullScreenLayout2, (C53423d0) obj2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167423c(fullScreenLayout2, (Function1) objMo12199O3, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final boolean z16 = z14;
        final boolean z17 = z15;
        final Function0<Unit> function02 = function0;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cq1.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C9068b.m35802h(z16, z17, function02, content, i14, i15, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m35799e() {
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Function2<InterfaceC3048a, Integer, Unit> m35800f(InterfaceC53426d3<? extends Function2<? super InterfaceC3048a, ? super Integer, Unit>> interfaceC53426d3) {
        return (Function2) interfaceC53426d3.getValue();
    }

    /* renamed from: g */
    public static final InterfaceC53418c0 m35801g(FullScreenLayout fullScreenLayout, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        fullScreenLayout.m35794i();
        return new b(fullScreenLayout);
    }

    /* renamed from: h */
    public static final Unit m35802h(boolean z14, boolean z15, Function0 function0, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m35798d(z14, z15, function0, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
