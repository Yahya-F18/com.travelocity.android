package p172d8;

import android.graphics.Matrix;
import android.view.View;
import androidx.annotation.NonNull;

/* compiled from: ViewUtilsApi29.java */
/* renamed from: d8.u */
/* loaded from: classes12.dex */
public class C21354u extends C21353t {
    @Override // androidx.transition.C4810i
    /* renamed from: b */
    public float mo23051b(@NonNull View view) {
        return view.getTransitionAlpha();
    }

    @Override // androidx.transition.C4810i
    /* renamed from: d */
    public void mo23053d(@NonNull View view, int i14, int i15, int i16, int i17) {
        view.setLeftTopRightBottom(i14, i15, i16, i17);
    }

    @Override // androidx.transition.C4810i
    /* renamed from: e */
    public void mo23054e(@NonNull View view, float f14) {
        view.setTransitionAlpha(f14);
    }

    @Override // androidx.transition.C4810i
    /* renamed from: f */
    public void mo23055f(@NonNull View view, int i14) {
        view.setTransitionVisibility(i14);
    }

    @Override // androidx.transition.C4810i
    /* renamed from: g */
    public void mo23056g(@NonNull View view, @NonNull Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // androidx.transition.C4810i
    /* renamed from: h */
    public void mo23057h(@NonNull View view, @NonNull Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
