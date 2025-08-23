package gl1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expediagroup.egds.tokens.C18518c;
import com.google.accompanist.flowlayout.FlowKt;
import cu3.C20692c;
import gl1.C30333h;
import il1.BookingServicingStepperData;
import java.util.List;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C75354a;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p396l2.C42759h;
import p658v0.C76975c;
import sb3.Option;

/* compiled from: BookingServicingTravelerChildStepInput.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0097\u0001\u0010\u0012\u001a\u00020\r2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00002\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\u000b\u001a\u00020\u00012\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001aU\u0010\u0014\u001a\u00020\r2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00002\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00002\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"", "", "children", "Lsb3/t;", "selectedAges", UrlParamsAndKeys.optionsParam, "Lil1/b;", "childStepperModel", "Landroidx/compose/ui/Modifier;", "modifier", "minChildrenLimit", "maxChildrenLimit", "Lkotlin/Function2;", "", "onChildrenChange", "Lkotlin/Function0;", "onChildrenAdded", "onChildrenRemoved", "d", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lil1/b;Landroidx/compose/ui/Modifier;IILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "g", "(Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function2;Ljava/util/List;Landroidx/compose/runtime/a;I)V", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gl1.h */
/* loaded from: classes18.dex */
public final class C30333h {

    /* compiled from: BookingServicingTravelerChildStepInput.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: gl1.h$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<Integer> f113456d;

        /* renamed from: e */
        public final /* synthetic */ List<Option> f113457e;

        /* renamed from: f */
        public final /* synthetic */ List<Option> f113458f;

        /* renamed from: g */
        public final /* synthetic */ Function2<Integer, Option, Unit> f113459g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(List<Integer> list, List<Option> list2, List<Option> list3, Function2<? super Integer, ? super Option, Unit> function2) {
            this.f113456d = list;
            this.f113457e = list2;
            this.f113458f = list3;
            this.f113459g = function2;
        }

        /* renamed from: h */
        public static final Unit m90627h(Function2 function2, int i14, Option option) {
            Intrinsics.checkNotNullParameter(option, "option");
            function2.invoke(Integer.valueOf(i14), option);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m90628g(InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            int i16;
            int i17;
            int i18;
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            int i19 = 2;
            if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(882298211, i14, -1, "com.eg.shareduicomponents.bookingservicing.bookingchange.lodging.stepInput.ChildAgeGrid.<anonymous> (BookingServicingTravelerChildStepInput.kt:77)");
            }
            int i24 = 0;
            int iM60636i = C20692c.m60636i(this.f113456d.size(), new int[0]);
            final int i25 = 0;
            while (i25 < iM60636i) {
                interfaceC3048a2.mo12271u(440410854);
                Object objMo12199O = interfaceC3048a2.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion.m12453a()) {
                    objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, i19, null);
                    interfaceC3048a2.mo12187I(objMo12199O);
                }
                InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
                interfaceC3048a2.mo12262r();
                Option option = this.f113457e.get(i25);
                Option option2 = Intrinsics.m123810e(option != null ? option.getLabel() : null, "{0}") ? null : this.f113457e.get(i25);
                interfaceC3048a2.mo12271u(440417854);
                if (option2 != null) {
                    interfaceC3048a2.mo12271u(440419186);
                    int i26 = i25 % 2;
                    float fM134762p = i26 == 0 ? C42759h.m134762p(i24) : C18518c.f60317a.m48112A5(interfaceC3048a2, C18518c.f60318b);
                    interfaceC3048a2.mo12262r();
                    interfaceC3048a2.mo12271u(440421746);
                    float fM48112A5 = i26 == 0 ? C18518c.f60317a.m48112A5(interfaceC3048a2, C18518c.f60318b) : C42759h.m134762p(i24);
                    interfaceC3048a2.mo12262r();
                    Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7572g(C3519q2.m15206a(Modifier.INSTANCE, "ChildAgeGrid"), 0.5f), fM134762p, 0.0f, fM48112A5, 0.0f, 10, null);
                    int i27 = iM60636i;
                    List<Option> list = this.f113458f;
                    interfaceC3048a2.mo12271u(440426553);
                    boolean zMo12268t = interfaceC3048a2.mo12268t(this.f113459g) | interfaceC3048a2.mo12283y(i25);
                    final Function2<Integer, Option, Unit> function2 = this.f113459g;
                    Object objMo12199O2 = interfaceC3048a2.mo12199O();
                    if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: gl1.g
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C30333h.a.m90627h(function2, i25, (Option) obj);
                            }
                        };
                        interfaceC3048a2.mo12187I(objMo12199O2);
                    }
                    interfaceC3048a2.mo12262r();
                    i17 = i19;
                    i15 = i27;
                    i18 = i25;
                    i16 = i24;
                    C75354a.m236218b(list, option2, (Function1) objMo12199O2, interfaceC53449i1, modifierM7352o, null, null, null, null, false, null, false, false, null, interfaceC3048a2, 3072, 0, 16352);
                } else {
                    i15 = iM60636i;
                    i16 = i24;
                    i17 = i19;
                    i18 = i25;
                }
                interfaceC3048a.mo12262r();
                i25 = i18 + 1;
                interfaceC3048a2 = interfaceC3048a;
                i19 = i17;
                iM60636i = i15;
                i24 = i16;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m90628g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:171:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0131  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m90621d(@org.jetbrains.annotations.NotNull final java.util.List<java.lang.Integer> r30, @org.jetbrains.annotations.NotNull final java.util.List<sb3.Option> r31, @org.jetbrains.annotations.NotNull final java.util.List<sb3.Option> r32, @org.jetbrains.annotations.NotNull final il1.BookingServicingStepperData r33, androidx.compose.p019ui.Modifier r34, int r35, int r36, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super sb3.Option, kotlin.Unit> r37, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r38, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r39, androidx.compose.runtime.InterfaceC3048a r40, final int r41, final int r42) {
        /*
            Method dump skipped, instructions count: 793
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gl1.C30333h.m90621d(java.util.List, java.util.List, java.util.List, il1.b, androidx.compose.ui.Modifier, int, int, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m90622e(Function0 function0, Function0 function02, int i14, int i15) {
        if (i15 > i14) {
            function0.invoke();
        } else {
            function02.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m90623f(List list, List list2, List list3, BookingServicingStepperData bookingServicingStepperData, Modifier modifier, int i14, int i15, Function2 function2, Function0 function0, Function0 function02, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m90621d(list, list2, list3, bookingServicingStepperData, modifier, i14, i15, function2, function0, function02, interfaceC3048a, C53512x1.m167679a(i16 | 1), i17);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m90624g(final List<Option> list, final List<Option> list2, final Function2<? super Integer, ? super Option, Unit> function2, final List<Integer> list3, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(60205341);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list3) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(60205341, i15, -1, "com.eg.shareduicomponents.bookingservicing.bookingchange.lodging.stepInput.ChildAgeGrid (BookingServicingTravelerChildStepInput.kt:75)");
            }
            FlowKt.m49506c(null, null, null, 0.0f, null, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), null, C76975c.m241308e(882298211, true, new a(list3, list2, list, function2), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 12582912, 95);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gl1.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C30333h.m90625h(list, list2, function2, list3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m90625h(List list, List list2, Function2 function2, List list3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m90624g(list, list2, function2, list3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
