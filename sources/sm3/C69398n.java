package sm3;

import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: KmsClients.java */
/* renamed from: sm3.n */
/* loaded from: classes10.dex */
public final class C69398n {

    /* renamed from: a */
    public static final CopyOnWriteArrayList<InterfaceC69397m> f278123a = new CopyOnWriteArrayList<>();

    /* renamed from: a */
    public static InterfaceC69397m m216729a(String str) throws GeneralSecurityException {
        Iterator<InterfaceC69397m> it = f278123a.iterator();
        while (it.hasNext()) {
            InterfaceC69397m next = it.next();
            if (next.mo216727a(str)) {
                return next;
            }
        }
        throw new GeneralSecurityException("No KMS client does support: " + str);
    }
}
