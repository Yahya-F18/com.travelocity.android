package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.android.design.component.UDSButton;
import com.expedia.hotels.C15181R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class PriceDetailContainerBinding implements InterfaceC29070a {

    @NonNull
    public final TextView disclaimerText;

    @NonNull
    public final TextView freeCancellationTextView;

    @NonNull
    public final UDSButton hotelBookButton;

    @NonNull
    public final LinearLayout pricePresentationSection;

    @NonNull
    public final LinearLayout priceSection;

    @NonNull
    public final TextView roomHeading;

    @NonNull
    public final ConstraintLayout rootView;

    @NonNull
    private final ConstraintLayout rootView_;

    private PriceDetailContainerBinding(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull UDSButton uDSButton, @NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull TextView textView3, @NonNull ConstraintLayout constraintLayout2) {
        this.rootView_ = constraintLayout;
        this.disclaimerText = textView;
        this.freeCancellationTextView = textView2;
        this.hotelBookButton = uDSButton;
        this.pricePresentationSection = linearLayout;
        this.priceSection = linearLayout2;
        this.roomHeading = textView3;
        this.rootView = constraintLayout2;
    }

    @NonNull
    public static PriceDetailContainerBinding bind(@NonNull View view) {
        int i14 = C15181R.id.disclaimer_text;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C15181R.id.free_cancellation_text_view;
            TextView textView2 = (TextView) C29071b.m86554a(view, i14);
            if (textView2 != null) {
                i14 = C15181R.id.hotel_book_button;
                UDSButton uDSButton = (UDSButton) C29071b.m86554a(view, i14);
                if (uDSButton != null) {
                    i14 = C15181R.id.price_presentation_section;
                    LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
                    if (linearLayout != null) {
                        i14 = C15181R.id.price_section;
                        LinearLayout linearLayout2 = (LinearLayout) C29071b.m86554a(view, i14);
                        if (linearLayout2 != null) {
                            i14 = C15181R.id.room_heading;
                            TextView textView3 = (TextView) C29071b.m86554a(view, i14);
                            if (textView3 != null) {
                                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                return new PriceDetailContainerBinding(constraintLayout, textView, textView2, uDSButton, linearLayout, linearLayout2, textView3, constraintLayout);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static PriceDetailContainerBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static PriceDetailContainerBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C15181R.layout.price_detail_container, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.rootView_;
    }
}
