package com.expedia.bookings.launch.p080vm;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.engagement.util.BrandSelectorUtil;
import com.expedia.bookings.launch.displaylogic.DiscoverTabAnimationStateHolder;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.IUser;
import com.expedia.bookings.scheduler.BexDispatcher;
import com.expedia.bookings.scheduler.BexDispatchers;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.communications.inbox.CommunicationCenterBucketingUtil;
import com.expedia.communications.inbox.CommunicationCenterRepo;
import com.expediagroup.egds.tokens.C18515R;
import com.experiences.discover.C18533R;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;

/* compiled from: LaunchTabViewModelFactory.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001BS\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0001\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0019H\u0016J\b\u0010\u001b\u001a\u00020\u0019H\u0016J\b\u0010\u001c\u001a\u00020\u0019H\u0016J\b\u0010\u001d\u001a\u00020\u0019H\u0016J\b\u0010\u001e\u001a\u00020\u0019H\u0016J\b\u0010\u001f\u001a\u00020\u0019H\u0016J\b\u0010 \u001a\u00020!H\u0016J\u0018\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#H\u0002J\b\u0010&\u001a\u00020'H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006("}, m122960d2 = {"Lcom/expedia/bookings/launch/vm/LaunchTabViewModelFactoryImpl;", "Lcom/expedia/bookings/launch/vm/LaunchTabViewModelFactory;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "communicationCenterBucketingUtil", "Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;", "userStateManager", "Lcom/expedia/account/user/IUserStateManager;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "communicationCenterRepo", "Lcom/expedia/communications/inbox/CommunicationCenterRepo;", "brandNameProvider", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "discoverTabAnimationStateHolder", "Lcom/expedia/bookings/launch/displaylogic/DiscoverTabAnimationStateHolder;", "systemEventLogger", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "dispatcher", "Lkotlin/coroutines/CoroutineContext;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/communications/inbox/CommunicationCenterRepo;Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;Lcom/expedia/bookings/launch/displaylogic/DiscoverTabAnimationStateHolder;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lkotlin/coroutines/CoroutineContext;)V", "getDispatcher", "()Lkotlin/coroutines/CoroutineContext;", "createShopTabViewModel", "Lcom/expedia/bookings/launch/vm/LaunchTabViewModel;", "createSearchTabViewModel", "createTripsTabViewModel", "createLoyaltyTabViewModel", "createLaunchAccountTabViewModel", "createInboxTabViewModel", "createCommunicationCenterTabViewModel", "createDiscoverTabViewModel", "Lcom/expedia/bookings/launch/vm/LaunchDiscoverTabViewModel;", "getTabIcon", "", "iconVariant", "defaultIcon", "isVrboBrand", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LaunchTabViewModelFactoryImpl implements LaunchTabViewModelFactory {
    public static final int $stable = 8;

    @NotNull
    private final BrandNameSource brandNameProvider;

    @NotNull
    private final CommunicationCenterBucketingUtil communicationCenterBucketingUtil;

    @NotNull
    private final CommunicationCenterRepo communicationCenterRepo;

    @NotNull
    private final DiscoverTabAnimationStateHolder discoverTabAnimationStateHolder;

    @NotNull
    private final CoroutineContext dispatcher;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final IUserStateManager userStateManager;

    public LaunchTabViewModelFactoryImpl(@NotNull StringSource stringSource, @NotNull CommunicationCenterBucketingUtil communicationCenterBucketingUtil, @NotNull IUserStateManager userStateManager, @NotNull TnLEvaluator tnLEvaluator, @NotNull CommunicationCenterRepo communicationCenterRepo, @NotNull BrandNameSource brandNameProvider, @NotNull DiscoverTabAnimationStateHolder discoverTabAnimationStateHolder, @NotNull SystemEventLogger systemEventLogger, @BexDispatcher(BexDispatchers.f48983IO) @NotNull CoroutineContext dispatcher) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(communicationCenterBucketingUtil, "communicationCenterBucketingUtil");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(communicationCenterRepo, "communicationCenterRepo");
        Intrinsics.checkNotNullParameter(brandNameProvider, "brandNameProvider");
        Intrinsics.checkNotNullParameter(discoverTabAnimationStateHolder, "discoverTabAnimationStateHolder");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.stringSource = stringSource;
        this.communicationCenterBucketingUtil = communicationCenterBucketingUtil;
        this.userStateManager = userStateManager;
        this.tnLEvaluator = tnLEvaluator;
        this.communicationCenterRepo = communicationCenterRepo;
        this.brandNameProvider = brandNameProvider;
        this.discoverTabAnimationStateHolder = discoverTabAnimationStateHolder;
        this.systemEventLogger = systemEventLogger;
        this.dispatcher = dispatcher;
    }

    private final int getTabIcon(int iconVariant, int defaultIcon) {
        return (this.tnLEvaluator.isVariant(TnLMVTValue.APP_ICON_REFRESH, true) && BrandSelectorUtil.INSTANCE.isBexOrHcomBrand(this.brandNameProvider.getBrandName())) ? iconVariant : defaultIcon;
    }

    private final boolean isVrboBrand() {
        return C41405k.m130398A(this.brandNameProvider.getBrandName(), "vrbo", true);
    }

    @Override // com.expedia.bookings.launch.p080vm.LaunchTabViewModelFactory
    @NotNull
    public LaunchTabViewModel createCommunicationCenterTabViewModel() {
        int i14;
        int tabIcon = getTabIcon(C9869R.drawable.ic_comment, C18515R.drawable.icon__comment);
        if (this.communicationCenterBucketingUtil.shouldShowInboxTab()) {
            i14 = C9869R.string.inbox_tab;
        } else {
            tabIcon = C18515R.drawable.icon__notifications;
            i14 = C9869R.string.notification_center;
        }
        return new LaunchCommunicationCenterTabViewModel(this.stringSource.fetch(i14), tabIcon, this.communicationCenterRepo, this.communicationCenterBucketingUtil, this.dispatcher);
    }

    @Override // com.expedia.bookings.launch.p080vm.LaunchTabViewModelFactory
    @NotNull
    public LaunchTabViewModel createInboxTabViewModel() {
        return new LaunchCommunicationCenterTabViewModel(this.stringSource.fetch(C9869R.string.inbox_tab), isVrboBrand() ? C18515R.drawable.icon__comment : C9869R.drawable.icon__inbox, this.communicationCenterRepo, this.communicationCenterBucketingUtil, this.dispatcher);
    }

    @Override // com.expedia.bookings.launch.p080vm.LaunchTabViewModelFactory
    @NotNull
    public LaunchTabViewModel createLaunchAccountTabViewModel() {
        return new LaunchTabViewModel(this.stringSource.fetch(C9869R.string.account_settings_menu_label_bex_hcom), isVrboBrand() ? C18515R.drawable.icon__person : getTabIcon(C9869R.drawable.ic_person, C18515R.drawable.icon__account_circle));
    }

    @Override // com.expedia.bookings.launch.p080vm.LaunchTabViewModelFactory
    @NotNull
    public LaunchTabViewModel createLoyaltyTabViewModel() {
        IUser user = this.userStateManager.getUserSource().getUser();
        return new LaunchTabViewModel(this.stringSource.fetch(C9869R.string.loyalty_tab), ((user == null || !user.getOneKeyUserInfo()) && !TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.ONE_KEY_ANONYMOUS_BEX_ANDROID, false, 2, null)) ? C9869R.drawable.ic_loyalty_tab : C18515R.drawable.icon__onekey);
    }

    @Override // com.expedia.bookings.launch.p080vm.LaunchTabViewModelFactory
    @NotNull
    public LaunchTabViewModel createSearchTabViewModel() {
        return new LaunchTabViewModel(this.stringSource.fetch(C9869R.string.nav_tab_search), getTabIcon(C9869R.drawable.ic_search, C18515R.drawable.icon__search));
    }

    @Override // com.expedia.bookings.launch.p080vm.LaunchTabViewModelFactory
    @NotNull
    public LaunchTabViewModel createShopTabViewModel() {
        if (isVrboBrand()) {
            return new LaunchTabViewModel(this.stringSource.fetch(C9869R.string.shop), C18515R.drawable.icon__home);
        }
        return new LaunchTabViewModel(this.stringSource.fetch(C9869R.string.shop), this.tnLEvaluator.isVariantTwo(TnLMVTValue.DISCOVER_TAB, true) ? getTabIcon(C9869R.drawable.ic_search, C18515R.drawable.icon__search) : getTabIcon(C9869R.drawable.ic_home, C18515R.drawable.icon__home));
    }

    @Override // com.expedia.bookings.launch.p080vm.LaunchTabViewModelFactory
    @NotNull
    public LaunchTabViewModel createTripsTabViewModel() {
        return new LaunchTabViewModel((this.tnLEvaluator.isVariant(TnLMVTValue.NEW_TRIPS_NAV_TEXT_VRBO, true) || this.tnLEvaluator.isVariant(TnLMVTValue.NEW_TRIPS_NAV_TEXT_BEX, true)) ? this.stringSource.fetch(C9869R.string.trip_planner_tab) : this.stringSource.fetch(C9869R.string.trips), this.tnLEvaluator.isVariant(TnLMVTValue.NEW_TRIPS_ICON, true) ? C18515R.drawable.icon__trips : this.tnLEvaluator.isVariant(TnLMVTValue.APP_ICON_REFRESH, true) ? C9869R.drawable.ic_work : C18515R.drawable.icon__work);
    }

    @NotNull
    public final CoroutineContext getDispatcher() {
        return this.dispatcher;
    }

    @Override // com.expedia.bookings.launch.p080vm.LaunchTabViewModelFactory
    @NotNull
    public LaunchDiscoverTabViewModel createDiscoverTabViewModel() {
        return new LaunchDiscoverTabViewModel(this.stringSource.fetch(C18533R.string.discover_tab_header), C9869R.drawable.ic_discover_medium, this.discoverTabAnimationStateHolder, this.systemEventLogger);
    }
}
