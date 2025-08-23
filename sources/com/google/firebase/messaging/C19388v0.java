package com.google.firebase.messaging;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* compiled from: SharedPreferencesQueue.java */
/* renamed from: com.google.firebase.messaging.v0 */
/* loaded from: classes10.dex */
public final class C19388v0 {

    /* renamed from: a */
    public final SharedPreferences f64030a;

    /* renamed from: b */
    public final String f64031b;

    /* renamed from: c */
    public final String f64032c;

    /* renamed from: e */
    public final Executor f64034e;

    /* renamed from: d */
    public final ArrayDeque<String> f64033d = new ArrayDeque<>();

    /* renamed from: f */
    public boolean f64035f = false;

    public C19388v0(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        this.f64030a = sharedPreferences;
        this.f64031b = str;
        this.f64032c = str2;
        this.f64034e = executor;
    }

    /* renamed from: c */
    public static C19388v0 m53610c(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        C19388v0 c19388v0 = new C19388v0(sharedPreferences, str, str2, executor);
        c19388v0.m53612d();
        return c19388v0;
    }

    /* renamed from: b */
    public final boolean m53611b(boolean z14) {
        if (z14 && !this.f64035f) {
            m53617i();
        }
        return z14;
    }

    /* renamed from: d */
    public final void m53612d() {
        synchronized (this.f64033d) {
            try {
                this.f64033d.clear();
                String string = this.f64030a.getString(this.f64031b, "");
                if (!TextUtils.isEmpty(string) && string.contains(this.f64032c)) {
                    String[] strArrSplit = string.split(this.f64032c, -1);
                    if (strArrSplit.length == 0) {
                        Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                    }
                    for (String str : strArrSplit) {
                        if (!TextUtils.isEmpty(str)) {
                            this.f64033d.add(str);
                        }
                    }
                }
            } finally {
            }
        }
    }

    /* renamed from: e */
    public String m53613e() {
        String strPeek;
        synchronized (this.f64033d) {
            strPeek = this.f64033d.peek();
        }
        return strPeek;
    }

    /* renamed from: f */
    public boolean m53614f(Object obj) {
        boolean zM53611b;
        synchronized (this.f64033d) {
            zM53611b = m53611b(this.f64033d.remove(obj));
        }
        return zM53611b;
    }

    @NonNull
    /* renamed from: g */
    public String m53615g() {
        StringBuilder sb4 = new StringBuilder();
        Iterator<String> it = this.f64033d.iterator();
        while (it.hasNext()) {
            sb4.append(it.next());
            sb4.append(this.f64032c);
        }
        return sb4.toString();
    }

    /* renamed from: h */
    public final void m53616h() {
        synchronized (this.f64033d) {
            this.f64030a.edit().putString(this.f64031b, m53615g()).commit();
        }
    }

    /* renamed from: i */
    public final void m53617i() {
        this.f64034e.execute(new Runnable() { // from class: com.google.firebase.messaging.u0
            @Override // java.lang.Runnable
            public final void run() {
                this.f64028d.m53616h();
            }
        });
    }
}
