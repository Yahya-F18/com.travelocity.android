package androidx.compose.p019ui.input.key;

import com.expedia.account.signin.viewmodel.MFADialogViewModel;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.expedia.packages.psr.common.MapConstants;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.quantummetric.instrument.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTimeConstants;

/* compiled from: Key.android.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087@\u0018\u0000 \u00142\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0015"}, m122960d2 = {"Landroidx/compose/ui/input/key/b;", "", "", "keyCode", "n", "(J)J", "", "r", "(J)Ljava/lang/String;", "", "q", "(J)I", "other", "", "o", "(JLjava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "J", "getKeyCode", "()J", "b", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmInline
/* renamed from: androidx.compose.ui.input.key.b */
/* loaded from: classes.dex */
public final class C3252b {

    /* renamed from: a, reason: from kotlin metadata */
    public final long keyCode;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c */
    public static final long f18505c = C3259i.m13833a(0);

    /* renamed from: d */
    public static final long f18511d = C3259i.m13833a(1);

    /* renamed from: e */
    public static final long f18517e = C3259i.m13833a(2);

    /* renamed from: f */
    public static final long f18523f = C3259i.m13833a(3);

    /* renamed from: g */
    public static final long f18529g = C3259i.m13833a(4);

    /* renamed from: h */
    public static final long f18535h = C3259i.m13833a(259);

    /* renamed from: i */
    public static final long f18541i = C3259i.m13833a(260);

    /* renamed from: j */
    public static final long f18547j = C3259i.m13833a(261);

    /* renamed from: k */
    public static final long f18553k = C3259i.m13833a(262);

    /* renamed from: l */
    public static final long f18559l = C3259i.m13833a(263);

    /* renamed from: m */
    public static final long f18565m = C3259i.m13833a(280);

    /* renamed from: n */
    public static final long f18571n = C3259i.m13833a(281);

    /* renamed from: o */
    public static final long f18577o = C3259i.m13833a(282);

    /* renamed from: p */
    public static final long f18583p = C3259i.m13833a(283);

    /* renamed from: q */
    public static final long f18589q = C3259i.m13833a(5);

    /* renamed from: r */
    public static final long f18595r = C3259i.m13833a(6);

    /* renamed from: s */
    public static final long f18601s = C3259i.m13833a(19);

    /* renamed from: t */
    public static final long f18607t = C3259i.m13833a(20);

    /* renamed from: u */
    public static final long f18613u = C3259i.m13833a(21);

    /* renamed from: v */
    public static final long f18619v = C3259i.m13833a(22);

    /* renamed from: w */
    public static final long f18625w = C3259i.m13833a(23);

    /* renamed from: x */
    public static final long f18631x = C3259i.m13833a(268);

    /* renamed from: y */
    public static final long f18637y = C3259i.m13833a(269);

    /* renamed from: z */
    public static final long f18643z = C3259i.m13833a(270);

    /* renamed from: A */
    public static final long f18361A = C3259i.m13833a(271);

    /* renamed from: B */
    public static final long f18367B = C3259i.m13833a(24);

    /* renamed from: C */
    public static final long f18373C = C3259i.m13833a(25);

    /* renamed from: D */
    public static final long f18379D = C3259i.m13833a(26);

    /* renamed from: E */
    public static final long f18384E = C3259i.m13833a(27);

    /* renamed from: F */
    public static final long f18389F = C3259i.m13833a(28);

    /* renamed from: G */
    public static final long f18394G = C3259i.m13833a(7);

    /* renamed from: H */
    public static final long f18399H = C3259i.m13833a(8);

    /* renamed from: I */
    public static final long f18404I = C3259i.m13833a(9);

    /* renamed from: J */
    public static final long f18409J = C3259i.m13833a(10);

    /* renamed from: K */
    public static final long f18414K = C3259i.m13833a(11);

    /* renamed from: L */
    public static final long f18419L = C3259i.m13833a(12);

    /* renamed from: M */
    public static final long f18424M = C3259i.m13833a(13);

