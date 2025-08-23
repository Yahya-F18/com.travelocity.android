package com.facebook;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.AccessToken;
import com.facebook.C18590a0;
import com.facebook.GraphRequest;
import com.salesforce.marketingcloud.sfmcsdk.components.http.NetworkManager;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import oi3.C57569k0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import p036b5.C6015a;

/* compiled from: AccessTokenManager.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 22\u00020\u0001:\u0005\u001e \"&*B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u0019\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001b\u0010\rJ\u000f\u0010\u001c\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001c\u0010\nJ\u0019\u0010\u001d\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u001d\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R(\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010-\u001a\u0004\u0018\u00010\u00138F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00063"}, m122960d2 = {"Lcom/facebook/f;", "", "Lb5/a;", "localBroadcastManager", "Lcom/facebook/a;", "accessTokenCache", "<init>", "(Lb5/a;Lcom/facebook/a;)V", "", "j", "()Z", "", "g", "()V", "h", "Lcom/facebook/AccessToken$a;", "callback", "k", "(Lcom/facebook/AccessToken$a;)V", "Lcom/facebook/AccessToken;", "currentAccessToken", "saveToCache", "s", "(Lcom/facebook/AccessToken;Z)V", "oldAccessToken", "q", "(Lcom/facebook/AccessToken;Lcom/facebook/AccessToken;)V", "t", "u", "m", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lb5/a;", "b", "Lcom/facebook/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lcom/facebook/AccessToken;", "currentAccessTokenField", "Ljava/util/concurrent/atomic/AtomicBoolean;", "d", "Ljava/util/concurrent/atomic/AtomicBoolean;", "tokenRefreshInProgress", "Ljava/util/Date;", "e", "Ljava/util/Date;", "lastAttemptedTokenExtendDate", "value", "i", "()Lcom/facebook/AccessToken;", "r", "(Lcom/facebook/AccessToken;)V", PhoneLaunchActivity.TAG, "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: com.facebook.f */
/* loaded from: classes7.dex */
public final class C18604f {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: g */
    public static C18604f f60554g;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C6015a localBroadcastManager;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C18589a accessTokenCache;

    /* renamed from: c, reason: from kotlin metadata */
    public AccessToken currentAccessTokenField;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean tokenRefreshInProgress;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public Date lastAttemptedTokenExtendDate;

    /* compiled from: AccessTokenManager.kt */
    @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\rR\u0014\u0010\u0013\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0014R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lcom/facebook/f$a;", "", "<init>", "()V", "Lcom/facebook/f;", "e", "()Lcom/facebook/f;", "Lcom/facebook/AccessToken;", "accessToken", "Lcom/facebook/GraphRequest$b;", "callback", "Lcom/facebook/GraphRequest;", "d", "(Lcom/facebook/AccessToken;Lcom/facebook/GraphRequest$b;)Lcom/facebook/GraphRequest;", "Lcom/facebook/f$e;", PhoneLaunchActivity.TAG, "(Lcom/facebook/AccessToken;)Lcom/facebook/f$e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "", "ACTION_CURRENT_ACCESS_TOKEN_CHANGED", "Ljava/lang/String;", "EXTRA_NEW_ACCESS_TOKEN", "EXTRA_OLD_ACCESS_TOKEN", "ME_PERMISSIONS_GRAPH_PATH", "SHARED_PREFERENCES_NAME", "TAG", "", "TOKEN_EXTEND_RETRY_SECONDS", "I", "TOKEN_EXTEND_THRESHOLD_SECONDS", "instanceField", "Lcom/facebook/f;", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.f$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: c */
        public final GraphRequest m48889c(AccessToken accessToken, GraphRequest.InterfaceC18579b callback) {
            e eVarM48892f = m48892f(accessToken);
            Bundle bundle = new Bundle();
            bundle.putString("grant_type", eVarM48892f.getGrantType());
            bundle.putString("client_id", accessToken.getApplicationId());
            bundle.putString("fields", "access_token,expires_at,expires_in,data_access_expiration_time,graph_domain");
            GraphRequest graphRequestM48786x = GraphRequest.INSTANCE.m48786x(accessToken, eVarM48892f.getGraphPath(), callback);
            graphRequestM48786x.m48720H(bundle);
            graphRequestM48786x.m48719G(EnumC18597c0.GET);
            return graphRequestM48786x;
        }

