package er3;

import com.expedia.bookings.data.SuggestionResultType;
import dr3.C23051j;
import er3.InterfaceC25556b;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.ProtocolException;
import java.util.List;
import java.util.zip.Deflater;
import okhttp3.internal.http2.Settings;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.DeflaterSink;
import okio.Okio;
import okio.Sink;

/* compiled from: Spdy3.java */
/* renamed from: er3.o */
/* loaded from: classes11.dex */
public final class C25569o implements InterfaceC25570p {

    /* renamed from: a */
    public static final byte[] f92385a;

    static {
        try {
            f92385a = "\u0000\u0000\u0000\u0007options\u0000\u0000\u0000\u0004head\u0000\u0000\u0000\u0004post\u0000\u0000\u0000\u0003put\u0000\u0000\u0000\u0006delete\u0000\u0000\u0000\u0005trace\u0000\u0000\u0000\u0006accept\u0000\u0000\u0000\u000eaccept-charset\u0000\u0000\u0000\u000faccept-encoding\u0000\u0000\u0000\u000faccept-language\u0000\u0000\u0000\raccept-ranges\u0000\u0000\u0000\u0003age\u0000\u0000\u0000\u0005allow\u0000\u0000\u0000\rauthorization\u0000\u0000\u0000\rcache-control\u0000\u0000\u0000\nconnection\u0000\u0000\u0000\fcontent-base\u0000\u0000\u0000\u0010content-encoding\u0000\u0000\u0000\u0010content-language\u0000\u0000\u0000\u000econtent-length\u0000\u0000\u0000\u0010content-location\u0000\u0000\u0000\u000bcontent-md5\u0000\u0000\u0000\rcontent-range\u0000\u0000\u0000\fcontent-type\u0000\u0000\u0000\u0004date\u0000\u0000\u0000\u0004etag\u0000\u0000\u0000\u0006expect\u0000\u0000\u0000\u0007expires\u0000\u0000\u0000\u0004from\u0000\u0000\u0000\u0004host\u0000\u0000\u0000\bif-match\u0000\u0000\u0000\u0011if-modified-since\u0000\u0000\u0000\rif-none-match\u0000\u0000\u0000\bif-range\u0000\u0000\u0000\u0013if-unmodified-since\u0000\u0000\u0000\rlast-modified\u0000\u0000\u0000\blocation\u0000\u0000\u0000\fmax-forwards\u0000\u0000\u0000\u0006pragma\u0000\u0000\u0000\u0012proxy-authenticate\u0000\u0000\u0000\u0013proxy-authorization\u0000\u0000\u0000\u0005range\u0000\u0000\u0000\u0007referer\u0000\u0000\u0000\u000bretry-after\u0000\u0000\u0000\u0006server\u0000\u0000\u0000\u0002te\u0000\u0000\u0000\u0007trailer\u0000\u0000\u0000\u0011transfer-encoding\u0000\u0000\u0000\u0007upgrade\u0000\u0000\u0000\nuser-agent\u0000\u0000\u0000\u0004vary\u0000\u0000\u0000\u0003via\u0000\u0000\u0000\u0007warning\u0000\u0000\u0000\u0010www-authenticate\u0000\u0000\u0000\u0006method\u0000\u0000\u0000\u0003get\u0000\u0000\u0000\u0006status\u0000\u0000\u0000\u0006200 OK\u0000\u0000\u0000\u0007version\u0000\u0000\u0000\bHTTP/1.1\u0000\u0000\u0000\u0003url\u0000\u0000\u0000\u0006public\u0000\u0000\u0000\nset-cookie\u0000\u0000\u0000\nkeep-alive\u0000\u0000\u0000\u0006origin100101201202205206300302303304305306307402405406407408409410411412413414415416417502504505203 Non-Authoritative Information204 No Content301 Moved Permanently400 Bad Request401 Unauthorized403 Forbidden404 Not Found500 Internal Server Error501 Not Implemented503 Service UnavailableJan Feb Mar Apr May Jun Jul Aug Sept Oct Nov Dec 00:00:00 Mon, Tue, Wed, Thu, Fri, Sat, Sun, GMTchunked,text/html,image/png,image/jpg,image/gif,application/xml,application/xhtml+xml,text/plain,text/javascript,publicprivatemax-age=gzip,deflate,sdchcharset=utf-8charset=iso-8859-1,utf-,*,enq=0.".getBytes(C23051j.f79909c.name());
        } catch (UnsupportedEncodingException unused) {
            throw new AssertionError();
        }
    }

    @Override // er3.InterfaceC25570p
    /* renamed from: a */
    public InterfaceC25556b mo75985a(BufferedSource bufferedSource, boolean z14) {
        return new a(bufferedSource, z14);
    }

