package nn2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: ProductTravelerSelector.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nn2.a */
/* loaded from: classes2.dex */
public final class C55635a {

    /* renamed from: a */
    @NotNull
    public static final C55635a f220485a = new C55635a();

    /* renamed from: b */
    @NotNull
    public static Function3<Throwable, InterfaceC3048a, Integer, Unit> f220486b = C76975c.m241306c(1152259216, false, a.f220489d);

    /* renamed from: c */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f220487c = C76975c.m241306c(-203205635, false, b.f220490d);

    /* renamed from: d */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f220488d = C76975c.m241306c(-1822134514, false, c.f220491d);

    /* compiled from: ProductTravelerSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nn2.a$a */
    public static final class a implements Function3<Throwable, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f220489d = new a();

        /* renamed from: a */
        public final void m173536a(Throwable it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1152259216, i14, -1, "com.eg.shareduicomponents.product.selector.ui.ComposableSingletons$ProductTravelerSelectorKt.lambda-1.<anonymous> (ProductTravelerSelector.kt:83)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a, Integer num) {
            m173536a(th4, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductTravelerSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nn2.a$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final b f220490d = new b();

        /* renamed from: a */
        public final void m173537a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-203205635, i14, -1, "com.eg.shareduicomponents.product.selector.ui.ComposableSingletons$ProductTravelerSelectorKt.lambda-2.<anonymous> (ProductTravelerSelector.kt:84)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m173537a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductTravelerSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nn2.a$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final c f220491d = new c();

        /* renamed from: a */
        public final void m173538a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1822134514, i14, -1, "com.eg.shareduicomponents.product.selector.ui.ComposableSingletons$ProductTravelerSelectorKt.lambda-3.<anonymous> (ProductTravelerSelector.kt:177)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m173538a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<Throwable, InterfaceC3048a, Integer, Unit> m173533a() {
        return f220486b;
    }

    @NotNull
    /* renamed from: b */
    public final Function2<InterfaceC3048a, Integer, Unit> m173534b() {
        return f220487c;
    }

    @NotNull
    /* renamed from: c */
    public final Function2<InterfaceC3048a, Integer, Unit> m173535c() {
        return f220488d;
    }
}
