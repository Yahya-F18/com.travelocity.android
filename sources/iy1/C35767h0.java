package iy1;

import android.content.Context;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsStandardLink;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ky1.C42378a;
import org.jetbrains.annotations.NotNull;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qr1.C62963h;
import rz2.C66903q;
import s72.C68042r;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.InterfaceC74571c;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: TravelShopLink.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lge/x7;", "bottomLink", "Landroidx/compose/ui/Modifier;", "modifier", "", "e", "(Lge/x7;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: iy1.h0 */
/* loaded from: classes18.dex */
public final class C35767h0 {
    /* renamed from: e */
    public static final void m106977e(final EgdsStandardLink egdsStandardLink, @NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final EgdsStandardLink egdsStandardLink2;
        final Modifier modifier2;
        InterfaceC3048a interfaceC3048a2;
        final InterfaceC74590v interfaceC74590v;
        Object obj;
        final UiLinkAction.Analytics analytics;
        final Context context;
        final String str;
        EgdsStandardLink.LinkIcon linkIcon;
        Icon icon;
        EgdsStandardLink.LinkAction linkAction;
        UiLinkAction uiLinkAction;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1196842982);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(egdsStandardLink) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            egdsStandardLink2 = egdsStandardLink;
            modifier2 = modifier;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1196842982, i15, -1, "com.eg.shareduicomponents.destination.collections.entrypoint.TravelShopLink (TravelShopLink.kt:26)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            UiLinkAction.Analytics analytics2 = (egdsStandardLink == null || (linkAction = egdsStandardLink.getLinkAction()) == null || (uiLinkAction = linkAction.getUiLinkAction()) == null) ? null : uiLinkAction.getAnalytics();
            String token = (egdsStandardLink == null || (linkIcon = egdsStandardLink.getLinkIcon()) == null || (icon = linkIcon.getIcon()) == null) ? null : icon.getToken();
            interfaceC3048aMo12172C.mo12271u(-231947149);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, token, interfaceC3048aMo12172C, 0, 0);
            interfaceC3048aMo12172C.mo12262r();
            Context context2 = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            String pointOfSaleUrl = ((InterfaceC74571c) interfaceC3048aMo12172C.mo12231e(C66903q.m209710I())).getPointOfSaleUrl();
            AbstractC72106j dVar = numM195972m != null ? new AbstractC72106j.d(egdsStandardLink.getText(), EnumC72105i.f289076g, false, false, numM195972m.intValue(), null, 44, null) : egdsStandardLink != null ? new AbstractC72106j.c(egdsStandardLink.getText(), EnumC72105i.f289076g, false, false, 0.0f, 0, null, 124, null) : null;
            C2008g.e eVarM7426g = C2008g.f10113a.m7426g();
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 6);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(1603805421);
            if (dVar != null) {
                Modifier modifierM7352o = C1998d1.m7352o(modifier, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null);
                modifier2 = modifier;
                interfaceC3048aMo12172C.mo12271u(1603812670);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(egdsStandardLink);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: iy1.d0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return C35767h0.m106979g(egdsStandardLink, (InterfaceC77038w) obj2);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM241498f = C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O, 1, null);
                interfaceC3048aMo12172C.mo12271u(1603818872);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(egdsStandardLink) | interfaceC3048aMo12172C.mo12203Q(context2) | interfaceC3048aMo12172C.mo12268t(pointOfSaleUrl) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(analytics2);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    interfaceC74590v = tracking;
                    analytics = analytics2;
                    context = context2;
                    str = pointOfSaleUrl;
                    obj = new Function0() { // from class: iy1.e0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C35767h0.m106980h(egdsStandardLink, interfaceC74590v, analytics, context, str);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(obj);
                } else {
                    interfaceC74590v = tracking;
                    obj = objMo12199O2;
                    analytics = analytics2;
                    context = context2;
                    str = pointOfSaleUrl;
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM8471d = C2258n.m8471d(modifierM241498f, false, null, null, (Function0) obj, 7, null);
                interfaceC3048aMo12172C.mo12271u(1603828708);
                boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(egdsStandardLink) | interfaceC3048aMo12172C.mo12203Q(context) | interfaceC3048aMo12172C.mo12268t(str) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | interfaceC3048aMo12172C.mo12203Q(analytics);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    Function0 function0 = new Function0() { // from class: iy1.f0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C35767h0.m106981i(egdsStandardLink, interfaceC74590v, analytics, context, str);
                        }
                    };
                    egdsStandardLink2 = egdsStandardLink;
                    interfaceC3048aMo12172C.mo12187I(function0);
                    objMo12199O3 = function0;
                } else {
                    egdsStandardLink2 = egdsStandardLink;
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18409b0.m45711a(dVar, modifierM8471d, (Function0) objMo12199O3, false, interfaceC3048a2, AbstractC72106j.f289082j, 8);
            } else {
                egdsStandardLink2 = egdsStandardLink;
                modifier2 = modifier;
                interfaceC3048a2 = interfaceC3048aMo12172C;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: iy1.g0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C35767h0.m106978f(egdsStandardLink2, modifier2, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m106978f(EgdsStandardLink egdsStandardLink, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m106977e(egdsStandardLink, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m106979g(EgdsStandardLink egdsStandardLink, InterfaceC77038w semantics) {
        EgdsStandardLink.LinkAction linkAction;
        UiLinkAction uiLinkAction;
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = (egdsStandardLink == null || (linkAction = egdsStandardLink.getLinkAction()) == null || (uiLinkAction = linkAction.getUiLinkAction()) == null) ? null : uiLinkAction.getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(semantics, accessibility);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m106980h(EgdsStandardLink egdsStandardLink, InterfaceC74590v interfaceC74590v, UiLinkAction.Analytics analytics, Context context, String str) {
        EgdsStandardLink.LinkAction linkAction;
        UiLinkAction uiLinkAction;
        UiLinkAction.Resource resource;
        Uri uri;
        if (egdsStandardLink != null && (linkAction = egdsStandardLink.getLinkAction()) != null && (uiLinkAction = linkAction.getUiLinkAction()) != null && (resource = uiLinkAction.getResource()) != null && (uri = resource.getUri()) != null) {
            C42378a.m133489a(context, str, uri.getValue());
        }
        C68042r.m213549l(interfaceC74590v, analytics != null ? analytics.getClientSideAnalytics() : null);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m106981i(EgdsStandardLink egdsStandardLink, InterfaceC74590v interfaceC74590v, UiLinkAction.Analytics analytics, Context context, String str) {
        EgdsStandardLink.LinkAction linkAction;
        UiLinkAction uiLinkAction;
        UiLinkAction.Resource resource;
        Uri uri;
        if (egdsStandardLink != null && (linkAction = egdsStandardLink.getLinkAction()) != null && (uiLinkAction = linkAction.getUiLinkAction()) != null && (resource = uiLinkAction.getResource()) != null && (uri = resource.getUri()) != null) {
            C42378a.m133489a(context, str, uri.getValue());
        }
        C68042r.m213549l(interfaceC74590v, analytics != null ? analytics.getClientSideAnalytics() : null);
        return Unit.f159932a;
    }
}
