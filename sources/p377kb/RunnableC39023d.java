package p377kb;

import p316ib.C33976b;

/* renamed from: kb.d */
/* loaded from: classes12.dex */
public final class RunnableC39023d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ C33976b f151310d;

    /* renamed from: e */
    public final /* synthetic */ C39035p f151311e;

    public RunnableC39023d(C39035p c39035p, C33976b c33976b) {
        this.f151311e = c39035p;
        this.f151310d = c33976b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C39035p c39035p = this.f151311e;
            c39035p.f151336g.setLayoutParams(c39035p.m116563c(this.f151310d));
        } catch (Exception e14) {
            e14.printStackTrace();
        }
    }
}
