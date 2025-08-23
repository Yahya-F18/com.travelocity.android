package dk0;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.p063eg.android.p064ui.components.C8877R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.InterfaceC29070a;

/* compiled from: UdsSelectBinding.java */
/* renamed from: dk0.f */
/* loaded from: classes17.dex */
public final class C22226f implements InterfaceC29070a {

    /* renamed from: a */
    @NonNull
    public final LinearLayout f76824a;

    /* renamed from: b */
    @NonNull
    public final ConstraintLayout f76825b;

    /* renamed from: c */
    @NonNull
    public final Guideline f76826c;

    /* renamed from: d */
    @NonNull
    public final Guideline f76827d;

    /* renamed from: e */
    @NonNull
    public final ImageView f76828e;

    /* renamed from: f */
    @NonNull
    public final TextView f76829f;

    /* renamed from: g */
    @NonNull
    public final TextView f76830g;

    /* renamed from: h */
    @NonNull
    public final ImageView f76831h;

    /* renamed from: i */
    @NonNull
    public final TextView f76832i;

    /* renamed from: j */
    @NonNull
    public final TextView f76833j;

    public C22226f(@NonNull LinearLayout linearLayout, @NonNull ConstraintLayout constraintLayout, @NonNull Guideline guideline, @NonNull Guideline guideline2, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ImageView imageView2, @NonNull TextView textView3, @NonNull TextView textView4) {
        this.f76824a = linearLayout;
        this.f76825b = constraintLayout;
        this.f76826c = guideline;
        this.f76827d = guideline2;
        this.f76828e = imageView;
        this.f76829f = textView;
        this.f76830g = textView2;
        this.f76831h = imageView2;
        this.f76832i = textView3;
        this.f76833j = textView4;
    }

    @NonNull
    /* renamed from: a */
    public static C22226f m65071a(@NonNull View view) {
        int i14 = C8877R.id.container;
        ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i14);
        if (constraintLayout != null) {
            i14 = C8877R.id.guideline_bottom;
            Guideline guideline = (Guideline) view.findViewById(i14);
            if (guideline != null) {
                i14 = C8877R.id.guideline_top;
                Guideline guideline2 = (Guideline) view.findViewById(i14);
                if (guideline2 != null) {
                    i14 = C8877R.id.right_drawable;
                    ImageView imageView = (ImageView) view.findViewById(i14);
                    if (imageView != null) {
                        i14 = C8877R.id.udsErrorLabel;
                        TextView textView = (TextView) view.findViewById(i14);
                        if (textView != null) {
                            i14 = C8877R.id.udsInputFieldLabel;
                            TextView textView2 = (TextView) view.findViewById(i14);
                            if (textView2 != null) {
                                i14 = C8877R.id.udsInputFieldLeftDrawable;
                                ImageView imageView2 = (ImageView) view.findViewById(i14);
                                if (imageView2 != null) {
                                    i14 = C8877R.id.udsSelectPlaceholder;
                                    TextView textView3 = (TextView) view.findViewById(i14);
                                    if (textView3 != null) {
                                        i14 = C8877R.id.udsSelectValue;
                                        TextView textView4 = (TextView) view.findViewById(i14);
                                        if (textView4 != null) {
                                            return new C22226f((LinearLayout) view, constraintLayout, guideline, guideline2, imageView, textView, textView2, imageView2, textView3, textView4);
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
    /* renamed from: c */
    public static C22226f m65072c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C8877R.layout.uds_select, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return m65071a(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f76824a;
    }
}
