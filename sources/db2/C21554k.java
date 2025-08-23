package db2;

import a03.C0083j;
import android.content.Context;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import eb2.AbstractC24458p;
import eb2.C24462t;
import hb2.C31700c3;
import hb2.C31703d1;
import hb2.C31713f1;
import hb2.C31755n3;
import hb2.C31777t0;
import hb2.C31785v0;
import hb2.C31796y;
import hb2.EnumC31686a;
import java.util.Map;
import kb2.InterfaceC39110s0;
import kb2.TripsButtonVM;
import kb2.TripsFormContainerVM;
import kb2.TripsIconVM;
import kb2.TripsIllustrationCardVM;
import kb2.TripsImageSlimCardVM;
import kb2.TripsInputItem;
import kb2.TripsPriceAlertSwitchCardVM;
import kb2.TripsSlimCardVM;
import kb2.TripsValidatedInputVM;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lb2.C43386a;
import lb2.C43388c;
import lb2.C43389d;
import lb2.C43391f;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import qr1.C62959d;
import rz2.C66892f0;
import rz2.C66903q;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74591w;
import zz2.C89027h;

/* compiled from: TripsComposableElementComponentFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Ldb2/k;", "", "<init>", "()V", "Lkb2/s0;", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "g", "(Lkb2/s0;Landroidx/compose/runtime/a;I)V", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: db2.k */
/* loaded from: classes19.dex */
public final class C21554k {

    /* renamed from: a */
    @NotNull
    public static final C21554k f74443a = new C21554k();

    /* renamed from: h */
    public static final Map m63301h(Long l14) {
        return C89027h.m279694a(l14);
    }

