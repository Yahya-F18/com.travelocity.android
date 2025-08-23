package qk1;

import ak1.InterfaceC1248d;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import fk1.C27417s0;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nk1.C55365a;
import nk1.C55366b;
import nk1.C55367c;
import nk1.C55368d;
import nk1.C55369e;
import nk1.C55370f;
import p378kc.AffiliatesMenu;
import p378kc.AffiliatesMenuItemAction;
import p378kc.AffiliatesSetCollectionVisibilityAction;
import p378kc.AffiliatesShowCollectionFormAction;
import p378kc.AffiliatesShowCollectionItemFormAction;
import p378kc.AffiliatesShowCollectionListForSaveAction;
import p378kc.AffiliatesShowCollectionVisibilityInterstitialAction;
import p378kc.AffiliatesShowConfirmationDialogAction;
import p658v0.C76975c;
import p662v4.C77246a;
import pk1.C60475m;
import pk1.C60480o0;
import qk1.C62535a0;
import rk1.C65650a;

/* compiled from: AffiliatesMenuView.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u001b\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00000\u0003H\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"", "d", "(Landroidx/compose/runtime/a;I)V", "Lkotlin/Function1;", "Lkc/oi$a;", "g", "(Landroidx/compose/runtime/a;I)Lkotlin/jvm/functions/Function1;", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qk1.a0 */
/* loaded from: classes18.dex */
public final class C62535a0 {

    /* compiled from: AffiliatesMenuView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: qk1.a0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AffiliatesMenu f249124d;

        /* renamed from: e */
        public final /* synthetic */ C65650a f249125e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AffiliatesMenu.Action, Unit> f249126f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(AffiliatesMenu affiliatesMenu, C65650a c65650a, Function1<? super AffiliatesMenu.Action, Unit> function1) {
            this.f249124d = affiliatesMenu;
            this.f249125e = c65650a;
            this.f249126f = function1;
        }

