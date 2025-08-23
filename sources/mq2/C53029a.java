package mq2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: QueryComponents_PackagesSearchFormQueryInternal.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mq2.a */
/* loaded from: classes2.dex */
public final class C53029a {

    /* renamed from: a */
    @NotNull
    public static final C53029a f212689a = new C53029a();

    /* renamed from: b */
    @NotNull
    public static Function3<Throwable, InterfaceC3048a, Integer, Unit> f212690b = C76975c.m241306c(-2110800579, false, a.f212692d);

    /* renamed from: c */
    @NotNull
    public static Function3<Throwable, InterfaceC3048a, Integer, Unit> f212691c = C76975c.m241306c(1288185346, false, b.f212693d);

    /* compiled from: QueryComponents_PackagesSearchFormQueryInternal.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mq2.a$a */
    public static final class a implements Function3<Throwable, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f212692d = new a();

        /* renamed from: a */
        public final void m166557a(Throwable it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2110800579, i14, -1, "com.eg.shareduicomponents.searchtools.forms.packages.ui.ComposableSingletons$QueryComponents_PackagesSearchFormQueryInternalKt.lambda-1.<anonymous> (QueryComponents_PackagesSearchFormQueryInternal.kt:50)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a, Integer num) {
            m166557a(th4, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_PackagesSearchFormQueryInternal.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mq2.a$b */
    public static final class b implements Function3<Throwable, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final b f212693d = new b();

        /* renamed from: a */
        public final void m166558a(Throwable it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1288185346, i14, -1, "com.eg.shareduicomponents.searchtools.forms.packages.ui.ComposableSingletons$QueryComponents_PackagesSearchFormQueryInternalKt.lambda-2.<anonymous> (QueryComponents_PackagesSearchFormQueryInternal.kt:129)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a, Integer num) {
            m166558a(th4, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<Throwable, InterfaceC3048a, Integer, Unit> m166556a() {
        return f212690b;
    }
}
