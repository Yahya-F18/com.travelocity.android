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
/* compiled from: PropertyFilterAccessibility.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, m122960d2 = {"Lmd0/r03;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "m", "n", "o", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class r03 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f198838f;

    /* renamed from: g */
    public static final r03 f198839g = new r03("ACCESSIBLE_BATHROOM", 0, "ACCESSIBLE_BATHROOM");

    /* renamed from: h */
    public static final r03 f198840h = new r03("ACCESSIBLE_PARKING", 1, "ACCESSIBLE_PARKING");

    /* renamed from: i */
    public static final r03 f198841i = new r03("ELEVATOR", 2, "ELEVATOR");

    /* renamed from: j */
    public static final r03 f198842j = new r03("IN_ROOM_ACCESSIBLE", 3, "IN_ROOM_ACCESSIBLE");

    /* renamed from: k */
    public static final r03 f198843k = new r03("ROLL_IN_SHOWER", 4, "ROLL_IN_SHOWER");

    /* renamed from: l */
    public static final r03 f198844l = new r03("SERVICE_ANIMAL", 5, "SERVICE_ANIMAL");

    /* renamed from: m */
    public static final r03 f198845m = new r03("SIGN_LANGUAGE_INTERPRETER", 6, "SIGN_LANGUAGE_INTERPRETER");

    /* renamed from: n */
    public static final r03 f198846n = new r03("STAIR_FREE_PATH", 7, "STAIR_FREE_PATH");

    /* renamed from: o */
    public static final r03 f198847o = new r03("UNKNOWN__", 8, "UNKNOWN__");

    /* renamed from: p */
    public static final /* synthetic */ r03[] f198848p;

    /* renamed from: q */
    public static final /* synthetic */ EnumEntries f198849q;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: PropertyFilterAccessibility.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/r03$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/r03;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/r03;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.r03$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final r03 m156519a(@NotNull String rawValue) {
            r03 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<r03> it = r03.m156517b().iterator();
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
            r03 r03Var = next;
            return r03Var == null ? r03.f198847o : r03Var;
        }

        public Companion() {
        }
    }

    static {
        r03[] r03VarArrM156516a = m156516a();
        f198848p = r03VarArrM156516a;
        f198849q = EnumEntriesKt.m123683a(r03VarArrM156516a);
        INSTANCE = new Companion(null);
        f198838f = new C46474g0("PropertyFilterAccessibility", C41063f.m123530q("ACCESSIBLE_BATHROOM", "ACCESSIBLE_PARKING", "ELEVATOR", "IN_ROOM_ACCESSIBLE", "ROLL_IN_SHOWER", "SERVICE_ANIMAL", "SIGN_LANGUAGE_INTERPRETER", "STAIR_FREE_PATH"));
    }

    public r03(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ r03[] m156516a() {
        return new r03[]{f198839g, f198840h, f198841i, f198842j, f198843k, f198844l, f198845m, f198846n, f198847o};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<r03> m156517b() {
        return f198849q;
    }

    public static r03 valueOf(String str) {
        return (r03) Enum.valueOf(r03.class, str);
    }

    public static r03[] values() {
        return (r03[]) f198848p.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
