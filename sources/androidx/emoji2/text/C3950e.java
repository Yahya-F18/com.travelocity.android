package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.emoji2.text.C3948c;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;
import p052c3.C7448i;
import p308i3.C33558p;
import p334j3.C36086e;
import p334j3.C36088g;
import p370k4.C38670b;
import p397l3.C42826i;

/* compiled from: FontRequestEmojiCompatConfig.java */
/* renamed from: androidx.emoji2.text.e */
/* loaded from: classes.dex */
public class C3950e extends C3948c.c {

    /* renamed from: k */
    public static final a f21943k = new a();

    /* compiled from: FontRequestEmojiCompatConfig.java */
    /* renamed from: androidx.emoji2.text.e$a */
    public static class a {
        /* renamed from: a */
        public Typeface m18011a(@NonNull Context context, @NonNull C36088g.b bVar) throws PackageManager.NameNotFoundException {
            return C36088g.m107987a(context, null, new C36088g.b[]{bVar});
        }

        @NonNull
        /* renamed from: b */
        public C36088g.a m18012b(@NonNull Context context, @NonNull C36086e c36086e) throws PackageManager.NameNotFoundException {
            return C36088g.m107988b(context, null, c36086e);
        }

        /* renamed from: c */
        public void m18013c(@NonNull Context context, @NonNull ContentObserver contentObserver) {
            context.getContentResolver().unregisterContentObserver(contentObserver);
        }
    }

    /* compiled from: FontRequestEmojiCompatConfig.java */
    /* renamed from: androidx.emoji2.text.e$b */
    public static class b implements C3948c.h {

        /* renamed from: a */
        @NonNull
        public final Context f21944a;

        /* renamed from: b */
        @NonNull
        public final C36086e f21945b;

        /* renamed from: c */
        @NonNull
        public final a f21946c;

        /* renamed from: d */
        @NonNull
        public final Object f21947d = new Object();

        /* renamed from: e */
        public Handler f21948e;

        /* renamed from: f */
        public Executor f21949f;

        /* renamed from: g */
        public ThreadPoolExecutor f21950g;

        /* renamed from: h */
        public C3948c.i f21951h;

        /* renamed from: i */
        public ContentObserver f21952i;

        /* renamed from: j */
        public Runnable f21953j;

        public b(@NonNull Context context, @NonNull C36086e c36086e, @NonNull a aVar) {
            C42826i.m135061h(context, "Context cannot be null");
            C42826i.m135061h(c36086e, "FontRequest cannot be null");
            this.f21944a = context.getApplicationContext();
            this.f21945b = c36086e;
            this.f21946c = aVar;
        }

        @Override // androidx.emoji2.text.C3948c.h
        /* renamed from: a */
        public void mo17934a(@NonNull C3948c.i iVar) {
            C42826i.m135061h(iVar, "LoaderCallback cannot be null");
            synchronized (this.f21947d) {
                this.f21951h = iVar;
            }
            m18016d();
        }

        /* renamed from: b */
        public final void m18014b() {
            synchronized (this.f21947d) {
                try {
                    this.f21951h = null;
                    ContentObserver contentObserver = this.f21952i;
                    if (contentObserver != null) {
                        this.f21946c.m18013c(this.f21944a, contentObserver);
                        this.f21952i = null;
                    }
                    Handler handler = this.f21948e;
                    if (handler != null) {
                        handler.removeCallbacks(this.f21953j);
                    }
                    this.f21948e = null;
                    ThreadPoolExecutor threadPoolExecutor = this.f21950g;
                    if (threadPoolExecutor != null) {
                        threadPoolExecutor.shutdown();
                    }
                    this.f21949f = null;
                    this.f21950g = null;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }

        /* renamed from: c */
        public void m18015c() {
            synchronized (this.f21947d) {
                try {
                    if (this.f21951h == null) {
                        return;
                    }
                    try {
                        C36088g.b bVarM18017e = m18017e();
                        int iM107994b = bVarM18017e.m107994b();
                        if (iM107994b == 2) {
                            synchronized (this.f21947d) {
                            }
                        }
                        if (iM107994b != 0) {
                            throw new RuntimeException("fetchFonts result is not OK. (" + iM107994b + ")");
                        }
                        try {
                            C33558p.m99682a("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                            Typeface typefaceM18011a = this.f21946c.m18011a(this.f21944a, bVarM18017e);
                            ByteBuffer byteBufferM31321a = C7448i.m31321a(this.f21944a, null, bVarM18017e.m107996d());
                            if (byteBufferM31321a == null || typefaceM18011a == null) {
                                throw new RuntimeException("Unable to open file.");
                            }
                            C3951f c3951fM18019b = C3951f.m18019b(typefaceM18011a, byteBufferM31321a);
                            C33558p.m99683b();
                            synchronized (this.f21947d) {
                                try {
                                    C3948c.i iVar = this.f21951h;
                                    if (iVar != null) {
                                        iVar.mo17937b(c3951fM18019b);
                                    }
                                } finally {
                                }
                            }
                            m18014b();
                        } catch (Throwable th4) {
                            C33558p.m99683b();
                            throw th4;
                        }
                    } catch (Throwable th5) {
                        synchronized (this.f21947d) {
                            try {
                                C3948c.i iVar2 = this.f21951h;
                                if (iVar2 != null) {
                                    iVar2.mo17936a(th5);
                                }
                                m18014b();
                            } finally {
                            }
                        }
                    }
                } finally {
                }
            }
        }

        /* renamed from: d */
        public void m18016d() {
            synchronized (this.f21947d) {
                try {
                    if (this.f21951h == null) {
                        return;
                    }
                    if (this.f21949f == null) {
                        ThreadPoolExecutor threadPoolExecutorM115596b = C38670b.m115596b("emojiCompat");
                        this.f21950g = threadPoolExecutorM115596b;
                        this.f21949f = threadPoolExecutorM115596b;
                    }
                    this.f21949f.execute(new Runnable() { // from class: k4.f
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f149577d.m18015c();
                        }
                    });
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }

        /* renamed from: e */
        public final C36088g.b m18017e() {
            try {
                C36088g.a aVarM18012b = this.f21946c.m18012b(this.f21944a, this.f21945b);
                if (aVarM18012b.m107992c() == 0) {
                    C36088g.b[] bVarArrM107991b = aVarM18012b.m107991b();
                    if (bVarArrM107991b == null || bVarArrM107991b.length == 0) {
                        throw new RuntimeException("fetchFonts failed (empty result)");
                    }
                    return bVarArrM107991b[0];
                }
                throw new RuntimeException("fetchFonts failed (" + aVarM18012b.m107992c() + ")");
            } catch (PackageManager.NameNotFoundException e14) {
                throw new RuntimeException("provider not found", e14);
            }
        }

        /* renamed from: f */
        public void m18018f(@NonNull Executor executor) {
            synchronized (this.f21947d) {
                this.f21949f = executor;
            }
        }
    }

    public C3950e(@NonNull Context context, @NonNull C36086e c36086e) {
        super(new b(context, c36086e, f21943k));
    }

    @NonNull
    /* renamed from: c */
    public C3950e m18010c(@NonNull Executor executor) {
        ((b) m17982a()).m18018f(executor);
        return this;
    }
}
