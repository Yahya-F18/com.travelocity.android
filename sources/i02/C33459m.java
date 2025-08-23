package i02;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3073a;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import ge.EgdsGraphicText;
import ge.EgdsHeading;
import ge.EgdsIconText;
import ge.EgdsInlineLink;
import ge.EgdsParagraph;
import ge.EgdsPlainText;
import ge.EgdsSpannableText;
import ge.EgdsStandardBadge;
import ge.EgdsStandardLink;
import ge.EgdsStylizedText;
import h02.C31142c;
import iq1.C35325f;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.tn3;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p189du.CollectionOfferTile;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qq1.C62915c0;
import qq1.C62919e0;
import qq1.C62928j;
import qq1.C62931l;
import qq1.C62934o;
import qq1.C62938s;
import qq1.C62940u;
import qq1.C62942w;

/* compiled from: FlightOfferCard.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aA\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a9\u0010\u0010\u001a\u00020\u0007*\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0015\u0010\u0013\u001a\u00020\u0012*\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a'\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a)\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\u001f\u0010 \u001a\u001d\u0010$\u001a\u00020\u00072\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0003¢\u0006\u0004\b$\u0010%\u001a\u001d\u0010(\u001a\u00020\u00072\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0!H\u0003¢\u0006\u0004\b(\u0010%\u001a\u0017\u0010+\u001a\u00020)2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,¨\u0006-"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ldu/s;", "offerTile", "", "cardIdentifier", "Lkotlin/Function0;", "", "onClick", "badgeSize", "p", "(Landroidx/compose/ui/Modifier;Ldu/s;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/layout/q;", "Ldu/s$a;", "badge", "timeFoundAgo", "m", "(Landroidx/compose/foundation/layout/q;Ldu/s$a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "", "G", "(Ldu/s$a;)Z", "Ldu/s$e;", "option", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "r", "(Ldu/s$e;Ljava/lang/String;ILandroidx/compose/runtime/a;I)V", "Ldu/s$f;", AppsFlyerConstants.PRICE, "Landroidx/compose/ui/c$b;", "alignment", "t", "(Landroidx/compose/ui/Modifier;Ldu/s$f;Landroidx/compose/ui/c$b;Landroidx/compose/runtime/a;II)V", "", "Lge/n7$b;", "inlineContent", "A", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "Lge/n7$a;", "contents", "w", "Lge/c9;", "egdsStylizedText", "H", "(Lge/c9;)Lge/c9;", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: i02.m */
/* loaded from: classes19.dex */
public final class C33459m {

    /* compiled from: FlightOfferCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: i02.m$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CollectionOfferTile f126309d;

        /* renamed from: e */
        public final /* synthetic */ String f126310e;

        /* renamed from: f */
        public final /* synthetic */ String f126311f;

        public a(CollectionOfferTile collectionOfferTile, String str, String str2) {
            this.f126309d = collectionOfferTile;
            this.f126310e = str;
            this.f126311f = str2;
        }

