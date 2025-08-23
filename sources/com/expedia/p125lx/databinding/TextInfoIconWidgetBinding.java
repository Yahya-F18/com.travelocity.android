package com.expedia.p125lx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.expedia.p125lx.C16007R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes2.dex */
public final class TextInfoIconWidgetBinding implements InterfaceC29070a {

    @NonNull
    public final ImageView infoIcon;

    @NonNull
    private final View rootView;

    @NonNull
    public final TextView text;

    private TextInfoIconWidgetBinding(@NonNull View view, @NonNull ImageView imageView, @NonNull TextView textView) {
        this.rootView = view;
        this.infoIcon = imageView;
        this.text = textView;
    }

    @NonNull
    public static TextInfoIconWidgetBinding bind(@NonNull View view) {
        int i14 = C16007R.id.info_icon;
        ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
        if (imageView != null) {
            i14 = C16007R.id.text;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                return new TextInfoIconWidgetBinding(view, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static TextInfoIconWidgetBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C16007R.layout.text_info_icon_widget, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
