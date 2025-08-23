package er3;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import okio.BufferedSource;
import okio.ByteString;

/* compiled from: FrameReader.java */
/* renamed from: er3.b */
/* loaded from: classes11.dex */
public interface InterfaceC25556b extends Closeable {

    /* compiled from: FrameReader.java */
    /* renamed from: er3.b$a */
    public interface a {
        void ackSettings();

        void data(boolean z14, int i14, BufferedSource bufferedSource, int i15) throws IOException;

        /* renamed from: j */
        void mo75838j(int i14, EnumC25555a enumC25555a);

        /* renamed from: k */
        void mo75839k(boolean z14, boolean z15, int i14, int i15, List<C25560f> list, EnumC25561g enumC25561g);

        /* renamed from: l */
        void mo75840l(int i14, EnumC25555a enumC25555a, ByteString byteString);

        /* renamed from: m */
        void mo75841m(boolean z14, C25568n c25568n);

        void ping(boolean z14, int i14, int i15);

        void priority(int i14, int i15, int i16, boolean z14);

        void pushPromise(int i14, int i15, List<C25560f> list) throws IOException;

        void windowUpdate(int i14, long j14);
    }

    /* renamed from: w */
    void mo75836w() throws IOException;

    /* renamed from: x0 */
    boolean mo75837x0(a aVar) throws IOException;
}
