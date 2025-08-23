package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.expedia.bookings.androidcommon.C10001R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class SnippetAboutRowComplexBinding implements InterfaceC29070a {

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextView rowDescription;

    @NonNull
    public final TextView rowTitle;

    private SnippetAboutRowComplexBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2) {
        this.rootView = linearLayout;
        this.rowDescription = textView;
        this.rowTitle = textView2;
    }

    @NonNull
    public static SnippetAboutRowComplexBinding bind(@NonNull View view) {
        int i14 = C10001R.id.row_description;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C10001R.id.row_title;
            TextView textView2 = (TextView) C29071b.m86554a(view, i14);
            if (textView2 != null) {
                return new SnippetAboutRowComplexBinding((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static SnippetAboutRowComplexBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static SnippetAboutRowComplexBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.snippet_about_row_complex, viewGroup, false);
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
