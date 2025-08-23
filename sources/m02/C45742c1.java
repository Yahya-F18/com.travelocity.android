package m02;

import a02.C0047d;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import b02.CollectionTabCarouselUIConfiguration;
import c02.AbstractC7318s;
import c02.ContentLoadingConfig;
import c02.ContentSizeConfig;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18449p0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import dd3.EnumC21639b;
import dd3.EnumC21643f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jo.DiscoveryCard;
import jo.DiscoveryHeading;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m02.InterfaceC45746d1;
import md3.AbstractC52073a;
import n02.InterfaceC53526a;
import na3.AbstractC53901a;
import okio.Segment;
import p046bu.DiscoveryPackageCollectionQuery;
import p189du.CollectionHeroTile;
import p189du.CollectionMediaOfferTile;
import p189du.CollectionResultSummary;
import p189du.CollectionTabbedCarouselMediaTile;
import p189du.CollectionTabbedCarouselMediaTilesBody;
import p189du.IncentivesActionLinkFragment;
import p189du.OnTermsAndConditions;
import p189du.TermsAndConditionsDialog;
import p658v0.C76975c;
import pq1.C60875j;
import r02.C63525f;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import uz2.AbstractC76863d;
import vq1.ScreenBorderRatio;
import zz1.C88979f1;
import zz1.DiscoveryCardsProperties;
import zz1.InterfaceC89010v;

