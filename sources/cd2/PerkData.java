package cd2;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ge3.EnumC29778b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingPropertyListingData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0016\u0010\u000b¨\u0006\u001a"}, m122960d2 = {"Lcd2/i1;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lge3/b;", "theme", Constants.HOTEL_FILTER_ACCESSIBILITY, "graphic", "<init>", "(Ljava/lang/String;Lge3/b;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lge3/b;", "d", "()Lge3/b;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cd2.i1, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class PerkData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String text;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final EnumC29778b theme;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String graphic;

    public PerkData(String str, EnumC29778b enumC29778b, String str2, @NotNull String graphic) {
        Intrinsics.checkNotNullParameter(graphic, "graphic");
        this.text = str;
        this.theme = enumC29778b;
        this.accessibility = str2;
        this.graphic = graphic;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getGraphic() {
        return this.graphic;
    }

    /* renamed from: c, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: d, reason: from getter */
    public final EnumC29778b getTheme() {
        return this.theme;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PerkData)) {
            return false;
        }
        PerkData perkData = (PerkData) other;
        return Intrinsics.m123810e(this.text, perkData.text) && this.theme == perkData.theme && Intrinsics.m123810e(this.accessibility, perkData.accessibility) && Intrinsics.m123810e(this.graphic, perkData.graphic);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        EnumC29778b enumC29778b = this.theme;
        int iHashCode2 = (iHashCode + (enumC29778b == null ? 0 : enumC29778b.hashCode())) * 31;
        String str2 = this.accessibility;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.graphic.hashCode();
    }

    @NotNull
    public String toString() {
        return "PerkData(text=" + this.text + ", theme=" + this.theme + ", accessibility=" + this.accessibility + ", graphic=" + this.graphic + ")";
    }
}