    /* renamed from: i */
    public static final Unit m63302i(InterfaceC39110s0 interfaceC39110s0, C24462t c24462t) {
        AbstractC24458p action;
        AbstractC24458p action2;
        TripsImageSlimCardVM tripsImageSlimCardVM = (TripsImageSlimCardVM) interfaceC39110s0;
        TripsIconVM cardIcon = tripsImageSlimCardVM.getCardIcon();
        if (cardIcon == null || (action2 = cardIcon.getAction()) == null) {
            TripsIconVM cardIcon2 = tripsImageSlimCardVM.getCardIcon();
            if (cardIcon2 != null && (action = cardIcon2.getAction()) != null) {
                c24462t.mo72259a(action);
            }
        } else {
            c24462t.mo72259a(action2);
        }
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m63303j(InterfaceC39110s0 interfaceC39110s0, C24462t c24462t, EnumC31686a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AbstractC24458p action = ((TripsSlimCardVM) interfaceC39110s0).getAction();
        if (action != null) {
            c24462t.mo72259a(action);
        }
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m63304k(C43386a c43386a, InterfaceC39110s0 interfaceC39110s0, boolean z14) {
        TripsPriceAlertSwitchCardVM tripsPriceAlertSwitchCardVM = (TripsPriceAlertSwitchCardVM) interfaceC39110s0;
        String egdsElementId = tripsPriceAlertSwitchCardVM.getEgdsElementId();
        if (egdsElementId != null) {
            c43386a.m136784a(egdsElementId, new TripsInputItem<>(egdsElementId, null, tripsPriceAlertSwitchCardVM.m116733i(), null));
        }
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m63305l(InterfaceC39110s0 interfaceC39110s0, C24462t c24462t) {
        AbstractC24458p action = ((TripsButtonVM) interfaceC39110s0).getAction();
        if (action != null) {
            c24462t.mo72259a(action);
        }
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m63306m(InterfaceC39110s0 interfaceC39110s0, C24462t c24462t) {
        AbstractC24458p primaryAction = ((TripsImageSlimCardVM) interfaceC39110s0).getPrimaryAction();
        if (primaryAction != null) {
            c24462t.mo72259a(primaryAction);
        }
        return Unit.f159932a;
    }

    /* renamed from: g */
    public void m63307g(@NotNull final InterfaceC39110s0 element, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
        Intrinsics.checkNotNullParameter(element, "element");
        interfaceC3048a2.mo12271u(-2038760581);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2038760581, i14, -1, "com.eg.shareduicomponents.legacy.trips.TripsComposableElementComponentFactoryImpl.ComposableElement (TripsComposableElementComponentFactory.kt:42)");
        }
        C43389d c43389d = (C43389d) interfaceC3048a2.mo12231e(C43391f.m136796c());
        final C43386a c43386a = (C43386a) interfaceC3048a2.mo12231e(C43388c.m136788c());
        ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048a2, 0);
        C0083j c0083jM209696u = C66892f0.m209696u(interfaceC3048a2, 0);
        Context context = (Context) interfaceC3048a2.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048a2.mo12231e(C66903q.m209721T());
        interfaceC3048a2.mo12271u(523581888);
        Object objMo12199O = interfaceC3048a2.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = new Function1() { // from class: db2.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C21554k.m63301h((Long) obj);
                }
            };
            interfaceC3048a2.mo12187I(objMo12199O);
        }
        interfaceC3048a2.mo12262r();
        final C24462t c24462t = new C24462t(C66892f0.m209675E(interfaceC3048a2, 0), (Context) interfaceC3048a2.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), new C21552i0(c43389d, contextInputM209675E, c0083jM209696u, context, interfaceC74589u, (Function1) objMo12199O), ((InterfaceC74591w) interfaceC3048a2.mo12231e(C66903q.m209722U())).getTracking(), c43389d, c43386a, null, 64, null);
        if (element instanceof TripsFormContainerVM) {
            interfaceC3048a2.mo12271u(523598339);
            C31777t0.m94361b((TripsFormContainerVM) element, C3519q2.m15206a(Modifier.INSTANCE, "composable form container"), interfaceC3048a2, 48, 0);
            interfaceC3048a2.mo12262r();
        } else if (element instanceof TripsButtonVM) {
            interfaceC3048a2.mo12271u(523604008);
            TripsButtonVM tripsButtonVM = (TripsButtonVM) element;
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "composable button");
            interfaceC3048a2.mo12271u(523605868);
            boolean zMo12203Q = interfaceC3048a2.mo12203Q(c24462t) | ((((i14 & 14) ^ 6) > 4 && interfaceC3048a2.mo12203Q(element)) || (i14 & 6) == 4);
            Object objMo12199O2 = interfaceC3048a2.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: db2.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C21554k.m63305l(element, c24462t);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O2);
            }
            interfaceC3048a2.mo12262r();
            C31796y.m94372c(tripsButtonVM, modifierM15206a, (Function0) objMo12199O2, interfaceC3048a2, C62959d.f251130g | 48, 0);
            interfaceC3048a2.mo12262r();
        } else if (element instanceof TripsImageSlimCardVM) {
            interfaceC3048a2.mo12271u(-947913364);
            TripsImageSlimCardVM tripsImageSlimCardVM = (TripsImageSlimCardVM) element;
            Modifier modifierM15206a2 = C3519q2.m15206a(Modifier.INSTANCE, "composable image slim card");
            interfaceC3048a2.mo12271u(523613891);
            int i15 = (i14 & 14) ^ 6;
            boolean zMo12203Q2 = ((i15 > 4 && interfaceC3048a2.mo12203Q(element)) || (i14 & 6) == 4) | interfaceC3048a2.mo12203Q(c24462t);
            Object objMo12199O3 = interfaceC3048a2.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: db2.g
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C21554k.m63306m(element, c24462t);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O3);
            }
            Function0 function0 = (Function0) objMo12199O3;
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(523619604);
            boolean zMo12203Q3 = interfaceC3048a2.mo12203Q(c24462t) | ((i15 > 4 && interfaceC3048a2.mo12203Q(element)) || (i14 & 6) == 4);
            Object objMo12199O4 = interfaceC3048a2.mo12199O();
            if (zMo12203Q3 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: db2.h
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C21554k.m63302i(element, c24462t);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O4);
            }
            interfaceC3048a2.mo12262r();
            C31703d1.m94132h(tripsImageSlimCardVM, modifierM15206a2, function0, (Function0) objMo12199O4, null, interfaceC3048a, 48, 16);
            interfaceC3048a2 = interfaceC3048a;
            interfaceC3048a2.mo12262r();
        } else if (element instanceof TripsSlimCardVM) {
            interfaceC3048a2.mo12271u(523631762);
            TripsSlimCardVM tripsSlimCardVM = (TripsSlimCardVM) element;
            Modifier modifierM15206a3 = C3519q2.m15206a(Modifier.INSTANCE, "composable slim card");
            interfaceC3048a2.mo12271u(523635916);
            boolean zMo12203Q4 = interfaceC3048a2.mo12203Q(c24462t) | ((((i14 & 14) ^ 6) > 4 && interfaceC3048a2.mo12203Q(element)) || (i14 & 6) == 4);
            Object objMo12199O5 = interfaceC3048a2.mo12199O();
            if (zMo12203Q4 || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function1() { // from class: db2.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C21554k.m63303j(element, c24462t, (EnumC31686a) obj);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O5);
            }
            interfaceC3048a2.mo12262r();
            C31700c3.m94118u(tripsSlimCardVM, modifierM15206a3, null, null, (Function1) objMo12199O5, interfaceC3048a, 48, 12);
            interfaceC3048a2 = interfaceC3048a;
            interfaceC3048a2.mo12262r();
        } else if (element instanceof TripsValidatedInputVM) {
            interfaceC3048a2.mo12271u(523641093);
            C31755n3.m94305l((TripsValidatedInputVM) element, C3519q2.m15206a(Modifier.INSTANCE, "composable validated input"), interfaceC3048a2, 48, 0);
            interfaceC3048a2.mo12262r();
        } else if (element instanceof TripsPriceAlertSwitchCardVM) {
            interfaceC3048a2.mo12271u(523647773);
            TripsPriceAlertSwitchCardVM tripsPriceAlertSwitchCardVM = (TripsPriceAlertSwitchCardVM) element;
            Modifier modifierM15206a4 = C3519q2.m15206a(Modifier.INSTANCE, "composable price alert switch card");
            interfaceC3048a2.mo12271u(523652733);
            boolean zMo12203Q5 = interfaceC3048a2.mo12203Q(c43386a) | ((((i14 & 14) ^ 6) > 4 && interfaceC3048a2.mo12203Q(element)) || (i14 & 6) == 4);
            Object objMo12199O6 = interfaceC3048a2.mo12199O();
            if (zMo12203Q5 || objMo12199O6 == companion.m12453a()) {
                objMo12199O6 = new Function1() { // from class: db2.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C21554k.m63304k(c43386a, element, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O6);
            }
            interfaceC3048a2.mo12262r();
            C31713f1.m94161b(tripsPriceAlertSwitchCardVM, modifierM15206a4, (Function1) objMo12199O6, interfaceC3048a2, 48, 0);
            interfaceC3048a2.mo12262r();
        } else {
            if (!(element instanceof TripsIllustrationCardVM)) {
                interfaceC3048a2.mo12271u(523598872);
                interfaceC3048a2.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a2.mo12271u(523670410);
            C31785v0.m94368b((TripsIllustrationCardVM) element, C3519q2.m15206a(Modifier.INSTANCE, "composable illustration image"), interfaceC3048a2, 48, 0);
            interfaceC3048a2.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a2.mo12262r();
    }
}