    /* renamed from: N */
    public static final long f18429N = C3259i.m13833a(14);

    /* renamed from: O */
    public static final long f18434O = C3259i.m13833a(15);

    /* renamed from: P */
    public static final long f18439P = C3259i.m13833a(16);

    /* renamed from: Q */
    public static final long f18444Q = C3259i.m13833a(81);

    /* renamed from: R */
    public static final long f18449R = C3259i.m13833a(69);

    /* renamed from: S */
    public static final long f18454S = C3259i.m13833a(17);

    /* renamed from: T */
    public static final long f18459T = C3259i.m13833a(70);

    /* renamed from: U */
    public static final long f18464U = C3259i.m13833a(18);

    /* renamed from: V */
    public static final long f18469V = C3259i.m13833a(29);

    /* renamed from: W */
    public static final long f18474W = C3259i.m13833a(30);

    /* renamed from: X */
    public static final long f18479X = C3259i.m13833a(31);

    /* renamed from: Y */
    public static final long f18484Y = C3259i.m13833a(32);

    /* renamed from: Z */
    public static final long f18489Z = C3259i.m13833a(33);

    /* renamed from: a0 */
    public static final long f18494a0 = C3259i.m13833a(34);

    /* renamed from: b0 */
    public static final long f18500b0 = C3259i.m13833a(35);

    /* renamed from: c0 */
    public static final long f18506c0 = C3259i.m13833a(36);

    /* renamed from: d0 */
    public static final long f18512d0 = C3259i.m13833a(37);

    /* renamed from: e0 */
    public static final long f18518e0 = C3259i.m13833a(38);

    /* renamed from: f0 */
    public static final long f18524f0 = C3259i.m13833a(39);

    /* renamed from: g0 */
    public static final long f18530g0 = C3259i.m13833a(40);

    /* renamed from: h0 */
    public static final long f18536h0 = C3259i.m13833a(41);

    /* renamed from: i0 */
    public static final long f18542i0 = C3259i.m13833a(42);

    /* renamed from: j0 */
    public static final long f18548j0 = C3259i.m13833a(43);

    /* renamed from: k0 */
    public static final long f18554k0 = C3259i.m13833a(44);

    /* renamed from: l0 */
    public static final long f18560l0 = C3259i.m13833a(45);

    /* renamed from: m0 */
    public static final long f18566m0 = C3259i.m13833a(46);

    /* renamed from: n0 */
    public static final long f18572n0 = C3259i.m13833a(47);

    /* renamed from: o0 */
    public static final long f18578o0 = C3259i.m13833a(48);

    /* renamed from: p0 */
    public static final long f18584p0 = C3259i.m13833a(49);

    /* renamed from: q0 */
    public static final long f18590q0 = C3259i.m13833a(50);

    /* renamed from: r0 */
    public static final long f18596r0 = C3259i.m13833a(51);

    /* renamed from: s0 */
    public static final long f18602s0 = C3259i.m13833a(52);

    /* renamed from: t0 */
    public static final long f18608t0 = C3259i.m13833a(53);

    /* renamed from: u0 */
    public static final long f18614u0 = C3259i.m13833a(54);

    /* renamed from: v0 */
    public static final long f18620v0 = C3259i.m13833a(55);

    /* renamed from: w0 */
    public static final long f18626w0 = C3259i.m13833a(56);

    /* renamed from: x0 */
    public static final long f18632x0 = C3259i.m13833a(57);

    /* renamed from: y0 */
    public static final long f18638y0 = C3259i.m13833a(58);

    /* renamed from: z0 */
    public static final long f18644z0 = C3259i.m13833a(59);

    /* renamed from: A0 */
    public static final long f18362A0 = C3259i.m13833a(60);

    /* renamed from: B0 */
    public static final long f18368B0 = C3259i.m13833a(61);

    /* renamed from: C0 */
    public static final long f18374C0 = C3259i.m13833a(62);

    /* renamed from: D0 */
    public static final long f18380D0 = C3259i.m13833a(63);

