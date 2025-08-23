package qk1;

import ak1.InterfaceC1248d;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import fk1.C27417s0;
import kotlin.C52390f;
import kotlin.C52398n;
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
import md0.AffiliatesCreateCollectionRequestInput;
import p378kc.AffiliatesButtonAction;
import p378kc.AffiliatesFormError;
import p378kc.CreateCollectionForm;
import p658v0.C76975c;
import p662v4.C77246a;
import pk1.C60480o0;
import qk1.C62559m0;
import rk1.C65650a;
import vj1.C77854s;

/* compiled from: CreateCollectionFormView.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001ak\u0010\u000f\u001a4\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00000\b2\u0014\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00000\u00032\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00000\u0003H\u0003¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"", PhoneLaunchActivity.TAG, "(Landroidx/compose/runtime/a;I)V", "Lkotlin/Function1;", "Lkc/bd;", "onError", "", "onLoad", "Lkotlin/Function2;", "Lkc/d3;", "Lkotlin/ParameterName;", "name", "action", "Lmd0/g9;", "data", "k", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Lkotlin/jvm/functions/Function2;", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qk1.m0 */
/* loaded from: classes18.dex */
public final class C62559m0 {

    /* compiled from: CreateCollectionFormView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: qk1.m0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<AffiliatesFormError> f249158d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f249159e;

        /* renamed from: f */
        public final /* synthetic */ CreateCollectionForm f249160f;

