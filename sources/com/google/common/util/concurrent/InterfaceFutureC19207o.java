package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* compiled from: ListenableFuture.java */
/* renamed from: com.google.common.util.concurrent.o */
/* loaded from: classes10.dex */
public interface InterfaceFutureC19207o<V> extends Future<V> {
    void addListener(Runnable runnable, Executor executor);
}
