package com.expedia.android.design.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.expedia.android.design.C9671R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class UdsCheckboxBinding implements InterfaceC29070a {

    @NonNull
    public final AppCompatCheckBox checkbox;

    @NonNull
    public final TextView checkboxLabel;

    @NonNull
    public final TextView descriptionLabel;

    @NonNull
    public final TextView errorLabel;

    @NonNull
    public final TextView priceLabel;

    @NonNull
    private final View rootView;

    private UdsCheckboxBinding(@NonNull View view, @NonNull AppCompatCheckBox appCompatCheckBox, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4) {
        this.rootView = view;
        this.checkbox = appCompatCheckBox;
        this.checkboxLabel = textView;
        this.descriptionLabel = textView2;
        this.errorLabel = textView3;
        this.priceLabel = textView4;
    }

    @NonNull
    public static UdsCheckboxBinding bind(@NonNull View view) {
        int i14 = C9671R.id.checkbox;
        AppCompatCheckBox appCompatCheckBox = (AppCompatCheckBox) C29071b.m86554a(view, i14);
        if (appCompatCheckBox != null) {
            i14 = C9671R.id.checkbox_Label;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                i14 = C9671R.id.description_label;
                TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                if (textView2 != null) {
                    i14 = C9671R.id.error_label;
                    TextView textView3 = (TextView) C29071b.m86554a(view, i14);
                    if (textView3 != null) {
                        i14 = C9671R.id.price_Label;
                        TextView textView4 = (TextView) C29071b.m86554a(view, i14);
                        if (textView4 != null) {
                            return new UdsCheckboxBinding(view, appCompatCheckBox, textView, textView2, textView3, textView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static UdsCheckboxBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C9671R.layout.uds_checkbox, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
