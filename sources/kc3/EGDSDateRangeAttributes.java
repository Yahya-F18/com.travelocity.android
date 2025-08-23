package kc3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSDateRangeAttributes.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u0017\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0018\u001a\u0004\b\u0013\u0010\u000b¨\u0006\u001a"}, m122960d2 = {"Lkc3/a;", "", "Lkc3/b;", "theme", "", PillElement.JSON_PROPERTY_LABEL, "dateText", "contentDescription", "<init>", "(Lkc3/b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkc3/b;", "d", "()Lkc3/b;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: kc3.a, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSDateRangeAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final EnumC40110b theme;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String label;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String dateText;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String contentDescription;

    public EGDSDateRangeAttributes(EnumC40110b enumC40110b, String str, @NotNull String dateText, @NotNull String contentDescription) {
        Intrinsics.checkNotNullParameter(dateText, "dateText");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        this.theme = enumC40110b;
        this.label = str;
        this.dateText = dateText;
        this.contentDescription = contentDescription;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getDateText() {
        return this.dateText;
    }

    /* renamed from: c, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: d, reason: from getter */
    public final EnumC40110b getTheme() {
        return this.theme;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSDateRangeAttributes)) {
            return false;
        }
        EGDSDateRangeAttributes eGDSDateRangeAttributes = (EGDSDateRangeAttributes) other;
        return this.theme == eGDSDateRangeAttributes.theme && Intrinsics.m123810e(this.label, eGDSDateRangeAttributes.label) && Intrinsics.m123810e(this.dateText, eGDSDateRangeAttributes.dateText) && Intrinsics.m123810e(this.contentDescription, eGDSDateRangeAttributes.contentDescription);
    }

    public int hashCode() {
        EnumC40110b enumC40110b = this.theme;
        int iHashCode = (enumC40110b == null ? 0 : enumC40110b.hashCode()) * 31;
        String str = this.label;
        return ((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.dateText.hashCode()) * 31) + this.contentDescription.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSDateRangeAttributes(theme=" + this.theme + ", label=" + this.label + ", dateText=" + this.dateText + ", contentDescription=" + this.contentDescription + ")";
    }
}
