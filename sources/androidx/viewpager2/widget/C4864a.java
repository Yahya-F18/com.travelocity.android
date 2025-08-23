package androidx.viewpager2.widget;

import android.animation.LayoutTransition;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Comparator;

/* compiled from: AnimateLayoutChangeDetector.java */
/* renamed from: androidx.viewpager2.widget.a */
/* loaded from: classes12.dex */
public final class C4864a {

    /* renamed from: b */
    public static final ViewGroup.MarginLayoutParams f26717b;

    /* renamed from: a */
    public LinearLayoutManager f26718a;

    /* compiled from: AnimateLayoutChangeDetector.java */
    /* renamed from: androidx.viewpager2.widget.a$a */
    public class a implements Comparator<int[]> {
        public a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(int[] iArr, int[] iArr2) {
            return iArr[0] - iArr2[0];
        }
    }

    static {
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        f26717b = marginLayoutParams;
        marginLayoutParams.setMargins(0, 0, 0, 0);
    }

    public C4864a(@NonNull LinearLayoutManager linearLayoutManager) {
        this.f26718a = linearLayoutManager;
    }

    /* renamed from: c */
    public static boolean m23228c(View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
            if (layoutTransition != null && layoutTransition.isChangingLayout()) {
                return true;
            }
            int childCount = viewGroup.getChildCount();
            for (int i14 = 0; i14 < childCount; i14++) {
                if (m23228c(viewGroup.getChildAt(i14))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public final boolean m23229a() {
        int top;
        int i14;
        int bottom;
        int i15;
        int childCount = this.f26718a.getChildCount();
        if (childCount == 0) {
            return true;
        }
        boolean z14 = this.f26718a.getOrientation() == 0;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, childCount, 2);
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = this.f26718a.getChildAt(i16);
            if (childAt == null) {
                throw new IllegalStateException("null view contained in the view hierarchy");
            }
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : f26717b;
            int[] iArr2 = iArr[i16];
            if (z14) {
                top = childAt.getLeft();
                i14 = marginLayoutParams.leftMargin;
            } else {
                top = childAt.getTop();
                i14 = marginLayoutParams.topMargin;
            }
            iArr2[0] = top - i14;
            int[] iArr3 = iArr[i16];
            if (z14) {
                bottom = childAt.getRight();
                i15 = marginLayoutParams.rightMargin;
            } else {
                bottom = childAt.getBottom();
                i15 = marginLayoutParams.bottomMargin;
            }
            iArr3[1] = bottom + i15;
        }
        Arrays.sort(iArr, new a());
        for (int i17 = 1; i17 < childCount; i17++) {
            if (iArr[i17 - 1][1] != iArr[i17][0]) {
                return false;
            }
        }
        int[] iArr4 = iArr[0];
        int i18 = iArr4[1];
        int i19 = iArr4[0];
        return i19 <= 0 && iArr[childCount - 1][1] >= i18 - i19;
    }

    /* renamed from: b */
    public final boolean m23230b() {
        int childCount = this.f26718a.getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            if (m23228c(this.f26718a.getChildAt(i14))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public boolean m23231d() {
        return (!m23229a() || this.f26718a.getChildCount() <= 1) && m23230b();
    }
}
