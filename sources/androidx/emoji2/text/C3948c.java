package androidx.emoji2.text;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.annotation.NonNull;
import androidx.collection.C1740b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p370k4.AbstractC38673e;
import p370k4.C38672d;
import p370k4.C38677i;
import p370k4.C38678j;
import p397l3.C42826i;

/* compiled from: EmojiCompat.java */
/* renamed from: androidx.emoji2.text.c */
/* loaded from: classes.dex */
public class C3948c {

    /* renamed from: o */
    public static final Object f21890o = new Object();

    /* renamed from: p */
    public static final Object f21891p = new Object();

    /* renamed from: q */
    public static volatile C3948c f21892q;

    /* renamed from: b */
    @NonNull
    public final Set<f> f21894b;

    /* renamed from: e */
    @NonNull
    public final b f21897e;

    /* renamed from: f */
    @NonNull
    public final h f21898f;

    /* renamed from: g */
    @NonNull
    public final j f21899g;

    /* renamed from: h */
    public final boolean f21900h;

    /* renamed from: i */
    public final boolean f21901i;

    /* renamed from: j */
    public final int[] f21902j;

    /* renamed from: k */
    public final boolean f21903k;

    /* renamed from: l */
    public final int f21904l;

    /* renamed from: m */
    public final int f21905m;

    /* renamed from: n */
    public final e f21906n;

    /* renamed from: a */
    @NonNull
    public final ReadWriteLock f21893a = new ReentrantReadWriteLock();

    /* renamed from: c */
    public volatile int f21895c = 3;

    /* renamed from: d */
    @NonNull
    public final Handler f21896d = new Handler(Looper.getMainLooper());

    /* compiled from: EmojiCompat.java */
    /* renamed from: androidx.emoji2.text.c$a */
    public static final class a extends b {

        /* renamed from: b */
        public volatile C3949d f21907b;

        /* renamed from: c */
        public volatile C3951f f21908c;

        /* compiled from: EmojiCompat.java */
        /* renamed from: androidx.emoji2.text.c$a$a, reason: collision with other inner class name */
        public class C89246a extends i {
            public C89246a() {
            }

            @Override // androidx.emoji2.text.C3948c.i
            /* renamed from: a */
            public void mo17936a(Throwable th4) {
                a.this.f21910a.m17967p(th4);
            }

            @Override // androidx.emoji2.text.C3948c.i
            /* renamed from: b */
            public void mo17937b(@NonNull C3951f c3951f) {
                a.this.m17981f(c3951f);
            }
        }

        public a(C3948c c3948c) {
            super(c3948c);
        }

        @Override // androidx.emoji2.text.C3948c.b
        /* renamed from: a */
        public int mo17976a(@NonNull CharSequence charSequence, int i14) {
            return this.f21907b.m17990b(charSequence, i14);
        }

        @Override // androidx.emoji2.text.C3948c.b
        /* renamed from: b */
        public int mo17977b(@NonNull CharSequence charSequence, int i14) {
            return this.f21907b.m17991c(charSequence, i14);
        }

        @Override // androidx.emoji2.text.C3948c.b
        /* renamed from: c */
        public void mo17978c() {
            try {
                this.f21910a.f21898f.mo17934a(new C89246a());
            } catch (Throwable th4) {
                this.f21910a.m17967p(th4);
            }
        }

        @Override // androidx.emoji2.text.C3948c.b
        /* renamed from: d */
        public CharSequence mo17979d(@NonNull CharSequence charSequence, int i14, int i15, int i16, boolean z14) {
            return this.f21907b.m17994j(charSequence, i14, i15, i16, z14);
        }

        @Override // androidx.emoji2.text.C3948c.b
        /* renamed from: e */
        public void mo17980e(@NonNull EditorInfo editorInfo) {
            editorInfo.extras.putInt("android.support.text.emoji.emojiCompat_metadataVersion", this.f21908c.m18023e());
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", this.f21910a.f21900h);
        }

