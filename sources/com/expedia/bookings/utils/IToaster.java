package com.expedia.bookings.utils;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: IToaster.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/utils/IToaster;", "", "toastAndCopy", "", GrowthMobileProviderImpl.MESSAGE, "", "toast", "stringRes", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "toastContentLongAndCopy", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface IToaster {
    void toast(int stringRes);

    void toast(@NotNull String text);

    void toastAndCopy(@NotNull CharSequence message);

    void toastContentLongAndCopy(@NotNull String text);
}
