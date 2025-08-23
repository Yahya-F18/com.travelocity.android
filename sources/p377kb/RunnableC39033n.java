package p377kb;

import android.content.res.Resources;
import android.view.animation.AnimationUtils;
import p668vb.C77523a;

/* renamed from: kb.n */
/* loaded from: classes12.dex */
public final class RunnableC39033n implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ C39035p f151324d;

    public RunnableC39033n(C39035p c39035p) {
        this.f151324d = c39035p;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C39035p c39035p = this.f151324d;
        if (c39035p.f151349t > 0 && c39035p.getContext() != null) {
            try {
                C39035p c39035p2 = this.f151324d;
                c39035p2.f151335f.startAnimation(AnimationUtils.loadAnimation(c39035p2.getContext(), this.f151324d.f151349t));
            } catch (Resources.NotFoundException e14) {
                C77523a.f316094b.m243260b(4, "ChallengeFragment", e14.toString(), new Throwable[0]);
            }
        }
        C39035p c39035p3 = this.f151324d;
        if (c39035p3.f151342m) {
            c39035p3.f151337h.setVisibility(0);
            if (this.f151324d.getDialog() != null && this.f151324d.getDialog().getWindow() != null) {
                this.f151324d.getDialog().getWindow().setFlags(2, 2);
            }
        }
        this.f151324d.f151335f.setVisibility(0);
    }
}
