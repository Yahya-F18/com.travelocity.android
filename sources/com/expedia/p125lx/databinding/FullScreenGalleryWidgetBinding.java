package com.expedia.p125lx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSGradientToolbar;
import com.expedia.p125lx.C16007R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes2.dex */
public final class FullScreenGalleryWidgetBinding implements InterfaceC29070a {

    @NonNull
    public final UDSGradientToolbar fullScreenGalleryToolbar;

    @NonNull
    private final View rootView;

    private FullScreenGalleryWidgetBinding(@NonNull View view, @NonNull UDSGradientToolbar uDSGradientToolbar) {
        this.rootView = view;
        this.fullScreenGalleryToolbar = uDSGradientToolbar;
    }

    @NonNull
    public static FullScreenGalleryWidgetBinding bind(@NonNull View view) {
        int i14 = C16007R.id.full_screen_gallery_toolbar;
        UDSGradientToolbar uDSGradientToolbar = (UDSGradientToolbar) C29071b.m86554a(view, i14);
        if (uDSGradientToolbar != null) {
            return new FullScreenGalleryWidgetBinding(view, uDSGradientToolbar);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static FullScreenGalleryWidgetBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C16007R.layout.full_screen_gallery_widget, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
