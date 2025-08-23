package com.expedia.android.design.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.expedia.android.design.C9671R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class UdsBannerBinding implements InterfaceC29070a {

    @NonNull
    public final TextView bannerBody;

    @NonNull
    public final TextView bannerBottomLink;

    @NonNull
    public final TextView bannerBottomLinkSecondary;

    @NonNull
    public final TextView bannerHeading;

    @NonNull
    public final ImageView bannerLeftIcon;

    @NonNull
    private final View rootView;

    private UdsBannerBinding(@NonNull View view, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull ImageView imageView) {
        this.rootView = view;
        this.bannerBody = textView;
        this.bannerBottomLink = textView2;
        this.bannerBottomLinkSecondary = textView3;
        this.bannerHeading = textView4;
        this.bannerLeftIcon = imageView;
    }

    @NonNull
    public static UdsBannerBinding bind(@NonNull View view) {
        int i14 = C9671R.id.banner_body;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C9671R.id.banner_bottom_link;
            TextView textView2 = (TextView) C29071b.m86554a(view, i14);
            if (textView2 != null) {
                i14 = C9671R.id.banner_bottom_link_secondary;
                TextView textView3 = (TextView) C29071b.m86554a(view, i14);
                if (textView3 != null) {
                    i14 = C9671R.id.banner_heading;
                    TextView textView4 = (TextView) C29071b.m86554a(view, i14);
                    if (textView4 != null) {
                        i14 = C9671R.id.banner_left_icon;
                        ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
                        if (imageView != null) {
                            return new UdsBannerBinding(view, textView, textView2, textView3, textView4, imageView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static UdsBannerBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C9671R.layout.uds_banner, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
