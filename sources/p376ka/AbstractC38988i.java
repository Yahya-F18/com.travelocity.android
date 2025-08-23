package p376ka;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.android.volley.AuthFailureError;
import com.android.volley.VolleyError;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Collections;
import java.util.Map;
import p376ka.C38990k;
import p376ka.C38993n;
import p376ka.InterfaceC38980a;

/* compiled from: Request.java */
/* renamed from: ka.i */
/* loaded from: classes12.dex */
public abstract class AbstractC38988i<T> implements Comparable<AbstractC38988i<T>> {
    private static final String DEFAULT_PARAMS_ENCODING = "UTF-8";
    private InterfaceC38980a.a mCacheEntry;
    private boolean mCanceled;
    private final int mDefaultTrafficStatsTag;
    private C38990k.a mErrorListener;
    private final C38993n.a mEventLog;
    private final Object mLock;
    private final int mMethod;
    private b mRequestCompleteListener;
    private C38989j mRequestQueue;
    private boolean mResponseDelivered;
    private InterfaceC38992m mRetryPolicy;
    private Integer mSequence;
    private boolean mShouldCache;
    private boolean mShouldRetryConnectionErrors;
    private boolean mShouldRetryServerErrors;
    private Object mTag;
    private final String mUrl;

    /* compiled from: Request.java */
    /* renamed from: ka.i$a */
    public class a implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ String f151089d;

        /* renamed from: e */
        public final /* synthetic */ long f151090e;

