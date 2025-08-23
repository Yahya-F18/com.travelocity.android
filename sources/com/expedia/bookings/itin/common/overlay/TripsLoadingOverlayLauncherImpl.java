package com.expedia.bookings.itin.common.overlay;

import androidx.appcompat.app.AppCompatActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsLoadingOverlayLauncherImpl.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\f\u001a\u00020\tH\u0016J\b\u0010\r\u001a\u00020\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/itin/common/overlay/TripsLoadingOverlayLauncherImpl;", "Lcom/expedia/bookings/itin/common/overlay/TripsLoadingOverlayLauncher;", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "(Landroidx/appcompat/app/AppCompatActivity;)V", "dialog", "Lcom/expedia/bookings/itin/common/overlay/TripsLoadingOverlayDialog;", "showOverlay", "", "loadingText", "", "hideOverlay", "getLoadingOverlayDialogInstance", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TripsLoadingOverlayLauncherImpl implements TripsLoadingOverlayLauncher {
    public static final int $stable = 8;

    @NotNull
    private final AppCompatActivity activity;
    private TripsLoadingOverlayDialog dialog;

    public TripsLoadingOverlayLauncherImpl(@NotNull AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    private final TripsLoadingOverlayDialog getLoadingOverlayDialogInstance() {
        return new TripsLoadingOverlayDialog();
    }

    @Override // com.expedia.bookings.itin.common.overlay.TripsLoadingOverlayLauncher
    public void hideOverlay() {
        TripsLoadingOverlayDialog tripsLoadingOverlayDialog;
        TripsLoadingOverlayDialog tripsLoadingOverlayDialog2;
        if (!this.activity.getSupportFragmentManager().m18128Q0() && (tripsLoadingOverlayDialog = this.dialog) != null && tripsLoadingOverlayDialog.isAdded() && (tripsLoadingOverlayDialog2 = this.dialog) != null) {
            tripsLoadingOverlayDialog2.dismissAllowingStateLoss();
        }
        this.dialog = null;
    }

    @Override // com.expedia.bookings.itin.common.overlay.TripsLoadingOverlayLauncher
    public void showOverlay(String loadingText) {
        TripsLoadingOverlayDialog loadingOverlayDialogInstance = getLoadingOverlayDialogInstance();
        loadingOverlayDialogInstance.setLoadingText(loadingText);
        loadingOverlayDialogInstance.show(this.activity.getSupportFragmentManager(), (String) null);
        this.dialog = loadingOverlayDialogInstance;
    }
}
