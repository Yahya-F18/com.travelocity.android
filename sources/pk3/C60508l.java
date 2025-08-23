package pk3;

import android.annotation.SuppressLint;
import mk3.EnumC52413f;
import mk3.InterfaceC52416i;
import tk3.C72904a;

/* compiled from: ForcedSender.java */
/* renamed from: pk3.l */
/* loaded from: classes10.dex */
public final class C60508l {
    @SuppressLint({"DiscouragedApi"})
    /* renamed from: a */
    public static void m189049a(InterfaceC52416i<?> interfaceC52416i, EnumC52413f enumC52413f) {
        if (!(interfaceC52416i instanceof C60515s)) {
            C72904a.m229583f("ForcedSender", "Expected instance of `TransportImpl`, got `%s`.", interfaceC52416i);
        } else {
            C60517u.m189060c().m189064e().m252377l(((C60515s) interfaceC52416i).m189058d().m189056f(enumC52413f), 1);
        }
    }
}
