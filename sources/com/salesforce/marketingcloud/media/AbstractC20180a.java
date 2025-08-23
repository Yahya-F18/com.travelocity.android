package com.salesforce.marketingcloud.media;

import android.annotation.SuppressLint;
import com.salesforce.marketingcloud.media.AbstractC20200u;
import com.salesforce.marketingcloud.media.C20194o;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.media.a */
/* loaded from: classes11.dex */
public abstract class AbstractC20180a<T> {

    /* renamed from: a */
    final C20198s f68891a;

    /* renamed from: b */
    final WeakReference<T> f68892b;

    /* renamed from: c */
    final C20201v<T> f68893c;

    /* renamed from: d */
    private final C20194o f68894d;

    /* renamed from: e */
    private boolean f68895e;

    /* renamed from: com.salesforce.marketingcloud.media.a$a */
    public static class a<M> extends WeakReference<M> {

        /* renamed from: a */
        final AbstractC20180a f68896a;

        public a(AbstractC20180a abstractC20180a, M m14, ReferenceQueue<? super M> referenceQueue) {
            super(m14, referenceQueue);
            this.f68896a = abstractC20180a;
        }
    }

    public AbstractC20180a(C20194o c20194o, C20201v<T> c20201v, C20198s c20198s) {
        this.f68894d = c20194o;
        this.f68891a = c20198s;
        if (c20201v == null) {
            this.f68892b = null;
        } else {
            this.f68892b = new a(this, c20201v.f69020a, c20194o.f68970h);
            c20201v.f69020a = null;
        }
        this.f68893c = c20201v;
    }

    /* renamed from: a */
    public void mo58223a() {
        this.f68895e = true;
    }

    /* renamed from: a */
    public abstract void mo58224a(AbstractC20200u.b bVar);

    /* renamed from: a */
    public abstract void mo58225a(Exception exc);

    /* renamed from: b */
    public C20194o m58226b() {
        return this.f68894d;
    }

    /* renamed from: c */
    public String m58227c() {
        return this.f68891a.f68988b;
    }

    /* renamed from: d */
    public C20194o.c m58228d() {
        return this.f68891a.f68989c;
    }

    /* renamed from: e */
    public C20198s m58229e() {
        return this.f68891a;
    }

    /* renamed from: f */
    public T m58230f() {
        WeakReference<T> weakReference = this.f68892b;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* renamed from: g */
    public boolean m58231g() {
        return this.f68895e;
    }
}
