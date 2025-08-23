package p529q6;

import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import androidx.media3.common.util.C4204q;
import androidx.media3.common.util.C4212y;
import com.expedia.account.signin.viewmodel.MFADialogViewModel;
import com.expedia.android.foundation.remotelogger.model.ConfigurationKt;
import com.expedia.bookings.androidcommon.snackbar.SnackbarViewModelKt;
import com.expedia.bookings.data.SuggestionResultType;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import p037b6.C6071g;
import p037b6.C6076i0;
import p037b6.C6088o0;
import p037b6.InterfaceC6078j0;
import p037b6.InterfaceC6086n0;
import p037b6.InterfaceC6091q;
import p037b6.InterfaceC6093r;
import p037b6.InterfaceC6095s;
import p037b6.InterfaceC6098v;
import p200e5.C24011i;
import p200e5.C24013j;
import p279h5.C31361a;
import p664v6.C77311t;
import p664v6.InterfaceC77309r;

/* compiled from: MatroskaExtractor.java */
/* renamed from: q6.e */
/* loaded from: classes12.dex */
public class C62006e implements InterfaceC6091q {

    /* renamed from: e0 */
    @Deprecated
    public static final InterfaceC6098v f246451e0 = new InterfaceC6098v() { // from class: q6.d
        @Override // p037b6.InterfaceC6098v
        /* renamed from: d */
        public final InterfaceC6091q[] mo27002d() {
            return C62006e.m193324c();
        }
    };

