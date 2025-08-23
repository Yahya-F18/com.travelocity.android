package com.salesforce.marketingcloud.media;

import java.util.Iterator;

/* renamed from: com.salesforce.marketingcloud.media.e */
/* loaded from: classes11.dex */
class RunnableC20184e implements Runnable {

    /* renamed from: a */
    final C20194o f68912a;

    /* renamed from: b */
    final C20183d f68913b;

    /* renamed from: c */
    final C20187h f68914c;

    /* renamed from: d */
    private Exception f68915d;

    public RunnableC20184e(C20187h c20187h, C20183d c20183d) {
        this.f68912a = c20183d.m58245c();
        this.f68914c = c20187h;
        this.f68913b = c20183d;
    }

    /* renamed from: a */
    public Exception m58247a() {
        return this.f68915d;
    }

    /* renamed from: b */
    public boolean m58248b() {
        return this.f68915d != null;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            try {
                Thread.currentThread().setName("CacheCleaner - Cleaning");
                C20197r c20197rM58243a = this.f68913b.m58243a();
                Iterator<String> it = this.f68913b.m58246d().iterator();
                while (it.hasNext()) {
                    c20197rM58243a.m58308b(it.next());
                }
                c20197rM58243a.m58306a();
            } catch (Exception e14) {
                this.f68915d = e14;
            }
            Thread.currentThread().setName("CacheCleaner - Idle");
            this.f68914c.m58253a(this);
        } catch (Throwable th4) {
            Thread.currentThread().setName("CacheCleaner - Idle");
            throw th4;
        }
    }
}
