package fx3;

import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import gx3.AbstractC31011a;
import gx3.C31012b;
import hx3.EnumC33276a;
import hx3.EnumC33277b;
import hx3.EnumC33278c;
import hx3.EnumC33279d;
import hx3.EnumC33280e;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.channels.SelectionKey;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import jx3.C38425h;
import jx3.InterfaceC38423f;
import kx3.InterfaceC42354a;
import kx3.InterfaceC42355b;
import kx3.InterfaceC42359f;
import kx3.InterfaceC42361h;
import lx3.InterfaceC45591a;
import mx3.C53339c;
import org.java_websocket.exceptions.IncompleteHandshakeException;
import org.java_websocket.exceptions.InvalidDataException;
import org.java_websocket.exceptions.InvalidHandshakeException;
import org.java_websocket.exceptions.LimitExceededException;
import org.java_websocket.exceptions.WebsocketNotConnectedException;
import sx3.C70231b;
import sx3.InterfaceC70230a;

/* compiled from: WebSocketImpl.java */
/* renamed from: fx3.d */
/* loaded from: classes11.dex */
public class C28497d implements InterfaceC28495b {

    /* renamed from: e */
    public final BlockingQueue<ByteBuffer> f105696e;

    /* renamed from: f */
    public final BlockingQueue<ByteBuffer> f105697f;

    /* renamed from: g */
    public final InterfaceC28498e f105698g;

    /* renamed from: h */
    public SelectionKey f105699h;

    /* renamed from: i */
    public ByteChannel f105700i;

    /* renamed from: l */
    public List<AbstractC31011a> f105703l;

    /* renamed from: m */
    public AbstractC31011a f105704m;

    /* renamed from: n */
    public EnumC33280e f105705n;

    /* renamed from: w */
    public Object f105714w;

    /* renamed from: d */
    public final InterfaceC70230a f105695d = C70231b.m219083i(C28497d.class);

    /* renamed from: j */
    public boolean f105701j = false;

    /* renamed from: k */
    public volatile EnumC33279d f105702k = EnumC33279d.NOT_YET_CONNECTED;

    /* renamed from: o */
    public ByteBuffer f105706o = ByteBuffer.allocate(0);

    /* renamed from: p */
    public InterfaceC42354a f105707p = null;

    /* renamed from: q */
    public String f105708q = null;

    /* renamed from: r */
    public Integer f105709r = null;

    /* renamed from: s */
    public Boolean f105710s = null;

    /* renamed from: t */
    public String f105711t = null;

    /* renamed from: u */
    public long f105712u = System.nanoTime();

    /* renamed from: v */
    public final Object f105713v = new Object();

    public C28497d(InterfaceC28498e interfaceC28498e, AbstractC31011a abstractC31011a) {
        this.f105704m = null;
        if (interfaceC28498e == null || (abstractC31011a == null && this.f105705n == EnumC33280e.SERVER)) {
            throw new IllegalArgumentException("parameters must not be null");
        }
        this.f105696e = new LinkedBlockingQueue();
        this.f105697f = new LinkedBlockingQueue();
        this.f105698g = interfaceC28498e;
        this.f105705n = EnumC33280e.CLIENT;
        if (abstractC31011a != null) {
            this.f105704m = abstractC31011a.mo92455f();
        }
    }

    /* renamed from: A */
    public boolean m84898A() {
        return this.f105702k == EnumC33279d.OPEN;
    }

    /* renamed from: B */
    public final void m84899B(InterfaceC42359f interfaceC42359f) {
        this.f105695d.mo219073g("open using draft: {}", this.f105704m);
        this.f105702k = EnumC33279d.OPEN;
        m84909L();
        try {
            this.f105698g.onWebsocketOpen(this, interfaceC42359f);
        } catch (RuntimeException e14) {
            this.f105698g.onWebsocketError(this, e14);
        }
    }

