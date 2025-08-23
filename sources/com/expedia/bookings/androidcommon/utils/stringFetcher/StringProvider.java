package com.expedia.bookings.androidcommon.utils.stringFetcher;

import android.content.Context;
import android.content.res.Resources;
import android.text.Html;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.Arrays;
import java.util.Map;
import jr3.C37921a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: StringProvider.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J$\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016J3\u0010\u0010\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00140\u0013\"\u00020\u0014H\u0016¢\u0006\u0002\u0010\u0015J)\u0010\u0016\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00140\u0013\"\u00020\u0014H\u0016¢\u0006\u0002\u0010\u0017J8\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\t2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000f0\u000e2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016J\u001b\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\u00132\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\tH\u0016J$\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\t2\b\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u0010\u0010$\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\tH\u0016J\u0010\u0010%\u001a\u00020&2\u0006\u0010\u0019\u001a\u00020\tH\u0016J\u0010\u0010%\u001a\u00020&2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010%\u001a\u00020&2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016J\b\u0010'\u001a\u00020(H\u0016J\u0010\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u000fH\u0016J \u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u000bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006,"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringProvider;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "fetch", "", "stringResource", "", "fetchWithPhrase", "map", "", "", "fetchQuantityString", "quantity", "formatArgs", "", "", "(II[Ljava/lang/Object;)Ljava/lang/String;", "fetchWithFormat", "(I[Ljava/lang/Object;)Ljava/lang/String;", "formatWithPhrase", "string", "charMap", "optionalCharMap", "fetchStringArray", "(I)[Ljava/lang/String;", "fromHtml", "source", "imageGetter", "Landroid/text/Html$ImageGetter;", "tagHandler", "Landroid/text/Html$TagHandler;", "stripHtml", "template", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringTemplate;", "spannableBuilder", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/SpannableStringBuilderSource;", TextNodeElement.JSON_PROPERTY_TEXT, "start", "end", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class StringProvider implements StringSource {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    public StringProvider(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource
    @NotNull
    public String fetch(int stringResource) {
        String string = this.context.getString(stringResource);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource
    @NotNull
    public String fetchQuantityString(int stringResource, int quantity, @NotNull Object... formatArgs) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(formatArgs, "formatArgs");
        if (formatArgs.length == 0) {
            String quantityString = this.context.getResources().getQuantityString(stringResource, quantity);
            Intrinsics.m123812g(quantityString);
            return quantityString;
        }
        String quantityString2 = this.context.getResources().getQuantityString(stringResource, quantity, Arrays.copyOf(formatArgs, formatArgs.length));
        Intrinsics.m123812g(quantityString2);
        return quantityString2;
    }

    @Override // com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource
    @NotNull
    public String[] fetchStringArray(int stringResource) throws Resources.NotFoundException {
        String[] stringArray = this.context.getResources().getStringArray(stringResource);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        return stringArray;
    }

    @Override // com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource
    @NotNull
    public String fetchWithFormat(int stringResource, @NotNull Object... formatArgs) {
        Intrinsics.checkNotNullParameter(formatArgs, "formatArgs");
        if (formatArgs.length == 0) {
            String string = this.context.getString(stringResource);
            Intrinsics.m123812g(string);
            return string;
        }
        String string2 = this.context.getString(stringResource, Arrays.copyOf(formatArgs, formatArgs.length));
        Intrinsics.m123812g(string2);
        return string2;
    }

    @Override // com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource
    @NotNull
    public String fetchWithPhrase(int stringResource, @NotNull Map<String, ? extends CharSequence> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        C37921a c37921aM113651c = C37921a.m113651c(this.context, stringResource);
        for (Map.Entry<String, ? extends CharSequence> entry : map.entrySet()) {
            c37921aM113651c.m113662l(entry.getKey(), entry.getValue());
        }
        return c37921aM113651c.m113657b().toString();
    }

    @Override // com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource
    @NotNull
    public CharSequence formatWithPhrase(@NotNull String string, @NotNull Map<String, ? extends CharSequence> charMap, @NotNull Map<String, ? extends CharSequence> optionalCharMap) {
        Intrinsics.checkNotNullParameter(string, "string");
        Intrinsics.checkNotNullParameter(charMap, "charMap");
        Intrinsics.checkNotNullParameter(optionalCharMap, "optionalCharMap");
        C37921a c37921aM113653e = C37921a.m113653e(string);
        for (Map.Entry<String, ? extends CharSequence> entry : charMap.entrySet()) {
            c37921aM113653e.m113662l(entry.getKey(), entry.getValue());
        }
        for (Map.Entry<String, ? extends CharSequence> entry2 : optionalCharMap.entrySet()) {
            c37921aM113653e.m113664n(entry2.getKey(), entry2.getValue());
        }
        CharSequence charSequenceM113657b = c37921aM113653e.m113657b();
        Intrinsics.checkNotNullExpressionValue(charSequenceM113657b, "format(...)");
        return charSequenceM113657b;
    }

    @Override // com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource
    @NotNull
    public CharSequence fromHtml(@NotNull String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return HtmlCompat.INSTANCE.fromHtml(source);
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @Override // com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource
    @NotNull
    public SpannableStringBuilderSource spannableBuilder() {
        return new SpannableStringBuilderProvider();
    }

    @Override // com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource
    @NotNull
    public String stripHtml(@NotNull String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return HtmlCompat.INSTANCE.stripHtml(source);
    }

    @Override // com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource
    @NotNull
    public StringTemplate template(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        return new StringTemplate(this, string);
    }

    @Override // com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource
    @NotNull
    public CharSequence fromHtml(@NotNull String source, Html.ImageGetter imageGetter, Html.TagHandler tagHandler) {
        Intrinsics.checkNotNullParameter(source, "source");
        return HtmlCompat.INSTANCE.fromHtml(source, imageGetter, tagHandler);
    }

    @Override // com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource
    @NotNull
    public SpannableStringBuilderSource spannableBuilder(@NotNull CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new SpannableStringBuilderProvider(text);
    }

    @Override // com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource
    @NotNull
    public StringTemplate template(int stringResource) {
        return new StringTemplate(this, stringResource);
    }

    @Override // com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource
    @NotNull
    public SpannableStringBuilderSource spannableBuilder(@NotNull CharSequence text, int start, int end) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new SpannableStringBuilderProvider(text, start, end);
    }

    @Override // com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource
    @NotNull
    public StringTemplate template(int stringResource, int quantity) {
        return new StringTemplate(this, stringResource, quantity);
    }
}
