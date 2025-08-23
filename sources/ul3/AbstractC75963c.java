package ul3;

import android.animation.Animator;
import androidx.annotation.NonNull;
import com.google.android.material.progressindicator.IndeterminateDrawable;
import p203e8.AbstractC24302b;

/* compiled from: IndeterminateAnimatorDelegate.java */
/* renamed from: ul3.c */
/* loaded from: classes10.dex */
public abstract class AbstractC75963c<T extends Animator> {

    /* renamed from: a */
    public IndeterminateDrawable f307830a;

    /* renamed from: b */
    public final float[] f307831b;

    /* renamed from: c */
    public final int[] f307832c;

    public AbstractC75963c(int i14) {
        this.f307831b = new float[i14 * 2];
        this.f307832c = new int[i14];
    }

    /* renamed from: a */
    public abstract void mo238006a();

    /* renamed from: b */
    public float m238007b(int i14, int i15, int i16) {
        return (i14 - i15) / i16;
    }

    /* renamed from: c */
    public abstract void mo238008c();

    /* renamed from: d */
    public abstract void mo238009d(@NonNull AbstractC24302b abstractC24302b);

    /* renamed from: e */
    public void m238010e(@NonNull IndeterminateDrawable indeterminateDrawable) {
        this.f307830a = indeterminateDrawable;
    }

    /* renamed from: f */
    public abstract void mo238011f();

    /* renamed from: g */
    public abstract void mo238012g();

    /* renamed from: h */
    public abstract void mo238013h();
}
