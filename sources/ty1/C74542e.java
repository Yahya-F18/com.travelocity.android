package ty1;

import android.content.res.Resources;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.tokens.C18518c;
import com.google.android.gms.location.GeofenceStatusCodes;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ly1.C45622e0;
import ly1.ExternalDestinationAnalyticsData;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;
import p183dn.DestinationRecommendationAnalytics;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p709wm.DestinationRecommendationHeadingTipQuery;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import rz2.C66903q;
import sb3.EnumC68178c;
import ty1.C74542e;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vq1.C78226i;

/* compiled from: DestinationRecommendationHeadingTipContainer.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lwm/f$e;", "data", "Lly1/f0;", "externalAnalyticsData", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lwm/f$e;Lly1/f0;Landroidx/compose/runtime/a;I)V", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ty1.e */
/* loaded from: classes18.dex */
public final class C74542e {

    /* compiled from: DestinationRecommendationHeadingTipContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ty1.e$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f301532d;

        /* renamed from: e */
        public final /* synthetic */ String f301533e;

        public a(String str, String str2) {
            this.f301532d = str;
            this.f301533e = str2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m234596h(InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241675z(clearAndSetSemantics);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m234597g(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            String str;
            Modifier.Companion companion;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1390900011, i14, -1, "com.eg.shareduicomponents.destination.headingtip.DestinationRecommendationHeadingTipContainer.<anonymous> (DestinationRecommendationHeadingTipContainer.kt:52)");
            }
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            String str2 = this.f301532d;
            String str3 = this.f301533e;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion2);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048a.mo12271u(-786716735);
            if (StringsKt.m130339n0(str2)) {
                str = str3;
                companion = companion2;
            } else {
                AbstractC62206h.Remote remote = new AbstractC62206h.Remote(str2, false, null, false, 14, null);
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                AbstractC62205g.SizeValue sizeValue = new AbstractC62205g.SizeValue(c18518c.m48354f2(interfaceC3048a, i15), c18518c.m48354f2(interfaceC3048a, i15), null);
                Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion2, c18518c.m48136D5(interfaceC3048a, i15), 0.0f, 0.0f, 0.0f, 14, null), "HeadingTipImage");
                interfaceC3048a.mo12271u(-786700306);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: ty1.d
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C74542e.a.m234596h((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                str = str3;
                companion = companion2;
                C18399a0.m45666b(remote, C77028m.m241495c(modifierM15206a, (Function1) objMo12199O), "", sizeValue, null, null, null, 0, false, null, null, null, null, interfaceC3048a, 384, 0, 8176);
            }
            interfaceC3048a.mo12262r();
            AbstractC52077e.p pVar = AbstractC52077e.p.f208300b;
            C18518c c18518c2 = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier.Companion companion4 = companion;
            C18400a1.m45686b(str, pVar, C3519q2.m15206a(C1998d1.m7351n(companion4, c18518c2.m48128C5(interfaceC3048a, i16), c18518c2.m48136D5(interfaceC3048a, i16), c18518c2.m48120B5(interfaceC3048a, i16), c18518c2.m48136D5(interfaceC3048a, i16)), "HeadingTipText"), null, true, null, null, 0, interfaceC3048a, (AbstractC52077e.p.f208309k << 3) | 24576, 232);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m234597g(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: c */
    public static final void m234592c(@NotNull final DestinationRecommendationHeadingTipQuery.DestinationHeadingTip data, final ExternalDestinationAnalyticsData externalDestinationAnalyticsData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(44248365);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(externalDestinationAnalyticsData) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(44248365, i15, -1, "com.eg.shareduicomponents.destination.headingtip.DestinationRecommendationHeadingTipContainer (DestinationRecommendationHeadingTipContainer.kt:31)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            final DestinationRecommendationAnalytics destinationRecommendationAnalytics = data.getImpression().getDestinationRecommendationAnalytics();
            String url = (C2654u.m10476a(interfaceC3048aMo12172C, 0) ? data.getDarkImage().getHeadingTipImage() : data.getLightImage().getHeadingTipImage()).getUrl();
            String text = data.getText().getText();
            EnumC68178c enumC68178c = EnumC68178c.f272728e;
            Modifier.Companion companion = Modifier.INSTANCE;
            String referrerId = destinationRecommendationAnalytics.getReferrerId();
            interfaceC3048aMo12172C.mo12271u(-183099690);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(destinationRecommendationAnalytics) | ((i15 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ty1.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C74542e.m234593d(tracking, destinationRecommendationAnalytics, externalDestinationAnalyticsData);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM245677h = C78226i.m245677h(companion, referrerId, false, false, (Function0) objMo12199O, 6, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C18436j.m46020j(true, C3519q2.m15206a(C1998d1.m7352o(modifierM245677h, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 10, null), "HeadingTipContainer"), null, null, enumC68178c, false, false, false, null, null, C76975c.m241308e(1390900011, true, new a(url, text), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 24582, 6, GeofenceStatusCodes.GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ty1.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74542e.m234594e(data, externalDestinationAnalyticsData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m234593d(InterfaceC74590v interfaceC74590v, DestinationRecommendationAnalytics destinationRecommendationAnalytics, ExternalDestinationAnalyticsData externalDestinationAnalyticsData) {
        C45622e0.m143640A1(interfaceC74590v, destinationRecommendationAnalytics, externalDestinationAnalyticsData);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m234594e(DestinationRecommendationHeadingTipQuery.DestinationHeadingTip destinationHeadingTip, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m234592c(destinationHeadingTip, externalDestinationAnalyticsData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
