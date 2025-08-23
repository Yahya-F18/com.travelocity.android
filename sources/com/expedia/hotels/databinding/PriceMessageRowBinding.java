package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.hotels.C15181R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class PriceMessageRowBinding implements InterfaceC29070a {

    @NonNull
    private final TextView rootView;

    private PriceMessageRowBinding(@NonNull TextView textView) {
        this.rootView = textView;
    }

    @NonNull
    public static PriceMessageRowBinding bind(@NonNull View view) {
        if (view != null) {
            return new PriceMessageRowBinding((TextView) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static PriceMessageRowBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static PriceMessageRowBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C15181R.layout.price_message_row, viewGroup, false);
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
