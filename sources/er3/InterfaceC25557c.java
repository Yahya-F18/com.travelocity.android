package er3;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import okio.Buffer;

/* compiled from: FrameWriter.java */
/* renamed from: er3.c */
/* loaded from: classes11.dex */
public interface InterfaceC25557c extends Closeable {
    /* renamed from: P0 */
    void mo75842P0(C25568n c25568n) throws IOException;

    /* renamed from: R0 */
    void mo75843R0(C25568n c25568n) throws IOException;

    /* renamed from: a1 */
    void mo75844a1(boolean z14, boolean z15, int i14, int i15, List<C25560f> list) throws IOException;

    void connectionPreface() throws IOException;

    void data(boolean z14, int i14, Buffer buffer, int i15) throws IOException;

    void flush() throws IOException;

    /* renamed from: j */
    void mo75845j(int i14, EnumC25555a enumC25555a) throws IOException;

    int maxDataLength();

    /* renamed from: p0 */
    void mo75846p0(int i14, EnumC25555a enumC25555a, byte[] bArr) throws IOException;

    void ping(boolean z14, int i14, int i15) throws IOException;

    void pushPromise(int i14, int i15, List<C25560f> list) throws IOException;

    void windowUpdate(int i14, long j14) throws IOException;
}
