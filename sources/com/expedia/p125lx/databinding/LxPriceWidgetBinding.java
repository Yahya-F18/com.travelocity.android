package com.expedia.p125lx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.compose.p019ui.platform.ComposeView;
import com.expedia.android.design.component.UDSMoreInfoTrigger;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.infosite.textinfo.LXTextInfoIconWidget;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes2.dex */
public final class LxPriceWidgetBinding implements InterfaceC29070a {

    @NonNull
    public final TextView activityTitle;

    @NonNull
    public final TextView fromPriceLabel;

    @NonNull
    public final ComposeView includeTaxLabel;

    @NonNull
    public final TextView loyaltyPointsMessage;

    @NonNull
    public final TextView price;

    @NonNull
    public final UDSMoreInfoTrigger priceDisclaimer;

    @NonNull
    public final TextView pricePerTicketType;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextView strikeThroughPrice;

    @NonNull
    public final LXTextInfoIconWidget vbpContainer;

    private LxPriceWidgetBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ComposeView composeView, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull UDSMoreInfoTrigger uDSMoreInfoTrigger, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull LXTextInfoIconWidget lXTextInfoIconWidget) {
        this.rootView = linearLayout;
        this.activityTitle = textView;
        this.fromPriceLabel = textView2;
        this.includeTaxLabel = composeView;
        this.loyaltyPointsMessage = textView3;
        this.price = textView4;
        this.priceDisclaimer = uDSMoreInfoTrigger;
        this.pricePerTicketType = textView5;
        this.strikeThroughPrice = textView6;
        this.vbpContainer = lXTextInfoIconWidget;
    }

    @NonNull
    public static LxPriceWidgetBinding bind(@NonNull View view) {
        int i14 = C16007R.id.activity_title;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C16007R.id.from_price_label;
            TextView textView2 = (TextView) C29071b.m86554a(view, i14);
            if (textView2 != null) {
                i14 = C16007R.id.include_tax_label;
                ComposeView composeView = (ComposeView) C29071b.m86554a(view, i14);
                if (composeView != null) {
                    i14 = C16007R.id.loyalty_points_message;
                    TextView textView3 = (TextView) C29071b.m86554a(view, i14);
                    if (textView3 != null) {
                        i14 = C16007R.id.price;
                        TextView textView4 = (TextView) C29071b.m86554a(view, i14);
                        if (textView4 != null) {
                            i14 = C16007R.id.price_disclaimer;
                            UDSMoreInfoTrigger uDSMoreInfoTrigger = (UDSMoreInfoTrigger) C29071b.m86554a(view, i14);
                            if (uDSMoreInfoTrigger != null) {
                                i14 = C16007R.id.price_per_ticket_type;
                                TextView textView5 = (TextView) C29071b.m86554a(view, i14);
                                if (textView5 != null) {
                                    i14 = C16007R.id.strike_through_price;
                                    TextView textView6 = (TextView) C29071b.m86554a(view, i14);
                                    if (textView6 != null) {
                                        i14 = C16007R.id.vbp_container;
                                        LXTextInfoIconWidget lXTextInfoIconWidget = (LXTextInfoIconWidget) C29071b.m86554a(view, i14);
                                        if (lXTextInfoIconWidget != null) {
                                            return new LxPriceWidgetBinding((LinearLayout) view, textView, textView2, composeView, textView3, textView4, uDSMoreInfoTrigger, textView5, textView6, lXTextInfoIconWidget);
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
    public static LxPriceWidgetBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LxPriceWidgetBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C16007R.layout.lx_price_widget, viewGroup, false);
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
