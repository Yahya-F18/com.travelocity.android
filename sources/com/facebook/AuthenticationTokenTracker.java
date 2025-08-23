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

/* compiled from: AuthenticationTokenTracker.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b&\u0018\u0000 \n2\u00020\u0001:\u0002\r\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H$¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0003R\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011R$\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lcom/facebook/AuthenticationTokenTracker;", "", "<init>", "()V", "Lcom/facebook/AuthenticationToken;", "oldAuthenticationToken", "currentAuthenticationToken", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lcom/facebook/AuthenticationToken;Lcom/facebook/AuthenticationToken;)V", "d", "b", "Landroid/content/BroadcastReceiver;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/content/BroadcastReceiver;", "receiver", "Lb5/a;", "Lb5/a;", "broadcastManager", "", "<set-?>", "Z", "isTracking", "()Z", "CurrentAuthenticationTokenBroadcastReceiver", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* loaded from: classes7.dex */
public abstract class AuthenticationTokenTracker {

    /* renamed from: e */
    public static final String f60418e = AuthenticationTokenTracker.class.getSimpleName();

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final BroadcastReceiver receiver;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C6015a broadcastManager;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean isTracking;

    /* compiled from: AuthenticationTokenTracker.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, m122960d2 = {"Lcom/facebook/AuthenticationTokenTracker$CurrentAuthenticationTokenBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "(Lcom/facebook/AuthenticationTokenTracker;)V", "onReceive", "", "context", "Landroid/content/Context;", CancelUrlParams.intent, "Landroid/content/Intent;", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    public final class CurrentAuthenticationTokenBroadcastReceiver extends BroadcastReceiver {
        final /* synthetic */ AuthenticationTokenTracker this$0;

        public CurrentAuthenticationTokenBroadcastReceiver(AuthenticationTokenTracker this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this.this$0 = this$0;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(@NotNull Context context, @NotNull Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            if (Intrinsics.m123810e("com.facebook.sdk.ACTION_CURRENT_AUTHENTICATION_TOKEN_CHANGED", intent.getAction())) {
                C57569k0 c57569k0 = C57569k0.f228819a;
                C57569k0.m179928e0(AuthenticationTokenTracker.f60418e, "AuthenticationTokenChanged");
                this.this$0.m48683c((AuthenticationToken) intent.getParcelableExtra("com.facebook.sdk.EXTRA_OLD_AUTHENTICATION_TOKEN"), (AuthenticationToken) intent.getParcelableExtra("com.facebook.sdk.EXTRA_NEW_AUTHENTICATION_TOKEN"));
            }
        }
    }

    public AuthenticationTokenTracker() {
        C57571l0.m180003l();
        this.receiver = new CurrentAuthenticationTokenBroadcastReceiver(this);
        C6015a c6015aM26802b = C6015a.m26802b(C18749v.m49442l());
        Intrinsics.checkNotNullExpressionValue(c6015aM26802b, "getInstance(FacebookSdk.getApplicationContext())");
        this.broadcastManager = c6015aM26802b;
        m48684d();
    }

    /* renamed from: b */
    public final void m48682b() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.facebook.sdk.ACTION_CURRENT_AUTHENTICATION_TOKEN_CHANGED");
        this.broadcastManager.m26804c(this.receiver, intentFilter);
    }

    /* renamed from: c */
    public abstract void m48683c(AuthenticationToken oldAuthenticationToken, AuthenticationToken currentAuthenticationToken);

    /* renamed from: d */
    public final void m48684d() {
        if (this.isTracking) {
            return;
        }
        m48682b();
        this.isTracking = true;
    }
}
