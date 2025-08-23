package fe0;

import fe0.InterfaceC27049l;
import java.util.Queue;
import xe0.C82588l;

/* compiled from: BaseKeyPool.java */
/* renamed from: fe0.c */
/* loaded from: classes17.dex */
public abstract class AbstractC27040c<T extends InterfaceC27049l> {

    /* renamed from: a */
    public final Queue<T> f99139a = C82588l.m260882e(20);

    /* renamed from: a */
    public abstract T mo80238a();

    /* renamed from: b */
    public T m80239b() {
        T tPoll = this.f99139a.poll();
        return tPoll == null ? (T) mo80238a() : tPoll;
    }

    /* renamed from: c */
    public void m80240c(T t14) {
        if (this.f99139a.size() < 20) {
            this.f99139a.offer(t14);
        }
    }
}
