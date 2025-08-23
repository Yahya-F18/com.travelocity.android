package p694w6;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4184e;
import androidx.media3.common.util.C4203p;
import androidx.media3.common.util.C4211x;
import androidx.media3.common.util.C4212y;
import androidx.media3.extractor.text.SubtitleDecoderException;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.quantummetric.instrument.BuildConfig;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Utf8;
import org.msgpack.core.MessagePack;
import p261g5.C28880a;
import p664v6.AbstractC77307p;
import p664v6.C77306o;
import p664v6.InterfaceC77302k;
import p694w6.C78900c;

/* compiled from: Cea708Decoder.java */
/* renamed from: w6.c */
/* loaded from: classes12.dex */
public final class C78900c extends AbstractC78902e {

    /* renamed from: g */
    public final C4212y f323759g = new C4212y();

    /* renamed from: h */
    public final C4211x f323760h = new C4211x();

    /* renamed from: i */
    public int f323761i = -1;

    /* renamed from: j */
    public final boolean f323762j;

    /* renamed from: k */
    public final int f323763k;

    /* renamed from: l */
    public final b[] f323764l;

    /* renamed from: m */
    public b f323765m;

    /* renamed from: n */
    public List<C28880a> f323766n;

    /* renamed from: o */
    public List<C28880a> f323767o;

    /* renamed from: p */
    public c f323768p;

    /* renamed from: q */
    public int f323769q;

    /* compiled from: Cea708Decoder.java */
    /* renamed from: w6.c$a */
    public static final class a {

        /* renamed from: c */
        public static final Comparator<a> f323770c = new Comparator() { // from class: w6.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Integer.compare(((C78900c.a) obj2).f323772b, ((C78900c.a) obj).f323772b);
            }
        };

        /* renamed from: a */
        public final C28880a f323771a;

        /* renamed from: b */
        public final int f323772b;

