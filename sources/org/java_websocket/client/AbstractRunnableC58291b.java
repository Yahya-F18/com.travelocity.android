package org.java_websocket.client;

import fx3.AbstractC28494a;
import fx3.C28497d;
import fx3.InterfaceC28495b;
import gx3.AbstractC31011a;
import gx3.C31012b;
import hx3.EnumC33278c;
import hx3.EnumC33279d;
import io.ably.lib.transport.Defaults;
import io.ably.lib.util.AgentHeaderCreator;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.URI;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import jx3.InterfaceC38423f;
import kx3.C42357d;
import kx3.InterfaceC42359f;
import kx3.InterfaceC42361h;
import lx3.InterfaceC45591a;
import okhttp3.internal.http2.Http2;
import org.java_websocket.exceptions.InvalidHandshakeException;

/* compiled from: WebSocketClient.java */
/* renamed from: org.java_websocket.client.b */
/* loaded from: classes11.dex */
public abstract class AbstractRunnableC58291b extends AbstractC28494a implements Runnable, InterfaceC28495b {
    private CountDownLatch closeLatch;
    private CountDownLatch connectLatch;
    private Thread connectReadThread;
    private int connectTimeout;
    private InterfaceC58290a dnsResolver;
    private AbstractC31011a draft;
    private C28497d engine;
    private Map<String, String> headers;
    private OutputStream ostream;
    private Proxy proxy;
    private Socket socket;
    private SocketFactory socketFactory;
    protected URI uri;
    private Thread writeThread;

    /* compiled from: WebSocketClient.java */
    /* renamed from: org.java_websocket.client.b$a */
    public class a implements InterfaceC58290a {
        public a() {
        }

        @Override // org.java_websocket.client.InterfaceC58290a
        /* renamed from: a */
        public InetAddress mo182405a(URI uri) throws UnknownHostException {
            return InetAddress.getByName(uri.getHost());
        }
    }

    /* compiled from: WebSocketClient.java */
    /* renamed from: org.java_websocket.client.b$b */
    public class b implements Runnable {

        /* renamed from: d */
        public final AbstractRunnableC58291b f231919d;

        public b(AbstractRunnableC58291b abstractRunnableC58291b) {
            this.f231919d = abstractRunnableC58291b;
        }

        /* renamed from: a */
        public final void m182406a() throws IOException {
            try {
                if (AbstractRunnableC58291b.this.socket != null) {
                    AbstractRunnableC58291b.this.socket.close();
                }
            } catch (IOException e14) {
                AbstractRunnableC58291b.this.onWebsocketError(this.f231919d, e14);
            }
        }

        /* renamed from: b */
        public final void m182407b() throws InterruptedException, IOException {
            while (!Thread.interrupted()) {
                try {
                    ByteBuffer byteBufferTake = AbstractRunnableC58291b.this.engine.f105696e.take();
                    AbstractRunnableC58291b.this.ostream.write(byteBufferTake.array(), 0, byteBufferTake.limit());
                    AbstractRunnableC58291b.this.ostream.flush();
                } catch (InterruptedException unused) {
                    for (ByteBuffer byteBuffer : AbstractRunnableC58291b.this.engine.f105696e) {
                        AbstractRunnableC58291b.this.ostream.write(byteBuffer.array(), 0, byteBuffer.limit());
                        AbstractRunnableC58291b.this.ostream.flush();
                    }
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            Thread.currentThread().setName("WebSocketWriteThread-" + Thread.currentThread().getId());
            try {
                try {
                    m182407b();
                } catch (IOException e14) {
                    AbstractRunnableC58291b.this.handleIOException(e14);
                }
            } finally {
                m182406a();
                AbstractRunnableC58291b.this.writeThread = null;
            }
        }
    }

    public AbstractRunnableC58291b(URI uri) {
        this(uri, new C31012b());
    }

    private int getPort() {
        int port = this.uri.getPort();
        String scheme = this.uri.getScheme();
        if ("wss".equals(scheme)) {
            if (port == -1) {
                return Defaults.TLS_PORT;
            }
        } else {
            if (!"ws".equals(scheme)) {
                throw new IllegalArgumentException("unknown scheme: " + scheme);
            }
            if (port == -1) {
                return 80;
            }
        }
        return port;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleIOException(IOException iOException) {
        if (iOException instanceof SSLException) {
            onError(iOException);
        }
        this.engine.m84924m();
    }

    private boolean prepareSocket() throws IOException {
        if (this.proxy != Proxy.NO_PROXY) {
            this.socket = new Socket(this.proxy);
            return true;
        }
        SocketFactory socketFactory = this.socketFactory;
        if (socketFactory != null) {
            this.socket = socketFactory.createSocket();
            return false;
        }
        Socket socket = this.socket;
        if (socket == null) {
            this.socket = new Socket(this.proxy);
            return true;
        }
        if (socket.isClosed()) {
            throw new IOException();
        }
        return false;
    }

    private void reset() throws IOException {
        Thread threadCurrentThread = Thread.currentThread();
        if (threadCurrentThread == this.writeThread || threadCurrentThread == this.connectReadThread) {
            throw new IllegalStateException("You cannot initialize a reconnect out of the websocket thread. Use reconnect in another thread to ensure a successful cleanup.");
        }
        try {
            closeBlocking();
            Thread thread = this.writeThread;
            if (thread != null) {
                thread.interrupt();
                this.writeThread = null;
            }
            Thread thread2 = this.connectReadThread;
            if (thread2 != null) {
                thread2.interrupt();
                this.connectReadThread = null;
            }
            this.draft.mo92466s();
            Socket socket = this.socket;
            if (socket != null) {
                socket.close();
                this.socket = null;
            }
            this.connectLatch = new CountDownLatch(1);
            this.closeLatch = new CountDownLatch(1);
            this.engine = new C28497d(this, this.draft);
        } catch (Exception e14) {
            onError(e14);
            this.engine.m84916e(1006, e14.getMessage());
        }
    }

    private void sendHandshake() throws InvalidHandshakeException {
        String rawPath = this.uri.getRawPath();
        String rawQuery = this.uri.getRawQuery();
        if (rawPath == null || rawPath.length() == 0) {
            rawPath = AgentHeaderCreator.AGENT_DIVIDER;
        }
        if (rawQuery != null) {
            rawPath = rawPath + '?' + rawQuery;
        }
        int port = getPort();
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.uri.getHost());
        sb4.append((port == 80 || port == 443) ? "" : ":" + port);
        String string = sb4.toString();
        C42357d c42357d = new C42357d();
        c42357d.mo133456b(rawPath);
        c42357d.put("Host", string);
        Map<String, String> map = this.headers;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                c42357d.put(entry.getKey(), entry.getValue());
            }
        }
        this.engine.m84908K(c42357d);
    }

