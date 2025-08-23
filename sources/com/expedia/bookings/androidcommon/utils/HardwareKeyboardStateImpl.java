package com.expedia.bookings.androidcommon.utils;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HardwareKeyboardState.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/HardwareKeyboardStateImpl;", "Lcom/expedia/bookings/androidcommon/utils/HardwareKeyboardState;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "isAttached", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class HardwareKeyboardStateImpl implements HardwareKeyboardState {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    public HardwareKeyboardStateImpl(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.expedia.bookings.androidcommon.utils.HardwareKeyboardState
    public boolean isAttached() {
        int i14 = this.context.getResources().getConfiguration().keyboard;
        return i14 == 2 || i14 == 3;
    }
}
