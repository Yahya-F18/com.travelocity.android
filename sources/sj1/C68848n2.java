package sj1;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3074b;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import fk1.C27413q0;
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
import md3.EnumC52075c;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p237fc.AffiliatesCreatorFragment;
import p237fc.AffiliatesCreatorShopFragment;
import p237fc.AffiliatesTravelerCollectionDetailsSuccessResponseFragment;
import p237fc.AffiliatesTravelerCollectionFragment;
import p307i2.C33519j;
import p378kc.AffiliatesButtonAction;
import p378kc.AffiliatesTravelerCommonHeader;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import ub3.EnumC75422b;

/* compiled from: AffiliatesTravelerCollectionSplashScreen.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u001aA\u0010\u000b\u001a\u00020\t2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a1\u0010\u0013\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a!\u0010\u0017\u001a\u00020\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0016\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lfc/l2$d;", "splashScreenImage", "Lfc/d2$e;", "shopDetails", "Lfc/d2$b;", "collectionDetails", "Lfc/d2$c;", "collectionHeader", "Lkotlin/Function0;", "", "onCloseSheet", "j", "(Lfc/l2$d;Lfc/d2$e;Lfc/d2$b;Lfc/d2$c;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lke/c2;", "creatorImageFragment", "", "collectionId", "shopName", OTUXParamsKeys.OT_UX_SUMMARY, "p", "(Lke/c2;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "imageFragment", "testTag", "m", "(Lke/c2;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sj1.n2 */
/* loaded from: classes18.dex */
public final class C68848n2 {
    /* renamed from: j */
    public static final void m215175j(final AffiliatesTravelerCollectionFragment.SplashScreenImage splashScreenImage, final AffiliatesTravelerCollectionDetailsSuccessResponseFragment.ShopDetails shopDetails, @NotNull final AffiliatesTravelerCollectionDetailsSuccessResponseFragment.CollectionDetails collectionDetails, @NotNull final AffiliatesTravelerCollectionDetailsSuccessResponseFragment.CollectionHeader collectionHeader, @NotNull final Function0<Unit> onCloseSheet, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        AffiliatesCreatorShopFragment affiliatesCreatorShopFragment;
        AffiliatesCreatorFragment.CreatorImage creatorImage;
        AffiliatesCreatorShopFragment affiliatesCreatorShopFragment2;
        AffiliatesCreatorShopFragment.Creator creator;
        Intrinsics.checkNotNullParameter(collectionDetails, "collectionDetails");
        Intrinsics.checkNotNullParameter(collectionHeader, "collectionHeader");
        Intrinsics.checkNotNullParameter(onCloseSheet, "onCloseSheet");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1274794234);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(splashScreenImage) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(shopDetails) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(collectionDetails) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(collectionHeader) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onCloseSheet) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1274794234, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateTraveler.AffiliatesTravelerCollectionSplashScreen (AffiliatesTravelerCollectionSplashScreen.kt:45)");
            }
            Image image = splashScreenImage != null ? splashScreenImage.getImage() : null;
            AffiliatesCreatorFragment affiliatesCreatorFragment = (shopDetails == null || (affiliatesCreatorShopFragment2 = shopDetails.getAffiliatesCreatorShopFragment()) == null || (creator = affiliatesCreatorShopFragment2.getCreator()) == null) ? null : creator.getAffiliatesCreatorFragment();
            Image image2 = (affiliatesCreatorFragment == null || (creatorImage = affiliatesCreatorFragment.getCreatorImage()) == null) ? null : creatorImage.getImage();
            String name = collectionDetails.getAffiliatesTravelerCollectionFragment().getName();
            String shopName = (shopDetails == null || (affiliatesCreatorShopFragment = shopDetails.getAffiliatesCreatorShopFragment()) == null) ? null : affiliatesCreatorShopFragment.getShopName();
            String summary = collectionDetails.getAffiliatesTravelerCollectionFragment().getSummary();
            m215178m(image, "splash_screen_background_image", interfaceC3048aMo12172C, 48);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12802e(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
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
            interfaceC3048aMo12172C.mo12271u(546285780);
            if (shopName != null) {
                Modifier modifierMo7508d = c2024l.mo7508d(companion, companion2.m12810m());
                AffiliatesTravelerCommonHeader affiliatesTravelerCommonHeader = collectionHeader.getAffiliatesTravelerCommonHeader();
                interfaceC3048aMo12172C.mo12271u(546294470);
                boolean z14 = (i15 & 57344) == 16384;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: sj1.e2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C68848n2.m215176k(onCloseSheet, (AffiliatesButtonAction) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C27413q0.m81638t(modifierMo7508d, "Collection", affiliatesTravelerCommonHeader, null, null, (Function1) objMo12199O, interfaceC3048a2, 48, 24);
                m215181p(image2, name, shopName, summary, interfaceC3048a2, 0);
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sj1.f2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68848n2.m215177l(splashScreenImage, shopDetails, collectionDetails, collectionHeader, onCloseSheet, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m215176k(Function0 function0, AffiliatesButtonAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m215177l(AffiliatesTravelerCollectionFragment.SplashScreenImage splashScreenImage, AffiliatesTravelerCollectionDetailsSuccessResponseFragment.ShopDetails shopDetails, AffiliatesTravelerCollectionDetailsSuccessResponseFragment.CollectionDetails collectionDetails, AffiliatesTravelerCollectionDetailsSuccessResponseFragment.CollectionHeader collectionHeader, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m215175j(splashScreenImage, shopDetails, collectionDetails, collectionHeader, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m215178m(final Image image, @NotNull final String testTag, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(testTag, "testTag");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-721402092);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(image) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(testTag) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-721402092, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateTraveler.ApplyScrimOverlayForSplashAndImmersiveScreens (AffiliatesTravelerCollectionSplashScreen.kt:143)");
            }
            String strM120543g = image != null ? image.m120543g() : null;
            if (strM120543g == null) {
                strM120543g = "";
            }
            AbstractC62206h.Remote remote = new AbstractC62206h.Remote(strM120543g, false, null, false, 14, null);
            AbstractC62205g.FillMaxWidth fillMaxWidth = new AbstractC62205g.FillMaxWidth(0.0f, 1, null);
            EnumC62199a enumC62199a = EnumC62199a.f247576m;
            Modifier modifierM15206a = C3519q2.m15206a(C3074b.m12819c(Modifier.INSTANCE, C18518c.f60317a.m48152F5(interfaceC3048aMo12172C, C18518c.f60318b), null, 2, null), testTag);
            interfaceC3048aMo12172C.mo12271u(-17769805);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: sj1.g2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C68848n2.m215179n((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18399a0.m45666b(remote, C77028m.m241495c(modifierM15206a, (Function1) objMo12199O), null, fillMaxWidth, enumC62199a, null, null, 0, false, null, null, null, C68860q2.f275877a.m215227a(), interfaceC3048a2, 24576, 384, 4068);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sj1.h2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68848n2.m215180o(image, testTag, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m215179n(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m215180o(Image image, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m215178m(image, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m215181p(final Image image, @NotNull final String collectionId, @NotNull final String shopName, @NotNull final String summary, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(collectionId, "collectionId");
        Intrinsics.checkNotNullParameter(shopName, "shopName");
        Intrinsics.checkNotNullParameter(summary, "summary");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2133824505);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(image) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(collectionId) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(shopName) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(summary) ? 2048 : 1024;
        }
        int i16 = i15;
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2133824505, i16, -1, "com.eg.shareduicomponents.affiliate.affiliateTraveler.SplashScreenContent (AffiliatesTravelerCollectionSplashScreen.kt:84)");
            }
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12804g, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            interfaceC3048aMo12172C.mo12271u(-1485264754);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion3.m12453a()) {
                objMo12199O = new Function1() { // from class: sj1.i2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C68848n2.m215183r((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C68814f0.m215159t(C77028m.m241495c(companion, (Function1) objMo12199O), image, EnumC75422b.f305396l.getAvatarSize(), "splash_screen_avatar_image", interfaceC3048aMo12172C, ((i16 << 3) & 112) | 3072, 0);
            EnumC52075c enumC52075c = EnumC52075c.f208141l;
            C33519j.Companion companion4 = C33519j.INSTANCE;
            int iM99525a = companion4.m99525a();
            EnumC52076d enumC52076d = EnumC52076d.f208149f;
            AbstractC52073a.e eVar = new AbstractC52073a.e(enumC52076d, enumC52075c, iM99525a, null, 8, null);
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i17), 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i17), 5, null), "splash_screen_collection_id");
            interfaceC3048aMo12172C.mo12271u(-1485240243);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion3.m12453a()) {
                objMo12199O2 = new Function1() { // from class: sj1.j2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C68848n2.m215184s((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(shopName, eVar, C77028m.m241495c(modifierM15206a, (Function1) objMo12199O2), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.e.f208129f << 3) | ((i16 >> 6) & 14), 56);
            AbstractC52073a.f fVar = new AbstractC52073a.f(enumC52076d, enumC52075c, companion4.m99525a(), null, 8, null);
            Modifier modifierM15206a2 = C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i17), 7, null), "splash_screen_collection_name");
            interfaceC3048aMo12172C.mo12271u(-1485225587);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion3.m12453a()) {
                objMo12199O3 = new Function1() { // from class: sj1.k2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C68848n2.m215185t((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(collectionId, fVar, C77028m.m241495c(modifierM15206a2, (Function1) objMo12199O3), 0, 0, null, interfaceC3048aMo12172C, ((i16 >> 3) & 14) | (AbstractC52073a.f.f208130f << 3), 56);
            AbstractC52073a.d dVar = new AbstractC52073a.d(enumC52076d, enumC52075c, companion4.m99525a(), null, 8, null);
            Modifier modifierM15206a3 = C3519q2.m15206a(companion, "splash_screen_curated_description");
            interfaceC3048aMo12172C.mo12271u(-1485212755);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion3.m12453a()) {
                objMo12199O4 = new Function1() { // from class: sj1.l2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C68848n2.m215182q((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(summary, dVar, C77028m.m241495c(modifierM15206a3, (Function1) objMo12199O4), 0, 0, null, interfaceC3048aMo12172C, ((i16 >> 9) & 14) | (AbstractC52073a.d.f208128f << 3), 56);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sj1.m2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68848n2.m215186u(image, collectionId, shopName, summary, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m215182q(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m215183r(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241666u0(clearAndSetSemantics, "splash_screen_avatar_image");
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m215184s(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m215185t(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m215186u(Image image, String str, String str2, String str3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m215181p(image, str, str2, str3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
