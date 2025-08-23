package zz1;

import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c02.AbstractC7318s;
import c02.GuestRatingBadgeConfig;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import fo.CollectionLodgingCarouselComponentLoadQuery;
import ge.EgdsBadge;
import java.util.Iterator;
import java.util.List;
import jo.DiscoveryCard;
import jo.DiscoveryClientSideAnalytics;
import jo.DiscoveryRatingSummary;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53473n2;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l02.C42587f;
import ma3.EnumC46542e;
import md0.EnumC46996bm;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p307i2.C33520k;
import p307i2.C33529t;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p607t1.C71327f;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.TextLayoutResult;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62199a;
import qc3.EnumC62203e;
import r02.C63526g;
import sy.PropertyPrice;
import t02.C71291s;
import u02.C74620k;
import u02.C74624o;
import vq1.C78233p;
import vq1.ComposableSize;
import yz1.C86394b;
import yz1.EnumC86395c;

/* compiled from: CollectionHeroCard.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aE\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0007¢\u0006\u0004\b\f\u0010\r\u001a/\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a-\u0010\u0015\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001f\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a'\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a'\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001f\u0010\u001f\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u001f\u0010 \u001a\u001f\u0010!\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b!\u0010\"\u001a\u0017\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\u0006H\u0003¢\u0006\u0004\b%\u0010&¨\u0006.²\u0006\f\u0010\u000f\u001a\u00020\u000e8\nX\u008a\u0084\u0002²\u0006\u000e\u0010'\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010(\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010)\u001a\u00020\u00178\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010+\u001a\u0004\u0018\u00010*8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010-\u001a\u0004\u0018\u00010,8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lfo/b$q1;", "tile", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lma3/e;", "sizeClass", "Lkotlin/Function1;", "Lc02/s;", "", "interaction", "s", "(Landroidx/compose/ui/Modifier;Lfo/b$q1;ILma3/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ljo/b2;", "discoveryCard", "q", "(Ljo/b2;Lfo/b$q1;ILma3/e;Landroidx/compose/runtime/a;I)V", "", "Lfo/b$c;", "badges", "E", "(Ljo/b2;ILjava/util/List;Landroidx/compose/runtime/a;I)V", "", TextNodeElement.JSON_PROPERTY_TEXT, "O", "(Ljava/lang/String;ILandroidx/compose/runtime/a;I)V", "Q", "(Ljava/lang/String;Lma3/e;ILandroidx/compose/runtime/a;I)V", "M", "(Lfo/b$q1;Ljo/b2;ILandroidx/compose/runtime/a;I)V", "I", "(Ljo/b2;ILandroidx/compose/runtime/a;I)V", "K", "(Lfo/b$q1;ILandroidx/compose/runtime/a;I)V", "windowWidthSizeClass", "Lmd3/a;", "Z", "(Lma3/e;Landroidx/compose/runtime/a;I)Lmd3/a;", "cardHeight", "cardWidth", "titleToRender", "Ll2/h;", OTUXParamsKeys.OT_UX_HEIGHT, "Ll2/r;", "previousSize", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zz1.q */
/* loaded from: classes19.dex */
public final class C89000q {

