package p174da;

import android.graphics.PointF;
import ba.C6258a;
import java.util.ArrayList;
import java.util.List;
import p315ia.C33940d;
import p315ia.C33943g;

/* compiled from: ShapeData.java */
/* renamed from: da.n */
/* loaded from: classes12.dex */
public class C21402n {

    /* renamed from: a */
    public final List<C6258a> f73819a;

    /* renamed from: b */
    public PointF f73820b;

    /* renamed from: c */
    public boolean f73821c;

    public C21402n(PointF pointF, boolean z14, List<C6258a> list) {
        this.f73820b = pointF;
        this.f73821c = z14;
        this.f73819a = new ArrayList(list);
    }

    /* renamed from: a */
    public List<C6258a> m62844a() {
        return this.f73819a;
    }

    /* renamed from: b */
    public PointF m62845b() {
        return this.f73820b;
    }

    /* renamed from: c */
    public void m62846c(C21402n c21402n, C21402n c21402n2, float f14) {
        if (this.f73820b == null) {
            this.f73820b = new PointF();
        }
        this.f73821c = c21402n.m62847d() || c21402n2.m62847d();
        if (c21402n.m62844a().size() != c21402n2.m62844a().size()) {
            C33940d.m100966c("Curves must have the same number of control points. Shape 1: " + c21402n.m62844a().size() + "\tShape 2: " + c21402n2.m62844a().size());
        }
        int iMin = Math.min(c21402n.m62844a().size(), c21402n2.m62844a().size());
        if (this.f73819a.size() < iMin) {
            for (int size = this.f73819a.size(); size < iMin; size++) {
                this.f73819a.add(new C6258a());
            }
        } else if (this.f73819a.size() > iMin) {
            for (int size2 = this.f73819a.size() - 1; size2 >= iMin; size2--) {
                List<C6258a> list = this.f73819a;
                list.remove(list.size() - 1);
            }
        }
        PointF pointFM62845b = c21402n.m62845b();
        PointF pointFM62845b2 = c21402n2.m62845b();
        m62849f(C33943g.m101001i(pointFM62845b.x, pointFM62845b2.x, f14), C33943g.m101001i(pointFM62845b.y, pointFM62845b2.y, f14));
        for (int size3 = this.f73819a.size() - 1; size3 >= 0; size3--) {
            C6258a c6258a = c21402n.m62844a().get(size3);
            C6258a c6258a2 = c21402n2.m62844a().get(size3);
            PointF pointFM27509a = c6258a.m27509a();
            PointF pointFM27510b = c6258a.m27510b();
            PointF pointFM27511c = c6258a.m27511c();
            PointF pointFM27509a2 = c6258a2.m27509a();
            PointF pointFM27510b2 = c6258a2.m27510b();
            PointF pointFM27511c2 = c6258a2.m27511c();
            this.f73819a.get(size3).m27512d(C33943g.m101001i(pointFM27509a.x, pointFM27509a2.x, f14), C33943g.m101001i(pointFM27509a.y, pointFM27509a2.y, f14));
            this.f73819a.get(size3).m27513e(C33943g.m101001i(pointFM27510b.x, pointFM27510b2.x, f14), C33943g.m101001i(pointFM27510b.y, pointFM27510b2.y, f14));
            this.f73819a.get(size3).m27514f(C33943g.m101001i(pointFM27511c.x, pointFM27511c2.x, f14), C33943g.m101001i(pointFM27511c.y, pointFM27511c2.y, f14));
        }
    }

    /* renamed from: d */
    public boolean m62847d() {
        return this.f73821c;
    }

    /* renamed from: e */
    public void m62848e(boolean z14) {
        this.f73821c = z14;
    }

    /* renamed from: f */
    public void m62849f(float f14, float f15) {
        if (this.f73820b == null) {
            this.f73820b = new PointF();
        }
        this.f73820b.set(f14, f15);
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.f73819a.size() + "closed=" + this.f73821c + '}';
    }

    public C21402n() {
        this.f73819a = new ArrayList();
    }
}
