package ib3;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.Barrier;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.views.EGDSTextView;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.google.android.material.card.MaterialCardView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* compiled from: EgdsCheckboxBinding.java */
/* renamed from: ib3.b */
/* loaded from: classes7.dex */
public final class C33997b implements InterfaceC29070a {

    /* renamed from: a */
    @NonNull
    public final View f128981a;

    /* renamed from: b */
    @NonNull
    public final Space f128982b;

    /* renamed from: c */
    @NonNull
    public final MaterialCardView f128983c;

    /* renamed from: d */
    @NonNull
    public final AppCompatImageView f128984d;

    /* renamed from: e */
    @NonNull
    public final EGDSTextView f128985e;

    /* renamed from: f */
    @NonNull
    public final EGDSTextView f128986f;

    /* renamed from: g */
    @NonNull
    public final EGDSTextView f128987g;

    /* renamed from: h */
    @NonNull
    public final EGDSTextView f128988h;

    /* renamed from: i */
    @NonNull
    public final View f128989i;

    /* renamed from: j */
    @NonNull
    public final Barrier f128990j;

    /* renamed from: k */
    @NonNull
    public final Space f128991k;

    public C33997b(@NonNull View view, @NonNull Space space, @NonNull MaterialCardView materialCardView, @NonNull AppCompatImageView appCompatImageView, @NonNull EGDSTextView eGDSTextView, @NonNull EGDSTextView eGDSTextView2, @NonNull EGDSTextView eGDSTextView3, @NonNull EGDSTextView eGDSTextView4, @NonNull View view2, @NonNull Barrier barrier, @NonNull Space space2) {
        this.f128981a = view;
        this.f128982b = space;
        this.f128983c = materialCardView;
        this.f128984d = appCompatImageView;
        this.f128985e = eGDSTextView;
        this.f128986f = eGDSTextView2;
        this.f128987g = eGDSTextView3;
        this.f128988h = eGDSTextView4;
        this.f128989i = view2;
        this.f128990j = barrier;
        this.f128991k = space2;
    }

    @NonNull
    /* renamed from: a */
    public static C33997b m101156a(@NonNull View view) {
        View viewM86554a;
        int i14 = C18376R.id.bottomSpace;
        Space space = (Space) C29071b.m86554a(view, i14);
        if (space != null) {
            i14 = C18376R.id.checkboxBackground;
            MaterialCardView materialCardView = (MaterialCardView) C29071b.m86554a(view, i14);
            if (materialCardView != null) {
                i14 = C18376R.id.checkboxCheck;
                AppCompatImageView appCompatImageView = (AppCompatImageView) C29071b.m86554a(view, i14);
                if (appCompatImageView != null) {
                    i14 = C18376R.id.checkboxDescription;
                    EGDSTextView eGDSTextView = (EGDSTextView) C29071b.m86554a(view, i14);
                    if (eGDSTextView != null) {
                        i14 = C18376R.id.checkboxError;
                        EGDSTextView eGDSTextView2 = (EGDSTextView) C29071b.m86554a(view, i14);
                        if (eGDSTextView2 != null) {
                            i14 = C18376R.id.checkboxLabel;
                            EGDSTextView eGDSTextView3 = (EGDSTextView) C29071b.m86554a(view, i14);
                            if (eGDSTextView3 != null) {
                                i14 = C18376R.id.checkboxSuffix;
                                EGDSTextView eGDSTextView4 = (EGDSTextView) C29071b.m86554a(view, i14);
                                if (eGDSTextView4 != null && (viewM86554a = C29071b.m86554a(view, (i14 = C18376R.id.checkboxTouchTarget))) != null) {
                                    i14 = C18376R.id.labelBarrier;
                                    Barrier barrier = (Barrier) C29071b.m86554a(view, i14);
                                    if (barrier != null) {
                                        i14 = C18376R.id.labelSpace;
                                        Space space2 = (Space) C29071b.m86554a(view, i14);
                                        if (space2 != null) {
                                            return new C33997b(view, space, materialCardView, appCompatImageView, eGDSTextView, eGDSTextView2, eGDSTextView3, eGDSTextView4, viewM86554a, barrier, space2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    /* renamed from: b */
    public static C33997b m101157b(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C18376R.layout.egds_checkbox, viewGroup);
        return m101156a(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.f128981a;
    }
}
