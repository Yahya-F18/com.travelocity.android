package com.expedia.bookings.widget;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import com.expedia.android.design.C9671R;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.utils.TypefaceSpan;
import com.expediagroup.egds.tokens.AbstractC18527l;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ol3.C57927b;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;

/* compiled from: UDSAlertDialogBuilder.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\bJ\u001d\u0010\r\u001a\u00020\f*\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\r\u001a\u00020\f*\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0011J\u001b\u0010\u0013\u001a\u00020\f*\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0016\u001a\u00020\u00012\b\u0010\u0018\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0019J'\u0010\u0016\u001a\u00020\u00012\b\u0010\u0018\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\u0017J\u0019\u0010\u001c\u001a\u00020\u00012\b\u0010\u001d\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u001c\u0010\u0019J#\u0010!\u001a\u00020\u00012\b\u0010\u001e\u001a\u0004\u0018\u00010\t2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b!\u0010\"J!\u0010!\u001a\u00020\u00012\u0006\u0010#\u001a\u00020\u00042\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b!\u0010$J!\u0010%\u001a\u00020\u00012\u0006\u0010#\u001a\u00020\u00042\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b%\u0010$J#\u0010%\u001a\u00020\u00012\b\u0010\u001e\u001a\u0004\u0018\u00010\t2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b%\u0010\"J!\u0010&\u001a\u00020\u00012\u0006\u0010#\u001a\u00020\u00042\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b&\u0010$J#\u0010&\u001a\u00020\u00012\b\u0010\u001e\u001a\u0004\u0018\u00010\t2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b&\u0010\"¨\u0006'"}, m122960d2 = {"Lcom/expedia/bookings/widget/UDSAlertDialogBuilder;", "Lol3/b;", "Landroid/content/Context;", "context", "", "themeResId", "<init>", "(Landroid/content/Context;I)V", "(Landroid/content/Context;)V", "", "Landroid/graphics/Typeface;", "typeface", "Landroid/text/SpannableString;", "withTypeface", "(Ljava/lang/CharSequence;Landroid/graphics/Typeface;)Landroid/text/SpannableString;", "start", "end", "(Ljava/lang/CharSequence;Landroid/graphics/Typeface;II)Landroid/text/SpannableString;", "colorResId", "withFontColor", "(Landroid/text/SpannableString;I)Landroid/text/SpannableString;", "messageId", "setMessage", "(I)Lol3/b;", GrowthMobileProviderImpl.MESSAGE, "(Ljava/lang/CharSequence;)Lol3/b;", "(Ljava/lang/CharSequence;II)Lol3/b;", "titleId", "setTitle", "title", TextNodeElement.JSON_PROPERTY_TEXT, "Landroid/content/DialogInterface$OnClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setPositiveButton", "(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Lol3/b;", "textId", "(ILandroid/content/DialogInterface$OnClickListener;)Lol3/b;", "setNegativeButton", "setNeutralButton", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class UDSAlertDialogBuilder extends C57927b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UDSAlertDialogBuilder(@NotNull Context context, int i14) {
        super(context, i14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final SpannableString withFontColor(SpannableString spannableString, int i14) {
        spannableString.setSpan(new ForegroundColorSpan(C0149a.getColor(getContext(), i14)), 0, spannableString.length(), 33);
        return spannableString;
    }

    private final SpannableString withTypeface(CharSequence charSequence, Typeface typeface) {
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new TypefaceSpan(typeface), 0, spannableString.length(), 33);
        return spannableString;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UDSAlertDialogBuilder(@NotNull Context context) {
        this(context, C9671R.style.UDSAlertDialog);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final SpannableString withTypeface(CharSequence charSequence, Typeface typeface, int i14, int i15) {
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new TypefaceSpan(typeface), i14, i15, 33);
        return spannableString;
    }

    @Override // ol3.C57927b, androidx.appcompat.app.DialogInterfaceC1561c.a
    @NotNull
    public C57927b setMessage(int messageId) {
        String string = getContext().getString(messageId);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C57927b message = super.setMessage((CharSequence) withFontColor(withTypeface(string, new AbstractC18527l.d(context).getTypeface()), C18515R.color.dialog__body__text_color));
        Intrinsics.checkNotNullExpressionValue(message, "setMessage(...)");
        return message;
    }

    @Override // ol3.C57927b, androidx.appcompat.app.DialogInterfaceC1561c.a
    @NotNull
    public C57927b setNegativeButton(int textId, DialogInterface.OnClickListener listener) {
        String string = getContext().getString(textId);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C57927b negativeButton = super.setNegativeButton((CharSequence) withTypeface(string, new AbstractC18527l.c(context).getTypeface()), listener);
        Intrinsics.checkNotNullExpressionValue(negativeButton, "setNegativeButton(...)");
        return negativeButton;
    }

    @Override // ol3.C57927b, androidx.appcompat.app.DialogInterfaceC1561c.a
    @NotNull
    public C57927b setNeutralButton(int textId, DialogInterface.OnClickListener listener) {
        String string = getContext().getString(textId);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C57927b neutralButton = super.setNeutralButton((CharSequence) withTypeface(string, new AbstractC18527l.c(context).getTypeface()), listener);
        Intrinsics.checkNotNullExpressionValue(neutralButton, "setNeutralButton(...)");
        return neutralButton;
    }

    @Override // ol3.C57927b, androidx.appcompat.app.DialogInterfaceC1561c.a
    @NotNull
    public C57927b setPositiveButton(CharSequence text, DialogInterface.OnClickListener listener) {
        SpannableString spannableStringWithTypeface;
        if (text != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            spannableStringWithTypeface = withTypeface(text, new AbstractC18527l.c(context).getTypeface());
        } else {
            spannableStringWithTypeface = null;
        }
        C57927b positiveButton = super.setPositiveButton((CharSequence) spannableStringWithTypeface, listener);
        Intrinsics.checkNotNullExpressionValue(positiveButton, "setPositiveButton(...)");
        return positiveButton;
    }

    @Override // ol3.C57927b, androidx.appcompat.app.DialogInterfaceC1561c.a
    @NotNull
    public C57927b setTitle(int titleId) {
        String string = getContext().getString(titleId);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C57927b title = super.setTitle((CharSequence) withFontColor(withTypeface(string, new AbstractC18527l.c(context).getTypeface()), C18515R.color.text_emphasis));
        Intrinsics.checkNotNullExpressionValue(title, "setTitle(...)");
        return title;
    }

    @Override // ol3.C57927b, androidx.appcompat.app.DialogInterfaceC1561c.a
    @NotNull
    public C57927b setNegativeButton(CharSequence text, DialogInterface.OnClickListener listener) {
        SpannableString spannableStringWithTypeface;
        if (text != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            spannableStringWithTypeface = withTypeface(text, new AbstractC18527l.c(context).getTypeface());
        } else {
            spannableStringWithTypeface = null;
        }
        C57927b negativeButton = super.setNegativeButton((CharSequence) spannableStringWithTypeface, listener);
        Intrinsics.checkNotNullExpressionValue(negativeButton, "setNegativeButton(...)");
        return negativeButton;
    }

    @Override // ol3.C57927b, androidx.appcompat.app.DialogInterfaceC1561c.a
    @NotNull
    public C57927b setNeutralButton(CharSequence text, DialogInterface.OnClickListener listener) {
        SpannableString spannableStringWithTypeface;
        if (text != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            spannableStringWithTypeface = withTypeface(text, new AbstractC18527l.c(context).getTypeface());
        } else {
            spannableStringWithTypeface = null;
        }
        C57927b neutralButton = super.setNeutralButton((CharSequence) spannableStringWithTypeface, listener);
        Intrinsics.checkNotNullExpressionValue(neutralButton, "setNeutralButton(...)");
        return neutralButton;
    }

    @Override // ol3.C57927b, androidx.appcompat.app.DialogInterfaceC1561c.a
    @NotNull
    public C57927b setPositiveButton(int textId, DialogInterface.OnClickListener listener) {
        String string = getContext().getString(textId);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C57927b positiveButton = super.setPositiveButton((CharSequence) withTypeface(string, new AbstractC18527l.c(context).getTypeface()), listener);
        Intrinsics.checkNotNullExpressionValue(positiveButton, "setPositiveButton(...)");
        return positiveButton;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0021  */
    @Override // ol3.C57927b, androidx.appcompat.app.DialogInterfaceC1561c.a
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ol3.C57927b setMessage(java.lang.CharSequence r4) {
        /*
            r3 = this;
            if (r4 == 0) goto L21
            com.expediagroup.egds.tokens.l$d r0 = new com.expediagroup.egds.tokens.l$d
            android.content.Context r1 = r3.getContext()
            java.lang.String r2 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            r0.<init>(r1)
            android.graphics.Typeface r0 = r0.getTypeface()
            android.text.SpannableString r4 = r3.withTypeface(r4, r0)
            if (r4 == 0) goto L21
            int r0 = com.expediagroup.egds.tokens.C18515R.color.dialog__body__text_color
            android.text.SpannableString r4 = r3.withFontColor(r4, r0)
            goto L22
        L21:
            r4 = 0
        L22:
            ol3.b r3 = super.setMessage(r4)
            java.lang.String r4 = "setMessage(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.widget.UDSAlertDialogBuilder.setMessage(java.lang.CharSequence):ol3.b");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0021  */
    @Override // ol3.C57927b, androidx.appcompat.app.DialogInterfaceC1561c.a
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ol3.C57927b setTitle(java.lang.CharSequence r4) {
        /*
            r3 = this;
            if (r4 == 0) goto L21
            com.expediagroup.egds.tokens.l$c r0 = new com.expediagroup.egds.tokens.l$c
            android.content.Context r1 = r3.getContext()
            java.lang.String r2 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            r0.<init>(r1)
            android.graphics.Typeface r0 = r0.getTypeface()
            android.text.SpannableString r4 = r3.withTypeface(r4, r0)
            if (r4 == 0) goto L21
            int r0 = com.expediagroup.egds.tokens.C18515R.color.text_emphasis
            android.text.SpannableString r4 = r3.withFontColor(r4, r0)
            goto L22
        L21:
            r4 = 0
        L22:
            ol3.b r3 = super.setTitle(r4)
            java.lang.String r4 = "setTitle(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.widget.UDSAlertDialogBuilder.setTitle(java.lang.CharSequence):ol3.b");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0021  */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final ol3.C57927b setMessage(java.lang.CharSequence r4, int r5, int r6) {
        /*
            r3 = this;
            if (r4 == 0) goto L21
            com.expediagroup.egds.tokens.l$a r0 = new com.expediagroup.egds.tokens.l$a
            android.content.Context r1 = r3.getContext()
            java.lang.String r2 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            r0.<init>(r1)
            android.graphics.Typeface r0 = r0.getTypeface()
            android.text.SpannableString r4 = r3.withTypeface(r4, r0, r5, r6)
            if (r4 == 0) goto L21
            int r5 = com.expediagroup.egds.tokens.C18515R.color.dialog__body__text_color
            android.text.SpannableString r4 = r3.withFontColor(r4, r5)
            goto L22
        L21:
            r4 = 0
        L22:
            ol3.b r3 = super.setMessage(r4)
            java.lang.String r4 = "setMessage(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.widget.UDSAlertDialogBuilder.setMessage(java.lang.CharSequence, int, int):ol3.b");
    }
}
