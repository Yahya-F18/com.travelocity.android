package com.expedia.bookings.launch;

import aw3.C5609k0;
import aw3.C5629u0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.tab.HomeScreenBottomNavItem;
import com.expedia.bookings.androidcommon.tab.SelectedTab;
import com.expedia.bookings.androidcommon.tab.TabLayoutSubject;
import com.google.android.material.tabs.TabLayout;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: HomeScreenTabLayoutSubject.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0017R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00120\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00120\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00180\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010!R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00180\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010!¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/launch/HomeScreenTabLayoutSubject;", "Lcom/expedia/bookings/androidcommon/tab/TabLayoutSubject;", "Lxv3/o0;", "scope", "Lcom/expedia/bookings/launch/HomeScreenBottomNavHelper;", "bottomNavHelper", "<init>", "(Lxv3/o0;Lcom/expedia/bookings/launch/HomeScreenBottomNavHelper;)V", "Lcom/google/android/material/tabs/TabLayout$f;", "tab", "", "onTabSelected", "(Lcom/google/android/material/tabs/TabLayout$f;)V", "onTabUnselected", "onTabReselected", "Lxv3/o0;", "Lcom/expedia/bookings/launch/HomeScreenBottomNavHelper;", "Law3/e0;", "Lcom/expedia/bookings/androidcommon/tab/SelectedTab;", "_selectedTab", "Law3/e0;", "Law3/d0;", "_onTabSelected", "Law3/d0;", "Lcom/expedia/bookings/androidcommon/tab/HomeScreenBottomNavItem;", "_onTabUnselected", "_onTabReselected", "Law3/s0;", "getSelectedTab", "()Law3/s0;", "selectedTab", "Law3/i0;", "getOnTabSelected", "()Law3/i0;", "getOnTabUnselected", "getOnTabReselected", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class HomeScreenTabLayoutSubject implements TabLayoutSubject {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5595d0<HomeScreenBottomNavItem> _onTabReselected;

    @NotNull
    private final InterfaceC5595d0<SelectedTab> _onTabSelected;

    @NotNull
    private final InterfaceC5595d0<HomeScreenBottomNavItem> _onTabUnselected;

    @NotNull
    private final InterfaceC5597e0<SelectedTab> _selectedTab;

    @NotNull
    private final HomeScreenBottomNavHelper bottomNavHelper;

    @NotNull
    private final InterfaceC84103o0 scope;

    /* compiled from: HomeScreenTabLayoutSubject.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.HomeScreenTabLayoutSubject$onTabReselected$1", m123675f = "HomeScreenTabLayoutSubject.kt", m123676l = {57}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.HomeScreenTabLayoutSubject$onTabReselected$1 */
    public static final class C116071 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ HomeScreenBottomNavItem $item;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C116071(HomeScreenBottomNavItem homeScreenBottomNavItem, Continuation<? super C116071> continuation) {
            super(2, continuation);
            this.$item = homeScreenBottomNavItem;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeScreenTabLayoutSubject.this.new C116071(this.$item, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = HomeScreenTabLayoutSubject.this._onTabReselected;
                HomeScreenBottomNavItem homeScreenBottomNavItem = this.$item;
                this.label = 1;
                if (interfaceC5595d0.emit(homeScreenBottomNavItem, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C116071) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: HomeScreenTabLayoutSubject.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.HomeScreenTabLayoutSubject$onTabSelected$1", m123675f = "HomeScreenTabLayoutSubject.kt", m123676l = {43}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.HomeScreenTabLayoutSubject$onTabSelected$1 */
    public static final class C116081 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ SelectedTab $selectedTab;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C116081(SelectedTab selectedTab, Continuation<? super C116081> continuation) {
            super(2, continuation);
            this.$selectedTab = selectedTab;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeScreenTabLayoutSubject.this.new C116081(this.$selectedTab, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = HomeScreenTabLayoutSubject.this._onTabSelected;
                SelectedTab selectedTab = this.$selectedTab;
                this.label = 1;
                if (interfaceC5595d0.emit(selectedTab, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C116081) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: HomeScreenTabLayoutSubject.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.HomeScreenTabLayoutSubject$onTabUnselected$1", m123675f = "HomeScreenTabLayoutSubject.kt", m123676l = {50}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.HomeScreenTabLayoutSubject$onTabUnselected$1 */
    public static final class C116091 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ HomeScreenBottomNavItem $item;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C116091(HomeScreenBottomNavItem homeScreenBottomNavItem, Continuation<? super C116091> continuation) {
            super(2, continuation);
            this.$item = homeScreenBottomNavItem;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeScreenTabLayoutSubject.this.new C116091(this.$item, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = HomeScreenTabLayoutSubject.this._onTabUnselected;
                HomeScreenBottomNavItem homeScreenBottomNavItem = this.$item;
                this.label = 1;
                if (interfaceC5595d0.emit(homeScreenBottomNavItem, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C116091) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public HomeScreenTabLayoutSubject(@NotNull InterfaceC84103o0 scope, @NotNull HomeScreenBottomNavHelper bottomNavHelper) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(bottomNavHelper, "bottomNavHelper");
        this.scope = scope;
        this.bottomNavHelper = bottomNavHelper;
        this._selectedTab = C5629u0.m25784a(new SelectedTab(HomeScreenBottomNavItem.HOME, -1L));
        this._onTabSelected = C5609k0.m25715b(0, 0, null, 7, null);
        this._onTabUnselected = C5609k0.m25715b(0, 0, null, 7, null);
        this._onTabReselected = C5609k0.m25715b(0, 0, null, 7, null);
    }

    @Override // com.expedia.bookings.androidcommon.tab.TabLayoutEventProducer
    @NotNull
    public InterfaceC5605i0<HomeScreenBottomNavItem> getOnTabReselected() {
        return this._onTabReselected;
    }

    @Override // com.expedia.bookings.androidcommon.tab.TabLayoutEventProducer
    @NotNull
    public InterfaceC5605i0<SelectedTab> getOnTabSelected() {
        return this._onTabSelected;
    }

    @Override // com.expedia.bookings.androidcommon.tab.TabLayoutEventProducer
    @NotNull
    public InterfaceC5605i0<HomeScreenBottomNavItem> getOnTabUnselected() {
        return this._onTabUnselected;
    }

    @Override // com.expedia.bookings.androidcommon.tab.TabLayoutEventProducer
    @NotNull
    public InterfaceC5625s0<SelectedTab> getSelectedTab() {
        return this._selectedTab;
    }

    @Override // com.expedia.bookings.androidcommon.tab.TabLayoutSubject, com.google.android.material.tabs.TabLayout.InterfaceC19042c
    public void onTabReselected(@NotNull TabLayout.C19045f tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        HomeScreenBottomNavItem homeScreenBottomNavItem = (HomeScreenBottomNavItem) CollectionsKt.m123365x0(this.bottomNavHelper.getItems(), tab.m51697g());
        if (homeScreenBottomNavItem == null || this._onTabReselected.mo25601h(homeScreenBottomNavItem)) {
            return;
        }
        C84086k.m264625d(this.scope, null, null, new C116071(homeScreenBottomNavItem, null), 3, null);
    }

    @Override // com.expedia.bookings.androidcommon.tab.TabLayoutSubject, com.google.android.material.tabs.TabLayout.InterfaceC19042c
    public void onTabSelected(@NotNull TabLayout.C19045f tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        HomeScreenBottomNavItem homeScreenBottomNavItem = (HomeScreenBottomNavItem) CollectionsKt.m123365x0(this.bottomNavHelper.getItems(), tab.m51697g());
        if (homeScreenBottomNavItem == null) {
            return;
        }
        SelectedTab selectedTab = new SelectedTab(homeScreenBottomNavItem, System.currentTimeMillis());
        this._selectedTab.setValue(selectedTab);
        if (this._onTabSelected.mo25601h(selectedTab)) {
            return;
        }
        C84086k.m264625d(this.scope, null, null, new C116081(selectedTab, null), 3, null);
    }

    @Override // com.expedia.bookings.androidcommon.tab.TabLayoutSubject, com.google.android.material.tabs.TabLayout.InterfaceC19042c
    public void onTabUnselected(@NotNull TabLayout.C19045f tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        HomeScreenBottomNavItem homeScreenBottomNavItem = (HomeScreenBottomNavItem) CollectionsKt.m123365x0(this.bottomNavHelper.getItems(), tab.m51697g());
        if (homeScreenBottomNavItem == null || this._onTabUnselected.mo25601h(homeScreenBottomNavItem)) {
            return;
        }
        C84086k.m264625d(this.scope, null, null, new C116091(homeScreenBottomNavItem, null), 3, null);
    }
}
