package x72;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: QueryComponents_InitialAuthScreen.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x72.c */
/* loaded from: classes19.dex */
public final class C81760c {

    /* renamed from: a */
    @NotNull
    public static final C81760c f338076a = new C81760c();

    /* renamed from: b */
    @NotNull
    public static Function3<Throwable, InterfaceC3048a, Integer, Unit> f338077b = C76975c.m241306c(-274932108, false, a.f338079d);

    /* renamed from: c */
    @NotNull
    public static Function3<Throwable, InterfaceC3048a, Integer, Unit> f338078c = C76975c.m241306c(90230863, false, b.f338080d);

    /* compiled from: QueryComponents_InitialAuthScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x72.c$a */
    public static final class a implements Function3<Throwable, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f338079d = new a();

        /* renamed from: a */
        public final void m258884a(Throwable it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-274932108, i14, -1, "com.eg.shareduicomponents.identity.initialauth.ComposableSingletons$QueryComponents_InitialAuthScreenKt.lambda-1.<anonymous> (QueryComponents_InitialAuthScreen.kt:47)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a, Integer num) {
            m258884a(th4, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_InitialAuthScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x72.c$b */
    public static final class b implements Function3<Throwable, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final b f338080d = new b();

        /* renamed from: a */
        public final void m258885a(Throwable it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(90230863, i14, -1, "com.eg.shareduicomponents.identity.initialauth.ComposableSingletons$QueryComponents_InitialAuthScreenKt.lambda-2.<anonymous> (QueryComponents_InitialAuthScreen.kt:136)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a, Integer num) {
            m258885a(th4, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<Throwable, InterfaceC3048a, Integer, Unit> m258883a() {
        return f338077b;
    }
}
