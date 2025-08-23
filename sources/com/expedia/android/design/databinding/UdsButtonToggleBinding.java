package com.expedia.android.design.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.android.design.C9671R;
import com.expediagroup.egds.components.core.views.EGDSTextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class UdsButtonToggleBinding implements InterfaceC29070a {

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final ImageView rowIcon;

    @NonNull
    public final EGDSTextView rowLabel;

    @NonNull
    public final ImageView stackedIcon;

    @NonNull
    public final EGDSTextView stackedLabel;

    @NonNull
    public final EGDSTextView stackedSublabel;

    private UdsButtonToggleBinding(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull EGDSTextView eGDSTextView, @NonNull ImageView imageView2, @NonNull EGDSTextView eGDSTextView2, @NonNull EGDSTextView eGDSTextView3) {
        this.rootView = linearLayout;
        this.rowIcon = imageView;
        this.rowLabel = eGDSTextView;
        this.stackedIcon = imageView2;
        this.stackedLabel = eGDSTextView2;
        this.stackedSublabel = eGDSTextView3;
    }

    @NonNull
    public static UdsButtonToggleBinding bind(@NonNull View view) {
        int i14 = C9671R.id.rowIcon;
        ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
        if (imageView != null) {
            i14 = C9671R.id.rowLabel;
            EGDSTextView eGDSTextView = (EGDSTextView) C29071b.m86554a(view, i14);
            if (eGDSTextView != null) {
                i14 = C9671R.id.stacked_icon;
                ImageView imageView2 = (ImageView) C29071b.m86554a(view, i14);
                if (imageView2 != null) {
                    i14 = C9671R.id.stacked_label;
                    EGDSTextView eGDSTextView2 = (EGDSTextView) C29071b.m86554a(view, i14);
                    if (eGDSTextView2 != null) {
                        i14 = C9671R.id.stacked_sublabel;
                        EGDSTextView eGDSTextView3 = (EGDSTextView) C29071b.m86554a(view, i14);
                        if (eGDSTextView3 != null) {
                            return new UdsButtonToggleBinding((LinearLayout) view, imageView, eGDSTextView, imageView2, eGDSTextView2, eGDSTextView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static UdsButtonToggleBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static UdsButtonToggleBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9671R.layout.uds_button_toggle, viewGroup, false);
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
