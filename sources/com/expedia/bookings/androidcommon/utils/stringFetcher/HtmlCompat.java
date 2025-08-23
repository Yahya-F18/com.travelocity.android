package com.expedia.bookings.androidcommon.utils.stringFetcher;

import android.text.Html;
import android.text.Spanned;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HtmlCompat.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\tH\u0016J$\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/stringFetcher/HtmlCompat;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/IHtmlCompat;", "<init>", "()V", "htmlObject", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/HtmlCompat$HtmlCompatNougat;", "fromHtml", "Landroid/text/Spanned;", "source", "", "stripHtml", "imageGetter", "Landroid/text/Html$ImageGetter;", "tagHandler", "Landroid/text/Html$TagHandler;", "HtmlCompatNougat", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class HtmlCompat implements IHtmlCompat {
    public static final int $stable = 0;

    @NotNull
    public static final HtmlCompat INSTANCE = new HtmlCompat();

    @NotNull
    private static final HtmlCompatNougat htmlObject = new HtmlCompatNougat();

    /* compiled from: HtmlCompat.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/stringFetcher/HtmlCompat$HtmlCompatNougat;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/IHtmlCompat;", "<init>", "()V", "fromHtml", "Landroid/text/Spanned;", "source", "", "stripHtml", "imageGetter", "Landroid/text/Html$ImageGetter;", "tagHandler", "Landroid/text/Html$TagHandler;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class HtmlCompatNougat implements IHtmlCompat {
        public static final int $stable = 0;

        @Override // com.expedia.bookings.androidcommon.utils.stringFetcher.IHtmlCompat
        @NotNull
        public Spanned fromHtml(@NotNull String source) {
            Intrinsics.checkNotNullParameter(source, "source");
            Spanned spannedFromHtml = Html.fromHtml(source, 0);
            Intrinsics.checkNotNullExpressionValue(spannedFromHtml, "fromHtml(...)");
            return spannedFromHtml;
        }

        @Override // com.expedia.bookings.androidcommon.utils.stringFetcher.IHtmlCompat
        @NotNull
        public String stripHtml(@NotNull String source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return fromHtml(source).toString();
        }

        @Override // com.expedia.bookings.androidcommon.utils.stringFetcher.IHtmlCompat
        @NotNull
        public Spanned fromHtml(@NotNull String source, Html.ImageGetter imageGetter, Html.TagHandler tagHandler) {
            Intrinsics.checkNotNullParameter(source, "source");
            Spanned spannedFromHtml = Html.fromHtml(source, 0, imageGetter, tagHandler);
            Intrinsics.checkNotNullExpressionValue(spannedFromHtml, "fromHtml(...)");
            return spannedFromHtml;
        }
    }

    private HtmlCompat() {
    }

    @Override // com.expedia.bookings.androidcommon.utils.stringFetcher.IHtmlCompat
    @NotNull
    public Spanned fromHtml(@NotNull String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return htmlObject.fromHtml(source);
    }

    @Override // com.expedia.bookings.androidcommon.utils.stringFetcher.IHtmlCompat
    @NotNull
    public String stripHtml(@NotNull String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return htmlObject.stripHtml(source);
    }

    @Override // com.expedia.bookings.androidcommon.utils.stringFetcher.IHtmlCompat
    @NotNull
    public Spanned fromHtml(@NotNull String source, Html.ImageGetter imageGetter, Html.TagHandler tagHandler) {
        Intrinsics.checkNotNullParameter(source, "source");
        return htmlObject.fromHtml(source, imageGetter, tagHandler);
    }
}
