package p370k4;

import androidx.annotation.NonNull;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p398l4.C42952b;

/* compiled from: MetadataListReader.java */
/* renamed from: k4.g */
/* loaded from: classes.dex */
public class C38675g {

    /* compiled from: MetadataListReader.java */
    /* renamed from: k4.g$a */
    public static class a implements c {

        /* renamed from: a */
        @NonNull
        public final ByteBuffer f149578a;

        public a(@NonNull ByteBuffer byteBuffer) {
            this.f149578a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // p370k4.C38675g.c
        /* renamed from: a */
        public int mo115608a() throws IOException {
            return this.f149578a.getInt();
        }

        @Override // p370k4.C38675g.c
        /* renamed from: b */
        public void mo115609b(int i14) throws IOException {
            ByteBuffer byteBuffer = this.f149578a;
            byteBuffer.position(byteBuffer.position() + i14);
        }

        @Override // p370k4.C38675g.c
        /* renamed from: c */
        public long mo115610c() throws IOException {
            return C38675g.m115606c(this.f149578a.getInt());
        }

        @Override // p370k4.C38675g.c
        public long getPosition() {
            return this.f149578a.position();
        }

        @Override // p370k4.C38675g.c
        public int readUnsignedShort() throws IOException {
            return C38675g.m115607d(this.f149578a.getShort());
        }
    }

    /* compiled from: MetadataListReader.java */
    /* renamed from: k4.g$b */
    public static class b {

        /* renamed from: a */
        public final long f149579a;

        /* renamed from: b */
        public final long f149580b;

        public b(long j14, long j15) {
            this.f149579a = j14;
            this.f149580b = j15;
        }

        /* renamed from: a */
        public long m115611a() {
            return this.f149579a;
        }
    }

    /* compiled from: MetadataListReader.java */
    /* renamed from: k4.g$c */
    public interface c {
        /* renamed from: a */
        int mo115608a() throws IOException;

        /* renamed from: b */
        void mo115609b(int i14) throws IOException;

        /* renamed from: c */
        long mo115610c() throws IOException;

        long getPosition();

        int readUnsignedShort() throws IOException;
    }

    /* renamed from: a */
    public static b m115604a(c cVar) throws IOException {
        long jMo115610c;
        cVar.mo115609b(4);
        int unsignedShort = cVar.readUnsignedShort();
        if (unsignedShort > 100) {
            throw new IOException("Cannot read metadata.");
        }
        cVar.mo115609b(6);
        int i14 = 0;
        while (true) {
            if (i14 >= unsignedShort) {
                jMo115610c = -1;
                break;
            }
            int iMo115608a = cVar.mo115608a();
            cVar.mo115609b(4);
            jMo115610c = cVar.mo115610c();
            cVar.mo115609b(4);
            if (1835365473 == iMo115608a) {
                break;
            }
            i14++;
        }
        if (jMo115610c != -1) {
            cVar.mo115609b((int) (jMo115610c - cVar.getPosition()));
            cVar.mo115609b(12);
            long jMo115610c2 = cVar.mo115610c();
            for (int i15 = 0; i15 < jMo115610c2; i15++) {
                int iMo115608a2 = cVar.mo115608a();
                long jMo115610c3 = cVar.mo115610c();
                long jMo115610c4 = cVar.mo115610c();
                if (1164798569 == iMo115608a2 || 1701669481 == iMo115608a2) {
                    return new b(jMo115610c3 + jMo115610c, jMo115610c4);
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    /* renamed from: b */
    public static C42952b m115605b(ByteBuffer byteBuffer) throws IOException {
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.position((int) m115604a(new a(byteBufferDuplicate)).m115611a());
        return C42952b.m135502h(byteBufferDuplicate);
    }

    /* renamed from: c */
    public static long m115606c(int i14) {
        return i14 & 4294967295L;
    }

    /* renamed from: d */
    public static int m115607d(short s14) {
        return s14 & 65535;
    }
}
