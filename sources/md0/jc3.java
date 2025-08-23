package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.packages.data.PackagesConstants;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46474g0;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ShoppingPathType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lmd0/jc3;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class jc3 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f193599f;

    /* renamed from: g */
    public static final jc3 f193600g = new jc3("ATTACH", 0, "ATTACH");

    /* renamed from: h */
    public static final jc3 f193601h = new jc3(PackagesConstants.UDP_LOB, 1, PackagesConstants.UDP_LOB);

    /* renamed from: i */
    public static final jc3 f193602i = new jc3("STANDALONE", 2, "STANDALONE");

    /* renamed from: j */
    public static final jc3 f193603j = new jc3("UNKNOWN__", 3, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ jc3[] f193604k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f193605l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: ShoppingPathType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/jc3$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/jc3;", "b", "(Ljava/lang/String;)Lmd0/jc3;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.jc3$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m152101a() {
            return jc3.f193599f;
        }

        @NotNull
        /* renamed from: b */
        public final jc3 m152102b(@NotNull String rawValue) {
            jc3 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<jc3> it = jc3.m152099i().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(next.getRawValue(), rawValue)) {
                    break;
                }
            }
            jc3 jc3Var = next;
            return jc3Var == null ? jc3.f193603j : jc3Var;
        }

        public Companion() {
        }
    }

    static {
        jc3[] jc3VarArrM152097a = m152097a();
        f193604k = jc3VarArrM152097a;
        f193605l = EnumEntriesKt.m123683a(jc3VarArrM152097a);
        INSTANCE = new Companion(null);
        f193599f = new C46474g0("ShoppingPathType", C41063f.m123530q("ATTACH", PackagesConstants.UDP_LOB, "STANDALONE"));
    }

    public jc3(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ jc3[] m152097a() {
        return new jc3[]{f193600g, f193601h, f193602i, f193603j};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<jc3> m152099i() {
        return f193605l;
    }

    public static jc3 valueOf(String str) {
        return (jc3) Enum.valueOf(jc3.class, str);
    }

    public static jc3[] values() {
        return (jc3[]) f193604k.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
