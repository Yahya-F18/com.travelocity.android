package com.android.volley.toolbox;

import android.os.SystemClock;
import com.android.volley.VolleyError;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import p376ka.AbstractC38988i;
import p376ka.C38984e;
import p376ka.C38987h;
import p376ka.InterfaceC38985f;

/* compiled from: BasicNetwork.java */
/* renamed from: com.android.volley.toolbox.b */
/* loaded from: classes12.dex */
public class C8654b implements InterfaceC38985f {

    /* renamed from: a */
    @Deprecated
    public final InterfaceC8659g f43766a;

    /* renamed from: b */
    public final AbstractC8653a f43767b;

    /* renamed from: c */
    public final C8655c f43768c;

    public C8654b(AbstractC8653a abstractC8653a) {
        this(abstractC8653a, new C8655c(4096));
    }

    @Override // p376ka.InterfaceC38985f
    /* renamed from: a */
    public C38987h mo34933a(AbstractC38988i<?> abstractC38988i) throws IOException, VolleyError {
        IOException iOException;
        C8658f c8658f;
        byte[] bArr;
        AbstractC38988i<?> abstractC38988i2;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        while (true) {
            try {
                C8658f c8658fMo34932a = this.f43767b.mo34932a(abstractC38988i, C8657e.m34966c(abstractC38988i.getCacheEntry()));
                try {
                    int iM34976d = c8658fMo34932a.m34976d();
                    List<C38984e> listM34975c = c8658fMo34932a.m34975c();
                    if (iM34976d == 304) {
                        return C8664l.m34989b(abstractC38988i, SystemClock.elapsedRealtime() - jElapsedRealtime, listM34975c);
                    }
                    InputStream inputStreamM34973a = c8658fMo34932a.m34973a();
                    byte[] bArrM34990c = inputStreamM34973a != null ? C8664l.m34990c(inputStreamM34973a, c8658fMo34932a.m34974b(), this.f43768c) : new byte[0];
                    try {
                        C8664l.m34991d(SystemClock.elapsedRealtime() - jElapsedRealtime, abstractC38988i, bArrM34990c, iM34976d);
                        if (iM34976d < 200 || iM34976d > 299) {
                            throw new IOException();
                        }
                        return new C38987h(iM34976d, bArrM34990c, false, SystemClock.elapsedRealtime() - jElapsedRealtime, listM34975c);
                    } catch (IOException e14) {
                        e = e14;
                        abstractC38988i2 = abstractC38988i;
                        c8658f = c8658fMo34932a;
                        bArr = bArrM34990c;
                        iOException = e;
                        C8664l.m34988a(abstractC38988i2, C8664l.m34992e(abstractC38988i2, iOException, jElapsedRealtime, c8658f, bArr));
                        abstractC38988i = abstractC38988i2;
                    }
                } catch (IOException e15) {
                    e = e15;
                    bArr = null;
                    c8658f = c8658fMo34932a;
                    abstractC38988i2 = abstractC38988i;
                }
            } catch (IOException e16) {
                iOException = e16;
                c8658f = null;
                bArr = null;
                abstractC38988i2 = abstractC38988i;
            }
            C8664l.m34988a(abstractC38988i2, C8664l.m34992e(abstractC38988i2, iOException, jElapsedRealtime, c8658f, bArr));
            abstractC38988i = abstractC38988i2;
        }
    }

    public C8654b(AbstractC8653a abstractC8653a, C8655c c8655c) {
        this.f43767b = abstractC8653a;
        this.f43766a = abstractC8653a;
        this.f43768c = c8655c;
    }
}
