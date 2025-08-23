package com.expedia.bookings.androidcommon.utils.stringFetcher;

import android.text.Html;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: StringSource.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H&J&\u0010\u0006\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\bH&J3\u0010\n\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0012\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\r\"\u00020\u0001H&¢\u0006\u0002\u0010\u000eJ+\u0010\u000f\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\u0012\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\r\"\u00020\u0001H&¢\u0006\u0002\u0010\u0010J8\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00032\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\bH&J\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\b\b\u0001\u0010\u0004\u001a\u00020\u0005H&¢\u0006\u0002\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0003H&J$\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH&J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0003H&J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0012\u001a\u00020\u0003H&J\u0012\u0010\u001e\u001a\u00020\u001f2\b\b\u0001\u0010\u0004\u001a\u00020\u0005H&J\u001a\u0010\u001e\u001a\u00020\u001f2\b\b\u0001\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H&J\b\u0010 \u001a\u00020!H&J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\tH&J \u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0005H&¨\u0006%"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "", "fetch", "", "stringResource", "", "fetchWithPhrase", "map", "", "", "fetchQuantityString", "quantity", "formatArgs", "", "(II[Ljava/lang/Object;)Ljava/lang/String;", "fetchWithFormat", "(I[Ljava/lang/Object;)Ljava/lang/String;", "formatWithPhrase", "string", "charMap", "optionalCharMap", "fetchStringArray", "(I)[Ljava/lang/String;", "fromHtml", "source", "imageGetter", "Landroid/text/Html$ImageGetter;", "tagHandler", "Landroid/text/Html$TagHandler;", "stripHtml", "template", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringTemplate;", "spannableBuilder", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/SpannableStringBuilderSource;", TextNodeElement.JSON_PROPERTY_TEXT, "start", "end", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface StringSource {
    @NotNull
    String fetch(int stringResource);

    @NotNull
    String fetchQuantityString(int stringResource, int quantity, @NotNull Object... formatArgs);

    @NotNull
    String[] fetchStringArray(int stringResource);

    @NotNull
    String fetchWithFormat(int stringResource, @NotNull Object... formatArgs);

    @NotNull
    String fetchWithPhrase(int stringResource, @NotNull Map<String, ? extends CharSequence> map);

    @NotNull
    CharSequence formatWithPhrase(@NotNull String string, @NotNull Map<String, ? extends CharSequence> charMap, @NotNull Map<String, ? extends CharSequence> optionalCharMap);

    @NotNull
    CharSequence fromHtml(@NotNull String source);

    @NotNull
    CharSequence fromHtml(@NotNull String source, Html.ImageGetter imageGetter, Html.TagHandler tagHandler);

    @NotNull
    SpannableStringBuilderSource spannableBuilder();

    @NotNull
    SpannableStringBuilderSource spannableBuilder(@NotNull CharSequence text);

    @NotNull
    SpannableStringBuilderSource spannableBuilder(@NotNull CharSequence text, int start, int end);

    @NotNull
    String stripHtml(@NotNull String source);

    @NotNull
    StringTemplate template(int stringResource);

    @NotNull
    StringTemplate template(int stringResource, int quantity);

    @NotNull
    StringTemplate template(@NotNull String string);
}
