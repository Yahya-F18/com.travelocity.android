package p592s1;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import androidx.annotation.NonNull;
import java.util.List;
import java.util.Objects;

/* compiled from: ContentCaptureSessionCompat.java */
/* renamed from: s1.b */
/* loaded from: classes.dex */
public class C67013b {

    /* renamed from: a */
    public final Object f268242a;

    /* renamed from: b */
    public final View f268243b;

    /* compiled from: ContentCaptureSessionCompat.java */
    /* renamed from: s1.b$a */
    public static class a {
        /* renamed from: a */
        public static Bundle m210080a(ViewStructure viewStructure) {
            return viewStructure.getExtras();
        }
    }

    /* compiled from: ContentCaptureSessionCompat.java */
    /* renamed from: s1.b$b */
    public static class b {
        /* renamed from: a */
        public static AutofillId m210081a(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long j14) {
            return contentCaptureSession.newAutofillId(autofillId, j14);
        }

        /* renamed from: b */
        public static ViewStructure m210082b(ContentCaptureSession contentCaptureSession, View view) {
            return contentCaptureSession.newViewStructure(view);
        }

        /* renamed from: c */
        public static ViewStructure m210083c(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long j14) {
            return contentCaptureSession.newVirtualViewStructure(autofillId, j14);
        }

        /* renamed from: d */
        public static void m210084d(ContentCaptureSession contentCaptureSession, ViewStructure viewStructure) {
            contentCaptureSession.notifyViewAppeared(viewStructure);
        }

        /* renamed from: e */
        public static void m210085e(ContentCaptureSession contentCaptureSession, AutofillId autofillId, CharSequence charSequence) {
            contentCaptureSession.notifyViewTextChanged(autofillId, charSequence);
        }

        /* renamed from: f */
        public static void m210086f(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long[] jArr) {
            contentCaptureSession.notifyViewsDisappeared(autofillId, jArr);
        }
    }

    /* compiled from: ContentCaptureSessionCompat.java */
    /* renamed from: s1.b$c */
    public static class c {
        /* renamed from: a */
        public static void m210087a(ContentCaptureSession contentCaptureSession, List<ViewStructure> list) {
            contentCaptureSession.notifyViewsAppeared(list);
        }
    }

    public C67013b(@NonNull ContentCaptureSession contentCaptureSession, @NonNull View view) {
        this.f268242a = contentCaptureSession;
        this.f268243b = view;
    }

    @NonNull
    /* renamed from: f */
    public static C67013b m210074f(@NonNull ContentCaptureSession contentCaptureSession, @NonNull View view) {
        return new C67013b(contentCaptureSession, view);
    }

    /* renamed from: a */
    public AutofillId m210075a(long j14) {
        ContentCaptureSession contentCaptureSession = (ContentCaptureSession) this.f268242a;
        C67012a c67012aM210088a = C67014c.m210088a(this.f268243b);
        Objects.requireNonNull(c67012aM210088a);
        return b.m210081a(contentCaptureSession, c67012aM210088a.m210073a(), j14);
    }

    /* renamed from: b */
    public C67015d m210076b(@NonNull AutofillId autofillId, long j14) {
        return C67015d.m210094i(b.m210083c((ContentCaptureSession) this.f268242a, autofillId, j14));
    }

    /* renamed from: c */
    public void m210077c(@NonNull AutofillId autofillId, CharSequence charSequence) {
        b.m210085e((ContentCaptureSession) this.f268242a, autofillId, charSequence);
    }

    /* renamed from: d */
    public void m210078d(@NonNull List<ViewStructure> list) {
        if (Build.VERSION.SDK_INT >= 34) {
            c.m210087a((ContentCaptureSession) this.f268242a, list);
            return;
        }
        ViewStructure viewStructureM210082b = b.m210082b((ContentCaptureSession) this.f268242a, this.f268243b);
        a.m210080a(viewStructureM210082b).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
        b.m210084d((ContentCaptureSession) this.f268242a, viewStructureM210082b);
        for (int i14 = 0; i14 < list.size(); i14++) {
            b.m210084d((ContentCaptureSession) this.f268242a, list.get(i14));
        }
        ViewStructure viewStructureM210082b2 = b.m210082b((ContentCaptureSession) this.f268242a, this.f268243b);
        a.m210080a(viewStructureM210082b2).putBoolean("TREAT_AS_VIEW_TREE_APPEARED", true);
        b.m210084d((ContentCaptureSession) this.f268242a, viewStructureM210082b2);
    }

    /* renamed from: e */
    public void m210079e(@NonNull long[] jArr) {
        if (Build.VERSION.SDK_INT >= 34) {
            ContentCaptureSession contentCaptureSession = (ContentCaptureSession) this.f268242a;
            C67012a c67012aM210088a = C67014c.m210088a(this.f268243b);
            Objects.requireNonNull(c67012aM210088a);
            b.m210086f(contentCaptureSession, c67012aM210088a.m210073a(), jArr);
            return;
        }
        ViewStructure viewStructureM210082b = b.m210082b((ContentCaptureSession) this.f268242a, this.f268243b);
        a.m210080a(viewStructureM210082b).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
        b.m210084d((ContentCaptureSession) this.f268242a, viewStructureM210082b);
        ContentCaptureSession contentCaptureSession2 = (ContentCaptureSession) this.f268242a;
        C67012a c67012aM210088a2 = C67014c.m210088a(this.f268243b);
        Objects.requireNonNull(c67012aM210088a2);
        b.m210086f(contentCaptureSession2, c67012aM210088a2.m210073a(), jArr);
        ViewStructure viewStructureM210082b2 = b.m210082b((ContentCaptureSession) this.f268242a, this.f268243b);
        a.m210080a(viewStructureM210082b2).putBoolean("TREAT_AS_VIEW_TREE_APPEARED", true);
        b.m210084d((ContentCaptureSession) this.f268242a, viewStructureM210082b2);
    }
}
