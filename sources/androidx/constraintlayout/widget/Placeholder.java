package androidx.constraintlayout.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.bookings.data.SuggestionResultType;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import p660v2.C77131e;

/* loaded from: classes.dex */
public class Placeholder extends View {

    /* renamed from: d */
    public int f20776d;

    /* renamed from: e */
    public View f20777e;

    /* renamed from: f */
    public int f20778f;

    /* renamed from: a */
    public void m16040a(ConstraintLayout constraintLayout) {
        if (this.f20777e == null) {
            return;
        }
        ConstraintLayout.C3708b c3708b = (ConstraintLayout.C3708b) getLayoutParams();
        ConstraintLayout.C3708b c3708b2 = (ConstraintLayout.C3708b) this.f20777e.getLayoutParams();
        c3708b2.f20746v0.m242025l1(0);
        C77131e.b bVarM241943A = c3708b.f20746v0.m241943A();
        C77131e.b bVar = C77131e.b.FIXED;
        if (bVarM241943A != bVar) {
            c3708b.f20746v0.m242028m1(c3708b2.f20746v0.m241991Y());
        }
        if (c3708b.f20746v0.m241985V() != bVar) {
            c3708b.f20746v0.m241970N0(c3708b2.f20746v0.m242053x());
        }
        c3708b2.f20746v0.m242025l1(8);
    }

    /* renamed from: b */
    public void m16041b(ConstraintLayout constraintLayout) {
        if (this.f20776d == -1 && !isInEditMode()) {
            setVisibility(this.f20778f);
        }
        View viewFindViewById = constraintLayout.findViewById(this.f20776d);
        this.f20777e = viewFindViewById;
        if (viewFindViewById != null) {
            ((ConstraintLayout.C3708b) viewFindViewById.getLayoutParams()).f20722j0 = true;
            this.f20777e.setVisibility(0);
            setVisibility(0);
        }
    }

    public View getContent() {
        return this.f20777e;
    }

    public int getEmptyVisibility() {
        return this.f20778f;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(223, 223, 223);
            Paint paint = new Paint();
            paint.setARGB(SuggestionResultType.REGION, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize(rect.height());
            int iHeight = rect.height();
            int iWidth = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds("?", 0, 1, rect);
            canvas.drawText("?", ((iWidth / 2.0f) - (rect.width() / 2.0f)) - rect.left, ((iHeight / 2.0f) + (rect.height() / 2.0f)) - rect.bottom, paint);
        }
    }

    public void setContentId(int i14) {
        View viewFindViewById;
        if (this.f20776d == i14) {
            return;
        }
        View view = this.f20777e;
        if (view != null) {
            view.setVisibility(0);
            ((ConstraintLayout.C3708b) this.f20777e.getLayoutParams()).f20722j0 = false;
            this.f20777e = null;
        }
        this.f20776d = i14;
        if (i14 == -1 || (viewFindViewById = ((View) getParent()).findViewById(i14)) == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    public void setEmptyVisibility(int i14) {
        this.f20778f = i14;
    }
}
