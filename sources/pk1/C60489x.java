package pk1;

import ak1.C1247c;
import ak1.InterfaceC1248d;
import androidx.compose.foundation.layout.C1997d0;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2022k0;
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
import ca3.C7810a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import defpackage.C35843j;
import ge.EgdsStandardBadge;
import java.util.Iterator;
import java.util.List;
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
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import ok1.C57833a;
import org.jetbrains.annotations.NotNull;
import p307i2.C33529t;
import p378kc.AffiliateButton;
import p378kc.AffiliatesBadge;
import p378kc.AffiliatesButtonAction;
import p378kc.AffiliatesCollectionDetailsSuccessResponse;
import p378kc.AffiliatesShareLinkAction;
import p378kc.AffliateImage;
import p658v0.C76975c;
import qc3.EnumC62199a;
import s72.C68031g;
import s72.C68039o;
import vb3.AbstractC77610d;
import vb3.EnumC77608b;
import vb3.EnumC77615i;
import wc3.AbstractC79166b;
import xa3.C81911b;
import xb3.EnumC82438h;

/* compiled from: AffiliatesHeroImage.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a;\u0010\n\u001a\u00020\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0019\u0010\f\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0004\b\f\u0010\r\u001a-\u0010\u0010\u001a\u00020\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001f\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"", "Lkc/x4$a;", "badges", "Lkc/x4$g;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Lkc/x4$m;", "shareButton", "", "title", "", PhoneLaunchActivity.TAG, "(Ljava/util/List;Lkc/x4$g;Lkc/x4$m;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "g", "(Lkc/x4$g;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "j", "(Ljava/util/List;Landroidx/compose/ui/Modifier;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lge/r7$a;", "graphic", "Lwc3/b;", "o", "(Lge/r7$a;)Lwc3/b;", "l", "(Lkc/x4$m;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pk1.x */
/* loaded from: classes18.dex */
public final class C60489x {

    /* compiled from: AffiliatesHeroImage.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pk1.x$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<AffiliatesCollectionDetailsSuccessResponse.Badge> f240518d;

        /* renamed from: e */
        public final /* synthetic */ String f240519e;

        public a(List<AffiliatesCollectionDetailsSuccessResponse.Badge> list, String str) {
            this.f240518d = list;
            this.f240519e = str;
        }

