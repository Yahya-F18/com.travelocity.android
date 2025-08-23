package androidx.media3.p022ui;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import androidx.media3.p022ui.SubtitleView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p261g5.C28880a;

/* loaded from: classes12.dex */
final class CanvasSubtitleOutput extends View implements SubtitleView.InterfaceC4549a {

    /* renamed from: d */
    public final List<C4568g0> f25170d;

    /* renamed from: e */
    public List<C28880a> f25171e;

    /* renamed from: f */
    public int f25172f;

    /* renamed from: g */
    public float f25173g;

    /* renamed from: h */
    public C4555a f25174h;

    /* renamed from: i */
    public float f25175i;

    public CanvasSubtitleOutput(Context context) {
        this(context, null);
    }

    /* renamed from: b */
    public static C28880a m21671b(C28880a c28880a) {
        C28880a.b bVarM86032p = c28880a.m86014a().m86027k(-3.4028235E38f).m86028l(Integer.MIN_VALUE).m86032p(null);
        if (c28880a.f107119f == 0) {
            bVarM86032p.m86024h(1.0f - c28880a.f107118e, 0);
        } else {
            bVarM86032p.m86024h((-c28880a.f107118e) - 1.0f, 1);
        }
        int i14 = c28880a.f107120g;
        if (i14 == 0) {
            bVarM86032p.m86025i(2);
        } else if (i14 == 2) {
            bVarM86032p.m86025i(0);
        }
        return bVarM86032p.m86017a();
    }

    @Override // androidx.media3.p022ui.SubtitleView.InterfaceC4549a
    /* renamed from: a */
    public void mo21672a(List<C28880a> list, C4555a c4555a, float f14, int i14, float f15) {
        this.f25171e = list;
        this.f25174h = c4555a;
        this.f25173g = f14;
        this.f25172f = i14;
        this.f25175i = f15;
        while (this.f25170d.size() < list.size()) {
            this.f25170d.add(new C4568g0(getContext()));
        }
        invalidate();
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        List<C28880a> list = this.f25171e;
        if (list.isEmpty()) {
            return;
        }
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int paddingBottom = height - getPaddingBottom();
        if (paddingBottom <= paddingTop || width <= paddingLeft) {
            return;
        }
        int i14 = paddingBottom - paddingTop;
        float fM21979f = C4574j0.m21979f(this.f25172f, this.f25173g, height, i14);
        if (fM21979f <= 0.0f) {
            return;
        }
        int size = list.size();
        for (int i15 = 0; i15 < size; i15++) {
            C28880a c28880aM21671b = list.get(i15);
            if (c28880aM21671b.f107129p != Integer.MIN_VALUE) {
                c28880aM21671b = m21671b(c28880aM21671b);
            }
            this.f25170d.get(i15).m21968b(c28880aM21671b, this.f25174h, fM21979f, C4574j0.m21979f(c28880aM21671b.f107127n, c28880aM21671b.f107128o, height, i14), this.f25175i, canvas, paddingLeft, paddingTop, width, paddingBottom);
        }
    }

    public CanvasSubtitleOutput(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f25170d = new ArrayList();
        this.f25171e = Collections.EMPTY_LIST;
        this.f25172f = 0;
        this.f25173g = 0.0533f;
        this.f25174h = C4555a.f25377g;
        this.f25175i = 0.08f;
    }
}
