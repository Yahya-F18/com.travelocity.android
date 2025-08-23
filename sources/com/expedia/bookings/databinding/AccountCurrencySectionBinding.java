package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.widget.POSView;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class AccountCurrencySectionBinding implements InterfaceC29070a {

    @NonNull
    public final View centerSecondRow;

    @NonNull
    public final TextView currency;

    @NonNull
    public final RelativeLayout currencyContainer;

    @NonNull
    public final TextView currencyLabel;

    @NonNull
    public final RelativeLayout currencySectionRoot;

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final POSView secondRowCountry;

    private AccountCurrencySectionBinding(@NonNull RelativeLayout relativeLayout, @NonNull View view, @NonNull TextView textView, @NonNull RelativeLayout relativeLayout2, @NonNull TextView textView2, @NonNull RelativeLayout relativeLayout3, @NonNull POSView pOSView) {
        this.rootView = relativeLayout;
        this.centerSecondRow = view;
        this.currency = textView;
        this.currencyContainer = relativeLayout2;
        this.currencyLabel = textView2;
        this.currencySectionRoot = relativeLayout3;
        this.secondRowCountry = pOSView;
    }

    @NonNull
    public static AccountCurrencySectionBinding bind(@NonNull View view) {
        int i14 = C9869R.id.center_second_row;
        View viewM86554a = C29071b.m86554a(view, i14);
        if (viewM86554a != null) {
            i14 = C9869R.id.currency;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                i14 = C9869R.id.currency_container;
                RelativeLayout relativeLayout = (RelativeLayout) C29071b.m86554a(view, i14);
                if (relativeLayout != null) {
                    i14 = C9869R.id.currency_label;
                    TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                    if (textView2 != null) {
                        RelativeLayout relativeLayout2 = (RelativeLayout) view;
                        i14 = C9869R.id.second_row_country;
                        POSView pOSView = (POSView) C29071b.m86554a(view, i14);
                        if (pOSView != null) {
                            return new AccountCurrencySectionBinding(relativeLayout2, viewM86554a, textView, relativeLayout, textView2, relativeLayout2, pOSView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static AccountCurrencySectionBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AccountCurrencySectionBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.account_currency_section, viewGroup, false);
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
