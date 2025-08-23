package com.google.android.libraries.places.widget.internal.p154ui;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.google.android.libraries.places.internal.zzkp;
import p005a3.C0149a;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zze implements View.OnFocusChangeListener {
    private zze() {
        throw null;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z14) {
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) C0149a.getSystemService(view.getContext(), InputMethodManager.class);
            if (inputMethodManager == null) {
                return;
            }
            if (z14) {
                inputMethodManager.showSoftInput(view, 1);
            } else {
                inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
            }
        } catch (Error | RuntimeException e14) {
            zzkp.zzb(e14);
            throw e14;
        }
    }

    public /* synthetic */ zze(byte[] bArr) {
    }
}
