package com.expedia.creditcard.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.creditcard.C14239R;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class AddedToGooglepayButtonBinding implements InterfaceC29070a {

    @NonNull
    private final LinearLayout rootView;

    private AddedToGooglepayButtonBinding(@NonNull LinearLayout linearLayout) {
        this.rootView = linearLayout;
    }

    @NonNull
    public static AddedToGooglepayButtonBinding bind(@NonNull View view) {
        if (view != null) {
            return new AddedToGooglepayButtonBinding((LinearLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static AddedToGooglepayButtonBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AddedToGooglepayButtonBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C14239R.layout.added_to_googlepay_button, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
