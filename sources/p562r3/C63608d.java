package p562r3;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;
import androidx.annotation.NonNull;

/* compiled from: InputContentInfoCompat.java */
/* renamed from: r3.d */
/* loaded from: classes.dex */
public final class C63608d {

    /* renamed from: a */
    public final b f253796a;

    /* compiled from: InputContentInfoCompat.java */
    /* renamed from: r3.d$a */
    public static final class a implements b {

        /* renamed from: a */
        @NonNull
        public final InputContentInfo f253797a;

        public a(@NonNull Object obj) {
            this.f253797a = (InputContentInfo) obj;
        }

        @Override // p562r3.C63608d.b
        @NonNull
        /* renamed from: a */
        public Object mo198061a() {
            return this.f253797a;
        }

        @Override // p562r3.C63608d.b
        @NonNull
        /* renamed from: b */
        public Uri mo198062b() {
            return this.f253797a.getContentUri();
        }

        @Override // p562r3.C63608d.b
        /* renamed from: c */
        public Uri mo198063c() {
            return this.f253797a.getLinkUri();
        }

        @Override // p562r3.C63608d.b
        @NonNull
        public ClipDescription getDescription() {
            return this.f253797a.getDescription();
        }

        @Override // p562r3.C63608d.b
        public void requestPermission() {
            this.f253797a.requestPermission();
        }
    }

    /* compiled from: InputContentInfoCompat.java */
    /* renamed from: r3.d$b */
    public interface b {
        /* renamed from: a */
        Object mo198061a();

        @NonNull
        /* renamed from: b */
        Uri mo198062b();

        /* renamed from: c */
        Uri mo198063c();

        @NonNull
        ClipDescription getDescription();

        void requestPermission();
    }

    public C63608d(@NonNull b bVar) {
        this.f253796a = bVar;
    }

    /* renamed from: f */
    public static C63608d m198055f(Object obj) {
        if (obj == null) {
            return null;
        }
        return new C63608d(new a(obj));
    }

    @NonNull
    /* renamed from: a */
    public Uri m198056a() {
        return this.f253796a.mo198062b();
    }

    @NonNull
    /* renamed from: b */
    public ClipDescription m198057b() {
        return this.f253796a.getDescription();
    }

    /* renamed from: c */
    public Uri m198058c() {
        return this.f253796a.mo198063c();
    }

    /* renamed from: d */
    public void m198059d() {
        this.f253796a.requestPermission();
    }

    /* renamed from: e */
    public Object m198060e() {
        return this.f253796a.mo198061a();
    }
}
