package af2;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingPropertyListingSummarySectionsData.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0018\u0010\u000bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0013\u0010\u000b¨\u0006\u0019"}, m122960d2 = {"Laf2/i;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "theme", TextElement.JSON_PROPERTY_WEIGHT, "size", Constants.HOTEL_FILTER_ACCESSIBILITY, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "d", "e", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: af2.i, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class LodgingCardPhrase {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String theme;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String weight;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String size;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String accessibility;

    public LodgingCardPhrase(@NotNull String text, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.theme = str;
        this.weight = str2;
        this.size = str3;
        this.accessibility = str4;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: b, reason: from getter */
    public final String getSize() {
        return this.size;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: d, reason: from getter */
    public final String getTheme() {
        return this.theme;
    }

    /* renamed from: e, reason: from getter */
    public final String getWeight() {
        return this.weight;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingCardPhrase)) {
            return false;
        }
        LodgingCardPhrase lodgingCardPhrase = (LodgingCardPhrase) other;
        return Intrinsics.m123810e(this.text, lodgingCardPhrase.text) && Intrinsics.m123810e(this.theme, lodgingCardPhrase.theme) && Intrinsics.m123810e(this.weight, lodgingCardPhrase.weight) && Intrinsics.m123810e(this.size, lodgingCardPhrase.size) && Intrinsics.m123810e(this.accessibility, lodgingCardPhrase.accessibility);
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        String str = this.theme;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.weight;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.size;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.accessibility;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LodgingCardPhrase(text=" + this.text + ", theme=" + this.theme + ", weight=" + this.weight + ", size=" + this.size + ", accessibility=" + this.accessibility + ")";
    }

    public /* synthetic */ LodgingCardPhrase(String str, String str2, String str3, String str4, String str5, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : str4, (i14 & 16) != 0 ? null : str5);
    }
}
