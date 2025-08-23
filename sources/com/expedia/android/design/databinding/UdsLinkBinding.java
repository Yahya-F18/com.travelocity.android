package com.expedia.android.design.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import com.expedia.android.design.C9671R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class UdsLinkBinding implements InterfaceC29070a {

    @NonNull
    private final View rootView;

    @NonNull
    public final AppCompatImageView udsLinkLeftIcon;

    @NonNull
    public final AppCompatImageView udsLinkRightIcon;

    @NonNull
    public final TextView udsLinkText;

    private UdsLinkBinding(@NonNull View view, @NonNull AppCompatImageView appCompatImageView, @NonNull AppCompatImageView appCompatImageView2, @NonNull TextView textView) {
        this.rootView = view;
        this.udsLinkLeftIcon = appCompatImageView;
        this.udsLinkRightIcon = appCompatImageView2;
        this.udsLinkText = textView;
    }

    @NonNull
    public static UdsLinkBinding bind(@NonNull View view) {
        int i14 = C9671R.id.uds_link_left_icon;
        AppCompatImageView appCompatImageView = (AppCompatImageView) C29071b.m86554a(view, i14);
        if (appCompatImageView != null) {
            i14 = C9671R.id.uds_link_right_icon;
            AppCompatImageView appCompatImageView2 = (AppCompatImageView) C29071b.m86554a(view, i14);
            if (appCompatImageView2 != null) {
                i14 = C9671R.id.uds_link_text;
                TextView textView = (TextView) C29071b.m86554a(view, i14);
                if (textView != null) {
                    return new UdsLinkBinding(view, appCompatImageView, appCompatImageView2, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static UdsLinkBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C9671R.layout.uds_link, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
