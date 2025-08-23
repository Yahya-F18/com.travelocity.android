package ib3;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.views.EGDSTextView;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* compiled from: EgdsTextInputBinding.java */
/* renamed from: ib3.i */
/* loaded from: classes7.dex */
public final class C34004i implements InterfaceC29070a {

    /* renamed from: a */
    @NonNull
    public final View f129015a;

    /* renamed from: b */
    @NonNull
    public final AppCompatEditText f129016b;

    /* renamed from: c */
    @NonNull
    public final ConstraintLayout f129017c;

    /* renamed from: d */
    @NonNull
    public final EGDSTextView f129018d;

    /* renamed from: e */
    @NonNull
    public final EGDSTextView f129019e;

    /* renamed from: f */
    @NonNull
    public final Guideline f129020f;

    /* renamed from: g */
    @NonNull
    public final Guideline f129021g;

    /* renamed from: h */
    @NonNull
    public final EGDSTextView f129022h;

    /* renamed from: i */
    @NonNull
    public final Barrier f129023i;

    /* renamed from: j */
    @NonNull
    public final ComposeView f129024j;

    /* renamed from: k */
    @NonNull
    public final ImageView f129025k;

    /* renamed from: l */
    @NonNull
    public final ImageView f129026l;

    /* renamed from: m */
    @NonNull
    public final ImageView f129027m;

    public C34004i(@NonNull View view, @NonNull AppCompatEditText appCompatEditText, @NonNull ConstraintLayout constraintLayout, @NonNull EGDSTextView eGDSTextView, @NonNull EGDSTextView eGDSTextView2, @NonNull Guideline guideline, @NonNull Guideline guideline2, @NonNull EGDSTextView eGDSTextView3, @NonNull Barrier barrier, @NonNull ComposeView composeView, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ImageView imageView3) {
        this.f129015a = view;
        this.f129016b = appCompatEditText;
        this.f129017c = constraintLayout;
        this.f129018d = eGDSTextView;
        this.f129019e = eGDSTextView2;
        this.f129020f = guideline;
        this.f129021g = guideline2;
        this.f129022h = eGDSTextView3;
        this.f129023i = barrier;
        this.f129024j = composeView;
        this.f129025k = imageView;
        this.f129026l = imageView2;
        this.f129027m = imageView3;
    }

    @NonNull
    /* renamed from: a */
    public static C34004i m101171a(@NonNull View view) {
        int i14 = C18376R.id.editText;
        AppCompatEditText appCompatEditText = (AppCompatEditText) C29071b.m86554a(view, i14);
        if (appCompatEditText != null) {
            i14 = C18376R.id.editTextContainer;
            ConstraintLayout constraintLayout = (ConstraintLayout) C29071b.m86554a(view, i14);
            if (constraintLayout != null) {
                i14 = C18376R.id.editTextLabel;
                EGDSTextView eGDSTextView = (EGDSTextView) C29071b.m86554a(view, i14);
                if (eGDSTextView != null) {
                    i14 = C18376R.id.errorLabel;
                    EGDSTextView eGDSTextView2 = (EGDSTextView) C29071b.m86554a(view, i14);
                    if (eGDSTextView2 != null) {
                        i14 = C18376R.id.guideline_bottom;
                        Guideline guideline = (Guideline) C29071b.m86554a(view, i14);
                        if (guideline != null) {
                            i14 = C18376R.id.guideline_top;
                            Guideline guideline2 = (Guideline) C29071b.m86554a(view, i14);
                            if (guideline2 != null) {
                                i14 = C18376R.id.inputInstructions;
                                EGDSTextView eGDSTextView3 = (EGDSTextView) C29071b.m86554a(view, i14);
                                if (eGDSTextView3 != null) {
                                    i14 = C18376R.id.rightBarrier;
                                    Barrier barrier = (Barrier) C29071b.m86554a(view, i14);
                                    if (barrier != null) {
                                        i14 = C18376R.id.selectList;
                                        ComposeView composeView = (ComposeView) C29071b.m86554a(view, i14);
                                        if (composeView != null) {
                                            i14 = C18376R.id.textInputLeftDrawable;
                                            ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
                                            if (imageView != null) {
                                                i14 = C18376R.id.textInputPaymentDrawable;
                                                ImageView imageView2 = (ImageView) C29071b.m86554a(view, i14);
                                                if (imageView2 != null) {
                                                    i14 = C18376R.id.textInputRightDrawable;
                                                    ImageView imageView3 = (ImageView) C29071b.m86554a(view, i14);
                                                    if (imageView3 != null) {
                                                        return new C34004i(view, appCompatEditText, constraintLayout, eGDSTextView, eGDSTextView2, guideline, guideline2, eGDSTextView3, barrier, composeView, imageView, imageView2, imageView3);
                                                    }
                                                }
                                            }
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
    public static C34004i m101172b(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C18376R.layout.egds_text_input, viewGroup);
        return m101171a(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.f129015a;
    }
}
