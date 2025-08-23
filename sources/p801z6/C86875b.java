package p801z6;

import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import androidx.media3.common.util.C4212y;
import androidx.media3.common.util.InterfaceC4190h;
import com.expedia.android.foundation.remotelogger.model.ConfigurationKt;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import mm3.C52594c;
import mm3.C52597e;
import p261g5.C28880a;
import p664v6.C77296e;
import p664v6.InterfaceC77309r;
import p801z6.C86876c;

/* compiled from: SsaParser.java */
/* renamed from: z6.b */
/* loaded from: classes12.dex */
public final class C86875b implements InterfaceC77309r {

    /* renamed from: g */
    public static final Pattern f358659g = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* renamed from: a */
    public final boolean f358660a;

    /* renamed from: b */
    public final C86874a f358661b;

    /* renamed from: d */
    public Map<String, C86876c> f358663d;

    /* renamed from: e */
    public float f358664e = -3.4028235E38f;

    /* renamed from: f */
    public float f358665f = -3.4028235E38f;

    /* renamed from: c */
    public final C4212y f358662c = new C4212y();

    public C86875b(List<byte[]> list) {
        if (list == null || list.isEmpty()) {
            this.f358660a = false;
            this.f358661b = null;
            return;
        }
        this.f358660a = true;
        String strM19198H = C4197k0.m19198H(list.get(0));
        C4176a.m19070a(strM19198H.startsWith("Format:"));
        this.f358661b = (C86874a) C4176a.m19074e(C86874a.m272625a(strM19198H));
        m272637k(new C4212y(list.get(1)), C52597e.f210590c);
    }

    /* renamed from: e */
    public static int m272626e(long j14, List<Long> list, List<List<C28880a>> list2) {
        int i14;
        int size = list.size() - 1;
        while (true) {
            if (size < 0) {
                i14 = 0;
                break;
            }
            if (list.get(size).longValue() == j14) {
                return size;
            }
            if (list.get(size).longValue() < j14) {
                i14 = size + 1;
                break;
            }
            size--;
        }
        list.add(i14, Long.valueOf(j14));
        list2.add(i14, i14 == 0 ? new ArrayList() : new ArrayList(list2.get(i14 - 1)));
        return i14;
    }

    /* renamed from: f */
    public static float m272627f(int i14) {
        if (i14 == 0) {
            return 0.05f;
        }
        if (i14 != 1) {
            return i14 != 2 ? -3.4028235E38f : 0.95f;
        }
        return 0.5f;
    }

