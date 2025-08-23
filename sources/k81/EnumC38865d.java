package k81;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.expedia.packages.psr.common.MapConstants;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.quantummetric.instrument.BuildConfig;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.joda.time.DateTimeConstants;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CurrencyDisplayed.kt */
@Metadata(m122959d1 = {"\u0000\r\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0003\bµ\u0001\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bKj\u0002\bLj\u0002\bMj\u0002\bNj\u0002\bOj\u0002\bPj\u0002\bQj\u0002\bRj\u0002\bSj\u0002\bTj\u0002\bUj\u0002\bVj\u0002\bWj\u0002\bXj\u0002\bYj\u0002\bZj\u0002\b[j\u0002\b\\j\u0002\b]j\u0002\b^j\u0002\b_j\u0002\b`j\u0002\baj\u0002\bbj\u0002\bcj\u0002\bdj\u0002\bej\u0002\bfj\u0002\bgj\u0002\bhj\u0002\bij\u0002\bjj\u0002\bkj\u0002\blj\u0002\bmj\u0002\bnj\u0002\boj\u0002\bpj\u0002\bqj\u0002\brj\u0002\bsj\u0002\btj\u0002\buj\u0002\bvj\u0002\bwj\u0002\bxj\u0002\byj\u0002\bzj\u0002\b{j\u0002\b|j\u0002\b}j\u0002\b~j\u0002\b\u007fj\u0003\b\u0080\u0001j\u0003\b\u0081\u0001j\u0003\b\u0082\u0001j\u0003\b\u0083\u0001j\u0003\b\u0084\u0001j\u0003\b\u0085\u0001j\u0003\b\u0086\u0001j\u0003\b\u0087\u0001j\u0003\b\u0088\u0001j\u0003\b\u0089\u0001j\u0003\b\u008a\u0001j\u0003\b\u008b\u0001j\u0003\b\u008c\u0001j\u0003\b\u008d\u0001j\u0003\b\u008e\u0001j\u0003\b\u008f\u0001j\u0003\b\u0090\u0001j\u0003\b\u0091\u0001j\u0003\b\u0092\u0001j\u0003\b\u0093\u0001j\u0003\b\u0094\u0001j\u0003\b\u0095\u0001j\u0003\b\u0096\u0001j\u0003\b\u0097\u0001j\u0003\b\u0098\u0001j\u0003\b\u0099\u0001j\u0003\b\u009a\u0001j\u0003\b\u009b\u0001j\u0003\b\u009c\u0001j\u0003\b\u009d\u0001j\u0003\b\u009e\u0001j\u0003\b\u009f\u0001j\u0003\b \u0001j\u0003\b¡\u0001j\u0003\b¢\u0001j\u0003\b£\u0001j\u0003\b¤\u0001j\u0003\b¥\u0001j\u0003\b¦\u0001j\u0003\b§\u0001j\u0003\b¨\u0001j\u0003\b©\u0001j\u0003\bª\u0001j\u0003\b«\u0001j\u0003\b¬\u0001j\u0003\b\u00ad\u0001j\u0003\b®\u0001j\u0003\b¯\u0001j\u0003\b°\u0001j\u0003\b±\u0001j\u0003\b²\u0001j\u0003\b³\u0001j\u0003\b´\u0001j\u0003\bµ\u0001¨\u0006¶\u0001"}, m122960d2 = {"Lk81/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "w", "x", "y", "z", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "u0", "v0", "w0", "x0", "y0", "z0", "A0", "B0", "C0", "D0", "E0", "F0", "G0", "H0", "I0", "J0", "K0", "L0", "M0", "N0", "O0", "P0", "Q0", "R0", "S0", "T0", "U0", "V0", "W0", "X0", "Y0", "Z0", "a1", "b1", "c1", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_PICK_UP_DATE_FORMAT_2, "e1", "f1", "g1", "h1", "i1", "j1", "k1", "l1", "m1", "n1", "o1", "p1", "q1", "r1", "s1", "t1", "u1", "v1", "w1", "x1", "y1", "z1", "A1", "B1", "C1", "D1", "E1", "F1", "G1", "H1", "I1", "J1", "K1", "L1", "M1", "N1", "O1", "P1", "Q1", "R1", "S1", "T1", "U1", "V1", "W1", "X1", "Y1", "Z1", "a2", "b2", "c2", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_DROP_OFF_DATE_FORMAT_2, "e2", "f2", "g2", "h2", "i2", "j2", "k2", "l2", "m2", "n2", "o2", "p2", "q2", "r2", "s2", "t2", "u2", "v2", "w2", "x2", "y2", "z2", "A2", "B2", "C2", "D2", "E2", "F2", "G2", "H2", "I2", "J2", "K2", "L2", "M2", "N2", "O2", "P2", "Q2", "R2", "S2", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: k81.d */
/* loaded from: classes16.dex */
public final class EnumC38865d {

    /* renamed from: T2 */
    public static final /* synthetic */ EnumC38865d[] f150430T2;

    /* renamed from: U2 */
    public static final /* synthetic */ EnumEntries f150434U2;

    /* renamed from: d */
    @InterfaceC55851c("AED")
    public static final EnumC38865d f150456d = new EnumC38865d("AED", 0);

    /* renamed from: e */
    @InterfaceC55851c("AFN")
    public static final EnumC38865d f150459e = new EnumC38865d("AFN", 1);

    /* renamed from: f */
    @InterfaceC55851c("ALL")
    public static final EnumC38865d f150462f = new EnumC38865d("ALL", 2);

    /* renamed from: g */
    @InterfaceC55851c("AMD")
    public static final EnumC38865d f150465g = new EnumC38865d("AMD", 3);

    /* renamed from: h */
    @InterfaceC55851c("ANG")
    public static final EnumC38865d f150468h = new EnumC38865d("ANG", 4);

    /* renamed from: i */
    @InterfaceC55851c("AOA")
    public static final EnumC38865d f150471i = new EnumC38865d("AOA", 5);

    /* renamed from: j */
    @InterfaceC55851c("ARS")
    public static final EnumC38865d f150474j = new EnumC38865d("ARS", 6);

    /* renamed from: k */
    @InterfaceC55851c("AUD")
    public static final EnumC38865d f150477k = new EnumC38865d("AUD", 7);

    /* renamed from: l */
    @InterfaceC55851c("AWG")
    public static final EnumC38865d f150480l = new EnumC38865d("AWG", 8);

    /* renamed from: m */
    @InterfaceC55851c("AZN")
    public static final EnumC38865d f150483m = new EnumC38865d("AZN", 9);

    /* renamed from: n */
    @InterfaceC55851c("BAM")
    public static final EnumC38865d f150486n = new EnumC38865d("BAM", 10);

    /* renamed from: o */
    @InterfaceC55851c("BBD")
    public static final EnumC38865d f150489o = new EnumC38865d("BBD", 11);

    /* renamed from: p */
    @InterfaceC55851c("BDT")
    public static final EnumC38865d f150492p = new EnumC38865d("BDT", 12);

    /* renamed from: q */
    @InterfaceC55851c("BGN")
    public static final EnumC38865d f150495q = new EnumC38865d("BGN", 13);

    /* renamed from: r */
    @InterfaceC55851c("BHD")
    public static final EnumC38865d f150498r = new EnumC38865d("BHD", 14);

    /* renamed from: s */
    @InterfaceC55851c("BIF")
    public static final EnumC38865d f150501s = new EnumC38865d("BIF", 15);

    /* renamed from: t */
    @InterfaceC55851c("BMD")
    public static final EnumC38865d f150504t = new EnumC38865d("BMD", 16);

    /* renamed from: u */
    @InterfaceC55851c("BND")
    public static final EnumC38865d f150507u = new EnumC38865d("BND", 17);

    /* renamed from: v */
    @InterfaceC55851c("BOB")
    public static final EnumC38865d f150511v = new EnumC38865d("BOB", 18);

    /* renamed from: w */
    @InterfaceC55851c("BOV")
    public static final EnumC38865d f150515w = new EnumC38865d("BOV", 19);

    /* renamed from: x */
    @InterfaceC55851c("BRL")
    public static final EnumC38865d f150519x = new EnumC38865d("BRL", 20);

    /* renamed from: y */
    @InterfaceC55851c("BSD")
    public static final EnumC38865d f150523y = new EnumC38865d("BSD", 21);

    /* renamed from: z */
    @InterfaceC55851c("BTN")
    public static final EnumC38865d f150527z = new EnumC38865d("BTN", 22);

    /* renamed from: A */
    @InterfaceC55851c("BWP")
    public static final EnumC38865d f150351A = new EnumC38865d("BWP", 23);

    /* renamed from: B */
    @InterfaceC55851c("BYR")
    public static final EnumC38865d f150355B = new EnumC38865d("BYR", 24);

    /* renamed from: C */
    @InterfaceC55851c("BZD")
    public static final EnumC38865d f150359C = new EnumC38865d("BZD", 25);

    /* renamed from: D */
    @InterfaceC55851c("CAD")
    public static final EnumC38865d f150363D = new EnumC38865d("CAD", 26);

    /* renamed from: E */
    @InterfaceC55851c("CDF")
    public static final EnumC38865d f150367E = new EnumC38865d("CDF", 27);

    /* renamed from: F */
    @InterfaceC55851c("CHE")
    public static final EnumC38865d f150371F = new EnumC38865d("CHE", 28);

    /* renamed from: G */
    @InterfaceC55851c("CHF")
    public static final EnumC38865d f150375G = new EnumC38865d("CHF", 29);

    /* renamed from: H */
    @InterfaceC55851c("CHW")
    public static final EnumC38865d f150379H = new EnumC38865d("CHW", 30);

    /* renamed from: I */
    @InterfaceC55851c("CLF")
    public static final EnumC38865d f150383I = new EnumC38865d("CLF", 31);

    /* renamed from: J */
    @InterfaceC55851c("CLP")
    public static final EnumC38865d f150387J = new EnumC38865d("CLP", 32);

    /* renamed from: K */
    @InterfaceC55851c("CNY")
    public static final EnumC38865d f150391K = new EnumC38865d("CNY", 33);

    /* renamed from: L */
    @InterfaceC55851c("COP")
    public static final EnumC38865d f150395L = new EnumC38865d("COP", 34);

    /* renamed from: M */
    @InterfaceC55851c("COU")
    public static final EnumC38865d f150399M = new EnumC38865d("COU", 35);

    /* renamed from: N */
    @InterfaceC55851c("CRC")
    public static final EnumC38865d f150403N = new EnumC38865d("CRC", 36);

    /* renamed from: O */
    @InterfaceC55851c("CUC")
    public static final EnumC38865d f150407O = new EnumC38865d("CUC", 37);

    /* renamed from: P */
    @InterfaceC55851c("CUP")
    public static final EnumC38865d f150411P = new EnumC38865d("CUP", 38);

    /* renamed from: Q */
    @InterfaceC55851c("CVE")
    public static final EnumC38865d f150415Q = new EnumC38865d("CVE", 39);

    /* renamed from: R */
    @InterfaceC55851c("CZK")
    public static final EnumC38865d f150419R = new EnumC38865d("CZK", 40);

    /* renamed from: S */
    @InterfaceC55851c("DJF")
    public static final EnumC38865d f150423S = new EnumC38865d("DJF", 41);

    /* renamed from: T */
    @InterfaceC55851c("DKK")
    public static final EnumC38865d f150427T = new EnumC38865d("DKK", 42);

    /* renamed from: U */
    @InterfaceC55851c("DOP")
    public static final EnumC38865d f150431U = new EnumC38865d("DOP", 43);

    /* renamed from: V */
    @InterfaceC55851c("DZD")
    public static final EnumC38865d f150435V = new EnumC38865d("DZD", 44);

    /* renamed from: W */
    @InterfaceC55851c("EGP")
    public static final EnumC38865d f150438W = new EnumC38865d("EGP", 45);

    /* renamed from: X */
    @InterfaceC55851c("ERN")
    public static final EnumC38865d f150441X = new EnumC38865d("ERN", 46);

    /* renamed from: Y */
    @InterfaceC55851c("ETB")
    public static final EnumC38865d f150444Y = new EnumC38865d("ETB", 47);

    /* renamed from: Z */
    @InterfaceC55851c("EUR")
    public static final EnumC38865d f150447Z = new EnumC38865d("EUR", 48);

    /* renamed from: u0 */
    @InterfaceC55851c("FJD")
    public static final EnumC38865d f150508u0 = new EnumC38865d("FJD", 49);

    /* renamed from: v0 */
    @InterfaceC55851c("FKP")
    public static final EnumC38865d f150512v0 = new EnumC38865d("FKP", 50);

    /* renamed from: w0 */
    @InterfaceC55851c("GBP")
    public static final EnumC38865d f150516w0 = new EnumC38865d("GBP", 51);

    /* renamed from: x0 */
    @InterfaceC55851c("GEL")
    public static final EnumC38865d f150520x0 = new EnumC38865d("GEL", 52);

    /* renamed from: y0 */
    @InterfaceC55851c("GHS")
    public static final EnumC38865d f150524y0 = new EnumC38865d("GHS", 53);

    /* renamed from: z0 */
    @InterfaceC55851c("GIP")
    public static final EnumC38865d f150528z0 = new EnumC38865d("GIP", 54);

    /* renamed from: A0 */
    @InterfaceC55851c("GMD")
    public static final EnumC38865d f150352A0 = new EnumC38865d("GMD", 55);

    /* renamed from: B0 */
    @InterfaceC55851c("GNF")
    public static final EnumC38865d f150356B0 = new EnumC38865d("GNF", 56);

    /* renamed from: C0 */
    @InterfaceC55851c("GTQ")
    public static final EnumC38865d f150360C0 = new EnumC38865d("GTQ", 57);

    /* renamed from: D0 */
    @InterfaceC55851c("GYD")
    public static final EnumC38865d f150364D0 = new EnumC38865d("GYD", 58);

    /* renamed from: E0 */
    @InterfaceC55851c("HKD")
    public static final EnumC38865d f150368E0 = new EnumC38865d("HKD", 59);

    /* renamed from: F0 */
    @InterfaceC55851c("HNL")
    public static final EnumC38865d f150372F0 = new EnumC38865d("HNL", 60);

    /* renamed from: G0 */
    @InterfaceC55851c("HRK")
    public static final EnumC38865d f150376G0 = new EnumC38865d("HRK", 61);

    /* renamed from: H0 */
    @InterfaceC55851c("HTG")
    public static final EnumC38865d f150380H0 = new EnumC38865d("HTG", 62);

    /* renamed from: I0 */
    @InterfaceC55851c("HUF")
    public static final EnumC38865d f150384I0 = new EnumC38865d("HUF", 63);

    /* renamed from: J0 */
    @InterfaceC55851c("IDR")
    public static final EnumC38865d f150388J0 = new EnumC38865d("IDR", 64);

    /* renamed from: K0 */
    @InterfaceC55851c("ILS")
    public static final EnumC38865d f150392K0 = new EnumC38865d("ILS", 65);

    /* renamed from: L0 */
    @InterfaceC55851c("INR")
    public static final EnumC38865d f150396L0 = new EnumC38865d("INR", 66);

    /* renamed from: M0 */
    @InterfaceC55851c("IQD")
    public static final EnumC38865d f150400M0 = new EnumC38865d("IQD", 67);

    /* renamed from: N0 */
    @InterfaceC55851c("IRR")
    public static final EnumC38865d f150404N0 = new EnumC38865d("IRR", 68);

    /* renamed from: O0 */
    @InterfaceC55851c("ISK")
    public static final EnumC38865d f150408O0 = new EnumC38865d("ISK", 69);

    /* renamed from: P0 */
    @InterfaceC55851c("JMD")
    public static final EnumC38865d f150412P0 = new EnumC38865d("JMD", 70);

    /* renamed from: Q0 */
    @InterfaceC55851c("JOD")
    public static final EnumC38865d f150416Q0 = new EnumC38865d("JOD", 71);

    /* renamed from: R0 */
    @InterfaceC55851c("JPY")
    public static final EnumC38865d f150420R0 = new EnumC38865d("JPY", 72);

    /* renamed from: S0 */
    @InterfaceC55851c("KES")
    public static final EnumC38865d f150424S0 = new EnumC38865d("KES", 73);

    /* renamed from: T0 */
    @InterfaceC55851c("KGS")
    public static final EnumC38865d f150428T0 = new EnumC38865d("KGS", 74);

    /* renamed from: U0 */
    @InterfaceC55851c("KHR")
    public static final EnumC38865d f150432U0 = new EnumC38865d("KHR", 75);

    /* renamed from: V0 */
    @InterfaceC55851c("KMF")
    public static final EnumC38865d f150436V0 = new EnumC38865d("KMF", 76);

    /* renamed from: W0 */
    @InterfaceC55851c("KPW")
    public static final EnumC38865d f150439W0 = new EnumC38865d("KPW", 77);

    /* renamed from: X0 */
    @InterfaceC55851c("KRW")
    public static final EnumC38865d f150442X0 = new EnumC38865d("KRW", 78);

    /* renamed from: Y0 */
    @InterfaceC55851c("KWD")
    public static final EnumC38865d f150445Y0 = new EnumC38865d("KWD", 79);

    /* renamed from: Z0 */
    @InterfaceC55851c("KYD")
    public static final EnumC38865d f150448Z0 = new EnumC38865d("KYD", 80);

    /* renamed from: a1 */
    @InterfaceC55851c("KZT")
    public static final EnumC38865d f150450a1 = new EnumC38865d("KZT", 81);

    /* renamed from: b1 */
    @InterfaceC55851c("LAK")
    public static final EnumC38865d f150452b1 = new EnumC38865d("LAK", 82);

    /* renamed from: c1 */
    @InterfaceC55851c("LBP")
    public static final EnumC38865d f150454c1 = new EnumC38865d("LBP", 83);

    /* renamed from: d1 */
    @InterfaceC55851c("LKR")
    public static final EnumC38865d f150457d1 = new EnumC38865d("LKR", 84);

    /* renamed from: e1 */
    @InterfaceC55851c("LRD")
    public static final EnumC38865d f150460e1 = new EnumC38865d("LRD", 85);

    /* renamed from: f1 */
    @InterfaceC55851c("LSL")
    public static final EnumC38865d f150463f1 = new EnumC38865d("LSL", 86);

    /* renamed from: g1 */
    @InterfaceC55851c("LYD")
    public static final EnumC38865d f150466g1 = new EnumC38865d("LYD", 87);

    /* renamed from: h1 */
    @InterfaceC55851c("MAD")
    public static final EnumC38865d f150469h1 = new EnumC38865d("MAD", 88);

    /* renamed from: i1 */
    @InterfaceC55851c("MDL")
    public static final EnumC38865d f150472i1 = new EnumC38865d("MDL", 89);

    /* renamed from: j1 */
    @InterfaceC55851c("MGA")
    public static final EnumC38865d f150475j1 = new EnumC38865d("MGA", 90);

    /* renamed from: k1 */
    @InterfaceC55851c("MKD")
    public static final EnumC38865d f150478k1 = new EnumC38865d("MKD", 91);

    /* renamed from: l1 */
    @InterfaceC55851c("MMK")
    public static final EnumC38865d f150481l1 = new EnumC38865d("MMK", 92);

    /* renamed from: m1 */
    @InterfaceC55851c("MNT")
    public static final EnumC38865d f150484m1 = new EnumC38865d("MNT", 93);

    /* renamed from: n1 */
    @InterfaceC55851c("MOP")
    public static final EnumC38865d f150487n1 = new EnumC38865d("MOP", 94);

    /* renamed from: o1 */
    @InterfaceC55851c("MRO")
    public static final EnumC38865d f150490o1 = new EnumC38865d("MRO", 95);

    /* renamed from: p1 */
    @InterfaceC55851c("MUR")
    public static final EnumC38865d f150493p1 = new EnumC38865d("MUR", 96);

    /* renamed from: q1 */
    @InterfaceC55851c("MVR")
    public static final EnumC38865d f150496q1 = new EnumC38865d("MVR", 97);

    /* renamed from: r1 */
    @InterfaceC55851c("MWK")
    public static final EnumC38865d f150499r1 = new EnumC38865d("MWK", 98);

    /* renamed from: s1 */
    @InterfaceC55851c("MXN")
    public static final EnumC38865d f150502s1 = new EnumC38865d("MXN", 99);

    /* renamed from: t1 */
    @InterfaceC55851c("MXV")
    public static final EnumC38865d f150505t1 = new EnumC38865d("MXV", 100);

    /* renamed from: u1 */
    @InterfaceC55851c("MYR")
    public static final EnumC38865d f150509u1 = new EnumC38865d("MYR", 101);

    /* renamed from: v1 */
    @InterfaceC55851c("MZN")
    public static final EnumC38865d f150513v1 = new EnumC38865d("MZN", 102);

    /* renamed from: w1 */
    @InterfaceC55851c("NAD")
    public static final EnumC38865d f150517w1 = new EnumC38865d("NAD", 103);

    /* renamed from: x1 */
    @InterfaceC55851c("NGN")
    public static final EnumC38865d f150521x1 = new EnumC38865d("NGN", 104);

    /* renamed from: y1 */
    @InterfaceC55851c("NIO")
    public static final EnumC38865d f150525y1 = new EnumC38865d("NIO", 105);

    /* renamed from: z1 */
    @InterfaceC55851c("NOK")
    public static final EnumC38865d f150529z1 = new EnumC38865d("NOK", 106);

    /* renamed from: A1 */
    @InterfaceC55851c("NPR")
    public static final EnumC38865d f150353A1 = new EnumC38865d("NPR", 107);

    /* renamed from: B1 */
    @InterfaceC55851c("NZD")
    public static final EnumC38865d f150357B1 = new EnumC38865d("NZD", 108);

    /* renamed from: C1 */
    @InterfaceC55851c("OMR")
    public static final EnumC38865d f150361C1 = new EnumC38865d("OMR", 109);

    /* renamed from: D1 */
    @InterfaceC55851c("PAB")
    public static final EnumC38865d f150365D1 = new EnumC38865d("PAB", 110);

    /* renamed from: E1 */
    @InterfaceC55851c("PEN")
    public static final EnumC38865d f150369E1 = new EnumC38865d("PEN", OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED);

    /* renamed from: F1 */
    @InterfaceC55851c("PGK")
    public static final EnumC38865d f150373F1 = new EnumC38865d("PGK", 112);

    /* renamed from: G1 */
    @InterfaceC55851c("PHP")
    public static final EnumC38865d f150377G1 = new EnumC38865d("PHP", 113);

    /* renamed from: H1 */
    @InterfaceC55851c("PKR")
    public static final EnumC38865d f150381H1 = new EnumC38865d("PKR", 114);

    /* renamed from: I1 */
    @InterfaceC55851c("PLN")
    public static final EnumC38865d f150385I1 = new EnumC38865d("PLN", 115);

    /* renamed from: J1 */
    @InterfaceC55851c("PYG")
    public static final EnumC38865d f150389J1 = new EnumC38865d("PYG", 116);

    /* renamed from: K1 */
    @InterfaceC55851c("QAR")
    public static final EnumC38865d f150393K1 = new EnumC38865d("QAR", 117);

    /* renamed from: L1 */
    @InterfaceC55851c("RON")
    public static final EnumC38865d f150397L1 = new EnumC38865d("RON", 118);

    /* renamed from: M1 */
    @InterfaceC55851c("RSD")
    public static final EnumC38865d f150401M1 = new EnumC38865d("RSD", 119);

    /* renamed from: N1 */
    @InterfaceC55851c("RUB")
    public static final EnumC38865d f150405N1 = new EnumC38865d("RUB", Constants.SWIPE_MIN_DISTANCE);

    /* renamed from: O1 */
    @InterfaceC55851c("RWF")
    public static final EnumC38865d f150409O1 = new EnumC38865d("RWF", 121);

    /* renamed from: P1 */
    @InterfaceC55851c("SAR")
    public static final EnumC38865d f150413P1 = new EnumC38865d("SAR", 122);

    /* renamed from: Q1 */
    @InterfaceC55851c("SBD")
    public static final EnumC38865d f150417Q1 = new EnumC38865d("SBD", 123);

    /* renamed from: R1 */
    @InterfaceC55851c("SCR")
    public static final EnumC38865d f150421R1 = new EnumC38865d("SCR", 124);

    /* renamed from: S1 */
    @InterfaceC55851c("SDG")
    public static final EnumC38865d f150425S1 = new EnumC38865d("SDG", TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION);

    /* renamed from: T1 */
    @InterfaceC55851c("SEK")
    public static final EnumC38865d f150429T1 = new EnumC38865d("SEK", WebSocketProtocol.PAYLOAD_SHORT);

    /* renamed from: U1 */
    @InterfaceC55851c("SGD")
    public static final EnumC38865d f150433U1 = new EnumC38865d("SGD", 127);

    /* renamed from: V1 */
    @InterfaceC55851c("SHP")
    public static final EnumC38865d f150437V1 = new EnumC38865d("SHP", 128);

    /* renamed from: W1 */
    @InterfaceC55851c("SLL")
    public static final EnumC38865d f150440W1 = new EnumC38865d("SLL", 129);

    /* renamed from: X1 */
    @InterfaceC55851c("SOS")
    public static final EnumC38865d f150443X1 = new EnumC38865d("SOS", 130);

    /* renamed from: Y1 */
    @InterfaceC55851c("SRD")
    public static final EnumC38865d f150446Y1 = new EnumC38865d("SRD", 131);

    /* renamed from: Z1 */
    @InterfaceC55851c("SSP")
    public static final EnumC38865d f150449Z1 = new EnumC38865d("SSP", 132);

    /* renamed from: a2 */
    @InterfaceC55851c("STD")
    public static final EnumC38865d f150451a2 = new EnumC38865d("STD", 133);

    /* renamed from: b2 */
    @InterfaceC55851c("SVC")
    public static final EnumC38865d f150453b2 = new EnumC38865d("SVC", 134);

    /* renamed from: c2 */
    @InterfaceC55851c("SYP")
    public static final EnumC38865d f150455c2 = new EnumC38865d("SYP", BuildConfig.VERSION_CODE);

    /* renamed from: d2 */
    @InterfaceC55851c("SZL")
    public static final EnumC38865d f150458d2 = new EnumC38865d("SZL", ModuleDescriptor.MODULE_VERSION);

    /* renamed from: e2 */
    @InterfaceC55851c("THB")
    public static final EnumC38865d f150461e2 = new EnumC38865d("THB", 137);

    /* renamed from: f2 */
    @InterfaceC55851c("TJS")
    public static final EnumC38865d f150464f2 = new EnumC38865d("TJS", 138);

    /* renamed from: g2 */
    @InterfaceC55851c("TMT")
    public static final EnumC38865d f150467g2 = new EnumC38865d("TMT", 139);

    /* renamed from: h2 */
    @InterfaceC55851c("TND")
    public static final EnumC38865d f150470h2 = new EnumC38865d("TND", 140);

    /* renamed from: i2 */
    @InterfaceC55851c("TOP")
    public static final EnumC38865d f150473i2 = new EnumC38865d("TOP", 141);

    /* renamed from: j2 */
    @InterfaceC55851c("TRY")
    public static final EnumC38865d f150476j2 = new EnumC38865d("TRY", 142);

    /* renamed from: k2 */
    @InterfaceC55851c("TTD")
    public static final EnumC38865d f150479k2 = new EnumC38865d("TTD", 143);

    /* renamed from: l2 */
    @InterfaceC55851c("TWD")
    public static final EnumC38865d f150482l2 = new EnumC38865d("TWD", 144);

    /* renamed from: m2 */
    @InterfaceC55851c("TZS")
    public static final EnumC38865d f150485m2 = new EnumC38865d("TZS", 145);

    /* renamed from: n2 */
    @InterfaceC55851c("UAH")
    public static final EnumC38865d f150488n2 = new EnumC38865d("UAH", 146);

    /* renamed from: o2 */
    @InterfaceC55851c("UGX")
    public static final EnumC38865d f150491o2 = new EnumC38865d("UGX", 147);

    /* renamed from: p2 */
    @InterfaceC55851c("USD")
    public static final EnumC38865d f150494p2 = new EnumC38865d("USD", 148);

    /* renamed from: q2 */
    @InterfaceC55851c("USN")
    public static final EnumC38865d f150497q2 = new EnumC38865d("USN", 149);

    /* renamed from: r2 */
    @InterfaceC55851c("UYI")
    public static final EnumC38865d f150500r2 = new EnumC38865d("UYI", 150);

    /* renamed from: s2 */
    @InterfaceC55851c("UYU")
    public static final EnumC38865d f150503s2 = new EnumC38865d("UYU", 151);

    /* renamed from: t2 */
    @InterfaceC55851c("UZS")
    public static final EnumC38865d f150506t2 = new EnumC38865d("UZS", 152);

    /* renamed from: u2 */
    @InterfaceC55851c("VEF")
    public static final EnumC38865d f150510u2 = new EnumC38865d("VEF", 153);

    /* renamed from: v2 */
    @InterfaceC55851c("VND")
    public static final EnumC38865d f150514v2 = new EnumC38865d("VND", 154);

    /* renamed from: w2 */
    @InterfaceC55851c("VUV")
    public static final EnumC38865d f150518w2 = new EnumC38865d("VUV", 155);

    /* renamed from: x2 */
    @InterfaceC55851c("WST")
    public static final EnumC38865d f150522x2 = new EnumC38865d("WST", 156);

    /* renamed from: y2 */
    @InterfaceC55851c("XAF")
    public static final EnumC38865d f150526y2 = new EnumC38865d("XAF", 157);

    /* renamed from: z2 */
    @InterfaceC55851c("XAG")
    public static final EnumC38865d f150530z2 = new EnumC38865d("XAG", 158);

    /* renamed from: A2 */
    @InterfaceC55851c("XAU")
    public static final EnumC38865d f150354A2 = new EnumC38865d("XAU", 159);

    /* renamed from: B2 */
    @InterfaceC55851c("XBA")
    public static final EnumC38865d f150358B2 = new EnumC38865d("XBA", 160);

    /* renamed from: C2 */
    @InterfaceC55851c("XBB")
    public static final EnumC38865d f150362C2 = new EnumC38865d("XBB", 161);

    /* renamed from: D2 */
    @InterfaceC55851c("XBC")
    public static final EnumC38865d f150366D2 = new EnumC38865d("XBC", 162);

    /* renamed from: E2 */
    @InterfaceC55851c("XBD")
    public static final EnumC38865d f150370E2 = new EnumC38865d("XBD", 163);

    /* renamed from: F2 */
    @InterfaceC55851c("XCD")
    public static final EnumC38865d f150374F2 = new EnumC38865d("XCD", 164);

    /* renamed from: G2 */
    @InterfaceC55851c("XDR")
    public static final EnumC38865d f150378G2 = new EnumC38865d("XDR", 165);

    /* renamed from: H2 */
    @InterfaceC55851c("XOF")
    public static final EnumC38865d f150382H2 = new EnumC38865d("XOF", 166);

    /* renamed from: I2 */
    @InterfaceC55851c("XPD")
    public static final EnumC38865d f150386I2 = new EnumC38865d("XPD", 167);

    /* renamed from: J2 */
    @InterfaceC55851c("XPF")
    public static final EnumC38865d f150390J2 = new EnumC38865d("XPF", DateTimeConstants.HOURS_PER_WEEK);

    /* renamed from: K2 */
    @InterfaceC55851c("XPT")
    public static final EnumC38865d f150394K2 = new EnumC38865d("XPT", 169);

    /* renamed from: L2 */
    @InterfaceC55851c("XSU")
    public static final EnumC38865d f150398L2 = new EnumC38865d("XSU", 170);

    /* renamed from: M2 */
    @InterfaceC55851c("XTS")
    public static final EnumC38865d f150402M2 = new EnumC38865d("XTS", 171);

    /* renamed from: N2 */
    @InterfaceC55851c("XUA")
    public static final EnumC38865d f150406N2 = new EnumC38865d("XUA", MapConstants.MAP_PADDING);

    /* renamed from: O2 */
    @InterfaceC55851c("XXX")
    public static final EnumC38865d f150410O2 = new EnumC38865d("XXX", 173);

    /* renamed from: P2 */
    @InterfaceC55851c("YER")
    public static final EnumC38865d f150414P2 = new EnumC38865d("YER", 174);

    /* renamed from: Q2 */
    @InterfaceC55851c("ZAR")
    public static final EnumC38865d f150418Q2 = new EnumC38865d("ZAR", 175);

    /* renamed from: R2 */
    @InterfaceC55851c("ZMW")
    public static final EnumC38865d f150422R2 = new EnumC38865d("ZMW", 176);

    /* renamed from: S2 */
    @InterfaceC55851c("ZWL")
    public static final EnumC38865d f150426S2 = new EnumC38865d("ZWL", 177);

    static {
        EnumC38865d[] enumC38865dArrM116125a = m116125a();
        f150430T2 = enumC38865dArrM116125a;
        f150434U2 = EnumEntriesKt.m123683a(enumC38865dArrM116125a);
    }

    public EnumC38865d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC38865d[] m116125a() {
        return new EnumC38865d[]{f150456d, f150459e, f150462f, f150465g, f150468h, f150471i, f150474j, f150477k, f150480l, f150483m, f150486n, f150489o, f150492p, f150495q, f150498r, f150501s, f150504t, f150507u, f150511v, f150515w, f150519x, f150523y, f150527z, f150351A, f150355B, f150359C, f150363D, f150367E, f150371F, f150375G, f150379H, f150383I, f150387J, f150391K, f150395L, f150399M, f150403N, f150407O, f150411P, f150415Q, f150419R, f150423S, f150427T, f150431U, f150435V, f150438W, f150441X, f150444Y, f150447Z, f150508u0, f150512v0, f150516w0, f150520x0, f150524y0, f150528z0, f150352A0, f150356B0, f150360C0, f150364D0, f150368E0, f150372F0, f150376G0, f150380H0, f150384I0, f150388J0, f150392K0, f150396L0, f150400M0, f150404N0, f150408O0, f150412P0, f150416Q0, f150420R0, f150424S0, f150428T0, f150432U0, f150436V0, f150439W0, f150442X0, f150445Y0, f150448Z0, f150450a1, f150452b1, f150454c1, f150457d1, f150460e1, f150463f1, f150466g1, f150469h1, f150472i1, f150475j1, f150478k1, f150481l1, f150484m1, f150487n1, f150490o1, f150493p1, f150496q1, f150499r1, f150502s1, f150505t1, f150509u1, f150513v1, f150517w1, f150521x1, f150525y1, f150529z1, f150353A1, f150357B1, f150361C1, f150365D1, f150369E1, f150373F1, f150377G1, f150381H1, f150385I1, f150389J1, f150393K1, f150397L1, f150401M1, f150405N1, f150409O1, f150413P1, f150417Q1, f150421R1, f150425S1, f150429T1, f150433U1, f150437V1, f150440W1, f150443X1, f150446Y1, f150449Z1, f150451a2, f150453b2, f150455c2, f150458d2, f150461e2, f150464f2, f150467g2, f150470h2, f150473i2, f150476j2, f150479k2, f150482l2, f150485m2, f150488n2, f150491o2, f150494p2, f150497q2, f150500r2, f150503s2, f150506t2, f150510u2, f150514v2, f150518w2, f150522x2, f150526y2, f150530z2, f150354A2, f150358B2, f150362C2, f150366D2, f150370E2, f150374F2, f150378G2, f150382H2, f150386I2, f150390J2, f150394K2, f150398L2, f150402M2, f150406N2, f150410O2, f150414P2, f150418Q2, f150422R2, f150426S2};
    }

    public static EnumC38865d valueOf(String str) {
        return (EnumC38865d) Enum.valueOf(EnumC38865d.class, str);
    }

    public static EnumC38865d[] values() {
        return (EnumC38865d[]) f150430T2.clone();
    }
}
