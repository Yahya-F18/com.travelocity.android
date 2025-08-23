package er3;

import com.expedia.bookings.data.SuggestionResultType;
import er3.C25562h;
import er3.InterfaceC25556b;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import okhttp3.internal.http2.Http2;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.Source;
import okio.Timeout;

/* compiled from: Http2.java */
/* renamed from: er3.i */
/* loaded from: classes11.dex */
public final class C25563i implements InterfaceC25570p {

    /* renamed from: a */
    public static final Logger f92344a = Logger.getLogger(b.class.getName());

    /* renamed from: b */
    public static final ByteString f92345b = ByteString.encodeUtf8("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    /* compiled from: Http2.java */
    /* renamed from: er3.i$b */
    public static final class b {

        /* renamed from: a */
        public static final String[] f92352a = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

        /* renamed from: b */
        public static final String[] f92353b = new String[64];

        /* renamed from: c */
        public static final String[] f92354c = new String[256];

        static {
            int i14 = 0;
            int i15 = 0;
            while (true) {
                String[] strArr = f92354c;
                if (i15 >= strArr.length) {
                    break;
                }
                strArr[i15] = String.format("%8s", Integer.toBinaryString(i15)).replace(' ', '0');
                i15++;
            }
            String[] strArr2 = f92353b;
            strArr2[0] = "";
            strArr2[1] = "END_STREAM";
            int[] iArr = {1};
            strArr2[8] = "PADDED";
            int i16 = iArr[0];
            strArr2[i16 | 8] = strArr2[i16] + "|PADDED";
            strArr2[4] = "END_HEADERS";
            strArr2[32] = "PRIORITY";
            strArr2[36] = "END_HEADERS|PRIORITY";
            int[] iArr2 = {4, 32, 36};
            for (int i17 = 0; i17 < 3; i17++) {
                int i18 = iArr2[i17];
                int i19 = iArr[0];
                String[] strArr3 = f92353b;
                int i24 = i19 | i18;
                strArr3[i24] = strArr3[i19] + '|' + strArr3[i18];
                strArr3[i24 | 8] = strArr3[i19] + '|' + strArr3[i18] + "|PADDED";
            }
            while (true) {
                String[] strArr4 = f92353b;
                if (i14 >= strArr4.length) {
                    return;
                }
                if (strArr4[i14] == null) {
                    strArr4[i14] = f92354c[i14];
                }
                i14++;
            }
        }

        /* renamed from: a */
        public static String m75988a(byte b14, byte b15) {
            if (b15 == 0) {
                return "";
            }
            if (b14 != 2 && b14 != 3) {
                if (b14 == 4 || b14 == 6) {
                    return b15 == 1 ? "ACK" : f92354c[b15];
                }
                if (b14 != 7 && b14 != 8) {
                    String[] strArr = f92353b;
                    String str = b15 < strArr.length ? strArr[b15] : f92354c[b15];
                    return (b14 != 5 || (b15 & 4) == 0) ? (b14 != 0 || (b15 & 32) == 0) ? str : str.replace("PRIORITY", "COMPRESSED") : str.replace("HEADERS", "PUSH_PROMISE");
                }
            }
            return f92354c[b15];
        }

        /* renamed from: b */
        public static String m75989b(boolean z14, int i14, int i15, byte b14, byte b15) {
            String[] strArr = f92352a;
            return String.format("%s 0x%08x %5d %-13s %s", z14 ? "<<" : ">>", Integer.valueOf(i14), Integer.valueOf(i15), b14 < strArr.length ? strArr[b14] : String.format("0x%02x", Byte.valueOf(b14)), m75988a(b14, b15));
        }
    }

    /* compiled from: Http2.java */
    /* renamed from: er3.i$c */
    public static final class c implements InterfaceC25556b {

        /* renamed from: d */
        public final BufferedSource f92355d;

        /* renamed from: e */
        public final a f92356e;

        /* renamed from: f */
        public final boolean f92357f;

        /* renamed from: g */
        public final C25562h.a f92358g;

        public c(BufferedSource bufferedSource, int i14, boolean z14) {
            this.f92355d = bufferedSource;
            this.f92357f = z14;
            a aVar = new a(bufferedSource);
            this.f92356e = aVar;
            this.f92358g = new C25562h.a(i14, aVar);
        }

        /* renamed from: a */
        public final void m75990a(InterfaceC25556b.a aVar, int i14, byte b14, int i15) throws IOException {
            boolean z14 = (b14 & 1) != 0;
            if ((b14 & 32) != 0) {
                throw C25563i.m75981k("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
            }
            short s14 = (b14 & 8) != 0 ? (short) (this.f92355d.readByte() & 255) : (short) 0;
            aVar.data(z14, i15, this.f92355d, C25563i.m75982l(i14, b14, s14));
            this.f92355d.skip(s14);
        }

        /* renamed from: b */
        public final void m75991b(InterfaceC25556b.a aVar, int i14, byte b14, int i15) throws IOException {
            if (i14 < 8) {
                throw C25563i.m75981k("TYPE_GOAWAY length < 8: %s", Integer.valueOf(i14));
            }
            if (i15 != 0) {
                throw C25563i.m75981k("TYPE_GOAWAY streamId != 0", new Object[0]);
            }
            int i16 = this.f92355d.readInt();
            int i17 = this.f92355d.readInt();
            int i18 = i14 - 8;
            EnumC25555a enumC25555aM75833a = EnumC25555a.m75833a(i17);
            if (enumC25555aM75833a == null) {
                throw C25563i.m75981k("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(i17));
            }
            ByteString byteString = ByteString.EMPTY;
            if (i18 > 0) {
                byteString = this.f92355d.readByteString(i18);
            }
            aVar.mo75840l(i16, enumC25555aM75833a, byteString);
        }

        /* renamed from: c */
        public final List<C25560f> m75992c(int i14, short s14, byte b14, int i15) throws IOException {
            a aVar = this.f92356e;
            aVar.f92350h = i14;
            aVar.f92347e = i14;
            aVar.f92351i = s14;
            aVar.f92348f = b14;
            aVar.f92349g = i15;
            this.f92358g.m75963l();
            return this.f92358g.m75956e();
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f92355d.close();
        }

        /* renamed from: d */
        public final void m75993d(InterfaceC25556b.a aVar, int i14, byte b14, int i15) throws IOException {
            if (i15 == 0) {
                throw C25563i.m75981k("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
            }
            boolean z14 = (b14 & 1) != 0;
            short s14 = (b14 & 8) != 0 ? (short) (this.f92355d.readByte() & 255) : (short) 0;
            if ((b14 & 32) != 0) {
                m75995f(aVar, i15);
                i14 -= 5;
            }
            aVar.mo75839k(false, z14, i15, -1, m75992c(C25563i.m75982l(i14, b14, s14), s14, b14, i15), EnumC25561g.HTTP_20_HEADERS);
        }

        /* renamed from: e */
        public final void m75994e(InterfaceC25556b.a aVar, int i14, byte b14, int i15) throws IOException {
            if (i14 != 8) {
                throw C25563i.m75981k("TYPE_PING length != 8: %s", Integer.valueOf(i14));
            }
            if (i15 != 0) {
                throw C25563i.m75981k("TYPE_PING streamId != 0", new Object[0]);
            }
            aVar.ping((b14 & 1) != 0, this.f92355d.readInt(), this.f92355d.readInt());
        }

        /* renamed from: f */
        public final void m75995f(InterfaceC25556b.a aVar, int i14) throws IOException {
            int i15 = this.f92355d.readInt();
            aVar.priority(i14, i15 & Integer.MAX_VALUE, (this.f92355d.readByte() & 255) + 1, (Integer.MIN_VALUE & i15) != 0);
        }

        /* renamed from: g */
        public final void m75996g(InterfaceC25556b.a aVar, int i14, byte b14, int i15) throws IOException {
            if (i14 != 5) {
                throw C25563i.m75981k("TYPE_PRIORITY length: %d != 5", Integer.valueOf(i14));
            }
            if (i15 == 0) {
                throw C25563i.m75981k("TYPE_PRIORITY streamId == 0", new Object[0]);
            }
            m75995f(aVar, i15);
        }

        /* renamed from: h */
        public final void m75997h(InterfaceC25556b.a aVar, int i14, byte b14, int i15) throws IOException {
            if (i15 == 0) {
                throw C25563i.m75981k("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
            }
            short s14 = (b14 & 8) != 0 ? (short) (this.f92355d.readByte() & 255) : (short) 0;
            aVar.pushPromise(i15, this.f92355d.readInt() & Integer.MAX_VALUE, m75992c(C25563i.m75982l(i14 - 4, b14, s14), s14, b14, i15));
        }

        /* renamed from: l */
        public final void m75998l(InterfaceC25556b.a aVar, int i14, byte b14, int i15) throws IOException {
            if (i14 != 4) {
                throw C25563i.m75981k("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(i14));
            }
            if (i15 == 0) {
                throw C25563i.m75981k("TYPE_RST_STREAM streamId == 0", new Object[0]);
            }
            int i16 = this.f92355d.readInt();
            EnumC25555a enumC25555aM75833a = EnumC25555a.m75833a(i16);
            if (enumC25555aM75833a == null) {
                throw C25563i.m75981k("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(i16));
            }
            aVar.mo75838j(i15, enumC25555aM75833a);
        }

        /* renamed from: m */
        public final void m75999m(InterfaceC25556b.a aVar, int i14, byte b14, int i15) throws IOException {
            if (i15 != 0) {
                throw C25563i.m75981k("TYPE_SETTINGS streamId != 0", new Object[0]);
            }
            if ((b14 & 1) != 0) {
                if (i14 != 0) {
                    throw C25563i.m75981k("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
                }
                aVar.ackSettings();
                return;
            }
            if (i14 % 6 != 0) {
                throw C25563i.m75981k("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(i14));
            }
            C25568n c25568n = new C25568n();
            for (int i16 = 0; i16 < i14; i16 += 6) {
                short s14 = this.f92355d.readShort();
                int i17 = this.f92355d.readInt();
                switch (s14) {
                    case 1:
                    case 6:
                        break;
                    case 2:
                        if (i17 != 0 && i17 != 1) {
                            throw C25563i.m75981k("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                        }
                        break;
                    case 3:
                        s14 = 4;
                        break;
                    case 4:
                        if (i17 < 0) {
                            throw C25563i.m75981k("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                        }
                        s14 = 7;
                        break;
                    case 5:
                        if (i17 < 16384 || i17 > 16777215) {
                            throw C25563i.m75981k("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(i17));
                        }
                        break;
                        break;
                    default:
                        throw C25563i.m75981k("PROTOCOL_ERROR invalid settings id: %s", Short.valueOf(s14));
                }
                c25568n.m76033l(s14, 0, i17);
            }
            aVar.mo75841m(false, c25568n);
            if (c25568n.m76025d() >= 0) {
                this.f92358g.m75958g(c25568n.m76025d());
            }
        }

        /* renamed from: r */
        public final void m76000r(InterfaceC25556b.a aVar, int i14, byte b14, int i15) throws IOException {
            if (i14 != 4) {
                throw C25563i.m75981k("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(i14));
            }
            long j14 = this.f92355d.readInt() & 2147483647L;
            if (j14 == 0) {
                throw C25563i.m75981k("windowSizeIncrement was 0", Long.valueOf(j14));
            }
            aVar.windowUpdate(i15, j14);
        }

        @Override // er3.InterfaceC25556b
        /* renamed from: w */
        public void mo75836w() throws IOException {
            if (this.f92357f) {
                return;
            }
            ByteString byteString = this.f92355d.readByteString(C25563i.f92345b.size());
            if (C25563i.f92344a.isLoggable(Level.FINE)) {
                C25563i.f92344a.fine(String.format("<< CONNECTION %s", byteString.hex()));
            }
            if (!C25563i.f92345b.equals(byteString)) {
                throw C25563i.m75981k("Expected a connection header but was %s", byteString.utf8());
            }
        }

        @Override // er3.InterfaceC25556b
        /* renamed from: x0 */
        public boolean mo75837x0(InterfaceC25556b.a aVar) throws IOException {
            try {
                this.f92355d.require(9L);
                int iM75983m = C25563i.m75983m(this.f92355d);
                if (iM75983m < 0 || iM75983m > 16384) {
                    throw C25563i.m75981k("FRAME_SIZE_ERROR: %s", Integer.valueOf(iM75983m));
                }
                byte b14 = (byte) (this.f92355d.readByte() & 255);
                byte b15 = (byte) (this.f92355d.readByte() & 255);
                int i14 = this.f92355d.readInt() & Integer.MAX_VALUE;
                if (C25563i.f92344a.isLoggable(Level.FINE)) {
                    C25563i.f92344a.fine(b.m75989b(true, i14, iM75983m, b14, b15));
                }
                switch (b14) {
                    case 0:
                        m75990a(aVar, iM75983m, b15, i14);
                        return true;
                    case 1:
                        m75993d(aVar, iM75983m, b15, i14);
                        return true;
                    case 2:
                        m75996g(aVar, iM75983m, b15, i14);
                        return true;
                    case 3:
                        m75998l(aVar, iM75983m, b15, i14);
                        return true;
                    case 4:
                        m75999m(aVar, iM75983m, b15, i14);
                        return true;
                    case 5:
                        m75997h(aVar, iM75983m, b15, i14);
                        return true;
                    case 6:
                        m75994e(aVar, iM75983m, b15, i14);
                        return true;
                    case 7:
                        m75991b(aVar, iM75983m, b15, i14);
                        return true;
                    case 8:
                        m76000r(aVar, iM75983m, b15, i14);
                        return true;
                    default:
                        this.f92355d.skip(iM75983m);
                        return true;
                }
            } catch (IOException unused) {
                return false;
            }
        }
    }

    /* compiled from: Http2.java */
    /* renamed from: er3.i$d */
    public static final class d implements InterfaceC25557c {

        /* renamed from: d */
        public final BufferedSink f92359d;

        /* renamed from: e */
        public final boolean f92360e;

        /* renamed from: f */
        public final Buffer f92361f;

        /* renamed from: g */
        public final C25562h.b f92362g;

        /* renamed from: h */
        public int f92363h;

        /* renamed from: i */
        public boolean f92364i;

        public d(BufferedSink bufferedSink, boolean z14) {
            this.f92359d = bufferedSink;
            this.f92360e = z14;
            Buffer buffer = new Buffer();
            this.f92361f = buffer;
            this.f92362g = new C25562h.b(buffer);
            this.f92363h = Http2.INITIAL_MAX_FRAME_SIZE;
        }

        @Override // er3.InterfaceC25557c
        /* renamed from: P0 */
        public synchronized void mo75842P0(C25568n c25568n) throws IOException {
            try {
                if (this.f92364i) {
                    throw new IOException("closed");
                }
                int i14 = 0;
                m76002b(0, c25568n.m76034m() * 6, (byte) 4, (byte) 0);
                while (i14 < 10) {
                    if (c25568n.m76030i(i14)) {
                        this.f92359d.writeShort(i14 == 4 ? 3 : i14 == 7 ? 4 : i14);
                        this.f92359d.writeInt(c25568n.m76024c(i14));
                    }
                    i14++;
                }
                this.f92359d.flush();
            } catch (Throwable th4) {
                throw th4;
            }
        }

        @Override // er3.InterfaceC25557c
        /* renamed from: R0 */
        public synchronized void mo75843R0(C25568n c25568n) throws IOException {
            if (this.f92364i) {
                throw new IOException("closed");
            }
            this.f92363h = c25568n.m76028g(this.f92363h);
            m76002b(0, 0, (byte) 4, (byte) 1);
            this.f92359d.flush();
        }

        /* renamed from: a */
        public void m76001a(int i14, byte b14, Buffer buffer, int i15) throws IOException {
            m76002b(i14, i15, (byte) 0, b14);
            if (i15 > 0) {
                this.f92359d.write(buffer, i15);
            }
        }

        @Override // er3.InterfaceC25557c
        /* renamed from: a1 */
        public synchronized void mo75844a1(boolean z14, boolean z15, int i14, int i15, List<C25560f> list) throws IOException {
            if (z15) {
                throw new UnsupportedOperationException();
            }
            if (this.f92364i) {
                throw new IOException("closed");
            }
            m76003c(z14, i14, list);
        }

        /* renamed from: b */
        public void m76002b(int i14, int i15, byte b14, byte b15) throws IOException {
            if (C25563i.f92344a.isLoggable(Level.FINE)) {
                C25563i.f92344a.fine(b.m75989b(false, i14, i15, b14, b15));
            }
            int i16 = this.f92363h;
            if (i15 > i16) {
                throw C25563i.m75980j("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i16), Integer.valueOf(i15));
            }
            if ((Integer.MIN_VALUE & i14) != 0) {
                throw C25563i.m75980j("reserved bit set: %s", Integer.valueOf(i14));
            }
            C25563i.m75984n(this.f92359d, i15);
            this.f92359d.writeByte(b14 & 255);
            this.f92359d.writeByte(b15 & 255);
            this.f92359d.writeInt(i14 & Integer.MAX_VALUE);
        }

        /* renamed from: c */
        public void m76003c(boolean z14, int i14, List<C25560f> list) throws IOException {
            if (this.f92364i) {
                throw new IOException("closed");
            }
            this.f92362g.m75971b(list);
            long size = this.f92361f.size();
            int iMin = (int) Math.min(this.f92363h, size);
            long j14 = iMin;
            byte b14 = size == j14 ? (byte) 4 : (byte) 0;
            if (z14) {
                b14 = (byte) (b14 | 1);
            }
            m76002b(i14, iMin, (byte) 1, b14);
            this.f92359d.write(this.f92361f, j14);
            if (size > j14) {
                m76004d(i14, size - j14);
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() throws IOException {
            this.f92364i = true;
            this.f92359d.close();
        }

        @Override // er3.InterfaceC25557c
        public synchronized void connectionPreface() throws IOException {
            try {
                if (this.f92364i) {
                    throw new IOException("closed");
                }
                if (this.f92360e) {
                    if (C25563i.f92344a.isLoggable(Level.FINE)) {
                        C25563i.f92344a.fine(String.format(">> CONNECTION %s", C25563i.f92345b.hex()));
                    }
                    this.f92359d.write(C25563i.f92345b.toByteArray());
                    this.f92359d.flush();
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }

        /* renamed from: d */
        public final void m76004d(int i14, long j14) throws IOException {
            while (j14 > 0) {
                int iMin = (int) Math.min(this.f92363h, j14);
                long j15 = iMin;
                j14 -= j15;
                m76002b(i14, iMin, (byte) 9, j14 == 0 ? (byte) 4 : (byte) 0);
                this.f92359d.write(this.f92361f, j15);
            }
        }

        @Override // er3.InterfaceC25557c
        public synchronized void data(boolean z14, int i14, Buffer buffer, int i15) throws IOException {
            if (this.f92364i) {
                throw new IOException("closed");
            }
            m76001a(i14, z14 ? (byte) 1 : (byte) 0, buffer, i15);
        }

        @Override // er3.InterfaceC25557c
        public synchronized void flush() throws IOException {
            if (this.f92364i) {
                throw new IOException("closed");
            }
            this.f92359d.flush();
        }

        @Override // er3.InterfaceC25557c
        /* renamed from: j */
        public synchronized void mo75845j(int i14, EnumC25555a enumC25555a) throws IOException {
            if (this.f92364i) {
                throw new IOException("closed");
            }
            if (enumC25555a.f92227d == -1) {
                throw new IllegalArgumentException();
            }
            m76002b(i14, 4, (byte) 3, (byte) 0);
            this.f92359d.writeInt(enumC25555a.f92227d);
            this.f92359d.flush();
        }

        @Override // er3.InterfaceC25557c
        public int maxDataLength() {
            return this.f92363h;
        }

        @Override // er3.InterfaceC25557c
        /* renamed from: p0 */
        public synchronized void mo75846p0(int i14, EnumC25555a enumC25555a, byte[] bArr) throws IOException {
            try {
                if (this.f92364i) {
                    throw new IOException("closed");
                }
                if (enumC25555a.f92227d == -1) {
                    throw C25563i.m75980j("errorCode.httpCode == -1", new Object[0]);
                }
                m76002b(0, bArr.length + 8, (byte) 7, (byte) 0);
                this.f92359d.writeInt(i14);
                this.f92359d.writeInt(enumC25555a.f92227d);
                if (bArr.length > 0) {
                    this.f92359d.write(bArr);
                }
                this.f92359d.flush();
            } catch (Throwable th4) {
                throw th4;
            }
        }

        @Override // er3.InterfaceC25557c
        public synchronized void ping(boolean z14, int i14, int i15) throws IOException {
            if (this.f92364i) {
                throw new IOException("closed");
            }
            m76002b(0, 8, (byte) 6, z14 ? (byte) 1 : (byte) 0);
            this.f92359d.writeInt(i14);
            this.f92359d.writeInt(i15);
            this.f92359d.flush();
        }

        @Override // er3.InterfaceC25557c
        public synchronized void pushPromise(int i14, int i15, List<C25560f> list) throws IOException {
            if (this.f92364i) {
                throw new IOException("closed");
            }
            this.f92362g.m75971b(list);
            long size = this.f92361f.size();
            int iMin = (int) Math.min(this.f92363h - 4, size);
            long j14 = iMin;
            m76002b(i14, iMin + 4, (byte) 5, size == j14 ? (byte) 4 : (byte) 0);
            this.f92359d.writeInt(i15 & Integer.MAX_VALUE);
            this.f92359d.write(this.f92361f, j14);
            if (size > j14) {
                m76004d(i14, size - j14);
            }
        }

        @Override // er3.InterfaceC25557c
        public synchronized void windowUpdate(int i14, long j14) throws IOException {
            if (this.f92364i) {
                throw new IOException("closed");
            }
            if (j14 == 0 || j14 > 2147483647L) {
                throw C25563i.m75980j("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j14));
            }
            m76002b(i14, 4, (byte) 8, (byte) 0);
            this.f92359d.writeInt((int) j14);
            this.f92359d.flush();
        }
    }

    /* renamed from: j */
    public static IllegalArgumentException m75980j(String str, Object... objArr) {
        throw new IllegalArgumentException(String.format(str, objArr));
    }

    /* renamed from: k */
    public static IOException m75981k(String str, Object... objArr) throws IOException {
        throw new IOException(String.format(str, objArr));
    }

    /* renamed from: l */
    public static int m75982l(int i14, byte b14, short s14) throws IOException {
        if ((b14 & 8) != 0) {
            i14--;
        }
        if (s14 <= i14) {
            return (short) (i14 - s14);
        }
        throw m75981k("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s14), Integer.valueOf(i14));
    }

    /* renamed from: m */
    public static int m75983m(BufferedSource bufferedSource) throws IOException {
        return (bufferedSource.readByte() & 255) | ((bufferedSource.readByte() & 255) << 16) | ((bufferedSource.readByte() & 255) << 8);
    }

    /* renamed from: n */
    public static void m75984n(BufferedSink bufferedSink, int i14) throws IOException {
        bufferedSink.writeByte((i14 >>> 16) & SuggestionResultType.REGION);
        bufferedSink.writeByte((i14 >>> 8) & SuggestionResultType.REGION);
        bufferedSink.writeByte(i14 & SuggestionResultType.REGION);
    }

    @Override // er3.InterfaceC25570p
    /* renamed from: a */
    public InterfaceC25556b mo75985a(BufferedSource bufferedSource, boolean z14) {
        return new c(bufferedSource, 4096, z14);
    }

    @Override // er3.InterfaceC25570p
    /* renamed from: b */
    public InterfaceC25557c mo75986b(BufferedSink bufferedSink, boolean z14) {
        return new d(bufferedSink, z14);
    }

    /* compiled from: Http2.java */
    /* renamed from: er3.i$a */
    public static final class a implements Source {

        /* renamed from: d */
        public final BufferedSource f92346d;

        /* renamed from: e */
        public int f92347e;

        /* renamed from: f */
        public byte f92348f;

        /* renamed from: g */
        public int f92349g;

        /* renamed from: h */
        public int f92350h;

        /* renamed from: i */
        public short f92351i;

        public a(BufferedSource bufferedSource) {
            this.f92346d = bufferedSource;
        }

        /* renamed from: a */
        public final void m75987a() throws IOException {
            int i14 = this.f92349g;
            int iM75983m = C25563i.m75983m(this.f92346d);
            this.f92350h = iM75983m;
            this.f92347e = iM75983m;
            byte b14 = (byte) (this.f92346d.readByte() & 255);
            this.f92348f = (byte) (this.f92346d.readByte() & 255);
            if (C25563i.f92344a.isLoggable(Level.FINE)) {
                C25563i.f92344a.fine(b.m75989b(true, this.f92349g, this.f92347e, b14, this.f92348f));
            }
            int i15 = this.f92346d.readInt() & Integer.MAX_VALUE;
            this.f92349g = i15;
            if (b14 != 9) {
                throw C25563i.m75981k("%s != TYPE_CONTINUATION", Byte.valueOf(b14));
            }
            if (i15 != i14) {
                throw C25563i.m75981k("TYPE_CONTINUATION streamId changed", new Object[0]);
            }
        }

        @Override // okio.Source
        public long read(Buffer buffer, long j14) throws IOException {
            while (true) {
                int i14 = this.f92350h;
                if (i14 != 0) {
                    long j15 = this.f92346d.read(buffer, Math.min(j14, i14));
                    if (j15 == -1) {
                        return -1L;
                    }
                    this.f92350h = (int) (this.f92350h - j15);
                    return j15;
                }
                this.f92346d.skip(this.f92351i);
                this.f92351i = (short) 0;
                if ((this.f92348f & 4) != 0) {
                    return -1L;
                }
                m75987a();
            }
        }

        @Override // okio.Source
        /* renamed from: timeout */
        public Timeout getTimeout() {
            return this.f92346d.getTimeout();
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }
    }
}
