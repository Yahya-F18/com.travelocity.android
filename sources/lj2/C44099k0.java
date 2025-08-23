package lj2;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ca3.C7810a;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.hotels.utils.HotelDetailConstants;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import com.p063eg.shareduicomponents.pricesummary.AbstractC9428u1;
import com.p063eg.shareduicomponents.pricesummary.C9373h3;
import com.p063eg.shareduicomponents.pricesummary.EnumC9432v1;
import com.p063eg.shareduicomponents.pricesummary.EnumC9444y1;
import com.p063eg.shareduicomponents.pricesummary.PriceSummaryV2Config;
import ge.EgdsStandardBadge;
import iq1.C35325f;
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
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import od0.VideoExperienceCarousalQuery;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingPriceSection;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import rz2.C66903q;
import s72.C68039o;
import tz2.AbstractC74583o;
import vb3.AbstractC77610d;
import w12.EnumC78671a;
import wc3.AbstractC79166b;

/* compiled from: VideoExperiencePostSummary.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\n\u0010\b\u001a\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\f\u0010\b\u001a\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u000e\u0010\b\u001a9\u0010\u0016\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a3\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0015\u001a\u00020\u0014H\u0003¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lod0/a$m0;", "postSummaryData", "", "G", "(Lod0/a$m0;Landroidx/compose/runtime/a;I)V", "", AppsFlyerConstants.PRICE, "t", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "totalPrice", "z", "priceDescription", "w", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "q", "Loy/v8;", "data", "", "badgeTopPosition", "forceDarkTheme", "", ListElement.JSON_PROPERTY_ORIENTATION, "o", "(Loy/v8;Ljava/lang/Boolean;ZILandroidx/compose/runtime/a;II)V", "Lge/r7;", "badge", "C", "(Loy/v8;Ljava/lang/Boolean;Lge/r7;ILandroidx/compose/runtime/a;I)V", "one-graph-experience_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lj2.k0 */
/* loaded from: classes2.dex */
public final class C44099k0 {

    /* compiled from: VideoExperiencePostSummary.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lj2.k0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LodgingPriceSection f176860d;

        /* renamed from: e */
        public final /* synthetic */ Boolean f176861e;

        /* renamed from: f */
        public final /* synthetic */ EgdsStandardBadge f176862f;

        /* renamed from: g */
        public final /* synthetic */ int f176863g;

        public a(LodgingPriceSection lodgingPriceSection, Boolean bool, EgdsStandardBadge egdsStandardBadge, int i14) {
            this.f176860d = lodgingPriceSection;
            this.f176861e = bool;
            this.f176862f = egdsStandardBadge;
            this.f176863g = i14;
        }

