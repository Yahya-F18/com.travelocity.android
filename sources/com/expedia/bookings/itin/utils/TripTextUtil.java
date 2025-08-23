package com.expedia.bookings.itin.utils;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.HtmlCompat;
import com.expedia.bookings.fragment.LoginConfirmLogoutDialogFragment;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;

/* compiled from: TripTextUtil.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J$\u0010\u000e\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00110\u0010H\u0016J,\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00110\u0010H\u0002¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/itin/utils/TripTextUtil;", "Lcom/expedia/bookings/itin/utils/ITripTextUtil;", "<init>", "()V", "getSpannableStringForSigningOut", "", "activity", "Landroidx/appcompat/app/AppCompatActivity;", TextNodeElement.JSON_PROPERTY_TEXT, "", "getClickableSpan", "Landroid/text/style/ClickableSpan;", "getNoUnderlineSpan", "Landroid/text/style/UnderlineSpan;", "getSpannableStringForClickableInlineLink", "onUrlClick", "Lkotlin/Function1;", "", "makeLinkClickable", "spannableStringBuilder", "Landroid/text/SpannableStringBuilder;", "span", "Landroid/text/style/URLSpan;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TripTextUtil implements ITripTextUtil {
    public static final int $stable = 0;

    private final ClickableSpan getClickableSpan(final AppCompatActivity activity) {
        return new ClickableSpan() { // from class: com.expedia.bookings.itin.utils.TripTextUtil.getClickableSpan.1
            @Override // android.text.style.ClickableSpan
            public void onClick(View textView) {
                Intrinsics.checkNotNullParameter(textView, "textView");
                new LoginConfirmLogoutDialogFragment().show(activity.getSupportFragmentManager(), LoginConfirmLogoutDialogFragment.TAG);
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint ds4) {
                Intrinsics.checkNotNullParameter(ds4, "ds");
                super.updateDrawState(ds4);
                ds4.setColor(C0149a.getColor(activity, C9869R.color.app_primary));
                ds4.setUnderlineText(false);
            }
        };
    }

    private final UnderlineSpan getNoUnderlineSpan(final AppCompatActivity activity) {
        return new UnderlineSpan() { // from class: com.expedia.bookings.itin.utils.TripTextUtil.getNoUnderlineSpan.1
            @Override // android.text.style.UnderlineSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint ds4) {
                Intrinsics.checkNotNullParameter(ds4, "ds");
                super.updateDrawState(ds4);
                ds4.setColor(C0149a.getColor(activity, C18515R.color.text__secondary__text_color));
                ds4.setUnderlineText(false);
            }
        };
    }

    private final void makeLinkClickable(SpannableStringBuilder spannableStringBuilder, final URLSpan span, final Function1<? super String, Unit> onUrlClick) {
        spannableStringBuilder.setSpan(new ClickableSpan() { // from class: com.expedia.bookings.itin.utils.TripTextUtil$makeLinkClickable$clickable$1
            @Override // android.text.style.ClickableSpan
            public void onClick(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                String url = span.getURL();
                Function1<String, Unit> function1 = onUrlClick;
                Intrinsics.m123812g(url);
                function1.invoke(url);
            }
        }, spannableStringBuilder.getSpanStart(span), spannableStringBuilder.getSpanEnd(span), spannableStringBuilder.getSpanFlags(span));
        spannableStringBuilder.removeSpan(span);
    }

    @Override // com.expedia.bookings.itin.utils.ITripTextUtil
    @NotNull
    public CharSequence getSpannableStringForClickableInlineLink(@NotNull String text, @NotNull Function1<? super String, Unit> onUrlClick) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(onUrlClick, "onUrlClick");
        Spanned spannedFromHtml = HtmlCompat.INSTANCE.fromHtml(text);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannedFromHtml);
        Iterator itM123776a = ArrayIteratorKt.m123776a((URLSpan[]) spannableStringBuilder.getSpans(0, spannedFromHtml.length(), URLSpan.class));
        while (itM123776a.hasNext()) {
            URLSpan uRLSpan = (URLSpan) itM123776a.next();
            Intrinsics.m123812g(uRLSpan);
            makeLinkClickable(spannableStringBuilder, uRLSpan, onUrlClick);
        }
        return spannableStringBuilder;
    }

    @Override // com.expedia.bookings.itin.utils.ITripTextUtil
    @NotNull
    public CharSequence getSpannableStringForSigningOut(@NotNull AppCompatActivity activity, @NotNull String text) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(text, "text");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        HtmlCompat htmlCompat = HtmlCompat.INSTANCE;
        spannableStringBuilder.append((CharSequence) htmlCompat.fromHtml(text));
        URLSpan uRLSpan = ((URLSpan[]) spannableStringBuilder.getSpans(0, htmlCompat.fromHtml(text).length(), URLSpan.class))[0];
        int spanStart = spannableStringBuilder.getSpanStart(uRLSpan);
        int spanEnd = spannableStringBuilder.getSpanEnd(uRLSpan);
        spannableStringBuilder.removeSpan(uRLSpan);
        if (activity.getSupportFragmentManager().m18090D0().size() != 0) {
            spannableStringBuilder.setSpan(getClickableSpan(activity), spanStart, spanEnd, 33);
            return spannableStringBuilder;
        }
        spannableStringBuilder.setSpan(getNoUnderlineSpan(activity), spanStart, spanEnd, 33);
        return spannableStringBuilder;
    }
}
