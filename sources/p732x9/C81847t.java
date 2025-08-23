package p732x9;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import com.airbnb.lottie.InterfaceC8626k0;
import com.airbnb.lottie.LottieDrawable;
import p174da.C21406r;
import p205ea.AbstractC24350b;
import p341ja.C36310c;
import p769y9.AbstractC85093a;
import p769y9.C85094b;
import p769y9.C85109q;

/* compiled from: StrokeContent.java */
/* renamed from: x9.t */
/* loaded from: classes12.dex */
public class C81847t extends AbstractC81828a {

    /* renamed from: r */
    public final AbstractC24350b f338546r;

    /* renamed from: s */
    public final String f338547s;

    /* renamed from: t */
    public final boolean f338548t;

    /* renamed from: u */
    public final AbstractC85093a<Integer, Integer> f338549u;

    /* renamed from: v */
    public AbstractC85093a<ColorFilter, ColorFilter> f338550v;

    public C81847t(LottieDrawable lottieDrawable, AbstractC24350b abstractC24350b, C21406r c21406r) {
        super(lottieDrawable, abstractC24350b, c21406r.m62861b().m62872b(), c21406r.m62864e().m62874b(), c21406r.m62866g(), c21406r.m62868i(), c21406r.m62869j(), c21406r.m62865f(), c21406r.m62863d());
        this.f338546r = abstractC24350b;
        this.f338547s = c21406r.m62867h();
        this.f338548t = c21406r.m62870k();
        AbstractC85093a<Integer, Integer> abstractC85093aMo32148i = c21406r.m62862c().mo32148i();
        this.f338549u = abstractC85093aMo32148i;
        abstractC85093aMo32148i.m267545a(this);
        abstractC24350b.m71973i(abstractC85093aMo32148i);
    }

    @Override // p732x9.AbstractC81828a, ba.InterfaceC6263f
    /* renamed from: a */
    public <T> void mo27534a(T t14, C36310c<T> c36310c) {
        super.mo27534a(t14, c36310c);
        if (t14 == InterfaceC8626k0.f43678b) {
            this.f338549u.m267558n(c36310c);
            return;
        }
        if (t14 == InterfaceC8626k0.f43672K) {
            AbstractC85093a<ColorFilter, ColorFilter> abstractC85093a = this.f338550v;
            if (abstractC85093a != null) {
                this.f338546r.m71962F(abstractC85093a);
            }
            if (c36310c == null) {
                this.f338550v = null;
                return;
            }
            C85109q c85109q = new C85109q(c36310c);
            this.f338550v = c85109q;
            c85109q.m267545a(this);
            this.f338546r.m71973i(this.f338549u);
        }
    }

    @Override // p732x9.AbstractC81828a, p732x9.InterfaceC81832e
    /* renamed from: e */
    public void mo71971e(Canvas canvas, Matrix matrix, int i14) {
        if (this.f338548t) {
            return;
        }
        this.f338415i.setColor(((C85094b) this.f338549u).m267565p());
        AbstractC85093a<ColorFilter, ColorFilter> abstractC85093a = this.f338550v;
        if (abstractC85093a != null) {
            this.f338415i.setColorFilter(abstractC85093a.mo267552h());
        }
        super.mo71971e(canvas, matrix, i14);
    }

    @Override // p732x9.InterfaceC81830c
    public String getName() {
        return this.f338547s;
    }
}
