package com.expedia.bookings.dagger;

import android.content.Context;
import android.location.Location;
import com.expedia.analytics.legacy.UISPrimeMergeInterceptor;
import com.expedia.analytics.tracking.GrowthTracking;
import com.expedia.bookings.androidcommon.location.CurrentLocationObservable;
import com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel;
import com.expedia.bookings.androidcommon.socialshare.data.ShareScreenState;
import com.expedia.bookings.androidcommon.socialshare.utils.IScreenshotUtil;
import com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.growth.p077vm.GrowthShareViewModelImpl;
import com.expedia.bookings.growth.utils.ShareLogHelperImpl;
import com.expedia.bookings.growth.utils.ShareUtils;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.GrowthShareInterface;
import com.expedia.bookings.services.GrowthSharingService;
import com.expedia.bookings.services.ILXServices;
import com.expedia.bookings.services.LXServices;
import com.expedia.p125lx.common.DestinationInputHelper;
import com.expedia.p125lx.common.DestinationInputHelperImpl;
import com.expedia.p125lx.common.LXOneKeyLoyaltyDataSource;
import com.expedia.p125lx.common.LXOneKeyLoyaltyDataSourceImpl;
import com.expedia.p125lx.common.LXState;
import com.expedia.p125lx.common.LXUtils;
import com.expedia.p125lx.dependency.scope.LXScope;
import com.expedia.p125lx.mapper.LXResultsMapper;
import com.expedia.p125lx.mapper.LXResultsMapperImpl;
import com.expedia.p125lx.searchresults.onekey.OneKeyBannerInteraction;
import com.expedia.p148vm.WebViewConfirmationUtils;
import com.expedia.util.AppShareableLink;
import com.expedia.util.SaveOnShareHelper;
import com.expedia.util.SocialShareSheetActionHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import ut3.C76443a;
import vs3.C78305b;
import vt3.C78331a;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;

