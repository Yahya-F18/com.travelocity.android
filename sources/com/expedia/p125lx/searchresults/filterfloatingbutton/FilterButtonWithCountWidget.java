package com.expedia.p125lx.searchresults.filterfloatingbutton;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.expedia.android.design.component.UDSButton;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.p125lx.C16007R;
import jr3.C37921a;

/* loaded from: classes6.dex */
public class FilterButtonWithCountWidget extends LinearLayout {
    UDSButton sortFilterUdsButton;

    public FilterButtonWithCountWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOrientation(1);
        View.inflate(context, C16007R.layout.widget_filter_button_with_count, this);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.sortFilterUdsButton = (UDSButton) findViewById(C16007R.id.sort_filter_uds_button);
    }

    public void showNumberOfFilters(int i14) {
        boolean z14 = i14 > 0;
        if (z14) {
            this.sortFilterUdsButton.setBadgeText(String.valueOf(i14));
            this.sortFilterUdsButton.showIconDrawable(false);
        } else {
            this.sortFilterUdsButton.setBadgeText("");
            this.sortFilterUdsButton.showIconDrawable(true);
        }
        StringBuilder sb4 = new StringBuilder();
        if (z14) {
            sb4.append(C37921a.m113653e(getContext().getResources().getQuantityString(C10001R.plurals.number_filters_announcement_text_TEMPLATE, i14)).m113661k("number", i14).m113657b().toString());
            sb4.append(". ");
        }
        sb4.append(this.sortFilterUdsButton.getText());
        this.sortFilterUdsButton.setContentDescription(sb4.toString());
    }
}
