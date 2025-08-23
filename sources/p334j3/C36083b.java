package p334j3;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;

/* compiled from: CalleeHandler.java */
/* renamed from: j3.b */
/* loaded from: classes.dex */
public class C36083b {
    @NonNull
    /* renamed from: a */
    public static Handler m107960a() {
        return Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
    }
}
