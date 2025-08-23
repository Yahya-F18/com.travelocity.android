package com.expedia.p125lx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSButton;
import com.expedia.p125lx.C16007R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes2.dex */
public final class LxErrorWidgetBinding implements InterfaceC29070a {

    @NonNull
    public final UDSButton errorActionButton;

    @NonNull
    public final ImageView errorImage;

    @NonNull
    public final TextView errorSubtitle;

    @NonNull
    public final TextView errorTitle;

    @NonNull
    private final View rootView;

    private LxErrorWidgetBinding(@NonNull View view, @NonNull UDSButton uDSButton, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2) {
        this.rootView = view;
        this.errorActionButton = uDSButton;
        this.errorImage = imageView;
        this.errorSubtitle = textView;
        this.errorTitle = textView2;
    }

    @NonNull
    public static LxErrorWidgetBinding bind(@NonNull View view) {
        int i14 = C16007R.id.error_action_button;
        UDSButton uDSButton = (UDSButton) C29071b.m86554a(view, i14);
        if (uDSButton != null) {
            i14 = C16007R.id.error_image;
            ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
            if (imageView != null) {
                i14 = C16007R.id.error_subtitle;
                TextView textView = (TextView) C29071b.m86554a(view, i14);
                if (textView != null) {
                    i14 = C16007R.id.error_title;
                    TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                    if (textView2 != null) {
                        return new LxErrorWidgetBinding(view, uDSButton, imageView, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static LxErrorWidgetBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C16007R.layout.lx_error_widget, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
