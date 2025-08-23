package ah2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: LodgingPropertySummarySpaceOverview.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ah2.g */
/* loaded from: classes19.dex */
public final class C0909g {

    /* renamed from: a */
    @NotNull
    public static final C0909g f4431a = new C0909g();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f4432b = C76975c.m241306c(313052057, false, a.f4433d);

    /* compiled from: LodgingPropertySummarySpaceOverview.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ah2.g$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f4433d = new a();

        /* renamed from: a */
        public final void m2830a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(313052057, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.ComposableSingletons$LodgingPropertySummarySpaceOverviewKt.lambda-1.<anonymous> (LodgingPropertySummarySpaceOverview.kt:73)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m2830a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m2829a() {
        return f4432b;
    }
}
