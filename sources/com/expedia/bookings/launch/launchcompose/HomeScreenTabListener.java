package com.expedia.bookings.launch.launchcompose;

import aw3.C5609k0;
import aw3.C5629u0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.tab.HomeScreenBottomNavItem;
import com.expedia.bookings.androidcommon.tab.SelectedTab;
import com.expedia.bookings.androidcommon.tab.TabLayoutEventProducer;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: HomeScreenTabListener.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001dR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001d¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/launch/launchcompose/HomeScreenTabListener;", "Lcom/expedia/bookings/androidcommon/tab/TabLayoutEventProducer;", "Lxv3/o0;", "scope", "<init>", "(Lxv3/o0;)V", "Lcom/expedia/bookings/androidcommon/tab/HomeScreenBottomNavItem;", "tab", "", "onTabSelected", "(Lcom/expedia/bookings/androidcommon/tab/HomeScreenBottomNavItem;)V", "onTabUnselected", "onTabReselected", "Lxv3/o0;", "Law3/e0;", "Lcom/expedia/bookings/androidcommon/tab/SelectedTab;", "_selectedTab", "Law3/e0;", "Law3/d0;", "_onTabSelected", "Law3/d0;", "_onTabUnselected", "_onTabReselected", "Law3/s0;", "getSelectedTab", "()Law3/s0;", "selectedTab", "Law3/i0;", "getOnTabSelected", "()Law3/i0;", "getOnTabUnselected", "getOnTabReselected", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class HomeScreenTabListener implements TabLayoutEventProducer {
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
    private final InterfaceC84103o0 scope;

    /* compiled from: HomeScreenTabListener.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.launchcompose.HomeScreenTabListener$onTabReselected$1", m123675f = "HomeScreenTabListener.kt", m123676l = {51}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.launchcompose.HomeScreenTabListener$onTabReselected$1 */
    public static final class C117531 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ HomeScreenBottomNavItem $tab;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C117531(HomeScreenBottomNavItem homeScreenBottomNavItem, Continuation<? super C117531> continuation) {
            super(2, continuation);
            this.$tab = homeScreenBottomNavItem;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeScreenTabListener.this.new C117531(this.$tab, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = HomeScreenTabListener.this._onTabReselected;
                HomeScreenBottomNavItem homeScreenBottomNavItem = this.$tab;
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
            return ((C117531) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: HomeScreenTabListener.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.launchcompose.HomeScreenTabListener$onTabSelected$1", m123675f = "HomeScreenTabListener.kt", m123676l = {39}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.launchcompose.HomeScreenTabListener$onTabSelected$1 */
    public static final class C117541 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ SelectedTab $selectedTab;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C117541(SelectedTab selectedTab, Continuation<? super C117541> continuation) {
            super(2, continuation);
            this.$selectedTab = selectedTab;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeScreenTabListener.this.new C117541(this.$selectedTab, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = HomeScreenTabListener.this._onTabSelected;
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
            return ((C117541) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: HomeScreenTabListener.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.launchcompose.HomeScreenTabListener$onTabUnselected$1", m123675f = "HomeScreenTabListener.kt", m123676l = {PendingPointsDialogFragment.CRUISE_DAYS}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.launchcompose.HomeScreenTabListener$onTabUnselected$1 */
    public static final class C117551 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ HomeScreenBottomNavItem $tab;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C117551(HomeScreenBottomNavItem homeScreenBottomNavItem, Continuation<? super C117551> continuation) {
            super(2, continuation);
            this.$tab = homeScreenBottomNavItem;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeScreenTabListener.this.new C117551(this.$tab, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = HomeScreenTabListener.this._onTabUnselected;
                HomeScreenBottomNavItem homeScreenBottomNavItem = this.$tab;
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
            return ((C117551) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public HomeScreenTabListener(@NotNull InterfaceC84103o0 scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.scope = scope;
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

    public final void onTabReselected(@NotNull HomeScreenBottomNavItem tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        if (this._onTabReselected.mo25601h(tab)) {
            return;
        }
        C84086k.m264625d(this.scope, null, null, new C117531(tab, null), 3, null);
    }

    public final void onTabSelected(@NotNull HomeScreenBottomNavItem tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        SelectedTab selectedTab = new SelectedTab(tab, System.currentTimeMillis());
        this._selectedTab.setValue(selectedTab);
        if (this._onTabSelected.mo25601h(selectedTab)) {
            return;
        }
        C84086k.m264625d(this.scope, null, null, new C117541(selectedTab, null), 3, null);
    }

    public final void onTabUnselected(@NotNull HomeScreenBottomNavItem tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        if (this._onTabUnselected.mo25601h(tab)) {
            return;
        }
        C84086k.m264625d(this.scope, null, null, new C117551(tab, null), 3, null);
    }
}
