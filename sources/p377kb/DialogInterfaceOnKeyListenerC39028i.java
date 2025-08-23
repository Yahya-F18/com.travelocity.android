package p377kb;

import android.content.DialogInterface;
import android.view.KeyEvent;
import p668vb.C77523a;

/* renamed from: kb.i */
/* loaded from: classes12.dex */
public final class DialogInterfaceOnKeyListenerC39028i implements DialogInterface.OnKeyListener {

    /* renamed from: d */
    public final /* synthetic */ RunnableC39029j f151317d;

    public DialogInterfaceOnKeyListenerC39028i(RunnableC39029j runnableC39029j) {
        this.f151317d = runnableC39029j;
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i14, KeyEvent keyEvent) {
        if (i14 == 4 && keyEvent.getAction() == 1) {
            if (!this.f151317d.f151319e.f151346q) {
                return true;
            }
            C77523a.f316094b.m243260b(4, "ChallengeFragment", "Instance setOnKeyListener.OnHide Triggered", new Throwable[0]);
            this.f151317d.f151318d.setCancelable(false);
            this.f151317d.f151319e.m116569n();
        }
        return false;
    }
}
