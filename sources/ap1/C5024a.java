package ap1;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: QueryComponents_PaymentMethodConflictBottomSheet.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ap1.a */
/* loaded from: classes18.dex */
public final class C5024a {

    /* renamed from: a */
    @NotNull
    public static final C5024a f27323a = new C5024a();

    /* renamed from: b */
    @NotNull
    public static Function3<Throwable, InterfaceC3048a, Integer, Unit> f27324b = C76975c.m241306c(810286951, false, a.f27326d);

    /* renamed from: c */
    @NotNull
    public static Function3<Throwable, InterfaceC3048a, Integer, Unit> f27325c = C76975c.m241306c(-928656596, false, b.f27327d);

    /* compiled from: QueryComponents_PaymentMethodConflictBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ap1.a$a */
    public static final class a implements Function3<Throwable, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f27326d = new a();

        /* renamed from: a */
        public final void m23779a(Throwable it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(810286951, i14, -1, "com.eg.shareduicomponents.checkout.platformModules.paymentMethodConflictBottomSheet.ComposableSingletons$QueryComponents_PaymentMethodConflictBottomSheetKt.lambda-1.<anonymous> (QueryComponents_PaymentMethodConflictBottomSheet.kt:41)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a, Integer num) {
            m23779a(th4, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_PaymentMethodConflictBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ap1.a$b */
    public static final class b implements Function3<Throwable, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final b f27327d = new b();

        /* renamed from: a */
        public final void m23780a(Throwable it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-928656596, i14, -1, "com.eg.shareduicomponents.checkout.platformModules.paymentMethodConflictBottomSheet.ComposableSingletons$QueryComponents_PaymentMethodConflictBottomSheetKt.lambda-2.<anonymous> (QueryComponents_PaymentMethodConflictBottomSheet.kt:128)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a, Integer num) {
            m23780a(th4, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<Throwable, InterfaceC3048a, Integer, Unit> m23778a() {
        return f27324b;
    }
}