        public a(String str, long j14) {
            this.f151089d = str;
            this.f151090e = j14;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC38988i.this.mEventLog.m116496a(this.f151089d, this.f151090e);
            AbstractC38988i.this.mEventLog.m116497b(AbstractC38988i.this.toString());
        }
    }

    /* compiled from: Request.java */
    /* renamed from: ka.i$b */
    public interface b {
        /* renamed from: a */
        void mo116475a(AbstractC38988i<?> abstractC38988i);

        /* renamed from: b */
        void mo116476b(AbstractC38988i<?> abstractC38988i, C38990k<?> c38990k);
    }

    /* compiled from: Request.java */
    /* renamed from: ka.i$c */
    public enum c {
        LOW,
        NORMAL,
        HIGH,
        IMMEDIATE
    }

    @Deprecated
    public AbstractC38988i(String str, C38990k.a aVar) {
        this(-1, str, aVar);
    }

    private byte[] encodeParameters(Map<String, String> map, String str) {
        StringBuilder sb4 = new StringBuilder();
        try {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getKey() == null || entry.getValue() == null) {
                    throw new IllegalArgumentException(String.format("Request#getParams() or Request#getPostParams() returned a map containing a null key or value: (%s, %s). All keys and values must be non-null.", entry.getKey(), entry.getValue()));
                }
                sb4.append(URLEncoder.encode(entry.getKey(), str));
                sb4.append('=');
                sb4.append(URLEncoder.encode(entry.getValue(), str));
                sb4.append('&');
            }
            return sb4.toString().getBytes(str);
        } catch (UnsupportedEncodingException e14) {
            throw new RuntimeException("Encoding not supported: " + str, e14);
        }
    }

    private static int findDefaultTrafficStatsTag(String str) {
        Uri uri;
        String host;
        if (TextUtils.isEmpty(str) || (uri = Uri.parse(str)) == null || (host = uri.getHost()) == null) {
            return 0;
        }
        return host.hashCode();
    }

    public void addMarker(String str) {
        if (C38993n.a.f151115c) {
            this.mEventLog.m116496a(str, Thread.currentThread().getId());
        }
    }

    public void cancel() {
        synchronized (this.mLock) {
            this.mCanceled = true;
            this.mErrorListener = null;
        }
    }

    public void deliverError(VolleyError volleyError) {
        C38990k.a aVar;
        synchronized (this.mLock) {
            aVar = this.mErrorListener;
        }
        if (aVar != null) {
            aVar.onErrorResponse(volleyError);
        }
    }

    public abstract void deliverResponse(T t14);

    public void finish(String str) {
        C38989j c38989j = this.mRequestQueue;
        if (c38989j != null) {
            c38989j.m116479c(this);
        }
        if (C38993n.a.f151115c) {
            long id4 = Thread.currentThread().getId();
            if (Looper.myLooper() != Looper.getMainLooper()) {
                new Handler(Looper.getMainLooper()).post(new a(str, id4));
            } else {
                this.mEventLog.m116496a(str, id4);
                this.mEventLog.m116497b(toString());
            }
        }
    }

    public byte[] getBody() throws AuthFailureError {
        Map<String, String> params = getParams();
        if (params == null || params.size() <= 0) {
            return null;
        }
        return encodeParameters(params, getParamsEncoding());
    }

    public String getBodyContentType() {
        return "application/x-www-form-urlencoded; charset=" + getParamsEncoding();
    }

    public InterfaceC38980a.a getCacheEntry() {
        return this.mCacheEntry;
    }

    public String getCacheKey() {
        String url = getUrl();
        int method = getMethod();
        if (method == 0 || method == -1) {
            return url;
        }
        return Integer.toString(method) + '-' + url;
    }

    public C38990k.a getErrorListener() {
        C38990k.a aVar;
        synchronized (this.mLock) {
            aVar = this.mErrorListener;
        }
        return aVar;
    }

    public Map<String, String> getHeaders() throws AuthFailureError {
        return Collections.EMPTY_MAP;
    }

    public int getMethod() {
        return this.mMethod;
    }

    public Map<String, String> getParams() throws AuthFailureError {
        return null;
    }

    public String getParamsEncoding() {
        return DEFAULT_PARAMS_ENCODING;
    }

    @Deprecated
    public byte[] getPostBody() throws AuthFailureError {
        Map<String, String> postParams = getPostParams();
        if (postParams == null || postParams.size() <= 0) {
            return null;
        }
        return encodeParameters(postParams, getPostParamsEncoding());
    }

    @Deprecated
    public String getPostBodyContentType() {
        return getBodyContentType();
    }

    @Deprecated
    public Map<String, String> getPostParams() throws AuthFailureError {
        return getParams();
    }

    @Deprecated
    public String getPostParamsEncoding() {
        return getParamsEncoding();
    }

    public c getPriority() {
        return c.NORMAL;
    }

    public InterfaceC38992m getRetryPolicy() {
        return this.mRetryPolicy;
    }

    public final int getSequence() {
        Integer num = this.mSequence;
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("getSequence called before setSequence");
    }

    public Object getTag() {
        return this.mTag;
    }

    public final int getTimeoutMs() {
        return getRetryPolicy().mo116461c();
    }

    public int getTrafficStatsTag() {
        return this.mDefaultTrafficStatsTag;
    }

    public String getUrl() {
        return this.mUrl;
    }

    public boolean hasHadResponseDelivered() {
        boolean z14;
        synchronized (this.mLock) {
            z14 = this.mResponseDelivered;
        }
        return z14;
    }

    public boolean isCanceled() {
        boolean z14;
        synchronized (this.mLock) {
            z14 = this.mCanceled;
        }
        return z14;
    }

    public void markDelivered() {
        synchronized (this.mLock) {
            this.mResponseDelivered = true;
        }
    }

    public void notifyListenerResponseNotUsable() {
        b bVar;
        synchronized (this.mLock) {
            bVar = this.mRequestCompleteListener;
        }
        if (bVar != null) {
            bVar.mo116475a(this);
        }
    }

    public void notifyListenerResponseReceived(C38990k<?> c38990k) {
        b bVar;
        synchronized (this.mLock) {
            bVar = this.mRequestCompleteListener;
        }
        if (bVar != null) {
            bVar.mo116476b(this, c38990k);
        }
    }

    public abstract C38990k<T> parseNetworkResponse(C38987h c38987h);

    public void sendEvent(int i14) {
        C38989j c38989j = this.mRequestQueue;
        if (c38989j != null) {
            c38989j.m116481e(this, i14);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC38988i<?> setCacheEntry(InterfaceC38980a.a aVar) {
        this.mCacheEntry = aVar;
        return this;
    }

    public void setNetworkRequestCompleteListener(b bVar) {
        synchronized (this.mLock) {
            this.mRequestCompleteListener = bVar;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC38988i<?> setRequestQueue(C38989j c38989j) {
        this.mRequestQueue = c38989j;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC38988i<?> setRetryPolicy(InterfaceC38992m interfaceC38992m) {
        this.mRetryPolicy = interfaceC38992m;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final AbstractC38988i<?> setSequence(int i14) {
        this.mSequence = Integer.valueOf(i14);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final AbstractC38988i<?> setShouldCache(boolean z14) {
        this.mShouldCache = z14;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final AbstractC38988i<?> setShouldRetryConnectionErrors(boolean z14) {
        this.mShouldRetryConnectionErrors = z14;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final AbstractC38988i<?> setShouldRetryServerErrors(boolean z14) {
        this.mShouldRetryServerErrors = z14;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC38988i<?> setTag(Object obj) {
        this.mTag = obj;
        return this;
    }

    public final boolean shouldCache() {
        return this.mShouldCache;
    }

    public final boolean shouldRetryConnectionErrors() {
        return this.mShouldRetryConnectionErrors;
    }

    public final boolean shouldRetryServerErrors() {
        return this.mShouldRetryServerErrors;
    }

    public String toString() {
        String str = "0x" + Integer.toHexString(getTrafficStatsTag());
        StringBuilder sb4 = new StringBuilder();
        sb4.append(isCanceled() ? "[X] " : "[ ] ");
        sb4.append(getUrl());
        sb4.append(" ");
        sb4.append(str);
        sb4.append(" ");
        sb4.append(getPriority());
        sb4.append(" ");
        sb4.append(this.mSequence);
        return sb4.toString();
    }

    public AbstractC38988i(int i14, String str, C38990k.a aVar) {
        this.mEventLog = C38993n.a.f151115c ? new C38993n.a() : null;
        this.mLock = new Object();
        this.mShouldCache = true;
        this.mCanceled = false;
        this.mResponseDelivered = false;
        this.mShouldRetryServerErrors = false;
        this.mShouldRetryConnectionErrors = false;
        this.mCacheEntry = null;
        this.mMethod = i14;
        this.mUrl = str;
        this.mErrorListener = aVar;
        setRetryPolicy(new C38982c());
        this.mDefaultTrafficStatsTag = findDefaultTrafficStatsTag(str);
    }

    @Override // java.lang.Comparable
    public int compareTo(AbstractC38988i<T> abstractC38988i) {
        int iOrdinal;
        int iOrdinal2;
        c priority = getPriority();
        c priority2 = abstractC38988i.getPriority();
        if (priority == priority2) {
            iOrdinal = this.mSequence.intValue();
            iOrdinal2 = abstractC38988i.mSequence.intValue();
        } else {
            iOrdinal = priority2.ordinal();
            iOrdinal2 = priority.ordinal();
        }
        return iOrdinal - iOrdinal2;
    }

    public VolleyError parseNetworkError(VolleyError volleyError) {
        return volleyError;
    }
}
