package p590s;

import androidx.annotation.NonNull;
import java.util.Set;
import p590s.InterfaceC66917d;

/* compiled from: ReadableConfig.java */
/* renamed from: s.j */
/* loaded from: classes.dex */
public interface InterfaceC66923j extends InterfaceC66917d {
    @Override // p590s.InterfaceC66917d
    @NonNull
    /* renamed from: a */
    default Set<InterfaceC66917d.b> mo209753a(@NonNull InterfaceC66917d.a<?> aVar) {
        return mo197657e().mo209753a(aVar);
    }

    @Override // p590s.InterfaceC66917d
    @NonNull
    /* renamed from: b */
    default Set<InterfaceC66917d.a<?>> mo209754b() {
        return mo197657e().mo209754b();
    }

    @Override // p590s.InterfaceC66917d
    /* renamed from: c */
    default <ValueT> ValueT mo209755c(@NonNull InterfaceC66917d.a<ValueT> aVar, @NonNull InterfaceC66917d.b bVar) {
        return (ValueT) mo197657e().mo209755c(aVar, bVar);
    }

    @NonNull
    /* renamed from: e */
    InterfaceC66917d mo197657e();
}
