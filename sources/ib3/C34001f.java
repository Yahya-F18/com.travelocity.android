package ib3;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* compiled from: EgdsLoadingSpinnerBinding.java */
/* renamed from: ib3.f */
/* loaded from: classes7.dex */
public final class C34001f implements InterfaceC29070a {

    /* renamed from: a */
    @NonNull
    public final View f129003a;

    /* renamed from: b */
    @NonNull
    public final ProgressBar f129004b;

    /* renamed from: c */
    @NonNull
    public final FrameLayout f129005c;

    public C34001f(@NonNull View view, @NonNull ProgressBar progressBar, @NonNull FrameLayout frameLayout) {
        this.f129003a = view;
        this.f129004b = progressBar;
        this.f129005c = frameLayout;
    }

    @NonNull
    /* renamed from: a */
    public static C34001f m101164a(@NonNull View view) {
        int i14 = C18376R.id.loadingSpinner;
        ProgressBar progressBar = (ProgressBar) C29071b.m86554a(view, i14);
        if (progressBar != null) {
            i14 = C18376R.id.loadingSpinnerContainer;
            FrameLayout frameLayout = (FrameLayout) C29071b.m86554a(view, i14);
            if (frameLayout != null) {
                return new C34001f(view, progressBar, frameLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    /* renamed from: b */
    public static C34001f m101165b(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C18376R.layout.egds_loading_spinner, viewGroup);
        return m101164a(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.f129003a;
    }
}
