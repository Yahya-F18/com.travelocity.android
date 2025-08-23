package cr3;

import java.util.ArrayDeque;
import java.util.Deque;

/* compiled from: Dispatcher.java */
/* renamed from: cr3.m */
/* loaded from: classes11.dex */
public final class C20570m {

    /* renamed from: a */
    public int f70808a = 64;

    /* renamed from: b */
    public int f70809b = 5;

    /* renamed from: c */
    public final Deque<Object> f70810c = new ArrayDeque();

    /* renamed from: d */
    public final Deque<Object> f70811d = new ArrayDeque();

    /* renamed from: e */
    public final Deque<C20562e> f70812e = new ArrayDeque();

    /* renamed from: a */
    public synchronized void m60152a(C20562e c20562e) {
        this.f70812e.add(c20562e);
    }

    /* renamed from: b */
    public synchronized void m60153b(C20562e c20562e) {
        if (!this.f70812e.remove(c20562e)) {
            throw new AssertionError("Call wasn't in-flight!");
        }
    }
}
