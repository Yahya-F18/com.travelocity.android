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
/* compiled from: TextTheme.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m122960d2 = {"Lmd0/sn3;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class sn3 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f200929f;

    /* renamed from: g */
    public static final sn3 f200930g = new sn3("EMPHASIS", 0, "EMPHASIS");

    /* renamed from: h */
    public static final sn3 f200931h = new sn3("INVERSE", 1, "INVERSE");

    /* renamed from: i */
    public static final sn3 f200932i = new sn3("LOYALTY", 2, "LOYALTY");

    /* renamed from: j */
    public static final sn3 f200933j = new sn3("NEGATIVE", 3, "NEGATIVE");

    /* renamed from: k */
    public static final sn3 f200934k = new sn3("POSITIVE", 4, "POSITIVE");

    /* renamed from: l */
    public static final sn3 f200935l = new sn3("PRIMARY", 5, "PRIMARY");

    /* renamed from: m */
    public static final sn3 f200936m = new sn3("SECONDARY", 6, "SECONDARY");

    /* renamed from: n */
    public static final sn3 f200937n = new sn3("UNKNOWN__", 7, "UNKNOWN__");

    /* renamed from: o */
    public static final /* synthetic */ sn3[] f200938o;

    /* renamed from: p */
    public static final /* synthetic */ EnumEntries f200939p;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: TextTheme.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/sn3$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/sn3;", "b", "(Ljava/lang/String;)Lmd0/sn3;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.sn3$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m158101a() {
            return sn3.f200929f;
        }

        @NotNull
        /* renamed from: b */
        public final sn3 m158102b(@NotNull String rawValue) {
            sn3 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<sn3> it = sn3.m158099i().iterator();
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
            sn3 sn3Var = next;
            return sn3Var == null ? sn3.f200937n : sn3Var;
        }

        public Companion() {
        }
    }

    static {
        sn3[] sn3VarArrM158097a = m158097a();
        f200938o = sn3VarArrM158097a;
        f200939p = EnumEntriesKt.m123683a(sn3VarArrM158097a);
        INSTANCE = new Companion(null);
        f200929f = new C46474g0("TextTheme", C41063f.m123530q("EMPHASIS", "INVERSE", "LOYALTY", "NEGATIVE", "POSITIVE", "PRIMARY", "SECONDARY"));
    }

    public sn3(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ sn3[] m158097a() {
        return new sn3[]{f200930g, f200931h, f200932i, f200933j, f200934k, f200935l, f200936m, f200937n};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<sn3> m158099i() {
        return f200939p;
    }

    public static sn3 valueOf(String str) {
        return (sn3) Enum.valueOf(sn3.class, str);
    }

    public static sn3[] values() {
        return (sn3[]) f200938o.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
