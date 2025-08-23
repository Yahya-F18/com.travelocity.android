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
public final class FragmentAboutSectionBinding implements InterfaceC29070a {

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final LinearLayout sectionLayout;

    @NonNull
    public final TextView sectionTitle;

    private FragmentAboutSectionBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull TextView textView) {
        this.rootView = linearLayout;
        this.sectionLayout = linearLayout2;
        this.sectionTitle = textView;
    }

    @NonNull
    public static FragmentAboutSectionBinding bind(@NonNull View view) {
        int i14 = C10001R.id.section_layout;
        LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
        if (linearLayout != null) {
            i14 = C10001R.id.section_title;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                return new FragmentAboutSectionBinding((LinearLayout) view, linearLayout, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static FragmentAboutSectionBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentAboutSectionBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.fragment_about_section, viewGroup, false);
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
