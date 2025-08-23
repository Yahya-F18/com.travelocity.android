package com.affirm.android.widget;

import android.content.Context;
import android.text.method.DigitsKeyListener;
import android.util.AttributeSet;
import com.affirm.android.C8555R;
import com.affirm.android.MoneyTextParser;
import com.affirm.android.TextParser;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.money.Money;

/* compiled from: MoneyFormattedEditText.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/affirm/android/widget/MoneyFormattedEditText;", "Lcom/affirm/android/widget/FormattedEditText;", "Lorg/joda/money/Money;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "parser", "Lcom/affirm/android/MoneyTextParser;", "textParser", "Lcom/affirm/android/TextParser;", "getTextParser", "()Lcom/affirm/android/TextParser;", "affirm_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class MoneyFormattedEditText extends FormattedEditText<Money> {
    private MoneyTextParser parser;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MoneyFormattedEditText(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
        setHint(C8555R.string.zero_whole_dollar_hint);
        setInputType(2);
        setKeyListener(DigitsKeyListener.getInstance("0123456789$..,"));
        if (isInEditMode()) {
            return;
        }
        MoneyTextParser moneyTextParser = new MoneyTextParser();
        this.parser = moneyTextParser;
        addTextChangedListener(moneyTextParser);
    }

    @Override // com.affirm.android.widget.FormattedEditText
    @NotNull
    public TextParser<Money> getTextParser() {
        MoneyTextParser moneyTextParser = this.parser;
        if (moneyTextParser != null) {
            return moneyTextParser;
        }
        Intrinsics.m123828w("parser");
        return null;
    }

    @Override // com.affirm.android.widget.FormattedEditText
    public void _$_clearFindViewByIdCache() {
    }
}
