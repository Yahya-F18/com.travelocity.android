package com.expedia.bookings.itin.hotel.pricingRewards;

import androidx.view.InterfaceC4106k0;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.itin.common.ItinShareTextTemplates;
import com.expedia.bookings.itin.common.toolbar.ItinToolbarViewModel;
import com.expedia.bookings.itin.scopes.HasItinIdentifier;
import com.expedia.bookings.itin.scopes.HasItinRepo;
import com.expedia.bookings.itin.scopes.HasLifecycleOwner;
import com.expedia.bookings.itin.scopes.HasStringProvider;
import com.expedia.bookings.itin.tripstore.data.Itin;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: HotelItinPricingRewardsToolbarViewModel.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000*\u0014\b\u0000\u0010\u0005*\u00020\u0001*\u00020\u0002*\u00020\u0003*\u00020\u00042\u00020\u0006B\u000f\u0012\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0007\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0007\u0010\n\u001a\u0004\b\u000b\u0010\fR \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0017\u0010\u0012R \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0010\u001a\u0004\b\u001a\u0010\u0012R \u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0010\u001a\u0004\b\u001c\u0010\u0012R \u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0010\u001a\u0004\b\u001f\u0010\u0012R \u0010 \u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010\u0010\u001a\u0004\b!\u0010\u0012R'\u0010%\u001a\u0012\u0012\u0004\u0012\u00020#0\"j\b\u0012\u0004\u0012\u00020#`$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/itin/hotel/pricingRewards/HotelItinPricingRewardsToolbarViewModel;", "Lcom/expedia/bookings/itin/scopes/HasLifecycleOwner;", "Lcom/expedia/bookings/itin/scopes/HasStringProvider;", "Lcom/expedia/bookings/itin/scopes/HasItinRepo;", "Lcom/expedia/bookings/itin/scopes/HasItinIdentifier;", "S", "Lcom/expedia/bookings/itin/common/toolbar/ItinToolbarViewModel;", "scope", "<init>", "(Lcom/expedia/bookings/itin/scopes/HasLifecycleOwner;)V", "Lcom/expedia/bookings/itin/scopes/HasLifecycleOwner;", "getScope", "()Lcom/expedia/bookings/itin/scopes/HasLifecycleOwner;", "Lvt3/b;", "", "toolbarTitleSubject", "Lvt3/b;", "getToolbarTitleSubject", "()Lvt3/b;", "toolbarSubTitleSubject", "getToolbarSubTitleSubject", "", "shareIconVisibleSubject", "getShareIconVisibleSubject", "", "navigationBackPressedSubject", "getNavigationBackPressedSubject", "shareIconClickedSubject", "getShareIconClickedSubject", "Lcom/expedia/bookings/itin/common/ItinShareTextTemplates;", "showShareDialogSubject", "getShowShareDialogSubject", "folderContentDescriptionSubject", "getFolderContentDescriptionSubject", "Landroidx/lifecycle/k0;", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "Lcom/expedia/bookings/androidcommon/utils/LiveDataObserver;", "observer", "Landroidx/lifecycle/k0;", "getObserver", "()Landroidx/lifecycle/k0;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class HotelItinPricingRewardsToolbarViewModel<S extends HasLifecycleOwner & HasStringProvider & HasItinRepo & HasItinIdentifier> implements ItinToolbarViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<String> folderContentDescriptionSubject;

    @NotNull
    private final C78332b<Unit> navigationBackPressedSubject;

    @NotNull
    private final InterfaceC4106k0<Itin> observer;

    @NotNull
    private final S scope;

    @NotNull
    private final C78332b<Unit> shareIconClickedSubject;

    @NotNull
    private final C78332b<Boolean> shareIconVisibleSubject;

    @NotNull
    private final C78332b<ItinShareTextTemplates> showShareDialogSubject;

    @NotNull
    private final C78332b<String> toolbarSubTitleSubject;

    @NotNull
    private final C78332b<String> toolbarTitleSubject;

    public HotelItinPricingRewardsToolbarViewModel(@NotNull S scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.scope = scope;
        C78332b<String> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.toolbarTitleSubject = c78332bM246056c;
        C78332b<String> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.toolbarSubTitleSubject = c78332bM246056c2;
        C78332b<Boolean> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.shareIconVisibleSubject = c78332bM246056c3;
        C78332b<Unit> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.navigationBackPressedSubject = c78332bM246056c4;
        C78332b<Unit> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.shareIconClickedSubject = c78332bM246056c5;
        C78332b<ItinShareTextTemplates> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.showShareDialogSubject = c78332bM246056c6;
        C78332b<String> c78332bM246056c7 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c7, "create(...)");
        this.folderContentDescriptionSubject = c78332bM246056c7;
        InterfaceC4106k0<Itin> interfaceC4106k0 = new InterfaceC4106k0() { // from class: com.expedia.bookings.itin.hotel.pricingRewards.b
            @Override // androidx.view.InterfaceC4106k0
            public final void onChanged(Object obj) {
                HotelItinPricingRewardsToolbarViewModel.observer$lambda$0(this.f48565d, (Itin) obj);
            }
        };
        this.observer = interfaceC4106k0;
        scope.getItinRepo().getLiveDataItin().m18669j(scope.getLifecycleOwner(), interfaceC4106k0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$0(HotelItinPricingRewardsToolbarViewModel hotelItinPricingRewardsToolbarViewModel, Itin it) {
        Intrinsics.checkNotNullParameter(it, "it");
        hotelItinPricingRewardsToolbarViewModel.getToolbarTitleSubject().onNext(hotelItinPricingRewardsToolbarViewModel.scope.getStrings().fetch(C9867R.string.itin_price_reward_title));
    }

    @Override // com.expedia.bookings.itin.common.toolbar.ItinToolbarViewModel
    @NotNull
    public C78332b<String> getFolderContentDescriptionSubject() {
        return this.folderContentDescriptionSubject;
    }

    @Override // com.expedia.bookings.itin.common.toolbar.ItinToolbarViewModel
    @NotNull
    public C78332b<Unit> getNavigationBackPressedSubject() {
        return this.navigationBackPressedSubject;
    }

    @NotNull
    public final InterfaceC4106k0<Itin> getObserver() {
        return this.observer;
    }

    @NotNull
    public final S getScope() {
        return this.scope;
    }

    @Override // com.expedia.bookings.itin.common.toolbar.ItinToolbarViewModel
    @NotNull
    public C78332b<Unit> getShareIconClickedSubject() {
        return this.shareIconClickedSubject;
    }

    @Override // com.expedia.bookings.itin.common.toolbar.ItinToolbarViewModel
    @NotNull
    public C78332b<Boolean> getShareIconVisibleSubject() {
        return this.shareIconVisibleSubject;
    }

    @Override // com.expedia.bookings.itin.common.toolbar.ItinToolbarViewModel
    @NotNull
    public C78332b<ItinShareTextTemplates> getShowShareDialogSubject() {
        return this.showShareDialogSubject;
    }

    @Override // com.expedia.bookings.itin.common.toolbar.ItinToolbarViewModel
    @NotNull
    public C78332b<String> getToolbarSubTitleSubject() {
        return this.toolbarSubTitleSubject;
    }

    @Override // com.expedia.bookings.itin.common.toolbar.ItinToolbarViewModel
    @NotNull
    public C78332b<String> getToolbarTitleSubject() {
        return this.toolbarTitleSubject;
    }
}
