package androidx.appcompat.app;

import android.app.Dialog;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l;

/* compiled from: AppCompatDialogFragment.java */
/* renamed from: androidx.appcompat.app.q */
/* loaded from: classes.dex */
public class C1575q extends DialogInterfaceOnCancelListenerC4017l {
    public C1575q() {
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l
    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        return new DialogC1574p(getContext(), getTheme());
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l
    public void setupDialog(@NonNull Dialog dialog, int i14) {
        if (!(dialog instanceof DialogC1574p)) {
            super.setupDialog(dialog, i14);
            return;
        }
        DialogC1574p dialogC1574p = (DialogC1574p) dialog;
        if (i14 != 1 && i14 != 2) {
            if (i14 != 3) {
                return;
            } else {
                dialog.getWindow().addFlags(24);
            }
        }
        dialogC1574p.supportRequestWindowFeature(1);
    }

    public C1575q(int i14) {
        super(i14);
    }
}
