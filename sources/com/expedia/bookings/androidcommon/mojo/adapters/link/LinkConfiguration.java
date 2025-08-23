package com.expedia.bookings.androidcommon.mojo.adapters.link;

import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MJLinkElement.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ.\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/mojo/adapters/link/LinkConfiguration;", "", "style", "Lcom/expedia/bookings/androidcommon/mojo/adapters/link/LinkStyle;", TextNodeElement.JSON_PROPERTY_TEXT, "", IconElement.JSON_PROPERTY_ICON, "", "<init>", "(Lcom/expedia/bookings/androidcommon/mojo/adapters/link/LinkStyle;Ljava/lang/CharSequence;Ljava/lang/Integer;)V", "getStyle", "()Lcom/expedia/bookings/androidcommon/mojo/adapters/link/LinkStyle;", "getText", "()Ljava/lang/CharSequence;", "getIcon", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Lcom/expedia/bookings/androidcommon/mojo/adapters/link/LinkStyle;Ljava/lang/CharSequence;Ljava/lang/Integer;)Lcom/expedia/bookings/androidcommon/mojo/adapters/link/LinkConfiguration;", "equals", "", "other", "hashCode", "toString", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
final /* data */ class LinkConfiguration {
    private final Integer icon;

    @NotNull
    private final LinkStyle style;

    @NotNull
    private final CharSequence text;

    public LinkConfiguration(@NotNull LinkStyle style, @NotNull CharSequence text, Integer num) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(text, "text");
        this.style = style;
        this.text = text;
        this.icon = num;
    }

    public static /* synthetic */ LinkConfiguration copy$default(LinkConfiguration linkConfiguration, LinkStyle linkStyle, CharSequence charSequence, Integer num, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            linkStyle = linkConfiguration.style;
        }
        if ((i14 & 2) != 0) {
            charSequence = linkConfiguration.text;
        }
        if ((i14 & 4) != 0) {
            num = linkConfiguration.icon;
        }
        return linkConfiguration.copy(linkStyle, charSequence, num);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final LinkStyle getStyle() {
        return this.style;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final CharSequence getText() {
        return this.text;
    }

    /* renamed from: component3, reason: from getter */
    public final Integer getIcon() {
        return this.icon;
    }

    @NotNull
    public final LinkConfiguration copy(@NotNull LinkStyle style, @NotNull CharSequence text, Integer icon) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(text, "text");
        return new LinkConfiguration(style, text, icon);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LinkConfiguration)) {
            return false;
        }
        LinkConfiguration linkConfiguration = (LinkConfiguration) other;
        return this.style == linkConfiguration.style && Intrinsics.m123810e(this.text, linkConfiguration.text) && Intrinsics.m123810e(this.icon, linkConfiguration.icon);
    }

    public final Integer getIcon() {
        return this.icon;
    }

    @NotNull
    public final LinkStyle getStyle() {
        return this.style;
    }

    @NotNull
    public final CharSequence getText() {
        return this.text;
    }

    public int hashCode() {
        int iHashCode = ((this.style.hashCode() * 31) + this.text.hashCode()) * 31;
        Integer num = this.icon;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    @NotNull
    public String toString() {
        LinkStyle linkStyle = this.style;
        CharSequence charSequence = this.text;
        return "LinkConfiguration(style=" + linkStyle + ", text=" + ((Object) charSequence) + ", icon=" + this.icon + ")";
    }

    public /* synthetic */ LinkConfiguration(LinkStyle linkStyle, String str, Integer num, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(linkStyle, (i14 & 2) != 0 ? "" : str, (i14 & 4) != 0 ? null : num);
    }
}
