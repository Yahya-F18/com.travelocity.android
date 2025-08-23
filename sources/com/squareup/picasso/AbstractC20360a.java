package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.squareup.picasso.C20383s;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* compiled from: Action.java */
/* renamed from: com.squareup.picasso.a */
/* loaded from: classes11.dex */
public abstract class AbstractC20360a<T> {

    /* renamed from: a */
    public final C20383s f69740a;

    /* renamed from: b */
    public final C20385u f69741b;

    /* renamed from: c */
    public final WeakReference<T> f69742c;

    /* renamed from: d */
    public final boolean f69743d;

    /* renamed from: e */
    public final int f69744e;

    /* renamed from: f */
    public final int f69745f;

    /* renamed from: g */
    public final int f69746g;

    /* renamed from: h */
    public final Drawable f69747h;

    /* renamed from: i */
    public final String f69748i;

    /* renamed from: j */
    public final Object f69749j;

    /* renamed from: k */
    public boolean f69750k;

    /* renamed from: l */
    public boolean f69751l;

    /* compiled from: Action.java */
    /* renamed from: com.squareup.picasso.a$a */
    public static class a<M> extends WeakReference<M> {

        /* renamed from: a */
        public final AbstractC20360a f69752a;

        public a(AbstractC20360a abstractC20360a, M m14, ReferenceQueue<? super M> referenceQueue) {
            super(m14, referenceQueue);
            this.f69752a = abstractC20360a;
        }
    }

    public AbstractC20360a(C20383s c20383s, T t14, C20385u c20385u, int i14, int i15, int i16, Drawable drawable, String str, Object obj, boolean z14) {
        this.f69740a = c20383s;
        this.f69741b = c20385u;
        this.f69742c = t14 == null ? null : new a(this, t14, c20383s.f69836i);
        this.f69744e = i14;
        this.f69745f = i15;
        this.f69743d = z14;
        this.f69746g = i16;
        this.f69747h = drawable;
        this.f69748i = str;
        this.f69749j = obj == null ? this : obj;
    }

    /* renamed from: a */
    public void mo59126a() {
        this.f69751l = true;
    }

    /* renamed from: b */
    public abstract void mo59127b(Bitmap bitmap, C20383s.e eVar);

    /* renamed from: c */
    public abstract void mo59128c();

    /* renamed from: d */
    public String m59129d() {
        return this.f69748i;
    }

    /* renamed from: e */
    public int m59130e() {
        return this.f69744e;
    }

    /* renamed from: f */
    public int m59131f() {
        return this.f69745f;
    }

    /* renamed from: g */
    public C20383s m59132g() {
        return this.f69740a;
    }

    /* renamed from: h */
    public C20383s.f m59133h() {
        return this.f69741b.f69883r;
    }

    /* renamed from: i */
    public C20385u m59134i() {
        return this.f69741b;
    }

    /* renamed from: j */
    public Object m59135j() {
        return this.f69749j;
    }

    /* renamed from: k */
    public T m59136k() {
        WeakReference<T> weakReference = this.f69742c;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* renamed from: l */
    public boolean m59137l() {
        return this.f69751l;
    }

    /* renamed from: m */
    public boolean m59138m() {
        return this.f69750k;
    }
}
