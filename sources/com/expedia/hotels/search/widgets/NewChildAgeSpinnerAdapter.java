package com.expedia.hotels.search.widgets;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.expedia.bookings.utils.StrUtils;
import com.expedia.hotels.C15181R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.input.UDSFormField;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NewChildAgeSpinnerAdapter.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\"\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J,\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\rH\u0014J\b\u0010\u0013\u001a\u00020\rH\u0016J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000bH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/hotels/search/widgets/NewChildAgeSpinnerAdapter;", "Lcom/expedia/hotels/search/widgets/BaseAgeSpinnerAdapter;", "childLabel", "", "header", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getChildLabel", "()Ljava/lang/String;", "getHeader", "getView", "Landroid/view/View;", "position", "", "convertView", LocalState.JSON_PROPERTY_PARENT, "Landroid/view/ViewGroup;", "createViewFromResource", "resource", "getCount", "getItem", "", "getItemId", "", "setFormFieldContainerClickListener", "", "formField", "Lcom/eg/android/ui/components/input/UDSFormField;", "spinner", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public class NewChildAgeSpinnerAdapter extends BaseAgeSpinnerAdapter {
    public static final int $stable = 0;

    @NotNull
    private final String childLabel;

    @NotNull
    private final String header;

    public NewChildAgeSpinnerAdapter(@NotNull String childLabel, @NotNull String header) {
        Intrinsics.checkNotNullParameter(childLabel, "childLabel");
        Intrinsics.checkNotNullParameter(header, "header");
        this.childLabel = childLabel;
        this.header = header;
    }

    private final void setFormFieldContainerClickListener(UDSFormField formField, final View spinner) {
        formField.setFormFieldClickListener(new View.OnClickListener() { // from class: com.expedia.hotels.search.widgets.NewChildAgeSpinnerAdapter.setFormFieldContainerClickListener.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v14) {
                spinner.performClick();
            }
        });
    }

    @Override // com.expedia.hotels.search.widgets.BaseAgeSpinnerAdapter
    @NotNull
    public View createViewFromResource(int position, View convertView, ViewGroup parent, int resource) {
        Context context;
        Resources resources = null;
        if (convertView == null) {
            convertView = LayoutInflater.from(parent != null ? parent.getContext() : null).inflate(resource, parent, false);
        }
        Intrinsics.m123813h(convertView, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) convertView;
        StrUtils strUtils = StrUtils.INSTANCE;
        if (parent != null && (context = parent.getContext()) != null) {
            resources = context.getResources();
        }
        textView.setText(strUtils.getNewTravelerPickerChildAgeText(resources, position));
        return convertView;
    }

    @NotNull
    public final String getChildLabel() {
        return this.childLabel;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return 19;
    }

    @NotNull
    public final String getHeader() {
        return this.header;
    }

    @Override // android.widget.Adapter
    @NotNull
    public Object getItem(int position) {
        return Integer.valueOf(position);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // com.expedia.hotels.search.widgets.BaseAgeSpinnerAdapter, android.widget.Adapter
    @NotNull
    public View getView(int position, View convertView, @NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        UDSFormField uDSFormField = (UDSFormField) convertView;
        if (uDSFormField == null) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(C15181R.layout.new_age_spinner_item, parent, false);
            Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.eg.android.ui.components.input.UDSFormField");
            uDSFormField = (UDSFormField) viewInflate;
        }
        uDSFormField.setFieldLabel(this.childLabel);
        uDSFormField.setEnabled(true);
        uDSFormField.setText(StrUtils.INSTANCE.getNewTravelerPickerChildAgeText(parent.getContext().getResources(), position));
        setFormFieldContainerClickListener(uDSFormField, parent);
        return uDSFormField;
    }
}
