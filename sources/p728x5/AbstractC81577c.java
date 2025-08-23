package p728x5;

import android.os.SystemClock;
import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import p200e5.C24000c0;
import p663v5.AbstractC77266d;

/* compiled from: BaseTrackSelection.java */
/* renamed from: x5.c */
/* loaded from: classes.dex */
public abstract class AbstractC81577c implements InterfaceC81602y {

    /* renamed from: a */
    public final C24000c0 f337206a;

    /* renamed from: b */
    public final int f337207b;

    /* renamed from: c */
    public final int[] f337208c;

    /* renamed from: d */
    public final int f337209d;

    /* renamed from: e */
    public final C4165a[] f337210e;

    /* renamed from: f */
    public final long[] f337211f;

    /* renamed from: g */
    public int f337212g;

    public AbstractC81577c(C24000c0 c24000c0, int... iArr) {
        this(c24000c0, iArr, 0);
    }

    /* renamed from: u */
    public static /* synthetic */ int m258306u(C4165a c4165a, C4165a c4165a2) {
        return c4165a2.f22772h - c4165a.f22772h;
    }

    @Override // p728x5.InterfaceC81602y
    /* renamed from: a */
    public boolean mo21186a(int i14, long j14) {
        return this.f337211f[i14] > j14;
    }

    @Override // p728x5.InterfaceC81576b0
    /* renamed from: d */
    public final int mo21189d(int i14) {
        return this.f337208c[i14];
    }

    @Override // p728x5.InterfaceC81602y
    /* renamed from: e */
    public boolean mo21190e(int i14, long j14) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zMo21186a = mo21186a(i14, jElapsedRealtime);
        int i15 = 0;
        while (i15 < this.f337207b && !zMo21186a) {
            zMo21186a = (i15 == i14 || mo21186a(i15, jElapsedRealtime)) ? false : true;
            i15++;
        }
        if (!zMo21186a) {
            return false;
        }
        long[] jArr = this.f337211f;
        jArr[i14] = Math.max(jArr[i14], C4197k0.m19239b(jElapsedRealtime, j14, Long.MAX_VALUE));
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            AbstractC81577c abstractC81577c = (AbstractC81577c) obj;
            if (this.f337206a.equals(abstractC81577c.f337206a) && Arrays.equals(this.f337208c, abstractC81577c.f337208c)) {
                return true;
            }
        }
        return false;
    }

    @Override // p728x5.InterfaceC81576b0
    /* renamed from: g */
    public final int mo21192g(int i14) {
        for (int i15 = 0; i15 < this.f337207b; i15++) {
            if (this.f337208c[i15] == i14) {
                return i15;
            }
        }
        return -1;
    }

    @Override // p728x5.InterfaceC81576b0
    /* renamed from: h */
    public final C24000c0 mo21193h() {
        return this.f337206a;
    }

    public int hashCode() {
        if (this.f337212g == 0) {
            this.f337212g = (System.identityHashCode(this.f337206a) * 31) + Arrays.hashCode(this.f337208c);
        }
        return this.f337212g;
    }

    @Override // p728x5.InterfaceC81602y
    /* renamed from: j */
    public int mo21195j(long j14, List<? extends AbstractC77266d> list) {
        return list.size();
    }

    @Override // p728x5.InterfaceC81602y
    /* renamed from: k */
    public final int mo21196k() {
        return this.f337208c[mo21187b()];
    }

    @Override // p728x5.InterfaceC81602y
    /* renamed from: l */
    public final C4165a mo21197l() {
        return this.f337210e[mo21187b()];
    }

    @Override // p728x5.InterfaceC81576b0
    public final int length() {
        return this.f337208c.length;
    }

    @Override // p728x5.InterfaceC81576b0
    /* renamed from: o */
    public final C4165a mo21200o(int i14) {
        return this.f337210e[i14];
    }

    /* renamed from: v */
    public final int m258307v(C4165a c4165a) {
        for (int i14 = 0; i14 < this.f337207b; i14++) {
            if (this.f337210e[i14] == c4165a) {
                return i14;
            }
        }
        return -1;
    }

    public AbstractC81577c(C24000c0 c24000c0, int[] iArr, int i14) {
        int i15 = 0;
        C4176a.m19076g(iArr.length > 0);
        this.f337209d = i14;
        this.f337206a = (C24000c0) C4176a.m19074e(c24000c0);
        int length = iArr.length;
        this.f337207b = length;
        this.f337210e = new C4165a[length];
        for (int i16 = 0; i16 < iArr.length; i16++) {
            this.f337210e[i16] = c24000c0.m70547a(iArr[i16]);
        }
        Arrays.sort(this.f337210e, new Comparator() { // from class: x5.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return AbstractC81577c.m258306u((C4165a) obj, (C4165a) obj2);
            }
        });
        this.f337208c = new int[this.f337207b];
        while (true) {
            int i17 = this.f337207b;
            if (i15 >= i17) {
                this.f337211f = new long[i17];
                return;
            } else {
                this.f337208c[i15] = c24000c0.m70548b(this.f337210e[i15]);
                i15++;
            }
        }
    }

    @Override // p728x5.InterfaceC81602y
    /* renamed from: c */
    public void mo21188c() {
    }

    @Override // p728x5.InterfaceC81602y
    /* renamed from: i */
    public void mo21194i() {
    }

    @Override // p728x5.InterfaceC81602y
    /* renamed from: q */
    public void mo21202q(float f14) {
    }
}
