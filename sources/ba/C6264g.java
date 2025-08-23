package ba;

import androidx.collection.C1738a0;
import com.airbnb.lottie.C8619h;

/* compiled from: LottieCompositionCache.java */
/* renamed from: ba.g */
/* loaded from: classes12.dex */
public class C6264g {

    /* renamed from: b */
    public static final C6264g f32565b = new C6264g();

    /* renamed from: a */
    public final C1738a0<String, C8619h> f32566a = new C1738a0<>(20);

    /* renamed from: b */
    public static C6264g m27536b() {
        return f32565b;
    }

    /* renamed from: a */
    public C8619h m27537a(String str) {
        if (str == null) {
            return null;
        }
        return this.f32566a.get(str);
    }

    /* renamed from: c */
    public void m27538c(String str, C8619h c8619h) {
        if (str == null) {
            return;
        }
        this.f32566a.put(str, c8619h);
    }
}
