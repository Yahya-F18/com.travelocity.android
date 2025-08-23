package com.expedia.android.design.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.android.design.C9671R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class UdsCardviewBinding implements InterfaceC29070a {

    @NonNull
    public final ImageView cardChevronRight;

    @NonNull
    public final FrameLayout cardContentArea;

    @NonNull
    public final LinearLayout cardContentAreaParent;

    @NonNull
    public final TextView cardFeaturedHeader;

    @NonNull
    public final ImageView cardIconLeft;

    @NonNull
    public final ImageView cardImageLeft;

    @NonNull
    private final View rootView;

    private UdsCardviewBinding(@NonNull View view, @NonNull ImageView imageView, @NonNull FrameLayout frameLayout, @NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull ImageView imageView2, @NonNull ImageView imageView3) {
        this.rootView = view;
        this.cardChevronRight = imageView;
        this.cardContentArea = frameLayout;
        this.cardContentAreaParent = linearLayout;
        this.cardFeaturedHeader = textView;
        this.cardIconLeft = imageView2;
        this.cardImageLeft = imageView3;
    }

    @NonNull
    public static UdsCardviewBinding bind(@NonNull View view) {
        int i14 = C9671R.id.card_chevron_right;
        ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
        if (imageView != null) {
            i14 = C9671R.id.card_content_area;
            FrameLayout frameLayout = (FrameLayout) C29071b.m86554a(view, i14);
            if (frameLayout != null) {
                i14 = C9671R.id.card_content_area_parent;
                LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
                if (linearLayout != null) {
                    i14 = C9671R.id.card_featured_header;
                    TextView textView = (TextView) C29071b.m86554a(view, i14);
                    if (textView != null) {
                        i14 = C9671R.id.card_icon_left;
                        ImageView imageView2 = (ImageView) C29071b.m86554a(view, i14);
                        if (imageView2 != null) {
                            i14 = C9671R.id.card_image_left;
                            ImageView imageView3 = (ImageView) C29071b.m86554a(view, i14);
                            if (imageView3 != null) {
                                return new UdsCardviewBinding(view, imageView, frameLayout, linearLayout, textView, imageView2, imageView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static UdsCardviewBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C9671R.layout.uds_cardview, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
