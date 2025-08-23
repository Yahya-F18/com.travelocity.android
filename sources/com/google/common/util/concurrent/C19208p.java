package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import mm3.C52609q;

/* compiled from: MoreExecutors.java */
/* renamed from: com.google.common.util.concurrent.p */
/* loaded from: classes10.dex */
public final class C19208p {

    /* compiled from: MoreExecutors.java */
    /* renamed from: com.google.common.util.concurrent.p$a */
    public class a implements Executor {

        /* renamed from: d */
        public final /* synthetic */ Executor f63412d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC19194b f63413e;

        public a(Executor executor, AbstractC19194b abstractC19194b) {
            this.f63412d = executor;
            this.f63413e = abstractC19194b;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            try {
                this.f63412d.execute(runnable);
            } catch (RejectedExecutionException e14) {
                this.f63413e.setException(e14);
            }
        }
    }

    /* renamed from: a */
    public static Executor m52277a() {
        return EnumC19198f.INSTANCE;
    }

    /* renamed from: b */
    public static Executor m52278b(Executor executor, AbstractC19194b<?> abstractC19194b) {
        C52609q.m165296q(executor);
        C52609q.m165296q(abstractC19194b);
        return executor == m52277a() ? executor : new a(executor, abstractC19194b);
    }
}
