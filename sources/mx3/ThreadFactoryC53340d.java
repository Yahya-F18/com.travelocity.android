package mx3;

import com.expedia.flights.shared.FlightsConstants;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: NamedThreadFactory.java */
/* renamed from: mx3.d */
/* loaded from: classes11.dex */
public class ThreadFactoryC53340d implements ThreadFactory {

    /* renamed from: d */
    public final ThreadFactory f213825d = Executors.defaultThreadFactory();

    /* renamed from: e */
    public final AtomicInteger f213826e = new AtomicInteger(1);

    /* renamed from: f */
    public final String f213827f;

    public ThreadFactoryC53340d(String str) {
        this.f213827f = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.f213825d.newThread(runnable);
        threadNewThread.setName(this.f213827f + FlightsConstants.MINUS_OPERATOR + this.f213826e);
        return threadNewThread;
    }
}
