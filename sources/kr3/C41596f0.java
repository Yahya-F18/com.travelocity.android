package kr3;

import android.os.SystemClock;
import androidx.annotation.NonNull;

/* compiled from: TtlReference.java */
/* renamed from: kr3.f0 */
/* loaded from: classes11.dex */
public class C41596f0<T> {

    /* renamed from: d */
    public static final InterfaceC41594e0 f165350d = new a();

    /* renamed from: a */
    public final T f165351a;

    /* renamed from: b */
    public final long f165352b;

    /* renamed from: c */
    public final InterfaceC41594e0 f165353c;

    /* compiled from: TtlReference.java */
    /* renamed from: kr3.f0$a */
    public class a implements InterfaceC41594e0 {
        @Override // kr3.InterfaceC41594e0
        /* renamed from: a */
        public long mo131098a() {
            return SystemClock.elapsedRealtime();
        }
    }

    public C41596f0(@NonNull T t14, long j14) {
        this(f165350d, t14, j14);
    }

    /* renamed from: a */
    public T m131106a() {
        if (m131107b()) {
            return null;
        }
        return this.f165351a;
    }

    /* renamed from: b */
    public boolean m131107b() {
        return this.f165353c.mo131098a() > this.f165352b;
    }

    public C41596f0(@NonNull InterfaceC41594e0 interfaceC41594e0, @NonNull T t14, long j14) {
        this.f165353c = interfaceC41594e0;
        this.f165351a = t14;
        this.f165352b = interfaceC41594e0.mo131098a() + j14;
    }
}
