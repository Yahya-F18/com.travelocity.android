package com.expedia.bookings.engagement.google;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.IntentFilter;
import androidx.view.InterfaceC4096h;
import androidx.view.InterfaceC4149x;
import com.expedia.bookings.utils.BroadCastReceiverUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GoogleEngageLifecycleObserver.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/engagement/google/GoogleEngageLifecycleObserver;", "Landroidx/lifecycle/h;", "Lcom/expedia/bookings/engagement/google/GoogleEngageBroadcastReceiver;", "receiver", "Landroid/content/Context;", "context", "Landroid/content/IntentFilter;", "intentFilter", "Lcom/expedia/bookings/utils/BroadCastReceiverUtil;", "receiverUtil", "<init>", "(Lcom/expedia/bookings/engagement/google/GoogleEngageBroadcastReceiver;Landroid/content/Context;Landroid/content/IntentFilter;Lcom/expedia/bookings/utils/BroadCastReceiverUtil;)V", "Landroidx/lifecycle/x;", "owner", "", "onCreate", "(Landroidx/lifecycle/x;)V", "onDestroy", "Lcom/expedia/bookings/engagement/google/GoogleEngageBroadcastReceiver;", "Landroid/content/Context;", "Landroid/content/IntentFilter;", "Lcom/expedia/bookings/utils/BroadCastReceiverUtil;", "engagement_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class GoogleEngageLifecycleObserver implements InterfaceC4096h {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @NotNull
    private final IntentFilter intentFilter;

    @NotNull
    private final GoogleEngageBroadcastReceiver receiver;

    @NotNull
    private final BroadCastReceiverUtil receiverUtil;

    public GoogleEngageLifecycleObserver(@NotNull GoogleEngageBroadcastReceiver receiver, @NotNull Context context, @NotNull IntentFilter intentFilter, @NotNull BroadCastReceiverUtil receiverUtil) {
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intentFilter, "intentFilter");
        Intrinsics.checkNotNullParameter(receiverUtil, "receiverUtil");
        this.receiver = receiver;
        this.context = context;
        this.intentFilter = intentFilter;
        this.receiverUtil = receiverUtil;
    }

    @Override // androidx.view.InterfaceC4096h
    @SuppressLint({"InlinedApi"})
    public void onCreate(@NotNull InterfaceC4149x owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.receiverUtil.registerReceiver(this.context, this.receiver, this.intentFilter, 2);
    }

    @Override // androidx.view.InterfaceC4096h
    public void onDestroy(@NotNull InterfaceC4149x owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.context.unregisterReceiver(this.receiver);
    }

    @Override // androidx.view.InterfaceC4096h
    public /* bridge */ /* synthetic */ void onPause(@NotNull InterfaceC4149x interfaceC4149x) {
        super.onPause(interfaceC4149x);
    }

    @Override // androidx.view.InterfaceC4096h
    public /* bridge */ /* synthetic */ void onResume(@NotNull InterfaceC4149x interfaceC4149x) {
        super.onResume(interfaceC4149x);
    }

    @Override // androidx.view.InterfaceC4096h
    public /* bridge */ /* synthetic */ void onStart(@NotNull InterfaceC4149x interfaceC4149x) {
        super.onStart(interfaceC4149x);
    }

    @Override // androidx.view.InterfaceC4096h
    public /* bridge */ /* synthetic */ void onStop(@NotNull InterfaceC4149x interfaceC4149x) {
        super.onStop(interfaceC4149x);
    }
}
