package vh3;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: ReshopSharedHeadsUpScreen.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vh3.a */
/* loaded from: classes7.dex */
public final class C77796a {

    /* renamed from: a */
    @NotNull
    public static final C77796a f318690a = new C77796a();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f318691b = C76975c.m241306c(138586841, false, a.f318693d);

    /* renamed from: c */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f318692c = C76975c.m241306c(-527634667, false, b.f318694d);

    /* compiled from: ReshopSharedHeadsUpScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vh3.a$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f318693d = new a();

        /* renamed from: a */
        public final void m244643a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(138586841, i14, -1, "com.experiences.sharedheadsup.presentation.ComposableSingletons$ReshopSharedHeadsUpScreenKt.lambda-1.<anonymous> (ReshopSharedHeadsUpScreen.kt:143)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m244643a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ReshopSharedHeadsUpScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vh3.a$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final b f318694d = new b();

        /* renamed from: a */
        public final void m244644a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-527634667, i14, -1, "com.experiences.sharedheadsup.presentation.ComposableSingletons$ReshopSharedHeadsUpScreenKt.lambda-2.<anonymous> (ReshopSharedHeadsUpScreen.kt:144)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m244644a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m244641a() {
        return f318691b;
    }

    @NotNull
    /* renamed from: b */
    public final Function2<InterfaceC3048a, Integer, Unit> m244642b() {
        return f318692c;
    }
}
