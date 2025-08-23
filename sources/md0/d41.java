package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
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
/* compiled from: FlightsFilterType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b!\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"¨\u0006#"}, m122960d2 = {"Lmd0/d41;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "w", "x", "y", "z", "A", "B", "C", "D", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class d41 {

    /* renamed from: E */
    public static final /* synthetic */ d41[] f189598E;

    /* renamed from: F */
    public static final /* synthetic */ EnumEntries f189599F;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f189601f;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* renamed from: g */
    public static final d41 f189602g = new d41("ADDITIONAL_AMENITY", 0, "ADDITIONAL_AMENITY");

    /* renamed from: h */
    public static final d41 f189603h = new d41("ARRIVAL_AIRPORT", 1, "ARRIVAL_AIRPORT");

    /* renamed from: i */
    public static final d41 f189604i = new d41("ARRIVAL_TIME", 2, "ARRIVAL_TIME");

    /* renamed from: j */
    public static final d41 f189605j = new d41("ARRIVAL_TIME_SLIDER", 3, "ARRIVAL_TIME_SLIDER");

    /* renamed from: k */
    public static final d41 f189606k = new d41("CARRY_ON_BAG", 4, "CARRY_ON_BAG");

    /* renamed from: l */
    public static final d41 f189607l = new d41("CHECKED_BAG", 5, "CHECKED_BAG");

    /* renamed from: m */
    public static final d41 f189608m = new d41("CREDIT_ELIGIBLE", 6, "CREDIT_ELIGIBLE");

    /* renamed from: n */
    public static final d41 f189609n = new d41("DEPARTURE_AIRPORT", 7, "DEPARTURE_AIRPORT");

    /* renamed from: o */
    public static final d41 f189610o = new d41("DEPARTURE_TIME", 8, "DEPARTURE_TIME");

    /* renamed from: p */
    public static final d41 f189611p = new d41("DEPARTURE_TIME_SLIDER", 9, "DEPARTURE_TIME_SLIDER");

    /* renamed from: q */
    public static final d41 f189612q = new d41("DURATION", 10, "DURATION");

    /* renamed from: r */
    public static final d41 f189613r = new d41("FLEXIBLE_CHANGE_POLICIES", 11, "FLEXIBLE_CHANGE_POLICIES");

    /* renamed from: s */
    public static final d41 f189614s = new d41("LAYOVER_AIRPORT", 12, "LAYOVER_AIRPORT");

    /* renamed from: t */
    public static final d41 f189615t = new d41("LAYOVER_TIME_SLIDER", 13, "LAYOVER_TIME_SLIDER");

    /* renamed from: u */
    public static final d41 f189616u = new d41("NO_CANCEL_FEE", 14, "NO_CANCEL_FEE");

    /* renamed from: v */
    public static final d41 f189617v = new d41("NO_CHANGE_FEE", 15, "NO_CHANGE_FEE");

    /* renamed from: w */
    public static final d41 f189618w = new d41("NUM_OF_STOPS", 16, "NUM_OF_STOPS");

    /* renamed from: x */
    public static final d41 f189619x = new d41("PREFERRED_AIRLINE", 17, "PREFERRED_AIRLINE");

    /* renamed from: y */
    public static final d41 f189620y = new d41("PREFERRED_CABIN", 18, "PREFERRED_CABIN");

    /* renamed from: z */
    public static final d41 f189621z = new d41("PRICE", 19, "PRICE");

    /* renamed from: A */
    public static final d41 f189594A = new d41("SEAT_CHOICE", 20, "SEAT_CHOICE");

    /* renamed from: B */
    public static final d41 f189595B = new d41("TRAVEL_AND_BAGGAGE", 21, "TRAVEL_AND_BAGGAGE");

    /* renamed from: C */
    public static final d41 f189596C = new d41("TRAVEL_TIME_SLIDER", 22, "TRAVEL_TIME_SLIDER");

    /* renamed from: D */
    public static final d41 f189597D = new d41("UNKNOWN__", 23, "UNKNOWN__");

    /* compiled from: FlightsFilterType.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/d41$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/d41;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/d41;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.d41$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final d41 m148676a(@NotNull String rawValue) {
            d41 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<d41> it = d41.m148674b().iterator();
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
            d41 d41Var = next;
            return d41Var == null ? d41.f189597D : d41Var;
        }

        public Companion() {
        }
    }

    static {
        d41[] d41VarArrM148673a = m148673a();
        f189598E = d41VarArrM148673a;
        f189599F = EnumEntriesKt.m123683a(d41VarArrM148673a);
        INSTANCE = new Companion(null);
        f189601f = new C46474g0("FlightsFilterType", C41063f.m123530q("ADDITIONAL_AMENITY", "ARRIVAL_AIRPORT", "ARRIVAL_TIME", "ARRIVAL_TIME_SLIDER", "CARRY_ON_BAG", "CHECKED_BAG", "CREDIT_ELIGIBLE", "DEPARTURE_AIRPORT", "DEPARTURE_TIME", "DEPARTURE_TIME_SLIDER", "DURATION", "FLEXIBLE_CHANGE_POLICIES", "LAYOVER_AIRPORT", "LAYOVER_TIME_SLIDER", "NO_CANCEL_FEE", "NO_CHANGE_FEE", "NUM_OF_STOPS", "PREFERRED_AIRLINE", "PREFERRED_CABIN", "PRICE", "SEAT_CHOICE", "TRAVEL_AND_BAGGAGE", "TRAVEL_TIME_SLIDER"));
    }

    public d41(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ d41[] m148673a() {
        return new d41[]{f189602g, f189603h, f189604i, f189605j, f189606k, f189607l, f189608m, f189609n, f189610o, f189611p, f189612q, f189613r, f189614s, f189615t, f189616u, f189617v, f189618w, f189619x, f189620y, f189621z, f189594A, f189595B, f189596C, f189597D};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<d41> m148674b() {
        return f189599F;
    }

    public static d41 valueOf(String str) {
        return (d41) Enum.valueOf(d41.class, str);
    }

    public static d41[] values() {
        return (d41[]) f189598E.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
