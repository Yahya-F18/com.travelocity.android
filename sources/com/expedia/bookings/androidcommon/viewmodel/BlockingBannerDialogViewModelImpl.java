package com.expedia.bookings.androidcommon.viewmodel;

import com.expedia.bookings.androidcommon.tracking.BlockingBannerTracking;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BlockingBannerDialogViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/viewmodel/BlockingBannerDialogViewModelImpl;", "Lcom/expedia/bookings/androidcommon/viewmodel/BlockingBannerDialogViewModel;", "blockingBannerTracking", "Lcom/expedia/bookings/androidcommon/tracking/BlockingBannerTracking;", "<init>", "(Lcom/expedia/bookings/androidcommon/tracking/BlockingBannerTracking;)V", "onAppDownloadSelected", "", "onHelpSelected", "onBannerPresented", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class BlockingBannerDialogViewModelImpl extends BlockingBannerDialogViewModel {
    public static final int $stable = 8;

    @NotNull
    private final BlockingBannerTracking blockingBannerTracking;

    public BlockingBannerDialogViewModelImpl(@NotNull BlockingBannerTracking blockingBannerTracking) {
        Intrinsics.checkNotNullParameter(blockingBannerTracking, "blockingBannerTracking");
        this.blockingBannerTracking = blockingBannerTracking;
    }

    @Override // com.expedia.bookings.androidcommon.viewmodel.BlockingBannerDialogViewModel
    public void onAppDownloadSelected() {
        this.blockingBannerTracking.trackBannerAppDownloadSelected();
    }

    @Override // com.expedia.bookings.androidcommon.viewmodel.BlockingBannerDialogViewModel
    public void onBannerPresented() {
        this.blockingBannerTracking.trackBannerPresented();
    }

    @Override // com.expedia.bookings.androidcommon.viewmodel.BlockingBannerDialogViewModel
    public void onHelpSelected() {
        this.blockingBannerTracking.trackBannerHelpSelected();
    }
}
