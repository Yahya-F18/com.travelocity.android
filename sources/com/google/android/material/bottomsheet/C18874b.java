package com.google.android.material.bottomsheet;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.app.C1575q;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* compiled from: BottomSheetDialogFragment.java */
/* renamed from: com.google.android.material.bottomsheet.b */
/* loaded from: classes10.dex */
public class C18874b extends C1575q {
    private boolean waitingForDismissAllowingStateLoss;

    public C18874b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissAfterAnimation() {
        if (this.waitingForDismissAllowingStateLoss) {
            super.dismissAllowingStateLoss();
        } else {
            super.dismiss();
        }
    }

    private void dismissWithAnimation(@NonNull BottomSheetBehavior<?> bottomSheetBehavior, boolean z14) {
        this.waitingForDismissAllowingStateLoss = z14;
        if (bottomSheetBehavior.m50118K() == 5) {
            dismissAfterAnimation();
            return;
        }
        if (getDialog() instanceof DialogC18873a) {
            ((DialogC18873a) getDialog()).m50184i();
        }
        bottomSheetBehavior.m50155u(new b());
        bottomSheetBehavior.m50145l0(5);
    }

    private boolean tryDismissWithAnimation(boolean z14) {
        Dialog dialog = getDialog();
        if (!(dialog instanceof DialogC18873a)) {
            return false;
        }
        DialogC18873a dialogC18873a = (DialogC18873a) dialog;
        BottomSheetBehavior<FrameLayout> bottomSheetBehaviorM50182g = dialogC18873a.m50182g();
        if (!bottomSheetBehaviorM50182g.m50123P() || !dialogC18873a.m50183h()) {
            return false;
        }
        dismissWithAnimation(bottomSheetBehaviorM50182g, z14);
        return true;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l
    public void dismiss() {
        if (tryDismissWithAnimation(false)) {
            return;
        }
        super.dismiss();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l
    public void dismissAllowingStateLoss() {
        if (tryDismissWithAnimation(true)) {
            return;
        }
        super.dismissAllowingStateLoss();
    }

    @Override // androidx.appcompat.app.C1575q, androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l
    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        return new DialogC18873a(getContext(), getTheme());
    }

    @SuppressLint({"ValidFragment"})
    public C18874b(int i14) {
        super(i14);
    }

    /* compiled from: BottomSheetDialogFragment.java */
    /* renamed from: com.google.android.material.bottomsheet.b$b */
    public class b extends BottomSheetBehavior.AbstractC18871f {
        public b() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC18871f
        /* renamed from: c */
        public void mo50173c(@NonNull View view, int i14) {
            if (i14 == 5) {
                C18874b.this.dismissAfterAnimation();
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC18871f
        /* renamed from: b */
        public void mo50172b(@NonNull View view, float f14) {
        }
    }
}