    /* renamed from: E0 */
    public static final long f18385E0 = C3259i.m13833a(64);

    /* renamed from: F0 */
    public static final long f18390F0 = C3259i.m13833a(65);

    /* renamed from: G0 */
    public static final long f18395G0 = C3259i.m13833a(66);

    /* renamed from: H0 */
    public static final long f18400H0 = C3259i.m13833a(67);

    /* renamed from: I0 */
    public static final long f18405I0 = C3259i.m13833a(112);

    /* renamed from: J0 */
    public static final long f18410J0 = C3259i.m13833a(OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED);

    /* renamed from: K0 */
    public static final long f18415K0 = C3259i.m13833a(113);

    /* renamed from: L0 */
    public static final long f18420L0 = C3259i.m13833a(114);

    /* renamed from: M0 */
    public static final long f18425M0 = C3259i.m13833a(115);

    /* renamed from: N0 */
    public static final long f18430N0 = C3259i.m13833a(116);

    /* renamed from: O0 */
    public static final long f18435O0 = C3259i.m13833a(117);

    /* renamed from: P0 */
    public static final long f18440P0 = C3259i.m13833a(118);

    /* renamed from: Q0 */
    public static final long f18445Q0 = C3259i.m13833a(119);

    /* renamed from: R0 */
    public static final long f18450R0 = C3259i.m13833a(Constants.SWIPE_MIN_DISTANCE);

    /* renamed from: S0 */
    public static final long f18455S0 = C3259i.m13833a(121);

    /* renamed from: T0 */
    public static final long f18460T0 = C3259i.m13833a(122);

    /* renamed from: U0 */
    public static final long f18465U0 = C3259i.m13833a(123);

    /* renamed from: V0 */
    public static final long f18470V0 = C3259i.m13833a(124);

    /* renamed from: W0 */
    public static final long f18475W0 = C3259i.m13833a(277);

    /* renamed from: X0 */
    public static final long f18480X0 = C3259i.m13833a(278);

    /* renamed from: Y0 */
    public static final long f18485Y0 = C3259i.m13833a(279);

    /* renamed from: Z0 */
    public static final long f18490Z0 = C3259i.m13833a(68);

    /* renamed from: a1 */
    public static final long f18495a1 = C3259i.m13833a(71);

    /* renamed from: b1 */
    public static final long f18501b1 = C3259i.m13833a(72);

    /* renamed from: c1 */
    public static final long f18507c1 = C3259i.m13833a(76);

    /* renamed from: d1 */
    public static final long f18513d1 = C3259i.m13833a(73);

    /* renamed from: e1 */
    public static final long f18519e1 = C3259i.m13833a(74);

    /* renamed from: f1 */
    public static final long f18525f1 = C3259i.m13833a(75);

    /* renamed from: g1 */
    public static final long f18531g1 = C3259i.m13833a(77);

    /* renamed from: h1 */
    public static final long f18537h1 = C3259i.m13833a(78);

    /* renamed from: i1 */
    public static final long f18543i1 = C3259i.m13833a(79);

    /* renamed from: j1 */
    public static final long f18549j1 = C3259i.m13833a(80);

    /* renamed from: k1 */
    public static final long f18555k1 = C3259i.m13833a(82);

    /* renamed from: l1 */
    public static final long f18561l1 = C3259i.m13833a(83);

    /* renamed from: m1 */
    public static final long f18567m1 = C3259i.m13833a(84);

    /* renamed from: n1 */
    public static final long f18573n1 = C3259i.m13833a(92);

    /* renamed from: o1 */
    public static final long f18579o1 = C3259i.m13833a(93);

    /* renamed from: p1 */
    public static final long f18585p1 = C3259i.m13833a(94);

    /* renamed from: q1 */
    public static final long f18591q1 = C3259i.m13833a(95);

    /* renamed from: r1 */
    public static final long f18597r1 = C3259i.m13833a(96);

    /* renamed from: s1 */
    public static final long f18603s1 = C3259i.m13833a(97);

    /* renamed from: t1 */
    public static final long f18609t1 = C3259i.m13833a(98);

