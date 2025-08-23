package com.expedia.android.design.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.android.design.C9671R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class UdsPillBinding implements InterfaceC29070a {

    @NonNull
    public final LinearLayout pillContainer;

    @NonNull
    private final View rootView;

    @NonNull
    public final ImageView udsPillLeftIcon;

    @NonNull
    public final ImageView udsPillRightIcon;

    @NonNull
    public final TextView udsPillText;

    private UdsPillBinding(@NonNull View view, @NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull TextView textView) {
        this.rootView = view;
        this.pillContainer = linearLayout;
        this.udsPillLeftIcon = imageView;
        this.udsPillRightIcon = imageView2;
        this.udsPillText = textView;
    }

    @NonNull
    public static UdsPillBinding bind(@NonNull View view) {
        int i14 = C9671R.id.pill_container;
        LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
        if (linearLayout != null) {
            i14 = C9671R.id.uds_pill_left_icon;
            ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
            if (imageView != null) {
                i14 = C9671R.id.uds_pill_right_icon;
                ImageView imageView2 = (ImageView) C29071b.m86554a(view, i14);
                if (imageView2 != null) {
                    i14 = C9671R.id.uds_pill_text;
                    TextView textView = (TextView) C29071b.m86554a(view, i14);
                    if (textView != null) {
                        return new UdsPillBinding(view, linearLayout, imageView, imageView2, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static UdsPillBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C9671R.layout.uds_pill, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
