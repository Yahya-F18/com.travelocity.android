package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSButton;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.androidcommon.C10001R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class ErrorWidgetBinding implements InterfaceC29070a {

    @NonNull
    public final UDSButton errorActionButton;

    @NonNull
    public final ImageView errorImage;

    @NonNull
    public final TextView errorText;

    @NonNull
    public final UDSToolbar errorToolbar;

    @NonNull
    public final LinearLayout mainContainer;

    @NonNull
    private final View rootView;

    private ErrorWidgetBinding(@NonNull View view, @NonNull UDSButton uDSButton, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull UDSToolbar uDSToolbar, @NonNull LinearLayout linearLayout) {
        this.rootView = view;
        this.errorActionButton = uDSButton;
        this.errorImage = imageView;
        this.errorText = textView;
        this.errorToolbar = uDSToolbar;
        this.mainContainer = linearLayout;
    }

    @NonNull
    public static ErrorWidgetBinding bind(@NonNull View view) {
        int i14 = C10001R.id.error_action_button;
        UDSButton uDSButton = (UDSButton) C29071b.m86554a(view, i14);
        if (uDSButton != null) {
            i14 = C10001R.id.error_image;
            ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
            if (imageView != null) {
                i14 = C10001R.id.error_text;
                TextView textView = (TextView) C29071b.m86554a(view, i14);
                if (textView != null) {
                    i14 = C10001R.id.error_toolbar;
                    UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i14);
                    if (uDSToolbar != null) {
                        i14 = C10001R.id.main_container;
                        LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
                        if (linearLayout != null) {
                            return new ErrorWidgetBinding(view, uDSButton, imageView, textView, uDSToolbar, linearLayout);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static ErrorWidgetBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C10001R.layout.error_widget, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
