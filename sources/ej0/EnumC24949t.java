package ej0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ResolverCacheConfig.java */
/* renamed from: ej0.t */
/* loaded from: classes17.dex */
public abstract class EnumC24949t {

    /* renamed from: d */
    public static final EnumC24949t f89730d;

    /* renamed from: e */
    public static final EnumC24949t f89731e;

    /* renamed from: f */
    public static final EnumC24949t f89732f;

    /* renamed from: g */
    public static final EnumC24949t f89733g;

    /* renamed from: h */
    public static final EnumC24949t f89734h;

    /* renamed from: i */
    public static final /* synthetic */ EnumC24949t[] f89735i = m74089a();

    /* compiled from: ResolverCacheConfig.java */
    /* renamed from: ej0.t$a */
    public enum a extends EnumC24949t {
        public a(String str, int i14) {
            super(str, i14);
        }
    }

    /* compiled from: ResolverCacheConfig.java */
    /* renamed from: ej0.t$b */
    public enum b extends EnumC24949t {
        public b(String str, int i14) {
            super(str, i14);
        }
    }

    /* compiled from: ResolverCacheConfig.java */
    /* renamed from: ej0.t$c */
    public enum c extends EnumC24949t {
        public c(String str, int i14) {
            super(str, i14);
        }
    }

    /* compiled from: ResolverCacheConfig.java */
    /* renamed from: ej0.t$d */
    public enum d extends EnumC24949t {
        public d(String str, int i14) {
            super(str, i14);
        }
    }

    /* compiled from: ResolverCacheConfig.java */
    /* renamed from: ej0.t$e */
    public enum e extends EnumC24949t {
        public e(String str, int i14) {
            super(str, i14);
        }
    }

    static {
        f89730d = new a("LARGE", 0);
        f89731e = new b("MEMOS", 1);
        f89732f = new c("NO_MEMOS", 2);
        f89733g = new d("SMALL", 3);
        f89734h = new e("LEGACY", 4);
    }

    /* renamed from: a */
    public static /* synthetic */ EnumC24949t[] m74089a() {
        return new EnumC24949t[]{f89730d, f89731e, f89732f, f89733g, f89734h};
    }

    public static EnumC24949t valueOf(String str) {
        return (EnumC24949t) Enum.valueOf(EnumC24949t.class, str);
    }

    public static EnumC24949t[] values() {
        return (EnumC24949t[]) f89735i.clone();
    }

    public EnumC24949t(String str, int i14) {
    }
}