        /* renamed from: g */
        public final /* synthetic */ Function2<AffiliatesButtonAction, AffiliatesCreateCollectionRequestInput, Unit> f249161g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC53449i1<AffiliatesFormError> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12, CreateCollectionForm createCollectionForm, Function2<? super AffiliatesButtonAction, ? super AffiliatesCreateCollectionRequestInput, Unit> function2) {
            this.f249158d = interfaceC53449i1;
            this.f249159e = interfaceC53449i12;
            this.f249160f = createCollectionForm;
            this.f249161g = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m194766h(Function2 function2, AffiliatesButtonAction action, AffiliatesCreateCollectionRequestInput affiliatesCreateCollectionRequestInput) {
            Intrinsics.checkNotNullParameter(action, "action");
            function2.invoke(action, affiliatesCreateCollectionRequestInput);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m194767g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-681089135, i14, -1, "com.eg.shareduicomponents.affiliate.managecollection.ui.detail.CreateCollectionFormView.<anonymous>.<anonymous> (CreateCollectionFormView.kt:46)");
            }
            AffiliatesFormError value = this.f249158d.getValue();
            boolean zBooleanValue = this.f249159e.getValue().booleanValue();
            CreateCollectionForm createCollectionForm = this.f249160f;
            interfaceC3048a.mo12271u(1312858073);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f249161g);
            final Function2<AffiliatesButtonAction, AffiliatesCreateCollectionRequestInput, Unit> function2 = this.f249161g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function2() { // from class: qk1.l0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C62559m0.a.m194766h(function2, (AffiliatesButtonAction) obj, (AffiliatesCreateCollectionRequestInput) obj2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C77854s.m244747H(createCollectionForm, value, zBooleanValue, (Function2) objMo12199O, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m194767g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: f */
    public static final void m194758f(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1864355607);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1864355607, i14, -1, "com.eg.shareduicomponents.affiliate.managecollection.ui.detail.CreateCollectionFormView (CreateCollectionFormView.kt:18)");
            }
            final C65650a c65650aM188938a = C60480o0.m188938a(interfaceC3048aMo12172C, 0);
            CreateCollectionForm createCollectionForm = (CreateCollectionForm) C77246a.m242495c(c65650aM188938a.m205274A3(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue();
            interfaceC3048aMo12172C.mo12271u(-1340076011);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(createCollectionForm);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1340069922);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1340066586);
            boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(interfaceC53449i1);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t2 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: qk1.g0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C62559m0.m194759g(interfaceC53449i1, (AffiliatesFormError) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            Function1 function1 = (Function1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1340064252);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: qk1.h0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C62559m0.m194760h(interfaceC53449i12, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            Function2<AffiliatesButtonAction, AffiliatesCreateCollectionRequestInput, Unit> function2M194763k = m194763k(function1, (Function1) objMo12199O4, interfaceC3048aMo12172C, 48);
            CreateCollectionForm createCollectionForm2 = (CreateCollectionForm) C77246a.m242495c(c65650aM188938a.m205274A3(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue();
            if (createCollectionForm2 != null) {
                Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
                interfaceC3048aMo12172C.mo12271u(-1743686433);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c65650aM188938a);
                Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O5 == companion.m12453a()) {
                    objMo12199O5 = new Function0() { // from class: qk1.i0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C62559m0.m194761i(c65650aM188938a);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                }
                interfaceC3048aMo12172C.mo12262r();
                C27417s0.m81644b(true, modifierM7571f, (Function0) objMo12199O5, true, false, C76975c.m241308e(-681089135, true, new a(interfaceC53449i1, interfaceC53449i12, createCollectionForm2, function2M194763k), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 199734, 16);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qk1.j0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C62559m0.m194762j(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m194759g(InterfaceC53449i1 interfaceC53449i1, AffiliatesFormError affiliatesFormError) {
        interfaceC53449i1.setValue(affiliatesFormError);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m194760h(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m194761i(C65650a c65650a) {
        c65650a.m205282I3();
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m194762j(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m194758f(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Function2<AffiliatesButtonAction, AffiliatesCreateCollectionRequestInput, Unit> m194763k(Function1<? super AffiliatesFormError, Unit> function1, Function1<? super Boolean, Unit> function12, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1042194966);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1042194966, i14, -1, "com.eg.shareduicomponents.affiliate.managecollection.ui.detail.actionHandler (CreateCollectionFormView.kt:61)");
        }
        final C65650a c65650aM188938a = C60480o0.m188938a(interfaceC3048a, 0);
        int i15 = (i14 << 3) & 1008;
        final InterfaceC1248d<AffiliatesCreateCollectionRequestInput> interfaceC1248dM164808a = C52398n.m164808a(null, function1, function12, interfaceC3048a, i15, 1);
        final InterfaceC1248d<AffiliatesCreateCollectionRequestInput> interfaceC1248dM164793a = C52390f.m164793a(null, function1, function12, interfaceC3048a, i15, 1);
        interfaceC3048a.mo12271u(719133446);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC1248dM164808a) | interfaceC3048a.mo12203Q(interfaceC1248dM164793a) | interfaceC3048a.mo12203Q(c65650aM188938a);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function2() { // from class: qk1.k0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C62559m0.m194764l(interfaceC1248dM164808a, interfaceC1248dM164793a, c65650aM188938a, (AffiliatesButtonAction) obj, (AffiliatesCreateCollectionRequestInput) obj2);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        Function2<AffiliatesButtonAction, AffiliatesCreateCollectionRequestInput, Unit> function2 = (Function2) objMo12199O;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return function2;
    }

    /* renamed from: l */
    public static final Unit m194764l(InterfaceC1248d<AffiliatesCreateCollectionRequestInput> interfaceC1248d, InterfaceC1248d<AffiliatesCreateCollectionRequestInput> interfaceC1248d2, C65650a c65650a, AffiliatesButtonAction affiliatesButtonAction, AffiliatesCreateCollectionRequestInput affiliatesCreateCollectionRequestInput) {
        if (affiliatesButtonAction.getAffiliatesCreateCollectionWithItemAction() != null && affiliatesCreateCollectionRequestInput != null) {
            interfaceC1248d.mo3800a(affiliatesCreateCollectionRequestInput);
        }
        if (affiliatesButtonAction.getAffiliatesCollectionEditAction() != null && affiliatesCreateCollectionRequestInput != null) {
            interfaceC1248d2.mo3800a(affiliatesCreateCollectionRequestInput);
        }
        if (affiliatesButtonAction.getAffiliatesCloseAction() != null) {
            c65650a.m205282I3();
        }
        if (affiliatesButtonAction.getAffiliatesBackAction() != null) {
            c65650a.m205282I3();
        }
        if (affiliatesButtonAction.getAffiliatesCancelAction() != null) {
            c65650a.m205282I3();
        }
        return Unit.f159932a;
    }
}
