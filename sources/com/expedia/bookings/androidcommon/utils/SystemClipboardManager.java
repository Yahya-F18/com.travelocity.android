package com.expedia.bookings.androidcommon.utils;

import android.content.ClipData;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SystemClipboardManager.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/SystemClipboardManager;", "Lcom/expedia/bookings/androidcommon/utils/ClipboardManager;", "systemClipboardManager", "Landroid/content/ClipboardManager;", "<init>", "(Landroid/content/ClipboardManager;)V", "setText", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class SystemClipboardManager implements ClipboardManager {
    public static final int $stable = 8;

    @NotNull
    private final android.content.ClipboardManager systemClipboardManager;

    public SystemClipboardManager(@NotNull android.content.ClipboardManager systemClipboardManager) {
        Intrinsics.checkNotNullParameter(systemClipboardManager, "systemClipboardManager");
        this.systemClipboardManager = systemClipboardManager;
    }

    @Override // com.expedia.bookings.androidcommon.utils.ClipboardManager
    public void setText(@NotNull CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.systemClipboardManager.setPrimaryClip(ClipData.newPlainText(null, text));
    }
}
