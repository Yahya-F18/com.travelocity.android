package com.expedia.p125lx.infosite.redemption.viewmodel;

import com.expedia.p125lx.dependency.LXDependencySource;
import com.expedia.p125lx.infosite.redemption.data.LXRedemptionAddress;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import xs3.C83961b;

/* compiled from: LXRedemptionWidgetViewModel.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\rR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\rR\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\rR \u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\rR\u0014\u0010\u001e\u001a\u00020\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, m122960d2 = {"Lcom/expedia/lx/infosite/redemption/viewmodel/LXRedemptionWidgetViewModel;", "", "", "trackLinkLXRedemptionReadMore", "()V", "trackLinkLXRedemptionPopUpDone", "cleanUp", "Lcom/expedia/lx/dependency/LXDependencySource;", "getLxDependencySource", "()Lcom/expedia/lx/dependency/LXDependencySource;", "lxDependencySource", "Lvt3/b;", "getRefreshViewStream", "()Lvt3/b;", "refreshViewStream", "", "getRedemptionDistanceIconStream", "redemptionDistanceIconStream", "", "getRedemptionDistanceTextStream", "redemptionDistanceTextStream", "getRedemptionContentStream", "redemptionContentStream", "", "Lcom/expedia/lx/infosite/redemption/data/LXRedemptionAddress;", "getRedemptionAddressStream", "redemptionAddressStream", "Lcom/expedia/lx/infosite/redemption/viewmodel/LXRedemptionLocationPopUpViewModel;", "getRedemptionLocationPopUpViewModel", "()Lcom/expedia/lx/infosite/redemption/viewmodel/LXRedemptionLocationPopUpViewModel;", "redemptionLocationPopUpViewModel", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "compositeDisposable", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface LXRedemptionWidgetViewModel {

    /* compiled from: LXRedemptionWidgetViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static void cleanUp(@NotNull LXRedemptionWidgetViewModel lXRedemptionWidgetViewModel) {
            lXRedemptionWidgetViewModel.getCompositeDisposable().m264282e();
        }

        public static void trackLinkLXRedemptionPopUpDone(@NotNull LXRedemptionWidgetViewModel lXRedemptionWidgetViewModel) {
            lXRedemptionWidgetViewModel.getLxDependencySource().getLxInfositeTracking().trackLinkLXRedemptionPopUpDone();
        }

        public static void trackLinkLXRedemptionReadMore(@NotNull LXRedemptionWidgetViewModel lXRedemptionWidgetViewModel) {
            lXRedemptionWidgetViewModel.getLxDependencySource().getLxInfositeTracking().trackLinkLXRedemptionReadMore();
        }
    }

    void cleanUp();

    @NotNull
    C83961b getCompositeDisposable();

    @NotNull
    LXDependencySource getLxDependencySource();

    @NotNull
    C78332b<List<LXRedemptionAddress>> getRedemptionAddressStream();

    @NotNull
    C78332b<String> getRedemptionContentStream();

    @NotNull
    C78332b<Integer> getRedemptionDistanceIconStream();

    @NotNull
    C78332b<String> getRedemptionDistanceTextStream();

    @NotNull
    LXRedemptionLocationPopUpViewModel getRedemptionLocationPopUpViewModel();

    @NotNull
    C78332b<Unit> getRefreshViewStream();

    void trackLinkLXRedemptionPopUpDone();

    void trackLinkLXRedemptionReadMore();
}
