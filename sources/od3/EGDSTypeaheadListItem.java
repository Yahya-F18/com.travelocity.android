package od3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTypeaheadList.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0014\u0010\u000bR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0017\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lod3/e;", "Lod3/c;", "", TextNodeElement.JSON_PROPERTY_TEXT, "subtext", "", "Lod3/g;", "nestedListItems", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getText", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: od3.e, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSTypeaheadListItem implements InterfaceC57374c {

    /* renamed from: d */
    public static final int f228001d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String subtext;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<EGDSTypeaheadNestedListItem> nestedListItems;

    public EGDSTypeaheadListItem(@NotNull String text, String str, @NotNull List<EGDSTypeaheadNestedListItem> nestedListItems) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(nestedListItems, "nestedListItems");
        this.text = text;
        this.subtext = str;
        this.nestedListItems = nestedListItems;
    }

    @Override // od3.InterfaceC57374c
    /* renamed from: a, reason: from getter */
    public String getSubtext() {
        return this.subtext;
    }

    @NotNull
    /* renamed from: b */
    public final List<EGDSTypeaheadNestedListItem> m179183b() {
        return this.nestedListItems;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSTypeaheadListItem)) {
            return false;
        }
        EGDSTypeaheadListItem eGDSTypeaheadListItem = (EGDSTypeaheadListItem) other;
        return Intrinsics.m123810e(this.text, eGDSTypeaheadListItem.text) && Intrinsics.m123810e(this.subtext, eGDSTypeaheadListItem.subtext) && Intrinsics.m123810e(this.nestedListItems, eGDSTypeaheadListItem.nestedListItems);
    }

    @Override // od3.InterfaceC57374c
    @NotNull
    public String getText() {
        return this.text;
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        String str = this.subtext;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.nestedListItems.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSTypeaheadListItem(text=" + this.text + ", subtext=" + this.subtext + ", nestedListItems=" + this.nestedListItems + ")";
    }

    public /* synthetic */ EGDSTypeaheadListItem(String str, String str2, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? C41063f.m123527n() : list);
    }
}
