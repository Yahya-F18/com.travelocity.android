package com.expedia.bookings.data.sdui.profile;

import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIProfileComponent.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/profile/RequiredText;", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", TextNodeElement.JSON_PROPERTY_TEXT, "", "contentDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getContentDescription", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class RequiredText implements SDUIElement {
    private final String contentDescription;

    @NotNull
    private final String text;

    public RequiredText(@NotNull String text, String str) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.contentDescription = str;
    }

    public static /* synthetic */ RequiredText copy$default(RequiredText requiredText, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = requiredText.text;
        }
        if ((i14 & 2) != 0) {
            str2 = requiredText.contentDescription;
        }
        return requiredText.copy(str, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component2, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @NotNull
    public final RequiredText copy(@NotNull String text, String contentDescription) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new RequiredText(text, contentDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RequiredText)) {
            return false;
        }
        RequiredText requiredText = (RequiredText) other;
        return Intrinsics.m123810e(this.text, requiredText.text) && Intrinsics.m123810e(this.contentDescription, requiredText.contentDescription);
    }

    public final String getContentDescription() {
        return this.contentDescription;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        String str = this.contentDescription;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "RequiredText(text=" + this.text + ", contentDescription=" + this.contentDescription + ")";
    }
}
