package com.expedia.creditcard.utils;

import com.expedia.creditcard.C14239R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.pa0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CreditCardTypeExtensions.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\"\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m122960d2 = {"Lmd0/pa0;", "", "getApplicationTitleResId", "(Lmd0/pa0;)Ljava/lang/Integer;", "applicationTitleResId", "credit-card_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CreditCardTypeExtensionsKt {

    /* compiled from: CreditCardTypeExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[pa0.values().length];
            try {
                iArr[pa0.f197603g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[pa0.f197604h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final Integer getApplicationTitleResId(@NotNull pa0 pa0Var) {
        Intrinsics.checkNotNullParameter(pa0Var, "<this>");
        int i14 = WhenMappings.$EnumSwitchMapping$0[pa0Var.ordinal()];
        if (i14 == 1) {
            return Integer.valueOf(C14239R.string.one_key_plus_card_application_title);
        }
        if (i14 != 2) {
            return null;
        }
        return Integer.valueOf(C14239R.string.one_key_card_application_title);
    }
}
