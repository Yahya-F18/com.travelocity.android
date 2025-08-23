package p694w6;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4203p;
import androidx.media3.common.util.C4212y;
import androidx.media3.extractor.text.SubtitleDecoderException;
import com.expedia.account.signin.viewmodel.MFADialogViewModel;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.google.android.gms.maps.model.PinConfig;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.msgpack.core.MessagePack;
import p261g5.C28880a;
import p664v6.AbstractC77307p;
import p664v6.C77306o;
import p664v6.InterfaceC77302k;

/* compiled from: Cea608Decoder.java */
/* renamed from: w6.a */
/* loaded from: classes12.dex */
public final class C78898a extends AbstractC78902e {

    /* renamed from: h */
    public final int f323731h;

    /* renamed from: i */
    public final int f323732i;

    /* renamed from: j */
    public final int f323733j;

    /* renamed from: k */
    public final long f323734k;

    /* renamed from: n */
    public List<C28880a> f323737n;

    /* renamed from: o */
    public List<C28880a> f323738o;

    /* renamed from: p */
    public int f323739p;

    /* renamed from: q */
    public int f323740q;

    /* renamed from: r */
    public boolean f323741r;

    /* renamed from: s */
    public boolean f323742s;

    /* renamed from: t */
    public byte f323743t;

    /* renamed from: u */
    public byte f323744u;

    /* renamed from: w */
    public boolean f323746w;

    /* renamed from: x */
    public long f323747x;

    /* renamed from: y */
    public static final int[] f323728y = {11, 1, 3, 12, 14, 5, 7, 9};

    /* renamed from: z */
    public static final int[] f323729z = {0, 4, 8, 12, 16, 20, 24, 28};