/* compiled from: DiscoveryPackageModule.kt */
@Metadata(m122959d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aY\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t0\u0007H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0011\u001a\u0004\u0018\u00010\u0010*\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\u0015\u001a\u0004\u0018\u00010\u00142\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001d\u0010\u0018\u001a\u00020\u00172\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a1\u0010\u001a\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a3\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001d2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0002¢\u0006\u0004\b\u001f\u0010 \u001aW\u0010'\u001a\u00020\t2\u0006\u0010\"\u001a\u00020!2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010#\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020\u001d2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010&\u001a\u00020%H\u0003¢\u0006\u0004\b'\u0010(\u001aM\u0010,\u001a\u00020\t2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)2\u0006\u0010#\u001a\u00020\u001d2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t0\u0007H\u0002¢\u0006\u0004\b,\u0010-\u001a\u0019\u00100\u001a\u0004\u0018\u00010/2\u0006\u0010.\u001a\u00020\u0014H\u0002¢\u0006\u0004\b0\u00101\u001a\u0019\u00103\u001a\u0004\u0018\u0001022\u0006\u0010\u001c\u001a\u00020\u0014H\u0002¢\u0006\u0004\b3\u00104\u001a'\u00107\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u00106\u001a\u000205H\u0003¢\u0006\u0004\b7\u00108¨\u00069"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Luz2/d;", "Lbu/c$e;", "result", "Lb02/g;", "uiConfiguration", "Lkotlin/Function1;", "Ln02/a;", "", "onClickstreamEvent", "Lm02/d1;", "onInteraction", "r", "(Landroidx/compose/ui/Modifier;Luz2/d;Lb02/g;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ldu/l0$b;", "Ldu/c$a;", "N", "(Ldu/l0$b;)Ldu/c$a;", "Luz2/d$c;", "Lbu/c$c;", "O", "(Luz2/d$c;)Lbu/c$c;", "", "J", "(Luz2/d;)Ljava/lang/String;", "H", "(Luz2/d;Lkotlin/jvm/functions/Function1;)V", "data", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "M", "(Lbu/c$c;ILkotlin/jvm/functions/Function1;)V", "Ldu/k;", "cardContent", "tabIndex", "carouselIndex", "Lzz1/w;", "cardsProperties", "o", "(Ldu/k;Lkotlin/jvm/functions/Function1;IILkotlin/jvm/functions/Function1;Lzz1/w;Landroidx/compose/runtime/a;I)V", "", "Ldu/t0$b;", "contentHolders", "L", "(Ljava/util/List;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "it", "Lm02/d2;", "I", "(Lbu/c$c;)Lm02/d2;", "Ldu/b;", "K", "(Lbu/c$c;)Ldu/b;", "Lc02/f;", "cardsConfig", "D", "(Landroidx/compose/ui/Modifier;Lb02/g;Lc02/f;Landroidx/compose/runtime/a;I)V", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m02.c1 */
/* loaded from: classes19.dex */
public final class C45742c1 {

    /* compiled from: DiscoveryPackageModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m02.c1$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f183680d;

        /* renamed from: e */
        public final /* synthetic */ CollectionTabCarouselUIConfiguration f183681e;

        /* renamed from: f */
        public final /* synthetic */ ContentSizeConfig f183682f;

        public a(Modifier modifier, CollectionTabCarouselUIConfiguration collectionTabCarouselUIConfiguration, ContentSizeConfig contentSizeConfig) {
            this.f183680d = modifier;
            this.f183681e = collectionTabCarouselUIConfiguration;
            this.f183682f = contentSizeConfig;
        }

        /* renamed from: a */
        public final void m144129a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1949539494, i14, -1, "com.eg.shareduicomponents.discovery.modules.DiscoveryPackageModule.<anonymous> (DiscoveryPackageModule.kt:127)");
            }
            C45742c1.m144091D(this.f183680d, this.f183681e, this.f183682f, interfaceC3048a, (AbstractC53901a.f216053a << 3) | (AbstractC52073a.f208120e << 6));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m144129a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DiscoveryPackageModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m02.c1$b */
    public static final class b implements Function6<CollectionMediaOfferTile, Integer, Integer, List<? extends CollectionMediaOfferTile>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<InterfaceC53526a, Unit> f183683d;

        /* renamed from: e */
        public final /* synthetic */ Function1<InterfaceC45746d1, Unit> f183684e;

        /* renamed from: f */
        public final /* synthetic */ DiscoveryCardsProperties f183685f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super InterfaceC53526a, Unit> function1, Function1<? super InterfaceC45746d1, Unit> function12, DiscoveryCardsProperties discoveryCardsProperties) {
            this.f183683d = function1;
            this.f183684e = function12;
            this.f183685f = discoveryCardsProperties;
        }

        /* renamed from: a */
        public final void m144130a(CollectionMediaOfferTile cardContent, int i14, int i15, List<CollectionMediaOfferTile> unused$var$, InterfaceC3048a interfaceC3048a, int i16) {
            Intrinsics.checkNotNullParameter(cardContent, "cardContent");
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1399021024, i16, -1, "com.eg.shareduicomponents.discovery.modules.DiscoveryPackageModule.<anonymous> (DiscoveryPackageModule.kt:103)");
            }
            int i17 = i16 << 3;
            C45742c1.m144117o(cardContent, this.f183683d, i14, i15, this.f183684e, this.f183685f, interfaceC3048a, (i16 & 14) | (i17 & 896) | (i17 & 7168) | ((ScreenBorderRatio.f320522e | AbstractC52073a.f208120e) << 15));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function6
        /* renamed from: p */
        public /* bridge */ /* synthetic */ Unit mo10115p(CollectionMediaOfferTile collectionMediaOfferTile, Integer num, Integer num2, List<? extends CollectionMediaOfferTile> list, InterfaceC3048a interfaceC3048a, Integer num3) {
            m144130a(collectionMediaOfferTile, num.intValue(), num2.intValue(), list, interfaceC3048a, num3.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DiscoveryPackageModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m02.c1$c */
    public static final class c implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ContentSizeConfig f183686d;

        /* compiled from: DiscoveryPackageModule.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: m02.c1$c$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ ContentSizeConfig f183687d;

            public a(ContentSizeConfig contentSizeConfig) {
                this.f183687d = contentSizeConfig;
            }

            /* renamed from: a */
            public final void m144132a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-809217865, i14, -1, "com.eg.shareduicomponents.discovery.modules.LoadingContent.<anonymous>.<anonymous>.<anonymous> (DiscoveryPackageModule.kt:330)");
                }
                ContentLoadingConfig cardLoadingConfig = this.f183687d.getCardLoadingConfig();
                Modifier cardLoadingSize = cardLoadingConfig.getCardLoadingSize();
                C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
                InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion.m12808k(), interfaceC3048a, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, cardLoadingSize);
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
                C60875j.m190233i(null, EnumC21639b.f74830d, 0.0f, cardLoadingConfig.getBlockHeight(), 0.0f, null, true, null, interfaceC3048a, 1572912, 181);
                Modifier.Companion companion3 = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                C60875j.m190242r(C1998d1.m7348k(companion3, c18518c.m48163H0(interfaceC3048a, i15)), null, cardLoadingConfig.getSecondLine(), null, null, 0.0f, null, interfaceC3048a, 0, 122);
                C2049t1.m7612a(C2043r1.m7574i(companion3, c18518c.m48501x5(interfaceC3048a, i15)), interfaceC3048a, 0);
                C60875j.m190242r(c2044s.mo7548c(C1998d1.m7348k(companion3, c18518c.m48163H0(interfaceC3048a, i15)), companion.m12807j()), cardLoadingConfig.getSecondLine(), null, null, null, 0.0f, null, interfaceC3048a, 384, Constants.SWIPE_MIN_DISTANCE);
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m144132a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public c(ContentSizeConfig contentSizeConfig) {
            this.f183686d = contentSizeConfig;
        }

        /* renamed from: a */
        public final void m144131a(InterfaceC2021k CollectionCarousel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(CollectionCarousel, "$this$CollectionCarousel");
            if ((i15 & 129) == 128 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1731729848, i15, -1, "com.eg.shareduicomponents.discovery.modules.LoadingContent.<anonymous>.<anonymous> (DiscoveryPackageModule.kt:324)");
            }
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(-809217865, true, new a(this.f183686d), interfaceC3048a, 54), 2, null), EnumC68177b.f272713e, null, null, EnumC68178c.f272728e, false, false, 108, null), C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), null, interfaceC3048a, EGDSCardAttributes.f272704i | 48, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m144131a(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final DiscoveryPackageCollectionQuery.CollectionPackagesCarousel m144088A(AbstractC76863d.Success DiscoveryTabbedModule) {
        Intrinsics.checkNotNullParameter(DiscoveryTabbedModule, "$this$DiscoveryTabbedModule");
        return m144102O(DiscoveryTabbedModule);
    }

    /* renamed from: B */
    public static final List m144089B(DiscoveryPackageCollectionQuery.CollectionPackagesCarousel data) {
        CollectionTabbedCarouselMediaTilesBody collectionTabbedCarouselMediaTilesBody;
        Intrinsics.checkNotNullParameter(data, "data");
        DiscoveryPackageCollectionQuery.CollectionBody collectionBody = data.getCollectionBody();
        List<CollectionTabbedCarouselMediaTilesBody.Tile> listM68073b = (collectionBody == null || (collectionTabbedCarouselMediaTilesBody = collectionBody.getCollectionTabbedCarouselMediaTilesBody()) == null) ? null : collectionTabbedCarouselMediaTilesBody.m68073b();
        return listM68073b == null ? C41063f.m123527n() : listM68073b;
    }

    /* renamed from: C */
    public static final DiscoveryTabbedModuleHeading m144090C(DiscoveryPackageCollectionQuery.CollectionPackagesCarousel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return m144096I(it);
    }

    /* renamed from: D */
    public static final void m144091D(final Modifier modifier, final CollectionTabCarouselUIConfiguration collectionTabCarouselUIConfiguration, final ContentSizeConfig contentSizeConfig, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(377950176);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(collectionTabCarouselUIConfiguration) : interfaceC3048aMo12172C.mo12203Q(collectionTabCarouselUIConfiguration) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(contentSizeConfig) : interfaceC3048aMo12172C.mo12203Q(contentSizeConfig) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(377950176, i15, -1, "com.eg.shareduicomponents.discovery.modules.LoadingContent (DiscoveryPackageModule.kt:301)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7561E(C2043r1.m7573h(modifier, 0.0f, 1, null), null, false, 3, null), "Discovery Module - Tabbed Collection loading");
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48120B5(interfaceC3048aMo12172C, i16));
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, companion.m12808k(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier modifierM7350m = C1998d1.m7350m(Modifier.INSTANCE, collectionTabCarouselUIConfiguration.getNonCarouselHorizontalPadding(), 0.0f, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7434o(c18518c.m48120B5(interfaceC3048aMo12172C, i16)), companion.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7350m);
            Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
            C18449p0.m46231a(EnumC21643f.f74846d, null, null, interfaceC3048aMo12172C, 6, 6);
            C18449p0.m46231a(EnumC21643f.f74847e, null, null, interfaceC3048aMo12172C, 6, 6);
            interfaceC3048aMo12172C.mo12244l();
            C0047d.m124d(null, 5, null, new AbstractC53901a.a(c18518c.m48461s5(interfaceC3048aMo12172C, i16), c18518c.m48461s5(interfaceC3048aMo12172C, i16), c18518c.m48461s5(interfaceC3048aMo12172C, i16), null), null, null, false, C76975c.m241308e(-1731729848, true, new c(contentSizeConfig), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (AbstractC53901a.a.f216054e << 9) | 12582960, 117);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: m02.q0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45742c1.m144092E(modifier, collectionTabCarouselUIConfiguration, contentSizeConfig, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m144092E(Modifier modifier, CollectionTabCarouselUIConfiguration collectionTabCarouselUIConfiguration, ContentSizeConfig contentSizeConfig, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m144091D(modifier, collectionTabCarouselUIConfiguration, contentSizeConfig, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m144095H(AbstractC76863d<DiscoveryPackageCollectionQuery.Data> abstractC76863d, Function1<? super InterfaceC53526a, Unit> function1) {
        DiscoveryPackageCollectionQuery.CollectionPackagesCarousel collectionPackagesCarousel;
        DiscoveryPackageCollectionQuery.PresentedAnalytics presentedAnalytics;
        DiscoveryPackageCollectionQuery.Data dataMo240752a = abstractC76863d.mo240752a();
        function1.invoke(new InterfaceC53526a.g((dataMo240752a == null || (collectionPackagesCarousel = dataMo240752a.getCollectionPackagesCarousel()) == null || (presentedAnalytics = collectionPackagesCarousel.getPresentedAnalytics()) == null) ? null : presentedAnalytics.getCollectionClickstreamAnalytics()));
    }

    /* renamed from: I */
    public static final DiscoveryTabbedModuleHeading m144096I(DiscoveryPackageCollectionQuery.CollectionPackagesCarousel collectionPackagesCarousel) {
        CollectionTabbedCarouselMediaTilesBody collectionTabbedCarouselMediaTilesBody;
        CollectionTabbedCarouselMediaTilesBody.Summary summary;
        DiscoveryPackageCollectionQuery.CollectionHeader collectionHeader = collectionPackagesCarousel.getCollectionHeader();
        CollectionResultSummary collectionResultSummary = null;
        DiscoveryHeading discoveryHeading = collectionHeader != null ? new DiscoveryHeading(collectionHeader.getTitle(), collectionHeader.getTitle(), collectionHeader.getSubtitle(), collectionHeader.getSubtitle(), collectionHeader.getDescription(), collectionHeader.getDescription()) : null;
        DiscoveryPackageCollectionQuery.CollectionBody collectionBody = collectionPackagesCarousel.getCollectionBody();
        if (collectionBody != null && (collectionTabbedCarouselMediaTilesBody = collectionBody.getCollectionTabbedCarouselMediaTilesBody()) != null && (summary = collectionTabbedCarouselMediaTilesBody.getSummary()) != null) {
            collectionResultSummary = summary.getCollectionResultSummary();
        }
        return new DiscoveryTabbedModuleHeading(discoveryHeading, collectionResultSummary);
    }

    /* renamed from: J */
    public static final String m144097J(AbstractC76863d<DiscoveryPackageCollectionQuery.Data> abstractC76863d) {
        DiscoveryPackageCollectionQuery.CollectionPackagesCarousel collectionPackagesCarousel;
        DiscoveryPackageCollectionQuery.ImpressionAnalytics impressionAnalytics;
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics;
        DiscoveryPackageCollectionQuery.Data dataMo240752a = abstractC76863d.mo240752a();
        String referrerId = (dataMo240752a == null || (collectionPackagesCarousel = dataMo240752a.getCollectionPackagesCarousel()) == null || (impressionAnalytics = collectionPackagesCarousel.getImpressionAnalytics()) == null || (clientSideImpressionEventAnalytics = impressionAnalytics.getClientSideImpressionEventAnalytics()) == null) ? null : clientSideImpressionEventAnalytics.getReferrerId();
        return referrerId == null ? "" : referrerId;
    }

    /* renamed from: K */
    public static final TermsAndConditionsDialog m144098K(DiscoveryPackageCollectionQuery.CollectionPackagesCarousel collectionPackagesCarousel) {
        DiscoveryPackageCollectionQuery.TermsAndConditionsDialog termsAndConditionsDialog;
        DiscoveryPackageCollectionQuery.CollectionHeader collectionHeader = collectionPackagesCarousel.getCollectionHeader();
        if (collectionHeader == null || (termsAndConditionsDialog = collectionHeader.getTermsAndConditionsDialog()) == null) {
            return null;
        }
        return new TermsAndConditionsDialog(termsAndConditionsDialog.get__typename(), new OnTermsAndConditions(termsAndConditionsDialog.getOnTermsAndConditions().getLinkText(), termsAndConditionsDialog.getOnTermsAndConditions().getTitle(), termsAndConditionsDialog.getOnTermsAndConditions().getBody()));
    }

    /* renamed from: L */
    public static final void m144099L(List<CollectionTabbedCarouselMediaTilesBody.Tile> list, int i14, Function1<? super InterfaceC53526a, Unit> function1, Function1<? super InterfaceC45746d1, Unit> function12) {
        CollectionTabbedCarouselMediaTile collectionTabbedCarouselMediaTile;
        CollectionTabbedCarouselMediaTile.CtaButton ctaButton;
        IncentivesActionLinkFragment incentivesActionLinkFragment;
        IncentivesActionLinkFragment.Resource resource;
        CollectionTabbedCarouselMediaTile collectionTabbedCarouselMediaTile2;
        CollectionTabbedCarouselMediaTile.CtaButton ctaButton2;
        IncentivesActionLinkFragment incentivesActionLinkFragment2;
        IncentivesActionLinkFragment.SelectedAnalytics selectedAnalytics;
        CollectionTabbedCarouselMediaTilesBody.Tile tile = (CollectionTabbedCarouselMediaTilesBody.Tile) CollectionsKt.m123365x0(list, i14);
        if (tile == null || (collectionTabbedCarouselMediaTile = tile.getCollectionTabbedCarouselMediaTile()) == null || (ctaButton = collectionTabbedCarouselMediaTile.getCtaButton()) == null || (incentivesActionLinkFragment = ctaButton.getIncentivesActionLinkFragment()) == null || (resource = incentivesActionLinkFragment.getResource()) == null) {
            return;
        }
        CollectionTabbedCarouselMediaTilesBody.Tile tile2 = (CollectionTabbedCarouselMediaTilesBody.Tile) CollectionsKt.m123365x0(list, i14);
        function1.invoke(new InterfaceC53526a.h((tile2 == null || (collectionTabbedCarouselMediaTile2 = tile2.getCollectionTabbedCarouselMediaTile()) == null || (ctaButton2 = collectionTabbedCarouselMediaTile2.getCtaButton()) == null || (incentivesActionLinkFragment2 = ctaButton2.getIncentivesActionLinkFragment()) == null || (selectedAnalytics = incentivesActionLinkFragment2.getSelectedAnalytics()) == null) ? null : selectedAnalytics.getCollectionClickstreamAnalytics()));
        function12.invoke(new InterfaceC45746d1.a(resource));
    }

    /* renamed from: M */
    public static final void m144100M(DiscoveryPackageCollectionQuery.CollectionPackagesCarousel collectionPackagesCarousel, int i14, Function1<? super InterfaceC53526a, Unit> function1) {
        CollectionTabbedCarouselMediaTilesBody collectionTabbedCarouselMediaTilesBody;
        List<CollectionTabbedCarouselMediaTilesBody.Tile> listM68073b;
        CollectionTabbedCarouselMediaTilesBody.Tile tile;
        CollectionTabbedCarouselMediaTile collectionTabbedCarouselMediaTile;
        CollectionTabbedCarouselMediaTile.SelectedAnalytics selectedAnalytics;
        DiscoveryPackageCollectionQuery.CollectionBody collectionBody = collectionPackagesCarousel.getCollectionBody();
        function1.invoke(new InterfaceC53526a.d((collectionBody == null || (collectionTabbedCarouselMediaTilesBody = collectionBody.getCollectionTabbedCarouselMediaTilesBody()) == null || (listM68073b = collectionTabbedCarouselMediaTilesBody.m68073b()) == null || (tile = (CollectionTabbedCarouselMediaTilesBody.Tile) CollectionsKt.m123365x0(listM68073b, i14)) == null || (collectionTabbedCarouselMediaTile = tile.getCollectionTabbedCarouselMediaTile()) == null || (selectedAnalytics = collectionTabbedCarouselMediaTile.getSelectedAnalytics()) == null) ? null : selectedAnalytics.getCollectionClickstreamAnalytics()));
    }

    /* renamed from: N */
    public static final CollectionHeroTile.CarouselCTAButton m144101N(CollectionTabbedCarouselMediaTile.CtaButton ctaButton) {
        IncentivesActionLinkFragment incentivesActionLinkFragment;
        if (ctaButton == null || (incentivesActionLinkFragment = ctaButton.getIncentivesActionLinkFragment()) == null) {
            return null;
        }
        return new CollectionHeroTile.CarouselCTAButton("", incentivesActionLinkFragment);
    }

    /* renamed from: O */
    public static final DiscoveryPackageCollectionQuery.CollectionPackagesCarousel m144102O(AbstractC76863d.Success<DiscoveryPackageCollectionQuery.Data> success) {
        DiscoveryPackageCollectionQuery.CollectionPackagesCarousel collectionPackagesCarousel = success.mo240752a().getCollectionPackagesCarousel();
        if (collectionPackagesCarousel.getCollectionBody() != null) {
            return collectionPackagesCarousel;
        }
        return null;
    }

    /* renamed from: o */
    public static final void m144117o(final CollectionMediaOfferTile collectionMediaOfferTile, final Function1<? super InterfaceC53526a, Unit> function1, final int i14, final int i15, final Function1<? super InterfaceC45746d1, Unit> function12, final DiscoveryCardsProperties discoveryCardsProperties, InterfaceC3048a interfaceC3048a, final int i16) {
        int i17;
        int i18;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(339601521);
        if ((i16 & 6) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12203Q(collectionMediaOfferTile) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i16 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i14) ? 256 : 128;
        }
        if ((i16 & 3072) == 0) {
            i18 = i15;
            i17 |= interfaceC3048aMo12172C.mo12283y(i18) ? 2048 : 1024;
        } else {
            i18 = i15;
        }
        if ((i16 & 24576) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 16384 : Segment.SIZE;
        }
        if ((196608 & i16) == 0) {
            i17 |= (262144 & i16) == 0 ? interfaceC3048aMo12172C.mo12268t(discoveryCardsProperties) : interfaceC3048aMo12172C.mo12203Q(discoveryCardsProperties) ? 131072 : 65536;
        }
        if ((74899 & i17) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(339601521, i17, -1, "com.eg.shareduicomponents.discovery.modules.Card (DiscoveryPackageModule.kt:208)");
            }
            Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
            DiscoveryCard discoveryCardM197783b = C63525f.m197783b(collectionMediaOfferTile);
            InterfaceC89010v.a aVar = InterfaceC89010v.a.f368051a;
            interfaceC3048aMo12172C.mo12271u(146249595);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(collectionMediaOfferTile) | ((i17 & 112) == 32) | ((57344 & i17) == 16384);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: m02.r0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C45742c1.m144118p(collectionMediaOfferTile, function1, function12, (AbstractC7318s) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C88979f1.m279517G(discoveryCardsProperties, discoveryCardM197783b, i18, (Function1) objMo12199O, modifierM7571f, Integer.valueOf(i14), aVar, null, null, interfaceC3048aMo12172C, ScreenBorderRatio.f320522e | AbstractC52073a.f208120e | 1597440 | ((i17 >> 15) & 14) | ((i17 >> 3) & 896) | ((i17 << 9) & 458752), 384);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: m02.s0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45742c1.m144119q(collectionMediaOfferTile, function1, i14, i15, function12, discoveryCardsProperties, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m144118p(CollectionMediaOfferTile collectionMediaOfferTile, Function1 function1, Function1 function12, AbstractC7318s it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AbstractC7318s.j) {
            IncentivesActionLinkFragment.SelectedAnalytics selectedAnalytics = collectionMediaOfferTile.getCardLink().getIncentivesActionLinkFragment().getSelectedAnalytics();
            function1.invoke(new InterfaceC53526a.f(selectedAnalytics != null ? selectedAnalytics.getCollectionClickstreamAnalytics() : null));
            function12.invoke(new InterfaceC45746d1.b(collectionMediaOfferTile));
        } else if (it instanceof AbstractC7318s.l) {
            IncentivesActionLinkFragment.PresentedAnalytics presentedAnalytics = collectionMediaOfferTile.getCardLink().getIncentivesActionLinkFragment().getPresentedAnalytics();
            function1.invoke(new InterfaceC53526a.e(presentedAnalytics != null ? presentedAnalytics.getCollectionClickstreamAnalytics() : null));
        }
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m144119q(CollectionMediaOfferTile collectionMediaOfferTile, Function1 function1, int i14, int i15, Function1 function12, DiscoveryCardsProperties discoveryCardsProperties, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m144117o(collectionMediaOfferTile, function1, i14, i15, function12, discoveryCardsProperties, interfaceC3048a, C53512x1.m167679a(i16 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x007b  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m144120r(androidx.compose.p019ui.Modifier r39, @org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<p046bu.DiscoveryPackageCollectionQuery.Data> r40, b02.CollectionTabCarouselUIConfiguration r41, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super n02.InterfaceC53526a, kotlin.Unit> r42, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super m02.InterfaceC45746d1, kotlin.Unit> r43, androidx.compose.runtime.InterfaceC3048a r44, final int r45, final int r46) {
        /*
            Method dump skipped, instructions count: 863
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m02.C45742c1.m144120r(androidx.compose.ui.Modifier, uz2.d, b02.g, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: s */
    public static final Unit m144121s(AbstractC76863d abstractC76863d, Function1 function1) {
        m144095H(abstractC76863d, function1);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final List m144122t(List contentHolders) {
        Intrinsics.checkNotNullParameter(contentHolders, "contentHolders");
        List list = contentHolders;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((CollectionTabbedCarouselMediaTilesBody.Tile) it.next()).getCollectionTabbedCarouselMediaTile().getContent().getCollectionTileContent());
        }
        return arrayList;
    }

    /* renamed from: u */
    public static final List m144123u(List contentHolders, int i14) {
        CollectionTabbedCarouselMediaTile collectionTabbedCarouselMediaTile;
        Intrinsics.checkNotNullParameter(contentHolders, "contentHolders");
        CollectionTabbedCarouselMediaTilesBody.Tile tile = (CollectionTabbedCarouselMediaTilesBody.Tile) CollectionsKt.m123365x0(contentHolders, i14);
        List<CollectionTabbedCarouselMediaTile.Offer> listM67987d = (tile == null || (collectionTabbedCarouselMediaTile = tile.getCollectionTabbedCarouselMediaTile()) == null) ? null : collectionTabbedCarouselMediaTile.m67987d();
        if (listM67987d == null) {
            listM67987d = C41063f.m123527n();
        }
        List<CollectionTabbedCarouselMediaTile.Offer> list = listM67987d;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((CollectionTabbedCarouselMediaTile.Offer) it.next()).getCollectionMediaOfferTile());
        }
        return arrayList;
    }

    /* renamed from: v */
    public static final CollectionHeroTile.CarouselCTAButton m144124v(List contentHolders, int i14) {
        CollectionTabbedCarouselMediaTile collectionTabbedCarouselMediaTile;
        Intrinsics.checkNotNullParameter(contentHolders, "contentHolders");
        CollectionTabbedCarouselMediaTilesBody.Tile tile = (CollectionTabbedCarouselMediaTilesBody.Tile) CollectionsKt.m123365x0(contentHolders, i14);
        return m144101N((tile == null || (collectionTabbedCarouselMediaTile = tile.getCollectionTabbedCarouselMediaTile()) == null) ? null : collectionTabbedCarouselMediaTile.getCtaButton());
    }

    /* renamed from: w */
    public static final Unit m144125w(Function1 function1, Function1 function12, List contentHolders, int i14) {
        Intrinsics.checkNotNullParameter(contentHolders, "contentHolders");
        m144099L(contentHolders, i14, function1, function12);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final TermsAndConditionsDialog m144126x(DiscoveryPackageCollectionQuery.CollectionPackagesCarousel data, int i14) {
        Intrinsics.checkNotNullParameter(data, "data");
        return m144098K(data);
    }

    /* renamed from: y */
    public static final Unit m144127y(Function1 function1, DiscoveryPackageCollectionQuery.CollectionPackagesCarousel data, int i14) {
        Intrinsics.checkNotNullParameter(data, "data");
        m144100M(data, i14, function1);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m144128z(Modifier modifier, AbstractC76863d abstractC76863d, CollectionTabCarouselUIConfiguration collectionTabCarouselUIConfiguration, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m144120r(modifier, abstractC76863d, collectionTabCarouselUIConfiguration, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
