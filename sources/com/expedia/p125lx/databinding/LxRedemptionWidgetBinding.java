package com.expedia.p125lx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSLink;
import com.expedia.p125lx.C16007R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes2.dex */
public final class LxRedemptionWidgetBinding implements InterfaceC29070a {

    @NonNull
    public final ImageView distanceIcon;

    @NonNull
    public final TextView redemptionContent;

    @NonNull
    public final LinearLayout redemptionDistanceContainer;

    @NonNull
    public final TextView redemptionLocationDistance;

    @NonNull
    public final TextView redemptionTitle;

    @NonNull
    private final View rootView;

    @NonNull
    public final UDSLink seeAllPoints;

    private LxRedemptionWidgetBinding(@NonNull View view, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull LinearLayout linearLayout, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull UDSLink uDSLink) {
        this.rootView = view;
        this.distanceIcon = imageView;
        this.redemptionContent = textView;
        this.redemptionDistanceContainer = linearLayout;
        this.redemptionLocationDistance = textView2;
        this.redemptionTitle = textView3;
        this.seeAllPoints = uDSLink;
    }

    @NonNull
    public static LxRedemptionWidgetBinding bind(@NonNull View view) {
        int i14 = C16007R.id.distance_icon;
        ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
        if (imageView != null) {
            i14 = C16007R.id.redemption_content;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                i14 = C16007R.id.redemption_distance_container;
                LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
                if (linearLayout != null) {
                    i14 = C16007R.id.redemption_location_distance;
                    TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                    if (textView2 != null) {
                        i14 = C16007R.id.redemption_title;
                        TextView textView3 = (TextView) C29071b.m86554a(view, i14);
                        if (textView3 != null) {
                            i14 = C16007R.id.see_all_points;
                            UDSLink uDSLink = (UDSLink) C29071b.m86554a(view, i14);
                            if (uDSLink != null) {
                                return new LxRedemptionWidgetBinding(view, imageView, textView, linearLayout, textView2, textView3, uDSLink);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static LxRedemptionWidgetBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C16007R.layout.lx_redemption_widget, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
