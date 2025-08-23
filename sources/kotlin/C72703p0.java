package kotlin;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Insets;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.C3274k;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21574e;
import gb3.C29275d;
import kotlin.C20502s;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import nd3.EGDSToolBarActionItem;
import nd3.EGDSToolBarAttributes;
import nd3.EGDSToolBarNavigationItem;
import nd3.EnumC54971t;
import nd3.EnumC54975x;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import p237fc.AffiliatesGetTravelerShopsSuccessResponse;
import p237fc.ViewMoreShopsNavigationButton;
import p307i2.C33519j;
import p307i2.C33529t;
import p378kc.AffiliatesCloseAction;
import p378kc.AffiliatesShareLinkAction;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import rz2.C66903q;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uk1.C75879b;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: AffiliatesViewMoreShopsToolBar.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a-\u0010\u0007\u001a\u00020\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a-\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\n\u0010\b\u001a)\u0010\u000f\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a)\u0010\u0011\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"", "title", "Lfc/q0$f;", "shareButton", "Lfc/q0$b;", "dismissButton", "", "k", "(Ljava/lang/String;Lfc/q0$f;Lfc/q0$b;Landroidx/compose/runtime/a;I)V", "pageTitle", "r", "Landroid/content/Context;", "context", "Ltz2/v;", "tracking", "y", "(Lfc/q0$f;Landroid/content/Context;Ltz2/v;)V", "x", "(Lfc/q0$b;Landroid/content/Context;Ltz2/v;)V", "Landroid/view/WindowInsets;", "insets", "", "w", "(Landroid/view/WindowInsets;)I", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tj1.p0 */
/* loaded from: classes18.dex */
public final class C72703p0 {
    /* renamed from: k */
    public static final void m228975k(final String str, final AffiliatesGetTravelerShopsSuccessResponse.ShareButton shareButton, final AffiliatesGetTravelerShopsSuccessResponse.DismissButton dismissButton, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Window window;
        View decorView;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-631673385);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(shareButton) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(dismissButton) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-631673385, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateTraveler.affiliateViewMoreShops.AffiliateViewMoreShopsNavButtons (AffiliatesViewMoreShopsToolBar.kt:75)");
            }
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            Activity activity = context instanceof Activity ? (Activity) context : null;
            WindowInsets rootWindowInsets = (activity == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null) ? null : decorView.getRootWindowInsets();
            interfaceC3048aMo12172C.mo12271u(2145622165);
            C42759h c42759hM134760k = rootWindowInsets == null ? null : C42759h.m134760k(C20502s.m59796c(m228987w(rootWindowInsets), (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g()), interfaceC3048aMo12172C, 0, 0));
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(2145621768);
            float fM48493w5 = c42759hM134760k == null ? C18518c.f60317a.m48493w5(interfaceC3048aMo12172C, C18518c.f60318b) : c42759hM134760k.m134769v();
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM13892a = C3274k.m13892a(C1998d1.m7352o(C3519q2.m15206a(companion, "affiliates_view_more_shops_nav_button_box"), 0.0f, fM48493w5, 0.0f, 0.0f, 13, null), 1.0f);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM13892a);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            float f14 = 17;
            Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7573h(C1882e.m6778d(C3519q2.m15206a(companion, "affiliates_view_more_shops_nav_button_box_row"), Color.INSTANCE.m13137g(), null, 2, null), 0.0f, 1, null), C42759h.m134762p(f14), C42759h.m134762p(7), C42759h.m134762p(f14), 0.0f, 8, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7424e(), companion2.m12806i(), interfaceC3048aMo12172C, 54);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            EnumC82438h enumC82438h = EnumC82438h.f340255i;
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Secondary(enumC82438h), new AbstractC82436f.IconOnly(C18515R.drawable.icon__close, null, 2, null), null, false, false, false, null, 124, null);
            interfaceC3048aMo12172C.mo12271u(2025099342);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(dismissButton) | interfaceC3048aMo12172C.mo12203Q(context) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: tj1.j0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C72703p0.m228977m(dismissButton, context, interfaceC74590vM234673a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(companion, "affiliatesViewMoreShopsCloseNavButton");
            interfaceC3048aMo12172C.mo12271u(2025106126);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(dismissButton);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: tj1.k0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C72703p0.m228978n(dismissButton, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, function0, C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O2, 1, null), null, interfaceC3048aMo12172C, 0, 8);
            String str2 = str == null ? "" : str;
            AbstractC52073a.d dVar = new AbstractC52073a.d(EnumC52076d.f208149f, EnumC52075c.f208141l, C33519j.INSTANCE.m99525a(), null, 8, null);
            Modifier modifierM15206a2 = C3519q2.m15206a(companion, "affiliatesViewMoreShopsNavButtonTitle");
            interfaceC3048aMo12172C.mo12271u(2025128328);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion4 = InterfaceC3048a.INSTANCE;
            if (objMo12199O3 == companion4.m12453a()) {
                objMo12199O3 = new Function1() { // from class: tj1.l0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C72703p0.m228979o((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(str2, dVar, C77028m.m241498f(modifierM15206a2, false, (Function1) objMo12199O3, 1, null), C33529t.INSTANCE.m99604b(), 2, null, interfaceC3048aMo12172C, (AbstractC52073a.d.f208128f << 3) | 27648, 32);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            EGDSButtonAttributes eGDSButtonAttributes2 = new EGDSButtonAttributes(new AbstractC82441k.Secondary(enumC82438h), new AbstractC82436f.IconOnly(C18515R.drawable.icon__share, null, 2, null), null, false, false, false, null, 124, null);
            interfaceC3048aMo12172C.mo12271u(2025142956);
            boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(shareButton) | interfaceC3048aMo12172C.mo12203Q(context) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O4 == companion4.m12453a()) {
                objMo12199O4 = new Function0() { // from class: tj1.m0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C72703p0.m228980p(shareButton, context, interfaceC74590vM234673a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            Function0 function02 = (Function0) objMo12199O4;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a3 = C3519q2.m15206a(companion, "affiliatesViewMoreShopsShareNavButton");
            interfaceC3048aMo12172C.mo12271u(2025149676);
            boolean zMo12203Q4 = interfaceC3048aMo12172C.mo12203Q(shareButton);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q4 || objMo12199O5 == companion4.m12453a()) {
                objMo12199O5 = new Function1() { // from class: tj1.n0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C72703p0.m228976l(shareButton, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes2, function02, C77028m.m241498f(modifierM15206a3, false, (Function1) objMo12199O5, 1, null), null, interfaceC3048aMo12172C, 0, 8);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tj1.o0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C72703p0.m228981q(str, shareButton, dismissButton, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m228976l(AffiliatesGetTravelerShopsSuccessResponse.ShareButton shareButton, InterfaceC77038w semantics) {
        String description;
        ViewMoreShopsNavigationButton viewMoreShopsNavigationButton;
        ViewMoreShopsNavigationButton.Button button;
        ViewMoreShopsNavigationButton.Icon icon;
        Icon icon2;
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (shareButton == null || (viewMoreShopsNavigationButton = shareButton.getViewMoreShopsNavigationButton()) == null || (button = viewMoreShopsNavigationButton.getButton()) == null || (icon = button.getIcon()) == null || (icon2 = icon.getIcon()) == null || (description = icon2.getDescription()) == null) {
            description = "";
        }
        C77035t.m241632d0(semantics, description);
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m228977m(AffiliatesGetTravelerShopsSuccessResponse.DismissButton dismissButton, Context context, InterfaceC74590v interfaceC74590v) {
        m228988x(dismissButton, context, interfaceC74590v);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m228978n(AffiliatesGetTravelerShopsSuccessResponse.DismissButton dismissButton, InterfaceC77038w semantics) {
        String description;
        ViewMoreShopsNavigationButton viewMoreShopsNavigationButton;
        ViewMoreShopsNavigationButton.Button button;
        ViewMoreShopsNavigationButton.Icon icon;
        Icon icon2;
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (dismissButton == null || (viewMoreShopsNavigationButton = dismissButton.getViewMoreShopsNavigationButton()) == null || (button = viewMoreShopsNavigationButton.getButton()) == null || (icon = button.getIcon()) == null || (icon2 = icon.getIcon()) == null || (description = icon2.getDescription()) == null) {
            description = "";
        }
        C77035t.m241632d0(semantics, description);
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m228979o(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m228980p(AffiliatesGetTravelerShopsSuccessResponse.ShareButton shareButton, Context context, InterfaceC74590v interfaceC74590v) {
        m228989y(shareButton, context, interfaceC74590v);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m228981q(String str, AffiliatesGetTravelerShopsSuccessResponse.ShareButton shareButton, AffiliatesGetTravelerShopsSuccessResponse.DismissButton dismissButton, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m228975k(str, shareButton, dismissButton, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m228982r(final String str, final AffiliatesGetTravelerShopsSuccessResponse.ShareButton shareButton, final AffiliatesGetTravelerShopsSuccessResponse.DismissButton dismissButton, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        ViewMoreShopsNavigationButton viewMoreShopsNavigationButton;
        ViewMoreShopsNavigationButton.Button button;
        ViewMoreShopsNavigationButton.Icon icon;
        Icon icon2;
        String description;
        Window window;
        View decorView;
        ViewMoreShopsNavigationButton viewMoreShopsNavigationButton2;
        ViewMoreShopsNavigationButton.Button button2;
        ViewMoreShopsNavigationButton.Icon icon3;
        Icon icon4;
        String description2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1794321268);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(shareButton) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(dismissButton) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1794321268, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateTraveler.affiliateViewMoreShops.AffiliateViewMoreShopsToolBar (AffiliatesViewMoreShopsToolBar.kt:151)");
            }
            String str2 = (dismissButton == null || (viewMoreShopsNavigationButton2 = dismissButton.getViewMoreShopsNavigationButton()) == null || (button2 = viewMoreShopsNavigationButton2.getButton()) == null || (icon3 = button2.getIcon()) == null || (icon4 = icon3.getIcon()) == null || (description2 = icon4.getDescription()) == null) ? "" : description2;
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            Activity activity = context instanceof Activity ? (Activity) context : null;
            WindowInsets rootWindowInsets = (activity == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null) ? null : decorView.getRootWindowInsets();
            interfaceC3048aMo12172C.mo12271u(-1837196020);
            C42759h c42759hM134760k = rootWindowInsets == null ? null : C42759h.m134760k(C20502s.m59796c(m228987w(rootWindowInsets), (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g()), interfaceC3048aMo12172C, 0, 0));
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1837196417);
            float fM48493w5 = c42759hM134760k == null ? C18518c.f60317a.m48493w5(interfaceC3048aMo12172C, C18518c.f60318b) : c42759hM134760k.m134769v();
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion = Modifier.INSTANCE;
            C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            BoxKt.m7200a(C3519q2.m15206a(C2043r1.m7573h(C2043r1.m7574i(C1882e.m6778d(companion, C21574e.f74567a.m63399a(interfaceC3048aMo12172C, C21574e.f74568b).m11277c(), null, 2, null), fM48493w5), 0.0f, 1, null), "affiliates_view_more_shops_toolbar_box"), interfaceC3048aMo12172C, 0);
            Integer numValueOf = Integer.valueOf(C18515R.drawable.icon__share);
            String str3 = (shareButton == null || (viewMoreShopsNavigationButton = shareButton.getViewMoreShopsNavigationButton()) == null || (button = viewMoreShopsNavigationButton.getButton()) == null || (icon = button.getIcon()) == null || (icon2 = icon.getIcon()) == null || (description = icon2.getDescription()) == null) ? "" : description;
            interfaceC3048aMo12172C.mo12271u(420663712);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(shareButton) | interfaceC3048aMo12172C.mo12203Q(context) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: tj1.f0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C72703p0.m228983s(shareButton, context, interfaceC74590vM234673a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSToolBarActionItem eGDSToolBarActionItem = new EGDSToolBarActionItem(null, numValueOf, null, str3, null, false, (Function0) objMo12199O, 53, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            EnumC54975x enumC54975x = EnumC54975x.f217496e;
            EnumC54971t enumC54971t = EnumC54971t.f217476f;
            interfaceC3048aMo12172C.mo12271u(612036569);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(dismissButton) | interfaceC3048aMo12172C.mo12203Q(context) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: tj1.g0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C72703p0.m228984t(dismissButton, context, interfaceC74590vM234673a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C29275d.m87111b(new EGDSToolBarAttributes(enumC54975x, new EGDSToolBarNavigationItem(enumC54971t, null, false, str2, (Function0) objMo12199O2, 6, null), null, C41062e.m123518e(eGDSToolBarActionItem), 4, null), C1882e.m6778d(C3519q2.m15206a(companion, "affiliatesViewMoreShopsToolBar"), Color.INSTANCE.m13137g(), null, 2, null), null, interfaceC3048aMo12172C, 48, 4);
            String str4 = str == null ? "" : str;
            AbstractC52073a.d dVar = new AbstractC52073a.d(EnumC52076d.f208149f, null, C33519j.INSTANCE.m99525a(), null, 10, null);
            Modifier modifierMo7508d = c2024l.mo7508d(C3519q2.m15206a(companion, "affiliatesViewMoreShopsToolBarTitle"), companion2.m12802e());
            interfaceC3048aMo12172C.mo12271u(612062303);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: tj1.h0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C72703p0.m228985u((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(str4, dVar, C77028m.m241498f(modifierMo7508d, false, (Function1) objMo12199O3, 1, null), C33529t.INSTANCE.m99604b(), 2, null, interfaceC3048aMo12172C, (AbstractC52073a.d.f208128f << 3) | 27648, 32);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12244l();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tj1.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C72703p0.m228986v(str, shareButton, dismissButton, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m228983s(AffiliatesGetTravelerShopsSuccessResponse.ShareButton shareButton, Context context, InterfaceC74590v interfaceC74590v) {
        m228989y(shareButton, context, interfaceC74590v);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m228984t(AffiliatesGetTravelerShopsSuccessResponse.DismissButton dismissButton, Context context, InterfaceC74590v interfaceC74590v) {
        m228988x(dismissButton, context, interfaceC74590v);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m228985u(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m228986v(String str, AffiliatesGetTravelerShopsSuccessResponse.ShareButton shareButton, AffiliatesGetTravelerShopsSuccessResponse.DismissButton dismissButton, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m228982r(str, shareButton, dismissButton, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final int m228987w(@NotNull WindowInsets insets) {
        Intrinsics.checkNotNullParameter(insets, "insets");
        if (Build.VERSION.SDK_INT < 30) {
            return insets.getSystemWindowInsetTop();
        }
        Insets insets2 = insets.getInsets(WindowInsets.Type.systemBars());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        return insets2.top;
    }

    /* renamed from: x */
    public static final void m228988x(AffiliatesGetTravelerShopsSuccessResponse.DismissButton dismissButton, Context context, InterfaceC74590v interfaceC74590v) {
        ViewMoreShopsNavigationButton viewMoreShopsNavigationButton;
        ViewMoreShopsNavigationButton.Action action;
        AffiliatesCloseAction affiliatesCloseAction;
        if (dismissButton != null && (viewMoreShopsNavigationButton = dismissButton.getViewMoreShopsNavigationButton()) != null && (action = viewMoreShopsNavigationButton.getAction()) != null && (affiliatesCloseAction = action.getAffiliatesCloseAction()) != null) {
            C75879b.m237808i(interfaceC74590v, affiliatesCloseAction, "Explore Travel Shops");
        }
        Intrinsics.m123813h(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).finish();
    }

    /* renamed from: y */
    public static final void m228989y(AffiliatesGetTravelerShopsSuccessResponse.ShareButton shareButton, Context context, InterfaceC74590v interfaceC74590v) {
        if (shareButton != null) {
            AffiliatesShareLinkAction affiliatesShareLinkAction = shareButton.getViewMoreShopsNavigationButton().getAction().getAffiliatesShareLinkAction();
            if (affiliatesShareLinkAction != null) {
                C75879b.m237820l(interfaceC74590v, affiliatesShareLinkAction, "Explore Travel Shops");
            }
            AffiliatesShareLinkAction affiliatesShareLinkAction2 = shareButton.getViewMoreShopsNavigationButton().getAction().getAffiliatesShareLinkAction();
            String url = affiliatesShareLinkAction2 != null ? affiliatesShareLinkAction2.getUrl() : null;
            Intent intent = new Intent();
            intent.setAction("android.intent.action.SEND");
            if (url != null) {
                intent.putExtra("android.intent.extra.TEXT", url);
            }
            intent.setType("text/plain");
            intent.putExtra("android.intent.extra.TITLE", url);
            intent.setFlags(268435456);
            C0149a.startActivity(context, Intent.createChooser(intent, null), null);
        }
    }
}
