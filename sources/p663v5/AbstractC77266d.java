package p663v5;

import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4176a;
import androidx.media3.datasource.InterfaceC4223a;
import p336j5.C36137f;

/* compiled from: MediaChunk.java */
/* renamed from: v5.d */
/* loaded from: classes.dex */
public abstract class AbstractC77266d extends AbstractC77264b {

    /* renamed from: j */
    public final long f313986j;

    public AbstractC77266d(InterfaceC4223a interfaceC4223a, C36137f c36137f, C4165a c4165a, int i14, Object obj, long j14, long j15, long j16) {
        super(interfaceC4223a, c36137f, 1, c4165a, i14, obj, j14, j15);
        C4176a.m19074e(c4165a);
        this.f313986j = j16;
    }

    /* renamed from: f */
    public long m242532f() {
        long j14 = this.f313986j;
        if (j14 != -1) {
            return j14 + 1;
        }
        return -1L;
    }
}
