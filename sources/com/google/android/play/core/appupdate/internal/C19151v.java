package com.google.android.play.core.appupdate.internal;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* renamed from: com.google.android.play.core.appupdate.internal.v */
/* loaded from: classes10.dex */
public final class C19151v extends AbstractRunnableC19147r {

    /* renamed from: e */
    public final /* synthetic */ C19130b0 f63287e;

    public C19151v(C19130b0 c19130b0) {
        this.f63287e = c19130b0;
    }

    @Override // com.google.android.play.core.appupdate.internal.AbstractRunnableC19147r
    /* renamed from: a */
    public final void mo52185a() {
        synchronized (this.f63287e.f63255f) {
            try {
                if (this.f63287e.f63260k.get() > 0 && this.f63287e.f63260k.decrementAndGet() > 0) {
                    this.f63287e.f63251b.m52183d("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                C19130b0 c19130b0 = this.f63287e;
                if (c19130b0.f63262m != null) {
                    c19130b0.f63251b.m52183d("Unbind from service.", new Object[0]);
                    C19130b0 c19130b02 = this.f63287e;
                    c19130b02.f63250a.unbindService(c19130b02.f63261l);
                    this.f63287e.f63256g = false;
                    this.f63287e.f63262m = null;
                    this.f63287e.f63261l = null;
                }
                this.f63287e.m52164w();
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
