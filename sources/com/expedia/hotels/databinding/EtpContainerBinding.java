package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.infosite.freeCancellation.FreeCancellationSlimCardView;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class EtpContainerBinding implements InterfaceC29070a {

    @NonNull
    public final View bannerSeparator;

    @NonNull
    public final View closeEtpButton;

    @NonNull
    public final FreeCancellationSlimCardView freeCancellationContainer;

    @NonNull
    public final TextView headingTextView;

    @NonNull
    public final ImageView notch;

    @NonNull
    public final LinearLayout priceOptionContainer;

    @NonNull
    private final ConstraintLayout rootView;

    private EtpContainerBinding(@NonNull ConstraintLayout constraintLayout, @NonNull View view, @NonNull View view2, @NonNull FreeCancellationSlimCardView freeCancellationSlimCardView, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull LinearLayout linearLayout) {
        this.rootView = constraintLayout;
        this.bannerSeparator = view;
        this.closeEtpButton = view2;
        this.freeCancellationContainer = freeCancellationSlimCardView;
        this.headingTextView = textView;
        this.notch = imageView;
        this.priceOptionContainer = linearLayout;
    }

    @NonNull
    public static EtpContainerBinding bind(@NonNull View view) {
        View viewM86554a;
        int i14 = C15181R.id.banner_separator;
        View viewM86554a2 = C29071b.m86554a(view, i14);
        if (viewM86554a2 != null && (viewM86554a = C29071b.m86554a(view, (i14 = C15181R.id.close_etp_button))) != null) {
            i14 = C15181R.id.free_cancellation_container;
            FreeCancellationSlimCardView freeCancellationSlimCardView = (FreeCancellationSlimCardView) C29071b.m86554a(view, i14);
            if (freeCancellationSlimCardView != null) {
                i14 = C15181R.id.heading_text_view;
                TextView textView = (TextView) C29071b.m86554a(view, i14);
                if (textView != null) {
                    i14 = C15181R.id.notch;
                    ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
                    if (imageView != null) {
                        i14 = C15181R.id.price_option_container;
                        LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
                        if (linearLayout != null) {
                            return new EtpContainerBinding((ConstraintLayout) view, viewM86554a2, viewM86554a, freeCancellationSlimCardView, textView, imageView, linearLayout);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static EtpContainerBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static EtpContainerBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C15181R.layout.etp_container, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
