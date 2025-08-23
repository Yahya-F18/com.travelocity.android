package md2;

import androidx.compose.foundation.C2258n;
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
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import ge.EgdsCardCarouselItem;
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
import md2.C52054h0;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33529t;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62199a;
import qc3.EnumC62203e;
import sy.PropertyDetailPOI;
import tz2.InterfaceC74590v;

/* compiled from: NeighborhoodCard.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u001a1\u0010\t\u001a\u00020\b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a]\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\r2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lge/q1;", "cardData", "Ll2/h;", "missingHeight", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lmd2/c0;", "neighborhoodViewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lge/q1;FILmd2/c0;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "", "imageUrl", "imageDescription", "title", "id", "content", "e", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;FLmd2/c0;Landroidx/compose/runtime/a;II)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: md2.h0 */
/* loaded from: classes19.dex */
public final class C52054h0 {

    /* compiled from: NeighborhoodCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md2.h0$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C52044c0 f208063d;

        /* renamed from: e */
        public final /* synthetic */ int f208064e;

        /* renamed from: f */
        public final /* synthetic */ String f208065f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f208066g;

        /* renamed from: h */
        public final /* synthetic */ String f208067h;

        /* renamed from: i */
        public final /* synthetic */ String f208068i;

        /* renamed from: j */
        public final /* synthetic */ String f208069j;

        /* renamed from: k */
        public final /* synthetic */ String f208070k;

        /* renamed from: l */
        public final /* synthetic */ float f208071l;

        public a(C52044c0 c52044c0, int i14, String str, InterfaceC74590v interfaceC74590v, String str2, String str3, String str4, String str5, float f14) {
            this.f208063d = c52044c0;
            this.f208064e = i14;
            this.f208065f = str;
            this.f208066g = interfaceC74590v;
            this.f208067h = str2;
            this.f208068i = str3;
            this.f208069j = str4;
            this.f208070k = str5;
            this.f208071l = f14;
        }

