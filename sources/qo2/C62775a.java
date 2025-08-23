package qo2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: QueryComponents_FlightSearchFormQueryInternal.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qo2.a */
/* loaded from: classes2.dex */
public final class C62775a {

    /* renamed from: a */
    @NotNull
    public static final C62775a f250417a = new C62775a();

    /* renamed from: b */
    @NotNull
    public static Function3<Throwable, InterfaceC3048a, Integer, Unit> f250418b = C76975c.m241306c(372855451, false, a.f250420d);

    /* renamed from: c */
    @NotNull
    public static Function3<Throwable, InterfaceC3048a, Integer, Unit> f250419c = C76975c.m241306c(-977694368, false, b.f250421d);

    /* compiled from: QueryComponents_FlightSearchFormQueryInternal.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qo2.a$a */
    public static final class a implements Function3<Throwable, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f250420d = new a();

        /* renamed from: a */
        public final void m195549a(Throwable it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(372855451, i14, -1, "com.eg.shareduicomponents.searchtools.forms.flights.ComposableSingletons$QueryComponents_FlightSearchFormQueryInternalKt.lambda-1.<anonymous> (QueryComponents_FlightSearchFormQueryInternal.kt:50)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a, Integer num) {
            m195549a(th4, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_FlightSearchFormQueryInternal.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qo2.a$b */
    public static final class b implements Function3<Throwable, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final b f250421d = new b();

        /* renamed from: a */
        public final void m195550a(Throwable it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-977694368, i14, -1, "com.eg.shareduicomponents.searchtools.forms.flights.ComposableSingletons$QueryComponents_FlightSearchFormQueryInternalKt.lambda-2.<anonymous> (QueryComponents_FlightSearchFormQueryInternal.kt:131)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a, Integer num) {
            m195550a(th4, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<Throwable, InterfaceC3048a, Integer, Unit> m195548a() {
        return f250418b;
    }
}
