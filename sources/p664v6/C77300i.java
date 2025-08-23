package p664v6;

import androidx.media3.common.util.InterfaceC4190h;
import java.util.List;
import p261g5.C28880a;
import p664v6.InterfaceC77309r;

/* compiled from: LegacySubtitleUtil.java */
/* renamed from: v6.i */
/* loaded from: classes12.dex */
public class C77300i {
    /* renamed from: a */
    public static int m242587a(InterfaceC77302k interfaceC77302k, InterfaceC77309r.b bVar) {
        long j14 = bVar.f314113a;
        if (j14 == -9223372036854775807L) {
            return 0;
        }
        int iMo27190i = interfaceC77302k.mo27190i(j14);
        return iMo27190i == -1 ? interfaceC77302k.mo27189b() : (iMo27190i <= 0 || interfaceC77302k.mo27188a(iMo27190i + (-1)) != bVar.f314113a) ? iMo27190i : iMo27190i - 1;
    }

    /* renamed from: b */
    public static void m242588b(InterfaceC77302k interfaceC77302k, int i14, InterfaceC4190h<C77296e> interfaceC4190h) {
        long jMo27188a = interfaceC77302k.mo27188a(i14);
        List<C28880a> listMo27191k = interfaceC77302k.mo27191k(jMo27188a);
        if (listMo27191k.isEmpty()) {
            return;
        }
        if (i14 == interfaceC77302k.mo27189b() - 1) {
            throw new IllegalStateException();
        }
        interfaceC4190h.accept(new C77296e(listMo27191k, jMo27188a, interfaceC77302k.mo27188a(i14 + 1) - interfaceC77302k.mo27188a(i14)));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0036  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m242589c(p664v6.InterfaceC77302k r11, p664v6.InterfaceC77309r.b r12, androidx.media3.common.util.InterfaceC4190h<p664v6.C77296e> r13) {
        /*
            int r0 = m242587a(r11, r12)
            long r1 = r12.f314113a
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r4 = 0
            if (r3 == 0) goto L36
            java.util.List r6 = r11.mo27191k(r1)
            long r1 = r11.mo27188a(r0)
            boolean r3 = r6.isEmpty()
            if (r3 != 0) goto L36
            int r3 = r11.mo27189b()
            if (r0 >= r3) goto L36
            long r7 = r12.f314113a
            int r3 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r3 >= 0) goto L36
            v6.e r5 = new v6.e
            long r9 = r1 - r7
            r5.<init>(r6, r7, r9)
            r13.accept(r5)
            r1 = 1
            goto L37
        L36:
            r1 = r4
        L37:
            r2 = r0
        L38:
            int r3 = r11.mo27189b()
            if (r2 >= r3) goto L44
            m242588b(r11, r2, r13)
            int r2 = r2 + 1
            goto L38
        L44:
            boolean r2 = r12.f314114b
            if (r2 == 0) goto L70
            if (r1 == 0) goto L4c
            int r0 = r0 + (-1)
        L4c:
            if (r4 >= r0) goto L54
            m242588b(r11, r4, r13)
            int r4 = r4 + 1
            goto L4c
        L54:
            if (r1 == 0) goto L70
            v6.e r5 = new v6.e
            long r1 = r12.f314113a
            java.util.List r6 = r11.mo27191k(r1)
            long r7 = r11.mo27188a(r0)
            long r1 = r12.f314113a
            long r11 = r11.mo27188a(r0)
            long r9 = r1 - r11
            r5.<init>(r6, r7, r9)
            r13.accept(r5)
        L70:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p664v6.C77300i.m242589c(v6.k, v6.r$b, androidx.media3.common.util.h):void");
    }
}
