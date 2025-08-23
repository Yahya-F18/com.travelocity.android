package p009a7;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4203p;
import androidx.media3.common.util.C4212y;
import androidx.media3.common.util.InterfaceC4190h;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import mm3.C52597e;
import nm3.AbstractC55507l0;
import p664v6.C77296e;
import p664v6.InterfaceC77309r;

/* compiled from: SubripParser.java */
/* renamed from: a7.a */
/* loaded from: classes12.dex */
public final class C0312a implements InterfaceC77309r {

    /* renamed from: d */
    public static final Pattern f1461d = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");

    /* renamed from: e */
    public static final Pattern f1462e = Pattern.compile("\\{\\\\.*?\\}");

    /* renamed from: a */
    public final StringBuilder f1463a = new StringBuilder();

    /* renamed from: b */
    public final ArrayList<String> f1464b = new ArrayList<>();

    /* renamed from: c */
    public final C4212y f1465c = new C4212y();

    /* renamed from: f */
    private Charset m878f(C4212y c4212y) {
        Charset charsetM19396P = c4212y.m19396P();
        return charsetM19396P != null ? charsetM19396P : C52597e.f210590c;
    }

    /* renamed from: g */
    public static float m879g(int i14) {
        if (i14 == 0) {
            return 0.08f;
        }
        if (i14 == 1) {
            return 0.5f;
        }
        if (i14 == 2) {
            return 0.92f;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: h */
    public static long m880h(Matcher matcher, int i14) {
        String strGroup = matcher.group(i14 + 1);
        long j14 = (strGroup != null ? Long.parseLong(strGroup) * 3600000 : 0L) + (Long.parseLong((String) C4176a.m19074e(matcher.group(i14 + 2))) * 60000) + (Long.parseLong((String) C4176a.m19074e(matcher.group(i14 + 3))) * 1000);
        String strGroup2 = matcher.group(i14 + 4);
        if (strGroup2 != null) {
            j14 += Long.parseLong(strGroup2);
        }
        return j14 * 1000;
    }

    @Override // p664v6.InterfaceC77309r
    /* renamed from: a */
    public void mo881a(byte[] bArr, int i14, int i15, InterfaceC77309r.b bVar, InterfaceC4190h<C77296e> interfaceC4190h) throws NumberFormatException {
        long j14;
        String strM19423t;
        String str;
        this.f1465c.m19399S(bArr, i14 + i15);
        this.f1465c.m19401U(i14);
        Charset charsetM878f = m878f(this.f1465c);
        long j15 = -9223372036854775807L;
        ArrayList arrayList = (bVar.f314113a == -9223372036854775807L || !bVar.f314114b) ? null : new ArrayList();
        while (true) {
            String strM19423t2 = this.f1465c.m19423t(charsetM878f);
            if (strM19423t2 == null) {
                break;
            }
            if (strM19423t2.length() != 0) {
                try {
                    Integer.parseInt(strM19423t2);
                    strM19423t = this.f1465c.m19423t(charsetM878f);
                } catch (NumberFormatException unused) {
                    j14 = j15;
                    C4203p.m19342h("SubripParser", "Skipping invalid index: " + strM19423t2);
                }
                if (strM19423t == null) {
                    C4203p.m19342h("SubripParser", "Unexpected end");
                    break;
                }
                Matcher matcher = f1461d.matcher(strM19423t);
                if (matcher.matches()) {
                    long jM880h = m880h(matcher, 1);
                    long jM880h2 = m880h(matcher, 6);
                    int i16 = 0;
                    this.f1463a.setLength(0);
                    this.f1464b.clear();
                    String strM19423t3 = this.f1465c.m19423t(charsetM878f);
                    while (!TextUtils.isEmpty(strM19423t3)) {
                        if (this.f1463a.length() > 0) {
                            this.f1463a.append("<br>");
                        }
                        this.f1463a.append(m884i(strM19423t3, this.f1464b));
                        strM19423t3 = this.f1465c.m19423t(charsetM878f);
                    }
                    Spanned spannedFromHtml = Html.fromHtml(this.f1463a.toString());
                    while (true) {
                        if (i16 >= this.f1464b.size()) {
                            str = null;
                            break;
                        }
                        str = this.f1464b.get(i16);
                        if (str.matches("\\{\\\\an[1-9]\\}")) {
                            break;
                        } else {
                            i16++;
                        }
                    }
                    j14 = j15;
                    long j16 = bVar.f314113a;
                    if (j16 == j14 || jM880h >= j16) {
                        interfaceC4190h.accept(new C77296e(AbstractC55507l0.m172889B(m883e(spannedFromHtml, str)), jM880h, jM880h2 - jM880h));
                    } else if (arrayList != null) {
                        arrayList.add(new C77296e(AbstractC55507l0.m172889B(m883e(spannedFromHtml, str)), jM880h, jM880h2 - jM880h));
                    }
                } else {
                    j14 = j15;
                    C4203p.m19342h("SubripParser", "Skipping invalid timing: " + strM19423t);
                }
                j15 = j14;
            }
        }
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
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

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e6  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p261g5.C28880a m883e(android.text.Spanned r17, java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p009a7.C0312a.m883e(android.text.Spanned, java.lang.String):g5.a");
    }

    /* renamed from: i */
    public final String m884i(String str, ArrayList<String> arrayList) {
        String strTrim = str.trim();
        StringBuilder sb4 = new StringBuilder(strTrim);
        Matcher matcher = f1462e.matcher(strTrim);
        int i14 = 0;
        while (matcher.find()) {
            String strGroup = matcher.group();
            arrayList.add(strGroup);
            int iStart = matcher.start() - i14;
            int length = strGroup.length();
            sb4.replace(iStart, iStart + length, "");
            i14 += length;
        }
        return sb4.toString();
    }
}
