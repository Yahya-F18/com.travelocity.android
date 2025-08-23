package p205ea;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import ba.C6262e;
import com.airbnb.lottie.C8619h;
import com.airbnb.lottie.LottieDrawable;
import ga.C29177j;
import java.util.Collections;
import java.util.List;
import p174da.C21389a;
import p174da.C21404p;
import p732x9.C81831d;
import p732x9.InterfaceC81830c;

/* compiled from: ShapeLayer.java */
/* renamed from: ea.g */
/* loaded from: classes12.dex */
public class C24355g extends AbstractC24350b {

    /* renamed from: D */
    public final C81831d f86597D;

    /* renamed from: E */
    public final C24351c f86598E;

    public C24355g(LottieDrawable lottieDrawable, C24353e c24353e, C24351c c24351c, C8619h c8619h) {
        super(lottieDrawable, c24353e);
        this.f86598E = c24351c;
        C81831d c81831d = new C81831d(lottieDrawable, this, new C21404p("__container", c24353e.m72005n(), false), c8619h);
        this.f86597D = c81831d;
        List<InterfaceC81830c> list = Collections.EMPTY_LIST;
        c81831d.mo71972g(list, list);
    }

    @Override // p205ea.AbstractC24350b
    /* renamed from: G */
    public void mo71963G(C6262e c6262e, int i14, List<C6262e> list, C6262e c6262e2) {
        this.f86597D.mo27535h(c6262e, i14, list, c6262e2);
    }

    @Override // p205ea.AbstractC24350b, p732x9.InterfaceC81832e
    /* renamed from: c */
    public void mo71970c(RectF rectF, Matrix matrix, boolean z14) {
        super.mo71970c(rectF, matrix, z14);
        this.f86597D.mo71970c(rectF, this.f86531o, z14);
    }

    @Override // p205ea.AbstractC24350b
    /* renamed from: t */
    public void mo71984t(@NonNull Canvas canvas, Matrix matrix, int i14) {
        this.f86597D.mo71971e(canvas, matrix, i14);
    }

    @Override // p205ea.AbstractC24350b
    /* renamed from: v */
    public C21389a mo71985v() {
        C21389a c21389aMo71985v = super.mo71985v();
        return c21389aMo71985v != null ? c21389aMo71985v : this.f86598E.mo71985v();
    }

    @Override // p205ea.AbstractC24350b
    /* renamed from: x */
    public C29177j mo71987x() {
        C29177j c29177jMo71987x = super.mo71987x();
        return c29177jMo71987x != null ? c29177jMo71987x : this.f86598E.mo71987x();
    }
}