    @Override // er3.InterfaceC25570p
    /* renamed from: b */
    public InterfaceC25557c mo75986b(BufferedSink bufferedSink, boolean z14) {
        return new b(bufferedSink, z14);
    }

    /* compiled from: Spdy3.java */
    /* renamed from: er3.o$a */
    public static final class a implements InterfaceC25556b {

        /* renamed from: d */
        public final BufferedSource f92386d;

        /* renamed from: e */
        public final boolean f92387e;

        /* renamed from: f */
        public final C25565k f92388f;

        public a(BufferedSource bufferedSource, boolean z14) {
            this.f92386d = bufferedSource;
            this.f92388f = new C25565k(bufferedSource);
            this.f92387e = z14;
        }

        /* renamed from: a */
        public static IOException m76035a(String str, Object... objArr) throws IOException {
            throw new IOException(String.format(str, objArr));
        }

        /* renamed from: b */
        public final void m76036b(InterfaceC25556b.a aVar, int i14, int i15) throws IOException {
            if (i15 != 8) {
                throw m76035a("TYPE_GOAWAY length: %d != 8", Integer.valueOf(i15));
            }
            int i16 = this.f92386d.readInt() & Integer.MAX_VALUE;
            int i17 = this.f92386d.readInt();
            EnumC25555a enumC25555aM75835i = EnumC25555a.m75835i(i17);
            if (enumC25555aM75835i == null) {
                throw m76035a("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(i17));
            }
            aVar.mo75840l(i16, enumC25555aM75835i, ByteString.EMPTY);
        }

        /* renamed from: c */
        public final void m76037c(InterfaceC25556b.a aVar, int i14, int i15) throws IOException {
            aVar.mo75839k(false, false, this.f92386d.readInt() & Integer.MAX_VALUE, -1, this.f92388f.m76017f(i15 - 4), EnumC25561g.SPDY_HEADERS);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f92388f.m76014c();
        }

        /* renamed from: d */
        public final void m76038d(InterfaceC25556b.a aVar, int i14, int i15) throws IOException {
            if (i15 != 4) {
                throw m76035a("TYPE_PING length: %d != 4", Integer.valueOf(i15));
            }
            int i16 = this.f92386d.readInt();
            aVar.ping(this.f92387e == ((i16 & 1) == 1), i16, 0);
        }

        /* renamed from: e */
        public final void m76039e(InterfaceC25556b.a aVar, int i14, int i15) throws IOException {
            if (i15 != 8) {
                throw m76035a("TYPE_RST_STREAM length: %d != 8", Integer.valueOf(i15));
            }
            int i16 = this.f92386d.readInt() & Integer.MAX_VALUE;
            int i17 = this.f92386d.readInt();
            EnumC25555a enumC25555aM75834b = EnumC25555a.m75834b(i17);
            if (enumC25555aM75834b == null) {
                throw m76035a("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(i17));
            }
            aVar.mo75838j(i16, enumC25555aM75834b);
        }

        /* renamed from: f */
        public final void m76040f(InterfaceC25556b.a aVar, int i14, int i15) throws IOException {
            int i16 = this.f92386d.readInt();
            if (i15 != (i16 * 8) + 4) {
                throw m76035a("TYPE_SETTINGS length: %d != 4 + 8 * %d", Integer.valueOf(i15), Integer.valueOf(i16));
            }
            C25568n c25568n = new C25568n();
            for (int i17 = 0; i17 < i16; i17++) {
                int i18 = this.f92386d.readInt();
                c25568n.m76033l(i18 & 16777215, ((-16777216) & i18) >>> 24, this.f92386d.readInt());
            }
            aVar.mo75841m((i14 & 1) != 0, c25568n);
        }

        /* renamed from: g */
        public final void m76041g(InterfaceC25556b.a aVar, int i14, int i15) throws IOException {
            aVar.mo75839k(false, (i14 & 1) != 0, this.f92386d.readInt() & Integer.MAX_VALUE, -1, this.f92388f.m76017f(i15 - 4), EnumC25561g.SPDY_REPLY);
        }

        /* renamed from: h */
        public final void m76042h(InterfaceC25556b.a aVar, int i14, int i15) throws IOException {
            int i16 = this.f92386d.readInt() & Integer.MAX_VALUE;
            int i17 = this.f92386d.readInt() & Integer.MAX_VALUE;
            this.f92386d.readShort();
            aVar.mo75839k((i14 & 2) != 0, (i14 & 1) != 0, i16, i17, this.f92388f.m76017f(i15 - 10), EnumC25561g.SPDY_SYN_STREAM);
        }

        /* renamed from: l */
        public final void m76043l(InterfaceC25556b.a aVar, int i14, int i15) throws IOException {
            if (i15 != 8) {
                throw m76035a("TYPE_WINDOW_UPDATE length: %d != 8", Integer.valueOf(i15));
            }
            int i16 = this.f92386d.readInt() & Integer.MAX_VALUE;
            long j14 = this.f92386d.readInt() & Integer.MAX_VALUE;
            if (j14 == 0) {
                throw m76035a("windowSizeIncrement was 0", Long.valueOf(j14));
            }
            aVar.windowUpdate(i16, j14);
        }

        @Override // er3.InterfaceC25556b
        /* renamed from: x0 */
        public boolean mo75837x0(InterfaceC25556b.a aVar) throws IOException {
            try {
                int i14 = this.f92386d.readInt();
                int i15 = this.f92386d.readInt();
                int i16 = ((-16777216) & i15) >>> 24;
                int i17 = i15 & 16777215;
                if (!((Integer.MIN_VALUE & i14) != 0)) {
                    aVar.data((i16 & 1) != 0, i14 & Integer.MAX_VALUE, this.f92386d, i17);
                    return true;
                }
                int i18 = (2147418112 & i14) >>> 16;
                int i19 = i14 & Settings.DEFAULT_INITIAL_WINDOW_SIZE;
                if (i18 != 3) {
                    throw new ProtocolException("version != 3: " + i18);
                }
                switch (i19) {
                    case 1:
                        m76042h(aVar, i16, i17);
                        return true;
                    case 2:
                        m76041g(aVar, i16, i17);
                        return true;
                    case 3:
                        m76039e(aVar, i16, i17);
                        return true;
                    case 4:
                        m76040f(aVar, i16, i17);
                        return true;
                    case 5:
                    default:
                        this.f92386d.skip(i17);
                        return true;
                    case 6:
                        m76038d(aVar, i16, i17);
                        return true;
                    case 7:
                        m76036b(aVar, i16, i17);
                        return true;
                    case 8:
                        m76037c(aVar, i16, i17);
                        return true;
                    case 9:
                        m76043l(aVar, i16, i17);
                        return true;
                }
            } catch (IOException unused) {
                return false;
            }
        }

        @Override // er3.InterfaceC25556b
        /* renamed from: w */
        public void mo75836w() {
        }
    }

    /* compiled from: Spdy3.java */
    /* renamed from: er3.o$b */
    public static final class b implements InterfaceC25557c {

        /* renamed from: d */
        public final BufferedSink f92389d;

        /* renamed from: e */
        public final Buffer f92390e;

        /* renamed from: f */
        public final BufferedSink f92391f;

        /* renamed from: g */
        public final boolean f92392g;

        /* renamed from: h */
        public boolean f92393h;

        public b(BufferedSink bufferedSink, boolean z14) {
            this.f92389d = bufferedSink;
            this.f92392g = z14;
            Deflater deflater = new Deflater();
            deflater.setDictionary(C25569o.f92385a);
            Buffer buffer = new Buffer();
            this.f92390e = buffer;
            this.f92391f = Okio.buffer(new DeflaterSink((Sink) buffer, deflater));
        }

        @Override // er3.InterfaceC25557c
        /* renamed from: P0 */
        public synchronized void mo75842P0(C25568n c25568n) throws IOException {
            try {
                if (this.f92393h) {
                    throw new IOException("closed");
                }
                int iM76034m = c25568n.m76034m();
                this.f92389d.writeInt(-2147287036);
                this.f92389d.writeInt(((iM76034m * 8) + 4) & 16777215);
                this.f92389d.writeInt(iM76034m);
                for (int i14 = 0; i14 <= 10; i14++) {
                    if (c25568n.m76030i(i14)) {
                        this.f92389d.writeInt(((c25568n.m76023b(i14) & SuggestionResultType.REGION) << 24) | (i14 & 16777215));
                        this.f92389d.writeInt(c25568n.m76024c(i14));
                    }
                }
                this.f92389d.flush();
            } catch (Throwable th4) {
                throw th4;
            }
        }

        /* renamed from: a */
        public void m76044a(int i14, int i15, Buffer buffer, int i16) throws IOException {
            if (this.f92393h) {
                throw new IOException("closed");
            }
            long j14 = i16;
            if (j14 > 16777215) {
                throw new IllegalArgumentException("FRAME_TOO_LARGE max size is 16Mib: " + i16);
            }
            this.f92389d.writeInt(i14 & Integer.MAX_VALUE);
            this.f92389d.writeInt(((i15 & SuggestionResultType.REGION) << 24) | (16777215 & i16));
            if (i16 > 0) {
                this.f92389d.write(buffer, j14);
            }
        }

        @Override // er3.InterfaceC25557c
        /* renamed from: a1 */
        public synchronized void mo75844a1(boolean z14, boolean z15, int i14, int i15, List<C25560f> list) throws IOException {
            if (this.f92393h) {
                throw new IOException("closed");
            }
            m76045b(list);
            int size = (int) (this.f92390e.size() + 10);
            int i16 = (z14 ? 1 : 0) | (z15 ? 2 : 0);
            this.f92389d.writeInt(-2147287039);
            this.f92389d.writeInt(((i16 & SuggestionResultType.REGION) << 24) | (size & 16777215));
            this.f92389d.writeInt(i14 & Integer.MAX_VALUE);
            this.f92389d.writeInt(Integer.MAX_VALUE & i15);
            this.f92389d.writeShort(0);
            this.f92389d.writeAll(this.f92390e);
            this.f92389d.flush();
        }

        /* renamed from: b */
        public final void m76045b(List<C25560f> list) throws IOException {
            this.f92391f.writeInt(list.size());
            int size = list.size();
            for (int i14 = 0; i14 < size; i14++) {
                ByteString byteString = list.get(i14).f92325a;
                this.f92391f.writeInt(byteString.size());
                this.f92391f.write(byteString);
                ByteString byteString2 = list.get(i14).f92326b;
                this.f92391f.writeInt(byteString2.size());
                this.f92391f.write(byteString2);
            }
            this.f92391f.flush();
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() throws IOException {
            this.f92393h = true;
            C23051j.m67547b(this.f92389d, this.f92391f);
        }

        @Override // er3.InterfaceC25557c
        public synchronized void connectionPreface() {
        }

        @Override // er3.InterfaceC25557c
        public synchronized void data(boolean z14, int i14, Buffer buffer, int i15) throws IOException {
            m76044a(i14, z14 ? 1 : 0, buffer, i15);
        }

        @Override // er3.InterfaceC25557c
        public synchronized void flush() throws IOException {
            if (this.f92393h) {
                throw new IOException("closed");
            }
            this.f92389d.flush();
        }

        @Override // er3.InterfaceC25557c
        /* renamed from: j */
        public synchronized void mo75845j(int i14, EnumC25555a enumC25555a) throws IOException {
            if (this.f92393h) {
                throw new IOException("closed");
            }
            if (enumC25555a.f92228e == -1) {
                throw new IllegalArgumentException();
            }
            this.f92389d.writeInt(-2147287037);
            this.f92389d.writeInt(8);
            this.f92389d.writeInt(i14 & Integer.MAX_VALUE);
            this.f92389d.writeInt(enumC25555a.f92228e);
            this.f92389d.flush();
        }

        @Override // er3.InterfaceC25557c
        public int maxDataLength() {
            return 16383;
        }

        @Override // er3.InterfaceC25557c
        /* renamed from: p0 */
        public synchronized void mo75846p0(int i14, EnumC25555a enumC25555a, byte[] bArr) throws IOException {
            if (this.f92393h) {
                throw new IOException("closed");
            }
            if (enumC25555a.f92229f == -1) {
                throw new IllegalArgumentException("errorCode.spdyGoAwayCode == -1");
            }
            this.f92389d.writeInt(-2147287033);
            this.f92389d.writeInt(8);
            this.f92389d.writeInt(i14);
            this.f92389d.writeInt(enumC25555a.f92229f);
            this.f92389d.flush();
        }

        @Override // er3.InterfaceC25557c
        public synchronized void ping(boolean z14, int i14, int i15) throws IOException {
            if (this.f92393h) {
                throw new IOException("closed");
            }
            if (z14 != (this.f92392g != ((i14 & 1) == 1))) {
                throw new IllegalArgumentException("payload != reply");
            }
            this.f92389d.writeInt(-2147287034);
            this.f92389d.writeInt(4);
            this.f92389d.writeInt(i14);
            this.f92389d.flush();
        }

        @Override // er3.InterfaceC25557c
        public synchronized void windowUpdate(int i14, long j14) throws IOException {
            if (this.f92393h) {
                throw new IOException("closed");
            }
            if (j14 == 0 || j14 > 2147483647L) {
                throw new IllegalArgumentException("windowSizeIncrement must be between 1 and 0x7fffffff: " + j14);
            }
            this.f92389d.writeInt(-2147287031);
            this.f92389d.writeInt(8);
            this.f92389d.writeInt(i14);
            this.f92389d.writeInt((int) j14);
            this.f92389d.flush();
        }

        @Override // er3.InterfaceC25557c
        /* renamed from: R0 */
        public void mo75843R0(C25568n c25568n) {
        }

        @Override // er3.InterfaceC25557c
        public void pushPromise(int i14, int i15, List<C25560f> list) throws IOException {
        }
    }
}
