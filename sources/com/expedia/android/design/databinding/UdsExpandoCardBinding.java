package com.expedia.android.design.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextSwitcher;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.android.design.C9671R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class UdsExpandoCardBinding implements InterfaceC29070a {

    @NonNull
    public final ConstraintLayout expandoContentContainerView;

    @NonNull
    public final LinearLayout expandoHeaderView;

    @NonNull
    public final ImageView expandoRotationIcon;

    @NonNull
    public final TextSwitcher expandoTextSwitcher;

    @NonNull
    private final View rootView;

    private UdsExpandoCardBinding(@NonNull View view, @NonNull ConstraintLayout constraintLayout, @NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull TextSwitcher textSwitcher) {
        this.rootView = view;
        this.expandoContentContainerView = constraintLayout;
        this.expandoHeaderView = linearLayout;
        this.expandoRotationIcon = imageView;
        this.expandoTextSwitcher = textSwitcher;
    }

    @NonNull
    public static UdsExpandoCardBinding bind(@NonNull View view) {
        int i14 = C9671R.id.expando_content_container_view;
        ConstraintLayout constraintLayout = (ConstraintLayout) C29071b.m86554a(view, i14);
        if (constraintLayout != null) {
            i14 = C9671R.id.expando_header_view;
            LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
            if (linearLayout != null) {
                i14 = C9671R.id.expando_rotation_icon;
                ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
                if (imageView != null) {
                    i14 = C9671R.id.expando_text_switcher;
                    TextSwitcher textSwitcher = (TextSwitcher) C29071b.m86554a(view, i14);
                    if (textSwitcher != null) {
                        return new UdsExpandoCardBinding(view, constraintLayout, linearLayout, imageView, textSwitcher);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static UdsExpandoCardBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C9671R.layout.uds_expando_card, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
