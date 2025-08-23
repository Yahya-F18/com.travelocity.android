package com.expedia.account.util;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ForegroundColorSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import android.view.View;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.HtmlCompat;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringTemplate;
import com.expediagroup.egds.tokens.C18515R;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClickableSpanUtil.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001 B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ<\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\r2\"\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000fj\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010`\u00112\u0006\u0010\u0012\u001a\u00020\u0013J \u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J(\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\rH\u0002J(\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\rH\u0002J\u0018\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, m122960d2 = {"Lcom/expedia/account/util/ClickableSpanUtil;", "", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "fetchResources", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "egWebViewLauncher", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;)V", "getClickableSpan", "Landroid/text/SpannableStringBuilder;", "template", "", "phrases", "Ljava/util/LinkedHashMap;", "", "Lkotlin/collections/LinkedHashMap;", "isRequired", "", "getSpannableTextByColor", "statement", "color", "setClick", "", "textSpan", "span", "Landroid/text/style/URLSpan;", "start", "end", "setColorAndRemoveUnderline", "setRequiredIfApplicable", "ClickableSpan", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class ClickableSpanUtil {
    public static final int $stable = 8;

    @NotNull
    private final EGWebViewLauncher egWebViewLauncher;

    @NotNull
    private final IFetchResources fetchResources;

    @NotNull
    private final com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource stringSource;

    /* compiled from: ClickableSpanUtil.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"Lcom/expedia/account/util/ClickableSpanUtil$ClickableSpan;", "Landroid/text/style/URLSpan;", "url", "", "title", "egWebViewLauncher", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;)V", "onClick", "", "widget", "Landroid/view/View;", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ClickableSpan extends URLSpan {
        public static final int $stable = 8;

        @NotNull
        private final EGWebViewLauncher egWebViewLauncher;

        @NotNull
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ClickableSpan(@NotNull String url, @NotNull String title, @NotNull EGWebViewLauncher egWebViewLauncher) {
            super(url);
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(egWebViewLauncher, "egWebViewLauncher");
            this.title = title;
            this.egWebViewLauncher = egWebViewLauncher;
        }

        @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
        public void onClick(@NotNull View widget) {
            Intrinsics.checkNotNullParameter(widget, "widget");
            EGWebViewLauncher eGWebViewLauncher = this.egWebViewLauncher;
            Context context = widget.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            String str = this.title;
            String url = getURL();
            Intrinsics.checkNotNullExpressionValue(url, "getURL(...)");
            EGWebViewLauncher.DefaultImpls.launchWebViewActivityWithStringTitle$default(eGWebViewLauncher, context, str, url, null, false, false, false, false, false, false, 1008, null);
        }
    }

    public ClickableSpanUtil(@NotNull com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource stringSource, @NotNull IFetchResources fetchResources, @NotNull EGWebViewLauncher egWebViewLauncher) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(fetchResources, "fetchResources");
        Intrinsics.checkNotNullParameter(egWebViewLauncher, "egWebViewLauncher");
        this.stringSource = stringSource;
        this.fetchResources = fetchResources;
        this.egWebViewLauncher = egWebViewLauncher;
    }

    private final SpannableStringBuilder getSpannableTextByColor(String statement, int color, boolean isRequired) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        HtmlCompat htmlCompat = HtmlCompat.INSTANCE;
        spannableStringBuilder.append(htmlCompat.fromHtml(statement));
        Iterator itM123776a = ArrayIteratorKt.m123776a((URLSpan[]) spannableStringBuilder.getSpans(0, htmlCompat.fromHtml(statement).length(), URLSpan.class));
        while (itM123776a.hasNext()) {
            URLSpan uRLSpan = (URLSpan) itM123776a.next();
            int spanStart = spannableStringBuilder.getSpanStart(uRLSpan);
            int spanEnd = spannableStringBuilder.getSpanEnd(uRLSpan);
            Intrinsics.m123812g(uRLSpan);
            setClick(spannableStringBuilder, uRLSpan, spanStart, spanEnd);
            setColorAndRemoveUnderline(spannableStringBuilder, color, spanStart, spanEnd);
        }
        setRequiredIfApplicable(isRequired, spannableStringBuilder);
        return spannableStringBuilder;
    }

    private final void setClick(SpannableStringBuilder textSpan, URLSpan span, int start, int end) {
        textSpan.removeSpan(span);
        String url = span.getURL();
        Intrinsics.checkNotNullExpressionValue(url, "getURL(...)");
        textSpan.setSpan(new ClickableSpan(url, textSpan.subSequence(start, end).toString(), this.egWebViewLauncher), start, end, 0);
    }

    private final void setColorAndRemoveUnderline(SpannableStringBuilder textSpan, int color, int start, int end) {
        textSpan.setSpan(new ForegroundColorSpan(color), start, end, 33);
        textSpan.setSpan(new UnderlineSpan() { // from class: com.expedia.account.util.ClickableSpanUtil.setColorAndRemoveUnderline.1
            @Override // android.text.style.UnderlineSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint ds4) {
                Intrinsics.checkNotNullParameter(ds4, "ds");
                super.updateDrawState(ds4);
                ds4.setUnderlineText(false);
            }
        }, start, end, 0);
    }

    private final void setRequiredIfApplicable(boolean isRequired, SpannableStringBuilder textSpan) {
        if (isRequired) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
            spannableStringBuilder.setSpan(new ForegroundColorSpan(this.fetchResources.color(C18515R.color.accent__5)), 0, 1, 33);
            textSpan.append((CharSequence) spannableStringBuilder);
        }
    }

    @NotNull
    public final SpannableStringBuilder getClickableSpan(int template, @NotNull LinkedHashMap<String, String> phrases, boolean isRequired) {
        Intrinsics.checkNotNullParameter(phrases, "phrases");
        StringTemplate stringTemplateTemplate = this.stringSource.template(template);
        for (Map.Entry<String, String> entry : phrases.entrySet()) {
            stringTemplateTemplate.put(entry.getKey(), entry.getValue());
        }
        return getSpannableTextByColor(stringTemplateTemplate.format().toString(), this.fetchResources.color(C18515R.color.accent__2), isRequired);
    }
}
