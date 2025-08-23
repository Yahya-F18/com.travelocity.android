package ib3;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.views.EGDSTextView;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* compiled from: EgdsErrorSummaryBinding.java */
/* renamed from: ib3.d */
/* loaded from: classes7.dex */
public final class C33999d implements InterfaceC29070a {

    /* renamed from: a */
    @NonNull
    public final View f128996a;

    /* renamed from: b */
    @NonNull
    public final EGDSTextView f128997b;

    /* renamed from: c */
    @NonNull
    public final EGDSTextView f128998c;

    public C33999d(@NonNull View view, @NonNull EGDSTextView eGDSTextView, @NonNull EGDSTextView eGDSTextView2) {
        this.f128996a = view;
        this.f128997b = eGDSTextView;
        this.f128998c = eGDSTextView2;
    }

    @NonNull
    /* renamed from: a */
    public static C33999d m101160a(@NonNull View view) {
        int i14 = C18376R.id.errorSummaryDescription;
        EGDSTextView eGDSTextView = (EGDSTextView) C29071b.m86554a(view, i14);
        if (eGDSTextView != null) {
            i14 = C18376R.id.errorSummaryHeading;
            EGDSTextView eGDSTextView2 = (EGDSTextView) C29071b.m86554a(view, i14);
            if (eGDSTextView2 != null) {
                return new C33999d(view, eGDSTextView, eGDSTextView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    /* renamed from: b */
    public static C33999d m101161b(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C18376R.layout.egds_error_summary, viewGroup);
        return m101160a(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.f128996a;
    }
}
