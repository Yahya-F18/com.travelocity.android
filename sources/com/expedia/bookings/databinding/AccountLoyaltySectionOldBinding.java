package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.widget.POSView;
import com.p063eg.android.p064ui.components.TextView;
import com.p063eg.android.p064ui.components.UDSBadge;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class AccountLoyaltySectionOldBinding implements InterfaceC29070a {

    @NonNull
    public final TextView availablePoints;

    @NonNull
    public final TextView availablePointsLabel;

    @NonNull
    public final View center;

    @NonNull
    public final View centerSecondRow;

    @NonNull
    public final TextView currency;

    @NonNull
    public final RelativeLayout currencyContainer;

    @NonNull
    public final TextView currencyLabel;

    @NonNull
    public final RelativeLayout firstRowContainer;

    @NonNull
    public final POSView firstRowCountry;

    @NonNull
    public final UDSBadge loyaltyTierBadge;

    @NonNull
    public final TextView pendingPoints;

    @NonNull
    public final TextView pointsMonetaryValue;

    @NonNull
    public final TextView pointsMonetaryValueLabel;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final View rowDivider1;

    @NonNull
    public final View rowDivider2;

    @NonNull
    public final RelativeLayout secondRowContainer;

    @NonNull
    public final POSView secondRowCountry;

    @NonNull
    public final LinearLayout sectionLoyaltyInfo;

    @NonNull
    public final TextView toolbarEmail;

    @NonNull
    public final TextView toolbarName;

    private AccountLoyaltySectionOldBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull View view, @NonNull View view2, @NonNull TextView textView3, @NonNull RelativeLayout relativeLayout, @NonNull TextView textView4, @NonNull RelativeLayout relativeLayout2, @NonNull POSView pOSView, @NonNull UDSBadge uDSBadge, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull View view3, @NonNull View view4, @NonNull RelativeLayout relativeLayout3, @NonNull POSView pOSView2, @NonNull LinearLayout linearLayout2, @NonNull TextView textView8, @NonNull TextView textView9) {
        this.rootView = linearLayout;
        this.availablePoints = textView;
        this.availablePointsLabel = textView2;
        this.center = view;
        this.centerSecondRow = view2;
        this.currency = textView3;
        this.currencyContainer = relativeLayout;
        this.currencyLabel = textView4;
        this.firstRowContainer = relativeLayout2;
        this.firstRowCountry = pOSView;
        this.loyaltyTierBadge = uDSBadge;
        this.pendingPoints = textView5;
        this.pointsMonetaryValue = textView6;
        this.pointsMonetaryValueLabel = textView7;
        this.rowDivider1 = view3;
        this.rowDivider2 = view4;
        this.secondRowContainer = relativeLayout3;
        this.secondRowCountry = pOSView2;
        this.sectionLoyaltyInfo = linearLayout2;
        this.toolbarEmail = textView8;
        this.toolbarName = textView9;
    }

    @NonNull
    public static AccountLoyaltySectionOldBinding bind(@NonNull View view) {
        View viewM86554a;
        View viewM86554a2;
        View viewM86554a3;
        View viewM86554a4;
        int i14 = C9869R.id.available_points;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C9869R.id.available_points_label;
            TextView textView2 = (TextView) C29071b.m86554a(view, i14);
            if (textView2 != null && (viewM86554a = C29071b.m86554a(view, (i14 = C9869R.id.center))) != null && (viewM86554a2 = C29071b.m86554a(view, (i14 = C9869R.id.center_second_row))) != null) {
                i14 = C9869R.id.currency;
                TextView textView3 = (TextView) C29071b.m86554a(view, i14);
                if (textView3 != null) {
                    i14 = C9869R.id.currency_container;
                    RelativeLayout relativeLayout = (RelativeLayout) C29071b.m86554a(view, i14);
                    if (relativeLayout != null) {
                        i14 = C9869R.id.currency_label;
                        TextView textView4 = (TextView) C29071b.m86554a(view, i14);
                        if (textView4 != null) {
                            i14 = C9869R.id.first_row_container;
                            RelativeLayout relativeLayout2 = (RelativeLayout) C29071b.m86554a(view, i14);
                            if (relativeLayout2 != null) {
                                i14 = C9869R.id.first_row_country;
                                POSView pOSView = (POSView) C29071b.m86554a(view, i14);
                                if (pOSView != null) {
                                    i14 = C9869R.id.loyalty_tier_badge;
                                    UDSBadge uDSBadge = (UDSBadge) C29071b.m86554a(view, i14);
                                    if (uDSBadge != null) {
                                        i14 = C9869R.id.pending_points;
                                        TextView textView5 = (TextView) C29071b.m86554a(view, i14);
                                        if (textView5 != null) {
                                            i14 = C9869R.id.points_monetary_value;
                                            TextView textView6 = (TextView) C29071b.m86554a(view, i14);
                                            if (textView6 != null) {
                                                i14 = C9869R.id.points_monetary_value_label;
                                                TextView textView7 = (TextView) C29071b.m86554a(view, i14);
                                                if (textView7 != null && (viewM86554a3 = C29071b.m86554a(view, (i14 = C9869R.id.row_divider1))) != null && (viewM86554a4 = C29071b.m86554a(view, (i14 = C9869R.id.row_divider2))) != null) {
                                                    i14 = C9869R.id.second_row_container;
                                                    RelativeLayout relativeLayout3 = (RelativeLayout) C29071b.m86554a(view, i14);
                                                    if (relativeLayout3 != null) {
                                                        i14 = C9869R.id.second_row_country;
                                                        POSView pOSView2 = (POSView) C29071b.m86554a(view, i14);
                                                        if (pOSView2 != null) {
                                                            LinearLayout linearLayout = (LinearLayout) view;
                                                            i14 = C9869R.id.toolbar_email;
                                                            TextView textView8 = (TextView) C29071b.m86554a(view, i14);
                                                            if (textView8 != null) {
                                                                i14 = C9869R.id.toolbar_name;
                                                                TextView textView9 = (TextView) C29071b.m86554a(view, i14);
                                                                if (textView9 != null) {
                                                                    return new AccountLoyaltySectionOldBinding(linearLayout, textView, textView2, viewM86554a, viewM86554a2, textView3, relativeLayout, textView4, relativeLayout2, pOSView, uDSBadge, textView5, textView6, textView7, viewM86554a3, viewM86554a4, relativeLayout3, pOSView2, linearLayout, textView8, textView9);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static AccountLoyaltySectionOldBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AccountLoyaltySectionOldBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.account_loyalty_section_old, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