    /* renamed from: u1 */
    public static final long f18615u1 = C3259i.m13833a(99);

    /* renamed from: v1 */
    public static final long f18621v1 = C3259i.m13833a(100);

    /* renamed from: w1 */
    public static final long f18627w1 = C3259i.m13833a(101);

    /* renamed from: x1 */
    public static final long f18633x1 = C3259i.m13833a(102);

    /* renamed from: y1 */
    public static final long f18639y1 = C3259i.m13833a(103);

    /* renamed from: z1 */
    public static final long f18645z1 = C3259i.m13833a(104);

    /* renamed from: A1 */
    public static final long f18363A1 = C3259i.m13833a(105);

    /* renamed from: B1 */
    public static final long f18369B1 = C3259i.m13833a(106);

    /* renamed from: C1 */
    public static final long f18375C1 = C3259i.m13833a(107);

    /* renamed from: D1 */
    public static final long f18381D1 = C3259i.m13833a(108);

    /* renamed from: E1 */
    public static final long f18386E1 = C3259i.m13833a(109);

    /* renamed from: F1 */
    public static final long f18391F1 = C3259i.m13833a(110);

    /* renamed from: G1 */
    public static final long f18396G1 = C3259i.m13833a(188);

    /* renamed from: H1 */
    public static final long f18401H1 = C3259i.m13833a(189);

    /* renamed from: I1 */
    public static final long f18406I1 = C3259i.m13833a(190);

    /* renamed from: J1 */
    public static final long f18411J1 = C3259i.m13833a(191);

    /* renamed from: K1 */
    public static final long f18416K1 = C3259i.m13833a(192);

    /* renamed from: L1 */
    public static final long f18421L1 = C3259i.m13833a(193);

    /* renamed from: M1 */
    public static final long f18426M1 = C3259i.m13833a(194);

    /* renamed from: N1 */
    public static final long f18431N1 = C3259i.m13833a(195);

    /* renamed from: O1 */
    public static final long f18436O1 = C3259i.m13833a(196);

    /* renamed from: P1 */
    public static final long f18441P1 = C3259i.m13833a(197);

    /* renamed from: Q1 */
    public static final long f18446Q1 = C3259i.m13833a(198);

    /* renamed from: R1 */
    public static final long f18451R1 = C3259i.m13833a(199);

    /* renamed from: S1 */
    public static final long f18456S1 = C3259i.m13833a(200);

    /* renamed from: T1 */
    public static final long f18461T1 = C3259i.m13833a(201);

    /* renamed from: U1 */
    public static final long f18466U1 = C3259i.m13833a(202);

    /* renamed from: V1 */
    public static final long f18471V1 = C3259i.m13833a(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_RE_CONSENT_EXPIRED);

    /* renamed from: W1 */
    public static final long f18476W1 = C3259i.m13833a(TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION);

    /* renamed from: X1 */
    public static final long f18481X1 = C3259i.m13833a(131);

    /* renamed from: Y1 */
    public static final long f18486Y1 = C3259i.m13833a(132);

    /* renamed from: Z1 */
    public static final long f18491Z1 = C3259i.m13833a(133);

    /* renamed from: a2 */
    public static final long f18496a2 = C3259i.m13833a(134);

    /* renamed from: b2 */
    public static final long f18502b2 = C3259i.m13833a(BuildConfig.VERSION_CODE);

    /* renamed from: c2 */
    public static final long f18508c2 = C3259i.m13833a(ModuleDescriptor.MODULE_VERSION);

    /* renamed from: d2 */
    public static final long f18514d2 = C3259i.m13833a(137);

    /* renamed from: e2 */
    public static final long f18520e2 = C3259i.m13833a(138);

    /* renamed from: f2 */
    public static final long f18526f2 = C3259i.m13833a(139);

    /* renamed from: g2 */
    public static final long f18532g2 = C3259i.m13833a(140);

    /* renamed from: h2 */
    public static final long f18538h2 = C3259i.m13833a(141);

