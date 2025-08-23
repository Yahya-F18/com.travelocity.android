package il3;

import android.view.View;
import androidx.annotation.NonNull;
import hl3.C32369a;
import java.util.Iterator;
import java.util.List;
import p423m3.C46032e2;
import p423m3.C46083r1;

/* compiled from: InsetsAnimationCallback.java */
/* renamed from: il3.a */
/* loaded from: classes10.dex */
public class C34900a extends C46083r1.b {

    /* renamed from: f */
    public final View f133031f;

    /* renamed from: g */
    public int f133032g;

    /* renamed from: h */
    public int f133033h;

    /* renamed from: i */
    public final int[] f133034i;

    public C34900a(View view) {
        super(0);
        this.f133034i = new int[2];
        this.f133031f = view;
    }

    @Override // p423m3.C46083r1.b
    /* renamed from: b */
    public void mo7532b(@NonNull C46083r1 c46083r1) {
        this.f133031f.setTranslationY(0.0f);
    }

    @Override // p423m3.C46083r1.b
    /* renamed from: c */
    public void mo7533c(@NonNull C46083r1 c46083r1) {
        this.f133031f.getLocationOnScreen(this.f133034i);
        this.f133032g = this.f133034i[1];
    }

    @Override // p423m3.C46083r1.b
    @NonNull
    /* renamed from: d */
    public C46032e2 mo7534d(@NonNull C46032e2 c46032e2, @NonNull List<C46083r1> list) {
        Iterator<C46083r1> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if ((it.next().m145392c() & C46032e2.l.m145237d()) != 0) {
                this.f133031f.setTranslationY(C32369a.m95830c(this.f133033h, 0, r0.m145391b()));
                break;
            }
        }
        return c46032e2;
    }

    @Override // p423m3.C46083r1.b
    @NonNull
    /* renamed from: e */
    public C46083r1.a mo7535e(@NonNull C46083r1 c46083r1, @NonNull C46083r1.a aVar) {
        this.f133031f.getLocationOnScreen(this.f133034i);
        int i14 = this.f133032g - this.f133034i[1];
        this.f133033h = i14;
        this.f133031f.setTranslationY(i14);
        return aVar;
    }
}
