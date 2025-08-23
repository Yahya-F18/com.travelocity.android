package p465o5;

import android.text.TextUtils;
import androidx.media3.common.C4165a;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4185e0;
import androidx.media3.common.util.C4212y;
import java.io.IOException;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p037b6.C6076i0;
import p037b6.InterfaceC6078j0;
import p037b6.InterfaceC6086n0;
import p037b6.InterfaceC6091q;
import p037b6.InterfaceC6093r;
import p037b6.InterfaceC6095s;
import p171d7.C21303h;
import p664v6.C77311t;
import p664v6.InterfaceC77309r;

/* compiled from: WebvttExtractor.java */
/* renamed from: o5.t */
/* loaded from: classes.dex */
public final class C57003t implements InterfaceC6091q {

    /* renamed from: i */
    public static final Pattern f225937i = Pattern.compile("LOCAL:([^,]+)");

    /* renamed from: j */
    public static final Pattern f225938j = Pattern.compile("MPEGTS:(-?\\d+)");

    /* renamed from: a */
    public final String f225939a;

    /* renamed from: b */
    public final C4185e0 f225940b;

    /* renamed from: d */
    public final InterfaceC77309r.a f225942d;

    /* renamed from: e */
    public final boolean f225943e;

    /* renamed from: f */
    public InterfaceC6095s f225944f;

    /* renamed from: h */
    public int f225946h;

    /* renamed from: c */
    public final C4212y f225941c = new C4212y();

    /* renamed from: g */
    public byte[] f225945g = new byte[1024];

    public C57003t(String str, C4185e0 c4185e0, InterfaceC77309r.a aVar, boolean z14) {
        this.f225939a = str;
        this.f225940b = c4185e0;
        this.f225942d = aVar;
        this.f225943e = z14;
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: a */
    public void mo21118a(long j14, long j15) {
        throw new IllegalStateException();
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: b */
    public void mo21119b(InterfaceC6095s interfaceC6095s) {
        this.f225944f = this.f225943e ? new C77311t(interfaceC6095s, this.f225942d) : interfaceC6095s;
        interfaceC6095s.mo21244a(new InterfaceC6078j0.b(-9223372036854775807L));
    }

    /* renamed from: c */
    public final InterfaceC6086n0 m177802c(long j14) {
        InterfaceC6086n0 interfaceC6086n0Mo21255m = this.f225944f.mo21255m(0, 3);
        interfaceC6086n0Mo21255m.mo21330f(new C4165a.b().m18931i0("text/vtt").m18922Z(this.f225939a).m18935m0(j14).m18904H());
        this.f225944f.mo21254k();
        return interfaceC6086n0Mo21255m;
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: e */
    public int mo21120e(InterfaceC6093r interfaceC6093r, C6076i0 c6076i0) throws IOException, NumberFormatException {
        C4176a.m19074e(this.f225944f);
        int length = (int) interfaceC6093r.getLength();
        int i14 = this.f225946h;
        byte[] bArr = this.f225945g;
        if (i14 == bArr.length) {
            this.f225945g = Arrays.copyOf(bArr, ((length != -1 ? length : bArr.length) * 3) / 2);
        }
        byte[] bArr2 = this.f225945g;
        int i15 = this.f225946h;
        int i16 = interfaceC6093r.read(bArr2, i15, bArr2.length - i15);
        if (i16 != -1) {
            int i17 = this.f225946h + i16;
            this.f225946h = i17;
            if (length == -1 || i17 != length) {
                return 0;
            }
        }
        m177803f();
        return -1;
    }

    /* renamed from: f */
    public final void m177803f() throws ParserException, NumberFormatException {
        C4212y c4212y = new C4212y(this.f225945g);
        C21303h.m62612e(c4212y);
        long jM19129h = 0;
        long jM62611d = 0;
        for (String strM19422s = c4212y.m19422s(); !TextUtils.isEmpty(strM19422s); strM19422s = c4212y.m19422s()) {
            if (strM19422s.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher = f225937i.matcher(strM19422s);
                if (!matcher.find()) {
                    throw ParserException.m18851a("X-TIMESTAMP-MAP doesn't contain local timestamp: " + strM19422s, null);
                }
                Matcher matcher2 = f225938j.matcher(strM19422s);
                if (!matcher2.find()) {
                    throw ParserException.m18851a("X-TIMESTAMP-MAP doesn't contain media timestamp: " + strM19422s, null);
                }
                jM62611d = C21303h.m62611d((String) C4176a.m19074e(matcher.group(1)));
                jM19129h = C4185e0.m19129h(Long.parseLong((String) C4176a.m19074e(matcher2.group(1))));
            }
        }
        Matcher matcherM62608a = C21303h.m62608a(c4212y);
        if (matcherM62608a == null) {
            m177802c(0L);
            return;
        }
        long jM62611d2 = C21303h.m62611d((String) C4176a.m19074e(matcherM62608a.group(1)));
        long jM19133b = this.f225940b.m19133b(C4185e0.m19131l((jM19129h + jM62611d2) - jM62611d));
        InterfaceC6086n0 interfaceC6086n0M177802c = m177802c(jM19133b - jM62611d2);
        this.f225941c.m19399S(this.f225945g, this.f225946h);
        interfaceC6086n0M177802c.m27025b(this.f225941c, this.f225946h);
        interfaceC6086n0M177802c.mo21329e(jM19133b, 1, this.f225946h, 0, null);
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: g */
    public boolean mo21121g(InterfaceC6093r interfaceC6093r) throws IOException {
        interfaceC6093r.mo26884i(this.f225945g, 0, 6, false);
        this.f225941c.m19399S(this.f225945g, 6);
        if (C21303h.m62609b(this.f225941c)) {
            return true;
        }
        interfaceC6093r.mo26884i(this.f225945g, 6, 3, false);
        this.f225941c.m19399S(this.f225945g, 9);
        return C21303h.m62609b(this.f225941c);
    }

    @Override // p037b6.InterfaceC6091q
    public void release() {
    }
}
