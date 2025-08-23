package x23;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vb3.AbstractC77610d;

/* compiled from: EGDSBadgeInfo.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u0017\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0014\u0010\f¨\u0006\u001d"}, m122960d2 = {"Lx23/b;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lvb3/d;", "type", "Lx23/c;", "iconInfo", "contentDescription", "<init>", "(Ljava/lang/String;Lvb3/d;Lx23/c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lvb3/d;", "d", "()Lvb3/d;", "Lx23/c;", "()Lx23/c;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x23.b, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class EGDSBadgeInfo {

    /* renamed from: e */
    public static final int f336877e = AbstractC77610d.f316499b;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final AbstractC77610d type;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final IconInfo iconInfo;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String contentDescription;

    public EGDSBadgeInfo(@NotNull String text, AbstractC77610d abstractC77610d, IconInfo iconInfo, String str) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.type = abstractC77610d;
        this.iconInfo = iconInfo;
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

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: d, reason: from getter */
    public final AbstractC77610d getType() {
        return this.type;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSBadgeInfo)) {
            return false;
        }
        EGDSBadgeInfo eGDSBadgeInfo = (EGDSBadgeInfo) other;
        return Intrinsics.m123810e(this.text, eGDSBadgeInfo.text) && Intrinsics.m123810e(this.type, eGDSBadgeInfo.type) && Intrinsics.m123810e(this.iconInfo, eGDSBadgeInfo.iconInfo) && Intrinsics.m123810e(this.contentDescription, eGDSBadgeInfo.contentDescription);
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        AbstractC77610d abstractC77610d = this.type;
        int iHashCode2 = (iHashCode + (abstractC77610d == null ? 0 : abstractC77610d.hashCode())) * 31;
        IconInfo iconInfo = this.iconInfo;
        int iHashCode3 = (iHashCode2 + (iconInfo == null ? 0 : iconInfo.hashCode())) * 31;
        String str = this.contentDescription;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EGDSBadgeInfo(text=" + this.text + ", type=" + this.type + ", iconInfo=" + this.iconInfo + ", contentDescription=" + this.contentDescription + ")";
    }
}
