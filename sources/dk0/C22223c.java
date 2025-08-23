package dk0;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.p063eg.android.p064ui.components.C8877R;
import com.p063eg.android.p064ui.components.TextView;
import com.p063eg.android.p064ui.helpers.EGDSSliderHelper;
import p264g8.InterfaceC29070a;

/* compiled from: EgdsSliderBinding.java */
/* renamed from: dk0.c */
/* loaded from: classes17.dex */
public final class C22223c implements InterfaceC29070a {

    /* renamed from: a */
    @NonNull
    public final LinearLayout f76805a;

    /* renamed from: b */
    @NonNull
    public final TextView f76806b;

    /* renamed from: c */
    @NonNull
    public final TextView f76807c;

    /* renamed from: d */
    @NonNull
    public final EGDSSliderHelper f76808d;

    /* renamed from: e */
    @NonNull
    public final LinearLayout f76809e;

    public C22223c(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull EGDSSliderHelper eGDSSliderHelper, @NonNull LinearLayout linearLayout2) {
        this.f76805a = linearLayout;
        this.f76806b = textView;
        this.f76807c = textView2;
        this.f76808d = eGDSSliderHelper;
        this.f76809e = linearLayout2;
    }

    @NonNull
    /* renamed from: a */
    public static C22223c m65063a(@NonNull View view) {
        int i14 = C8877R.id.maxValueLabel;
        TextView textView = (TextView) view.findViewById(i14);
        if (textView != null) {
            i14 = C8877R.id.minValueLabel;
            TextView textView2 = (TextView) view.findViewById(i14);
            if (textView2 != null) {
                i14 = C8877R.id.seekbar;
                EGDSSliderHelper eGDSSliderHelper = (EGDSSliderHelper) view.findViewById(i14);
                if (eGDSSliderHelper != null) {
                    LinearLayout linearLayout = (LinearLayout) view;
                    return new C22223c(linearLayout, textView, textView2, eGDSSliderHelper, linearLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    /* renamed from: c */
    public static C22223c m65064c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C8877R.layout.egds_slider, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return m65063a(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f76805a;
    }
}
