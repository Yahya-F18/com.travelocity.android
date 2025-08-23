package nn3;

import android.os.Looper;
import com.expedia.bookings.growth.p077vm.ScreenshotDetectorImpl;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: Utils.java */
/* renamed from: nn3.c1 */
/* loaded from: classes10.dex */
public final class C55687c1 {

    /* renamed from: a */
    public static final ExecutorService f220736a = C55697h0.m173728c("awaitEvenIfOnMainThread task continuation executor");

    /* renamed from: a */
    public static /* synthetic */ Object m173686a(CountDownLatch countDownLatch, Task task) {
        countDownLatch.countDown();
        return null;
    }

    @Deprecated
    /* renamed from: b */
    public static <T> T m173687b(Task<T> task) throws InterruptedException, TimeoutException {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        task.continueWith(f220736a, new Continuation() { // from class: nn3.b1
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task2) {
                return C55687c1.m173686a(countDownLatch, task2);
            }
        });
        if (Looper.getMainLooper() == Looper.myLooper()) {
            countDownLatch.await(ScreenshotDetectorImpl.WAIT_TIME_TO_DETECT_SCREENSHOT_AGAIN, TimeUnit.MILLISECONDS);
        } else {
            countDownLatch.await(4000L, TimeUnit.MILLISECONDS);
        }
        if (task.isSuccessful()) {
            return task.getResult();
        }
        if (task.isCanceled()) {
            throw new CancellationException("Task is already canceled");
        }
        if (task.isComplete()) {
            throw new IllegalStateException(task.getException());
        }
        throw new TimeoutException();
    }

    /* renamed from: c */
    public static boolean m173688c(CountDownLatch countDownLatch, long j14, TimeUnit timeUnit) {
        boolean z14 = false;
        try {
            long nanos = timeUnit.toNanos(j14);
            while (true) {
                try {
                    break;
                } catch (InterruptedException unused) {
                    z14 = true;
                    nanos = (System.nanoTime() + nanos) - System.nanoTime();
                }
            }
            return countDownLatch.await(nanos, TimeUnit.NANOSECONDS);
        } finally {
            if (z14) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
