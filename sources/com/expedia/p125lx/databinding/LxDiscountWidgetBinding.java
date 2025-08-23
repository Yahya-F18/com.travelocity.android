package com.expedia.p125lx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.Guideline;
import com.egcomponents.badge.BadgeWidget;
import com.expedia.p125lx.C16007R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes2.dex */
public final class LxDiscountWidgetBinding implements InterfaceC29070a {

    @NonNull
    public final BadgeWidget discountBadge;

    @NonNull
    public final Guideline halfScreenVerticalGuideline;

    @NonNull
    public final TextView likelySellOutMessage;

    @NonNull
    private final View rootView;

    private LxDiscountWidgetBinding(@NonNull View view, @NonNull BadgeWidget badgeWidget, @NonNull Guideline guideline, @NonNull TextView textView) {
        this.rootView = view;
        this.discountBadge = badgeWidget;
        this.halfScreenVerticalGuideline = guideline;
        this.likelySellOutMessage = textView;
    }

    @NonNull
    public static LxDiscountWidgetBinding bind(@NonNull View view) {
        int i14 = C16007R.id.discount_badge;
        BadgeWidget badgeWidget = (BadgeWidget) C29071b.m86554a(view, i14);
        if (badgeWidget != null) {
            i14 = C16007R.id.half_screen_vertical_guideline;
            Guideline guideline = (Guideline) C29071b.m86554a(view, i14);
            if (guideline != null) {
                i14 = C16007R.id.likely_sell_out_message;
                TextView textView = (TextView) C29071b.m86554a(view, i14);
                if (textView != null) {
                    return new LxDiscountWidgetBinding(view, badgeWidget, guideline, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static LxDiscountWidgetBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C16007R.layout.lx_discount_widget, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
