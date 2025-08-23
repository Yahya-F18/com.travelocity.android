package com.expedia.bookings.apollographql.fragment;

import com.expedia.bookings.apollographql.type.EGDSParagraphStyle;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: Paragraph.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/Paragraph;", "Lma/m0;", "Lcom/expedia/bookings/apollographql/type/EGDSParagraphStyle;", "style", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Lcom/expedia/bookings/apollographql/type/EGDSParagraphStyle;Ljava/lang/String;)V", "component1", "()Lcom/expedia/bookings/apollographql/type/EGDSParagraphStyle;", "component2", "()Ljava/lang/String;", "copy", "(Lcom/expedia/bookings/apollographql/type/EGDSParagraphStyle;Ljava/lang/String;)Lcom/expedia/bookings/apollographql/fragment/Paragraph;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/apollographql/type/EGDSParagraphStyle;", "getStyle", "Ljava/lang/String;", "getText", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class Paragraph implements InterfaceC46486m0 {

    @NotNull
    private final EGDSParagraphStyle style;

    @NotNull
    private final String text;

    public Paragraph(@NotNull EGDSParagraphStyle style, @NotNull String text) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(text, "text");
        this.style = style;
        this.text = text;
    }

    public static /* synthetic */ Paragraph copy$default(Paragraph paragraph, EGDSParagraphStyle eGDSParagraphStyle, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            eGDSParagraphStyle = paragraph.style;
        }
        if ((i14 & 2) != 0) {
            str = paragraph.text;
        }
        return paragraph.copy(eGDSParagraphStyle, str);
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
    public final Paragraph copy(@NotNull EGDSParagraphStyle style, @NotNull String text) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(text, "text");
        return new Paragraph(style, text);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Paragraph)) {
            return false;
        }
        Paragraph paragraph = (Paragraph) other;
        return this.style == paragraph.style && Intrinsics.m123810e(this.text, paragraph.text);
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
        return "Paragraph(style=" + this.style + ", text=" + this.text + ")";
    }
}
