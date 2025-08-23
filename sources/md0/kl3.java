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
/* compiled from: SpecialEquipment.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u001c\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001d¨\u0006\u001e"}, m122960d2 = {"Lmd0/kl3;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "w", "x", "y", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class kl3 {

    /* renamed from: A */
    public static final /* synthetic */ EnumEntries f194406A;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f194408f;

    /* renamed from: g */
    public static final kl3 f194409g = new kl3("ADDITIONAL_DRIVER", 0, "ADDITIONAL_DRIVER");

    /* renamed from: h */
    public static final kl3 f194410h = new kl3("BICYCLE_RACK", 1, "BICYCLE_RACK");

    /* renamed from: i */
    public static final kl3 f194411i = new kl3("BOOSTER_SEAT", 2, "BOOSTER_SEAT");

    /* renamed from: j */
    public static final kl3 f194412j = new kl3("INFANT_SEAT", 3, "INFANT_SEAT");

    /* renamed from: k */
    public static final kl3 f194413k = new kl3("LEFT_HAND_CONTROL", 4, "LEFT_HAND_CONTROL");

    /* renamed from: l */
    public static final kl3 f194414l = new kl3("LUGGAGE_RACK", 5, "LUGGAGE_RACK");

    /* renamed from: m */
    public static final kl3 f194415m = new kl3("NAV_SYSTEM", 6, "NAV_SYSTEM");

    /* renamed from: n */
    public static final kl3 f194416n = new kl3("RIGHT_HAND_CONTROL", 7, "RIGHT_HAND_CONTROL");

    /* renamed from: o */
    public static final kl3 f194417o = new kl3("ROAD_CONGESTION_PAYMENT_SCHEME", 8, "ROAD_CONGESTION_PAYMENT_SCHEME");

    /* renamed from: p */
    public static final kl3 f194418p = new kl3("SATELLITE_RADIO", 9, "SATELLITE_RADIO");

    /* renamed from: q */
    public static final kl3 f194419q = new kl3("SKI_RACK", 10, "SKI_RACK");

    /* renamed from: r */
    public static final kl3 f194420r = new kl3("SNOW_CHAINS", 11, "SNOW_CHAINS");

    /* renamed from: s */
    public static final kl3 f194421s = new kl3("SNOW_TIRES", 12, "SNOW_TIRES");

    /* renamed from: t */
    public static final kl3 f194422t = new kl3("TODDLER_SEAT", 13, "TODDLER_SEAT");

    /* renamed from: u */
    public static final kl3 f194423u = new kl3("TOLL_PAYMENT_TAG_PASS", 14, "TOLL_PAYMENT_TAG_PASS");

    /* renamed from: v */
    public static final kl3 f194424v = new kl3("TRAILER_HITCH", 15, "TRAILER_HITCH");

    /* renamed from: w */
    public static final kl3 f194425w = new kl3("WIFI_ACCESS", 16, "WIFI_ACCESS");

    /* renamed from: x */
    public static final kl3 f194426x = new kl3("WINTER_PACKAGE", 17, "WINTER_PACKAGE");

    /* renamed from: y */
    public static final kl3 f194427y = new kl3("UNKNOWN__", 18, "UNKNOWN__");

    /* renamed from: z */
    public static final /* synthetic */ kl3[] f194428z;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: SpecialEquipment.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/kl3$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/kl3;", "b", "(Ljava/lang/String;)Lmd0/kl3;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.kl3$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m152780a() {
            return kl3.f194408f;
        }

        @NotNull
        /* renamed from: b */
        public final kl3 m152781b(@NotNull String rawValue) {
            kl3 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<kl3> it = kl3.m152778i().iterator();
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
            kl3 kl3Var = next;
            return kl3Var == null ? kl3.f194427y : kl3Var;
        }

        public Companion() {
        }
    }

    static {
        kl3[] kl3VarArrM152776a = m152776a();
        f194428z = kl3VarArrM152776a;
        f194406A = EnumEntriesKt.m123683a(kl3VarArrM152776a);
        INSTANCE = new Companion(null);
        f194408f = new C46474g0("SpecialEquipment", C41063f.m123530q("ADDITIONAL_DRIVER", "BICYCLE_RACK", "BOOSTER_SEAT", "INFANT_SEAT", "LEFT_HAND_CONTROL", "LUGGAGE_RACK", "NAV_SYSTEM", "RIGHT_HAND_CONTROL", "ROAD_CONGESTION_PAYMENT_SCHEME", "SATELLITE_RADIO", "SKI_RACK", "SNOW_CHAINS", "SNOW_TIRES", "TODDLER_SEAT", "TOLL_PAYMENT_TAG_PASS", "TRAILER_HITCH", "WIFI_ACCESS", "WINTER_PACKAGE"));
    }

    public kl3(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ kl3[] m152776a() {
        return new kl3[]{f194409g, f194410h, f194411i, f194412j, f194413k, f194414l, f194415m, f194416n, f194417o, f194418p, f194419q, f194420r, f194421s, f194422t, f194423u, f194424v, f194425w, f194426x, f194427y};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<kl3> m152778i() {
        return f194406A;
    }

    public static kl3 valueOf(String str) {
        return (kl3) Enum.valueOf(kl3.class, str);
    }

    public static kl3[] values() {
        return (kl3[]) f194428z.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
