package com.expedia.bookings.androidcommon.utils;

import android.text.TextUtils;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AndroidTextUtilsImpl.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0007\"\u00020\u0005H\u0016¢\u0006\u0002\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/AndroidTextUtilsImpl;", "Lcom/expedia/bookings/androidcommon/utils/AndroidTextUtils;", "<init>", "()V", "concat", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "([Ljava/lang/CharSequence;)Ljava/lang/CharSequence;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AndroidTextUtilsImpl implements AndroidTextUtils {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.androidcommon.utils.AndroidTextUtils
    @NotNull
    public CharSequence concat(@NotNull CharSequence... text) {
        Intrinsics.checkNotNullParameter(text, "text");
        CharSequence charSequenceConcat = TextUtils.concat((CharSequence[]) Arrays.copyOf(text, text.length));
        Intrinsics.checkNotNullExpressionValue(charSequenceConcat, "concat(...)");
        return charSequenceConcat;
    }
}