        /* renamed from: a */
        public final void m138576a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-794951398, i14, -1, "com.eg.shareduicomponents.oneGraphExperience.videoExperience.videoOverlay.AffiliatesLodgingPrice.<anonymous>.<anonymous> (VideoExperiencePostSummary.kt:155)");
            }
            C44099k0.m138542C(this.f176860d, this.f176861e, this.f176862f, this.f176863g, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m138576a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m138540A(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m138541B(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m138575z(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m138542C(final LodgingPriceSection lodgingPriceSection, final Boolean bool, final EgdsStandardBadge egdsStandardBadge, final int i14, InterfaceC3048a interfaceC3048a, final int i15) {
        final LodgingPriceSection lodgingPriceSection2;
        int i16;
        int i17;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1997120266);
        if ((i15 & 6) == 0) {
            lodgingPriceSection2 = lodgingPriceSection;
            i16 = (interfaceC3048aMo12172C.mo12203Q(lodgingPriceSection2) ? 4 : 2) | i15;
        } else {
            lodgingPriceSection2 = lodgingPriceSection;
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(bool) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(egdsStandardBadge) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            i17 = i14;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1997120266, i16, -1, "com.eg.shareduicomponents.oneGraphExperience.videoExperience.videoOverlay.PricingContent (VideoExperiencePostSummary.kt:169)");
            }
            if (lodgingPriceSection2.getPriceSummary() == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lj2.j0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C44099k0.m138543D(lodgingPriceSection2, bool, egdsStandardBadge, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i17 = i14;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            EgdsStandardBadge egdsStandardBadge2 = (egdsStandardBadge == null || !Intrinsics.m123810e(bool, Boolean.TRUE)) ? null : egdsStandardBadge;
            interfaceC3048aMo12172C.mo12271u(-2106137428);
            if (egdsStandardBadge2 != null) {
                C7810a.m32195a(C68039o.m213524d(egdsStandardBadge2.getTheme(), null, 1, null), null, egdsStandardBadge2.getText(), C35325f.m105610h(egdsStandardBadge2, interfaceC3048aMo12172C, 0), null, interfaceC3048aMo12172C, AbstractC77610d.f316499b | (AbstractC79166b.f326105c << 9), 18);
                C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            LodgingPriceSection.PriceSummary priceSummary = lodgingPriceSection.getPriceSummary();
            PriceSummaryV2Config priceSummaryV2Config = new PriceSummaryV2Config(EnumC9432v1.f46060e, i17 == 1 ? EnumC9444y1.f46094d : EnumC9444y1.f46095e, false, null, null, false, 60, null);
            interfaceC3048aMo12172C.mo12271u(-2106115671);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: lj2.x
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C44099k0.m138544E((AbstractC9428u1) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C9373h3.m36873r0(priceSummary, priceSummaryV2Config, null, (Function1) objMo12199O, interfaceC3048aMo12172C, (PriceSummaryV2Config.f46072g << 3) | 3072, 4);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            EgdsStandardBadge egdsStandardBadge3 = (egdsStandardBadge == null || Intrinsics.m123810e(bool, Boolean.TRUE)) ? null : egdsStandardBadge;
            interfaceC3048aMo12172C.mo12271u(-2106113268);
            if (egdsStandardBadge3 != null) {
                C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                C7810a.m32195a(C68039o.m213524d(egdsStandardBadge3.getTheme(), null, 1, null), null, egdsStandardBadge3.getText(), C35325f.m105610h(egdsStandardBadge3, interfaceC3048aMo12172C, 0), null, interfaceC3048aMo12172C, AbstractC77610d.f316499b | (AbstractC79166b.f326105c << 9), 18);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            final int i18 = i17;
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: lj2.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C44099k0.m138545F(lodgingPriceSection, bool, egdsStandardBadge, i18, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m138543D(LodgingPriceSection lodgingPriceSection, Boolean bool, EgdsStandardBadge egdsStandardBadge, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m138542C(lodgingPriceSection, bool, egdsStandardBadge, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m138544E(AbstractC9428u1 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m138545F(LodgingPriceSection lodgingPriceSection, Boolean bool, EgdsStandardBadge egdsStandardBadge, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m138542C(lodgingPriceSection, bool, egdsStandardBadge, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final void m138546G(@NotNull final VideoExperienceCarousalQuery.PostSummary postSummaryData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(postSummaryData, "postSummaryData");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1272722710);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(postSummaryData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1272722710, i15, -1, "com.eg.shareduicomponents.oneGraphExperience.videoExperience.videoOverlay.VideoExperiencePostSummary (VideoExperiencePostSummary.kt:38)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "VideoExperiencePostSummary");
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null);
            interfaceC3048aMo12172C.mo12271u(-1480597765);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(postSummaryData);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: lj2.b0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C44099k0.m138547H(postSummaryData, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM6657c = FocusableKt.m6657c(C77028m.m241497e(modifierM7352o, true, (Function1) objMo12199O), true, null, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6657c);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            if (((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M())).resolveExperiment(EnumC78671a.f322559q2.getId()).isControl()) {
                interfaceC3048aMo12172C.mo12271u(-2016095368);
                interfaceC3048aMo12172C.mo12271u(489153815);
                if (postSummaryData.getPrice() == null) {
                    C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48493w5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                VideoExperienceCarousalQuery.Price price = postSummaryData.getPrice();
                if (price != null) {
                    String price2 = price.getPrice();
                    interfaceC3048aMo12172C.mo12271u(489161557);
                    if (price2 != null) {
                        m138569t(price2, interfaceC3048aMo12172C, 0);
                        String totalPrice = price.getTotalPrice();
                        interfaceC3048aMo12172C.mo12271u(1122950506);
                        if (totalPrice != null) {
                            m138575z(totalPrice, interfaceC3048aMo12172C, 0);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        String priceDescription = price.getPriceDescription();
                        interfaceC3048aMo12172C.mo12271u(1122956034);
                        if (priceDescription != null) {
                            m138572w(priceDescription, interfaceC3048aMo12172C, 0);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        String duration = price.getDuration();
                        interfaceC3048aMo12172C.mo12271u(1122962018);
                        if (duration != null) {
                            m138566q(duration, interfaceC3048aMo12172C, 0);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-2015233847);
                VideoExperienceCarousalQuery.PriceInfo priceInfo = postSummaryData.getPriceInfo();
                m138564o(priceInfo != null ? priceInfo.getLodgingPriceSection() : null, null, false, 0, interfaceC3048aMo12172C, 0, 14);
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lj2.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C44099k0.m138548I(postSummaryData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H */
    public static final Unit m138547H(VideoExperienceCarousalQuery.PostSummary postSummary, InterfaceC77038w semantics) {
        String accessibility;
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        VideoExperienceCarousalQuery.Price price = postSummary.getPrice();
        if (price == null || (accessibility = price.getAccessibility()) == null) {
            accessibility = "";
        }
        C77035t.m241632d0(semantics, accessibility);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m138548I(VideoExperienceCarousalQuery.PostSummary postSummary, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m138546G(postSummary, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m138564o(final p497oy.LodgingPriceSection r13, java.lang.Boolean r14, boolean r15, int r16, androidx.compose.runtime.InterfaceC3048a r17, final int r18, final int r19) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lj2.C44099k0.m138564o(oy.v8, java.lang.Boolean, boolean, int, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final Unit m138565p(LodgingPriceSection lodgingPriceSection, Boolean bool, boolean z14, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m138564o(lodgingPriceSection, bool, z14, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m138566q(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1344791786);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1344791786, i15, -1, "com.eg.shareduicomponents.oneGraphExperience.videoExperience.videoOverlay.PostSummaryDuration (VideoExperiencePostSummary.kt:129)");
            }
            AbstractC52073a.b bVar = new AbstractC52073a.b(EnumC52076d.f208148e, EnumC52075c.f208141l, 0, null, 12, null);
            Modifier modifierM6657c = FocusableKt.m6657c(C3519q2.m15206a(Modifier.INSTANCE, "VideoExperiencePostSummaryDuration"), false, null, 2, null);
            interfaceC3048aMo12172C.mo12271u(1158659049);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: lj2.h0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C44099k0.m138567r((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(str, bVar, C77028m.m241495c(modifierM6657c, (Function1) objMo12199O), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.b.f208126f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lj2.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C44099k0.m138568s(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m138567r(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m138568s(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m138566q(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m138569t(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-20815995);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-20815995, i15, -1, "com.eg.shareduicomponents.oneGraphExperience.videoExperience.videoOverlay.PostSummaryPrice (VideoExperiencePostSummary.kt:84)");
            }
            AbstractC52073a.e eVar = new AbstractC52073a.e(EnumC52076d.f208149f, EnumC52075c.f208141l, 0, null, 12, null);
            Modifier modifierM6657c = FocusableKt.m6657c(C3519q2.m15206a(Modifier.INSTANCE, "VideoExperiencePostSummaryPrice"), false, null, 2, null);
            interfaceC3048aMo12172C.mo12271u(1547024570);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: lj2.d0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C44099k0.m138570u((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(str, eVar, C77028m.m241495c(modifierM6657c, (Function1) objMo12199O), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.e.f208129f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lj2.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C44099k0.m138571v(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m138570u(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m138571v(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m138569t(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m138572w(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-905819157);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-905819157, i15, -1, "com.eg.shareduicomponents.oneGraphExperience.videoExperience.videoOverlay.PostSummaryPriceDescription (VideoExperiencePostSummary.kt:114)");
            }
            AbstractC52073a.b bVar = new AbstractC52073a.b(EnumC52076d.f208148e, EnumC52075c.f208141l, 0, null, 12, null);
            Modifier modifierM6657c = FocusableKt.m6657c(C3519q2.m15206a(Modifier.INSTANCE, "VideoExperiencePostSummaryPriceDescription"), false, null, 2, null);
            interfaceC3048aMo12172C.mo12271u(-407679096);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: lj2.z
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C44099k0.m138573x((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(str, bVar, C77028m.m241495c(modifierM6657c, (Function1) objMo12199O), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.b.f208126f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lj2.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C44099k0.m138574y(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m138573x(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m138574y(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m138572w(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m138575z(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-988671559);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-988671559, i15, -1, "com.eg.shareduicomponents.oneGraphExperience.videoExperience.videoOverlay.PostSummaryTotalPrice (VideoExperiencePostSummary.kt:99)");
            }
            AbstractC52073a.b bVar = new AbstractC52073a.b(EnumC52076d.f208148e, EnumC52075c.f208141l, 0, null, 12, null);
            Modifier modifierM6657c = FocusableKt.m6657c(C3519q2.m15206a(Modifier.INSTANCE, "VideoExperiencePostSummaryTotalPrice"), false, null, 2, null);
            interfaceC3048aMo12172C.mo12271u(-1211798022);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: lj2.f0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C44099k0.m138540A((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(str, bVar, C77028m.m241495c(modifierM6657c, (Function1) objMo12199O), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.b.f208126f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lj2.g0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C44099k0.m138541B(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
