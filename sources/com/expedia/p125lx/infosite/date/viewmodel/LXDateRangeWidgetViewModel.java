package com.expedia.p125lx.infosite.date.viewmodel;

import com.expedia.p125lx.tracking.LXInfositeTrackingSource;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import vt3.C78332b;
import xs3.C83961b;

/* compiled from: LXDateRangeWidgetViewModel.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000bR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000bR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000bR\u0014\u0010\u0017\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/lx/infosite/date/viewmodel/LXDateRangeWidgetViewModel;", "", "", "cleanUp", "()V", "Lcom/expedia/lx/tracking/LXInfositeTrackingSource;", "getLxInfositeTracking", "()Lcom/expedia/lx/tracking/LXInfositeTrackingSource;", "lxInfositeTracking", "Lvt3/b;", "getSelectFirstAvailableDateStream", "()Lvt3/b;", "selectFirstAvailableDateStream", "Lorg/joda/time/LocalDate;", "getBuildOffersStream", "buildOffersStream", "getUpdateDateRangeStream", "updateDateRangeStream", "Lcom/expedia/lx/infosite/date/viewmodel/LXDateButtonViewModel;", "getDateButtonViewModelStream", "dateButtonViewModelStream", "getTrackDateChange", "()Lkotlin/Unit;", "trackDateChange", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "compositeDisposable", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface LXDateRangeWidgetViewModel {

    /* compiled from: LXDateRangeWidgetViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static void cleanUp(@NotNull LXDateRangeWidgetViewModel lXDateRangeWidgetViewModel) {
            lXDateRangeWidgetViewModel.getCompositeDisposable().m264282e();
        }

        @NotNull
        public static Unit getTrackDateChange(@NotNull LXDateRangeWidgetViewModel lXDateRangeWidgetViewModel) {
            lXDateRangeWidgetViewModel.getLxInfositeTracking().trackLinkLXChangeDate();
            return Unit.f159932a;
        }
    }

    void cleanUp();

    @NotNull
    C78332b<LocalDate> getBuildOffersStream();

    @NotNull
    C83961b getCompositeDisposable();

    @NotNull
    C78332b<LXDateButtonViewModel> getDateButtonViewModelStream();

    @NotNull
    LXInfositeTrackingSource getLxInfositeTracking();

    @NotNull
    C78332b<Unit> getSelectFirstAvailableDateStream();

    @NotNull
    Unit getTrackDateChange();

    @NotNull
    C78332b<LocalDate> getUpdateDateRangeStream();
}
