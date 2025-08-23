package ed2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vb3.AbstractC77610d;

/* compiled from: LodgingBadgeData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u000eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0019\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0018\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001d\u0010\u000eR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0017\u001a\u0004\b!\u0010\u000e¨\u0006\""}, m122960d2 = {"Led2/a;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, TextNodeElement.JSON_PROPERTY_TEXT, "Lvb3/d;", "type", "Led2/g;", "graphicBadge", "theme", "egdsElementId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lvb3/d;Led2/g;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lvb3/d;", "e", "()Lvb3/d;", "d", "Led2/g;", "()Led2/g;", PhoneLaunchActivity.TAG, "getEgdsElementId", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ed2.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class LodgingBadgeData {

    /* renamed from: g */
    public static final int f87655g = AbstractC77610d.f316499b;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String text;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC77610d type;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final AbstractC24599g graphicBadge;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String theme;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String egdsElementId;

    public LodgingBadgeData(String str, String str2, @NotNull AbstractC77610d type, AbstractC24599g abstractC24599g, String str3, String str4) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.accessibility = str;
        this.text = str2;
        this.type = type;
        this.graphicBadge = abstractC24599g;
        this.theme = str3;
        this.egdsElementId = str4;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: b, reason: from getter */
    public final AbstractC24599g getGraphicBadge() {
        return this.graphicBadge;
    }

    /* renamed from: c, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: d, reason: from getter */
    public final String getTheme() {
        return this.theme;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final AbstractC77610d getType() {
        return this.type;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingBadgeData)) {
            return false;
        }
        LodgingBadgeData lodgingBadgeData = (LodgingBadgeData) other;
        return Intrinsics.m123810e(this.accessibility, lodgingBadgeData.accessibility) && Intrinsics.m123810e(this.text, lodgingBadgeData.text) && Intrinsics.m123810e(this.type, lodgingBadgeData.type) && Intrinsics.m123810e(this.graphicBadge, lodgingBadgeData.graphicBadge) && Intrinsics.m123810e(this.theme, lodgingBadgeData.theme) && Intrinsics.m123810e(this.egdsElementId, lodgingBadgeData.egdsElementId);
    }

    public int hashCode() {
        String str = this.accessibility;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.type.hashCode()) * 31;
        AbstractC24599g abstractC24599g = this.graphicBadge;
        int iHashCode3 = (iHashCode2 + (abstractC24599g == null ? 0 : abstractC24599g.hashCode())) * 31;
        String str3 = this.theme;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.egdsElementId;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LodgingBadgeData(accessibility=" + this.accessibility + ", text=" + this.text + ", type=" + this.type + ", graphicBadge=" + this.graphicBadge + ", theme=" + this.theme + ", egdsElementId=" + this.egdsElementId + ")";
    }

    public /* synthetic */ LodgingBadgeData(String str, String str2, AbstractC77610d abstractC77610d, AbstractC24599g abstractC24599g, String str3, String str4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, abstractC77610d, abstractC24599g, str3, (i14 & 32) != 0 ? null : str4);
    }
}
