package kotlin;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import db3.C21574e;
import fk1.C27413q0;
import gb3.C29275d;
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
import lk1.C44156b;
import lk1.InterfaceC44157c;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import nd3.EGDSToolBarActionItem;
import nd3.EGDSToolBarAttributes;
import nd3.EGDSToolBarNavigationItem;
import nd3.EnumC54971t;
import nd3.EnumC54975x;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import p307i2.C33519j;
import p307i2.C33529t;
import p378kc.AffiliateButton;
import p378kc.AffiliatesButtonAction;
import p378kc.AffiliatesCloseAction;
import p378kc.AffiliatesShareLinkAction;
import p378kc.AffiliatesTravelerCommonHeader;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import rz2.C66903q;
import tz2.AbstractC74583o;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uk1.C75879b;

/* compiled from: AffiliatesTravelerShopToolBar.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a!\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\t\u0010\n\u001a3\u0010\u0011\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a)\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lkc/qt;", "shopHeader", "", "affiliateShopName", "Landroidx/compose/ui/Modifier;", "modifier", "", "l", "(Lkc/qt;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "g", "(Lkc/qt;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lkc/mm;", "shareAction", "Ltz2/v;", "tracking", "Landroid/content/Context;", "context", "q", "(Lkc/mm;Ltz2/v;Ljava/lang/String;Landroid/content/Context;)V", "Lkc/c4;", DialogElement.JSON_PROPERTY_CLOSE_ACTION, "p", "(Lkc/c4;Ltz2/v;Landroid/content/Context;)V", "", "o", "(Landroid/content/Context;)Z", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jj1.w7 */
/* loaded from: classes18.dex */
public final class C36966w7 {
    /* renamed from: g */
    public static final void m110455g(@NotNull final AffiliatesTravelerCommonHeader shopHeader, final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(shopHeader, "shopHeader");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1427524988);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(shopHeader) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1427524988, i16, -1, "com.eg.shareduicomponents.affiliate.AffiliateTravelerShopToolBar (AffiliatesTravelerShopToolBar.kt:86)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            AffiliateButton affiliateButton = shopHeader.getShareButton().getAffiliateButton();
            AffiliateButton affiliateButton2 = shopHeader.getDismissButton().getAffiliateButton();
            final AffiliatesCloseAction affiliatesCloseAction = affiliateButton2.getAction().getAffiliatesButtonAction().getAffiliatesCloseAction();
            final AffiliatesShareLinkAction affiliatesShareLinkAction = affiliateButton.getAction().getAffiliatesButtonAction().getAffiliatesShareLinkAction();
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
            Integer numValueOf = Integer.valueOf(C18515R.drawable.icon__share);
            String accessibility = affiliateButton.getButton().getEgdsButton().getAccessibility();
            interfaceC3048aMo12172C.mo12271u(361847996);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(affiliatesShareLinkAction) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | ((i16 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(context);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: jj1.s7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C36966w7.m110456h(affiliatesShareLinkAction, interfaceC74590vM234673a, str, context);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSToolBarActionItem eGDSToolBarActionItem = new EGDSToolBarActionItem(null, numValueOf, null, accessibility, null, false, (Function0) objMo12199O, 53, null);
            BoxKt.m7200a(C2043r1.m7573h(C2043r1.m7574i(C1882e.m6778d(companion, C21574e.f74567a.m63399a(interfaceC3048aMo12172C, C21574e.f74568b).m11277c(), null, 2, null), C18518c.f60317a.m48493w5(interfaceC3048aMo12172C, C18518c.f60318b)), 0.0f, 1, null), interfaceC3048aMo12172C, 0);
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
            String accessibility2 = affiliateButton2.getButton().getEgdsButton().getAccessibility();
            if (accessibility2 == null) {
                accessibility2 = "";
            }
            String str2 = accessibility2;
            interfaceC3048aMo12172C.mo12271u(-1171067840);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(affiliatesCloseAction) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | interfaceC3048aMo12172C.mo12203Q(context);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: jj1.t7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C36966w7.m110457i(affiliatesCloseAction, interfaceC74590vM234673a, context);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C29275d.m87111b(new EGDSToolBarAttributes(enumC54975x, new EGDSToolBarNavigationItem(enumC54971t, null, false, str2, (Function0) objMo12199O2, 6, null), null, C41062e.m123518e(eGDSToolBarActionItem), 4, null), C3519q2.m15206a(companion, "toolBar"), null, interfaceC3048aMo12172C, 48, 4);
            interfaceC3048aMo12172C.mo12271u(-1171057854);
            if (str != null) {
                AbstractC52073a.d dVar = new AbstractC52073a.d(EnumC52076d.f208149f, null, C33519j.INSTANCE.m99525a(), null, 10, null);
                Modifier modifierMo7508d = c2024l.mo7508d(C3519q2.m15206a(companion, "creatorShopTitle"), companion2.m12802e());
                interfaceC3048aMo12172C.mo12271u(-1171043311);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: jj1.u7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C36966w7.m110458j((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18465v0.m46468a(str, dVar, C77028m.m241498f(modifierMo7508d, false, (Function1) objMo12199O3, 1, null), C33529t.INSTANCE.m99604b(), 2, null, interfaceC3048aMo12172C, ((i16 >> 3) & 14) | 27648 | (AbstractC52073a.d.f208128f << 3), 32);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.v7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36966w7.m110459k(shopHeader, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m110456h(AffiliatesShareLinkAction affiliatesShareLinkAction, InterfaceC74590v interfaceC74590v, String str, Context context) {
        m110465q(affiliatesShareLinkAction, interfaceC74590v, str, context);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m110457i(AffiliatesCloseAction affiliatesCloseAction, InterfaceC74590v interfaceC74590v, Context context) {
        m110464p(affiliatesCloseAction, interfaceC74590v, context);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m110458j(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m110459k(AffiliatesTravelerCommonHeader affiliatesTravelerCommonHeader, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110455g(affiliatesTravelerCommonHeader, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m110460l(@NotNull AffiliatesTravelerCommonHeader shopHeader, @NotNull String affiliateShopName, @NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final AffiliatesTravelerCommonHeader affiliatesTravelerCommonHeader;
        final String str;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(shopHeader, "shopHeader");
        Intrinsics.checkNotNullParameter(affiliateShopName, "affiliateShopName");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1715565711);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(shopHeader) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(affiliateShopName) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            affiliatesTravelerCommonHeader = shopHeader;
            str = affiliateShopName;
            modifier2 = modifier;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1715565711, i15, -1, "com.eg.shareduicomponents.affiliate.AffiliatesShopHeader (AffiliatesTravelerShopToolBar.kt:55)");
            }
            final InterfaceC44157c interfaceC44157c = (InterfaceC44157c) interfaceC3048aMo12172C.mo12231e(C44156b.m138993c());
            final AbstractC74583o abstractC74583o = (AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M());
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            final AffiliatesCloseAction affiliatesCloseAction = shopHeader.getDismissButton().getAffiliateButton().getAction().getAffiliatesButtonAction().getAffiliatesCloseAction();
            interfaceC3048aMo12172C.mo12271u(850300240);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(abstractC74583o) | interfaceC3048aMo12172C.mo12203Q(context) | interfaceC3048aMo12172C.mo12203Q(interfaceC44157c) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | interfaceC3048aMo12172C.mo12203Q(affiliatesCloseAction);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: jj1.q7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C36966w7.m110461m(abstractC74583o, context, interfaceC44157c, interfaceC74590vM234673a, affiliatesCloseAction, (AffiliatesButtonAction) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i16 = ((i15 >> 6) & 14) | 48;
            int i17 = i15 << 6;
            affiliatesTravelerCommonHeader = shopHeader;
            str = affiliateShopName;
            modifier2 = modifier;
            C27413q0.m81638t(modifier2, "Travel Shop", affiliatesTravelerCommonHeader, str, null, (Function1) objMo12199O, interfaceC3048aMo12172C, i16 | (i17 & 896) | (i17 & 7168), 16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.r7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36966w7.m110462n(affiliatesTravelerCommonHeader, str, modifier2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m110461m(AbstractC74583o abstractC74583o, Context context, InterfaceC44157c interfaceC44157c, InterfaceC74590v interfaceC74590v, AffiliatesCloseAction affiliatesCloseAction, AffiliatesButtonAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!C36721b2.m109735a(abstractC74583o) || m110463o(context)) {
            m110464p(affiliatesCloseAction, interfaceC74590v, context);
        } else {
            interfaceC44157c.showSurvey(context, "SV_8BNcLWJGf9JVr9Q", "SI_1NugO6a8hFkh6TQ");
            C36761e6.m110138p0(context, true);
            C75879b.m237800g(interfaceC74590v);
        }
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m110462n(AffiliatesTravelerCommonHeader affiliatesTravelerCommonHeader, String str, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110460l(affiliatesTravelerCommonHeader, str, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final boolean m110463o(Context context) {
        return context.getSharedPreferences("affiliates_shared_pref", 0).getBoolean("affiliates_survey_pref", false);
    }

    /* renamed from: p */
    public static final void m110464p(AffiliatesCloseAction affiliatesCloseAction, @NotNull InterfaceC74590v tracking, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(context, "context");
        if (affiliatesCloseAction != null) {
            C75879b.m237760U1(tracking, affiliatesCloseAction, "Travel Shop");
        }
        ((Activity) context).finish();
    }

    /* renamed from: q */
    public static final void m110465q(AffiliatesShareLinkAction affiliatesShareLinkAction, @NotNull InterfaceC74590v tracking, String str, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(context, "context");
        if (affiliatesShareLinkAction != null) {
            C75879b.m237779a2(tracking, affiliatesShareLinkAction, "Travel Shop");
        }
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        if (affiliatesShareLinkAction != null) {
            intent.putExtra("android.intent.extra.TEXT", affiliatesShareLinkAction.getUrl());
        }
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TITLE", str);
        intent.setFlags(268435456);
        C0149a.startActivity(context, Intent.createChooser(intent, null), null);
    }
}
