package ol3;

import android.R;
import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;

/* compiled from: InsetDialogOnTouchListener.java */
/* renamed from: ol3.a */
/* loaded from: classes10.dex */
public class ViewOnTouchListenerC57926a implements View.OnTouchListener {

    /* renamed from: d */
    @NonNull
    public final Dialog f230342d;

    /* renamed from: e */
    public final int f230343e;

    /* renamed from: f */
    public final int f230344f;

    /* renamed from: g */
    public final int f230345g;

    public ViewOnTouchListenerC57926a(@NonNull Dialog dialog, @NonNull Rect rect) {
        this.f230342d = dialog;
        this.f230343e = rect.left;
        this.f230344f = rect.top;
        this.f230345g = ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(@NonNull View view, @NonNull MotionEvent motionEvent) {
        View viewFindViewById = view.findViewById(R.id.content);
        int left = this.f230343e + viewFindViewById.getLeft();
        int width = viewFindViewById.getWidth() + left;
        if (new RectF(left, this.f230344f + viewFindViewById.getTop(), width, viewFindViewById.getHeight() + r3).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            motionEventObtain.setAction(4);
        }
        view.performClick();
        return this.f230342d.onTouchEvent(motionEventObtain);
    }
}
