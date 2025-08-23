package dr3;

import cr3.EnumC20577t;
import java.io.IOException;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import javax.net.ssl.SSLSocket;
import okio.Buffer;

/* compiled from: Platform.java */
/* renamed from: dr3.h */
/* loaded from: classes11.dex */
public class C23049h {

    /* renamed from: a */
    public static final C23049h f79891a = m67533e();

    /* compiled from: Platform.java */
    /* renamed from: dr3.h$a */
    public static class a extends C23049h {

        /* renamed from: b */
        public final C23048g<Socket> f79892b;

        /* renamed from: c */
        public final C23048g<Socket> f79893c;

        /* renamed from: d */
        public final Method f79894d;

        /* renamed from: e */
        public final Method f79895e;

        /* renamed from: f */
        public final C23048g<Socket> f79896f;

        /* renamed from: g */
        public final C23048g<Socket> f79897g;

        public a(C23048g<Socket> c23048g, C23048g<Socket> c23048g2, Method method, Method method2, C23048g<Socket> c23048g3, C23048g<Socket> c23048g4) {
            this.f79892b = c23048g;
            this.f79893c = c23048g2;
            this.f79894d = method;
            this.f79895e = method2;
            this.f79896f = c23048g3;
            this.f79897g = c23048g4;
        }

        @Override // dr3.C23049h
        /* renamed from: c */
        public void mo67536c(SSLSocket sSLSocket, String str, List<EnumC20577t> list) {
            if (str != null) {
                this.f79892b.m67529e(sSLSocket, Boolean.TRUE);
                this.f79893c.m67529e(sSLSocket, str);
            }
            C23048g<Socket> c23048g = this.f79897g;
            if (c23048g == null || !c23048g.m67531g(sSLSocket)) {
                return;
            }
            this.f79897g.m67530f(sSLSocket, C23049h.m67532b(list));
        }

        @Override // dr3.C23049h
        /* renamed from: d */
        public void mo67537d(Socket socket, InetSocketAddress inetSocketAddress, int i14) throws IOException {
            try {
                socket.connect(inetSocketAddress, i14);
            } catch (AssertionError e14) {
                if (!C23051j.m67560o(e14)) {
                    throw e14;
                }
                throw new IOException(e14);
            } catch (SecurityException e15) {
                IOException iOException = new IOException("Exception in connect");
                iOException.initCause(e15);
                throw iOException;
            }
        }

        @Override // dr3.C23049h
        /* renamed from: h */
        public String mo67539h(SSLSocket sSLSocket) {
            byte[] bArr;
            C23048g<Socket> c23048g = this.f79896f;
            if (c23048g == null || !c23048g.m67531g(sSLSocket) || (bArr = (byte[]) this.f79896f.m67530f(sSLSocket, new Object[0])) == null) {
                return null;
            }
            return new String(bArr, C23051j.f79909c);
        }
    }

    /* compiled from: Platform.java */
    /* renamed from: dr3.h$b */
    public static class b extends C23049h {

        /* renamed from: b */
        public final Method f79898b;

        /* renamed from: c */
        public final Method f79899c;

        /* renamed from: d */
        public final Method f79900d;

        /* renamed from: e */
        public final Class<?> f79901e;

        /* renamed from: f */
        public final Class<?> f79902f;

        public b(Method method, Method method2, Method method3, Class<?> cls, Class<?> cls2) {
            this.f79898b = method;
            this.f79899c = method2;
            this.f79900d = method3;
            this.f79901e = cls;
            this.f79902f = cls2;
        }

        @Override // dr3.C23049h
        /* renamed from: a */
        public void mo67535a(SSLSocket sSLSocket) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            try {
                this.f79900d.invoke(null, sSLSocket);
            } catch (IllegalAccessException | InvocationTargetException unused) {
                throw new AssertionError();
            }
        }

