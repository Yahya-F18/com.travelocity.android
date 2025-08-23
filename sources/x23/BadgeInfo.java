package x23;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BadgeInfo.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u0017\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b\u0014\u0010\r¨\u0006\u001f"}, m122960d2 = {"Lx23/a;", "", "", "style", "markId", "Lx23/c;", "iconInfo", "", TextNodeElement.JSON_PROPERTY_TEXT, "contentDescription", "<init>", "(ILjava/lang/Integer;Lx23/c;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "d", "b", "Ljava/lang/Integer;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/Integer;", "Lx23/c;", "()Lx23/c;", "Ljava/lang/String;", "e", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x23.a, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class BadgeInfo {

    /* renamed from: f */
    public static final int f336871f = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int style;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Integer markId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final IconInfo iconInfo;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String contentDescription;

    public BadgeInfo(int i14, Integer num, IconInfo iconInfo, @NotNull String text, String str) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.style = i14;
        this.markId = num;
        this.iconInfo = iconInfo;
        this.text = text;
        this.contentDescription = str;
    }

    /* renamed from: a, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    /* renamed from: b, reason: from getter */
    public final IconInfo getIconInfo() {
        return this.iconInfo;
    }

    /* renamed from: c, reason: from getter */
    public final Integer getMarkId() {
        return this.markId;
    }

    /* renamed from: d, reason: from getter */
    public final int getStyle() {
        return this.style;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BadgeInfo)) {
            return false;
        }
        BadgeInfo badgeInfo = (BadgeInfo) other;
        return this.style == badgeInfo.style && Intrinsics.m123810e(this.markId, badgeInfo.markId) && Intrinsics.m123810e(this.iconInfo, badgeInfo.iconInfo) && Intrinsics.m123810e(this.text, badgeInfo.text) && Intrinsics.m123810e(this.contentDescription, badgeInfo.contentDescription);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.style) * 31;
        Integer num = this.markId;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        IconInfo iconInfo = this.iconInfo;
        int iHashCode3 = (((iHashCode2 + (iconInfo == null ? 0 : iconInfo.hashCode())) * 31) + this.text.hashCode()) * 31;
        String str = this.contentDescription;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BadgeInfo(style=" + this.style + ", markId=" + this.markId + ", iconInfo=" + this.iconInfo + ", text=" + this.text + ", contentDescription=" + this.contentDescription + ")";
    }

    public /* synthetic */ BadgeInfo(int i14, Integer num, IconInfo iconInfo, String str, String str2, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, (i15 & 2) != 0 ? null : num, (i15 & 4) != 0 ? null : iconInfo, str, (i15 & 16) != 0 ? null : str2);
    }
}
