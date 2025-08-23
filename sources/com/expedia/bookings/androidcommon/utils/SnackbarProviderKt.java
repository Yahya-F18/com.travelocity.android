package com.expedia.bookings.androidcommon.utils;

import android.view.View;
import com.expedia.bookings.androidcommon.snackbar.SnackbarViewModel;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SnackbarProvider.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¨\u0006\u0004"}, m122960d2 = {"setup", "Lcom/google/android/material/snackbar/Snackbar;", "viewModel", "Lcom/expedia/bookings/androidcommon/snackbar/SnackbarViewModel;", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class SnackbarProviderKt {
    @NotNull
    public static final Snackbar setup(@NotNull Snackbar snackbar, @NotNull final SnackbarViewModel viewModel) {
        Intrinsics.checkNotNullParameter(snackbar, "<this>");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        View anchorView = viewModel.getAnchorView();
        if (anchorView != null) {
            snackbar.m51539V(anchorView);
        }
        if (viewModel.getActionName() != null && viewModel.getActionClickListener() != null) {
            snackbar.m51552u(new BaseTransientBottomBar.AbstractC19034r<Snackbar>() { // from class: com.expedia.bookings.androidcommon.utils.SnackbarProviderKt$setup$1$accessibilityCallback$1
                @Override // com.google.android.material.snackbar.BaseTransientBottomBar.AbstractC19034r
                public void onShown(Snackbar snackbar2) {
                    Intrinsics.checkNotNullParameter(snackbar2, "snackbar");
                    snackbar2.m51527J().sendAccessibilityEvent(8);
                }
            });
            snackbar.m51580q0(viewModel.getActionName(), new View.OnClickListener() { // from class: com.expedia.bookings.androidcommon.utils.l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SnackbarProviderKt.setup$lambda$1$lambda$0(viewModel, view);
                }
            });
        }
        return snackbar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$1$lambda$0(SnackbarViewModel snackbarViewModel, View view) {
        snackbarViewModel.getActionClickListener().invoke();
    }
}
