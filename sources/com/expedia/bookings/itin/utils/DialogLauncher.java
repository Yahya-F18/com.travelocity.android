package com.expedia.bookings.itin.utils;

import android.view.View;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l;
import androidx.fragment.app.FragmentManager;
import com.expedia.android.design.component.bottomsheet.UDSBuildableBottomSheet;
import com.expedia.android.design.component.dialog.UDSDialog;
import com.expedia.android.design.component.dialog.UDSDialogViewModel;
import com.expedia.android.design.component.dialog.helper.UDSDialogHelper;
import com.expedia.bookings.androidcommon.fragments.SimpleDialogFragment;
import com.expedia.bookings.androidcommon.utils.IDialogLauncher;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.google.android.material.bottomsheet.C18874b;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DialogLauncher.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u00020\u00122\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010 \u001a\u00020\u001d2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\rH\u0016¢\u0006\u0004\b \u0010\u001fJ\u001f\u0010#\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\rH\u0016¢\u0006\u0004\b#\u0010$R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010%R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010&¨\u0006'"}, m122960d2 = {"Lcom/expedia/bookings/itin/utils/DialogLauncher;", "Lcom/expedia/bookings/androidcommon/utils/IDialogLauncher;", "Ljava/lang/ref/WeakReference;", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Lcom/expedia/android/design/component/dialog/helper/UDSDialogHelper;", "udsDialogHelper", "<init>", "(Ljava/lang/ref/WeakReference;Lcom/expedia/android/design/component/dialog/helper/UDSDialogHelper;)V", "Landroidx/fragment/app/l;", "dialog", "getFragmentManager", "(Landroidx/fragment/app/l;)Landroidx/fragment/app/FragmentManager;", "", "title", "createPendingPointsDialogFragment", "(Ljava/lang/String;)Landroidx/fragment/app/l;", GrowthMobileProviderImpl.MESSAGE, "Lcom/expedia/bookings/androidcommon/fragments/SimpleDialogFragment;", "createSimpleDialogFragment", "(Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/androidcommon/fragments/SimpleDialogFragment;", "Landroid/view/View;", "customView", "createUDSDialogWithCustomView", "(Landroid/view/View;)Landroidx/fragment/app/l;", "Lcom/google/android/material/bottomsheet/b;", "createBuildableBottomSheet", "()Lcom/google/android/material/bottomsheet/b;", "tag", "", "show", "(Landroidx/fragment/app/l;Ljava/lang/String;)V", "showNow", "Lcom/expedia/android/design/component/dialog/UDSDialogViewModel;", "dialogViewModel", "showUDSDialog", "(Lcom/expedia/android/design/component/dialog/UDSDialogViewModel;Ljava/lang/String;)V", "Ljava/lang/ref/WeakReference;", "Lcom/expedia/android/design/component/dialog/helper/UDSDialogHelper;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class DialogLauncher implements IDialogLauncher {
    public static final int $stable = 8;

    @NotNull
    private final WeakReference<FragmentManager> fragmentManager;

    @NotNull
    private final UDSDialogHelper udsDialogHelper;

    public DialogLauncher(@NotNull WeakReference<FragmentManager> fragmentManager, @NotNull UDSDialogHelper udsDialogHelper) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(udsDialogHelper, "udsDialogHelper");
        this.fragmentManager = fragmentManager;
        this.udsDialogHelper = udsDialogHelper;
    }

    private final FragmentManager getFragmentManager(DialogInterfaceOnCancelListenerC4017l dialog) {
        FragmentManager fragmentManager = this.fragmentManager.get();
        if (fragmentManager == null || fragmentManager.m18143Y0() || fragmentManager.m18128Q0() || dialog.isAdded()) {
            return null;
        }
        return fragmentManager;
    }

    @Override // com.expedia.bookings.androidcommon.utils.IDialogLauncher
    @NotNull
    public C18874b createBuildableBottomSheet() {
        return new UDSBuildableBottomSheet();
    }

    @Override // com.expedia.bookings.androidcommon.utils.IDialogLauncher
    @NotNull
    public DialogInterfaceOnCancelListenerC4017l createPendingPointsDialogFragment(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        return PendingPointsDialogFragment.INSTANCE.newInstance(title);
    }

    @Override // com.expedia.bookings.androidcommon.utils.IDialogLauncher
    @NotNull
    public DialogInterfaceOnCancelListenerC4017l createUDSDialogWithCustomView(@NotNull View customView) {
        Intrinsics.checkNotNullParameter(customView, "customView");
        return new UDSDialog(customView);
    }

    @Override // com.expedia.bookings.androidcommon.utils.IDialogLauncher
    public void show(@NotNull DialogInterfaceOnCancelListenerC4017l dialog, @NotNull String tag) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(tag, "tag");
        FragmentManager fragmentManager = getFragmentManager(dialog);
        if (fragmentManager != null) {
            dialog.show(fragmentManager, tag);
        }
    }

    @Override // com.expedia.bookings.androidcommon.utils.IDialogLauncher
    public void showNow(@NotNull DialogInterfaceOnCancelListenerC4017l dialog, @NotNull String tag) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(tag, "tag");
        FragmentManager fragmentManager = getFragmentManager(dialog);
        if (fragmentManager != null) {
            dialog.showNow(fragmentManager, tag);
        }
    }

    @Override // com.expedia.bookings.androidcommon.utils.IDialogLauncher
    public void showUDSDialog(@NotNull UDSDialogViewModel dialogViewModel, @NotNull String tag) {
        Intrinsics.checkNotNullParameter(dialogViewModel, "dialogViewModel");
        Intrinsics.checkNotNullParameter(tag, "tag");
        UDSDialog uDSDialog = new UDSDialog(null, 1, null);
        uDSDialog.setViewModel(dialogViewModel);
        uDSDialog.setDialogHelper(this.udsDialogHelper);
        show(uDSDialog, tag);
    }

    @Override // com.expedia.bookings.androidcommon.utils.IDialogLauncher
    @NotNull
    public SimpleDialogFragment createSimpleDialogFragment(String title, @NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        SimpleDialogFragment simpleDialogFragmentNewInstance = SimpleDialogFragment.newInstance(title, message);
        Intrinsics.checkNotNullExpressionValue(simpleDialogFragmentNewInstance, "newInstance(...)");
        return simpleDialogFragmentNewInstance;
    }
}
