package com.p063eg.securePaymentFields.components.util;

import android.view.View;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.AbstractC3050c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: FullScreenOverlay.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001aA\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n²\u0006\u0012\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\nX\u008a\u0084\u0002"}, m122960d2 = {"", "extendOverStatusBar", "extendOverNavigationBar", "Lkotlin/Function0;", "", "onBackPressed", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "currentContent", "secure-payment-fields_productionRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.eg.securePaymentFields.components.util.a */
/* loaded from: classes17.dex */
public final class C9023a {

    /* compiled from: FullScreenOverlay.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.eg.securePaymentFields.components.util.a$a */
    public static final class a extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final a f44601d = new a();

        public a() {
            super(0);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }
    }

    /* compiled from: FullScreenOverlay.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ln0/d0;", "Ln0/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.eg.securePaymentFields.components.util.a$b */
    public static final class b extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

        /* renamed from: d */
        public final /* synthetic */ FullScreenLayout f44602d;

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"com/eg/securePaymentFields/components/util/a$b$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: com.eg.securePaymentFields.components.util.a$b$a */
        public static final class a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ FullScreenLayout f44603a;

            public a(FullScreenLayout fullScreenLayout) {
                this.f44603a = fullScreenLayout;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                this.f44603a.m35696f();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(FullScreenLayout fullScreenLayout) {
            super(1);
            this.f44602d = fullScreenLayout;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53418c0 invoke(@NotNull C53423d0 DisposableEffect) {
            Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
            this.f44602d.m35699i();
            return new a(this.f44602d);
        }
    }

    /* compiled from: FullScreenOverlay.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.eg.securePaymentFields.components.util.a$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f44604d;

        /* renamed from: e */
        public final /* synthetic */ boolean f44605e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f44606f;

        /* renamed from: g */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f44607g;

        /* renamed from: h */
        public final /* synthetic */ int f44608h;

        /* renamed from: i */
        public final /* synthetic */ int f44609i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(boolean z14, boolean z15, Function0<Unit> function0, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15) {
            super(2);
            this.f44604d = z14;
            this.f44605e = z15;
            this.f44606f = function0;
            this.f44607g = function2;
            this.f44608h = i14;
            this.f44609i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C9023a.m35700a(this.f44604d, this.f44605e, this.f44606f, this.f44607g, interfaceC3048a, C53512x1.m167679a(this.f44608h | 1), this.f44609i);
        }
    }

    /* compiled from: FullScreenOverlay.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.eg.securePaymentFields.components.util.a$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<Function2<InterfaceC3048a, Integer, Unit>> f44610d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(InterfaceC53426d3<? extends Function2<? super InterfaceC3048a, ? super Integer, Unit>> interfaceC53426d3) {
            super(2);
            this.f44610d = interfaceC53426d3;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(655574985, i14, -1, "com.eg.securePaymentFields.components.util.FullScreenOverlay.<anonymous>.<anonymous>.<anonymous> (FullScreenOverlay.kt:77)");
            }
            C9023a.m35701b(this.f44610d).invoke(interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* renamed from: a */
    public static final void m35700a(boolean z14, boolean z15, Function0<Unit> function0, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> content, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1948158569);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i18 = i15 & 2;
        if (i18 != 0) {
            i16 |= 48;
        } else if ((i14 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z15) ? 32 : 16;
        }
        int i19 = i15 & 4;
        if (i19 != 0) {
            i16 |= 384;
        } else if ((i14 & 896) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 7168) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(content) ? 2048 : 1024;
        }
        if ((i16 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                z14 = false;
            }
            if (i18 != 0) {
                z15 = false;
            }
            if (i19 != 0) {
                function0 = a.f44601d;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1948158569, i16, -1, "com.eg.securePaymentFields.components.util.FullScreenOverlay (FullScreenOverlay.kt:64)");
            }
            View view = (View) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
            AbstractC3050c abstractC3050cM167448d = C53447i.m167448d(interfaceC3048aMo12172C, 0);
            InterfaceC53426d3 interfaceC53426d3M167631r = C53493s2.m167631r(content, interfaceC3048aMo12172C, (i16 >> 9) & 14);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            Object obj = objMo12199O;
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                FullScreenLayout fullScreenLayout = new FullScreenLayout(view, z14, z15, function0);
                fullScreenLayout.m35698h(abstractC3050cM167448d, C76975c.m241306c(655574985, true, new d(interfaceC53426d3M167631r)));
                interfaceC3048aMo12172C.mo12187I(fullScreenLayout);
                obj = fullScreenLayout;
            }
            FullScreenLayout fullScreenLayout2 = (FullScreenLayout) obj;
            C90423g0.m167423c(fullScreenLayout2, new b(fullScreenLayout2), interfaceC3048aMo12172C, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        boolean z16 = z14;
        boolean z17 = z15;
        Function0<Unit> function02 = function0;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new c(z16, z17, function02, content, i14, i15));
    }

    /* renamed from: b */
    public static final Function2<InterfaceC3048a, Integer, Unit> m35701b(InterfaceC53426d3<? extends Function2<? super InterfaceC3048a, ? super Integer, Unit>> interfaceC53426d3) {
        return (Function2) interfaceC53426d3.getValue();
    }
}
