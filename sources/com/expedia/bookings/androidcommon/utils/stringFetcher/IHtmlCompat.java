package com.expedia.bookings.androidcommon.utils.stringFetcher;

import android.text.Html;
import android.text.Spanned;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: IHtmlCompat.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005H&J$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH&¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/stringFetcher/IHtmlCompat;", "", "fromHtml", "Landroid/text/Spanned;", "source", "", "stripHtml", "imageGetter", "Landroid/text/Html$ImageGetter;", "tagHandler", "Landroid/text/Html$TagHandler;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface IHtmlCompat {
    @NotNull
    Spanned fromHtml(@NotNull String source);

    @NotNull
    Spanned fromHtml(@NotNull String source, Html.ImageGetter imageGetter, Html.TagHandler tagHandler);

    @NotNull
    String stripHtml(@NotNull String source);
}
