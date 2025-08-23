package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* compiled from: TopicsStore.java */
/* renamed from: com.google.firebase.messaging.y0 */
/* loaded from: classes10.dex */
public final class C19394y0 {

    /* renamed from: d */
    public static WeakReference<C19394y0> f64048d;

    /* renamed from: a */
    public final SharedPreferences f64049a;

    /* renamed from: b */
    public C19388v0 f64050b;

    /* renamed from: c */
    public final Executor f64051c;

    public C19394y0(SharedPreferences sharedPreferences, Executor executor) {
        this.f64051c = executor;
        this.f64049a = sharedPreferences;
    }

    /* renamed from: a */
    public static synchronized C19394y0 m53633a(Context context, Executor executor) {
        C19394y0 c19394y0;
        try {
            WeakReference<C19394y0> weakReference = f64048d;
            c19394y0 = weakReference != null ? weakReference.get() : null;
            if (c19394y0 == null) {
                c19394y0 = new C19394y0(context.getSharedPreferences("com.google.android.gms.appid", 0), executor);
                c19394y0.m53635c();
                f64048d = new WeakReference<>(c19394y0);
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return c19394y0;
    }

    /* renamed from: b */
    public synchronized C19392x0 m53634b() {
        return C19392x0.m53628a(this.f64050b.m53613e());
    }

    /* renamed from: c */
    public final synchronized void m53635c() {
        this.f64050b = C19388v0.m53610c(this.f64049a, "topic_operation_queue", ",", this.f64051c);
    }

    /* renamed from: d */
    public synchronized boolean m53636d(C19392x0 c19392x0) {
        return this.f64050b.m53614f(c19392x0.m53632e());
    }
}
