package com.android.volley.toolbox;

import java.io.UnsupportedEncodingException;
import p376ka.AbstractC38988i;
import p376ka.C38987h;
import p376ka.C38990k;
import p376ka.C38993n;

/* compiled from: JsonRequest.java */
/* renamed from: com.android.volley.toolbox.k */
/* loaded from: classes12.dex */
public abstract class AbstractC8663k<T> extends AbstractC38988i<T> {
    protected static final String PROTOCOL_CHARSET = "utf-8";
    private static final String PROTOCOL_CONTENT_TYPE = String.format("application/json; charset=%s", PROTOCOL_CHARSET);
    private C38990k.b<T> mListener;
    private final Object mLock;
    private final String mRequestBody;

    @Deprecated
    public AbstractC8663k(String str, String str2, C38990k.b<T> bVar, C38990k.a aVar) {
        this(-1, str, str2, bVar, aVar);
    }

    @Override // p376ka.AbstractC38988i
    public void cancel() {
        super.cancel();
        synchronized (this.mLock) {
            this.mListener = null;
        }
    }

    @Override // p376ka.AbstractC38988i
    public void deliverResponse(T t14) {
        C38990k.b<T> bVar;
        synchronized (this.mLock) {
            bVar = this.mListener;
        }
        if (bVar != null) {
            bVar.onResponse(t14);
        }
    }

    @Override // p376ka.AbstractC38988i
    public byte[] getBody() {
        try {
            String str = this.mRequestBody;
            if (str == null) {
                return null;
            }
            return str.getBytes(PROTOCOL_CHARSET);
        } catch (UnsupportedEncodingException unused) {
            C38993n.m116495f("Unsupported Encoding while trying to get the bytes of %s using %s", this.mRequestBody, PROTOCOL_CHARSET);
            return null;
        }
    }

    @Override // p376ka.AbstractC38988i
    public String getBodyContentType() {
        return PROTOCOL_CONTENT_TYPE;
    }

    @Override // p376ka.AbstractC38988i
    @Deprecated
    public byte[] getPostBody() {
        return getBody();
    }

    @Override // p376ka.AbstractC38988i
    @Deprecated
    public String getPostBodyContentType() {
        return getBodyContentType();
    }

    @Override // p376ka.AbstractC38988i
    public abstract C38990k<T> parseNetworkResponse(C38987h c38987h);

    public AbstractC8663k(int i14, String str, String str2, C38990k.b<T> bVar, C38990k.a aVar) {
        super(i14, str, aVar);
        this.mLock = new Object();
        this.mListener = bVar;
        this.mRequestBody = str2;
    }
}