    /* renamed from: A */
    public static final int[] f323722A = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};

    /* renamed from: B */
    public static final int[] f323723B = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, Constants.SWIPE_THRESHOLD_VELOCITY, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED, 112, 113, 114, 115, 116, 117, 118, 119, Constants.SWIPE_MIN_DISTANCE, 121, 122, MFADialogViewModel.CHALLENGE, 247, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_MOVED_REGION, 241, 9632};

    /* renamed from: C */
    public static final int[] f323724C = {174, 176, 189, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, 244, 251};

    /* renamed from: D */
    public static final int[] f323725D = {193, 201, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_NEW_GROUP_ADDED, 218, PhoneLaunchActivity.RequestCodeConstants.LEARN_MORE_ABOUT_LOYALTY_REQUEST_CODE, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, 192, 194, 199, 200, 202, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_RE_CONSENT_EXPIRED, 235, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SERVICE_SPECIFIC_OFF, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SYNC_FAILED, 239, 212, 217, 249, PhoneLaunchActivity.RequestCodeConstants.LOYALTY_HISTORY_REQUEST_CODE, 171, 187};

    /* renamed from: E */
    public static final int[] f323726E = {195, 227, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_CONSENT_EXPIRED, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_TC_STRING_EXPIRED, 236, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED, 242, 213, 245, 123, TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION, 92, 94, 95, 124, WebSocketProtocol.PAYLOAD_SHORT, 196, 228, 214, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};

    /* renamed from: F */
    public static final boolean[] f323727F = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};

    /* renamed from: g */
    public final C4212y f323730g = new C4212y();

    /* renamed from: l */
    public final ArrayList<a> f323735l = new ArrayList<>();

    /* renamed from: m */
    public a f323736m = new a(0, 4);

    /* renamed from: v */
    public int f323745v = 0;

    /* compiled from: Cea608Decoder.java */
    /* renamed from: w6.a$a */
    public static final class a {

        /* renamed from: a */
        public final List<C90278a> f323748a = new ArrayList();

        /* renamed from: b */
        public final List<SpannableString> f323749b = new ArrayList();

        /* renamed from: c */
        public final StringBuilder f323750c = new StringBuilder();

        /* renamed from: d */
        public int f323751d;

        /* renamed from: e */
        public int f323752e;

        /* renamed from: f */
        public int f323753f;

        /* renamed from: g */
        public int f323754g;

        /* renamed from: h */
        public int f323755h;

        /* compiled from: Cea608Decoder.java */
        /* renamed from: w6.a$a$a, reason: collision with other inner class name */
        public static class C90278a {

            /* renamed from: a */
            public final int f323756a;

            /* renamed from: b */
            public final boolean f323757b;

            /* renamed from: c */
            public int f323758c;

            public C90278a(int i14, boolean z14, int i15) {
                this.f323756a = i14;
                this.f323757b = z14;
                this.f323758c = i15;
            }
        }

        public a(int i14, int i15) {
            m247695j(i14);
            this.f323755h = i15;
        }

        /* renamed from: n */
        public static void m247687n(SpannableStringBuilder spannableStringBuilder, int i14, int i15, int i16) {
            if (i16 == -1) {
                return;
            }
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i16), i14, i15, 33);
        }

        /* renamed from: o */
        public static void m247688o(SpannableStringBuilder spannableStringBuilder, int i14, int i15) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i14, i15, 33);
        }

        /* renamed from: q */
        public static void m247689q(SpannableStringBuilder spannableStringBuilder, int i14, int i15) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i14, i15, 33);
        }

        /* renamed from: e */
        public void m247690e(char c14) {
            if (this.f323750c.length() < 32) {
                this.f323750c.append(c14);
            }
        }

        /* renamed from: f */
        public void m247691f() {
            int length = this.f323750c.length();
            if (length > 0) {
                this.f323750c.delete(length - 1, length);
                for (int size = this.f323748a.size() - 1; size >= 0; size--) {
                    C90278a c90278a = this.f323748a.get(size);
                    int i14 = c90278a.f323758c;
                    if (i14 != length) {
                        return;
                    }
                    c90278a.f323758c = i14 - 1;
                }
            }
        }

        /* renamed from: g */
        public C28880a m247692g(int i14) {
            float f14;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i15 = 0; i15 < this.f323749b.size(); i15++) {
                spannableStringBuilder.append((CharSequence) this.f323749b.get(i15));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) m247693h());
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int i16 = this.f323752e + this.f323753f;
            int length = (32 - i16) - spannableStringBuilder.length();
            int i17 = i16 - length;
            if (i14 == Integer.MIN_VALUE) {
                i14 = (this.f323754g != 2 || (Math.abs(i17) >= 3 && length >= 0)) ? (this.f323754g != 2 || i17 <= 0) ? 0 : 2 : 1;
            }
            if (i14 != 1) {
                if (i14 == 2) {
                    i16 = 32 - length;
                }
                f14 = ((i16 / 32.0f) * 0.8f) + 0.1f;
            } else {
                f14 = 0.5f;
            }
            int i18 = this.f323751d;
            if (i18 > 7) {
                i18 -= 17;
            } else if (this.f323754g == 1) {
                i18 -= this.f323755h - 1;
            }
            return new C28880a.b().m86031o(spannableStringBuilder).m86032p(Layout.Alignment.ALIGN_NORMAL).m86024h(i18, 1).m86027k(f14).m86028l(i14).m86017a();
        }

        /* renamed from: h */
        public final SpannableString m247693h() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f323750c);
            int length = spannableStringBuilder.length();
            int i14 = -1;
            int i15 = -1;
            int i16 = -1;
            int i17 = -1;
            int i18 = 0;
            int i19 = 0;
            boolean z14 = false;
            while (i18 < this.f323748a.size()) {
                C90278a c90278a = this.f323748a.get(i18);
                boolean z15 = c90278a.f323757b;
                int i24 = c90278a.f323756a;
                if (i24 != 8) {
                    boolean z16 = i24 == 7;
                    if (i24 != 7) {
                        i17 = C78898a.f323722A[i24];
                    }
                    z14 = z16;
                }
                int i25 = c90278a.f323758c;
                i18++;
                if (i25 != (i18 < this.f323748a.size() ? this.f323748a.get(i18).f323758c : length)) {
                    if (i14 != -1 && !z15) {
                        m247689q(spannableStringBuilder, i14, i25);
                        i14 = -1;
                    } else if (i14 == -1 && z15) {
                        i14 = i25;
                    }
                    if (i15 != -1 && !z14) {
                        m247688o(spannableStringBuilder, i15, i25);
                        i15 = -1;
                    } else if (i15 == -1 && z14) {
                        i15 = i25;
                    }
                    if (i17 != i16) {
                        m247687n(spannableStringBuilder, i19, i25, i16);
                        i16 = i17;
                        i19 = i25;
                    }
                }
            }
            if (i14 != -1 && i14 != length) {
                m247689q(spannableStringBuilder, i14, length);
            }
            if (i15 != -1 && i15 != length) {
                m247688o(spannableStringBuilder, i15, length);
            }
            if (i19 != length) {
                m247687n(spannableStringBuilder, i19, length, i16);
            }
            return new SpannableString(spannableStringBuilder);
        }

        /* renamed from: i */
        public boolean m247694i() {
            return this.f323748a.isEmpty() && this.f323749b.isEmpty() && this.f323750c.length() == 0;
        }

        /* renamed from: j */
        public void m247695j(int i14) {
            this.f323754g = i14;
            this.f323748a.clear();
            this.f323749b.clear();
            this.f323750c.setLength(0);
            this.f323751d = 15;
            this.f323752e = 0;
            this.f323753f = 0;
        }

        /* renamed from: k */
        public void m247696k() {
            this.f323749b.add(m247693h());
            this.f323750c.setLength(0);
            this.f323748a.clear();
            int iMin = Math.min(this.f323755h, this.f323751d);
            while (this.f323749b.size() >= iMin) {
                this.f323749b.remove(0);
            }
        }

        /* renamed from: l */
        public void m247697l(int i14) {
            this.f323754g = i14;
        }

        /* renamed from: m */
        public void m247698m(int i14) {
            this.f323755h = i14;
        }

        /* renamed from: p */
        public void m247699p(int i14, boolean z14) {
            this.f323748a.add(new C90278a(i14, z14, this.f323750c.length()));
        }
    }

    public C78898a(String str, int i14, long j14) {
        this.f323734k = j14 > 0 ? j14 * 1000 : -9223372036854775807L;
        this.f323731h = "application/x-mp4-cea-608".equals(str) ? 2 : 3;
        if (i14 == 1) {
            this.f323733j = 0;
            this.f323732i = 0;
        } else if (i14 == 2) {
            this.f323733j = 1;
            this.f323732i = 0;
        } else if (i14 == 3) {
            this.f323733j = 0;
            this.f323732i = 1;
        } else if (i14 != 4) {
            C4203p.m19342h("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            this.f323733j = 0;
            this.f323732i = 0;
        } else {
            this.f323733j = 1;
            this.f323732i = 1;
        }
        m247669N(0);
        m247668M();
        this.f323746w = true;
        this.f323747x = -9223372036854775807L;
    }

    /* renamed from: A */
    public static boolean m247649A(byte b14) {
        return (b14 & MessagePack.Code.NEGFIXINT_PREFIX) == 0;
    }

    /* renamed from: B */
    public static boolean m247650B(byte b14, byte b15) {
        return (b14 & 246) == 18 && (b15 & MessagePack.Code.NEGFIXINT_PREFIX) == 32;
    }

    /* renamed from: C */
    public static boolean m247651C(byte b14, byte b15) {
        return (b14 & 247) == 17 && (b15 & 240) == 32;
    }

    /* renamed from: D */
    public static boolean m247652D(byte b14, byte b15) {
        return (b14 & 246) == 20 && (b15 & 240) == 32;
    }

    /* renamed from: E */
    public static boolean m247653E(byte b14, byte b15) {
        return (b14 & 240) == 16 && (b15 & MessagePack.Code.NIL) == 64;
    }

    /* renamed from: F */
    public static boolean m247654F(byte b14) {
        return (b14 & 240) == 16;
    }

    /* renamed from: H */
    public static boolean m247655H(byte b14) {
        return (b14 & 246) == 20;
    }

    /* renamed from: I */
    public static boolean m247656I(byte b14, byte b15) {
        return (b14 & 247) == 17 && (b15 & 240) == 48;
    }

    /* renamed from: J */
    public static boolean m247657J(byte b14, byte b15) {
        return (b14 & 247) == 23 && b15 >= 33 && b15 <= 35;
    }

    /* renamed from: K */
    public static boolean m247658K(byte b14) {
        return 1 <= b14 && b14 <= 15;
    }

    /* renamed from: q */
    public static char m247660q(byte b14) {
        return (char) f323723B[(b14 & Byte.MAX_VALUE) - 32];
    }

    /* renamed from: r */
    public static int m247661r(byte b14) {
        return (b14 >> 3) & 1;
    }

    /* renamed from: t */
    public static char m247662t(byte b14) {
        return (char) f323725D[b14 & 31];
    }

    /* renamed from: u */
    public static char m247663u(byte b14) {
        return (char) f323726E[b14 & 31];
    }

    /* renamed from: v */
    public static char m247664v(byte b14, byte b15) {
        return (b14 & 1) == 0 ? m247662t(b15) : m247663u(b15);
    }

    /* renamed from: w */
    public static char m247665w(byte b14) {
        return (char) f323724C[b14 & 15];
    }

    /* renamed from: G */
    public final boolean m247666G(boolean z14, byte b14, byte b15) {
        if (!z14 || !m247654F(b14)) {
            this.f323742s = false;
        } else {
            if (this.f323742s && this.f323743t == b14 && this.f323744u == b15) {
                this.f323742s = false;
                return true;
            }
            this.f323742s = true;
            this.f323743t = b14;
            this.f323744u = b15;
        }
        return false;
    }

    /* renamed from: L */
    public final void m247667L(byte b14, byte b15) {
        if (m247658K(b14)) {
            this.f323746w = false;
            return;
        }
        if (m247655H(b14)) {
            if (b15 != 32 && b15 != 47) {
                switch (b15) {
                    case PinConfig.BITMAP_LENGTH_DP /* 37 */:
                    case 38:
                    case 39:
                        break;
                    default:
                        switch (b15) {
                            case 42:
                            case 43:
                                this.f323746w = false;
                                break;
                        }
                        return;
                }
            }
            this.f323746w = true;
        }
    }

    /* renamed from: M */
    public final void m247668M() {
        this.f323736m.m247695j(this.f323739p);
        this.f323735l.clear();
        this.f323735l.add(this.f323736m);
    }

    /* renamed from: N */
    public final void m247669N(int i14) {
        int i15 = this.f323739p;
        if (i15 == i14) {
            return;
        }
        this.f323739p = i14;
        if (i14 == 3) {
            for (int i16 = 0; i16 < this.f323735l.size(); i16++) {
                this.f323735l.get(i16).m247697l(i14);
            }
            return;
        }
        m247668M();
        if (i15 == 3 || i14 == 1 || i14 == 0) {
            this.f323737n = Collections.EMPTY_LIST;
        }
    }

    /* renamed from: O */
    public final void m247670O(int i14) {
        this.f323740q = i14;
        this.f323736m.m247698m(i14);
    }

    /* renamed from: P */
    public final boolean m247671P() {
        return (this.f323734k == -9223372036854775807L || this.f323747x == -9223372036854775807L || m247737k() - this.f323747x < this.f323734k) ? false : true;
    }

    /* renamed from: Q */
    public final boolean m247672Q(byte b14) {
        if (m247649A(b14)) {
            this.f323745v = m247661r(b14);
        }
        return this.f323745v == this.f323733j;
    }

    @Override // p694w6.AbstractC78902e, p664v6.InterfaceC77303l
    /* renamed from: d */
    public /* bridge */ /* synthetic */ void mo242593d(long j14) {
        super.mo242593d(j14);
    }

    @Override // p694w6.AbstractC78902e
    /* renamed from: f */
    public InterfaceC77302k mo247673f() {
        List<C28880a> list = this.f323737n;
        this.f323738o = list;
        return new C78903f((List) C4176a.m19074e(list));
    }

    @Override // p694w6.AbstractC78902e, p399l5.InterfaceC42992d
    public void flush() {
        super.flush();
        this.f323737n = null;
        this.f323738o = null;
        m247669N(0);
        m247670O(4);
        m247668M();
        this.f323741r = false;
        this.f323742s = false;
        this.f323743t = (byte) 0;
        this.f323744u = (byte) 0;
        this.f323745v = 0;
        this.f323746w = true;
        this.f323747x = -9223372036854775807L;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
    @Override // p694w6.AbstractC78902e
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo247674g(p664v6.C77306o r10) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p694w6.C78898a.mo247674g(v6.o):void");
    }

    @Override // p694w6.AbstractC78902e
    /* renamed from: h */
    public /* bridge */ /* synthetic */ C77306o mo135595b() throws SubtitleDecoderException {
        return super.mo135595b();
    }

    @Override // p694w6.AbstractC78902e, p399l5.InterfaceC42992d
    /* renamed from: i */
    public AbstractC77307p mo135594a() throws SubtitleDecoderException {
        AbstractC77307p abstractC77307pM247736j;
        AbstractC77307p abstractC77307pMo135594a = super.mo135594a();
        if (abstractC77307pMo135594a != null) {
            return abstractC77307pMo135594a;
        }
        if (!m247671P() || (abstractC77307pM247736j = m247736j()) == null) {
            return null;
        }
        this.f323737n = Collections.EMPTY_LIST;
        this.f323747x = -9223372036854775807L;
        abstractC77307pM247736j.m242606z(m247737k(), mo247673f(), Long.MAX_VALUE);
        return abstractC77307pM247736j;
    }

    @Override // p694w6.AbstractC78902e
    /* renamed from: l */
    public boolean mo247677l() {
        return this.f323737n != this.f323738o;
    }

    @Override // p694w6.AbstractC78902e
    /* renamed from: m */
    public /* bridge */ /* synthetic */ void mo135596e(C77306o c77306o) throws SubtitleDecoderException {
        super.mo135596e(c77306o);
    }

    /* renamed from: s */
    public final List<C28880a> m247679s() {
        int size = this.f323735l.size();
        ArrayList arrayList = new ArrayList(size);
        int iMin = 2;
        for (int i14 = 0; i14 < size; i14++) {
            C28880a c28880aM247692g = this.f323735l.get(i14).m247692g(Integer.MIN_VALUE);
            arrayList.add(c28880aM247692g);
            if (c28880aM247692g != null) {
                iMin = Math.min(iMin, c28880aM247692g.f107122i);
            }
        }
        ArrayList arrayList2 = new ArrayList(size);
        for (int i15 = 0; i15 < size; i15++) {
            C28880a c28880a = (C28880a) arrayList.get(i15);
            if (c28880a != null) {
                if (c28880a.f107122i != iMin) {
                    c28880a = (C28880a) C4176a.m19074e(this.f323735l.get(i15).m247692g(iMin));
                }
                arrayList2.add(c28880a);
            }
        }
        return arrayList2;
    }

    /* renamed from: x */
    public final void m247680x(byte b14) {
        this.f323736m.m247690e(' ');
        this.f323736m.m247699p((b14 >> 1) & 7, (b14 & 1) == 1);
    }

    /* renamed from: y */
    public final void m247681y(byte b14) {
        if (b14 == 32) {
            m247669N(2);
            return;
        }
        if (b14 == 41) {
            m247669N(3);
            return;
        }
        switch (b14) {
            case PinConfig.BITMAP_LENGTH_DP /* 37 */:
                m247669N(1);
                m247670O(2);
                break;
            case 38:
                m247669N(1);
                m247670O(3);
                break;
            case 39:
                m247669N(1);
                m247670O(4);
                break;
            default:
                int i14 = this.f323739p;
                if (i14 != 0) {
                    if (b14 == 33) {
                        this.f323736m.m247691f();
                        break;
                    } else {
                        switch (b14) {
                            case 44:
                                this.f323737n = Collections.EMPTY_LIST;
                                if (i14 == 1 || i14 == 3) {
                                    m247668M();
                                    break;
                                }
                            case PendingPointsDialogFragment.CRUISE_DAYS /* 45 */:
                                if (i14 == 1 && !this.f323736m.m247694i()) {
                                    this.f323736m.m247696k();
                                    break;
                                }
                                break;
                            case 46:
                                m247668M();
                                break;
                            case 47:
                                this.f323737n = m247679s();
                                m247668M();
                                break;
                        }
                    }
                }
                break;
        }
    }

    /* renamed from: z */
    public final void m247682z(byte b14, byte b15) {
        int i14 = f323728y[b14 & 7];
        if ((b15 & 32) != 0) {
            i14++;
        }
        if (i14 != this.f323736m.f323751d) {
            if (this.f323739p != 1 && !this.f323736m.m247694i()) {
                a aVar = new a(this.f323739p, this.f323740q);
                this.f323736m = aVar;
                this.f323735l.add(aVar);
            }
            this.f323736m.f323751d = i14;
        }
        boolean z14 = (b15 & 16) == 16;
        boolean z15 = (b15 & 1) == 1;
        int i15 = (b15 >> 1) & 7;
        this.f323736m.m247699p(z14 ? 8 : i15, z15);
        if (z14) {
            this.f323736m.f323752e = f323729z[i15];
        }
    }

    @Override // p694w6.AbstractC78902e, p399l5.InterfaceC42992d
    public void release() {
    }
}
