package androidx.emoji2.text;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.emoji2.text.C3948c;
import androidx.startup.C4770a;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4096h;
import androidx.view.InterfaceC4149x;
import androidx.view.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;
import p039b8.InterfaceC6142a;
import p308i3.C33558p;
import p370k4.C38670b;

/* loaded from: classes.dex */
public class EmojiCompatInitializer implements InterfaceC6142a<Boolean> {

    /* renamed from: androidx.emoji2.text.EmojiCompatInitializer$a */
    public class C3942a implements InterfaceC4096h {

        /* renamed from: d */
        public final /* synthetic */ AbstractC4126q f21881d;

        public C3942a(AbstractC4126q abstractC4126q) {
            this.f21881d = abstractC4126q;
        }

        @Override // androidx.view.InterfaceC4096h
        public void onResume(@NonNull InterfaceC4149x interfaceC4149x) {
            EmojiCompatInitializer.this.m17932c();
            this.f21881d.mo18746d(this);
        }
    }

    /* renamed from: androidx.emoji2.text.EmojiCompatInitializer$b */
    public static class C3943b extends C3948c.c {
        public C3943b(Context context) {
            super(new C3944c(context));
            m17983b(1);
        }
    }

    /* renamed from: androidx.emoji2.text.EmojiCompatInitializer$c */
    public static class C3944c implements C3948c.h {

        /* renamed from: a */
        public final Context f21883a;

        /* renamed from: androidx.emoji2.text.EmojiCompatInitializer$c$a */
        public class a extends C3948c.i {

            /* renamed from: a */
            public final /* synthetic */ C3948c.i f21884a;

            /* renamed from: b */
            public final /* synthetic */ ThreadPoolExecutor f21885b;

            public a(C3948c.i iVar, ThreadPoolExecutor threadPoolExecutor) {
                this.f21884a = iVar;
                this.f21885b = threadPoolExecutor;
            }

            @Override // androidx.emoji2.text.C3948c.i
            /* renamed from: a */
            public void mo17936a(Throwable th4) {
                try {
                    this.f21884a.mo17936a(th4);
                } finally {
                    this.f21885b.shutdown();
                }
            }

            @Override // androidx.emoji2.text.C3948c.i
            /* renamed from: b */
            public void mo17937b(@NonNull C3951f c3951f) {
                try {
                    this.f21884a.mo17937b(c3951f);
                } finally {
                    this.f21885b.shutdown();
                }
            }
        }

        public C3944c(Context context) {
            this.f21883a = context.getApplicationContext();
        }

        @Override // androidx.emoji2.text.C3948c.h
        /* renamed from: a */
        public void mo17934a(@NonNull final C3948c.i iVar) {
            final ThreadPoolExecutor threadPoolExecutorM115596b = C38670b.m115596b("EmojiCompatInitializer");
            threadPoolExecutorM115596b.execute(new Runnable() { // from class: k4.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f149569d.m17935c(iVar, threadPoolExecutorM115596b);
                }
            });
        }

        /* renamed from: c */
        public void m17935c(@NonNull C3948c.i iVar, @NonNull ThreadPoolExecutor threadPoolExecutor) {
            try {
                C3950e c3950eM17938a = C3946a.m17938a(this.f21883a);
                if (c3950eM17938a == null) {
                    throw new RuntimeException("EmojiCompat font provider not available on this device.");
                }
                c3950eM17938a.m18010c(threadPoolExecutor);
                c3950eM17938a.m17982a().mo17934a(new a(iVar, threadPoolExecutor));
            } catch (Throwable th4) {
                iVar.mo17936a(th4);
                threadPoolExecutor.shutdown();
            }
        }
    }

    /* renamed from: androidx.emoji2.text.EmojiCompatInitializer$d */
    public static class RunnableC3945d implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                C33558p.m99682a("EmojiCompat.EmojiCompatInitializer.run");
                if (C3948c.m17958k()) {
                    C3948c.m17954c().m17965n();
                }
            } finally {
                C33558p.m99683b();
            }
        }
    }

    @Override // p039b8.InterfaceC6142a
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Boolean create(@NonNull Context context) {
        C3948c.m17957j(new C3943b(context));
        m17931b(context);
        return Boolean.TRUE;
    }

    /* renamed from: b */
    public void m17931b(@NonNull Context context) {
        AbstractC4126q lifecycle = ((InterfaceC4149x) C4770a.m22840e(context).m22845f(ProcessLifecycleInitializer.class)).getLifecycle();
        lifecycle.mo18743a(new C3942a(lifecycle));
    }

    /* renamed from: c */
    public void m17932c() {
        C38670b.m115597c().postDelayed(new RunnableC3945d(), 500L);
    }

    @Override // p039b8.InterfaceC6142a
    @NonNull
    public List<Class<? extends InterfaceC6142a<?>>> dependencies() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }
}