        /* renamed from: f */
        public void m17981f(@NonNull C3951f c3951f) {
            if (c3951f == null) {
                this.f21910a.m17967p(new IllegalArgumentException("metadataRepo cannot be null"));
                return;
            }
            this.f21908c = c3951f;
            C3951f c3951f2 = this.f21908c;
            j jVar = this.f21910a.f21899g;
            e eVar = this.f21910a.f21906n;
            C3948c c3948c = this.f21910a;
            this.f21907b = new C3949d(c3951f2, jVar, eVar, c3948c.f21901i, c3948c.f21902j, C38672d.m115599a());
            this.f21910a.m17968q();
        }
    }

    /* compiled from: EmojiCompat.java */
    /* renamed from: androidx.emoji2.text.c$b */
    public static class b {

        /* renamed from: a */
        public final C3948c f21910a;

        public b(C3948c c3948c) {
            this.f21910a = c3948c;
        }

        /* renamed from: a */
        public int mo17976a(@NonNull CharSequence charSequence, int i14) {
            throw null;
        }

        /* renamed from: b */
        public int mo17977b(@NonNull CharSequence charSequence, int i14) {
            throw null;
        }

        /* renamed from: c */
        public void mo17978c() {
            throw null;
        }

        /* renamed from: d */
        public CharSequence mo17979d(@NonNull CharSequence charSequence, int i14, int i15, int i16, boolean z14) {
            throw null;
        }

        /* renamed from: e */
        public void mo17980e(@NonNull EditorInfo editorInfo) {
            throw null;
        }
    }

    /* compiled from: EmojiCompat.java */
    /* renamed from: androidx.emoji2.text.c$c */
    public static abstract class c {

        /* renamed from: a */
        @NonNull
        public final h f21911a;

        /* renamed from: b */
        public j f21912b;

        /* renamed from: c */
        public boolean f21913c;

        /* renamed from: d */
        public boolean f21914d;

        /* renamed from: e */
        public int[] f21915e;

        /* renamed from: f */
        public Set<f> f21916f;

        /* renamed from: g */
        public boolean f21917g;

        /* renamed from: h */
        public int f21918h = -16711936;

        /* renamed from: i */
        public int f21919i = 0;

        /* renamed from: j */
        @NonNull
        public e f21920j = new C3947b();

        public c(@NonNull h hVar) {
            C42826i.m135061h(hVar, "metadataLoader cannot be null.");
            this.f21911a = hVar;
        }

        @NonNull
        /* renamed from: a */
        public final h m17982a() {
            return this.f21911a;
        }

        @NonNull
        /* renamed from: b */
        public c m17983b(int i14) {
            this.f21919i = i14;
            return this;
        }
    }

    /* compiled from: EmojiCompat.java */
    /* renamed from: androidx.emoji2.text.c$d */
    public static class d implements j {
        @Override // androidx.emoji2.text.C3948c.j
        @NonNull
        /* renamed from: a */
        public AbstractC38673e mo17984a(@NonNull C38677i c38677i) {
            return new C38678j(c38677i);
        }
    }

    /* compiled from: EmojiCompat.java */
    /* renamed from: androidx.emoji2.text.c$e */
    public interface e {
        /* renamed from: a */
        boolean mo17951a(@NonNull CharSequence charSequence, int i14, int i15, int i16);
    }

    /* compiled from: EmojiCompat.java */
    /* renamed from: androidx.emoji2.text.c$g */
    public static class g implements Runnable {

        /* renamed from: d */
        public final List<f> f21921d;

        /* renamed from: e */
        public final Throwable f21922e;

        /* renamed from: f */
        public final int f21923f;

        public g(@NonNull f fVar, int i14) {
            this(Arrays.asList((f) C42826i.m135061h(fVar, "initCallback cannot be null")), i14, null);
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f21921d.size();
            int i14 = 0;
            if (this.f21923f != 1) {
                while (i14 < size) {
                    this.f21921d.get(i14).mo5576a(this.f21922e);
                    i14++;
                }
            } else {
                while (i14 < size) {
                    this.f21921d.get(i14).mo5577b();
                    i14++;
                }
            }
        }

        public g(@NonNull Collection<f> collection, int i14) {
            this(collection, i14, null);
        }

        public g(@NonNull Collection<f> collection, int i14, Throwable th4) {
            C42826i.m135061h(collection, "initCallbacks cannot be null");
            this.f21921d = new ArrayList(collection);
            this.f21923f = i14;
            this.f21922e = th4;
        }
    }

