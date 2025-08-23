package com.expedia.bookings.androidcommon.utils;

import android.view.View;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l;
import com.expedia.android.design.component.dialog.UDSDialogViewModel;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.google.android.material.bottomsheet.C18874b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: IDialogLauncher.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0002H&¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0002H&¢\u0006\u0004\b\u0016\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0002H&¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/IDialogLauncher;", "", "", "title", "Landroidx/fragment/app/l;", "createPendingPointsDialogFragment", "(Ljava/lang/String;)Landroidx/fragment/app/l;", GrowthMobileProviderImpl.MESSAGE, "createSimpleDialogFragment", "(Ljava/lang/String;Ljava/lang/String;)Landroidx/fragment/app/l;", "Landroid/view/View;", "customView", "createUDSDialogWithCustomView", "(Landroid/view/View;)Landroidx/fragment/app/l;", "Lcom/google/android/material/bottomsheet/b;", "createBuildableBottomSheet", "()Lcom/google/android/material/bottomsheet/b;", "dialog", "tag", "", "show", "(Landroidx/fragment/app/l;Ljava/lang/String;)V", "showNow", "Lcom/expedia/android/design/component/dialog/UDSDialogViewModel;", "dialogViewModel", "showUDSDialog", "(Lcom/expedia/android/design/component/dialog/UDSDialogViewModel;Ljava/lang/String;)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface IDialogLauncher {
    @NotNull
    C18874b createBuildableBottomSheet();

    @NotNull
    DialogInterfaceOnCancelListenerC4017l createPendingPointsDialogFragment(@NotNull String title);

    @NotNull
    DialogInterfaceOnCancelListenerC4017l createSimpleDialogFragment(String title, @NotNull String message);

    @NotNull
    DialogInterfaceOnCancelListenerC4017l createUDSDialogWithCustomView(@NotNull View customView);

    void show(@NotNull DialogInterfaceOnCancelListenerC4017l dialog, @NotNull String tag);

    void showNow(@NotNull DialogInterfaceOnCancelListenerC4017l dialog, @NotNull String tag);

    void showUDSDialog(@NotNull UDSDialogViewModel dialogViewModel, @NotNull String tag);
}
