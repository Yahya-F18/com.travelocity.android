package p376ka;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: Cache.java */
/* renamed from: ka.a */
/* loaded from: classes12.dex */
public interface InterfaceC38980a {

    /* compiled from: Cache.java */
    /* renamed from: ka.a$a */
    public static class a {

        /* renamed from: a */
        public byte[] f151049a;

        /* renamed from: b */
        public String f151050b;

        /* renamed from: c */
        public long f151051c;

        /* renamed from: d */
        public long f151052d;

        /* renamed from: e */
        public long f151053e;

        /* renamed from: f */
        public long f151054f;

        /* renamed from: g */
        public Map<String, String> f151055g = Collections.EMPTY_MAP;

        /* renamed from: h */
        public List<C38984e> f151056h;

        /* renamed from: a */
        public boolean m116452a() {
            return m116453b(System.currentTimeMillis());
        }

        /* renamed from: b */
        public boolean m116453b(long j14) {
            return this.f151053e < j14;
        }

        /* renamed from: c */
        public boolean m116454c(long j14) {
            return this.f151054f < j14;
        }
    }

    /* renamed from: a */
    void mo34948a(String str, boolean z14);

    /* renamed from: b */
    void mo34949b(String str, a aVar);

    a get(String str);

    void initialize();
}
