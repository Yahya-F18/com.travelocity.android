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
public final class UdsPriceLockupLeftBinding implements InterfaceC29070a {

    @NonNull
    public final ImageView disclaimerIcon;

    @NonNull
    public final TextView price;

    @NonNull
    public final TextView priceSubtextPrimary;

    @NonNull
    public final TextView priceSubtextSecondary;

    @NonNull
    private final View rootView;

    @NonNull
    public final TextView strikePrice;

    private UdsPriceLockupLeftBinding(@NonNull View view, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4) {
        this.rootView = view;
        this.disclaimerIcon = imageView;
        this.price = textView;
        this.priceSubtextPrimary = textView2;
        this.priceSubtextSecondary = textView3;
        this.strikePrice = textView4;
    }

    @NonNull
    public static UdsPriceLockupLeftBinding bind(@NonNull View view) {
        int i14 = C9671R.id.disclaimer_icon;
        ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
        if (imageView != null) {
            i14 = C9671R.id.price;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                i14 = C9671R.id.price_subtext_primary;
                TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                if (textView2 != null) {
                    i14 = C9671R.id.price_subtext_secondary;
                    TextView textView3 = (TextView) C29071b.m86554a(view, i14);
                    if (textView3 != null) {
                        i14 = C9671R.id.strike_price;
                        TextView textView4 = (TextView) C29071b.m86554a(view, i14);
                        if (textView4 != null) {
                            return new UdsPriceLockupLeftBinding(view, imageView, textView, textView2, textView3, textView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static UdsPriceLockupLeftBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C9671R.layout.uds_price_lockup_left, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
