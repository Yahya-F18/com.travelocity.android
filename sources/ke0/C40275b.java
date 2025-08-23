package ke0;

import androidx.annotation.NonNull;
import ee0.InterfaceC24630u;
import xe0.C82587k;

/* compiled from: SimpleResource.java */
/* renamed from: ke0.b */
/* loaded from: classes17.dex */
public class C40275b<T> implements InterfaceC24630u<T> {

    /* renamed from: d */
    public final T f156680d;

    public C40275b(@NonNull T t14) {
        this.f156680d = (T) C82587k.m260876d(t14);
    }

    @Override // ee0.InterfaceC24630u
    @NonNull
    /* renamed from: b */
    public Class<T> mo72831b() {
        return (Class<T>) this.f156680d.getClass();
    }

    @Override // ee0.InterfaceC24630u
    @NonNull
    public final T get() {
        return this.f156680d;
    }

    @Override // ee0.InterfaceC24630u
    public final int getSize() {
        return 1;
    }

    @Override // ee0.InterfaceC24630u
    /* renamed from: a */
    public void mo72830a() {
    }
}
