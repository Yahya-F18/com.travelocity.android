package com.affirm.android;

import android.text.TextWatcher;
import kotlin.Metadata;

/* compiled from: TextParser.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0017\u0010\u0003\u001a\u00028\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0002\u0010\u0006J\u0014\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\b"}, m122960d2 = {"Lcom/affirm/android/TextParser;", "T", "Landroid/text/TextWatcher;", "getRaw", "input", "", "(Ljava/lang/CharSequence;)Ljava/lang/Object;", "getRawText", "affirm_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* loaded from: classes12.dex */
public interface TextParser<T> extends TextWatcher {
    T getRaw(CharSequence input);

    CharSequence getRawText(CharSequence input);
}
