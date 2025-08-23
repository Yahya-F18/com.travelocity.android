package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.C9869R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class CustomerFirstSupportWidgetBinding implements InterfaceC29070a {

    @NonNull
    public final CardView browseCardView;

    @NonNull
    public final CardView cardView;

    @NonNull
    public final TextView customerFirstGuaranteeSubtitle;

    @NonNull
    public final TextView customerFirstGuaranteeTitle;

    @NonNull
    public final RecyclerView customerFirstSupportRecyclerView;

    @NonNull
    public final UDSToolbar customerFirstSupportToolbar;

    @NonNull
    private final View rootView;

    private CustomerFirstSupportWidgetBinding(@NonNull View view, @NonNull CardView cardView, @NonNull CardView cardView2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull RecyclerView recyclerView, @NonNull UDSToolbar uDSToolbar) {
        this.rootView = view;
        this.browseCardView = cardView;
        this.cardView = cardView2;
        this.customerFirstGuaranteeSubtitle = textView;
        this.customerFirstGuaranteeTitle = textView2;
        this.customerFirstSupportRecyclerView = recyclerView;
        this.customerFirstSupportToolbar = uDSToolbar;
    }

    @NonNull
    public static CustomerFirstSupportWidgetBinding bind(@NonNull View view) {
        int i14 = C9869R.id.browse_card_view;
        CardView cardView = (CardView) C29071b.m86554a(view, i14);
        if (cardView != null) {
            i14 = C9869R.id.card_view;
            CardView cardView2 = (CardView) C29071b.m86554a(view, i14);
            if (cardView2 != null) {
                i14 = C9869R.id.customer_first_guarantee_subtitle;
                TextView textView = (TextView) C29071b.m86554a(view, i14);
                if (textView != null) {
                    i14 = C9869R.id.customer_first_guarantee_title;
                    TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                    if (textView2 != null) {
                        i14 = C9869R.id.customer_first_support_recycler_view;
                        RecyclerView recyclerView = (RecyclerView) C29071b.m86554a(view, i14);
                        if (recyclerView != null) {
                            i14 = C9869R.id.customer_first_support_toolbar;
                            UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i14);
                            if (uDSToolbar != null) {
                                return new CustomerFirstSupportWidgetBinding(view, cardView, cardView2, textView, textView2, recyclerView, uDSToolbar);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static CustomerFirstSupportWidgetBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C9869R.layout.customer_first_support_widget, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
