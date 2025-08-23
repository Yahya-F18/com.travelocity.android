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
/* compiled from: ProductImageWidth.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lmd0/nx2;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class nx2 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f196679f;

    /* renamed from: g */
    public static final nx2 f196680g = new nx2("FULL_WIDTH", 0, "FULL_WIDTH");

    /* renamed from: h */
    public static final nx2 f196681h = new nx2("HALF_WIDTH", 1, "HALF_WIDTH");

    /* renamed from: i */
    public static final nx2 f196682i = new nx2("QUARTER_WIDTH", 2, "QUARTER_WIDTH");

    /* renamed from: j */
    public static final nx2 f196683j = new nx2("THIRD_WIDTH", 3, "THIRD_WIDTH");

    /* renamed from: k */
    public static final nx2 f196684k = new nx2("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ nx2[] f196685l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f196686m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: ProductImageWidth.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/nx2$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/nx2;", "b", "(Ljava/lang/String;)Lmd0/nx2;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.nx2$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m154723a() {
            return nx2.f196679f;
        }

        @NotNull
        /* renamed from: b */
        public final nx2 m154724b(@NotNull String rawValue) {
            nx2 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<nx2> it = nx2.m154721i().iterator();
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
            nx2 nx2Var = next;
            return nx2Var == null ? nx2.f196684k : nx2Var;
        }

        public Companion() {
        }
    }

    static {
        nx2[] nx2VarArrM154719a = m154719a();
        f196685l = nx2VarArrM154719a;
        f196686m = EnumEntriesKt.m123683a(nx2VarArrM154719a);
        INSTANCE = new Companion(null);
        f196679f = new C46474g0("ProductImageWidth", C41063f.m123530q("FULL_WIDTH", "HALF_WIDTH", "QUARTER_WIDTH", "THIRD_WIDTH"));
    }

    public nx2(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ nx2[] m154719a() {
        return new nx2[]{f196680g, f196681h, f196682i, f196683j, f196684k};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<nx2> m154721i() {
        return f196686m;
    }

    public static nx2 valueOf(String str) {
        return (nx2) Enum.valueOf(nx2.class, str);
    }

    public static nx2[] values() {
        return (nx2[]) f196685l.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
