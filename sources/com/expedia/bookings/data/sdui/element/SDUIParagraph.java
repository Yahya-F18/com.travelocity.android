package com.expedia.bookings.data.sdui.element;

import com.expedia.bookings.apollographql.type.EGDSParagraphStyle;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIParagraph.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/element/SDUIParagraph;", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "style", "Lcom/expedia/bookings/apollographql/type/EGDSParagraphStyle;", TextNodeElement.JSON_PROPERTY_TEXT, "", "<init>", "(Lcom/expedia/bookings/apollographql/type/EGDSParagraphStyle;Ljava/lang/String;)V", "getStyle", "()Lcom/expedia/bookings/apollographql/type/EGDSParagraphStyle;", "getText", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SDUIParagraph implements SDUIElement {

    @NotNull
    private final EGDSParagraphStyle style;

    @NotNull
    private final String text;

    public SDUIParagraph(@NotNull EGDSParagraphStyle style, @NotNull String text) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(text, "text");
        this.style = style;
        this.text = text;
    }

    public static /* synthetic */ SDUIParagraph copy$default(SDUIParagraph sDUIParagraph, EGDSParagraphStyle eGDSParagraphStyle, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            eGDSParagraphStyle = sDUIParagraph.style;
        }
        if ((i14 & 2) != 0) {
            str = sDUIParagraph.text;
        }
        return sDUIParagraph.copy(eGDSParagraphStyle, str);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final EGDSParagraphStyle getStyle() {
        return this.style;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final SDUIParagraph copy(@NotNull EGDSParagraphStyle style, @NotNull String text) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(text, "text");
        return new SDUIParagraph(style, text);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIParagraph)) {
            return false;
        }
        SDUIParagraph sDUIParagraph = (SDUIParagraph) other;
        return this.style == sDUIParagraph.style && Intrinsics.m123810e(this.text, sDUIParagraph.text);
    }

    @NotNull
    public final EGDSParagraphStyle getStyle() {
        return this.style;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        return (this.style.hashCode() * 31) + this.text.hashCode();
    }

    @NotNull
    public String toString() {
        return "SDUIParagraph(style=" + this.style + ", text=" + this.text + ")";
    }
}
