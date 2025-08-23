package com.expedia.bookings.androidcommon.utils.stringFetcher;

import android.text.style.CharacterStyle;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SpannableStringBuilderSource.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H&J\u0018\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0018\u0010\t\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H&J\u0010\u0010\n\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0006H&J \u0010\n\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0004H&J \u0010\n\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H&J\u0010\u0010\n\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u000eH&J)\u0010\n\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00062\u0012\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00120\u0011\"\u00020\u0012H&¢\u0006\u0002\u0010\u0013J1\u0010\n\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00042\u0012\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00120\u0011\"\u00020\u0012H&¢\u0006\u0002\u0010\u0014J \u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&J0\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0004H&J(\u0010\u0018\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H&J\u0010\u0010\u0019\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0001H&J\u0018\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H&J\b\u0010\u001b\u001a\u00020\u001cH&J\b\u0010\u001d\u001a\u00020\u001cH&J\b\u0010\u001e\u001a\u00020\u0006H&¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/stringFetcher/SpannableStringBuilderSource;", "", "insert", "where", "", "tb", "", "start", "end", "delete", "append", TextNodeElement.JSON_PROPERTY_TEXT, "what", "flags", "", "seq", "whats", "", "Landroid/text/style/CharacterStyle;", "(Ljava/lang/CharSequence;[Landroid/text/style/CharacterStyle;)Lcom/expedia/bookings/androidcommon/utils/stringFetcher/SpannableStringBuilderSource;", "(Ljava/lang/CharSequence;I[Landroid/text/style/CharacterStyle;)Lcom/expedia/bookings/androidcommon/utils/stringFetcher/SpannableStringBuilderSource;", "replace", "tbstart", "tbend", "setSpan", "removeSpan", "subSequence", "clear", "", "clearSpans", "build", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface SpannableStringBuilderSource {
    @NotNull
    SpannableStringBuilderSource append(char text);

    @NotNull
    SpannableStringBuilderSource append(@NotNull CharSequence text);

    @NotNull
    SpannableStringBuilderSource append(@NotNull CharSequence text, int start, int end);

    @NotNull
    SpannableStringBuilderSource append(@NotNull CharSequence seq, int flags, @NotNull CharacterStyle... whats);

    @NotNull
    SpannableStringBuilderSource append(@NotNull CharSequence text, @NotNull Object what, int flags);

    @NotNull
    SpannableStringBuilderSource append(@NotNull CharSequence seq, @NotNull CharacterStyle... whats);

    @NotNull
    CharSequence build();

    void clear();

    void clearSpans();

    @NotNull
    SpannableStringBuilderSource delete(int start, int end);

    @NotNull
    SpannableStringBuilderSource insert(int where, @NotNull CharSequence tb4);

    @NotNull
    SpannableStringBuilderSource insert(int where, @NotNull CharSequence tb4, int start, int end);

    @NotNull
    SpannableStringBuilderSource removeSpan(@NotNull Object what);

    @NotNull
    SpannableStringBuilderSource replace(int start, int end, @NotNull CharSequence tb4);

    @NotNull
    SpannableStringBuilderSource replace(int start, int end, @NotNull CharSequence tb4, int tbstart, int tbend);

    @NotNull
    SpannableStringBuilderSource setSpan(@NotNull Object what, int start, int end, int flags);

    @NotNull
    CharSequence subSequence(int start, int end);
}