    /* compiled from: EmojiCompat.java */
    /* renamed from: androidx.emoji2.text.c$h */
    public interface h {
        /* renamed from: a */
        void mo17934a(@NonNull i iVar);
    }

    /* compiled from: EmojiCompat.java */
    /* renamed from: androidx.emoji2.text.c$i */
    public static abstract class i {
        /* renamed from: a */
        public abstract void mo17936a(Throwable th4);

        /* renamed from: b */
        public abstract void mo17937b(@NonNull C3951f c3951f);
    }

    /* compiled from: EmojiCompat.java */
    /* renamed from: androidx.emoji2.text.c$j */
    public interface j {
        @NonNull
        /* renamed from: a */
        AbstractC38673e mo17984a(@NonNull C38677i c38677i);
    }

    public C3948c(@NonNull c cVar) {
        this.f21900h = cVar.f21913c;
        this.f21901i = cVar.f21914d;
        this.f21902j = cVar.f21915e;
        this.f21903k = cVar.f21917g;
        this.f21904l = cVar.f21918h;
        this.f21898f = cVar.f21911a;
        this.f21905m = cVar.f21919i;
        this.f21906n = cVar.f21920j;
        C1740b c1740b = new C1740b();
        this.f21894b = c1740b;
        j jVar = cVar.f21912b;
        this.f21899g = jVar == null ? new d() : jVar;
        Set<f> set = cVar.f21916f;
        if (set != null && !set.isEmpty()) {
            c1740b.addAll(cVar.f21916f);
        }
        this.f21897e = new a(this);
        m17966o();
    }

