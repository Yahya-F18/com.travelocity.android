package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.expedia.bookings.C9869R;
import com.expedia.creditcard.databinding.AddToGooglepayButtonBinding;
import com.expedia.creditcard.databinding.AddedToGooglepayButtonBinding;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class CreditCardWebViewActivityBinding implements InterfaceC29070a {

    @NonNull
    public final AddToGooglepayButtonBinding addToGooglePayContainer;

    @NonNull
    public final AddedToGooglepayButtonBinding addedToGooglePayButton;

    @NonNull
    private final RelativeLayout rootView;

    private CreditCardWebViewActivityBinding(@NonNull RelativeLayout relativeLayout, @NonNull AddToGooglepayButtonBinding addToGooglepayButtonBinding, @NonNull AddedToGooglepayButtonBinding addedToGooglepayButtonBinding) {
        this.rootView = relativeLayout;
        this.addToGooglePayContainer = addToGooglepayButtonBinding;
        this.addedToGooglePayButton = addedToGooglepayButtonBinding;
    }

    @NonNull
    public static CreditCardWebViewActivityBinding bind(@NonNull View view) {
        int i14 = C9869R.id.add_to_google_pay_container;
        View viewM86554a = C29071b.m86554a(view, i14);
        if (viewM86554a != null) {
            AddToGooglepayButtonBinding addToGooglepayButtonBindingBind = AddToGooglepayButtonBinding.bind(viewM86554a);
            int i15 = C9869R.id.added_to_google_pay_button;
            View viewM86554a2 = C29071b.m86554a(view, i15);
            if (viewM86554a2 != null) {
                return new CreditCardWebViewActivityBinding((RelativeLayout) view, addToGooglepayButtonBindingBind, AddedToGooglepayButtonBinding.bind(viewM86554a2));
            }
            i14 = i15;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static CreditCardWebViewActivityBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static CreditCardWebViewActivityBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.credit_card_web_view_activity, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
