package com.google.android.material.appbar;

import android.view.View;
import p423m3.C46023c1;

/* compiled from: ViewOffsetHelper.java */
/* renamed from: com.google.android.material.appbar.g */
/* loaded from: classes10.dex */
public class C18843g {

    /* renamed from: a */
    public final View f61413a;

    /* renamed from: b */
    public int f61414b;

    /* renamed from: c */
    public int f61415c;

    /* renamed from: d */
    public int f61416d;

    /* renamed from: e */
    public int f61417e;

    /* renamed from: f */
    public boolean f61418f = true;

    /* renamed from: g */
    public boolean f61419g = true;

    public C18843g(View view) {
        this.f61413a = view;
    }

    /* renamed from: a */
    public void m49876a() {
        View view = this.f61413a;
        C46023c1.m144992Y(view, this.f61416d - (view.getTop() - this.f61414b));
        View view2 = this.f61413a;
        C46023c1.m144991X(view2, this.f61417e - (view2.getLeft() - this.f61415c));
    }

    /* renamed from: b */
    public int m49877b() {
        return this.f61414b;
    }

    /* renamed from: c */
    public int m49878c() {
        return this.f61417e;
    }

    /* renamed from: d */
    public int m49879d() {
        return this.f61416d;
    }

    /* renamed from: e */
    public boolean m49880e() {
        return this.f61419g;
    }

    /* renamed from: f */
    public boolean m49881f() {
        return this.f61418f;
    }

    /* renamed from: g */
    public void m49882g() {
        this.f61414b = this.f61413a.getTop();
        this.f61415c = this.f61413a.getLeft();
    }

    /* renamed from: h */
    public void m49883h(boolean z14) {
        this.f61419g = z14;
    }

    /* renamed from: i */
    public boolean m49884i(int i14) {
        if (!this.f61419g || this.f61417e == i14) {
            return false;
        }
        this.f61417e = i14;
        m49876a();
        return true;
    }

    /* renamed from: j */
    public boolean m49885j(int i14) {
        if (!this.f61418f || this.f61416d == i14) {
            return false;
        }
        this.f61416d = i14;
        m49876a();
        return true;
    }

    /* renamed from: k */
    public void m49886k(boolean z14) {
        this.f61418f = z14;
    }
}
