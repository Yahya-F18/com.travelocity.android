package com.expedia.hotels.search.widgets;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.expedia.hotels.C15181R;
import p005a3.C0149a;

/* loaded from: classes5.dex */
public abstract class BaseAgeSpinnerAdapter extends BaseAdapter {
    public abstract View createViewFromResource(int i14, View view, ViewGroup viewGroup, int i15);

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i14, View view, ViewGroup viewGroup) {
        return createViewFromResource(i14, view, viewGroup, C15181R.layout.traveler_spinner_dropdown);
    }

    @Override // android.widget.Adapter
    public View getView(int i14, View view, ViewGroup viewGroup) {
        View viewCreateViewFromResource = createViewFromResource(i14, view, viewGroup, C15181R.layout.age_spinner_item);
        Drawable drawableMutate = C0149a.getDrawable(viewGroup.getContext(), C15181R.drawable.search_form_traveler_picker_person).mutate();
        drawableMutate.setColorFilter(new PorterDuffColorFilter(C0149a.getColor(viewGroup.getContext(), C15181R.color.search_dialog_icon_color), PorterDuff.Mode.SRC_IN));
        ((TextView) viewCreateViewFromResource).setCompoundDrawablesRelativeWithIntrinsicBounds(drawableMutate, (Drawable) null, (Drawable) null, (Drawable) null);
        return viewCreateViewFromResource;
    }
}
