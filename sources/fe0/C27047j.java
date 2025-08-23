package fe0;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.PinConfig;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: LruBitmapPool.java */
/* renamed from: fe0.j */
/* loaded from: classes17.dex */
public class C27047j implements InterfaceC27041d {

    /* renamed from: k */
    public static final Bitmap.Config f99155k = Bitmap.Config.ARGB_8888;

    /* renamed from: a */
    public final InterfaceC27048k f99156a;

    /* renamed from: b */
    public final Set<Bitmap.Config> f99157b;

    /* renamed from: c */
    public final long f99158c;

    /* renamed from: d */
    public final a f99159d;

    /* renamed from: e */
    public long f99160e;

    /* renamed from: f */
    public long f99161f;

    /* renamed from: g */
    public int f99162g;

    /* renamed from: h */
    public int f99163h;

    /* renamed from: i */
    public int f99164i;

    /* renamed from: j */
    public int f99165j;

    /* compiled from: LruBitmapPool.java */
    /* renamed from: fe0.j$a */
    public interface a {
        /* renamed from: a */
        void mo80287a(Bitmap bitmap);

        /* renamed from: b */
        void mo80288b(Bitmap bitmap);
    }

    public C27047j(long j14, InterfaceC27048k interfaceC27048k, Set<Bitmap.Config> set) {
        this.f99158c = j14;
        this.f99160e = j14;
        this.f99156a = interfaceC27048k;
        this.f99157b = set;
        this.f99159d = new b();
    }

    @TargetApi(PinConfig.BITMAP_WIDTH_DP)
    /* renamed from: f */
    public static void m80275f(Bitmap.Config config) {
        if (config != Bitmap.Config.HARDWARE) {
            return;
        }
        throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
    }

    @NonNull
    /* renamed from: g */
    public static Bitmap m80276g(int i14, int i15, Bitmap.Config config) {
        if (config == null) {
            config = f99155k;
        }
        return Bitmap.createBitmap(i14, i15, config);
    }

    @TargetApi(PinConfig.BITMAP_WIDTH_DP)
    /* renamed from: k */
    public static Set<Bitmap.Config> m80277k() {
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        hashSet.add(null);
        hashSet.remove(Bitmap.Config.HARDWARE);
        return Collections.unmodifiableSet(hashSet);
    }

    /* renamed from: l */
    public static InterfaceC27048k m80278l() {
        return new C27050m();
    }

    @TargetApi(19)
    /* renamed from: o */
    public static void m80279o(Bitmap bitmap) {
        bitmap.setPremultiplied(true);
    }

    /* renamed from: p */
    public static void m80280p(Bitmap bitmap) {
        bitmap.setHasAlpha(true);
        m80279o(bitmap);
    }

