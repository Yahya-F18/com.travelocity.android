package hl3;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.collection.C1739a1;
import java.util.ArrayList;
import java.util.List;

/* compiled from: MotionSpec.java */
/* renamed from: hl3.h */
/* loaded from: classes10.dex */
public class C32376h {

    /* renamed from: a */
    public final C1739a1<String, C32377i> f121753a = new C1739a1<>();

    /* renamed from: b */
    public final C1739a1<String, PropertyValuesHolder[]> f121754b = new C1739a1<>();

    /* renamed from: a */
    public static void m95840a(@NonNull C32376h c32376h, Animator animator) {
        if (animator instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            c32376h.m95847h(objectAnimator.getPropertyName(), objectAnimator.getValues());
            c32376h.m95848i(objectAnimator.getPropertyName(), C32377i.m95849b(objectAnimator));
        } else {
            throw new IllegalArgumentException("Animator must be an ObjectAnimator: " + animator);
        }
    }

    /* renamed from: b */
    public static C32376h m95841b(@NonNull Context context, @NonNull TypedArray typedArray, int i14) {
        int resourceId;
        if (!typedArray.hasValue(i14) || (resourceId = typedArray.getResourceId(i14, 0)) == 0) {
            return null;
        }
        return m95842c(context, resourceId);
    }

    /* renamed from: c */
    public static C32376h m95842c(@NonNull Context context, int i14) throws Resources.NotFoundException {
        try {
            Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, i14);
            if (animatorLoadAnimator instanceof AnimatorSet) {
                return m95843d(((AnimatorSet) animatorLoadAnimator).getChildAnimations());
            }
            if (animatorLoadAnimator == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(animatorLoadAnimator);
            return m95843d(arrayList);
        } catch (Exception e14) {
            Log.w("MotionSpec", "Can't load animation resource ID #0x" + Integer.toHexString(i14), e14);
            return null;
        }
    }

    @NonNull
    /* renamed from: d */
    public static C32376h m95843d(@NonNull List<Animator> list) {
        C32376h c32376h = new C32376h();
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            m95840a(c32376h, list.get(i14));
        }
        return c32376h;
    }

    /* renamed from: e */
    public C32377i m95844e(String str) {
        if (m95846g(str)) {
            return this.f121753a.get(str);
        }
        throw new IllegalArgumentException();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C32376h) {
            return this.f121753a.equals(((C32376h) obj).f121753a);
        }
        return false;
    }

    /* renamed from: f */
    public long m95845f() {
        int size = this.f121753a.getSize();
        long jMax = 0;
        for (int i14 = 0; i14 < size; i14++) {
            C32377i c32377iValueAt = this.f121753a.valueAt(i14);
            jMax = Math.max(jMax, c32377iValueAt.m95852c() + c32377iValueAt.m95853d());
        }
        return jMax;
    }

    /* renamed from: g */
    public boolean m95846g(String str) {
        return this.f121753a.get(str) != null;
    }

    /* renamed from: h */
    public void m95847h(String str, PropertyValuesHolder[] propertyValuesHolderArr) {
        this.f121754b.put(str, propertyValuesHolderArr);
    }

    public int hashCode() {
        return this.f121753a.hashCode();
    }

    /* renamed from: i */
    public void m95848i(String str, C32377i c32377i) {
        this.f121753a.put(str, c32377i);
    }

    @NonNull
    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " timings: " + this.f121753a + "}\n";
    }
}
