package com.expedia.packages.psr.detailsPage.p131vm;

import aw3.InterfaceC5604i;
import aw3.InterfaceC5625s0;
import com.expedia.packages.common.BaseViewModel;
import com.expedia.packages.psr.detailsPage.tracking.PackageDetailsPageTracking;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import xs3.C83961b;

/* compiled from: PackageDetailsPageFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageFragmentViewModel;", "Lcom/expedia/packages/common/BaseViewModel;", "<init>", "()V", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "compositeDisposable", "Lcom/expedia/packages/psr/detailsPage/tracking/PackageDetailsPageTracking;", "getTrackingProvider", "()Lcom/expedia/packages/psr/detailsPage/tracking/PackageDetailsPageTracking;", "trackingProvider", "Law3/s0;", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageState;", "getViewState", "()Law3/s0;", "viewState", "Lkotlin/Function1;", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent;", "", "getAction", "()Lkotlin/jvm/functions/Function1;", "action", "Law3/i;", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEffect;", "getEffect", "()Law3/i;", "effect", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public abstract class PackageDetailsPageFragmentViewModel extends BaseViewModel {
    public static final int $stable = 0;

    @NotNull
    public abstract Function1<PackageDetailsPageEvent, Unit> getAction();

    @NotNull
    public abstract C83961b getCompositeDisposable();

    @NotNull
    public abstract InterfaceC5604i<PackageDetailsPageEffect> getEffect();

    @NotNull
    public abstract PackageDetailsPageTracking getTrackingProvider();

    @NotNull
    public abstract InterfaceC5625s0<PackageDetailsPageState> getViewState();
}
