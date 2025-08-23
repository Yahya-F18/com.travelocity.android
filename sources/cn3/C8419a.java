package cn3;

import android.content.Context;
import bn3.C6755b;
import en3.InterfaceC25292a;
import go3.InterfaceC30523b;
import java.util.HashMap;
import java.util.Map;

/* compiled from: AbtComponent.java */
/* renamed from: cn3.a */
/* loaded from: classes10.dex */
public class C8419a {

    /* renamed from: a */
    public final Map<String, C6755b> f42981a = new HashMap();

    /* renamed from: b */
    public final Context f42982b;

    /* renamed from: c */
    public final InterfaceC30523b<InterfaceC25292a> f42983c;

    public C8419a(Context context, InterfaceC30523b<InterfaceC25292a> interfaceC30523b) {
        this.f42982b = context;
        this.f42983c = interfaceC30523b;
    }

    /* renamed from: a */
    public C6755b m34348a(String str) {
        return new C6755b(this.f42982b, this.f42983c, str);
    }

    /* renamed from: b */
    public synchronized C6755b m34349b(String str) {
        try {
            if (!this.f42981a.containsKey(str)) {
                this.f42981a.put(str, m34348a(str));
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return this.f42981a.get(str);
    }
}
