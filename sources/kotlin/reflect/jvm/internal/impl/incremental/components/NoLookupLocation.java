package kotlin.reflect.jvm.internal.impl.incremental.components;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LookupLocation.kt */
/* loaded from: classes11.dex */
public final class NoLookupLocation implements LookupLocation {

    /* renamed from: A */
    public static final /* synthetic */ NoLookupLocation[] f161463A;

    /* renamed from: B */
    public static final /* synthetic */ EnumEntries f161464B;

    /* renamed from: d */
    public static final NoLookupLocation f161465d = new NoLookupLocation("FROM_IDE", 0);

    /* renamed from: e */
    public static final NoLookupLocation f161466e = new NoLookupLocation("FROM_BACKEND", 1);

    /* renamed from: f */
    public static final NoLookupLocation f161467f = new NoLookupLocation("FROM_TEST", 2);

    /* renamed from: g */
    public static final NoLookupLocation f161468g = new NoLookupLocation("FROM_BUILTINS", 3);

    /* renamed from: h */
    public static final NoLookupLocation f161469h = new NoLookupLocation("WHEN_CHECK_DECLARATION_CONFLICTS", 4);

    /* renamed from: i */
    public static final NoLookupLocation f161470i = new NoLookupLocation("WHEN_CHECK_OVERRIDES", 5);

    /* renamed from: j */
    public static final NoLookupLocation f161471j = new NoLookupLocation("FOR_SCRIPT", 6);

    /* renamed from: k */
    public static final NoLookupLocation f161472k = new NoLookupLocation("FROM_REFLECTION", 7);

    /* renamed from: l */
    public static final NoLookupLocation f161473l = new NoLookupLocation("WHEN_RESOLVE_DECLARATION", 8);

    /* renamed from: m */
    public static final NoLookupLocation f161474m = new NoLookupLocation("WHEN_GET_DECLARATION_SCOPE", 9);

    /* renamed from: n */
    public static final NoLookupLocation f161475n = new NoLookupLocation("WHEN_RESOLVING_DEFAULT_TYPE_ARGUMENTS", 10);

    /* renamed from: o */
    public static final NoLookupLocation f161476o = new NoLookupLocation("FOR_ALREADY_TRACKED", 11);

    /* renamed from: p */
    public static final NoLookupLocation f161477p = new NoLookupLocation("WHEN_GET_ALL_DESCRIPTORS", 12);

    /* renamed from: q */
    public static final NoLookupLocation f161478q = new NoLookupLocation("WHEN_TYPING", 13);

    /* renamed from: r */
    public static final NoLookupLocation f161479r = new NoLookupLocation("WHEN_GET_SUPER_MEMBERS", 14);

    /* renamed from: s */
    public static final NoLookupLocation f161480s = new NoLookupLocation("FOR_NON_TRACKED_SCOPE", 15);

    /* renamed from: t */
    public static final NoLookupLocation f161481t = new NoLookupLocation("FROM_SYNTHETIC_SCOPE", 16);

    /* renamed from: u */
    public static final NoLookupLocation f161482u = new NoLookupLocation("FROM_DESERIALIZATION", 17);

    /* renamed from: v */
    public static final NoLookupLocation f161483v = new NoLookupLocation("FROM_JAVA_LOADER", 18);

    /* renamed from: w */
    public static final NoLookupLocation f161484w = new NoLookupLocation("WHEN_GET_LOCAL_VARIABLE", 19);

    /* renamed from: x */
    public static final NoLookupLocation f161485x = new NoLookupLocation("WHEN_FIND_BY_FQNAME", 20);

    /* renamed from: y */
    public static final NoLookupLocation f161486y = new NoLookupLocation("WHEN_GET_COMPANION_OBJECT", 21);

    /* renamed from: z */
    public static final NoLookupLocation f161487z = new NoLookupLocation("FOR_DEFAULT_IMPORTS", 22);

    static {
        NoLookupLocation[] noLookupLocationArrM125468a = m125468a();
        f161463A = noLookupLocationArrM125468a;
        f161464B = EnumEntriesKt.m123683a(noLookupLocationArrM125468a);
    }

    public NoLookupLocation(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ NoLookupLocation[] m125468a() {
        return new NoLookupLocation[]{f161465d, f161466e, f161467f, f161468g, f161469h, f161470i, f161471j, f161472k, f161473l, f161474m, f161475n, f161476o, f161477p, f161478q, f161479r, f161480s, f161481t, f161482u, f161483v, f161484w, f161485x, f161486y, f161487z};
    }

    public static NoLookupLocation valueOf(String str) {
        return (NoLookupLocation) Enum.valueOf(NoLookupLocation.class, str);
    }

    public static NoLookupLocation[] values() {
        return (NoLookupLocation[]) f161463A.clone();
    }

    @Override // kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation
    /* renamed from: b */
    public LocationInfo mo125465b() {
        return null;
    }
}
