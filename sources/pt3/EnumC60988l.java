package pt3;

import java.util.HashMap;
import java.util.Map;
import zs3.InterfaceC88528r;

/* compiled from: HashMapSupplier.java */
/* renamed from: pt3.l */
/* loaded from: classes11.dex */
public enum EnumC60988l implements InterfaceC88528r<Map<Object, Object>> {
    INSTANCE;

    /* renamed from: a */
    public static <K, V> InterfaceC88528r<Map<K, V>> m190466a() {
        return INSTANCE;
    }

    @Override // zs3.InterfaceC88528r
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Map<Object, Object> get() {
        return new HashMap();
    }
}
