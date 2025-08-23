package com.expedia.p125lx.infosite.map.viewmodel;

import com.expedia.p125lx.dependency.LXDependencySource;
import com.expedia.p125lx.infosite.redemption.viewmodel.LXRedemptionWidgetViewModel;
import com.google.android.gms.maps.model.LatLng;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import xs3.C83961b;

/* compiled from: LXMapContainerViewModel.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\fR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\fR\u0014\u0010\u0018\u001a\u00020\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m122960d2 = {"Lcom/expedia/lx/infosite/map/viewmodel/LXMapContainerViewModel;", "", "", "cleanUp", "()V", "Lcom/expedia/lx/dependency/LXDependencySource;", "getLxDependencySource", "()Lcom/expedia/lx/dependency/LXDependencySource;", "lxDependencySource", "Lvt3/b;", "Lcom/google/android/gms/maps/model/LatLng;", "getLatLngStream", "()Lvt3/b;", "latLngStream", "", "getDisplayEventLocationStream", "displayEventLocationStream", "getShowRedemptionLocationLabelStream", "showRedemptionLocationLabelStream", "getRefreshViewStream", "refreshViewStream", "Lcom/expedia/lx/infosite/redemption/viewmodel/LXRedemptionWidgetViewModel;", "getRedemptionViewModel", "()Lcom/expedia/lx/infosite/redemption/viewmodel/LXRedemptionWidgetViewModel;", "redemptionViewModel", "getEventLocationTitle", "()Ljava/lang/String;", "eventLocationTitle", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "compositeDisposable", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface LXMapContainerViewModel {

    /* compiled from: LXMapContainerViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static void cleanUp(@NotNull LXMapContainerViewModel lXMapContainerViewModel) {
            lXMapContainerViewModel.getRedemptionViewModel().cleanUp();
            lXMapContainerViewModel.getCompositeDisposable().m264282e();
        }
    }

    void cleanUp();

    @NotNull
    C83961b getCompositeDisposable();

    @NotNull
    C78332b<String> getDisplayEventLocationStream();

    @NotNull
    String getEventLocationTitle();

    @NotNull
    C78332b<LatLng> getLatLngStream();

    @NotNull
    LXDependencySource getLxDependencySource();

    @NotNull
    LXRedemptionWidgetViewModel getRedemptionViewModel();

    @NotNull
    C78332b<Unit> getRefreshViewStream();

    @NotNull
    C78332b<Unit> getShowRedemptionLocationLabelStream();
}
