package qk1;

import ak1.InterfaceC1248d;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import fk1.C27410p;
import kotlin.C52388d;
import kotlin.C52394j;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90422h;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p378kc.AffiliatesButtonAction;
import p378kc.AffiliatesCollectionDeleteAction;
import p378kc.AffiliatesCollectionItemDeleteAction;
import p378kc.AffiliatesCollectionVisibilityEditAction;
import p378kc.AffiliatesDialog;
import p378kc.AffiliatesFormError;
import p662v4.C77246a;
import pk1.C60480o0;
import rk1.C65650a;

/* compiled from: AffiliatesDialogView.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001aE\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00000\u00032\u0014\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00000\u00032\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00000\u0003H\u0003¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"", "h", "(Landroidx/compose/runtime/a;I)V", "Lkotlin/Function1;", "Lkc/bd;", "onError", "", "onLoad", "Lkc/d3;", "o", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Lkotlin/jvm/functions/Function1;", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qk1.v */
/* loaded from: classes18.dex */
public final class C62568v {
    /* renamed from: h */
    public static final void m194790h(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1023866473);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1023866473, i14, -1, "com.eg.shareduicomponents.affiliate.managecollection.ui.detail.AffiliatesDialogView (AffiliatesDialogView.kt:16)");
            }
            final C65650a c65650aM188938a = C60480o0.m188938a(interfaceC3048aMo12172C, 0);
            AffiliatesDialog affiliatesDialog = (AffiliatesDialog) C77246a.m242495c(c65650aM188938a.m205277D3(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue();
            interfaceC3048aMo12172C.mo12271u(362370869);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(affiliatesDialog);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(362374222);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(362379574);
            boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(interfaceC53449i1);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t2 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: qk1.o
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C62568v.m194795m(interfaceC53449i1, (AffiliatesFormError) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            Function1 function1 = (Function1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(362377516);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: qk1.p
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C62568v.m194796n(interfaceC53449i12, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            final Function1<AffiliatesButtonAction, Unit> function1M194797o = m194797o(function1, (Function1) objMo12199O4, interfaceC3048aMo12172C, 48);
            if (affiliatesDialog != null) {
                boolean zBooleanValue = ((Boolean) interfaceC53449i12.getValue()).booleanValue();
                AffiliatesFormError affiliatesFormError = (AffiliatesFormError) interfaceC53449i1.getValue();
                interfaceC3048aMo12172C.mo12271u(-128462224);
                boolean zMo12268t3 = interfaceC3048aMo12172C.mo12268t(function1M194797o);
                Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t3 || objMo12199O5 == companion.m12453a()) {
                    objMo12199O5 = new Function1() { // from class: qk1.q
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C62568v.m194792j(function1M194797o, (AffiliatesButtonAction) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                }
                Function1 function12 = (Function1) objMo12199O5;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-128459569);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c65650aM188938a);
                Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O6 == companion.m12453a()) {
                    objMo12199O6 = new Function1() { // from class: qk1.r
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C62568v.m194793k(c65650aM188938a, (AffiliatesButtonAction) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O6);
                }
                Function1 function13 = (Function1) objMo12199O6;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-128456953);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(c65650aM188938a);
                Object objMo12199O7 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O7 == companion.m12453a()) {
                    objMo12199O7 = new Function0() { // from class: qk1.s
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C62568v.m194791i(c65650aM188938a);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O7);
                }
                interfaceC3048aMo12172C.mo12262r();
                C27410p.m81609d(affiliatesDialog, affiliatesFormError, zBooleanValue, function12, function13, (Function0) objMo12199O7, interfaceC3048aMo12172C, 0, 0);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qk1.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C62568v.m194794l(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m194791i(C65650a c65650a) {
        c65650a.m205280G3();
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m194792j(Function1 function1, AffiliatesButtonAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m194793k(C65650a c65650a, AffiliatesButtonAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c65650a.m205280G3();
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m194794l(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m194790h(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m194795m(InterfaceC53449i1 interfaceC53449i1, AffiliatesFormError affiliatesFormError) {
        interfaceC53449i1.setValue(affiliatesFormError);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m194796n(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Function1<AffiliatesButtonAction, Unit> m194797o(Function1<? super AffiliatesFormError, Unit> function1, Function1<? super Boolean, Unit> function12, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-397910011);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-397910011, i14, -1, "com.eg.shareduicomponents.affiliate.managecollection.ui.detail.actionHandler (AffiliatesDialogView.kt:54)");
        }
        int i15 = i14 & 14;
        int i16 = i14 << 3;
        final InterfaceC1248d<AffiliatesCollectionVisibilityEditAction> interfaceC1248dM164797a = C90422h.m164797a(function1, null, function12, interfaceC3048a, i15 | (i16 & 896), 2);
        int i17 = i16 & 1008;
        final InterfaceC1248d<AffiliatesCollectionItemDeleteAction> interfaceC1248dM164801a = C52394j.m164801a(null, function1, function12, interfaceC3048a, i17, 1);
        final InterfaceC1248d<AffiliatesCollectionDeleteAction> interfaceC1248dM164789a = C52388d.m164789a(null, function1, function12, interfaceC3048a, i17, 1);
        interfaceC3048a.mo12271u(719126347);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC1248dM164801a) | interfaceC3048a.mo12203Q(interfaceC1248dM164797a) | interfaceC3048a.mo12203Q(interfaceC1248dM164789a);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: qk1.u
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C62568v.m194798p(interfaceC1248dM164801a, interfaceC1248dM164797a, interfaceC1248dM164789a, (AffiliatesButtonAction) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        Function1<AffiliatesButtonAction, Unit> function13 = (Function1) objMo12199O;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return function13;
    }

    /* renamed from: p */
    public static final Unit m194798p(InterfaceC1248d<AffiliatesCollectionItemDeleteAction> interfaceC1248d, InterfaceC1248d<AffiliatesCollectionVisibilityEditAction> interfaceC1248d2, InterfaceC1248d<AffiliatesCollectionDeleteAction> interfaceC1248d3, AffiliatesButtonAction affiliatesButtonAction) {
        AffiliatesCollectionItemDeleteAction affiliatesCollectionItemDeleteAction = affiliatesButtonAction.getAffiliatesCollectionItemDeleteAction();
        if (affiliatesCollectionItemDeleteAction != null) {
            interfaceC1248d.mo3800a(affiliatesCollectionItemDeleteAction);
        }
        AffiliatesCollectionVisibilityEditAction affiliatesCollectionVisibilityEditAction = affiliatesButtonAction.getAffiliatesCollectionVisibilityEditAction();
        if (affiliatesCollectionVisibilityEditAction != null) {
            interfaceC1248d2.mo3800a(affiliatesCollectionVisibilityEditAction);
        }
        AffiliatesCollectionDeleteAction affiliatesCollectionDeleteAction = affiliatesButtonAction.getAffiliatesCollectionDeleteAction();
        if (affiliatesCollectionDeleteAction != null) {
            interfaceC1248d3.mo3800a(affiliatesCollectionDeleteAction);
        }
        return Unit.f159932a;
    }
}
