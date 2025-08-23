package p377kb;

import org.json.JSONException;
import p316ib.C33976b;

/* renamed from: kb.e */
/* loaded from: classes12.dex */
public final class RunnableC39024e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ C33976b f151312d;

    /* renamed from: e */
    public final /* synthetic */ C39035p f151313e;

    public RunnableC39024e(C39035p c39035p, C33976b c33976b) {
        this.f151313e = c39035p;
        this.f151312d = c33976b;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        try {
            C39035p c39035p = this.f151313e;
            this.f151312d.m101110a();
            c39035p.m116568m();
        } catch (Exception e14) {
            this.f151313e.m116564d(e14.getMessage());
        }
    }
}
