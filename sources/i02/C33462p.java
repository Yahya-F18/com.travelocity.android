package i02;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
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
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import d02.C21040b;
import ge.EgdsStandardBadge;
import h02.C31146g;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p189du.CollectionOfferTile;
import p658v0.C76975c;
import t02.C71272a0;
import yz1.C86406n;

/* compiled from: FlightOfferCardV2.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u001aA\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0015\u0010\u000e\u001a\u00020\r*\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a'\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ldu/s;", "offerTile", "", "cardIdentifier", "Lkotlin/Function0;", "", "onClick", "badgeSize", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Ldu/s;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Ldu/s$a;", "", "i", "(Ldu/s$a;)Z", "Ldu/s$e;", "option", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "e", "(Ldu/s$e;Ljava/lang/String;ILandroidx/compose/runtime/a;I)V", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: i02.p */
/* loaded from: classes19.dex */
public final class C33462p {

    /* compiled from: FlightOfferCardV2.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: i02.p$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CollectionOfferTile f126323d;

        /* renamed from: e */
        public final /* synthetic */ String f126324e;

        /* renamed from: f */
        public final /* synthetic */ String f126325f;

        public a(CollectionOfferTile collectionOfferTile, String str, String str2) {
            this.f126323d = collectionOfferTile;
            this.f126324e = str;
            this.f126325f = str2;
        }

        /* renamed from: a */
        public final void m99204a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            String timeFoundAgo;
            Intrinsics.checkNotNullParameter(it, "it");
            int i15 = (i14 & 6) == 0 ? i14 | (interfaceC3048a.mo12268t(it) ? 4 : 2) : i14;
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1260687733, i15, -1, "com.eg.shareduicomponents.discovery.flightoffercard.FlightOfferCardV2.<anonymous> (FlightOfferCardV2.kt:38)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7347j(companion, it), 0.0f, 1, null);
            CollectionOfferTile collectionOfferTile = this.f126323d;
            String str = this.f126324e;
            String str2 = this.f126325f;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7573h);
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
            C21040b.m61734b(companion, collectionOfferTile, interfaceC3048a, 6, 0);
            interfaceC3048a.mo12271u(223968188);
            int i16 = 0;
            for (Object obj : collectionOfferTile.m68051e()) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    C41063f.m123537x();
                }
                C33462p.m99199e((CollectionOfferTile.Option) obj, str, i16, interfaceC3048a, 0);
                interfaceC3048a.mo12271u(223974870);
                if (i16 != C41063f.m123529p(collectionOfferTile.m68051e())) {
                    C18452r.m46347a(C1998d1.m7350m(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), 1, null), interfaceC3048a, 0);
                }
                interfaceC3048a.mo12262r();
                i16 = i17;
            }
            interfaceC3048a.mo12262r();
            Modifier.Companion companion3 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion3, c18518c.m48152F5(interfaceC3048a, i18)), interfaceC3048a, 0);
            InterfaceC3070c.Companion companion4 = InterfaceC3070c.INSTANCE;
            C71272a0.m222934b(c2044s.mo7548c(companion3, companion4.m12808k()), str, collectionOfferTile, null, interfaceC3048a, 0, 8);
            interfaceC3048a.mo12271u(223996007);
            if (str2 != null) {
                C2049t1.m7612a(C2043r1.m7574i(companion3, c18518c.m48517z5(interfaceC3048a, i18)), interfaceC3048a, 0);
                CollectionOfferTile.Badge badge = collectionOfferTile.getBadge();
                if (!C33462p.m99203i(badge) || (timeFoundAgo = collectionOfferTile.getTimeFoundAgo()) == null || timeFoundAgo.length() == 0) {
                    badge = null;
                }
                EgdsStandardBadge egdsStandardBadge = badge != null ? badge.getEgdsStandardBadge() : null;
                if (egdsStandardBadge != null) {
                    interfaceC3048a.mo12271u(-1645761610);
                    C86406n.m271138h(c2044s, egdsStandardBadge, str, collectionOfferTile.getTimeFoundAgo(), companion4.m12808k(), interfaceC3048a, 24582, 0);
                    interfaceC3048a.mo12262r();
                } else {
                    interfaceC3048a.mo12271u(-1645465870);
                    C86406n.m271135e(c2044s, str2, str, companion4.m12808k(), interfaceC3048a, 3078, 0);
                    interfaceC3048a.mo12262r();
                }
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m99204a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: c */
    public static final void m99197c(Modifier modifier, @NotNull final CollectionOfferTile offerTile, @NotNull final String cardIdentifier, @NotNull final Function0<Unit> onClick, final String str, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        Modifier modifier3;
        Intrinsics.checkNotNullParameter(offerTile, "offerTile");
        Intrinsics.checkNotNullParameter(cardIdentifier, "cardIdentifier");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(939053619);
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
                C3049b.m12472S(939053619, i16, -1, "com.eg.shareduicomponents.discovery.flightoffercard.FlightOfferCardV2 (FlightOfferCardV2.kt:32)");
            }
            modifier3 = modifier4;
            C18436j.m46020j(true, C3519q2.m15206a(modifier4, "Flight Offer Card V2 " + cardIdentifier), onClick, null, null, false, false, false, null, null, C76975c.m241308e(1260687733, true, new a(offerTile, cardIdentifier, str), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i16 >> 3) & 896) | 6, 6, 1016);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final Modifier modifier5 = modifier3;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: i02.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33462p.m99198d(modifier5, offerTile, cardIdentifier, onClick, str, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m99198d(Modifier modifier, CollectionOfferTile collectionOfferTile, String str, Function0 function0, String str2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m99197c(modifier, collectionOfferTile, str, function0, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final void m99199e(final CollectionOfferTile.Option option, final String str, final int i14, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-914534730);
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
                C3049b.m12472S(-914534730, i16, -1, "com.eg.shareduicomponents.discovery.flightoffercard.Option (FlightOfferCardV2.kt:102)");
            }
            C31146g.m92879d(C3519q2.m15206a(Modifier.INSTANCE, "Flight Offer Card " + str + " Flight Offer Journey " + i14), option.getCollectionOfferTileOption(), interfaceC3048aMo12172C, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: i02.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33462p.m99200f(option, str, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m99200f(CollectionOfferTile.Option option, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m99199e(option, str, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final boolean m99203i(CollectionOfferTile.Badge badge) {
        if (badge == null) {
            return false;
        }
        if (badge.getEgdsStandardBadge().getGraphic() != null) {
            return true;
        }
        String text = badge.getEgdsStandardBadge().getText();
        return (text == null || text.length() == 0) ? false : true;
    }
}
