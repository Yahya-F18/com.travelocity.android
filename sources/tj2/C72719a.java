package tj2;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsBadge;
import ge.EgdsGraphicText;
import ge.EgdsHeading;
import ge.EgdsPlainText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.Image;
import ke.PackageClientsideAnalytics;
import kotlin.AbstractC21841u;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.PackageSearchCardAction;
import kotlin.PackageSearchCardBundleSection;
import kotlin.PackageSearchCardFlightSection;
import kotlin.PackageSearchCardLodgingSection;
import kotlin.PackageSearchCardMediaSection;
import kotlin.PackageSearchCardMediaSectionGallery;
import kotlin.PackageSearchCardMerchandisingHeader;
import kotlin.PackageSearchCardMultiItemShoppingAction;
import kotlin.PackageSearchCardPriceSection;
import kotlin.PackageSearchVO;
import kotlin.PackagesMap;
import kotlin.Pair;
import kotlin.PriceSectionMessageItem;
import kotlin.PriceSummary;
import kotlin.ProductDetail;
import kotlin.ShoppingContext;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ak2;
import md0.uh1;
import oj2.InterfaceC57818k;
import oj2.PackagesError;
import oj2.PackagesErrorButton;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;
import p604sw.AndroidOneKeyLoyaltyBannerQuery;
import p699wb.PackageDetailsPrimersQuery;
import p699wb.PackageSearchResultsQuery;
import p755xw.PackageUIDisclaimerDialog;
import p755xw.PackageUIPriceFragment;
import re.IconFragment;
import re.MultiItemShoppingActionFragment;
import re.PackageCard;
import re.PackageCardFlightSectionFragment;
import re.PackageCardGalleryCarouselFragment;
import re.PackageCardGalleryMediaItem;
import re.PackageCardLodgingSectionFragment;
import re.PackageDetailsPrimersError;
import re.PackageMerchandizingHeaderSection;
import re.PackageSearchResultsListingFragment;
import uz2.AbstractC76863d;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;

