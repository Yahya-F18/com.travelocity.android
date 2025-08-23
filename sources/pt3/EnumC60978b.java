package pt3;

import java.util.ArrayList;
import java.util.List;
import zs3.InterfaceC88525o;
import zs3.InterfaceC88528r;

/* compiled from: ArrayListSupplier.java */
/* renamed from: pt3.b */
/* loaded from: classes11.dex */
public enum EnumC60978b implements InterfaceC88528r<List<Object>>, InterfaceC88525o<Object, List<Object>> {
    INSTANCE;

    /* renamed from: b */
    public static <T, O> InterfaceC88525o<O, List<T>> m190431b() {
        return INSTANCE;
    }

    /* renamed from: i */
    public static <T> InterfaceC88528r<List<T>> m190432i() {
        return INSTANCE;
    }

    @Override // zs3.InterfaceC88525o
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public List<Object> apply(Object obj) {
        return new ArrayList();
    }

    @Override // zs3.InterfaceC88528r
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public List<Object> get() {
        return new ArrayList();
    }
}
