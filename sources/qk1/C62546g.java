package qk1;

import ak1.InterfaceC1248d;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import fk1.C27417s0;
import kotlin.C52386b;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lj1.C44077w;
import ma.AbstractC46506w0;
import md0.AffiliatesClientContextInput;
import md0.AffiliatesInitiateAddOrRemoveCollectionItemRequestInput;
import md0.AffiliatesPropertyContextInput;
import p378kc.AffiliatesButtonAction;
import p378kc.AffiliatesCollectionItemLodgingInfo;
import p378kc.AffiliatesFormError;
import p378kc.AffiliatesShowCollectionListForSaveAction;
import p378kc.CreateCollectionForm;
import p658v0.C76975c;
import p662v4.C77246a;
import pk1.C60480o0;
import qk1.C62546g;
import rk1.C65650a;

/* compiled from: AffiliatesAddToCollectionView.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001aW\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u00000\n2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0014\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00000\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00000\u0005H\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"", "d", "(Landroidx/compose/runtime/a;I)V", "", "egPropertyId", "Lkotlin/Function1;", "Lkc/bd;", "onError", "", "onLoad", "Lkotlin/Function2;", "Lkc/d3;", "", "h", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Lkotlin/jvm/functions/Function2;", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qk1.g */
/* loaded from: classes18.dex */
public final class C62546g {

    /* compiled from: AffiliatesAddToCollectionView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: qk1.g$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AffiliatesShowCollectionListForSaveAction f249141d;

        /* renamed from: e */
        public final /* synthetic */ C65650a f249142e;

        public a(AffiliatesShowCollectionListForSaveAction affiliatesShowCollectionListForSaveAction, C65650a c65650a) {
            this.f249141d = affiliatesShowCollectionListForSaveAction;
            this.f249142e = c65650a;
        }

        /* renamed from: k */
        public static final Unit m194749k(InterfaceC53449i1 interfaceC53449i1, AffiliatesFormError affiliatesFormError) {
            interfaceC53449i1.setValue(affiliatesFormError);
            return Unit.f159932a;
        }

