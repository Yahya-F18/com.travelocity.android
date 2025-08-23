package kotlin;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: QueryComponents_TypeaheadComponentBlock.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: iz1.b */
/* loaded from: classes18.dex */
public final class C35807b {

    /* renamed from: a */
    @NotNull
    public static final C35807b f137006a = new C35807b();

    /* renamed from: b */
    @NotNull
    public static Function3<Throwable, InterfaceC3048a, Integer, Unit> f137007b = C76975c.m241306c(571611379, false, a.f137009d);

    /* renamed from: c */
    @NotNull
    public static Function3<Throwable, InterfaceC3048a, Integer, Unit> f137008c = C76975c.m241306c(-893601928, false, b.f137010d);

    /* compiled from: QueryComponents_TypeaheadComponentBlock.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iz1.b$a */
    public static final class a implements Function3<Throwable, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f137009d = new a();

        /* renamed from: a */
        public final void m107063a(Throwable it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(571611379, i14, -1, "com.eg.shareduicomponents.destination.wishlist.wizard.ComposableSingletons$QueryComponents_TypeaheadComponentBlockKt.lambda-1.<anonymous> (QueryComponents_TypeaheadComponentBlock.kt:43)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a, Integer num) {
            m107063a(th4, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_TypeaheadComponentBlock.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iz1.b$b */
    public static final class b implements Function3<Throwable, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final b f137010d = new b();

        /* renamed from: a */
        public final void m107064a(Throwable it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-893601928, i14, -1, "com.eg.shareduicomponents.destination.wishlist.wizard.ComposableSingletons$QueryComponents_TypeaheadComponentBlockKt.lambda-2.<anonymous> (QueryComponents_TypeaheadComponentBlock.kt:117)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a, Integer num) {
            m107064a(th4, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<Throwable, InterfaceC3048a, Integer, Unit> m107062a() {
        return f137007b;
    }
}