/* compiled from: PackageSearchVOFactory.kt */
@Metadata(m122959d1 = {"\u0000ò\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\u0004\u0018\u00010\r*\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0011\u001a\u0004\u0018\u00010\r*\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0015\u001a\u00020\u0014*\u00020\u0013H\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0019\u001a\u00020\u0018*\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ1\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u001c\u001a\u00020\u001b2\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0013\u0010#\u001a\u00020\"*\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u0013\u0010'\u001a\u00020&*\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u0013\u0010+\u001a\u00020**\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u0013\u0010/\u001a\u00020.*\u00020-H\u0002¢\u0006\u0004\b/\u00100J\u0013\u00103\u001a\u000202*\u000201H\u0002¢\u0006\u0004\b3\u00104J\u0013\u00107\u001a\u000206*\u000205H\u0002¢\u0006\u0004\b7\u00108J\u0013\u0010;\u001a\u00020:*\u000209H\u0002¢\u0006\u0004\b;\u0010<J\u0013\u0010?\u001a\u00020>*\u00020=H\u0002¢\u0006\u0004\b?\u0010@J\u0015\u0010C\u001a\u0004\u0018\u00010B*\u00020AH\u0002¢\u0006\u0004\bC\u0010DJ\u0013\u0010G\u001a\u00020F*\u00020EH\u0002¢\u0006\u0004\bG\u0010HJ\u0013\u0010K\u001a\u00020J*\u00020IH\u0002¢\u0006\u0004\bK\u0010LJ\u0013\u0010O\u001a\u00020N*\u00020MH\u0002¢\u0006\u0004\bO\u0010P¨\u0006Q"}, m122960d2 = {"Ltj2/a;", "", "<init>", "()V", "Lwb/t0$e;", "data", "Ln0/d3;", "Luz2/d;", "Lsw/a$b;", "oneKeyState", "Ldh1/v;", "b", "(Lwb/t0$e;Ln0/d3;)Ldh1/v;", "Loj2/i;", "e", "(Lwb/t0$e;)Loj2/i;", "Lwb/r0$m;", "d", "(Lwb/r0$m;)Loj2/i;", "Lre/u90$e;", "Ldh1/u$h;", "l", "(Lre/u90$e;)Ldh1/u$h;", "Lwb/t0$k;", "Ldh1/w;", "m", "(Lwb/t0$k;)Ldh1/w;", "Lwb/t0$n;", ReqResponseLog.KEY_RESPONSE, "", "Ldh1/u;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwb/t0$n;Ln0/d3;)Ljava/util/List;", "Lre/u90$b;", "Ldh1/u$b;", "n", "(Lre/u90$b;)Ldh1/u$b;", "Lre/u90$f;", "Ldh1/u$c;", "o", "(Lre/u90$f;)Ldh1/u$c;", "Lre/u90$c;", "Ldh1/u$g;", "q", "(Lre/u90$c;)Ldh1/u$g;", "Lre/z70;", "Ldh1/u$a;", "p", "(Lre/z70;)Ldh1/u$a;", "Lre/z70$m;", "Ldh1/t;", "r", "(Lre/z70$m;)Ldh1/t;", "Lre/b90;", "Ldh1/o;", "h", "(Lre/b90;)Ldh1/o;", "Lre/a80;", "Ldh1/n;", PhoneLaunchActivity.TAG, "(Lre/a80;)Ldh1/n;", "Lre/z70$j;", "Ldh1/p;", "i", "(Lre/z70$j;)Ldh1/p;", "Lre/z70$h;", "Ldh1/r;", "k", "(Lre/z70$h;)Ldh1/r;", "Lre/e80;", "Ldh1/q;", "j", "(Lre/e80;)Ldh1/q;", "Lre/z70$f;", "Ldh1/l;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lre/z70$f;)Ldh1/l;", "Lre/z70$i;", "Lke/q2;", "g", "(Lre/z70$i;)Lke/q2;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tj2.a */
/* loaded from: classes2.dex */
public final class C72719a {

    /* renamed from: a */
    @NotNull
    public static final C72719a f293621a = new C72719a();

    /* renamed from: a */
    public final List<AbstractC21841u> m229057a(PackageSearchResultsQuery.OnPackageSearchResultsSuccessResponse response, InterfaceC53426d3<? extends AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> oneKeyState) {
        List listM123516c = C41062e.m123516c();
        PackageSearchResultsQuery.RecommendedPropertiesSelectionInfo recommendedPropertiesSelectionInfo = response.getRecommendedPropertiesSelectionInfo();
        listM123516c.add(new AbstractC21841u.PackageSearchResultExplanation(recommendedPropertiesSelectionInfo != null ? recommendedPropertiesSelectionInfo.getEgdsStandardLink() : null));
        listM123516c.add(new AbstractC21841u.PackageSearchResultPriceDisclaimer(response.getDisclaimer()));
        listM123516c.add(new AbstractC21841u.PackageSearchOneKeyLoyaltyBanner(oneKeyState));
        List<PackageSearchResultsQuery.PackageSearchResult> listM249273d = response.m249273d();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM249273d.iterator();
        while (it.hasNext()) {
            PackageSearchResultsListingFragment packageSearchResultsListingFragment = ((PackageSearchResultsQuery.PackageSearchResult) it.next()).getPackageSearchResultsListingFragment();
            AbstractC21841u abstractC21841uM229072p = packageSearchResultsListingFragment.getOnPackageCard() != null ? f293621a.m229072p(packageSearchResultsListingFragment.getOnPackageCard().getPackageCard()) : packageSearchResultsListingFragment.getOnEGDSStandardMessagingCard() != null ? f293621a.m229073q(packageSearchResultsListingFragment.getOnEGDSStandardMessagingCard()) : packageSearchResultsListingFragment.getOnPackageUIMessagingCard() != null ? f293621a.m229071o(packageSearchResultsListingFragment.getOnPackageUIMessagingCard()) : packageSearchResultsListingFragment.getOnEGDSHeading() != null ? f293621a.m229070n(packageSearchResultsListingFragment.getOnEGDSHeading()) : packageSearchResultsListingFragment.getOnPackageUIClientIllustrationCard() != null ? f293621a.m229068l(packageSearchResultsListingFragment.getOnPackageUIClientIllustrationCard()) : null;
            if (abstractC21841uM229072p != null) {
                arrayList.add(abstractC21841uM229072p);
            }
        }
        listM123516c.addAll(arrayList);
        return C41062e.m123514a(listM123516c);
    }

    /* renamed from: b */
    public final PackageSearchVO m229058b(@NotNull PackageSearchResultsQuery.Data data, @NotNull InterfaceC53426d3<? extends AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> oneKeyState) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(oneKeyState, "oneKeyState");
        PackageSearchResultsQuery.OnPackageSearchResultsSuccessResponse onPackageSearchResultsSuccessResponse = data.getPackageSearchResults().getPackageSearch().getOnPackageSearchResultsSuccessResponse();
        if (onPackageSearchResultsSuccessResponse == null) {
            return null;
        }
        List<PackageSearchResultsQuery.AdaptExEvent> listM249270a = onPackageSearchResultsSuccessResponse.m249270a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM249270a, 10));
        for (PackageSearchResultsQuery.AdaptExEvent adaptExEvent : listM249270a) {
            arrayList.add(new Pair(adaptExEvent.getSchemaName(), adaptExEvent.getMessageContent()));
        }
        PackageSearchResultsQuery.MapAction mapAction = onPackageSearchResultsSuccessResponse.getMapAction();
        if (mapAction != null) {
            f293621a.m229069m(mapAction);
        }
        return new PackageSearchVO(arrayList, f293621a.m229057a(onPackageSearchResultsSuccessResponse, oneKeyState));
    }

    /* renamed from: c */
    public final PackageSearchCardAction m229059c(PackageCard.CardAction cardAction) {
        MultiItemShoppingActionFragment.MultiItem multiItem;
        MultiItemShoppingActionFragment.MultiItem multiItem2;
        String accessibility = cardAction.getOnPackageUICardAction().getAccessibility();
        List<PackageCard.UisPrimeMessage> listM204164b = cardAction.getOnPackageUICardAction().getAnalytics().m204164b();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM204164b, 10));
        for (PackageCard.UisPrimeMessage uisPrimeMessage : listM204164b) {
            arrayList.add(new Pair(uisPrimeMessage.getSchemaName(), uisPrimeMessage.getMessageContent()));
        }
        PackageClientsideAnalytics packageClientsideAnalytics = cardAction.getOnPackageUICardAction().getAnalytics().getPackageClientsideAnalytics();
        MultiItemShoppingActionFragment multiItemShoppingActionFragment = cardAction.getOnPackageUICardAction().getAction().getMultiItemShoppingActionFragment();
        PackageSearchCardMultiItemShoppingAction packageSearchCardMultiItemShoppingAction = null;
        packageType = null;
        ak2 packageType = null;
        MultiItemShoppingActionFragment.ShoppingContext shoppingContext = multiItemShoppingActionFragment != null ? multiItemShoppingActionFragment.getShoppingContext() : null;
        MultiItemShoppingActionFragment multiItemShoppingActionFragment2 = cardAction.getOnPackageUICardAction().getAction().getMultiItemShoppingActionFragment();
        if (multiItemShoppingActionFragment2 != null) {
            String packageOfferId = multiItemShoppingActionFragment2.getPackageOfferId();
            String id4 = (shoppingContext == null || (multiItem2 = shoppingContext.getMultiItem()) == null) ? null : multiItem2.getId();
            if (shoppingContext != null && (multiItem = shoppingContext.getMultiItem()) != null) {
                packageType = multiItem.getPackageType();
            }
            packageSearchCardMultiItemShoppingAction = new PackageSearchCardMultiItemShoppingAction(packageOfferId, new ShoppingContext(id4, packageType));
        }
        return new PackageSearchCardAction(accessibility, packageClientsideAnalytics, arrayList, packageSearchCardMultiItemShoppingAction);
    }

    /* renamed from: d */
    public final PackagesError m229060d(@NotNull PackageDetailsPrimersQuery.Data data) {
        PackageDetailsPrimersError.Button button;
        PackageDetailsPrimersError.Analytics analytics;
        PackageDetailsPrimersError packageDetailsPrimersError;
        Intrinsics.checkNotNullParameter(data, "<this>");
        PackageDetailsPrimersQuery.OnPackageDetailsPrimersError onPackageDetailsPrimersError = data.getPackagePrimers().getPrebundlePackageDetailsPrimers().getOnPackageDetailsPrimersError();
        PackageDetailsPrimersError.Content content = (onPackageDetailsPrimersError == null || (packageDetailsPrimersError = onPackageDetailsPrimersError.getPackageDetailsPrimersError()) == null) ? null : packageDetailsPrimersError.getContent();
        if (content == null) {
            return null;
        }
        IconFragment iconFragment = content.getIcon().getIconFragment();
        PackageDetailsPrimersError.ErrorAction errorAction = content.getErrorAction();
        ClientSideAnalytics clientSideAnalytics = (errorAction == null || (analytics = errorAction.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics();
        PackageDetailsPrimersError.ErrorAction errorAction2 = content.getErrorAction();
        PackagesErrorButton packagesErrorButton = new PackagesErrorButton((errorAction2 == null || (button = errorAction2.getButton()) == null) ? null : button.getPrimary(), new AbstractC82441k.Primary(EnumC82438h.f340253g), clientSideAnalytics, null);
        InterfaceC57818k.a aVar = InterfaceC57818k.a.f229941d;
        String text = content.getPrimary().getEgdsHeadingFragment().getText();
        String str = text.length() > 0 ? text : null;
        List<PackageDetailsPrimersError.Secondary> listM200875d = content.m200875d();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM200875d.iterator();
        while (it.hasNext()) {
            EgdsPlainText egdsPlainText = ((PackageDetailsPrimersError.Secondary) it.next()).getEgdsTextWrapper().getEgdsPlainText();
            String text2 = egdsPlainText != null ? egdsPlainText.getText() : null;
            if (text2 != null) {
                arrayList.add(text2);
            }
        }
        return new PackagesError(aVar, str, arrayList, packagesErrorButton, new Icon(iconFragment.getId(), iconFragment.getDescription(), uh1.MEDIUM, iconFragment.getToken(), iconFragment.getTheme(), iconFragment.getTitle(), iconFragment.getSpotLight()));
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007c  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final oj2.PackagesError m229061e(@org.jetbrains.annotations.NotNull p699wb.PackageSearchResultsQuery.Data r15) {
        /*
            r14 = this;
            java.lang.String r14 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r14)
            wb.t0$r r14 = r15.getPackageSearchResults()
            wb.t0$p r14 = r14.getPackageSearch()
            wb.t0$m r14 = r14.getOnPackageSearchResultsErrorResponse()
            oj2.k$b r15 = oj2.InterfaceC57818k.b.f229947f
            r0 = 0
            if (r14 == 0) goto L3a
            wb.t0$g r1 = r14.getErrorAction()
            if (r1 == 0) goto L3a
            re.ea0 r1 = r1.getPackageSearchUIButton()
            if (r1 == 0) goto L3a
            re.ea0$a r1 = r1.getAction()
            if (r1 == 0) goto L3a
            re.ea0$e r1 = r1.getOnPackageUIHomepageAction()
            if (r1 == 0) goto L3a
            re.ea0$b r15 = r1.getAnalytics()
            ke.l r15 = r15.getClientSideAnalytics()
            oj2.k$b r1 = oj2.InterfaceC57818k.b.f229945d
        L38:
            r2 = r1
            goto L61
        L3a:
            if (r14 == 0) goto L5f
            wb.t0$g r1 = r14.getErrorAction()
            if (r1 == 0) goto L5f
            re.ea0 r1 = r1.getPackageSearchUIButton()
            if (r1 == 0) goto L5f
            re.ea0$a r1 = r1.getAction()
            if (r1 == 0) goto L5f
            re.ea0$f r1 = r1.getOnPackageUIResetFiltersAction()
            if (r1 == 0) goto L5f
            re.ea0$c r15 = r1.getAnalytics()
            ke.l r15 = r15.getClientSideAnalytics()
            oj2.k$b r1 = oj2.InterfaceC57818k.b.f229946e
            goto L38
        L5f:
            r2 = r15
            r15 = r0
        L61:
            oj2.j r5 = new oj2.j
            if (r14 == 0) goto L7c
            wb.t0$g r1 = r14.getErrorAction()
            if (r1 == 0) goto L7c
            re.ea0 r1 = r1.getPackageSearchUIButton()
            if (r1 == 0) goto L7c
            re.ea0$d r1 = r1.getButton()
            if (r1 == 0) goto L7c
            java.lang.String r1 = r1.getPrimary()
            goto L7d
        L7c:
            r1 = r0
        L7d:
            xb3.k$i r3 = new xb3.k$i
            xb3.h r4 = xb3.EnumC82438h.f340253g
            r3.<init>(r4)
            r5.<init>(r1, r3, r15, r0)
            if (r14 == 0) goto Lf9
            wb.t0$h r15 = r14.getIcon()
            if (r15 == 0) goto Lf9
            re.kx r15 = r15.getIconFragment()
            if (r15 != 0) goto L96
            goto Lf9
        L96:
            java.lang.String r1 = r14.getHeading()
            int r3 = r1.length()
            if (r3 <= 0) goto La2
            r3 = r1
            goto La3
        La2:
            r3 = r0
        La3:
            java.util.List r14 = r14.m249269d()
            java.lang.Iterable r14 = (java.lang.Iterable) r14
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r14 = r14.iterator()
        Lb2:
            boolean r1 = r14.hasNext()
            if (r1 == 0) goto Ld4
            java.lang.Object r1 = r14.next()
            wb.t0$w r1 = (p699wb.PackageSearchResultsQuery.Secondary) r1
            ge.sa r1 = r1.getEgdsTextWrapper()
            ge.p6 r1 = r1.getEgdsPlainText()
            if (r1 == 0) goto Lcd
            java.lang.String r1 = r1.getText()
            goto Lce
        Lcd:
            r1 = r0
        Lce:
            if (r1 == 0) goto Lb2
            r4.add(r1)
            goto Lb2
        Ld4:
            com.bex.graphqlmodels.egds.fragment.Icon r6 = new com.bex.graphqlmodels.egds.fragment.Icon
            java.lang.String r7 = r15.getId()
            java.lang.String r8 = r15.getDescription()
            md0.uh1 r9 = md0.uh1.MEDIUM
            java.lang.String r10 = r15.getToken()
            md0.wh1 r11 = r15.getTheme()
            java.lang.String r12 = r15.getTitle()
            md0.vh1 r13 = r15.getSpotLight()
            r6.<init>(r7, r8, r9, r10, r11, r12, r13)
            oj2.i r1 = new oj2.i
            r1.<init>(r2, r3, r4, r5, r6)
            return r1
        Lf9:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tj2.C72719a.m229061e(wb.t0$e):oj2.i");
    }

    /* renamed from: f */
    public final PackageSearchCardFlightSection m229062f(PackageCardFlightSectionFragment packageCardFlightSectionFragment) {
        EgdsGraphicText egdsGraphicText = packageCardFlightSectionFragment.getProductTitle().getEgdsGraphicText();
        List<PackageCardFlightSectionFragment.ProductDetail> listM199288a = packageCardFlightSectionFragment.m199288a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM199288a, 10));
        for (PackageCardFlightSectionFragment.ProductDetail productDetail : listM199288a) {
            arrayList.add(new ProductDetail(productDetail.getPackageUIProductDetailFragment().getEgdsSpannableText(), productDetail.getPackageUIProductDetailFragment().getEgdsPlainText()));
        }
        return new PackageSearchCardFlightSection(egdsGraphicText, arrayList);
    }

    /* renamed from: g */
    public final PackageClientsideAnalytics m229063g(PackageCard.ImpressionAnalytics impressionAnalytics) {
        return impressionAnalytics.getPackageClientsideAnalytics();
    }

    /* renamed from: h */
    public final PackageSearchCardLodgingSection m229064h(PackageCardLodgingSectionFragment packageCardLodgingSectionFragment) {
        EgdsGraphicText egdsGraphicText = packageCardLodgingSectionFragment.getProductTitle().getEgdsGraphicText();
        List<PackageCardLodgingSectionFragment.ProductDetail> listM199465a = packageCardLodgingSectionFragment.m199465a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM199465a, 10));
        for (PackageCardLodgingSectionFragment.ProductDetail productDetail : listM199465a) {
            arrayList.add(new ProductDetail(productDetail.getPackageUIProductDetailFragment().getEgdsSpannableText(), productDetail.getPackageUIProductDetailFragment().getEgdsPlainText()));
        }
        return new PackageSearchCardLodgingSection(egdsGraphicText, arrayList);
    }

    /* renamed from: i */
    public final PackageSearchCardMediaSection m229065i(PackageCard.MediaSection mediaSection) {
        PackageCard.Badge badge = mediaSection.getBadge();
        return new PackageSearchCardMediaSection(badge != null ? badge.getEgdsBadge() : null, m229066j(mediaSection.getGallery().getPackageCardGalleryCarouselFragment()));
    }

    /* renamed from: j */
    public final PackageSearchCardMediaSectionGallery m229066j(PackageCardGalleryCarouselFragment packageCardGalleryCarouselFragment) {
        String accessibilityHeadingText = packageCardGalleryCarouselFragment.getAccessibilityHeadingText();
        List<PackageCardGalleryCarouselFragment.Medium> listM200070b = packageCardGalleryCarouselFragment.m200070b();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM200070b.iterator();
        while (it.hasNext()) {
            PackageCardGalleryMediaItem.OnImage onImage = ((PackageCardGalleryCarouselFragment.Medium) it.next()).getPackageCardGalleryMediaItem().getMedia().getOnImage();
            Image image = onImage != null ? onImage.getImage() : null;
            if (image != null) {
                arrayList.add(image);
            }
        }
        return new PackageSearchCardMediaSectionGallery(accessibilityHeadingText, arrayList);
    }

    /* renamed from: k */
    public final PackageSearchCardMerchandisingHeader m229067k(PackageCard.HeaderSection headerSection) {
        PackageMerchandizingHeaderSection packageMerchandizingHeaderSection = headerSection.getPackageMerchandizingHeaderSection();
        if (packageMerchandizingHeaderSection == null) {
            return null;
        }
        PackageMerchandizingHeaderSection.Badge badge = packageMerchandizingHeaderSection.getBadge();
        return new PackageSearchCardMerchandisingHeader(badge != null ? badge.getEgdsBadge() : null, packageMerchandizingHeaderSection.getText());
    }

    @NotNull
    /* renamed from: l */
    public final AbstractC21841u.PackageUiClientIllustrationCard m229068l(@NotNull PackageSearchResultsListingFragment.OnPackageUIClientIllustrationCard onPackageUIClientIllustrationCard) {
        Intrinsics.checkNotNullParameter(onPackageUIClientIllustrationCard, "<this>");
        return new AbstractC21841u.PackageUiClientIllustrationCard(onPackageUIClientIllustrationCard.getHeading(), onPackageUIClientIllustrationCard.getIllustration());
    }

    @NotNull
    /* renamed from: m */
    public final PackagesMap m229069m(@NotNull PackageSearchResultsQuery.MapAction mapAction) {
        Intrinsics.checkNotNullParameter(mapAction, "<this>");
        List<PackageSearchResultsQuery.Card> listM249259a = mapAction.getMap().m249259a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM249259a, 10));
        Iterator<T> it = listM249259a.iterator();
        while (it.hasNext()) {
            arrayList.add(f293621a.m229072p(((PackageSearchResultsQuery.Card) it.next()).getPackageCard()));
        }
        return new PackagesMap(arrayList, mapAction.getAccessibility(), mapAction.getOpenAnalytics().getPackageClientsideAnalytics(), mapAction.getMap().getCloseAnalytics().getPackageClientsideAnalytics(), mapAction.getMap().getMap().getEgdsBasicMap());
    }

    /* renamed from: n */
    public final AbstractC21841u.PackageSearchHeader m229070n(PackageSearchResultsListingFragment.OnEGDSHeading onEGDSHeading) {
        return new AbstractC21841u.PackageSearchHeader(onEGDSHeading.getEgdsHeading());
    }

    /* renamed from: o */
    public final AbstractC21841u.PackageSearchMessagingCard m229071o(PackageSearchResultsListingFragment.OnPackageUIMessagingCard onPackageUIMessagingCard) {
        PackageSearchResultsListingFragment.Graphic graphic = onPackageUIMessagingCard.getGraphic();
        UIGraphicFragment uIGraphicFragment = graphic != null ? graphic.getUIGraphicFragment() : null;
        PackageSearchResultsListingFragment.Primary primary = onPackageUIMessagingCard.getPrimary();
        EgdsHeading egdsHeading = primary != null ? primary.getEgdsHeading() : null;
        List<PackageSearchResultsListingFragment.Secondary> listM203227c = onPackageUIMessagingCard.m203227c();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM203227c, 10));
        Iterator<T> it = listM203227c.iterator();
        while (it.hasNext()) {
            arrayList.add(((PackageSearchResultsListingFragment.Secondary) it.next()).getEgdsTextFragment());
        }
        return new AbstractC21841u.PackageSearchMessagingCard(uIGraphicFragment, egdsHeading, arrayList);
    }

    /* renamed from: p */
    public final AbstractC21841u.PackageSearchCard m229072p(PackageCard packageCard) {
        PackageSearchCardPriceSection packageSearchCardPriceSectionM229074r = m229074r(packageCard.getPriceSection());
        List<PackageCard.BundleDetail> listM204154b = packageCard.m204154b();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM204154b, 10));
        Iterator<T> it = listM204154b.iterator();
        while (true) {
            PackageSearchCardFlightSection packageSearchCardFlightSectionM229062f = null;
            if (!it.hasNext()) {
                break;
            }
            PackageCard.BundleDetail bundleDetail = (PackageCard.BundleDetail) it.next();
            PackageCardLodgingSectionFragment packageCardLodgingSectionFragment = bundleDetail.getPackageCardLodgingSectionFragment();
            PackageSearchCardLodgingSection packageSearchCardLodgingSectionM229064h = packageCardLodgingSectionFragment != null ? f293621a.m229064h(packageCardLodgingSectionFragment) : null;
            PackageCardFlightSectionFragment packageCardFlightSectionFragment = bundleDetail.getPackageCardFlightSectionFragment();
            if (packageCardFlightSectionFragment != null) {
                packageSearchCardFlightSectionM229062f = f293621a.m229062f(packageCardFlightSectionFragment);
            }
            arrayList.add(new PackageSearchCardBundleSection(packageSearchCardLodgingSectionM229064h, packageSearchCardFlightSectionM229062f));
        }
        PackageSearchCardMediaSection packageSearchCardMediaSectionM229065i = m229065i(packageCard.getMediaSection());
        PackageCard.CardAction cardAction = packageCard.getCardAction();
        PackageSearchCardAction packageSearchCardActionM229059c = cardAction != null ? m229059c(cardAction) : null;
        PackageCard.ImpressionAnalytics impressionAnalytics = packageCard.getImpressionAnalytics();
        PackageClientsideAnalytics packageClientsideAnalyticsM229063g = impressionAnalytics != null ? m229063g(impressionAnalytics) : null;
        PackageCard.HeaderSection headerSection = packageCard.getHeaderSection();
        return new AbstractC21841u.PackageSearchCard(packageCard.getIdentifier(), packageSearchCardPriceSectionM229074r, arrayList, packageSearchCardMediaSectionM229065i, packageSearchCardActionM229059c, packageClientsideAnalyticsM229063g, headerSection != null ? m229067k(headerSection) : null, false, packageCard.getAccessibility(), 128, null);
    }

    /* renamed from: q */
    public final AbstractC21841u.PackageSearchStandardMessagingCard m229073q(PackageSearchResultsListingFragment.OnEGDSStandardMessagingCard onEGDSStandardMessagingCard) {
        return new AbstractC21841u.PackageSearchStandardMessagingCard(onEGDSStandardMessagingCard.getEGDSStandardMessagingCardFragment());
    }

    /* renamed from: r */
    public final PackageSearchCardPriceSection m229074r(PackageCard.PriceSection priceSection) {
        PackageUIPriceFragment.Disclaimer disclaimer;
        PackageCard.Badge1 badge = priceSection.getOnPackageCardPriceSection().getBadge();
        PackageUIDisclaimerDialog packageUIDisclaimerDialog = null;
        EgdsBadge egdsBadge = badge != null ? badge.getEgdsBadge() : null;
        PackageUIPriceFragment packageUIPriceFragment = priceSection.getOnPackageCardPriceSection().getPriceSummary().getPackageUIPriceFragment();
        PackageUIPriceFragment.PriceDisplay priceDisplay = packageUIPriceFragment.getPriceDisplay();
        String price = priceDisplay.getPrice();
        PackageUIPriceFragment.StrikethroughPrice strikethroughPrice = priceDisplay.getStrikethroughPrice();
        String price2 = strikethroughPrice != null ? strikethroughPrice.getPrice() : null;
        PackageUIPriceFragment.StrikethroughPrice strikethroughPrice2 = priceDisplay.getStrikethroughPrice();
        if (strikethroughPrice2 != null && (disclaimer = strikethroughPrice2.getDisclaimer()) != null) {
            packageUIDisclaimerDialog = disclaimer.getPackageUIDisclaimerDialog();
        }
        PriceSummary priceSummary = new PriceSummary(price, price2, packageUIDisclaimerDialog, packageUIPriceFragment.getAccessibility());
        List<PackageUIPriceFragment.MessageItem> listM264996b = packageUIPriceFragment.m264996b();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM264996b, 10));
        for (PackageUIPriceFragment.MessageItem messageItem : listM264996b) {
            arrayList.add(new PriceSectionMessageItem(messageItem.getEgdsPlainText(), messageItem.getEgdsStylizedText()));
        }
        return new PackageSearchCardPriceSection(egdsBadge, priceSummary, arrayList);
    }
}
