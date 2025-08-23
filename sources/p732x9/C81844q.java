package p732x9;

import android.graphics.PointF;
import androidx.annotation.NonNull;
import ba.C6258a;
import com.airbnb.lottie.LottieDrawable;
import java.util.ArrayList;
import java.util.List;
import p174da.C21401m;
import p174da.C21402n;
import p205ea.AbstractC24350b;
import p769y9.AbstractC85093a;

/* compiled from: RoundedCornersContent.java */
/* renamed from: x9.q */
/* loaded from: classes12.dex */
public class C81844q implements InterfaceC81846s, AbstractC85093a.b {

    /* renamed from: a */
    public final LottieDrawable f338535a;

    /* renamed from: b */
    public final String f338536b;

    /* renamed from: c */
    public final AbstractC85093a<Float, Float> f338537c;

    /* renamed from: d */
    public C21402n f338538d;

    public C81844q(LottieDrawable lottieDrawable, AbstractC24350b abstractC24350b, C21401m c21401m) {
        this.f338535a = lottieDrawable;
        this.f338536b = c21401m.m62843c();
        AbstractC85093a<Float, Float> abstractC85093aMo32148i = c21401m.m62842b().mo32148i();
        this.f338537c = abstractC85093aMo32148i;
        abstractC24350b.m71973i(abstractC85093aMo32148i);
        abstractC85093aMo32148i.m267545a(this);
    }

    /* renamed from: a */
    public static int m259238a(int i14, int i15) {
        int i16 = i14 / i15;
        return ((i14 ^ i15) >= 0 || i15 * i16 == i14) ? i16 : i16 - 1;
    }

    /* renamed from: d */
    public static int m259239d(int i14, int i15) {
        return i14 - (m259238a(i14, i15) * i15);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x009f  */
    @Override // p732x9.InterfaceC81846s
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public p174da.C21402n mo259240b(p174da.C21402n r18) {
        /*
            Method dump skipped, instructions count: 403
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p732x9.C81844q.mo259240b(da.n):da.n");
    }

    @Override // p769y9.AbstractC85093a.b
    /* renamed from: f */
    public void mo71954f() {
        this.f338535a.invalidateSelf();
    }

    /* renamed from: h */
    public AbstractC85093a<Float, Float> m259241h() {
        return this.f338537c;
    }

    @NonNull
    /* renamed from: i */
    public final C21402n m259242i(C21402n c21402n) {
        List<C6258a> listM62844a = c21402n.m62844a();
        boolean zM62847d = c21402n.m62847d();
        int size = listM62844a.size() - 1;
        int i14 = 0;
        while (size >= 0) {
            C6258a c6258a = listM62844a.get(size);
            C6258a c6258a2 = listM62844a.get(m259239d(size - 1, listM62844a.size()));
            PointF pointFM27511c = (size != 0 || zM62847d) ? c6258a2.m27511c() : c21402n.m62845b();
            i14 = (((size != 0 || zM62847d) ? c6258a2.m27510b() : pointFM27511c).equals(pointFM27511c) && c6258a.m27509a().equals(pointFM27511c) && !(!c21402n.m62847d() && size == 0 && size == listM62844a.size() - 1)) ? i14 + 2 : i14 + 1;
            size--;
        }
        C21402n c21402n2 = this.f338538d;
        if (c21402n2 == null || c21402n2.m62844a().size() != i14) {
            ArrayList arrayList = new ArrayList(i14);
            for (int i15 = 0; i15 < i14; i15++) {
                arrayList.add(new C6258a());
            }
            this.f338538d = new C21402n(new PointF(0.0f, 0.0f), false, arrayList);
        }
        this.f338538d.m62848e(zM62847d);
        return this.f338538d;
    }

    @Override // p732x9.InterfaceC81830c
    /* renamed from: g */
    public void mo71972g(List<InterfaceC81830c> list, List<InterfaceC81830c> list2) {
    }
}
