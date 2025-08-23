package ug3;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import bt2.InterfaceC7003a;
import c02.AbstractC7318s;
import com.expedia.bookings.androidcommon.action.LobAction;
import com.expedia.bookings.androidcommon.navigation.HotelLauncher;
import com.expedia.bookings.androidcommon.navigation.LoginLauncher;
import com.expedia.bookings.androidcommon.searchentry.GlobalNavActionHandler;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.deeplink.DeepLink;
import com.expedia.bookings.deeplink.DeepLinkParser;
import com.expedia.bookings.deeplink.MerchandisingDeeplink;
import com.expedia.bookings.deeplink.UniversalDeepLinkParser;
import com.expedia.bookings.deeplink.WebDeepLink;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.tracking.FlightsCollectionCarouselAnalyticsActionHandler;
import com.expedia.bookings.tracking.PackagesCollectionCarouselAnalyticsActionHandler;
import com.expedia.bookings.utils.navigation.DeepLinkActionHandler;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import com.expedia.hotels.constants.HotelErrorTrackingConstantsKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.search.utils.SearchFormHelper;
import com.expedia.search.utils.SearchFormParamsManager;
import hq2.InterfaceC32732k;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import m02.InterfaceC45746d1;
import m02.InterfaceC45785n0;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import ug3.InterfaceC75622c;
import xs2.InterfaceC83952c;
import zs2.InterfaceC88504d;

