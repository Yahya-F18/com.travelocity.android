package pk1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import defpackage.C35843j;
import java.lang.reflect.Field;
import kb3.EnumC39133a;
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
import md3.AbstractC52077e;
import ok1.C57833a;
import org.jetbrains.annotations.NotNull;
import p237fc.EGDSImageCardFragment;
import p307i2.C33529t;
import p378kc.AffiliateButton;
import p378kc.AffiliatesButtonAction;
import p378kc.AffiliatesCollectionItem;
import p396l2.C42759h;
import p658v0.C76975c;
import pk1.C60483r;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62199a;
import qc3.EnumC62203e;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import xb3.EnumC82438h;

/* compiled from: AffiliatesCollectionItemCard.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a/\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\r\u001a+\u0010\u0010\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0019\u0010\u0014\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lkc/t5;", "affiliatesCollectionItem", "Lkotlin/Function0;", "", "onMenuItemClick", "h", "(Landroidx/compose/ui/Modifier;Lkc/t5;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "", "iconToken", "", "j", "(Ljava/lang/String;)Ljava/lang/Integer;", "title", "subTitle", "d", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Lfc/t5$a;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, PhoneLaunchActivity.TAG, "(Lfc/t5$a;Landroidx/compose/runtime/a;I)V", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pk1.r */
/* loaded from: classes18.dex */
public final class C60483r {

    /* compiled from: AffiliatesCollectionItemCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pk1.r$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AffiliatesCollectionItem.Card f240496d;

        /* renamed from: e */
        public final /* synthetic */ String f240497e;

        /* renamed from: f */
        public final /* synthetic */ String f240498f;

        /* renamed from: g */
        public final /* synthetic */ AffiliateButton f240499g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f240500h;

        public a(AffiliatesCollectionItem.Card card, String str, String str2, AffiliateButton affiliateButton, Function0<Unit> function0) {
            this.f240496d = card;
            this.f240497e = str;
            this.f240498f = str2;
            this.f240499g = affiliateButton;
            this.f240500h = function0;
        }

