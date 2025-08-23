package com.expedia.bookings.data.pricepresentation;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.data.sdui.text.SDUIText;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66213f;
import rw3.C66281s2;
import rw3.C66302x2;
import rw3.C66305y1;

/* compiled from: PriceAdditionalInformationItem.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 52\u00020\u0001:\u000265By\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u001a\u0010\b\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006\u0018\u00010\u0005\u0012\u001a\u0010\t\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006\u0018\u00010\u0005\u0012\u001a\u0010\n\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rB\u008d\u0001\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u001a\u0010\b\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006\u0018\u00010\u0005\u0012\u001a\u0010\t\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006\u0018\u00010\u0005\u0012\u001a\u0010\n\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0012J'\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001dJ$\u0010\u001f\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J$\u0010!\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b!\u0010 J$\u0010\"\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\"\u0010 J\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u001dJ\u008e\u0001\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u001c\b\u0002\u0010\b\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006\u0018\u00010\u00052\u001c\b\u0002\u0010\t\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006\u0018\u00010\u00052\u001c\b\u0002\u0010\n\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b&\u0010\u001dJ\u0010\u0010'\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010+\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b+\u0010,R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010-\u001a\u0004\b.\u0010\u001dR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010-\u001a\u0004\b/\u0010\u001dR+\u0010\b\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\b\u00100\u001a\u0004\b1\u0010 R+\u0010\t\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\t\u00100\u001a\u0004\b2\u0010 R+\u0010\n\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\n\u00100\u001a\u0004\b3\u0010 R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010-\u001a\u0004\b4\u0010\u001d¨\u00067"}, m122960d2 = {"Lcom/expedia/bookings/data/pricepresentation/PriceAdditionalInformationItem;", "", "", MJExtensionShareKt.SHARE_TRIP_ICON_ID, MJExtensionShareKt.SHARE_TRIP_ICON_DESCRIPTION, "", "Lkotlin/Pair;", "Lcom/expedia/bookings/data/sdui/text/SDUIText;", "enrichedSecondaries", "closeAnalytics", "openAnalytics", "closeLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/pricepresentation/PriceAdditionalInformationItem;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)Lcom/expedia/bookings/data/pricepresentation/PriceAdditionalInformationItem;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getIconId", "getIconDescription", "Ljava/util/List;", "getEnrichedSecondaries", "getCloseAnalytics", "getOpenAnalytics", "getCloseLabel", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class PriceAdditionalInformationItem {

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final List<Pair<String, String>> closeAnalytics;
    private final String closeLabel;
    private final List<Pair<SDUIText, SDUIText>> enrichedSecondaries;
    private final String iconDescription;
    private final String iconId;
    private final List<Pair<String, String>> openAnalytics;

    /* compiled from: PriceAdditionalInformationItem.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/pricepresentation/PriceAdditionalInformationItem$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/pricepresentation/PriceAdditionalInformationItem;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<PriceAdditionalInformationItem> serializer() {
            return PriceAdditionalInformationItem$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        SDUIText.Companion companion = SDUIText.INSTANCE;
        C66213f c66213f = new C66213f(new C66305y1(companion.serializer(), companion.serializer()));
        C66302x2 c66302x2 = C66302x2.f265857a;
        $childSerializers = new InterfaceC56343d[]{null, null, c66213f, new C66213f(new C66305y1(c66302x2, c66302x2)), new C66213f(new C66305y1(c66302x2, c66302x2)), null};
    }

    public /* synthetic */ PriceAdditionalInformationItem(int i14, String str, String str2, List list, List list2, List list3, String str3, C66281s2 c66281s2) {
        if (63 != (i14 & 63)) {
            C66206d2.m207664a(i14, 63, PriceAdditionalInformationItem$$serializer.INSTANCE.getDescriptor());
        }
        this.iconId = str;
        this.iconDescription = str2;
        this.enrichedSecondaries = list;
        this.closeAnalytics = list2;
        this.openAnalytics = list3;
        this.closeLabel = str3;
    }

    public static /* synthetic */ PriceAdditionalInformationItem copy$default(PriceAdditionalInformationItem priceAdditionalInformationItem, String str, String str2, List list, List list2, List list3, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = priceAdditionalInformationItem.iconId;
        }
        if ((i14 & 2) != 0) {
            str2 = priceAdditionalInformationItem.iconDescription;
        }
        if ((i14 & 4) != 0) {
            list = priceAdditionalInformationItem.enrichedSecondaries;
        }
        if ((i14 & 8) != 0) {
            list2 = priceAdditionalInformationItem.closeAnalytics;
        }
        if ((i14 & 16) != 0) {
            list3 = priceAdditionalInformationItem.openAnalytics;
        }
        if ((i14 & 32) != 0) {
            str3 = priceAdditionalInformationItem.closeLabel;
        }
        List list4 = list3;
        String str4 = str3;
        return priceAdditionalInformationItem.copy(str, str2, list, list2, list4, str4);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(PriceAdditionalInformationItem self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        C66302x2 c66302x2 = C66302x2.f265857a;
        output.mo196987z(serialDesc, 0, c66302x2, self.iconId);
        output.mo196987z(serialDesc, 1, c66302x2, self.iconDescription);
        output.mo196987z(serialDesc, 2, interfaceC56343dArr[2], self.enrichedSecondaries);
        output.mo196987z(serialDesc, 3, interfaceC56343dArr[3], self.closeAnalytics);
        output.mo196987z(serialDesc, 4, interfaceC56343dArr[4], self.openAnalytics);
        output.mo196987z(serialDesc, 5, c66302x2, self.closeLabel);
    }

    /* renamed from: component1, reason: from getter */
    public final String getIconId() {
        return this.iconId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getIconDescription() {
        return this.iconDescription;
    }

    public final List<Pair<SDUIText, SDUIText>> component3() {
        return this.enrichedSecondaries;
    }

    public final List<Pair<String, String>> component4() {
        return this.closeAnalytics;
    }

    public final List<Pair<String, String>> component5() {
        return this.openAnalytics;
    }

    /* renamed from: component6, reason: from getter */
    public final String getCloseLabel() {
        return this.closeLabel;
    }

    @NotNull
    public final PriceAdditionalInformationItem copy(String iconId, String iconDescription, List<? extends Pair<? extends SDUIText, ? extends SDUIText>> enrichedSecondaries, List<Pair<String, String>> closeAnalytics, List<Pair<String, String>> openAnalytics, String closeLabel) {
        return new PriceAdditionalInformationItem(iconId, iconDescription, enrichedSecondaries, closeAnalytics, openAnalytics, closeLabel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceAdditionalInformationItem)) {
            return false;
        }
        PriceAdditionalInformationItem priceAdditionalInformationItem = (PriceAdditionalInformationItem) other;
        return Intrinsics.m123810e(this.iconId, priceAdditionalInformationItem.iconId) && Intrinsics.m123810e(this.iconDescription, priceAdditionalInformationItem.iconDescription) && Intrinsics.m123810e(this.enrichedSecondaries, priceAdditionalInformationItem.enrichedSecondaries) && Intrinsics.m123810e(this.closeAnalytics, priceAdditionalInformationItem.closeAnalytics) && Intrinsics.m123810e(this.openAnalytics, priceAdditionalInformationItem.openAnalytics) && Intrinsics.m123810e(this.closeLabel, priceAdditionalInformationItem.closeLabel);
    }

    public final List<Pair<String, String>> getCloseAnalytics() {
        return this.closeAnalytics;
    }

    public final String getCloseLabel() {
        return this.closeLabel;
    }

    public final List<Pair<SDUIText, SDUIText>> getEnrichedSecondaries() {
        return this.enrichedSecondaries;
    }

    public final String getIconDescription() {
        return this.iconDescription;
    }

    public final String getIconId() {
        return this.iconId;
    }

    public final List<Pair<String, String>> getOpenAnalytics() {
        return this.openAnalytics;
    }

    public int hashCode() {
        String str = this.iconId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.iconDescription;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<Pair<SDUIText, SDUIText>> list = this.enrichedSecondaries;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<Pair<String, String>> list2 = this.closeAnalytics;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Pair<String, String>> list3 = this.openAnalytics;
        int iHashCode5 = (iHashCode4 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str3 = this.closeLabel;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PriceAdditionalInformationItem(iconId=" + this.iconId + ", iconDescription=" + this.iconDescription + ", enrichedSecondaries=" + this.enrichedSecondaries + ", closeAnalytics=" + this.closeAnalytics + ", openAnalytics=" + this.openAnalytics + ", closeLabel=" + this.closeLabel + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PriceAdditionalInformationItem(String str, String str2, List<? extends Pair<? extends SDUIText, ? extends SDUIText>> list, List<Pair<String, String>> list2, List<Pair<String, String>> list3, String str3) {
        this.iconId = str;
        this.iconDescription = str2;
        this.enrichedSecondaries = list;
        this.closeAnalytics = list2;
        this.openAnalytics = list3;
        this.closeLabel = str3;
    }
}
