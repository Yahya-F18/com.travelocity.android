package dl2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import sy.LodgingPolicyDialog;

/* compiled from: PriceDetailsSection.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dl2.b */
/* loaded from: classes2.dex */
public final class C22308b {

    /* renamed from: a */
    @NotNull
    public static final C22308b f77108a = new C22308b();

    /* renamed from: b */
    @NotNull
    public static Function3<LodgingPolicyDialog, InterfaceC3048a, Integer, Unit> f77109b = C76975c.m241306c(-1159907936, false, a.f77111d);

    /* renamed from: c */
    @NotNull
    public static Function3<LodgingPolicyDialog, InterfaceC3048a, Integer, Unit> f77110c = C76975c.m241306c(-1700818858, false, b.f77112d);

    /* compiled from: PriceDetailsSection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dl2.b$a */
    public static final class a implements Function3<LodgingPolicyDialog, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f77111d = new a();

        /* renamed from: a */
        public final void m65243a(LodgingPolicyDialog it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1159907936, i14, -1, "com.eg.shareduicomponents.pricedetails.ComposableSingletons$PriceDetailsSectionKt.lambda-1.<anonymous> (PriceDetailsSection.kt:62)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(LodgingPolicyDialog lodgingPolicyDialog, InterfaceC3048a interfaceC3048a, Integer num) {
            m65243a(lodgingPolicyDialog, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PriceDetailsSection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dl2.b$b */
    public static final class b implements Function3<LodgingPolicyDialog, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final b f77112d = new b();

        /* renamed from: a */
        public final void m65244a(LodgingPolicyDialog it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1700818858, i14, -1, "com.eg.shareduicomponents.pricedetails.ComposableSingletons$PriceDetailsSectionKt.lambda-2.<anonymous> (PriceDetailsSection.kt:145)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(LodgingPolicyDialog lodgingPolicyDialog, InterfaceC3048a interfaceC3048a, Integer num) {
            m65244a(lodgingPolicyDialog, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<LodgingPolicyDialog, InterfaceC3048a, Integer, Unit> m65241a() {
        return f77109b;
    }

    @NotNull
    /* renamed from: b */
    public final Function3<LodgingPolicyDialog, InterfaceC3048a, Integer, Unit> m65242b() {
        return f77110c;
    }
}
