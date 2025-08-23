package com.expedia.p125lx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.infosite.date.view.LXDateButton;
import p264g8.InterfaceC29070a;

/* loaded from: classes2.dex */
public final class LxDateButtonBinding implements InterfaceC29070a {

    @NonNull
    private final LXDateButton rootView;

    private LxDateButtonBinding(@NonNull LXDateButton lXDateButton) {
        this.rootView = lXDateButton;
    }

    @NonNull
    public static LxDateButtonBinding bind(@NonNull View view) {
        if (view != null) {
            return new LxDateButtonBinding((LXDateButton) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static LxDateButtonBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LxDateButtonBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C16007R.layout.lx_date_button, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public LXDateButton getRoot() {
        return this.rootView;
    }
}
