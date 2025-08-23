package j93;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kc3.EnumC40110b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTeamFlexGridAttributes.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u0019\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001c\u0010\u001f¨\u0006 "}, m122960d2 = {"Lj93/a;", "", "Lkc3/b;", "tileType", "", "valueText", "labelText", "contentDescription", "Lj93/d;", "tabButtonType", "<init>", "(Lkc3/b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lj93/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkc3/b;", "getTileType", "()Lkc3/b;", "b", "Ljava/lang/String;", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Lj93/d;", "()Lj93/d;", "air-app-excellence_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: j93.a, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSTeamFlexGridAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC40110b tileType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String valueText;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String labelText;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String contentDescription;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC36307d tabButtonType;

    public EGDSTeamFlexGridAttributes(@NotNull EnumC40110b tileType, String str, @NotNull String labelText, @NotNull String contentDescription, @NotNull EnumC36307d tabButtonType) {
        Intrinsics.checkNotNullParameter(tileType, "tileType");
        Intrinsics.checkNotNullParameter(labelText, "labelText");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        Intrinsics.checkNotNullParameter(tabButtonType, "tabButtonType");
        this.tileType = tileType;
        this.valueText = str;
        this.labelText = labelText;
        this.contentDescription = contentDescription;
        this.tabButtonType = tabButtonType;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getLabelText() {
        return this.labelText;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EnumC36307d getTabButtonType() {
        return this.tabButtonType;
    }

    /* renamed from: d, reason: from getter */
    public final String getValueText() {
        return this.valueText;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSTeamFlexGridAttributes)) {
            return false;
        }
        EGDSTeamFlexGridAttributes eGDSTeamFlexGridAttributes = (EGDSTeamFlexGridAttributes) other;
        return this.tileType == eGDSTeamFlexGridAttributes.tileType && Intrinsics.m123810e(this.valueText, eGDSTeamFlexGridAttributes.valueText) && Intrinsics.m123810e(this.labelText, eGDSTeamFlexGridAttributes.labelText) && Intrinsics.m123810e(this.contentDescription, eGDSTeamFlexGridAttributes.contentDescription) && this.tabButtonType == eGDSTeamFlexGridAttributes.tabButtonType;
    }

    public int hashCode() {
        int iHashCode = this.tileType.hashCode() * 31;
        String str = this.valueText;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.labelText.hashCode()) * 31) + this.contentDescription.hashCode()) * 31) + this.tabButtonType.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSTeamFlexGridAttributes(tileType=" + this.tileType + ", valueText=" + this.valueText + ", labelText=" + this.labelText + ", contentDescription=" + this.contentDescription + ", tabButtonType=" + this.tabButtonType + ")";
    }
}
