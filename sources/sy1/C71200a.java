package sy1;

import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: ReadMoreLessComponent.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy1.a */
/* loaded from: classes18.dex */
public final class C71200a {

    /* renamed from: a */
    @NotNull
    public static final C71200a f285311a = new C71200a();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f285312b = C76975c.m241306c(1158937404, false, a.f285314d);

    /* renamed from: c */
    @NotNull
    public static Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f285313c = C76975c.m241306c(-84162526, false, b.f285315d);

    /* compiled from: ReadMoreLessComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy1.a$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f285314d = new a();

        /* renamed from: a */
        public final void m222778a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1158937404, i14, -1, "com.eg.shareduicomponents.destination.heading.subcomponent.readmore.ComposableSingletons$ReadMoreLessComponentKt.lambda-1.<anonymous> (ReadMoreLessComponent.kt:199)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m222778a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ReadMoreLessComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy1.a$b */
    public static final class b implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final b f285315d = new b();

        /* renamed from: a */
        public final void m222779a(InterfaceC2035o1 Button, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(Button, "$this$Button");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-84162526, i14, -1, "com.eg.shareduicomponents.destination.heading.subcomponent.readmore.ComposableSingletons$ReadMoreLessComponentKt.lambda-2.<anonymous> (ReadMoreLessComponent.kt:218)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) {
            m222779a(interfaceC2035o1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m222776a() {
        return f285312b;
    }

    @NotNull
    /* renamed from: b */
    public final Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> m222777b() {
        return f285313c;
    }
}
