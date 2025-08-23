package vu1;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: PillarPageBenefitDetail.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vu1.c */
/* loaded from: classes18.dex */
public final class C78366c {

    /* renamed from: a */
    @NotNull
    public static final C78366c f321002a = new C78366c();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f321003b = C76975c.m241306c(-762591891, false, a.f321004d);

    /* compiled from: PillarPageBenefitDetail.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vu1.c$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f321004d = new a();

        /* renamed from: a */
        public final void m246127a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-762591891, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.common.ComposableSingletons$PillarPageBenefitDetailKt.lambda-1.<anonymous> (PillarPageBenefitDetail.kt:153)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m246127a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m246126a() {
        return f321003b;
    }
}