/* compiled from: LXModule.kt */
@Metadata(m122959d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b!\u0010\"J\u0017\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020#H\u0007¢\u0006\u0004\b&\u0010'JW\u00109\u001a\u0002082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u0002042\u0006\u00107\u001a\u000206H\u0007¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\u00020<2\u0006\u0010$\u001a\u00020;H\u0007¢\u0006\u0004\b=\u0010>J\u0015\u0010A\u001a\b\u0012\u0004\u0012\u00020@0?H\u0007¢\u0006\u0004\bA\u0010BJ\u000f\u0010D\u001a\u00020CH\u0007¢\u0006\u0004\bD\u0010E¨\u0006F"}, m122960d2 = {"Lcom/expedia/bookings/dagger/LXModule;", "", "<init>", "()V", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProvider", "Lokhttp3/OkHttpClient;", "client", "Lokhttp3/Interceptor;", "interceptor", "Lcom/expedia/analytics/legacy/UISPrimeMergeInterceptor;", "uisPrimeMergeTraceIdInterceptor", "Lcom/expedia/bookings/services/ILXServices;", "provideLxServices", "(Lcom/expedia/bookings/server/EndpointProviderInterface;Lokhttp3/OkHttpClient;Lokhttp3/Interceptor;Lcom/expedia/analytics/legacy/UISPrimeMergeInterceptor;)Lcom/expedia/bookings/services/ILXServices;", "Lcom/expedia/bookings/services/GrowthSharingService;", "provideGrowthSharingServices", "(Lokhttp3/Interceptor;Lokhttp3/OkHttpClient;Lcom/expedia/bookings/server/EndpointProviderInterface;)Lcom/expedia/bookings/services/GrowthSharingService;", "Landroid/content/Context;", "context", "Lws3/q;", "Landroid/location/Location;", "provideLocationObservable", "(Landroid/content/Context;)Lws3/q;", "Lcom/expedia/lx/common/LXState;", "provideLXState", "()Lcom/expedia/lx/common/LXState;", "Lcom/expedia/lx/common/DestinationInputHelper;", "provideDestinationInputHelper", "()Lcom/expedia/lx/common/DestinationInputHelper;", "Lcom/expedia/lx/mapper/LXResultsMapperImpl;", "lxResultsMapper", "Lcom/expedia/lx/mapper/LXResultsMapper;", "provideLXResultsMapper", "(Lcom/expedia/lx/mapper/LXResultsMapperImpl;)Lcom/expedia/lx/mapper/LXResultsMapper;", "Lcom/expedia/vm/WebViewConfirmationUtils;", "impl", "Lcom/expedia/bookings/androidcommon/utils/WebViewConfirmationUtilsSource;", "provideWebViewConfirmationUtils", "(Lcom/expedia/vm/WebViewConfirmationUtils;)Lcom/expedia/bookings/androidcommon/utils/WebViewConfirmationUtilsSource;", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "posInfoProvider", "Lcom/expedia/bookings/services/GrowthShareInterface;", "growthSharingService", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/socialshare/utils/IScreenshotUtil;", "screenshotUtil", "Lcom/expedia/util/AppShareableLink;", "appShareableLink", "Lcom/expedia/bookings/growth/utils/ShareLogHelperImpl;", "shareLogHelper", "Lcom/expedia/util/SaveOnShareHelper;", "saveOnShareHelper", "Lcom/expedia/util/SocialShareSheetActionHelper;", "socialShareSheetActionHelper", "Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareViewModel;", "provideGrowthShareViewModel", "(Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;Lcom/expedia/bookings/services/GrowthShareInterface;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/socialshare/utils/IScreenshotUtil;Lcom/expedia/util/AppShareableLink;Lcom/expedia/bookings/growth/utils/ShareLogHelperImpl;Lcom/expedia/util/SaveOnShareHelper;Lcom/expedia/util/SocialShareSheetActionHelper;)Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareViewModel;", "Lcom/expedia/lx/common/LXOneKeyLoyaltyDataSourceImpl;", "Lcom/expedia/lx/common/LXOneKeyLoyaltyDataSource;", "provideLxOneKeyDataSource", "(Lcom/expedia/lx/common/LXOneKeyLoyaltyDataSourceImpl;)Lcom/expedia/lx/common/LXOneKeyLoyaltyDataSource;", "Lvt3/a;", "Lcom/expedia/lx/searchresults/onekey/OneKeyBannerInteraction;", "provideLxSwpAppliedSubject", "()Lvt3/a;", "Lcom/expedia/lx/common/LXUtils;", "provideLxUtils", "()Lcom/expedia/lx/common/LXUtils;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LXModule {
    public static final int $stable = 0;

    @NotNull
    public static final LXModule INSTANCE = new LXModule();

    private LXModule() {
    }

    @LXScope
    @NotNull
    public final DestinationInputHelper provideDestinationInputHelper() {
        return new DestinationInputHelperImpl();
    }

    @LXScope
    @NotNull
    public final GrowthShareViewModel provideGrowthShareViewModel(@NotNull EndpointProviderInterface endpointProvider, @NotNull IPOSInfoProvider posInfoProvider, @NotNull GrowthShareInterface growthSharingService, @NotNull StringSource stringSource, @NotNull IScreenshotUtil screenshotUtil, @NotNull AppShareableLink appShareableLink, @NotNull ShareLogHelperImpl shareLogHelper, @NotNull SaveOnShareHelper saveOnShareHelper, @NotNull SocialShareSheetActionHelper socialShareSheetActionHelper) {
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(posInfoProvider, "posInfoProvider");
        Intrinsics.checkNotNullParameter(growthSharingService, "growthSharingService");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(screenshotUtil, "screenshotUtil");
        Intrinsics.checkNotNullParameter(appShareableLink, "appShareableLink");
        Intrinsics.checkNotNullParameter(shareLogHelper, "shareLogHelper");
        Intrinsics.checkNotNullParameter(saveOnShareHelper, "saveOnShareHelper");
        Intrinsics.checkNotNullParameter(socialShareSheetActionHelper, "socialShareSheetActionHelper");
        return new GrowthShareViewModelImpl(endpointProvider, posInfoProvider.getLocaleIdentifier(), String.valueOf(posInfoProvider.getSiteId()), posInfoProvider.getTwoLetterCountryCode(), growthSharingService, ShareScreenState.ACTIVITY_INFO, new GrowthTracking(), stringSource, screenshotUtil, new ShareUtils(), appShareableLink, shareLogHelper, saveOnShareHelper, socialShareSheetActionHelper);
    }

    @LXScope
    @NotNull
    public final GrowthSharingService provideGrowthSharingServices(@NotNull Interceptor interceptor, @NotNull OkHttpClient client, @NotNull EndpointProviderInterface endpointProvider) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        String str = endpointProvider.getE3EndpointUrl() + "m/";
        AbstractC80857y abstractC80857yM245982b = C78305b.m245982b();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM245982b, "mainThread(...)");
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        return new GrowthSharingService(interceptor, str, client, abstractC80857yM245982b, abstractC80857yM239500d);
    }

    @LXScope
    @NotNull
    public final LXResultsMapper provideLXResultsMapper(@NotNull LXResultsMapperImpl lxResultsMapper) {
        Intrinsics.checkNotNullParameter(lxResultsMapper, "lxResultsMapper");
        return lxResultsMapper;
    }

    @LXScope
    @NotNull
    public final LXState provideLXState() {
        return new LXState();
    }

    @LXScope
    @NotNull
    public final AbstractC80849q<Location> provideLocationObservable(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AbstractC80849q<Location> abstractC80849qCreate = CurrentLocationObservable.create(context);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qCreate, "create(...)");
        return abstractC80849qCreate;
    }

    @LXScope
    @NotNull
    public final LXOneKeyLoyaltyDataSource provideLxOneKeyDataSource(@NotNull LXOneKeyLoyaltyDataSourceImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @LXScope
    @NotNull
    public final ILXServices provideLxServices(@NotNull EndpointProviderInterface endpointProvider, @NotNull OkHttpClient client, @NotNull Interceptor interceptor, @NotNull UISPrimeMergeInterceptor uisPrimeMergeTraceIdInterceptor) {
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(uisPrimeMergeTraceIdInterceptor, "uisPrimeMergeTraceIdInterceptor");
        String e3EndpointUrl = endpointProvider.getE3EndpointUrl();
        AbstractC80857y abstractC80857yM245982b = C78305b.m245982b();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM245982b, "mainThread(...)");
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        return new LXServices(e3EndpointUrl, client, interceptor, uisPrimeMergeTraceIdInterceptor, abstractC80857yM245982b, abstractC80857yM239500d);
    }

    @LXScope
    @NotNull
    public final C78331a<OneKeyBannerInteraction> provideLxSwpAppliedSubject() {
        C78331a<OneKeyBannerInteraction> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        return c78331aM246046c;
    }

    @LXScope
    @NotNull
    public final LXUtils provideLxUtils() {
        return LXUtils.INSTANCE;
    }

    @LXScope
    @NotNull
    public final WebViewConfirmationUtilsSource provideWebViewConfirmationUtils(@NotNull WebViewConfirmationUtils impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
