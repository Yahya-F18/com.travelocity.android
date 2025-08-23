package bi2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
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
import cd2.LodgingCardData;
import cd2.LodgingFeaturedMessageData;
import com.expediagroup.egds.components.core.composables.C18445n0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import fe2.LodgingPriceSectionData;
import ge.EgdsHeading;
import java.util.Iterator;
import java.util.List;
import ke2.LodgingPropertyRatingData;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.um0;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import qq1.C62931l;
import qr1.C62959d;
import qr1.C62963h;
import zh2.EnumC87377p;

/* compiled from: LodgingProductSummaryHeader.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a%\u0010\f\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcd2/k;", "card", "Lzh2/p;", "lodgingProductCardType", "Landroidx/compose/ui/Modifier;", "modifier", "", "h", "(Lcd2/k;Lzh2/p;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "", "Lcd2/n;", "featuredMessageSection", "e", "(Ljava/util/List;Lzh2/p;Landroidx/compose/runtime/a;I)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bi2.e */
/* loaded from: classes19.dex */
public final class C6604e {

    /* compiled from: LodgingProductSummaryHeader.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bi2.e$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f34710a;

        static {
            int[] iArr = new int[EnumC87377p.values().length];
            try {
                iArr[EnumC87377p.f361756d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC87377p.f361757e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f34710a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* renamed from: e */
    public static final void m28685e(@NotNull final List<LodgingFeaturedMessageData> featuredMessageSection, @NotNull final EnumC87377p lodgingProductCardType, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Iterator it;
        LodgingFeaturedMessageData lodgingFeaturedMessageData;
        Modifier.Companion companion;
        int i16;
        String str;
        int i17;
        ?? M195972m;
        AbstractC52073a aVar;
        AbstractC52073a aVar2;
        Intrinsics.checkNotNullParameter(featuredMessageSection, "featuredMessageSection");
        Intrinsics.checkNotNullParameter(lodgingProductCardType, "lodgingProductCardType");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1666034043);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(featuredMessageSection) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(lodgingProductCardType) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1666034043, i15, -1, "com.eg.shareduicomponents.lodgingProductCard.header.LodgingFeaturedMessageView (LodgingProductSummaryHeader.kt:78)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "Featured messages");
            int i18 = 0;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            interfaceC3048aMo12172C.mo12271u(-1967045133);
            Iterator it4 = featuredMessageSection.iterator();
            int i19 = 0;
            while (it4.hasNext()) {
                Object next = it4.next();
                int i24 = i19 + 1;
                if (i19 < 0) {
                    C41063f.m123537x();
                }
                final LodgingFeaturedMessageData lodgingFeaturedMessageData2 = (LodgingFeaturedMessageData) next;
                Modifier.Companion companion3 = Modifier.INSTANCE;
                interfaceC3048aMo12172C.mo12271u(333161727);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(lodgingFeaturedMessageData2);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: bi2.c
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C6604e.m28686f(lodgingFeaturedMessageData2, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM241495c = C77028m.m241495c(companion3, (Function1) objMo12199O);
                C2008g.e eVarM7426g = C2008g.f10113a.m7426g();
                InterfaceC3070c.Companion companion4 = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(eVarM7426g, companion4.m12809l(), interfaceC3048aMo12172C, i18);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, i18);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241495c);
                InterfaceC3377c.Companion companion5 = InterfaceC3377c.INSTANCE;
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b2, companion5.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion5.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion5.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion5.m14362f());
                C2038p1 c2038p12 = C2038p1.f10238a;
                interfaceC3048aMo12172C.mo12271u(-1607744256);
                if (i19 >= 1) {
                    int i25 = a.f34710a[lodgingProductCardType.ordinal()];
                    if (i25 == 1) {
                        aVar2 = new AbstractC52073a.a(null, null, C33519j.INSTANCE.m99528d(), null, 11, null);
                    } else {
                        if (i25 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        aVar2 = new AbstractC52073a.c(null, null, C33519j.INSTANCE.m99528d(), null, 11, null);
                    }
                    AbstractC52073a abstractC52073a = aVar2;
                    lodgingFeaturedMessageData = lodgingFeaturedMessageData2;
                    str = null;
                    companion = companion3;
                    it = it4;
                    i16 = 1;
                    C18465v0.m46468a(" · ", abstractC52073a, C2043r1.m7561E(companion3, null, false, 3, null), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.f208120e << 3) | 390, 56);
                } else {
                    it = it4;
                    lodgingFeaturedMessageData = lodgingFeaturedMessageData2;
                    companion = companion3;
                    i16 = 1;
                    str = null;
                }
                interfaceC3048aMo12172C.mo12262r();
                C62959d icon = lodgingFeaturedMessageData.getIcon();
                String token = icon != null ? icon.getToken() : str;
                interfaceC3048aMo12172C.mo12271u(-1607726813);
                if (token == null) {
                    M195972m = str;
                    i17 = 0;
                } else {
                    i17 = 0;
                    M195972m = C62963h.m195972m(token, str, interfaceC3048aMo12172C, 0, i16);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-1607725906);
                if (M195972m != 0) {
                    InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                    C18470y.m46500a(M195972m.intValue(), EnumC59867a.f237974e, C1998d1.m7352o(c2038p12.mo7513c(companion, companion4.m12806i()), 0.0f, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 11, null), null, Integer.valueOf(C18515R.color.fill_emphasis), interfaceC3048a2, 48, 8);
                    interfaceC3048aMo12172C = interfaceC3048a2;
                }
                interfaceC3048aMo12172C.mo12262r();
                String text = lodgingFeaturedMessageData.getText();
                int i26 = a.f34710a[lodgingProductCardType.ordinal()];
                if (i26 == i16) {
                    aVar = new AbstractC52073a.a(null, null, C33519j.INSTANCE.m99528d(), null, 11, null);
                } else {
                    if (i26 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    aVar = new AbstractC52073a.c(null, null, C33519j.INSTANCE.m99528d(), null, 11, null);
                }
                C18465v0.m46468a(text, aVar, null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.f208120e << 3, 60);
                interfaceC3048aMo12172C.mo12244l();
                i18 = i17;
                i19 = i24;
                it4 = it;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: bi2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C6604e.m28687g(featuredMessageSection, lodgingProductCardType, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m28686f(LodgingFeaturedMessageData lodgingFeaturedMessageData, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, lodgingFeaturedMessageData.getText());
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m28687g(List list, EnumC87377p enumC87377p, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m28685e(list, enumC87377p, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m28688h(@NotNull final LodgingCardData card, @NotNull final EnumC87377p lodgingProductCardType, Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(lodgingProductCardType, "lodgingProductCardType");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1353961036);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(card) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(lodgingProductCardType) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1353961036, i16, -1, "com.eg.shareduicomponents.lodgingProductCard.header.LodgingProductSummaryHeader (LodgingProductSummaryHeader.kt:39)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "LodgingProductCardHeaderContainer");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            List<LodgingFeaturedMessageData> listM32557n = card.m32557n();
            if (listM32557n == null || !(!listM32557n.isEmpty())) {
                LodgingPriceSectionData priceSectionData = card.getPriceSectionData();
                if ((priceSectionData != null ? priceSectionData.getBadge() : null) != null) {
                    interfaceC3048aMo12172C.mo12271u(-802243857);
                    C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48228P1(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-802080487);
                    interfaceC3048aMo12172C.mo12262r();
                }
            } else {
                interfaceC3048aMo12172C.mo12271u(-802390921);
                m28685e(listM32557n, lodgingProductCardType, interfaceC3048aMo12172C, i16 & 112);
                interfaceC3048aMo12172C.mo12262r();
            }
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM15206a2 = C3519q2.m15206a(companion2, "LodgingProductCardHeaderHeading");
            String propertyName = card.getPropertyName();
            if (propertyName == null) {
                propertyName = "";
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C62931l.m195906b(modifierM15206a2, new EgdsHeading(propertyName, um0.f202304k), null, null, 0, interfaceC3048a2, 6, 28);
            final LodgingPropertyRatingData propertyRating = card.getPropertyRating();
            interfaceC3048a2.mo12271u(1221063730);
            if (propertyRating != null) {
                Modifier modifierM15206a3 = C3519q2.m15206a(companion2, "LodgingProductCardHeaderRating");
                interfaceC3048a2.mo12271u(-2091350969);
                boolean zMo12268t = interfaceC3048a2.mo12268t(propertyRating);
                Object objMo12199O = interfaceC3048a2.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: bi2.a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C6604e.m28689i(propertyRating, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O);
                }
                interfaceC3048a2.mo12262r();
                C18445n0.m46170a((float) propertyRating.getRating().getValue(), C77028m.m241497e(modifierM15206a3, true, (Function1) objMo12199O), propertyRating.getUseAlternateIcon(), null, interfaceC3048a2, 0, 8);
                interfaceC3048a2 = interfaceC3048a2;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: bi2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C6604e.m28690j(card, lodgingProductCardType, modifier2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m28689i(LodgingPropertyRatingData lodgingPropertyRatingData, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = lodgingPropertyRatingData.getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(semantics, accessibility);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m28690j(LodgingCardData lodgingCardData, EnumC87377p enumC87377p, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m28688h(lodgingCardData, enumC87377p, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