    /* compiled from: CollectionHeroCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zz1.q$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f368011a;

        static {
            int[] iArr = new int[EnumC46542e.values().length];
            try {
                iArr[EnumC46542e.f187004e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f368011a = iArr;
        }
    }

    /* renamed from: A */
    public static final int m279602A(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: B */
    public static final void m279603B(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: C */
    public static final int m279604C(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: D */
    public static final void m279605D(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: E */
    public static final void m279606E(final DiscoveryCard discoveryCard, int i14, final List<CollectionLodgingCarouselComponentLoadQuery.Badge> list, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048a2;
        final int i17;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1065031325);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(discoveryCard) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(list) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            i17 = i14;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1065031325, i16, -1, "com.eg.shareduicomponents.discovery.card.Media (CollectionHeroCard.kt:160)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            EGDSImageRoundCorner eGDSImageRoundCorner = new EGDSImageRoundCorner(EnumC62203e.f247604e, null, 2, null);
            Modifier modifierM12843a = C3080h.m12843a(companion, C2329e.m8720d(C71327f.m223050a(C18376R.dimen.corner_radius__2x, interfaceC3048aMo12172C, 0)));
            EnumC62199a enumC62199a = EnumC62199a.f247569f;
            interfaceC3048aMo12172C.mo12271u(25889093);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion4 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion4.m12453a()) {
                objMo12199O = new Function0() { // from class: zz1.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C89000q.m279607F();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(25890085);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion4.m12453a()) {
                objMo12199O2 = new Function0() { // from class: zz1.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C89000q.m279608G();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C42587f.m134182e(discoveryCard, eGDSImageRoundCorner, null, modifierM12843a, enumC62199a, i14, function0, (Function0) objMo12199O2, null, false, interfaceC3048a2, (i16 & 14) | 14180400 | ((i16 << 12) & 458752), 772);
            i17 = i14;
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion, C42759h.m134762p(c18518c.m48112A5(interfaceC3048a2, i18) + c18518c.m48469t5(interfaceC3048a2, i18)), C42759h.m134762p(c18518c.m48120B5(interfaceC3048a2, i18) + c18518c.m48469t5(interfaceC3048a2, i18)), 0.0f, 0.0f, 12, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), companion2.m12809l(), interfaceC3048a2, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, modifierM7352o);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048a2.mo12271u(-2126245046);
            Iterator<T> it = list.iterator();
            int i19 = 0;
            while (it.hasNext()) {
                InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                C86394b.m271118b(((CollectionLodgingCarouselComponentLoadQuery.Badge) it.next()).getEgdsBadge(), EnumC86395c.f356559d, String.valueOf(i17), i19, null, C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048a2, C18518c.f60318b), 0.0f, 11, null), interfaceC3048a3, 24624, 0);
                interfaceC3048a2 = interfaceC3048a3;
                i19++;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zz1.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C89000q.m279609H(discoveryCard, i17, list, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F */
    public static final Unit m279607F() {
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m279608G() {
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m279609H(DiscoveryCard discoveryCard, int i14, List list, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m279606E(discoveryCard, i14, list, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m279610I(final DiscoveryCard discoveryCard, final int i14, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048a2;
        DiscoveryCard.LegacyPrice legacyPrice;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(916634502);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(discoveryCard) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(916634502, i16, -1, "com.eg.shareduicomponents.discovery.card.Price (CollectionHeroCard.kt:297)");
            }
            DiscoveryCard.OnGenericDiscoveryCard onGenericDiscoveryCard = discoveryCard.getOnGenericDiscoveryCard();
            PropertyPrice propertyPrice = (onGenericDiscoveryCard == null || (legacyPrice = onGenericDiscoveryCard.getLegacyPrice()) == null) ? null : legacyPrice.getPropertyPrice();
            if (propertyPrice == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                String strValueOf = String.valueOf(i14);
                InterfaceC3070c.b bVarM12808k = InterfaceC3070c.INSTANCE.m12808k();
                EnumC52075c enumC52075c = EnumC52075c.f208141l;
                AbstractC52073a.e eVar = new AbstractC52073a.e(EnumC52076d.f208149f, enumC52075c, 0, null, 12, null);
                EnumC52076d enumC52076d = EnumC52076d.f208148e;
                C33520k.Companion companion = C33520k.INSTANCE;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C71291s.m222963f(propertyPrice, strValueOf, bVarM12808k, null, null, modifierM7352o, null, null, eVar, enumC52075c, null, new AbstractC52073a.d(enumC52076d, enumC52075c, 0, companion.m99539b().m99537f(companion.m99541d()), 4, null), null, false, null, null, interfaceC3048a2, (AbstractC52073a.e.f208129f << 24) | 805306752, AbstractC52073a.d.f208128f << 3, 62680);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zz1.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C89000q.m279611J(discoveryCard, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final Unit m279611J(DiscoveryCard discoveryCard, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m279610I(discoveryCard, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final void m279612K(final CollectionLodgingCarouselComponentLoadQuery.Tile tile, final int i14, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-81766485);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(tile) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-81766485, i16, -1, "com.eg.shareduicomponents.discovery.card.PriceBadge (CollectionHeroCard.kt:322)");
            }
            CollectionLodgingCarouselComponentLoadQuery.Badge1 badge = tile.getOnIncentivesMediaTile().getPrice().getOnIncentivesMediaTilePrice().getBadge();
            EgdsBadge egdsBadge = badge != null ? badge.getEgdsBadge() : null;
            if (egdsBadge != null) {
                C86394b.m271118b(egdsBadge, EnumC86395c.f356560e, String.valueOf(i14), 0, null, C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, 27696, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zz1.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C89000q.m279613L(tile, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: L */
    public static final Unit m279613L(CollectionLodgingCarouselComponentLoadQuery.Tile tile, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m279612K(tile, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final void m279614M(final CollectionLodgingCarouselComponentLoadQuery.Tile tile, final DiscoveryCard discoveryCard, final int i14, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        DiscoveryCard.Rating rating;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1319203290);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(tile) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(discoveryCard) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1319203290, i16, -1, "com.eg.shareduicomponents.discovery.card.Rating (CollectionHeroCard.kt:255)");
            }
            CollectionLodgingCarouselComponentLoadQuery.ProductRatingSummary productRatingSummary = tile.getOnIncentivesMediaTile().getProductRatingSummary();
            DiscoveryRatingSummary discoveryRatingSummary = null;
            DiscoveryRatingSummary discoveryRatingSummary2 = productRatingSummary != null ? productRatingSummary.getDiscoveryRatingSummary() : null;
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i17), 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i17), 5, null);
            if (discoveryRatingSummary2 != null) {
                interfaceC3048aMo12172C.mo12271u(-205270543);
                String strValueOf = String.valueOf(i14);
                EnumC52075c enumC52075c = EnumC52075c.f208141l;
                C74620k.m234715m(discoveryRatingSummary2, strValueOf, modifierM7352o, new GuestRatingBadgeConfig(new AbstractC52073a.c(EnumC52076d.f208149f, enumC52075c, 0, null, 12, null), null, true, 2, null), enumC52075c, false, interfaceC3048aMo12172C, (AbstractC52073a.f208120e << 9) | 24576, 32);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-204735762);
                DiscoveryCard.OnGenericDiscoveryCard onGenericDiscoveryCard = discoveryCard.getOnGenericDiscoveryCard();
                if (onGenericDiscoveryCard != null && (rating = onGenericDiscoveryCard.getRating()) != null) {
                    discoveryRatingSummary = rating.getDiscoveryRatingSummary();
                }
                if (discoveryRatingSummary != null) {
                    AbstractC52073a.b bVar = new AbstractC52073a.b(EnumC52076d.f208148e, EnumC52075c.f208141l, 0, null, 12, null);
                    String strValueOf2 = String.valueOf(i14);
                    int i18 = AbstractC52073a.b.f208126f;
                    C74624o.m234728d(discoveryRatingSummary, strValueOf2, modifierM7352o, bVar, bVar, bVar, interfaceC3048aMo12172C, (i18 << 15) | (i18 << 9) | (i18 << 12), 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zz1.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C89000q.m279615N(tile, discoveryCard, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: N */
    public static final Unit m279615N(CollectionLodgingCarouselComponentLoadQuery.Tile tile, DiscoveryCard discoveryCard, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m279614M(tile, discoveryCard, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final void m279616O(@NotNull final String text, final int i14, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(text, "text");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-545519034);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(text) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-545519034, i16, -1, "com.eg.shareduicomponents.discovery.card.SubTitle (CollectionHeroCard.kt:196)");
            }
            C18465v0.m46468a(text, new AbstractC52073a.b(EnumC52076d.f208148e, EnumC52075c.f208141l, 0, null, 12, null), C3519q2.m15206a(Modifier.INSTANCE, "Discovery Heading subTitle " + i14), C33529t.INSTANCE.m99604b(), 1, null, interfaceC3048aMo12172C, (i16 & 14) | 27648 | (AbstractC52073a.b.f208126f << 3), 32);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zz1.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C89000q.m279617P(text, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: P */
    public static final Unit m279617P(String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m279616O(str, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final void m279618Q(@NotNull final String text, @NotNull final EnumC46542e sizeClass, final int i14, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(sizeClass, "sizeClass");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(236982971);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(text) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(sizeClass) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(236982971, i16, -1, "com.eg.shareduicomponents.discovery.card.Title (CollectionHeroCard.kt:215)");
            }
            interfaceC3048aMo12172C.mo12271u(600808991);
            int i17 = i16 & 14;
            boolean z14 = i17 == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(text, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(600811007);
            boolean z15 = i17 == 4;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(600813375);
            boolean z16 = i17 == 4;
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z16 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            final InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g());
            String strM279619R = m279619R(interfaceC53449i1);
            AbstractC52073a abstractC52073aM279627Z = m279627Z(sizeClass, interfaceC3048aMo12172C, (i16 >> 3) & 14);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "Discovery Heading title " + i14);
            C42759h c42759hM279621T = m279621T(interfaceC53449i12);
            Modifier modifierThen = modifierM15206a.then(c42759hM279621T != null ? C2043r1.m7574i(companion, c42759hM279621T.m134769v()) : companion);
            int iM99604b = C33529t.INSTANCE.m99604b();
            interfaceC3048aMo12172C.mo12271u(600830017);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC53449i12) | interfaceC3048aMo12172C.mo12268t(interfaceC53449i13) | interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) | (i17 == 4) | interfaceC3048aMo12172C.mo12268t(interfaceC42755d);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                Function1 function1 = new Function1() { // from class: zz1.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C89000q.m279625X(text, interfaceC42755d, interfaceC53449i12, interfaceC53449i13, interfaceC53449i1, (TextLayoutResult) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function1);
                objMo12199O4 = function1;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18465v0.m46470c(strM279619R, abstractC52073aM279627Z, modifierThen, iM99604b, 2, 2, (Function1) objMo12199O4, interfaceC3048a2, (AbstractC52073a.f208120e << 3) | 224256, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zz1.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C89000q.m279626Y(text, sizeClass, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: R */
    public static final String m279619R(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: S */
    public static final void m279620S(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: T */
    public static final C42759h m279621T(InterfaceC53449i1<C42759h> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: U */
    public static final void m279622U(InterfaceC53449i1<C42759h> interfaceC53449i1, C42759h c42759h) {
        interfaceC53449i1.setValue(c42759h);
    }

    /* renamed from: V */
    public static final C42769r m279623V(InterfaceC53449i1<C42769r> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: W */
    public static final void m279624W(InterfaceC53449i1<C42769r> interfaceC53449i1, C42769r c42769r) {
        interfaceC53449i1.setValue(c42769r);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0055  */
    /* renamed from: X */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit m279625X(java.lang.String r6, p396l2.InterfaceC42755d r7, kotlin.InterfaceC53449i1 r8, kotlin.InterfaceC53449i1 r9, kotlin.InterfaceC53449i1 r10, p724x1.TextLayoutResult r11) {
        /*
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            l2.h r0 = m279621T(r8)
            if (r0 != 0) goto L6b
            int r0 = r11.m257703n()
            r1 = 1
            if (r0 > r1) goto L55
            l2.r r0 = m279623V(r9)
            long r2 = r11.getSize()
            if (r0 != 0) goto L1e
            r0 = 0
            goto L26
        L1e:
            long r4 = r0.getPackedValue()
            boolean r0 = p396l2.C42769r.m134844e(r4, r2)
        L26:
            if (r0 == 0) goto L29
            goto L55
        L29:
            int r6 = r11.m257703n()
            if (r6 != r1) goto L6b
            java.lang.String r6 = m279619R(r10)
            java.lang.String r7 = m279619R(r10)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r6)
            r8.append(r7)
            java.lang.String r6 = r8.toString()
            m279620S(r10, r6)
            long r6 = r11.getSize()
            l2.r r6 = p396l2.C42769r.m134841b(r6)
            m279624W(r9, r6)
            goto L6b
        L55:
            m279620S(r10, r6)
            long r9 = r11.getSize()
            int r6 = p396l2.C42769r.m134845f(r9)
            float r6 = r7.mo6764w(r6)
            l2.h r6 = p396l2.C42759h.m134760k(r6)
            m279622U(r8, r6)
        L6b:
            kotlin.Unit r6 = kotlin.Unit.f159932a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: zz1.C89000q.m279625X(java.lang.String, l2.d, n0.i1, n0.i1, n0.i1, x1.o0):kotlin.Unit");
    }

    /* renamed from: Y */
    public static final Unit m279626Y(String str, EnumC46542e enumC46542e, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m279618Q(str, enumC46542e, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final AbstractC52073a m279627Z(EnumC46542e enumC46542e, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(700191425);
        if (C3049b.m12463J()) {
            C3049b.m12472S(700191425, i14, -1, "com.eg.shareduicomponents.discovery.card.getCardTitleSize (CollectionHeroCard.kt:338)");
        }
        AbstractC52073a dVar = a.f368011a[enumC46542e.ordinal()] == 1 ? new AbstractC52073a.d(EnumC52076d.f208149f, EnumC52075c.f208141l, 0, null, 12, null) : new AbstractC52073a.e(EnumC52076d.f208149f, EnumC52075c.f208141l, 0, null, 12, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return dVar;
    }

    /* renamed from: q */
    public static final void m279644q(final DiscoveryCard discoveryCard, final CollectionLodgingCarouselComponentLoadQuery.Tile tile, final int i14, final EnumC46542e enumC46542e, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1815600345);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(discoveryCard) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(tile) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(enumC46542e) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1815600345, i16, -1, "com.eg.shareduicomponents.discovery.card.CardContent (CollectionHeroCard.kt:125)");
            }
            int i17 = i16 >> 3;
            int i18 = i17 & 112;
            int i19 = (i16 & 14) | i18;
            m279606E(discoveryCard, i14, tile.getOnIncentivesMediaTile().getMedia().getOnIncentivesMedia().m82406a(), interfaceC3048aMo12172C, i19);
            C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            String subTitle = tile.getOnIncentivesMediaTile().getContent().getOnIncentivesTileContent().getSubTitle();
            interfaceC3048aMo12172C.mo12271u(151162175);
            if (subTitle != null) {
                m279616O(subTitle, i14, interfaceC3048aMo12172C, i18);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            int i24 = i16 & 896;
            m279618Q(tile.getOnIncentivesMediaTile().getContent().getOnIncentivesTileContent().getTitle(), enumC46542e, i14, interfaceC3048aMo12172C, ((i16 >> 6) & 112) | i24);
            m279614M(tile, discoveryCard, i14, interfaceC3048aMo12172C, (i17 & 14) | ((i16 << 3) & 112) | i24);
            m279610I(discoveryCard, i14, interfaceC3048aMo12172C, i19);
            m279612K(tile, i14, interfaceC3048aMo12172C, i17 & WebSocketProtocol.PAYLOAD_SHORT);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zz1.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C89000q.m279645r(discoveryCard, tile, i14, enumC46542e, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m279645r(DiscoveryCard discoveryCard, CollectionLodgingCarouselComponentLoadQuery.Tile tile, int i14, EnumC46542e enumC46542e, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m279644q(discoveryCard, tile, i14, enumC46542e, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m279646s(Modifier modifier, @NotNull final CollectionLodgingCarouselComponentLoadQuery.Tile tile, final int i14, @NotNull final EnumC46542e sizeClass, @NotNull final Function1<? super AbstractC7318s, Unit> interaction, InterfaceC3048a interfaceC3048a, final int i15, final int i16) {
        Modifier modifier2;
        int i17;
        Intrinsics.checkNotNullParameter(tile, "tile");
        Intrinsics.checkNotNullParameter(sizeClass, "sizeClass");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2008861526);
        int i18 = i16 & 1;
        if (i18 != 0) {
            i17 = i15 | 6;
            modifier2 = modifier;
        } else if ((i15 & 6) == 0) {
            modifier2 = modifier;
            i17 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i15;
        } else {
            modifier2 = modifier;
            i17 = i15;
        }
        if ((i16 & 2) != 0) {
            i17 |= 48;
        } else if ((i15 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(tile) ? 32 : 16;
        }
        if ((i16 & 4) != 0) {
            i17 |= 384;
        } else if ((i15 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i14) ? 256 : 128;
        }
        if ((i16 & 8) != 0) {
            i17 |= 3072;
        } else if ((i15 & 3072) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(sizeClass) ? 2048 : 1024;
        }
        if ((i16 & 16) != 0) {
            i17 |= 24576;
        } else if ((i15 & 24576) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(interaction) ? 16384 : Segment.SIZE;
        }
        if ((i17 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i18 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2008861526, i17, -1, "com.eg.shareduicomponents.discovery.card.CollectionHeroCard (CollectionHeroCard.kt:67)");
            }
            interfaceC3048aMo12172C.mo12271u(-1956853338);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(tile);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53493s2.m167617d(new Function0() { // from class: zz1.p
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C89000q.m279647t(tile);
                    }
                });
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53426d3 interfaceC53426d3 = (InterfaceC53426d3) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1956845687);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1956843927);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            final InterfaceC53434f1 interfaceC53434f12 = (InterfaceC53434f1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7573h = C2043r1.m7573h(modifier2, 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(-1956839424);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: zz1.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C89000q.m279648u(interfaceC53434f1, interfaceC53434f12, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(modifierM7573h, (Function1) objMo12199O4);
            String referrerId = tile.getOnIncentivesMediaTile().getCardLink().getOnIncentivesActionLink().getClickAnalytics().getReferrerId();
            ComposableSize composableSize = new ComposableSize(m279602A(interfaceC53434f1), m279604C(interfaceC53434f12));
            interfaceC3048aMo12172C.mo12271u(-1956823521);
            int i19 = 57344 & i17;
            int i24 = i17 & 896;
            boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(interfaceC53426d3) | (i19 == 16384) | (i24 == 256);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t2 || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function0() { // from class: zz1.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C89000q.m279649v(interfaceC53426d3, interaction, i14);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM245735z = C78233p.m245735z(modifierM14150a, referrerId, composableSize, false, false, true, null, (Function0) objMo12199O5, 44, null);
            C77024i c77024iM241438h = C77024i.m241438h(C77024i.INSTANCE.m241445a());
            interfaceC3048aMo12172C.mo12271u(-1956814267);
            boolean zMo12268t3 = interfaceC3048aMo12172C.mo12268t(interfaceC53426d3) | (i19 == 16384) | (i24 == 256);
            Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t3 || objMo12199O6 == companion.m12453a()) {
                objMo12199O6 = new Function0() { // from class: zz1.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C89000q.m279650w(interfaceC53426d3, interaction, i14);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O6);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(modifierM245735z, false, null, c77024iM241438h, (Function0) objMo12199O6, 3, null);
            interfaceC3048aMo12172C.mo12271u(-1956807467);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tile);
            Object objMo12199O7 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O7 == companion.m12453a()) {
                objMo12199O7 = new Function1() { // from class: zz1.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C89000q.m279651x(tile, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O7);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM8471d, false, (Function1) objMo12199O7, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241498f);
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
            m279644q(m279652y(interfaceC53426d3), tile, i14, sizeClass, interfaceC3048aMo12172C, i17 & 8176);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier3 = modifier2;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zz1.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C89000q.m279653z(modifier3, tile, i14, sizeClass, interaction, i15, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final DiscoveryCard m279647t(CollectionLodgingCarouselComponentLoadQuery.Tile tile) {
        return C63526g.m197804s(tile, true, EnumC46996bm.f188598j).getDiscoveryCard();
    }

    /* renamed from: u */
    public static final Unit m279648u(InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m279603B(interfaceC53434f1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        m279605D(interfaceC53434f12, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m279649v(InterfaceC53426d3 interfaceC53426d3, Function1 function1, int i14) {
        DiscoveryCard.Impression impression;
        DiscoveryClientSideAnalytics discoveryClientSideAnalytics;
        DiscoveryCard.OnGenericDiscoveryCard onGenericDiscoveryCard = m279652y(interfaceC53426d3).getOnGenericDiscoveryCard();
        if (onGenericDiscoveryCard != null && (impression = onGenericDiscoveryCard.getImpression()) != null && (discoveryClientSideAnalytics = impression.getDiscoveryClientSideAnalytics()) != null) {
            function1.invoke(new AbstractC7318s.l(discoveryClientSideAnalytics, i14));
        }
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m279650w(InterfaceC53426d3 interfaceC53426d3, Function1 function1, int i14) {
        DiscoveryCard.CardAction cardAction;
        DiscoveryCard.OnGenericDiscoveryCard onGenericDiscoveryCard = m279652y(interfaceC53426d3).getOnGenericDiscoveryCard();
        if (onGenericDiscoveryCard != null && (cardAction = onGenericDiscoveryCard.getCardAction()) != null) {
            function1.invoke(new AbstractC7318s.j(cardAction, i14));
        }
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m279651x(CollectionLodgingCarouselComponentLoadQuery.Tile tile, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = tile.getOnIncentivesMediaTile().getCardLink().getOnIncentivesActionLink().getAccessibility();
        if (accessibility != null) {
            C77035t.m241632d0(semantics, accessibility);
        }
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final DiscoveryCard m279652y(InterfaceC53426d3<DiscoveryCard> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: z */
    public static final Unit m279653z(Modifier modifier, CollectionLodgingCarouselComponentLoadQuery.Tile tile, int i14, EnumC46542e enumC46542e, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m279646s(modifier, tile, i14, enumC46542e, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }
}
