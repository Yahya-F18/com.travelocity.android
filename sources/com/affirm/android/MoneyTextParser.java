package com.affirm.android;

import android.text.Editable;
import android.text.Selection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.joda.money.CurrencyUnit;
import org.joda.money.Money;

/* compiled from: MoneyTextParser.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J(\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0016J\u0010\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0012H\u0002J\u0014\u0010\u0017\u001a\u0004\u0018\u00010\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u0010H\u0002J\u0012\u0010\u0019\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u0010H\u0016J\u0014\u0010\u001a\u001a\u0004\u0018\u00010\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0010H\u0002J(\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\u001c\u0010\u001e\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u001f\u001a\u00020\u0012H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, m122960d2 = {"Lcom/affirm/android/MoneyTextParser;", "Lcom/affirm/android/TextParser;", "Lorg/joda/money/Money;", "()V", "currencyUnit", "Lorg/joda/money/CurrencyUnit;", "isChanging", "", "lastValidInput", "", "afterTextChanged", "", "editable", "Landroid/text/Editable;", "beforeTextChanged", "s", "", "start", "", "count", "after", "fromInputAmount", "inputAmount", "getMoneyFromString", "input", "getRaw", "getRawText", "getReplacementString", "onTextChanged", "before", "stripNonDigits", "maxLength", "affirm_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class MoneyTextParser implements TextParser<Money> {

    @NotNull
    private final CurrencyUnit currencyUnit;
    private boolean isChanging;

    @NotNull
    private String lastValidInput = "";

    public MoneyTextParser() {
        CurrencyUnit USD = CurrencyUnit.f231930h;
        Intrinsics.checkNotNullExpressionValue(USD, "USD");
        this.currencyUnit = USD;
    }

    private final Money fromInputAmount(int inputAmount) {
        Money moneyM182432p = Money.m182432p(this.currencyUnit, inputAmount);
        Intrinsics.checkNotNullExpressionValue(moneyM182432p, "ofMajor(currencyUnit, inputAmount.toLong())");
        return moneyM182432p;
    }

    private final Money getMoneyFromString(CharSequence input) {
        try {
            String strValueOf = String.valueOf(getRawText(input));
            if (strValueOf.length() == 0) {
                strValueOf = "0";
            }
            return fromInputAmount(Integer.parseInt(strValueOf));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    private final String getReplacementString(CharSequence input) {
        Money raw = getRaw(input);
        CharSequence rawText = getRawText(input);
        if (rawText == null || rawText.length() == 0) {
            return "";
        }
        if (getMoneyFromString(input) == null) {
            return this.lastValidInput;
        }
        return new Regex("\\.\\d+").replace(MoneyUtilsKt.format(raw, false), "");
    }

    private final String stripNonDigits(CharSequence input, int maxLength) {
        StringBuilder sb4 = new StringBuilder();
        if (input != null) {
            int length = input.length();
            int i14 = 0;
            for (int i15 = 0; i15 < length && (maxLength < 0 || i14 < maxLength); i15++) {
                char cCharAt = input.charAt(i15);
                if (Character.isDigit(cCharAt)) {
                    i14++;
                    sb4.append(cCharAt);
                }
            }
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "digitsBuilder.toString()");
        return string;
    }

    public static /* synthetic */ String stripNonDigits$default(MoneyTextParser moneyTextParser, CharSequence charSequence, int i14, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            i14 = -1;
        }
        return moneyTextParser.stripNonDigits(charSequence, i14);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(@NotNull Editable editable) {
        Intrinsics.checkNotNullParameter(editable, "editable");
        if (this.isChanging) {
            return;
        }
        this.isChanging = true;
        String replacementString = getReplacementString(editable);
        editable.replace(0, editable.length(), replacementString);
        this.lastValidInput = replacementString;
        Selection.setSelection(editable, editable.length());
        this.isChanging = false;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(@NotNull CharSequence s14, int start, int count, int after) {
        Intrinsics.checkNotNullParameter(s14, "s");
    }

    @Override // com.affirm.android.TextParser
    public CharSequence getRawText(CharSequence input) {
        if (input != null) {
            input = new Regex("\\.\\d+").replace(input.toString(), "");
        }
        return stripNonDigits$default(this, input, 0, 2, null);
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(@NotNull CharSequence s14, int start, int before, int count) {
        Intrinsics.checkNotNullParameter(s14, "s");
    }

    @Override // com.affirm.android.TextParser
    @NotNull
    public Money getRaw(CharSequence input) {
        Money moneyFromString = getMoneyFromString(input);
        return moneyFromString == null ? fromInputAmount(0) : moneyFromString;
    }
}
