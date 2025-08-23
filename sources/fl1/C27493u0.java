package fl1;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import fl1.C27493u0;
import ge.EgdsHeading;
import gl1.C30328c;
import gl1.C30333h;
import hl1.C32361a;
import il1.BookingServicingStepperData;
import il1.BookingServicingTravelerStepInputData;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import md0.um0;
import org.jetbrains.annotations.NotNull;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p662v4.C77246a;
import qq1.C62931l;
import sb3.Option;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;

/* compiled from: BookingServicingCustomTriggerTravelerSelector.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\n\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a-\u0010\u0012\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0017²\u0006\u0012\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\nX\u008a\u0084\u0002²\u0006\u0012\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00148\nX\u008a\u0084\u0002"}, m122960d2 = {"Lhl1/a;", "viewModel", "Landroidx/compose/ui/Modifier;", "modifier", "", "i", "(Lhl1/a;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "", "maxTravelerLimit", "maxChildrenPerRoom", "q", "(Lhl1/a;IILandroidx/compose/runtime/a;I)V", "Lkotlin/Function0;", "onClick", "", "doneButtonEnabled", "", PillElement.JSON_PROPERTY_LABEL, "t", "(Lkotlin/jvm/functions/Function0;ZLjava/lang/String;Landroidx/compose/runtime/a;I)V", "Ln0/i1;", "Lhl1/a$a;", "travelerSelectorState", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fl1.u0 */
/* loaded from: classes18.dex */
public final class C27493u0 {

