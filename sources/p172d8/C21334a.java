package p172d8;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.annotation.NonNull;

/* compiled from: AnimatorUtils.java */
/* renamed from: d8.a */
/* loaded from: classes12.dex */
public class C21334a {
    /* renamed from: a */
    public static void m62704a(@NonNull Animator animator, @NonNull AnimatorListenerAdapter animatorListenerAdapter) {
        animator.addPauseListener(animatorListenerAdapter);
    }

    /* renamed from: b */
    public static void m62705b(@NonNull Animator animator) {
        animator.pause();
    }

    /* renamed from: c */
    public static void m62706c(@NonNull Animator animator) {
        animator.resume();
    }
}
