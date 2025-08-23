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
/* compiled from: ProgressionBarAction.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lmd0/hz2;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class hz2 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f192595f;

    /* renamed from: g */
    public static final hz2 f192596g = new hz2("PDP", 0, "PDP");

    /* renamed from: h */
    public static final hz2 f192597h = new hz2("REVIEWS", 1, "REVIEWS");

    /* renamed from: i */
    public static final hz2 f192598i = new hz2("TRAVEL_GUIDE", 2, "TRAVEL_GUIDE");

    /* renamed from: j */
    public static final hz2 f192599j = new hz2("UNKNOWN__", 3, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ hz2[] f192600k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f192601l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: ProgressionBarAction.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/hz2$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/hz2;", "b", "(Ljava/lang/String;)Lmd0/hz2;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.hz2$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m151343a() {
            return hz2.f192595f;
        }

        @NotNull
        /* renamed from: b */
        public final hz2 m151344b(@NotNull String rawValue) {
            hz2 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<hz2> it = hz2.m151341i().iterator();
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
            hz2 hz2Var = next;
            return hz2Var == null ? hz2.f192599j : hz2Var;
        }

        public Companion() {
        }
    }

    static {
        hz2[] hz2VarArrM151339a = m151339a();
        f192600k = hz2VarArrM151339a;
        f192601l = EnumEntriesKt.m123683a(hz2VarArrM151339a);
        INSTANCE = new Companion(null);
        f192595f = new C46474g0("ProgressionBarAction", C41063f.m123530q("PDP", "REVIEWS", "TRAVEL_GUIDE"));
    }

    public hz2(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ hz2[] m151339a() {
        return new hz2[]{f192596g, f192597h, f192598i, f192599j};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<hz2> m151341i() {
        return f192601l;
    }

    public static hz2 valueOf(String str) {
        return (hz2) Enum.valueOf(hz2.class, str);
    }

    public static hz2[] values() {
        return (hz2[]) f192600k.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
