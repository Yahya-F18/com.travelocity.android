package sm3;

import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.util.Iterator;
import zm3.C88016c0;
import zm3.C88018d0;
import zm3.C88047y;
import zm3.EnumC88028i0;
import zm3.EnumC88048z;

/* compiled from: Util.java */
/* renamed from: sm3.s */
/* loaded from: classes10.dex */
public class C69403s {

    /* renamed from: a */
    public static final Charset f278141a = Charset.forName("UTF-8");

    /* renamed from: a */
    public static C88018d0.c m216769a(C88016c0.c cVar) {
        return C88018d0.c.m276883I().m276892r(cVar.m276841H().m277098I()).m276891q(cVar.m276844K()).m276890p(cVar.m276843J()).m276889o(cVar.m276842I()).build();
    }

    /* renamed from: b */
    public static C88018d0 m216770b(C88016c0 c88016c0) {
        C88018d0.b bVarM276877p = C88018d0.m276871I().m276877p(c88016c0.m276827K());
        Iterator<C88016c0.c> it = c88016c0.m276826J().iterator();
        while (it.hasNext()) {
            bVarM276877p.m276876o(m216769a(it.next()));
        }
        return bVarM276877p.build();
    }

    /* renamed from: c */
    public static void m216771c(C88016c0.c cVar) throws GeneralSecurityException {
        if (!cVar.m276845L()) {
            throw new GeneralSecurityException(String.format("key %d has no key data", Integer.valueOf(cVar.m276842I())));
        }
        if (cVar.m276843J() == EnumC88028i0.UNKNOWN_PREFIX) {
            throw new GeneralSecurityException(String.format("key %d has unknown prefix", Integer.valueOf(cVar.m276842I())));
        }
        if (cVar.m276844K() == EnumC88048z.UNKNOWN_STATUS) {
            throw new GeneralSecurityException(String.format("key %d has unknown status", Integer.valueOf(cVar.m276842I())));
        }
    }

    /* renamed from: d */
    public static void m216772d(C88016c0 c88016c0) throws GeneralSecurityException {
        int iM276827K = c88016c0.m276827K();
        int i14 = 0;
        boolean z14 = false;
        boolean z15 = true;
        for (C88016c0.c cVar : c88016c0.m276826J()) {
            if (cVar.m276844K() == EnumC88048z.ENABLED) {
                m216771c(cVar);
                if (cVar.m276842I() == iM276827K) {
                    if (z14) {
                        throw new GeneralSecurityException("keyset contains multiple primary keys");
                    }
                    z14 = true;
                }
                if (cVar.m276841H().m277097H() != C88047y.c.ASYMMETRIC_PUBLIC) {
                    z15 = false;
                }
                i14++;
            }
        }
        if (i14 == 0) {
            throw new GeneralSecurityException("keyset must contain at least one ENABLED key");
        }
        if (!z14 && !z15) {
            throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
        }
    }
}