        @Override // dr3.C23049h
        /* renamed from: c */
        public void mo67536c(SSLSocket sSLSocket, String str, List<EnumC20577t> list) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i14 = 0; i14 < size; i14++) {
                EnumC20577t enumC20577t = list.get(i14);
                if (enumC20577t != EnumC20577t.HTTP_1_0) {
                    arrayList.add(enumC20577t.toString());
                }
            }
            try {
                this.f79898b.invoke(null, sSLSocket, Proxy.newProxyInstance(C23049h.class.getClassLoader(), new Class[]{this.f79901e, this.f79902f}, new c(arrayList)));
            } catch (IllegalAccessException | InvocationTargetException e14) {
                throw new AssertionError(e14);
            }
        }

        @Override // dr3.C23049h
        /* renamed from: h */
        public String mo67539h(SSLSocket sSLSocket) {
            try {
                c cVar = (c) Proxy.getInvocationHandler(this.f79899c.invoke(null, sSLSocket));
                if (!cVar.f79904b && cVar.f79905c == null) {
                    AbstractC23045d.f79885a.log(Level.INFO, "ALPN callback dropped: SPDY and HTTP/2 are disabled. Is alpn-boot on the boot class path?");
                    return null;
                }
                if (cVar.f79904b) {
                    return null;
                }
                return cVar.f79905c;
            } catch (IllegalAccessException | InvocationTargetException unused) {
                throw new AssertionError();
            }
        }
    }

    /* compiled from: Platform.java */
    /* renamed from: dr3.h$c */
    public static class c implements InvocationHandler {

        /* renamed from: a */
        public final List<String> f79903a;

        /* renamed from: b */
        public boolean f79904b;

        /* renamed from: c */
        public String f79905c;

        public c(List<String> list) {
            this.f79903a = list;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (objArr == null) {
                objArr = C23051j.f79908b;
            }
            if (name.equals("supports") && Boolean.TYPE == returnType) {
                return Boolean.TRUE;
            }
            if (name.equals("unsupported") && Void.TYPE == returnType) {
                this.f79904b = true;
                return null;
            }
            if (name.equals("protocols") && objArr.length == 0) {
                return this.f79903a;
            }
            if ((name.equals("selectProtocol") || name.equals("select")) && String.class == returnType && objArr.length == 1) {
                Object obj2 = objArr[0];
                if (obj2 instanceof List) {
                    List list = (List) obj2;
                    int size = list.size();
                    for (int i14 = 0; i14 < size; i14++) {
                        if (this.f79903a.contains(list.get(i14))) {
                            String str = (String) list.get(i14);
                            this.f79905c = str;
                            return str;
                        }
                    }
                    String str2 = this.f79903a.get(0);
                    this.f79905c = str2;
                    return str2;
                }
            }
            if ((!name.equals("protocolSelected") && !name.equals("selected")) || objArr.length != 1) {
                return method.invoke(this, objArr);
            }
            this.f79905c = (String) objArr[0];
            return null;
        }
    }

    /* renamed from: b */
    public static byte[] m67532b(List<EnumC20577t> list) {
        Buffer buffer = new Buffer();
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            EnumC20577t enumC20577t = list.get(i14);
            if (enumC20577t != EnumC20577t.HTTP_1_0) {
                buffer.writeByte(enumC20577t.toString().length());
                buffer.writeUtf8(enumC20577t.toString());
            }
        }
        return buffer.readByteArray();
    }

    /* renamed from: e */
    public static C23049h m67533e() throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        Method method;
        C23048g c23048g;
        Method method2;
        try {
            try {
                try {
                    Class.forName("com.android.org.conscrypt.OpenSSLSocketImpl");
                } catch (ClassNotFoundException unused) {
                    Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN");
                    Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider");
                    return new b(cls.getMethod("put", SSLSocket.class, cls2), cls.getMethod("get", SSLSocket.class), cls.getMethod("remove", SSLSocket.class), Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider"), Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider"));
                }
            } catch (ClassNotFoundException | NoSuchMethodException unused2) {
                return new C23049h();
            }
        } catch (ClassNotFoundException unused3) {
            Class.forName("org.apache.harmony.xnet.provider.jsse.OpenSSLSocketImpl");
        }
        C23048g c23048g2 = new C23048g(null, "setUseSessionTickets", Boolean.TYPE);
        C23048g c23048g3 = null;
        C23048g c23048g4 = new C23048g(null, "setHostname", String.class);
        try {
            Class<?> cls3 = Class.forName("android.net.TrafficStats");
            method2 = cls3.getMethod("tagSocket", Socket.class);
            try {
                method = cls3.getMethod("untagSocket", Socket.class);
                try {
                    Class.forName("android.net.Network");
                    c23048g = new C23048g(byte[].class, "getAlpnSelectedProtocol", new Class[0]);
                    try {
                        c23048g3 = new C23048g(null, "setAlpnProtocols", byte[].class);
                    } catch (ClassNotFoundException | NoSuchMethodException unused4) {
                    }
                } catch (ClassNotFoundException | NoSuchMethodException unused5) {
                    c23048g = null;
                }
            } catch (ClassNotFoundException | NoSuchMethodException unused6) {
                method = null;
                c23048g = null;
            }
        } catch (ClassNotFoundException | NoSuchMethodException unused7) {
            method = null;
            c23048g = null;
            method2 = null;
        }
        return new a(c23048g2, c23048g4, method2, method, c23048g, c23048g3);
    }

    /* renamed from: f */
    public static C23049h m67534f() {
        return f79891a;
    }

    /* renamed from: d */
    public void mo67537d(Socket socket, InetSocketAddress inetSocketAddress, int i14) throws IOException {
        socket.connect(inetSocketAddress, i14);
    }

    /* renamed from: g */
    public String m67538g() {
        return "OkHttp";
    }

    /* renamed from: h */
    public String mo67539h(SSLSocket sSLSocket) {
        return null;
    }

    /* renamed from: i */
    public void m67540i(String str) {
        System.out.println(str);
    }

    /* renamed from: a */
    public void mo67535a(SSLSocket sSLSocket) {
    }

    /* renamed from: c */
    public void mo67536c(SSLSocket sSLSocket, String str, List<EnumC20577t> list) {
    }
}
