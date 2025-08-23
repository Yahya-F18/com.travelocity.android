package p308i3;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;

/* compiled from: HandlerCompat.java */
/* renamed from: i3.g */
/* loaded from: classes.dex */
public final class C33549g {

    /* compiled from: HandlerCompat.java */
    /* renamed from: i3.g$a */
    public static class a {
        /* renamed from: a */
        public static Handler m99657a(Looper looper) {
            return Handler.createAsync(looper);
        }
    }

    @NonNull
    /* renamed from: a */
    public static Handler m99656a(@NonNull Looper looper) {
        return a.m99657a(looper);
    }
}
