package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.C18818R;
import com.google.android.material.transformation.FabTransformationBehavior;
import hl3.C32376h;
import hl3.C32378j;
import java.util.HashMap;
import java.util.Map;
import p423m3.C46023c1;

@Deprecated
/* loaded from: classes10.dex */
public class FabTransformationSheetBehavior extends FabTransformationBehavior {

    /* renamed from: i */
    public Map<View, Integer> f63220i;

    public FabTransformationSheetBehavior() {
    }

    @Override // com.google.android.material.transformation.FabTransformationBehavior
    @NonNull
    /* renamed from: A */
    public FabTransformationBehavior.C19112e mo52094A(Context context, boolean z14) {
        int i14 = z14 ? C18818R.animator.mtrl_fab_transformation_sheet_expand_spec : C18818R.animator.mtrl_fab_transformation_sheet_collapse_spec;
        FabTransformationBehavior.C19112e c19112e = new FabTransformationBehavior.C19112e();
        c19112e.f63213a = C32376h.m95842c(context, i14);
        c19112e.f63214b = new C32378j(17, 0.0f, 0.0f);
        return c19112e;
    }

    /* renamed from: C */
    public final void m52117C(@NonNull View view, boolean z14) {
        ViewParent parent = view.getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z14) {
                this.f63220i = new HashMap(childCount);
            }
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt = coordinatorLayout.getChildAt(i14);
                boolean z15 = (childAt.getLayoutParams() instanceof CoordinatorLayout.C3725f) && (((CoordinatorLayout.C3725f) childAt.getLayoutParams()).m16185f() instanceof FabTransformationScrimBehavior);
                if (childAt != view && !z15) {
                    if (z14) {
                        this.f63220i.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        C46023c1.m145043y0(childAt, 4);
                    } else {
                        Map<View, Integer> map = this.f63220i;
                        if (map != null && map.containsKey(childAt)) {
                            C46023c1.m145043y0(childAt, this.f63220i.get(childAt).intValue());
                        }
                    }
                }
            }
            if (z14) {
                return;
            }
            this.f63220i = null;
        }
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior, com.google.android.material.transformation.ExpandableBehavior
    /* renamed from: d */
    public boolean mo52091d(@NonNull View view, @NonNull View view2, boolean z14, boolean z15) {
        m52117C(view2, z14);
        return super.mo52091d(view, view2, z14, z15);
    }

    public FabTransformationSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