    /* compiled from: BookingServicingCustomTriggerTravelerSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: fl1.u0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C32361a f101133d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<InterfaceC53449i1<Boolean>> f101134e;

        public a(C32361a c32361a, InterfaceC53449i1<InterfaceC53449i1<Boolean>> interfaceC53449i1) {
            this.f101133d = c32361a;
            this.f101134e = interfaceC53449i1;
        }

        /* renamed from: h */
        public static final Unit m81811h(C32361a c32361a) {
            c32361a.m95795M3();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m81812g(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1865618300, i14, -1, "com.eg.shareduicomponents.bookingservicing.bookingchange.lodging.BookingServicingCustomTriggerTravelerSelector.<anonymous> (BookingServicingCustomTriggerTravelerSelector.kt:65)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(C2043r1.m7571f(companion, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null), "TravelerSelectorOpenSheet");
            C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
            final C32361a c32361a = this.f101133d;
            InterfaceC53449i1<InterfaceC53449i1<Boolean>> interfaceC53449i1 = this.f101134e;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 6);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C27493u0.m81804q(c32361a, c32361a.m95783A3().getValue().intValue(), c32361a.m95784B3().getValue().intValue(), interfaceC3048a, 0);
            C2049t1.m7612a(InterfaceC2039q.m7546b(c2044s, companion, 1.0f, false, 2, null), interfaceC3048a, 0);
            interfaceC3048a.mo12271u(1200678473);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(c32361a);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: fl1.t0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C27493u0.a.m81811h(c32361a);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C27493u0.m81807t((Function0) objMo12199O, ((Boolean) C27493u0.m81801n(interfaceC53449i1).getValue()).booleanValue(), c32361a.getDoneLabel(), interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m81812g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: BookingServicingCustomTriggerTravelerSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fl1.u0$b */
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function0<Unit> {
        public b(Object obj) {
            super(0, obj, C32361a.class, "onAdultRemoved", "onAdultRemoved()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((C32361a) this.receiver).m95792J3();
        }
    }

    /* compiled from: BookingServicingCustomTriggerTravelerSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fl1.u0$c */
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function0<Unit> {
        public c(Object obj) {
            super(0, obj, C32361a.class, "onAdultAdded", "onAdultAdded()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((C32361a) this.receiver).m95791I3();
        }
    }

    /* compiled from: BookingServicingCustomTriggerTravelerSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fl1.u0$d */
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function0<Unit> {
        public d(Object obj) {
            super(0, obj, C32361a.class, "onChildrenAdded", "onChildrenAdded()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((C32361a) this.receiver).m95793K3();
        }
    }

    /* compiled from: BookingServicingCustomTriggerTravelerSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fl1.u0$e */
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function0<Unit> {
        public e(Object obj) {
            super(0, obj, C32361a.class, "onChildrenRemoved", "onChildrenRemoved()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((C32361a) this.receiver).m95794L3();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m81796i(@org.jetbrains.annotations.NotNull final hl1.C32361a r27, androidx.compose.p019ui.Modifier r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 590
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fl1.C27493u0.m81796i(hl1.a, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final InterfaceC53449i1<C32361a.a> m81797j(InterfaceC53449i1<InterfaceC53449i1<C32361a.a>> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: k */
    public static final Unit m81798k(C32361a c32361a, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, c32361a.getSelectorAccessibility());
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m81799l(C32361a c32361a) {
        c32361a.m95797O3();
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m81800m(C32361a c32361a, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m81796i(c32361a, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final InterfaceC53449i1<Boolean> m81801n(InterfaceC53449i1<InterfaceC53449i1<Boolean>> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: o */
    public static final Unit m81802o(C32361a c32361a) {
        c32361a.m95796N3();
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m81803p(C32361a c32361a) {
        c32361a.m95797O3();
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m81804q(@NotNull final C32361a viewModel, int i14, int i15, InterfaceC3048a interfaceC3048a, final int i16) {
        int i17;
        InterfaceC3048a interfaceC3048a2;
        final int i18;
        final int i19 = i15;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(925262560);
        if ((i16 & 6) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i16 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i19) ? 256 : 128;
        }
        int i24 = i17;
        if ((i24 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            i18 = i14;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(925262560, i24, -1, "com.eg.shareduicomponents.bookingservicing.bookingchange.lodging.TravelerSelectorSheetContent (BookingServicingCustomTriggerTravelerSelector.kt:96)");
            }
            List<Option> listM104338a = viewModel.getAgeSelectorData().m104338a();
            BookingServicingTravelerStepInputData bookingServicingTravelerStepInputData = (BookingServicingTravelerStepInputData) C77246a.m242495c(viewModel.m95809u3(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue();
            C62931l.m195906b(null, new EgdsHeading(viewModel.getToolBarTitle(), um0.f202306m), null, null, 0, interfaceC3048aMo12172C, 0, 29);
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i25 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i25)), interfaceC3048aMo12172C, 0);
            int adults = bookingServicingTravelerStepInputData.getAdults();
            BookingServicingStepperData adultStepperModel = viewModel.getAdultStepperModel();
            interfaceC3048aMo12172C.mo12271u(175630597);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(viewModel);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new b(viewModel);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            KFunction kFunction = (KFunction) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(175632195);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(viewModel);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new c(viewModel);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C30328c.m90615c(adults, adultStepperModel, null, 0, i14, (Function0) ((KFunction) objMo12199O2), (Function0) kFunction, interfaceC3048aMo12172C, (i24 << 9) & 57344, 12);
            List<Integer> listM104352d = bookingServicingTravelerStepInputData.m104352d();
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i25)), interfaceC3048aMo12172C, 0);
            List list = (List) C77246a.m242495c(viewModel.m95786D3(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue();
            BookingServicingStepperData childStepperModel = viewModel.getChildStepperModel();
            interfaceC3048aMo12172C.mo12271u(-397666049);
            boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(viewModel);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function2() { // from class: fl1.r0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C27493u0.m81805r(viewModel, ((Integer) obj).intValue(), (Option) obj2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            Function2 function2 = (Function2) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-397662395);
            boolean zMo12203Q4 = interfaceC3048aMo12172C.mo12203Q(viewModel);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new d(viewModel);
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            Function0 function0 = (Function0) ((KFunction) objMo12199O4);
            interfaceC3048aMo12172C.mo12271u(-397660473);
            boolean zMo12203Q5 = interfaceC3048aMo12172C.mo12203Q(viewModel);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q5 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O5 = new e(viewModel);
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            i18 = i14;
            C30333h.m90621d(listM104352d, list, listM104338a, childStepperModel, null, 0, i15, function2, function0, (Function0) ((KFunction) objMo12199O5), interfaceC3048a2, (i24 << 12) & 3670016, 48);
            i19 = i15;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fl1.s0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27493u0.m81806s(viewModel, i18, i19, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m81805r(C32361a c32361a, int i14, Option age) {
        Intrinsics.checkNotNullParameter(age, "age");
        c32361a.m95798P3(i14, age);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m81806s(C32361a c32361a, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m81804q(c32361a, i14, i15, interfaceC3048a, C53512x1.m167679a(i16 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m81807t(@NotNull final Function0<Unit> onClick, final boolean z14, @NotNull final String label, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(label, "label");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(911608764);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(onClick) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(label) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(911608764, i15, -1, "com.eg.shareduicomponents.bookingservicing.bookingchange.lodging.TravelerSelectorSheetDoneButton (BookingServicingCustomTriggerTravelerSelector.kt:130)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            EGDSButtonKt.m45619h(new AbstractC82441k.Primary(EnumC82438h.f340254h), onClick, C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "TravelerSelectorDoneButton"), null, label, null, false, z14, false, null, label, interfaceC3048aMo12172C, ((i15 << 3) & 112) | 390 | ((i15 << 6) & 57344) | ((i15 << 18) & 29360128), (i15 >> 6) & 14, 872);
            C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fl1.q0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27493u0.m81808u(onClick, z14, label, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m81808u(Function0 function0, boolean z14, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m81807t(function0, z14, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