/* compiled from: MerchandisingActionHandler.kt */
@Metadata(m122959d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001Bk\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0001\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010!\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010'\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020&2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010*\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020)2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b*\u0010+J\u001f\u0010-\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020,2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b-\u0010.J\u001f\u00100\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020/2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b0\u00101J\u001f\u00103\u001a\u00020 2\u0006\u0010\u001f\u001a\u0002022\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b3\u00104J\u001f\u00106\u001a\u00020 2\u0006\u0010\u001f\u001a\u0002052\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b6\u00107J\u001f\u00109\u001a\u00020 2\u0006\u0010\u001f\u001a\u0002082\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b9\u0010:J\u001f\u0010<\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020;2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b<\u0010=J\u001f\u0010?\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020>2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b?\u0010@J\u001f\u0010C\u001a\u00020 2\u0006\u0010B\u001a\u00020A2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\bC\u0010DR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010ER\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010FR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010GR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010HR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010IR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010JR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010KR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010LR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010MR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010NR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010OR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010P¨\u0006Q"}, m122960d2 = {"Lug3/d;", "", "Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "hotelLauncher", "Lcom/expedia/bookings/androidcommon/navigation/LoginLauncher;", "loginLauncher", "Lcom/expedia/search/utils/SearchFormHelper;", "searchFormHelper", "Lcom/expedia/search/utils/SearchFormParamsManager;", "searchFormParamsManager", "Lcom/expedia/bookings/tracking/FlightsCollectionCarouselAnalyticsActionHandler;", "flightsCollectionCarouselAnalyticsActionHandler", "Lcom/expedia/bookings/tracking/PackagesCollectionCarouselAnalyticsActionHandler;", "packagesCollectionCarouselAnalyticsActionHandler", "Lcom/expedia/bookings/androidcommon/searchentry/GlobalNavActionHandler;", "globalNavActionHandler", "Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;", "deepLinkActionHandler", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "navUtilsWrapper", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "brandNameSource", "Lcom/expedia/bookings/deeplink/UniversalDeepLinkParser;", "deepLinkParser", "Lug3/a;", "collectionClickstreamAnalyticsActionHandler", "<init>", "(Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;Lcom/expedia/bookings/androidcommon/navigation/LoginLauncher;Lcom/expedia/search/utils/SearchFormHelper;Lcom/expedia/search/utils/SearchFormParamsManager;Lcom/expedia/bookings/tracking/FlightsCollectionCarouselAnalyticsActionHandler;Lcom/expedia/bookings/tracking/PackagesCollectionCarouselAnalyticsActionHandler;Lcom/expedia/bookings/androidcommon/searchentry/GlobalNavActionHandler;Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;Lcom/expedia/bookings/deeplink/UniversalDeepLinkParser;Lug3/a;)V", "Landroid/content/Context;", "context", "Lug3/c;", "action", "", "b", "(Landroid/content/Context;Lug3/c;)V", "Lug3/c$f;", "h", "(Lug3/c$f;Landroid/content/Context;)V", "Lug3/c$g;", "i", "(Lug3/c$g;Landroid/content/Context;)V", "Lug3/c$e;", "g", "(Lug3/c$e;Landroid/content/Context;)V", "Lug3/c$c;", "e", "(Lug3/c$c;Landroid/content/Context;)V", "Lug3/c$l;", "l", "(Lug3/c$l;Landroid/content/Context;)V", "Lug3/c$d;", PhoneLaunchActivity.TAG, "(Lug3/c$d;Landroid/content/Context;)V", "Lug3/c$h;", "j", "(Lug3/c$h;Landroid/content/Context;)V", "Lug3/c$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lug3/c$a;Landroid/content/Context;)V", "Lug3/c$b;", "d", "(Lug3/c$b;Landroid/content/Context;)V", "Lug3/c$i;", "k", "(Lug3/c$i;Landroid/content/Context;)V", "", "uriValue", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Landroid/content/Context;)V", "Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "Lcom/expedia/bookings/androidcommon/navigation/LoginLauncher;", "Lcom/expedia/search/utils/SearchFormHelper;", "Lcom/expedia/search/utils/SearchFormParamsManager;", "Lcom/expedia/bookings/tracking/FlightsCollectionCarouselAnalyticsActionHandler;", "Lcom/expedia/bookings/tracking/PackagesCollectionCarouselAnalyticsActionHandler;", "Lcom/expedia/bookings/androidcommon/searchentry/GlobalNavActionHandler;", "Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "Lcom/expedia/bookings/deeplink/UniversalDeepLinkParser;", "Lug3/a;", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ug3.d */
/* loaded from: classes6.dex */
public final class C75623d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final HotelLauncher hotelLauncher;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final LoginLauncher loginLauncher;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final SearchFormHelper searchFormHelper;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final SearchFormParamsManager searchFormParamsManager;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final FlightsCollectionCarouselAnalyticsActionHandler flightsCollectionCarouselAnalyticsActionHandler;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final PackagesCollectionCarouselAnalyticsActionHandler packagesCollectionCarouselAnalyticsActionHandler;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final GlobalNavActionHandler globalNavActionHandler;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final DeepLinkActionHandler deepLinkActionHandler;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final INavUtilsWrapper navUtilsWrapper;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final BrandNameSource brandNameSource;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final UniversalDeepLinkParser deepLinkParser;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC75620a collectionClickstreamAnalyticsActionHandler;

    public C75623d(@NotNull HotelLauncher hotelLauncher, @NotNull LoginLauncher loginLauncher, @NotNull SearchFormHelper searchFormHelper, @NotNull SearchFormParamsManager searchFormParamsManager, @NotNull FlightsCollectionCarouselAnalyticsActionHandler flightsCollectionCarouselAnalyticsActionHandler, @NotNull PackagesCollectionCarouselAnalyticsActionHandler packagesCollectionCarouselAnalyticsActionHandler, @NotNull GlobalNavActionHandler globalNavActionHandler, @NotNull DeepLinkActionHandler deepLinkActionHandler, @NotNull INavUtilsWrapper navUtilsWrapper, @NotNull BrandNameSource brandNameSource, @NotNull UniversalDeepLinkParser deepLinkParser, @NotNull InterfaceC75620a collectionClickstreamAnalyticsActionHandler) {
        Intrinsics.checkNotNullParameter(hotelLauncher, "hotelLauncher");
        Intrinsics.checkNotNullParameter(loginLauncher, "loginLauncher");
        Intrinsics.checkNotNullParameter(searchFormHelper, "searchFormHelper");
        Intrinsics.checkNotNullParameter(searchFormParamsManager, "searchFormParamsManager");
        Intrinsics.checkNotNullParameter(flightsCollectionCarouselAnalyticsActionHandler, "flightsCollectionCarouselAnalyticsActionHandler");
        Intrinsics.checkNotNullParameter(packagesCollectionCarouselAnalyticsActionHandler, "packagesCollectionCarouselAnalyticsActionHandler");
        Intrinsics.checkNotNullParameter(globalNavActionHandler, "globalNavActionHandler");
        Intrinsics.checkNotNullParameter(deepLinkActionHandler, "deepLinkActionHandler");
        Intrinsics.checkNotNullParameter(navUtilsWrapper, "navUtilsWrapper");
        Intrinsics.checkNotNullParameter(brandNameSource, "brandNameSource");
        Intrinsics.checkNotNullParameter(deepLinkParser, "deepLinkParser");
        Intrinsics.checkNotNullParameter(collectionClickstreamAnalyticsActionHandler, "collectionClickstreamAnalyticsActionHandler");
        this.hotelLauncher = hotelLauncher;
        this.loginLauncher = loginLauncher;
        this.searchFormHelper = searchFormHelper;
        this.searchFormParamsManager = searchFormParamsManager;
        this.flightsCollectionCarouselAnalyticsActionHandler = flightsCollectionCarouselAnalyticsActionHandler;
        this.packagesCollectionCarouselAnalyticsActionHandler = packagesCollectionCarouselAnalyticsActionHandler;
        this.globalNavActionHandler = globalNavActionHandler;
        this.deepLinkActionHandler = deepLinkActionHandler;
        this.navUtilsWrapper = navUtilsWrapper;
        this.brandNameSource = brandNameSource;
        this.deepLinkParser = deepLinkParser;
        this.collectionClickstreamAnalyticsActionHandler = collectionClickstreamAnalyticsActionHandler;
    }

    /* renamed from: a */
    public final void m236951a(String uriValue, Context context) {
        String lowerCase = this.brandNameSource.getBrandNameInEnglish().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        Uri uri = Uri.parse(uriValue);
        String host = uri.getHost();
        if (host == null || ((StringsKt.m130301U(host, HotelErrorTrackingConstantsKt.HOTELV2_LOB, false, 2, null) && Intrinsics.m123810e(lowerCase, "hcom")) || (StringsKt.m130301U(host, "expedia", false, 2, null) && Intrinsics.m123810e(lowerCase, "expedia")))) {
            this.deepLinkActionHandler.handleDeepLink(uriValue, context, false);
        } else {
            context.startActivity(new Intent("android.intent.action.VIEW", uri));
        }
    }

    /* renamed from: b */
    public final void m236952b(@NotNull Context context, @NotNull InterfaceC75622c action) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof InterfaceC75622c.ProductSearchFormAction) {
            m236961k((InterfaceC75622c.ProductSearchFormAction) action, context);
            return;
        }
        if (action instanceof InterfaceC75622c.LobSelectorAction) {
            m236958h((InterfaceC75622c.LobSelectorAction) action, context);
            return;
        }
        if (action instanceof InterfaceC75622c.g) {
            m236959i((InterfaceC75622c.g) action, context);
            return;
        }
        if (action instanceof InterfaceC75622c.CollectionLodgingCarouselAction) {
            m236953c((InterfaceC75622c.CollectionLodgingCarouselAction) action, context);
            return;
        }
        if (action instanceof InterfaceC75622c.CollectionLodgingListAction) {
            m236954d((InterfaceC75622c.CollectionLodgingListAction) action, context);
            return;
        }
        if (action instanceof InterfaceC75622c.d) {
            m236956f((InterfaceC75622c.d) action, context);
            return;
        }
        if (action instanceof InterfaceC75622c.h) {
            m236960j((InterfaceC75622c.h) action, context);
            return;
        }
        if (action instanceof InterfaceC75622c.TextAction) {
            m236962l((InterfaceC75622c.TextAction) action, context);
            return;
        }
        if (action instanceof InterfaceC75622c.k) {
            this.loginLauncher.launchLogin();
        } else if (action instanceof InterfaceC75622c.HeroBannerAction) {
            m236957g((InterfaceC75622c.HeroBannerAction) action, context);
        } else if (action instanceof InterfaceC75622c.ExperienceCardAction) {
            m236955e((InterfaceC75622c.ExperienceCardAction) action, context);
        }
    }

    /* renamed from: c */
    public final void m236953c(InterfaceC75622c.CollectionLodgingCarouselAction action, Context context) {
        AbstractC7318s interaction = action.getInteraction();
        if (interaction instanceof AbstractC7318s.j) {
            m236951a(((AbstractC7318s.j) interaction).getData().getDiscoveryUILinkAction().getResource().getUri().getValue(), context);
        }
    }

    /* renamed from: d */
    public final void m236954d(InterfaceC75622c.CollectionLodgingListAction action, Context context) {
        this.collectionClickstreamAnalyticsActionHandler.mo236932a(action.getData(), action.getInteraction(), action.getPageIdentifier());
        if (action.getInteraction() instanceof AbstractC7318s.j) {
            m236951a(((AbstractC7318s.j) action.getInteraction()).getData().getDiscoveryUILinkAction().getResource().getUri().getValue(), context);
        }
    }

    /* renamed from: e */
    public final void m236955e(InterfaceC75622c.ExperienceCardAction action, Context context) {
        InterfaceC83952c interaction = action.getInteraction();
        if (interaction instanceof InterfaceC83952c.ButtonClicked) {
            m236951a(((InterfaceC83952c.ButtonClicked) interaction).getUiLinkAction().getResource().getUri().getValue(), context);
        } else {
            if (!(interaction instanceof InterfaceC83952c.CardClicked)) {
                throw new NoWhenBranchMatchedException();
            }
            m236951a(((InterfaceC83952c.CardClicked) interaction).getUiLinkAction().getResource().getUri().getValue(), context);
        }
    }

    /* renamed from: f */
    public final void m236956f(InterfaceC75622c.d action, Context context) {
        String value;
        if (action instanceof InterfaceC75622c.d.a) {
            InterfaceC75622c.d.a aVar = (InterfaceC75622c.d.a) action;
            this.flightsCollectionCarouselAnalyticsActionHandler.trackCarouselInteraction(aVar.getEvent(), aVar.getCom.expedia.cars.utils.CarConstants.KEY_PAGE_IDENTIFIER java.lang.String());
        } else {
            if (!(action instanceof InterfaceC75622c.d.b)) {
                throw new NoWhenBranchMatchedException();
            }
            InterfaceC45785n0 interaction = ((InterfaceC75622c.d.b) action).getInteraction();
            if (interaction instanceof InterfaceC45785n0.a) {
                value = ((InterfaceC45785n0.a) interaction).getResource().getValue();
            } else {
                if (!(interaction instanceof InterfaceC45785n0.b)) {
                    throw new NoWhenBranchMatchedException();
                }
                value = ((InterfaceC45785n0.b) interaction).getOffer().getCardLink().getIncentivesActionLinkFragment().getResource().getValue();
            }
            m236951a(value, context);
        }
    }

    /* renamed from: g */
    public final void m236957g(InterfaceC75622c.HeroBannerAction action, Context context) {
        InterfaceC88504d action2 = action.getAction();
        if (!(action2 instanceof InterfaceC88504d.ButtonClicked)) {
            throw new NoWhenBranchMatchedException();
        }
        String value = ((InterfaceC88504d.ButtonClicked) action2).getUiLinkAction().getResource().getUri().getValue();
        if (StringsKt.m130301U(value, "login", false, 2, null) || StringsKt.m130301U(value, "signup", false, 2, null)) {
            this.loginLauncher.launchLogin();
        } else {
            m236951a(value, context);
        }
    }

    /* renamed from: h */
    public final void m236958h(InterfaceC75622c.LobSelectorAction action, Context context) {
        if (action.getAction() instanceof LobAction) {
            this.globalNavActionHandler.handleGlobalNavAction((LobAction) action.getAction(), context);
        }
    }

    /* renamed from: i */
    public final void m236959i(InterfaceC75622c.g action, Context context) {
        if (action.getUri() != null) {
            if (C41405k.m130421z(action.getUri(), "login", false, 2, null)) {
                this.loginLauncher.launchLogin();
            } else {
                m236951a(action.getUri(), context);
            }
        }
    }

    /* renamed from: j */
    public final void m236960j(InterfaceC75622c.h action, Context context) {
        String value;
        if (action instanceof InterfaceC75622c.h.a) {
            InterfaceC75622c.h.a aVar = (InterfaceC75622c.h.a) action;
            this.packagesCollectionCarouselAnalyticsActionHandler.trackCarouselInteraction(aVar.getEvent(), aVar.getCom.expedia.cars.utils.CarConstants.KEY_PAGE_IDENTIFIER java.lang.String());
        } else {
            if (!(action instanceof InterfaceC75622c.h.b)) {
                throw new NoWhenBranchMatchedException();
            }
            InterfaceC45746d1 interaction = ((InterfaceC75622c.h.b) action).getInteraction();
            if (interaction instanceof InterfaceC45746d1.a) {
                value = ((InterfaceC45746d1.a) interaction).getResource().getValue();
            } else {
                if (!(interaction instanceof InterfaceC45746d1.b)) {
                    throw new NoWhenBranchMatchedException();
                }
                value = ((InterfaceC45746d1.b) interaction).getOffer().getCardLink().getIncentivesActionLinkFragment().getResource().getValue();
            }
            m236951a(value, context);
        }
    }

    /* renamed from: k */
    public final void m236961k(InterfaceC75622c.ProductSearchFormAction action, Context context) {
        if (action.getAction() instanceof InterfaceC32732k.OnSearch) {
            HotelSearchParams hotelSearchParamsCreateHotelSearchParams$default = SearchFormHelper.createHotelSearchParams$default(this.searchFormHelper, ((InterfaceC32732k.OnSearch) action.getAction()).getSearchParams(), null, null, 6, null);
            this.searchFormParamsManager.updateHotelSearchParams(hotelSearchParamsCreateHotelSearchParams$default);
            this.hotelLauncher.startSharedUILodgingSearchForm(context, hotelSearchParamsCreateHotelSearchParams$default);
        }
    }

    /* renamed from: l */
    public final void m236962l(InterfaceC75622c.TextAction action, Context context) {
        InterfaceC7003a action2 = action.getAction();
        if (action2 instanceof InterfaceC7003a.LinkClicked) {
            String value = ((InterfaceC7003a.LinkClicked) action2).getUiLinkAction().getResource().getUri().getValue();
            DeepLink deepLink$default = DeepLinkParser.DefaultImpls.parseDeepLink$default(this.deepLinkParser, HttpUrl.INSTANCE.get(value), false, 2, null);
            if (deepLink$default instanceof WebDeepLink) {
                this.navUtilsWrapper.startWebViewActivity(context, value, true);
            } else if (deepLink$default instanceof MerchandisingDeeplink) {
                INavUtilsWrapper.DefaultImpls.goToMerchandisingActivity$default(this.navUtilsWrapper, context, value, null, false, 4, null);
            } else {
                m236951a(value, context);
            }
        }
    }
}
