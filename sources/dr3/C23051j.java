package dr3;

import cr3.C20574q;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Array;
import java.net.Socket;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import okio.Buffer;
import okio.ByteString;
import okio.Source;

/* compiled from: Util.java */
/* renamed from: dr3.j */
/* loaded from: classes11.dex */
public final class C23051j {

    /* renamed from: a */
    public static final byte[] f79907a = new byte[0];

    /* renamed from: b */
    public static final String[] f79908b = new String[0];

    /* renamed from: c */
    public static final Charset f79909c = Charset.forName("UTF-8");

    /* compiled from: Util.java */
    /* renamed from: dr3.j$a */
    public static class a implements ThreadFactory {

        /* renamed from: d */
        public final /* synthetic */ String f79910d;

        /* renamed from: e */
        public final /* synthetic */ boolean f79911e;

        public a(String str, boolean z14) {
            this.f79910d = str;
            this.f79911e = z14;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, this.f79910d);
            thread.setDaemon(this.f79911e);
            return thread;
        }
    }

    /* renamed from: a */
    public static void m67546a(long j14, long j15, long j16) {
        if ((j15 | j16) < 0 || j15 > j14 || j14 - j15 < j16) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    /* renamed from: b */
    public static void m67547b(Closeable closeable, Closeable closeable2) throws IOException {
        try {
            closeable.close();
            th = null;
        } catch (Throwable th4) {
            th = th4;
        }
        try {
            closeable2.close();
        } catch (Throwable th5) {
            if (th == null) {
                th = th5;
            }
        }
        if (th == null) {
            return;
        }
        if (th instanceof IOException) {
            throw ((IOException) th);
        }
        if (th instanceof RuntimeException) {
            throw ((RuntimeException) th);
        }
        if (!(th instanceof Error)) {
            throw new AssertionError(th);
        }
        throw ((Error) th);
    }

    /* renamed from: c */
    public static void m67548c(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e14) {
                throw e14;
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: d */
    public static void m67549d(Socket socket) throws IOException {
        if (socket != null) {
            try {
                socket.close();
            } catch (AssertionError e14) {
                if (!m67560o(e14)) {
                    throw e14;
                }
            } catch (RuntimeException e15) {
                throw e15;
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: e */
    public static String[] m67550e(String[] strArr, String str) {
        int length = strArr.length;
        String[] strArr2 = new String[length + 1];
        System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
        strArr2[length] = str;
        return strArr2;
    }

    /* renamed from: f */
    public static boolean m67551f(String[] strArr, String str) {
        return Arrays.asList(strArr).contains(str);
    }

    /* renamed from: g */
    public static boolean m67552g(Source source, int i14, TimeUnit timeUnit) {
        try {
            return m67563r(source, i14, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    /* renamed from: h */
    public static boolean m67553h(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* renamed from: i */
    public static String m67554i(C20574q c20574q) {
        if (c20574q.m60192A() == C20574q.m60184i(c20574q.m60197G())) {
            return c20574q.m60206q();
        }
        return c20574q.m60206q() + ":" + c20574q.m60192A();
    }

    /* renamed from: j */
    public static <T> List<T> m67555j(List<T> list) {
        return Collections.unmodifiableList(new ArrayList(list));
    }

    /* renamed from: k */
    public static <T> List<T> m67556k(T... tArr) {
        return Collections.unmodifiableList(Arrays.asList((Object[]) tArr.clone()));
    }

    /* renamed from: l */
    public static <K, V> Map<K, V> m67557l(Map<K, V> map) {
        return Collections.unmodifiableMap(new LinkedHashMap(map));
    }

    /* renamed from: m */
    public static <T> List<T> m67558m(T[] tArr, T[] tArr2) {
        ArrayList arrayList = new ArrayList();
        for (T t14 : tArr) {
            int length = tArr2.length;
            int i14 = 0;
            while (true) {
                if (i14 < length) {
                    T t15 = tArr2[i14];
                    if (t14.equals(t15)) {
                        arrayList.add(t15);
                        break;
                    }
                    i14++;
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: n */
    public static <T> T[] m67559n(Class<T> cls, T[] tArr, T[] tArr2) {
        List listM67558m = m67558m(tArr, tArr2);
        return (T[]) listM67558m.toArray((Object[]) Array.newInstance((Class<?>) cls, listM67558m.size()));
    }

    /* renamed from: o */
    public static boolean m67560o(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }

    /* renamed from: p */
    public static String m67561p(String str) {
        try {
            return ByteString.m181080of(MessageDigest.getInstance("MD5").digest(str.getBytes("UTF-8"))).hex();
        } catch (UnsupportedEncodingException | NoSuchAlgorithmException e14) {
            throw new AssertionError(e14);
        }
    }

    /* renamed from: q */
    public static ByteString m67562q(ByteString byteString) {
        try {
            return ByteString.m181080of(MessageDigest.getInstance("SHA-1").digest(byteString.toByteArray()));
        } catch (NoSuchAlgorithmException e14) {
            throw new AssertionError(e14);
        }
    }

    /* renamed from: r */
    public static boolean m67563r(Source source, int i14, TimeUnit timeUnit) throws IOException {
        long jNanoTime = System.nanoTime();
        long jDeadlineNanoTime = source.timeout().getHasDeadline() ? source.timeout().deadlineNanoTime() - jNanoTime : Long.MAX_VALUE;
        source.timeout().deadlineNanoTime(Math.min(jDeadlineNanoTime, timeUnit.toNanos(i14)) + jNanoTime);
        try {
            Buffer buffer = new Buffer();
            while (source.read(buffer, 2048L) != -1) {
                buffer.clear();
            }
            if (jDeadlineNanoTime == Long.MAX_VALUE) {
                source.timeout().clearDeadline();
                return true;
            }
            source.timeout().deadlineNanoTime(jNanoTime + jDeadlineNanoTime);
            return true;
        } catch (InterruptedIOException unused) {
            if (jDeadlineNanoTime == Long.MAX_VALUE) {
                source.timeout().clearDeadline();
                return false;
            }
            source.timeout().deadlineNanoTime(jNanoTime + jDeadlineNanoTime);
            return false;
        } catch (Throwable th4) {
            if (jDeadlineNanoTime == Long.MAX_VALUE) {
                source.timeout().clearDeadline();
            } else {
                source.timeout().deadlineNanoTime(jNanoTime + jDeadlineNanoTime);
            }
            throw th4;
        }
    }

    /* renamed from: s */
    public static ThreadFactory m67564s(String str, boolean z14) {
        return new a(str, z14);
    }
}