        /* renamed from: a */
        public final void m188967a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1490372078, i14, -1, "com.eg.shareduicomponents.affiliate.managecollection.ui.AffiliatesHeroImage.<anonymous> (AffiliatesHeroImage.kt:54)");
            }
            C60489x.m188961j(this.f240518d, Modifier.INSTANCE, this.f240519e, interfaceC3048a, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m188967a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AffiliatesHeroImage.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pk1.x$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AffiliatesCollectionDetailsSuccessResponse.HeroImage f240520d;

        /* renamed from: e */
        public final /* synthetic */ AffiliatesCollectionDetailsSuccessResponse.ShareIconButton f240521e;

        public b(AffiliatesCollectionDetailsSuccessResponse.HeroImage heroImage, AffiliatesCollectionDetailsSuccessResponse.ShareIconButton shareIconButton) {
            this.f240520d = heroImage;
            this.f240521e = shareIconButton;
        }

        /* renamed from: a */
        public final void m188968a(InterfaceC3048a interfaceC3048a, int i14) throws NoSuchFieldException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-212701856, i14, -1, "com.eg.shareduicomponents.affiliate.managecollection.ui.AffiliatesHeroImage.<anonymous> (AffiliatesHeroImage.kt:61)");
            }
            C60489x.m188958g(this.f240520d, interfaceC3048a, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
            C2008g.e eVarM7422c = C2008g.f10113a.m7422c();
            AffiliatesCollectionDetailsSuccessResponse.ShareIconButton shareIconButton = this.f240521e;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7422c, InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048a, 6);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7571f);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048a.mo12271u(-841930851);
            if (shareIconButton != null) {
                C60489x.m188963l(shareIconButton, C3519q2.m15206a(companion, "affiliatesButtonTag"), interfaceC3048a, 48);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws NoSuchFieldException {
            m188968a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AffiliatesHeroImage.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pk1.x$c */
    public static final class c implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<AffiliatesCollectionDetailsSuccessResponse.Badge> f240522d;

        public c(List<AffiliatesCollectionDetailsSuccessResponse.Badge> list) {
            this.f240522d = list;
        }

        /* renamed from: a */
        public final void m188969a(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(293611075, i14, -1, "com.eg.shareduicomponents.affiliate.managecollection.ui.HeroImageOverlayTextContent.<anonymous>.<anonymous> (AffiliatesHeroImage.kt:118)");
            }
            List<AffiliatesCollectionDetailsSuccessResponse.Badge> list = this.f240522d;
            if (list.isEmpty()) {
                list = null;
            }
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    AffiliatesBadge.Badge badge = ((AffiliatesCollectionDetailsSuccessResponse.Badge) it.next()).getAffiliatesBadge().getBadge();
                    C7810a.m32195a(new AbstractC77610d.Standard(EnumC77615i.f316544e, C68039o.m213521a(badge.getEgdsStandardBadge().getSize(), EnumC77608b.f316457k)), C3519q2.m15206a(Modifier.INSTANCE, "affiliatesBadgeTag"), badge.getEgdsStandardBadge().getText(), C60489x.m188966o(badge.getEgdsStandardBadge().getGraphic()), null, interfaceC3048a, AbstractC77610d.Standard.f316509e | 48 | (AbstractC79166b.f326105c << 9), 16);
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m188969a(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: f */
    public static final void m188957f(@NotNull final List<AffiliatesCollectionDetailsSuccessResponse.Badge> badges, final AffiliatesCollectionDetailsSuccessResponse.HeroImage heroImage, AffiliatesCollectionDetailsSuccessResponse.ShareIconButton shareIconButton, @NotNull final String title, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(badges, "badges");
        Intrinsics.checkNotNullParameter(title, "title");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-557770584);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(badges) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(heroImage) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(shareIconButton) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(title) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                shareIconButton = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-557770584, i16, -1, "com.eg.shareduicomponents.affiliate.managecollection.ui.AffiliatesHeroImage (AffiliatesHeroImage.kt:49)");
            }
            C81911b.m259384a(new AbstractC6422c.a(new AbstractC6420a.b(C76975c.m241308e(-1490372078, true, new a(badges, title), interfaceC3048aMo12172C, 54))), null, C76975c.m241308e(-212701856, true, new b(heroImage, shareIconButton), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, AbstractC6422c.a.f33425b | 384, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final AffiliatesCollectionDetailsSuccessResponse.ShareIconButton shareIconButton2 = shareIconButton;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pk1.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60489x.m188959h(badges, heroImage, shareIconButton2, title, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final void m188958g(final AffiliatesCollectionDetailsSuccessResponse.HeroImage heroImage, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        AffliateImage affliateImage;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1412676685);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(heroImage) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1412676685, i15, -1, "com.eg.shareduicomponents.affiliate.managecollection.ui.AffiliatesHeroImage (AffiliatesHeroImage.kt:76)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18399a0.m45666b(C57833a.m180924a((heroImage == null || (affliateImage = heroImage.getAffliateImage()) == null) ? null : affliateImage.getUrl()), C2043r1.m7573h(C3519q2.m15206a(Modifier.INSTANCE, "affiliatesImageTag"), 0.0f, 1, null), null, null, EnumC62199a.f247569f, null, null, 0, false, null, null, null, null, interfaceC3048a2, 24624, 0, 8172);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pk1.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60489x.m188960i(heroImage, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m188959h(List list, AffiliatesCollectionDetailsSuccessResponse.HeroImage heroImage, AffiliatesCollectionDetailsSuccessResponse.ShareIconButton shareIconButton, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m188957f(list, heroImage, shareIconButton, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m188960i(AffiliatesCollectionDetailsSuccessResponse.HeroImage heroImage, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m188958g(heroImage, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m188961j(@NotNull final List<AffiliatesCollectionDetailsSuccessResponse.Badge> badges, @NotNull Modifier modifier, @NotNull String title, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        final String str;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(badges, "badges");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(title, "title");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(685989992);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(badges) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(title) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            str = title;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(685989992, i16, -1, "com.eg.shareduicomponents.affiliate.managecollection.ui.HeroImageOverlayTextContent (AffiliatesHeroImage.kt:94)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifier, c18518c.m48112A5(interfaceC3048aMo12172C, i17), 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i17), c18518c.m48112A5(interfaceC3048aMo12172C, i17), 2, null);
            C2008g c2008g = C2008g.f10113a;
            float fM48112A5 = c18518c.m48112A5(interfaceC3048aMo12172C, i17);
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7436q(fM48112A5, companion.m12798a()), companion.m12808k(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            interfaceC3048a2 = interfaceC3048aMo12172C;
            str = title;
            C18465v0.m46468a(str, new AbstractC52073a.f(EnumC52076d.f208149f, EnumC52075c.f208141l, 0, null, 12, null), C3519q2.m15206a(Modifier.INSTANCE, "affiliatesTitleTag"), C33529t.INSTANCE.m99604b(), 2, null, interfaceC3048a2, ((i16 >> 6) & 14) | 28032 | (AbstractC52073a.f.f208130f << 3), 32);
            modifier2 = modifier;
            C1997d0.m7318a(null, c2008g.m7434o(c18518c.m48112A5(interfaceC3048a2, i17)), c2008g.m7434o(c18518c.m48112A5(interfaceC3048a2, i17)), 0, 0, null, C76975c.m241308e(293611075, true, new c(badges), interfaceC3048a2, 54), interfaceC3048a2, 1572864, 57);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pk1.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60489x.m188962k(badges, modifier2, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m188962k(List list, Modifier modifier, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m188961j(list, modifier, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m188963l(@NotNull final AffiliatesCollectionDetailsSuccessResponse.ShareIconButton shareButton, @NotNull final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) throws NoSuchFieldException {
        int i15;
        Intrinsics.checkNotNullParameter(shareButton, "shareButton");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-850407946);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(shareButton) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-850407946, i15, -1, "com.eg.shareduicomponents.affiliate.managecollection.ui.HeroImageShareButton (AffiliatesHeroImage.kt:151)");
            }
            shareButton.getAffiliateButton();
            final InterfaceC1248d<AffiliatesShareLinkAction> interfaceC1248dM3808a = C1247c.m3808a(null, interfaceC3048aMo12172C, 0, 1);
            AffiliateButton affiliateButton = shareButton.getAffiliateButton();
            EnumC82438h enumC82438h = EnumC82438h.f340256j;
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "affiliatesButtonTag");
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM15206a, 0.0f, c18518c.m48136D5(interfaceC3048aMo12172C, i16), c18518c.m48136D5(interfaceC3048aMo12172C, i16), 0.0f, 9, null);
            interfaceC3048aMo12172C.mo12271u(-703985144);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC1248dM3808a) | interfaceC3048aMo12172C.mo12203Q(shareButton);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: pk1.u
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C60489x.m188964m(interfaceC1248dM3808a, shareButton, (AffiliatesButtonAction) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C35843j.m107161e(modifierM7352o, affiliateButton, enumC82438h, false, null, (Function1) objMo12199O, interfaceC3048aMo12172C, 384, 24);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pk1.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60489x.m188965n(shareButton, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m188964m(InterfaceC1248d interfaceC1248d, AffiliatesCollectionDetailsSuccessResponse.ShareIconButton shareIconButton, AffiliatesButtonAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC1248d.mo3800a(shareIconButton.getAffiliateButton().getAction().getAffiliatesButtonAction().getAffiliatesShareLinkAction());
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m188965n(AffiliatesCollectionDetailsSuccessResponse.ShareIconButton shareIconButton, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) throws NoSuchFieldException {
        m188963l(shareIconButton, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final AbstractC79166b m188966o(EgdsStandardBadge.Graphic graphic) {
        EgdsStandardBadge.OnIcon onIcon;
        Integer numM188948j;
        if (graphic == null || (onIcon = graphic.getOnIcon()) == null || (numM188948j = C60483r.m188948j(onIcon.getIcon().getToken())) == null) {
            return null;
        }
        return new AbstractC79166b.a(numM188948j.intValue(), C68031g.m213507b(onIcon.getIcon().getSize()), null, 4, null);
    }
}