        /* renamed from: i */
        public static final Unit m163750i(C52044c0 c52044c0, int i14, String str, InterfaceC74590v interfaceC74590v) {
            c52044c0.m163734s3(i14, str);
            InterfaceC74590v.a.m234672f(interfaceC74590v, "HOT.SR.EXPLORE.NEIGHBORHOOD.module.card.select." + i14, "Explore Neighborhood Module Card Select referrerId", null, null, 12, null);
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m163751k(String str, String str2, int i14, C52044c0 c52044c0, InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241632d0(clearAndSetSemantics, str + ". " + str2);
            C77035t.m241656p0(clearAndSetSemantics, i14 == c52044c0.m163733r3().getValue().intValue());
            C77035t.m241666u0(clearAndSetSemantics, "neighborhoodCard");
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m163752h(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-782005369, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.destinationExplore.NeighborhoodCard.<anonymous> (NeighborhoodCard.kt:77)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C77024i c77024iM241438h = C77024i.m241438h(C77024i.INSTANCE.m241445a());
            interfaceC3048a.mo12271u(1798647583);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f208063d) | interfaceC3048a.mo12283y(this.f208064e) | interfaceC3048a.mo12268t(this.f208065f) | interfaceC3048a.mo12203Q(this.f208066g);
            final C52044c0 c52044c0 = this.f208063d;
            final int i15 = this.f208064e;
            final String str = this.f208065f;
            final InterfaceC74590v interfaceC74590v = this.f208066g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: md2.f0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C52054h0.a.m163750i(c52044c0, i15, str, interfaceC74590v);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(companion, false, null, c77024iM241438h, (Function0) objMo12199O, 3, null);
            interfaceC3048a.mo12271u(1798659296);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f208067h) | interfaceC3048a.mo12268t(this.f208068i) | interfaceC3048a.mo12283y(this.f208064e) | interfaceC3048a.mo12203Q(this.f208063d);
            final String str2 = this.f208067h;
            final String str3 = this.f208068i;
            final int i16 = this.f208064e;
            final C52044c0 c52044c02 = this.f208063d;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: md2.g0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C52054h0.a.m163751k(str2, str3, i16, c52044c02, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM8471d, (Function1) objMo12199O2);
            String str4 = this.f208069j;
            String str5 = this.f208070k;
            float f14 = this.f208071l;
            String str6 = this.f208067h;
            String str7 = this.f208068i;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM241495c);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18399a0.m45666b(new AbstractC62206h.Remote(str4, false, null, false, 14, null), null, str5, new AbstractC62205g.FillMaxWidth(0.0f, 1, null), EnumC62199a.f247568e, new EGDSImageRoundCorner(EnumC62203e.f247604e, null, 2, null), null, 0, false, null, null, null, null, interfaceC3048a, 221184, 0, 8130);
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(companion, c18518c.m48120B5(interfaceC3048a, i17));
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7348k);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C18465v0.m46468a(str6, new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, null, 14, null), null, C33529t.INSTANCE.m99604b(), 1, null, interfaceC3048a, (AbstractC52073a.d.f208128f << 3) | 27648, 36);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48215N4(interfaceC3048a, i17)), interfaceC3048a, 0);
            C18465v0.m46468a(str7, new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 60);
            interfaceC3048a.mo12244l();
            C2049t1.m7612a(C2043r1.m7574i(companion, f14), interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m163752h(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: c */
    public static final void m163744c(final EgdsCardCarouselItem egdsCardCarouselItem, final float f14, final int i14, @NotNull final C52044c0 neighborhoodViewModel, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        EgdsCardCarouselItem.Card card;
        Intrinsics.checkNotNullParameter(neighborhoodViewModel, "neighborhoodViewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1082983484);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(egdsCardCarouselItem) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12277w(f14) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(neighborhoodViewModel) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1082983484, i16, -1, "com.eg.shareduicomponents.lodging.propertyListing.destinationExplore.AdaptiveHeightNeighborhoodCard (NeighborhoodCard.kt:40)");
            }
            PropertyDetailPOI propertyDetailPOI = (egdsCardCarouselItem == null || (card = egdsCardCarouselItem.getCard()) == null) ? null : card.getPropertyDetailPOI();
            if (propertyDetailPOI != null) {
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
                PropertyDetailPOI.Image image = propertyDetailPOI.getImage();
                String url = image != null ? image.getUrl() : null;
                if (url == null) {
                    url = "";
                }
                PropertyDetailPOI.Image image2 = propertyDetailPOI.getImage();
                String description = image2 != null ? image2.getDescription() : null;
                if (description == null) {
                    description = "";
                }
                String title = propertyDetailPOI.getTitle();
                if (title == null) {
                    title = "";
                }
                String id4 = propertyDetailPOI.getId();
                if (id4 == null) {
                    id4 = "";
                }
                String description2 = propertyDetailPOI.getDescription();
                m163746e(null, url, description, title, id4, i14, description2 != null ? description2 : "", f14, neighborhoodViewModel, interfaceC3048aMo12172C, ((i16 << 15) & 234881024) | ((i16 << 9) & 458752) | ((i16 << 18) & 29360128), 1);
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: md2.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C52054h0.m163745d(egdsCardCarouselItem, f14, i14, neighborhoodViewModel, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m163745d(EgdsCardCarouselItem egdsCardCarouselItem, float f14, int i14, C52044c0 c52044c0, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m163744c(egdsCardCarouselItem, f14, i14, c52044c0, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0109  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m163746e(androidx.compose.p019ui.Modifier r28, @org.jetbrains.annotations.NotNull final java.lang.String r29, java.lang.String r30, @org.jetbrains.annotations.NotNull final java.lang.String r31, @org.jetbrains.annotations.NotNull final java.lang.String r32, final int r33, @org.jetbrains.annotations.NotNull final java.lang.String r34, float r35, @org.jetbrains.annotations.NotNull final md2.C52044c0 r36, androidx.compose.runtime.InterfaceC3048a r37, final int r38, final int r39) {
        /*
            Method dump skipped, instructions count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: md2.C52054h0.m163746e(androidx.compose.ui.Modifier, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, float, md2.c0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m163747f(Modifier modifier, String str, String str2, String str3, String str4, int i14, String str5, float f14, C52044c0 c52044c0, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m163746e(modifier, str, str2, str3, str4, i14, str5, f14, c52044c0, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }
}
