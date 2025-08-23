package com.affirm.android;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import nx3.InterfaceC56393a;
import org.jetbrains.annotations.NotNull;
import org.joda.money.BigMoney;
import org.joda.money.CurrencyUnit;
import org.joda.money.Money;
import org.joda.money.format.MoneyAmountStyle;
import org.joda.money.format.MoneyFormatter;
import org.joda.money.format.MoneyFormatterBuilder;

/* compiled from: MoneyUtils.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00062\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0007\u001a\u001b\u0010\f\u001a\u00020\u000b*\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\r\"\u0017\u0010\u000e\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"", "Lorg/joda/money/CurrencyUnit;", "currency", "Lorg/joda/money/Money;", "fromCentsToMoney", "(ILorg/joda/money/CurrencyUnit;)Lorg/joda/money/Money;", "", "(JLorg/joda/money/CurrencyUnit;)Lorg/joda/money/Money;", "Lnx3/a;", "", "omitCents", "", "format", "(Lnx3/a;Z)Ljava/lang/String;", "DEFAULT_CURRENCY", "Lorg/joda/money/CurrencyUnit;", "getDEFAULT_CURRENCY", "()Lorg/joda/money/CurrencyUnit;", "affirm_release"}, m122961k = 2, m122962mv = {1, 5, 1}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class MoneyUtilsKt {

    @NotNull
    private static final CurrencyUnit DEFAULT_CURRENCY;

    static {
        CurrencyUnit USD = CurrencyUnit.f231930h;
        Intrinsics.checkNotNullExpressionValue(USD, "USD");
        DEFAULT_CURRENCY = USD;
    }

    @NotNull
    public static final String format(@NotNull InterfaceC56393a interfaceC56393a, boolean z14) {
        Intrinsics.checkNotNullParameter(interfaceC56393a, "<this>");
        StringBuilder sb4 = new StringBuilder();
        MoneyAmountStyle moneyAmountStyleM182445n = MoneyAmountStyle.m182445n(Locale.getDefault());
        BigMoney bigMoneyMo175688a = interfaceC56393a.mo175688a();
        MoneyFormatter moneyFormatterM182472d = new MoneyFormatterBuilder().m182470b().m182469a().m182472d(Locale.getDefault());
        if (bigMoneyMo175688a.m182420q()) {
            Character chM182451g = moneyAmountStyleM182445n.m182451g();
            Intrinsics.checkNotNullExpressionValue(chM182451g, "moneyAmountStyle.negativeSignCharacter");
            sb4.append(chM182451g.charValue());
        }
        sb4.append(moneyFormatterM182472d.m182466c(bigMoneyMo175688a.m182415b()));
        if (z14 && sb4.length() > 3) {
            sb4.setLength(sb4.length() - 3);
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "stringBuilder.toString()");
        return string;
    }

    public static /* synthetic */ String format$default(InterfaceC56393a interfaceC56393a, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        return format(interfaceC56393a, z14);
    }

    @NotNull
    public static final Money fromCentsToMoney(int i14, @NotNull CurrencyUnit currency) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        Money moneyM182433q = Money.m182433q(currency, i14);
        Intrinsics.checkNotNullExpressionValue(moneyM182433q, "ofMinor(\n    currency, this.toLong())");
        return moneyM182433q;
    }

    public static /* synthetic */ Money fromCentsToMoney$default(int i14, CurrencyUnit currencyUnit, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            currencyUnit = DEFAULT_CURRENCY;
        }
        return fromCentsToMoney(i14, currencyUnit);
    }

    @NotNull
    public static final CurrencyUnit getDEFAULT_CURRENCY() {
        return DEFAULT_CURRENCY;
    }

    @NotNull
    public static final Money fromCentsToMoney(long j14, @NotNull CurrencyUnit currency) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        Money moneyM182433q = Money.m182433q(currency, j14);
        Intrinsics.checkNotNullExpressionValue(moneyM182433q, "ofMinor(\n    currency, this)");
        return moneyM182433q;
    }

    public static /* synthetic */ Money fromCentsToMoney$default(long j14, CurrencyUnit currencyUnit, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            currencyUnit = DEFAULT_CURRENCY;
        }
        return fromCentsToMoney(j14, currencyUnit);
    }
}
