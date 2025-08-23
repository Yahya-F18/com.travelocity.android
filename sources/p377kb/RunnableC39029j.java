package p377kb;

import android.app.Dialog;
import p668vb.C77523a;

/* renamed from: kb.j */
/* loaded from: classes12.dex */
public final class RunnableC39029j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Dialog f151318d;

    /* renamed from: e */
    public final /* synthetic */ C39035p f151319e;

    public RunnableC39029j(C39035p c39035p, Dialog dialog) {
        this.f151319e = c39035p;
        this.f151318d = dialog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C77523a.f316094b.m243260b(4, "ChallengeFragment", "ChallengeFragment.onStart setOnKeyListener.", new Throwable[0]);
        this.f151318d.setOnKeyListener(new DialogInterfaceOnKeyListenerC39028i(this));
    }
}
