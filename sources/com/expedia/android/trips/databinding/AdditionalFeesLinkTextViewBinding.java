package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.trips.C9867R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class AdditionalFeesLinkTextViewBinding implements InterfaceC29070a {

    @NonNull
    private final TextView rootView;

    private AdditionalFeesLinkTextViewBinding(@NonNull TextView textView) {
        this.rootView = textView;
    }

    @NonNull
    public static AdditionalFeesLinkTextViewBinding bind(@NonNull View view) {
        if (view != null) {
            return new AdditionalFeesLinkTextViewBinding((TextView) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static AdditionalFeesLinkTextViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AdditionalFeesLinkTextViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.additional_fees_link_text_view, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public TextView getRoot() {
        return this.rootView;
    }
}
