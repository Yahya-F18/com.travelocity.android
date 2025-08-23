package com.squareup.picasso;

import android.net.NetworkInfo;
import com.squareup.picasso.C20369e0;
import com.squareup.picasso.C20383s;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: PicassoExecutorService.java */
/* renamed from: com.squareup.picasso.t */
/* loaded from: classes11.dex */
public class C20384t extends ThreadPoolExecutor {

    /* compiled from: PicassoExecutorService.java */
    /* renamed from: com.squareup.picasso.t$a */
    public static final class a extends FutureTask<RunnableC20364c> implements Comparable<a> {

        /* renamed from: d */
        public final RunnableC20364c f69864d;

        public a(RunnableC20364c runnableC20364c) {
            super(runnableC20364c, null);
            this.f69864d = runnableC20364c;
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            int iOrdinal;
            int iOrdinal2;
            C20383s.f fVarM59160p = this.f69864d.m59160p();
            C20383s.f fVarM59160p2 = aVar.f69864d.m59160p();
            if (fVarM59160p == fVarM59160p2) {
                iOrdinal = this.f69864d.f69759d;
                iOrdinal2 = aVar.f69864d.f69759d;
            } else {
                iOrdinal = fVarM59160p2.ordinal();
                iOrdinal2 = fVarM59160p.ordinal();
            }
            return iOrdinal - iOrdinal2;
        }
    }

    public C20384t() {
        super(3, 3, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new C20369e0.f());
    }

    /* renamed from: a */
    public void m59254a(NetworkInfo networkInfo) {
        if (networkInfo == null || !networkInfo.isConnectedOrConnecting()) {
            m59255b(3);
            return;
        }
        int type = networkInfo.getType();
        if (type != 0) {
            if (type == 1 || type == 6 || type == 9) {
                m59255b(4);
                return;
            } else {
                m59255b(3);
                return;
            }
        }
        int subtype = networkInfo.getSubtype();
        switch (subtype) {
            case 1:
            case 2:
                m59255b(1);
                return;
            case 3:
            case 4:
            case 5:
            case 6:
                break;
            default:
                switch (subtype) {
                    case 12:
                        break;
                    case 13:
                    case 14:
                    case 15:
                        m59255b(3);
                        break;
                    default:
                        m59255b(3);
                        break;
                }
                return;
        }
        m59255b(2);
    }

    /* renamed from: b */
    public final void m59255b(int i14) {
        setCorePoolSize(i14);
        setMaximumPoolSize(i14);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        a aVar = new a((RunnableC20364c) runnable);
        execute(aVar);
        return aVar;
    }
}
