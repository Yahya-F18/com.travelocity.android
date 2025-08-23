package hb2;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import java.util.List;
import kb2.C39081j2;
import kb2.EnumC39064f1;
import kb2.TripsInputItem;
import kb2.TripsMultiLineInputVM;
import kb2.TripsTextInputVM;
import kb2.TripsValidatedInputVM;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C75355b;
import kotlin.C75356c;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lb2.C43386a;
import lb2.C43388c;
import org.jetbrains.annotations.NotNull;
import qr1.C62959d;
import qr1.C62963h;
import sb3.IconData;
import xa2.C81909c;
import za2.AbstractC86999s;

/* compiled from: TripsValidatedInput.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lkb2/i2;", "viewModel", "Landroidx/compose/ui/Modifier;", "modifier", "", "l", "(Lkb2/i2;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lkb2/e2;", "i", "(Lkb2/e2;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Lkb2/j1;", PhoneLaunchActivity.TAG, "(Lkb2/j1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hb2.n3 */
/* loaded from: classes19.dex */
public final class C31755n3 {

    /* compiled from: TripsValidatedInput.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hb2.n3$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f119343a;

        static {
            int[] iArr = new int[EnumC39064f1.values().length];
            try {
                iArr[EnumC39064f1.f151470e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC39064f1.f151469d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC39064f1.f151471f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f119343a = iArr;
        }
    }

    /* renamed from: f */
    public static final void m94299f(final TripsMultiLineInputVM tripsMultiLineInputVM, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-359111841);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsMultiLineInputVM) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-359111841, i15, -1, "com.eg.shareduicomponents.legacy.trips.composables.TripsMultiLineInput (TripsValidatedInput.kt:93)");
            }
            C43386a c43386a = (C43386a) interfaceC3048aMo12172C.mo12231e(C43388c.m136788c());
            interfaceC3048aMo12172C.mo12271u(1590308425);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f("", null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1590310364);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                String value = tripsMultiLineInputVM.getValue();
                if (value == null) {
                    value = "";
                }
                objMo12199O2 = C53513x2.m167685f(value, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            c43386a.m136784a(tripsMultiLineInputVM.getEgdsElementId(), new TripsInputItem<>(tripsMultiLineInputVM.getEgdsElementId(), tripsMultiLineInputVM.m116714e(), interfaceC53449i12, interfaceC53449i1));
            String label = tripsMultiLineInputVM.getLabel();
            String str = label != null ? label : "";
            String str2 = (String) interfaceC53449i12.getValue();
            String placeholder = tripsMultiLineInputVM.getPlaceholder();
            boolean required = tripsMultiLineInputVM.getRequired();
            String str3 = (String) interfaceC53449i1.getValue();
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(modifier, 0.0f, 1, null), "multi line input");
            interfaceC3048aMo12172C.mo12271u(1590327309);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tripsMultiLineInputVM);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: hb2.l3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C31755n3.m94300g(interfaceC53449i12, interfaceC53449i1, tripsMultiLineInputVM, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C75355b.m236223b(str, modifierM15206a, str2, placeholder, str3, null, false, false, required, null, 5, null, (Function1) objMo12199O3, interfaceC3048a2, 0, 6, 2784);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hb2.m3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31755n3.m94301h(tripsMultiLineInputVM, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m94300g(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, TripsMultiLineInputVM tripsMultiLineInputVM, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(it);
        List<AbstractC86999s> listM116714e = tripsMultiLineInputVM.m116714e();
        String strMo259378a = listM116714e != null ? C81909c.m259381c().mo259378a(it, listM116714e) : null;
        if (strMo259378a == null) {
            strMo259378a = "";
        }
        interfaceC53449i12.setValue(strMo259378a);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m94301h(TripsMultiLineInputVM tripsMultiLineInputVM, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m94299f(tripsMultiLineInputVM, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m94302i(final TripsTextInputVM tripsTextInputVM, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String str;
        IconData iconData;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-385785211);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsTextInputVM) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-385785211, i15, -1, "com.eg.shareduicomponents.legacy.trips.composables.TripsTextInput (TripsValidatedInput.kt:39)");
            }
            C43386a c43386a = (C43386a) interfaceC3048aMo12172C.mo12231e(C43388c.m136788c());
            interfaceC3048aMo12172C.mo12271u(1697031559);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f("", null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1697033502);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                String value = tripsTextInputVM.getValue();
                if (value == null) {
                    value = "";
                }
                objMo12199O2 = C53513x2.m167685f(value, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            c43386a.m136784a(tripsTextInputVM.getEgdsElementId(), new TripsInputItem<>(tripsTextInputVM.getEgdsElementId(), tripsTextInputVM.m116642h(), interfaceC53449i12, interfaceC53449i1));
            String label = tripsTextInputVM.getLabel();
            String str2 = label != null ? label : "";
            String str3 = (String) interfaceC53449i12.getValue();
            String placeholder = tripsTextInputVM.getPlaceholder();
            IconData iconData2 = null;
            String instructions = tripsTextInputVM.getInstructions();
            C62959d leftIcon = tripsTextInputVM.getLeftIcon();
            interfaceC3048aMo12172C.mo12271u(1697051590);
            if (leftIcon != null) {
                Integer numM195972m = C62963h.m195972m(leftIcon.getToken(), "icon__", interfaceC3048aMo12172C, 48, 0);
                iconData2 = numM195972m != null ? new IconData(numM195972m.intValue(), leftIcon.getContentDescription(), null, 4, null) : null;
            }
            interfaceC3048aMo12172C.mo12262r();
            C62959d rightIcon = tripsTextInputVM.getRightIcon();
            interfaceC3048aMo12172C.mo12271u(1697060550);
            if (rightIcon == null) {
                str = str3;
                iconData = null;
            } else {
                str = str3;
                Integer numM195972m2 = C62963h.m195972m(rightIcon.getToken(), "icon__", interfaceC3048aMo12172C, 48, 0);
                iconData = numM195972m2 != null ? new IconData(numM195972m2.intValue(), rightIcon.getContentDescription(), null, 4, null) : null;
            }
            interfaceC3048aMo12172C.mo12262r();
            boolean required = tripsTextInputVM.getRequired();
            String str4 = (String) interfaceC53449i1.getValue();
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "text input");
            interfaceC3048aMo12172C.mo12271u(1697070081);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tripsTextInputVM);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: hb2.j3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C31755n3.m94304k(interfaceC53449i12, tripsTextInputVM, interfaceC53449i1, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            Function1 function1 = (Function1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            int i16 = IconData.f272847d;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C75356c.m236281d(str2, modifierM15206a, null, str, placeholder, str4, instructions, iconData2, iconData, false, required, false, 0, null, null, null, null, function1, interfaceC3048a2, (i16 << 21) | (i16 << 24), 0, 129540);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hb2.k3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31755n3.m94303j(tripsTextInputVM, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m94303j(TripsTextInputVM tripsTextInputVM, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m94302i(tripsTextInputVM, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m94304k(InterfaceC53449i1 interfaceC53449i1, TripsTextInputVM tripsTextInputVM, InterfaceC53449i1 interfaceC53449i12, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(it);
        List<AbstractC86999s> listM116642h = tripsTextInputVM.m116642h();
        if (listM116642h != null) {
            interfaceC53449i12.setValue(C81909c.m259381c().mo259378a(it, listM116642h));
        }
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m94305l(@NotNull final TripsValidatedInputVM viewModel, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2048797025);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2048797025, i16, -1, "com.eg.shareduicomponents.legacy.trips.composables.TripsValidatedInput (TripsValidatedInput.kt:27)");
            }
            int i18 = a.f119343a[viewModel.getInputType().ordinal()];
            if (i18 == 1) {
                interfaceC3048aMo12172C.mo12271u(-112354354);
                m94302i(C39081j2.m116719d(viewModel), modifier, interfaceC3048aMo12172C, i16 & 112);
                interfaceC3048aMo12172C.mo12262r();
            } else if (i18 == 2) {
                interfaceC3048aMo12172C.mo12271u(-112351624);
                m94299f(C39081j2.m116718c(viewModel), modifier, interfaceC3048aMo12172C, i16 & 112);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (i18 != 3) {
                    interfaceC3048aMo12172C.mo12271u(-112356138);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(812158435);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hb2.i3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31755n3.m94306m(viewModel, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m94306m(TripsValidatedInputVM tripsValidatedInputVM, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m94305l(tripsValidatedInputVM, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
