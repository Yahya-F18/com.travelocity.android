package androidx.emoji2.text;

import android.graphics.Typeface;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import java.io.IOException;
import java.nio.ByteBuffer;
import p308i3.C33558p;
import p370k4.C38675g;
import p370k4.C38677i;
import p397l3.C42826i;
import p398l4.C42952b;

/* compiled from: MetadataRepo.java */
/* renamed from: androidx.emoji2.text.f */
/* loaded from: classes.dex */
public final class C3951f {

    /* renamed from: a */
    @NonNull
    public final C42952b f21954a;

    /* renamed from: b */
    @NonNull
    public final char[] f21955b;

    /* renamed from: c */
    @NonNull
    public final a f21956c = new a(1024);

    /* renamed from: d */
    @NonNull
    public final Typeface f21957d;

    /* compiled from: MetadataRepo.java */
    /* renamed from: androidx.emoji2.text.f$a */
    public static class a {

        /* renamed from: a */
        public final SparseArray<a> f21958a;

        /* renamed from: b */
        public C38677i f21959b;

        public a() {
            this(1);
        }

        /* renamed from: a */
        public a m18027a(int i14) {
            SparseArray<a> sparseArray = this.f21958a;
            if (sparseArray == null) {
                return null;
            }
            return sparseArray.get(i14);
        }

        /* renamed from: b */
        public final C38677i m18028b() {
            return this.f21959b;
        }

        /* renamed from: c */
        public void m18029c(@NonNull C38677i c38677i, int i14, int i15) {
            a aVarM18027a = m18027a(c38677i.m115625b(i14));
            if (aVarM18027a == null) {
                aVarM18027a = new a();
                this.f21958a.put(c38677i.m115625b(i14), aVarM18027a);
            }
            if (i15 > i14) {
                aVarM18027a.m18029c(c38677i, i14 + 1, i15);
            } else {
                aVarM18027a.f21959b = c38677i;
            }
        }

        public a(int i14) {
            this.f21958a = new SparseArray<>(i14);
        }
    }

    public C3951f(@NonNull Typeface typeface, @NonNull C42952b c42952b) {
        this.f21957d = typeface;
        this.f21954a = c42952b;
        this.f21955b = new char[c42952b.m135507k() * 2];
        m18020a(c42952b);
    }

    @NonNull
    /* renamed from: b */
    public static C3951f m18019b(@NonNull Typeface typeface, @NonNull ByteBuffer byteBuffer) throws IOException {
        try {
            C33558p.m99682a("EmojiCompat.MetadataRepo.create");
            return new C3951f(typeface, C38675g.m115605b(byteBuffer));
        } finally {
            C33558p.m99683b();
        }
    }

    /* renamed from: a */
    public final void m18020a(C42952b c42952b) {
        int iM135507k = c42952b.m135507k();
        for (int i14 = 0; i14 < iM135507k; i14++) {
            C38677i c38677i = new C38677i(this, i14);
            Character.toChars(c38677i.m115629f(), this.f21955b, i14 * 2);
            m18026h(c38677i);
        }
    }

    @NonNull
    /* renamed from: c */
    public char[] m18021c() {
        return this.f21955b;
    }

    @NonNull
    /* renamed from: d */
    public C42952b m18022d() {
        return this.f21954a;
    }

    /* renamed from: e */
    public int m18023e() {
        return this.f21954a.m135508l();
    }

    @NonNull
    /* renamed from: f */
    public a m18024f() {
        return this.f21956c;
    }

    @NonNull
    /* renamed from: g */
    public Typeface m18025g() {
        return this.f21957d;
    }

    /* renamed from: h */
    public void m18026h(@NonNull C38677i c38677i) {
        C42826i.m135061h(c38677i, "emoji metadata cannot be null");
        C42826i.m135055b(c38677i.m115626c() > 0, "invalid metadata codepoint length");
        this.f21956c.m18029c(c38677i, 0, c38677i.m115626c() - 1);
    }
}