    /* renamed from: C */
    public void m84900C(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Cannot send 'null' data to a WebSocketImpl.");
        }
        m84902E(this.f105704m.mo92457h(str, this.f105705n == EnumC33280e.CLIENT));
    }

    /* renamed from: D */
    public void m84901D(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("Cannot send 'null' data to a WebSocketImpl.");
        }
        m84902E(this.f105704m.mo92458i(byteBuffer, this.f105705n == EnumC33280e.CLIENT));
    }

    /* renamed from: E */
    public final void m84902E(Collection<InterfaceC38423f> collection) {
        if (!m84898A()) {
            throw new WebsocketNotConnectedException();
        }
        if (collection == null) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList();
        for (InterfaceC38423f interfaceC38423f : collection) {
            this.f105695d.mo219073g("send frame: {}", interfaceC38423f);
            arrayList.add(this.f105704m.mo92456g(interfaceC38423f));
        }
        m84911N(arrayList);
    }

    /* renamed from: F */
    public void m84903F(byte[] bArr) {
        m84901D(ByteBuffer.wrap(bArr));
    }

    /* renamed from: G */
    public void m84904G(EnumC33278c enumC33278c, ByteBuffer byteBuffer, boolean z14) {
        m84902E(this.f105704m.m92454e(enumC33278c, byteBuffer, z14));
    }

    /* renamed from: H */
    public void m84905H(Collection<InterfaceC38423f> collection) {
        m84902E(collection);
    }

    /* renamed from: I */
    public void m84906I() throws NullPointerException {
        C38425h c38425hOnPreparePing = this.f105698g.onPreparePing(this);
        if (c38425hOnPreparePing == null) {
            throw new NullPointerException("onPreparePing(WebSocket) returned null. PingFrame to sent can't be null.");
        }
        sendFrame(c38425hOnPreparePing);
    }

    /* renamed from: J */
    public <T> void m84907J(T t14) {
        this.f105714w = t14;
    }

    /* renamed from: K */
    public void m84908K(InterfaceC42355b interfaceC42355b) throws InvalidHandshakeException {
        this.f105707p = this.f105704m.mo92462m(interfaceC42355b);
        this.f105711t = interfaceC42355b.mo133455f();
        try {
            this.f105698g.onWebsocketHandshakeSentAsClient(this, this.f105707p);
            m84911N(this.f105704m.m92459j(this.f105707p));
        } catch (RuntimeException e14) {
            this.f105695d.error("Exception in startHandshake", e14);
            this.f105698g.onWebsocketError(this, e14);
            throw new InvalidHandshakeException("rejected because of " + e14);
        } catch (InvalidDataException unused) {
            throw new InvalidHandshakeException("Handshake data rejected by client.");
        }
    }

    /* renamed from: L */
    public void m84909L() {
        this.f105712u = System.nanoTime();
    }

    /* renamed from: M */
    public final void m84910M(ByteBuffer byteBuffer) {
        this.f105695d.mo219069c("write({}): {}", Integer.valueOf(byteBuffer.remaining()), byteBuffer.remaining() > 1000 ? "too big to display" : new String(byteBuffer.array()));
        this.f105696e.add(byteBuffer);
        this.f105698g.onWriteDemand(this);
    }

    /* renamed from: N */
    public final void m84911N(List<ByteBuffer> list) {
        synchronized (this.f105713v) {
            try {
                Iterator<ByteBuffer> it = list.iterator();
                while (it.hasNext()) {
                    m84910M(it.next());
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: a */
    public void m84912a(int i14) {
        m84914c(i14, "", false);
    }

    /* renamed from: b */
    public void m84913b(int i14, String str) {
        m84914c(i14, str, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0041 A[Catch: all -> 0x001f, InvalidDataException -> 0x0033, TRY_LEAVE, TryCatch #1 {InvalidDataException -> 0x0033, blocks: (B:19:0x002d, B:25:0x003b, B:27:0x0041, B:24:0x0036), top: B:45:0x002d, outer: #2 }] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void m84914c(int r6, java.lang.String r7, boolean r8) {
        /*
            r5 = this;
            monitor-enter(r5)
            hx3.d r0 = r5.f105702k     // Catch: java.lang.Throwable -> L1f
            hx3.d r1 = hx3.EnumC33279d.CLOSING     // Catch: java.lang.Throwable -> L1f
            if (r0 == r1) goto L85
            hx3.d r0 = r5.f105702k     // Catch: java.lang.Throwable -> L1f
            hx3.d r2 = hx3.EnumC33279d.CLOSED     // Catch: java.lang.Throwable -> L1f
            if (r0 == r2) goto L85
            hx3.d r0 = r5.f105702k     // Catch: java.lang.Throwable -> L1f
            hx3.d r2 = hx3.EnumC33279d.OPEN     // Catch: java.lang.Throwable -> L1f
            r3 = 0
            if (r0 != r2) goto L68
            r0 = 1006(0x3ee, float:1.41E-42)
            if (r6 != r0) goto L21
            r5.f105702k = r1     // Catch: java.lang.Throwable -> L1f
            r5.m84925n(r6, r7, r3)     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r5)
            return
        L1f:
            r6 = move-exception
            goto L87
        L21:
            gx3.a r1 = r5.f105704m     // Catch: java.lang.Throwable -> L1f
            hx3.a r1 = r1.mo92461l()     // Catch: java.lang.Throwable -> L1f
            hx3.a r2 = hx3.EnumC33276a.NONE     // Catch: java.lang.Throwable -> L1f
            if (r1 == r2) goto L64
            if (r8 != 0) goto L3b
            fx3.e r1 = r5.f105698g     // Catch: java.lang.Throwable -> L1f org.java_websocket.exceptions.InvalidDataException -> L33 java.lang.RuntimeException -> L35
            r1.onWebsocketCloseInitiated(r5, r6, r7)     // Catch: java.lang.Throwable -> L1f org.java_websocket.exceptions.InvalidDataException -> L33 java.lang.RuntimeException -> L35
            goto L3b
        L33:
            r1 = move-exception
            goto L53
        L35:
            r1 = move-exception
            fx3.e r2 = r5.f105698g     // Catch: java.lang.Throwable -> L1f org.java_websocket.exceptions.InvalidDataException -> L33
            r2.onWebsocketError(r5, r1)     // Catch: java.lang.Throwable -> L1f org.java_websocket.exceptions.InvalidDataException -> L33
        L3b:
            boolean r1 = r5.m84898A()     // Catch: java.lang.Throwable -> L1f org.java_websocket.exceptions.InvalidDataException -> L33
            if (r1 == 0) goto L64
            jx3.b r1 = new jx3.b     // Catch: java.lang.Throwable -> L1f org.java_websocket.exceptions.InvalidDataException -> L33
            r1.<init>()     // Catch: java.lang.Throwable -> L1f org.java_websocket.exceptions.InvalidDataException -> L33
            r1.m114926r(r7)     // Catch: java.lang.Throwable -> L1f org.java_websocket.exceptions.InvalidDataException -> L33
            r1.m114925q(r6)     // Catch: java.lang.Throwable -> L1f org.java_websocket.exceptions.InvalidDataException -> L33
            r1.mo114921h()     // Catch: java.lang.Throwable -> L1f org.java_websocket.exceptions.InvalidDataException -> L33
            r5.sendFrame(r1)     // Catch: java.lang.Throwable -> L1f org.java_websocket.exceptions.InvalidDataException -> L33
            goto L64
        L53:
            sx3.a r2 = r5.f105695d     // Catch: java.lang.Throwable -> L1f
            java.lang.String r4 = "generated frame is invalid"
            r2.error(r4, r1)     // Catch: java.lang.Throwable -> L1f
            fx3.e r2 = r5.f105698g     // Catch: java.lang.Throwable -> L1f
            r2.onWebsocketError(r5, r1)     // Catch: java.lang.Throwable -> L1f
            java.lang.String r1 = "generated frame is invalid"
            r5.m84925n(r0, r1, r3)     // Catch: java.lang.Throwable -> L1f
        L64:
            r5.m84925n(r6, r7, r8)     // Catch: java.lang.Throwable -> L1f
            goto L7c
        L68:
            r0 = -3
            if (r6 != r0) goto L70
            r6 = 1
            r5.m84925n(r0, r7, r6)     // Catch: java.lang.Throwable -> L1f
            goto L7c
        L70:
            r0 = 1002(0x3ea, float:1.404E-42)
            if (r6 != r0) goto L78
            r5.m84925n(r6, r7, r8)     // Catch: java.lang.Throwable -> L1f
            goto L7c
        L78:
            r6 = -1
            r5.m84925n(r6, r7, r3)     // Catch: java.lang.Throwable -> L1f
        L7c:
            hx3.d r6 = hx3.EnumC33279d.CLOSING     // Catch: java.lang.Throwable -> L1f
            r5.f105702k = r6     // Catch: java.lang.Throwable -> L1f
            r6 = 0
            r5.f105706o = r6     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r5)
            return
        L85:
            monitor-exit(r5)
            return
        L87:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1f
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: fx3.C28497d.m84914c(int, java.lang.String, boolean):void");
    }

    /* renamed from: d */
    public void m84915d(InvalidDataException invalidDataException) {
        m84914c(invalidDataException.m182410a(), invalidDataException.getMessage(), false);
    }

    /* renamed from: e */
    public void m84916e(int i14, String str) {
        m84917f(i14, str, false);
    }

    /* renamed from: f */
    public synchronized void m84917f(int i14, String str, boolean z14) {
        try {
            if (this.f105702k == EnumC33279d.CLOSED) {
                return;
            }
            if (this.f105702k == EnumC33279d.OPEN && i14 == 1006) {
                this.f105702k = EnumC33279d.CLOSING;
            }
            SelectionKey selectionKey = this.f105699h;
            if (selectionKey != null) {
                selectionKey.cancel();
            }
            ByteChannel byteChannel = this.f105700i;
            if (byteChannel != null) {
                try {
                    byteChannel.close();
                } catch (IOException e14) {
                    if (e14.getMessage() == null || !e14.getMessage().equals("Broken pipe")) {
                        this.f105695d.error("Exception during channel.close()", e14);
                        this.f105698g.onWebsocketError(this, e14);
                    } else {
                        this.f105695d.mo219070d("Caught IOException: Broken pipe during closeConnection()", e14);
                    }
                }
            }
            try {
                this.f105698g.onWebsocketClose(this, i14, str, z14);
            } catch (RuntimeException e15) {
                this.f105698g.onWebsocketError(this, e15);
            }
            AbstractC31011a abstractC31011a = this.f105704m;
            if (abstractC31011a != null) {
                abstractC31011a.mo92466s();
            }
            this.f105707p = null;
            this.f105702k = EnumC33279d.CLOSED;
        } catch (Throwable th4) {
            throw th4;
        }
    }

    /* renamed from: g */
    public void m84918g(int i14, boolean z14) {
        m84917f(i14, "", z14);
    }

    /* renamed from: h */
    public final void m84919h(RuntimeException runtimeException) {
        m84910M(m84926o(TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY));
        m84925n(-1, runtimeException.getMessage(), false);
    }

    /* renamed from: i */
    public final void m84920i(InvalidDataException invalidDataException) {
        m84910M(m84926o(404));
        m84925n(invalidDataException.m182410a(), invalidDataException.getMessage(), false);
    }

    /* renamed from: j */
    public void m84921j(ByteBuffer byteBuffer) {
        this.f105695d.mo219069c("process({}): ({})", Integer.valueOf(byteBuffer.remaining()), byteBuffer.remaining() > 1000 ? "too big to display" : new String(byteBuffer.array(), byteBuffer.position(), byteBuffer.remaining()));
        if (this.f105702k != EnumC33279d.NOT_YET_CONNECTED) {
            if (this.f105702k == EnumC33279d.OPEN) {
                m84922k(byteBuffer);
            }
        } else {
            if (!m84923l(byteBuffer) || m84936y() || m84935x()) {
                return;
            }
            if (byteBuffer.hasRemaining()) {
                m84922k(byteBuffer);
            } else if (this.f105706o.hasRemaining()) {
                m84922k(this.f105706o);
            }
        }
    }

    /* renamed from: k */
    public final void m84922k(ByteBuffer byteBuffer) {
        try {
            for (InterfaceC38423f interfaceC38423f : this.f105704m.mo92468u(byteBuffer)) {
                this.f105695d.mo219073g("matched frame: {}", interfaceC38423f);
                this.f105704m.mo92464o(this, interfaceC38423f);
            }
        } catch (LinkageError | ThreadDeath | VirtualMachineError e14) {
            this.f105695d.error("Got fatal error during frame processing");
            throw e14;
        } catch (Error e15) {
            this.f105695d.error("Closing web socket due to an error during frame processing");
            this.f105698g.onWebsocketError(this, new Exception(e15));
            m84913b(1011, "Got error " + e15.getClass().getName());
        } catch (LimitExceededException e16) {
            if (e16.m182411b() == Integer.MAX_VALUE) {
                this.f105695d.error("Closing due to invalid size of frame", e16);
                this.f105698g.onWebsocketError(this, e16);
            }
            m84915d(e16);
        } catch (InvalidDataException e17) {
            this.f105695d.error("Closing due to invalid data in frame", e17);
            this.f105698g.onWebsocketError(this, e17);
            m84915d(e17);
        }
    }

    /* renamed from: l */
    public final boolean m84923l(ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2;
        EnumC33280e enumC33280e;
        InterfaceC42359f interfaceC42359fM92469v;
        if (this.f105706o.capacity() == 0) {
            byteBuffer2 = byteBuffer;
        } else {
            if (this.f105706o.remaining() < byteBuffer.remaining()) {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.f105706o.capacity() + byteBuffer.remaining());
                this.f105706o.flip();
                byteBufferAllocate.put(this.f105706o);
                this.f105706o = byteBufferAllocate;
            }
            this.f105706o.put(byteBuffer);
            this.f105706o.flip();
            byteBuffer2 = this.f105706o;
        }
        byteBuffer2.mark();
        try {
            try {
                enumC33280e = this.f105705n;
            } catch (InvalidHandshakeException e14) {
                this.f105695d.mo219070d("Closing due to invalid handshake", e14);
                m84915d(e14);
            }
        } catch (IncompleteHandshakeException e15) {
            if (this.f105706o.capacity() == 0) {
                byteBuffer2.reset();
                int iM182409a = e15.m182409a();
                if (iM182409a == 0) {
                    iM182409a = byteBuffer2.capacity() + 16;
                }
                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(iM182409a);
                this.f105706o = byteBufferAllocate2;
                byteBufferAllocate2.put(byteBuffer);
            } else {
                ByteBuffer byteBuffer3 = this.f105706o;
                byteBuffer3.position(byteBuffer3.limit());
                ByteBuffer byteBuffer4 = this.f105706o;
                byteBuffer4.limit(byteBuffer4.capacity());
            }
        }
        if (enumC33280e != EnumC33280e.SERVER) {
            if (enumC33280e == EnumC33280e.CLIENT) {
                this.f105704m.m92467t(enumC33280e);
                InterfaceC42359f interfaceC42359fM92469v2 = this.f105704m.m92469v(byteBuffer2);
                if (!(interfaceC42359fM92469v2 instanceof InterfaceC42361h)) {
                    this.f105695d.mo219071e("Closing due to protocol error: wrong http function");
                    m84925n(1002, "wrong http function", false);
                    return false;
                }
                InterfaceC42361h interfaceC42361h = (InterfaceC42361h) interfaceC42359fM92469v2;
                if (this.f105704m.mo92450a(this.f105707p, interfaceC42361h) == EnumC33277b.MATCHED) {
                    try {
                        this.f105698g.onWebsocketHandshakeReceivedAsClient(this, this.f105707p, interfaceC42361h);
                        m84899B(interfaceC42361h);
                        return true;
                    } catch (RuntimeException e16) {
                        this.f105695d.error("Closing since client was never connected", e16);
                        this.f105698g.onWebsocketError(this, e16);
                        m84925n(-1, e16.getMessage(), false);
                        return false;
                    } catch (InvalidDataException e17) {
                        this.f105695d.mo219070d("Closing due to invalid data exception. Possible handshake rejection", e17);
                        m84925n(e17.m182410a(), e17.getMessage(), false);
                        return false;
                    }
                }
                this.f105695d.mo219073g("Closing due to protocol error: draft {} refuses handshake", this.f105704m);
                m84913b(1002, "draft " + this.f105704m + " refuses handshake");
            }
            return false;
        }
        AbstractC31011a abstractC31011a = this.f105704m;
        if (abstractC31011a != null) {
            InterfaceC42359f interfaceC42359fM92469v3 = abstractC31011a.m92469v(byteBuffer2);
            if (!(interfaceC42359fM92469v3 instanceof InterfaceC42354a)) {
                this.f105695d.mo219071e("Closing due to protocol error: wrong http function");
                m84925n(1002, "wrong http function", false);
                return false;
            }
            InterfaceC42354a interfaceC42354a = (InterfaceC42354a) interfaceC42359fM92469v3;
            if (this.f105704m.mo92451b(interfaceC42354a) == EnumC33277b.MATCHED) {
                m84899B(interfaceC42354a);
                return true;
            }
            this.f105695d.mo219071e("Closing due to protocol error: the handshake did finally not match");
            m84913b(1002, "the handshake did finally not match");
            return false;
        }
        Iterator<AbstractC31011a> it = this.f105703l.iterator();
        while (it.hasNext()) {
            AbstractC31011a abstractC31011aMo92455f = it.next().mo92455f();
            try {
                abstractC31011aMo92455f.m92467t(this.f105705n);
                byteBuffer2.reset();
                interfaceC42359fM92469v = abstractC31011aMo92455f.m92469v(byteBuffer2);
            } catch (InvalidHandshakeException unused) {
            }
            if (!(interfaceC42359fM92469v instanceof InterfaceC42354a)) {
                this.f105695d.mo219071e("Closing due to wrong handshake");
                m84920i(new InvalidDataException(1002, "wrong http function"));
                return false;
            }
            InterfaceC42354a interfaceC42354a2 = (InterfaceC42354a) interfaceC42359fM92469v;
            if (abstractC31011aMo92455f.mo92451b(interfaceC42354a2) == EnumC33277b.MATCHED) {
                this.f105711t = interfaceC42354a2.mo133455f();
                try {
                    m84911N(abstractC31011aMo92455f.m92459j(abstractC31011aMo92455f.mo92463n(interfaceC42354a2, this.f105698g.onWebsocketHandshakeReceivedAsServer(this, abstractC31011aMo92455f, interfaceC42354a2))));
                    this.f105704m = abstractC31011aMo92455f;
                    m84899B(interfaceC42354a2);
                    return true;
                } catch (RuntimeException e18) {
                    this.f105695d.error("Closing due to internal server error", e18);
                    this.f105698g.onWebsocketError(this, e18);
                    m84919h(e18);
                    return false;
                } catch (InvalidDataException e19) {
                    this.f105695d.mo219070d("Closing due to wrong handshake. Possible handshake rejection", e19);
                    m84920i(e19);
                    return false;
                }
            }
        }
        if (this.f105704m == null) {
            this.f105695d.mo219071e("Closing due to protocol error: no draft matches");
            m84920i(new InvalidDataException(1002, "no draft matches"));
        }
        return false;
    }

    /* renamed from: m */
    public void m84924m() {
        if (this.f105702k == EnumC33279d.NOT_YET_CONNECTED) {
            m84918g(-1, true);
            return;
        }
        if (this.f105701j) {
            m84917f(this.f105709r.intValue(), this.f105708q, this.f105710s.booleanValue());
            return;
        }
        if (this.f105704m.mo92461l() == EnumC33276a.NONE) {
            m84918g(1000, true);
            return;
        }
        if (this.f105704m.mo92461l() != EnumC33276a.ONEWAY) {
            m84918g(1006, true);
        } else if (this.f105705n == EnumC33280e.SERVER) {
            m84918g(1006, true);
        } else {
            m84918g(1000, true);
        }
    }

    /* renamed from: n */
    public synchronized void m84925n(int i14, String str, boolean z14) {
        if (this.f105701j) {
            return;
        }
        this.f105709r = Integer.valueOf(i14);
        this.f105708q = str;
        this.f105710s = Boolean.valueOf(z14);
        this.f105701j = true;
        this.f105698g.onWriteDemand(this);
        try {
            this.f105698g.onWebsocketClosing(this, i14, str, z14);
        } catch (RuntimeException e14) {
            this.f105695d.error("Exception in onWebsocketClosing", e14);
            this.f105698g.onWebsocketError(this, e14);
        }
        AbstractC31011a abstractC31011a = this.f105704m;
        if (abstractC31011a != null) {
            abstractC31011a.mo92466s();
        }
        this.f105707p = null;
    }

    /* renamed from: o */
    public final ByteBuffer m84926o(int i14) {
        String str = i14 != 404 ? "500 Internal Server Error" : "404 WebSocket Upgrade Failure";
        return ByteBuffer.wrap(C53339c.m167183a("HTTP/1.1 " + str + "\r\nContent-Type: text/html\r\nServer: TooTallNate Java-WebSocket\r\nContent-Length: " + (str.length() + 48) + "\r\n\r\n<html><head></head><body><h1>" + str + "</h1></body></html>"));
    }

    /* renamed from: p */
    public <T> T m84927p() {
        return (T) this.f105714w;
    }

    /* renamed from: q */
    public long m84928q() {
        return this.f105712u;
    }

    /* renamed from: r */
    public InetSocketAddress m84929r() {
        return this.f105698g.getLocalSocketAddress(this);
    }

    /* renamed from: s */
    public InterfaceC45591a m84930s() {
        AbstractC31011a abstractC31011a = this.f105704m;
        if (abstractC31011a == null) {
            return null;
        }
        if (abstractC31011a instanceof C31012b) {
            return ((C31012b) abstractC31011a).m92483N();
        }
        throw new IllegalArgumentException("This draft does not support Sec-WebSocket-Protocol");
    }

    @Override // fx3.InterfaceC28495b
    public void sendFrame(InterfaceC38423f interfaceC38423f) {
        m84902E(Collections.singletonList(interfaceC38423f));
    }

    /* renamed from: t */
    public EnumC33279d m84931t() {
        return this.f105702k;
    }

    public String toString() {
        return super.toString();
    }

    /* renamed from: u */
    public InetSocketAddress m84932u() {
        return this.f105698g.getRemoteSocketAddress(this);
    }

    /* renamed from: v */
    public InterfaceC28498e m84933v() {
        return this.f105698g;
    }

    /* renamed from: w */
    public boolean m84934w() {
        return !this.f105696e.isEmpty();
    }

    /* renamed from: x */
    public boolean m84935x() {
        return this.f105702k == EnumC33279d.CLOSED;
    }

    /* renamed from: y */
    public boolean m84936y() {
        return this.f105702k == EnumC33279d.CLOSING;
    }

    /* renamed from: z */
    public boolean m84937z() {
        return this.f105701j;
    }
}
