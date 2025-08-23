package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: LayoutState.java */
/* renamed from: androidx.recyclerview.widget.l */
/* loaded from: classes12.dex */
public class C4706l {

    /* renamed from: b */
    public int f26009b;

    /* renamed from: c */
    public int f26010c;

    /* renamed from: d */
    public int f26011d;

    /* renamed from: e */
    public int f26012e;

    /* renamed from: h */
    public boolean f26015h;

    /* renamed from: i */
    public boolean f26016i;

    /* renamed from: a */
    public boolean f26008a = true;

    /* renamed from: f */
    public int f26013f = 0;

    /* renamed from: g */
    public int f26014g = 0;

    /* renamed from: a */
    public boolean m22562a(RecyclerView.C4659a0 c4659a0) {
        int i14 = this.f26010c;
        return i14 >= 0 && i14 < c4659a0.m22199b();
    }

    /* renamed from: b */
    public View m22563b(RecyclerView.C4685w c4685w) {
        View viewM22313o = c4685w.m22313o(this.f26010c);
        this.f26010c += this.f26011d;
        return viewM22313o;
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.f26009b + ", mCurrentPosition=" + this.f26010c + ", mItemDirection=" + this.f26011d + ", mLayoutDirection=" + this.f26012e + ", mStartLine=" + this.f26013f + ", mEndLine=" + this.f26014g + '}';
    }
}
