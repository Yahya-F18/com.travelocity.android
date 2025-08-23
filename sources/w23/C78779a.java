package w23;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Function0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: EGCustomerSupportViewHolder.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: w23.a */
/* loaded from: classes3.dex */
public final class C78779a {

    /* renamed from: a */
    @NotNull
    public static final C78779a f323295a = new C78779a();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f323296b = C76975c.m241306c(-1494155506, false, a.f323298d);

    /* renamed from: c */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f323297c = C76975c.m241306c(-1759648152, false, b.f323299d);

    /* compiled from: EGCustomerSupportViewHolder.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w23.a$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f323298d = new a();

        /* renamed from: a */
        public final void m247411a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1494155506, i14, -1, "com.egcomponents.customersupport.ComposableSingletons$EGCustomerSupportViewHolderKt.lambda-1.<anonymous> (EGCustomerSupportViewHolder.kt:32)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m247411a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGCustomerSupportViewHolder.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w23.a$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final b f323299d = new b();

        /* renamed from: a */
        public final void m247412a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1759648152, i14, -1, "com.egcomponents.customersupport.ComposableSingletons$EGCustomerSupportViewHolderKt.lambda-2.<anonymous> (EGCustomerSupportViewHolder.kt:30)");
            }
            Function0.m31516e(C78779a.f323295a.m247409a(), interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m247412a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m247409a() {
        return f323296b;
    }

    @NotNull
    /* renamed from: b */
    public final Function2<InterfaceC3048a, Integer, Unit> m247410b() {
        return f323297c;
    }
}