    private void upgradeSocketToSSL() throws NoSuchAlgorithmException, IOException, KeyManagementException {
        SSLSocketFactory socketFactory;
        SocketFactory socketFactory2 = this.socketFactory;
        if (socketFactory2 instanceof SSLSocketFactory) {
            socketFactory = (SSLSocketFactory) socketFactory2;
        } else {
            SSLContext sSLContext = SSLContext.getInstance("TLSv1.2");
            sSLContext.init(null, null, null);
            socketFactory = sSLContext.getSocketFactory();
        }
        this.socket = socketFactory.createSocket(this.socket, this.uri.getHost(), getPort(), true);
    }

    public void addHeader(String str, String str2) {
        if (this.headers == null) {
            this.headers = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        }
        this.headers.put(str, str2);
    }

    public void clearHeaders() {
        this.headers = null;
    }

    public void close() {
        if (this.writeThread != null) {
            this.engine.m84912a(1000);
        }
    }

    public void closeBlocking() throws InterruptedException {
        close();
        this.closeLatch.await();
    }

    public void closeConnection(int i14, String str) {
        this.engine.m84916e(i14, str);
    }

    public void connect() {
        if (this.connectReadThread != null) {
            throw new IllegalStateException("WebSocketClient objects are not reuseable");
        }
        Thread thread = new Thread(this);
        this.connectReadThread = thread;
        thread.setName("WebSocketConnectReadThread-" + this.connectReadThread.getId());
        this.connectReadThread.start();
    }

    public boolean connectBlocking() throws InterruptedException {
        connect();
        this.connectLatch.await();
        return this.engine.m84898A();
    }

    public <T> T getAttachment() {
        return (T) this.engine.m84927p();
    }

    public InterfaceC28495b getConnection() {
        return this.engine;
    }

    @Override // fx3.AbstractC28494a
    public Collection<InterfaceC28495b> getConnections() {
        return Collections.singletonList(this.engine);
    }

    public AbstractC31011a getDraft() {
        return this.draft;
    }

    @Override // fx3.InterfaceC28498e
    public InetSocketAddress getLocalSocketAddress(InterfaceC28495b interfaceC28495b) {
        Socket socket = this.socket;
        if (socket != null) {
            return (InetSocketAddress) socket.getLocalSocketAddress();
        }
        return null;
    }

    public InterfaceC45591a getProtocol() {
        return this.engine.m84930s();
    }

    public EnumC33279d getReadyState() {
        return this.engine.m84931t();
    }

    @Override // fx3.InterfaceC28498e
    public InetSocketAddress getRemoteSocketAddress(InterfaceC28495b interfaceC28495b) {
        Socket socket = this.socket;
        if (socket != null) {
            return (InetSocketAddress) socket.getRemoteSocketAddress();
        }
        return null;
    }

