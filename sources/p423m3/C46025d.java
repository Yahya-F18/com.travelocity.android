package p423m3;

import android.content.ClipData;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.ContentInfo;
import androidx.annotation.NonNull;
import java.util.Objects;
import p397l3.C42826i;

/* compiled from: ContentInfoCompat.java */
/* renamed from: m3.d */
/* loaded from: classes.dex */
public final class C46025d {

    /* renamed from: a */
    @NonNull
    public final f f184960a;

    /* compiled from: ContentInfoCompat.java */
    /* renamed from: m3.d$a */
    public static final class a {

        /* renamed from: a */
        @NonNull
        public final c f184961a;

        public a(@NonNull ClipData clipData, int i14) {
            if (Build.VERSION.SDK_INT >= 31) {
                this.f184961a = new b(clipData, i14);
            } else {
                this.f184961a = new d(clipData, i14);
            }
        }

        @NonNull
        /* renamed from: a */
        public C46025d m145157a() {
            return this.f184961a.build();
        }

        @NonNull
        /* renamed from: b */
        public a m145158b(Bundle bundle) {
            this.f184961a.setExtras(bundle);
            return this;
        }

        @NonNull
        /* renamed from: c */
        public a m145159c(int i14) {
            this.f184961a.mo145162b(i14);
            return this;
        }

        @NonNull
        /* renamed from: d */
        public a m145160d(Uri uri) {
            this.f184961a.mo145161a(uri);
            return this;
        }
    }

    /* compiled from: ContentInfoCompat.java */
    /* renamed from: m3.d$b */
    public static final class b implements c {

        /* renamed from: a */
        @NonNull
        public final ContentInfo.Builder f184962a;

        public b(@NonNull ClipData clipData, int i14) {
            this.f184962a = C46045i.m145292a(clipData, i14);
        }

        @Override // p423m3.C46025d.c
        /* renamed from: a */
        public void mo145161a(Uri uri) {
            this.f184962a.setLinkUri(uri);
        }

        @Override // p423m3.C46025d.c
        /* renamed from: b */
        public void mo145162b(int i14) {
            this.f184962a.setFlags(i14);
        }

        @Override // p423m3.C46025d.c
        @NonNull
        public C46025d build() {
            return new C46025d(new e(this.f184962a.build()));
        }

        @Override // p423m3.C46025d.c
        public void setExtras(Bundle bundle) {
            this.f184962a.setExtras(bundle);
        }
    }

    /* compiled from: ContentInfoCompat.java */
    /* renamed from: m3.d$c */
    public interface c {
        /* renamed from: a */
        void mo145161a(Uri uri);

        /* renamed from: b */
        void mo145162b(int i14);

        @NonNull
        C46025d build();

        void setExtras(Bundle bundle);
    }

    /* compiled from: ContentInfoCompat.java */
    /* renamed from: m3.d$d */
    public static final class d implements c {

        /* renamed from: a */
        @NonNull
        public ClipData f184963a;

        /* renamed from: b */
        public int f184964b;

        /* renamed from: c */
        public int f184965c;

        /* renamed from: d */
        public Uri f184966d;

        /* renamed from: e */
        public Bundle f184967e;

        public d(@NonNull ClipData clipData, int i14) {
            this.f184963a = clipData;
            this.f184964b = i14;
        }

        @Override // p423m3.C46025d.c
        /* renamed from: a */
        public void mo145161a(Uri uri) {
            this.f184966d = uri;
        }

        @Override // p423m3.C46025d.c
        /* renamed from: b */
        public void mo145162b(int i14) {
            this.f184965c = i14;
        }

        @Override // p423m3.C46025d.c
        @NonNull
        public C46025d build() {
            return new C46025d(new g(this));
        }

        @Override // p423m3.C46025d.c
        public void setExtras(Bundle bundle) {
            this.f184967e = bundle;
        }
    }

    /* compiled from: ContentInfoCompat.java */
    /* renamed from: m3.d$e */
    public static final class e implements f {

        /* renamed from: a */
        @NonNull
        public final ContentInfo f184968a;

        public e(@NonNull ContentInfo contentInfo) {
            this.f184968a = C46021c.m144954a(C42826i.m135060g(contentInfo));
        }

        @Override // p423m3.C46025d.f
        @NonNull
        /* renamed from: a */
        public ClipData mo145163a() {
            return this.f184968a.getClip();
        }

