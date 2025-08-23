package ib3;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.views.EGDSTextView;
import com.expediagroup.egds.components.core.views.Scrim;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* compiled from: EgdsButtonBinding.java */
/* renamed from: ib3.a */
/* loaded from: classes7.dex */
public final class C33996a implements InterfaceC29070a {

    /* renamed from: a */
    @NonNull
    public final View f128975a;

    /* renamed from: b */
    @NonNull
    public final FrameLayout f128976b;

    /* renamed from: c */
    @NonNull
    public final AppCompatImageView f128977c;

    /* renamed from: d */
    @NonNull
    public final AppCompatImageView f128978d;

    /* renamed from: e */
    @NonNull
    public final EGDSTextView f128979e;

    /* renamed from: f */
    @NonNull
    public final Scrim f128980f;

    public C33996a(@NonNull View view, @NonNull FrameLayout frameLayout, @NonNull AppCompatImageView appCompatImageView, @NonNull AppCompatImageView appCompatImageView2, @NonNull EGDSTextView eGDSTextView, @NonNull Scrim scrim) {
        this.f128975a = view;
        this.f128976b = frameLayout;
        this.f128977c = appCompatImageView;
        this.f128978d = appCompatImageView2;
        this.f128979e = eGDSTextView;
        this.f128980f = scrim;
    }

    @NonNull
    /* renamed from: a */
    public static C33996a m101154a(@NonNull View view) {
        int i14 = C18376R.id.egdsButtonContainer;
        FrameLayout frameLayout = (FrameLayout) C29071b.m86554a(view, i14);
        if (frameLayout != null) {
            i14 = C18376R.id.egdsButtonIconLeading;
            AppCompatImageView appCompatImageView = (AppCompatImageView) C29071b.m86554a(view, i14);
            if (appCompatImageView != null) {
                i14 = C18376R.id.egdsButtonIconTrailing;
                AppCompatImageView appCompatImageView2 = (AppCompatImageView) C29071b.m86554a(view, i14);
                if (appCompatImageView2 != null) {
                    i14 = C18376R.id.egdsButtonLabel;
                    EGDSTextView eGDSTextView = (EGDSTextView) C29071b.m86554a(view, i14);
                    if (eGDSTextView != null) {
                        i14 = C18376R.id.egdsButtonScrim;
                        Scrim scrim = (Scrim) C29071b.m86554a(view, i14);
                        if (scrim != null) {
                            return new C33996a(view, frameLayout, appCompatImageView, appCompatImageView2, eGDSTextView, scrim);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    /* renamed from: b */
    public static C33996a m101155b(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C18376R.layout.egds_button, viewGroup);
        return m101154a(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.f128975a;
    }
}
