package p660v2;

import java.util.ArrayList;
import p502p2.C59326c;

/* compiled from: WidgetContainer.java */
/* renamed from: v2.m */
/* loaded from: classes.dex */
public class C77139m extends C77131e {

    /* renamed from: L0 */
    public ArrayList<C77131e> f313478L0;

    public C77139m() {
        this.f313478L0 = new ArrayList<>();
    }

    /* renamed from: b */
    public void m242188b(C77131e c77131e) {
        this.f313478L0.add(c77131e);
        if (c77131e.m241965L() != null) {
            ((C77139m) c77131e.m241965L()).m242190v1(c77131e);
        }
        c77131e.m242006e1(this);
    }

    /* renamed from: t1 */
    public ArrayList<C77131e> m242189t1() {
        return this.f313478L0;
    }

    /* renamed from: u1 */
    public void mo242089u1() {
        ArrayList<C77131e> arrayList = this.f313478L0;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i14 = 0; i14 < size; i14++) {
            C77131e c77131e = this.f313478L0.get(i14);
            if (c77131e instanceof C77139m) {
                ((C77139m) c77131e).mo242089u1();
            }
        }
    }

    @Override // p660v2.C77131e
    /* renamed from: v0 */
    public void mo242050v0() {
        this.f313478L0.clear();
        super.mo242050v0();
    }

    /* renamed from: v1 */
    public void m242190v1(C77131e c77131e) {
        this.f313478L0.remove(c77131e);
        c77131e.mo242050v0();
    }

    /* renamed from: w1 */
    public void m242191w1() {
        this.f313478L0.clear();
    }

    @Override // p660v2.C77131e
    /* renamed from: y0 */
    public void mo242056y0(C59326c c59326c) {
        super.mo242056y0(c59326c);
        int size = this.f313478L0.size();
        for (int i14 = 0; i14 < size; i14++) {
            this.f313478L0.get(i14).mo242056y0(c59326c);
        }
    }

    public C77139m(int i14, int i15) {
        super(i14, i15);
        this.f313478L0 = new ArrayList<>();
    }
}
