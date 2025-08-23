package androidx.transition;

import android.view.ViewGroup;
import androidx.annotation.NonNull;

/* compiled from: Scene.java */
/* renamed from: androidx.transition.d */
/* loaded from: classes12.dex */
public class C4805d {

    /* renamed from: a */
    public ViewGroup f26470a;

    /* renamed from: b */
    public Runnable f26471b;

    /* renamed from: b */
    public static C4805d m22975b(@NonNull ViewGroup viewGroup) {
        return (C4805d) viewGroup.getTag(C4801R.id.transition_current_scene);
    }

    /* renamed from: c */
    public static void m22976c(@NonNull ViewGroup viewGroup, C4805d c4805d) {
        viewGroup.setTag(C4801R.id.transition_current_scene, c4805d);
    }

    /* renamed from: a */
    public void m22977a() {
        Runnable runnable;
        if (m22975b(this.f26470a) != this || (runnable = this.f26471b) == null) {
            return;
        }
        runnable.run();
    }
}
