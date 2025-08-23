package md0;

import com.expedia.bookings.utils.Constants;
import com.expedia.cars.analytics.Analytics;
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
/* compiled from: SearchFormProductType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m122960d2 = {"Lmd0/s73;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class s73 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f199648f;

    /* renamed from: g */
    public static final s73 f199649g = new s73("ACTIVITIES", 0, "ACTIVITIES");

    /* renamed from: h */
    public static final s73 f199650h = new s73(Analytics.CARS_LOB, 1, Analytics.CARS_LOB);

    /* renamed from: i */
    public static final s73 f199651i = new s73("CRUISES", 2, "CRUISES");

    /* renamed from: j */
    public static final s73 f199652j = new s73("EVENTS", 3, "EVENTS");

    /* renamed from: k */
    public static final s73 f199653k = new s73("FLIGHTS", 4, "FLIGHTS");

    /* renamed from: l */
    public static final s73 f199654l = new s73(Constants.LODGING_LOB_SURVEY, 5, Constants.LODGING_LOB_SURVEY);

    /* renamed from: m */
    public static final s73 f199655m = new s73(Constants.PACKAGES_LOB_SURVEY, 6, Constants.PACKAGES_LOB_SURVEY);

    /* renamed from: n */
    public static final s73 f199656n = new s73("UNKNOWN__", 7, "UNKNOWN__");

    /* renamed from: o */
    public static final /* synthetic */ s73[] f199657o;

    /* renamed from: p */
    public static final /* synthetic */ EnumEntries f199658p;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: SearchFormProductType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/s73$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/s73;", "b", "(Ljava/lang/String;)Lmd0/s73;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.s73$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m157171a() {
            return s73.f199648f;
        }

        @NotNull
        /* renamed from: b */
        public final s73 m157172b(@NotNull String rawValue) {
            s73 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<s73> it = s73.m157169i().iterator();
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
            s73 s73Var = next;
            return s73Var == null ? s73.f199656n : s73Var;
        }

        public Companion() {
        }
    }

    static {
        s73[] s73VarArrM157167a = m157167a();
        f199657o = s73VarArrM157167a;
        f199658p = EnumEntriesKt.m123683a(s73VarArrM157167a);
        INSTANCE = new Companion(null);
        f199648f = new C46474g0("SearchFormProductType", C41063f.m123530q("ACTIVITIES", Analytics.CARS_LOB, "CRUISES", "EVENTS", "FLIGHTS", Constants.LODGING_LOB_SURVEY, Constants.PACKAGES_LOB_SURVEY));
    }

    public s73(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ s73[] m157167a() {
        return new s73[]{f199649g, f199650h, f199651i, f199652j, f199653k, f199654l, f199655m, f199656n};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<s73> m157169i() {
        return f199658p;
    }

    public static s73 valueOf(String str) {
        return (s73) Enum.valueOf(s73.class, str);
    }

    public static s73[] values() {
        return (s73[]) f199657o.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
