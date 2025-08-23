package p592s1;

import android.os.Build;
import android.view.View;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import androidx.annotation.NonNull;

/* compiled from: ViewCompatShims.java */
/* renamed from: s1.c */
/* loaded from: classes.dex */
public class C67014c {

    /* compiled from: ViewCompatShims.java */
    /* renamed from: s1.c$a */
    public static class a {
        /* renamed from: a */
        public static AutofillId m210091a(View view) {
            return view.getAutofillId();
        }
    }

    /* compiled from: ViewCompatShims.java */
    /* renamed from: s1.c$b */
    public static class b {
        /* renamed from: a */
        public static ContentCaptureSession m210092a(View view) {
            return view.getContentCaptureSession();
        }
    }

    /* compiled from: ViewCompatShims.java */
    /* renamed from: s1.c$c */
    public static class c {
        /* renamed from: a */
        public static void m210093a(View view, int i14) {
            view.setImportantForContentCapture(i14);
        }
    }

    /* renamed from: a */
    public static C67012a m210088a(@NonNull View view) {
        return C67012a.m210072b(a.m210091a(view));
    }

    /* renamed from: b */
    public static C67013b m210089b(@NonNull View view) {
        ContentCaptureSession contentCaptureSessionM210092a = b.m210092a(view);
        if (contentCaptureSessionM210092a == null) {
            return null;
        }
        return C67013b.m210074f(contentCaptureSessionM210092a, view);
    }

    /* renamed from: c */
    public static void m210090c(@NonNull View view, int i14) {
        if (Build.VERSION.SDK_INT >= 30) {
            c.m210093a(view, i14);
        }
    }
}
