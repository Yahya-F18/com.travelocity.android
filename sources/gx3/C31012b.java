package gx3;

import fx3.C28497d;
import hx3.EnumC33276a;
import hx3.EnumC33277b;
import hx3.EnumC33278c;
import hx3.EnumC33279d;
import hx3.EnumC33280e;
import ix3.C35737a;
import ix3.InterfaceC35738b;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import jx3.AbstractC38424g;
import jx3.C38418a;
import jx3.C38419b;
import jx3.C38427j;
import jx3.InterfaceC38423f;
import kx3.InterfaceC42354a;
import kx3.InterfaceC42355b;
import kx3.InterfaceC42356c;
import kx3.InterfaceC42361h;
import kx3.InterfaceC42362i;
import lx3.C45592b;
import lx3.InterfaceC45591a;
import mx3.C53337a;
import mx3.C53339c;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.java_websocket.exceptions.IncompleteException;
import org.java_websocket.exceptions.InvalidDataException;
import org.java_websocket.exceptions.InvalidFrameException;
import org.java_websocket.exceptions.InvalidHandshakeException;
import org.java_websocket.exceptions.LimitExceededException;
import org.java_websocket.exceptions.NotSendableException;
import sx3.C70231b;
import sx3.InterfaceC70230a;

/* compiled from: Draft_6455.java */
/* renamed from: gx3.b */
/* loaded from: classes11.dex */
public class C31012b extends AbstractC31011a {

    /* renamed from: c */
    public final InterfaceC70230a f116048c;

    /* renamed from: d */
    public InterfaceC35738b f116049d;

    /* renamed from: e */
    public InterfaceC35738b f116050e;

    /* renamed from: f */
    public List<InterfaceC35738b> f116051f;

    /* renamed from: g */
    public InterfaceC35738b f116052g;

    /* renamed from: h */
    public InterfaceC45591a f116053h;

    /* renamed from: i */
    public List<InterfaceC45591a> f116054i;

    /* renamed from: j */
    public InterfaceC38423f f116055j;

    /* renamed from: k */
    public final List<ByteBuffer> f116056k;

    /* renamed from: l */
    public ByteBuffer f116057l;

    /* renamed from: m */
    public final SecureRandom f116058m;

    /* renamed from: n */
    public int f116059n;

    /* compiled from: Draft_6455.java */
    /* renamed from: gx3.b$a */
    public class a {

        /* renamed from: a */
        public int f116060a;

        /* renamed from: b */
        public int f116061b;

        public a(int i14, int i15) {
            this.f116060a = i14;
            this.f116061b = i15;
        }

        /* renamed from: c */
        public final int m92503c() {
            return this.f116060a;
        }

        /* renamed from: d */
        public final int m92504d() {
            return this.f116061b;
        }
    }

    public C31012b() {
        this(Collections.EMPTY_LIST);
    }

    /* renamed from: A */
    public final void m92470A() throws LimitExceededException {
        long jM92476G = m92476G();
        if (jM92476G <= this.f116059n) {
            return;
        }
        m92471B();
        this.f116048c.mo219069c("Payload limit reached. Allowed: {} Current: {}", Integer.valueOf(this.f116059n), Long.valueOf(jM92476G));
        throw new LimitExceededException(this.f116059n);
    }

    /* renamed from: B */
    public final void m92471B() {
        synchronized (this.f116056k) {
            this.f116056k.clear();
        }
    }

    /* renamed from: C */
    public final EnumC33277b m92472C(String str) {
        for (InterfaceC45591a interfaceC45591a : this.f116054i) {
            if (interfaceC45591a.mo143555b(str)) {
                this.f116053h = interfaceC45591a;
                this.f116048c.mo219073g("acceptHandshake - Matching protocol found: {}", interfaceC45591a);
                return EnumC33277b.MATCHED;
            }
        }
        return EnumC33277b.NOT_MATCHED;
    }

