package p769y9;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;
import p341ja.C36308a;
import p341ja.C36310c;

/* compiled from: PathKeyframeAnimation.java */
/* renamed from: y9.j */
/* loaded from: classes12.dex */
public class C85102j extends AbstractC85099g<PointF> {

    /* renamed from: i */
    public final PointF f350352i;

    /* renamed from: j */
    public final float[] f350353j;

    /* renamed from: k */
    public final PathMeasure f350354k;

    /* renamed from: l */
    public C85101i f350355l;

    public C85102j(List<? extends C36308a<PointF>> list) {
        super(list);
        this.f350352i = new PointF();
        this.f350353j = new float[2];
        this.f350354k = new PathMeasure();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p769y9.AbstractC85093a
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public PointF mo267553i(C36308a<PointF> c36308a, float f14) {
        float f15;
        C85101i c85101i = (C85101i) c36308a;
        Path pathM267586k = c85101i.m267586k();
        if (pathM267586k == null) {
            return c36308a.f139356b;
        }
        C36310c<A> c36310c = this.f350327e;
        if (c36310c != 0) {
            f15 = f14;
            PointF pointF = (PointF) c36310c.m108602b(c85101i.f139361g, c85101i.f139362h.floatValue(), (PointF) c85101i.f139356b, (PointF) c85101i.f139357c, m267549e(), f15, m267550f());
            if (pointF != null) {
                return pointF;
            }
        } else {
            f15 = f14;
        }
        if (this.f350355l != c85101i) {
            this.f350354k.setPath(pathM267586k, false);
            this.f350355l = c85101i;
        }
        PathMeasure pathMeasure = this.f350354k;
        pathMeasure.getPosTan(pathMeasure.getLength() * f15, this.f350353j, null);
        PointF pointF2 = this.f350352i;
        float[] fArr = this.f350353j;
        pointF2.set(fArr[0], fArr[1]);
        return this.f350352i;
    }
}
