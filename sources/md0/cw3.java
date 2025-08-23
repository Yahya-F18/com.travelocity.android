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
/* compiled from: TripsFormType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m122960d2 = {"Lmd0/cw3;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class cw3 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f189435f;

    /* renamed from: g */
    public static final cw3 f189436g = new cw3("CREATE_NEW_TRIP_FROM_ITEM", 0, "CREATE_NEW_TRIP_FROM_ITEM");

    /* renamed from: h */
    public static final cw3 f189437h = new cw3("FIND_ITINERARY_NUMBER", 1, "FIND_ITINERARY_NUMBER");

    /* renamed from: i */
    public static final cw3 f189438i = new cw3("INVITE", 2, "INVITE");

    /* renamed from: j */
    public static final cw3 f189439j = new cw3("SAVE_NEW_TRIP", 3, "SAVE_NEW_TRIP");

    /* renamed from: k */
    public static final cw3 f189440k = new cw3("SEARCH_BOOKING", 4, "SEARCH_BOOKING");

    /* renamed from: l */
    public static final cw3 f189441l = new cw3("SEND_ITINERARY_EMAIL", 5, "SEND_ITINERARY_EMAIL");

    /* renamed from: m */
    public static final cw3 f189442m = new cw3("UPDATE_TRIP", 6, "UPDATE_TRIP");

    /* renamed from: n */
    public static final cw3 f189443n = new cw3("UNKNOWN__", 7, "UNKNOWN__");

    /* renamed from: o */
    public static final /* synthetic */ cw3[] f189444o;

    /* renamed from: p */
    public static final /* synthetic */ EnumEntries f189445p;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: TripsFormType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/cw3$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/cw3;", "b", "(Ljava/lang/String;)Lmd0/cw3;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.cw3$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m148546a() {
            return cw3.f189435f;
        }

        @NotNull
        /* renamed from: b */
        public final cw3 m148547b(@NotNull String rawValue) {
            cw3 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<cw3> it = cw3.m148544i().iterator();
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
            cw3 cw3Var = next;
            return cw3Var == null ? cw3.f189443n : cw3Var;
        }

        public Companion() {
        }
    }

    static {
        cw3[] cw3VarArrM148542a = m148542a();
        f189444o = cw3VarArrM148542a;
        f189445p = EnumEntriesKt.m123683a(cw3VarArrM148542a);
        INSTANCE = new Companion(null);
        f189435f = new C46474g0("TripsFormType", C41063f.m123530q("CREATE_NEW_TRIP_FROM_ITEM", "FIND_ITINERARY_NUMBER", "INVITE", "SAVE_NEW_TRIP", "SEARCH_BOOKING", "SEND_ITINERARY_EMAIL", "UPDATE_TRIP"));
    }

    public cw3(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ cw3[] m148542a() {
        return new cw3[]{f189436g, f189437h, f189438i, f189439j, f189440k, f189441l, f189442m, f189443n};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<cw3> m148544i() {
        return f189445p;
    }

    public static cw3 valueOf(String str) {
        return (cw3) Enum.valueOf(cw3.class, str);
    }

    public static cw3[] values() {
        return (cw3[]) f189444o.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