    public String getResourceDescriptor() {
        return this.uri.getPath();
    }

    public SSLSession getSSLSession() {
        if (hasSSLSupport()) {
            return ((SSLSocket) this.socket).getSession();
        }
        throw new IllegalArgumentException("This websocket uses ws instead of wss. No SSLSession available.");
    }

    public Socket getSocket() {
        return this.socket;
    }

    public URI getURI() {
        return this.uri;
    }

    public boolean hasBufferedData() {
        return this.engine.m84934w();
    }

    public boolean hasSSLSupport() {
        return this.socket instanceof SSLSocket;
    }

    public boolean isClosed() {
        return this.engine.m84935x();
    }

    public boolean isClosing() {
        return this.engine.m84936y();
    }

    public boolean isFlushAndClose() {
        return this.engine.m84937z();
    }

    public boolean isOpen() {
        return this.engine.m84898A();
    }

    public abstract void onClose(int i14, String str, boolean z14);

    public abstract void onError(Exception exc);

    public abstract void onMessage(String str);

    public void onMessage(ByteBuffer byteBuffer) {
    }

    public abstract void onOpen(InterfaceC42361h interfaceC42361h);

    public void onSetSSLParameters(SSLParameters sSLParameters) {
        sSLParameters.setEndpointIdentificationAlgorithm("HTTPS");
    }

    @Override // fx3.InterfaceC28498e
    public final void onWebsocketClose(InterfaceC28495b interfaceC28495b, int i14, String str, boolean z14) {
        stopConnectionLostTimer();
        Thread thread = this.writeThread;
        if (thread != null) {
            thread.interrupt();
        }
        onClose(i14, str, z14);
        this.connectLatch.countDown();
        this.closeLatch.countDown();
    }

    @Override // fx3.InterfaceC28498e
    public void onWebsocketCloseInitiated(InterfaceC28495b interfaceC28495b, int i14, String str) {
        onCloseInitiated(i14, str);
    }

    @Override // fx3.InterfaceC28498e
    public void onWebsocketClosing(InterfaceC28495b interfaceC28495b, int i14, String str, boolean z14) {
        onClosing(i14, str, z14);
    }

    @Override // fx3.InterfaceC28498e
    public final void onWebsocketError(InterfaceC28495b interfaceC28495b, Exception exc) {
        onError(exc);
    }

    @Override // fx3.InterfaceC28498e
    public final void onWebsocketMessage(InterfaceC28495b interfaceC28495b, String str) {
        onMessage(str);
    }

    @Override // fx3.InterfaceC28498e
    public final void onWebsocketOpen(InterfaceC28495b interfaceC28495b, InterfaceC42359f interfaceC42359f) {
        startConnectionLostTimer();
        onOpen((InterfaceC42361h) interfaceC42359f);
        this.connectLatch.countDown();
    }

    public void reconnect() throws IOException {
        reset();
        connect();
    }

    public boolean reconnectBlocking() throws InterruptedException, IOException {
        reset();
        return connectBlocking();
    }

    public String removeHeader(String str) {
        Map<String, String> map = this.headers;
        if (map == null) {
            return null;
        }
        return map.remove(str);
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        int i14;
        try {
            boolean zPrepareSocket = prepareSocket();
            this.socket.setTcpNoDelay(isTcpNoDelay());
            this.socket.setReuseAddress(isReuseAddr());
            if (!this.socket.isConnected()) {
                this.socket.connect(this.dnsResolver == null ? InetSocketAddress.createUnresolved(this.uri.getHost(), getPort()) : new InetSocketAddress(this.dnsResolver.mo182405a(this.uri), getPort()), this.connectTimeout);
            }
            if (zPrepareSocket && "wss".equals(this.uri.getScheme())) {
                upgradeSocketToSSL();
            }
            Socket socket = this.socket;
            if (socket instanceof SSLSocket) {
                SSLSocket sSLSocket = (SSLSocket) socket;
                SSLParameters sSLParameters = sSLSocket.getSSLParameters();
                onSetSSLParameters(sSLParameters);
                sSLSocket.setSSLParameters(sSLParameters);
            }
            InputStream inputStream = this.socket.getInputStream();
            this.ostream = this.socket.getOutputStream();
            sendHandshake();
            Thread thread = new Thread(new b(this));
            this.writeThread = thread;
            thread.start();
            byte[] bArr = new byte[Http2.INITIAL_MAX_FRAME_SIZE];
            while (!isClosing() && !isClosed() && (i14 = inputStream.read(bArr)) != -1) {
                try {
                    this.engine.m84921j(ByteBuffer.wrap(bArr, 0, i14));
                } catch (IOException e14) {
                    handleIOException(e14);
                } catch (RuntimeException e15) {
                    onError(e15);
                    this.engine.m84916e(1006, e15.getMessage());
                }
            }
            this.engine.m84924m();
            this.connectReadThread = null;
        } catch (Exception e16) {
            onWebsocketError(this.engine, e16);
            this.engine.m84916e(-1, e16.getMessage());
        } catch (InternalError e17) {
            if (!(e17.getCause() instanceof InvocationTargetException) || !(e17.getCause().getCause() instanceof IOException)) {
                throw e17;
            }
            IOException iOException = (IOException) e17.getCause().getCause();
            onWebsocketError(this.engine, iOException);
            this.engine.m84916e(-1, iOException.getMessage());
        }
    }

