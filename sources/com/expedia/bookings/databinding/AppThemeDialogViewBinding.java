package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSRadioButton;
import com.expedia.bookings.C9869R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class AppThemeDialogViewBinding implements InterfaceC29070a {

    @NonNull
    public final UDSRadioButton autoTheme;

    @NonNull
    public final UDSRadioButton darkTheme;

    @NonNull
    public final UDSRadioButton lightTheme;

    @NonNull
    private final RadioGroup rootView;

    private AppThemeDialogViewBinding(@NonNull RadioGroup radioGroup, @NonNull UDSRadioButton uDSRadioButton, @NonNull UDSRadioButton uDSRadioButton2, @NonNull UDSRadioButton uDSRadioButton3) {
        this.rootView = radioGroup;
        this.autoTheme = uDSRadioButton;
        this.darkTheme = uDSRadioButton2;
        this.lightTheme = uDSRadioButton3;
    }

    @NonNull
    public static AppThemeDialogViewBinding bind(@NonNull View view) {
        int i14 = C9869R.id.auto_theme;
        UDSRadioButton uDSRadioButton = (UDSRadioButton) C29071b.m86554a(view, i14);
        if (uDSRadioButton != null) {
            i14 = C9869R.id.dark_theme;
            UDSRadioButton uDSRadioButton2 = (UDSRadioButton) C29071b.m86554a(view, i14);
            if (uDSRadioButton2 != null) {
                i14 = C9869R.id.light_theme;
                UDSRadioButton uDSRadioButton3 = (UDSRadioButton) C29071b.m86554a(view, i14);
                if (uDSRadioButton3 != null) {
                    return new AppThemeDialogViewBinding((RadioGroup) view, uDSRadioButton, uDSRadioButton2, uDSRadioButton3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static AppThemeDialogViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AppThemeDialogViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.app_theme_dialog_view, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public RadioGroup getRoot() {
        return this.rootView;
    }
}
