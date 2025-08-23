package com.expedia.p125lx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSLink;
import com.expedia.android.design.component.UDSMoreInfoTrigger;
import com.expedia.p125lx.C16007R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes2.dex */
public final class LxReviewWidgetBinding implements InterfaceC29070a {

    @NonNull
    public final TextView recommendationScore3pEnabled;

    @NonNull
    public final UDSMoreInfoTrigger reviewCountAndDisclaimer3pEnabled;

    @NonNull
    private final View rootView;

    @NonNull
    public final UDSLink seeAllReviewsLink3pEnabled;

    private LxReviewWidgetBinding(@NonNull View view, @NonNull TextView textView, @NonNull UDSMoreInfoTrigger uDSMoreInfoTrigger, @NonNull UDSLink uDSLink) {
        this.rootView = view;
        this.recommendationScore3pEnabled = textView;
        this.reviewCountAndDisclaimer3pEnabled = uDSMoreInfoTrigger;
        this.seeAllReviewsLink3pEnabled = uDSLink;
    }

    @NonNull
    public static LxReviewWidgetBinding bind(@NonNull View view) {
        int i14 = C16007R.id.recommendation_score_3p_enabled;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C16007R.id.review_count_and_disclaimer_3p_enabled;
            UDSMoreInfoTrigger uDSMoreInfoTrigger = (UDSMoreInfoTrigger) C29071b.m86554a(view, i14);
            if (uDSMoreInfoTrigger != null) {
                i14 = C16007R.id.see_all_reviews_link_3p_enabled;
                UDSLink uDSLink = (UDSLink) C29071b.m86554a(view, i14);
                if (uDSLink != null) {
                    return new LxReviewWidgetBinding(view, textView, uDSMoreInfoTrigger, uDSLink);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static LxReviewWidgetBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C16007R.layout.lx_review_widget, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
