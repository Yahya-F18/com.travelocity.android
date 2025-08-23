package i81;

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
@Metadata(m122959d1 = {"\u0000\r\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0003\bµ\u0001\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bKj\u0002\bLj\u0002\bMj\u0002\bNj\u0002\bOj\u0002\bPj\u0002\bQj\u0002\bRj\u0002\bSj\u0002\bTj\u0002\bUj\u0002\bVj\u0002\bWj\u0002\bXj\u0002\bYj\u0002\bZj\u0002\b[j\u0002\b\\j\u0002\b]j\u0002\b^j\u0002\b_j\u0002\b`j\u0002\baj\u0002\bbj\u0002\bcj\u0002\bdj\u0002\bej\u0002\bfj\u0002\bgj\u0002\bhj\u0002\bij\u0002\bjj\u0002\bkj\u0002\blj\u0002\bmj\u0002\bnj\u0002\boj\u0002\bpj\u0002\bqj\u0002\brj\u0002\bsj\u0002\btj\u0002\buj\u0002\bvj\u0002\bwj\u0002\bxj\u0002\byj\u0002\bzj\u0002\b{j\u0002\b|j\u0002\b}j\u0002\b~j\u0002\b\u007fj\u0003\b\u0080\u0001j\u0003\b\u0081\u0001j\u0003\b\u0082\u0001j\u0003\b\u0083\u0001j\u0003\b\u0084\u0001j\u0003\b\u0085\u0001j\u0003\b\u0086\u0001j\u0003\b\u0087\u0001j\u0003\b\u0088\u0001j\u0003\b\u0089\u0001j\u0003\b\u008a\u0001j\u0003\b\u008b\u0001j\u0003\b\u008c\u0001j\u0003\b\u008d\u0001j\u0003\b\u008e\u0001j\u0003\b\u008f\u0001j\u0003\b\u0090\u0001j\u0003\b\u0091\u0001j\u0003\b\u0092\u0001j\u0003\b\u0093\u0001j\u0003\b\u0094\u0001j\u0003\b\u0095\u0001j\u0003\b\u0096\u0001j\u0003\b\u0097\u0001j\u0003\b\u0098\u0001j\u0003\b\u0099\u0001j\u0003\b\u009a\u0001j\u0003\b\u009b\u0001j\u0003\b\u009c\u0001j\u0003\b\u009d\u0001j\u0003\b\u009e\u0001j\u0003\b\u009f\u0001j\u0003\b \u0001j\u0003\b¡\u0001j\u0003\b¢\u0001j\u0003\b£\u0001j\u0003\b¤\u0001j\u0003\b¥\u0001j\u0003\b¦\u0001j\u0003\b§\u0001j\u0003\b¨\u0001j\u0003\b©\u0001j\u0003\bª\u0001j\u0003\b«\u0001j\u0003\b¬\u0001j\u0003\b\u00ad\u0001j\u0003\b®\u0001j\u0003\b¯\u0001j\u0003\b°\u0001j\u0003\b±\u0001j\u0003\b²\u0001j\u0003\b³\u0001j\u0003\b´\u0001j\u0003\bµ\u0001¨\u0006¶\u0001"}, m122960d2 = {"Li81/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "w", "x", "y", "z", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "u0", "v0", "w0", "x0", "y0", "z0", "A0", "B0", "C0", "D0", "E0", "F0", "G0", "H0", "I0", "J0", "K0", "L0", "M0", "N0", "O0", "P0", "Q0", "R0", "S0", "T0", "U0", "V0", "W0", "X0", "Y0", "Z0", "a1", "b1", "c1", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_PICK_UP_DATE_FORMAT_2, "e1", "f1", "g1", "h1", "i1", "j1", "k1", "l1", "m1", "n1", "o1", "p1", "q1", "r1", "s1", "t1", "u1", "v1", "w1", "x1", "y1", "z1", "A1", "B1", "C1", "D1", "E1", "F1", "G1", "H1", "I1", "J1", "K1", "L1", "M1", "N1", "O1", "P1", "Q1", "R1", "S1", "T1", "U1", "V1", "W1", "X1", "Y1", "Z1", "a2", "b2", "c2", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_DROP_OFF_DATE_FORMAT_2, "e2", "f2", "g2", "h2", "i2", "j2", "k2", "l2", "m2", "n2", "o2", "p2", "q2", "r2", "s2", "t2", "u2", "v2", "w2", "x2", "y2", "z2", "A2", "B2", "C2", "D2", "E2", "F2", "G2", "H2", "I2", "J2", "K2", "L2", "M2", "N2", "O2", "P2", "Q2", "R2", "S2", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: i81.d */
/* loaded from: classes16.dex */
public final class EnumC33835d {

    /* renamed from: T2 */
    public static final /* synthetic */ EnumC33835d[] f127993T2;

    /* renamed from: U2 */
    public static final /* synthetic */ EnumEntries f127997U2;

    /* renamed from: d */
    @InterfaceC55851c("AED")
    public static final EnumC33835d f128019d = new EnumC33835d("AED", 0);

    /* renamed from: e */
    @InterfaceC55851c("AFN")
    public static final EnumC33835d f128022e = new EnumC33835d("AFN", 1);

    /* renamed from: f */
    @InterfaceC55851c("ALL")
    public static final EnumC33835d f128025f = new EnumC33835d("ALL", 2);

    /* renamed from: g */
    @InterfaceC55851c("AMD")
    public static final EnumC33835d f128028g = new EnumC33835d("AMD", 3);

    /* renamed from: h */
    @InterfaceC55851c("ANG")
    public static final EnumC33835d f128031h = new EnumC33835d("ANG", 4);

    /* renamed from: i */
    @InterfaceC55851c("AOA")
    public static final EnumC33835d f128034i = new EnumC33835d("AOA", 5);

    /* renamed from: j */
    @InterfaceC55851c("ARS")
    public static final EnumC33835d f128037j = new EnumC33835d("ARS", 6);

    /* renamed from: k */
    @InterfaceC55851c("AUD")
    public static final EnumC33835d f128040k = new EnumC33835d("AUD", 7);

    /* renamed from: l */
    @InterfaceC55851c("AWG")
    public static final EnumC33835d f128043l = new EnumC33835d("AWG", 8);

    /* renamed from: m */
    @InterfaceC55851c("AZN")
    public static final EnumC33835d f128046m = new EnumC33835d("AZN", 9);

    /* renamed from: n */
    @InterfaceC55851c("BAM")
    public static final EnumC33835d f128049n = new EnumC33835d("BAM", 10);

    /* renamed from: o */
    @InterfaceC55851c("BBD")
    public static final EnumC33835d f128052o = new EnumC33835d("BBD", 11);

    /* renamed from: p */
    @InterfaceC55851c("BDT")
    public static final EnumC33835d f128055p = new EnumC33835d("BDT", 12);

    /* renamed from: q */
    @InterfaceC55851c("BGN")
    public static final EnumC33835d f128058q = new EnumC33835d("BGN", 13);

    /* renamed from: r */
    @InterfaceC55851c("BHD")
    public static final EnumC33835d f128061r = new EnumC33835d("BHD", 14);

    /* renamed from: s */
    @InterfaceC55851c("BIF")
    public static final EnumC33835d f128064s = new EnumC33835d("BIF", 15);

    /* renamed from: t */
    @InterfaceC55851c("BMD")
    public static final EnumC33835d f128067t = new EnumC33835d("BMD", 16);

    /* renamed from: u */
    @InterfaceC55851c("BND")
    public static final EnumC33835d f128070u = new EnumC33835d("BND", 17);

    /* renamed from: v */
    @InterfaceC55851c("BOB")
    public static final EnumC33835d f128074v = new EnumC33835d("BOB", 18);

    /* renamed from: w */
    @InterfaceC55851c("BOV")
    public static final EnumC33835d f128078w = new EnumC33835d("BOV", 19);

    /* renamed from: x */
    @InterfaceC55851c("BRL")
    public static final EnumC33835d f128082x = new EnumC33835d("BRL", 20);

    /* renamed from: y */
    @InterfaceC55851c("BSD")
    public static final EnumC33835d f128086y = new EnumC33835d("BSD", 21);

    /* renamed from: z */
    @InterfaceC55851c("BTN")
    public static final EnumC33835d f128090z = new EnumC33835d("BTN", 22);

    /* renamed from: A */
    @InterfaceC55851c("BWP")
    public static final EnumC33835d f127914A = new EnumC33835d("BWP", 23);

    /* renamed from: B */
    @InterfaceC55851c("BYR")
    public static final EnumC33835d f127918B = new EnumC33835d("BYR", 24);

    /* renamed from: C */
    @InterfaceC55851c("BZD")
    public static final EnumC33835d f127922C = new EnumC33835d("BZD", 25);

    /* renamed from: D */
    @InterfaceC55851c("CAD")
    public static final EnumC33835d f127926D = new EnumC33835d("CAD", 26);

    /* renamed from: E */
    @InterfaceC55851c("CDF")
    public static final EnumC33835d f127930E = new EnumC33835d("CDF", 27);

    /* renamed from: F */
    @InterfaceC55851c("CHE")
    public static final EnumC33835d f127934F = new EnumC33835d("CHE", 28);

    /* renamed from: G */
    @InterfaceC55851c("CHF")
    public static final EnumC33835d f127938G = new EnumC33835d("CHF", 29);

    /* renamed from: H */
    @InterfaceC55851c("CHW")
    public static final EnumC33835d f127942H = new EnumC33835d("CHW", 30);

    /* renamed from: I */
    @InterfaceC55851c("CLF")
    public static final EnumC33835d f127946I = new EnumC33835d("CLF", 31);

    /* renamed from: J */
    @InterfaceC55851c("CLP")
    public static final EnumC33835d f127950J = new EnumC33835d("CLP", 32);

    /* renamed from: K */
    @InterfaceC55851c("CNY")
    public static final EnumC33835d f127954K = new EnumC33835d("CNY", 33);

    /* renamed from: L */
    @InterfaceC55851c("COP")
    public static final EnumC33835d f127958L = new EnumC33835d("COP", 34);

    /* renamed from: M */
    @InterfaceC55851c("COU")
    public static final EnumC33835d f127962M = new EnumC33835d("COU", 35);

    /* renamed from: N */
    @InterfaceC55851c("CRC")
    public static final EnumC33835d f127966N = new EnumC33835d("CRC", 36);

    /* renamed from: O */
    @InterfaceC55851c("CUC")
    public static final EnumC33835d f127970O = new EnumC33835d("CUC", 37);

    /* renamed from: P */
    @InterfaceC55851c("CUP")
    public static final EnumC33835d f127974P = new EnumC33835d("CUP", 38);

    /* renamed from: Q */
    @InterfaceC55851c("CVE")
    public static final EnumC33835d f127978Q = new EnumC33835d("CVE", 39);

    /* renamed from: R */
    @InterfaceC55851c("CZK")
    public static final EnumC33835d f127982R = new EnumC33835d("CZK", 40);

    /* renamed from: S */
    @InterfaceC55851c("DJF")
    public static final EnumC33835d f127986S = new EnumC33835d("DJF", 41);

    /* renamed from: T */
    @InterfaceC55851c("DKK")
    public static final EnumC33835d f127990T = new EnumC33835d("DKK", 42);

    /* renamed from: U */
    @InterfaceC55851c("DOP")
    public static final EnumC33835d f127994U = new EnumC33835d("DOP", 43);

    /* renamed from: V */
    @InterfaceC55851c("DZD")
    public static final EnumC33835d f127998V = new EnumC33835d("DZD", 44);

    /* renamed from: W */
    @InterfaceC55851c("EGP")
    public static final EnumC33835d f128001W = new EnumC33835d("EGP", 45);

    /* renamed from: X */
    @InterfaceC55851c("ERN")
    public static final EnumC33835d f128004X = new EnumC33835d("ERN", 46);

    /* renamed from: Y */
    @InterfaceC55851c("ETB")
    public static final EnumC33835d f128007Y = new EnumC33835d("ETB", 47);

    /* renamed from: Z */
    @InterfaceC55851c("EUR")
    public static final EnumC33835d f128010Z = new EnumC33835d("EUR", 48);

    /* renamed from: u0 */
    @InterfaceC55851c("FJD")
    public static final EnumC33835d f128071u0 = new EnumC33835d("FJD", 49);

    /* renamed from: v0 */
    @InterfaceC55851c("FKP")
    public static final EnumC33835d f128075v0 = new EnumC33835d("FKP", 50);

    /* renamed from: w0 */
    @InterfaceC55851c("GBP")
    public static final EnumC33835d f128079w0 = new EnumC33835d("GBP", 51);

    /* renamed from: x0 */
    @InterfaceC55851c("GEL")
    public static final EnumC33835d f128083x0 = new EnumC33835d("GEL", 52);

    /* renamed from: y0 */
    @InterfaceC55851c("GHS")
    public static final EnumC33835d f128087y0 = new EnumC33835d("GHS", 53);

    /* renamed from: z0 */
    @InterfaceC55851c("GIP")
    public static final EnumC33835d f128091z0 = new EnumC33835d("GIP", 54);

    /* renamed from: A0 */
    @InterfaceC55851c("GMD")
    public static final EnumC33835d f127915A0 = new EnumC33835d("GMD", 55);

    /* renamed from: B0 */
    @InterfaceC55851c("GNF")
    public static final EnumC33835d f127919B0 = new EnumC33835d("GNF", 56);

    /* renamed from: C0 */
    @InterfaceC55851c("GTQ")
    public static final EnumC33835d f127923C0 = new EnumC33835d("GTQ", 57);

    /* renamed from: D0 */
    @InterfaceC55851c("GYD")
    public static final EnumC33835d f127927D0 = new EnumC33835d("GYD", 58);

    /* renamed from: E0 */
    @InterfaceC55851c("HKD")
    public static final EnumC33835d f127931E0 = new EnumC33835d("HKD", 59);

    /* renamed from: F0 */
    @InterfaceC55851c("HNL")
    public static final EnumC33835d f127935F0 = new EnumC33835d("HNL", 60);

    /* renamed from: G0 */
    @InterfaceC55851c("HRK")
    public static final EnumC33835d f127939G0 = new EnumC33835d("HRK", 61);

    /* renamed from: H0 */
    @InterfaceC55851c("HTG")
    public static final EnumC33835d f127943H0 = new EnumC33835d("HTG", 62);

    /* renamed from: I0 */
    @InterfaceC55851c("HUF")
    public static final EnumC33835d f127947I0 = new EnumC33835d("HUF", 63);

    /* renamed from: J0 */
    @InterfaceC55851c("IDR")
    public static final EnumC33835d f127951J0 = new EnumC33835d("IDR", 64);

    /* renamed from: K0 */
    @InterfaceC55851c("ILS")
    public static final EnumC33835d f127955K0 = new EnumC33835d("ILS", 65);

    /* renamed from: L0 */
    @InterfaceC55851c("INR")
    public static final EnumC33835d f127959L0 = new EnumC33835d("INR", 66);

    /* renamed from: M0 */
    @InterfaceC55851c("IQD")
    public static final EnumC33835d f127963M0 = new EnumC33835d("IQD", 67);

    /* renamed from: N0 */
    @InterfaceC55851c("IRR")
    public static final EnumC33835d f127967N0 = new EnumC33835d("IRR", 68);

    /* renamed from: O0 */
    @InterfaceC55851c("ISK")
    public static final EnumC33835d f127971O0 = new EnumC33835d("ISK", 69);

    /* renamed from: P0 */
    @InterfaceC55851c("JMD")
    public static final EnumC33835d f127975P0 = new EnumC33835d("JMD", 70);

    /* renamed from: Q0 */
    @InterfaceC55851c("JOD")
    public static final EnumC33835d f127979Q0 = new EnumC33835d("JOD", 71);

    /* renamed from: R0 */
    @InterfaceC55851c("JPY")
    public static final EnumC33835d f127983R0 = new EnumC33835d("JPY", 72);

    /* renamed from: S0 */
    @InterfaceC55851c("KES")
    public static final EnumC33835d f127987S0 = new EnumC33835d("KES", 73);

    /* renamed from: T0 */
    @InterfaceC55851c("KGS")
    public static final EnumC33835d f127991T0 = new EnumC33835d("KGS", 74);

    /* renamed from: U0 */
    @InterfaceC55851c("KHR")
    public static final EnumC33835d f127995U0 = new EnumC33835d("KHR", 75);

    /* renamed from: V0 */
    @InterfaceC55851c("KMF")
    public static final EnumC33835d f127999V0 = new EnumC33835d("KMF", 76);

    /* renamed from: W0 */
    @InterfaceC55851c("KPW")
    public static final EnumC33835d f128002W0 = new EnumC33835d("KPW", 77);

    /* renamed from: X0 */
    @InterfaceC55851c("KRW")
    public static final EnumC33835d f128005X0 = new EnumC33835d("KRW", 78);

    /* renamed from: Y0 */
    @InterfaceC55851c("KWD")
    public static final EnumC33835d f128008Y0 = new EnumC33835d("KWD", 79);

    /* renamed from: Z0 */
    @InterfaceC55851c("KYD")
    public static final EnumC33835d f128011Z0 = new EnumC33835d("KYD", 80);

    /* renamed from: a1 */
    @InterfaceC55851c("KZT")
    public static final EnumC33835d f128013a1 = new EnumC33835d("KZT", 81);

    /* renamed from: b1 */
    @InterfaceC55851c("LAK")
    public static final EnumC33835d f128015b1 = new EnumC33835d("LAK", 82);

    /* renamed from: c1 */
    @InterfaceC55851c("LBP")
    public static final EnumC33835d f128017c1 = new EnumC33835d("LBP", 83);

    /* renamed from: d1 */
    @InterfaceC55851c("LKR")
    public static final EnumC33835d f128020d1 = new EnumC33835d("LKR", 84);

    /* renamed from: e1 */
    @InterfaceC55851c("LRD")
    public static final EnumC33835d f128023e1 = new EnumC33835d("LRD", 85);

    /* renamed from: f1 */
    @InterfaceC55851c("LSL")
    public static final EnumC33835d f128026f1 = new EnumC33835d("LSL", 86);

    /* renamed from: g1 */
    @InterfaceC55851c("LYD")
    public static final EnumC33835d f128029g1 = new EnumC33835d("LYD", 87);

    /* renamed from: h1 */
    @InterfaceC55851c("MAD")
    public static final EnumC33835d f128032h1 = new EnumC33835d("MAD", 88);

    /* renamed from: i1 */
    @InterfaceC55851c("MDL")
    public static final EnumC33835d f128035i1 = new EnumC33835d("MDL", 89);

    /* renamed from: j1 */
    @InterfaceC55851c("MGA")
    public static final EnumC33835d f128038j1 = new EnumC33835d("MGA", 90);

    /* renamed from: k1 */
    @InterfaceC55851c("MKD")
    public static final EnumC33835d f128041k1 = new EnumC33835d("MKD", 91);

    /* renamed from: l1 */
    @InterfaceC55851c("MMK")
    public static final EnumC33835d f128044l1 = new EnumC33835d("MMK", 92);

    /* renamed from: m1 */
    @InterfaceC55851c("MNT")
    public static final EnumC33835d f128047m1 = new EnumC33835d("MNT", 93);

    /* renamed from: n1 */
    @InterfaceC55851c("MOP")
    public static final EnumC33835d f128050n1 = new EnumC33835d("MOP", 94);

    /* renamed from: o1 */
    @InterfaceC55851c("MRO")
    public static final EnumC33835d f128053o1 = new EnumC33835d("MRO", 95);

    /* renamed from: p1 */
    @InterfaceC55851c("MUR")
    public static final EnumC33835d f128056p1 = new EnumC33835d("MUR", 96);

    /* renamed from: q1 */
    @InterfaceC55851c("MVR")
    public static final EnumC33835d f128059q1 = new EnumC33835d("MVR", 97);

    /* renamed from: r1 */
    @InterfaceC55851c("MWK")
    public static final EnumC33835d f128062r1 = new EnumC33835d("MWK", 98);

    /* renamed from: s1 */
    @InterfaceC55851c("MXN")
    public static final EnumC33835d f128065s1 = new EnumC33835d("MXN", 99);

    /* renamed from: t1 */
    @InterfaceC55851c("MXV")
    public static final EnumC33835d f128068t1 = new EnumC33835d("MXV", 100);

    /* renamed from: u1 */
    @InterfaceC55851c("MYR")
    public static final EnumC33835d f128072u1 = new EnumC33835d("MYR", 101);

    /* renamed from: v1 */
    @InterfaceC55851c("MZN")
    public static final EnumC33835d f128076v1 = new EnumC33835d("MZN", 102);

    /* renamed from: w1 */
    @InterfaceC55851c("NAD")
    public static final EnumC33835d f128080w1 = new EnumC33835d("NAD", 103);

    /* renamed from: x1 */
    @InterfaceC55851c("NGN")
    public static final EnumC33835d f128084x1 = new EnumC33835d("NGN", 104);

    /* renamed from: y1 */
    @InterfaceC55851c("NIO")
    public static final EnumC33835d f128088y1 = new EnumC33835d("NIO", 105);

    /* renamed from: z1 */
    @InterfaceC55851c("NOK")
    public static final EnumC33835d f128092z1 = new EnumC33835d("NOK", 106);

    /* renamed from: A1 */
    @InterfaceC55851c("NPR")
    public static final EnumC33835d f127916A1 = new EnumC33835d("NPR", 107);

    /* renamed from: B1 */
    @InterfaceC55851c("NZD")
    public static final EnumC33835d f127920B1 = new EnumC33835d("NZD", 108);

    /* renamed from: C1 */
    @InterfaceC55851c("OMR")
    public static final EnumC33835d f127924C1 = new EnumC33835d("OMR", 109);

    /* renamed from: D1 */
    @InterfaceC55851c("PAB")
    public static final EnumC33835d f127928D1 = new EnumC33835d("PAB", 110);

    /* renamed from: E1 */
    @InterfaceC55851c("PEN")
    public static final EnumC33835d f127932E1 = new EnumC33835d("PEN", OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED);

    /* renamed from: F1 */
    @InterfaceC55851c("PGK")
    public static final EnumC33835d f127936F1 = new EnumC33835d("PGK", 112);

    /* renamed from: G1 */
    @InterfaceC55851c("PHP")
    public static final EnumC33835d f127940G1 = new EnumC33835d("PHP", 113);

    /* renamed from: H1 */
    @InterfaceC55851c("PKR")
    public static final EnumC33835d f127944H1 = new EnumC33835d("PKR", 114);

    /* renamed from: I1 */
    @InterfaceC55851c("PLN")
    public static final EnumC33835d f127948I1 = new EnumC33835d("PLN", 115);

    /* renamed from: J1 */
    @InterfaceC55851c("PYG")
    public static final EnumC33835d f127952J1 = new EnumC33835d("PYG", 116);

    /* renamed from: K1 */
    @InterfaceC55851c("QAR")
    public static final EnumC33835d f127956K1 = new EnumC33835d("QAR", 117);

    /* renamed from: L1 */
    @InterfaceC55851c("RON")
    public static final EnumC33835d f127960L1 = new EnumC33835d("RON", 118);

    /* renamed from: M1 */
    @InterfaceC55851c("RSD")
    public static final EnumC33835d f127964M1 = new EnumC33835d("RSD", 119);

    /* renamed from: N1 */
    @InterfaceC55851c("RUB")
    public static final EnumC33835d f127968N1 = new EnumC33835d("RUB", Constants.SWIPE_MIN_DISTANCE);

    /* renamed from: O1 */
    @InterfaceC55851c("RWF")
    public static final EnumC33835d f127972O1 = new EnumC33835d("RWF", 121);

    /* renamed from: P1 */
    @InterfaceC55851c("SAR")
    public static final EnumC33835d f127976P1 = new EnumC33835d("SAR", 122);

    /* renamed from: Q1 */
    @InterfaceC55851c("SBD")
    public static final EnumC33835d f127980Q1 = new EnumC33835d("SBD", 123);

    /* renamed from: R1 */
    @InterfaceC55851c("SCR")
    public static final EnumC33835d f127984R1 = new EnumC33835d("SCR", 124);

    /* renamed from: S1 */
    @InterfaceC55851c("SDG")
    public static final EnumC33835d f127988S1 = new EnumC33835d("SDG", TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION);

    /* renamed from: T1 */
    @InterfaceC55851c("SEK")
    public static final EnumC33835d f127992T1 = new EnumC33835d("SEK", WebSocketProtocol.PAYLOAD_SHORT);

    /* renamed from: U1 */
    @InterfaceC55851c("SGD")
    public static final EnumC33835d f127996U1 = new EnumC33835d("SGD", 127);

    /* renamed from: V1 */
    @InterfaceC55851c("SHP")
    public static final EnumC33835d f128000V1 = new EnumC33835d("SHP", 128);

    /* renamed from: W1 */
    @InterfaceC55851c("SLL")
    public static final EnumC33835d f128003W1 = new EnumC33835d("SLL", 129);

    /* renamed from: X1 */
    @InterfaceC55851c("SOS")
    public static final EnumC33835d f128006X1 = new EnumC33835d("SOS", 130);

    /* renamed from: Y1 */
    @InterfaceC55851c("SRD")
    public static final EnumC33835d f128009Y1 = new EnumC33835d("SRD", 131);

    /* renamed from: Z1 */
    @InterfaceC55851c("SSP")
    public static final EnumC33835d f128012Z1 = new EnumC33835d("SSP", 132);

    /* renamed from: a2 */
    @InterfaceC55851c("STD")
    public static final EnumC33835d f128014a2 = new EnumC33835d("STD", 133);

    /* renamed from: b2 */
    @InterfaceC55851c("SVC")
    public static final EnumC33835d f128016b2 = new EnumC33835d("SVC", 134);

    /* renamed from: c2 */
    @InterfaceC55851c("SYP")
    public static final EnumC33835d f128018c2 = new EnumC33835d("SYP", BuildConfig.VERSION_CODE);

    /* renamed from: d2 */
    @InterfaceC55851c("SZL")
    public static final EnumC33835d f128021d2 = new EnumC33835d("SZL", ModuleDescriptor.MODULE_VERSION);

    /* renamed from: e2 */
    @InterfaceC55851c("THB")
    public static final EnumC33835d f128024e2 = new EnumC33835d("THB", 137);

    /* renamed from: f2 */
    @InterfaceC55851c("TJS")
    public static final EnumC33835d f128027f2 = new EnumC33835d("TJS", 138);

    /* renamed from: g2 */
    @InterfaceC55851c("TMT")
    public static final EnumC33835d f128030g2 = new EnumC33835d("TMT", 139);

    /* renamed from: h2 */
    @InterfaceC55851c("TND")
    public static final EnumC33835d f128033h2 = new EnumC33835d("TND", 140);

    /* renamed from: i2 */
    @InterfaceC55851c("TOP")
    public static final EnumC33835d f128036i2 = new EnumC33835d("TOP", 141);

    /* renamed from: j2 */
    @InterfaceC55851c("TRY")
    public static final EnumC33835d f128039j2 = new EnumC33835d("TRY", 142);

    /* renamed from: k2 */
    @InterfaceC55851c("TTD")
    public static final EnumC33835d f128042k2 = new EnumC33835d("TTD", 143);

    /* renamed from: l2 */
    @InterfaceC55851c("TWD")
    public static final EnumC33835d f128045l2 = new EnumC33835d("TWD", 144);

    /* renamed from: m2 */
    @InterfaceC55851c("TZS")
    public static final EnumC33835d f128048m2 = new EnumC33835d("TZS", 145);

    /* renamed from: n2 */
    @InterfaceC55851c("UAH")
    public static final EnumC33835d f128051n2 = new EnumC33835d("UAH", 146);

    /* renamed from: o2 */
    @InterfaceC55851c("UGX")
    public static final EnumC33835d f128054o2 = new EnumC33835d("UGX", 147);

    /* renamed from: p2 */
    @InterfaceC55851c("USD")
    public static final EnumC33835d f128057p2 = new EnumC33835d("USD", 148);

    /* renamed from: q2 */
    @InterfaceC55851c("USN")
    public static final EnumC33835d f128060q2 = new EnumC33835d("USN", 149);

    /* renamed from: r2 */
    @InterfaceC55851c("UYI")
    public static final EnumC33835d f128063r2 = new EnumC33835d("UYI", 150);

    /* renamed from: s2 */
    @InterfaceC55851c("UYU")
    public static final EnumC33835d f128066s2 = new EnumC33835d("UYU", 151);

    /* renamed from: t2 */
    @InterfaceC55851c("UZS")
    public static final EnumC33835d f128069t2 = new EnumC33835d("UZS", 152);

    /* renamed from: u2 */
    @InterfaceC55851c("VEF")
    public static final EnumC33835d f128073u2 = new EnumC33835d("VEF", 153);

    /* renamed from: v2 */
    @InterfaceC55851c("VND")
    public static final EnumC33835d f128077v2 = new EnumC33835d("VND", 154);

    /* renamed from: w2 */
    @InterfaceC55851c("VUV")
    public static final EnumC33835d f128081w2 = new EnumC33835d("VUV", 155);

    /* renamed from: x2 */
    @InterfaceC55851c("WST")
    public static final EnumC33835d f128085x2 = new EnumC33835d("WST", 156);

    /* renamed from: y2 */
    @InterfaceC55851c("XAF")
    public static final EnumC33835d f128089y2 = new EnumC33835d("XAF", 157);

    /* renamed from: z2 */
    @InterfaceC55851c("XAG")
    public static final EnumC33835d f128093z2 = new EnumC33835d("XAG", 158);

    /* renamed from: A2 */
    @InterfaceC55851c("XAU")
    public static final EnumC33835d f127917A2 = new EnumC33835d("XAU", 159);

    /* renamed from: B2 */
    @InterfaceC55851c("XBA")
    public static final EnumC33835d f127921B2 = new EnumC33835d("XBA", 160);

    /* renamed from: C2 */
    @InterfaceC55851c("XBB")
    public static final EnumC33835d f127925C2 = new EnumC33835d("XBB", 161);

    /* renamed from: D2 */
    @InterfaceC55851c("XBC")
    public static final EnumC33835d f127929D2 = new EnumC33835d("XBC", 162);

    /* renamed from: E2 */
    @InterfaceC55851c("XBD")
    public static final EnumC33835d f127933E2 = new EnumC33835d("XBD", 163);

    /* renamed from: F2 */
    @InterfaceC55851c("XCD")
    public static final EnumC33835d f127937F2 = new EnumC33835d("XCD", 164);

    /* renamed from: G2 */
    @InterfaceC55851c("XDR")
    public static final EnumC33835d f127941G2 = new EnumC33835d("XDR", 165);

    /* renamed from: H2 */
    @InterfaceC55851c("XOF")
    public static final EnumC33835d f127945H2 = new EnumC33835d("XOF", 166);

    /* renamed from: I2 */
    @InterfaceC55851c("XPD")
    public static final EnumC33835d f127949I2 = new EnumC33835d("XPD", 167);

    /* renamed from: J2 */
    @InterfaceC55851c("XPF")
    public static final EnumC33835d f127953J2 = new EnumC33835d("XPF", DateTimeConstants.HOURS_PER_WEEK);

    /* renamed from: K2 */
    @InterfaceC55851c("XPT")
    public static final EnumC33835d f127957K2 = new EnumC33835d("XPT", 169);

    /* renamed from: L2 */
    @InterfaceC55851c("XSU")
    public static final EnumC33835d f127961L2 = new EnumC33835d("XSU", 170);

    /* renamed from: M2 */
    @InterfaceC55851c("XTS")
    public static final EnumC33835d f127965M2 = new EnumC33835d("XTS", 171);

    /* renamed from: N2 */
    @InterfaceC55851c("XUA")
    public static final EnumC33835d f127969N2 = new EnumC33835d("XUA", MapConstants.MAP_PADDING);

    /* renamed from: O2 */
    @InterfaceC55851c("XXX")
    public static final EnumC33835d f127973O2 = new EnumC33835d("XXX", 173);

    /* renamed from: P2 */
    @InterfaceC55851c("YER")
    public static final EnumC33835d f127977P2 = new EnumC33835d("YER", 174);

    /* renamed from: Q2 */
    @InterfaceC55851c("ZAR")
    public static final EnumC33835d f127981Q2 = new EnumC33835d("ZAR", 175);

    /* renamed from: R2 */
    @InterfaceC55851c("ZMW")
    public static final EnumC33835d f127985R2 = new EnumC33835d("ZMW", 176);

    /* renamed from: S2 */
    @InterfaceC55851c("ZWL")
    public static final EnumC33835d f127989S2 = new EnumC33835d("ZWL", 177);

    static {
        EnumC33835d[] enumC33835dArrM100590a = m100590a();
        f127993T2 = enumC33835dArrM100590a;
        f127997U2 = EnumEntriesKt.m123683a(enumC33835dArrM100590a);
    }

    public EnumC33835d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC33835d[] m100590a() {
        return new EnumC33835d[]{f128019d, f128022e, f128025f, f128028g, f128031h, f128034i, f128037j, f128040k, f128043l, f128046m, f128049n, f128052o, f128055p, f128058q, f128061r, f128064s, f128067t, f128070u, f128074v, f128078w, f128082x, f128086y, f128090z, f127914A, f127918B, f127922C, f127926D, f127930E, f127934F, f127938G, f127942H, f127946I, f127950J, f127954K, f127958L, f127962M, f127966N, f127970O, f127974P, f127978Q, f127982R, f127986S, f127990T, f127994U, f127998V, f128001W, f128004X, f128007Y, f128010Z, f128071u0, f128075v0, f128079w0, f128083x0, f128087y0, f128091z0, f127915A0, f127919B0, f127923C0, f127927D0, f127931E0, f127935F0, f127939G0, f127943H0, f127947I0, f127951J0, f127955K0, f127959L0, f127963M0, f127967N0, f127971O0, f127975P0, f127979Q0, f127983R0, f127987S0, f127991T0, f127995U0, f127999V0, f128002W0, f128005X0, f128008Y0, f128011Z0, f128013a1, f128015b1, f128017c1, f128020d1, f128023e1, f128026f1, f128029g1, f128032h1, f128035i1, f128038j1, f128041k1, f128044l1, f128047m1, f128050n1, f128053o1, f128056p1, f128059q1, f128062r1, f128065s1, f128068t1, f128072u1, f128076v1, f128080w1, f128084x1, f128088y1, f128092z1, f127916A1, f127920B1, f127924C1, f127928D1, f127932E1, f127936F1, f127940G1, f127944H1, f127948I1, f127952J1, f127956K1, f127960L1, f127964M1, f127968N1, f127972O1, f127976P1, f127980Q1, f127984R1, f127988S1, f127992T1, f127996U1, f128000V1, f128003W1, f128006X1, f128009Y1, f128012Z1, f128014a2, f128016b2, f128018c2, f128021d2, f128024e2, f128027f2, f128030g2, f128033h2, f128036i2, f128039j2, f128042k2, f128045l2, f128048m2, f128051n2, f128054o2, f128057p2, f128060q2, f128063r2, f128066s2, f128069t2, f128073u2, f128077v2, f128081w2, f128085x2, f128089y2, f128093z2, f127917A2, f127921B2, f127925C2, f127929D2, f127933E2, f127937F2, f127941G2, f127945H2, f127949I2, f127953J2, f127957K2, f127961L2, f127965M2, f127969N2, f127973O2, f127977P2, f127981Q2, f127985R2, f127989S2};
    }

    public static EnumC33835d valueOf(String str) {
        return (EnumC33835d) Enum.valueOf(EnumC33835d.class, str);
    }

    public static EnumC33835d[] values() {
        return (EnumC33835d[]) f127993T2.clone();
    }
}