        @Override // p423m3.C46025d.f
        @NonNull
        /* renamed from: b */
        public ContentInfo mo145164b() {
            return this.f184968a;
        }

        @Override // p423m3.C46025d.f
        /* renamed from: c */
        public int mo145165c() {
            return this.f184968a.getFlags();
        }

        @Override // p423m3.C46025d.f
        /* renamed from: i */
        public int mo145166i() {
            return this.f184968a.getSource();
        }

        @NonNull
        public String toString() {
            return "ContentInfoCompat{" + this.f184968a + "}";
        }
    }

    /* compiled from: ContentInfoCompat.java */
    /* renamed from: m3.d$f */
    public interface f {
        @NonNull
        /* renamed from: a */
        ClipData mo145163a();

        /* renamed from: b */
        ContentInfo mo145164b();

        /* renamed from: c */
        int mo145165c();

        /* renamed from: i */
        int mo145166i();
    }

    /* compiled from: ContentInfoCompat.java */
    /* renamed from: m3.d$g */
    public static final class g implements f {

        /* renamed from: a */
        @NonNull
        public final ClipData f184969a;

        /* renamed from: b */
        public final int f184970b;

        /* renamed from: c */
        public final int f184971c;

        /* renamed from: d */
        public final Uri f184972d;

        /* renamed from: e */
        public final Bundle f184973e;

        public g(d dVar) {
            this.f184969a = (ClipData) C42826i.m135060g(dVar.f184963a);
            this.f184970b = C42826i.m135056c(dVar.f184964b, 0, 5, "source");
            this.f184971c = C42826i.m135059f(dVar.f184965c, 1);
            this.f184972d = dVar.f184966d;
            this.f184973e = dVar.f184967e;
        }

        @Override // p423m3.C46025d.f
        @NonNull
        /* renamed from: a */
        public ClipData mo145163a() {
            return this.f184969a;
        }

        @Override // p423m3.C46025d.f
        /* renamed from: b */
        public ContentInfo mo145164b() {
            return null;
        }

        @Override // p423m3.C46025d.f
        /* renamed from: c */
        public int mo145165c() {
            return this.f184971c;
        }

        @Override // p423m3.C46025d.f
        /* renamed from: i */
        public int mo145166i() {
            return this.f184970b;
        }

        @NonNull
        public String toString() {
            String str;
            StringBuilder sb4 = new StringBuilder();
            sb4.append("ContentInfoCompat{clip=");
            sb4.append(this.f184969a.getDescription());
            sb4.append(", source=");
            sb4.append(C46025d.m145151e(this.f184970b));
            sb4.append(", flags=");
            sb4.append(C46025d.m145150a(this.f184971c));
            if (this.f184972d == null) {
                str = "";
            } else {
                str = ", hasLinkUri(" + this.f184972d.toString().length() + ")";
            }
            sb4.append(str);
            sb4.append(this.f184973e != null ? ", hasExtras" : "");
            sb4.append("}");
            return sb4.toString();
        }
    }

    public C46025d(@NonNull f fVar) {
        this.f184960a = fVar;
    }

    @NonNull
    /* renamed from: a */
    public static String m145150a(int i14) {
        return (i14 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i14);
    }

    @NonNull
    /* renamed from: e */
    public static String m145151e(int i14) {
        return i14 != 0 ? i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 4 ? i14 != 5 ? String.valueOf(i14) : "SOURCE_PROCESS_TEXT" : "SOURCE_AUTOFILL" : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP";
    }

    @NonNull
    /* renamed from: g */
    public static C46025d m145152g(@NonNull ContentInfo contentInfo) {
        return new C46025d(new e(contentInfo));
    }

    @NonNull
    /* renamed from: b */
    public ClipData m145153b() {
        return this.f184960a.mo145163a();
    }

    /* renamed from: c */
    public int m145154c() {
        return this.f184960a.mo145165c();
    }

    /* renamed from: d */
    public int m145155d() {
        return this.f184960a.mo145166i();
    }

    @NonNull
    /* renamed from: f */
    public ContentInfo m145156f() {
        ContentInfo contentInfoMo145164b = this.f184960a.mo145164b();
        Objects.requireNonNull(contentInfoMo145164b);
        return C46021c.m144954a(contentInfoMo145164b);
    }

    @NonNull
    public String toString() {
        return this.f184960a.toString();
    }
}
