package com.expedia.bookings.launch;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.C4702h;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4147w;
import androidx.viewpager2.adapter.AbstractC4847a;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.account.fragment.AccountSettingsFragment;
import com.expedia.bookings.home.HomeScreenFragment;
import com.expedia.bookings.inbox.InboxVrboFragment;
import com.expedia.bookings.launch.page.HomeScreenPage;
import com.expedia.bookings.launch.page.HomeScreenTabbedPage;
import com.expedia.bookings.loyalty.LoyaltyPillarFragment;
import com.expedia.bookings.sdui.TripsHomeFragmentArgs;
import com.expedia.bookings.sdui.TripsParentFragment;
import com.expedia.communications.fragment.CommunicationCenterFragment;
import com.expedia.communications.fragment.CommunicationCenterMessagePreviewsFragment;
import com.expedia.communications.fragment.InboxFragment;
import com.expedia.profile.account.AccountFragment;
import com.expedia.profile.account.VrbexProfileWebviewFragment;
import com.expedia.profile.rewards.RewardsFragment;
import com.expedia.search.p140ui.startsearch.StartSearchFragment;
import fg3.C27255d;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p308i3.C33545c;

/* compiled from: StorefrontPagerAdapter.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0010\u0010\u000bJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u001b¢\u0006\u0004\b\"\u0010#R\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010$R$\u0010&\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010,\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010\u000b\"\u0004\b/\u00100R\"\u00101\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b1\u00103\"\u0004\b4\u00105R\"\u00106\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00102\u001a\u0004\b6\u00103\"\u0004\b7\u00105R\u0018\u00108\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109¨\u0006:"}, m122960d2 = {"Lcom/expedia/bookings/launch/StorefrontPagerAdapter;", "Landroidx/viewpager2/adapter/a;", "Landroidx/fragment/app/FragmentActivity;", "fragmentActivity", "", "Lcom/expedia/bookings/launch/page/HomeScreenTabbedPage;", "tabPages", "<init>", "(Landroidx/fragment/app/FragmentActivity;Ljava/util/List;)V", "Landroidx/fragment/app/Fragment;", "setupTripsScreen", "()Landroidx/fragment/app/Fragment;", "", "position", "createFragment", "(I)Landroidx/fragment/app/Fragment;", "createTripNavHostFragment", "", "getItemId", "(I)J", "itemId", "", "containsItem", "(J)Z", "getItemCount", "()I", "items", "", "submitItems", "(Ljava/util/List;)V", "Landroidx/lifecycle/w;", "lifecycleObserver", "addLifecycleObserver", "(Landroidx/lifecycle/w;)V", "onDestroy", "()V", "Ljava/util/List;", "Landroidx/navigation/fragment/NavHostFragment;", "navHostFragment", "Landroidx/navigation/fragment/NavHostFragment;", "getNavHostFragment", "()Landroidx/navigation/fragment/NavHostFragment;", "setNavHostFragment", "(Landroidx/navigation/fragment/NavHostFragment;)V", "tripsNavHostFragment", "Landroidx/fragment/app/Fragment;", "getTripsNavHostFragment", "setTripsNavHostFragment", "(Landroidx/fragment/app/Fragment;)V", "isMultipaneSupportEnabled", "Z", "()Z", "setMultipaneSupportEnabled", "(Z)V", "isTemplateTripListEnabled", "setTemplateTripListEnabled", "pendingLifecycleObserver", "Landroidx/lifecycle/w;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class StorefrontPagerAdapter extends AbstractC4847a {
    public static final int $stable = 8;
    private boolean isMultipaneSupportEnabled;
    private boolean isTemplateTripListEnabled;
    private NavHostFragment navHostFragment;
    private InterfaceC4147w pendingLifecycleObserver;

    @NotNull
    private List<HomeScreenTabbedPage> tabPages;
    private Fragment tripsNavHostFragment;

    /* compiled from: StorefrontPagerAdapter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HomeScreenPage.values().length];
            try {
                iArr[HomeScreenPage.TRIPS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HomeScreenPage.HOME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HomeScreenPage.HOME_TEMPLATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[HomeScreenPage.PROFILE_LEGACY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[HomeScreenPage.PROFILE_ONE_KEY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[HomeScreenPage.SEARCH.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[HomeScreenPage.LOYALTY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[HomeScreenPage.LOYALTY_ONEKEY.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[HomeScreenPage.INBOX.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[HomeScreenPage.COMMUNICATION_CENTER_INBOX.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[HomeScreenPage.COMMUNICATION_CENTER.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[HomeScreenPage.INBOX_INTERACTIONS.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[HomeScreenPage.PROFILE_LEGACY_VRBEX.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[HomeScreenPage.EXPLORE_DISCOVER.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ StorefrontPagerAdapter(FragmentActivity fragmentActivity, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(fragmentActivity, (i14 & 2) != 0 ? C41063f.m123527n() : list);
    }

    private final Fragment setupTripsScreen() {
        if (!this.isMultipaneSupportEnabled && !this.isTemplateTripListEnabled) {
            return createTripNavHostFragment();
        }
        TripsParentFragment tripsParentFragment = new TripsParentFragment();
        InterfaceC4147w interfaceC4147w = this.pendingLifecycleObserver;
        if (interfaceC4147w != null) {
            tripsParentFragment.getLifecycle().mo18743a(interfaceC4147w);
        }
        this.pendingLifecycleObserver = null;
        this.tripsNavHostFragment = tripsParentFragment;
        return tripsParentFragment;
    }

    public final void addLifecycleObserver(@NotNull InterfaceC4147w lifecycleObserver) {
        AbstractC4126q lifecycle;
        AbstractC4126q lifecycle2;
        Intrinsics.checkNotNullParameter(lifecycleObserver, "lifecycleObserver");
        NavHostFragment navHostFragment = this.navHostFragment;
        if (navHostFragment == null || (lifecycle2 = navHostFragment.getLifecycle()) == null) {
            this.pendingLifecycleObserver = lifecycleObserver;
        } else {
            lifecycle2.mo18743a(lifecycleObserver);
        }
        Fragment fragment = this.tripsNavHostFragment;
        if (fragment == null || (lifecycle = fragment.getLifecycle()) == null) {
            return;
        }
        lifecycle.mo18743a(lifecycleObserver);
    }

    @Override // androidx.viewpager2.adapter.AbstractC4847a
    public boolean containsItem(long itemId) {
        List<HomeScreenTabbedPage> list = this.tabPages;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((HomeScreenTabbedPage) it.next()).getPage().ordinal() == ((int) itemId)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.viewpager2.adapter.AbstractC4847a
    @NotNull
    public Fragment createFragment(int position) {
        switch (WhenMappings.$EnumSwitchMapping$0[this.tabPages.get(position).getPage().ordinal()]) {
            case 1:
                return setupTripsScreen();
            case 2:
                return NavHostFragment.Companion.m22031b(NavHostFragment.INSTANCE, C9869R.navigation.storefront_nav_graph, null, 2, null);
            case 3:
                return new HomeScreenFragment();
            case 4:
                return new AccountSettingsFragment();
            case 5:
                return new AccountFragment();
            case 6:
                return new StartSearchFragment();
            case 7:
                return new LoyaltyPillarFragment();
            case 8:
                RewardsFragment rewardsFragment = new RewardsFragment();
                rewardsFragment.setArguments(C33545c.m99648b(TuplesKt.m122991a("OK_COMING_FROM_REWARDS_TAB", Boolean.TRUE)));
                return rewardsFragment;
            case 9:
                Bundle bundle = new Bundle();
                bundle.putString("ARG_TRACKING_NAME", "InboxVrboWebView");
                InboxVrboFragment inboxVrboFragment = new InboxVrboFragment();
                inboxVrboFragment.setArguments(bundle);
                return inboxVrboFragment;
            case 10:
                return new CommunicationCenterMessagePreviewsFragment();
            case 11:
                return new CommunicationCenterFragment();
            case 12:
                return new InboxFragment();
            case 13:
                return new VrbexProfileWebviewFragment();
            case 14:
                return new C27255d();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    public final Fragment createTripNavHostFragment() {
        NavHostFragment navHostFragmentM22032a = NavHostFragment.INSTANCE.m22032a(C9867R.navigation.trips_sdui_nav_graph, new TripsHomeFragmentArgs(null, false, 2, null).toBundle());
        InterfaceC4147w interfaceC4147w = this.pendingLifecycleObserver;
        if (interfaceC4147w != null) {
            navHostFragmentM22032a.getLifecycle().mo18743a(interfaceC4147w);
        }
        this.pendingLifecycleObserver = null;
        this.navHostFragment = navHostFragmentM22032a;
        return navHostFragmentM22032a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        return this.tabPages.size();
    }

    @Override // androidx.viewpager2.adapter.AbstractC4847a, androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public long getItemId(int position) {
        return this.tabPages.get(position).getPage().ordinal();
    }

    public final NavHostFragment getNavHostFragment() {
        return this.navHostFragment;
    }

    public final Fragment getTripsNavHostFragment() {
        return this.tripsNavHostFragment;
    }

    /* renamed from: isMultipaneSupportEnabled, reason: from getter */
    public final boolean getIsMultipaneSupportEnabled() {
        return this.isMultipaneSupportEnabled;
    }

    /* renamed from: isTemplateTripListEnabled, reason: from getter */
    public final boolean getIsTemplateTripListEnabled() {
        return this.isTemplateTripListEnabled;
    }

    public final void onDestroy() {
        this.navHostFragment = null;
        this.tripsNavHostFragment = null;
        this.tabPages = C41063f.m123527n();
    }

    public final void setMultipaneSupportEnabled(boolean z14) {
        this.isMultipaneSupportEnabled = z14;
    }

    public final void setNavHostFragment(NavHostFragment navHostFragment) {
        this.navHostFragment = navHostFragment;
    }

    public final void setTemplateTripListEnabled(boolean z14) {
        this.isTemplateTripListEnabled = z14;
    }

    public final void setTripsNavHostFragment(Fragment fragment) {
        this.tripsNavHostFragment = fragment;
    }

    public final void submitItems(@NotNull final List<HomeScreenTabbedPage> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        C4702h.e eVarM22503b = C4702h.m22503b(new C4702h.b() { // from class: com.expedia.bookings.launch.StorefrontPagerAdapter$submitItems$diff$1
            @Override // androidx.recyclerview.widget.C4702h.b
            public boolean areContentsTheSame(int oldItemPosition, int newItemPosition) {
                return ((HomeScreenTabbedPage) this.this$0.tabPages.get(oldItemPosition)).getPage() == items.get(newItemPosition).getPage();
            }

            @Override // androidx.recyclerview.widget.C4702h.b
            public boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
                return ((HomeScreenTabbedPage) this.this$0.tabPages.get(oldItemPosition)).getTab() == items.get(newItemPosition).getTab();
            }

            @Override // androidx.recyclerview.widget.C4702h.b
            public int getNewListSize() {
                return items.size();
            }

            @Override // androidx.recyclerview.widget.C4702h.b
            public int getOldListSize() {
                return this.this$0.tabPages.size();
            }
        });
        Intrinsics.checkNotNullExpressionValue(eVarM22503b, "calculateDiff(...)");
        this.tabPages = items;
        eVarM22503b.m22516c(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StorefrontPagerAdapter(@NotNull FragmentActivity fragmentActivity, @NotNull List<HomeScreenTabbedPage> tabPages) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(tabPages, "tabPages");
        this.tabPages = tabPages;
    }
}
