package com.expedia.bookings.launch;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.tab.HomeScreenBottomNavItem;
import com.expedia.bookings.featureconfig.BaseFeatureConfiguration;
import com.expedia.communications.inbox.CommunicationCenterBucketingUtil;
import com.expedia.search.utils.SearchFormHelper;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sg3.C68683b;

/* compiled from: HomeScreenBottomNavHelper.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0018R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/launch/HomeScreenBottomNavHelperImpl;", "Lcom/expedia/bookings/launch/HomeScreenBottomNavHelper;", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "productFlavourFeatureConfig", "Lcom/expedia/bookings/featureconfig/BaseFeatureConfiguration;", "baseFeatureConfiguration", "Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;", "communicationCenterBucketingUtil", "Lcom/expedia/search/utils/SearchFormHelper;", "searchFormHelper", "Lsg3/b;", "discoverTabBucketingUtil", "<init>", "(Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;Lcom/expedia/bookings/featureconfig/BaseFeatureConfiguration;Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;Lcom/expedia/search/utils/SearchFormHelper;Lsg3/b;)V", "", "shouldShowSearchTab", "()Z", "", "screenWidthDpi", "tabMode", "(I)I", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "Lcom/expedia/bookings/featureconfig/BaseFeatureConfiguration;", "Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;", "Lcom/expedia/search/utils/SearchFormHelper;", "Lsg3/b;", "", "Lcom/expedia/bookings/androidcommon/tab/HomeScreenBottomNavItem;", "getItems", "()Ljava/util/List;", "items", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class HomeScreenBottomNavHelperImpl implements HomeScreenBottomNavHelper {
    public static final int $stable = 8;

    @NotNull
    private final BaseFeatureConfiguration baseFeatureConfiguration;

    @NotNull
    private final CommunicationCenterBucketingUtil communicationCenterBucketingUtil;

    @NotNull
    private final C68683b discoverTabBucketingUtil;

    @NotNull
    private final ProductFlavourFeatureConfig productFlavourFeatureConfig;

    @NotNull
    private final SearchFormHelper searchFormHelper;

    public HomeScreenBottomNavHelperImpl(@NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig, @NotNull BaseFeatureConfiguration baseFeatureConfiguration, @NotNull CommunicationCenterBucketingUtil communicationCenterBucketingUtil, @NotNull SearchFormHelper searchFormHelper, @NotNull C68683b discoverTabBucketingUtil) {
        Intrinsics.checkNotNullParameter(productFlavourFeatureConfig, "productFlavourFeatureConfig");
        Intrinsics.checkNotNullParameter(baseFeatureConfiguration, "baseFeatureConfiguration");
        Intrinsics.checkNotNullParameter(communicationCenterBucketingUtil, "communicationCenterBucketingUtil");
        Intrinsics.checkNotNullParameter(searchFormHelper, "searchFormHelper");
        Intrinsics.checkNotNullParameter(discoverTabBucketingUtil, "discoverTabBucketingUtil");
        this.productFlavourFeatureConfig = productFlavourFeatureConfig;
        this.baseFeatureConfiguration = baseFeatureConfiguration;
        this.communicationCenterBucketingUtil = communicationCenterBucketingUtil;
        this.searchFormHelper = searchFormHelper;
        this.discoverTabBucketingUtil = discoverTabBucketingUtil;
    }

    private final boolean shouldShowSearchTab() {
        return !this.discoverTabBucketingUtil.m214705d() && (this.searchFormHelper.isRecentSearchOnLobSelectorEnabled() || this.searchFormHelper.isHcom());
    }

    @Override // com.expedia.bookings.launch.HomeScreenBottomNavHelper
    @NotNull
    public List<HomeScreenBottomNavItem> getItems() {
        List listM123516c = C41062e.m123516c();
        boolean zIsCommunicationCenterEnabled$default = CommunicationCenterBucketingUtil.DefaultImpls.isCommunicationCenterEnabled$default(this.communicationCenterBucketingUtil, false, 1, null);
        listM123516c.add(HomeScreenBottomNavItem.HOME);
        if (this.discoverTabBucketingUtil.m214705d()) {
            listM123516c.add(HomeScreenBottomNavItem.DISCOVER);
        }
        if (this.productFlavourFeatureConfig.isHcomBrand() && !zIsCommunicationCenterEnabled$default) {
            listM123516c.add(HomeScreenBottomNavItem.LOYALTY);
        }
        if (shouldShowSearchTab()) {
            listM123516c.add(HomeScreenBottomNavItem.SEARCH);
        }
        listM123516c.add(HomeScreenBottomNavItem.TRIPS);
        if (zIsCommunicationCenterEnabled$default) {
            listM123516c.add(HomeScreenBottomNavItem.NOTIFICATIONS);
        }
        if (this.baseFeatureConfiguration.isInboxEnabledForBottomNav() && !zIsCommunicationCenterEnabled$default) {
            listM123516c.add(HomeScreenBottomNavItem.INBOX);
        }
        listM123516c.add(HomeScreenBottomNavItem.PROFILE);
        return C41062e.m123514a(listM123516c);
    }

    @Override // com.expedia.bookings.launch.HomeScreenBottomNavHelper
    public int tabMode(int screenWidthDpi) {
        return (screenWidthDpi > 405 || getItems().size() < 5) ? 1 : 0;
    }
}
