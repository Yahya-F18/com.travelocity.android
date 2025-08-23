package p377kb;

import android.opengl.GLSurfaceView;
import p668vb.C77523a;

/* renamed from: kb.c */
/* loaded from: classes12.dex */
public final class RunnableC39022c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ C39025f f151309d;

    public RunnableC39022c(C39025f c39025f) {
        this.f151309d = c39025f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            GLSurfaceView gLSurfaceView = this.f151309d.f151314d.f151330D;
            if (gLSurfaceView != null) {
                gLSurfaceView.setVisibility(8);
                C39035p c39035p = this.f151309d.f151314d;
                c39035p.f151334e.removeView(c39035p.f151330D);
                this.f151309d.f151314d.f151331E = true;
            }
        } catch (Exception e14) {
            C77523a.f316094b.m243260b(6, "ChallengeFragment", "OpenGL Render Exception: " + e14, new Throwable[0]);
        }
    }
}
