package sb;

import android.os.Handler;
import android.util.Log;
import android.webkit.WebView;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: sb.d */
/* loaded from: classes12.dex */
public final class C68140d {

    /* renamed from: a */
    public final int f272544a;

    /* renamed from: b */
    public final Handler f272545b;

    /* renamed from: c */
    public int f272546c;

    /* renamed from: d */
    public final String f272547d;

    public C68140d(int i14, Handler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f272544a = i14;
        this.f272545b = handler;
        this.f272547d = C68140d.class.getSimpleName();
    }

    /* renamed from: b */
    public static final void m213839b(C68140d this$0, int i14, WebView webView) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(webView, "$webView");
        synchronized (this$0) {
            try {
                this$0.f272546c = i14;
            } catch (Exception e14) {
                e14.printStackTrace();
            }
            if (i14 >= this$0.f272544a) {
                return;
            }
            webView.reload();
            int i15 = this$0.f272546c + 1;
            this$0.f272546c = i15;
            Log.i(this$0.f272547d, "current retry count=" + i15);
            Unit unit = Unit.f159932a;
        }
    }

    /* renamed from: a */
    public final void m213840a(final WebView webView, final int i14) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        this.f272545b.post(new Runnable() { // from class: sb.c
            @Override // java.lang.Runnable
            public final void run() {
                C68140d.m213839b(this.f272541d, i14, webView);
            }
        });
    }
}
