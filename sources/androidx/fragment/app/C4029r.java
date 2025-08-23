package androidx.fragment.app;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Transformation;
import androidx.annotation.NonNull;
import androidx.fragment.C3954R;
import p423m3.ViewTreeObserverOnPreDrawListenerC46062m0;

/* compiled from: FragmentAnim.java */
/* renamed from: androidx.fragment.app.r */
/* loaded from: classes.dex */
public class C4029r {
    /* renamed from: a */
    public static int m18435a(Fragment fragment, boolean z14, boolean z15) {
        return z15 ? z14 ? fragment.getPopEnterAnim() : fragment.getPopExitAnim() : z14 ? fragment.getEnterAnim() : fragment.getExitAnim();
    }

    @SuppressLint({"ResourceType"})
    /* renamed from: b */
    public static a m18436b(@NonNull Context context, @NonNull Fragment fragment, boolean z14, boolean z15) throws Resources.NotFoundException {
        int nextTransition = fragment.getNextTransition();
        int iM18435a = m18435a(fragment, z14, z15);
        fragment.setAnimations(0, 0, 0, 0);
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && viewGroup.getTag(C3954R.id.visible_removing_fragment_view_tag) != null) {
            fragment.mContainer.setTag(C3954R.id.visible_removing_fragment_view_tag, null);
        }
        ViewGroup viewGroup2 = fragment.mContainer;
        if (viewGroup2 != null && viewGroup2.getLayoutTransition() != null) {
            return null;
        }
        Animation animationOnCreateAnimation = fragment.onCreateAnimation(nextTransition, z14, iM18435a);
        if (animationOnCreateAnimation != null) {
            return new a(animationOnCreateAnimation);
        }
        Animator animatorOnCreateAnimator = fragment.onCreateAnimator(nextTransition, z14, iM18435a);
        if (animatorOnCreateAnimator != null) {
            return new a(animatorOnCreateAnimator);
        }
        if (iM18435a == 0 && nextTransition != 0) {
            iM18435a = m18438d(context, nextTransition, z14);
        }
        if (iM18435a != 0) {
            boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(iM18435a));
            if (zEquals) {
                try {
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, iM18435a);
                    if (animationLoadAnimation != null) {
                        return new a(animationLoadAnimation);
                    }
                } catch (Resources.NotFoundException e14) {
                    throw e14;
                } catch (RuntimeException unused) {
                }
            } else {
                try {
                    Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, iM18435a);
                    if (animatorLoadAnimator != null) {
                        return new a(animatorLoadAnimator);
                    }
                } catch (RuntimeException e15) {
                    if (zEquals) {
                        throw e15;
                    }
                    Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, iM18435a);
                    if (animationLoadAnimation2 != null) {
                        return new a(animationLoadAnimation2);
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: c */
    public static int m18437c(@NonNull Context context, int i14) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i14});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    /* renamed from: d */
    public static int m18438d(@NonNull Context context, int i14, boolean z14) {
        if (i14 == 4097) {
            return z14 ? C3954R.animator.fragment_open_enter : C3954R.animator.fragment_open_exit;
        }
        if (i14 == 8194) {
            return z14 ? C3954R.animator.fragment_close_enter : C3954R.animator.fragment_close_exit;
        }
        if (i14 == 8197) {
            return z14 ? m18437c(context, R.attr.activityCloseEnterAnimation) : m18437c(context, R.attr.activityCloseExitAnimation);
        }
        if (i14 == 4099) {
            return z14 ? C3954R.animator.fragment_fade_enter : C3954R.animator.fragment_fade_exit;
        }
        if (i14 != 4100) {
            return -1;
        }
        return z14 ? m18437c(context, R.attr.activityOpenEnterAnimation) : m18437c(context, R.attr.activityOpenExitAnimation);
    }

    /* compiled from: FragmentAnim.java */
    /* renamed from: androidx.fragment.app.r$a */
    public static class a {

        /* renamed from: a */
        public final Animation f22288a;

        /* renamed from: b */
        public final AnimatorSet f22289b;

        public a(Animation animation) {
            this.f22288a = animation;
            this.f22289b = null;
            if (animation == null) {
                throw new IllegalStateException("Animation cannot be null");
            }
        }

        public a(Animator animator) {
            this.f22288a = null;
            AnimatorSet animatorSet = new AnimatorSet();
            this.f22289b = animatorSet;
            animatorSet.play(animator);
            if (animator == null) {
                throw new IllegalStateException("Animator cannot be null");
            }
        }
    }

    /* compiled from: FragmentAnim.java */
    /* renamed from: androidx.fragment.app.r$b */
    public static class b extends AnimationSet implements Runnable {

        /* renamed from: d */
        public final ViewGroup f22290d;

        /* renamed from: e */
        public final View f22291e;

        /* renamed from: f */
        public boolean f22292f;

        /* renamed from: g */
        public boolean f22293g;

        /* renamed from: h */
        public boolean f22294h;

        public b(@NonNull Animation animation, @NonNull ViewGroup viewGroup, @NonNull View view) {
            super(false);
            this.f22294h = true;
            this.f22290d = viewGroup;
            this.f22291e = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j14, @NonNull Transformation transformation) {
            this.f22294h = true;
            if (this.f22292f) {
                return !this.f22293g;
            }
            if (!super.getTransformation(j14, transformation)) {
                this.f22292f = true;
                ViewTreeObserverOnPreDrawListenerC46062m0.m145328a(this.f22290d, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f22292f || !this.f22294h) {
                this.f22290d.endViewTransition(this.f22291e);
                this.f22293g = true;
            } else {
                this.f22294h = false;
                this.f22290d.post(this);
            }
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j14, @NonNull Transformation transformation, float f14) {
            this.f22294h = true;
            if (this.f22292f) {
                return !this.f22293g;
            }
            if (!super.getTransformation(j14, transformation, f14)) {
                this.f22292f = true;
                ViewTreeObserverOnPreDrawListenerC46062m0.m145328a(this.f22290d, this);
            }
            return true;
        }
    }
}