        /* renamed from: d */
        public final GraphRequest m48890d(AccessToken accessToken, GraphRequest.InterfaceC18579b callback) {
            Bundle bundle = new Bundle();
            bundle.putString("fields", "permission,status");
            GraphRequest graphRequestM48786x = GraphRequest.INSTANCE.m48786x(accessToken, "me/permissions", callback);
            graphRequestM48786x.m48720H(bundle);
            graphRequestM48786x.m48719G(EnumC18597c0.GET);
            return graphRequestM48786x;
        }

        @JvmStatic
        @NotNull
        /* renamed from: e */
        public final C18604f m48891e() {
            C18604f c18604f;
            C18604f c18604f2 = C18604f.f60554g;
            if (c18604f2 != null) {
                return c18604f2;
            }
            synchronized (this) {
                c18604f = C18604f.f60554g;
                if (c18604f == null) {
                    C6015a c6015aM26802b = C6015a.m26802b(C18749v.m49442l());
                    Intrinsics.checkNotNullExpressionValue(c6015aM26802b, "getInstance(applicationContext)");
                    C18604f c18604f3 = new C18604f(c6015aM26802b, new C18589a());
                    C18604f.f60554g = c18604f3;
                    c18604f = c18604f3;
                }
            }
            return c18604f;
        }

        /* renamed from: f */
        public final e m48892f(AccessToken accessToken) {
            String graphDomain = accessToken.getGraphDomain();
            if (graphDomain == null) {
                graphDomain = "facebook";
            }
            return Intrinsics.m123810e(graphDomain, "instagram") ? new c() : new b();
        }

