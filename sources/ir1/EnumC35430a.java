package ir1;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import io.ably.lib.transport.Defaults;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41081x;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: MapPinQualifierType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b%\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&¨\u0006'"}, m122960d2 = {"Lir1/a;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "w", "x", "y", "z", "A", "B", "C", "D", "E", "F", "G", "H", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ir1.a */
/* loaded from: classes18.dex */
public final class EnumC35430a {

    /* renamed from: E */
    public static final EnumC35430a f135338E;

    /* renamed from: F */
    public static final EnumC35430a f135339F;

    /* renamed from: G */
    public static final EnumC35430a f135340G;

    /* renamed from: H */
    public static final EnumC35430a f135341H;

    /* renamed from: I */
    public static final /* synthetic */ EnumC35430a[] f135342I;

    /* renamed from: J */
    public static final /* synthetic */ EnumEntries f135343J;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final Set<String> f135345f;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String value;

    /* renamed from: g */
    public static final EnumC35430a f135346g = new EnumC35430a("ACTIVITY", 0, "activities__activity");

    /* renamed from: h */
    public static final EnumC35430a f135347h = new EnumC35430a("AIRPORT", 1, "transport__airport");

    /* renamed from: i */
    public static final EnumC35430a f135348i = new EnumC35430a("BUS_STATION", 2, "transport__busStation");

    /* renamed from: j */
    public static final EnumC35430a f135349j = new EnumC35430a("CAR", 3, "lob_cars");

    /* renamed from: k */
    public static final EnumC35430a f135350k = new EnumC35430a("CRUISE", 4, "portOfCall");

    /* renamed from: l */
    public static final EnumC35430a f135351l = new EnumC35430a("FLIGHTPATH", 5, "flightPath");

    /* renamed from: m */
    public static final EnumC35430a f135352m = new EnumC35430a("FOCAL", 6, "focal");

    /* renamed from: n */
    public static final EnumC35430a f135353n = new EnumC35430a("GROCERY", 7, "service__groceryStore");

    /* renamed from: o */
    public static final EnumC35430a f135354o = new EnumC35430a("HOTEL", 8, "lob_hotels");

    /* renamed from: p */
    public static final EnumC35430a f135355p = new EnumC35430a("LANDMARK", 9, "placeOfInterest__landmark");

    /* renamed from: q */
    public static final EnumC35430a f135356q = new EnumC35430a("METRO_STATION", 10, "transport__metroStation");

    /* renamed from: r */
    public static final EnumC35430a f135357r = new EnumC35430a("NOT_CLUSTERED", 11, "not_clustered");

    /* renamed from: s */
    public static final EnumC35430a f135358s = new EnumC35430a("OBFUSCATED", 12, "obfuscate");

    /* renamed from: t */
    public static final EnumC35430a f135359t = new EnumC35430a("OBFUSCATED_PIN", 13, "pinObfuscate");

    /* renamed from: u */
    public static final EnumC35430a f135360u = new EnumC35430a("OBFUSCATED_PRICE", 14, "priceObfuscate");

    /* renamed from: v */
    public static final EnumC35430a f135361v = new EnumC35430a("PARKING", 15, "service__parking");

    /* renamed from: w */
    public static final EnumC35430a f135362w = new EnumC35430a("PEOPLE", 16, "activities__redeemingPoint");

    /* renamed from: x */
    public static final EnumC35430a f135363x = new EnumC35430a("POINT_OF_INTEREST", 17, "tourism__placeOfInterest");

    /* renamed from: y */
    public static final EnumC35430a f135364y = new EnumC35430a("RESTAURANT", 18, "service__restaurant");

    /* renamed from: z */
    public static final EnumC35430a f135365z = new EnumC35430a("SAVED", 19, "saved");

    /* renamed from: A */
    public static final EnumC35430a f135334A = new EnumC35430a("TRANSPORTATION", 20, "transport__trainStation");

    /* renamed from: B */
    public static final EnumC35430a f135335B = new EnumC35430a("TRANSIT", 21, "transport__metroStation");

    /* renamed from: C */
    public static final EnumC35430a f135336C = new EnumC35430a("VACATION_RENTAL", 22, "vacation_rental");

    /* renamed from: D */
    public static final EnumC35430a f135337D = new EnumC35430a("LOB_VACATION_RENTAL", 23, "lob_vacation_rentals");

    /* compiled from: MapPinQualifierType.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lir1/a$a;", "", "<init>", "()V", "", "", "spotlightQualifiers", "Ljava/util/Set;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/Set;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ir1.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Set<String> m105827a() {
            return EnumC35430a.f135345f;
        }

        public Companion() {
        }
    }

    static {
        EnumC35430a enumC35430a = new EnumC35430a("CUSTOM_PLACE", 24, "custom-place");
        f135338E = enumC35430a;
        EnumC35430a enumC35430a2 = new EnumC35430a("SPOTLIGHT", 25, IconElement.JSON_PROPERTY_SPOTLIGHT);
        f135339F = enumC35430a2;
        f135340G = new EnumC35430a("PRICE", 26, AppsFlyerConstants.PRICE);
        f135341H = new EnumC35430a("MINI_PIN", 27, "minipin");
        EnumC35430a[] enumC35430aArrM105824a = m105824a();
        f135342I = enumC35430aArrM105824a;
        f135343J = EnumEntriesKt.m123683a(enumC35430aArrM105824a);
        INSTANCE = new Companion(null);
        f135345f = C41081x.m123634j(enumC35430a.value, enumC35430a2.value);
    }

    public EnumC35430a(String str, int i14, String str2) {
        this.value = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC35430a[] m105824a() {
        return new EnumC35430a[]{f135346g, f135347h, f135348i, f135349j, f135350k, f135351l, f135352m, f135353n, f135354o, f135355p, f135356q, f135357r, f135358s, f135359t, f135360u, f135361v, f135362w, f135363x, f135364y, f135365z, f135334A, f135335B, f135336C, f135337D, f135338E, f135339F, f135340G, f135341H};
    }

    public static EnumC35430a valueOf(String str) {
        return (EnumC35430a) Enum.valueOf(EnumC35430a.class, str);
    }

    public static EnumC35430a[] values() {
        return (EnumC35430a[]) f135342I.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getValue() {
        return this.value;
    }
}
