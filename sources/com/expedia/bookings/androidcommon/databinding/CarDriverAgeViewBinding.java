package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.bookings.androidcommon.C10001R;
import com.p063eg.android.p064ui.components.input.UDSFormField;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class CarDriverAgeViewBinding implements InterfaceC29070a {

    @NonNull
    public final ImageView carAgeInfoIcon;

    @NonNull
    public final CheckBox carDriverAgeCheckbox;

    @NonNull
    public final UDSFormField driverAge;

    @NonNull
    private final LinearLayout rootView;

    private CarDriverAgeViewBinding(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull CheckBox checkBox, @NonNull UDSFormField uDSFormField) {
        this.rootView = linearLayout;
        this.carAgeInfoIcon = imageView;
        this.carDriverAgeCheckbox = checkBox;
        this.driverAge = uDSFormField;
    }

    @NonNull
    public static CarDriverAgeViewBinding bind(@NonNull View view) {
        int i14 = C10001R.id.car_age_info_icon;
        ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
        if (imageView != null) {
            i14 = C10001R.id.car_driver_age_checkbox;
            CheckBox checkBox = (CheckBox) C29071b.m86554a(view, i14);
            if (checkBox != null) {
                i14 = C10001R.id.driver_age;
                UDSFormField uDSFormField = (UDSFormField) C29071b.m86554a(view, i14);
                if (uDSFormField != null) {
                    return new CarDriverAgeViewBinding((LinearLayout) view, imageView, checkBox, uDSFormField);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static CarDriverAgeViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static CarDriverAgeViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.car_driver_age_view, viewGroup, false);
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
