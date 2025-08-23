package com.expedia.bookings.androidcommon.utils.stringFetcher;

import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SpannableStringBuilderProvider.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\tB\t\b\u0016¢\u0006\u0004\b\u0007\u0010\nJ(\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0003H\u0016J\u0018\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0010\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0016J \u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0005H\u0016J \u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0010\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0015H\u0016J)\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u00032\u0012\u0010\u0017\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00190\u0018\"\u00020\u0019H\u0016¢\u0006\u0002\u0010\u001aJ1\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00052\u0012\u0010\u0017\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00190\u0018\"\u00020\u0019H\u0016¢\u0006\u0002\u0010\u001bJ \u0010\u001c\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0003H\u0016J0\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0005H\u0016J(\u0010\u001f\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005H\u0016J\u0010\u0010 \u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0018\u0010!\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020#H\u0016J\b\u0010%\u001a\u00020\u0003H\u0016R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/stringFetcher/SpannableStringBuilderProvider;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/SpannableStringBuilderSource;", TextNodeElement.JSON_PROPERTY_TEXT, "", "start", "", "end", "<init>", "(Ljava/lang/CharSequence;II)V", "(Ljava/lang/CharSequence;)V", "()V", "builder", "Landroid/text/SpannableStringBuilder;", "insert", "where", "tb", "delete", "append", "what", "", "flags", "", "seq", "whats", "", "Landroid/text/style/CharacterStyle;", "(Ljava/lang/CharSequence;[Landroid/text/style/CharacterStyle;)Lcom/expedia/bookings/androidcommon/utils/stringFetcher/SpannableStringBuilderSource;", "(Ljava/lang/CharSequence;I[Landroid/text/style/CharacterStyle;)Lcom/expedia/bookings/androidcommon/utils/stringFetcher/SpannableStringBuilderSource;", "replace", "tbstart", "tbend", "setSpan", "removeSpan", "subSequence", "clear", "", "clearSpans", "build", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class SpannableStringBuilderProvider implements SpannableStringBuilderSource {
    public static final int $stable = 8;

    @NotNull
    private final SpannableStringBuilder builder;

    public SpannableStringBuilderProvider(@NotNull CharSequence text, int i14, int i15) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.builder = new SpannableStringBuilder(text, i14, i15);
    }

    @Override // com.expedia.bookings.androidcommon.utils.stringFetcher.SpannableStringBuilderSource
    @NotNull
    public SpannableStringBuilderSource append(@NotNull CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.builder.append(text);
        return this;
    }

    @Override // com.expedia.bookings.androidcommon.utils.stringFetcher.SpannableStringBuilderSource
    @NotNull
    public CharSequence build() {
        return this.builder;
    }

    @Override // com.expedia.bookings.androidcommon.utils.stringFetcher.SpannableStringBuilderSource
    public void clear() {
        this.builder.clear();
    }

    @Override // com.expedia.bookings.androidcommon.utils.stringFetcher.SpannableStringBuilderSource
    public void clearSpans() {
        this.builder.clearSpans();
    }

    @Override // com.expedia.bookings.androidcommon.utils.stringFetcher.SpannableStringBuilderSource
    @NotNull
    public SpannableStringBuilderSource delete(int start, int end) {
        this.builder.delete(start, end);
        return this;
    }

    @Override // com.expedia.bookings.androidcommon.utils.stringFetcher.SpannableStringBuilderSource
    @NotNull
    public SpannableStringBuilderSource insert(int where, @NotNull CharSequence tb4, int start, int end) {
        Intrinsics.checkNotNullParameter(tb4, "tb");
        this.builder.insert(where, tb4, start, end);
        return this;
    }

    @Override // com.expedia.bookings.androidcommon.utils.stringFetcher.SpannableStringBuilderSource
    @NotNull
    public SpannableStringBuilderSource removeSpan(@NotNull Object what) {
        Intrinsics.checkNotNullParameter(what, "what");
        this.builder.removeSpan(what);
        return this;
    }

    @Override // com.expedia.bookings.androidcommon.utils.stringFetcher.SpannableStringBuilderSource
    @NotNull
    public SpannableStringBuilderSource replace(int start, int end, @NotNull CharSequence tb4) {
        Intrinsics.checkNotNullParameter(tb4, "tb");
        this.builder.replace(start, end, tb4);
        return this;
    }

    @Override // com.expedia.bookings.androidcommon.utils.stringFetcher.SpannableStringBuilderSource
    @NotNull
    public SpannableStringBuilderSource setSpan(@NotNull Object what, int start, int end, int flags) {
        Intrinsics.checkNotNullParameter(what, "what");
        this.builder.setSpan(what, start, end, flags);
        return this;
    }

    @Override // com.expedia.bookings.androidcommon.utils.stringFetcher.SpannableStringBuilderSource
    @NotNull
    public CharSequence subSequence(int start, int end) {
        CharSequence charSequenceSubSequence = this.builder.subSequence(start, end);
        Intrinsics.checkNotNullExpressionValue(charSequenceSubSequence, "subSequence(...)");
        return charSequenceSubSequence;
    }

    @Override // com.expedia.bookings.androidcommon.utils.stringFetcher.SpannableStringBuilderSource
    @NotNull
    public SpannableStringBuilderSource append(@NotNull CharSequence text, @NotNull Object what, int flags) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(what, "what");
        this.builder.append(text, what, flags);
        return this;
    }

    @Override // com.expedia.bookings.androidcommon.utils.stringFetcher.SpannableStringBuilderSource
    @NotNull
    public SpannableStringBuilderSource insert(int where, @NotNull CharSequence tb4) {
        Intrinsics.checkNotNullParameter(tb4, "tb");
        this.builder.insert(where, tb4);
        return this;
    }

    @Override // com.expedia.bookings.androidcommon.utils.stringFetcher.SpannableStringBuilderSource
    @NotNull
    public SpannableStringBuilderSource replace(int start, int end, @NotNull CharSequence tb4, int tbstart, int tbend) {
        Intrinsics.checkNotNullParameter(tb4, "tb");
        this.builder.replace(start, end, tb4, tbstart, tbend);
        return this;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SpannableStringBuilderProvider(@NotNull CharSequence text) {
        this(text, 0, text.length());
        Intrinsics.checkNotNullParameter(text, "text");
    }

    @Override // com.expedia.bookings.androidcommon.utils.stringFetcher.SpannableStringBuilderSource
    @NotNull
    public SpannableStringBuilderSource append(@NotNull CharSequence text, int start, int end) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.builder.append(text, start, end);
        return this;
    }

    public SpannableStringBuilderProvider() {
        this("");
    }

    @Override // com.expedia.bookings.androidcommon.utils.stringFetcher.SpannableStringBuilderSource
    @NotNull
    public SpannableStringBuilderSource append(char text) {
        this.builder.append(text);
        return this;
    }

    @Override // com.expedia.bookings.androidcommon.utils.stringFetcher.SpannableStringBuilderSource
    @NotNull
    public SpannableStringBuilderSource append(@NotNull CharSequence seq, @NotNull CharacterStyle... whats) {
        Intrinsics.checkNotNullParameter(seq, "seq");
        Intrinsics.checkNotNullParameter(whats, "whats");
        return append(seq, 0, (CharacterStyle[]) Arrays.copyOf(whats, whats.length));
    }

    @Override // com.expedia.bookings.androidcommon.utils.stringFetcher.SpannableStringBuilderSource
    @NotNull
    public SpannableStringBuilderSource append(@NotNull CharSequence seq, int flags, @NotNull CharacterStyle... whats) {
        Intrinsics.checkNotNullParameter(seq, "seq");
        Intrinsics.checkNotNullParameter(whats, "whats");
        int length = this.builder.length();
        int length2 = seq.length() + length;
        this.builder.append(seq);
        for (CharacterStyle characterStyle : whats) {
            this.builder.setSpan(characterStyle, length, length2, flags);
        }
        return this;
    }
}
