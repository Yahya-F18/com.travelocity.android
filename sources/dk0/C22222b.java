package dk0;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.p063eg.android.p064ui.components.C8877R;
import com.p063eg.android.p064ui.components.skeleton.SkeletonView;
import p264g8.InterfaceC29070a;

/* compiled from: EgdsSkeletonBinding.java */
/* renamed from: dk0.b */
/* loaded from: classes17.dex */
public final class C22222b implements InterfaceC29070a {

    /* renamed from: a */
    @NonNull
    public final ConstraintLayout f76800a;

    /* renamed from: b */
    @NonNull
    public final SkeletonView f76801b;

    /* renamed from: c */
    @NonNull
    public final SkeletonView f76802c;

    /* renamed from: d */
    @NonNull
    public final SkeletonView f76803d;

    /* renamed from: e */
    @NonNull
    public final SkeletonView f76804e;

    public C22222b(@NonNull ConstraintLayout constraintLayout, @NonNull SkeletonView skeletonView, @NonNull SkeletonView skeletonView2, @NonNull SkeletonView skeletonView3, @NonNull SkeletonView skeletonView4) {
        this.f76800a = constraintLayout;
        this.f76801b = skeletonView;
        this.f76802c = skeletonView2;
        this.f76803d = skeletonView3;
        this.f76804e = skeletonView4;
    }

    @NonNull
    /* renamed from: a */
    public static C22222b m65060a(@NonNull View view) {
        int i14 = C8877R.id.skeleton_image_rounded;
        SkeletonView skeletonView = (SkeletonView) view.findViewById(i14);
        if (skeletonView != null) {
            i14 = C8877R.id.skeleton_image_square;
            SkeletonView skeletonView2 = (SkeletonView) view.findViewById(i14);
            if (skeletonView2 != null) {
                i14 = C8877R.id.skeleton_text_primary;
                SkeletonView skeletonView3 = (SkeletonView) view.findViewById(i14);
                if (skeletonView3 != null) {
                    i14 = C8877R.id.skeleton_text_secondary;
                    SkeletonView skeletonView4 = (SkeletonView) view.findViewById(i14);
                    if (skeletonView4 != null) {
                        return new C22222b((ConstraintLayout) view, skeletonView, skeletonView2, skeletonView3, skeletonView4);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    /* renamed from: c */
    public static C22222b m65061c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C8877R.layout.egds_skeleton, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return m65060a(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f76800a;
    }
}