        /* renamed from: h */
        public static final Unit m188950h(Function0 function0, AffiliatesButtonAction it) {
            Intrinsics.checkNotNullParameter(it, "it");
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m188951g(InterfaceC3048a interfaceC3048a, int i14) throws NoSuchFieldException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1207249367, i14, -1, "com.eg.shareduicomponents.affiliate.managecollection.ui.AffiliatesCollectionItem.<anonymous> (AffiliatesCollectionItemCard.kt:64)");
            }
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion.m12806i();
            AffiliatesCollectionItem.Card card = this.f240496d;
            String str = this.f240497e;
            String str2 = this.f240498f;
            AffiliateButton affiliateButton = this.f240499g;
            final Function0<Unit> function0 = this.f240500h;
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
            C60483r.m188944f(card.getEGDSImageCardFragment().getImage(), interfaceC3048a, 0);
            C60483r.m188942d(str, str2, c2038p1.mo7513c(InterfaceC2035o1.m7538e(c2038p1, companion2, 1.0f, false, 2, null), companion.m12809l()), interfaceC3048a, 0);
            Modifier modifierMo7513c = c2038p1.mo7513c(companion2, companion.m12809l());
            EnumC82438h enumC82438h = EnumC82438h.f340257k;
            interfaceC3048a.mo12271u(-659860186);
            boolean zMo12268t = interfaceC3048a.mo12268t(function0);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: pk1.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C60483r.a.m188950h(function0, (AffiliatesButtonAction) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C35843j.m107161e(modifierMo7513c, affiliateButton, enumC82438h, false, null, (Function1) objMo12199O, interfaceC3048a, 384, 24);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws NoSuchFieldException {
            m188951g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: d */
    public static final void m188942d(String str, String str2, @NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Modifier modifier2;
        final String str3;
        InterfaceC3048a interfaceC3048a2;
        final String str4;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2048559162);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str3 = str;
            modifier2 = modifier;
            str4 = str2;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2048559162, i15, -1, "com.eg.shareduicomponents.affiliate.managecollection.ui.AffiliateCollectionCardContent (AffiliatesCollectionItemCard.kt:99)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifier, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), c18518c.m48517z5(interfaceC3048aMo12172C, i16), c18518c.m48120B5(interfaceC3048aMo12172C, i16), 1, null);
            modifier2 = modifier;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            interfaceC3048aMo12172C.mo12271u(-149299282);
            if (str == null) {
                str3 = str;
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                str3 = str;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18400a1.m45685a(C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, "affiliatesTitleTag"), 0.0f, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 11, null), new EGDSTypographyAttributes(str, str, true, EnumC39133a.f151750h, null, 0, 48, null), AbstractC52077e.h.f208223b, interfaceC3048a2, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.h.f208232k << 6), 0);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(-149280661);
            if (str2 == null) {
                str4 = str2;
            } else {
                InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                str4 = str2;
                C18465v0.m46468a(str4, new AbstractC52073a.c(null, null, 0, null, 15, null), C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, "affiliatesSubtitleTag"), 0.0f, 0.0f, c18518c.m48120B5(interfaceC3048a2, i16), c18518c.m48120B5(interfaceC3048a2, i16), 3, null), C33529t.INSTANCE.m99604b(), 1, null, interfaceC3048a3, (AbstractC52073a.c.f208127f << 3) | 27648, 32);
                interfaceC3048a2 = interfaceC3048a3;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pk1.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60483r.m188943e(str3, str4, modifier2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m188943e(String str, String str2, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m188942d(str, str2, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final void m188944f(final EGDSImageCardFragment.Image image, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Image image2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-291135340);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(image) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-291135340, i15, -1, "com.eg.shareduicomponents.affiliate.managecollection.ui.AffiliateCollectionCardImage (AffiliatesCollectionItemCard.kt:142)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "affiliatesImageTag");
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18399a0.m45666b(C57833a.m180924a((image == null || (image2 = image.getImage()) == null) ? null : image2.m120543g()), C2043r1.m7574i(C2043r1.m7557A(C1998d1.m7348k(modifierM15206a, c18518c.m48120B5(interfaceC3048aMo12172C, i16)), C42759h.m134762p(c18518c.m48501x5(interfaceC3048aMo12172C, i16) + c18518c.m48128C5(interfaceC3048aMo12172C, i16))), C42759h.m134762p(c18518c.m48509y5(interfaceC3048aMo12172C, i16) + c18518c.m48136D5(interfaceC3048aMo12172C, i16))), null, null, EnumC62199a.f247576m, new EGDSImageRoundCorner(EnumC62203e.f247605f, null, 2, null), null, 0, false, null, null, null, null, interfaceC3048a2, 221184, 0, 8140);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pk1.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60483r.m188945g(image, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m188945g(EGDSImageCardFragment.Image image, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m188944f(image, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m188946h(Modifier modifier, @NotNull final AffiliatesCollectionItem affiliatesCollectionItem, @NotNull final Function0<Unit> onMenuItemClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(affiliatesCollectionItem, "affiliatesCollectionItem");
        Intrinsics.checkNotNullParameter(onMenuItemClick, "onMenuItemClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(830561512);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(affiliatesCollectionItem) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onMenuItemClick) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(830561512, i16, -1, "com.eg.shareduicomponents.affiliate.managecollection.ui.AffiliatesCollectionItem (AffiliatesCollectionItemCard.kt:44)");
            }
            AffiliatesCollectionItem.Card card = affiliatesCollectionItem.getCard();
            AffiliateButton affiliateButton = affiliatesCollectionItem.getMenuButton().getAffiliateButton();
            String title = card.getEGDSImageCardFragment().getTitle();
            String subTitle = card.getEGDSImageCardFragment().getSubTitle();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(1207249367, true, new a(card, title, subTitle, affiliateButton, onMenuItemClick), interfaceC3048aMo12172C, 54), 2, null), EnumC68177b.f272713e, null, null, EnumC68178c.f272728e, false, false, 108, null), C2043r1.m7573h(C3519q2.m15206a(modifier4, "affiliatesCardTag"), 0.0f, 1, null), null, interfaceC3048a2, EGDSCardAttributes.f272704i, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pk1.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60483r.m188947i(modifier3, affiliatesCollectionItem, onMenuItemClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m188947i(Modifier modifier, AffiliatesCollectionItem affiliatesCollectionItem, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m188946h(modifier, affiliatesCollectionItem, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Integer m188948j(@NotNull String iconToken) throws NoSuchFieldException {
        Intrinsics.checkNotNullParameter(iconToken, "iconToken");
        try {
            Field field = C18515R.drawable.class.getField("icon__" + iconToken);
            return Integer.valueOf(field.getInt(field));
        } catch (Exception unused) {
            return null;
        }
    }
}
