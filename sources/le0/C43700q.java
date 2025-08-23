package le0;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Log;
import com.google.android.gms.maps.model.PinConfig;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: HardwareConfigState.java */
/* renamed from: le0.q */
/* loaded from: classes17.dex */
public final class C43700q {

    /* renamed from: j */
    public static volatile C43700q f174957j;

    /* renamed from: d */
    public int f174962d;

    /* renamed from: g */
    public static final boolean f174954g = false;

    /* renamed from: h */
    public static final boolean f174955h = true;

    /* renamed from: i */
    public static final File f174956i = new File("/proc/self/fd");

    /* renamed from: k */
    public static volatile int f174958k = -1;

    /* renamed from: e */
    public boolean f174963e = true;

    /* renamed from: f */
    public final AtomicBoolean f174964f = new AtomicBoolean(false);

    /* renamed from: a */
    public final boolean f174959a = m137189f();

    /* renamed from: b */
    public final int f174960b = 20000;

    /* renamed from: c */
    public final int f174961c = 0;

    /* renamed from: b */
    public static C43700q m137188b() {
        if (f174957j == null) {
            synchronized (C43700q.class) {
                try {
                    if (f174957j == null) {
                        f174957j = new C43700q();
                    }
                } finally {
                }
            }
        }
        return f174957j;
    }

    /* renamed from: f */
    public static boolean m137189f() {
        return (m137190g() || m137191h()) ? false : true;
    }

    /* renamed from: g */
    public static boolean m137190g() {
        return false;
    }

    /* renamed from: h */
    public static boolean m137191h() {
        return false;
    }

    /* renamed from: a */
    public final boolean m137192a() {
        return f174954g && !this.f174964f.get();
    }

    /* renamed from: c */
    public final int m137193c() {
        return f174958k != -1 ? f174958k : this.f174960b;
    }

    /* renamed from: d */
    public final synchronized boolean m137194d() {
        try {
            boolean z14 = true;
            int i14 = this.f174962d + 1;
            this.f174962d = i14;
            if (i14 >= 50) {
                this.f174962d = 0;
                int length = f174956i.list().length;
                long jM137193c = m137193c();
                if (length >= jM137193c) {
                    z14 = false;
                }
                this.f174963e = z14;
                if (!z14 && Log.isLoggable("Downsampler", 5)) {
                    Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit " + jM137193c);
                }
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return this.f174963e;
    }

    /* renamed from: e */
    public boolean m137195e(int i14, int i15, boolean z14, boolean z15) {
        if (!z14) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by caller");
            }
            return false;
        }
        if (!this.f174959a) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by device model");
            }
            return false;
        }
        if (!f174955h) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by sdk");
            }
            return false;
        }
        if (m137192a()) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by app state");
            }
            return false;
        }
        if (z15) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because exif orientation is required");
            }
            return false;
        }
        int i16 = this.f174961c;
        if (i14 < i16) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because width is too small");
            }
            return false;
        }
        if (i15 < i16) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because height is too small");
            }
            return false;
        }
        if (m137194d()) {
            return true;
        }
        if (Log.isLoggable("HardwareConfig", 2)) {
            Log.v("HardwareConfig", "Hardware config disallowed because there are insufficient FDs");
        }
        return false;
    }

    @TargetApi(PinConfig.BITMAP_WIDTH_DP)
    /* renamed from: i */
    public boolean m137196i(int i14, int i15, BitmapFactory.Options options, boolean z14, boolean z15) {
        boolean zM137195e = m137195e(i14, i15, z14, z15);
        if (zM137195e) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            options.inMutable = false;
        }
        return zM137195e;
    }
}
