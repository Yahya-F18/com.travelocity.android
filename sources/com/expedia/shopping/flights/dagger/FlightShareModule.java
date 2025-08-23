package com.expedia.shopping.flights.dagger;

import com.expedia.analytics.tracking.GrowthTracking;
import com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel;
import com.expedia.bookings.androidcommon.socialshare.NewGrowthViewModel;
import com.expedia.bookings.androidcommon.socialshare.data.ShareScreenState;
import com.expedia.bookings.androidcommon.socialshare.utils.IScreenshotUtil;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.growth.p077vm.GrowthShareViewModelImpl;
import com.expedia.bookings.growth.p077vm.NewGrowthViewModelImpl;
import com.expedia.bookings.growth.utils.ShareLogHelperImpl;
import com.expedia.bookings.growth.utils.ShareUtils;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.GrowthShareInterface;
import com.expedia.util.AppShareableLink;
import com.expedia.util.SaveOnShareHelper;
import com.expedia.util.SocialShareSheetActionHelper;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightShareModule.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\\\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0007J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0007¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/shopping/flights/dagger/FlightShareModule;", "", "<init>", "()V", "provideGrowthShareViewModelBuilder", "Lkotlin/Function1;", "Lcom/expedia/bookings/androidcommon/socialshare/data/ShareScreenState;", "Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareViewModel;", "endpointProvider", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "posInfoProvider", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "growthSharingService", "Lcom/expedia/bookings/services/GrowthShareInterface;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "screenshotUtil", "Lcom/expedia/bookings/androidcommon/socialshare/utils/IScreenshotUtil;", "appShareableLink", "Lcom/expedia/util/AppShareableLink;", "shareLogHelper", "Lcom/expedia/bookings/growth/utils/ShareLogHelperImpl;", "saveOnShareHelper", "Lcom/expedia/util/SaveOnShareHelper;", "shareSheetActionHelper", "Lcom/expedia/util/SocialShareSheetActionHelper;", "provideNewGrowthViewModelBuilder", "Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;", "impl", "Lcom/expedia/bookings/growth/vm/NewGrowthViewModelImpl;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class FlightShareModule {
    public static final int $stable = 0;

    /* JADX INFO: Access modifiers changed from: private */
    public static final GrowthShareViewModelImpl provideGrowthShareViewModelBuilder$lambda$0(EndpointProviderInterface endpointProviderInterface, IPOSInfoProvider iPOSInfoProvider, GrowthShareInterface growthShareInterface, StringSource stringSource, IScreenshotUtil iScreenshotUtil, AppShareableLink appShareableLink, ShareLogHelperImpl shareLogHelperImpl, SaveOnShareHelper saveOnShareHelper, SocialShareSheetActionHelper socialShareSheetActionHelper, ShareScreenState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return new GrowthShareViewModelImpl(endpointProviderInterface, iPOSInfoProvider.getLocaleIdentifier(), String.valueOf(iPOSInfoProvider.getSiteId()), iPOSInfoProvider.getTwoLetterCountryCode(), growthShareInterface, state, new GrowthTracking(), stringSource, iScreenshotUtil, new ShareUtils(), appShareableLink, shareLogHelperImpl, saveOnShareHelper, socialShareSheetActionHelper);
    }

    @FlightScope
    @NotNull
    public final Function1<ShareScreenState, GrowthShareViewModel> provideGrowthShareViewModelBuilder(@NotNull final EndpointProviderInterface endpointProvider, @NotNull final IPOSInfoProvider posInfoProvider, @NotNull final GrowthShareInterface growthSharingService, @NotNull final StringSource stringSource, @NotNull final IScreenshotUtil screenshotUtil, @NotNull final AppShareableLink appShareableLink, @NotNull final ShareLogHelperImpl shareLogHelper, @NotNull final SaveOnShareHelper saveOnShareHelper, @NotNull final SocialShareSheetActionHelper shareSheetActionHelper) {
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(posInfoProvider, "posInfoProvider");
        Intrinsics.checkNotNullParameter(growthSharingService, "growthSharingService");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(screenshotUtil, "screenshotUtil");
        Intrinsics.checkNotNullParameter(appShareableLink, "appShareableLink");
        Intrinsics.checkNotNullParameter(shareLogHelper, "shareLogHelper");
        Intrinsics.checkNotNullParameter(saveOnShareHelper, "saveOnShareHelper");
        Intrinsics.checkNotNullParameter(shareSheetActionHelper, "shareSheetActionHelper");
        return new Function1() { // from class: com.expedia.shopping.flights.dagger.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightShareModule.provideGrowthShareViewModelBuilder$lambda$0(endpointProvider, posInfoProvider, growthSharingService, stringSource, screenshotUtil, appShareableLink, shareLogHelper, saveOnShareHelper, shareSheetActionHelper, (ShareScreenState) obj);
            }
        };
    }

    @FlightScope
    @NotNull
    public final NewGrowthViewModel provideNewGrowthViewModelBuilder(@NotNull NewGrowthViewModelImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
