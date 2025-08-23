package ib3;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.annotation.NonNull;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.views.EGDSRadioButton;
import com.expediagroup.egds.components.core.views.EGDSTextView;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* compiled from: EgdsRadioButtonViewBinding.java */
/* renamed from: ib3.g */
/* loaded from: classes7.dex */
public final class C34002g implements InterfaceC29070a {

    /* renamed from: a */
    @NonNull
    public final View f129006a;

    /* renamed from: b */
    @NonNull
    public final EGDSRadioButton f129007b;

    /* renamed from: c */
    @NonNull
    public final EGDSTextView f129008c;

    /* renamed from: d */
    @NonNull
    public final EGDSTextView f129009d;

    /* renamed from: e */
    @NonNull
    public final Space f129010e;

    /* renamed from: f */
    @NonNull
    public final EGDSTextView f129011f;

    /* renamed from: g */
    @NonNull
    public final View f129012g;

    public C34002g(@NonNull View view, @NonNull EGDSRadioButton eGDSRadioButton, @NonNull EGDSTextView eGDSTextView, @NonNull EGDSTextView eGDSTextView2, @NonNull Space space, @NonNull EGDSTextView eGDSTextView3, @NonNull View view2) {
        this.f129006a = view;
        this.f129007b = eGDSRadioButton;
        this.f129008c = eGDSTextView;
        this.f129009d = eGDSTextView2;
        this.f129010e = space;
        this.f129011f = eGDSTextView3;
        this.f129012g = view2;
    }

    @NonNull
    /* renamed from: a */
    public static C34002g m101166a(@NonNull View view) {
        View viewM86554a;
        int i14 = C18376R.id.radio_button;
        EGDSRadioButton eGDSRadioButton = (EGDSRadioButton) C29071b.m86554a(view, i14);
        if (eGDSRadioButton != null) {
            i14 = C18376R.id.radio_button_description;
            EGDSTextView eGDSTextView = (EGDSTextView) C29071b.m86554a(view, i14);
            if (eGDSTextView != null) {
                i14 = C18376R.id.radio_button_label;
                EGDSTextView eGDSTextView2 = (EGDSTextView) C29071b.m86554a(view, i14);
                if (eGDSTextView2 != null) {
                    i14 = C18376R.id.radio_button_space;
                    Space space = (Space) C29071b.m86554a(view, i14);
                    if (space != null) {
                        i14 = C18376R.id.radio_button_suffix;
                        EGDSTextView eGDSTextView3 = (EGDSTextView) C29071b.m86554a(view, i14);
                        if (eGDSTextView3 != null && (viewM86554a = C29071b.m86554a(view, (i14 = C18376R.id.radio_button_touch_target))) != null) {
                            return new C34002g(view, eGDSRadioButton, eGDSTextView, eGDSTextView2, space, eGDSTextView3, viewM86554a);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    /* renamed from: b */
    public static C34002g m101167b(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C18376R.layout.egds_radio_button_view, viewGroup);
        return m101166a(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.f129006a;
    }
}
