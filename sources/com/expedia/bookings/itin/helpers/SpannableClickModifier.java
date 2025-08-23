package com.expedia.bookings.itin.helpers;

import android.text.SpannableString;
import android.text.style.ClickableSpan;
import android.view.View;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SpannableClickModifier.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\nB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/itin/helpers/SpannableClickModifier;", "", "<init>", "()V", "modify", "", "charSequence", "injectedOnClick", "Lkotlin/Function0;", "", "InjectableClickableSpan", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SpannableClickModifier {
    public static final int $stable = 0;

    /* compiled from: SpannableClickModifier.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/itin/helpers/SpannableClickModifier$InjectableClickableSpan;", "Landroid/text/style/ClickableSpan;", "oldSpan", "injectedOnClick", "Lkotlin/Function0;", "", "<init>", "(Landroid/text/style/ClickableSpan;Lkotlin/jvm/functions/Function0;)V", "onClick", "widget", "Landroid/view/View;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class InjectableClickableSpan extends ClickableSpan {

        @NotNull
        private final Function0<Unit> injectedOnClick;

        @NotNull
        private final ClickableSpan oldSpan;

        public InjectableClickableSpan(@NotNull ClickableSpan oldSpan, @NotNull Function0<Unit> injectedOnClick) {
            Intrinsics.checkNotNullParameter(oldSpan, "oldSpan");
            Intrinsics.checkNotNullParameter(injectedOnClick, "injectedOnClick");
            this.oldSpan = oldSpan;
            this.injectedOnClick = injectedOnClick;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NotNull View widget) {
            Intrinsics.checkNotNullParameter(widget, "widget");
            this.injectedOnClick.invoke();
            this.oldSpan.onClick(widget);
        }
    }

    @NotNull
    public final CharSequence modify(@NotNull CharSequence charSequence, @NotNull Function0<Unit> injectedOnClick) {
        Intrinsics.checkNotNullParameter(charSequence, "charSequence");
        Intrinsics.checkNotNullParameter(injectedOnClick, "injectedOnClick");
        SpannableString spannableString = new SpannableString(charSequence);
        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannableString.getSpans(0, spannableString.length(), ClickableSpan.class);
        Intrinsics.m123812g(clickableSpanArr);
        for (ClickableSpan clickableSpan : clickableSpanArr) {
            int spanStart = spannableString.getSpanStart(clickableSpan);
            int spanEnd = spannableString.getSpanEnd(clickableSpan);
            spannableString.removeSpan(clickableSpan);
            Intrinsics.m123812g(clickableSpan);
            spannableString.setSpan(new InjectableClickableSpan(clickableSpan, injectedOnClick), spanStart, spanEnd, 0);
        }
        return spannableString;
    }
}