        /* renamed from: m */
        public static final Unit m194750m(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
            interfaceC53449i1.setValue(Boolean.valueOf(z14));
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final Unit m194751n(Function2 function2, AffiliatesButtonAction action, Object obj) {
            Intrinsics.checkNotNullParameter(action, "action");
            function2.invoke(action, obj);
            return Unit.f159932a;
        }

        /* renamed from: i */
        public final void m194752i(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-636569184, i14, -1, "com.eg.shareduicomponents.affiliate.managecollection.ui.detail.AffiliatesAddToCollectionView.<anonymous>.<anonymous> (AffiliatesAddToCollectionView.kt:32)");
            }
            AffiliatesCollectionItemLodgingInfo affiliatesCollectionItemLodgingInfo = this.f249141d.getProductInfo().getAffiliatesCollectionItemLodgingInfo();
            String egPropertyId = affiliatesCollectionItemLodgingInfo != null ? affiliatesCollectionItemLodgingInfo.getEgPropertyId() : null;
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            AffiliatesInitiateAddOrRemoveCollectionItemRequestInput affiliatesInitiateAddOrRemoveCollectionItemRequestInput = new AffiliatesInitiateAddOrRemoveCollectionItemRequestInput(companion.m146518b(this.f249141d.getItemDescription()), this.f249141d.getItemName(), companion.m146518b(new AffiliatesPropertyContextInput(companion.m146519c(egPropertyId), null, 2, null)));
            Object obj = (AffiliatesShowCollectionListForSaveAction) C77246a.m242495c(this.f249142e.m205307z3(), null, null, null, interfaceC3048a, 0, 7).getValue();
            interfaceC3048a.mo12271u(551650047);
            boolean zMo12268t = interfaceC3048a.mo12268t(obj);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(551658032);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(551664472);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(interfaceC53449i1);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = new Function1() { // from class: qk1.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C62546g.a.m194749k(interfaceC53449i1, (AffiliatesFormError) obj2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            Function1 function1 = (Function1) objMo12199O3;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(551667958);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (objMo12199O4 == companion2.m12453a()) {
                objMo12199O4 = new Function1() { // from class: qk1.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C62546g.a.m194750m(interfaceC53449i12, ((Boolean) obj2).booleanValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            final Function2 function2M194744h = C62546g.m194744h(egPropertyId, function1, (Function1) objMo12199O4, interfaceC3048a, 384);
            AffiliatesFormError affiliatesFormError = (AffiliatesFormError) interfaceC53449i1.getValue();
            AffiliatesClientContextInput clientContext = this.f249142e.getClientContext();
            boolean zBooleanValue = ((Boolean) interfaceC53449i12.getValue()).booleanValue();
            interfaceC3048a.mo12271u(551674021);
            boolean zMo12268t3 = interfaceC3048a.mo12268t(function2M194744h);
            Object objMo12199O5 = interfaceC3048a.mo12199O();
            if (zMo12268t3 || objMo12199O5 == companion2.m12453a()) {
                objMo12199O5 = new Function2() { // from class: qk1.f
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return C62546g.a.m194751n(function2M194744h, (AffiliatesButtonAction) obj2, obj3);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O5);
            }
            interfaceC3048a.mo12262r();
            C44077w.m138537b(clientContext, affiliatesInitiateAddOrRemoveCollectionItemRequestInput, null, null, null, null, false, null, null, null, zBooleanValue, affiliatesFormError, (Function2) objMo12199O5, interfaceC3048a, 0, 0, 1020);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m194752i(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: d */
    public static final void m194740d(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1479368927);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1479368927, i14, -1, "com.eg.shareduicomponents.affiliate.managecollection.ui.detail.AffiliatesAddToCollectionView (AffiliatesAddToCollectionView.kt:20)");
            }
            final C65650a c65650aM188938a = C60480o0.m188938a(interfaceC3048aMo12172C, 0);
            Object value = C77246a.m242495c(c65650aM188938a.m205307z3(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue();
            if (((AffiliatesShowCollectionListForSaveAction) value) == null) {
                value = null;
            }
            AffiliatesShowCollectionListForSaveAction affiliatesShowCollectionListForSaveAction = (AffiliatesShowCollectionListForSaveAction) value;
            if (affiliatesShowCollectionListForSaveAction != null) {
                Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
                interfaceC3048aMo12172C.mo12271u(-1999843005);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c65650aM188938a);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: qk1.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C62546g.m194741e(c65650aM188938a);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C27417s0.m81644b(true, modifierM7571f, (Function0) objMo12199O, true, false, C76975c.m241308e(-636569184, true, new a(affiliatesShowCollectionListForSaveAction, c65650aM188938a), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 199734, 16);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qk1.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C62546g.m194742f(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m194741e(C65650a c65650a) {
        c65650a.m205279F3();
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m194742f(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m194740d(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Function2<AffiliatesButtonAction, Object, Unit> m194744h(final String str, Function1<? super AffiliatesFormError, Unit> function1, Function1<? super Boolean, Unit> function12, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1839034061);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1839034061, i14, -1, "com.eg.shareduicomponents.affiliate.managecollection.ui.detail.actionHandler (AffiliatesAddToCollectionView.kt:83)");
        }
        final C65650a c65650aM188938a = C60480o0.m188938a(interfaceC3048a, 0);
        final InterfaceC1248d<Pair<String, Object>> interfaceC1248dM164785a = C52386b.m164785a(null, function1, function12, interfaceC3048a, i14 & 1008, 1);
        interfaceC3048a.mo12271u(719170115);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC1248dM164785a) | ((((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12268t(str)) || (i14 & 6) == 4) | interfaceC3048a.mo12203Q(c65650aM188938a);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function2() { // from class: qk1.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C62546g.m194745i(str, interfaceC1248dM164785a, c65650aM188938a, (AffiliatesButtonAction) obj, obj2);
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

    /* renamed from: i */
    public static final Unit m194745i(String str, InterfaceC1248d<Pair<String, Object>> interfaceC1248d, C65650a c65650a, AffiliatesButtonAction affiliatesButtonAction, Object obj) {
        if (affiliatesButtonAction.getAffiliatesAddOrRemoveCollectionItemAction() != null) {
            interfaceC1248d.mo3800a(new Pair<>(str, obj));
        }
        if (affiliatesButtonAction.getAffiliatesShowCollectionFormAction() != null) {
            c65650a.m205279F3();
            c65650a.m205291R3(obj instanceof CreateCollectionForm ? (CreateCollectionForm) obj : null);
        }
        if (affiliatesButtonAction.getAffiliatesCloseAction() != null) {
            c65650a.m205279F3();
        }
        if (affiliatesButtonAction.getAffiliatesBackAction() != null) {
            c65650a.m205279F3();
        }
        if (affiliatesButtonAction.getAffiliatesCancelAction() != null) {
            c65650a.m205279F3();
        }
        return Unit.f159932a;
    }
}
