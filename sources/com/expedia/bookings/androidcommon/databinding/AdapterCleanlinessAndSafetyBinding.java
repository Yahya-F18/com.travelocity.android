package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.bookings.androidcommon.C10001R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class AdapterCleanlinessAndSafetyBinding implements InterfaceC29070a {

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final LinearLayout safetyMeasuresParentLayout;

    @NonNull
    public final ImageView sectionImage;

    @NonNull
    public final TextView sectionTitle;

    private AdapterCleanlinessAndSafetyBinding(@NonNull ConstraintLayout constraintLayout, @NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull TextView textView) {
        this.rootView = constraintLayout;
        this.safetyMeasuresParentLayout = linearLayout;
        this.sectionImage = imageView;
        this.sectionTitle = textView;
    }

    @NonNull
    public static AdapterCleanlinessAndSafetyBinding bind(@NonNull View view) {
        int i14 = C10001R.id.safetyMeasuresParentLayout;
        LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
        if (linearLayout != null) {
            i14 = C10001R.id.sectionImage;
            ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
            if (imageView != null) {
                i14 = C10001R.id.sectionTitle;
                TextView textView = (TextView) C29071b.m86554a(view, i14);
                if (textView != null) {
                    return new AdapterCleanlinessAndSafetyBinding((ConstraintLayout) view, linearLayout, imageView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static AdapterCleanlinessAndSafetyBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AdapterCleanlinessAndSafetyBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.adapter_cleanliness_and_safety, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
