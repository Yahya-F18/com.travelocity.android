package sj3;

import aj3.InterfaceC1135e0;
import ij3.AbstractC34821j;
import ij3.C34817f;
import ij3.C34836y;
import java.util.Collection;
import sj3.InterfaceC68911g;

/* compiled from: TypeResolverBuilder.java */
/* renamed from: sj3.g */
/* loaded from: classes10.dex */
public interface InterfaceC68911g<T extends InterfaceC68911g<T>> {
    /* renamed from: a */
    T mo215310a(boolean z14);

    /* renamed from: b */
    T mo215311b(String str);

    /* renamed from: c */
    T mo215312c(Class<?> cls);

    /* renamed from: d */
    default T mo215313d(Class<?> cls) {
        return (T) mo215312c(cls);
    }

    /* renamed from: e */
    T mo215314e(InterfaceC1135e0.b bVar, InterfaceC68910f interfaceC68910f);

    /* renamed from: f */
    AbstractC68912h mo215315f(C34836y c34836y, AbstractC34821j abstractC34821j, Collection<C68906b> collection);

    /* renamed from: g */
    T mo215316g(InterfaceC1135e0.a aVar);

    /* renamed from: h */
    AbstractC68909e mo215317h(C34817f c34817f, AbstractC34821j abstractC34821j, Collection<C68906b> collection);

    /* renamed from: i */
    Class<?> mo215318i();
}
