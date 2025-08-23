package tv1;

import ac.AffiliatesCuratedTripMapFragment;
import ac.AffiliatesCuratedTripSuccessResponseFragment;
import ac.AffiliatesNavigationBarFragments;
import ac.AffiliatesOpenMapAction;
import android.content.Context;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2012h;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3323l;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd2.AbstractC7918j1;
import cd2.CardLinkData;
import cd2.Resource;
import coil.compose.AsyncImagePainter;
import coil.compose.C8510i;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.android.maps.api.configuration.EGMapConfiguration;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsButton;
import java.util.Iterator;
import java.util.List;
import ke.EgdsBasicMap;
import ke.EgdsDynamicMapConfig;
import ke.Image;
import kotlin.C36727b8;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C69881f;
import kotlin.C90443p0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ld3.C43635d;
import ld3.EnumC43634c;
import md0.on0;
import md0.sn0;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import n31.Identifiers;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p307i2.C33529t;
import p378kc.AffiliateButton;
import p378kc.AffiliatesCloseAction;
import p378kc.AffiliatesInteractionAnalyticEvent;
import p378kc.AffiliatesShareLinkAction;
import p396l2.C42759h;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import qr1.C62963h;
import re.EgdsButtonFragment;
import re.IconFragment;
import rz2.C66903q;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uk1.C75879b;
import yq1.C85920f0;