        public Companion() {
        }
    }

    /* compiled from: AccessTokenManager.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\u0005\u0010\b¨\u0006\u000b"}, m122960d2 = {"Lcom/facebook/f$b;", "Lcom/facebook/f$e;", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "()Ljava/lang/String;", "graphPath", "grantType", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.f$b */
    public static final class b implements e {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String graphPath = "oauth/access_token";

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final String grantType = "fb_extend_sso_token";

        @Override // com.facebook.C18604f.e
        @NotNull
        /* renamed from: a, reason: from getter */
        public String getGrantType() {
            return this.grantType;
        }

        @Override // com.facebook.C18604f.e
        @NotNull
        /* renamed from: b, reason: from getter */
        public String getGraphPath() {
            return this.graphPath;
        }
    }

    /* compiled from: AccessTokenManager.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\u0005\u0010\b¨\u0006\u000b"}, m122960d2 = {"Lcom/facebook/f$c;", "Lcom/facebook/f$e;", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "()Ljava/lang/String;", "graphPath", "grantType", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.f$c */
    public static final class c implements e {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String graphPath = "refresh_access_token";

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final String grantType = "ig_refresh_token";

        @Override // com.facebook.C18604f.e
        @NotNull
        /* renamed from: a, reason: from getter */
        public String getGrantType() {
            return this.grantType;
        }

        @Override // com.facebook.C18604f.e
        @NotNull
        /* renamed from: b, reason: from getter */
        public String getGraphPath() {
            return this.graphPath;
        }
    }

    /* compiled from: AccessTokenManager.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0015\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\r\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R$\u0010\u001b\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0017\u001a\u0004\b\f\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\u001e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0006\u001a\u0004\b\u001c\u0010\u0007\"\u0004\b\u001d\u0010\t¨\u0006\u001f"}, m122960d2 = {"Lcom/facebook/f$d;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "()Ljava/lang/String;", PhoneLaunchActivity.TAG, "(Ljava/lang/String;)V", "accessToken", "", "b", "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()I", "h", "(I)V", "expiresAt", "d", "i", "expiresIn", "", "Ljava/lang/Long;", "()Ljava/lang/Long;", "g", "(Ljava/lang/Long;)V", "dataAccessExpirationTime", "e", "j", "graphDomain", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.f$d */
    public static final class d {

        /* renamed from: a, reason: from kotlin metadata */
        public String accessToken;

        /* renamed from: b, reason: from kotlin metadata */
        public int expiresAt;

        /* renamed from: c, reason: from kotlin metadata */
        public int expiresIn;

        /* renamed from: d, reason: from kotlin metadata */
        public Long dataAccessExpirationTime;

        /* renamed from: e, reason: from kotlin metadata */
        public String graphDomain;

        /* renamed from: a, reason: from getter */
        public final String getAccessToken() {
            return this.accessToken;
        }

        /* renamed from: b, reason: from getter */
        public final Long getDataAccessExpirationTime() {
            return this.dataAccessExpirationTime;
        }

        /* renamed from: c, reason: from getter */
        public final int getExpiresAt() {
            return this.expiresAt;
        }

        /* renamed from: d, reason: from getter */
        public final int getExpiresIn() {
            return this.expiresIn;
        }

        /* renamed from: e, reason: from getter */
        public final String getGraphDomain() {
            return this.graphDomain;
        }

        /* renamed from: f */
        public final void m48900f(String str) {
            this.accessToken = str;
        }

        /* renamed from: g */
        public final void m48901g(Long l14) {
            this.dataAccessExpirationTime = l14;
        }

        /* renamed from: h */
        public final void m48902h(int i14) {
            this.expiresAt = i14;
        }

        /* renamed from: i */
        public final void m48903i(int i14) {
            this.expiresIn = i14;
        }

        /* renamed from: j */
        public final void m48904j(String str) {
            this.graphDomain = str;
        }
    }

    /* compiled from: AccessTokenManager.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004¨\u0006\b"}, m122960d2 = {"Lcom/facebook/f$e;", "", "", "b", "()Ljava/lang/String;", "graphPath", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "grantType", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.f$e */
    public interface e {
        @NotNull
        /* renamed from: a */
        String getGrantType();

        @NotNull
        /* renamed from: b */
        String getGraphPath();
    }

    public C18604f(@NotNull C6015a localBroadcastManager, @NotNull C18589a accessTokenCache) {
        Intrinsics.checkNotNullParameter(localBroadcastManager, "localBroadcastManager");
        Intrinsics.checkNotNullParameter(accessTokenCache, "accessTokenCache");
        this.localBroadcastManager = localBroadcastManager;
        this.accessTokenCache = accessTokenCache;
        this.tokenRefreshInProgress = new AtomicBoolean(false);
        this.lastAttemptedTokenExtendDate = new Date(0L);
    }

    /* renamed from: l */
    public static final void m48872l(C18604f this$0, AccessToken.InterfaceC18548a interfaceC18548a) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.m48881m(interfaceC18548a);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a4  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m48873n(java.util.concurrent.atomic.AtomicBoolean r6, java.util.Set r7, java.util.Set r8, java.util.Set r9, com.facebook.C18593b0 r10) {
        /*
            java.lang.String r0 = "$permissionsCallSucceeded"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "$permissions"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "$declinedPermissions"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "$expiredPermissions"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "response"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            org.json.JSONObject r10 = r10.getJsonObject()
            if (r10 != 0) goto L21
            goto Lb9
        L21:
            java.lang.String r0 = "data"
            org.json.JSONArray r10 = r10.optJSONArray(r0)
            if (r10 != 0) goto L2b
            goto Lb9
        L2b:
            r0 = 1
            r6.set(r0)
            int r6 = r10.length()
            if (r6 <= 0) goto Lb9
            r0 = 0
        L36:
            int r1 = r0 + 1
            org.json.JSONObject r0 = r10.optJSONObject(r0)
            if (r0 != 0) goto L40
            goto Lb3
        L40:
            java.lang.String r2 = "permission"
            java.lang.String r2 = r0.optString(r2)
            java.lang.String r3 = "status"
            java.lang.String r0 = r0.optString(r3)
            boolean r4 = oi3.C57569k0.m179918X(r2)
            if (r4 != 0) goto Lb3
            boolean r4 = oi3.C57569k0.m179918X(r0)
            if (r4 != 0) goto Lb3
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            java.util.Locale r4 = java.util.Locale.US
            java.lang.String r5 = "US"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            java.lang.String r0 = r0.toLowerCase(r4)
            java.lang.String r4 = "(this as java.lang.String).toLowerCase(locale)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            int r3 = r0.hashCode()
            r4 = -1309235419(0xffffffffb1f6a725, float:-7.1785444E-9)
            if (r3 == r4) goto L9c
            r4 = 280295099(0x10b4f6bb, float:7.137763E-29)
            if (r3 == r4) goto L8f
            r4 = 568196142(0x21ddfc2e, float:1.5042294E-18)
            if (r3 == r4) goto L82
            goto La4
        L82:
            java.lang.String r3 = "declined"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L8b
            goto La4
        L8b:
            r8.add(r2)
            goto Lb3
        L8f:
            java.lang.String r3 = "granted"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L98
            goto La4
        L98:
            r7.add(r2)
            goto Lb3
        L9c:
            java.lang.String r3 = "expired"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto Lb0
        La4:
            java.lang.String r2 = "Unexpected status: "
            java.lang.String r0 = kotlin.jvm.internal.Intrinsics.m123821p(r2, r0)
            java.lang.String r2 = "AccessTokenManager"
            android.util.Log.w(r2, r0)
            goto Lb3
        Lb0:
            r9.add(r2)
        Lb3:
            if (r1 < r6) goto Lb6
            goto Lb9
        Lb6:
            r0 = r1
            goto L36
        Lb9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.C18604f.m48873n(java.util.concurrent.atomic.AtomicBoolean, java.util.Set, java.util.Set, java.util.Set, com.facebook.b0):void");
    }

    /* renamed from: o */
    public static final void m48874o(d refreshResult, C18593b0 response) {
        Intrinsics.checkNotNullParameter(refreshResult, "$refreshResult");
        Intrinsics.checkNotNullParameter(response, "response");
        JSONObject jsonObject = response.getJsonObject();
        if (jsonObject == null) {
            return;
        }
        refreshResult.m48900f(jsonObject.optString("access_token"));
        refreshResult.m48902h(jsonObject.optInt("expires_at"));
        refreshResult.m48903i(jsonObject.optInt("expires_in"));
        refreshResult.m48901g(Long.valueOf(jsonObject.optLong("data_access_expiration_time")));
        refreshResult.m48904j(jsonObject.optString("graph_domain", null));
    }

    /* renamed from: p */
    public static final void m48875p(d refreshResult, AccessToken accessToken, AccessToken.InterfaceC18548a interfaceC18548a, AtomicBoolean permissionsCallSucceeded, Set permissions, Set declinedPermissions, Set set, C18604f this$0, C18590a0 it) throws Throwable {
        AccessToken accessToken2;
        Companion companion;
        Intrinsics.checkNotNullParameter(refreshResult, "$refreshResult");
        Intrinsics.checkNotNullParameter(permissionsCallSucceeded, "$permissionsCallSucceeded");
        Intrinsics.checkNotNullParameter(permissions, "$permissions");
        Intrinsics.checkNotNullParameter(declinedPermissions, "$declinedPermissions");
        Set expiredPermissions = set;
        Intrinsics.checkNotNullParameter(expiredPermissions, "$expiredPermissions");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        String accessToken3 = refreshResult.getAccessToken();
        int expiresAt = refreshResult.getExpiresAt();
        Long dataAccessExpirationTime = refreshResult.getDataAccessExpirationTime();
        String graphDomain = refreshResult.getGraphDomain();
        try {
            Companion companion2 = INSTANCE;
            if (companion2.m48891e().getCurrentAccessTokenField() != null) {
                AccessToken currentAccessTokenField = companion2.m48891e().getCurrentAccessTokenField();
                if ((currentAccessTokenField == null ? null : currentAccessTokenField.getUserId()) == accessToken.getUserId()) {
                    if (!permissionsCallSucceeded.get() && accessToken3 == null && expiresAt == 0) {
                        if (interfaceC18548a != null) {
                            interfaceC18548a.OnTokenRefreshFailed(new FacebookException("Failed to refresh access token"));
                        }
                        this$0.tokenRefreshInProgress.set(false);
                        return;
                    }
                    Date expires = accessToken.getExpires();
                    if (refreshResult.getExpiresAt() != 0) {
                        companion = companion2;
                        expires = new Date(refreshResult.getExpiresAt() * 1000);
                    } else {
                        companion = companion2;
                        if (refreshResult.getExpiresIn() != 0) {
                            expires = new Date((refreshResult.getExpiresIn() * 1000) + new Date().getTime());
                        }
                    }
                    Date date = expires;
                    if (accessToken3 == null) {
                        accessToken3 = accessToken.getToken();
                    }
                    String str = accessToken3;
                    String applicationId = accessToken.getApplicationId();
                    String userId = accessToken.getUserId();
                    Set setM48637k = permissionsCallSucceeded.get() ? permissions : accessToken.m48637k();
                    Set setM48632f = permissionsCallSucceeded.get() ? declinedPermissions : accessToken.m48632f();
                    if (!permissionsCallSucceeded.get()) {
                        expiredPermissions = accessToken.m48633g();
                    }
                    Set set2 = expiredPermissions;
                    EnumC18606g source = accessToken.getSource();
                    Date date2 = new Date();
                    Date date3 = dataAccessExpirationTime != null ? new Date(dataAccessExpirationTime.longValue() * 1000) : accessToken.getDataAccessExpirationTime();
                    if (graphDomain == null) {
                        graphDomain = accessToken.getGraphDomain();
                    }
                    accessToken2 = new AccessToken(str, applicationId, userId, setM48637k, setM48632f, set2, source, date, date2, date3, graphDomain);
                    try {
                        companion.m48891e().m48883r(accessToken2);
                        this$0.tokenRefreshInProgress.set(false);
                        if (interfaceC18548a != null) {
                            interfaceC18548a.OnTokenRefreshed(accessToken2);
                            return;
                        }
                        return;
                    } catch (Throwable th4) {
                        th = th4;
                        this$0.tokenRefreshInProgress.set(false);
                        if (interfaceC18548a != null && accessToken2 != null) {
                            interfaceC18548a.OnTokenRefreshed(accessToken2);
                        }
                        throw th;
                    }
                }
            }
            if (interfaceC18548a != null) {
                interfaceC18548a.OnTokenRefreshFailed(new FacebookException("No current access token to refresh"));
            }
            this$0.tokenRefreshInProgress.set(false);
        } catch (Throwable th5) {
            th = th5;
            accessToken2 = null;
        }
    }

    /* renamed from: g */
    public final void m48876g() {
        m48882q(getCurrentAccessTokenField(), getCurrentAccessTokenField());
    }

    /* renamed from: h */
    public final void m48877h() {
        if (m48886u()) {
            m48880k(null);
        }
    }

    /* renamed from: i, reason: from getter */
    public final AccessToken getCurrentAccessTokenField() {
        return this.currentAccessTokenField;
    }

    /* renamed from: j */
    public final boolean m48879j() {
        AccessToken accessTokenM48815f = this.accessTokenCache.m48815f();
        if (accessTokenM48815f == null) {
            return false;
        }
        m48884s(accessTokenM48815f, false);
        return true;
    }

    /* renamed from: k */
    public final void m48880k(final AccessToken.InterfaceC18548a callback) {
        if (Intrinsics.m123810e(Looper.getMainLooper(), Looper.myLooper())) {
            m48881m(callback);
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.facebook.b
                @Override // java.lang.Runnable
                public final void run() {
                    C18604f.m48872l(this.f60507d, callback);
                }
            });
        }
    }

    /* renamed from: m */
    public final void m48881m(final AccessToken.InterfaceC18548a callback) {
        final AccessToken currentAccessTokenField = getCurrentAccessTokenField();
        if (currentAccessTokenField == null) {
            if (callback == null) {
                return;
            }
            callback.OnTokenRefreshFailed(new FacebookException("No current access token to refresh"));
            return;
        }
        if (!this.tokenRefreshInProgress.compareAndSet(false, true)) {
            if (callback == null) {
                return;
            }
            callback.OnTokenRefreshFailed(new FacebookException("Refresh already in progress"));
            return;
        }
        this.lastAttemptedTokenExtendDate = new Date();
        final HashSet hashSet = new HashSet();
        final HashSet hashSet2 = new HashSet();
        final HashSet hashSet3 = new HashSet();
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final d dVar = new d();
        Companion companion = INSTANCE;
        C18590a0 c18590a0 = new C18590a0(companion.m48890d(currentAccessTokenField, new GraphRequest.InterfaceC18579b() { // from class: com.facebook.c
            @Override // com.facebook.GraphRequest.InterfaceC18579b
            /* renamed from: a */
            public final void mo3336a(C18593b0 c18593b0) {
                C18604f.m48873n(atomicBoolean, hashSet, hashSet2, hashSet3, c18593b0);
            }
        }), companion.m48889c(currentAccessTokenField, new GraphRequest.InterfaceC18579b() { // from class: com.facebook.d
            @Override // com.facebook.GraphRequest.InterfaceC18579b
            /* renamed from: a */
            public final void mo3336a(C18593b0 c18593b0) {
                C18604f.m48874o(dVar, c18593b0);
            }
        }));
        c18590a0.m48828j(new C18590a0.a() { // from class: com.facebook.e
            @Override // com.facebook.C18590a0.a
            /* renamed from: a */
            public final void mo48842a(C18590a0 c18590a02) throws Throwable {
                C18604f.m48875p(dVar, currentAccessTokenField, callback, atomicBoolean, hashSet, hashSet2, hashSet3, this, c18590a02);
            }
        });
        c18590a0.m48832n();
    }

    /* renamed from: q */
    public final void m48882q(AccessToken oldAccessToken, AccessToken currentAccessToken) {
        Intent intent = new Intent(C18749v.m49442l(), (Class<?>) CurrentAccessTokenExpirationBroadcastReceiver.class);
        intent.setAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
        intent.putExtra("com.facebook.sdk.EXTRA_OLD_ACCESS_TOKEN", oldAccessToken);
        intent.putExtra("com.facebook.sdk.EXTRA_NEW_ACCESS_TOKEN", currentAccessToken);
        this.localBroadcastManager.m26805d(intent);
    }

    /* renamed from: r */
    public final void m48883r(AccessToken accessToken) {
        m48884s(accessToken, true);
    }

    /* renamed from: s */
    public final void m48884s(AccessToken currentAccessToken, boolean saveToCache) {
        AccessToken accessToken = this.currentAccessTokenField;
        this.currentAccessTokenField = currentAccessToken;
        this.tokenRefreshInProgress.set(false);
        this.lastAttemptedTokenExtendDate = new Date(0L);
        if (saveToCache) {
            if (currentAccessToken != null) {
                this.accessTokenCache.m48816g(currentAccessToken);
            } else {
                this.accessTokenCache.m48810a();
                C57569k0 c57569k0 = C57569k0.f228819a;
                C57569k0.m179934i(C18749v.m49442l());
            }
        }
        if (C57569k0.m179927e(accessToken, currentAccessToken)) {
            return;
        }
        m48882q(accessToken, currentAccessToken);
        m48885t();
    }

    /* renamed from: t */
    public final void m48885t() {
        Context contextM49442l = C18749v.m49442l();
        AccessToken.Companion companion = AccessToken.INSTANCE;
        AccessToken accessTokenM48650e = companion.m48650e();
        AlarmManager alarmManager = (AlarmManager) contextM49442l.getSystemService("alarm");
        if (companion.m48652g()) {
            if ((accessTokenM48650e == null ? null : accessTokenM48650e.getExpires()) == null || alarmManager == null) {
                return;
            }
            Intent intent = new Intent(contextM49442l, (Class<?>) CurrentAccessTokenExpirationBroadcastReceiver.class);
            intent.setAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
            try {
                alarmManager.set(1, accessTokenM48650e.getExpires().getTime(), PendingIntent.getBroadcast(contextM49442l, 0, intent, 67108864));
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: u */
    public final boolean m48886u() {
        AccessToken currentAccessTokenField = getCurrentAccessTokenField();
        if (currentAccessTokenField == null) {
            return false;
        }
        long time = new Date().getTime();
        return currentAccessTokenField.getSource().getCanExtendToken() && time - this.lastAttemptedTokenExtendDate.getTime() > 3600000 && time - currentAccessTokenField.getLastRefresh().getTime() > NetworkManager.MAX_SERVER_RETRY;
    }
}
