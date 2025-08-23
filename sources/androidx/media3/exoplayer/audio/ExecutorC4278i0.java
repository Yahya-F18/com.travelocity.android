package androidx.media3.exoplayer.audio;

import android.os.Handler;
import java.util.concurrent.Executor;

/* compiled from: R8$$SyntheticClass */
/* renamed from: androidx.media3.exoplayer.audio.i0 */
/* loaded from: classes.dex */
public final /* synthetic */ class ExecutorC4278i0 implements Executor {

    /* renamed from: d */
    public final /* synthetic */ Handler f23432d;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f23432d.post(runnable);
    }
}
