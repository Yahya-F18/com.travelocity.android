package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
/* compiled from: EMImageSize.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\b¨\u0006\u0011"}, m122960d2 = {"Lmd0/cs0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class cs0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f189371f;

    /* renamed from: g */
    public static final cs0 f189372g = new cs0("L", 0, "L");

    /* renamed from: h */
    public static final cs0 f189373h = new cs0("M", 1, "M");

    /* renamed from: i */
    public static final cs0 f189374i = new cs0("S", 2, "S");

    /* renamed from: j */
    public static final cs0 f189375j = new cs0("XL", 3, "XL");

    /* renamed from: k */
    public static final cs0 f189376k = new cs0("XS", 4, "XS");

    /* renamed from: l */
    public static final cs0 f189377l = new cs0("UNKNOWN__", 5, "UNKNOWN__");

    /* renamed from: m */
    public static final /* synthetic */ cs0[] f189378m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f189379n;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: EMImageSize.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/cs0$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/cs0;", "b", "(Ljava/lang/String;)Lmd0/cs0;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.cs0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m148487a() {
            return cs0.f189371f;
        }

        @NotNull
        /* renamed from: b */
        public final cs0 m148488b(@NotNull String rawValue) {
            cs0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<cs0> it = cs0.m148485i().iterator();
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
            cs0 cs0Var = next;
            return cs0Var == null ? cs0.f189377l : cs0Var;
        }

        public Companion() {
        }
    }

    static {
        cs0[] cs0VarArrM148483a = m148483a();
        f189378m = cs0VarArrM148483a;
        f189379n = EnumEntriesKt.m123683a(cs0VarArrM148483a);
        INSTANCE = new Companion(null);
        f189371f = new C46474g0("EMImageSize", C41063f.m123530q("L", "M", "S", "XL", "XS"));
    }

    public cs0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ cs0[] m148483a() {
        return new cs0[]{f189372g, f189373h, f189374i, f189375j, f189376k, f189377l};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<cs0> m148485i() {
        return f189379n;
    }

    public static cs0 valueOf(String str) {
        return (cs0) Enum.valueOf(cs0.class, str);
    }

    public static cs0[] values() {
        return (cs0[]) f189378m.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