    /* renamed from: i2 */
    public static final long f18544i2 = C3259i.m13833a(142);

    /* renamed from: j2 */
    public static final long f18550j2 = C3259i.m13833a(143);

    /* renamed from: k2 */
    public static final long f18556k2 = C3259i.m13833a(144);

    /* renamed from: l2 */
    public static final long f18562l2 = C3259i.m13833a(145);

    /* renamed from: m2 */
    public static final long f18568m2 = C3259i.m13833a(146);

    /* renamed from: n2 */
    public static final long f18574n2 = C3259i.m13833a(147);

    /* renamed from: o2 */
    public static final long f18580o2 = C3259i.m13833a(148);

    /* renamed from: p2 */
    public static final long f18586p2 = C3259i.m13833a(149);

    /* renamed from: q2 */
    public static final long f18592q2 = C3259i.m13833a(150);

    /* renamed from: r2 */
    public static final long f18598r2 = C3259i.m13833a(151);

    /* renamed from: s2 */
    public static final long f18604s2 = C3259i.m13833a(152);

    /* renamed from: t2 */
    public static final long f18610t2 = C3259i.m13833a(153);

    /* renamed from: u2 */
    public static final long f18616u2 = C3259i.m13833a(154);

    /* renamed from: v2 */
    public static final long f18622v2 = C3259i.m13833a(155);

    /* renamed from: w2 */
    public static final long f18628w2 = C3259i.m13833a(156);

    /* renamed from: x2 */
    public static final long f18634x2 = C3259i.m13833a(157);

    /* renamed from: y2 */
    public static final long f18640y2 = C3259i.m13833a(158);

    /* renamed from: z2 */
    public static final long f18646z2 = C3259i.m13833a(159);

    /* renamed from: A2 */
    public static final long f18364A2 = C3259i.m13833a(160);

    /* renamed from: B2 */
    public static final long f18370B2 = C3259i.m13833a(161);

    /* renamed from: C2 */
    public static final long f18376C2 = C3259i.m13833a(162);

    /* renamed from: D2 */
    public static final long f18382D2 = C3259i.m13833a(163);

    /* renamed from: E2 */
    public static final long f18387E2 = C3259i.m13833a(WebSocketProtocol.PAYLOAD_SHORT);

    /* renamed from: F2 */
    public static final long f18392F2 = C3259i.m13833a(127);

    /* renamed from: G2 */
    public static final long f18397G2 = C3259i.m13833a(85);

    /* renamed from: H2 */
    public static final long f18402H2 = C3259i.m13833a(86);

    /* renamed from: I2 */
    public static final long f18407I2 = C3259i.m13833a(130);

    /* renamed from: J2 */
    public static final long f18412J2 = C3259i.m13833a(87);

    /* renamed from: K2 */
    public static final long f18417K2 = C3259i.m13833a(88);

    /* renamed from: L2 */
    public static final long f18422L2 = C3259i.m13833a(89);

    /* renamed from: M2 */
    public static final long f18427M2 = C3259i.m13833a(90);

    /* renamed from: N2 */
    public static final long f18432N2 = C3259i.m13833a(128);

    /* renamed from: O2 */
    public static final long f18437O2 = C3259i.m13833a(222);

    /* renamed from: P2 */
    public static final long f18442P2 = C3259i.m13833a(129);

    /* renamed from: Q2 */
    public static final long f18447Q2 = C3259i.m13833a(226);

    /* renamed from: R2 */
    public static final long f18452R2 = C3259i.m13833a(272);

    /* renamed from: S2 */
    public static final long f18457S2 = C3259i.m13833a(273);

    /* renamed from: T2 */
    public static final long f18462T2 = C3259i.m13833a(274);

    /* renamed from: U2 */
    public static final long f18467U2 = C3259i.m13833a(275);

    /* renamed from: V2 */
    public static final long f18472V2 = C3259i.m13833a(91);

    /* renamed from: W2 */
    public static final long f18477W2 = C3259i.m13833a(164);

