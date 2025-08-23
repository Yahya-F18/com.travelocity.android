package dk0;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.p063eg.android.p064ui.components.C8877R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.InterfaceC29070a;

/* compiled from: UdsFormFieldBinding.java */
/* renamed from: dk0.e */
/* loaded from: classes17.dex */
public final class C22225e implements InterfaceC29070a {

    /* renamed from: a */
    @NonNull
    public final LinearLayout f76815a;

    /* renamed from: b */
    @NonNull
    public final ConstraintLayout f76816b;

    /* renamed from: c */
    @NonNull
    public final Guideline f76817c;

    /* renamed from: d */
    @NonNull
    public final Guideline f76818d;

    /* renamed from: e */
    @NonNull
    public final TextView f76819e;

    /* renamed from: f */
    @NonNull
    public final EditText f76820f;

    /* renamed from: g */
    @NonNull
    public final ImageView f76821g;

    /* renamed from: h */
    @NonNull
    public final TextView f76822h;

    /* renamed from: i */
    @NonNull
    public final ImageView f76823i;

    public C22225e(@NonNull LinearLayout linearLayout, @NonNull ConstraintLayout constraintLayout, @NonNull Guideline guideline, @NonNull Guideline guideline2, @NonNull TextView textView, @NonNull EditText editText, @NonNull ImageView imageView, @NonNull TextView textView2, @NonNull ImageView imageView2) {
        this.f76815a = linearLayout;
        this.f76816b = constraintLayout;
        this.f76817c = guideline;
        this.f76818d = guideline2;
        this.f76819e = textView;
        this.f76820f = editText;
        this.f76821g = imageView;
        this.f76822h = textView2;
        this.f76823i = imageView2;
    }

    @NonNull
    /* renamed from: a */
    public static C22225e m65068a(@NonNull View view) {
        int i14 = C8877R.id.container;
        ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i14);
        if (constraintLayout != null) {
            i14 = C8877R.id.guideline_bottom;
            Guideline guideline = (Guideline) view.findViewById(i14);
            if (guideline != null) {
                i14 = C8877R.id.guideline_top;
                Guideline guideline2 = (Guideline) view.findViewById(i14);
                if (guideline2 != null) {
                    i14 = C8877R.id.udsErrorLabel;
                    TextView textView = (TextView) view.findViewById(i14);
                    if (textView != null) {
                        i14 = C8877R.id.udsFormFieldEditText;
                        EditText editText = (EditText) view.findViewById(i14);
                        if (editText != null) {
                            i14 = C8877R.id.udsFormFieldRightDrawable;
                            ImageView imageView = (ImageView) view.findViewById(i14);
                            if (imageView != null) {
                                i14 = C8877R.id.udsInputFieldLabel;
                                TextView textView2 = (TextView) view.findViewById(i14);
                                if (textView2 != null) {
                                    i14 = C8877R.id.udsInputFieldLeftDrawable;
                                    ImageView imageView2 = (ImageView) view.findViewById(i14);
                                    if (imageView2 != null) {
                                        return new C22225e((LinearLayout) view, constraintLayout, guideline, guideline2, textView, editText, imageView, textView2, imageView2);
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
    /* renamed from: c */
    public static C22225e m65069c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C8877R.layout.uds_form_field, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return m65068a(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f76815a;
    }
}