/* compiled from: CuratedTripsMap.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u00020\u00052\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\b\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\b\u0010\t\u001aM\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00022\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a'\u0010\u0014\u001a\u00020\u00052\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001aM\u0010\u001a\u001a\u00020\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00022\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0002H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a#\u0010\u001e\u001a\u00020\u00052\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00022\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001f\u001a5\u0010\"\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00022\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u0002H\u0007¢\u0006\u0004\b\"\u0010#\u001a\u0017\u0010%\u001a\u00020\n2\b\u0010\u0001\u001a\u0004\u0018\u00010$¢\u0006\u0004\b%\u0010&¨\u0006'"}, m122960d2 = {"Lac/o2;", "curatedTrip", "Ln0/i1;", "", "showFullMap", "", "r", "(Lac/o2;Ln0/i1;Landroidx/compose/runtime/a;I)V", "J", "(Ln0/i1;Lac/o2;Landroidx/compose/runtime/a;I)V", "Lke/n0;", "egdsMap", "Ltv1/w;", "isContentShow", "", "selectedFeatureId", "Lkotlin/Function0;", "onDismiss", "t", "(Lke/n0;Ln0/i1;Lac/o2;Ln0/i1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "w", "(Lac/o2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Ltz2/v;", "tracking", "Ltv1/x;", "openWebView", "D", "(Ln0/i1;Lac/o2;Ln0/i1;Ltz2/v;Ln0/i1;Landroidx/compose/runtime/a;I)V", "Lcd2/j1$e;", "listInteraction", "P", "(Ln0/i1;Lcd2/j1$e;)V", "Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "configuration", "H", "(Lke/n0;Ln0/i1;Ln0/i1;Landroidx/compose/runtime/a;I)V", "Lac/o2$m;", "O", "(Lac/o2$m;)Lke/n0;", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tv1.r */
/* loaded from: classes18.dex */
public final class C74219r {
    /* renamed from: A */
    public static final Unit m233879A(AffiliatesNavigationBarFragments.TrailingButton trailingButton, InterfaceC74590v interfaceC74590v, Context context) {
        String url;
        List<AffiliatesShareLinkAction.Analytic> listM118497a;
        AffiliatesShareLinkAction affiliatesShareLinkAction = trailingButton.getAction().getCuratedAffiliatesButtonAction().getAffiliatesShareLinkAction();
        if (affiliatesShareLinkAction != null && (listM118497a = affiliatesShareLinkAction.m118497a()) != null) {
            Iterator<T> it = listM118497a.iterator();
            while (it.hasNext()) {
                AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent = ((AffiliatesShareLinkAction.Analytic) it.next()).getAffiliatesInteractionAnalyticEvent();
                C75879b.m237789d0(interfaceC74590v, null, affiliatesInteractionAnalyticEvent != null ? affiliatesInteractionAnalyticEvent.getPayload() : null, 1, null);
            }
        }
        AffiliatesShareLinkAction affiliatesShareLinkAction2 = trailingButton.getAction().getCuratedAffiliatesButtonAction().getAffiliatesShareLinkAction();
        if (affiliatesShareLinkAction2 != null && (url = affiliatesShareLinkAction2.getUrl()) != null) {
            C90443p0.m218324L0(context, url);
        }
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m233880B(AffiliatesNavigationBarFragments.TrailingButton trailingButton, InterfaceC77038w semantics) {
        String description;
        Icon icon;
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        EgdsButton.Icon icon2 = trailingButton.getButton().getEgdsButton().getIcon();
        if (icon2 == null || (icon = icon2.getIcon()) == null || (description = icon.getDescription()) == null) {
            description = "";
        }
        C77035t.m241632d0(semantics, description);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m233881C(AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m233917w(affiliatesCuratedTripSuccessResponseFragment, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x028a  */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m233882D(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53449i1<tv1.SelectedItem> r30, final ac.AffiliatesCuratedTripSuccessResponseFragment r31, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53449i1<java.lang.String> r32, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74590v r33, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53449i1<tv1.WebViewHandler> r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36) {
        /*
            Method dump skipped, instructions count: 680
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tv1.C74219r.m233882D(n0.i1, ac.o2, n0.i1, tz2.v, n0.i1, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: E */
    public static final Unit m233883E(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12) {
        interfaceC53449i1.setValue(null);
        interfaceC53449i12.setValue(new SelectedItem(false, null, 2, null));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m233884F(Context context, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i12, AbstractC7918j1 interaction) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        C69881f.m218013f(interaction, context, null, interfaceC53449i1, interfaceC74590v, interfaceC53449i12, 4, null);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m233885G(InterfaceC53449i1 interfaceC53449i1, AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, InterfaceC53449i1 interfaceC53449i12, InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i13, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m233882D(interfaceC53449i1, affiliatesCuratedTripSuccessResponseFragment, interfaceC53449i12, interfaceC74590v, interfaceC53449i13, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m233886H(@NotNull final EgdsBasicMap egdsMap, @NotNull final InterfaceC53449i1<String> selectedFeatureId, @NotNull final InterfaceC53449i1<EGMapConfiguration> configuration, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(egdsMap, "egdsMap");
        Intrinsics.checkNotNullParameter(selectedFeatureId, "selectedFeatureId");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-541851767);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(egdsMap) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(selectedFeatureId) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(configuration) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-541851767, i15, -1, "com.eg.shareduicomponents.curatedtrips.maps.ShowMap (CuratedTripsMap.kt:377)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C85920f0.m269832x(C74223v.m233928g(egdsMap, false, 1, null), null, configuration.getValue(), null, false, false, selectedFeatureId.getValue(), null, null, false, null, null, null, null, null, interfaceC3048a2, 0, 0, 32698);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tv1.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74219r.m233887I(egdsMap, selectedFeatureId, configuration, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I */
    public static final Unit m233887I(EgdsBasicMap egdsBasicMap, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m233886H(egdsBasicMap, interfaceC53449i1, interfaceC53449i12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v12, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* renamed from: J */
    public static final void m233888J(@NotNull InterfaceC53449i1<Boolean> interfaceC53449i1, AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        AffiliatesCuratedTripSuccessResponseFragment.Summary summary;
        AffiliatesCuratedTripSuccessResponseFragment.MapLightModeImage mapLightModeImage;
        Image image;
        String strM120543g;
        String str;
        int i16;
        InterfaceC74590v interfaceC74590v;
        String str2;
        int i17;
        Modifier.Companion companion;
        C18518c c18518c;
        boolean z14;
        int i18;
        boolean z15;
        ?? M195972m;
        InterfaceC3048a interfaceC3048a2;
        AffiliatesCuratedTripSuccessResponseFragment.Summary summary2;
        AffiliatesCuratedTripSuccessResponseFragment.MapButton mapButton;
        AffiliatesCuratedTripSuccessResponseFragment.Button button;
        EgdsButtonFragment egdsButtonFragment;
        EgdsButtonFragment.Icon icon;
        IconFragment iconFragment;
        AffiliatesCuratedTripSuccessResponseFragment.Summary summary3;
        AffiliatesCuratedTripSuccessResponseFragment.MapDarkModeImage mapDarkModeImage;
        Image image2;
        final InterfaceC53449i1<Boolean> showFullMap = interfaceC53449i1;
        final AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment2 = affiliatesCuratedTripSuccessResponseFragment;
        Intrinsics.checkNotNullParameter(showFullMap, "showFullMap");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2125337120);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(showFullMap) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(affiliatesCuratedTripSuccessResponseFragment2) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2125337120, i15, -1, "com.eg.shareduicomponents.curatedtrips.maps.SmallMap (CuratedTripsMap.kt:89)");
            }
            EnumC43634c enumC43634cM137068a = C43635d.m137068a(interfaceC3048aMo12172C, 0);
            boolean z16 = (enumC43634cM137068a == EnumC43634c.f174739e || enumC43634cM137068a == EnumC43634c.f174738d) ? false : true;
            interfaceC3048aMo12172C.mo12271u(579431865);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = C53513x2.m167685f(Float.valueOf(1.0f), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            Modifier.Companion companion3 = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(579436585);
            long jM47790o5 = C2654u.m10476a(interfaceC3048aMo12172C, 0) ? C18516a.f60310a.m47790o5(interfaceC3048aMo12172C, C18516a.f60311b) : Color.INSTANCE.m13139i();
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM6778d = C1882e.m6778d(companion3, jM47790o5, null, 2, null);
            C18518c c18518c2 = C18518c.f60317a;
            int i19 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C3080h.m12843a(modifierM6778d, C2329e.m8720d(c18518c2.m48511z(interfaceC3048aMo12172C, i19))), "smallMapColumn");
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion4 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion4.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion5 = InterfaceC3377c.INSTANCE;
            int i24 = i15;
            Function0<InterfaceC3377c> function0M14357a = companion5.m14357a();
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
            boolean z17 = z16;
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion5.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion5.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion5.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion5.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier modifierThen = companion3.then(z17 ? C2043r1.m7574i(C2043r1.m7573h(companion3, 0.0f, 1, null), C42759h.m134762p(327)) : C2012h.m7454a(C2043r1.m7573h(companion3, 0.0f, 1, null), ((Number) interfaceC53449i12.getValue()).floatValue(), true));
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion4.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierThen);
            Function0<InterfaceC3377c> function0M14357a2 = companion5.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion5.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion5.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion5.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion5.m14362f());
            if (C2654u.m10476a(interfaceC3048aMo12172C, 0)) {
                if (affiliatesCuratedTripSuccessResponseFragment2 != null && (summary3 = affiliatesCuratedTripSuccessResponseFragment2.getSummary()) != null && (mapDarkModeImage = summary3.getMapDarkModeImage()) != null && (image2 = mapDarkModeImage.getImage()) != null) {
                    strM120543g = image2.m120543g();
                    str = strM120543g;
                }
                str = null;
            } else {
                if (affiliatesCuratedTripSuccessResponseFragment2 != null && (summary = affiliatesCuratedTripSuccessResponseFragment2.getSummary()) != null && (mapLightModeImage = summary.getMapLightModeImage()) != null && (image = mapLightModeImage.getImage()) != null) {
                    strM120543g = image.m120543g();
                    str = strM120543g;
                }
                str = null;
            }
            interfaceC3048aMo12172C.mo12271u(1295367705);
            if (str == null) {
                interfaceC74590v = interfaceC74590vM234673a;
                companion = companion3;
                c18518c = c18518c2;
                i18 = i19;
                i16 = i24;
                i17 = 4;
                z14 = true;
                str2 = null;
            } else {
                Modifier modifierM7571f = C2043r1.m7571f(companion3, 0.0f, 1, null);
                interfaceC3048aMo12172C.mo12271u(966801394);
                boolean zMo12203Q = ((i24 & 14) == 4) | interfaceC3048aMo12172C.mo12203Q(affiliatesCuratedTripSuccessResponseFragment2) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion2.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: tv1.i
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C74219r.m233890L(showFullMap, affiliatesCuratedTripSuccessResponseFragment2, interfaceC74590vM234673a);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM8471d = C2258n.m8471d(modifierM7571f, false, null, null, (Function0) objMo12199O2, 7, null);
                interfaceC3048aMo12172C.mo12271u(966811599);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion2.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: tv1.j
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C74219r.m233891M(interfaceC53449i12, (AsyncImagePainter.AbstractC8493c.Success) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                i16 = i24;
                interfaceC74590v = interfaceC74590vM234673a;
                str2 = null;
                i17 = 4;
                companion = companion3;
                c18518c = c18518c2;
                z14 = true;
                i18 = i19;
                C8510i.m34587a(str, null, modifierM8471d, null, null, null, null, (Function1) objMo12199O3, null, null, InterfaceC3323l.INSTANCE.m14103a(), 0.0f, null, 0, interfaceC3048aMo12172C, 12582960, 6, 15224);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            String token = (affiliatesCuratedTripSuccessResponseFragment == null || (summary2 = affiliatesCuratedTripSuccessResponseFragment.getSummary()) == null || (mapButton = summary2.getMapButton()) == null || (button = mapButton.getButton()) == null || (egdsButtonFragment = button.getEgdsButtonFragment()) == null || (icon = egdsButtonFragment.getIcon()) == null || (iconFragment = icon.getIconFragment()) == null) ? str2 : iconFragment.getToken();
            interfaceC3048aMo12172C.mo12271u(1622548752);
            if (token == null) {
                M195972m = str2;
                z15 = false;
            } else {
                z15 = false;
                M195972m = C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1622551717);
            if (M195972m == 0) {
                showFullMap = interfaceC53449i1;
                affiliatesCuratedTripSuccessResponseFragment2 = affiliatesCuratedTripSuccessResponseFragment;
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                int iIntValue = M195972m.intValue();
                String primary = affiliatesCuratedTripSuccessResponseFragment.getSummary().getMapButton().getButton().getEgdsButtonFragment().getPrimary();
                interfaceC3048aMo12172C.mo12271u(1622554648);
                if (primary == null) {
                    showFullMap = interfaceC53449i1;
                    affiliatesCuratedTripSuccessResponseFragment2 = affiliatesCuratedTripSuccessResponseFragment;
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                } else {
                    AbstractC72106j.b bVar = new AbstractC72106j.b(primary, EnumC72105i.f289076g, false, true, iIntValue, "");
                    Modifier modifierM7348k = C1998d1.m7348k(companion, C42759h.m134762p(c18518c.m48120B5(interfaceC3048aMo12172C, i18) + c18518c.m48469t5(interfaceC3048aMo12172C, i18)));
                    interfaceC3048aMo12172C.mo12271u(966850235);
                    boolean z18 = (i16 & 14) == i17 ? z14 : z15;
                    affiliatesCuratedTripSuccessResponseFragment2 = affiliatesCuratedTripSuccessResponseFragment;
                    final InterfaceC74590v interfaceC74590v2 = interfaceC74590v;
                    boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(affiliatesCuratedTripSuccessResponseFragment2) | z18 | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v2);
                    Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q2 || objMo12199O4 == companion2.m12453a()) {
                        showFullMap = interfaceC53449i1;
                        objMo12199O4 = new Function0() { // from class: tv1.k
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C74219r.m233889K(showFullMap, affiliatesCuratedTripSuccessResponseFragment2, interfaceC74590v2);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                    } else {
                        showFullMap = interfaceC53449i1;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C18409b0.m45711a(bVar, modifierM7348k, (Function0) objMo12199O4, false, interfaceC3048aMo12172C, AbstractC72106j.b.f289103l, 8);
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048a2.mo12262r();
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tv1.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74219r.m233892N(showFullMap, affiliatesCuratedTripSuccessResponseFragment2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: K */
    public static final Unit m233889K(InterfaceC53449i1 interfaceC53449i1, AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, InterfaceC74590v interfaceC74590v) {
        List<AffiliatesOpenMapAction.Analytic> listM1341a;
        interfaceC53449i1.setValue(Boolean.TRUE);
        AffiliatesOpenMapAction affiliatesOpenMapAction = affiliatesCuratedTripSuccessResponseFragment.getSummary().getMapButton().getAction().getCuratedAffiliatesButtonAction().getAffiliatesOpenMapAction();
        if (affiliatesOpenMapAction != null && (listM1341a = affiliatesOpenMapAction.m1341a()) != null) {
            Iterator<T> it = listM1341a.iterator();
            while (it.hasNext()) {
                C69881f.m218009b(((AffiliatesOpenMapAction.Analytic) it.next()).getAffiliatesAnalyticEvent().getPayload(), interfaceC74590v);
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m233890L(InterfaceC53449i1 interfaceC53449i1, AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, InterfaceC74590v interfaceC74590v) {
        AffiliatesCuratedTripSuccessResponseFragment.Summary summary;
        AffiliatesCuratedTripSuccessResponseFragment.MapAction mapAction;
        List<AffiliatesCuratedTripSuccessResponseFragment.Analytic> listM1690a;
        interfaceC53449i1.setValue(Boolean.TRUE);
        if (affiliatesCuratedTripSuccessResponseFragment != null && (summary = affiliatesCuratedTripSuccessResponseFragment.getSummary()) != null && (mapAction = summary.getMapAction()) != null && (listM1690a = mapAction.m1690a()) != null) {
            Iterator<T> it = listM1690a.iterator();
            while (it.hasNext()) {
                C75879b.m237773Z(interfaceC74590v, null, ((AffiliatesCuratedTripSuccessResponseFragment.Analytic) it.next()).getPayload(), 1, null);
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m233891M(InterfaceC53449i1 interfaceC53449i1, AsyncImagePainter.AbstractC8493c.Success state) {
        Intrinsics.checkNotNullParameter(state, "state");
        int intrinsicWidth = state.getResult().getDrawable().getIntrinsicWidth();
        int intrinsicHeight = state.getResult().getDrawable().getIntrinsicHeight();
        if (intrinsicWidth > 0 && intrinsicHeight > 0) {
            interfaceC53449i1.setValue(Float.valueOf(intrinsicWidth / intrinsicHeight));
        }
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m233892N(InterfaceC53449i1 interfaceC53449i1, AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m233888J(interfaceC53449i1, affiliatesCuratedTripSuccessResponseFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: O */
    public static final EgdsBasicMap m233893O(AffiliatesCuratedTripSuccessResponseFragment.Map map) {
        List<EgdsBasicMap.Marker> listM123527n;
        sn0 egdsMapProvider;
        AffiliatesCuratedTripMapFragment affiliatesCuratedTripMapFragment;
        AffiliatesCuratedTripMapFragment.Map map2;
        EgdsBasicMap egdsBasicMap;
        AffiliatesCuratedTripMapFragment affiliatesCuratedTripMapFragment2;
        AffiliatesCuratedTripMapFragment.Map map3;
        EgdsBasicMap egdsBasicMap2;
        EgdsBasicMap.Config config;
        EgdsDynamicMapConfig egdsDynamicMapConfig;
        AffiliatesCuratedTripMapFragment affiliatesCuratedTripMapFragment3;
        AffiliatesCuratedTripMapFragment.Map map4;
        EgdsBasicMap egdsBasicMap3;
        EgdsBasicMap.Config config2;
        EgdsDynamicMapConfig egdsDynamicMapConfig2;
        AffiliatesCuratedTripMapFragment affiliatesCuratedTripMapFragment4;
        AffiliatesCuratedTripMapFragment.Map map5;
        EgdsBasicMap egdsBasicMap4;
        EgdsBasicMap.Config config3;
        EgdsDynamicMapConfig egdsDynamicMapConfig3;
        AffiliatesCuratedTripMapFragment affiliatesCuratedTripMapFragment5;
        AffiliatesCuratedTripMapFragment.Map map6;
        EgdsBasicMap egdsBasicMap5;
        EgdsBasicMap.Config config4;
        EgdsDynamicMapConfig egdsDynamicMapConfig4;
        String accessToken;
        AffiliatesCuratedTripMapFragment affiliatesCuratedTripMapFragment6;
        AffiliatesCuratedTripMapFragment.Map map7;
        EgdsBasicMap egdsBasicMap6;
        AffiliatesCuratedTripMapFragment affiliatesCuratedTripMapFragment7;
        AffiliatesCuratedTripMapFragment.Map map8;
        EgdsBasicMap egdsBasicMap7;
        AffiliatesCuratedTripMapFragment affiliatesCuratedTripMapFragment8;
        AffiliatesCuratedTripMapFragment.Map map9;
        EgdsBasicMap egdsBasicMap8;
        AffiliatesCuratedTripMapFragment affiliatesCuratedTripMapFragment9;
        AffiliatesCuratedTripMapFragment.Map map10;
        EgdsBasicMap egdsBasicMap9;
        AffiliatesCuratedTripMapFragment affiliatesCuratedTripMapFragment10;
        AffiliatesCuratedTripMapFragment.Map map11;
        EgdsBasicMap egdsBasicMap10;
        AffiliatesCuratedTripMapFragment affiliatesCuratedTripMapFragment11;
        AffiliatesCuratedTripMapFragment.Map map12;
        EgdsBasicMap egdsBasicMap11;
        EgdsBasicMap.CenteredBoundsOptions centeredBoundsOptions = null;
        Integer zoom = (map == null || (affiliatesCuratedTripMapFragment11 = map.getAffiliatesCuratedTripMapFragment()) == null || (map12 = affiliatesCuratedTripMapFragment11.getMap()) == null || (egdsBasicMap11 = map12.getEgdsBasicMap()) == null) ? null : egdsBasicMap11.getZoom();
        EgdsBasicMap.Bounds bounds = (map == null || (affiliatesCuratedTripMapFragment10 = map.getAffiliatesCuratedTripMapFragment()) == null || (map11 = affiliatesCuratedTripMapFragment10.getMap()) == null || (egdsBasicMap10 = map11.getEgdsBasicMap()) == null) ? null : egdsBasicMap10.getBounds();
        EgdsBasicMap.Center center = (map == null || (affiliatesCuratedTripMapFragment9 = map.getAffiliatesCuratedTripMapFragment()) == null || (map10 = affiliatesCuratedTripMapFragment9.getMap()) == null || (egdsBasicMap9 = map10.getEgdsBasicMap()) == null) ? null : egdsBasicMap9.getCenter();
        String label = (map == null || (affiliatesCuratedTripMapFragment8 = map.getAffiliatesCuratedTripMapFragment()) == null || (map9 = affiliatesCuratedTripMapFragment8.getMap()) == null || (egdsBasicMap8 = map9.getEgdsBasicMap()) == null) ? null : egdsBasicMap8.getLabel();
        on0 initialViewport = (map == null || (affiliatesCuratedTripMapFragment7 = map.getAffiliatesCuratedTripMapFragment()) == null || (map8 = affiliatesCuratedTripMapFragment7.getMap()) == null || (egdsBasicMap7 = map8.getEgdsBasicMap()) == null) ? null : egdsBasicMap7.getInitialViewport();
        if (map == null || (affiliatesCuratedTripMapFragment6 = map.getAffiliatesCuratedTripMapFragment()) == null || (map7 = affiliatesCuratedTripMapFragment6.getMap()) == null || (egdsBasicMap6 = map7.getEgdsBasicMap()) == null || (listM123527n = egdsBasicMap6.m120770i()) == null) {
            listM123527n = C41063f.m123527n();
        }
        List<EgdsBasicMap.Marker> list = listM123527n;
        String str = (map == null || (affiliatesCuratedTripMapFragment5 = map.getAffiliatesCuratedTripMapFragment()) == null || (map6 = affiliatesCuratedTripMapFragment5.getMap()) == null || (egdsBasicMap5 = map6.getEgdsBasicMap()) == null || (config4 = egdsBasicMap5.getConfig()) == null || (egdsDynamicMapConfig4 = config4.getEgdsDynamicMapConfig()) == null || (accessToken = egdsDynamicMapConfig4.getAccessToken()) == null) ? "" : accessToken;
        String mapId = (map == null || (affiliatesCuratedTripMapFragment4 = map.getAffiliatesCuratedTripMapFragment()) == null || (map5 = affiliatesCuratedTripMapFragment4.getMap()) == null || (egdsBasicMap4 = map5.getEgdsBasicMap()) == null || (config3 = egdsBasicMap4.getConfig()) == null || (egdsDynamicMapConfig3 = config3.getEgdsDynamicMapConfig()) == null) ? null : egdsDynamicMapConfig3.getMapId();
        if (map == null || (affiliatesCuratedTripMapFragment3 = map.getAffiliatesCuratedTripMapFragment()) == null || (map4 = affiliatesCuratedTripMapFragment3.getMap()) == null || (egdsBasicMap3 = map4.getEgdsBasicMap()) == null || (config2 = egdsBasicMap3.getConfig()) == null || (egdsDynamicMapConfig2 = config2.getEgdsDynamicMapConfig()) == null || (egdsMapProvider = egdsDynamicMapConfig2.getEgdsMapProvider()) == null) {
            egdsMapProvider = sn0.f200916g;
        }
        EgdsBasicMap.Config config5 = new EgdsBasicMap.Config("", new EgdsDynamicMapConfig(str, null, mapId, egdsMapProvider, (map == null || (affiliatesCuratedTripMapFragment2 = map.getAffiliatesCuratedTripMapFragment()) == null || (map3 = affiliatesCuratedTripMapFragment2.getMap()) == null || (egdsBasicMap2 = map3.getEgdsBasicMap()) == null || (config = egdsBasicMap2.getConfig()) == null || (egdsDynamicMapConfig = config.getEgdsDynamicMapConfig()) == null) ? null : egdsDynamicMapConfig.getExternalConfigContent()), null);
        if (map != null && (affiliatesCuratedTripMapFragment = map.getAffiliatesCuratedTripMapFragment()) != null && (map2 = affiliatesCuratedTripMapFragment.getMap()) != null && (egdsBasicMap = map2.getEgdsBasicMap()) != null) {
            centeredBoundsOptions = egdsBasicMap.getCenteredBoundsOptions();
        }
        return new EgdsBasicMap(center, bounds, zoom, label, list, initialViewport, config5, centeredBoundsOptions, null);
    }

    /* renamed from: P */
    public static final void m233894P(@NotNull InterfaceC53449i1<WebViewHandler> openWebView, @NotNull AbstractC7918j1.e listInteraction) {
        Resource resource;
        Intrinsics.checkNotNullParameter(openWebView, "openWebView");
        Intrinsics.checkNotNullParameter(listInteraction, "listInteraction");
        CardLinkData cardLink = listInteraction.getData().getCardLink();
        String value = (cardLink == null || (resource = cardLink.getResource()) == null) ? null : resource.getValue();
        if (value == null) {
            value = "";
        }
        openWebView.setValue(new WebViewHandler(true, value));
    }

    /* renamed from: r */
    public static final void m233912r(final AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, @NotNull final InterfaceC53449i1<Boolean> showFullMap, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(showFullMap, "showFullMap");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(53118305);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(affiliatesCuratedTripSuccessResponseFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(showFullMap) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(53118305, i15, -1, "com.eg.shareduicomponents.curatedtrips.maps.CuratedTripsMap (CuratedTripsMap.kt:77)");
            }
            if (!showFullMap.getValue().booleanValue()) {
                m233888J(showFullMap, affiliatesCuratedTripSuccessResponseFragment, interfaceC3048aMo12172C, ((i15 >> 3) & 14) | ((i15 << 3) & 112));
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tv1.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74219r.m233913s(affiliatesCuratedTripSuccessResponseFragment, showFullMap, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m233913s(AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, InterfaceC53449i1 interfaceC53449i1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m233912r(affiliatesCuratedTripSuccessResponseFragment, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m233914t(@NotNull final EgdsBasicMap egdsMap, @NotNull final InterfaceC53449i1<SelectedItem> isContentShow, final AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, @NotNull final InterfaceC53449i1<String> selectedFeatureId, @NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(egdsMap, "egdsMap");
        Intrinsics.checkNotNullParameter(isContentShow, "isContentShow");
        Intrinsics.checkNotNullParameter(selectedFeatureId, "selectedFeatureId");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1931363688);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(egdsMap) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(isContentShow) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(affiliatesCuratedTripSuccessResponseFragment) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(selectedFeatureId) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1931363688, i15, -1, "com.eg.shareduicomponents.curatedtrips.maps.FullScreenMap (CuratedTripsMap.kt:180)");
            }
            interfaceC3048aMo12172C.mo12271u(-1221623243);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(new WebViewHandler(false, null, 3, null), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            if (((WebViewHandler) interfaceC53449i1.getValue()).getIsOpen()) {
                interfaceC3048aMo12172C.mo12271u(784567165);
                String url = ((WebViewHandler) interfaceC53449i1.getValue()).getUrl();
                interfaceC3048aMo12172C.mo12271u(-1221615610);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: tv1.m
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C74219r.m233915u(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C36727b8.m109828k(url, (Function0) objMo12199O2, interfaceC3048aMo12172C, 48);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(784734162);
                InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
                InterfaceC3070c interfaceC3070cM12799b = companion2.m12799b();
                Modifier.Companion companion3 = Modifier.INSTANCE;
                int i16 = i15;
                Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(C2043r1.m7571f(companion3, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48477u5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "mapContentShowBox");
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12799b, false);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
                InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
                C2024l c2024l = C2024l.f10204a;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion3);
                Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                C2044s c2044s = C2044s.f10280a;
                int i17 = i16 >> 6;
                m233917w(affiliatesCuratedTripSuccessResponseFragment, onDismiss, interfaceC3048aMo12172C, (i17 & 14) | ((i16 >> 9) & 112));
                interfaceC3048aMo12172C.mo12271u(-1185806872);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = C53513x2.m167685f(C74223v.m233924c(context, isContentShow, selectedFeatureId, interfaceC74590vM234673a, affiliatesCuratedTripSuccessResponseFragment), null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                m233886H(egdsMap, selectedFeatureId, (InterfaceC53449i1) objMo12199O3, interfaceC3048aMo12172C, (i17 & 112) | (i16 & 14) | 384);
                interfaceC3048aMo12172C.mo12244l();
                int i18 = i16 >> 3;
                m233882D(isContentShow, affiliatesCuratedTripSuccessResponseFragment, selectedFeatureId, interfaceC74590vM234673a, interfaceC53449i1, interfaceC3048aMo12172C, (i18 & 14) | 24576 | (i18 & 112) | (i18 & 896));
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tv1.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74219r.m233916v(egdsMap, isContentShow, affiliatesCuratedTripSuccessResponseFragment, selectedFeatureId, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m233915u(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(new WebViewHandler(false, null, 2, null));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m233916v(EgdsBasicMap egdsBasicMap, InterfaceC53449i1 interfaceC53449i1, AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, InterfaceC53449i1 interfaceC53449i12, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m233914t(egdsBasicMap, interfaceC53449i1, affiliatesCuratedTripSuccessResponseFragment, interfaceC53449i12, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [androidx.compose.runtime.a] */
    /* JADX WARN: Type inference failed for: r15v10, types: [com.expediagroup.egds.tokens.a] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r4v23, types: [com.expediagroup.egds.tokens.c] */
    /* JADX WARN: Type inference failed for: r5v18, types: [com.expediagroup.egds.tokens.c] */
    /* JADX WARN: Type inference failed for: r6v11, types: [com.expediagroup.egds.tokens.a] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v19, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.expediagroup.egds.tokens.c] */
    /* renamed from: w */
    public static final void m233917w(final AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, @NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        Context context;
        List<AffiliatesNavigationBarFragments.TrailingButton> list;
        int i15;
        String str;
        ?? r34;
        int i16;
        Object obj;
        List<AffiliatesNavigationBarFragments.TrailingButton> list2;
        Icon icon;
        AffiliatesCuratedTripSuccessResponseFragment.Map map;
        AffiliatesCuratedTripMapFragment affiliatesCuratedTripMapFragment;
        AffiliatesCuratedTripMapFragment.NavigationBar navigationBar;
        AffiliatesNavigationBarFragments affiliatesNavigationBarFragments;
        AffiliatesCuratedTripSuccessResponseFragment.Map map2;
        AffiliatesCuratedTripMapFragment affiliatesCuratedTripMapFragment2;
        AffiliatesCuratedTripMapFragment.NavigationBar navigationBar2;
        AffiliatesNavigationBarFragments affiliatesNavigationBarFragments2;
        AffiliateButton.Button button;
        EgdsButton egdsButton;
        EgdsButton.Icon icon2;
        Icon icon3;
        AffiliatesCuratedTripSuccessResponseFragment.Map map3;
        AffiliatesCuratedTripMapFragment affiliatesCuratedTripMapFragment3;
        AffiliatesCuratedTripMapFragment.NavigationBar navigationBar3;
        AffiliatesNavigationBarFragments affiliatesNavigationBarFragments3;
        AffiliatesNavigationBarFragments.LeadingButton leadingButton;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        ?? Mo12172C = interfaceC3048a.mo12172C(-666645592);
        int i17 = (i14 & 6) == 0 ? i14 | (Mo12172C.mo12203Q(affiliatesCuratedTripSuccessResponseFragment) ? 4 : 2) : i14;
        if ((i14 & 48) == 0) {
            i17 |= Mo12172C.mo12203Q(onDismiss) ? 32 : 16;
        }
        if ((i17 & 19) == 18 && Mo12172C.mo12229d()) {
            Mo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-666645592, i17, -1, "com.eg.shareduicomponents.curatedtrips.maps.HeaderView (CuratedTripsMap.kt:224)");
            }
            Context context2 = (Context) Mo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) Mo12172C.mo12231e(C66903q.m209722U()));
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            ?? r94 = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7351n(modifierM7573h, r94.m48120B5(Mo12172C, i18), r94.m48128C5(Mo12172C, i18), r94.m48120B5(Mo12172C, i18), r94.m48120B5(Mo12172C, i18)), "curatedTripMapHeaderViewRow");
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7421b(), InterfaceC3070c.INSTANCE.m12809l(), Mo12172C, 6);
            int iM167445a = C53447i.m167445a(Mo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = Mo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(Mo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (Mo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            Mo12172C.mo12250n();
            if (Mo12172C.getInserting()) {
                Mo12172C.mo12213V(function0M14357a);
            } else {
                Mo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(Mo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C2049t1.m7612a(C1998d1.m7352o(companion, r94.m48112A5(Mo12172C, i18), 0.0f, 0.0f, 0.0f, 14, null), Mo12172C, 0);
            final AffiliateButton affiliateButton = (affiliatesCuratedTripSuccessResponseFragment == null || (map3 = affiliatesCuratedTripSuccessResponseFragment.getMap()) == null || (affiliatesCuratedTripMapFragment3 = map3.getAffiliatesCuratedTripMapFragment()) == null || (navigationBar3 = affiliatesCuratedTripMapFragment3.getNavigationBar()) == null || (affiliatesNavigationBarFragments3 = navigationBar3.getAffiliatesNavigationBarFragments()) == null || (leadingButton = affiliatesNavigationBarFragments3.getLeadingButton()) == null) ? null : leadingButton.getAffiliateButton();
            String token = (affiliateButton == null || (button = affiliateButton.getButton()) == null || (egdsButton = button.getEgdsButton()) == null || (icon2 = egdsButton.getIcon()) == null || (icon3 = icon2.getIcon()) == null) ? null : icon3.getToken();
            Mo12172C.mo12271u(-889354865);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, "icon__", Mo12172C, 48, 0);
            Mo12172C.mo12262r();
            Mo12172C.mo12271u(-889353087);
            if (numM195972m == null) {
                context = context2;
                str = "icon__";
                obj = r94;
                i15 = i18;
                i16 = 1;
                r34 = 0;
                list = null;
            } else {
                int iIntValue = numM195972m.intValue();
                Mo12172C.mo12271u(1612490670);
                boolean zMo12203Q = ((i17 & 112) == 32) | Mo12172C.mo12203Q(affiliateButton) | Mo12172C.mo12203Q(interfaceC74590vM234673a);
                Object objMo12199O = Mo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: tv1.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C74219r.m233918x(affiliateButton, onDismiss, interfaceC74590vM234673a);
                        }
                    };
                    Mo12172C.mo12187I(objMo12199O);
                }
                Mo12172C.mo12262r();
                Modifier modifierM8471d = C2258n.m8471d(companion, false, null, null, (Function0) objMo12199O, 7, null);
                Mo12172C.mo12271u(1612507507);
                boolean zMo12203Q2 = Mo12172C.mo12203Q(affiliateButton);
                Object objMo12199O2 = Mo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: tv1.d
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return C74219r.m233919y(affiliateButton, (InterfaceC77038w) obj2);
                        }
                    };
                    Mo12172C.mo12187I(objMo12199O2);
                }
                Mo12172C.mo12262r();
                context = context2;
                list = null;
                i15 = i18;
                str = "icon__";
                r34 = 0;
                i16 = 1;
                obj = r94;
                C18470y.m46503d(iIntValue, EnumC59867a.f237977h, C77028m.m241498f(modifierM8471d, false, (Function1) objMo12199O2, 1, null), null, C18516a.f60310a.m47616hh(Mo12172C, C18516a.f60311b), Mo12172C, 48, 8);
                Unit unit = Unit.f159932a;
            }
            Mo12172C.mo12262r();
            final String navigationTitle = (affiliatesCuratedTripSuccessResponseFragment == null || (map2 = affiliatesCuratedTripSuccessResponseFragment.getMap()) == null || (affiliatesCuratedTripMapFragment2 = map2.getAffiliatesCuratedTripMapFragment()) == null || (navigationBar2 = affiliatesCuratedTripMapFragment2.getNavigationBar()) == null || (affiliatesNavigationBarFragments2 = navigationBar2.getAffiliatesNavigationBarFragments()) == null) ? list : affiliatesNavigationBarFragments2.getNavigationTitle();
            Mo12172C.mo12271u(-889318512);
            if (navigationTitle == null) {
                list2 = list;
            } else {
                ?? r54 = obj;
                List<AffiliatesNavigationBarFragments.TrailingButton> list3 = list;
                Modifier modifierM7352o = C1998d1.m7352o(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), r54.m48112A5(Mo12172C, i15), 0.0f, r54.m48112A5(Mo12172C, i15), 0.0f, 10, null);
                Mo12172C.mo12271u(1612529584);
                boolean zMo12268t = Mo12172C.mo12268t(navigationTitle);
                Object objMo12199O3 = Mo12172C.mo12199O();
                if (zMo12268t || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: tv1.e
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return C74219r.m233920z(navigationTitle, (InterfaceC77038w) obj2);
                        }
                    };
                    Mo12172C.mo12187I(objMo12199O3);
                }
                Mo12172C.mo12262r();
                list2 = list3;
                C18465v0.m46468a(navigationTitle, new AbstractC52073a.d(EnumC52076d.f208149f, null, C33519j.INSTANCE.m99525a(), null, 10, null), C77028m.m241498f(modifierM7352o, r34, (Function1) objMo12199O3, i16, list3), C33529t.INSTANCE.m99604b(), 1, null, Mo12172C, (AbstractC52073a.d.f208128f << 3) | 27648, 32);
                Unit unit2 = Unit.f159932a;
            }
            Mo12172C.mo12262r();
            List<AffiliatesNavigationBarFragments.TrailingButton> listM1826e = (affiliatesCuratedTripSuccessResponseFragment == null || (map = affiliatesCuratedTripSuccessResponseFragment.getMap()) == null || (affiliatesCuratedTripMapFragment = map.getAffiliatesCuratedTripMapFragment()) == null || (navigationBar = affiliatesCuratedTripMapFragment.getNavigationBar()) == null || (affiliatesNavigationBarFragments = navigationBar.getAffiliatesNavigationBarFragments()) == null) ? list2 : affiliatesNavigationBarFragments.m1826e();
            Mo12172C.mo12271u(-889294516);
            if (listM1826e != null) {
                for (final AffiliatesNavigationBarFragments.TrailingButton trailingButton : listM1826e) {
                    EgdsButton.Icon icon4 = trailingButton.getButton().getEgdsButton().getIcon();
                    ?? token2 = (icon4 == null || (icon = icon4.getIcon()) == null) ? list2 : icon.getToken();
                    Mo12172C.mo12271u(-889293771);
                    ?? M195972m = token2 == 0 ? list2 : C62963h.m195972m(token2, str, Mo12172C, 48, r34);
                    Mo12172C.mo12262r();
                    Mo12172C.mo12271u(-889290538);
                    if (M195972m != 0) {
                        int iIntValue2 = M195972m.intValue();
                        long jM47616hh = C18516a.f60310a.m47616hh(Mo12172C, C18516a.f60311b);
                        EnumC59867a enumC59867a = EnumC59867a.f237977h;
                        Modifier.Companion companion3 = Modifier.INSTANCE;
                        Mo12172C.mo12271u(61356633);
                        final Context context3 = context;
                        boolean zMo12203Q3 = Mo12172C.mo12203Q(trailingButton) | Mo12172C.mo12203Q(interfaceC74590vM234673a) | Mo12172C.mo12203Q(context3);
                        Object objMo12199O4 = Mo12172C.mo12199O();
                        if (zMo12203Q3 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O4 = new Function0() { // from class: tv1.f
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C74219r.m233879A(trailingButton, interfaceC74590vM234673a, context3);
                                }
                            };
                            Mo12172C.mo12187I(objMo12199O4);
                        }
                        Mo12172C.mo12262r();
                        Modifier modifierM8471d2 = C2258n.m8471d(companion3, false, null, null, (Function0) objMo12199O4, 7, null);
                        Mo12172C.mo12271u(61380063);
                        boolean zMo12203Q4 = Mo12172C.mo12203Q(trailingButton);
                        Object objMo12199O5 = Mo12172C.mo12199O();
                        if (zMo12203Q4 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O5 = new Function1() { // from class: tv1.g
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return C74219r.m233880B(trailingButton, (InterfaceC77038w) obj2);
                                }
                            };
                            Mo12172C.mo12187I(objMo12199O5);
                        }
                        Mo12172C.mo12262r();
                        context = context3;
                        C18470y.m46503d(iIntValue2, enumC59867a, C77028m.m241498f(modifierM8471d2, r34, (Function1) objMo12199O5, i16, list2), null, jM47616hh, Mo12172C, 48, 8);
                        Unit unit3 = Unit.f159932a;
                    }
                    Mo12172C.mo12262r();
                    C2049t1.m7612a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, C18518c.f60317a.m48112A5(Mo12172C, C18518c.f60318b), 0.0f, 11, null), Mo12172C, r34);
                }
                Unit unit4 = Unit.f159932a;
            }
            Mo12172C.mo12262r();
            Mo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = Mo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tv1.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C74219r.m233881C(affiliatesCuratedTripSuccessResponseFragment, onDismiss, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m233918x(AffiliateButton affiliateButton, Function0 function0, InterfaceC74590v interfaceC74590v) {
        List<AffiliatesCloseAction.Analytic> listM117176a;
        AffiliatesCloseAction affiliatesCloseAction = affiliateButton.getAction().getAffiliatesButtonAction().getAffiliatesCloseAction();
        if (affiliatesCloseAction != null && (listM117176a = affiliatesCloseAction.m117176a()) != null) {
            for (AffiliatesCloseAction.Analytic analytic : listM117176a) {
                String payload = null;
                Identifiers identifiers = new Identifiers(null, null, 3, null);
                AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent();
                if (affiliatesInteractionAnalyticEvent != null) {
                    payload = affiliatesInteractionAnalyticEvent.getPayload();
                }
                C75879b.m237755T(interfaceC74590v, null, payload, identifiers, 1, null);
            }
        }
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m233919y(AffiliateButton affiliateButton, InterfaceC77038w semantics) {
        String description;
        Icon icon;
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        EgdsButton.Icon icon2 = affiliateButton.getButton().getEgdsButton().getIcon();
        if (icon2 == null || (icon = icon2.getIcon()) == null || (description = icon.getDescription()) == null) {
            description = "";
        }
        C77035t.m241632d0(semantics, description);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m233920z(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }
}
