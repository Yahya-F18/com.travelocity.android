package ib3;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.views.EGDSTextView;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* compiled from: EgdsCheckboxGroupBinding.java */
/* renamed from: ib3.c */
/* loaded from: classes7.dex */
public final class C33998c implements InterfaceC29070a {

    /* renamed from: a */
    @NonNull
    public final View f128992a;

    /* renamed from: b */
    @NonNull
    public final LinearLayout f128993b;

    /* renamed from: c */
    @NonNull
    public final EGDSTextView f128994c;

    /* renamed from: d */
    @NonNull
    public final EGDSTextView f128995d;

    public C33998c(@NonNull View view, @NonNull LinearLayout linearLayout, @NonNull EGDSTextView eGDSTextView, @NonNull EGDSTextView eGDSTextView2) {
        this.f128992a = view;
        this.f128993b = linearLayout;
        this.f128994c = eGDSTextView;
        this.f128995d = eGDSTextView2;
    }

    @NonNull
    /* renamed from: a */
    public static C33998c m101158a(@NonNull View view) {
        int i14 = C18376R.id.checkboxGroupContainer;
        LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
        if (linearLayout != null) {
            i14 = C18376R.id.checkboxGroupError;
            EGDSTextView eGDSTextView = (EGDSTextView) C29071b.m86554a(view, i14);
            if (eGDSTextView != null) {
                i14 = C18376R.id.checkboxGroupHeader;
                EGDSTextView eGDSTextView2 = (EGDSTextView) C29071b.m86554a(view, i14);
                if (eGDSTextView2 != null) {
                    return new C33998c(view, linearLayout, eGDSTextView, eGDSTextView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    /* renamed from: b */
    public static C33998c m101159b(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C18376R.layout.egds_checkbox_group, viewGroup);
        return m101158a(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.f128992a;
    }
}