    public void send(String str) {
        this.engine.m84900C(str);
    }

    public void sendFragmentedFrame(EnumC33278c enumC33278c, ByteBuffer byteBuffer, boolean z14) {
        this.engine.m84904G(enumC33278c, byteBuffer, z14);
    }

    @Override // fx3.InterfaceC28495b
    public void sendFrame(InterfaceC38423f interfaceC38423f) {
        this.engine.sendFrame(interfaceC38423f);
    }

    public void sendPing() throws NullPointerException {
        this.engine.m84906I();
    }

    public <T> void setAttachment(T t14) {
        this.engine.m84907J(t14);
    }

    public void setDnsResolver(InterfaceC58290a interfaceC58290a) {
        this.dnsResolver = interfaceC58290a;
    }

    public void setProxy(Proxy proxy) {
        if (proxy == null) {
            throw new IllegalArgumentException();
        }
        this.proxy = proxy;
    }

    @Deprecated
    public void setSocket(Socket socket) {
        if (this.socket != null) {
            throw new IllegalStateException("socket has already been set");
        }
        this.socket = socket;
    }

    public void setSocketFactory(SocketFactory socketFactory) {
        this.socketFactory = socketFactory;
    }

    public AbstractRunnableC58291b(URI uri, AbstractC31011a abstractC31011a) {
        this(uri, abstractC31011a, null, 0);
    }

    @Override // fx3.InterfaceC28498e
    public final void onWebsocketMessage(InterfaceC28495b interfaceC28495b, ByteBuffer byteBuffer) {
        onMessage(byteBuffer);
    }

    public void send(byte[] bArr) {
        this.engine.m84903F(bArr);
    }

    public void sendFrame(Collection<InterfaceC38423f> collection) {
        this.engine.m84905H(collection);
    }

    public AbstractRunnableC58291b(URI uri, Map<String, String> map) {
        this(uri, new C31012b(), map);
    }

    public void close(int i14) {
        this.engine.m84912a(i14);
    }

    public InetSocketAddress getLocalSocketAddress() {
        return this.engine.m84929r();
    }

    public InetSocketAddress getRemoteSocketAddress() {
        return this.engine.m84932u();
    }

    public void send(ByteBuffer byteBuffer) {
        this.engine.m84901D(byteBuffer);
    }

    public AbstractRunnableC58291b(URI uri, AbstractC31011a abstractC31011a, Map<String, String> map) {
        this(uri, abstractC31011a, map, 0);
    }

    public void close(int i14, String str) {
        this.engine.m84913b(i14, str);
    }

    public boolean connectBlocking(long j14, TimeUnit timeUnit) throws InterruptedException {
        connect();
        return this.connectLatch.await(j14, timeUnit) && this.engine.m84898A();
    }

    public AbstractRunnableC58291b(URI uri, AbstractC31011a abstractC31011a, Map<String, String> map, int i14) {
        this.uri = null;
        this.engine = null;
        this.socket = null;
        this.socketFactory = null;
        this.proxy = Proxy.NO_PROXY;
        this.connectLatch = new CountDownLatch(1);
        this.closeLatch = new CountDownLatch(1);
        this.connectTimeout = 0;
        this.dnsResolver = null;
        if (uri == null) {
            throw new IllegalArgumentException();
        }
        if (abstractC31011a != null) {
            this.uri = uri;
            this.draft = abstractC31011a;
            this.dnsResolver = new a();
            if (map != null) {
                TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                this.headers = treeMap;
                treeMap.putAll(map);
            }
            this.connectTimeout = i14;
            setTcpNoDelay(false);
            setReuseAddr(false);
            this.engine = new C28497d(this, abstractC31011a);
            return;
        }
        throw new IllegalArgumentException("null as draft is permitted for `WebSocketServer` only!");
    }

    @Override // fx3.InterfaceC28498e
    public final void onWriteDemand(InterfaceC28495b interfaceC28495b) {
    }

    public void onCloseInitiated(int i14, String str) {
    }

    public void onClosing(int i14, String str, boolean z14) {
    }
}
