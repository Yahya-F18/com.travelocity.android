package com.expedia.bookings.itin.utils;

import androidx.appcompat.app.AppCompatActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: ITripTextUtil.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J$\u0010\b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000b0\nH&¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/itin/utils/ITripTextUtil;", "", "getSpannableStringForSigningOut", "", "activity", "Landroidx/appcompat/app/AppCompatActivity;", TextNodeElement.JSON_PROPERTY_TEXT, "", "getSpannableStringForClickableInlineLink", "onUrlClick", "Lkotlin/Function1;", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface ITripTextUtil {
    @NotNull
    CharSequence getSpannableStringForClickableInlineLink(@NotNull String text, @NotNull Function1<? super String, Unit> onUrlClick);

    @NotNull
    CharSequence getSpannableStringForSigningOut(@NotNull AppCompatActivity activity, @NotNull String text);
}