    /* renamed from: D */
    public final ByteBuffer m92473D(InterfaceC38423f interfaceC38423f) {
        ByteBuffer byteBufferMo114920a = interfaceC38423f.mo114920a();
        int i14 = 0;
        boolean z14 = this.f116046a == EnumC33280e.CLIENT;
        int iM92486Q = m92486Q(byteBufferMo114920a);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate((iM92486Q > 1 ? iM92486Q + 1 : iM92486Q) + 1 + (z14 ? 4 : 0) + byteBufferMo114920a.remaining());
        byte bM92474E = (byte) (m92474E(interfaceC38423f.mo114931d()) | ((byte) (interfaceC38423f.mo114933f() ? -128 : 0)));
        if (interfaceC38423f.mo114929b()) {
            bM92474E = (byte) (bM92474E | m92484O(1));
        }
        if (interfaceC38423f.mo114930c()) {
            bM92474E = (byte) (bM92474E | m92484O(2));
        }
        if (interfaceC38423f.mo114932e()) {
            bM92474E = (byte) (m92484O(3) | bM92474E);
        }
        byteBufferAllocate.put(bM92474E);
        byte[] bArrM92494Y = m92494Y(byteBufferMo114920a.remaining(), iM92486Q);
        if (iM92486Q == 1) {
            byteBufferAllocate.put((byte) (bArrM92494Y[0] | m92480K(z14)));
        } else if (iM92486Q == 2) {
            byteBufferAllocate.put((byte) (m92480K(z14) | 126));
            byteBufferAllocate.put(bArrM92494Y);
        } else {
            if (iM92486Q != 8) {
                throw new IllegalStateException("Size representation not supported/specified");
            }
            byteBufferAllocate.put((byte) (m92480K(z14) | Byte.MAX_VALUE));
            byteBufferAllocate.put(bArrM92494Y);
        }
        if (z14) {
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(4);
            byteBufferAllocate2.putInt(this.f116058m.nextInt());
            byteBufferAllocate.put(byteBufferAllocate2.array());
            while (byteBufferMo114920a.hasRemaining()) {
                byteBufferAllocate.put((byte) (byteBufferMo114920a.get() ^ byteBufferAllocate2.get(i14 % 4)));
                i14++;
            }
        } else {
            byteBufferAllocate.put(byteBufferMo114920a);
            byteBufferMo114920a.flip();
        }
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }

    /* renamed from: E */
    public final byte m92474E(EnumC33278c enumC33278c) {
        if (enumC33278c == EnumC33278c.CONTINUOUS) {
            return (byte) 0;
        }
        if (enumC33278c == EnumC33278c.TEXT) {
            return (byte) 1;
        }
        if (enumC33278c == EnumC33278c.BINARY) {
            return (byte) 2;
        }
        if (enumC33278c == EnumC33278c.CLOSING) {
            return (byte) 8;
        }
        if (enumC33278c == EnumC33278c.PING) {
            return (byte) 9;
        }
        if (enumC33278c == EnumC33278c.PONG) {
            return (byte) 10;
        }
        throw new IllegalArgumentException("Don't know how to handle " + enumC33278c.toString());
    }

    /* renamed from: F */
    public final String m92475F(String str) throws NoSuchAlgorithmException {
        try {
            return C53337a.m167176g(MessageDigest.getInstance("SHA1").digest((str.trim() + WebSocketProtocol.ACCEPT_MAGIC).getBytes()));
        } catch (NoSuchAlgorithmException e14) {
            throw new IllegalStateException(e14);
        }
    }