        /* renamed from: h */
        public static final Unit m194725h(C65650a c65650a, Function1 function1, AffiliatesMenu.Item menuItem) {
            Intrinsics.checkNotNullParameter(menuItem, "menuItem");
            c65650a.m205281H3();
            function1.invoke(menuItem.getAction());
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m194726g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1577871318, i14, -1, "com.eg.shareduicomponents.affiliate.managecollection.ui.detail.AffiliatesMenuView.<anonymous>.<anonymous> (AffiliatesMenuView.kt:33)");
            }
            AffiliatesMenu affiliatesMenu = this.f249124d;
            interfaceC3048a.mo12271u(907011291);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f249125e) | interfaceC3048a.mo12268t(this.f249126f);
            final C65650a c65650a = this.f249125e;
            final Function1<AffiliatesMenu.Action, Unit> function1 = this.f249126f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: qk1.z
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C62535a0.a.m194725h(c65650a, function1, (AffiliatesMenu.Item) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C60475m.m188925g(affiliatesMenu, (Function1) objMo12199O, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m194726g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: d */
    public static final void m194719d(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-958516489);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-958516489, i14, -1, "com.eg.shareduicomponents.affiliate.managecollection.ui.detail.AffiliatesMenuView (AffiliatesMenuView.kt:19)");
            }
            final C65650a c65650aM188938a = C60480o0.m188938a(interfaceC3048aMo12172C, 0);
            AffiliatesMenu affiliatesMenu = (AffiliatesMenu) C77246a.m242495c(c65650aM188938a.m205276C3(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue();
            Function1<AffiliatesMenu.Action, Unit> function1M194722g = m194722g(interfaceC3048aMo12172C, 0);
            if (affiliatesMenu != null) {
                Modifier modifierM6667f = ScrollKt.m6667f(Modifier.INSTANCE, ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1), false, null, false, 14, null);
                interfaceC3048aMo12172C.mo12271u(-1808821023);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c65650aM188938a);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: qk1.w
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C62535a0.m194720e(c65650aM188938a);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C27417s0.m81644b(true, modifierM6667f, (Function0) objMo12199O, true, false, C76975c.m241308e(-1577871318, true, new a(affiliatesMenu, c65650aM188938a, function1M194722g), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 199686, 16);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qk1.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C62535a0.m194721f(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m194720e(C65650a c65650a) {
        c65650a.m205281H3();
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m194721f(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m194719d(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Function1<AffiliatesMenu.Action, Unit> m194722g(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(357239948);
        if (C3049b.m12463J()) {
            C3049b.m12472S(357239948, i14, -1, "com.eg.shareduicomponents.affiliate.managecollection.ui.detail.actionHandler (AffiliatesMenuView.kt:42)");
        }
        final C65650a c65650aM188938a = C60480o0.m188938a(interfaceC3048a, 0);
        final InterfaceC1248d<AffiliatesSetCollectionVisibilityAction> interfaceC1248dM172451a = C55365a.m172451a(null, interfaceC3048a, 0, 1);
        final InterfaceC1248d<AffiliatesShowCollectionFormAction> interfaceC1248dM172453a = C55366b.m172453a(null, interfaceC3048a, 0, 1);
        final InterfaceC1248d<Object> interfaceC1248dM172455a = C55367c.m172455a(null, interfaceC3048a, 0, 1);
        final InterfaceC1248d<Object> interfaceC1248dM172457a = C55369e.m172457a(null, interfaceC3048a, 0, 1);
        final InterfaceC1248d<Object> interfaceC1248dM172458a = C55370f.m172458a(null, interfaceC3048a, 0, 1);
        final InterfaceC1248d<Object> interfaceC1248dM172456a = C55368d.m172456a(null, interfaceC3048a, 0, 1);
        interfaceC3048a.mo12271u(719130790);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(c65650aM188938a) | interfaceC3048a.mo12203Q(interfaceC1248dM172451a) | interfaceC3048a.mo12203Q(interfaceC1248dM172453a) | interfaceC3048a.mo12203Q(interfaceC1248dM172455a) | interfaceC3048a.mo12203Q(interfaceC1248dM172457a) | interfaceC3048a.mo12203Q(interfaceC1248dM172458a) | interfaceC3048a.mo12203Q(interfaceC1248dM172456a);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: qk1.y
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C62535a0.m194723h(c65650aM188938a, interfaceC1248dM172451a, interfaceC1248dM172453a, interfaceC1248dM172455a, interfaceC1248dM172457a, interfaceC1248dM172458a, interfaceC1248dM172456a, (AffiliatesMenu.Action) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        Function1<AffiliatesMenu.Action, Unit> function1 = (Function1) objMo12199O;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return function1;
    }

    /* renamed from: h */
    public static final Unit m194723h(C65650a c65650a, InterfaceC1248d<AffiliatesSetCollectionVisibilityAction> interfaceC1248d, InterfaceC1248d<AffiliatesShowCollectionFormAction> interfaceC1248d2, InterfaceC1248d<Object> interfaceC1248d3, InterfaceC1248d<Object> interfaceC1248d4, InterfaceC1248d<Object> interfaceC1248d5, InterfaceC1248d<Object> interfaceC1248d6, AffiliatesMenu.Action action) {
        AffiliatesMenuItemAction affiliatesMenuItemAction = action.getAffiliatesMenuItemAction();
        if (affiliatesMenuItemAction.getAffiliatesPreviewCollectionAction() != null) {
            c65650a.m205294U3();
        }
        AffiliatesSetCollectionVisibilityAction affiliatesSetCollectionVisibilityAction = affiliatesMenuItemAction.getAffiliatesSetCollectionVisibilityAction();
        if (affiliatesSetCollectionVisibilityAction != null) {
            interfaceC1248d.mo3800a(affiliatesSetCollectionVisibilityAction);
        }
        AffiliatesShowCollectionFormAction affiliatesShowCollectionFormAction = affiliatesMenuItemAction.getAffiliatesShowCollectionFormAction();
        if (affiliatesShowCollectionFormAction != null) {
            interfaceC1248d2.mo3800a(affiliatesShowCollectionFormAction);
        }
        AffiliatesShowCollectionItemFormAction affiliatesShowCollectionItemFormAction = affiliatesMenuItemAction.getAffiliatesShowCollectionItemFormAction();
        if (affiliatesShowCollectionItemFormAction != null) {
            interfaceC1248d3.mo3800a(affiliatesShowCollectionItemFormAction);
        }
        AffiliatesShowCollectionVisibilityInterstitialAction affiliatesShowCollectionVisibilityInterstitialAction = affiliatesMenuItemAction.getAffiliatesShowCollectionVisibilityInterstitialAction();
        if (affiliatesShowCollectionVisibilityInterstitialAction != null) {
            interfaceC1248d4.mo3800a(affiliatesShowCollectionVisibilityInterstitialAction);
        }
        AffiliatesShowConfirmationDialogAction affiliatesShowConfirmationDialogAction = affiliatesMenuItemAction.getAffiliatesShowConfirmationDialogAction();
        if (affiliatesShowConfirmationDialogAction != null) {
            interfaceC1248d5.mo3800a(affiliatesShowConfirmationDialogAction);
        }
        AffiliatesShowCollectionListForSaveAction affiliatesShowCollectionListForSaveAction = affiliatesMenuItemAction.getAffiliatesShowCollectionListForSaveAction();
        if (affiliatesShowCollectionListForSaveAction != null) {
            interfaceC1248d6.mo3800a(affiliatesShowCollectionListForSaveAction);
        }
        return Unit.f159932a;
    }
}