    /* renamed from: X2 */
    public static final long f18482X2 = C3259i.m13833a(165);

    /* renamed from: Y2 */
    public static final long f18487Y2 = C3259i.m13833a(166);

    /* renamed from: Z2 */
    public static final long f18492Z2 = C3259i.m13833a(167);

    /* renamed from: a3 */
    public static final long f18497a3 = C3259i.m13833a(DateTimeConstants.HOURS_PER_WEEK);

    /* renamed from: b3 */
    public static final long f18503b3 = C3259i.m13833a(169);

    /* renamed from: c3 */
    public static final long f18509c3 = C3259i.m13833a(170);

    /* renamed from: d3 */
    public static final long f18515d3 = C3259i.m13833a(171);

    /* renamed from: e3 */
    public static final long f18521e3 = C3259i.m13833a(MapConstants.MAP_PADDING);

    /* renamed from: f3 */
    public static final long f18527f3 = C3259i.m13833a(173);

    /* renamed from: g3 */
    public static final long f18533g3 = C3259i.m13833a(174);

    /* renamed from: h3 */
    public static final long f18539h3 = C3259i.m13833a(175);

    /* renamed from: i3 */
    public static final long f18545i3 = C3259i.m13833a(176);

    /* renamed from: j3 */
    public static final long f18551j3 = C3259i.m13833a(177);

    /* renamed from: k3 */
    public static final long f18557k3 = C3259i.m13833a(178);

    /* renamed from: l3 */
    public static final long f18563l3 = C3259i.m13833a(179);

    /* renamed from: m3 */
    public static final long f18569m3 = C3259i.m13833a(180);

    /* renamed from: n3 */
    public static final long f18575n3 = C3259i.m13833a(181);

    /* renamed from: o3 */
    public static final long f18581o3 = C3259i.m13833a(182);

    /* renamed from: p3 */
    public static final long f18587p3 = C3259i.m13833a(183);

    /* renamed from: q3 */
    public static final long f18593q3 = C3259i.m13833a(184);

    /* renamed from: r3 */
    public static final long f18599r3 = C3259i.m13833a(185);

    /* renamed from: s3 */
    public static final long f18605s3 = C3259i.m13833a(186);

    /* renamed from: t3 */
    public static final long f18611t3 = C3259i.m13833a(187);

    /* renamed from: u3 */
    public static final long f18617u3 = C3259i.m13833a(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_TC_STRING_EXPIRED);

    /* renamed from: v3 */
    public static final long f18623v3 = C3259i.m13833a(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_CONSENT_EXPIRED);

    /* renamed from: w3 */
    public static final long f18629w3 = C3259i.m13833a(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SERVICE_SPECIFIC_OFF);

    /* renamed from: x3 */
    public static final long f18635x3 = C3259i.m13833a(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SYNC_FAILED);

    /* renamed from: y3 */
    public static final long f18641y3 = C3259i.m13833a(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_BACKWARD_COMPATIBILITY);

    /* renamed from: z3 */
    public static final long f18647z3 = C3259i.m13833a(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_MOVED_REGION);

    /* renamed from: A3 */
    public static final long f18365A3 = C3259i.m13833a(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED);

    /* renamed from: B3 */
    public static final long f18371B3 = C3259i.m13833a(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_NEW_GROUP_ADDED);

    /* renamed from: C3 */
    public static final long f18377C3 = C3259i.m13833a(212);

    /* renamed from: D3 */
    public static final long f18383D3 = C3259i.m13833a(213);

    /* renamed from: E3 */
    public static final long f18388E3 = C3259i.m13833a(214);

    /* renamed from: F3 */
    public static final long f18393F3 = C3259i.m13833a(215);

    /* renamed from: G3 */
    public static final long f18398G3 = C3259i.m13833a(216);

    /* renamed from: H3 */
    public static final long f18403H3 = C3259i.m13833a(217);

    /* renamed from: I3 */
    public static final long f18408I3 = C3259i.m13833a(218);

