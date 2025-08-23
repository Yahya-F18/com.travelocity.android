package com.expedia.android.design.component.dialog;

import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DialogContent.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/android/design/component/dialog/DialogContent;", "", "type", "Lcom/expedia/android/design/component/dialog/ContentType;", TextNodeElement.JSON_PROPERTY_TEXT, "", "selectable", "", "<init>", "(Lcom/expedia/android/design/component/dialog/ContentType;Ljava/lang/String;Z)V", "getType", "()Lcom/expedia/android/design/component/dialog/ContentType;", "getText", "()Ljava/lang/String;", "getSelectable", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class DialogContent {
    private final boolean selectable;

    @NotNull
    private final String text;

    @NotNull
    private final ContentType type;

    public DialogContent(@NotNull ContentType type, @NotNull String text, boolean z14) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(text, "text");
        this.type = type;
        this.text = text;
        this.selectable = z14;
    }

    public static /* synthetic */ DialogContent copy$default(DialogContent dialogContent, ContentType contentType, String str, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            contentType = dialogContent.type;
        }
        if ((i14 & 2) != 0) {
            str = dialogContent.text;
        }
        if ((i14 & 4) != 0) {
            z14 = dialogContent.selectable;
        }
        return dialogContent.copy(contentType, str, z14);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final ContentType getType() {
        return this.type;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getSelectable() {
        return this.selectable;
    }

    @NotNull
    public final DialogContent copy(@NotNull ContentType type, @NotNull String text, boolean selectable) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(text, "text");
        return new DialogContent(type, text, selectable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DialogContent)) {
            return false;
        }
        DialogContent dialogContent = (DialogContent) other;
        return this.type == dialogContent.type && Intrinsics.m123810e(this.text, dialogContent.text) && this.selectable == dialogContent.selectable;
    }

    public final boolean getSelectable() {
        return this.selectable;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final ContentType getType() {
        return this.type;
    }

    public int hashCode() {
        return (((this.type.hashCode() * 31) + this.text.hashCode()) * 31) + Boolean.hashCode(this.selectable);
    }

    @NotNull
    public String toString() {
        return "DialogContent(type=" + this.type + ", text=" + this.text + ", selectable=" + this.selectable + ")";
    }

    public /* synthetic */ DialogContent(ContentType contentType, String str, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contentType, str, (i14 & 4) != 0 ? false : z14);
    }
}
