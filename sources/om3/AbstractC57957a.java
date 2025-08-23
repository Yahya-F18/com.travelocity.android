package om3;

import java.util.Map;
import mm3.C52609q;

/* compiled from: ArrayBasedCharEscaper.java */
/* renamed from: om3.a */
/* loaded from: classes10.dex */
public abstract class AbstractC57957a extends AbstractC57959c {

    /* renamed from: b */
    public final char[][] f230477b;

    /* renamed from: c */
    public final int f230478c;

    /* renamed from: d */
    public final char f230479d;

    /* renamed from: e */
    public final char f230480e;

    public AbstractC57957a(Map<Character, String> map, char c14, char c15) {
        this(C57958b.m181256a(map), c14, c15);
    }

    @Override // om3.AbstractC57961e
    /* renamed from: a */
    public final String mo181253a(String str) {
        C52609q.m165296q(str);
        for (int i14 = 0; i14 < str.length(); i14++) {
            char cCharAt = str.charAt(i14);
            if ((cCharAt < this.f230478c && this.f230477b[cCharAt] != null) || cCharAt > this.f230480e || cCharAt < this.f230479d) {
                return m181260c(str, i14);
            }
        }
        return str;
    }

    @Override // om3.AbstractC57959c
    /* renamed from: b */
    public final char[] mo181254b(char c14) {
        char[] cArr;
        if (c14 < this.f230478c && (cArr = this.f230477b[c14]) != null) {
            return cArr;
        }
        if (c14 < this.f230479d || c14 > this.f230480e) {
            return mo181255e(c14);
        }
        return null;
    }

    /* renamed from: e */
    public abstract char[] mo181255e(char c14);

    public AbstractC57957a(C57958b c57958b, char c14, char c15) {
        C52609q.m165296q(c57958b);
        char[][] cArrM181258c = c57958b.m181258c();
        this.f230477b = cArrM181258c;
        this.f230478c = cArrM181258c.length;
        if (c15 < c14) {
            c15 = 0;
            c14 = 65535;
        }
        this.f230479d = c14;
        this.f230480e = c15;
    }
}
