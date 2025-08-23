package p612t6;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.C4212y;
import com.expedia.bookings.data.SuggestionResultType;
import java.io.IOException;
import p037b6.C6096t;
import p037b6.InterfaceC6093r;

/* compiled from: OggPageHeader.java */
/* renamed from: t6.f */
/* loaded from: classes12.dex */
public final class C71833f {

    /* renamed from: a */
    public int f287944a;

    /* renamed from: b */
    public int f287945b;

    /* renamed from: c */
    public long f287946c;

    /* renamed from: d */
    public long f287947d;

    /* renamed from: e */
    public long f287948e;

    /* renamed from: f */
    public long f287949f;

    /* renamed from: g */
    public int f287950g;

    /* renamed from: h */
    public int f287951h;

    /* renamed from: i */
    public int f287952i;

    /* renamed from: j */
    public final int[] f287953j = new int[SuggestionResultType.REGION];

    /* renamed from: k */
    public final C4212y f287954k = new C4212y(SuggestionResultType.REGION);

    /* renamed from: a */
    public boolean m224216a(InterfaceC6093r interfaceC6093r, boolean z14) throws IOException {
        m224217b();
        this.f287954k.m19397Q(27);
        if (!C6096t.m27054b(interfaceC6093r, this.f287954k.m19408e(), 0, 27, z14) || this.f287954k.m19390J() != 1332176723) {
            return false;
        }
        int iM19388H = this.f287954k.m19388H();
        this.f287944a = iM19388H;
        if (iM19388H != 0) {
            if (z14) {
                return false;
            }
            throw ParserException.m18854d("unsupported bit stream revision");
        }
        this.f287945b = this.f287954k.m19388H();
        this.f287946c = this.f287954k.m19425v();
        this.f287947d = this.f287954k.m19427x();
        this.f287948e = this.f287954k.m19427x();
        this.f287949f = this.f287954k.m19427x();
        int iM19388H2 = this.f287954k.m19388H();
        this.f287950g = iM19388H2;
        this.f287951h = iM19388H2 + 27;
        this.f287954k.m19397Q(iM19388H2);
        if (!C6096t.m27054b(interfaceC6093r, this.f287954k.m19408e(), 0, this.f287950g, z14)) {
            return false;
        }
        for (int i14 = 0; i14 < this.f287950g; i14++) {
            this.f287953j[i14] = this.f287954k.m19388H();
            this.f287952i += this.f287953j[i14];
        }
        return true;
    }

    /* renamed from: b */
    public void m224217b() {
        this.f287944a = 0;
        this.f287945b = 0;
        this.f287946c = 0L;
        this.f287947d = 0L;
        this.f287948e = 0L;
        this.f287949f = 0L;
        this.f287950g = 0;
        this.f287951h = 0;
        this.f287952i = 0;
    }

    /* renamed from: c */
    public boolean m224218c(InterfaceC6093r interfaceC6093r) throws IOException {
        return m224219d(interfaceC6093r, -1L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0051, code lost:
    
        if (r10 == (-1)) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0059, code lost:
    
        if (r9.getPosition() >= r10) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0060, code lost:
    
        if (r9.mo26880b(1) == (-1)) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0063, code lost:
    
        return false;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m224219d(p037b6.InterfaceC6093r r9, long r10) throws java.io.IOException {
        /*
            r8 = this;
            long r0 = r9.getPosition()
            long r2 = r9.mo26886k()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L10
            r0 = r2
            goto L11
        L10:
            r0 = r1
        L11:
            androidx.media3.common.util.C4176a.m19070a(r0)
            androidx.media3.common.util.y r0 = r8.f287954k
            r3 = 4
            r0.m19397Q(r3)
        L1a:
            r4 = -1
            int r0 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r0 == 0) goto L2b
            long r4 = r9.getPosition()
            r6 = 4
            long r4 = r4 + r6
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 >= 0) goto L51
        L2b:
            androidx.media3.common.util.y r4 = r8.f287954k
            byte[] r4 = r4.m19408e()
            boolean r4 = p037b6.C6096t.m27054b(r9, r4, r1, r3, r2)
            if (r4 == 0) goto L51
            androidx.media3.common.util.y r0 = r8.f287954k
            r0.m19401U(r1)
            androidx.media3.common.util.y r0 = r8.f287954k
            long r4 = r0.m19390J()
            r6 = 1332176723(0x4f676753, double:6.58182753E-315)
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 != 0) goto L4d
            r9.mo26885j()
            return r2
        L4d:
            r9.mo26888m(r2)
            goto L1a
        L51:
            if (r0 == 0) goto L5b
            long r3 = r9.getPosition()
            int r8 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r8 >= 0) goto L63
        L5b:
            int r8 = r9.mo26880b(r2)
            r3 = -1
            if (r8 == r3) goto L63
            goto L51
        L63:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p612t6.C71833f.m224219d(b6.r, long):boolean");
    }
}
