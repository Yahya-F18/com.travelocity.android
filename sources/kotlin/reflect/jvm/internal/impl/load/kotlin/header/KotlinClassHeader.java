package kotlin.reflect.jvm.internal.impl.load.kotlin.header;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41076s;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import org.jetbrains.annotations.NotNull;

/* compiled from: KotlinClassHeader.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class KotlinClassHeader {

    /* renamed from: a */
    @NotNull
    public final Kind f162053a;

    /* renamed from: b */
    @NotNull
    public final JvmMetadataVersion f162054b;

    /* renamed from: c */
    public final String[] f162055c;

    /* renamed from: d */
    public final String[] f162056d;

    /* renamed from: e */
    public final String[] f162057e;

    /* renamed from: f */
    public final String f162058f;

    /* renamed from: g */
    public final int f162059g;

    /* renamed from: h */
    public final String f162060h;

    /* renamed from: i */
    public final byte[] f162061i;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: KotlinClassHeader.kt */
    @SourceDebugExtension
    public static final class Kind {

        /* renamed from: e */
        @NotNull
        public static final Companion f162062e;

        /* renamed from: f */
        @NotNull
        public static final Map<Integer, Kind> f162063f;

        /* renamed from: g */
        public static final Kind f162064g = new Kind("UNKNOWN", 0, 0);

        /* renamed from: h */
        public static final Kind f162065h = new Kind("CLASS", 1, 1);

        /* renamed from: i */
        public static final Kind f162066i = new Kind("FILE_FACADE", 2, 2);

        /* renamed from: j */
        public static final Kind f162067j = new Kind("SYNTHETIC_CLASS", 3, 3);

        /* renamed from: k */
        public static final Kind f162068k = new Kind("MULTIFILE_CLASS", 4, 4);

        /* renamed from: l */
        public static final Kind f162069l = new Kind("MULTIFILE_CLASS_PART", 5, 5);

        /* renamed from: m */
        public static final /* synthetic */ Kind[] f162070m;

        /* renamed from: n */
        public static final /* synthetic */ EnumEntries f162071n;

        /* renamed from: d */
        public final int f162072d;

        /* compiled from: KotlinClassHeader.kt */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Kind m126465a(int i14) {
                Kind kind = (Kind) Kind.f162063f.get(Integer.valueOf(i14));
                return kind == null ? Kind.f162064g : kind;
            }

            private Companion() {
            }
        }

        static {
            Kind[] kindArrM126462a = m126462a();
            f162070m = kindArrM126462a;
            f162071n = EnumEntriesKt.m123683a(kindArrM126462a);
            f162062e = new Companion(null);
            Kind[] kindArrValues = values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(kindArrValues.length), 16));
            for (Kind kind : kindArrValues) {
                linkedHashMap.put(Integer.valueOf(kind.f162072d), kind);
            }
            f162063f = linkedHashMap;
        }

        public Kind(String str, int i14, int i15) {
            this.f162072d = i15;
        }

        /* renamed from: a */
        public static final /* synthetic */ Kind[] m126462a() {
            return new Kind[]{f162064g, f162065h, f162066i, f162067j, f162068k, f162069l};
        }

        @JvmStatic
        @NotNull
        /* renamed from: i */
        public static final Kind m126464i(int i14) {
            return f162062e.m126465a(i14);
        }

        public static Kind valueOf(String str) {
            return (Kind) Enum.valueOf(Kind.class, str);
        }

        public static Kind[] values() {
            return (Kind[]) f162070m.clone();
        }
    }

    public KotlinClassHeader(@NotNull Kind kind, @NotNull JvmMetadataVersion metadataVersion, String[] strArr, String[] strArr2, String[] strArr3, String str, int i14, String str2, byte[] bArr) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        this.f162053a = kind;
        this.f162054b = metadataVersion;
        this.f162055c = strArr;
        this.f162056d = strArr2;
        this.f162057e = strArr3;
        this.f162058f = str;
        this.f162059g = i14;
        this.f162060h = str2;
        this.f162061i = bArr;
    }

    /* renamed from: a */
    public final String[] m126452a() {
        return this.f162055c;
    }

    /* renamed from: b */
    public final String[] m126453b() {
        return this.f162056d;
    }

    @NotNull
    /* renamed from: c */
    public final Kind m126454c() {
        return this.f162053a;
    }

    @NotNull
    /* renamed from: d */
    public final JvmMetadataVersion m126455d() {
        return this.f162054b;
    }

    /* renamed from: e */
    public final String m126456e() {
        String str = this.f162058f;
        if (this.f162053a == Kind.f162069l) {
            return str;
        }
        return null;
    }

    @NotNull
    /* renamed from: f */
    public final List<String> m126457f() {
        String[] strArr = this.f162055c;
        if (this.f162053a != Kind.f162068k) {
            strArr = null;
        }
        List<String> listM123146d = strArr != null ? ArraysKt___ArraysJvmKt.m123146d(strArr) : null;
        return listM123146d == null ? C41063f.m123527n() : listM123146d;
    }

    /* renamed from: g */
    public final String[] m126458g() {
        return this.f162057e;
    }

    /* renamed from: h */
    public final boolean m126459h(int i14, int i15) {
        return (i14 & i15) != 0;
    }

    /* renamed from: i */
    public final boolean m126460i() {
        return m126459h(this.f162059g, 2);
    }

    /* renamed from: j */
    public final boolean m126461j() {
        return m126459h(this.f162059g, 16) && !m126459h(this.f162059g, 32);
    }

    @NotNull
    public String toString() {
        return this.f162053a + " version=" + this.f162054b;
    }
}
