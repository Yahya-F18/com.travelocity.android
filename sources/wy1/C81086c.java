package wy1;

import androidx.compose.material.InterfaceC2728d3;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18467w0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import sb3.EnumC68193r;
import wy1.C81086c;

/* compiled from: TripViewDataToast.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wy1.c */
/* loaded from: classes18.dex */
public final class C81086c {

    /* renamed from: a */
    @NotNull
    public static final C81086c f334909a = new C81086c();

    /* renamed from: b */
    @NotNull
    public static Function3<InterfaceC2728d3, InterfaceC3048a, Integer, Unit> f334910b = C76975c.m241306c(-209461486, false, a.f334912d);

    /* renamed from: c */
    @NotNull
    public static Function3<InterfaceC2728d3, InterfaceC3048a, Integer, Unit> f334911c = C76975c.m241306c(1428431443, false, b.f334913d);

    /* compiled from: TripViewDataToast.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: wy1.c$a */
    public static final class a implements Function3<InterfaceC2728d3, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f334912d = new a();

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m256425h(InterfaceC2728d3 interfaceC2728d3) {
            interfaceC2728d3.performAction();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m256426g(final InterfaceC2728d3 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-209461486, i14, -1, "com.eg.shareduicomponents.destination.propertyrecs.ComposableSingletons$TripViewDataToastKt.lambda-1.<anonymous> (TripViewDataToast.kt:25)");
            }
            EnumC68193r enumC68193r = EnumC68193r.f272843e;
            float fM134762p = C42759h.m134762p(0);
            interfaceC3048a.mo12271u(511812159);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(it);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: wy1.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C81086c.a.m256425h(it);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18467w0.m46479a(it, enumC68193r, fM134762p, (Function0) objMo12199O, interfaceC3048a, (i14 & 14) | 432);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2728d3 interfaceC2728d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m256426g(interfaceC2728d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripViewDataToast.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: wy1.c$b */
    public static final class b implements Function3<InterfaceC2728d3, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final b f334913d = new b();

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m256428h() {
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m256429g(InterfaceC2728d3 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1428431443, i14, -1, "com.eg.shareduicomponents.destination.propertyrecs.ComposableSingletons$TripViewDataToastKt.lambda-2.<anonymous> (TripViewDataToast.kt:39)");
            }
            EnumC68193r enumC68193r = EnumC68193r.f272842d;
            float fM134762p = C42759h.m134762p(0);
            interfaceC3048a.mo12271u(2019376760);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: wy1.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C81086c.b.m256428h();
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18467w0.m46479a(it, enumC68193r, fM134762p, (Function0) objMo12199O, interfaceC3048a, (i14 & 14) | 3504);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2728d3 interfaceC2728d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m256429g(interfaceC2728d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<InterfaceC2728d3, InterfaceC3048a, Integer, Unit> m256422a() {
        return f334910b;
    }

    @NotNull
    /* renamed from: b */
    public final Function3<InterfaceC2728d3, InterfaceC3048a, Integer, Unit> m256423b() {
        return f334911c;
    }
}