    /* renamed from: g */
    public static C28880a m272628g(String str, C86876c c86876c, C86876c.b bVar, float f14, float f15) {
        SpannableString spannableString = new SpannableString(str);
        C28880a.b bVarM86031o = new C28880a.b().m86031o(spannableString);
        if (c86876c != null) {
            if (c86876c.f358668c != null) {
                spannableString.setSpan(new ForegroundColorSpan(c86876c.f358668c.intValue()), 0, spannableString.length(), 33);
            }
            if (c86876c.f358675j == 3 && c86876c.f358669d != null) {
                spannableString.setSpan(new BackgroundColorSpan(c86876c.f358669d.intValue()), 0, spannableString.length(), 33);
            }
            float f16 = c86876c.f358670e;
            if (f16 != -3.4028235E38f && f15 != -3.4028235E38f) {
                bVarM86031o.m86033q(f16 / f15, 1);
            }
            boolean z14 = c86876c.f358671f;
            if (z14 && c86876c.f358672g) {
                spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
            } else if (z14) {
                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
            } else if (c86876c.f358672g) {
                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
            }
            if (c86876c.f358673h) {
                spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 33);
            }
            if (c86876c.f358674i) {
                spannableString.setSpan(new StrikethroughSpan(), 0, spannableString.length(), 33);
            }
        }
        int i14 = bVar.f358691a;
        if (i14 == -1) {
            i14 = c86876c != null ? c86876c.f358667b : -1;
        }
        bVarM86031o.m86032p(m272633q(i14)).m86028l(m272632p(i14)).m86025i(m272631o(i14));
        PointF pointF = bVar.f358692b;
        if (pointF == null || f15 == -3.4028235E38f || f14 == -3.4028235E38f) {
            bVarM86031o.m86027k(m272627f(bVarM86031o.m86020d()));
            bVarM86031o.m86024h(m272627f(bVarM86031o.m86019c()), 0);
        } else {
            bVarM86031o.m86027k(pointF.x / f14);
            bVarM86031o.m86024h(bVar.f358692b.y / f15, 0);
        }
        return bVarM86031o.m86017a();
    }

    /* renamed from: m */
    public static Map<String, C86876c> m272629m(C4212y c4212y, Charset charset) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C86876c.a aVarM272648a = null;
        while (true) {
            String strM19423t = c4212y.m19423t(charset);
            if (strM19423t == null || (c4212y.m19404a() != 0 && c4212y.m19411h(charset) == '[')) {
                break;
            }
            if (strM19423t.startsWith("Format:")) {
                aVarM272648a = C86876c.a.m272648a(strM19423t);
            } else if (strM19423t.startsWith("Style:")) {
                if (aVarM272648a == null) {
                    C4203p.m19342h("SsaParser", "Skipping 'Style:' line before 'Format:' line: " + strM19423t);
                } else {
                    C86876c c86876cM272640b = C86876c.m272640b(strM19423t, aVarM272648a);
                    if (c86876cM272640b != null) {
                        linkedHashMap.put(c86876cM272640b.f358666a, c86876cM272640b);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    /* renamed from: n */
    public static long m272630n(String str) {
        Matcher matcher = f358659g.matcher(str.trim());
        if (matcher.matches()) {
            return (Long.parseLong((String) C4197k0.m19260i(matcher.group(1))) * 3600000000L) + (Long.parseLong((String) C4197k0.m19260i(matcher.group(2))) * 60000000) + (Long.parseLong((String) C4197k0.m19260i(matcher.group(3))) * 1000000) + (Long.parseLong((String) C4197k0.m19260i(matcher.group(4))) * ConfigurationKt.DEFAULT_LOG_DISPATCH_DELAY);
        }
        return -9223372036854775807L;
    }

    /* renamed from: o */
    public static int m272631o(int i14) {
        switch (i14) {
            case -1:
                break;
            case 0:
            default:
                C4203p.m19342h("SsaParser", "Unknown alignment: " + i14);
                break;
            case 1:
            case 2:
            case 3:
                break;
            case 4:
            case 5:
            case 6:
                break;
            case 7:
            case 8:
            case 9:
                break;
        }
        return Integer.MIN_VALUE;
    }

    /* renamed from: p */
    public static int m272632p(int i14) {
        switch (i14) {
            case -1:
                break;
            case 0:
            default:
                C4203p.m19342h("SsaParser", "Unknown alignment: " + i14);
                break;
            case 1:
            case 4:
            case 7:
                break;
            case 2:
            case 5:
            case 8:
                break;
            case 3:
            case 6:
            case 9:
                break;
        }
        return Integer.MIN_VALUE;
    }

    /* renamed from: q */
    public static Layout.Alignment m272633q(int i14) {
        switch (i14) {
            case -1:
                return null;
            case 0:
            default:
                C4203p.m19342h("SsaParser", "Unknown alignment: " + i14);
                return null;
            case 1:
            case 4:
            case 7:
                return Layout.Alignment.ALIGN_NORMAL;
            case 2:
            case 5:
            case 8:
                return Layout.Alignment.ALIGN_CENTER;
            case 3:
            case 6:
            case 9:
                return Layout.Alignment.ALIGN_OPPOSITE;
        }
    }

    @Override // p664v6.InterfaceC77309r
    /* renamed from: a */
    public void mo881a(byte[] bArr, int i14, int i15, InterfaceC77309r.b bVar, InterfaceC4190h<C77296e> interfaceC4190h) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.f358662c.m19399S(bArr, i15 + i14);
        this.f358662c.m19401U(i14);
        Charset charsetM272634h = m272634h(this.f358662c);
        if (!this.f358660a) {
            m272637k(this.f358662c, charsetM272634h);
        }
        m272636j(this.f358662c, arrayList, arrayList2, charsetM272634h);
        ArrayList arrayList3 = (bVar.f314113a == -9223372036854775807L || !bVar.f314114b) ? null : new ArrayList();
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            List<C28880a> list = arrayList.get(i16);
            if (!list.isEmpty() || i16 == 0) {
                if (i16 == arrayList.size() - 1) {
                    throw new IllegalStateException();
                }
                long jLongValue = arrayList2.get(i16).longValue();
                long jLongValue2 = arrayList2.get(i16 + 1).longValue() - arrayList2.get(i16).longValue();
                long j14 = bVar.f314113a;
                if (j14 == -9223372036854775807L || jLongValue >= j14) {
                    interfaceC4190h.accept(new C77296e(list, jLongValue, jLongValue2));
                } else if (arrayList3 != null) {
                    arrayList3.add(new C77296e(list, jLongValue, jLongValue2));
                }
            }
        }
        if (arrayList3 != null) {
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                interfaceC4190h.accept((C77296e) it.next());
            }
        }
    }

    @Override // p664v6.InterfaceC77309r
    /* renamed from: b */
    public int mo882b() {
        return 1;
    }

    /* renamed from: h */
    public final Charset m272634h(C4212y c4212y) {
        Charset charsetM19396P = c4212y.m19396P();
        return charsetM19396P != null ? charsetM19396P : C52597e.f210590c;
    }

    /* renamed from: i */
    public final void m272635i(String str, C86874a c86874a, List<List<C28880a>> list, List<Long> list2) {
        int i14;
        C4176a.m19070a(str.startsWith("Dialogue:"));
        String[] strArrSplit = str.substring(9).split(",", c86874a.f358658e);
        if (strArrSplit.length != c86874a.f358658e) {
            C4203p.m19342h("SsaParser", "Skipping dialogue line with fewer columns than format: " + str);
            return;
        }
        long jM272630n = m272630n(strArrSplit[c86874a.f358654a]);
        if (jM272630n == -9223372036854775807L) {
            C4203p.m19342h("SsaParser", "Skipping invalid timing: " + str);
            return;
        }
        long jM272630n2 = m272630n(strArrSplit[c86874a.f358655b]);
        if (jM272630n2 == -9223372036854775807L) {
            C4203p.m19342h("SsaParser", "Skipping invalid timing: " + str);
            return;
        }
        Map<String, C86876c> map = this.f358663d;
        C86876c c86876c = (map == null || (i14 = c86874a.f358656c) == -1) ? null : map.get(strArrSplit[i14].trim());
        String str2 = strArrSplit[c86874a.f358657d];
        C28880a c28880aM272628g = m272628g(C86876c.b.m272652d(str2).replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " "), c86876c, C86876c.b.m272650b(str2), this.f358664e, this.f358665f);
        int iM272626e = m272626e(jM272630n2, list2, list);
        for (int iM272626e2 = m272626e(jM272630n, list2, list); iM272626e2 < iM272626e; iM272626e2++) {
            list.get(iM272626e2).add(c28880aM272628g);
        }
    }

    /* renamed from: j */
    public final void m272636j(C4212y c4212y, List<List<C28880a>> list, List<Long> list2, Charset charset) {
        C86874a c86874aM272625a = this.f358660a ? this.f358661b : null;
        while (true) {
            String strM19423t = c4212y.m19423t(charset);
            if (strM19423t == null) {
                return;
            }
            if (strM19423t.startsWith("Format:")) {
                c86874aM272625a = C86874a.m272625a(strM19423t);
            } else if (strM19423t.startsWith("Dialogue:")) {
                if (c86874aM272625a == null) {
                    C4203p.m19342h("SsaParser", "Skipping dialogue line before complete format: " + strM19423t);
                } else {
                    m272635i(strM19423t, c86874aM272625a, list, list2);
                }
            }
        }
    }

    /* renamed from: k */
    public final void m272637k(C4212y c4212y, Charset charset) {
        while (true) {
            String strM19423t = c4212y.m19423t(charset);
            if (strM19423t == null) {
                return;
            }
            if ("[Script Info]".equalsIgnoreCase(strM19423t)) {
                m272638l(c4212y, charset);
            } else if ("[V4+ Styles]".equalsIgnoreCase(strM19423t)) {
                this.f358663d = m272629m(c4212y, charset);
            } else if ("[V4 Styles]".equalsIgnoreCase(strM19423t)) {
                C4203p.m19340f("SsaParser", "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(strM19423t)) {
                return;
            }
        }
    }

    /* renamed from: l */
    public final void m272638l(C4212y c4212y, Charset charset) {
        while (true) {
            String strM19423t = c4212y.m19423t(charset);
            if (strM19423t == null) {
                return;
            }
            if (c4212y.m19404a() != 0 && c4212y.m19411h(charset) == '[') {
                return;
            }
            String[] strArrSplit = strM19423t.split(":");
            if (strArrSplit.length == 2) {
                String strM165221e = C52594c.m165221e(strArrSplit[0].trim());
                strM165221e.getClass();
                if (strM165221e.equals("playresx")) {
                    this.f358664e = Float.parseFloat(strArrSplit[1].trim());
                } else if (strM165221e.equals("playresy")) {
                    try {
                        this.f358665f = Float.parseFloat(strArrSplit[1].trim());
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
    }
}
