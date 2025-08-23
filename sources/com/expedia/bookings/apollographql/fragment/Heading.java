package com.expedia.bookings.apollographql.fragment;

import com.expedia.bookings.apollographql.type.EGDSHeadingStyle;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: Heading.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u0017\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/Heading;", "Lma/m0;", "Lcom/expedia/bookings/apollographql/type/EGDSHeadingStyle;", "headingType", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Lcom/expedia/bookings/apollographql/type/EGDSHeadingStyle;Ljava/lang/String;)V", "component1", "()Lcom/expedia/bookings/apollographql/type/EGDSHeadingStyle;", "component2", "()Ljava/lang/String;", "copy", "(Lcom/expedia/bookings/apollographql/type/EGDSHeadingStyle;Ljava/lang/String;)Lcom/expedia/bookings/apollographql/fragment/Heading;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/apollographql/type/EGDSHeadingStyle;", "getHeadingType", "getHeadingType$annotations", "()V", "Ljava/lang/String;", "getText", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class Heading implements InterfaceC46486m0 {
    private final EGDSHeadingStyle headingType;

    @NotNull
    private final String text;

    public Heading(EGDSHeadingStyle eGDSHeadingStyle, @NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.headingType = eGDSHeadingStyle;
        this.text = text;
    }

    public static /* synthetic */ Heading copy$default(Heading heading, EGDSHeadingStyle eGDSHeadingStyle, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            eGDSHeadingStyle = heading.headingType;
        }
        if ((i14 & 2) != 0) {
            str = heading.text;
        }
        return heading.copy(eGDSHeadingStyle, str);
    }

    /* renamed from: component1, reason: from getter */
    public final EGDSHeadingStyle getHeadingType() {
        return this.headingType;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final Heading copy(EGDSHeadingStyle headingType, @NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new Heading(headingType, text);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Heading)) {
            return false;
        }
        Heading heading = (Heading) other;
        return this.headingType == heading.headingType && Intrinsics.m123810e(this.text, heading.text);
    }

    public final EGDSHeadingStyle getHeadingType() {
        return this.headingType;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        EGDSHeadingStyle eGDSHeadingStyle = this.headingType;
        return ((eGDSHeadingStyle == null ? 0 : eGDSHeadingStyle.hashCode()) * 31) + this.text.hashCode();
    }

    @NotNull
    public String toString() {
        return "Heading(headingType=" + this.headingType + ", text=" + this.text + ")";
    }

    @Deprecated
    public static /* synthetic */ void getHeadingType$annotations() {
    }
}
