package ga;

import ca.C7780a;
import ca.C7781b;
import com.airbnb.lottie.C8619h;
import io.ably.lib.transport.Defaults;
import java.io.IOException;
import p284ha.AbstractC31649c;

/* compiled from: DropShadowEffectParser.java */
/* renamed from: ga.k */
/* loaded from: classes12.dex */
public class C29179k {

    /* renamed from: f */
    public static final AbstractC31649c.a f108312f = AbstractC31649c.a.m94031a("ef");

    /* renamed from: g */
    public static final AbstractC31649c.a f108313g = AbstractC31649c.a.m94031a("nm", Defaults.ABLY_VERSION_PARAM);

    /* renamed from: a */
    public C7780a f108314a;

    /* renamed from: b */
    public C7781b f108315b;

    /* renamed from: c */
    public C7781b f108316c;

    /* renamed from: d */
    public C7781b f108317d;

    /* renamed from: e */
    public C7781b f108318e;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0029  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m86858a(p284ha.AbstractC31649c r6, com.airbnb.lottie.C8619h r7) throws java.io.IOException {
        /*
            r5 = this;
            r6.mo94023c()
            java.lang.String r0 = ""
        L5:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L90
            ha.c$a r1 = ga.C29179k.f108313g
            int r1 = r6.mo94028l(r1)
            if (r1 == 0) goto L8a
            r2 = 1
            if (r1 == r2) goto L1d
            r6.mo94029m()
            r6.skipValue()
            goto L5
        L1d:
            r0.getClass()
            int r1 = r0.hashCode()
            r3 = 0
            r4 = -1
            switch(r1) {
                case 353103893: goto L55;
                case 397447147: goto L4c;
                case 1041377119: goto L41;
                case 1379387491: goto L36;
                case 1383710113: goto L2b;
                default: goto L29;
            }
        L29:
            r2 = r4
            goto L5f
        L2b:
            java.lang.String r1 = "Softness"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L34
            goto L29
        L34:
            r2 = 4
            goto L5f
        L36:
            java.lang.String r1 = "Shadow Color"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L3f
            goto L29
        L3f:
            r2 = 3
            goto L5f
        L41:
            java.lang.String r1 = "Direction"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L4a
            goto L29
        L4a:
            r2 = 2
            goto L5f
        L4c:
            java.lang.String r1 = "Opacity"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L5f
            goto L29
        L55:
            java.lang.String r1 = "Distance"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L5e
            goto L29
        L5e:
            r2 = r3
        L5f:
            switch(r2) {
                case 0: goto L82;
                case 1: goto L7b;
                case 2: goto L74;
                case 3: goto L6d;
                case 4: goto L66;
                default: goto L62;
            }
        L62:
            r6.skipValue()
            goto L5
        L66:
            ca.b r1 = ga.C29165d.m86833e(r6, r7)
            r5.f108318e = r1
            goto L5
        L6d:
            ca.a r1 = ga.C29165d.m86831c(r6, r7)
            r5.f108314a = r1
            goto L5
        L74:
            ca.b r1 = ga.C29165d.m86834f(r6, r7, r3)
            r5.f108316c = r1
            goto L5
        L7b:
            ca.b r1 = ga.C29165d.m86834f(r6, r7, r3)
            r5.f108315b = r1
            goto L5
        L82:
            ca.b r1 = ga.C29165d.m86833e(r6, r7)
            r5.f108317d = r1
            goto L5
        L8a:
            java.lang.String r0 = r6.nextString()
            goto L5
        L90:
            r6.mo94025e()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ga.C29179k.m86858a(ha.c, com.airbnb.lottie.h):void");
    }

    /* renamed from: b */
    public C29177j m86859b(AbstractC31649c abstractC31649c, C8619h c8619h) throws IOException {
        C7781b c7781b;
        C7781b c7781b2;
        C7781b c7781b3;
        C7781b c7781b4;
        while (abstractC31649c.hasNext()) {
            if (abstractC31649c.mo94028l(f108312f) != 0) {
                abstractC31649c.mo94029m();
                abstractC31649c.skipValue();
            } else {
                abstractC31649c.mo94022b();
                while (abstractC31649c.hasNext()) {
                    m86858a(abstractC31649c, c8619h);
                }
                abstractC31649c.mo94024d();
            }
        }
        C7780a c7780a = this.f108314a;
        if (c7780a == null || (c7781b = this.f108315b) == null || (c7781b2 = this.f108316c) == null || (c7781b3 = this.f108317d) == null || (c7781b4 = this.f108318e) == null) {
            return null;
        }
        return new C29177j(c7780a, c7781b, c7781b2, c7781b3, c7781b4);
    }
}