    /* renamed from: J3 */
    public static final long f18413J3 = C3259i.m13833a(PhoneLaunchActivity.RequestCodeConstants.LOYALTY_HISTORY_REQUEST_CODE);

    /* renamed from: K3 */
    public static final long f18418K3 = C3259i.m13833a(PhoneLaunchActivity.RequestCodeConstants.LEARN_MORE_ABOUT_LOYALTY_REQUEST_CODE);

    /* renamed from: L3 */
    public static final long f18423L3 = C3259i.m13833a(221);

    /* renamed from: M3 */
    public static final long f18428M3 = C3259i.m13833a(223);

    /* renamed from: N3 */
    public static final long f18433N3 = C3259i.m13833a(224);

    /* renamed from: O3 */
    public static final long f18438O3 = C3259i.m13833a(276);

    /* renamed from: P3 */
    public static final long f18443P3 = C3259i.m13833a(225);

    /* renamed from: Q3 */
    public static final long f18448Q3 = C3259i.m13833a(229);

    /* renamed from: R3 */
    public static final long f18453R3 = C3259i.m13833a(230);

    /* renamed from: S3 */
    public static final long f18458S3 = C3259i.m13833a(MFADialogViewModel.CHALLENGE);

    /* renamed from: T3 */
    public static final long f18463T3 = C3259i.m13833a(232);

    /* renamed from: U3 */
    public static final long f18468U3 = C3259i.m13833a(233);

    /* renamed from: V3 */
    public static final long f18473V3 = C3259i.m13833a(234);

    /* renamed from: W3 */
    public static final long f18478W3 = C3259i.m13833a(235);

    /* renamed from: X3 */
    public static final long f18483X3 = C3259i.m13833a(236);

    /* renamed from: Y3 */
    public static final long f18488Y3 = C3259i.m13833a(237);

    /* renamed from: Z3 */
    public static final long f18493Z3 = C3259i.m13833a(238);

    /* renamed from: a4 */
    public static final long f18498a4 = C3259i.m13833a(239);

    /* renamed from: b4 */
    public static final long f18504b4 = C3259i.m13833a(240);

    /* renamed from: c4 */
    public static final long f18510c4 = C3259i.m13833a(241);

    /* renamed from: d4 */
    public static final long f18516d4 = C3259i.m13833a(242);

    /* renamed from: e4 */
    public static final long f18522e4 = C3259i.m13833a(243);

    /* renamed from: f4 */
    public static final long f18528f4 = C3259i.m13833a(244);

    /* renamed from: g4 */
    public static final long f18534g4 = C3259i.m13833a(245);

    /* renamed from: h4 */
    public static final long f18540h4 = C3259i.m13833a(246);

    /* renamed from: i4 */
    public static final long f18546i4 = C3259i.m13833a(247);

    /* renamed from: j4 */
    public static final long f18552j4 = C3259i.m13833a(248);

    /* renamed from: k4 */
    public static final long f18558k4 = C3259i.m13833a(249);

    /* renamed from: l4 */
    public static final long f18564l4 = C3259i.m13833a(Constants.SWIPE_THRESHOLD_VELOCITY);

    /* renamed from: m4 */
    public static final long f18570m4 = C3259i.m13833a(251);

    /* renamed from: n4 */
    public static final long f18576n4 = C3259i.m13833a(252);

    /* renamed from: o4 */
    public static final long f18582o4 = C3259i.m13833a(253);

    /* renamed from: p4 */
    public static final long f18588p4 = C3259i.m13833a(254);

    /* renamed from: q4 */
    public static final long f18594q4 = C3259i.m13833a(SuggestionResultType.REGION);

    /* renamed from: r4 */
    public static final long f18600r4 = C3259i.m13833a(256);

    /* renamed from: s4 */
    public static final long f18606s4 = C3259i.m13833a(257);

    /* renamed from: t4 */
    public static final long f18612t4 = C3259i.m13833a(258);

    /* renamed from: u4 */
    public static final long f18618u4 = C3259i.m13833a(264);

    /* renamed from: v4 */
    public static final long f18624v4 = C3259i.m13833a(265);

