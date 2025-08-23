package cg2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: QueryComponents_Policies.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cg2.a */
/* loaded from: classes19.dex */
public final class C8165a {

    /* renamed from: a */
    @NotNull
    public static final C8165a f41915a = new C8165a();

    /* renamed from: b */
    @NotNull
    public static Function3<Throwable, InterfaceC3048a, Integer, Unit> f41916b = C76975c.m241306c(-1724191207, false, a.f41918d);

    /* renamed from: c */
    @NotNull
    public static Function3<Throwable, InterfaceC3048a, Integer, Unit> f41917c = C76975c.m241306c(-1359028236, false, b.f41919d);

    /* compiled from: QueryComponents_Policies.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cg2.a$a */
    public static final class a implements Function3<Throwable, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f41918d = new a();

        /* renamed from: a */
        public final void m33490a(Throwable it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1724191207, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.policies.ComposableSingletons$QueryComponents_PoliciesKt.lambda-1.<anonymous> (QueryComponents_Policies.kt:49)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a, Integer num) {
            m33490a(th4, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_Policies.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cg2.a$b */
    public static final class b implements Function3<Throwable, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final b f41919d = new b();

        /* renamed from: a */
        public final void m33491a(Throwable it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1359028236, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.policies.ComposableSingletons$QueryComponents_PoliciesKt.lambda-2.<anonymous> (QueryComponents_Policies.kt:154)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a, Integer num) {
            m33491a(th4, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<Throwable, InterfaceC3048a, Integer, Unit> m33489a() {
        return f41916b;
    }
}