    @NonNull
    /* renamed from: c */
    public static C3948c m17954c() {
        C3948c c3948c;
        synchronized (f21890o) {
            c3948c = f21892q;
            C42826i.m135062i(c3948c != null, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
        }
        return c3948c;
    }

    /* renamed from: h */
    public static boolean m17955h(@NonNull InputConnection inputConnection, @NonNull Editable editable, int i14, int i15, boolean z14) {
        return C3949d.m17986d(inputConnection, editable, i14, i15, z14);
    }

    /* renamed from: i */
    public static boolean m17956i(@NonNull Editable editable, int i14, @NonNull KeyEvent keyEvent) {
        return C3949d.m17987e(editable, i14, keyEvent);
    }

    @NonNull
    /* renamed from: j */
    public static C3948c m17957j(@NonNull c cVar) {
        C3948c c3948c;
        C3948c c3948c2 = f21892q;
        if (c3948c2 != null) {
            return c3948c2;
        }
        synchronized (f21890o) {
            try {
                c3948c = f21892q;
                if (c3948c == null) {
                    c3948c = new C3948c(cVar);
                    f21892q = c3948c;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return c3948c;
    }

    /* renamed from: k */
    public static boolean m17958k() {
        return f21892q != null;
    }

    /* renamed from: d */
    public int m17959d(@NonNull CharSequence charSequence, int i14) {
        return this.f21897e.mo17976a(charSequence, i14);
    }

    /* renamed from: e */
    public int m17960e() {
        return this.f21904l;
    }

    /* renamed from: f */
    public int m17961f(@NonNull CharSequence charSequence, int i14) {
        return this.f21897e.mo17977b(charSequence, i14);
    }

    /* renamed from: g */
    public int m17962g() {
        this.f21893a.readLock().lock();
        try {
            return this.f21895c;
        } finally {
            this.f21893a.readLock().unlock();
        }
    }

    /* renamed from: l */
    public boolean m17963l() {
        return this.f21903k;
    }

    /* renamed from: m */
    public final boolean m17964m() {
        return m17962g() == 1;
    }

    /* renamed from: n */
    public void m17965n() {
        C42826i.m135062i(this.f21905m == 1, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (m17964m()) {
            return;
        }
        this.f21893a.writeLock().lock();
        try {
            if (this.f21895c == 0) {
                return;
            }
            this.f21895c = 0;
            this.f21893a.writeLock().unlock();
            this.f21897e.mo17978c();
        } finally {
            this.f21893a.writeLock().unlock();
        }
    }

    /* renamed from: o */
    public final void m17966o() {
        this.f21893a.writeLock().lock();
        try {
            if (this.f21905m == 0) {
                this.f21895c = 0;
            }
            this.f21893a.writeLock().unlock();
            if (m17962g() == 0) {
                this.f21897e.mo17978c();
            }
        } catch (Throwable th4) {
            this.f21893a.writeLock().unlock();
            throw th4;
        }
    }

    /* renamed from: p */
    public void m17967p(Throwable th4) {
        ArrayList arrayList = new ArrayList();
        this.f21893a.writeLock().lock();
        try {
            this.f21895c = 2;
            arrayList.addAll(this.f21894b);
            this.f21894b.clear();
            this.f21893a.writeLock().unlock();
            this.f21896d.post(new g(arrayList, this.f21895c, th4));
        } catch (Throwable th5) {
            this.f21893a.writeLock().unlock();
            throw th5;
        }
    }

    /* renamed from: q */
    public void m17968q() {
        ArrayList arrayList = new ArrayList();
        this.f21893a.writeLock().lock();
        try {
            this.f21895c = 1;
            arrayList.addAll(this.f21894b);
            this.f21894b.clear();
            this.f21893a.writeLock().unlock();
            this.f21896d.post(new g(arrayList, this.f21895c));
        } catch (Throwable th4) {
            this.f21893a.writeLock().unlock();
            throw th4;
        }
    }

    /* renamed from: r */
    public CharSequence m17969r(CharSequence charSequence) {
        return m17970s(charSequence, 0, charSequence == null ? 0 : charSequence.length());
    }

    /* renamed from: s */
    public CharSequence m17970s(CharSequence charSequence, int i14, int i15) {
        return m17971t(charSequence, i14, i15, Integer.MAX_VALUE);
    }

    /* renamed from: t */
    public CharSequence m17971t(CharSequence charSequence, int i14, int i15, int i16) {
        return m17972u(charSequence, i14, i15, i16, 0);
    }

    /* renamed from: u */
    public CharSequence m17972u(CharSequence charSequence, int i14, int i15, int i16, int i17) {
        boolean z14;
        C42826i.m135062i(m17964m(), "Not initialized yet");
        C42826i.m135058e(i14, "start cannot be negative");
        C42826i.m135058e(i15, "end cannot be negative");
        C42826i.m135058e(i16, "maxEmojiCount cannot be negative");
        C42826i.m135055b(i14 <= i15, "start should be <= than end");
        if (charSequence == null) {
            return null;
        }
        C42826i.m135055b(i14 <= charSequence.length(), "start should be < than charSequence length");
        C42826i.m135055b(i15 <= charSequence.length(), "end should be < than charSequence length");
        if (charSequence.length() == 0 || i14 == i15) {
            return charSequence;
        }
        if (i17 != 1) {
            z14 = i17 != 2 ? this.f21900h : false;
        } else {
            z14 = true;
        }
        return this.f21897e.mo17979d(charSequence, i14, i15, i16, z14);
    }

    /* renamed from: v */
    public void m17973v(@NonNull f fVar) {
        C42826i.m135061h(fVar, "initCallback cannot be null");
        this.f21893a.writeLock().lock();
        try {
            if (this.f21895c == 1 || this.f21895c == 2) {
                this.f21896d.post(new g(fVar, this.f21895c));
            } else {
                this.f21894b.add(fVar);
            }
            this.f21893a.writeLock().unlock();
        } catch (Throwable th4) {
            this.f21893a.writeLock().unlock();
            throw th4;
        }
    }

    /* renamed from: w */
    public void m17974w(@NonNull f fVar) {
        C42826i.m135061h(fVar, "initCallback cannot be null");
        this.f21893a.writeLock().lock();
        try {
            this.f21894b.remove(fVar);
        } finally {
            this.f21893a.writeLock().unlock();
        }
    }

    /* renamed from: x */
    public void m17975x(@NonNull EditorInfo editorInfo) {
        if (!m17964m() || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        this.f21897e.mo17980e(editorInfo);
    }

    /* compiled from: EmojiCompat.java */
    /* renamed from: androidx.emoji2.text.c$f */
    public static abstract class f {
        /* renamed from: b */
        public void mo5577b() {
        }

        /* renamed from: a */
        public void mo5576a(Throwable th4) {
        }
    }
}
