package com.expedia.communications.util;

import android.content.Context;
import com.expedia.bookings.androidcommon.communicationCenter.UtilsExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DarkModeChecker.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, m122960d2 = {"Lcom/expedia/communications/util/DarkModeCheckerImpl;", "Lcom/expedia/communications/util/DarkModeChecker;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "isDarkModeOn", "", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DarkModeCheckerImpl implements DarkModeChecker {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    public DarkModeCheckerImpl(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.expedia.communications.util.DarkModeChecker
    public boolean isDarkModeOn() {
        return UtilsExtensionsKt.isDarkModeOn(this.context);
    }
}
