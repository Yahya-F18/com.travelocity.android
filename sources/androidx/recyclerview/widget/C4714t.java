package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: ScrollbarHelper.java */
/* renamed from: androidx.recyclerview.widget.t */
/* loaded from: classes12.dex */
public class C4714t {
    /* renamed from: a */
    public static int m22604a(RecyclerView.C4659a0 c4659a0, AbstractC4711q abstractC4711q, View view, View view2, RecyclerView.AbstractC4678p abstractC4678p, boolean z14) {
        if (abstractC4678p.getChildCount() == 0 || c4659a0.m22199b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z14) {
            return Math.abs(abstractC4678p.getPosition(view) - abstractC4678p.getPosition(view2)) + 1;
        }
        return Math.min(abstractC4711q.mo22583n(), abstractC4711q.mo22573d(view2) - abstractC4711q.mo22576g(view));
    }

    /* renamed from: b */
    public static int m22605b(RecyclerView.C4659a0 c4659a0, AbstractC4711q abstractC4711q, View view, View view2, RecyclerView.AbstractC4678p abstractC4678p, boolean z14, boolean z15) {
        if (abstractC4678p.getChildCount() == 0 || c4659a0.m22199b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z15 ? Math.max(0, (c4659a0.m22199b() - Math.max(abstractC4678p.getPosition(view), abstractC4678p.getPosition(view2))) - 1) : Math.max(0, Math.min(abstractC4678p.getPosition(view), abstractC4678p.getPosition(view2)));
        if (z14) {
            return Math.round((iMax * (Math.abs(abstractC4711q.mo22573d(view2) - abstractC4711q.mo22576g(view)) / (Math.abs(abstractC4678p.getPosition(view) - abstractC4678p.getPosition(view2)) + 1))) + (abstractC4711q.mo22582m() - abstractC4711q.mo22576g(view)));
        }
        return iMax;
    }

    /* renamed from: c */
    public static int m22606c(RecyclerView.C4659a0 c4659a0, AbstractC4711q abstractC4711q, View view, View view2, RecyclerView.AbstractC4678p abstractC4678p, boolean z14) {
        if (abstractC4678p.getChildCount() == 0 || c4659a0.m22199b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z14) {
            return c4659a0.m22199b();
        }
        return (int) (((abstractC4711q.mo22573d(view2) - abstractC4711q.mo22576g(view)) / (Math.abs(abstractC4678p.getPosition(view) - abstractC4678p.getPosition(view2)) + 1)) * c4659a0.m22199b());
    }
}
