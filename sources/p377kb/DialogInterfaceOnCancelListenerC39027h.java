package p377kb;

import android.content.DialogInterface;
import org.json.JSONException;
import p668vb.C77523a;

/* renamed from: kb.h */
/* loaded from: classes12.dex */
public final class DialogInterfaceOnCancelListenerC39027h implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ C39035p f151316d;

    public DialogInterfaceOnCancelListenerC39027h(C39035p c39035p) {
        this.f151316d = c39035p;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) throws JSONException {
        boolean z14 = this.f151316d.f151348s;
        if (!z14) {
            C77523a.f316094b.m243260b(6, "ChallengeFragment", "ChallengeFragment.onStart setOnCancelListener EC was dismissed before Ready.", new Throwable[0]);
            this.f151316d.m116564d("EC was dismissed before Ready");
        } else if (z14) {
            C77523a.f316094b.m243260b(4, "ChallengeFragment", "ChallengeFragment.onStart setOnCancelListener OnHide Triggered", new Throwable[0]);
            this.f151316d.m116569n();
        }
    }
}
