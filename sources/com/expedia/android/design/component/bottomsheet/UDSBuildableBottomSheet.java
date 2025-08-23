package com.expedia.android.design.component.bottomsheet;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.dialog.UDSDialogViewModel;
import com.expedia.android.design.component.dialog.helper.UDSDialogHelper;
import com.expediagroup.egds.tokens.C18515R;
import com.google.android.material.bottomsheet.C18874b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zs3.InterfaceC88517g;

/* compiled from: UDSBuildableBottomSheet.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u0015\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0017\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\"\u0010\u001a\u001a\u00020\u00198\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010!\u001a\u00020 8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006'"}, m122960d2 = {"Lcom/expedia/android/design/component/bottomsheet/UDSBuildableBottomSheet;", "Lcom/google/android/material/bottomsheet/b;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/content/DialogInterface;", "dialog", "", "onCancel", "(Landroid/content/DialogInterface;)V", "onStart", "", "enable", "enableBackgroundScrim", "(Z)V", "isBackgroundScrimEnabled", "Z", "Lcom/expedia/android/design/component/dialog/helper/UDSDialogHelper;", "dialogHelper", "Lcom/expedia/android/design/component/dialog/helper/UDSDialogHelper;", "getDialogHelper", "()Lcom/expedia/android/design/component/dialog/helper/UDSDialogHelper;", "setDialogHelper", "(Lcom/expedia/android/design/component/dialog/helper/UDSDialogHelper;)V", "Lcom/expedia/android/design/component/dialog/UDSDialogViewModel;", "viewModel", "Lcom/expedia/android/design/component/dialog/UDSDialogViewModel;", "getViewModel", "()Lcom/expedia/android/design/component/dialog/UDSDialogViewModel;", "setViewModel", "(Lcom/expedia/android/design/component/dialog/UDSDialogViewModel;)V", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UDSBuildableBottomSheet extends C18874b {
    public UDSDialogHelper dialogHelper;
    private boolean isBackgroundScrimEnabled;
    public UDSDialogViewModel viewModel;

    public final void enableBackgroundScrim(boolean enable) {
        this.isBackgroundScrimEnabled = enable;
    }

    @NotNull
    public final UDSDialogHelper getDialogHelper() {
        UDSDialogHelper uDSDialogHelper = this.dialogHelper;
        if (uDSDialogHelper != null) {
            return uDSDialogHelper;
        }
        Intrinsics.m123828w("dialogHelper");
        return null;
    }

    @NotNull
    public final UDSDialogViewModel getViewModel() {
        UDSDialogViewModel uDSDialogViewModel = this.viewModel;
        if (uDSDialogViewModel != null) {
            return uDSDialogViewModel;
        }
        Intrinsics.m123828w("viewModel");
        return null;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, android.content.DialogInterface.OnCancelListener
    public void onCancel(@NotNull DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        getViewModel().onDialogCancelled();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(C9671R.layout.uds_bottom_sheet, container);
        Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) viewInflate;
        View viewFindViewById = linearLayout.findViewById(C9671R.id.main_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        getDialogHelper().buildDialog((LinearLayout) viewFindViewById, inflater, null, getViewModel());
        getViewModel().getDismissSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.android.design.component.bottomsheet.UDSBuildableBottomSheet.onCreateView.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                UDSBuildableBottomSheet.this.dismiss();
            }
        });
        return linearLayout;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        Window window = dialog != null ? dialog.getWindow() : null;
        int i14 = this.isBackgroundScrimEnabled ? C18515R.color.scrim__base_fill__background_color : C9671R.color.transparent;
        if (window != null) {
            window.setBackgroundDrawableResource(i14);
        }
        if (window != null) {
            window.setDimAmount(0.0f);
        }
    }

    public final void setDialogHelper(@NotNull UDSDialogHelper uDSDialogHelper) {
        Intrinsics.checkNotNullParameter(uDSDialogHelper, "<set-?>");
        this.dialogHelper = uDSDialogHelper;
    }

    public final void setViewModel(@NotNull UDSDialogViewModel uDSDialogViewModel) {
        Intrinsics.checkNotNullParameter(uDSDialogViewModel, "<set-?>");
        this.viewModel = uDSDialogViewModel;
    }
}
