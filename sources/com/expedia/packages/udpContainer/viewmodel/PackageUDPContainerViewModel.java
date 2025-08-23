package com.expedia.packages.udpContainer.viewmodel;

import aw3.InterfaceC5604i;
import aw3.InterfaceC5625s0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74591w;

/* compiled from: PackageUDPContainerViewModel.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\b¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerViewModel;", "", "", "showBackDialog", "()V", "onStartOver", "", "shouldShowPopupOnBackPress", "()Z", "Law3/s0;", "Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerViewState;", "getViewState", "()Law3/s0;", "viewState", "Lkotlin/Function1;", "Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerEvent;", "getAction", "()Lkotlin/jvm/functions/Function1;", "action", "Law3/i;", "Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerEffect;", "getEffect", "()Law3/i;", "effect", "Ltz2/w;", "getPackageUDPTracking", "()Ltz2/w;", "packageUDPTracking", "isUDPFlightDetailsLinkTnlEnabled", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface PackageUDPContainerViewModel {
    @NotNull
    Function1<PackageUDPContainerEvent, Unit> getAction();

    @NotNull
    InterfaceC5604i<PackageUDPContainerEffect> getEffect();

    @NotNull
    InterfaceC74591w getPackageUDPTracking();

    @NotNull
    InterfaceC5625s0<PackageUDPContainerViewState> getViewState();

    boolean isUDPFlightDetailsLinkTnlEnabled();

    void onStartOver();

    boolean shouldShowPopupOnBackPress();

    void showBackDialog();
}
