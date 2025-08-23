package com.expedia.bookings.androidcommon.trips;

import android.view.View;
import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.androidcommon.utils.SnackbarProvider;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIToast;
import com.expedia.bookings.data.sdui.trips.SDUITripsToastFactory;
import com.google.android.material.snackbar.Snackbar;
import kb2.TripsViewData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s30.ClientSideImpressionAnalytics;
import s30.TripsToast;
import t50.TripsUIToast;

/* compiled from: TripsViewDataHandler.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandlerImpl;", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "Lcom/expedia/bookings/androidcommon/utils/SnackbarProvider;", "snackbarProvider", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsToastFactory;", "toastFactory", "Lcom/expedia/bookings/androidcommon/trips/TripsSnackbarViewModelFactory;", "snackbarFactory", "Lcom/expedia/bookings/analytics/AnalyticsLogger;", "analyticsLogger", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/SnackbarProvider;Lcom/expedia/bookings/data/sdui/trips/SDUITripsToastFactory;Lcom/expedia/bookings/androidcommon/trips/TripsSnackbarViewModelFactory;Lcom/expedia/bookings/analytics/AnalyticsLogger;)V", "Lt50/r4;", "tripsUIToast", "Ls30/zn;", "mapTripsUIToastToTripsToast", "(Lt50/r4;)Ls30/zn;", "Landroid/view/View;", "view", "anchorView", "Lkb2/k2;", "tripsViewData", "", "handle", "(Landroid/view/View;Landroid/view/View;Lkb2/k2;)V", "convertToTripsViewToast", "(Lt50/r4;)Lkb2/k2;", "Lcom/expedia/bookings/androidcommon/utils/SnackbarProvider;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsToastFactory;", "Lcom/expedia/bookings/androidcommon/trips/TripsSnackbarViewModelFactory;", "Lcom/expedia/bookings/analytics/AnalyticsLogger;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsViewDataHandlerImpl implements TripsViewDataHandler {
    public static final int $stable = 8;

    @NotNull
    private final AnalyticsLogger analyticsLogger;

    @NotNull
    private final TripsSnackbarViewModelFactory snackbarFactory;

    @NotNull
    private final SnackbarProvider snackbarProvider;

    @NotNull
    private final SDUITripsToastFactory toastFactory;

    public TripsViewDataHandlerImpl(@NotNull SnackbarProvider snackbarProvider, @NotNull SDUITripsToastFactory toastFactory, @NotNull TripsSnackbarViewModelFactory snackbarFactory, @NotNull AnalyticsLogger analyticsLogger) {
        Intrinsics.checkNotNullParameter(snackbarProvider, "snackbarProvider");
        Intrinsics.checkNotNullParameter(toastFactory, "toastFactory");
        Intrinsics.checkNotNullParameter(snackbarFactory, "snackbarFactory");
        Intrinsics.checkNotNullParameter(analyticsLogger, "analyticsLogger");
        this.snackbarProvider = snackbarProvider;
        this.toastFactory = toastFactory;
        this.snackbarFactory = snackbarFactory;
        this.analyticsLogger = analyticsLogger;
    }

    private final TripsToast mapTripsUIToastToTripsToast(TripsUIToast tripsUIToast) {
        return new TripsToast("TripsToast", new TripsToast.ImpressionTracking(tripsUIToast.getAnalytics().get__typename(), new ClientSideImpressionAnalytics(null, null, null, null)), tripsUIToast.getText(), null, null);
    }

    @Override // com.expedia.bookings.androidcommon.trips.TripsViewDataHandler
    @NotNull
    public TripsViewData convertToTripsViewToast(@NotNull TripsUIToast tripsUIToast) {
        Intrinsics.checkNotNullParameter(tripsUIToast, "tripsUIToast");
        return new TripsViewData(mapTripsUIToastToTripsToast(tripsUIToast), null, null, null, 12, null);
    }

    @Override // com.expedia.bookings.androidcommon.trips.TripsViewDataHandler
    public void handle(@NotNull View view, View anchorView, @NotNull TripsViewData tripsViewData) {
        SDUIToast sDUIToastCreate;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(tripsViewData, "tripsViewData");
        TripsToast toast = tripsViewData.getToast();
        if (toast == null || (sDUIToastCreate = this.toastFactory.create(toast)) == null) {
            return;
        }
        Snackbar snackbarMake = this.snackbarProvider.make(view, this.snackbarFactory.create(sDUIToastCreate, anchorView, tripsViewData.m116740c()));
        if (snackbarMake != null) {
            snackbarMake.mo51544a0();
        }
        SDUIAnalytics impressionTracking = sDUIToastCreate.getImpressionTracking();
        if (impressionTracking != null) {
            AnalyticsLogger.DefaultImpls.logEvent$default(this.analyticsLogger, impressionTracking, null, 2, null);
        }
    }
}