    /* renamed from: G */
    public final long m92476G() {
        long jLimit;
        synchronized (this.f116056k) {
            try {
                jLimit = 0;
                while (this.f116056k.iterator().hasNext()) {
                    jLimit += r5.next().limit();
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return jLimit;
    }

    /* renamed from: H */
    public InterfaceC35738b m92477H() {
        return this.f116049d;
    }

    /* renamed from: I */
    public List<InterfaceC35738b> m92478I() {
        return this.f116051f;
    }

    /* renamed from: J */
    public List<InterfaceC45591a> m92479J() {
        return this.f116054i;
    }

    /* renamed from: K */
    public final byte m92480K(boolean z14) {
        return z14 ? Byte.MIN_VALUE : (byte) 0;
    }

    /* renamed from: L */
    public int m92481L() {
        return this.f116059n;
    }

    /* renamed from: M */
    public final ByteBuffer m92482M() throws LimitExceededException {
        ByteBuffer byteBufferAllocate;
        synchronized (this.f116056k) {
            try {
                long jLimit = 0;
                while (this.f116056k.iterator().hasNext()) {
                    jLimit += r1.next().limit();
                }
                m92470A();
                byteBufferAllocate = ByteBuffer.allocate((int) jLimit);
                Iterator<ByteBuffer> it = this.f116056k.iterator();
                while (it.hasNext()) {
                    byteBufferAllocate.put(it.next());
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }

    /* renamed from: N */
    public InterfaceC45591a m92483N() {
        return this.f116053h;
    }

    /* renamed from: O */
    public final byte m92484O(int i14) {
        if (i14 == 1) {
            return (byte) 64;
        }
        if (i14 != 2) {
            return i14 != 3 ? (byte) 0 : (byte) 16;
        }
        return (byte) 32;
    }

    /* renamed from: P */
    public final String m92485P() {
        Calendar calendar = Calendar.getInstance();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss z", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return simpleDateFormat.format(calendar.getTime());
    }

    /* renamed from: Q */
    public final int m92486Q(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() <= 125) {
            return 1;
        }
        return byteBuffer.remaining() <= 65535 ? 2 : 8;
    }

    /* renamed from: R */
    public final void m92487R(C28497d c28497d, RuntimeException runtimeException) {
        this.f116048c.error("Runtime exception during onWebsocketMessage", runtimeException);
        c28497d.m84933v().onWebsocketError(c28497d, runtimeException);
    }

    /* renamed from: S */
    public final void m92488S(C28497d c28497d, InterfaceC38423f interfaceC38423f) {
        try {
            c28497d.m84933v().onWebsocketMessage(c28497d, interfaceC38423f.mo114920a());
        } catch (RuntimeException e14) {
            m92487R(c28497d, e14);
        }
    }

    /* renamed from: T */
    public final void m92489T(C28497d c28497d, InterfaceC38423f interfaceC38423f) {
        int iM114923o;
        String strM114924p;
        if (interfaceC38423f instanceof C38419b) {
            C38419b c38419b = (C38419b) interfaceC38423f;
            iM114923o = c38419b.m114923o();
            strM114924p = c38419b.m114924p();
        } else {
            iM114923o = 1005;
            strM114924p = "";
        }
        if (c28497d.m84931t() == EnumC33279d.CLOSING) {
            c28497d.m84917f(iM114923o, strM114924p, true);
        } else if (mo92461l() == EnumC33276a.TWOWAY) {
            c28497d.m84914c(iM114923o, strM114924p, true);
        } else {
            c28497d.m84925n(iM114923o, strM114924p, false);
        }
    }

    /* renamed from: U */
    public final void m92490U(C28497d c28497d, InterfaceC38423f interfaceC38423f, EnumC33278c enumC33278c) throws InvalidDataException {
        EnumC33278c enumC33278c2 = EnumC33278c.CONTINUOUS;
        if (enumC33278c != enumC33278c2) {
            m92492W(interfaceC38423f);
        } else if (interfaceC38423f.mo114933f()) {
            m92491V(c28497d, interfaceC38423f);
        } else if (this.f116055j == null) {
            this.f116048c.error("Protocol error: Continuous frame sequence was not started.");
            throw new InvalidDataException(1002, "Continuous frame sequence was not started.");
        }
        if (enumC33278c == EnumC33278c.TEXT && !C53339c.m167184b(interfaceC38423f.mo114920a())) {
            this.f116048c.error("Protocol error: Payload is not UTF8");
            throw new InvalidDataException(1007);
        }
        if (enumC33278c != enumC33278c2 || this.f116055j == null) {
            return;
        }
        m92500z(interfaceC38423f.mo114920a());
    }

    /* renamed from: V */
    public final void m92491V(C28497d c28497d, InterfaceC38423f interfaceC38423f) throws InvalidDataException {
        if (this.f116055j == null) {
            this.f116048c.mo219071e("Protocol error: Previous continuous frame sequence not completed.");
            throw new InvalidDataException(1002, "Continuous frame sequence was not started.");
        }
        m92500z(interfaceC38423f.mo114920a());
        m92470A();
        if (this.f116055j.mo114931d() == EnumC33278c.TEXT) {
            ((AbstractC38424g) this.f116055j).mo114922j(m92482M());
            ((AbstractC38424g) this.f116055j).mo114921h();
            try {
                c28497d.m84933v().onWebsocketMessage(c28497d, C53339c.m167187e(this.f116055j.mo114920a()));
            } catch (RuntimeException e14) {
                m92487R(c28497d, e14);
            }
        } else if (this.f116055j.mo114931d() == EnumC33278c.BINARY) {
            ((AbstractC38424g) this.f116055j).mo114922j(m92482M());
            ((AbstractC38424g) this.f116055j).mo114921h();
            try {
                c28497d.m84933v().onWebsocketMessage(c28497d, this.f116055j.mo114920a());
            } catch (RuntimeException e15) {
                m92487R(c28497d, e15);
            }
        }
        this.f116055j = null;
        m92471B();
    }

    /* renamed from: W */
    public final void m92492W(InterfaceC38423f interfaceC38423f) throws InvalidDataException {
        if (this.f116055j != null) {
            this.f116048c.mo219071e("Protocol error: Previous continuous frame sequence not completed.");
            throw new InvalidDataException(1002, "Previous continuous frame sequence not completed.");
        }
        this.f116055j = interfaceC38423f;
        m92500z(interfaceC38423f.mo114920a());
        m92470A();
    }

    /* renamed from: X */
    public final void m92493X(C28497d c28497d, InterfaceC38423f interfaceC38423f) throws InvalidDataException {
        try {
            c28497d.m84933v().onWebsocketMessage(c28497d, C53339c.m167187e(interfaceC38423f.mo114920a()));
        } catch (RuntimeException e14) {
            m92487R(c28497d, e14);
        }
    }

    /* renamed from: Y */
    public final byte[] m92494Y(long j14, int i14) {
        byte[] bArr = new byte[i14];
        int i15 = (i14 * 8) - 8;
        for (int i16 = 0; i16 < i14; i16++) {
            bArr[i16] = (byte) (j14 >>> (i15 - (i16 * 8)));
        }
        return bArr;
    }

    /* renamed from: Z */
    public final EnumC33278c m92495Z(byte b14) throws InvalidFrameException {
        if (b14 == 0) {
            return EnumC33278c.CONTINUOUS;
        }
        if (b14 == 1) {
            return EnumC33278c.TEXT;
        }
        if (b14 == 2) {
            return EnumC33278c.BINARY;
        }
        switch (b14) {
            case 8:
                return EnumC33278c.CLOSING;
            case 9:
                return EnumC33278c.PING;
            case 10:
                return EnumC33278c.PONG;
            default:
                throw new InvalidFrameException("Unknown opcode " + ((int) b14));
        }
    }

    @Override // gx3.AbstractC31011a
    /* renamed from: a */
    public EnumC33277b mo92450a(InterfaceC42354a interfaceC42354a, InterfaceC42361h interfaceC42361h) throws InvalidHandshakeException {
        if (!m92452c(interfaceC42361h)) {
            this.f116048c.mo219071e("acceptHandshakeAsClient - Missing/wrong upgrade or connection in handshake.");
            return EnumC33277b.NOT_MATCHED;
        }
        if (!interfaceC42354a.mo133461e("Sec-WebSocket-Key") || !interfaceC42361h.mo133461e("Sec-WebSocket-Accept")) {
            this.f116048c.mo219071e("acceptHandshakeAsClient - Missing Sec-WebSocket-Key or Sec-WebSocket-Accept");
            return EnumC33277b.NOT_MATCHED;
        }
        if (!m92475F(interfaceC42354a.mo133460d("Sec-WebSocket-Key")).equals(interfaceC42361h.mo133460d("Sec-WebSocket-Accept"))) {
            this.f116048c.mo219071e("acceptHandshakeAsClient - Wrong key for Sec-WebSocket-Key.");
            return EnumC33277b.NOT_MATCHED;
        }
        EnumC33277b enumC33277b = EnumC33277b.NOT_MATCHED;
        String strMo133460d = interfaceC42361h.mo133460d("Sec-WebSocket-Extensions");
        Iterator<InterfaceC35738b> it = this.f116051f.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            InterfaceC35738b next = it.next();
            if (next.mo106919d(strMo133460d)) {
                this.f116049d = next;
                enumC33277b = EnumC33277b.MATCHED;
                this.f116048c.mo219073g("acceptHandshakeAsClient - Matching extension found: {}", next);
                break;
            }
        }
        EnumC33277b enumC33277bM92472C = m92472C(interfaceC42361h.mo133460d("Sec-WebSocket-Protocol"));
        EnumC33277b enumC33277b2 = EnumC33277b.MATCHED;
        if (enumC33277bM92472C == enumC33277b2 && enumC33277b == enumC33277b2) {
            return enumC33277b2;
        }
        this.f116048c.mo219071e("acceptHandshakeAsClient - No matching extension or protocol found.");
        return EnumC33277b.NOT_MATCHED;
    }

    /* renamed from: a0 */
    public final InterfaceC38423f m92496a0(ByteBuffer byteBuffer) throws IncompleteException, InvalidDataException {
        C31012b c31012b;
        ByteBuffer byteBuffer2;
        if (byteBuffer == null) {
            throw new IllegalArgumentException();
        }
        int iRemaining = byteBuffer.remaining();
        int iM92504d = 2;
        m92498c0(iRemaining, 2);
        byte b14 = byteBuffer.get();
        boolean z14 = (b14 >> 8) != 0;
        boolean z15 = (b14 & 64) != 0;
        boolean z16 = (b14 & 32) != 0;
        boolean z17 = (b14 & 16) != 0;
        byte b15 = byteBuffer.get();
        boolean z18 = (b15 & Byte.MIN_VALUE) != 0;
        int iM92503c = (byte) (b15 & Byte.MAX_VALUE);
        EnumC33278c enumC33278cM92495Z = m92495Z((byte) (b14 & 15));
        if (iM92503c < 0 || iM92503c > 125) {
            c31012b = this;
            byteBuffer2 = byteBuffer;
            a aVarM92499d0 = c31012b.m92499d0(byteBuffer2, enumC33278cM92495Z, iM92503c, iRemaining, 2);
            iM92503c = aVarM92499d0.m92503c();
            iM92504d = aVarM92499d0.m92504d();
        } else {
            c31012b = this;
            byteBuffer2 = byteBuffer;
        }
        c31012b.m92497b0(iM92503c);
        c31012b.m92498c0(iRemaining, iM92504d + (z18 ? 4 : 0) + iM92503c);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(c31012b.m92453d(iM92503c));
        if (z18) {
            byte[] bArr = new byte[4];
            byteBuffer2.get(bArr);
            for (int i14 = 0; i14 < iM92503c; i14++) {
                byteBufferAllocate.put((byte) (byteBuffer2.get() ^ bArr[i14 % 4]));
            }
        } else {
            byteBufferAllocate.put(byteBuffer2.array(), byteBuffer2.position(), byteBufferAllocate.limit());
            byteBuffer2.position(byteBuffer2.position() + byteBufferAllocate.limit());
        }
        AbstractC38424g abstractC38424gM114934g = AbstractC38424g.m114934g(enumC33278cM92495Z);
        abstractC38424gM114934g.m114935i(z14);
        abstractC38424gM114934g.m114936k(z15);
        abstractC38424gM114934g.m114937l(z16);
        abstractC38424gM114934g.m114938m(z17);
        byteBufferAllocate.flip();
        abstractC38424gM114934g.mo114922j(byteBufferAllocate);
        if (abstractC38424gM114934g.mo114931d() != EnumC33278c.CONTINUOUS) {
            if (abstractC38424gM114934g.mo114929b() || abstractC38424gM114934g.mo114930c() || abstractC38424gM114934g.mo114932e()) {
                c31012b.f116052g = c31012b.m92477H();
            } else {
                c31012b.f116052g = c31012b.f116050e;
            }
        }
        if (c31012b.f116052g == null) {
            c31012b.f116052g = c31012b.f116050e;
        }
        c31012b.f116052g.mo106923h(abstractC38424gM114934g);
        c31012b.f116052g.mo106918c(abstractC38424gM114934g);
        if (c31012b.f116048c.mo219072f()) {
            c31012b.f116048c.mo219069c("afterDecoding({}): {}", Integer.valueOf(abstractC38424gM114934g.mo114920a().remaining()), abstractC38424gM114934g.mo114920a().remaining() > 1000 ? "too big to display" : new String(abstractC38424gM114934g.mo114920a().array()));
        }
        abstractC38424gM114934g.mo114921h();
        return abstractC38424gM114934g;
    }

    @Override // gx3.AbstractC31011a
    /* renamed from: b */
    public EnumC33277b mo92451b(InterfaceC42354a interfaceC42354a) throws InvalidHandshakeException {
        if (m92465r(interfaceC42354a) != 13) {
            this.f116048c.mo219071e("acceptHandshakeAsServer - Wrong websocket version.");
            return EnumC33277b.NOT_MATCHED;
        }
        EnumC33277b enumC33277b = EnumC33277b.NOT_MATCHED;
        String strMo133460d = interfaceC42354a.mo133460d("Sec-WebSocket-Extensions");
        Iterator<InterfaceC35738b> it = this.f116051f.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            InterfaceC35738b next = it.next();
            if (next.mo106921f(strMo133460d)) {
                this.f116049d = next;
                enumC33277b = EnumC33277b.MATCHED;
                this.f116048c.mo219073g("acceptHandshakeAsServer - Matching extension found: {}", next);
                break;
            }
        }
        EnumC33277b enumC33277bM92472C = m92472C(interfaceC42354a.mo133460d("Sec-WebSocket-Protocol"));
        EnumC33277b enumC33277b2 = EnumC33277b.MATCHED;
        if (enumC33277bM92472C == enumC33277b2 && enumC33277b == enumC33277b2) {
            return enumC33277b2;
        }
        this.f116048c.mo219071e("acceptHandshakeAsServer - No matching extension or protocol found.");
        return EnumC33277b.NOT_MATCHED;
    }

    /* renamed from: b0 */
    public final void m92497b0(long j14) throws LimitExceededException {
        if (j14 > 2147483647L) {
            this.f116048c.mo219071e("Limit exedeed: Payloadsize is to big...");
            throw new LimitExceededException("Payloadsize is to big...");
        }
        int i14 = this.f116059n;
        if (j14 > i14) {
            this.f116048c.mo219069c("Payload limit reached. Allowed: {} Current: {}", Integer.valueOf(i14), Long.valueOf(j14));
            throw new LimitExceededException("Payload limit reached.", this.f116059n);
        }
        if (j14 >= 0) {
            return;
        }
        this.f116048c.mo219071e("Limit underflow: Payloadsize is to little...");
        throw new LimitExceededException("Payloadsize is to little...");
    }

    /* renamed from: c0 */
    public final void m92498c0(int i14, int i15) throws IncompleteException {
        if (i14 >= i15) {
            return;
        }
        this.f116048c.mo219071e("Incomplete frame: maxpacketsize < realpacketsize");
        throw new IncompleteException(i15);
    }

    /* renamed from: d0 */
    public final a m92499d0(ByteBuffer byteBuffer, EnumC33278c enumC33278c, int i14, int i15, int i16) throws IncompleteException, LimitExceededException, InvalidFrameException {
        int i17;
        int iIntValue;
        if (enumC33278c == EnumC33278c.PING || enumC33278c == EnumC33278c.PONG || enumC33278c == EnumC33278c.CLOSING) {
            this.f116048c.mo219071e("Invalid frame: more than 125 octets");
            throw new InvalidFrameException("more than 125 octets");
        }
        if (i14 == 126) {
            i17 = i16 + 2;
            m92498c0(i15, i17);
            iIntValue = new BigInteger(new byte[]{0, byteBuffer.get(), byteBuffer.get()}).intValue();
        } else {
            i17 = i16 + 8;
            m92498c0(i15, i17);
            byte[] bArr = new byte[8];
            for (int i18 = 0; i18 < 8; i18++) {
                bArr[i18] = byteBuffer.get();
            }
            long jLongValue = new BigInteger(bArr).longValue();
            m92497b0(jLongValue);
            iIntValue = (int) jLongValue;
        }
        return new a(iIntValue, i17);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C31012b c31012b = (C31012b) obj;
            if (this.f116059n != c31012b.m92481L()) {
                return false;
            }
            InterfaceC35738b interfaceC35738b = this.f116049d;
            if (interfaceC35738b == null ? c31012b.m92477H() != null : !interfaceC35738b.equals(c31012b.m92477H())) {
                return false;
            }
            InterfaceC45591a interfaceC45591a = this.f116053h;
            if (interfaceC45591a != null) {
                return interfaceC45591a.equals(c31012b.m92483N());
            }
            if (c31012b.m92483N() == null) {
                return true;
            }
        }
        return false;
    }

    @Override // gx3.AbstractC31011a
    /* renamed from: f */
    public AbstractC31011a mo92455f() {
        ArrayList arrayList = new ArrayList();
        Iterator<InterfaceC35738b> it = m92478I().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().mo106916a());
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<InterfaceC45591a> it4 = m92479J().iterator();
        while (it4.hasNext()) {
            arrayList2.add(it4.next().mo143554a());
        }
        return new C31012b(arrayList, arrayList2, this.f116059n);
    }

    @Override // gx3.AbstractC31011a
    /* renamed from: g */
    public ByteBuffer mo92456g(InterfaceC38423f interfaceC38423f) {
        m92477H().mo106917b(interfaceC38423f);
        if (this.f116048c.mo219072f()) {
            this.f116048c.mo219069c("afterEnconding({}): {}", Integer.valueOf(interfaceC38423f.mo114920a().remaining()), interfaceC38423f.mo114920a().remaining() > 1000 ? "too big to display" : new String(interfaceC38423f.mo114920a().array()));
        }
        return m92473D(interfaceC38423f);
    }

    @Override // gx3.AbstractC31011a
    /* renamed from: h */
    public List<InterfaceC38423f> mo92457h(String str, boolean z14) {
        C38427j c38427j = new C38427j();
        c38427j.mo114922j(ByteBuffer.wrap(C53339c.m167188f(str)));
        c38427j.m114939n(z14);
        try {
            c38427j.mo114921h();
            return Collections.singletonList(c38427j);
        } catch (InvalidDataException e14) {
            throw new NotSendableException(e14);
        }
    }

    public int hashCode() {
        InterfaceC35738b interfaceC35738b = this.f116049d;
        int iHashCode = (interfaceC35738b != null ? interfaceC35738b.hashCode() : 0) * 31;
        InterfaceC45591a interfaceC45591a = this.f116053h;
        int iHashCode2 = interfaceC45591a != null ? interfaceC45591a.hashCode() : 0;
        int i14 = this.f116059n;
        return ((iHashCode + iHashCode2) * 31) + (i14 ^ (i14 >>> 32));
    }

    @Override // gx3.AbstractC31011a
    /* renamed from: i */
    public List<InterfaceC38423f> mo92458i(ByteBuffer byteBuffer, boolean z14) {
        C38418a c38418a = new C38418a();
        c38418a.mo114922j(byteBuffer);
        c38418a.m114939n(z14);
        try {
            c38418a.mo114921h();
            return Collections.singletonList(c38418a);
        } catch (InvalidDataException e14) {
            throw new NotSendableException(e14);
        }
    }

    @Override // gx3.AbstractC31011a
    /* renamed from: l */
    public EnumC33276a mo92461l() {
        return EnumC33276a.TWOWAY;
    }

    @Override // gx3.AbstractC31011a
    /* renamed from: m */
    public InterfaceC42355b mo92462m(InterfaceC42355b interfaceC42355b) {
        interfaceC42355b.put("Upgrade", "websocket");
        interfaceC42355b.put("Connection", "Upgrade");
        byte[] bArr = new byte[16];
        this.f116058m.nextBytes(bArr);
        interfaceC42355b.put("Sec-WebSocket-Key", C53337a.m167176g(bArr));
        interfaceC42355b.put("Sec-WebSocket-Version", "13");
        StringBuilder sb4 = new StringBuilder();
        for (InterfaceC35738b interfaceC35738b : this.f116051f) {
            if (interfaceC35738b.mo106922g() != null && interfaceC35738b.mo106922g().length() != 0) {
                if (sb4.length() > 0) {
                    sb4.append(", ");
                }
                sb4.append(interfaceC35738b.mo106922g());
            }
        }
        if (sb4.length() != 0) {
            interfaceC42355b.put("Sec-WebSocket-Extensions", sb4.toString());
        }
        StringBuilder sb5 = new StringBuilder();
        for (InterfaceC45591a interfaceC45591a : this.f116054i) {
            if (interfaceC45591a.mo143556c().length() != 0) {
                if (sb5.length() > 0) {
                    sb5.append(", ");
                }
                sb5.append(interfaceC45591a.mo143556c());
            }
        }
        if (sb5.length() != 0) {
            interfaceC42355b.put("Sec-WebSocket-Protocol", sb5.toString());
        }
        return interfaceC42355b;
    }

    @Override // gx3.AbstractC31011a
    /* renamed from: n */
    public InterfaceC42356c mo92463n(InterfaceC42354a interfaceC42354a, InterfaceC42362i interfaceC42362i) throws InvalidHandshakeException {
        interfaceC42362i.put("Upgrade", "websocket");
        interfaceC42362i.put("Connection", interfaceC42354a.mo133460d("Connection"));
        String strMo133460d = interfaceC42354a.mo133460d("Sec-WebSocket-Key");
        if (strMo133460d == null || "".equals(strMo133460d)) {
            throw new InvalidHandshakeException("missing Sec-WebSocket-Key");
        }
        interfaceC42362i.put("Sec-WebSocket-Accept", m92475F(strMo133460d));
        if (m92477H().mo106920e().length() != 0) {
            interfaceC42362i.put("Sec-WebSocket-Extensions", m92477H().mo106920e());
        }
        if (m92483N() != null && m92483N().mo143556c().length() != 0) {
            interfaceC42362i.put("Sec-WebSocket-Protocol", m92483N().mo143556c());
        }
        interfaceC42362i.mo133458c("Web Socket Protocol Handshake");
        interfaceC42362i.put("Server", "TooTallNate Java-WebSocket");
        interfaceC42362i.put("Date", m92485P());
        return interfaceC42362i;
    }

    @Override // gx3.AbstractC31011a
    /* renamed from: o */
    public void mo92464o(C28497d c28497d, InterfaceC38423f interfaceC38423f) throws InvalidDataException {
        EnumC33278c enumC33278cMo114931d = interfaceC38423f.mo114931d();
        if (enumC33278cMo114931d == EnumC33278c.CLOSING) {
            m92489T(c28497d, interfaceC38423f);
            return;
        }
        if (enumC33278cMo114931d == EnumC33278c.PING) {
            c28497d.m84933v().onWebsocketPing(c28497d, interfaceC38423f);
            return;
        }
        if (enumC33278cMo114931d == EnumC33278c.PONG) {
            c28497d.m84909L();
            c28497d.m84933v().onWebsocketPong(c28497d, interfaceC38423f);
            return;
        }
        if (!interfaceC38423f.mo114933f() || enumC33278cMo114931d == EnumC33278c.CONTINUOUS) {
            m92490U(c28497d, interfaceC38423f, enumC33278cMo114931d);
            return;
        }
        if (this.f116055j != null) {
            this.f116048c.error("Protocol error: Continuous frame sequence not completed.");
            throw new InvalidDataException(1002, "Continuous frame sequence not completed.");
        }
        if (enumC33278cMo114931d == EnumC33278c.TEXT) {
            m92493X(c28497d, interfaceC38423f);
        } else if (enumC33278cMo114931d == EnumC33278c.BINARY) {
            m92488S(c28497d, interfaceC38423f);
        } else {
            this.f116048c.error("non control or continious frame expected");
            throw new InvalidDataException(1002, "non control or continious frame expected");
        }
    }

    @Override // gx3.AbstractC31011a
    /* renamed from: s */
    public void mo92466s() {
        this.f116057l = null;
        InterfaceC35738b interfaceC35738b = this.f116049d;
        if (interfaceC35738b != null) {
            interfaceC35738b.reset();
        }
        this.f116049d = new C35737a();
        this.f116053h = null;
    }

    @Override // gx3.AbstractC31011a
    public String toString() {
        String string = super.toString();
        if (m92477H() != null) {
            string = string + " extension: " + m92477H().toString();
        }
        if (m92483N() != null) {
            string = string + " protocol: " + m92483N().toString();
        }
        return string + " max frame size: " + this.f116059n;
    }

    @Override // gx3.AbstractC31011a
    /* renamed from: u */
    public List<InterfaceC38423f> mo92468u(ByteBuffer byteBuffer) throws InvalidDataException {
        LinkedList linkedList;
        while (true) {
            linkedList = new LinkedList();
            if (this.f116057l == null) {
                break;
            }
            try {
                byteBuffer.mark();
                int iRemaining = byteBuffer.remaining();
                int iRemaining2 = this.f116057l.remaining();
                if (iRemaining2 > iRemaining) {
                    this.f116057l.put(byteBuffer.array(), byteBuffer.position(), iRemaining);
                    byteBuffer.position(byteBuffer.position() + iRemaining);
                    return Collections.EMPTY_LIST;
                }
                this.f116057l.put(byteBuffer.array(), byteBuffer.position(), iRemaining2);
                byteBuffer.position(byteBuffer.position() + iRemaining2);
                linkedList.add(m92496a0((ByteBuffer) this.f116057l.duplicate().position(0)));
                this.f116057l = null;
            } catch (IncompleteException e14) {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(m92453d(e14.m182408a()));
                this.f116057l.rewind();
                byteBufferAllocate.put(this.f116057l);
                this.f116057l = byteBufferAllocate;
            }
        }
        while (byteBuffer.hasRemaining()) {
            byteBuffer.mark();
            try {
                linkedList.add(m92496a0(byteBuffer));
            } catch (IncompleteException e15) {
                byteBuffer.reset();
                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(m92453d(e15.m182408a()));
                this.f116057l = byteBufferAllocate2;
                byteBufferAllocate2.put(byteBuffer);
            }
        }
        return linkedList;
    }

    /* renamed from: z */
    public final void m92500z(ByteBuffer byteBuffer) {
        synchronized (this.f116056k) {
            this.f116056k.add(byteBuffer);
        }
    }

    public C31012b(List<InterfaceC35738b> list) {
        this(list, Collections.singletonList(new C45592b("")));
    }

    public C31012b(List<InterfaceC35738b> list, List<InterfaceC45591a> list2) {
        this(list, list2, Integer.MAX_VALUE);
    }

    public C31012b(List<InterfaceC35738b> list, List<InterfaceC45591a> list2, int i14) {
        this.f116048c = C70231b.m219083i(C31012b.class);
        this.f116049d = new C35737a();
        this.f116050e = new C35737a();
        this.f116058m = new SecureRandom();
        if (list != null && list2 != null && i14 >= 1) {
            this.f116051f = new ArrayList(list.size());
            this.f116054i = new ArrayList(list2.size());
            this.f116056k = new ArrayList();
            Iterator<InterfaceC35738b> it = list.iterator();
            boolean z14 = false;
            while (it.hasNext()) {
                if (it.next().getClass().equals(C35737a.class)) {
                    z14 = true;
                }
            }
            this.f116051f.addAll(list);
            if (!z14) {
                List<InterfaceC35738b> list3 = this.f116051f;
                list3.add(list3.size(), this.f116049d);
            }
            this.f116054i.addAll(list2);
            this.f116059n = i14;
            this.f116052g = null;
            return;
        }
        throw new IllegalArgumentException();
    }
}
