package zg2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: PropertyPriceSummary.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zg2.a */
/* loaded from: classes19.dex */
public final class C87235a {

    /* renamed from: a */
    @NotNull
    public static final C87235a f361136a = new C87235a();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f361137b = C76975c.m241306c(1906690384, false, a.f361139d);

    /* renamed from: c */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f361138c = C76975c.m241306c(400432214, false, b.f361140d);

    /* compiled from: PropertyPriceSummary.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zg2.a$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f361139d = new a();

        /* renamed from: a */
        public final void m274046a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1906690384, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertypricesummary.ComposableSingletons$PropertyPriceSummaryKt.lambda-1.<anonymous> (PropertyPriceSummary.kt:114)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m274046a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PropertyPriceSummary.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zg2.a$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final b f361140d = new b();

        /* renamed from: a */
        public final void m274047a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(400432214, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertypricesummary.ComposableSingletons$PropertyPriceSummaryKt.lambda-2.<anonymous> (PropertyPriceSummary.kt:151)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m274047a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m274044a() {
        return f361137b;
    }

    @NotNull
    /* renamed from: b */
    public final Function2<InterfaceC3048a, Integer, Unit> m274045b() {
        return f361138c;
    }
}
