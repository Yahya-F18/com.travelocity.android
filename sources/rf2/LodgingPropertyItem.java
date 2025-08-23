package rf2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p497oy.Highlight;
import qr1.C62959d;

/* compiled from: LodgingPropertyItemsSection.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u001a\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lrf2/m;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lqr1/d;", "iconData", "state", "Loy/z;", "highlight", "<init>", "(Ljava/lang/String;Lqr1/d;Ljava/lang/String;Loy/z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lqr1/d;", "()Lqr1/d;", "getState", "d", "Loy/z;", "()Loy/z;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rf2.m, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class LodgingPropertyItem {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final C62959d iconData;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String state;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Highlight highlight;

    public LodgingPropertyItem(@NotNull String text, C62959d c62959d, String str, Highlight highlight) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.iconData = c62959d;
        this.state = str;
        this.highlight = highlight;
    }

    /* renamed from: a, reason: from getter */
    public final Highlight getHighlight() {
        return this.highlight;
    }

    /* renamed from: b, reason: from getter */
    public final C62959d getIconData() {
        return this.iconData;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingPropertyItem)) {
            return false;
        }
        LodgingPropertyItem lodgingPropertyItem = (LodgingPropertyItem) other;
        return Intrinsics.m123810e(this.text, lodgingPropertyItem.text) && Intrinsics.m123810e(this.iconData, lodgingPropertyItem.iconData) && Intrinsics.m123810e(this.state, lodgingPropertyItem.state) && Intrinsics.m123810e(this.highlight, lodgingPropertyItem.highlight);
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        C62959d c62959d = this.iconData;
        int iHashCode2 = (iHashCode + (c62959d == null ? 0 : c62959d.hashCode())) * 31;
        String str = this.state;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Highlight highlight = this.highlight;
        return iHashCode3 + (highlight != null ? highlight.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LodgingPropertyItem(text=" + this.text + ", iconData=" + this.iconData + ", state=" + this.state + ", highlight=" + this.highlight + ")";
    }

    public /* synthetic */ LodgingPropertyItem(String str, C62959d c62959d, String str2, Highlight highlight, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : c62959d, (i14 & 4) != 0 ? null : str2, (i14 & 8) != 0 ? null : highlight);
    }
}
