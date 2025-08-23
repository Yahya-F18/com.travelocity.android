package com.expedia.bookings.utils.listener;

import android.os.SystemClock;
import android.view.View;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DebounceOnClickListener.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B6\u0012#\u0010\u0002\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\u000e\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0016R+\u0010\u0002\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/utils/listener/DebounceOnClickListener;", "Landroid/view/View$OnClickListener;", "handler", "Lkotlin/Function1;", "Landroid/view/View;", "Lkotlin/ParameterName;", "name", Defaults.ABLY_VERSION_PARAM, "", "debounceTimeout", "", "<init>", "(Lkotlin/jvm/functions/Function1;J)V", "lastClickTime", "onClick", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DebounceOnClickListener implements View.OnClickListener {
    public static final int $stable = 8;
    private final long debounceTimeout;

    @NotNull
    private final Function1<View, Unit> handler;
    private long lastClickTime;

    /* JADX WARN: Multi-variable type inference failed */
    public DebounceOnClickListener(@NotNull Function1<? super View, Unit> handler, long j14) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.handler = handler;
        this.debounceTimeout = j14;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v14) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.lastClickTime < this.debounceTimeout) {
            return;
        }
        this.lastClickTime = jElapsedRealtime;
        this.handler.invoke(v14);
    }

    public /* synthetic */ DebounceOnClickListener(Function1 function1, long j14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, (i14 & 2) != 0 ? 500L : j14);
    }
}
