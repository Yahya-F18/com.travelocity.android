package p769y9;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.C8619h;
import p315ia.C33944h;
import p341ja.C36308a;

/* compiled from: PathKeyframe.java */
/* renamed from: y9.i */
/* loaded from: classes12.dex */
public class C85101i extends C36308a<PointF> {

    /* renamed from: q */
    public Path f350350q;

    /* renamed from: r */
    public final C36308a<PointF> f350351r;

    public C85101i(C8619h c8619h, C36308a<PointF> c36308a) {
        super(c8619h, c36308a.f139356b, c36308a.f139357c, c36308a.f139358d, c36308a.f139359e, c36308a.f139360f, c36308a.f139361g, c36308a.f139362h);
        this.f350351r = c36308a;
        m267585j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j */
    public void m267585j() {
        T t14;
        T t15;
        T t16 = this.f139357c;
        boolean z14 = (t16 == 0 || (t15 = this.f139356b) == 0 || !((PointF) t15).equals(((PointF) t16).x, ((PointF) t16).y)) ? false : true;
        T t17 = this.f139356b;
        if (t17 == 0 || (t14 = this.f139357c) == 0 || z14) {
            return;
        }
        C36308a<PointF> c36308a = this.f350351r;
        this.f350350q = C33944h.m101007d((PointF) t17, (PointF) t14, c36308a.f139369o, c36308a.f139370p);
    }

    /* renamed from: k */
    public Path m267586k() {
        return this.f350350q;
    }
}
