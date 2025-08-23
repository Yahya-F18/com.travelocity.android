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
/* compiled from: FlightsSeatsExperienceType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lmd0/gb1;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class gb1 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f191605f;

    /* renamed from: g */
    public static final gb1 f191606g = new gb1("CURRENT_SEATS_EXPERIENCE", 0, "CURRENT_SEATS_EXPERIENCE");

    /* renamed from: h */
    public static final gb1 f191607h = new gb1("NEW_SEATS_EXPERIENCE", 1, "NEW_SEATS_EXPERIENCE");

    /* renamed from: i */
    public static final gb1 f191608i = new gb1("SEATS_RICH_CONTENT_EXPERIENCE", 2, "SEATS_RICH_CONTENT_EXPERIENCE");

    /* renamed from: j */
    public static final gb1 f191609j = new gb1("UNKNOWN__", 3, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ gb1[] f191610k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f191611l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: FlightsSeatsExperienceType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/gb1$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/gb1;", "b", "(Ljava/lang/String;)Lmd0/gb1;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.gb1$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m150435a() {
            return gb1.f191605f;
        }

        @NotNull
        /* renamed from: b */
        public final gb1 m150436b(@NotNull String rawValue) {
            gb1 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<gb1> it = gb1.m150433i().iterator();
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
            gb1 gb1Var = next;
            return gb1Var == null ? gb1.f191609j : gb1Var;
        }

        public Companion() {
        }
    }

    static {
        gb1[] gb1VarArrM150431a = m150431a();
        f191610k = gb1VarArrM150431a;
        f191611l = EnumEntriesKt.m123683a(gb1VarArrM150431a);
        INSTANCE = new Companion(null);
        f191605f = new C46474g0("FlightsSeatsExperienceType", C41063f.m123530q("CURRENT_SEATS_EXPERIENCE", "NEW_SEATS_EXPERIENCE", "SEATS_RICH_CONTENT_EXPERIENCE"));
    }

    public gb1(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ gb1[] m150431a() {
        return new gb1[]{f191606g, f191607h, f191608i, f191609j};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<gb1> m150433i() {
        return f191611l;
    }

    public static gb1 valueOf(String str) {
        return (gb1) Enum.valueOf(gb1.class, str);
    }

    public static gb1[] values() {
        return (gb1[]) f191610k.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
