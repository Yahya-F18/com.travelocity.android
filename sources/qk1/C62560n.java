package qk1;

import ak1.InterfaceC1248d;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import fk1.C27417s0;
import kotlin.C52396l;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nj1.C55254c;
import p378kc.AffiliatesButtonAction;
import p378kc.AffiliatesCollectionItemForm;
import p378kc.AffiliatesFormError;
import p658v0.C76975c;
import p662v4.C77246a;
import pk1.C60480o0;
import qk1.C62560n;
import rk1.C65650a;

/* compiled from: AffiliatesCollectionItemFormView.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001aM\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u00000\b2\u0014\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00000\u00032\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00000\u0003H\u0003¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"", PhoneLaunchActivity.TAG, "(Landroidx/compose/runtime/a;I)V", "Lkotlin/Function1;", "Lkc/bd;", "onError", "", "onLoad", "Lkotlin/Function2;", "Lkc/d3;", "", "k", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Lkotlin/jvm/functions/Function2;", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qk1.n */
/* loaded from: classes18.dex */
public final class C62560n {

    /* compiled from: AffiliatesCollectionItemFormView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: qk1.n$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AffiliatesCollectionItemForm f249162d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f249163e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<AffiliatesFormError> f249164f;

        /* renamed from: g */
        public final /* synthetic */ Function2<AffiliatesButtonAction, Object, Unit> f249165g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(AffiliatesCollectionItemForm affiliatesCollectionItemForm, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<AffiliatesFormError> interfaceC53449i12, Function2<? super AffiliatesButtonAction, Object, Unit> function2) {
            this.f249162d = affiliatesCollectionItemForm;
            this.f249163e = interfaceC53449i1;
            this.f249164f = interfaceC53449i12;
            this.f249165g = function2;
        }

        /* renamed from: h */
        public static final Unit m194781h(Function2 function2, AffiliatesButtonAction action, Object obj) {
            Intrinsics.checkNotNullParameter(action, "action");
            function2.invoke(action, obj);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m194782g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-824798124, i14, -1, "com.eg.shareduicomponents.affiliate.managecollection.ui.detail.AffiliatesCollectionItemFormView.<anonymous>.<anonymous> (AffiliatesCollectionItemFormView.kt:48)");
            }
            AffiliatesCollectionItemForm affiliatesCollectionItemForm = this.f249162d;
            boolean zBooleanValue = this.f249163e.getValue().booleanValue();
            AffiliatesFormError value = this.f249164f.getValue();
            interfaceC3048a.mo12271u(1466291766);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f249165g);
            final Function2<AffiliatesButtonAction, Object, Unit> function2 = this.f249165g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function2() { // from class: qk1.m
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C62560n.a.m194781h(function2, (AffiliatesButtonAction) obj, obj2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C55254c.m171950c(affiliatesCollectionItemForm, zBooleanValue, value, (Function2) objMo12199O, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m194782g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: f */
    public static final void m194773f(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1677041591);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1677041591, i14, -1, "com.eg.shareduicomponents.affiliate.managecollection.ui.detail.AffiliatesCollectionItemFormView (AffiliatesCollectionItemFormView.kt:17)");
            }
            final C65650a c65650aM188938a = C60480o0.m188938a(interfaceC3048aMo12172C, 0);
            AffiliatesCollectionItemForm affiliatesCollectionItemForm = (AffiliatesCollectionItemForm) C77246a.m242495c(c65650aM188938a.m205278E3(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue();
            interfaceC3048aMo12172C.mo12271u(-381156796);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(affiliatesCollectionItemForm);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-381153093);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-381149757);
            boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(interfaceC53449i1);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t2 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: qk1.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C62560n.m194774g(interfaceC53449i1, (AffiliatesFormError) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            Function1 function1 = (Function1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-381147423);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: qk1.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C62560n.m194775h(interfaceC53449i12, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            Function2<AffiliatesButtonAction, Object, Unit> function2M194778k = m194778k(function1, (Function1) objMo12199O4, interfaceC3048aMo12172C, 48);
            if (affiliatesCollectionItemForm != null) {
                Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
                interfaceC3048aMo12172C.mo12271u(1590644450);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c65650aM188938a);
                Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O5 == companion.m12453a()) {
                    objMo12199O5 = new Function0() { // from class: qk1.j
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C62560n.m194776i(c65650aM188938a);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                }
                interfaceC3048aMo12172C.mo12262r();
                C27417s0.m81644b(true, modifierM7571f, (Function0) objMo12199O5, true, false, C76975c.m241308e(-824798124, true, new a(affiliatesCollectionItemForm, interfaceC53449i12, interfaceC53449i1, function2M194778k), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 199734, 16);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qk1.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C62560n.m194777j(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m194774g(InterfaceC53449i1 interfaceC53449i1, AffiliatesFormError affiliatesFormError) {
        interfaceC53449i1.setValue(affiliatesFormError);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m194775h(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m194776i(C65650a c65650a) {
        c65650a.m205283J3();
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m194777j(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m194773f(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Function2<AffiliatesButtonAction, Object, Unit> m194778k(Function1<? super AffiliatesFormError, Unit> function1, Function1<? super Boolean, Unit> function12, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1278370681);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1278370681, i14, -1, "com.eg.shareduicomponents.affiliate.managecollection.ui.detail.actionHandler (AffiliatesCollectionItemFormView.kt:63)");
        }
        final C65650a c65650aM188938a = C60480o0.m188938a(interfaceC3048a, 0);
        final InterfaceC1248d<Object> interfaceC1248dM164805a = C52396l.m164805a(null, function1, function12, interfaceC3048a, (i14 << 3) & 1008, 1);
        interfaceC3048a.mo12271u(719124341);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC1248dM164805a) | interfaceC3048a.mo12203Q(c65650aM188938a);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function2() { // from class: qk1.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C62560n.m194779l(interfaceC1248dM164805a, c65650aM188938a, (AffiliatesButtonAction) obj, obj2);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        Function2<AffiliatesButtonAction, Object, Unit> function2 = (Function2) objMo12199O;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return function2;
    }

    /* renamed from: l */
    public static final Unit m194779l(InterfaceC1248d<Object> interfaceC1248d, C65650a c65650a, AffiliatesButtonAction affiliatesButtonAction, Object obj) {
        if (affiliatesButtonAction.getAffiliatesCollectionItemEditAction() != null) {
            interfaceC1248d.mo3800a(obj);
        }
        if (affiliatesButtonAction.getAffiliatesCloseAction() != null) {
            c65650a.m205283J3();
        }
        if (affiliatesButtonAction.getAffiliatesCancelAction() != null) {
            c65650a.m205283J3();
        }
        if (affiliatesButtonAction.getAffiliatesBackAction() != null) {
            c65650a.m205283J3();
        }
        return Unit.f159932a;
    }
}
