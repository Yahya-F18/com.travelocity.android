package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.trips.C9867R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class PullRefreshMessageBinding implements InterfaceC29070a {

    @NonNull
    public final TextView messageTextView;

    @NonNull
    private final TextView rootView;

    private PullRefreshMessageBinding(@NonNull TextView textView, @NonNull TextView textView2) {
        this.rootView = textView;
        this.messageTextView = textView2;
    }

    @NonNull
    public static PullRefreshMessageBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        TextView textView = (TextView) view;
        return new PullRefreshMessageBinding(textView, textView);
    }

    @NonNull
    public static PullRefreshMessageBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static PullRefreshMessageBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.pull_refresh_message, viewGroup, false);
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
