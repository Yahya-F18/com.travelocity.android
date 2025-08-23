package androidx.media3.common;

import androidx.media3.common.util.C4197k0;
import java.io.IOException;
import java.util.Collections;
import java.util.PriorityQueue;

/* loaded from: classes.dex */
public final class PriorityTaskManager {

    /* renamed from: a */
    public final Object f22712a = new Object();

    /* renamed from: b */
    public final PriorityQueue<Integer> f22713b = new PriorityQueue<>(10, Collections.reverseOrder());

    /* renamed from: c */
    public int f22714c = Integer.MIN_VALUE;

    public static class PriorityTooLowException extends IOException {
        public PriorityTooLowException(int i14, int i15) {
            super("Priority too low [priority=" + i14 + ", highest=" + i15 + "]");
        }
    }

    /* renamed from: a */
    public void m18857a(int i14) {
        synchronized (this.f22712a) {
            this.f22713b.add(Integer.valueOf(i14));
            this.f22714c = Math.max(this.f22714c, i14);
        }
    }

    /* renamed from: b */
    public void m18858b(int i14) throws PriorityTooLowException {
        synchronized (this.f22712a) {
            try {
                if (this.f22714c != i14) {
                    throw new PriorityTooLowException(i14, this.f22714c);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: c */
    public void m18859c(int i14) {
        synchronized (this.f22712a) {
            this.f22713b.remove(Integer.valueOf(i14));
            this.f22714c = this.f22713b.isEmpty() ? Integer.MIN_VALUE : ((Integer) C4197k0.m19260i(this.f22713b.peek())).intValue();
            this.f22712a.notifyAll();
        }
    }
}
