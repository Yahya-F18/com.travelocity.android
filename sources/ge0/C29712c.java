package ge0;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import xe0.C82587k;

/* compiled from: DiskCacheWriteLocker.java */
/* renamed from: ge0.c */
/* loaded from: classes17.dex */
public final class C29712c {

    /* renamed from: a */
    public final Map<String, a> f110849a = new HashMap();

    /* renamed from: b */
    public final b f110850b = new b();

    /* compiled from: DiskCacheWriteLocker.java */
    /* renamed from: ge0.c$a */
    public static class a {

        /* renamed from: a */
        public final Lock f110851a = new ReentrantLock();

        /* renamed from: b */
        public int f110852b;
    }

    /* compiled from: DiskCacheWriteLocker.java */
    /* renamed from: ge0.c$b */
    public static class b {

        /* renamed from: a */
        public final Queue<a> f110853a = new ArrayDeque();

        /* renamed from: a */
        public a m88595a() {
            a aVarPoll;
            synchronized (this.f110853a) {
                aVarPoll = this.f110853a.poll();
            }
            return aVarPoll == null ? new a() : aVarPoll;
        }

        /* renamed from: b */
        public void m88596b(a aVar) {
            synchronized (this.f110853a) {
                try {
                    if (this.f110853a.size() < 10) {
                        this.f110853a.offer(aVar);
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    /* renamed from: a */
    public void m88593a(String str) {
        a aVarM88595a;
        synchronized (this) {
            try {
                aVarM88595a = this.f110849a.get(str);
                if (aVarM88595a == null) {
                    aVarM88595a = this.f110850b.m88595a();
                    this.f110849a.put(str, aVarM88595a);
                }
                aVarM88595a.f110852b++;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        aVarM88595a.f110851a.lock();
    }

    /* renamed from: b */
    public void m88594b(String str) {
        a aVar;
        synchronized (this) {
            try {
                aVar = (a) C82587k.m260876d(this.f110849a.get(str));
                int i14 = aVar.f110852b;
                if (i14 < 1) {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + aVar.f110852b);
                }
                int i15 = i14 - 1;
                aVar.f110852b = i15;
                if (i15 == 0) {
                    a aVarRemove = this.f110849a.remove(str);
                    if (!aVarRemove.equals(aVar)) {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + aVar + ", but actually removed: " + aVarRemove + ", safeKey: " + str);
                    }
                    this.f110850b.m88596b(aVarRemove);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        aVar.f110851a.unlock();
    }
}
