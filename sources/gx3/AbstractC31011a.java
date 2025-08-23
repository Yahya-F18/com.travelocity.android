package gx3;

import fx3.C28497d;
import hx3.EnumC33276a;
import hx3.EnumC33277b;
import hx3.EnumC33278c;
import hx3.EnumC33280e;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import jx3.AbstractC38424g;
import jx3.C38418a;
import jx3.C38420c;
import jx3.C38427j;
import jx3.InterfaceC38423f;
import kx3.C42357d;
import kx3.C42358e;
import kx3.InterfaceC42354a;
import kx3.InterfaceC42355b;
import kx3.InterfaceC42356c;
import kx3.InterfaceC42359f;
import kx3.InterfaceC42361h;
import kx3.InterfaceC42362i;
import mx3.C53339c;
import org.java_websocket.exceptions.IncompleteHandshakeException;
import org.java_websocket.exceptions.InvalidDataException;
import org.java_websocket.exceptions.InvalidHandshakeException;

/* compiled from: Draft.java */
/* renamed from: gx3.a */
/* loaded from: classes11.dex */
public abstract class AbstractC31011a {

    /* renamed from: a */
    public EnumC33280e f116046a = null;

    /* renamed from: b */
    public EnumC33278c f116047b = null;

    /* renamed from: p */
    public static ByteBuffer m92445p(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
        byte b14 = 48;
        while (byteBuffer.hasRemaining()) {
            byte b15 = byteBuffer.get();
            byteBufferAllocate.put(b15);
            if (b14 == 13 && b15 == 10) {
                byteBufferAllocate.limit(byteBufferAllocate.position() - 2);
                byteBufferAllocate.position(0);
                return byteBufferAllocate;
            }
            b14 = b15;
        }
        byteBuffer.position(byteBuffer.position() - byteBufferAllocate.position());
        return null;
    }

    /* renamed from: q */
    public static String m92446q(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferM92445p = m92445p(byteBuffer);
        if (byteBufferM92445p == null) {
            return null;
        }
        return C53339c.m167186d(byteBufferM92445p.array(), 0, byteBufferM92445p.limit());
    }

    /* renamed from: w */
    public static InterfaceC42356c m92447w(ByteBuffer byteBuffer, EnumC33280e enumC33280e) throws InvalidHandshakeException {
        String strM92446q = m92446q(byteBuffer);
        if (strM92446q == null) {
            throw new IncompleteHandshakeException(byteBuffer.capacity() + 128);
        }
        String[] strArrSplit = strM92446q.split(" ", 3);
        if (strArrSplit.length != 3) {
            throw new InvalidHandshakeException();
        }
        InterfaceC42356c interfaceC42356cM92448x = enumC33280e == EnumC33280e.CLIENT ? m92448x(strArrSplit, strM92446q) : m92449y(strArrSplit, strM92446q);
        String strM92446q2 = m92446q(byteBuffer);
        while (strM92446q2 != null && strM92446q2.length() > 0) {
            String[] strArrSplit2 = strM92446q2.split(":", 2);
            if (strArrSplit2.length != 2) {
                throw new InvalidHandshakeException("not an http header");
            }
            if (interfaceC42356cM92448x.mo133461e(strArrSplit2[0])) {
                interfaceC42356cM92448x.put(strArrSplit2[0], interfaceC42356cM92448x.mo133460d(strArrSplit2[0]) + "; " + strArrSplit2[1].replaceFirst("^ +", ""));
            } else {
                interfaceC42356cM92448x.put(strArrSplit2[0], strArrSplit2[1].replaceFirst("^ +", ""));
            }
            strM92446q2 = m92446q(byteBuffer);
        }
        if (strM92446q2 != null) {
            return interfaceC42356cM92448x;
        }
        throw new IncompleteHandshakeException();
    }

    /* renamed from: x */
    public static InterfaceC42356c m92448x(String[] strArr, String str) throws InvalidHandshakeException {
        if (!"101".equals(strArr[1])) {
            throw new InvalidHandshakeException(String.format("Invalid status code received: %s Status line: %s", strArr[1], str));
        }
        if (!"HTTP/1.1".equalsIgnoreCase(strArr[0])) {
            throw new InvalidHandshakeException(String.format("Invalid status line received: %s Status line: %s", strArr[0], str));
        }
        C42358e c42358e = new C42358e();
        c42358e.mo133459h(Short.parseShort(strArr[1]));
        c42358e.mo133458c(strArr[2]);
        return c42358e;
    }

    /* renamed from: y */
    public static InterfaceC42356c m92449y(String[] strArr, String str) throws InvalidHandshakeException {
        if (!"GET".equalsIgnoreCase(strArr[0])) {
            throw new InvalidHandshakeException(String.format("Invalid request method received: %s Status line: %s", strArr[0], str));
        }
        if (!"HTTP/1.1".equalsIgnoreCase(strArr[2])) {
            throw new InvalidHandshakeException(String.format("Invalid status line received: %s Status line: %s", strArr[2], str));
        }
        C42357d c42357d = new C42357d();
        c42357d.mo133456b(strArr[1]);
        return c42357d;
    }

    /* renamed from: a */
    public abstract EnumC33277b mo92450a(InterfaceC42354a interfaceC42354a, InterfaceC42361h interfaceC42361h) throws InvalidHandshakeException;

    /* renamed from: b */
    public abstract EnumC33277b mo92451b(InterfaceC42354a interfaceC42354a) throws InvalidHandshakeException;

