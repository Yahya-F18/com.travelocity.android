package com.google.android.flexbox;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* compiled from: FlexLine.java */
/* renamed from: com.google.android.flexbox.b */
/* loaded from: classes10.dex */
public class C18786b {

    /* renamed from: e */
    public int f61239e;

    /* renamed from: f */
    public int f61240f;

    /* renamed from: g */
    public int f61241g;

    /* renamed from: h */
    public int f61242h;

    /* renamed from: i */
    public int f61243i;

    /* renamed from: j */
    public float f61244j;

    /* renamed from: k */
    public float f61245k;

    /* renamed from: l */
    public int f61246l;

    /* renamed from: m */
    public int f61247m;

    /* renamed from: o */
    public int f61249o;

    /* renamed from: p */
    public int f61250p;

    /* renamed from: q */
    public boolean f61251q;

    /* renamed from: r */
    public boolean f61252r;

    /* renamed from: a */
    public int f61235a = Integer.MAX_VALUE;

    /* renamed from: b */
    public int f61236b = Integer.MAX_VALUE;

    /* renamed from: c */
    public int f61237c = Integer.MIN_VALUE;

    /* renamed from: d */
    public int f61238d = Integer.MIN_VALUE;

    /* renamed from: n */
    public List<Integer> f61248n = new ArrayList();

    /* renamed from: a */
    public int m49684a() {
        return this.f61241g;
    }

    /* renamed from: b */
    public int m49685b() {
        return this.f61242h;
    }

    /* renamed from: c */
    public int m49686c() {
        return this.f61242h - this.f61243i;
    }

    /* renamed from: d */
    public void m49687d(View view, int i14, int i15, int i16, int i17) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        this.f61235a = Math.min(this.f61235a, (view.getLeft() - flexItem.mo49531K0()) - i14);
        this.f61236b = Math.min(this.f61236b, (view.getTop() - flexItem.mo49541v()) - i15);
        this.f61237c = Math.max(this.f61237c, view.getRight() + flexItem.mo49533W0() + i16);
        this.f61238d = Math.max(this.f61238d, view.getBottom() + flexItem.mo49543y() + i17);
    }
}
