package p377kb;

import android.opengl.GLSurfaceView;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import p668vb.AbstractC77524b;
import p668vb.C77523a;

/* renamed from: kb.f */
/* loaded from: classes12.dex */
public final class C39025f implements GLSurfaceView.Renderer {

    /* renamed from: d */
    public final /* synthetic */ C39035p f151314d;

    public C39025f(C39035p c39035p) {
        this.f151314d = c39035p;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        try {
            if (this.f151314d.getActivity() == null || this.f151314d.f151331E) {
                return;
            }
            AbstractC77524b.m243262b("gpuInfo", gl10.glGetString(7936) + "," + gl10.glGetString(7938) + "," + gl10.glGetString(7937));
            this.f151314d.getActivity().runOnUiThread(new RunnableC39022c(this));
        } catch (Exception e14) {
            C77523a.f316094b.m243260b(6, "ChallengeFragment", "Error in onSurfaceCreated: " + e14.getMessage(), new Throwable[0]);
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onDrawFrame(GL10 gl10) {
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceChanged(GL10 gl10, int i14, int i15) {
    }
}