    /* renamed from: c */
    public boolean m92452c(InterfaceC42359f interfaceC42359f) {
        return interfaceC42359f.mo133460d("Upgrade").equalsIgnoreCase("websocket") && interfaceC42359f.mo133460d("Connection").toLowerCase(Locale.ENGLISH).contains("upgrade");
    }

    /* renamed from: d */
    public int m92453d(int i14) throws InvalidDataException {
        if (i14 >= 0) {
            return i14;
        }
        throw new InvalidDataException(1002, "Negative count");
    }

    /* renamed from: e */
    public List<InterfaceC38423f> m92454e(EnumC33278c enumC33278c, ByteBuffer byteBuffer, boolean z14) {
        AbstractC38424g c38418a;
        EnumC33278c enumC33278c2 = EnumC33278c.BINARY;
        if (enumC33278c != enumC33278c2 && enumC33278c != EnumC33278c.TEXT) {
            throw new IllegalArgumentException("Only Opcode.BINARY or  Opcode.TEXT are allowed");
        }
        if (this.f116047b != null) {
            c38418a = new C38420c();
        } else {
            this.f116047b = enumC33278c;
            c38418a = enumC33278c == enumC33278c2 ? new C38418a() : enumC33278c == EnumC33278c.TEXT ? new C38427j() : null;
        }
        c38418a.mo114922j(byteBuffer);
        c38418a.m114935i(z14);
        try {
            c38418a.mo114921h();
            if (z14) {
                this.f116047b = null;
            } else {
                this.f116047b = enumC33278c;
            }
            return Collections.singletonList(c38418a);
        } catch (InvalidDataException e14) {
            throw new IllegalArgumentException(e14);
        }
    }

    /* renamed from: f */
    public abstract AbstractC31011a mo92455f();

    /* renamed from: g */
    public abstract ByteBuffer mo92456g(InterfaceC38423f interfaceC38423f);

    /* renamed from: h */
    public abstract List<InterfaceC38423f> mo92457h(String str, boolean z14);

    /* renamed from: i */
    public abstract List<InterfaceC38423f> mo92458i(ByteBuffer byteBuffer, boolean z14);

    /* renamed from: j */
    public List<ByteBuffer> m92459j(InterfaceC42359f interfaceC42359f) {
        return m92460k(interfaceC42359f, true);
    }

    /* renamed from: k */
    public List<ByteBuffer> m92460k(InterfaceC42359f interfaceC42359f, boolean z14) {
        StringBuilder sb4 = new StringBuilder(100);
        if (interfaceC42359f instanceof InterfaceC42354a) {
            sb4.append("GET ");
            sb4.append(((InterfaceC42354a) interfaceC42359f).mo133455f());
            sb4.append(" HTTP/1.1");
        } else {
            if (!(interfaceC42359f instanceof InterfaceC42361h)) {
                throw new IllegalArgumentException("unknown role");
            }
            sb4.append("HTTP/1.1 101 ");
            sb4.append(((InterfaceC42361h) interfaceC42359f).mo133457a());
        }
        sb4.append("\r\n");
        Iterator<String> itMo133462g = interfaceC42359f.mo133462g();
        while (itMo133462g.hasNext()) {
            String next = itMo133462g.next();
            String strMo133460d = interfaceC42359f.mo133460d(next);
            sb4.append(next);
            sb4.append(": ");
            sb4.append(strMo133460d);
            sb4.append("\r\n");
        }
        sb4.append("\r\n");
        byte[] bArrM167183a = C53339c.m167183a(sb4.toString());
        byte[] content = z14 ? interfaceC42359f.getContent() : null;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate((content == null ? 0 : content.length) + bArrM167183a.length);
        byteBufferAllocate.put(bArrM167183a);
        if (content != null) {
            byteBufferAllocate.put(content);
        }
        byteBufferAllocate.flip();
        return Collections.singletonList(byteBufferAllocate);
    }

    /* renamed from: l */
    public abstract EnumC33276a mo92461l();

    /* renamed from: m */
    public abstract InterfaceC42355b mo92462m(InterfaceC42355b interfaceC42355b) throws InvalidHandshakeException;

    /* renamed from: n */
    public abstract InterfaceC42356c mo92463n(InterfaceC42354a interfaceC42354a, InterfaceC42362i interfaceC42362i) throws InvalidHandshakeException;

    /* renamed from: o */
    public abstract void mo92464o(C28497d c28497d, InterfaceC38423f interfaceC38423f) throws InvalidDataException;

    /* renamed from: r */
    public int m92465r(InterfaceC42359f interfaceC42359f) {
        String strMo133460d = interfaceC42359f.mo133460d("Sec-WebSocket-Version");
        if (strMo133460d.length() > 0) {
            try {
                return new Integer(strMo133460d.trim()).intValue();
            } catch (NumberFormatException unused) {
            }
        }
        return -1;
    }

    /* renamed from: s */
    public abstract void mo92466s();

    /* renamed from: t */
    public void m92467t(EnumC33280e enumC33280e) {
        this.f116046a = enumC33280e;
    }

    public String toString() {
        return getClass().getSimpleName();
    }

    /* renamed from: u */
    public abstract List<InterfaceC38423f> mo92468u(ByteBuffer byteBuffer) throws InvalidDataException;

    /* renamed from: v */
    public InterfaceC42359f m92469v(ByteBuffer byteBuffer) throws InvalidHandshakeException {
        return m92447w(byteBuffer, this.f116046a);
    }
}
