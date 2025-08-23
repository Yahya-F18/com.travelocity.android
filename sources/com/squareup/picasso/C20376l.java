package com.squareup.picasso;

import android.content.Context;
import android.graphics.Bitmap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: LruCache.java */
/* renamed from: com.squareup.picasso.l */
/* loaded from: classes11.dex */
public class C20376l implements InterfaceC20366d {

    /* renamed from: a */
    public final int f69795a;

    /* renamed from: b */
    public int f69796b;

    /* renamed from: c */
    public int f69797c;

    /* renamed from: d */
    public int f69798d;

    /* renamed from: e */
    public int f69799e;

    /* renamed from: f */
    public int f69800f;
    final LinkedHashMap<String, Bitmap> map;

    public C20376l(Context context) {
        this(C20369e0.m59175b(context));
    }

    @Override // com.squareup.picasso.InterfaceC20366d
    /* renamed from: a */
    public final synchronized int mo59167a() {
        return this.f69795a;
    }

    @Override // com.squareup.picasso.InterfaceC20366d
    /* renamed from: b */
    public void mo59168b(String str, Bitmap bitmap) {
        if (str == null || bitmap == null) {
            throw new NullPointerException("key == null || bitmap == null");
        }
        synchronized (this) {
            try {
                this.f69797c++;
                this.f69796b += C20369e0.m59185l(bitmap);
                Bitmap bitmapPut = this.map.put(str, bitmap);
                if (bitmapPut != null) {
                    this.f69796b -= C20369e0.m59185l(bitmapPut);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        m59209f(this.f69795a);
    }

    @Override // com.squareup.picasso.InterfaceC20366d
    /* renamed from: c */
    public final synchronized void mo59169c(String str) {
        try {
            int length = str.length();
            Iterator<Map.Entry<String, Bitmap>> it = this.map.entrySet().iterator();
            boolean z14 = false;
            while (it.hasNext()) {
                Map.Entry<String, Bitmap> next = it.next();
                String key = next.getKey();
                Bitmap value = next.getValue();
                int iIndexOf = key.indexOf(10);
                if (iIndexOf == length && key.substring(0, iIndexOf).equals(str)) {
                    it.remove();
                    this.f69796b -= C20369e0.m59185l(value);
                    z14 = true;
                }
            }
            if (z14) {
                m59209f(this.f69795a);
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    /* renamed from: d */
    public final synchronized void m59207d() {
        m59208e();
    }

    /* renamed from: e */
    public final void m59208e() {
        m59209f(-1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0073, code lost:
    
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m59209f(int r4) {
        /*
            r3 = this;
        L0:
            monitor-enter(r3)
            int r0 = r3.f69796b     // Catch: java.lang.Throwable -> L12
            if (r0 < 0) goto L55
            java.util.LinkedHashMap<java.lang.String, android.graphics.Bitmap> r0 = r3.map     // Catch: java.lang.Throwable -> L12
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L14
            int r0 = r3.f69796b     // Catch: java.lang.Throwable -> L12
            if (r0 != 0) goto L55
            goto L14
        L12:
            r4 = move-exception
            goto L74
        L14:
            int r0 = r3.f69796b     // Catch: java.lang.Throwable -> L12
            if (r0 <= r4) goto L53
            java.util.LinkedHashMap<java.lang.String, android.graphics.Bitmap> r0 = r3.map     // Catch: java.lang.Throwable -> L12
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L21
            goto L53
        L21:
            java.util.LinkedHashMap<java.lang.String, android.graphics.Bitmap> r0 = r3.map     // Catch: java.lang.Throwable -> L12
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L12
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L12
            java.lang.Object r0 = r0.next()     // Catch: java.lang.Throwable -> L12
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L12
            java.lang.Object r1 = r0.getKey()     // Catch: java.lang.Throwable -> L12
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L12
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L12
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0     // Catch: java.lang.Throwable -> L12
            java.util.LinkedHashMap<java.lang.String, android.graphics.Bitmap> r2 = r3.map     // Catch: java.lang.Throwable -> L12
            r2.remove(r1)     // Catch: java.lang.Throwable -> L12
            int r1 = r3.f69796b     // Catch: java.lang.Throwable -> L12
            int r0 = com.squareup.picasso.C20369e0.m59185l(r0)     // Catch: java.lang.Throwable -> L12
            int r1 = r1 - r0
            r3.f69796b = r1     // Catch: java.lang.Throwable -> L12
            int r0 = r3.f69798d     // Catch: java.lang.Throwable -> L12
            int r0 = r0 + 1
            r3.f69798d = r0     // Catch: java.lang.Throwable -> L12
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L12
            goto L0
        L53:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L12
            return
        L55:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L12
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L12
            r0.<init>()     // Catch: java.lang.Throwable -> L12
            java.lang.Class r1 = r3.getClass()     // Catch: java.lang.Throwable -> L12
            java.lang.String r1 = r1.getName()     // Catch: java.lang.Throwable -> L12
            r0.append(r1)     // Catch: java.lang.Throwable -> L12
            java.lang.String r1 = ".sizeOf() is reporting inconsistent results!"
            r0.append(r1)     // Catch: java.lang.Throwable -> L12
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L12
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L12
            throw r4     // Catch: java.lang.Throwable -> L12
        L74:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L12
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.picasso.C20376l.m59209f(int):void");
    }

    @Override // com.squareup.picasso.InterfaceC20366d
    public Bitmap get(String str) {
        if (str == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            try {
                Bitmap bitmap = this.map.get(str);
                if (bitmap != null) {
                    this.f69799e++;
                    return bitmap;
                }
                this.f69800f++;
                return null;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // com.squareup.picasso.InterfaceC20366d
    public final synchronized int size() {
        return this.f69796b;
    }

    public C20376l(int i14) {
        if (i14 <= 0) {
            throw new IllegalArgumentException("Max size must be positive.");
        }
        this.f69795a = i14;
        this.map = new LinkedHashMap<>(0, 0.75f, true);
    }
}
