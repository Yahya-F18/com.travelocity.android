package h81;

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
@Metadata(m122959d1 = {"\u0000\r\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0003\bµ\u0001\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bKj\u0002\bLj\u0002\bMj\u0002\bNj\u0002\bOj\u0002\bPj\u0002\bQj\u0002\bRj\u0002\bSj\u0002\bTj\u0002\bUj\u0002\bVj\u0002\bWj\u0002\bXj\u0002\bYj\u0002\bZj\u0002\b[j\u0002\b\\j\u0002\b]j\u0002\b^j\u0002\b_j\u0002\b`j\u0002\baj\u0002\bbj\u0002\bcj\u0002\bdj\u0002\bej\u0002\bfj\u0002\bgj\u0002\bhj\u0002\bij\u0002\bjj\u0002\bkj\u0002\blj\u0002\bmj\u0002\bnj\u0002\boj\u0002\bpj\u0002\bqj\u0002\brj\u0002\bsj\u0002\btj\u0002\buj\u0002\bvj\u0002\bwj\u0002\bxj\u0002\byj\u0002\bzj\u0002\b{j\u0002\b|j\u0002\b}j\u0002\b~j\u0002\b\u007fj\u0003\b\u0080\u0001j\u0003\b\u0081\u0001j\u0003\b\u0082\u0001j\u0003\b\u0083\u0001j\u0003\b\u0084\u0001j\u0003\b\u0085\u0001j\u0003\b\u0086\u0001j\u0003\b\u0087\u0001j\u0003\b\u0088\u0001j\u0003\b\u0089\u0001j\u0003\b\u008a\u0001j\u0003\b\u008b\u0001j\u0003\b\u008c\u0001j\u0003\b\u008d\u0001j\u0003\b\u008e\u0001j\u0003\b\u008f\u0001j\u0003\b\u0090\u0001j\u0003\b\u0091\u0001j\u0003\b\u0092\u0001j\u0003\b\u0093\u0001j\u0003\b\u0094\u0001j\u0003\b\u0095\u0001j\u0003\b\u0096\u0001j\u0003\b\u0097\u0001j\u0003\b\u0098\u0001j\u0003\b\u0099\u0001j\u0003\b\u009a\u0001j\u0003\b\u009b\u0001j\u0003\b\u009c\u0001j\u0003\b\u009d\u0001j\u0003\b\u009e\u0001j\u0003\b\u009f\u0001j\u0003\b \u0001j\u0003\b¡\u0001j\u0003\b¢\u0001j\u0003\b£\u0001j\u0003\b¤\u0001j\u0003\b¥\u0001j\u0003\b¦\u0001j\u0003\b§\u0001j\u0003\b¨\u0001j\u0003\b©\u0001j\u0003\bª\u0001j\u0003\b«\u0001j\u0003\b¬\u0001j\u0003\b\u00ad\u0001j\u0003\b®\u0001j\u0003\b¯\u0001j\u0003\b°\u0001j\u0003\b±\u0001j\u0003\b²\u0001j\u0003\b³\u0001j\u0003\b´\u0001j\u0003\bµ\u0001¨\u0006¶\u0001"}, m122960d2 = {"Lh81/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "w", "x", "y", "z", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "u0", "v0", "w0", "x0", "y0", "z0", "A0", "B0", "C0", "D0", "E0", "F0", "G0", "H0", "I0", "J0", "K0", "L0", "M0", "N0", "O0", "P0", "Q0", "R0", "S0", "T0", "U0", "V0", "W0", "X0", "Y0", "Z0", "a1", "b1", "c1", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_PICK_UP_DATE_FORMAT_2, "e1", "f1", "g1", "h1", "i1", "j1", "k1", "l1", "m1", "n1", "o1", "p1", "q1", "r1", "s1", "t1", "u1", "v1", "w1", "x1", "y1", "z1", "A1", "B1", "C1", "D1", "E1", "F1", "G1", "H1", "I1", "J1", "K1", "L1", "M1", "N1", "O1", "P1", "Q1", "R1", "S1", "T1", "U1", "V1", "W1", "X1", "Y1", "Z1", "a2", "b2", "c2", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_DROP_OFF_DATE_FORMAT_2, "e2", "f2", "g2", "h2", "i2", "j2", "k2", "l2", "m2", "n2", "o2", "p2", "q2", "r2", "s2", "t2", "u2", "v2", "w2", "x2", "y2", "z2", "A2", "B2", "C2", "D2", "E2", "F2", "G2", "H2", "I2", "J2", "K2", "L2", "M2", "N2", "O2", "P2", "Q2", "R2", "S2", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h81.d */
/* loaded from: classes16.dex */
public final class EnumC31535d {

    /* renamed from: T2 */
    public static final /* synthetic */ EnumC31535d[] f118327T2;

    /* renamed from: U2 */
    public static final /* synthetic */ EnumEntries f118331U2;

    /* renamed from: d */
    @InterfaceC55851c("AED")
    public static final EnumC31535d f118353d = new EnumC31535d("AED", 0);

    /* renamed from: e */
    @InterfaceC55851c("AFN")
    public static final EnumC31535d f118356e = new EnumC31535d("AFN", 1);

    /* renamed from: f */
    @InterfaceC55851c("ALL")
    public static final EnumC31535d f118359f = new EnumC31535d("ALL", 2);

    /* renamed from: g */
    @InterfaceC55851c("AMD")
    public static final EnumC31535d f118362g = new EnumC31535d("AMD", 3);

    /* renamed from: h */
    @InterfaceC55851c("ANG")
    public static final EnumC31535d f118365h = new EnumC31535d("ANG", 4);

    /* renamed from: i */
    @InterfaceC55851c("AOA")
    public static final EnumC31535d f118368i = new EnumC31535d("AOA", 5);

    /* renamed from: j */
    @InterfaceC55851c("ARS")
    public static final EnumC31535d f118371j = new EnumC31535d("ARS", 6);

    /* renamed from: k */
    @InterfaceC55851c("AUD")
    public static final EnumC31535d f118374k = new EnumC31535d("AUD", 7);

    /* renamed from: l */
    @InterfaceC55851c("AWG")
    public static final EnumC31535d f118377l = new EnumC31535d("AWG", 8);

    /* renamed from: m */
    @InterfaceC55851c("AZN")
    public static final EnumC31535d f118380m = new EnumC31535d("AZN", 9);

    /* renamed from: n */
    @InterfaceC55851c("BAM")
    public static final EnumC31535d f118383n = new EnumC31535d("BAM", 10);

    /* renamed from: o */
    @InterfaceC55851c("BBD")
    public static final EnumC31535d f118386o = new EnumC31535d("BBD", 11);

    /* renamed from: p */
    @InterfaceC55851c("BDT")
    public static final EnumC31535d f118389p = new EnumC31535d("BDT", 12);

    /* renamed from: q */
    @InterfaceC55851c("BGN")
    public static final EnumC31535d f118392q = new EnumC31535d("BGN", 13);

    /* renamed from: r */
    @InterfaceC55851c("BHD")
    public static final EnumC31535d f118395r = new EnumC31535d("BHD", 14);

    /* renamed from: s */
    @InterfaceC55851c("BIF")
    public static final EnumC31535d f118398s = new EnumC31535d("BIF", 15);

    /* renamed from: t */
    @InterfaceC55851c("BMD")
    public static final EnumC31535d f118401t = new EnumC31535d("BMD", 16);

    /* renamed from: u */
    @InterfaceC55851c("BND")
    public static final EnumC31535d f118404u = new EnumC31535d("BND", 17);

    /* renamed from: v */
    @InterfaceC55851c("BOB")
    public static final EnumC31535d f118408v = new EnumC31535d("BOB", 18);

    /* renamed from: w */
    @InterfaceC55851c("BOV")
    public static final EnumC31535d f118412w = new EnumC31535d("BOV", 19);

    /* renamed from: x */
    @InterfaceC55851c("BRL")
    public static final EnumC31535d f118416x = new EnumC31535d("BRL", 20);

    /* renamed from: y */
    @InterfaceC55851c("BSD")
    public static final EnumC31535d f118420y = new EnumC31535d("BSD", 21);

    /* renamed from: z */
    @InterfaceC55851c("BTN")
    public static final EnumC31535d f118424z = new EnumC31535d("BTN", 22);

    /* renamed from: A */
    @InterfaceC55851c("BWP")
    public static final EnumC31535d f118248A = new EnumC31535d("BWP", 23);

    /* renamed from: B */
    @InterfaceC55851c("BYR")
    public static final EnumC31535d f118252B = new EnumC31535d("BYR", 24);

    /* renamed from: C */
    @InterfaceC55851c("BZD")
    public static final EnumC31535d f118256C = new EnumC31535d("BZD", 25);

    /* renamed from: D */
    @InterfaceC55851c("CAD")
    public static final EnumC31535d f118260D = new EnumC31535d("CAD", 26);

    /* renamed from: E */
    @InterfaceC55851c("CDF")
    public static final EnumC31535d f118264E = new EnumC31535d("CDF", 27);

    /* renamed from: F */
    @InterfaceC55851c("CHE")
    public static final EnumC31535d f118268F = new EnumC31535d("CHE", 28);

    /* renamed from: G */
    @InterfaceC55851c("CHF")
    public static final EnumC31535d f118272G = new EnumC31535d("CHF", 29);

    /* renamed from: H */
    @InterfaceC55851c("CHW")
    public static final EnumC31535d f118276H = new EnumC31535d("CHW", 30);

    /* renamed from: I */
    @InterfaceC55851c("CLF")
    public static final EnumC31535d f118280I = new EnumC31535d("CLF", 31);

    /* renamed from: J */
    @InterfaceC55851c("CLP")
    public static final EnumC31535d f118284J = new EnumC31535d("CLP", 32);

    /* renamed from: K */
    @InterfaceC55851c("CNY")
    public static final EnumC31535d f118288K = new EnumC31535d("CNY", 33);

    /* renamed from: L */
    @InterfaceC55851c("COP")
    public static final EnumC31535d f118292L = new EnumC31535d("COP", 34);

    /* renamed from: M */
    @InterfaceC55851c("COU")
    public static final EnumC31535d f118296M = new EnumC31535d("COU", 35);

    /* renamed from: N */
    @InterfaceC55851c("CRC")
    public static final EnumC31535d f118300N = new EnumC31535d("CRC", 36);

    /* renamed from: O */
    @InterfaceC55851c("CUC")
    public static final EnumC31535d f118304O = new EnumC31535d("CUC", 37);

    /* renamed from: P */
    @InterfaceC55851c("CUP")
    public static final EnumC31535d f118308P = new EnumC31535d("CUP", 38);

    /* renamed from: Q */
    @InterfaceC55851c("CVE")
    public static final EnumC31535d f118312Q = new EnumC31535d("CVE", 39);

    /* renamed from: R */
    @InterfaceC55851c("CZK")
    public static final EnumC31535d f118316R = new EnumC31535d("CZK", 40);

    /* renamed from: S */
    @InterfaceC55851c("DJF")
    public static final EnumC31535d f118320S = new EnumC31535d("DJF", 41);

    /* renamed from: T */
    @InterfaceC55851c("DKK")
    public static final EnumC31535d f118324T = new EnumC31535d("DKK", 42);

    /* renamed from: U */
    @InterfaceC55851c("DOP")
    public static final EnumC31535d f118328U = new EnumC31535d("DOP", 43);

    /* renamed from: V */
    @InterfaceC55851c("DZD")
    public static final EnumC31535d f118332V = new EnumC31535d("DZD", 44);

    /* renamed from: W */
    @InterfaceC55851c("EGP")
    public static final EnumC31535d f118335W = new EnumC31535d("EGP", 45);

    /* renamed from: X */
    @InterfaceC55851c("ERN")
    public static final EnumC31535d f118338X = new EnumC31535d("ERN", 46);

    /* renamed from: Y */
    @InterfaceC55851c("ETB")
    public static final EnumC31535d f118341Y = new EnumC31535d("ETB", 47);

    /* renamed from: Z */
    @InterfaceC55851c("EUR")
    public static final EnumC31535d f118344Z = new EnumC31535d("EUR", 48);

    /* renamed from: u0 */
    @InterfaceC55851c("FJD")
    public static final EnumC31535d f118405u0 = new EnumC31535d("FJD", 49);

    /* renamed from: v0 */
    @InterfaceC55851c("FKP")
    public static final EnumC31535d f118409v0 = new EnumC31535d("FKP", 50);

    /* renamed from: w0 */
    @InterfaceC55851c("GBP")
    public static final EnumC31535d f118413w0 = new EnumC31535d("GBP", 51);

    /* renamed from: x0 */
    @InterfaceC55851c("GEL")
    public static final EnumC31535d f118417x0 = new EnumC31535d("GEL", 52);

    /* renamed from: y0 */
    @InterfaceC55851c("GHS")
    public static final EnumC31535d f118421y0 = new EnumC31535d("GHS", 53);

    /* renamed from: z0 */
    @InterfaceC55851c("GIP")
    public static final EnumC31535d f118425z0 = new EnumC31535d("GIP", 54);

    /* renamed from: A0 */
    @InterfaceC55851c("GMD")
    public static final EnumC31535d f118249A0 = new EnumC31535d("GMD", 55);

    /* renamed from: B0 */
    @InterfaceC55851c("GNF")
    public static final EnumC31535d f118253B0 = new EnumC31535d("GNF", 56);

    /* renamed from: C0 */
    @InterfaceC55851c("GTQ")
    public static final EnumC31535d f118257C0 = new EnumC31535d("GTQ", 57);

    /* renamed from: D0 */
    @InterfaceC55851c("GYD")
    public static final EnumC31535d f118261D0 = new EnumC31535d("GYD", 58);

    /* renamed from: E0 */
    @InterfaceC55851c("HKD")
    public static final EnumC31535d f118265E0 = new EnumC31535d("HKD", 59);

    /* renamed from: F0 */
    @InterfaceC55851c("HNL")
    public static final EnumC31535d f118269F0 = new EnumC31535d("HNL", 60);

    /* renamed from: G0 */
    @InterfaceC55851c("HRK")
    public static final EnumC31535d f118273G0 = new EnumC31535d("HRK", 61);

    /* renamed from: H0 */
    @InterfaceC55851c("HTG")
    public static final EnumC31535d f118277H0 = new EnumC31535d("HTG", 62);

    /* renamed from: I0 */
    @InterfaceC55851c("HUF")
    public static final EnumC31535d f118281I0 = new EnumC31535d("HUF", 63);

    /* renamed from: J0 */
    @InterfaceC55851c("IDR")
    public static final EnumC31535d f118285J0 = new EnumC31535d("IDR", 64);

    /* renamed from: K0 */
    @InterfaceC55851c("ILS")
    public static final EnumC31535d f118289K0 = new EnumC31535d("ILS", 65);

    /* renamed from: L0 */
    @InterfaceC55851c("INR")
    public static final EnumC31535d f118293L0 = new EnumC31535d("INR", 66);

    /* renamed from: M0 */
    @InterfaceC55851c("IQD")
    public static final EnumC31535d f118297M0 = new EnumC31535d("IQD", 67);

    /* renamed from: N0 */
    @InterfaceC55851c("IRR")
    public static final EnumC31535d f118301N0 = new EnumC31535d("IRR", 68);

    /* renamed from: O0 */
    @InterfaceC55851c("ISK")
    public static final EnumC31535d f118305O0 = new EnumC31535d("ISK", 69);

    /* renamed from: P0 */
    @InterfaceC55851c("JMD")
    public static final EnumC31535d f118309P0 = new EnumC31535d("JMD", 70);

    /* renamed from: Q0 */
    @InterfaceC55851c("JOD")
    public static final EnumC31535d f118313Q0 = new EnumC31535d("JOD", 71);

    /* renamed from: R0 */
    @InterfaceC55851c("JPY")
    public static final EnumC31535d f118317R0 = new EnumC31535d("JPY", 72);

    /* renamed from: S0 */
    @InterfaceC55851c("KES")
    public static final EnumC31535d f118321S0 = new EnumC31535d("KES", 73);

    /* renamed from: T0 */
    @InterfaceC55851c("KGS")
    public static final EnumC31535d f118325T0 = new EnumC31535d("KGS", 74);

    /* renamed from: U0 */
    @InterfaceC55851c("KHR")
    public static final EnumC31535d f118329U0 = new EnumC31535d("KHR", 75);

    /* renamed from: V0 */
    @InterfaceC55851c("KMF")
    public static final EnumC31535d f118333V0 = new EnumC31535d("KMF", 76);

    /* renamed from: W0 */
    @InterfaceC55851c("KPW")
    public static final EnumC31535d f118336W0 = new EnumC31535d("KPW", 77);

    /* renamed from: X0 */
    @InterfaceC55851c("KRW")
    public static final EnumC31535d f118339X0 = new EnumC31535d("KRW", 78);

    /* renamed from: Y0 */
    @InterfaceC55851c("KWD")
    public static final EnumC31535d f118342Y0 = new EnumC31535d("KWD", 79);

    /* renamed from: Z0 */
    @InterfaceC55851c("KYD")
    public static final EnumC31535d f118345Z0 = new EnumC31535d("KYD", 80);

    /* renamed from: a1 */
    @InterfaceC55851c("KZT")
    public static final EnumC31535d f118347a1 = new EnumC31535d("KZT", 81);

    /* renamed from: b1 */
    @InterfaceC55851c("LAK")
    public static final EnumC31535d f118349b1 = new EnumC31535d("LAK", 82);

    /* renamed from: c1 */
    @InterfaceC55851c("LBP")
    public static final EnumC31535d f118351c1 = new EnumC31535d("LBP", 83);

    /* renamed from: d1 */
    @InterfaceC55851c("LKR")
    public static final EnumC31535d f118354d1 = new EnumC31535d("LKR", 84);

    /* renamed from: e1 */
    @InterfaceC55851c("LRD")
    public static final EnumC31535d f118357e1 = new EnumC31535d("LRD", 85);

    /* renamed from: f1 */
    @InterfaceC55851c("LSL")
    public static final EnumC31535d f118360f1 = new EnumC31535d("LSL", 86);

    /* renamed from: g1 */
    @InterfaceC55851c("LYD")
    public static final EnumC31535d f118363g1 = new EnumC31535d("LYD", 87);

    /* renamed from: h1 */
    @InterfaceC55851c("MAD")
    public static final EnumC31535d f118366h1 = new EnumC31535d("MAD", 88);

    /* renamed from: i1 */
    @InterfaceC55851c("MDL")
    public static final EnumC31535d f118369i1 = new EnumC31535d("MDL", 89);

    /* renamed from: j1 */
    @InterfaceC55851c("MGA")
    public static final EnumC31535d f118372j1 = new EnumC31535d("MGA", 90);

    /* renamed from: k1 */
    @InterfaceC55851c("MKD")
    public static final EnumC31535d f118375k1 = new EnumC31535d("MKD", 91);

    /* renamed from: l1 */
    @InterfaceC55851c("MMK")
    public static final EnumC31535d f118378l1 = new EnumC31535d("MMK", 92);

    /* renamed from: m1 */
    @InterfaceC55851c("MNT")
    public static final EnumC31535d f118381m1 = new EnumC31535d("MNT", 93);

    /* renamed from: n1 */
    @InterfaceC55851c("MOP")
    public static final EnumC31535d f118384n1 = new EnumC31535d("MOP", 94);

    /* renamed from: o1 */
    @InterfaceC55851c("MRO")
    public static final EnumC31535d f118387o1 = new EnumC31535d("MRO", 95);

    /* renamed from: p1 */
    @InterfaceC55851c("MUR")
    public static final EnumC31535d f118390p1 = new EnumC31535d("MUR", 96);

    /* renamed from: q1 */
    @InterfaceC55851c("MVR")
    public static final EnumC31535d f118393q1 = new EnumC31535d("MVR", 97);

    /* renamed from: r1 */
    @InterfaceC55851c("MWK")
    public static final EnumC31535d f118396r1 = new EnumC31535d("MWK", 98);

    /* renamed from: s1 */
    @InterfaceC55851c("MXN")
    public static final EnumC31535d f118399s1 = new EnumC31535d("MXN", 99);

    /* renamed from: t1 */
    @InterfaceC55851c("MXV")
    public static final EnumC31535d f118402t1 = new EnumC31535d("MXV", 100);

    /* renamed from: u1 */
    @InterfaceC55851c("MYR")
    public static final EnumC31535d f118406u1 = new EnumC31535d("MYR", 101);

    /* renamed from: v1 */
    @InterfaceC55851c("MZN")
    public static final EnumC31535d f118410v1 = new EnumC31535d("MZN", 102);

    /* renamed from: w1 */
    @InterfaceC55851c("NAD")
    public static final EnumC31535d f118414w1 = new EnumC31535d("NAD", 103);

    /* renamed from: x1 */
    @InterfaceC55851c("NGN")
    public static final EnumC31535d f118418x1 = new EnumC31535d("NGN", 104);

    /* renamed from: y1 */
    @InterfaceC55851c("NIO")
    public static final EnumC31535d f118422y1 = new EnumC31535d("NIO", 105);

    /* renamed from: z1 */
    @InterfaceC55851c("NOK")
    public static final EnumC31535d f118426z1 = new EnumC31535d("NOK", 106);

    /* renamed from: A1 */
    @InterfaceC55851c("NPR")
    public static final EnumC31535d f118250A1 = new EnumC31535d("NPR", 107);

    /* renamed from: B1 */
    @InterfaceC55851c("NZD")
    public static final EnumC31535d f118254B1 = new EnumC31535d("NZD", 108);

    /* renamed from: C1 */
    @InterfaceC55851c("OMR")
    public static final EnumC31535d f118258C1 = new EnumC31535d("OMR", 109);

    /* renamed from: D1 */
    @InterfaceC55851c("PAB")
    public static final EnumC31535d f118262D1 = new EnumC31535d("PAB", 110);

    /* renamed from: E1 */
    @InterfaceC55851c("PEN")
    public static final EnumC31535d f118266E1 = new EnumC31535d("PEN", OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED);

    /* renamed from: F1 */
    @InterfaceC55851c("PGK")
    public static final EnumC31535d f118270F1 = new EnumC31535d("PGK", 112);

    /* renamed from: G1 */
    @InterfaceC55851c("PHP")
    public static final EnumC31535d f118274G1 = new EnumC31535d("PHP", 113);

    /* renamed from: H1 */
    @InterfaceC55851c("PKR")
    public static final EnumC31535d f118278H1 = new EnumC31535d("PKR", 114);

    /* renamed from: I1 */
    @InterfaceC55851c("PLN")
    public static final EnumC31535d f118282I1 = new EnumC31535d("PLN", 115);

    /* renamed from: J1 */
    @InterfaceC55851c("PYG")
    public static final EnumC31535d f118286J1 = new EnumC31535d("PYG", 116);

    /* renamed from: K1 */
    @InterfaceC55851c("QAR")
    public static final EnumC31535d f118290K1 = new EnumC31535d("QAR", 117);

    /* renamed from: L1 */
    @InterfaceC55851c("RON")
    public static final EnumC31535d f118294L1 = new EnumC31535d("RON", 118);

    /* renamed from: M1 */
    @InterfaceC55851c("RSD")
    public static final EnumC31535d f118298M1 = new EnumC31535d("RSD", 119);

    /* renamed from: N1 */
    @InterfaceC55851c("RUB")
    public static final EnumC31535d f118302N1 = new EnumC31535d("RUB", Constants.SWIPE_MIN_DISTANCE);

    /* renamed from: O1 */
    @InterfaceC55851c("RWF")
    public static final EnumC31535d f118306O1 = new EnumC31535d("RWF", 121);

    /* renamed from: P1 */
    @InterfaceC55851c("SAR")
    public static final EnumC31535d f118310P1 = new EnumC31535d("SAR", 122);

    /* renamed from: Q1 */
    @InterfaceC55851c("SBD")
    public static final EnumC31535d f118314Q1 = new EnumC31535d("SBD", 123);

    /* renamed from: R1 */
    @InterfaceC55851c("SCR")
    public static final EnumC31535d f118318R1 = new EnumC31535d("SCR", 124);

    /* renamed from: S1 */
    @InterfaceC55851c("SDG")
    public static final EnumC31535d f118322S1 = new EnumC31535d("SDG", TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION);

    /* renamed from: T1 */
    @InterfaceC55851c("SEK")
    public static final EnumC31535d f118326T1 = new EnumC31535d("SEK", WebSocketProtocol.PAYLOAD_SHORT);

    /* renamed from: U1 */
    @InterfaceC55851c("SGD")
    public static final EnumC31535d f118330U1 = new EnumC31535d("SGD", 127);

    /* renamed from: V1 */
    @InterfaceC55851c("SHP")
    public static final EnumC31535d f118334V1 = new EnumC31535d("SHP", 128);

    /* renamed from: W1 */
    @InterfaceC55851c("SLL")
    public static final EnumC31535d f118337W1 = new EnumC31535d("SLL", 129);

    /* renamed from: X1 */
    @InterfaceC55851c("SOS")
    public static final EnumC31535d f118340X1 = new EnumC31535d("SOS", 130);

    /* renamed from: Y1 */
    @InterfaceC55851c("SRD")
    public static final EnumC31535d f118343Y1 = new EnumC31535d("SRD", 131);

    /* renamed from: Z1 */
    @InterfaceC55851c("SSP")
    public static final EnumC31535d f118346Z1 = new EnumC31535d("SSP", 132);

    /* renamed from: a2 */
    @InterfaceC55851c("STD")
    public static final EnumC31535d f118348a2 = new EnumC31535d("STD", 133);

    /* renamed from: b2 */
    @InterfaceC55851c("SVC")
    public static final EnumC31535d f118350b2 = new EnumC31535d("SVC", 134);

    /* renamed from: c2 */
    @InterfaceC55851c("SYP")
    public static final EnumC31535d f118352c2 = new EnumC31535d("SYP", BuildConfig.VERSION_CODE);

    /* renamed from: d2 */
    @InterfaceC55851c("SZL")
    public static final EnumC31535d f118355d2 = new EnumC31535d("SZL", ModuleDescriptor.MODULE_VERSION);

    /* renamed from: e2 */
    @InterfaceC55851c("THB")
    public static final EnumC31535d f118358e2 = new EnumC31535d("THB", 137);

    /* renamed from: f2 */
    @InterfaceC55851c("TJS")
    public static final EnumC31535d f118361f2 = new EnumC31535d("TJS", 138);

    /* renamed from: g2 */
    @InterfaceC55851c("TMT")
    public static final EnumC31535d f118364g2 = new EnumC31535d("TMT", 139);

    /* renamed from: h2 */
    @InterfaceC55851c("TND")
    public static final EnumC31535d f118367h2 = new EnumC31535d("TND", 140);

    /* renamed from: i2 */
    @InterfaceC55851c("TOP")
    public static final EnumC31535d f118370i2 = new EnumC31535d("TOP", 141);

    /* renamed from: j2 */
    @InterfaceC55851c("TRY")
    public static final EnumC31535d f118373j2 = new EnumC31535d("TRY", 142);

    /* renamed from: k2 */
    @InterfaceC55851c("TTD")
    public static final EnumC31535d f118376k2 = new EnumC31535d("TTD", 143);

    /* renamed from: l2 */
    @InterfaceC55851c("TWD")
    public static final EnumC31535d f118379l2 = new EnumC31535d("TWD", 144);

    /* renamed from: m2 */
    @InterfaceC55851c("TZS")
    public static final EnumC31535d f118382m2 = new EnumC31535d("TZS", 145);

    /* renamed from: n2 */
    @InterfaceC55851c("UAH")
    public static final EnumC31535d f118385n2 = new EnumC31535d("UAH", 146);

    /* renamed from: o2 */
    @InterfaceC55851c("UGX")
    public static final EnumC31535d f118388o2 = new EnumC31535d("UGX", 147);

    /* renamed from: p2 */
    @InterfaceC55851c("USD")
    public static final EnumC31535d f118391p2 = new EnumC31535d("USD", 148);

    /* renamed from: q2 */
    @InterfaceC55851c("USN")
    public static final EnumC31535d f118394q2 = new EnumC31535d("USN", 149);

    /* renamed from: r2 */
    @InterfaceC55851c("UYI")
    public static final EnumC31535d f118397r2 = new EnumC31535d("UYI", 150);

    /* renamed from: s2 */
    @InterfaceC55851c("UYU")
    public static final EnumC31535d f118400s2 = new EnumC31535d("UYU", 151);

    /* renamed from: t2 */
    @InterfaceC55851c("UZS")
    public static final EnumC31535d f118403t2 = new EnumC31535d("UZS", 152);

    /* renamed from: u2 */
    @InterfaceC55851c("VEF")
    public static final EnumC31535d f118407u2 = new EnumC31535d("VEF", 153);

    /* renamed from: v2 */
    @InterfaceC55851c("VND")
    public static final EnumC31535d f118411v2 = new EnumC31535d("VND", 154);

    /* renamed from: w2 */
    @InterfaceC55851c("VUV")
    public static final EnumC31535d f118415w2 = new EnumC31535d("VUV", 155);

    /* renamed from: x2 */
    @InterfaceC55851c("WST")
    public static final EnumC31535d f118419x2 = new EnumC31535d("WST", 156);

    /* renamed from: y2 */
    @InterfaceC55851c("XAF")
    public static final EnumC31535d f118423y2 = new EnumC31535d("XAF", 157);

    /* renamed from: z2 */
    @InterfaceC55851c("XAG")
    public static final EnumC31535d f118427z2 = new EnumC31535d("XAG", 158);

    /* renamed from: A2 */
    @InterfaceC55851c("XAU")
    public static final EnumC31535d f118251A2 = new EnumC31535d("XAU", 159);

    /* renamed from: B2 */
    @InterfaceC55851c("XBA")
    public static final EnumC31535d f118255B2 = new EnumC31535d("XBA", 160);

    /* renamed from: C2 */
    @InterfaceC55851c("XBB")
    public static final EnumC31535d f118259C2 = new EnumC31535d("XBB", 161);

    /* renamed from: D2 */
    @InterfaceC55851c("XBC")
    public static final EnumC31535d f118263D2 = new EnumC31535d("XBC", 162);

    /* renamed from: E2 */
    @InterfaceC55851c("XBD")
    public static final EnumC31535d f118267E2 = new EnumC31535d("XBD", 163);

    /* renamed from: F2 */
    @InterfaceC55851c("XCD")
    public static final EnumC31535d f118271F2 = new EnumC31535d("XCD", 164);

    /* renamed from: G2 */
    @InterfaceC55851c("XDR")
    public static final EnumC31535d f118275G2 = new EnumC31535d("XDR", 165);

    /* renamed from: H2 */
    @InterfaceC55851c("XOF")
    public static final EnumC31535d f118279H2 = new EnumC31535d("XOF", 166);

    /* renamed from: I2 */
    @InterfaceC55851c("XPD")
    public static final EnumC31535d f118283I2 = new EnumC31535d("XPD", 167);

    /* renamed from: J2 */
    @InterfaceC55851c("XPF")
    public static final EnumC31535d f118287J2 = new EnumC31535d("XPF", DateTimeConstants.HOURS_PER_WEEK);

    /* renamed from: K2 */
    @InterfaceC55851c("XPT")
    public static final EnumC31535d f118291K2 = new EnumC31535d("XPT", 169);

    /* renamed from: L2 */
    @InterfaceC55851c("XSU")
    public static final EnumC31535d f118295L2 = new EnumC31535d("XSU", 170);

    /* renamed from: M2 */
    @InterfaceC55851c("XTS")
    public static final EnumC31535d f118299M2 = new EnumC31535d("XTS", 171);

    /* renamed from: N2 */
    @InterfaceC55851c("XUA")
    public static final EnumC31535d f118303N2 = new EnumC31535d("XUA", MapConstants.MAP_PADDING);

    /* renamed from: O2 */
    @InterfaceC55851c("XXX")
    public static final EnumC31535d f118307O2 = new EnumC31535d("XXX", 173);

    /* renamed from: P2 */
    @InterfaceC55851c("YER")
    public static final EnumC31535d f118311P2 = new EnumC31535d("YER", 174);

    /* renamed from: Q2 */
    @InterfaceC55851c("ZAR")
    public static final EnumC31535d f118315Q2 = new EnumC31535d("ZAR", 175);

    /* renamed from: R2 */
    @InterfaceC55851c("ZMW")
    public static final EnumC31535d f118319R2 = new EnumC31535d("ZMW", 176);

    /* renamed from: S2 */
    @InterfaceC55851c("ZWL")
    public static final EnumC31535d f118323S2 = new EnumC31535d("ZWL", 177);

    static {
        EnumC31535d[] enumC31535dArrM93729a = m93729a();
        f118327T2 = enumC31535dArrM93729a;
        f118331U2 = EnumEntriesKt.m123683a(enumC31535dArrM93729a);
    }

    public EnumC31535d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC31535d[] m93729a() {
        return new EnumC31535d[]{f118353d, f118356e, f118359f, f118362g, f118365h, f118368i, f118371j, f118374k, f118377l, f118380m, f118383n, f118386o, f118389p, f118392q, f118395r, f118398s, f118401t, f118404u, f118408v, f118412w, f118416x, f118420y, f118424z, f118248A, f118252B, f118256C, f118260D, f118264E, f118268F, f118272G, f118276H, f118280I, f118284J, f118288K, f118292L, f118296M, f118300N, f118304O, f118308P, f118312Q, f118316R, f118320S, f118324T, f118328U, f118332V, f118335W, f118338X, f118341Y, f118344Z, f118405u0, f118409v0, f118413w0, f118417x0, f118421y0, f118425z0, f118249A0, f118253B0, f118257C0, f118261D0, f118265E0, f118269F0, f118273G0, f118277H0, f118281I0, f118285J0, f118289K0, f118293L0, f118297M0, f118301N0, f118305O0, f118309P0, f118313Q0, f118317R0, f118321S0, f118325T0, f118329U0, f118333V0, f118336W0, f118339X0, f118342Y0, f118345Z0, f118347a1, f118349b1, f118351c1, f118354d1, f118357e1, f118360f1, f118363g1, f118366h1, f118369i1, f118372j1, f118375k1, f118378l1, f118381m1, f118384n1, f118387o1, f118390p1, f118393q1, f118396r1, f118399s1, f118402t1, f118406u1, f118410v1, f118414w1, f118418x1, f118422y1, f118426z1, f118250A1, f118254B1, f118258C1, f118262D1, f118266E1, f118270F1, f118274G1, f118278H1, f118282I1, f118286J1, f118290K1, f118294L1, f118298M1, f118302N1, f118306O1, f118310P1, f118314Q1, f118318R1, f118322S1, f118326T1, f118330U1, f118334V1, f118337W1, f118340X1, f118343Y1, f118346Z1, f118348a2, f118350b2, f118352c2, f118355d2, f118358e2, f118361f2, f118364g2, f118367h2, f118370i2, f118373j2, f118376k2, f118379l2, f118382m2, f118385n2, f118388o2, f118391p2, f118394q2, f118397r2, f118400s2, f118403t2, f118407u2, f118411v2, f118415w2, f118419x2, f118423y2, f118427z2, f118251A2, f118255B2, f118259C2, f118263D2, f118267E2, f118271F2, f118275G2, f118279H2, f118283I2, f118287J2, f118291K2, f118295L2, f118299M2, f118303N2, f118307O2, f118311P2, f118315Q2, f118319R2, f118323S2};
    }

    public static EnumC31535d valueOf(String str) {
        return (EnumC31535d) Enum.valueOf(EnumC31535d.class, str);
    }

    public static EnumC31535d[] values() {
        return (EnumC31535d[]) f118327T2.clone();
    }
}
