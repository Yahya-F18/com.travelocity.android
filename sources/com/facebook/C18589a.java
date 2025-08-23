package com.facebook;

import android.content.SharedPreferences;
import android.os.Bundle;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import ti3.C72602a;

/* compiled from: AccessTokenCache.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 \u001c2\u00020\u0001:\u0002\u0010\u0016B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\t\b\u0016¢\u0006\u0004\b\u0006\u0010\bJ\u000f\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\bJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u00188CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001f\u001a\u0004\u0018\u00010\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u000bR\u0016\u0010 \u001a\u0004\u0018\u00010\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000b¨\u0006!"}, m122960d2 = {"Lcom/facebook/a;", "", "Landroid/content/SharedPreferences;", "sharedPreferences", "Lcom/facebook/a$b;", "tokenCachingStrategyFactory", "<init>", "(Landroid/content/SharedPreferences;Lcom/facebook/a$b;)V", "()V", "Lcom/facebook/AccessToken;", PhoneLaunchActivity.TAG, "()Lcom/facebook/AccessToken;", "accessToken", "", "g", "(Lcom/facebook/AccessToken;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "", "e", "()Z", "h", "Landroid/content/SharedPreferences;", "b", "Lcom/facebook/a$b;", "Lcom/facebook/d0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lcom/facebook/d0;", "tokenCachingStrategyField", "d", "()Lcom/facebook/d0;", "tokenCachingStrategy", "cachedAccessToken", "legacyAccessToken", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: com.facebook.a */
/* loaded from: classes7.dex */
public final class C18589a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final SharedPreferences sharedPreferences;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final b tokenCachingStrategyFactory;

    /* renamed from: c, reason: from kotlin metadata */
    public C18601d0 tokenCachingStrategyField;

    /* compiled from: AccessTokenCache.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/facebook/a$b;", "", "<init>", "()V", "Lcom/facebook/d0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/facebook/d0;", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.a$b */
    public static final class b {
        @NotNull
        /* renamed from: a */
        public final C18601d0 m48818a() {
            return new C18601d0(C18749v.m49442l(), null, 2, null);
        }
    }

    public C18589a(@NotNull SharedPreferences sharedPreferences, @NotNull b tokenCachingStrategyFactory) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(tokenCachingStrategyFactory, "tokenCachingStrategyFactory");
        this.sharedPreferences = sharedPreferences;
        this.tokenCachingStrategyFactory = tokenCachingStrategyFactory;
    }

    /* renamed from: a */
    public final void m48810a() {
        this.sharedPreferences.edit().remove("com.facebook.AccessTokenManager.CachedAccessToken").apply();
        if (m48817h()) {
            m48813d().m48855a();
        }
    }

    /* renamed from: b */
    public final AccessToken m48811b() {
        String string = this.sharedPreferences.getString("com.facebook.AccessTokenManager.CachedAccessToken", null);
        if (string == null) {
            return null;
        }
        try {
            return AccessToken.INSTANCE.m48647b(new JSONObject(string));
        } catch (JSONException unused) {
            return null;
        }
    }

    /* renamed from: c */
    public final AccessToken m48812c() {
        Bundle bundleM48857c = m48813d().m48857c();
        if (bundleM48857c == null || !C18601d0.INSTANCE.m48864g(bundleM48857c)) {
            return null;
        }
        return AccessToken.INSTANCE.m48648c(bundleM48857c);
    }

    /* renamed from: d */
    public final C18601d0 m48813d() {
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            if (this.tokenCachingStrategyField == null) {
                synchronized (this) {
                    try {
                        if (this.tokenCachingStrategyField == null) {
                            this.tokenCachingStrategyField = this.tokenCachingStrategyFactory.m48818a();
                        }
                        Unit unit = Unit.f159932a;
                    } finally {
                    }
                }
            }
            C18601d0 c18601d0 = this.tokenCachingStrategyField;
            if (c18601d0 != null) {
                return c18601d0;
            }
            throw new IllegalStateException("Required value was null.");
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return null;
        }
    }

    /* renamed from: e */
    public final boolean m48814e() {
        return this.sharedPreferences.contains("com.facebook.AccessTokenManager.CachedAccessToken");
    }

    /* renamed from: f */
    public final AccessToken m48815f() {
        if (m48814e()) {
            return m48811b();
        }
        if (!m48817h()) {
            return null;
        }
        AccessToken accessTokenM48812c = m48812c();
        if (accessTokenM48812c != null) {
            m48816g(accessTokenM48812c);
            m48813d().m48855a();
        }
        return accessTokenM48812c;
    }

    /* renamed from: g */
    public final void m48816g(@NotNull AccessToken accessToken) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        try {
            this.sharedPreferences.edit().putString("com.facebook.AccessTokenManager.CachedAccessToken", accessToken.m48642r().toString()).apply();
        } catch (JSONException unused) {
        }
    }

    /* renamed from: h */
    public final boolean m48817h() {
        return C18749v.m49415G();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C18589a() {
        SharedPreferences sharedPreferences = C18749v.m49442l().getSharedPreferences("com.facebook.AccessTokenManager.SharedPreferences", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "FacebookSdk.getApplicationContext()\n              .getSharedPreferences(\n                  AccessTokenManager.SHARED_PREFERENCES_NAME, Context.MODE_PRIVATE)");
        this(sharedPreferences, new b());
    }
}