        public a(CharSequence charSequence, Layout.Alignment alignment, float f14, int i14, int i15, float f15, int i16, float f16, boolean z14, int i17, int i18) {
            C28880a.b bVarM86030n = new C28880a.b().m86031o(charSequence).m86032p(alignment).m86024h(f14, i14).m86025i(i15).m86027k(f15).m86028l(i16).m86030n(f16);
            if (z14) {
                bVarM86030n.m86035s(i17);
            }
            this.f323771a = bVarM86030n.m86017a();
            this.f323772b = i18;
        }
    }

    /* compiled from: Cea708Decoder.java */
    /* renamed from: w6.c$b */
    public static final class b {

        /* renamed from: A */
        public static final int[] f323773A;

        /* renamed from: B */
        public static final int[] f323774B;

        /* renamed from: C */
        public static final boolean[] f323775C;

        /* renamed from: D */
        public static final int[] f323776D;

        /* renamed from: E */
        public static final int[] f323777E;

        /* renamed from: F */
        public static final int[] f323778F;

        /* renamed from: G */
        public static final int[] f323779G;

        /* renamed from: w */
        public static final int f323780w = m247720h(2, 2, 2, 0);

        /* renamed from: x */
        public static final int f323781x;

        /* renamed from: y */
        public static final int f323782y;

        /* renamed from: z */
        public static final int[] f323783z;

        /* renamed from: a */
        public final List<SpannableString> f323784a = new ArrayList();

        /* renamed from: b */
        public final SpannableStringBuilder f323785b = new SpannableStringBuilder();

        /* renamed from: c */
        public boolean f323786c;

        /* renamed from: d */
        public boolean f323787d;

        /* renamed from: e */
        public int f323788e;

        /* renamed from: f */
        public boolean f323789f;

        /* renamed from: g */
        public int f323790g;

        /* renamed from: h */
        public int f323791h;

        /* renamed from: i */
        public int f323792i;

        /* renamed from: j */
        public int f323793j;

        /* renamed from: k */
        public boolean f323794k;

        /* renamed from: l */
        public int f323795l;

        /* renamed from: m */
        public int f323796m;

        /* renamed from: n */
        public int f323797n;

        /* renamed from: o */
        public int f323798o;

        /* renamed from: p */
        public int f323799p;

        /* renamed from: q */
        public int f323800q;

        /* renamed from: r */
        public int f323801r;

        /* renamed from: s */
        public int f323802s;

        /* renamed from: t */
        public int f323803t;

        /* renamed from: u */
        public int f323804u;

        /* renamed from: v */
        public int f323805v;

        static {
            int iM247720h = m247720h(0, 0, 0, 0);
            f323781x = iM247720h;
            int iM247720h2 = m247720h(0, 0, 0, 3);
            f323782y = iM247720h2;
            f323783z = new int[]{0, 0, 0, 0, 0, 2, 0};
            f323773A = new int[]{0, 0, 0, 0, 0, 0, 2};
            f323774B = new int[]{3, 3, 3, 3, 3, 3, 1};
            f323775C = new boolean[]{false, false, false, true, true, true, false};
            f323776D = new int[]{iM247720h, iM247720h2, iM247720h, iM247720h, iM247720h2, iM247720h, iM247720h};
            f323777E = new int[]{0, 1, 2, 3, 4, 3, 4};
            f323778F = new int[]{0, 0, 0, 0, 0, 3, 3};
            f323779G = new int[]{iM247720h, iM247720h, iM247720h, iM247720h, iM247720h, iM247720h2, iM247720h2};
        }

        public b() {
            m247730l();
        }

        /* renamed from: g */
        public static int m247719g(int i14, int i15, int i16) {
            return m247720h(i14, i15, i16, 0);
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
        /* renamed from: h */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static int m247720h(int r4, int r5, int r6, int r7) {
            /*
                r0 = 0
                r1 = 4
                androidx.media3.common.util.C4176a.m19072c(r4, r0, r1)
                androidx.media3.common.util.C4176a.m19072c(r5, r0, r1)
                androidx.media3.common.util.C4176a.m19072c(r6, r0, r1)
                androidx.media3.common.util.C4176a.m19072c(r7, r0, r1)
                r1 = 1
                r2 = 255(0xff, float:3.57E-43)
                if (r7 == 0) goto L1b
                if (r7 == r1) goto L1b
                r3 = 2
                if (r7 == r3) goto L1f
                r3 = 3
                if (r7 == r3) goto L1d
            L1b:
                r7 = r2
                goto L21
            L1d:
                r7 = r0
                goto L21
            L1f:
                r7 = 127(0x7f, float:1.78E-43)
            L21:
                if (r4 <= r1) goto L25
                r4 = r2
                goto L26
            L25:
                r4 = r0
            L26:
                if (r5 <= r1) goto L2a
                r5 = r2
                goto L2b
            L2a:
                r5 = r0
            L2b:
                if (r6 <= r1) goto L2e
                r0 = r2
            L2e:
                int r4 = android.graphics.Color.argb(r7, r4, r5, r0)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: p694w6.C78900c.b.m247720h(int, int, int, int):int");
        }

        /* renamed from: a */
        public void m247721a(char c14) {
            if (c14 != '\n') {
                this.f323785b.append(c14);
                return;
            }
            this.f323784a.add(m247724d());
            this.f323785b.clear();
            if (this.f323799p != -1) {
                this.f323799p = 0;
            }
            if (this.f323800q != -1) {
                this.f323800q = 0;
            }
            if (this.f323801r != -1) {
                this.f323801r = 0;
            }
            if (this.f323803t != -1) {
                this.f323803t = 0;
            }
            while (true) {
                if ((!this.f323794k || this.f323784a.size() < this.f323793j) && this.f323784a.size() < 15) {
                    return;
                } else {
                    this.f323784a.remove(0);
                }
            }
        }

        /* renamed from: b */
        public void m247722b() {
            int length = this.f323785b.length();
            if (length > 0) {
                this.f323785b.delete(length - 1, length);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r7v6 */
        /* JADX WARN: Type inference failed for: r7v7 */
        /* JADX WARN: Type inference failed for: r7v8, types: [int] */
        /* JADX WARN: Type inference failed for: r7v9 */
        /* renamed from: c */
        public a m247723c() {
            Layout.Alignment alignment;
            float f14;
            float f15;
            boolean z14;
            if (m247728j()) {
                return null;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i14 = 0; i14 < this.f323784a.size(); i14++) {
                spannableStringBuilder.append((CharSequence) this.f323784a.get(i14));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) m247724d());
            int i15 = this.f323795l;
            int i16 = 1;
            if (i15 == 0) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else if (i15 == 1) {
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            } else if (i15 != 2) {
                if (i15 != 3) {
                    throw new IllegalArgumentException("Unexpected justification value: " + this.f323795l);
                }
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else {
                alignment = Layout.Alignment.ALIGN_CENTER;
            }
            if (this.f323789f) {
                f14 = this.f323791h / 99.0f;
                f15 = this.f323790g / 99.0f;
            } else {
                f14 = this.f323791h / 209.0f;
                f15 = this.f323790g / 74.0f;
            }
            float f16 = (f14 * 0.9f) + 0.05f;
            float f17 = (f15 * 0.9f) + 0.05f;
            int i17 = this.f323792i;
            if (i17 / 3 == 0) {
                z14 = true;
                i16 = 0;
            } else if (i17 / 3 == 1) {
                z14 = true;
            } else {
                z14 = true;
                i16 = 2;
            }
            ?? r74 = i17 % 3 == 0 ? 0 : i17 % 3 == z14 ? z14 : 2;
            if (this.f323798o == f323781x) {
                z14 = false;
            }
            return new a(spannableStringBuilder, alignment, f17, 0, i16, f16, r74, -3.4028235E38f, z14, this.f323798o, this.f323788e);
        }

        /* renamed from: d */
        public SpannableString m247724d() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f323785b);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.f323799p != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.f323799p, length, 33);
                }
                if (this.f323800q != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.f323800q, length, 33);
                }
                if (this.f323801r != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f323802s), this.f323801r, length, 33);
                }
                if (this.f323803t != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f323804u), this.f323803t, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        /* renamed from: e */
        public void m247725e() {
            this.f323784a.clear();
            this.f323785b.clear();
            this.f323799p = -1;
            this.f323800q = -1;
            this.f323801r = -1;
            this.f323803t = -1;
            this.f323805v = 0;
        }

        /* renamed from: f */
        public void m247726f(boolean z14, boolean z15, boolean z16, int i14, boolean z17, int i15, int i16, int i17, int i18, int i19, int i24, int i25) {
            this.f323786c = true;
            this.f323787d = z14;
            this.f323794k = z15;
            this.f323788e = i14;
            this.f323789f = z17;
            this.f323790g = i15;
            this.f323791h = i16;
            this.f323792i = i19;
            int i26 = i17 + 1;
            if (this.f323793j != i26) {
                this.f323793j = i26;
                while (true) {
                    if ((!z15 || this.f323784a.size() < this.f323793j) && this.f323784a.size() < 15) {
                        break;
                    } else {
                        this.f323784a.remove(0);
                    }
                }
            }
            if (i24 != 0 && this.f323796m != i24) {
                this.f323796m = i24;
                int i27 = i24 - 1;
                m247735q(f323776D[i27], f323782y, f323775C[i27], 0, f323773A[i27], f323774B[i27], f323783z[i27]);
            }
            if (i25 == 0 || this.f323797n == i25) {
                return;
            }
            this.f323797n = i25;
            int i28 = i25 - 1;
            m247731m(0, 1, 1, false, false, f323778F[i28], f323777E[i28]);
            m247732n(f323780w, f323779G[i28], f323781x);
        }

        /* renamed from: i */
        public boolean m247727i() {
            return this.f323786c;
        }

        /* renamed from: j */
        public boolean m247728j() {
            if (m247727i()) {
                return this.f323784a.isEmpty() && this.f323785b.length() == 0;
            }
            return true;
        }

        /* renamed from: k */
        public boolean m247729k() {
            return this.f323787d;
        }

        /* renamed from: l */
        public void m247730l() {
            m247725e();
            this.f323786c = false;
            this.f323787d = false;
            this.f323788e = 4;
            this.f323789f = false;
            this.f323790g = 0;
            this.f323791h = 0;
            this.f323792i = 0;
            this.f323793j = 15;
            this.f323794k = true;
            this.f323795l = 0;
            this.f323796m = 0;
            this.f323797n = 0;
            int i14 = f323781x;
            this.f323798o = i14;
            this.f323802s = f323780w;
            this.f323804u = i14;
        }

        /* renamed from: m */
        public void m247731m(int i14, int i15, int i16, boolean z14, boolean z15, int i17, int i18) {
            if (this.f323799p != -1) {
                if (!z14) {
                    this.f323785b.setSpan(new StyleSpan(2), this.f323799p, this.f323785b.length(), 33);
                    this.f323799p = -1;
                }
            } else if (z14) {
                this.f323799p = this.f323785b.length();
            }
            if (this.f323800q == -1) {
                if (z15) {
                    this.f323800q = this.f323785b.length();
                }
            } else {
                if (z15) {
                    return;
                }
                this.f323785b.setSpan(new UnderlineSpan(), this.f323800q, this.f323785b.length(), 33);
                this.f323800q = -1;
            }
        }

        /* renamed from: n */
        public void m247732n(int i14, int i15, int i16) {
            if (this.f323801r != -1 && this.f323802s != i14) {
                this.f323785b.setSpan(new ForegroundColorSpan(this.f323802s), this.f323801r, this.f323785b.length(), 33);
            }
            if (i14 != f323780w) {
                this.f323801r = this.f323785b.length();
                this.f323802s = i14;
            }
            if (this.f323803t != -1 && this.f323804u != i15) {
                this.f323785b.setSpan(new BackgroundColorSpan(this.f323804u), this.f323803t, this.f323785b.length(), 33);
            }
            if (i15 != f323781x) {
                this.f323803t = this.f323785b.length();
                this.f323804u = i15;
            }
        }

        /* renamed from: o */
        public void m247733o(int i14, int i15) {
            if (this.f323805v != i14) {
                m247721a('\n');
            }
            this.f323805v = i14;
        }

        /* renamed from: p */
        public void m247734p(boolean z14) {
            this.f323787d = z14;
        }

        /* renamed from: q */
        public void m247735q(int i14, int i15, boolean z14, int i16, int i17, int i18, int i19) {
            this.f323798o = i14;
            this.f323795l = i19;
        }
    }

    /* compiled from: Cea708Decoder.java */
    /* renamed from: w6.c$c */
    public static final class c {

        /* renamed from: a */
        public final int f323806a;

        /* renamed from: b */
        public final int f323807b;

        /* renamed from: c */
        public final byte[] f323808c;

        /* renamed from: d */
        public int f323809d = 0;

        public c(int i14, int i15) {
            this.f323806a = i14;
            this.f323807b = i15;
            this.f323808c = new byte[(i15 * 2) - 1];
        }
    }

    public C78900c(int i14, List<byte[]> list) {
        this.f323763k = i14 == -1 ? 1 : i14;
        this.f323762j = list != null && C4184e.m19128f(list);
        this.f323764l = new b[8];
        for (int i15 = 0; i15 < 8; i15++) {
            this.f323764l[i15] = new b();
        }
        this.f323765m = this.f323764l[0];
    }

    /* renamed from: F */
    private void m247700F() {
        for (int i14 = 0; i14 < 8; i14++) {
            this.f323764l[i14].m247730l();
        }
    }

    /* renamed from: q */
    private List<C28880a> m247701q() {
        a aVarM247723c;
        ArrayList arrayList = new ArrayList();
        for (int i14 = 0; i14 < 8; i14++) {
            if (!this.f323764l[i14].m247728j() && this.f323764l[i14].m247729k() && (aVarM247723c = this.f323764l[i14].m247723c()) != null) {
                arrayList.add(aVarM247723c);
            }
        }
        Collections.sort(arrayList, a.f323770c);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i15 = 0; i15 < arrayList.size(); i15++) {
            arrayList2.add(((a) arrayList.get(i15)).f323771a);
        }
        return Collections.unmodifiableList(arrayList2);
    }

    /* renamed from: A */
    public final void m247702A() {
        this.f323765m.m247731m(this.f323760h.m19369h(4), this.f323760h.m19369h(2), this.f323760h.m19369h(2), this.f323760h.m19368g(), this.f323760h.m19368g(), this.f323760h.m19369h(3), this.f323760h.m19369h(3));
    }

    /* renamed from: B */
    public final void m247703B() {
        int iM247720h = b.m247720h(this.f323760h.m19369h(2), this.f323760h.m19369h(2), this.f323760h.m19369h(2), this.f323760h.m19369h(2));
        int iM247720h2 = b.m247720h(this.f323760h.m19369h(2), this.f323760h.m19369h(2), this.f323760h.m19369h(2), this.f323760h.m19369h(2));
        this.f323760h.m19379r(2);
        this.f323765m.m247732n(iM247720h, iM247720h2, b.m247719g(this.f323760h.m19369h(2), this.f323760h.m19369h(2), this.f323760h.m19369h(2)));
    }

    /* renamed from: C */
    public final void m247704C() {
        this.f323760h.m19379r(4);
        int iM19369h = this.f323760h.m19369h(4);
        this.f323760h.m19379r(2);
        this.f323765m.m247733o(iM19369h, this.f323760h.m19369h(6));
    }

    /* renamed from: D */
    public final void m247705D() {
        int iM247720h = b.m247720h(this.f323760h.m19369h(2), this.f323760h.m19369h(2), this.f323760h.m19369h(2), this.f323760h.m19369h(2));
        int iM19369h = this.f323760h.m19369h(2);
        int iM247719g = b.m247719g(this.f323760h.m19369h(2), this.f323760h.m19369h(2), this.f323760h.m19369h(2));
        if (this.f323760h.m19368g()) {
            iM19369h |= 4;
        }
        boolean zM19368g = this.f323760h.m19368g();
        int iM19369h2 = this.f323760h.m19369h(2);
        int iM19369h3 = this.f323760h.m19369h(2);
        int iM19369h4 = this.f323760h.m19369h(2);
        this.f323760h.m19379r(8);
        this.f323765m.m247735q(iM247720h, iM247719g, zM19368g, iM19369h, iM19369h2, iM19369h3, iM19369h4);
    }

    /* renamed from: E */
    public final void m247706E() {
        c cVar = this.f323768p;
        if (cVar.f323809d != (cVar.f323807b * 2) - 1) {
            C4203p.m19336b("Cea708Decoder", "DtvCcPacket ended prematurely; size is " + ((this.f323768p.f323807b * 2) - 1) + ", but current index is " + this.f323768p.f323809d + " (sequence number " + this.f323768p.f323806a + ");");
        }
        C4211x c4211x = this.f323760h;
        c cVar2 = this.f323768p;
        c4211x.m19376o(cVar2.f323808c, cVar2.f323809d);
        boolean z14 = false;
        while (true) {
            if (this.f323760h.m19363b() <= 0) {
                break;
            }
            int iM19369h = this.f323760h.m19369h(3);
            int iM19369h2 = this.f323760h.m19369h(5);
            if (iM19369h == 7) {
                this.f323760h.m19379r(2);
                iM19369h = this.f323760h.m19369h(6);
                if (iM19369h < 7) {
                    C4203p.m19342h("Cea708Decoder", "Invalid extended service number: " + iM19369h);
                }
            }
            if (iM19369h2 == 0) {
                if (iM19369h != 0) {
                    C4203p.m19342h("Cea708Decoder", "serviceNumber is non-zero (" + iM19369h + ") when blockSize is 0");
                }
            } else if (iM19369h != this.f323763k) {
                this.f323760h.m19380s(iM19369h2);
            } else {
                int iM19366e = this.f323760h.m19366e() + (iM19369h2 * 8);
                while (this.f323760h.m19366e() < iM19366e) {
                    int iM19369h3 = this.f323760h.m19369h(8);
                    if (iM19369h3 == 16) {
                        int iM19369h4 = this.f323760h.m19369h(8);
                        if (iM19369h4 <= 31) {
                            m247710t(iM19369h4);
                        } else {
                            if (iM19369h4 <= 127) {
                                m247715y(iM19369h4);
                            } else if (iM19369h4 <= 159) {
                                m247711u(iM19369h4);
                            } else if (iM19369h4 <= 255) {
                                m247716z(iM19369h4);
                            } else {
                                C4203p.m19342h("Cea708Decoder", "Invalid extended command: " + iM19369h4);
                            }
                            z14 = true;
                        }
                    } else if (iM19369h3 <= 31) {
                        m247708r(iM19369h3);
                    } else {
                        if (iM19369h3 <= 127) {
                            m247713w(iM19369h3);
                        } else if (iM19369h3 <= 159) {
                            m247709s(iM19369h3);
                        } else if (iM19369h3 <= 255) {
                            m247714x(iM19369h3);
                        } else {
                            C4203p.m19342h("Cea708Decoder", "Invalid base command: " + iM19369h3);
                        }
                        z14 = true;
                    }
                }
            }
        }
        if (z14) {
            this.f323766n = m247701q();
        }
    }

    @Override // p694w6.AbstractC78902e, p664v6.InterfaceC77303l
    /* renamed from: d */
    public /* bridge */ /* synthetic */ void mo242593d(long j14) {
        super.mo242593d(j14);
    }

    @Override // p694w6.AbstractC78902e
    /* renamed from: f */
    public InterfaceC77302k mo247673f() {
        List<C28880a> list = this.f323766n;
        this.f323767o = list;
        return new C78903f((List) C4176a.m19074e(list));
    }

    @Override // p694w6.AbstractC78902e, p399l5.InterfaceC42992d
    public void flush() {
        super.flush();
        this.f323766n = null;
        this.f323767o = null;
        this.f323769q = 0;
        this.f323765m = this.f323764l[0];
        m247700F();
        this.f323768p = null;
    }

    @Override // p694w6.AbstractC78902e
    /* renamed from: g */
    public void mo247674g(C77306o c77306o) {
        ByteBuffer byteBuffer = (ByteBuffer) C4176a.m19074e(c77306o.f23225g);
        this.f323759g.m19399S(byteBuffer.array(), byteBuffer.limit());
        while (this.f323759g.m19404a() >= 3) {
            int iM19388H = this.f323759g.m19388H();
            int i14 = iM19388H & 3;
            boolean z14 = (iM19388H & 4) == 4;
            byte bM19388H = (byte) this.f323759g.m19388H();
            byte bM19388H2 = (byte) this.f323759g.m19388H();
            if (i14 == 2 || i14 == 3) {
                if (z14) {
                    if (i14 == 3) {
                        m247707p();
                        int i15 = (bM19388H & MessagePack.Code.NIL) >> 6;
                        int i16 = this.f323761i;
                        if (i16 != -1 && i15 != (i16 + 1) % 4) {
                            m247700F();
                            C4203p.m19342h("Cea708Decoder", "Sequence number discontinuity. previous=" + this.f323761i + " current=" + i15);
                        }
                        this.f323761i = i15;
                        int i17 = bM19388H & Utf8.REPLACEMENT_BYTE;
                        if (i17 == 0) {
                            i17 = 64;
                        }
                        c cVar = new c(i15, i17);
                        this.f323768p = cVar;
                        byte[] bArr = cVar.f323808c;
                        int i18 = cVar.f323809d;
                        cVar.f323809d = i18 + 1;
                        bArr[i18] = bM19388H2;
                    } else {
                        C4176a.m19070a(i14 == 2);
                        c cVar2 = this.f323768p;
                        if (cVar2 == null) {
                            C4203p.m19337c("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = cVar2.f323808c;
                            int i19 = cVar2.f323809d;
                            int i24 = i19 + 1;
                            cVar2.f323809d = i24;
                            bArr2[i19] = bM19388H;
                            cVar2.f323809d = i19 + 2;
                            bArr2[i24] = bM19388H2;
                        }
                    }
                    c cVar3 = this.f323768p;
                    if (cVar3.f323809d == (cVar3.f323807b * 2) - 1) {
                        m247707p();
                    }
                }
            }
        }
    }

    @Override // p694w6.AbstractC78902e
    /* renamed from: h */
    public /* bridge */ /* synthetic */ C77306o mo135595b() throws SubtitleDecoderException {
        return super.mo135595b();
    }

    @Override // p694w6.AbstractC78902e
    /* renamed from: i */
    public /* bridge */ /* synthetic */ AbstractC77307p mo135594a() throws SubtitleDecoderException {
        return super.mo135594a();
    }

    @Override // p694w6.AbstractC78902e
    /* renamed from: l */
    public boolean mo247677l() {
        return this.f323766n != this.f323767o;
    }

    @Override // p694w6.AbstractC78902e
    /* renamed from: m */
    public /* bridge */ /* synthetic */ void mo135596e(C77306o c77306o) throws SubtitleDecoderException {
        super.mo135596e(c77306o);
    }

    /* renamed from: p */
    public final void m247707p() {
        if (this.f323768p == null) {
            return;
        }
        m247706E();
        this.f323768p = null;
    }

    /* renamed from: r */
    public final void m247708r(int i14) {
        if (i14 != 0) {
            if (i14 == 3) {
                this.f323766n = m247701q();
                return;
            }
            if (i14 == 8) {
                this.f323765m.m247722b();
                return;
            }
            switch (i14) {
                case 12:
                    m247700F();
                    break;
                case 13:
                    this.f323765m.m247721a('\n');
                    break;
                case 14:
                    break;
                default:
                    if (i14 >= 17 && i14 <= 23) {
                        C4203p.m19342h("Cea708Decoder", "Currently unsupported COMMAND_EXT1 Command: " + i14);
                        this.f323760h.m19379r(8);
                        break;
                    } else if (i14 >= 24 && i14 <= 31) {
                        C4203p.m19342h("Cea708Decoder", "Currently unsupported COMMAND_P16 Command: " + i14);
                        this.f323760h.m19379r(16);
                        break;
                    } else {
                        C4203p.m19342h("Cea708Decoder", "Invalid C0 command: " + i14);
                        break;
                    }
                    break;
            }
        }
    }

    @Override // p694w6.AbstractC78902e, p399l5.InterfaceC42992d
    public /* bridge */ /* synthetic */ void release() {
        super.release();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: s */
    public final void m247709s(int i14) {
        int i15 = 1;
        switch (i14) {
            case 128:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case BuildConfig.VERSION_CODE /* 135 */:
                int i16 = i14 - 128;
                if (this.f323769q != i16) {
                    this.f323769q = i16;
                    this.f323765m = this.f323764l[i16];
                    break;
                }
                break;
            case ModuleDescriptor.MODULE_VERSION /* 136 */:
                while (i15 <= 8) {
                    if (this.f323760h.m19368g()) {
                        this.f323764l[8 - i15].m247725e();
                    }
                    i15++;
                }
                break;
            case 137:
                for (int i17 = 1; i17 <= 8; i17++) {
                    if (this.f323760h.m19368g()) {
                        this.f323764l[8 - i17].m247734p(true);
                    }
                }
                break;
            case 138:
                while (i15 <= 8) {
                    if (this.f323760h.m19368g()) {
                        this.f323764l[8 - i15].m247734p(false);
                    }
                    i15++;
                }
                break;
            case 139:
                for (int i18 = 1; i18 <= 8; i18++) {
                    if (this.f323760h.m19368g()) {
                        this.f323764l[8 - i18].m247734p(!r0.m247729k());
                    }
                }
                break;
            case 140:
                while (i15 <= 8) {
                    if (this.f323760h.m19368g()) {
                        this.f323764l[8 - i15].m247730l();
                    }
                    i15++;
                }
                break;
            case 141:
                this.f323760h.m19379r(8);
                break;
            case 142:
                break;
            case 143:
                m247700F();
                break;
            case 144:
                if (this.f323765m.m247727i()) {
                    m247702A();
                    break;
                } else {
                    this.f323760h.m19379r(16);
                    break;
                }
            case 145:
                if (this.f323765m.m247727i()) {
                    m247703B();
                    break;
                } else {
                    this.f323760h.m19379r(24);
                    break;
                }
            case 146:
                if (this.f323765m.m247727i()) {
                    m247704C();
                    break;
                } else {
                    this.f323760h.m19379r(16);
                    break;
                }
            case 147:
            case 148:
            case 149:
            case 150:
            default:
                C4203p.m19342h("Cea708Decoder", "Invalid C1 command: " + i14);
                break;
            case 151:
                if (this.f323765m.m247727i()) {
                    m247705D();
                    break;
                } else {
                    this.f323760h.m19379r(32);
                    break;
                }
            case 152:
            case 153:
            case 154:
            case 155:
            case 156:
            case 157:
            case 158:
            case 159:
                int i19 = i14 - 152;
                m247712v(i19);
                if (this.f323769q != i19) {
                    this.f323769q = i19;
                    this.f323765m = this.f323764l[i19];
                    break;
                }
                break;
        }
    }

    /* renamed from: t */
    public final void m247710t(int i14) {
        if (i14 <= 7) {
            return;
        }
        if (i14 <= 15) {
            this.f323760h.m19379r(8);
        } else if (i14 <= 23) {
            this.f323760h.m19379r(16);
        } else if (i14 <= 31) {
            this.f323760h.m19379r(24);
        }
    }

    /* renamed from: u */
    public final void m247711u(int i14) {
        if (i14 <= 135) {
            this.f323760h.m19379r(32);
            return;
        }
        if (i14 <= 143) {
            this.f323760h.m19379r(40);
        } else if (i14 <= 159) {
            this.f323760h.m19379r(2);
            this.f323760h.m19379r(this.f323760h.m19369h(6) * 8);
        }
    }

    /* renamed from: v */
    public final void m247712v(int i14) {
        b bVar = this.f323764l[i14];
        this.f323760h.m19379r(2);
        boolean zM19368g = this.f323760h.m19368g();
        boolean zM19368g2 = this.f323760h.m19368g();
        boolean zM19368g3 = this.f323760h.m19368g();
        int iM19369h = this.f323760h.m19369h(3);
        boolean zM19368g4 = this.f323760h.m19368g();
        int iM19369h2 = this.f323760h.m19369h(7);
        int iM19369h3 = this.f323760h.m19369h(8);
        int iM19369h4 = this.f323760h.m19369h(4);
        int iM19369h5 = this.f323760h.m19369h(4);
        this.f323760h.m19379r(2);
        int iM19369h6 = this.f323760h.m19369h(6);
        this.f323760h.m19379r(2);
        bVar.m247726f(zM19368g, zM19368g2, zM19368g3, iM19369h, zM19368g4, iM19369h2, iM19369h3, iM19369h5, iM19369h6, iM19369h4, this.f323760h.m19369h(3), this.f323760h.m19369h(3));
    }

    /* renamed from: w */
    public final void m247713w(int i14) {
        if (i14 == 127) {
            this.f323765m.m247721a((char) 9835);
        } else {
            this.f323765m.m247721a((char) (i14 & SuggestionResultType.REGION));
        }
    }

    /* renamed from: x */
    public final void m247714x(int i14) {
        this.f323765m.m247721a((char) (i14 & SuggestionResultType.REGION));
    }

    /* renamed from: y */
    public final void m247715y(int i14) {
        if (i14 == 32) {
            this.f323765m.m247721a(' ');
            return;
        }
        if (i14 == 33) {
            this.f323765m.m247721a((char) 160);
            return;
        }
        if (i14 == 37) {
            this.f323765m.m247721a((char) 8230);
            return;
        }
        if (i14 == 42) {
            this.f323765m.m247721a((char) 352);
            return;
        }
        if (i14 == 44) {
            this.f323765m.m247721a((char) 338);
            return;
        }
        if (i14 == 63) {
            this.f323765m.m247721a((char) 376);
            return;
        }
        if (i14 == 57) {
            this.f323765m.m247721a((char) 8482);
            return;
        }
        if (i14 == 58) {
            this.f323765m.m247721a((char) 353);
            return;
        }
        if (i14 == 60) {
            this.f323765m.m247721a((char) 339);
            return;
        }
        if (i14 == 61) {
            this.f323765m.m247721a((char) 8480);
            return;
        }
        switch (i14) {
            case 48:
                this.f323765m.m247721a((char) 9608);
                break;
            case 49:
                this.f323765m.m247721a((char) 8216);
                break;
            case 50:
                this.f323765m.m247721a((char) 8217);
                break;
            case 51:
                this.f323765m.m247721a((char) 8220);
                break;
            case 52:
                this.f323765m.m247721a((char) 8221);
                break;
            case 53:
                this.f323765m.m247721a((char) 8226);
                break;
            default:
                switch (i14) {
                    case 118:
                        this.f323765m.m247721a((char) 8539);
                        break;
                    case 119:
                        this.f323765m.m247721a((char) 8540);
                        break;
                    case Constants.SWIPE_MIN_DISTANCE /* 120 */:
                        this.f323765m.m247721a((char) 8541);
                        break;
                    case 121:
                        this.f323765m.m247721a((char) 8542);
                        break;
                    case 122:
                        this.f323765m.m247721a((char) 9474);
                        break;
                    case 123:
                        this.f323765m.m247721a((char) 9488);
                        break;
                    case 124:
                        this.f323765m.m247721a((char) 9492);
                        break;
                    case TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION /* 125 */:
                        this.f323765m.m247721a((char) 9472);
                        break;
                    case WebSocketProtocol.PAYLOAD_SHORT /* 126 */:
                        this.f323765m.m247721a((char) 9496);
                        break;
                    case 127:
                        this.f323765m.m247721a((char) 9484);
                        break;
                    default:
                        C4203p.m19342h("Cea708Decoder", "Invalid G2 character: " + i14);
                        break;
                }
        }
    }

    /* renamed from: z */
    public final void m247716z(int i14) {
        if (i14 == 160) {
            this.f323765m.m247721a((char) 13252);
            return;
        }
        C4203p.m19342h("Cea708Decoder", "Invalid G3 character: " + i14);
        this.f323765m.m247721a('_');
    }
}
