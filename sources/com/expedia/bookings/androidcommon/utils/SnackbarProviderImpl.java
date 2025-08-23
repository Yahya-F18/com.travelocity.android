package com.expedia.bookings.androidcommon.utils;

import android.annotation.SuppressLint;
import android.view.View;
import com.expedia.bookings.androidcommon.snackbar.SnackbarViewModel;
import com.google.android.material.snackbar.Snackbar;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SnackbarProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0017¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/SnackbarProviderImpl;", "Lcom/expedia/bookings/androidcommon/utils/SnackbarProvider;", "<init>", "()V", "make", "Lcom/google/android/material/snackbar/Snackbar;", "view", "Landroid/view/View;", "viewModel", "Lcom/expedia/bookings/androidcommon/snackbar/SnackbarViewModel;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class SnackbarProviderImpl implements SnackbarProvider {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.androidcommon.utils.SnackbarProvider
    @SuppressLint({"WrongConstant"})
    public Snackbar make(@NotNull View view, @NotNull SnackbarViewModel viewModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        String message = viewModel.getMessage();
        if (message == null) {
            Integer messageResId = viewModel.getMessageResId();
            if (messageResId != null) {
                message = view.getContext().getString(messageResId.intValue());
            } else {
                message = null;
            }
            if (message == null) {
                return null;
            }
        }
        Snackbar snackbarM51575o0 = Snackbar.m51575o0(view, message, viewModel.getDuration());
        Intrinsics.checkNotNullExpressionValue(snackbarM51575o0, "make(...)");
        return SnackbarProviderKt.setup(snackbarM51575o0, viewModel);
    }
}
