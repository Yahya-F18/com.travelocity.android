package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.expedia.bookings.androidcommon.C10001R;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class SnippetAboutRowSimpleBinding implements InterfaceC29070a {

    @NonNull
    private final TextView rootView;

    @NonNull
    public final TextView rowTitle;

    private SnippetAboutRowSimpleBinding(@NonNull TextView textView, @NonNull TextView textView2) {
        this.rootView = textView;
        this.rowTitle = textView2;
    }

    @NonNull
    public static SnippetAboutRowSimpleBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        TextView textView = (TextView) view;
        return new SnippetAboutRowSimpleBinding(textView, textView);
    }

    @NonNull
    public static SnippetAboutRowSimpleBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static SnippetAboutRowSimpleBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.snippet_about_row_simple, viewGroup, false);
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