        /* renamed from: a */
        public final void m99194a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            int i15 = (i14 & 6) == 0 ? i14 | (interfaceC3048a.mo12268t(it) ? 4 : 2) : i14;
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1935303797, i15, -1, "com.eg.shareduicomponents.discovery.flightoffercard.FlightOfferCard.<anonymous> (FlightOfferCard.kt:63)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7347j(Modifier.INSTANCE, it), 0.0f, 1, null);
            CollectionOfferTile collectionOfferTile = this.f126309d;
            String str = this.f126310e;
            String str2 = this.f126311f;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7573h);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a.mo12271u(411423104);
            int i16 = 0;
            for (Object obj : collectionOfferTile.m68051e()) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    C41063f.m123537x();
                }
                C33459m.m99185r((CollectionOfferTile.Option) obj, str, i16, interfaceC3048a, 0);
                interfaceC3048a.mo12271u(411429786);
                if (i16 != C41063f.m123529p(collectionOfferTile.m68051e())) {
                    C18452r.m46347a(C1998d1.m7350m(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), 1, null), interfaceC3048a, 0);
                }
                interfaceC3048a.mo12262r();
                i16 = i17;
            }
            interfaceC3048a.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48112A5(interfaceC3048a, i18)), interfaceC3048a, 0);
            C33459m.m99187t(C3519q2.m15206a(c2044s.mo7548c(companion2, InterfaceC3070c.INSTANCE.m12807j()), "Flight Offer Card " + str + " Flight Vertical Price"), collectionOfferTile.getPrice(), null, interfaceC3048a, 0, 4);
            interfaceC3048a.mo12271u(411451633);
            if (str2 != null) {
                C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48517z5(interfaceC3048a, i18)), interfaceC3048a, 0);
                C33459m.m99180m(c2044s, collectionOfferTile.getBadge(), str, str2, collectionOfferTile.getTimeFoundAgo(), interfaceC3048a, 6);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m99194a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m99160A(final List<EgdsSpannableText.InlineContent> list, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2050381069);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2050381069, i15, -1, "com.eg.shareduicomponents.discovery.flightoffercard.VerticalPriceInlineContent (FlightOfferCard.kt:190)");
            }
            for (EgdsSpannableText.InlineContent inlineContent : list) {
                EgdsGraphicText egdsGraphicText = inlineContent.getEgdsGraphicText();
                interfaceC3048aMo12172C.mo12271u(-918874626);
                if (egdsGraphicText != null) {
                    C62928j.m195884k(null, 0.0f, egdsGraphicText, null, null, interfaceC3048aMo12172C, 0, 27);
                }
                interfaceC3048aMo12172C.mo12262r();
                EgdsHeading egdsHeading = inlineContent.getEgdsHeading();
                interfaceC3048aMo12172C.mo12271u(-918871537);
                if (egdsHeading != null) {
                    C62931l.m195906b(null, egdsHeading, null, null, 0, interfaceC3048aMo12172C, 0, 29);
                }
                interfaceC3048aMo12172C.mo12262r();
                EgdsInlineLink egdsInlineLink = inlineContent.getEgdsInlineLink();
                interfaceC3048aMo12172C.mo12271u(-918868800);
                if (egdsInlineLink != null) {
                    interfaceC3048aMo12172C.mo12271u(-1781462595);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: i02.i
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C33459m.m99161B();
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                    C62938s.m195917d(egdsInlineLink, (Function0) objMo12199O, null, interfaceC3048a2, 48, 4);
                    interfaceC3048aMo12172C = interfaceC3048a2;
                }
                interfaceC3048aMo12172C.mo12262r();
                EgdsPlainText egdsPlainText = inlineContent.getEgdsPlainText();
                interfaceC3048aMo12172C.mo12271u(-918865504);
                if (egdsPlainText != null) {
                    C62942w.m195928b(egdsPlainText, null, 0, 0, new AbstractC52073a.b(null, null, 0, null, 15, null), interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 12, 14);
                }
                interfaceC3048aMo12172C.mo12262r();
                EgdsStylizedText egdsStylizedText = inlineContent.getEgdsStylizedText();
                interfaceC3048aMo12172C.mo12271u(-918860136);
                if (egdsStylizedText != null) {
                    C62919e0.m195855b(null, m99167H(egdsStylizedText), 0, 0, 0, interfaceC3048aMo12172C, 0, 29);
                }
                interfaceC3048aMo12172C.mo12262r();
                EgdsStandardLink egdsStandardLink = inlineContent.getEgdsStandardLink();
                interfaceC3048aMo12172C.mo12271u(-918855070);
                if (egdsStandardLink != null) {
                    interfaceC3048aMo12172C.mo12271u(-1781448803);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function0() { // from class: i02.j
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C33459m.m99162C();
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C62915c0.m195844f(egdsStandardLink, (Function0) objMo12199O2, null, 0.0f, null, interfaceC3048aMo12172C, 48, 28);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: i02.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33459m.m99163D(list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m99161B() {
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m99162C() {
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m99163D(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m99160A(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final boolean m99166G(CollectionOfferTile.Badge badge) {
        if (badge == null) {
            return false;
        }
        if (badge.getEgdsStandardBadge().getGraphic() != null) {
            return true;
        }
        String text = badge.getEgdsStandardBadge().getText();
        return (text == null || text.length() == 0) ? false : true;
    }

    /* renamed from: H */
    public static final EgdsStylizedText m99167H(EgdsStylizedText egdsStylizedText) {
        String size = egdsStylizedText.getSize();
        if (size == null) {
            size = "500";
        }
        String str = size;
        tn3 weight = egdsStylizedText.getWeight();
        if (weight == null) {
            weight = tn3.f201665h;
        }
        return EgdsStylizedText.m87431b(egdsStylizedText, null, null, weight, str, 3, null);
    }

    /* renamed from: m */
    public static final void m99180m(final InterfaceC2039q interfaceC2039q, CollectionOfferTile.Badge badge, final String str, final String str2, final String str3, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        CollectionOfferTile.Badge badge2;
        String str4;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(692914922);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC2039q) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            badge2 = badge;
            i15 |= interfaceC3048aMo12172C.mo12203Q(badge2) ? 32 : 16;
        } else {
            badge2 = badge;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            str4 = str2;
            i15 |= interfaceC3048aMo12172C.mo12268t(str4) ? 2048 : 1024;
        } else {
            str4 = str2;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str3) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(692914922, i15, -1, "com.eg.shareduicomponents.discovery.flightoffercard.BadgeOrSpacer (FlightOfferCard.kt:111)");
            }
            CollectionOfferTile.Badge badge3 = (!m99166G(badge2) || str3 == null || str3.length() == 0) ? null : badge2;
            final EgdsStandardBadge egdsStandardBadge = badge3 != null ? badge3.getEgdsStandardBadge() : null;
            float f14 = egdsStandardBadge != null ? 1.0f : 0.0f;
            final EgdsStandardBadge egdsStandardBadge2 = egdsStandardBadge == null ? new EgdsStandardBadge(null, null, "", null, str4, null, null) : egdsStandardBadge;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            Modifier modifierM12816a = C3073a.m12816a(C3519q2.m15206a(interfaceC2039q.mo7548c(companion, companion2.m12807j()), "Flight Offer Card " + str + " Flight badge"), f14);
            interfaceC3048aMo12172C.mo12271u(1763651886);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(egdsStandardBadge) | interfaceC3048aMo12172C.mo12203Q(egdsStandardBadge2);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: i02.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C33459m.m99181n(egdsStandardBadge, egdsStandardBadge2, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM12816a, (Function1) objMo12199O);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion2.m12807j(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241495c);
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
            C35325f.m105605c(null, egdsStandardBadge2, null, interfaceC3048aMo12172C, 0, 5);
            C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            C18465v0.m46468a(str3 == null ? "" : str3, new AbstractC52073a.a(EnumC52076d.f208148e, EnumC52075c.f208134e, 0, null, 12, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.a.f208125f << 3, 60);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final CollectionOfferTile.Badge badge4 = badge2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: i02.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33459m.m99182o(interfaceC2039q, badge4, str, str2, str3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m99181n(EgdsStandardBadge egdsStandardBadge, EgdsStandardBadge egdsStandardBadge2, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        if (egdsStandardBadge == null) {
            C77035t.m241675z(clearAndSetSemantics);
        } else {
            String accessibility = egdsStandardBadge2.getAccessibility();
            if (accessibility == null && (accessibility = egdsStandardBadge2.getText()) == null) {
                accessibility = "";
            }
            C77035t.m241632d0(clearAndSetSemantics, accessibility);
        }
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m99182o(InterfaceC2039q interfaceC2039q, CollectionOfferTile.Badge badge, String str, String str2, String str3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m99180m(interfaceC2039q, badge, str, str2, str3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m99183p(Modifier modifier, @NotNull final CollectionOfferTile offerTile, @NotNull final String cardIdentifier, @NotNull final Function0<Unit> onClick, final String str, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        Modifier modifier3;
        Intrinsics.checkNotNullParameter(offerTile, "offerTile");
        Intrinsics.checkNotNullParameter(cardIdentifier, "cardIdentifier");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(997766195);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(offerTile) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(cardIdentifier) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(997766195, i16, -1, "com.eg.shareduicomponents.discovery.flightoffercard.FlightOfferCard (FlightOfferCard.kt:57)");
            }
            modifier3 = modifier4;
            C18436j.m46020j(true, C3519q2.m15206a(modifier4, "Flight Offer Card " + cardIdentifier), onClick, null, null, false, false, false, null, null, C76975c.m241308e(1935303797, true, new a(offerTile, cardIdentifier, str), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i16 >> 3) & 896) | 6, 6, 1016);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final Modifier modifier5 = modifier3;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: i02.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33459m.m99184q(modifier5, offerTile, cardIdentifier, onClick, str, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m99184q(Modifier modifier, CollectionOfferTile collectionOfferTile, String str, Function0 function0, String str2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m99183p(modifier, collectionOfferTile, str, function0, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m99185r(final CollectionOfferTile.Option option, final String str, final int i14, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1317446034);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(option) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1317446034, i16, -1, "com.eg.shareduicomponents.discovery.flightoffercard.Option (FlightOfferCard.kt:161)");
            }
            C31142c.m92873b(C3519q2.m15206a(Modifier.INSTANCE, "Flight Offer Card " + str + " Flight Offer Journey " + i14), option.getCollectionOfferTileOption(), interfaceC3048aMo12172C, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: i02.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33459m.m99186s(option, str, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m99186s(CollectionOfferTile.Option option, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m99185r(option, str, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m99187t(@NotNull final Modifier modifier, @NotNull final CollectionOfferTile.Price price, InterfaceC3070c.b bVar, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(price, "price");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2111942815);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(price) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(bVar) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                bVar = InterfaceC3070c.INSTANCE.m12807j();
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2111942815, i16, -1, "com.eg.shareduicomponents.discovery.flightoffercard.VerticalPrice (FlightOfferCard.kt:173)");
            }
            final EgdsSpannableText egdsSpannableText = price.getEgdsSpannableText();
            interfaceC3048aMo12172C.mo12271u(-1690622842);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(egdsSpannableText);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: i02.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C33459m.m99189v(egdsSpannableText, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifier, (Function1) objMo12199O);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVar, interfaceC3048aMo12172C, ((i16 & 896) >> 3) & 112);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241495c);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            if (egdsSpannableText.m87961d().isEmpty()) {
                interfaceC3048aMo12172C.mo12271u(-227232340);
                m99190w(egdsSpannableText.m87960c(), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-227336035);
                m99160A(egdsSpannableText.m87961d(), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final InterfaceC3070c.b bVar2 = bVar;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: i02.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33459m.m99188u(modifier, price, bVar2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m99188u(Modifier modifier, CollectionOfferTile.Price price, InterfaceC3070c.b bVar, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m99187t(modifier, price, bVar, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m99189v(EgdsSpannableText egdsSpannableText, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, egdsSpannableText.getText());
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m99190w(final List<EgdsSpannableText.Content> list, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(93552049);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(93552049, i15, -1, "com.eg.shareduicomponents.discovery.flightoffercard.VerticalPriceContents (FlightOfferCard.kt:220)");
            }
            for (EgdsSpannableText.Content content : list) {
                EgdsGraphicText egdsGraphicText = content.getEgdsGraphicText();
                interfaceC3048aMo12172C.mo12271u(-78324258);
                if (egdsGraphicText != null) {
                    C62928j.m195884k(null, 0.0f, egdsGraphicText, null, null, interfaceC3048aMo12172C, 0, 27);
                }
                interfaceC3048aMo12172C.mo12262r();
                EgdsHeading egdsHeading = content.getEgdsHeading();
                interfaceC3048aMo12172C.mo12271u(-78321169);
                if (egdsHeading != null) {
                    C62931l.m195906b(null, egdsHeading, null, null, 0, interfaceC3048aMo12172C, 0, 29);
                }
                interfaceC3048aMo12172C.mo12262r();
                EgdsParagraph egdsParagraph = content.getEgdsParagraph();
                interfaceC3048aMo12172C.mo12271u(-78318470);
                if (egdsParagraph != null) {
                    InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                    C62940u.m195924b(null, null, false, null, null, 0, egdsParagraph, interfaceC3048a2, 0, 63);
                    interfaceC3048aMo12172C = interfaceC3048a2;
                }
                interfaceC3048aMo12172C.mo12262r();
                EgdsIconText egdsIconText = content.getEgdsIconText();
                interfaceC3048aMo12172C.mo12271u(-78315472);
                if (egdsIconText != null) {
                    InterfaceC3048a interfaceC3048a3 = interfaceC3048aMo12172C;
                    C62934o.m195910c(null, egdsIconText, 0.0f, null, interfaceC3048a3, 0, 13);
                    interfaceC3048aMo12172C = interfaceC3048a3;
                }
                interfaceC3048aMo12172C.mo12262r();
                EgdsInlineLink egdsInlineLink = content.getEgdsInlineLink();
                interfaceC3048aMo12172C.mo12271u(-78312704);
                if (egdsInlineLink != null) {
                    interfaceC3048aMo12172C.mo12271u(377096189);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: i02.l
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C33459m.m99191x();
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    InterfaceC3048a interfaceC3048a4 = interfaceC3048aMo12172C;
                    C62938s.m195917d(egdsInlineLink, (Function0) objMo12199O, null, interfaceC3048a4, 48, 4);
                    interfaceC3048aMo12172C = interfaceC3048a4;
                }
                interfaceC3048aMo12172C.mo12262r();
                EgdsPlainText egdsPlainText = content.getEgdsPlainText();
                interfaceC3048aMo12172C.mo12271u(-78309408);
                if (egdsPlainText != null) {
                    C62942w.m195928b(egdsPlainText, null, 0, 0, new AbstractC52073a.b(null, null, 0, null, 15, null), interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 12, 14);
                }
                interfaceC3048aMo12172C.mo12262r();
                EgdsStylizedText egdsStylizedText = content.getEgdsStylizedText();
                interfaceC3048aMo12172C.mo12271u(-78304040);
                if (egdsStylizedText != null) {
                    C62919e0.m195855b(null, m99167H(egdsStylizedText), 0, 0, 0, interfaceC3048aMo12172C, 0, 29);
                }
                interfaceC3048aMo12172C.mo12262r();
                EgdsStandardLink egdsStandardLink = content.getEgdsStandardLink();
                interfaceC3048aMo12172C.mo12271u(-78298974);
                if (egdsStandardLink != null) {
                    interfaceC3048aMo12172C.mo12271u(377109981);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function0() { // from class: i02.b
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C33459m.m99192y();
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C62915c0.m195844f(egdsStandardLink, (Function0) objMo12199O2, null, 0.0f, null, interfaceC3048aMo12172C, 48, 28);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: i02.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33459m.m99193z(list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m99191x() {
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m99192y() {
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m99193z(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m99190w(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
