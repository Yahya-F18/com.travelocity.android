package er3;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.ForwardingSource;
import okio.InflaterSource;
import okio.Okio;
import okio.Source;

/* compiled from: NameValueBlockReader.java */
/* renamed from: er3.k */
/* loaded from: classes11.dex */
public class C25565k {

    /* renamed from: a */
    public final InflaterSource f92372a;

    /* renamed from: b */
    public int f92373b;

    /* renamed from: c */
    public final BufferedSource f92374c;

    /* compiled from: NameValueBlockReader.java */
    /* renamed from: er3.k$a */
    public class a extends ForwardingSource {
        public a(Source source) {
            super(source);
        }

        @Override // okio.ForwardingSource, okio.Source
        public long read(Buffer buffer, long j14) throws IOException {
            if (C25565k.this.f92373b == 0) {
                return -1L;
            }
            long j15 = super.read(buffer, Math.min(j14, C25565k.this.f92373b));
            if (j15 == -1) {
                return -1L;
            }
            C25565k.this.f92373b = (int) (r5.f92373b - j15);
            return j15;
        }
    }

    /* compiled from: NameValueBlockReader.java */
    /* renamed from: er3.k$b */
    public class b extends Inflater {
        public b() {
        }

        @Override // java.util.zip.Inflater
        public int inflate(byte[] bArr, int i14, int i15) throws DataFormatException {
            int iInflate = super.inflate(bArr, i14, i15);
            if (iInflate != 0 || !needsDictionary()) {
                return iInflate;
            }
            setDictionary(C25569o.f92385a);
            return super.inflate(bArr, i14, i15);
        }
    }

    public C25565k(BufferedSource bufferedSource) {
        InflaterSource inflaterSource = new InflaterSource(new a(bufferedSource), new b());
        this.f92372a = inflaterSource;
        this.f92374c = Okio.buffer(inflaterSource);
    }

    /* renamed from: c */
    public void m76014c() throws IOException {
        this.f92374c.close();
    }

    /* renamed from: d */
    public final void m76015d() throws IOException {
        if (this.f92373b > 0) {
            this.f92372a.refill();
            if (this.f92373b == 0) {
                return;
            }
            throw new IOException("compressedLimit > 0: " + this.f92373b);
        }
    }

    /* renamed from: e */
    public final ByteString m76016e() throws IOException {
        return this.f92374c.readByteString(this.f92374c.readInt());
    }

    /* renamed from: f */
    public List<C25560f> m76017f(int i14) throws IOException {
        this.f92373b += i14;
        int i15 = this.f92374c.readInt();
        if (i15 < 0) {
            throw new IOException("numberOfPairs < 0: " + i15);
        }
        if (i15 > 1024) {
            throw new IOException("numberOfPairs > 1024: " + i15);
        }
        ArrayList arrayList = new ArrayList(i15);
        for (int i16 = 0; i16 < i15; i16++) {
            ByteString asciiLowercase = m76016e().toAsciiLowercase();
            ByteString byteStringM76016e = m76016e();
            if (asciiLowercase.size() == 0) {
                throw new IOException("name.size == 0");
            }
            arrayList.add(new C25560f(asciiLowercase, byteStringM76016e));
        }
        m76015d();
        return arrayList;
    }
}