    /* renamed from: f0 */
    public static final byte[] f246452f0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};

    /* renamed from: g0 */
    public static final byte[] f246453g0 = C4197k0.m19303w0("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");

    /* renamed from: h0 */
    public static final byte[] f246454h0 = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};

    /* renamed from: i0 */
    public static final byte[] f246455i0 = {87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};

    /* renamed from: j0 */
    public static final UUID f246456j0 = new UUID(72057594037932032L, -9223371306706625679L);

    /* renamed from: k0 */
    public static final Map<String, Integer> f246457k0;

    /* renamed from: A */
    public boolean f246458A;

    /* renamed from: B */
    public long f246459B;

    /* renamed from: C */
    public long f246460C;

    /* renamed from: D */
    public long f246461D;

    /* renamed from: E */
    public C4204q f246462E;

    /* renamed from: F */
    public C4204q f246463F;

    /* renamed from: G */
    public boolean f246464G;

    /* renamed from: H */
    public boolean f246465H;

    /* renamed from: I */
    public int f246466I;

    /* renamed from: J */
    public long f246467J;

    /* renamed from: K */
    public long f246468K;

    /* renamed from: L */
    public int f246469L;

    /* renamed from: M */
    public int f246470M;

    /* renamed from: N */
    public int[] f246471N;

    /* renamed from: O */
    public int f246472O;

    /* renamed from: P */
    public int f246473P;

    /* renamed from: Q */
    public int f246474Q;

    /* renamed from: R */
    public int f246475R;

    /* renamed from: S */
    public boolean f246476S;

    /* renamed from: T */
    public long f246477T;

    /* renamed from: U */
    public int f246478U;

    /* renamed from: V */
    public int f246479V;

    /* renamed from: W */
    public int f246480W;

    /* renamed from: X */
    public boolean f246481X;

    /* renamed from: Y */
    public boolean f246482Y;

    /* renamed from: Z */
    public boolean f246483Z;

    /* renamed from: a */
    public final InterfaceC62004c f246484a;

    /* renamed from: a0 */
    public int f246485a0;

    /* renamed from: b */
    public final C62008g f246486b;

    /* renamed from: b0 */
    public byte f246487b0;

    /* renamed from: c */
    public final SparseArray<c> f246488c;

    /* renamed from: c0 */
    public boolean f246489c0;

    /* renamed from: d */
    public final boolean f246490d;

    /* renamed from: d0 */
    public InterfaceC6095s f246491d0;

    /* renamed from: e */
    public final boolean f246492e;

    /* renamed from: f */
    public final InterfaceC77309r.a f246493f;

    /* renamed from: g */
    public final C4212y f246494g;

    /* renamed from: h */
    public final C4212y f246495h;

    /* renamed from: i */
    public final C4212y f246496i;

    /* renamed from: j */
    public final C4212y f246497j;

    /* renamed from: k */
    public final C4212y f246498k;

    /* renamed from: l */
    public final C4212y f246499l;

    /* renamed from: m */
    public final C4212y f246500m;

    /* renamed from: n */
    public final C4212y f246501n;

    /* renamed from: o */
    public final C4212y f246502o;

    /* renamed from: p */
    public final C4212y f246503p;

    /* renamed from: q */
    public ByteBuffer f246504q;

    /* renamed from: r */
    public long f246505r;

    /* renamed from: s */
    public long f246506s;

    /* renamed from: t */
    public long f246507t;

    /* renamed from: u */
    public long f246508u;

    /* renamed from: v */
    public long f246509v;

    /* renamed from: w */
    public c f246510w;

    /* renamed from: x */
    public boolean f246511x;

    /* renamed from: y */
    public int f246512y;

    /* renamed from: z */
    public long f246513z;

    /* compiled from: MatroskaExtractor.java */
    /* renamed from: q6.e$b */
    public final class b implements InterfaceC62003b {
        public b() {
        }

        @Override // p529q6.InterfaceC62003b
        /* renamed from: a */
        public void mo193315a(int i14) throws ParserException {
            C62006e.this.m193348p(i14);
        }

        @Override // p529q6.InterfaceC62003b
        /* renamed from: b */
        public void mo193316b(int i14, double d14) throws ParserException {
            C62006e.this.m193350s(i14, d14);
        }

        @Override // p529q6.InterfaceC62003b
        /* renamed from: c */
        public void mo193317c(int i14, int i15, InterfaceC6093r interfaceC6093r) throws IOException {
            C62006e.this.m193345m(i14, i15, interfaceC6093r);
        }

        @Override // p529q6.InterfaceC62003b
        /* renamed from: d */
        public void mo193318d(int i14, long j14) throws ParserException {
            C62006e.this.m193355y(i14, j14);
        }

        @Override // p529q6.InterfaceC62003b
        /* renamed from: e */
        public void mo193319e(int i14, String str) throws ParserException {
            C62006e.this.m193338H(i14, str);
        }

        @Override // p529q6.InterfaceC62003b
        /* renamed from: f */
        public void mo193320f(int i14, long j14, long j15) throws ParserException {
            C62006e.this.m193337G(i14, j14, j15);
        }

        @Override // p529q6.InterfaceC62003b
        /* renamed from: g */
        public int mo193321g(int i14) {
            return C62006e.this.m193352v(i14);
        }

        @Override // p529q6.InterfaceC62003b
        /* renamed from: h */
        public boolean mo193322h(int i14) {
            return C62006e.this.m193332A(i14);
        }
    }

    /* compiled from: MatroskaExtractor.java */
    /* renamed from: q6.e$c */
    public static final class c {

        /* renamed from: O */
        public byte[] f246529O;

        /* renamed from: U */
        public C6088o0 f246535U;

        /* renamed from: V */
        public boolean f246536V;

        /* renamed from: Y */
        public InterfaceC6086n0 f246539Y;

        /* renamed from: Z */
        public int f246540Z;

        /* renamed from: a */
        public String f246541a;

        /* renamed from: b */
        public String f246542b;

        /* renamed from: c */
        public int f246543c;

        /* renamed from: d */
        public int f246544d;

        /* renamed from: e */
        public int f246545e;

        /* renamed from: f */
        public int f246546f;

        /* renamed from: g */
        public int f246547g;

        /* renamed from: h */
        public boolean f246548h;

        /* renamed from: i */
        public byte[] f246549i;

        /* renamed from: j */
        public InterfaceC6086n0.a f246550j;

        /* renamed from: k */
        public byte[] f246551k;

        /* renamed from: l */
        public DrmInitData f246552l;

        /* renamed from: m */
        public int f246553m = -1;

        /* renamed from: n */
        public int f246554n = -1;

        /* renamed from: o */
        public int f246555o = -1;

        /* renamed from: p */
        public int f246556p = -1;

        /* renamed from: q */
        public int f246557q = -1;

        /* renamed from: r */
        public int f246558r = 0;

        /* renamed from: s */
        public int f246559s = -1;

        /* renamed from: t */
        public float f246560t = 0.0f;

        /* renamed from: u */
        public float f246561u = 0.0f;

        /* renamed from: v */
        public float f246562v = 0.0f;

        /* renamed from: w */
        public byte[] f246563w = null;

        /* renamed from: x */
        public int f246564x = -1;

        /* renamed from: y */
        public boolean f246565y = false;

        /* renamed from: z */
        public int f246566z = -1;

        /* renamed from: A */
        public int f246515A = -1;

        /* renamed from: B */
        public int f246516B = -1;

        /* renamed from: C */
        public int f246517C = 1000;

        /* renamed from: D */
        public int f246518D = 200;

        /* renamed from: E */
        public float f246519E = -1.0f;

        /* renamed from: F */
        public float f246520F = -1.0f;

        /* renamed from: G */
        public float f246521G = -1.0f;

        /* renamed from: H */
        public float f246522H = -1.0f;

        /* renamed from: I */
        public float f246523I = -1.0f;

        /* renamed from: J */
        public float f246524J = -1.0f;

        /* renamed from: K */
        public float f246525K = -1.0f;

        /* renamed from: L */
        public float f246526L = -1.0f;

        /* renamed from: M */
        public float f246527M = -1.0f;

        /* renamed from: N */
        public float f246528N = -1.0f;

        /* renamed from: P */
        public int f246530P = 1;

        /* renamed from: Q */
        public int f246531Q = -1;

        /* renamed from: R */
        public int f246532R = SnackbarViewModelKt.EGDS_TOAST_DURATION_LONG;

        /* renamed from: S */
        public long f246533S = 0;

        /* renamed from: T */
        public long f246534T = 0;

        /* renamed from: W */
        public boolean f246537W = true;

        /* renamed from: X */
        public String f246538X = "eng";

        /* renamed from: k */
        public static Pair<String, List<byte[]>> m193361k(C4212y c4212y) throws ParserException {
            try {
                c4212y.m19402V(16);
                long jM19427x = c4212y.m19427x();
                if (jM19427x == 1482049860) {
                    return new Pair<>("video/divx", null);
                }
                if (jM19427x == 859189832) {
                    return new Pair<>("video/3gpp", null);
                }
                if (jM19427x != 826496599) {
                    C4203p.m19342h("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                    return new Pair<>("video/x-unknown", null);
                }
                byte[] bArrM19408e = c4212y.m19408e();
                for (int iM19409f = c4212y.m19409f() + 20; iM19409f < bArrM19408e.length - 4; iM19409f++) {
                    if (bArrM19408e[iM19409f] == 0 && bArrM19408e[iM19409f + 1] == 0 && bArrM19408e[iM19409f + 2] == 1 && bArrM19408e[iM19409f + 3] == 15) {
                        return new Pair<>("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArrM19408e, iM19409f, bArrM19408e.length)));
                    }
                }
                throw ParserException.m18851a("Failed to find FourCC VC1 initialization data", null);
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw ParserException.m18851a("Error parsing FourCC private data", null);
            }
        }

        /* renamed from: l */
        public static boolean m193362l(C4212y c4212y) throws ParserException {
            try {
                int iM19429z = c4212y.m19429z();
                if (iM19429z == 1) {
                    return true;
                }
                if (iM19429z == 65534) {
                    c4212y.m19401U(24);
                    if (c4212y.m19381A() == C62006e.f246456j0.getMostSignificantBits()) {
                        if (c4212y.m19381A() == C62006e.f246456j0.getLeastSignificantBits()) {
                            return true;
                        }
                    }
                }
                return false;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw ParserException.m18851a("Error parsing MS/ACM codec private", null);
            }
        }

        /* renamed from: m */
        public static List<byte[]> m193363m(byte[] bArr) throws ParserException {
            int i14;
            int i15;
            try {
                if (bArr[0] != 2) {
                    throw ParserException.m18851a("Error parsing vorbis codec private", null);
                }
                int i16 = 0;
                int i17 = 1;
                while (true) {
                    i14 = bArr[i17];
                    if ((i14 & SuggestionResultType.REGION) != 255) {
                        break;
                    }
                    i16 += SuggestionResultType.REGION;
                    i17++;
                }
                int i18 = i17 + 1;
                int i19 = i16 + (i14 & SuggestionResultType.REGION);
                int i24 = 0;
                while (true) {
                    i15 = bArr[i18];
                    if ((i15 & SuggestionResultType.REGION) != 255) {
                        break;
                    }
                    i24 += SuggestionResultType.REGION;
                    i18++;
                }
                int i25 = i18 + 1;
                int i26 = i24 + (i15 & SuggestionResultType.REGION);
                if (bArr[i25] != 1) {
                    throw ParserException.m18851a("Error parsing vorbis codec private", null);
                }
                byte[] bArr2 = new byte[i19];
                System.arraycopy(bArr, i25, bArr2, 0, i19);
                int i27 = i25 + i19;
                if (bArr[i27] != 3) {
                    throw ParserException.m18851a("Error parsing vorbis codec private", null);
                }
                int i28 = i27 + i26;
                if (bArr[i28] != 5) {
                    throw ParserException.m18851a("Error parsing vorbis codec private", null);
                }
                byte[] bArr3 = new byte[bArr.length - i28];
                System.arraycopy(bArr, i28, bArr3, 0, bArr.length - i28);
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(bArr2);
                arrayList.add(bArr3);
                return arrayList;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw ParserException.m18851a("Error parsing vorbis codec private", null);
            }
        }

        /* renamed from: f */
        public final void m193364f() {
            C4176a.m19074e(this.f246539Y);
        }

        /* renamed from: g */
        public final byte[] m193365g(String str) throws ParserException {
            byte[] bArr = this.f246551k;
            if (bArr != null) {
                return bArr;
            }
            throw ParserException.m18851a("Missing CodecPrivate for codec " + str, null);
        }

        /* renamed from: h */
        public final byte[] m193366h() {
            if (this.f246519E == -1.0f || this.f246520F == -1.0f || this.f246521G == -1.0f || this.f246522H == -1.0f || this.f246523I == -1.0f || this.f246524J == -1.0f || this.f246525K == -1.0f || this.f246526L == -1.0f || this.f246527M == -1.0f || this.f246528N == -1.0f) {
                return null;
            }
            byte[] bArr = new byte[25];
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            byteBufferOrder.put((byte) 0);
            byteBufferOrder.putShort((short) ((this.f246519E * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f246520F * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f246521G * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f246522H * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f246523I * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f246524J * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f246525K * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f246526L * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) (this.f246527M + 0.5f));
            byteBufferOrder.putShort((short) (this.f246528N + 0.5f));
            byteBufferOrder.putShort((short) this.f246517C);
            byteBufferOrder.putShort((short) this.f246518D);
            return bArr;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Removed duplicated region for block: B:213:0x0435  */
        /* JADX WARN: Removed duplicated region for block: B:218:0x044e  */
        /* JADX WARN: Removed duplicated region for block: B:219:0x0450  */
        /* JADX WARN: Removed duplicated region for block: B:222:0x045d  */
        /* JADX WARN: Removed duplicated region for block: B:223:0x046f  */
        /* JADX WARN: Removed duplicated region for block: B:289:0x0599  */
        /* JADX WARN: Removed duplicated region for block: B:4:0x0015  */
        /* renamed from: i */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void m193367i(p037b6.InterfaceC6095s r19, int r20) throws androidx.media3.common.ParserException {
            /*
                Method dump skipped, instructions count: 1710
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p529q6.C62006e.c.m193367i(b6.s, int):void");
        }

        /* renamed from: j */
        public void m193368j() {
            C6088o0 c6088o0 = this.f246535U;
            if (c6088o0 != null) {
                c6088o0.m27027a(this.f246539Y, this.f246550j);
            }
        }

        /* renamed from: n */
        public void m193369n() {
            C6088o0 c6088o0 = this.f246535U;
            if (c6088o0 != null) {
                c6088o0.m27028b();
            }
        }

        /* renamed from: o */
        public final boolean m193370o(boolean z14) {
            return "A_OPUS".equals(this.f246542b) ? z14 : this.f246546f > 0;
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("htc_video_rotA-000", 0);
        map.put("htc_video_rotA-090", 90);
        map.put("htc_video_rotA-180", 180);
        map.put("htc_video_rotA-270", 270);
        f246457k0 = Collections.unmodifiableMap(map);
    }

    public C62006e(InterfaceC77309r.a aVar, int i14) {
        this(new C62002a(), i14, aVar);
    }

    /* renamed from: F */
    public static void m193323F(String str, long j14, byte[] bArr) {
        byte[] bArrM193330t;
        int i14;
        str.getClass();
        switch (str) {
            case "S_TEXT/ASS":
                bArrM193330t = m193330t(j14, "%01d:%02d:%02d:%02d", ConfigurationKt.DEFAULT_LOG_DISPATCH_DELAY);
                i14 = 21;
                break;
            case "S_TEXT/WEBVTT":
                bArrM193330t = m193330t(j14, "%02d:%02d:%02d.%03d", 1000L);
                i14 = 25;
                break;
            case "S_TEXT/UTF8":
                bArrM193330t = m193330t(j14, "%02d:%02d:%02d,%03d", 1000L);
                i14 = 19;
                break;
            default:
                throw new IllegalArgumentException();
        }
        System.arraycopy(bArrM193330t, 0, bArr, i14, bArrM193330t.length);
    }

    /* renamed from: c */
    public static /* synthetic */ InterfaceC6091q[] m193324c() {
        return new InterfaceC6091q[]{new C62006e(InterfaceC77309r.a.f314111a, 2)};
    }

    /* renamed from: l */
    private void m193328l() {
        C4176a.m19078i(this.f246491d0);
    }

    /* renamed from: q */
    public static int[] m193329q(int[] iArr, int i14) {
        return iArr == null ? new int[i14] : iArr.length >= i14 ? iArr : new int[Math.max(iArr.length * 2, i14)];
    }

    /* renamed from: t */
    public static byte[] m193330t(long j14, String str, long j15) {
        C4176a.m19070a(j14 != -9223372036854775807L);
        int i14 = (int) (j14 / 3600000000L);
        long j16 = j14 - (i14 * 3600000000L);
        int i15 = (int) (j16 / 60000000);
        long j17 = j16 - (i15 * 60000000);
        int i16 = (int) (j17 / 1000000);
        return C4197k0.m19303w0(String.format(Locale.US, str, Integer.valueOf(i14), Integer.valueOf(i15), Integer.valueOf(i16), Integer.valueOf((int) ((j17 - (i16 * 1000000)) / j15))));
    }

    /* renamed from: z */
    public static boolean m193331z(String str) {
        str.getClass();
        switch (str) {
            case "V_MPEG4/ISO/AP":
            case "V_MPEG4/ISO/SP":
            case "A_MS/ACM":
            case "A_TRUEHD":
            case "A_VORBIS":
            case "A_MPEG/L2":
            case "A_MPEG/L3":
            case "V_MS/VFW/FOURCC":
            case "S_DVBSUB":
            case "V_MPEG4/ISO/ASP":
            case "V_MPEG4/ISO/AVC":
            case "S_VOBSUB":
            case "A_DTS/LOSSLESS":
            case "A_AAC":
            case "A_AC3":
            case "A_DTS":
            case "V_AV1":
            case "V_VP8":
            case "V_VP9":
            case "S_HDMV/PGS":
            case "V_THEORA":
            case "A_DTS/EXPRESS":
            case "A_PCM/FLOAT/IEEE":
            case "A_PCM/INT/BIG":
            case "A_PCM/INT/LIT":
            case "S_TEXT/ASS":
            case "V_MPEGH/ISO/HEVC":
            case "S_TEXT/WEBVTT":
            case "S_TEXT/UTF8":
            case "V_MPEG2":
            case "A_EAC3":
            case "A_FLAC":
            case "A_OPUS":
                return true;
            default:
                return false;
        }
    }

    /* renamed from: A */
    public boolean m193332A(int i14) {
        return i14 == 357149030 || i14 == 524531317 || i14 == 475249515 || i14 == 374648427;
    }

    /* renamed from: B */
    public final boolean m193333B(C6076i0 c6076i0, long j14) {
        if (this.f246458A) {
            this.f246460C = j14;
            c6076i0.f31821a = this.f246459B;
            this.f246458A = false;
            return true;
        }
        if (this.f246511x) {
            long j15 = this.f246460C;
            if (j15 != -1) {
                c6076i0.f31821a = j15;
                this.f246460C = -1L;
                return true;
            }
        }
        return false;
    }

    /* renamed from: C */
    public final void m193334C(InterfaceC6093r interfaceC6093r, int i14) throws IOException {
        if (this.f246496i.m19410g() >= i14) {
            return;
        }
        if (this.f246496i.m19405b() < i14) {
            C4212y c4212y = this.f246496i;
            c4212y.m19406c(Math.max(c4212y.m19405b() * 2, i14));
        }
        interfaceC6093r.readFully(this.f246496i.m19408e(), this.f246496i.m19410g(), i14 - this.f246496i.m19410g());
        this.f246496i.m19400T(i14);
    }

    /* renamed from: D */
    public final void m193335D() {
        this.f246478U = 0;
        this.f246479V = 0;
        this.f246480W = 0;
        this.f246481X = false;
        this.f246482Y = false;
        this.f246483Z = false;
        this.f246485a0 = 0;
        this.f246487b0 = (byte) 0;
        this.f246489c0 = false;
        this.f246499l.m19397Q(0);
    }

    /* renamed from: E */
    public final long m193336E(long j14) throws ParserException {
        long j15 = this.f246507t;
        if (j15 != -9223372036854775807L) {
            return C4197k0.m19247d1(j14, j15, 1000L);
        }
        throw ParserException.m18851a("Can't scale timecode prior to timecodeScale being set.", null);
    }

    /* renamed from: G */
    public void m193337G(int i14, long j14, long j15) throws ParserException {
        m193328l();
        if (i14 == 160) {
            this.f246476S = false;
            this.f246477T = 0L;
            return;
        }
        if (i14 == 174) {
            this.f246510w = new c();
            return;
        }
        if (i14 == 187) {
            this.f246464G = false;
            return;
        }
        if (i14 == 19899) {
            this.f246512y = -1;
            this.f246513z = -1L;
            return;
        }
        if (i14 == 20533) {
            m193351u(i14).f246548h = true;
            return;
        }
        if (i14 == 21968) {
            m193351u(i14).f246565y = true;
            return;
        }
        if (i14 == 408125543) {
            long j16 = this.f246506s;
            if (j16 != -1 && j16 != j14) {
                throw ParserException.m18851a("Multiple Segment elements not supported", null);
            }
            this.f246506s = j14;
            this.f246505r = j15;
            return;
        }
        if (i14 == 475249515) {
            this.f246462E = new C4204q();
            this.f246463F = new C4204q();
        } else if (i14 == 524531317 && !this.f246511x) {
            if (this.f246490d && this.f246459B != -1) {
                this.f246458A = true;
            } else {
                this.f246491d0.mo21244a(new InterfaceC6078j0.b(this.f246509v));
                this.f246511x = true;
            }
        }
    }

    /* renamed from: H */
    public void m193338H(int i14, String str) throws ParserException {
        if (i14 == 134) {
            m193351u(i14).f246542b = str;
            return;
        }
        if (i14 != 17026) {
            if (i14 == 21358) {
                m193351u(i14).f246541a = str;
                return;
            } else {
                if (i14 != 2274716) {
                    return;
                }
                m193351u(i14).f246538X = str;
                return;
            }
        }
        if ("webm".equals(str) || "matroska".equals(str)) {
            return;
        }
        throw ParserException.m18851a("DocType " + str + " not supported", null);
    }

    /* renamed from: I */
    public final int m193339I(InterfaceC6093r interfaceC6093r, c cVar, int i14, boolean z14) throws IOException {
        int i15;
        if ("S_TEXT/UTF8".equals(cVar.f246542b)) {
            m193340J(interfaceC6093r, f246452f0, i14);
            return m193349r();
        }
        if ("S_TEXT/ASS".equals(cVar.f246542b)) {
            m193340J(interfaceC6093r, f246454h0, i14);
            return m193349r();
        }
        if ("S_TEXT/WEBVTT".equals(cVar.f246542b)) {
            m193340J(interfaceC6093r, f246455i0, i14);
            return m193349r();
        }
        InterfaceC6086n0 interfaceC6086n0 = cVar.f246539Y;
        if (!this.f246481X) {
            if (cVar.f246548h) {
                this.f246474Q &= -1073741825;
                if (!this.f246482Y) {
                    interfaceC6093r.readFully(this.f246496i.m19408e(), 0, 1);
                    this.f246478U++;
                    if ((this.f246496i.m19408e()[0] & 128) == 128) {
                        throw ParserException.m18851a("Extension bit is set in signal byte", null);
                    }
                    this.f246487b0 = this.f246496i.m19408e()[0];
                    this.f246482Y = true;
                }
                byte b14 = this.f246487b0;
                if ((b14 & 1) == 1) {
                    boolean z15 = (b14 & 2) == 2;
                    this.f246474Q |= 1073741824;
                    if (!this.f246489c0) {
                        interfaceC6093r.readFully(this.f246501n.m19408e(), 0, 8);
                        this.f246478U += 8;
                        this.f246489c0 = true;
                        this.f246496i.m19408e()[0] = (byte) ((z15 ? 128 : 0) | 8);
                        this.f246496i.m19401U(0);
                        interfaceC6086n0.mo21324a(this.f246496i, 1, 1);
                        this.f246479V++;
                        this.f246501n.m19401U(0);
                        interfaceC6086n0.mo21324a(this.f246501n, 8, 1);
                        this.f246479V += 8;
                    }
                    if (z15) {
                        if (!this.f246483Z) {
                            interfaceC6093r.readFully(this.f246496i.m19408e(), 0, 1);
                            this.f246478U++;
                            this.f246496i.m19401U(0);
                            this.f246485a0 = this.f246496i.m19388H();
                            this.f246483Z = true;
                        }
                        int i16 = this.f246485a0 * 4;
                        this.f246496i.m19397Q(i16);
                        interfaceC6093r.readFully(this.f246496i.m19408e(), 0, i16);
                        this.f246478U += i16;
                        short s14 = (short) ((this.f246485a0 / 2) + 1);
                        int i17 = (s14 * 6) + 2;
                        ByteBuffer byteBuffer = this.f246504q;
                        if (byteBuffer == null || byteBuffer.capacity() < i17) {
                            this.f246504q = ByteBuffer.allocate(i17);
                        }
                        this.f246504q.position(0);
                        this.f246504q.putShort(s14);
                        int i18 = 0;
                        int i19 = 0;
                        while (true) {
                            i15 = this.f246485a0;
                            if (i18 >= i15) {
                                break;
                            }
                            int iM19392L = this.f246496i.m19392L();
                            if (i18 % 2 == 0) {
                                this.f246504q.putShort((short) (iM19392L - i19));
                            } else {
                                this.f246504q.putInt(iM19392L - i19);
                            }
                            i18++;
                            i19 = iM19392L;
                        }
                        int i24 = (i14 - this.f246478U) - i19;
                        if (i15 % 2 == 1) {
                            this.f246504q.putInt(i24);
                        } else {
                            this.f246504q.putShort((short) i24);
                            this.f246504q.putInt(0);
                        }
                        this.f246502o.m19399S(this.f246504q.array(), i17);
                        interfaceC6086n0.mo21324a(this.f246502o, i17, 1);
                        this.f246479V += i17;
                    }
                }
            } else {
                byte[] bArr = cVar.f246549i;
                if (bArr != null) {
                    this.f246499l.m19399S(bArr, bArr.length);
                }
            }
            if (cVar.m193370o(z14)) {
                this.f246474Q |= 268435456;
                this.f246503p.m19397Q(0);
                int iM19410g = (this.f246499l.m19410g() + i14) - this.f246478U;
                this.f246496i.m19397Q(4);
                this.f246496i.m19408e()[0] = (byte) ((iM19410g >> 24) & SuggestionResultType.REGION);
                this.f246496i.m19408e()[1] = (byte) ((iM19410g >> 16) & SuggestionResultType.REGION);
                this.f246496i.m19408e()[2] = (byte) ((iM19410g >> 8) & SuggestionResultType.REGION);
                this.f246496i.m19408e()[3] = (byte) (iM19410g & SuggestionResultType.REGION);
                interfaceC6086n0.mo21324a(this.f246496i, 4, 2);
                this.f246479V += 4;
            }
            this.f246481X = true;
        }
        int iM19410g2 = i14 + this.f246499l.m19410g();
        if (!"V_MPEG4/ISO/AVC".equals(cVar.f246542b) && !"V_MPEGH/ISO/HEVC".equals(cVar.f246542b)) {
            if (cVar.f246535U != null) {
                C4176a.m19076g(this.f246499l.m19410g() == 0);
                cVar.f246535U.m27030d(interfaceC6093r);
            }
            while (true) {
                int i25 = this.f246478U;
                if (i25 >= iM19410g2) {
                    break;
                }
                int iM193341K = m193341K(interfaceC6093r, interfaceC6086n0, iM19410g2 - i25);
                this.f246478U += iM193341K;
                this.f246479V += iM193341K;
            }
        } else {
            byte[] bArrM19408e = this.f246495h.m19408e();
            bArrM19408e[0] = 0;
            bArrM19408e[1] = 0;
            bArrM19408e[2] = 0;
            int i26 = cVar.f246540Z;
            int i27 = 4 - i26;
            while (this.f246478U < iM19410g2) {
                int i28 = this.f246480W;
                if (i28 == 0) {
                    m193342L(interfaceC6093r, bArrM19408e, i27, i26);
                    this.f246478U += i26;
                    this.f246495h.m19401U(0);
                    this.f246480W = this.f246495h.m19392L();
                    this.f246494g.m19401U(0);
                    interfaceC6086n0.m27025b(this.f246494g, 4);
                    this.f246479V += 4;
                } else {
                    int iM193341K2 = m193341K(interfaceC6093r, interfaceC6086n0, i28);
                    this.f246478U += iM193341K2;
                    this.f246479V += iM193341K2;
                    this.f246480W -= iM193341K2;
                }
            }
        }
        if ("A_VORBIS".equals(cVar.f246542b)) {
            this.f246497j.m19401U(0);
            interfaceC6086n0.m27025b(this.f246497j, 4);
            this.f246479V += 4;
        }
        return m193349r();
    }

    /* renamed from: J */
    public final void m193340J(InterfaceC6093r interfaceC6093r, byte[] bArr, int i14) throws IOException {
        int length = bArr.length + i14;
        if (this.f246500m.m19405b() < length) {
            this.f246500m.m19398R(Arrays.copyOf(bArr, length + i14));
        } else {
            System.arraycopy(bArr, 0, this.f246500m.m19408e(), 0, bArr.length);
        }
        interfaceC6093r.readFully(this.f246500m.m19408e(), bArr.length, i14);
        this.f246500m.m19401U(0);
        this.f246500m.m19400T(length);
    }

    /* renamed from: K */
    public final int m193341K(InterfaceC6093r interfaceC6093r, InterfaceC6086n0 interfaceC6086n0, int i14) throws IOException {
        int iM19404a = this.f246499l.m19404a();
        if (iM19404a <= 0) {
            return interfaceC6086n0.m27026d(interfaceC6093r, i14, false);
        }
        int iMin = Math.min(i14, iM19404a);
        interfaceC6086n0.m27025b(this.f246499l, iMin);
        return iMin;
    }

    /* renamed from: L */
    public final void m193342L(InterfaceC6093r interfaceC6093r, byte[] bArr, int i14, int i15) throws IOException {
        int iMin = Math.min(i15, this.f246499l.m19404a());
        interfaceC6093r.readFully(bArr, i14 + iMin, i15 - iMin);
        if (iMin > 0) {
            this.f246499l.m19415l(bArr, i14, iMin);
        }
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: a */
    public void mo21118a(long j14, long j15) {
        this.f246461D = -9223372036854775807L;
        this.f246466I = 0;
        this.f246484a.reset();
        this.f246486b.m193377e();
        m193335D();
        for (int i14 = 0; i14 < this.f246488c.size(); i14++) {
            this.f246488c.valueAt(i14).m193369n();
        }
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: b */
    public final void mo21119b(InterfaceC6095s interfaceC6095s) {
        this.f246491d0 = interfaceC6095s;
        if (this.f246492e) {
            interfaceC6095s = new C77311t(interfaceC6095s, this.f246493f);
        }
        this.f246491d0 = interfaceC6095s;
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: e */
    public final int mo21120e(InterfaceC6093r interfaceC6093r, C6076i0 c6076i0) throws IOException {
        this.f246465H = false;
        boolean zMo193308a = true;
        while (zMo193308a && !this.f246465H) {
            zMo193308a = this.f246484a.mo193308a(interfaceC6093r);
            if (zMo193308a && m193333B(c6076i0, interfaceC6093r.getPosition())) {
                return 1;
            }
        }
        if (zMo193308a) {
            return 0;
        }
        for (int i14 = 0; i14 < this.f246488c.size(); i14++) {
            c cVarValueAt = this.f246488c.valueAt(i14);
            cVarValueAt.m193364f();
            cVarValueAt.m193368j();
        }
        return -1;
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: g */
    public final boolean mo21121g(InterfaceC6093r interfaceC6093r) throws IOException {
        return new C62007f().m193372b(interfaceC6093r);
    }

    /* renamed from: j */
    public final void m193343j(int i14) throws ParserException {
        if (this.f246462E == null || this.f246463F == null) {
            throw ParserException.m18851a("Element " + i14 + " must be in a Cues", null);
        }
    }

    /* renamed from: k */
    public final void m193344k(int i14) throws ParserException {
        if (this.f246510w != null) {
            return;
        }
        throw ParserException.m18851a("Element " + i14 + " must be in a TrackEntry", null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: m */
    public void m193345m(int i14, int i15, InterfaceC6093r interfaceC6093r) throws IOException {
        int i16;
        int i17;
        int i18;
        int i19;
        int i24;
        long j14;
        int i25;
        int i26;
        int i27;
        InterfaceC6093r interfaceC6093r2 = interfaceC6093r;
        int i28 = 0;
        int i29 = 1;
        if (i14 != 161 && i14 != 163) {
            if (i14 == 165) {
                if (this.f246466I != 2) {
                    return;
                }
                m193354x(this.f246488c.get(this.f246472O), this.f246475R, interfaceC6093r2, i15);
                return;
            }
            if (i14 == 16877) {
                m193353w(m193351u(i14), interfaceC6093r2, i15);
                return;
            }
            if (i14 == 16981) {
                m193344k(i14);
                byte[] bArr = new byte[i15];
                this.f246510w.f246549i = bArr;
                interfaceC6093r2.readFully(bArr, 0, i15);
                return;
            }
            if (i14 == 18402) {
                byte[] bArr2 = new byte[i15];
                interfaceC6093r2.readFully(bArr2, 0, i15);
                m193351u(i14).f246550j = new InterfaceC6086n0.a(1, bArr2, 0, 0);
                return;
            }
            if (i14 == 21419) {
                Arrays.fill(this.f246498k.m19408e(), (byte) 0);
                interfaceC6093r2.readFully(this.f246498k.m19408e(), 4 - i15, i15);
                this.f246498k.m19401U(0);
                this.f246512y = (int) this.f246498k.m19390J();
                return;
            }
            if (i14 == 25506) {
                m193344k(i14);
                byte[] bArr3 = new byte[i15];
                this.f246510w.f246551k = bArr3;
                interfaceC6093r2.readFully(bArr3, 0, i15);
                return;
            }
            if (i14 != 30322) {
                throw ParserException.m18851a("Unexpected id: " + i14, null);
            }
            m193344k(i14);
            byte[] bArr4 = new byte[i15];
            this.f246510w.f246563w = bArr4;
            interfaceC6093r2.readFully(bArr4, 0, i15);
            return;
        }
        int i34 = 8;
        if (this.f246466I == 0) {
            this.f246472O = (int) this.f246486b.m193376d(interfaceC6093r2, false, true, 8);
            this.f246473P = this.f246486b.m193375b();
            this.f246468K = -9223372036854775807L;
            this.f246466I = 1;
            this.f246496i.m19397Q(0);
        }
        c cVar = this.f246488c.get(this.f246472O);
        if (cVar == null) {
            interfaceC6093r2.mo26888m(i15 - this.f246473P);
            this.f246466I = 0;
            return;
        }
        cVar.m193364f();
        if (this.f246466I == 1) {
            m193334C(interfaceC6093r2, 3);
            int i35 = (this.f246496i.m19408e()[2] & 6) >> 1;
            if (i35 == 0) {
                this.f246470M = 1;
                int[] iArrM193329q = m193329q(this.f246471N, 1);
                this.f246471N = iArrM193329q;
                iArrM193329q[0] = (i15 - this.f246473P) - 3;
            } else {
                m193334C(interfaceC6093r2, 4);
                int i36 = (this.f246496i.m19408e()[3] & 255) + 1;
                this.f246470M = i36;
                int[] iArrM193329q2 = m193329q(this.f246471N, i36);
                this.f246471N = iArrM193329q2;
                if (i35 == 2) {
                    int i37 = (i15 - this.f246473P) - 4;
                    int i38 = this.f246470M;
                    Arrays.fill(iArrM193329q2, 0, i38, i37 / i38);
                } else {
                    if (i35 != 1) {
                        if (i35 != 3) {
                            throw ParserException.m18851a("Unexpected lacing value: " + i35, null);
                        }
                        int i39 = 0;
                        int i44 = 0;
                        int i45 = 4;
                        while (true) {
                            int i46 = this.f246470M;
                            i16 = i29;
                            if (i39 >= i46 - 1) {
                                i17 = i28;
                                this.f246471N[i46 - 1] = ((i15 - this.f246473P) - i45) - i44;
                                break;
                            }
                            this.f246471N[i39] = i28;
                            int i47 = i45 + 1;
                            m193334C(interfaceC6093r2, i47);
                            if (this.f246496i.m19408e()[i45] == 0) {
                                throw ParserException.m18851a("No valid varint length mask found", null);
                            }
                            int i48 = i28;
                            while (true) {
                                if (i48 >= i34) {
                                    i18 = i28;
                                    i19 = i34;
                                    i24 = i39;
                                    j14 = 0;
                                    break;
                                }
                                i19 = i34;
                                int i49 = i16 << (7 - i48);
                                i18 = i28;
                                if ((this.f246496i.m19408e()[i45] & i49) != 0) {
                                    i47 += i48;
                                    m193334C(interfaceC6093r2, i47);
                                    int i54 = i45 + 1;
                                    j14 = this.f246496i.m19408e()[i45] & 255 & (~i49);
                                    while (true) {
                                        int i55 = i54;
                                        if (i55 >= i47) {
                                            break;
                                        }
                                        i54 = i55 + 1;
                                        j14 = (j14 << i19) | (this.f246496i.m19408e()[i55] & 255);
                                        i39 = i39;
                                    }
                                    i24 = i39;
                                    if (i24 > 0) {
                                        j14 -= (1 << ((i48 * 7) + 6)) - 1;
                                    }
                                } else {
                                    i48++;
                                    interfaceC6093r2 = interfaceC6093r;
                                    i28 = i18;
                                    i34 = i19;
                                }
                            }
                            i45 = i47;
                            if (j14 < -2147483648L || j14 > 2147483647L) {
                                break;
                            }
                            int i56 = (int) j14;
                            int[] iArr = this.f246471N;
                            if (i24 != 0) {
                                i56 += iArr[i24 - 1];
                            }
                            iArr[i24] = i56;
                            i44 += i56;
                            i39 = i24 + 1;
                            interfaceC6093r2 = interfaceC6093r;
                            i29 = i16;
                            i28 = i18;
                            i34 = i19;
                        }
                        throw ParserException.m18851a("EBML lacing sample size out of range.", null);
                    }
                    int i57 = 0;
                    int i58 = 0;
                    int i59 = 4;
                    while (true) {
                        i25 = this.f246470M;
                        if (i57 >= i25 - 1) {
                            break;
                        }
                        this.f246471N[i57] = 0;
                        while (true) {
                            i26 = i59 + 1;
                            m193334C(interfaceC6093r2, i26);
                            int i64 = this.f246496i.m19408e()[i59] & 255;
                            int[] iArr2 = this.f246471N;
                            i27 = iArr2[i57] + i64;
                            iArr2[i57] = i27;
                            if (i64 != 255) {
                                break;
                            } else {
                                i59 = i26;
                            }
                        }
                        i58 += i27;
                        i57++;
                        i59 = i26;
                    }
                    this.f246471N[i25 - 1] = ((i15 - this.f246473P) - i59) - i58;
                }
            }
            i17 = 0;
            i16 = 1;
            this.f246467J = this.f246461D + m193336E((this.f246496i.m19408e()[i17] << 8) | (this.f246496i.m19408e()[i16] & 255));
            this.f246474Q = (cVar.f246544d == 2 || (i14 == 163 && (this.f246496i.m19408e()[2] & 128) == 128)) ? i16 : i17;
            this.f246466I = 2;
            this.f246469L = i17;
        } else {
            i16 = 1;
        }
        if (i14 == 163) {
            while (true) {
                int i65 = this.f246469L;
                if (i65 >= this.f246470M) {
                    this.f246466I = 0;
                    return;
                }
                int iM193339I = m193339I(interfaceC6093r, cVar, this.f246471N[i65], false);
                c cVar2 = cVar;
                m193347o(cVar2, this.f246467J + ((this.f246469L * cVar.f246545e) / 1000), this.f246474Q, iM193339I, 0);
                this.f246469L++;
                cVar = cVar2;
            }
        } else {
            while (true) {
                int i66 = this.f246469L;
                if (i66 >= this.f246470M) {
                    return;
                }
                int[] iArr3 = this.f246471N;
                boolean z14 = i16;
                iArr3[i66] = m193339I(interfaceC6093r, cVar, iArr3[i66], z14);
                this.f246469L += z14 ? 1 : 0;
            }
        }
    }

    /* renamed from: n */
    public final InterfaceC6078j0 m193346n(C4204q c4204q, C4204q c4204q2) {
        int i14;
        if (this.f246506s == -1 || this.f246509v == -9223372036854775807L || c4204q == null || c4204q.m19350c() == 0 || c4204q2 == null || c4204q2.m19350c() != c4204q.m19350c()) {
            return new InterfaceC6078j0.b(this.f246509v);
        }
        int iM19350c = c4204q.m19350c();
        int[] iArrCopyOf = new int[iM19350c];
        long[] jArrCopyOf = new long[iM19350c];
        long[] jArrCopyOf2 = new long[iM19350c];
        long[] jArrCopyOf3 = new long[iM19350c];
        int i15 = 0;
        for (int i16 = 0; i16 < iM19350c; i16++) {
            jArrCopyOf3[i16] = c4204q.m19349b(i16);
            jArrCopyOf[i16] = this.f246506s + c4204q2.m19349b(i16);
        }
        while (true) {
            i14 = iM19350c - 1;
            if (i15 >= i14) {
                break;
            }
            int i17 = i15 + 1;
            iArrCopyOf[i15] = (int) (jArrCopyOf[i17] - jArrCopyOf[i15]);
            jArrCopyOf2[i15] = jArrCopyOf3[i17] - jArrCopyOf3[i15];
            i15 = i17;
        }
        iArrCopyOf[i14] = (int) ((this.f246506s + this.f246505r) - jArrCopyOf[i14]);
        long j14 = this.f246509v - jArrCopyOf3[i14];
        jArrCopyOf2[i14] = j14;
        if (j14 <= 0) {
            C4203p.m19342h("MatroskaExtractor", "Discarding last cue point with unexpected duration: " + j14);
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i14);
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i14);
            jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i14);
            jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i14);
        }
        return new C6071g(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x009e  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m193347o(p529q6.C62006e.c r18, long r19, int r21, int r22, int r23) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            b6.o0 r2 = r1.f246535U
            r9 = 1
            if (r2 == 0) goto L1c
            r3 = r2
            b6.n0 r2 = r1.f246539Y
            b6.n0$a r8 = r1.f246550j
            r5 = r21
            r6 = r22
            r7 = r23
            r1 = r3
            r3 = r19
            r1.m27029c(r2, r3, r5, r6, r7, r8)
            goto Lc8
        L1c:
            java.lang.String r2 = "S_TEXT/UTF8"
            java.lang.String r3 = r1.f246542b
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L3a
            java.lang.String r2 = "S_TEXT/ASS"
            java.lang.String r3 = r1.f246542b
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L3a
            java.lang.String r2 = "S_TEXT/WEBVTT"
            java.lang.String r3 = r1.f246542b
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L56
        L3a:
            int r2 = r0.f246470M
            java.lang.String r3 = "MatroskaExtractor"
            if (r2 <= r9) goto L46
            java.lang.String r2 = "Skipping subtitle sample in laced block."
            androidx.media3.common.util.C4203p.m19342h(r3, r2)
            goto L56
        L46:
            long r4 = r0.f246468K
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 != 0) goto L59
            java.lang.String r2 = "Skipping subtitle sample with no duration."
            androidx.media3.common.util.C4203p.m19342h(r3, r2)
        L56:
            r2 = r22
            goto L98
        L59:
            java.lang.String r2 = r1.f246542b
            androidx.media3.common.util.y r3 = r0.f246500m
            byte[] r3 = r3.m19408e()
            m193323F(r2, r4, r3)
            androidx.media3.common.util.y r2 = r0.f246500m
            int r2 = r2.m19409f()
        L6a:
            androidx.media3.common.util.y r3 = r0.f246500m
            int r3 = r3.m19410g()
            if (r2 >= r3) goto L85
            androidx.media3.common.util.y r3 = r0.f246500m
            byte[] r3 = r3.m19408e()
            r3 = r3[r2]
            if (r3 != 0) goto L82
            androidx.media3.common.util.y r3 = r0.f246500m
            r3.m19400T(r2)
            goto L85
        L82:
            int r2 = r2 + 1
            goto L6a
        L85:
            b6.n0 r2 = r1.f246539Y
            androidx.media3.common.util.y r3 = r0.f246500m
            int r4 = r3.m19410g()
            r2.m27025b(r3, r4)
            androidx.media3.common.util.y r2 = r0.f246500m
            int r2 = r2.m19410g()
            int r2 = r22 + r2
        L98:
            r3 = 268435456(0x10000000, float:2.5243549E-29)
            r3 = r21 & r3
            if (r3 == 0) goto Lb8
            int r3 = r0.f246470M
            if (r3 <= r9) goto La9
            androidx.media3.common.util.y r3 = r0.f246503p
            r4 = 0
            r3.m19397Q(r4)
            goto Lb8
        La9:
            androidx.media3.common.util.y r3 = r0.f246503p
            int r3 = r3.m19410g()
            b6.n0 r4 = r1.f246539Y
            androidx.media3.common.util.y r5 = r0.f246503p
            r6 = 2
            r4.mo21324a(r5, r3, r6)
            int r2 = r2 + r3
        Lb8:
            r14 = r2
            b6.n0 r10 = r1.f246539Y
            b6.n0$a r1 = r1.f246550j
            r11 = r19
            r13 = r21
            r15 = r23
            r16 = r1
            r10.mo21329e(r11, r13, r14, r15, r16)
        Lc8:
            r0.f246465H = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p529q6.C62006e.m193347o(q6.e$c, long, int, int, int):void");
    }

    /* renamed from: p */
    public void m193348p(int i14) throws ParserException {
        m193328l();
        if (i14 == 160) {
            if (this.f246466I != 2) {
                return;
            }
            c cVar = this.f246488c.get(this.f246472O);
            cVar.m193364f();
            if (this.f246477T > 0 && "A_OPUS".equals(cVar.f246542b)) {
                this.f246503p.m19398R(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.f246477T).array());
            }
            int i15 = 0;
            for (int i16 = 0; i16 < this.f246470M; i16++) {
                i15 += this.f246471N[i16];
            }
            int i17 = 0;
            while (i17 < this.f246470M) {
                long j14 = this.f246467J + ((cVar.f246545e * i17) / 1000);
                int i18 = this.f246474Q;
                if (i17 == 0 && !this.f246476S) {
                    i18 |= 1;
                }
                int i19 = this.f246471N[i17];
                int i24 = i15 - i19;
                m193347o(cVar, j14, i18, i19, i24);
                i17++;
                i15 = i24;
            }
            this.f246466I = 0;
            return;
        }
        if (i14 == 174) {
            c cVar2 = (c) C4176a.m19078i(this.f246510w);
            String str = cVar2.f246542b;
            if (str == null) {
                throw ParserException.m18851a("CodecId is missing in TrackEntry element", null);
            }
            if (m193331z(str)) {
                cVar2.m193367i(this.f246491d0, cVar2.f246543c);
                this.f246488c.put(cVar2.f246543c, cVar2);
            }
            this.f246510w = null;
            return;
        }
        if (i14 == 19899) {
            int i25 = this.f246512y;
            if (i25 != -1) {
                long j15 = this.f246513z;
                if (j15 != -1) {
                    if (i25 == 475249515) {
                        this.f246459B = j15;
                        return;
                    }
                    return;
                }
            }
            throw ParserException.m18851a("Mandatory element SeekID or SeekPosition not found", null);
        }
        if (i14 == 25152) {
            m193344k(i14);
            c cVar3 = this.f246510w;
            if (cVar3.f246548h) {
                if (cVar3.f246550j == null) {
                    throw ParserException.m18851a("Encrypted Track found but ContentEncKeyID was not found", null);
                }
                cVar3.f246552l = new DrmInitData(new DrmInitData.SchemeData(C24011i.f84491a, "video/webm", this.f246510w.f246550j.f31879b));
                return;
            }
            return;
        }
        if (i14 == 28032) {
            m193344k(i14);
            c cVar4 = this.f246510w;
            if (cVar4.f246548h && cVar4.f246549i != null) {
                throw ParserException.m18851a("Combining encryption and compression is not supported", null);
            }
            return;
        }
        if (i14 == 357149030) {
            if (this.f246507t == -9223372036854775807L) {
                this.f246507t = 1000000L;
            }
            long j16 = this.f246508u;
            if (j16 != -9223372036854775807L) {
                this.f246509v = m193336E(j16);
                return;
            }
            return;
        }
        if (i14 == 374648427) {
            if (this.f246488c.size() == 0) {
                throw ParserException.m18851a("No valid tracks were found", null);
            }
            this.f246491d0.mo21254k();
        } else {
            if (i14 != 475249515) {
                return;
            }
            if (!this.f246511x) {
                this.f246491d0.mo21244a(m193346n(this.f246462E, this.f246463F));
                this.f246511x = true;
            }
            this.f246462E = null;
            this.f246463F = null;
        }
    }

    /* renamed from: r */
    public final int m193349r() {
        int i14 = this.f246479V;
        m193335D();
        return i14;
    }

    /* renamed from: s */
    public void m193350s(int i14, double d14) throws ParserException {
        if (i14 == 181) {
            m193351u(i14).f246532R = (int) d14;
            return;
        }
        if (i14 == 17545) {
            this.f246508u = (long) d14;
            return;
        }
        switch (i14) {
            case 21969:
                m193351u(i14).f246519E = (float) d14;
                break;
            case 21970:
                m193351u(i14).f246520F = (float) d14;
                break;
            case 21971:
                m193351u(i14).f246521G = (float) d14;
                break;
            case 21972:
                m193351u(i14).f246522H = (float) d14;
                break;
            case 21973:
                m193351u(i14).f246523I = (float) d14;
                break;
            case 21974:
                m193351u(i14).f246524J = (float) d14;
                break;
            case 21975:
                m193351u(i14).f246525K = (float) d14;
                break;
            case 21976:
                m193351u(i14).f246526L = (float) d14;
                break;
            case 21977:
                m193351u(i14).f246527M = (float) d14;
                break;
            case 21978:
                m193351u(i14).f246528N = (float) d14;
                break;
            default:
                switch (i14) {
                    case 30323:
                        m193351u(i14).f246560t = (float) d14;
                        break;
                    case 30324:
                        m193351u(i14).f246561u = (float) d14;
                        break;
                    case 30325:
                        m193351u(i14).f246562v = (float) d14;
                        break;
                }
        }
    }

    /* renamed from: u */
    public c m193351u(int i14) throws ParserException {
        m193344k(i14);
        return this.f246510w;
    }

    /* renamed from: v */
    public int m193352v(int i14) {
        switch (i14) {
            case 131:
            case ModuleDescriptor.MODULE_VERSION /* 136 */:
            case 155:
            case 159:
            case 176:
            case 179:
            case 186:
            case 215:
            case MFADialogViewModel.CHALLENGE /* 231 */:
            case 238:
            case 241:
            case 251:
            case 16871:
            case 16980:
            case 17029:
            case 17143:
            case 18401:
            case 18408:
            case 20529:
            case 20530:
            case 21420:
            case 21432:
            case 21680:
            case 21682:
            case 21690:
            case 21930:
            case 21938:
            case 21945:
            case 21946:
            case 21947:
            case 21948:
            case 21949:
            case 21998:
            case 22186:
            case 22203:
            case 25188:
            case 30114:
            case 30321:
            case 2352003:
            case 2807729:
                return 2;
            case 134:
            case 17026:
            case 21358:
            case 2274716:
                return 3;
            case 160:
            case 166:
            case 174:
            case 183:
            case 187:
            case 224:
            case 225:
            case 16868:
            case 18407:
            case 19899:
            case 20532:
            case 20533:
            case 21936:
            case 21968:
            case 25152:
            case 28032:
            case 30113:
            case 30320:
            case 290298740:
            case 357149030:
            case 374648427:
            case 408125543:
            case 440786851:
            case 475249515:
            case 524531317:
                return 1;
            case 161:
            case 163:
            case 165:
            case 16877:
            case 16981:
            case 18402:
            case 21419:
            case 25506:
            case 30322:
                return 4;
            case 181:
            case 17545:
            case 21969:
            case 21970:
            case 21971:
            case 21972:
            case 21973:
            case 21974:
            case 21975:
            case 21976:
            case 21977:
            case 21978:
            case 30323:
            case 30324:
            case 30325:
                return 5;
            default:
                return 0;
        }
    }

    /* renamed from: w */
    public void m193353w(c cVar, InterfaceC6093r interfaceC6093r, int i14) throws IOException {
        if (cVar.f246547g != 1685485123 && cVar.f246547g != 1685480259) {
            interfaceC6093r.mo26888m(i14);
            return;
        }
        byte[] bArr = new byte[i14];
        cVar.f246529O = bArr;
        interfaceC6093r.readFully(bArr, 0, i14);
    }

    /* renamed from: x */
    public void m193354x(c cVar, int i14, InterfaceC6093r interfaceC6093r, int i15) throws IOException {
        if (i14 != 4 || !"V_VP9".equals(cVar.f246542b)) {
            interfaceC6093r.mo26888m(i15);
        } else {
            this.f246503p.m19397Q(i15);
            interfaceC6093r.readFully(this.f246503p.m19408e(), 0, i15);
        }
    }

    /* renamed from: y */
    public void m193355y(int i14, long j14) throws ParserException {
        if (i14 == 20529) {
            if (j14 == 0) {
                return;
            }
            throw ParserException.m18851a("ContentEncodingOrder " + j14 + " not supported", null);
        }
        if (i14 == 20530) {
            if (j14 == 1) {
                return;
            }
            throw ParserException.m18851a("ContentEncodingScope " + j14 + " not supported", null);
        }
        switch (i14) {
            case 131:
                m193351u(i14).f246544d = (int) j14;
                return;
            case ModuleDescriptor.MODULE_VERSION /* 136 */:
                m193351u(i14).f246537W = j14 == 1;
                return;
            case 155:
                this.f246468K = m193336E(j14);
                return;
            case 159:
                m193351u(i14).f246530P = (int) j14;
                return;
            case 176:
                m193351u(i14).f246553m = (int) j14;
                return;
            case 179:
                m193343j(i14);
                this.f246462E.m19348a(m193336E(j14));
                return;
            case 186:
                m193351u(i14).f246554n = (int) j14;
                return;
            case 215:
                m193351u(i14).f246543c = (int) j14;
                return;
            case MFADialogViewModel.CHALLENGE /* 231 */:
                this.f246461D = m193336E(j14);
                return;
            case 238:
                this.f246475R = (int) j14;
                return;
            case 241:
                if (this.f246464G) {
                    return;
                }
                m193343j(i14);
                this.f246463F.m19348a(j14);
                this.f246464G = true;
                return;
            case 251:
                this.f246476S = true;
                return;
            case 16871:
                m193351u(i14).f246547g = (int) j14;
                return;
            case 16980:
                if (j14 == 3) {
                    return;
                }
                throw ParserException.m18851a("ContentCompAlgo " + j14 + " not supported", null);
            case 17029:
                if (j14 < 1 || j14 > 2) {
                    throw ParserException.m18851a("DocTypeReadVersion " + j14 + " not supported", null);
                }
                return;
            case 17143:
                if (j14 == 1) {
                    return;
                }
                throw ParserException.m18851a("EBMLReadVersion " + j14 + " not supported", null);
            case 18401:
                if (j14 == 5) {
                    return;
                }
                throw ParserException.m18851a("ContentEncAlgo " + j14 + " not supported", null);
            case 18408:
                if (j14 == 1) {
                    return;
                }
                throw ParserException.m18851a("AESSettingsCipherMode " + j14 + " not supported", null);
            case 21420:
                this.f246513z = j14 + this.f246506s;
                return;
            case 21432:
                int i15 = (int) j14;
                m193344k(i14);
                if (i15 == 0) {
                    this.f246510w.f246564x = 0;
                    return;
                }
                if (i15 == 1) {
                    this.f246510w.f246564x = 2;
                    return;
                } else if (i15 == 3) {
                    this.f246510w.f246564x = 1;
                    return;
                } else {
                    if (i15 != 15) {
                        return;
                    }
                    this.f246510w.f246564x = 3;
                    return;
                }
            case 21680:
                m193351u(i14).f246556p = (int) j14;
                return;
            case 21682:
                m193351u(i14).f246558r = (int) j14;
                return;
            case 21690:
                m193351u(i14).f246557q = (int) j14;
                return;
            case 21930:
                m193351u(i14).f246536V = j14 == 1;
                return;
            case 21938:
                m193344k(i14);
                c cVar = this.f246510w;
                cVar.f246565y = true;
                cVar.f246555o = (int) j14;
                return;
            case 21998:
                m193351u(i14).f246546f = (int) j14;
                return;
            case 22186:
                m193351u(i14).f246533S = j14;
                return;
            case 22203:
                m193351u(i14).f246534T = j14;
                return;
            case 25188:
                m193351u(i14).f246531Q = (int) j14;
                return;
            case 30114:
                this.f246477T = j14;
                return;
            case 30321:
                m193344k(i14);
                int i16 = (int) j14;
                if (i16 == 0) {
                    this.f246510w.f246559s = 0;
                    return;
                }
                if (i16 == 1) {
                    this.f246510w.f246559s = 1;
                    return;
                } else if (i16 == 2) {
                    this.f246510w.f246559s = 2;
                    return;
                } else {
                    if (i16 != 3) {
                        return;
                    }
                    this.f246510w.f246559s = 3;
                    return;
                }
            case 2352003:
                m193351u(i14).f246545e = (int) j14;
                return;
            case 2807729:
                this.f246507t = j14;
                return;
            default:
                switch (i14) {
                    case 21945:
                        m193344k(i14);
                        int i17 = (int) j14;
                        if (i17 == 1) {
                            this.f246510w.f246516B = 2;
                            return;
                        } else {
                            if (i17 != 2) {
                                return;
                            }
                            this.f246510w.f246516B = 1;
                            return;
                        }
                    case 21946:
                        m193344k(i14);
                        int iM70652k = C24013j.m70652k((int) j14);
                        if (iM70652k != -1) {
                            this.f246510w.f246515A = iM70652k;
                            return;
                        }
                        return;
                    case 21947:
                        m193344k(i14);
                        this.f246510w.f246565y = true;
                        int iM70651j = C24013j.m70651j((int) j14);
                        if (iM70651j != -1) {
                            this.f246510w.f246566z = iM70651j;
                            return;
                        }
                        return;
                    case 21948:
                        m193351u(i14).f246517C = (int) j14;
                        return;
                    case 21949:
                        m193351u(i14).f246518D = (int) j14;
                        return;
                    default:
                        return;
                }
        }
    }

    public C62006e(InterfaceC62004c interfaceC62004c, int i14, InterfaceC77309r.a aVar) {
        this.f246506s = -1L;
        this.f246507t = -9223372036854775807L;
        this.f246508u = -9223372036854775807L;
        this.f246509v = -9223372036854775807L;
        this.f246459B = -1L;
        this.f246460C = -1L;
        this.f246461D = -9223372036854775807L;
        this.f246484a = interfaceC62004c;
        interfaceC62004c.mo193309b(new b());
        this.f246493f = aVar;
        this.f246490d = (i14 & 1) == 0;
        this.f246492e = (i14 & 2) == 0;
        this.f246486b = new C62008g();
        this.f246488c = new SparseArray<>();
        this.f246496i = new C4212y(4);
        this.f246497j = new C4212y(ByteBuffer.allocate(4).putInt(-1).array());
        this.f246498k = new C4212y(4);
        this.f246494g = new C4212y(C31361a.f117454a);
        this.f246495h = new C4212y(4);
        this.f246499l = new C4212y();
        this.f246500m = new C4212y();
        this.f246501n = new C4212y(8);
        this.f246502o = new C4212y();
        this.f246503p = new C4212y();
        this.f246471N = new int[1];
    }

    @Override // p037b6.InterfaceC6091q
    public final void release() {
    }
}
