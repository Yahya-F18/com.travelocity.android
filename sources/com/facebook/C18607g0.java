package com.facebook;

import android.content.Intent;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import oi3.C57569k0;
import org.jetbrains.annotations.NotNull;
import p036b5.C6015a;

/* compiled from: ProfileManager.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\u0018\u0000 \t2\u00020\u0001:\u0001\u0014B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\u000e2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R(\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lcom/facebook/g0;", "", "Lb5/a;", "localBroadcastManager", "Lcom/facebook/f0;", "profileCache", "<init>", "(Lb5/a;Lcom/facebook/f0;)V", "", "d", "()Z", "Lcom/facebook/Profile;", "currentProfile", "writeToCache", "", "g", "(Lcom/facebook/Profile;Z)V", "oldProfile", "e", "(Lcom/facebook/Profile;Lcom/facebook/Profile;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lb5/a;", "b", "Lcom/facebook/f0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lcom/facebook/Profile;", "currentProfileField", "value", "()Lcom/facebook/Profile;", PhoneLaunchActivity.TAG, "(Lcom/facebook/Profile;)V", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: com.facebook.g0 */
/* loaded from: classes7.dex */
public final class C18607g0 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static volatile C18607g0 f60586e;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C6015a localBroadcastManager;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C18605f0 profileCache;

    /* renamed from: c, reason: from kotlin metadata */
    public Profile currentProfileField;

    /* compiled from: ProfileManager.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\tR\u0016\u0010\f\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/facebook/g0$a;", "", "<init>", "()V", "Lcom/facebook/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/facebook/g0;", "", "ACTION_CURRENT_PROFILE_CHANGED", "Ljava/lang/String;", "EXTRA_NEW_PROFILE", "EXTRA_OLD_PROFILE", "instance", "Lcom/facebook/g0;", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.g0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final synchronized C18607g0 m48917a() {
            C18607g0 c18607g0;
            try {
                if (C18607g0.f60586e == null) {
                    C6015a c6015aM26802b = C6015a.m26802b(C18749v.m49442l());
                    Intrinsics.checkNotNullExpressionValue(c6015aM26802b, "getInstance(applicationContext)");
                    C18607g0.f60586e = new C18607g0(c6015aM26802b, new C18605f0());
                }
                c18607g0 = C18607g0.f60586e;
                if (c18607g0 == null) {
                    Intrinsics.m123828w("instance");
                    throw null;
                }
            } catch (Throwable th4) {
                throw th4;
            }
            return c18607g0;
        }

        public Companion() {
        }
    }

    public C18607g0(@NotNull C6015a localBroadcastManager, @NotNull C18605f0 profileCache) {
        Intrinsics.checkNotNullParameter(localBroadcastManager, "localBroadcastManager");
        Intrinsics.checkNotNullParameter(profileCache, "profileCache");
        this.localBroadcastManager = localBroadcastManager;
        this.profileCache = profileCache;
    }

    /* renamed from: c, reason: from getter */
    public final Profile getCurrentProfileField() {
        return this.currentProfileField;
    }

    /* renamed from: d */
    public final boolean m48913d() {
        Profile profileM48906b = this.profileCache.m48906b();
        if (profileM48906b == null) {
            return false;
        }
        m48916g(profileM48906b, false);
        return true;
    }

    /* renamed from: e */
    public final void m48914e(Profile oldProfile, Profile currentProfile) {
        Intent intent = new Intent("com.facebook.sdk.ACTION_CURRENT_PROFILE_CHANGED");
        intent.putExtra("com.facebook.sdk.EXTRA_OLD_PROFILE", oldProfile);
        intent.putExtra("com.facebook.sdk.EXTRA_NEW_PROFILE", currentProfile);
        this.localBroadcastManager.m26805d(intent);
    }

    /* renamed from: f */
    public final void m48915f(Profile profile) {
        m48916g(profile, true);
    }

    /* renamed from: g */
    public final void m48916g(Profile currentProfile, boolean writeToCache) {
        Profile profile = this.currentProfileField;
        this.currentProfileField = currentProfile;
        if (writeToCache) {
            if (currentProfile != null) {
                this.profileCache.m48907c(currentProfile);
            } else {
                this.profileCache.m48905a();
            }
        }
        if (C57569k0.m179927e(profile, currentProfile)) {
            return;
        }
        m48914e(profile, currentProfile);
    }
}
