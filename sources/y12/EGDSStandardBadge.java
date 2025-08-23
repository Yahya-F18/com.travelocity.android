package y12;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vb3.EnumC77608b;
import vb3.EnumC77615i;

/* compiled from: InfoSectionConfig.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001e\u001a\u0004\b\u0016\u0010\u000eR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001c\u0010 \u001a\u0004\b\u001a\u0010!¨\u0006\""}, m122960d2 = {"Ly12/k;", "", "Lvb3/b;", "size", "Lvb3/i;", "theme", "", TextNodeElement.JSON_PROPERTY_TEXT, Constants.HOTEL_FILTER_ACCESSIBILITY, "Ly12/w;", "graphic", "<init>", "(Lvb3/b;Lvb3/i;Ljava/lang/String;Ljava/lang/String;Ly12/w;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lvb3/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lvb3/b;", "b", "Lvb3/i;", "e", "()Lvb3/i;", "Ljava/lang/String;", "d", "Ly12/w;", "()Ly12/w;", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y12.k, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class EGDSStandardBadge {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC77608b size;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC77615i theme;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String text;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Graphic graphic;

    public EGDSStandardBadge(@NotNull EnumC77608b size, @NotNull EnumC77615i theme, String str, String str2, Graphic graphic) {
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(theme, "theme");
        this.size = size;
        this.theme = theme;
        this.text = str;
        this.accessibility = str2;
        this.graphic = graphic;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: b, reason: from getter */
    public final Graphic getGraphic() {
        return this.graphic;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EnumC77608b getSize() {
        return this.size;
    }

    /* renamed from: d, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final EnumC77615i getTheme() {
        return this.theme;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSStandardBadge)) {
            return false;
        }
        EGDSStandardBadge eGDSStandardBadge = (EGDSStandardBadge) other;
        return this.size == eGDSStandardBadge.size && this.theme == eGDSStandardBadge.theme && Intrinsics.m123810e(this.text, eGDSStandardBadge.text) && Intrinsics.m123810e(this.accessibility, eGDSStandardBadge.accessibility) && Intrinsics.m123810e(this.graphic, eGDSStandardBadge.graphic);
    }

    public int hashCode() {
        int iHashCode = ((this.size.hashCode() * 31) + this.theme.hashCode()) * 31;
        String str = this.text;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.accessibility;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Graphic graphic = this.graphic;
        return iHashCode3 + (graphic != null ? graphic.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EGDSStandardBadge(size=" + this.size + ", theme=" + this.theme + ", text=" + this.text + ", accessibility=" + this.accessibility + ", graphic=" + this.graphic + ")";
    }
}
