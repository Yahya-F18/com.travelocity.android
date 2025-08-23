package ib3;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.views.EGDSTextView;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* compiled from: EgdsLinkBinding.java */
/* renamed from: ib3.e */
/* loaded from: classes7.dex */
public final class C34000e implements InterfaceC29070a {

    /* renamed from: a */
    @NonNull
    public final View f128999a;

    /* renamed from: b */
    @NonNull
    public final AppCompatImageView f129000b;

    /* renamed from: c */
    @NonNull
    public final EGDSTextView f129001c;

    /* renamed from: d */
    @NonNull
    public final AppCompatImageView f129002d;

    public C34000e(@NonNull View view, @NonNull AppCompatImageView appCompatImageView, @NonNull EGDSTextView eGDSTextView, @NonNull AppCompatImageView appCompatImageView2) {
        this.f128999a = view;
        this.f129000b = appCompatImageView;
        this.f129001c = eGDSTextView;
        this.f129002d = appCompatImageView2;
    }

    @NonNull
    /* renamed from: a */
    public static C34000e m101162a(@NonNull View view) {
        int i14 = C18376R.id.egdsLinkLeadingIcon;
        AppCompatImageView appCompatImageView = (AppCompatImageView) C29071b.m86554a(view, i14);
        if (appCompatImageView != null) {
            i14 = C18376R.id.egdsLinkText;
            EGDSTextView eGDSTextView = (EGDSTextView) C29071b.m86554a(view, i14);
            if (eGDSTextView != null) {
                i14 = C18376R.id.egdsLinkTrailingIcon;
                AppCompatImageView appCompatImageView2 = (AppCompatImageView) C29071b.m86554a(view, i14);
                if (appCompatImageView2 != null) {
                    return new C34000e(view, appCompatImageView, eGDSTextView, appCompatImageView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    /* renamed from: b */
    public static C34000e m101163b(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C18376R.layout.egds_link, viewGroup);
        return m101162a(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.f128999a;
    }
}
