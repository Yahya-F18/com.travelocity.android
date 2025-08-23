package com.expedia.bookings.launch.page;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.androidcommon.tab.HomeScreenBottomNavItem;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.launch.HomeScreenBottomNavHelper;
import com.expedia.bookings.launch.referral.ShortJourneyConstants;
import com.expedia.bookings.platformfeatures.user.IUser;
import com.expedia.bookings.tnl.TnLEvaluator;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeScreenTabbedPageProvider.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R \u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR \u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/launch/page/HomeScreenTabbedPageProviderImpl;", "Lcom/expedia/bookings/launch/page/HomeScreenTabbedPageProvider;", "Lcom/expedia/bookings/launch/HomeScreenBottomNavHelper;", "bottomNavHelper", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/account/user/IUserStateManager;", "userStateManager", "<init>", "(Lcom/expedia/bookings/launch/HomeScreenBottomNavHelper;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/account/user/IUserStateManager;)V", "", "Lcom/expedia/bookings/launch/page/HomeScreenTabbedPage;", "initialItems", "()Ljava/util/List;", "", "syncPages", "()V", "Lcom/expedia/bookings/androidcommon/tab/HomeScreenBottomNavItem;", "bottomNavItem", "Lcom/expedia/bookings/launch/page/HomeScreenPage;", ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE, "updatePage", "(Lcom/expedia/bookings/androidcommon/tab/HomeScreenBottomNavItem;Lcom/expedia/bookings/launch/page/HomeScreenPage;)V", "Lcom/expedia/bookings/launch/HomeScreenBottomNavHelper;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/account/user/IUserStateManager;", "Law3/e0;", "_tabbedPages", "Law3/e0;", "Law3/s0;", "getTabbedPages", "()Law3/s0;", "tabbedPages", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class HomeScreenTabbedPageProviderImpl implements HomeScreenTabbedPageProvider {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<List<HomeScreenTabbedPage>> _tabbedPages;

    @NotNull
    private final HomeScreenBottomNavHelper bottomNavHelper;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final IUserStateManager userStateManager;

    /* compiled from: HomeScreenTabbedPageProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HomeScreenBottomNavItem.values().length];
            try {
                iArr[HomeScreenBottomNavItem.HOME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HomeScreenBottomNavItem.LOYALTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HomeScreenBottomNavItem.TRIPS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[HomeScreenBottomNavItem.INBOX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[HomeScreenBottomNavItem.PROFILE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[HomeScreenBottomNavItem.SEARCH.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[HomeScreenBottomNavItem.NOTIFICATIONS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[HomeScreenBottomNavItem.DISCOVER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public HomeScreenTabbedPageProviderImpl(@NotNull HomeScreenBottomNavHelper bottomNavHelper, @NotNull TnLEvaluator tnLEvaluator, @NotNull IUserStateManager userStateManager) {
        Intrinsics.checkNotNullParameter(bottomNavHelper, "bottomNavHelper");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        this.bottomNavHelper = bottomNavHelper;
        this.tnLEvaluator = tnLEvaluator;
        this.userStateManager = userStateManager;
        this._tabbedPages = C5629u0.m25784a(initialItems());
    }

    private final List<HomeScreenTabbedPage> initialItems() {
        HomeScreenPage homeScreenPage;
        List<HomeScreenBottomNavItem> items = this.bottomNavHelper.getItems();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(items, 10));
        for (HomeScreenBottomNavItem homeScreenBottomNavItem : items) {
            switch (WhenMappings.$EnumSwitchMapping$0[homeScreenBottomNavItem.ordinal()]) {
                case 1:
                    homeScreenPage = HomeScreenPage.HOME;
                    break;
                case 2:
                    IUser user = this.userStateManager.getUserSource().getUser();
                    if (user == null || !user.getOneKeyUserInfo()) {
                        homeScreenPage = HomeScreenPage.LOYALTY;
                        break;
                    } else {
                        homeScreenPage = HomeScreenPage.LOYALTY_ONEKEY;
                        break;
                    }
                case 3:
                    homeScreenPage = HomeScreenPage.TRIPS;
                    break;
                case 4:
                    if (this.tnLEvaluator.isVariant(TnLMVTValue.INBOX_INTERACTIONS_STACK, true)) {
                        homeScreenPage = HomeScreenPage.INBOX_INTERACTIONS;
                        break;
                    } else if (this.tnLEvaluator.isVariant(TnLMVTValue.COMMUNICATION_CENTER_INBOX, true)) {
                        homeScreenPage = HomeScreenPage.COMMUNICATION_CENTER_INBOX;
                        break;
                    } else {
                        homeScreenPage = HomeScreenPage.INBOX;
                        break;
                    }
                case 5:
                    if (TnLEvaluator.DefaultImpls.isVariantOne$default(this.tnLEvaluator, TnLMVTValue.SKIP_OI_CHECK, false, 2, null)) {
                        homeScreenPage = HomeScreenPage.PROFILE_ONE_KEY;
                        break;
                    } else {
                        homeScreenPage = HomeScreenPage.PROFILE_LEGACY;
                        break;
                    }
                case 6:
                    homeScreenPage = HomeScreenPage.SEARCH;
                    break;
                case 7:
                    if (this.tnLEvaluator.isVariant(TnLMVTValue.INBOX_INTERACTIONS_STACK, true)) {
                        homeScreenPage = HomeScreenPage.INBOX_INTERACTIONS;
                        break;
                    } else {
                        homeScreenPage = HomeScreenPage.COMMUNICATION_CENTER;
                        break;
                    }
                case 8:
                    homeScreenPage = HomeScreenPage.EXPLORE_DISCOVER;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            arrayList.add(new HomeScreenTabbedPage(homeScreenBottomNavItem, homeScreenPage));
        }
        return arrayList;
    }

    @Override // com.expedia.bookings.launch.page.HomeScreenTabbedPageProvider
    @NotNull
    public InterfaceC5625s0<List<HomeScreenTabbedPage>> getTabbedPages() {
        return this._tabbedPages;
    }

    @Override // com.expedia.bookings.launch.page.HomeScreenTabbedPageProvider
    public void syncPages() {
        this._tabbedPages.setValue(initialItems());
    }

    @Override // com.expedia.bookings.launch.page.HomeScreenTabbedPageProvider
    public void updatePage(@NotNull HomeScreenBottomNavItem bottomNavItem, @NotNull HomeScreenPage page) {
        List<HomeScreenTabbedPage> value;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(bottomNavItem, "bottomNavItem");
        Intrinsics.checkNotNullParameter(page, "page");
        InterfaceC5597e0<List<HomeScreenTabbedPage>> interfaceC5597e0 = this._tabbedPages;
        do {
            value = interfaceC5597e0.getValue();
            List<HomeScreenTabbedPage> list = value;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (HomeScreenTabbedPage homeScreenTabbedPageCopy$default : list) {
                if (homeScreenTabbedPageCopy$default.getTab() == bottomNavItem) {
                    homeScreenTabbedPageCopy$default = HomeScreenTabbedPage.copy$default(homeScreenTabbedPageCopy$default, null, page, 1, null);
                }
                arrayList.add(homeScreenTabbedPageCopy$default);
            }
        } while (!interfaceC5597e0.compareAndSet(value, arrayList));
    }
}
