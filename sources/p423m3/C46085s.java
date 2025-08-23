package p423m3;

import android.content.Context;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.annotation.NonNull;

/* compiled from: GestureDetectorCompat.java */
@Deprecated
/* renamed from: m3.s */
/* loaded from: classes.dex */
public final class C46085s {

    /* renamed from: a */
    public final GestureDetector f185088a;

    public C46085s(@NonNull Context context, @NonNull GestureDetector.OnGestureListener onGestureListener) {
        this(context, onGestureListener, null);
    }

    /* renamed from: a */
    public boolean m145441a(@NonNull MotionEvent motionEvent) {
        return this.f185088a.onTouchEvent(motionEvent);
    }

    public C46085s(@NonNull Context context, @NonNull GestureDetector.OnGestureListener onGestureListener, Handler handler) {
        this.f185088a = new GestureDetector(context, onGestureListener, handler);
    }
}
