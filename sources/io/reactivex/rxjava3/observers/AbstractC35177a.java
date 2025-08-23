package io.reactivex.rxjava3.observers;

import io.reactivex.rxjava3.observers.AbstractC35177a;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import pt3.C60994r;

/* compiled from: BaseTestConsumer.java */
/* renamed from: io.reactivex.rxjava3.observers.a */
/* loaded from: classes11.dex */
public abstract class AbstractC35177a<T, U extends AbstractC35177a<T, U>> {

    /* renamed from: g */
    public long f134188g;

    /* renamed from: h */
    public Thread f134189h;

    /* renamed from: i */
    public boolean f134190i;

    /* renamed from: e */
    public final List<T> f134186e = new C60994r();

    /* renamed from: f */
    public final List<Throwable> f134187f = new C60994r();

    /* renamed from: d */
    public final CountDownLatch f134185d = new CountDownLatch(1);
}
