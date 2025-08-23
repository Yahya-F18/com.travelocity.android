package com.facebook;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import oi3.C57569k0;
import oi3.C57571l0;
import org.jetbrains.annotations.NotNull;
import p036b5.C6015a;

/* compiled from: AccessTokenTracker.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b&\u0018\u0000 \n2\u00020\u0001:\u0002\r\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H$¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0003R\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011R$\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lcom/facebook/AccessTokenTracker;", "", "<init>", "()V", "Lcom/facebook/AccessToken;", "oldAccessToken", "currentAccessToken", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lcom/facebook/AccessToken;Lcom/facebook/AccessToken;)V", "d", "b", "Landroid/content/BroadcastReceiver;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/content/BroadcastReceiver;", "receiver", "Lb5/a;", "Lb5/a;", "broadcastManager", "", "<set-?>", "Z", "isTracking", "()Z", "CurrentAccessTokenBroadcastReceiver", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* loaded from: classes7.dex */
public abstract class AccessTokenTracker {

    /* renamed from: e */
    public static final String f60377e = AccessTokenTracker.class.getSimpleName();

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final BroadcastReceiver receiver;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C6015a broadcastManager;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean isTracking;

    /* compiled from: AccessTokenTracker.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, m122960d2 = {"Lcom/facebook/AccessTokenTracker$CurrentAccessTokenBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "(Lcom/facebook/AccessTokenTracker;)V", "onReceive", "", "context", "Landroid/content/Context;", CancelUrlParams.intent, "Landroid/content/Intent;", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    public final class CurrentAccessTokenBroadcastReceiver extends BroadcastReceiver {
        final /* synthetic */ AccessTokenTracker this$0;

        public CurrentAccessTokenBroadcastReceiver(AccessTokenTracker this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this.this$0 = this$0;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(@NotNull Context context, @NotNull Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            if (Intrinsics.m123810e("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED", intent.getAction())) {
                C57569k0 c57569k0 = C57569k0.f228819a;
                C57569k0.m179928e0(AccessTokenTracker.f60377e, "AccessTokenChanged");
                this.this$0.m48657c((AccessToken) intent.getParcelableExtra("com.facebook.sdk.EXTRA_OLD_ACCESS_TOKEN"), (AccessToken) intent.getParcelableExtra("com.facebook.sdk.EXTRA_NEW_ACCESS_TOKEN"));
            }
        }
    }

    public AccessTokenTracker() {
        C57571l0.m180003l();
        this.receiver = new CurrentAccessTokenBroadcastReceiver(this);
        C6015a c6015aM26802b = C6015a.m26802b(C18749v.m49442l());
        Intrinsics.checkNotNullExpressionValue(c6015aM26802b, "getInstance(FacebookSdk.getApplicationContext())");
        this.broadcastManager = c6015aM26802b;
        m48658d();
    }

    /* renamed from: b */
    public final void m48656b() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
        this.broadcastManager.m26804c(this.receiver, intentFilter);
    }

    /* renamed from: c */
    public abstract void m48657c(AccessToken oldAccessToken, AccessToken currentAccessToken);

    /* renamed from: d */
    public final void m48658d() {
        if (this.isTracking) {
            return;
        }
        m48656b();
        this.isTracking = true;
    }
}
