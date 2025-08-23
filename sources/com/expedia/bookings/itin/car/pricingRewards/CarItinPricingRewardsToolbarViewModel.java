package com.expedia.bookings.itin.car.pricingRewards;

import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.common.ItinShareTextTemplates;
import com.expedia.bookings.itin.common.toolbar.ItinToolbarViewModel;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.utils.tracking.ITripsTracking;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: CarItinPricingRewardsToolbarViewModel.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\fR \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0017\u0010\u0012R \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0010\u001a\u0004\b\u001a\u0010\u0012R \u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0010\u001a\u0004\b\u001c\u0010\u0012R \u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0010\u001a\u0004\b\u001f\u0010\u0012R \u0010 \u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010\u0010\u001a\u0004\b!\u0010\u0012¨\u0006\""}, m122960d2 = {"Lcom/expedia/bookings/itin/car/pricingRewards/CarItinPricingRewardsToolbarViewModel;", "Lcom/expedia/bookings/itin/common/toolbar/ItinToolbarViewModel;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "strings", "Lcom/expedia/bookings/itin/utils/tracking/ITripsTracking;", "tripsTracking", "Lvt3/a;", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "itinSubject", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/itin/utils/tracking/ITripsTracking;Lvt3/a;)V", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/itin/utils/tracking/ITripsTracking;", "Lvt3/b;", "", "toolbarTitleSubject", "Lvt3/b;", "getToolbarTitleSubject", "()Lvt3/b;", "toolbarSubTitleSubject", "getToolbarSubTitleSubject", "", "shareIconVisibleSubject", "getShareIconVisibleSubject", "", "navigationBackPressedSubject", "getNavigationBackPressedSubject", "shareIconClickedSubject", "getShareIconClickedSubject", "Lcom/expedia/bookings/itin/common/ItinShareTextTemplates;", "showShareDialogSubject", "getShowShareDialogSubject", "folderContentDescriptionSubject", "getFolderContentDescriptionSubject", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CarItinPricingRewardsToolbarViewModel implements ItinToolbarViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<String> folderContentDescriptionSubject;

    @NotNull
    private final C78332b<Unit> navigationBackPressedSubject;

    @NotNull
    private final C78332b<Unit> shareIconClickedSubject;

    @NotNull
    private final C78332b<Boolean> shareIconVisibleSubject;

    @NotNull
    private final C78332b<ItinShareTextTemplates> showShareDialogSubject;

    @NotNull
    private final StringSource strings;

    @NotNull
    private final C78332b<String> toolbarSubTitleSubject;

    @NotNull
    private final C78332b<String> toolbarTitleSubject;

    @NotNull
    private final ITripsTracking tripsTracking;

    public CarItinPricingRewardsToolbarViewModel(@NotNull StringSource strings, @NotNull ITripsTracking tripsTracking, @NotNull C78331a<Itin> itinSubject) {
        Intrinsics.checkNotNullParameter(strings, "strings");
        Intrinsics.checkNotNullParameter(tripsTracking, "tripsTracking");
        Intrinsics.checkNotNullParameter(itinSubject, "itinSubject");
        this.strings = strings;
        this.tripsTracking = tripsTracking;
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
        itinSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.car.pricingRewards.CarItinPricingRewardsToolbarViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Itin itin) {
                CarItinPricingRewardsToolbarViewModel.this.getToolbarTitleSubject().onNext(CarItinPricingRewardsToolbarViewModel.this.strings.fetch(C9867R.string.itin_price_reward_title));
            }
        });
        getNavigationBackPressedSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.car.pricingRewards.CarItinPricingRewardsToolbarViewModel.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                CarItinPricingRewardsToolbarViewModel.this.tripsTracking.trackItinCarPricingRewardsBackButtonClicked();
            }
        });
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