    /* renamed from: w4 */
    public static final long f18630w4 = C3259i.m13833a(266);

    /* renamed from: x4 */
    public static final long f18636x4 = C3259i.m13833a(267);

    /* renamed from: y4 */
    public static final long f18642y4 = C3259i.m13833a(284);

    /* renamed from: z4 */
    public static final long f18648z4 = C3259i.m13833a(285);

    /* renamed from: A4 */
    public static final long f18366A4 = C3259i.m13833a(286);

    /* renamed from: B4 */
    public static final long f18372B4 = C3259i.m13833a(287);

    /* renamed from: C4 */
    public static final long f18378C4 = C3259i.m13833a(288);

    /* compiled from: Key.android.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u0010\u000b\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001d\u0010\r\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001d\u0010\u000f\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u001d\u0010\u0011\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u001d\u0010\u0013\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u001d\u0010\u0015\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u001d\u0010\u0017\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u001d\u0010\u0019\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u001d\u0010\u001b\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u001c\u0010\bR\u001d\u0010\u001d\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001d\u0010\u0006\u001a\u0004\b\u001e\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001f"}, m122960d2 = {"Landroidx/compose/ui/input/key/b$a;", "", "<init>", "()V", "Landroidx/compose/ui/input/key/b;", "Back", "J", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()J", "DirectionUp", PhoneLaunchActivity.TAG, "DirectionDown", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "DirectionLeft", "d", "DirectionRight", "e", "DirectionCenter", "b", "Tab", "l", "Enter", "g", "Escape", "h", "PageUp", "k", "PageDown", "j", "NumPadEnter", "i", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.input.key.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final long m13797a() {
            return C3252b.f18529g;
        }

        /* renamed from: b */
        public final long m13798b() {
            return C3252b.f18625w;
        }

        /* renamed from: c */
        public final long m13799c() {
            return C3252b.f18607t;
        }

        /* renamed from: d */
        public final long m13800d() {
            return C3252b.f18613u;
        }

        /* renamed from: e */
        public final long m13801e() {
            return C3252b.f18619v;
        }

        /* renamed from: f */
        public final long m13802f() {
            return C3252b.f18601s;
        }

        /* renamed from: g */
        public final long m13803g() {
            return C3252b.f18395G0;
        }

        /* renamed from: h */
        public final long m13804h() {
            return C3252b.f18410J0;
        }

        /* renamed from: i */
        public final long m13805i() {
            return C3252b.f18364A2;
        }

        /* renamed from: j */
        public final long m13806j() {
            return C3252b.f18579o1;
        }

        /* renamed from: k */
        public final long m13807k() {
            return C3252b.f18573n1;
        }

        /* renamed from: l */
        public final long m13808l() {
            return C3252b.f18368B0;
        }

        public Companion() {
        }
    }

    public /* synthetic */ C3252b(long j14) {
        this.keyCode = j14;
    }

    /* renamed from: m */
    public static final /* synthetic */ C3252b m13790m(long j14) {
        return new C3252b(j14);
    }

    /* renamed from: o */
    public static boolean m13792o(long j14, Object obj) {
        return (obj instanceof C3252b) && j14 == ((C3252b) obj).getKeyCode();
    }

    /* renamed from: p */
    public static final boolean m13793p(long j14, long j15) {
        return j14 == j15;
    }

    /* renamed from: q */
    public static int m13794q(long j14) {
        return Long.hashCode(j14);
    }

    @NotNull
    /* renamed from: r */
    public static String m13795r(long j14) {
        return "Key code: " + j14;
    }

    public boolean equals(Object obj) {
        return m13792o(this.keyCode, obj);
    }

    public int hashCode() {
        return m13794q(this.keyCode);
    }

    /* renamed from: s, reason: from getter */
    public final /* synthetic */ long getKeyCode() {
        return this.keyCode;
    }

    @NotNull
    public String toString() {
        return m13795r(this.keyCode);
    }

    /* renamed from: n */
    public static long m13791n(long j14) {
        return j14;
    }
}
