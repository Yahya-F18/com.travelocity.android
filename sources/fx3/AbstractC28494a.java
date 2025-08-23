package fx3;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import mx3.ThreadFactoryC53340d;
import sx3.C70231b;
import sx3.InterfaceC70230a;

/* compiled from: AbstractWebSocket.java */
/* renamed from: fx3.a */
/* loaded from: classes11.dex */
public abstract class AbstractC28494a extends AbstractC28496c {
    private ScheduledFuture<?> connectionLostCheckerFuture;
    private ScheduledExecutorService connectionLostCheckerService;
    private boolean reuseAddr;
    private boolean tcpNoDelay;
    private final InterfaceC70230a log = C70231b.m219083i(AbstractC28494a.class);
    private long connectionLostTimeout = TimeUnit.SECONDS.toNanos(60);
    private boolean websocketRunning = false;
    private final Object syncConnectionLost = new Object();

    /* compiled from: AbstractWebSocket.java */
    /* renamed from: fx3.a$a */
    public class a implements Runnable {

        /* renamed from: d */
        public ArrayList<InterfaceC28495b> f105693d = new ArrayList<>();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            long jNanoTime;
            this.f105693d.clear();
            try {
                this.f105693d.addAll(AbstractC28494a.this.getConnections());
                synchronized (AbstractC28494a.this.syncConnectionLost) {
                    jNanoTime = (long) (System.nanoTime() - (AbstractC28494a.this.connectionLostTimeout * 1.5d));
                }
                Iterator<InterfaceC28495b> it = this.f105693d.iterator();
                while (it.hasNext()) {
                    AbstractC28494a.this.executeConnectionLostDetection(it.next(), jNanoTime);
                }
            } catch (Exception unused) {
            }
            this.f105693d.clear();
        }
    }

    private void cancelConnectionLostTimer() {
        ScheduledExecutorService scheduledExecutorService = this.connectionLostCheckerService;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
            this.connectionLostCheckerService = null;
        }
        ScheduledFuture<?> scheduledFuture = this.connectionLostCheckerFuture;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            this.connectionLostCheckerFuture = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void executeConnectionLostDetection(InterfaceC28495b interfaceC28495b, long j14) throws NullPointerException {
        if (interfaceC28495b instanceof C28497d) {
            C28497d c28497d = (C28497d) interfaceC28495b;
            if (c28497d.m84928q() < j14) {
                this.log.mo219073g("Closing connection due to no pong received: {}", c28497d);
                c28497d.m84916e(1006, "The connection was closed because the other endpoint did not respond with a pong in time. For more information check: https://github.com/TooTallNate/Java-WebSocket/wiki/Lost-connection-detection");
            } else if (c28497d.m84898A()) {
                c28497d.m84906I();
            } else {
                this.log.mo219073g("Trying to ping a non open connection: {}", c28497d);
            }
        }
    }

    private void restartConnectionLostTimer() {
        cancelConnectionLostTimer();
        this.connectionLostCheckerService = Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC53340d("connectionLostChecker"));
        a aVar = new a();
        ScheduledExecutorService scheduledExecutorService = this.connectionLostCheckerService;
        long j14 = this.connectionLostTimeout;
        this.connectionLostCheckerFuture = scheduledExecutorService.scheduleAtFixedRate(aVar, j14, j14, TimeUnit.NANOSECONDS);
    }

    public int getConnectionLostTimeout() {
        int seconds;
        synchronized (this.syncConnectionLost) {
            seconds = (int) TimeUnit.NANOSECONDS.toSeconds(this.connectionLostTimeout);
        }
        return seconds;
    }

    public abstract Collection<InterfaceC28495b> getConnections();

    public boolean isReuseAddr() {
        return this.reuseAddr;
    }

    public boolean isTcpNoDelay() {
        return this.tcpNoDelay;
    }

    public void setConnectionLostTimeout(int i14) {
        synchronized (this.syncConnectionLost) {
            try {
                long nanos = TimeUnit.SECONDS.toNanos(i14);
                this.connectionLostTimeout = nanos;
                if (nanos <= 0) {
                    this.log.mo219071e("Connection lost timer stopped");
                    cancelConnectionLostTimer();
                    return;
                }
                if (this.websocketRunning) {
                    this.log.mo219071e("Connection lost timer restarted");
                    try {
                        Iterator it = new ArrayList(getConnections()).iterator();
                        while (it.hasNext()) {
                            InterfaceC28495b interfaceC28495b = (InterfaceC28495b) it.next();
                            if (interfaceC28495b instanceof C28497d) {
                                ((C28497d) interfaceC28495b).m84909L();
                            }
                        }
                    } catch (Exception e14) {
                        this.log.error("Exception during connection lost restart", e14);
                    }
                    restartConnectionLostTimer();
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public void setReuseAddr(boolean z14) {
        this.reuseAddr = z14;
    }

    public void setTcpNoDelay(boolean z14) {
        this.tcpNoDelay = z14;
    }

    public void startConnectionLostTimer() {
        synchronized (this.syncConnectionLost) {
            try {
                if (this.connectionLostTimeout <= 0) {
                    this.log.mo219071e("Connection lost timer deactivated");
                    return;
                }
                this.log.mo219071e("Connection lost timer started");
                this.websocketRunning = true;
                restartConnectionLostTimer();
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public void stopConnectionLostTimer() {
        synchronized (this.syncConnectionLost) {
            try {
                if (this.connectionLostCheckerService != null || this.connectionLostCheckerFuture != null) {
                    this.websocketRunning = false;
                    this.log.mo219071e("Connection lost timer stopped");
                    cancelConnectionLostTimer();
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
