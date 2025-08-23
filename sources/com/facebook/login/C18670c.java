package com.facebook.login;

import android.content.ComponentName;
import android.net.Uri;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p499p.AbstractServiceConnectionC59134e;
import p499p.C59132c;
import p499p.C59135f;

/* compiled from: CustomTabPrefetchHelper.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lcom/facebook/login/c;", "Lp/e;", "<init>", "()V", "Landroid/content/ComponentName;", "name", "Lp/c;", "newClient", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/ComponentName;Lp/c;)V", "componentName", "onServiceDisconnected", "(Landroid/content/ComponentName;)V", "e", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: com.facebook.login.c */
/* loaded from: classes9.dex */
public final class C18670c extends AbstractServiceConnectionC59134e {

    /* renamed from: f */
    public static C59132c f60786f;

    /* renamed from: g */
    public static C59135f f60787g;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: h */
    @NotNull
    public static final ReentrantLock f60788h = new ReentrantLock();

    /* compiled from: CustomTabPrefetchHelper.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0003R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/facebook/login/c$a;", "", "<init>", "()V", "Landroid/net/Uri;", "url", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/net/Uri;)V", "Lp/f;", "b", "()Lp/f;", "d", "Lp/c;", "client", "Lp/c;", "Ljava/util/concurrent/locks/ReentrantLock;", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "session", "Lp/f;", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.login.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        /* renamed from: b */
        public final C59135f m49211b() {
            C18670c.f60788h.lock();
            C59135f c59135f = C18670c.f60787g;
            C18670c.f60787g = null;
            C18670c.f60788h.unlock();
            return c59135f;
        }

        @JvmStatic
        /* renamed from: c */
        public final void m49212c(@NotNull Uri url) {
            Intrinsics.checkNotNullParameter(url, "url");
            m49213d();
            C18670c.f60788h.lock();
            C59135f c59135f = C18670c.f60787g;
            if (c59135f != null) {
                c59135f.m185055f(url, null, null);
            }
            C18670c.f60788h.unlock();
        }

        /* renamed from: d */
        public final void m49213d() {
            C59132c c59132c;
            C18670c.f60788h.lock();
            if (C18670c.f60787g == null && (c59132c = C18670c.f60786f) != null) {
                C18670c.f60787g = c59132c.m185037d(null);
            }
            C18670c.f60788h.unlock();
        }

        public Companion() {
        }
    }

    @Override // p499p.AbstractServiceConnectionC59134e
    /* renamed from: a */
    public void mo49209a(@NotNull ComponentName name, @NotNull C59132c newClient) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(newClient, "newClient");
        newClient.m185039f(0L);
        f60786f = newClient;
        INSTANCE.m49213d();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(@NotNull ComponentName componentName) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
    }
}
