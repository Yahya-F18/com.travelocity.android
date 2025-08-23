package mg2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2042r0;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.EnumC2048t0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bd3.AbstractC6420a;
import bd3.AbstractC6422c;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21571b;
import db3.C21575f;
import ge.EgdsStylizedText;
import hq1.C32718a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.Image;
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
import md3.EnumC52076d;
import mg2.C52227l;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qq1.C62919e0;
import rz2.C66903q;
import s72.C68042r;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sy.OfferCategory;
import sy.OfferCategoryMessage;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vq1.C78226i;
import xa3.C81911b;

/* compiled from: OfferCategoryCard.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a/\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a!\u0010\t\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lsy/pa;", "offerCategory", "Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/Modifier;", "modifier", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lsy/pa;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "e", "(Lsy/pa;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mg2.l */
/* loaded from: classes19.dex */
public final class C52227l {

    /* compiled from: OfferCategoryCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: mg2.l$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f209106d;

        /* renamed from: e */
        public final /* synthetic */ OfferCategory f209107e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f209108f;

        /* compiled from: OfferCategoryCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: mg2.l$a$a, reason: collision with other inner class name */
        public static final class C89973a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ OfferCategory f209109d;

            public C89973a(OfferCategory offerCategory) {
                this.f209109d = offerCategory;
            }

