package p423m3;

import android.annotation.SuppressLint;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import androidx.annotation.NonNull;

/* compiled from: KeyEventDispatcher.java */
/* renamed from: m3.u */
/* loaded from: classes.dex */
public class C46093u {

    /* compiled from: KeyEventDispatcher.java */
    /* renamed from: m3.u$a */
    public interface a {
        boolean superDispatchKeyEvent(@NonNull KeyEvent keyEvent);
    }

    /* renamed from: a */
    public static boolean m145450a(@NonNull View view, @NonNull KeyEvent keyEvent) {
        return C46023c1.m145008h(view, keyEvent);
    }

    @SuppressLint({"LambdaLast"})
    /* renamed from: b */
    public static boolean m145451b(@NonNull a aVar, View view, Window.Callback callback, @NonNull KeyEvent keyEvent) {
        if (aVar == null) {
            return false;
        }
        return aVar.superDispatchKeyEvent(keyEvent);
    }
}
