package com.google.common.util.concurrent;

import com.google.common.util.concurrent.AbstractC19194b;

/* compiled from: SettableFuture.java */
/* renamed from: com.google.common.util.concurrent.t */
/* loaded from: classes10.dex */
public final class C19212t<V> extends AbstractC19194b.j<V> {
    /* renamed from: a */
    public static <V> C19212t<V> m52284a() {
        return new C19212t<>();
    }

    @Override // com.google.common.util.concurrent.AbstractC19194b
    public boolean set(V v14) {
        return super.set(v14);
    }

    @Override // com.google.common.util.concurrent.AbstractC19194b
    public boolean setException(Throwable th4) {
        return super.setException(th4);
    }

    @Override // com.google.common.util.concurrent.AbstractC19194b
    public boolean setFuture(InterfaceFutureC19207o<? extends V> interfaceFutureC19207o) {
        return super.setFuture(interfaceFutureC19207o);
    }
}
