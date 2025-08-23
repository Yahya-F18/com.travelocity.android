package com.expedia.android.design.component.dialog;

import android.graphics.drawable.Drawable;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DialogContent.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J9\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, m122960d2 = {"Lcom/expedia/android/design/component/dialog/DialogButton;", "", "style", "Lcom/expedia/android/design/component/dialog/DialogButtonStyle;", TextNodeElement.JSON_PROPERTY_TEXT, "", "iconDrawable", "Landroid/graphics/drawable/Drawable;", "completion", "Lkotlin/Function0;", "", "<init>", "(Lcom/expedia/android/design/component/dialog/DialogButtonStyle;Ljava/lang/String;Landroid/graphics/drawable/Drawable;Lkotlin/jvm/functions/Function0;)V", "getStyle", "()Lcom/expedia/android/design/component/dialog/DialogButtonStyle;", "getText", "()Ljava/lang/String;", "getIconDrawable", "()Landroid/graphics/drawable/Drawable;", "getCompletion", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class DialogButton {

    @NotNull
    private final Function0<Unit> completion;
    private final Drawable iconDrawable;

    @NotNull
    private final DialogButtonStyle style;

    @NotNull
    private final String text;

    public DialogButton(@NotNull DialogButtonStyle style, @NotNull String text, Drawable drawable, @NotNull Function0<Unit> completion) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(completion, "completion");
        this.style = style;
        this.text = text;
        this.iconDrawable = drawable;
        this.completion = completion;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DialogButton copy$default(DialogButton dialogButton, DialogButtonStyle dialogButtonStyle, String str, Drawable drawable, Function0 function0, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            dialogButtonStyle = dialogButton.style;
        }
        if ((i14 & 2) != 0) {
            str = dialogButton.text;
        }
        if ((i14 & 4) != 0) {
            drawable = dialogButton.iconDrawable;
        }
        if ((i14 & 8) != 0) {
            function0 = dialogButton.completion;
        }
        return dialogButton.copy(dialogButtonStyle, str, drawable, function0);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final DialogButtonStyle getStyle() {
        return this.style;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component3, reason: from getter */
    public final Drawable getIconDrawable() {
        return this.iconDrawable;
    }

    @NotNull
    public final Function0<Unit> component4() {
        return this.completion;
    }

    @NotNull
    public final DialogButton copy(@NotNull DialogButtonStyle style, @NotNull String text, Drawable iconDrawable, @NotNull Function0<Unit> completion) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(completion, "completion");
        return new DialogButton(style, text, iconDrawable, completion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DialogButton)) {
            return false;
        }
        DialogButton dialogButton = (DialogButton) other;
        return this.style == dialogButton.style && Intrinsics.m123810e(this.text, dialogButton.text) && Intrinsics.m123810e(this.iconDrawable, dialogButton.iconDrawable) && Intrinsics.m123810e(this.completion, dialogButton.completion);
    }

    @NotNull
    public final Function0<Unit> getCompletion() {
        return this.completion;
    }

    public final Drawable getIconDrawable() {
        return this.iconDrawable;
    }

    @NotNull
    public final DialogButtonStyle getStyle() {
        return this.style;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        int iHashCode = ((this.style.hashCode() * 31) + this.text.hashCode()) * 31;
        Drawable drawable = this.iconDrawable;
        return ((iHashCode + (drawable == null ? 0 : drawable.hashCode())) * 31) + this.completion.hashCode();
    }

    @NotNull
    public String toString() {
        return "DialogButton(style=" + this.style + ", text=" + this.text + ", iconDrawable=" + this.iconDrawable + ", completion=" + this.completion + ")";
    }

    public /* synthetic */ DialogButton(DialogButtonStyle dialogButtonStyle, String str, Drawable drawable, Function0 function0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(dialogButtonStyle, str, (i14 & 4) != 0 ? null : drawable, function0);
    }
}
