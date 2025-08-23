package com.google.common.util.concurrent;

import java.util.concurrent.Executor;

/* compiled from: DirectExecutor.java */
/* renamed from: com.google.common.util.concurrent.f */
/* loaded from: classes10.dex */
public enum EnumC19198f implements Executor {
    INSTANCE;

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
