package p377kb;

import android.content.Intent;
import android.net.Uri;
import android.webkit.DownloadListener;
import p668vb.C77523a;

/* renamed from: kb.l */
/* loaded from: classes12.dex */
public final class C39031l implements DownloadListener {

    /* renamed from: a */
    public final /* synthetic */ C39035p f151321a;

    public C39031l(C39035p c39035p) {
        this.f151321a = c39035p;
    }

    @Override // android.webkit.DownloadListener
    public final void onDownloadStart(String str, String str2, String str3, String str4, long j14) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            if (this.f151321a.getActivity() != null) {
                if (this.f151321a.getActivity().getPackageManager().resolveActivity(intent, 0) != null) {
                    this.f151321a.startActivity(intent);
                } else {
                    this.f151321a.m116564d("You don't have an app that can do this");
                }
            }
        } catch (Exception e14) {
            C77523a.f316094b.m243260b(6, "ChallengeFragment", e14.getMessage(), new Throwable[0]);
            e14.printStackTrace();
        }
    }
}
