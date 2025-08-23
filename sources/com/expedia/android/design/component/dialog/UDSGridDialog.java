package com.expedia.android.design.component.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.dialog.helper.UDSDialogHelper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xs3.C83961b;
import zs3.InterfaceC88517g;

/* compiled from: UDSGridDialog.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\"\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u001f\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006("}, m122960d2 = {"Lcom/expedia/android/design/component/dialog/UDSGridDialog;", "Landroidx/fragment/app/l;", "Landroid/view/View;", "customView", "<init>", "(Landroid/view/View;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onResume", "()V", "onDestroyView", "Landroid/content/DialogInterface;", "dialog", "onCancel", "(Landroid/content/DialogInterface;)V", "Landroid/view/View;", "Lcom/expedia/android/design/component/dialog/UDSGridDialogViewModel;", "viewModel", "Lcom/expedia/android/design/component/dialog/UDSGridDialogViewModel;", "getViewModel", "()Lcom/expedia/android/design/component/dialog/UDSGridDialogViewModel;", "setViewModel", "(Lcom/expedia/android/design/component/dialog/UDSGridDialogViewModel;)V", "Lcom/expedia/android/design/component/dialog/helper/UDSDialogHelper;", "dialogHelper", "Lcom/expedia/android/design/component/dialog/helper/UDSDialogHelper;", "getDialogHelper", "()Lcom/expedia/android/design/component/dialog/helper/UDSDialogHelper;", "setDialogHelper", "(Lcom/expedia/android/design/component/dialog/helper/UDSDialogHelper;)V", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UDSGridDialog extends DialogInterfaceOnCancelListenerC4017l {

    @NotNull
    private final C83961b compositeDisposable;
    private final View customView;
    public UDSDialogHelper dialogHelper;
    public UDSGridDialogViewModel viewModel;

    /* JADX WARN: Multi-variable type inference failed */
    public UDSGridDialog() {
        this(null, 1, 0 == true ? 1 : 0);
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
    public final UDSGridDialogViewModel getViewModel() {
        UDSGridDialogViewModel uDSGridDialogViewModel = this.viewModel;
        if (uDSGridDialogViewModel != null) {
            return uDSGridDialogViewModel;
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
        View viewInflate = inflater.inflate(C9671R.layout.uds_dialog, container);
        Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) viewInflate;
        View viewFindViewById = frameLayout.findViewById(C9671R.id.main_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        getDialogHelper().buildGridDialog((LinearLayout) viewFindViewById, inflater, this.customView, getViewModel());
        this.compositeDisposable.mo25118a(getViewModel().getDismissSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.android.design.component.dialog.UDSGridDialog.onCreateView.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                UDSGridDialog.this.dismiss();
            }
        }));
        return frameLayout;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.compositeDisposable.m264282e();
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Dialog dialog = getDialog();
        Window window = dialog != null ? dialog.getWindow() : null;
        Intrinsics.m123812g(window);
        window.getDecorView().setBackgroundColor(getResources().getColor(C9671R.color.transparent, requireActivity().getTheme()));
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        window.setAttributes(attributes);
    }

    public final void setDialogHelper(@NotNull UDSDialogHelper uDSDialogHelper) {
        Intrinsics.checkNotNullParameter(uDSDialogHelper, "<set-?>");
        this.dialogHelper = uDSDialogHelper;
    }

    public final void setViewModel(@NotNull UDSGridDialogViewModel uDSGridDialogViewModel) {
        Intrinsics.checkNotNullParameter(uDSGridDialogViewModel, "<set-?>");
        this.viewModel = uDSGridDialogViewModel;
    }

    public UDSGridDialog(View view) {
        this.customView = view;
        this.compositeDisposable = new C83961b();
    }

    public /* synthetic */ UDSGridDialog(View view, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : view);
    }
}
