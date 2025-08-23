package md0;

import com.expedia.bookings.utils.Constants;
import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.expedia.packages.psr.common.MapConstants;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.quantummetric.instrument.BuildConfig;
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
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTimeConstants;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ActivityCategory.kt */
@Metadata(m122959d1 = {"\u0000\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0003\b×\u0001\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bKj\u0002\bLj\u0002\bMj\u0002\bNj\u0002\bOj\u0002\bPj\u0002\bQj\u0002\bRj\u0002\bSj\u0002\bTj\u0002\bUj\u0002\bVj\u0002\bWj\u0002\bXj\u0002\bYj\u0002\bZj\u0002\b[j\u0002\b\\j\u0002\b]j\u0002\b^j\u0002\b_j\u0002\b`j\u0002\baj\u0002\bbj\u0002\bcj\u0002\bdj\u0002\bej\u0002\bfj\u0002\bgj\u0002\bhj\u0002\bij\u0002\bjj\u0002\bkj\u0002\blj\u0002\bmj\u0002\bnj\u0002\boj\u0002\bpj\u0002\bqj\u0002\brj\u0002\bsj\u0002\btj\u0002\buj\u0002\bvj\u0002\bwj\u0002\bxj\u0002\byj\u0002\bzj\u0002\b{j\u0002\b|j\u0002\b}j\u0002\b~j\u0002\b\u007fj\u0003\b\u0080\u0001j\u0003\b\u0081\u0001j\u0003\b\u0082\u0001j\u0003\b\u0083\u0001j\u0003\b\u0084\u0001j\u0003\b\u0085\u0001j\u0003\b\u0086\u0001j\u0003\b\u0087\u0001j\u0003\b\u0088\u0001j\u0003\b\u0089\u0001j\u0003\b\u008a\u0001j\u0003\b\u008b\u0001j\u0003\b\u008c\u0001j\u0003\b\u008d\u0001j\u0003\b\u008e\u0001j\u0003\b\u008f\u0001j\u0003\b\u0090\u0001j\u0003\b\u0091\u0001j\u0003\b\u0092\u0001j\u0003\b\u0093\u0001j\u0003\b\u0094\u0001j\u0003\b\u0095\u0001j\u0003\b\u0096\u0001j\u0003\b\u0097\u0001j\u0003\b\u0098\u0001j\u0003\b\u0099\u0001j\u0003\b\u009a\u0001j\u0003\b\u009b\u0001j\u0003\b\u009c\u0001j\u0003\b\u009d\u0001j\u0003\b\u009e\u0001j\u0003\b\u009f\u0001j\u0003\b \u0001j\u0003\b¡\u0001j\u0003\b¢\u0001j\u0003\b£\u0001j\u0003\b¤\u0001j\u0003\b¥\u0001j\u0003\b¦\u0001j\u0003\b§\u0001j\u0003\b¨\u0001j\u0003\b©\u0001j\u0003\bª\u0001j\u0003\b«\u0001j\u0003\b¬\u0001j\u0003\b\u00ad\u0001j\u0003\b®\u0001j\u0003\b¯\u0001j\u0003\b°\u0001j\u0003\b±\u0001j\u0003\b²\u0001j\u0003\b³\u0001j\u0003\b´\u0001j\u0003\bµ\u0001j\u0003\b¶\u0001j\u0003\b·\u0001j\u0003\b¸\u0001j\u0003\b¹\u0001j\u0003\bº\u0001j\u0003\b»\u0001j\u0003\b¼\u0001j\u0003\b½\u0001j\u0003\b¾\u0001j\u0003\b¿\u0001j\u0003\bÀ\u0001j\u0003\bÁ\u0001j\u0003\bÂ\u0001j\u0003\bÃ\u0001j\u0003\bÄ\u0001j\u0003\bÅ\u0001j\u0003\bÆ\u0001j\u0003\bÇ\u0001j\u0003\bÈ\u0001j\u0003\bÉ\u0001j\u0003\bÊ\u0001j\u0003\bË\u0001j\u0003\bÌ\u0001j\u0003\bÍ\u0001j\u0003\bÎ\u0001j\u0003\bÏ\u0001j\u0003\bÐ\u0001j\u0003\bÑ\u0001j\u0003\bÒ\u0001j\u0003\bÓ\u0001j\u0003\bÔ\u0001j\u0003\bÕ\u0001j\u0003\bÖ\u0001j\u0003\b×\u0001j\u0003\bØ\u0001¨\u0006Ù\u0001"}, m122960d2 = {"Lmd0/z0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "w", "x", "y", "z", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "u0", "v0", "w0", "x0", "y0", "z0", "A0", "B0", "C0", "D0", "E0", "F0", "G0", "H0", "I0", "J0", "K0", "L0", "M0", "N0", "O0", "P0", "Q0", "R0", "S0", "T0", "U0", "V0", "W0", "X0", "Y0", "Z0", "a1", "b1", "c1", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_PICK_UP_DATE_FORMAT_2, "e1", "f1", "g1", "h1", "i1", "j1", "k1", "l1", "m1", "n1", "o1", "p1", "q1", "r1", "s1", "t1", "u1", "v1", "w1", "x1", "y1", "z1", "A1", "B1", "C1", "D1", "E1", "F1", "G1", "H1", "I1", "J1", "K1", "L1", "M1", "N1", "O1", "P1", "Q1", "R1", "S1", "T1", "U1", "V1", "W1", "X1", "Y1", "Z1", "a2", "b2", "c2", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_DROP_OFF_DATE_FORMAT_2, "e2", "f2", "g2", "h2", "i2", "j2", "k2", "l2", "m2", "n2", "o2", "p2", "q2", "r2", "s2", "t2", "u2", "v2", "w2", "x2", "y2", "z2", "A2", "B2", "C2", "D2", "E2", "F2", "G2", "H2", "I2", "J2", "K2", "L2", "M2", "N2", "O2", "P2", "Q2", "R2", "S2", "T2", "U2", "V2", "W2", "X2", "Y2", "Z2", "a3", "b3", "c3", "d3", "e3", "f3", "g3", "h3", "i3", "j3", "k3", "l3", "m3", "n3", "o3", "p3", "q3", "r3", "s3", "t3", "u3", "v3", "w3", "x3", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.z0 */
/* loaded from: classes17.dex */
public final class EnumC51831z0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f207234f;

    /* renamed from: y3 */
    public static final /* synthetic */ EnumC51831z0[] f207318y3;

    /* renamed from: z3 */
    public static final /* synthetic */ EnumEntries f207323z3;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* renamed from: g */
    public static final EnumC51831z0 f207238g = new EnumC51831z0("ADULTS_ONLY_SHOWS", 0, "ADULTS_ONLY_SHOWS");

    /* renamed from: h */
    public static final EnumC51831z0 f207242h = new EnumC51831z0("ADVENTURES", 1, "ADVENTURES");

    /* renamed from: i */
    public static final EnumC51831z0 f207246i = new EnumC51831z0("ADVENTURE_OUTDOOR", 2, "ADVENTURE_OUTDOOR");

    /* renamed from: j */
    public static final EnumC51831z0 f207250j = new EnumC51831z0("AIRBOAT_TOURS", 3, "AIRBOAT_TOURS");

    /* renamed from: k */
    public static final EnumC51831z0 f207254k = new EnumC51831z0("AIRPLANE_RIDES", 4, "AIRPLANE_RIDES");

    /* renamed from: l */
    public static final EnumC51831z0 f207258l = new EnumC51831z0("AIRPLANE_TOURS", 5, "AIRPLANE_TOURS");

    /* renamed from: m */
    public static final EnumC51831z0 f207262m = new EnumC51831z0("AIRPORT_GROUND_TRANSPORTATION", 6, "AIRPORT_GROUND_TRANSPORTATION");

    /* renamed from: n */
    public static final EnumC51831z0 f207266n = new EnumC51831z0("AIRPORT_LOUNGES", 7, "AIRPORT_LOUNGES");

    /* renamed from: o */
    public static final EnumC51831z0 f207270o = new EnumC51831z0("AIRPORT_TO_AIRPORT_TRANSFERS", 8, "AIRPORT_TO_AIRPORT_TRANSFERS");

    /* renamed from: p */
    public static final EnumC51831z0 f207274p = new EnumC51831z0("AIR_BALLOON_HELICOPTER_TOURS", 9, "AIR_BALLOON_HELICOPTER_TOURS");

    /* renamed from: q */
    public static final EnumC51831z0 f207278q = new EnumC51831z0("AIR_HELICOPTER_BALLOON_TOURS", 10, "AIR_HELICOPTER_BALLOON_TOURS");

    /* renamed from: r */
    public static final EnumC51831z0 f207282r = new EnumC51831z0("AMUSEMENT_THEME_PARKS", 11, "AMUSEMENT_THEME_PARKS");

    /* renamed from: s */
    public static final EnumC51831z0 f207286s = new EnumC51831z0("ARCHITECTURE_TOURS", 12, "ARCHITECTURE_TOURS");

    /* renamed from: t */
    public static final EnumC51831z0 f207290t = new EnumC51831z0("ART_CLASSES", 13, "ART_CLASSES");

    /* renamed from: u */
    public static final EnumC51831z0 f207294u = new EnumC51831z0("ART_CULTURE_HISTORY_TOURS", 14, "ART_CULTURE_HISTORY_TOURS");

    /* renamed from: v */
    public static final EnumC51831z0 f207299v = new EnumC51831z0("ART_MUSIC_LITERARYTOURS", 15, "ART_MUSIC_LITERARYTOURS");

    /* renamed from: w */
    public static final EnumC51831z0 f207304w = new EnumC51831z0("ATTRACTIONS", 16, "ATTRACTIONS");

    /* renamed from: x */
    public static final EnumC51831z0 f207309x = new EnumC51831z0("ATTRACTION_TICKETS", 17, "ATTRACTION_TICKETS");

    /* renamed from: y */
    public static final EnumC51831z0 f207314y = new EnumC51831z0("BALLOON_RIDES", 18, "BALLOON_RIDES");

    /* renamed from: z */
    public static final EnumC51831z0 f207319z = new EnumC51831z0("BALLOON_TOURS", 19, "BALLOON_TOURS");

    /* renamed from: A */
    public static final EnumC51831z0 f207114A = new EnumC51831z0("BAR_PUB_TOURS", 20, "BAR_PUB_TOURS");

    /* renamed from: B */
    public static final EnumC51831z0 f207118B = new EnumC51831z0("BEER_BREWERY_TOURS", 21, "BEER_BREWERY_TOURS");

    /* renamed from: C */
    public static final EnumC51831z0 f207122C = new EnumC51831z0("BEYOND_THE_CITY", 22, "BEYOND_THE_CITY");

    /* renamed from: D */
    public static final EnumC51831z0 f207126D = new EnumC51831z0("BIKE_MOUNTAIN_BIKE_TOURS", 23, "BIKE_MOUNTAIN_BIKE_TOURS");

    /* renamed from: E */
    public static final EnumC51831z0 f207130E = new EnumC51831z0("BIKE_RENTALS", 24, "BIKE_RENTALS");

    /* renamed from: F */
    public static final EnumC51831z0 f207134F = new EnumC51831z0("BOAT_RENTAL", 25, "BOAT_RENTAL");

    /* renamed from: G */
    public static final EnumC51831z0 f207138G = new EnumC51831z0("BOAT_TOURS", 26, "BOAT_TOURS");

    /* renamed from: H */
    public static final EnumC51831z0 f207142H = new EnumC51831z0("BOAT_TOURS_CRUISES", 27, "BOAT_TOURS_CRUISES");

    /* renamed from: I */
    public static final EnumC51831z0 f207146I = new EnumC51831z0("BRUNCHC_RUISES", 28, "BRUNCHC_RUISES");

    /* renamed from: J */
    public static final EnumC51831z0 f207150J = new EnumC51831z0("BUNGEE_JUMPING_SKYDIVING", 29, "BUNGEE_JUMPING_SKYDIVING");

    /* renamed from: K */
    public static final EnumC51831z0 f207154K = new EnumC51831z0("BUS_MINIVAN_TOURS", 30, "BUS_MINIVAN_TOURS");

    /* renamed from: L */
    public static final EnumC51831z0 f207158L = new EnumC51831z0("CABARET", 31, "CABARET");

    /* renamed from: M */
    public static final EnumC51831z0 f207162M = new EnumC51831z0("CAMPAIGN_DEALS", 32, "CAMPAIGN_DEALS");

    /* renamed from: N */
    public static final EnumC51831z0 f207166N = new EnumC51831z0("CASTLE_PALACE_TOURS", 33, "CASTLE_PALACE_TOURS");

    /* renamed from: O */
    public static final EnumC51831z0 f207170O = new EnumC51831z0("CHAUFFER_SERVICES", 34, "CHAUFFER_SERVICES");

    /* renamed from: P */
    public static final EnumC51831z0 f207174P = new EnumC51831z0("CHRISTMAS", 35, "CHRISTMAS");

    /* renamed from: Q */
    public static final EnumC51831z0 f207178Q = new EnumC51831z0("CIRQUE", 36, "CIRQUE");

    /* renamed from: R */
    public static final EnumC51831z0 f207182R = new EnumC51831z0("CIRQUE_DU_SOLEIL", 37, "CIRQUE_DU_SOLEIL");

    /* renamed from: S */
    public static final EnumC51831z0 f207186S = new EnumC51831z0("CIRQUE_DU_SOLEILSHOWS", 38, "CIRQUE_DU_SOLEILSHOWS");

    /* renamed from: T */
    public static final EnumC51831z0 f207190T = new EnumC51831z0("CITY_AND_ATTRACTION_TRANSFERS", 39, "CITY_AND_ATTRACTION_TRANSFERS");

    /* renamed from: U */
    public static final EnumC51831z0 f207194U = new EnumC51831z0("CITY_ATTRACTION_TRANSFERS", 40, "CITY_ATTRACTION_TRANSFERS");

    /* renamed from: V */
    public static final EnumC51831z0 f207198V = new EnumC51831z0("CITY_TOURS", 41, "CITY_TOURS");

    /* renamed from: W */
    public static final EnumC51831z0 f207202W = new EnumC51831z0("CITY_TOURS_PACKAGES", 42, "CITY_TOURS_PACKAGES");

    /* renamed from: X */
    public static final EnumC51831z0 f207206X = new EnumC51831z0("CLASSES_WORKSHOPS", 43, "CLASSES_WORKSHOPS");

    /* renamed from: Y */
    public static final EnumC51831z0 f207210Y = new EnumC51831z0("CLUB_AND_PARTY_BUS_TOURS", 44, "CLUB_AND_PARTY_BUS_TOURS");

    /* renamed from: Z */
    public static final EnumC51831z0 f207214Z = new EnumC51831z0("CLUB_PARTY_BUS_TOURS", 45, "CLUB_PARTY_BUS_TOURS");

    /* renamed from: u0 */
    public static final EnumC51831z0 f207295u0 = new EnumC51831z0("COFFEE_TEA_TOURS", 46, "COFFEE_TEA_TOURS");

    /* renamed from: v0 */
    public static final EnumC51831z0 f207300v0 = new EnumC51831z0("COMEDY_SHOWS", 47, "COMEDY_SHOWS");

    /* renamed from: w0 */
    public static final EnumC51831z0 f207305w0 = new EnumC51831z0("CONCERTS_SPECIAL_EVENTS", 48, "CONCERTS_SPECIAL_EVENTS");

    /* renamed from: x0 */
    public static final EnumC51831z0 f207310x0 = new EnumC51831z0("COOKING_CLASSES", 49, "COOKING_CLASSES");

    /* renamed from: y0 */
    public static final EnumC51831z0 f207315y0 = new EnumC51831z0("CRUISES_BOAT_TOURS", 50, "CRUISES_BOAT_TOURS");

    /* renamed from: z0 */
    public static final EnumC51831z0 f207320z0 = new EnumC51831z0("CRUISES_WATER_TOURS", 51, "CRUISES_WATER_TOURS");

    /* renamed from: A0 */
    public static final EnumC51831z0 f207115A0 = new EnumC51831z0("CULTURAL_HERITAGE_EXPERIENCES", 52, "CULTURAL_HERITAGE_EXPERIENCES");

    /* renamed from: B0 */
    public static final EnumC51831z0 f207119B0 = new EnumC51831z0("CUSTOM_PRIVATE_TOURS", 53, "CUSTOM_PRIVATE_TOURS");

    /* renamed from: C0 */
    public static final EnumC51831z0 f207123C0 = new EnumC51831z0("DANCE_CLASSES", 54, "DANCE_CLASSES");

    /* renamed from: D0 */
    public static final EnumC51831z0 f207127D0 = new EnumC51831z0("DAY_OF_THE_DEAD", 55, "DAY_OF_THE_DEAD");

    /* renamed from: E0 */
    public static final EnumC51831z0 f207131E0 = new EnumC51831z0("DAY_SPAS", 56, "DAY_SPAS");

    /* renamed from: F0 */
    public static final EnumC51831z0 f207135F0 = new EnumC51831z0("DAY_TRIPS", 57, "DAY_TRIPS");

    /* renamed from: G0 */
    public static final EnumC51831z0 f207139G0 = new EnumC51831z0("DAY_TRIPS_EXCURSIONS", 58, "DAY_TRIPS_EXCURSIONS");

    /* renamed from: H0 */
    public static final EnumC51831z0 f207143H0 = new EnumC51831z0("DINING_EXPERIENCES", 59, "DINING_EXPERIENCES");

    /* renamed from: I0 */
    public static final EnumC51831z0 f207147I0 = new EnumC51831z0("DINNER_CRUISES", 60, "DINNER_CRUISES");

    /* renamed from: J0 */
    public static final EnumC51831z0 f207151J0 = new EnumC51831z0("DINNER_THEATER", 61, "DINNER_THEATER");

    /* renamed from: K0 */
    public static final EnumC51831z0 f207155K0 = new EnumC51831z0("DISNEY", 62, "DISNEY");

    /* renamed from: L0 */
    public static final EnumC51831z0 f207159L0 = new EnumC51831z0("DISNEY_PARKS", 63, "DISNEY_PARKS");

    /* renamed from: M0 */
    public static final EnumC51831z0 f207163M0 = new EnumC51831z0("DOLPHIN_WHALE_WATCHING", 64, "DOLPHIN_WHALE_WATCHING");

    /* renamed from: N0 */
    public static final EnumC51831z0 f207167N0 = new EnumC51831z0("DOSE_OF_CULTURE", 65, "DOSE_OF_CULTURE");

    /* renamed from: O0 */
    public static final EnumC51831z0 f207171O0 = new EnumC51831z0("DUCK_TOURS", 66, "DUCK_TOURS");

    /* renamed from: P0 */
    public static final EnumC51831z0 f207175P0 = new EnumC51831z0("EASTER", 67, "EASTER");

    /* renamed from: Q0 */
    public static final EnumC51831z0 f207179Q0 = new EnumC51831z0("FAMILY_FRIENDLY", 68, "FAMILY_FRIENDLY");

    /* renamed from: R0 */
    public static final EnumC51831z0 f207183R0 = new EnumC51831z0("FASHION_SHOWS_TOURS", 69, "FASHION_SHOWS_TOURS");

    /* renamed from: S0 */
    public static final EnumC51831z0 f207187S0 = new EnumC51831z0("FISHING_CHARTERS_TOURS", 70, "FISHING_CHARTERS_TOURS");

    /* renamed from: T0 */
    public static final EnumC51831z0 f207191T0 = new EnumC51831z0("FISHING_TOURS_AND_CHARTERS", 71, "FISHING_TOURS_AND_CHARTERS");

    /* renamed from: U0 */
    public static final EnumC51831z0 f207195U0 = new EnumC51831z0("FOOD_DRINK", 72, "FOOD_DRINK");

    /* renamed from: V0 */
    public static final EnumC51831z0 f207199V0 = new EnumC51831z0("FOOD_DRINK_NIGHTLIFE", 73, "FOOD_DRINK_NIGHTLIFE");

    /* renamed from: W0 */
    public static final EnumC51831z0 f207203W0 = new EnumC51831z0("FOOD_TOURS", 74, "FOOD_TOURS");

    /* renamed from: X0 */
    public static final EnumC51831z0 f207207X0 = new EnumC51831z0("FUN_FOR_FOODIES", 75, "FUN_FOR_FOODIES");

    /* renamed from: Y0 */
    public static final EnumC51831z0 f207211Y0 = new EnumC51831z0("FUN_ON_THE_WATER", 76, "FUN_ON_THE_WATER");

    /* renamed from: Z0 */
    public static final EnumC51831z0 f207215Z0 = new EnumC51831z0("GALLERIES_MUSEUMS", 77, "GALLERIES_MUSEUMS");

    /* renamed from: a1 */
    public static final EnumC51831z0 f207218a1 = new EnumC51831z0("GAMES_SHOWS_SPECIAL_EVENTS", 78, "GAMES_SHOWS_SPECIAL_EVENTS");

    /* renamed from: b1 */
    public static final EnumC51831z0 f207221b1 = new EnumC51831z0("GETTING_AROUND", 79, "GETTING_AROUND");

    /* renamed from: c1 */
    public static final EnumC51831z0 f207224c1 = new EnumC51831z0("GOLF_TEE_TIMES", 80, "GOLF_TEE_TIMES");

    /* renamed from: d1 */
    public static final EnumC51831z0 f207227d1 = new EnumC51831z0("GOLF_TOURS_TEE_TIMES", 81, "GOLF_TOURS_TEE_TIMES");

    /* renamed from: e1 */
    public static final EnumC51831z0 f207231e1 = new EnumC51831z0("HALLOWEEN", 82, "HALLOWEEN");

    /* renamed from: f1 */
    public static final EnumC51831z0 f207235f1 = new EnumC51831z0("HAMMAMS_TURKISH_BATHS", 83, "HAMMAMS_TURKISH_BATHS");

    /* renamed from: g1 */
    public static final EnumC51831z0 f207239g1 = new EnumC51831z0("HELICOPTER_RIDES", 84, "HELICOPTER_RIDES");

    /* renamed from: h1 */
    public static final EnumC51831z0 f207243h1 = new EnumC51831z0("HELICOPTER_TOURS", 85, "HELICOPTER_TOURS");

    /* renamed from: i1 */
    public static final EnumC51831z0 f207247i1 = new EnumC51831z0("HIGH_SPEED_DRIVING", 86, "HIGH_SPEED_DRIVING");

    /* renamed from: j1 */
    public static final EnumC51831z0 f207251j1 = new EnumC51831z0("HIGH_SPEED_RIDES", 87, "HIGH_SPEED_RIDES");

    /* renamed from: k1 */
    public static final EnumC51831z0 f207255k1 = new EnumC51831z0("HIKING_CAMPING", 88, "HIKING_CAMPING");

    /* renamed from: l1 */
    public static final EnumC51831z0 f207259l1 = new EnumC51831z0("HISTORICAL_TOURS", 89, "HISTORICAL_TOURS");

    /* renamed from: m1 */
    public static final EnumC51831z0 f207263m1 = new EnumC51831z0("HISTORY_CULTURE", 90, "HISTORY_CULTURE");

    /* renamed from: n1 */
    public static final EnumC51831z0 f207267n1 = new EnumC51831z0("HOLIDAY_SEASONAL_TOURS", 91, "HOLIDAY_SEASONAL_TOURS");

    /* renamed from: o1 */
    public static final EnumC51831z0 f207271o1 = new EnumC51831z0("HONEYMOON_PACKAGE", 92, "HONEYMOON_PACKAGE");

    /* renamed from: p1 */
    public static final EnumC51831z0 f207275p1 = new EnumC51831z0("HONEYMOON_PACKAGES", 93, "HONEYMOON_PACKAGES");

    /* renamed from: q1 */
    public static final EnumC51831z0 f207279q1 = new EnumC51831z0("HOP_ON_HOP_OFF", 94, "HOP_ON_HOP_OFF");

    /* renamed from: r1 */
    public static final EnumC51831z0 f207283r1 = new EnumC51831z0("HOP_ON_HOP_OFF_TOURS", 95, "HOP_ON_HOP_OFF_TOURS");

    /* renamed from: s1 */
    public static final EnumC51831z0 f207287s1 = new EnumC51831z0("HORSE_CARRIAGE_RIDES", 96, "HORSE_CARRIAGE_RIDES");

    /* renamed from: t1 */
    public static final EnumC51831z0 f207291t1 = new EnumC51831z0("HOT_SPRINGS_THERMAL_SPAS", 97, "HOT_SPRINGS_THERMAL_SPAS");

    /* renamed from: u1 */
    public static final EnumC51831z0 f207296u1 = new EnumC51831z0("INTERESTS", 98, "INTERESTS");

    /* renamed from: v1 */
    public static final EnumC51831z0 f207301v1 = new EnumC51831z0("KAYAKING_CANOEING", 99, "KAYAKING_CANOEING");

    /* renamed from: w1 */
    public static final EnumC51831z0 f207306w1 = new EnumC51831z0("LATEST_GREATEST", 100, "LATEST_GREATEST");

    /* renamed from: x1 */
    public static final EnumC51831z0 f207311x1 = new EnumC51831z0("LIFT_TICKETS", 101, "LIFT_TICKETS");

    /* renamed from: y1 */
    public static final EnumC51831z0 f207316y1 = new EnumC51831z0("LIKELY_TO_SELL_OUT", 102, "LIKELY_TO_SELL_OUT");

    /* renamed from: z1 */
    public static final EnumC51831z0 f207321z1 = new EnumC51831z0("LITERARY_ART_MUSIC_TOURS", 103, "LITERARY_ART_MUSIC_TOURS");

    /* renamed from: A1 */
    public static final EnumC51831z0 f207116A1 = new EnumC51831z0("LOCAL_EXPERT_PICKS", 104, "LOCAL_EXPERT_PICKS");

    /* renamed from: B1 */
    public static final EnumC51831z0 f207120B1 = new EnumC51831z0("LUNCH_CRUISES", 105, "LUNCH_CRUISES");

    /* renamed from: C1 */
    public static final EnumC51831z0 f207124C1 = new EnumC51831z0("MOTORCYCLE_SCOOTER_TOURS", 106, "MOTORCYCLE_SCOOTER_TOURS");

    /* renamed from: D1 */
    public static final EnumC51831z0 f207128D1 = new EnumC51831z0("MOVIE_TV_TOURS", 107, "MOVIE_TV_TOURS");

    /* renamed from: E1 */
    public static final EnumC51831z0 f207132E1 = new EnumC51831z0("MULTIDAY_CRUISES", 108, "MULTIDAY_CRUISES");

    /* renamed from: F1 */
    public static final EnumC51831z0 f207136F1 = new EnumC51831z0("MULTI_DAY_EXTENDED_TOURS", 109, "MULTI_DAY_EXTENDED_TOURS");

    /* renamed from: G1 */
    public static final EnumC51831z0 f207140G1 = new EnumC51831z0("MUSEUM_TICKETS", 110, "MUSEUM_TICKETS");

    /* renamed from: H1 */
    public static final EnumC51831z0 f207144H1 = new EnumC51831z0("MUSEUM_TICKETS_PASSES", OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED, "MUSEUM_TICKETS_PASSES");

    /* renamed from: I1 */
    public static final EnumC51831z0 f207148I1 = new EnumC51831z0("MUST_SEE_SIGHTS", 112, "MUST_SEE_SIGHTS");

    /* renamed from: J1 */
    public static final EnumC51831z0 f207152J1 = new EnumC51831z0("NA", 113, "NA");

    /* renamed from: K1 */
    public static final EnumC51831z0 f207156K1 = new EnumC51831z0("NATIONAL_HOLIDAYS", 114, "NATIONAL_HOLIDAYS");

    /* renamed from: L1 */
    public static final EnumC51831z0 f207160L1 = new EnumC51831z0("NEW", 115, "NEW");

    /* renamed from: M1 */
    public static final EnumC51831z0 f207164M1 = new EnumC51831z0("NEWY_EARS", 116, "NEWY_EARS");

    /* renamed from: N1 */
    public static final EnumC51831z0 f207168N1 = new EnumC51831z0("NIGHTLIFE", 117, "NIGHTLIFE");

    /* renamed from: O1 */
    public static final EnumC51831z0 f207172O1 = new EnumC51831z0("NIGHTLIFE_PASSES", 118, "NIGHTLIFE_PASSES");

    /* renamed from: P1 */
    public static final EnumC51831z0 f207176P1 = new EnumC51831z0("NIGHT_CRUISES", 119, "NIGHT_CRUISES");

    /* renamed from: Q1 */
    public static final EnumC51831z0 f207180Q1 = new EnumC51831z0("NIGHT_TOURS", Constants.SWIPE_MIN_DISTANCE, "NIGHT_TOURS");

    /* renamed from: R1 */
    public static final EnumC51831z0 f207184R1 = new EnumC51831z0("ONSENS", 121, "ONSENS");

    /* renamed from: S1 */
    public static final EnumC51831z0 f207188S1 = new EnumC51831z0("OTHER_ANIMALS_ACTIVITIES", 122, "OTHER_ANIMALS_ACTIVITIES");

    /* renamed from: T1 */
    public static final EnumC51831z0 f207192T1 = new EnumC51831z0("OTHER_ANIMAL_ACTIVITIES", 123, "OTHER_ANIMAL_ACTIVITIES");

    /* renamed from: U1 */
    public static final EnumC51831z0 f207196U1 = new EnumC51831z0("OTHER_CLASSES", 124, "OTHER_CLASSES");

    /* renamed from: V1 */
    public static final EnumC51831z0 f207200V1 = new EnumC51831z0("OTHER_OUTDOOR_ACTIVITIES", TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION, "OTHER_OUTDOOR_ACTIVITIES");

    /* renamed from: W1 */
    public static final EnumC51831z0 f207204W1 = new EnumC51831z0("OTHER_SEASONAL_EVENTS", WebSocketProtocol.PAYLOAD_SHORT, "OTHER_SEASONAL_EVENTS");

    /* renamed from: X1 */
    public static final EnumC51831z0 f207208X1 = new EnumC51831z0("OTHER_TOURS", 127, "OTHER_TOURS");

    /* renamed from: Y1 */
    public static final EnumC51831z0 f207212Y1 = new EnumC51831z0("OTHER_TRANSFERS", 128, "OTHER_TRANSFERS");

    /* renamed from: Z1 */
    public static final EnumC51831z0 f207216Z1 = new EnumC51831z0("OTHER_TRANSPORTATION", 129, "OTHER_TRANSPORTATION");

    /* renamed from: a2 */
    public static final EnumC51831z0 f207219a2 = new EnumC51831z0("OTHER_WATER_ACTIVITIES", 130, "OTHER_WATER_ACTIVITIES");

    /* renamed from: b2 */
    public static final EnumC51831z0 f207222b2 = new EnumC51831z0("PHOTOGRAPHY_TOURS", 131, "PHOTOGRAPHY_TOURS");

    /* renamed from: c2 */
    public static final EnumC51831z0 f207225c2 = new EnumC51831z0("PORT_TRANSFERS", 132, "PORT_TRANSFERS");

    /* renamed from: d2 */
    public static final EnumC51831z0 f207228d2 = new EnumC51831z0("PRIVATE_CUSTOM_TOURS", 133, "PRIVATE_CUSTOM_TOURS");

    /* renamed from: e2 */
    public static final EnumC51831z0 f207232e2 = new EnumC51831z0("PRIVATE_DAY_TRIPS", 134, "PRIVATE_DAY_TRIPS");

    /* renamed from: f2 */
    public static final EnumC51831z0 f207236f2 = new EnumC51831z0("PRIVATE_TOURS", BuildConfig.VERSION_CODE, "PRIVATE_TOURS");

    /* renamed from: g2 */
    public static final EnumC51831z0 f207240g2 = new EnumC51831z0("PRIVATE_TRANSFERS", ModuleDescriptor.MODULE_VERSION, "PRIVATE_TRANSFERS");

    /* renamed from: h2 */
    public static final EnumC51831z0 f207244h2 = new EnumC51831z0("PURE_ROMANCE", 137, "PURE_ROMANCE");

    /* renamed from: i2 */
    public static final EnumC51831z0 f207248i2 = new EnumC51831z0("RELIGIOUS_SPIRITUAL_TOURS", 138, "RELIGIOUS_SPIRITUAL_TOURS");

    /* renamed from: j2 */
    public static final EnumC51831z0 f207252j2 = new EnumC51831z0("RIVER_HARBOUR_CRUISES", 139, "RIVER_HARBOUR_CRUISES");

    /* renamed from: k2 */
    public static final EnumC51831z0 f207256k2 = new EnumC51831z0("ROMAN_STAYCATION", 140, "ROMAN_STAYCATION");

    /* renamed from: l2 */
    public static final EnumC51831z0 f207260l2 = new EnumC51831z0("SAFARIS", 141, "SAFARIS");

    /* renamed from: m2 */
    public static final EnumC51831z0 f207264m2 = new EnumC51831z0("SAILING_TRIPS", 142, "SAILING_TRIPS");

    /* renamed from: n2 */
    public static final EnumC51831z0 f207268n2 = new EnumC51831z0("SCOOTER_RENTALS", 143, "SCOOTER_RENTALS");

    /* renamed from: o2 */
    public static final EnumC51831z0 f207272o2 = new EnumC51831z0("SEGWAY_TOURS", 144, "SEGWAY_TOURS");

    /* renamed from: p2 */
    public static final EnumC51831z0 f207276p2 = new EnumC51831z0("SHARED_TRANSFERS", 145, "SHARED_TRANSFERS");

    /* renamed from: q2 */
    public static final EnumC51831z0 f207280q2 = new EnumC51831z0("SHARK_DIVING", 146, "SHARK_DIVING");

    /* renamed from: r2 */
    public static final EnumC51831z0 f207284r2 = new EnumC51831z0("SHOPPING_FASHION", 147, "SHOPPING_FASHION");

    /* renamed from: s2 */
    public static final EnumC51831z0 f207288s2 = new EnumC51831z0("SHOPPING_PASSES_OFFERS", 148, "SHOPPING_PASSES_OFFERS");

    /* renamed from: t2 */
    public static final EnumC51831z0 f207292t2 = new EnumC51831z0("SHOPPING_TOURS", 149, "SHOPPING_TOURS");

    /* renamed from: u2 */
    public static final EnumC51831z0 f207297u2 = new EnumC51831z0("SHORE_EXCURIONS", 150, "SHORE_EXCURIONS");

    /* renamed from: v2 */
    public static final EnumC51831z0 f207302v2 = new EnumC51831z0("SHOWS_CONCERTS", 151, "SHOWS_CONCERTS");

    /* renamed from: w2 */
    public static final EnumC51831z0 f207307w2 = new EnumC51831z0("SHOW_SPORT_TICKETS", 152, "SHOW_SPORT_TICKETS");

    /* renamed from: x2 */
    public static final EnumC51831z0 f207312x2 = new EnumC51831z0("SIGHTSEEING_ATTRACTION_PASSES", 153, "SIGHTSEEING_ATTRACTION_PASSES");

    /* renamed from: y2 */
    public static final EnumC51831z0 f207317y2 = new EnumC51831z0("SIGHTSEEING_CITY_PASSES", 154, "SIGHTSEEING_CITY_PASSES");

    /* renamed from: z2 */
    public static final EnumC51831z0 f207322z2 = new EnumC51831z0("SIGHTSEEING_PASSES", 155, "SIGHTSEEING_PASSES");

    /* renamed from: A2 */
    public static final EnumC51831z0 f207117A2 = new EnumC51831z0("SKIING_RENTALS", 156, "SKIING_RENTALS");

    /* renamed from: B2 */
    public static final EnumC51831z0 f207121B2 = new EnumC51831z0("SKIP_THE_LINE_TOURS", 157, "SKIP_THE_LINE_TOURS");

    /* renamed from: C2 */
    public static final EnumC51831z0 f207125C2 = new EnumC51831z0("SNORKELING_SCUBA_DIVING", 158, "SNORKELING_SCUBA_DIVING");

    /* renamed from: D2 */
    public static final EnumC51831z0 f207129D2 = new EnumC51831z0("SNOWBOARDING_RENTALS", 159, "SNOWBOARDING_RENTALS");

    /* renamed from: E2 */
    public static final EnumC51831z0 f207133E2 = new EnumC51831z0("SNOWMOBILE_TOURS", 160, "SNOWMOBILE_TOURS");

    /* renamed from: F2 */
    public static final EnumC51831z0 f207137F2 = new EnumC51831z0("SNOWSHOEING", 161, "SNOWSHOEING");

    /* renamed from: G2 */
    public static final EnumC51831z0 f207141G2 = new EnumC51831z0("SPA", 162, "SPA");

    /* renamed from: H2 */
    public static final EnumC51831z0 f207145H2 = new EnumC51831z0("SPA_WELLNESS", 163, "SPA_WELLNESS");

    /* renamed from: I2 */
    public static final EnumC51831z0 f207149I2 = new EnumC51831z0("SPEED_BOATS_JET_SKIS", 164, "SPEED_BOATS_JET_SKIS");

    /* renamed from: J2 */
    public static final EnumC51831z0 f207153J2 = new EnumC51831z0("SPORTING_EVENTS_PACKAGES", 165, "SPORTING_EVENTS_PACKAGES");

    /* renamed from: K2 */
    public static final EnumC51831z0 f207157K2 = new EnumC51831z0("SPORTS_PACKAGES", 166, "SPORTS_PACKAGES");

    /* renamed from: L2 */
    public static final EnumC51831z0 f207161L2 = new EnumC51831z0("STAY_ACTIVE", 167, "STAY_ACTIVE");

    /* renamed from: M2 */
    public static final EnumC51831z0 f207165M2 = new EnumC51831z0("SUBMARINE_TOURS", DateTimeConstants.HOURS_PER_WEEK, "SUBMARINE_TOURS");

    /* renamed from: N2 */
    public static final EnumC51831z0 f207169N2 = new EnumC51831z0("SUNSET_CRUISES", 169, "SUNSET_CRUISES");

    /* renamed from: O2 */
    public static final EnumC51831z0 f207173O2 = new EnumC51831z0("SUPERNATURAL_TOURS", 170, "SUPERNATURAL_TOURS");

    /* renamed from: P2 */
    public static final EnumC51831z0 f207177P2 = new EnumC51831z0("SUSTAINABLE_TOURS", 171, "SUSTAINABLE_TOURS");

    /* renamed from: Q2 */
    public static final EnumC51831z0 f207181Q2 = new EnumC51831z0("SWIM_WITH_DOLPHINS", MapConstants.MAP_PADDING, "SWIM_WITH_DOLPHINS");

    /* renamed from: R2 */
    public static final EnumC51831z0 f207185R2 = new EnumC51831z0("THEATER_SHOWS_MUSICALS", 173, "THEATER_SHOWS_MUSICALS");

    /* renamed from: S2 */
    public static final EnumC51831z0 f207189S2 = new EnumC51831z0("THEME_PARKS", 174, "THEME_PARKS");

    /* renamed from: T2 */
    public static final EnumC51831z0 f207193T2 = new EnumC51831z0("THEME_PARK_TICKETS_TOURS", 175, "THEME_PARK_TICKETS_TOURS");

    /* renamed from: U2 */
    public static final EnumC51831z0 f207197U2 = new EnumC51831z0("THE_GREAT_OUTDOORS", 176, "THE_GREAT_OUTDOORS");

    /* renamed from: V2 */
    public static final EnumC51831z0 f207201V2 = new EnumC51831z0("THRILL_SEEKER", 177, "THRILL_SEEKER");

    /* renamed from: W2 */
    public static final EnumC51831z0 f207205W2 = new EnumC51831z0("TICKETS", 178, "TICKETS");

    /* renamed from: X2 */
    public static final EnumC51831z0 f207209X2 = new EnumC51831z0("TOURS_ACTIVITIES", 179, "TOURS_ACTIVITIES");

    /* renamed from: Y2 */
    public static final EnumC51831z0 f207213Y2 = new EnumC51831z0("TOURS_SIGHTSEEING", 180, "TOURS_SIGHTSEEING");

    /* renamed from: Z2 */
    public static final EnumC51831z0 f207217Z2 = new EnumC51831z0("TRANSPORTATION_SERVICES", 181, "TRANSPORTATION_SERVICES");

    /* renamed from: a3 */
    public static final EnumC51831z0 f207220a3 = new EnumC51831z0("TREAT_YOURSELF", 182, "TREAT_YOURSELF");

    /* renamed from: b3 */
    public static final EnumC51831z0 f207223b3 = new EnumC51831z0("TUBING", 183, "TUBING");

    /* renamed from: c3 */
    public static final EnumC51831z0 f207226c3 = new EnumC51831z0("UNIVERSAL_THEME_PARKS", 184, "UNIVERSAL_THEME_PARKS");

    /* renamed from: d3 */
    public static final EnumC51831z0 f207229d3 = new EnumC51831z0("VALENTINES_DAY", 185, "VALENTINES_DAY");

    /* renamed from: e3 */
    public static final EnumC51831z0 f207233e3 = new EnumC51831z0("WALKING_BIKE_TOURS", 186, "WALKING_BIKE_TOURS");

    /* renamed from: f3 */
    public static final EnumC51831z0 f207237f3 = new EnumC51831z0("WALKING_TOURS", 187, "WALKING_TOURS");

    /* renamed from: g3 */
    public static final EnumC51831z0 f207241g3 = new EnumC51831z0("WATERSKIING_WAKEBOARDING", 188, "WATERSKIING_WAKEBOARDING");

    /* renamed from: h3 */
    public static final EnumC51831z0 f207245h3 = new EnumC51831z0("WATER_ACTIVITIES", 189, "WATER_ACTIVITIES");

    /* renamed from: i3 */
    public static final EnumC51831z0 f207249i3 = new EnumC51831z0("WATER_PARKS", 190, "WATER_PARKS");

    /* renamed from: j3 */
    public static final EnumC51831z0 f207253j3 = new EnumC51831z0("WEDDING_CEREMONIES", 191, "WEDDING_CEREMONIES");

    /* renamed from: k3 */
    public static final EnumC51831z0 f207257k3 = new EnumC51831z0("WEDDING_HONEYMOON", 192, "WEDDING_HONEYMOON");

    /* renamed from: l3 */
    public static final EnumC51831z0 f207261l3 = new EnumC51831z0("WEDDING_PACKAGES", 193, "WEDDING_PACKAGES");

    /* renamed from: m3 */
    public static final EnumC51831z0 f207265m3 = new EnumC51831z0("WEDDING_SHONEYMOONS", 194, "WEDDING_SHONEYMOONS");

    /* renamed from: n3 */
    public static final EnumC51831z0 f207269n3 = new EnumC51831z0("WHAT_TO_DO_WITH_GROUPS", 195, "WHAT_TO_DO_WITH_GROUPS");

    /* renamed from: o3 */
    public static final EnumC51831z0 f207273o3 = new EnumC51831z0("WHAT_TO_DO_WITH_KIDS", 196, "WHAT_TO_DO_WITH_KIDS");

    /* renamed from: p3 */
    public static final EnumC51831z0 f207277p3 = new EnumC51831z0("WHITE_WATER_RAFTING", 197, "WHITE_WATER_RAFTING");

    /* renamed from: q3 */
    public static final EnumC51831z0 f207281q3 = new EnumC51831z0("WILDLIFE_NATURE", 198, "WILDLIFE_NATURE");

    /* renamed from: r3 */
    public static final EnumC51831z0 f207285r3 = new EnumC51831z0("WINE_TASTING_WINERY_TOURS", 199, "WINE_TASTING_WINERY_TOURS");

    /* renamed from: s3 */
    public static final EnumC51831z0 f207289s3 = new EnumC51831z0("WINTER_ACTIVITIES", 200, "WINTER_ACTIVITIES");

    /* renamed from: t3 */
    public static final EnumC51831z0 f207293t3 = new EnumC51831z0("YOGA_CLASS", 201, "YOGA_CLASS");

    /* renamed from: u3 */
    public static final EnumC51831z0 f207298u3 = new EnumC51831z0("YOGA_CLASSES", 202, "YOGA_CLASSES");

    /* renamed from: v3 */
    public static final EnumC51831z0 f207303v3 = new EnumC51831z0("ZOO_TICKETS", OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_RE_CONSENT_EXPIRED, "ZOO_TICKETS");

    /* renamed from: w3 */
    public static final EnumC51831z0 f207308w3 = new EnumC51831z0("ZOO_TICKETS_PASSES", OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_TC_STRING_EXPIRED, "ZOO_TICKETS_PASSES");

    /* renamed from: x3 */
    public static final EnumC51831z0 f207313x3 = new EnumC51831z0("UNKNOWN__", OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_CONSENT_EXPIRED, "UNKNOWN__");

    /* compiled from: ActivityCategory.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/z0$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/z0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/z0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.z0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final EnumC51831z0 m163143a(@NotNull String rawValue) {
            EnumC51831z0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC51831z0> it = EnumC51831z0.m163141b().iterator();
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
            EnumC51831z0 enumC51831z0 = next;
            return enumC51831z0 == null ? EnumC51831z0.f207313x3 : enumC51831z0;
        }

        public Companion() {
        }
    }

    static {
        EnumC51831z0[] enumC51831z0ArrM163140a = m163140a();
        f207318y3 = enumC51831z0ArrM163140a;
        f207323z3 = EnumEntriesKt.m123683a(enumC51831z0ArrM163140a);
        INSTANCE = new Companion(null);
        f207234f = new C46474g0("ActivityCategory", C41063f.m123530q("ADULTS_ONLY_SHOWS", "ADVENTURES", "ADVENTURE_OUTDOOR", "AIRBOAT_TOURS", "AIRPLANE_RIDES", "AIRPLANE_TOURS", "AIRPORT_GROUND_TRANSPORTATION", "AIRPORT_LOUNGES", "AIRPORT_TO_AIRPORT_TRANSFERS", "AIR_BALLOON_HELICOPTER_TOURS", "AIR_HELICOPTER_BALLOON_TOURS", "AMUSEMENT_THEME_PARKS", "ARCHITECTURE_TOURS", "ART_CLASSES", "ART_CULTURE_HISTORY_TOURS", "ART_MUSIC_LITERARYTOURS", "ATTRACTIONS", "ATTRACTION_TICKETS", "BALLOON_RIDES", "BALLOON_TOURS", "BAR_PUB_TOURS", "BEER_BREWERY_TOURS", "BEYOND_THE_CITY", "BIKE_MOUNTAIN_BIKE_TOURS", "BIKE_RENTALS", "BOAT_RENTAL", "BOAT_TOURS", "BOAT_TOURS_CRUISES", "BRUNCHC_RUISES", "BUNGEE_JUMPING_SKYDIVING", "BUS_MINIVAN_TOURS", "CABARET", "CAMPAIGN_DEALS", "CASTLE_PALACE_TOURS", "CHAUFFER_SERVICES", "CHRISTMAS", "CIRQUE", "CIRQUE_DU_SOLEIL", "CIRQUE_DU_SOLEILSHOWS", "CITY_AND_ATTRACTION_TRANSFERS", "CITY_ATTRACTION_TRANSFERS", "CITY_TOURS", "CITY_TOURS_PACKAGES", "CLASSES_WORKSHOPS", "CLUB_AND_PARTY_BUS_TOURS", "CLUB_PARTY_BUS_TOURS", "COFFEE_TEA_TOURS", "COMEDY_SHOWS", "CONCERTS_SPECIAL_EVENTS", "COOKING_CLASSES", "CRUISES_BOAT_TOURS", "CRUISES_WATER_TOURS", "CULTURAL_HERITAGE_EXPERIENCES", "CUSTOM_PRIVATE_TOURS", "DANCE_CLASSES", "DAY_OF_THE_DEAD", "DAY_SPAS", "DAY_TRIPS", "DAY_TRIPS_EXCURSIONS", "DINING_EXPERIENCES", "DINNER_CRUISES", "DINNER_THEATER", "DISNEY", "DISNEY_PARKS", "DOLPHIN_WHALE_WATCHING", "DOSE_OF_CULTURE", "DUCK_TOURS", "EASTER", "FAMILY_FRIENDLY", "FASHION_SHOWS_TOURS", "FISHING_CHARTERS_TOURS", "FISHING_TOURS_AND_CHARTERS", "FOOD_DRINK", "FOOD_DRINK_NIGHTLIFE", "FOOD_TOURS", "FUN_FOR_FOODIES", "FUN_ON_THE_WATER", "GALLERIES_MUSEUMS", "GAMES_SHOWS_SPECIAL_EVENTS", "GETTING_AROUND", "GOLF_TEE_TIMES", "GOLF_TOURS_TEE_TIMES", "HALLOWEEN", "HAMMAMS_TURKISH_BATHS", "HELICOPTER_RIDES", "HELICOPTER_TOURS", "HIGH_SPEED_DRIVING", "HIGH_SPEED_RIDES", "HIKING_CAMPING", "HISTORICAL_TOURS", "HISTORY_CULTURE", "HOLIDAY_SEASONAL_TOURS", "HONEYMOON_PACKAGE", "HONEYMOON_PACKAGES", "HOP_ON_HOP_OFF", "HOP_ON_HOP_OFF_TOURS", "HORSE_CARRIAGE_RIDES", "HOT_SPRINGS_THERMAL_SPAS", "INTERESTS", "KAYAKING_CANOEING", "LATEST_GREATEST", "LIFT_TICKETS", "LIKELY_TO_SELL_OUT", "LITERARY_ART_MUSIC_TOURS", "LOCAL_EXPERT_PICKS", "LUNCH_CRUISES", "MOTORCYCLE_SCOOTER_TOURS", "MOVIE_TV_TOURS", "MULTIDAY_CRUISES", "MULTI_DAY_EXTENDED_TOURS", "MUSEUM_TICKETS", "MUSEUM_TICKETS_PASSES", "MUST_SEE_SIGHTS", "NA", "NATIONAL_HOLIDAYS", "NEW", "NEWY_EARS", "NIGHTLIFE", "NIGHTLIFE_PASSES", "NIGHT_CRUISES", "NIGHT_TOURS", "ONSENS", "OTHER_ANIMALS_ACTIVITIES", "OTHER_ANIMAL_ACTIVITIES", "OTHER_CLASSES", "OTHER_OUTDOOR_ACTIVITIES", "OTHER_SEASONAL_EVENTS", "OTHER_TOURS", "OTHER_TRANSFERS", "OTHER_TRANSPORTATION", "OTHER_WATER_ACTIVITIES", "PHOTOGRAPHY_TOURS", "PORT_TRANSFERS", "PRIVATE_CUSTOM_TOURS", "PRIVATE_DAY_TRIPS", "PRIVATE_TOURS", "PRIVATE_TRANSFERS", "PURE_ROMANCE", "RELIGIOUS_SPIRITUAL_TOURS", "RIVER_HARBOUR_CRUISES", "ROMAN_STAYCATION", "SAFARIS", "SAILING_TRIPS", "SCOOTER_RENTALS", "SEGWAY_TOURS", "SHARED_TRANSFERS", "SHARK_DIVING", "SHOPPING_FASHION", "SHOPPING_PASSES_OFFERS", "SHOPPING_TOURS", "SHORE_EXCURIONS", "SHOWS_CONCERTS", "SHOW_SPORT_TICKETS", "SIGHTSEEING_ATTRACTION_PASSES", "SIGHTSEEING_CITY_PASSES", "SIGHTSEEING_PASSES", "SKIING_RENTALS", "SKIP_THE_LINE_TOURS", "SNORKELING_SCUBA_DIVING", "SNOWBOARDING_RENTALS", "SNOWMOBILE_TOURS", "SNOWSHOEING", "SPA", "SPA_WELLNESS", "SPEED_BOATS_JET_SKIS", "SPORTING_EVENTS_PACKAGES", "SPORTS_PACKAGES", "STAY_ACTIVE", "SUBMARINE_TOURS", "SUNSET_CRUISES", "SUPERNATURAL_TOURS", "SUSTAINABLE_TOURS", "SWIM_WITH_DOLPHINS", "THEATER_SHOWS_MUSICALS", "THEME_PARKS", "THEME_PARK_TICKETS_TOURS", "THE_GREAT_OUTDOORS", "THRILL_SEEKER", "TICKETS", "TOURS_ACTIVITIES", "TOURS_SIGHTSEEING", "TRANSPORTATION_SERVICES", "TREAT_YOURSELF", "TUBING", "UNIVERSAL_THEME_PARKS", "VALENTINES_DAY", "WALKING_BIKE_TOURS", "WALKING_TOURS", "WATERSKIING_WAKEBOARDING", "WATER_ACTIVITIES", "WATER_PARKS", "WEDDING_CEREMONIES", "WEDDING_HONEYMOON", "WEDDING_PACKAGES", "WEDDING_SHONEYMOONS", "WHAT_TO_DO_WITH_GROUPS", "WHAT_TO_DO_WITH_KIDS", "WHITE_WATER_RAFTING", "WILDLIFE_NATURE", "WINE_TASTING_WINERY_TOURS", "WINTER_ACTIVITIES", "YOGA_CLASS", "YOGA_CLASSES", "ZOO_TICKETS", "ZOO_TICKETS_PASSES"));
    }

    public EnumC51831z0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC51831z0[] m163140a() {
        return new EnumC51831z0[]{f207238g, f207242h, f207246i, f207250j, f207254k, f207258l, f207262m, f207266n, f207270o, f207274p, f207278q, f207282r, f207286s, f207290t, f207294u, f207299v, f207304w, f207309x, f207314y, f207319z, f207114A, f207118B, f207122C, f207126D, f207130E, f207134F, f207138G, f207142H, f207146I, f207150J, f207154K, f207158L, f207162M, f207166N, f207170O, f207174P, f207178Q, f207182R, f207186S, f207190T, f207194U, f207198V, f207202W, f207206X, f207210Y, f207214Z, f207295u0, f207300v0, f207305w0, f207310x0, f207315y0, f207320z0, f207115A0, f207119B0, f207123C0, f207127D0, f207131E0, f207135F0, f207139G0, f207143H0, f207147I0, f207151J0, f207155K0, f207159L0, f207163M0, f207167N0, f207171O0, f207175P0, f207179Q0, f207183R0, f207187S0, f207191T0, f207195U0, f207199V0, f207203W0, f207207X0, f207211Y0, f207215Z0, f207218a1, f207221b1, f207224c1, f207227d1, f207231e1, f207235f1, f207239g1, f207243h1, f207247i1, f207251j1, f207255k1, f207259l1, f207263m1, f207267n1, f207271o1, f207275p1, f207279q1, f207283r1, f207287s1, f207291t1, f207296u1, f207301v1, f207306w1, f207311x1, f207316y1, f207321z1, f207116A1, f207120B1, f207124C1, f207128D1, f207132E1, f207136F1, f207140G1, f207144H1, f207148I1, f207152J1, f207156K1, f207160L1, f207164M1, f207168N1, f207172O1, f207176P1, f207180Q1, f207184R1, f207188S1, f207192T1, f207196U1, f207200V1, f207204W1, f207208X1, f207212Y1, f207216Z1, f207219a2, f207222b2, f207225c2, f207228d2, f207232e2, f207236f2, f207240g2, f207244h2, f207248i2, f207252j2, f207256k2, f207260l2, f207264m2, f207268n2, f207272o2, f207276p2, f207280q2, f207284r2, f207288s2, f207292t2, f207297u2, f207302v2, f207307w2, f207312x2, f207317y2, f207322z2, f207117A2, f207121B2, f207125C2, f207129D2, f207133E2, f207137F2, f207141G2, f207145H2, f207149I2, f207153J2, f207157K2, f207161L2, f207165M2, f207169N2, f207173O2, f207177P2, f207181Q2, f207185R2, f207189S2, f207193T2, f207197U2, f207201V2, f207205W2, f207209X2, f207213Y2, f207217Z2, f207220a3, f207223b3, f207226c3, f207229d3, f207233e3, f207237f3, f207241g3, f207245h3, f207249i3, f207253j3, f207257k3, f207261l3, f207265m3, f207269n3, f207273o3, f207277p3, f207281q3, f207285r3, f207289s3, f207293t3, f207298u3, f207303v3, f207308w3, f207313x3};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<EnumC51831z0> m163141b() {
        return f207323z3;
    }

    public static EnumC51831z0 valueOf(String str) {
        return (EnumC51831z0) Enum.valueOf(EnumC51831z0.class, str);
    }

    public static EnumC51831z0[] values() {
        return (EnumC51831z0[]) f207318y3.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
