package bp3;

import okhttp3.internal.p482ws.RealWebSocket;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: StorageUnit.java */
/* renamed from: bp3.k */
/* loaded from: classes10.dex */
public abstract class EnumC6848k {

    /* renamed from: e */
    public static final EnumC6848k f35763e = new a("TERABYTES", 0, 1099511627776L);

    /* renamed from: f */
    public static final EnumC6848k f35764f = new EnumC6848k("GIGABYTES", 1, 1073741824) { // from class: bp3.k.b
        {
            a aVar = null;
        }
    };

    /* renamed from: g */
    public static final EnumC6848k f35765g = new EnumC6848k("MEGABYTES", 2, 1048576) { // from class: bp3.k.c
        {
            a aVar = null;
        }
    };

    /* renamed from: h */
    public static final EnumC6848k f35766h = new EnumC6848k("KILOBYTES", 3, RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE) { // from class: bp3.k.d
        {
            a aVar = null;
        }
    };

    /* renamed from: i */
    public static final EnumC6848k f35767i = new EnumC6848k("BYTES", 4, 1) { // from class: bp3.k.e
        {
            a aVar = null;
        }
    };

    /* renamed from: j */
    public static final /* synthetic */ EnumC6848k[] f35768j = m29490a();

    /* renamed from: d */
    public long f35769d;

    /* compiled from: StorageUnit.java */
    /* renamed from: bp3.k$a */
    public enum a extends EnumC6848k {
        public a(String str, int i14, long j14) {
            super(str, i14, j14, null);
        }
    }

    public /* synthetic */ EnumC6848k(String str, int i14, long j14, a aVar) {
        this(str, i14, j14);
    }

    /* renamed from: a */
    public static /* synthetic */ EnumC6848k[] m29490a() {
        return new EnumC6848k[]{f35763e, f35764f, f35765g, f35766h, f35767i};
    }

    public static EnumC6848k valueOf(String str) {
        return (EnumC6848k) Enum.valueOf(EnumC6848k.class, str);
    }

    public static EnumC6848k[] values() {
        return (EnumC6848k[]) f35768j.clone();
    }

    /* renamed from: b */
    public long m29491b(long j14) {
        return (j14 * this.f35769d) / f35766h.f35769d;
    }

    public EnumC6848k(String str, int i14, long j14) {
        this.f35769d = j14;
    }
}
