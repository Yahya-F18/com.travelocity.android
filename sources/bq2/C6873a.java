package bq2;

import androidx.compose.material.C2799q3;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: CustomScrollableTabRow.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bq2.a */
/* loaded from: classes2.dex */
public final class C6873a {

    /* renamed from: a */
    @NotNull
    public static final C6873a f35866a = new C6873a();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f35867b = C76975c.m241306c(105496371, false, a.f35869d);

    /* renamed from: c */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f35868c = C76975c.m241306c(803767490, false, b.f35870d);

    /* compiled from: CustomScrollableTabRow.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bq2.a$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f35869d = new a();

        /* renamed from: a */
        public final void m29559a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(105496371, i14, -1, "com.eg.shareduicomponents.searchtools.forms.lob.condensedproductselector.tabs.ComposableSingletons$CustomScrollableTabRowKt.lambda-1.<anonymous> (CustomScrollableTabRow.kt:94)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m29559a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CustomScrollableTabRow.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bq2.a$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final b f35870d = new b();

        /* renamed from: a */
        public final void m29560a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(803767490, i14, -1, "com.eg.shareduicomponents.searchtools.forms.lob.condensedproductselector.tabs.ComposableSingletons$CustomScrollableTabRowKt.lambda-2.<anonymous> (CustomScrollableTabRow.kt:130)");
            }
            C2799q3.f15321a.m11121a(null, 0.0f, 0L, interfaceC3048a, C2799q3.f15325e << 9, 7);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m29560a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m29557a() {
        return f35867b;
    }

    @NotNull
    /* renamed from: b */
    public final Function2<InterfaceC3048a, Integer, Unit> m29558b() {
        return f35868c;
    }
}