            /* renamed from: a */
            public final void m164276a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1183548778, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.offercategory.OfferCategoryCard.<anonymous>.<anonymous> (OfferCategoryCard.kt:52)");
                }
                C52227l.m164268e(this.f209109d, null, interfaceC3048a, 0, 2);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m164276a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public a(Modifier modifier, OfferCategory offerCategory, Function0<Unit> function0) {
            this.f209106d = modifier;
            this.f209107e = offerCategory;
            this.f209108f = function0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public static final Unit m164273i(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m164274k(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics) {
            C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m164275h(InterfaceC3048a interfaceC3048a, int i14) {
            Modifier modifierM245677h;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1785946288, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.offercategory.OfferCategoryCard.<anonymous> (OfferCategoryCard.kt:46)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking();
            EGDSCardAttributes eGDSCardAttributes = new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(1183548778, true, new C89973a(this.f209107e), interfaceC3048a, 54), 2, null), null, null, null, null, false, false, WebSocketProtocol.PAYLOAD_SHORT, null);
            interfaceC3048a.mo12271u(-2089047853);
            Modifier modifierM7555a = C2042r0.m7555a(this.f209106d, EnumC2048t0.Min);
            interfaceC3048a.mo12271u(-2089050594);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function1() { // from class: mg2.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C52227l.a.m164273i((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241497e(modifierM7555a, true, (Function1) objMo12199O), "OfferCategoryCard");
            OfferCategory.ImpressionAnalytics impressionAnalytics = this.f209107e.getImpressionAnalytics();
            final ClientSideAnalytics clientSideAnalytics = impressionAnalytics != null ? impressionAnalytics.getClientSideAnalytics() : null;
            if (clientSideAnalytics != null) {
                Modifier.Companion companion2 = Modifier.INSTANCE;
                String string = clientSideAnalytics.toString();
                interfaceC3048a.mo12271u(94615645);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(tracking) | interfaceC3048a.mo12203Q(clientSideAnalytics);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: mg2.k
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C52227l.a.m164274k(tracking, clientSideAnalytics);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                modifierM245677h = C78226i.m245677h(companion2, string, false, false, (Function0) objMo12199O2, 6, null);
            } else {
                modifierM245677h = Modifier.INSTANCE;
            }
            Modifier modifierThen = modifierM15206a.then(modifierM245677h);
            interfaceC3048a.mo12262r();
            C18436j.m46018h(eGDSCardAttributes, modifierThen, this.f209108f, interfaceC3048a, EGDSCardAttributes.f272704i, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m164275h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: OfferCategoryCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: mg2.l$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ OfferCategory f209110d;

        public b(OfferCategory offerCategory) {
            this.f209110d = offerCategory;
        }

        /* renamed from: a */
        public final void m164277a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(324932125, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.offercategory.OfferCategoryCardContent.<anonymous> (OfferCategoryCard.kt:79)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7348k = C1998d1.m7348k(companion, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b));
            OfferCategory offerCategory = this.f209110d;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7348k);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18465v0.m46468a(offerCategory.getHeading().getText(), new AbstractC52073a.f(EnumC52076d.f208149f, null, 0, null, 14, null), C3519q2.m15206a(companion, "OfferCategoryCardHeading"), 0, 0, null, interfaceC3048a, (AbstractC52073a.f.f208130f << 3) | 384, 56);
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            List<OfferCategory.Message> listM221439e = offerCategory.m221439e();
            interfaceC3048a2.mo12271u(-1975825604);
            if (listM221439e != null) {
                interfaceC3048a2.mo12271u(-1975820418);
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = listM221439e.iterator();
                while (it.hasNext()) {
                    OfferCategoryMessage.Message message = ((OfferCategory.Message) it.next()).getOfferCategoryMessage().getMessage();
                    EgdsStylizedText egdsStylizedText = message != null ? message.getEgdsStylizedText() : null;
                    if (egdsStylizedText != null) {
                        arrayList.add(egdsStylizedText);
                    }
                }
                Iterator it4 = arrayList.iterator();
                while (it4.hasNext()) {
                    C62919e0.m195855b(C3519q2.m15206a(Modifier.INSTANCE, "OfferCategoryCardMessage"), (EgdsStylizedText) it4.next(), 0, 0, 0, interfaceC3048a2, 6, 28);
                    interfaceC3048a2 = interfaceC3048a;
                }
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m164277a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: OfferCategoryCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mg2.l$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ OfferCategory f209111d;

        public c(OfferCategory offerCategory) {
            this.f209111d = offerCategory;
        }

        /* renamed from: a */
        public final void m164278a(InterfaceC3048a interfaceC3048a, int i14) {
            OfferCategory.OnImage onImage;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-357136625, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.offercategory.OfferCategoryCardContent.<anonymous> (OfferCategoryCard.kt:104)");
            }
            OfferCategory.Media media = this.f209111d.getMedia();
            Image image = (media == null || (onImage = media.getOnImage()) == null) ? null : onImage.getImage();
            String strM120543g = image != null ? image.m120543g() : null;
            if (strM120543g == null) {
                strM120543g = "";
            }
            C18399a0.m45666b(new AbstractC62206h.Remote(strM120543g, false, null, false, 14, null), null, null, new AbstractC62205g.FillMaximumSize(0.0f, 1, null), C32718a.m96930d(image != null ? image.m120540d() : null, EnumC62199a.f247570g), null, null, 0, false, null, null, null, null, interfaceC3048a, 0, 0, 8166);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m164278a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: c */
    public static final void m164266c(@NotNull final OfferCategory offerCategory, @NotNull final Function0<Unit> onClick, Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(offerCategory, "offerCategory");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1398235396);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(offerCategory) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1398235396, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.offercategory.OfferCategoryCard (OfferCategoryCard.kt:43)");
            }
            C21575f.m63405d(C21571b.m63344a(interfaceC3048aMo12172C, 0), C76975c.m241308e(1785946288, true, new a(modifier, offerCategory, onClick), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mg2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C52227l.m164267d(offerCategory, onClick, modifier2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m164267d(OfferCategory offerCategory, Function0 function0, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m164266c(offerCategory, function0, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final void m164268e(final OfferCategory offerCategory, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-295195961);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(offerCategory) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier2 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-295195961, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.offercategory.OfferCategoryCardContent (OfferCategoryCard.kt:75)");
            }
            C81911b.m259384a(new AbstractC6422c.a(new AbstractC6420a.b(C76975c.m241308e(324932125, true, new b(offerCategory), interfaceC3048aMo12172C, 54))), modifier2, C76975c.m241308e(-357136625, true, new c(offerCategory), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, AbstractC6422c.a.f33425b | 384 | (i16 & 112), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier = modifier2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mg2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C52227l.m164269f(offerCategory, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m164269f(OfferCategory offerCategory, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m164268e(offerCategory, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