    @Override // fe0.InterfaceC27041d
    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    public void mo80241a(int i14) {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "trimMemory, level=" + i14);
        }
        if (i14 >= 40 || i14 >= 20) {
            mo80242b();
        } else if (i14 >= 20 || i14 == 15) {
            m80286q(m80285n() / 2);
        }
    }

    @Override // fe0.InterfaceC27041d
    /* renamed from: b */
    public void mo80242b() {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "clearMemory");
        }
        m80286q(0L);
    }

    @Override // fe0.InterfaceC27041d
    /* renamed from: c */
    public synchronized void mo80243c(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            }
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            if (bitmap.isMutable() && this.f99156a.mo80290b(bitmap) <= this.f99160e && this.f99157b.contains(bitmap.getConfig())) {
                int iMo80290b = this.f99156a.mo80290b(bitmap);
                this.f99156a.mo80291c(bitmap);
                this.f99159d.mo80287a(bitmap);
                this.f99164i++;
                this.f99161f += iMo80290b;
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    Log.v("LruBitmapPool", "Put bitmap in pool=" + this.f99156a.mo80293e(bitmap));
                }
                m80281h();
                m80283j();
                return;
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Log.v("LruBitmapPool", "Reject bitmap from pool, bitmap: " + this.f99156a.mo80293e(bitmap) + ", is mutable: " + bitmap.isMutable() + ", is allowed config: " + this.f99157b.contains(bitmap.getConfig()));
            }
            bitmap.recycle();
        } catch (Throwable th4) {
            throw th4;
        }
    }

    @Override // fe0.InterfaceC27041d
    @NonNull
    /* renamed from: d */
    public Bitmap mo80244d(int i14, int i15, Bitmap.Config config) {
        Bitmap bitmapM80284m = m80284m(i14, i15, config);
        if (bitmapM80284m == null) {
            return m80276g(i14, i15, config);
        }
        bitmapM80284m.eraseColor(0);
        return bitmapM80284m;
    }

    @Override // fe0.InterfaceC27041d
    @NonNull
    /* renamed from: e */
    public Bitmap mo80245e(int i14, int i15, Bitmap.Config config) {
        Bitmap bitmapM80284m = m80284m(i14, i15, config);
        return bitmapM80284m == null ? m80276g(i14, i15, config) : bitmapM80284m;
    }

    /* renamed from: h */
    public final void m80281h() {
        if (Log.isLoggable("LruBitmapPool", 2)) {
            m80282i();
        }
    }

    /* renamed from: i */
    public final void m80282i() {
        Log.v("LruBitmapPool", "Hits=" + this.f99162g + ", misses=" + this.f99163h + ", puts=" + this.f99164i + ", evictions=" + this.f99165j + ", currentSize=" + this.f99161f + ", maxSize=" + this.f99160e + "\nStrategy=" + this.f99156a);
    }

    /* renamed from: j */
    public final void m80283j() {
        m80286q(this.f99160e);
    }

    /* renamed from: m */
    public final synchronized Bitmap m80284m(int i14, int i15, Bitmap.Config config) {
        Bitmap bitmapMo80292d;
        try {
            m80275f(config);
            bitmapMo80292d = this.f99156a.mo80292d(i14, i15, config != null ? config : f99155k);
            if (bitmapMo80292d == null) {
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    Log.d("LruBitmapPool", "Missing bitmap=" + this.f99156a.mo80289a(i14, i15, config));
                }
                this.f99163h++;
            } else {
                this.f99162g++;
                this.f99161f -= this.f99156a.mo80290b(bitmapMo80292d);
                this.f99159d.mo80288b(bitmapMo80292d);
                m80280p(bitmapMo80292d);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Log.v("LruBitmapPool", "Get bitmap=" + this.f99156a.mo80289a(i14, i15, config));
            }
            m80281h();
        } catch (Throwable th4) {
            throw th4;
        }
        return bitmapMo80292d;
    }

    /* renamed from: n */
    public long m80285n() {
        return this.f99160e;
    }

    /* renamed from: q */
    public final synchronized void m80286q(long j14) {
        while (this.f99161f > j14) {
            try {
                Bitmap bitmapRemoveLast = this.f99156a.removeLast();
                if (bitmapRemoveLast == null) {
                    if (Log.isLoggable("LruBitmapPool", 5)) {
                        Log.w("LruBitmapPool", "Size mismatch, resetting");
                        m80282i();
                    }
                    this.f99161f = 0L;
                    return;
                }
                this.f99159d.mo80288b(bitmapRemoveLast);
                this.f99161f -= this.f99156a.mo80290b(bitmapRemoveLast);
                this.f99165j++;
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    Log.d("LruBitmapPool", "Evicting bitmap=" + this.f99156a.mo80293e(bitmapRemoveLast));
                }
                m80281h();
                bitmapRemoveLast.recycle();
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public C27047j(long j14) {
        this(j14, m80278l(), m80277k());
    }

    /* compiled from: LruBitmapPool.java */
    /* renamed from: fe0.j$b */
    public static final class b implements a {
        @Override // fe0.C27047j.a
        /* renamed from: a */
        public void mo80287a(Bitmap bitmap) {
        }

        @Override // fe0.C27047j.a
        /* renamed from: b */
        public void mo80288b(Bitmap bitmap) {
        }
    }
}
