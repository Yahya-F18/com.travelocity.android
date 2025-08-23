package androidx.media3.datasource.cache;

import java.io.File;
import java.io.IOException;
import p371k5.C38696e;
import p371k5.C38700i;
import p371k5.InterfaceC38699h;

/* loaded from: classes.dex */
public interface Cache {

    public static class CacheException extends IOException {
        public CacheException(String str) {
            super(str);
        }

        public CacheException(Throwable th4) {
            super(th4);
        }

        public CacheException(String str, Throwable th4) {
            super(str, th4);
        }
    }

    /* renamed from: androidx.media3.datasource.cache.Cache$a */
    public interface InterfaceC4226a {
        /* renamed from: c */
        void mo19488c(Cache cache, C38696e c38696e, C38696e c38696e2);

        /* renamed from: e */
        void mo19489e(Cache cache, C38696e c38696e);

        /* renamed from: f */
        void mo19490f(Cache cache, C38696e c38696e);
    }

    /* renamed from: a */
    InterfaceC38699h mo19480a(String str);

    /* renamed from: b */
    void mo19481b(C38696e c38696e);

    /* renamed from: c */
    void mo19482c(C38696e c38696e);

    /* renamed from: d */
    C38696e mo19483d(String str, long j14, long j15) throws InterruptedException, CacheException;

    /* renamed from: e */
    File mo19484e(String str, long j14, long j15) throws CacheException;

    /* renamed from: f */
    void mo19485f(String str, C38700i c38700i) throws CacheException;

    /* renamed from: g */
    C38696e mo19486g(String str, long j14, long j15) throws CacheException;

    /* renamed from: h */
    void mo19487h(File file, long j14) throws CacheException;
}
