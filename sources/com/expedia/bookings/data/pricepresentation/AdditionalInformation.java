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

/* compiled from: AdditionalInformation.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u0000 ;2\u00020\u0001:\u0002<;B\u0081\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007\u0012\u001c\b\u0002\u0010\u000b\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t\u0018\u00010\u0007\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\u001a\u0010\r\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\t\u0018\u00010\u0007¢\u0006\u0004\b\u000e\u0010\u000fB\u009b\u0001\b\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007\u0012\u001a\u0010\u000b\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t\u0018\u00010\u0007\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007\u0012\u001a\u0010\r\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\t\u0018\u00010\u0007\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u000e\u0010\u0014J'\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001fJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u001fJ\u0010\u0010\"\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u001fJ\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007HÆ\u0003¢\u0006\u0004\b#\u0010$J$\u0010%\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b%\u0010$J\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00020\n0\u0007HÆ\u0003¢\u0006\u0004\b&\u0010$J$\u0010'\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\t\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b'\u0010$J\u0098\u0001\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u001c\b\u0002\u0010\u000b\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t\u0018\u00010\u00072\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\u001c\b\u0002\u0010\r\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\t\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b*\u0010\u001fJ\u0010\u0010+\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b+\u0010,J\u001a\u0010/\u001a\u00020.2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b/\u00100R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00101\u001a\u0004\b2\u0010\u001fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u00101\u001a\u0004\b3\u0010\u001fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u00101\u001a\u0004\b4\u0010\u001fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u00101\u001a\u0004\b5\u0010\u001fR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u00106\u001a\u0004\b7\u0010$R+\u0010\u000b\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u000b\u00106\u001a\u0004\b8\u0010$R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u00078\u0006¢\u0006\f\n\u0004\b\f\u00106\u001a\u0004\b9\u0010$R+\u0010\r\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\t\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\r\u00106\u001a\u0004\b:\u0010$¨\u0006="}, m122960d2 = {"Lcom/expedia/bookings/data/pricepresentation/AdditionalInformation;", "", "", "primary", MJExtensionShareKt.SHARE_TRIP_ICON_ID, MJExtensionShareKt.SHARE_TRIP_ICON_DESCRIPTION, "closeLabel", "", "secondaries", "Lkotlin/Pair;", "Lcom/expedia/bookings/data/sdui/text/SDUIText;", "enrichedSecondariesPair", "enrichedSecondaries", "analytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/pricepresentation/AdditionalInformation;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Ljava/util/List;", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Lcom/expedia/bookings/data/pricepresentation/AdditionalInformation;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPrimary", "getIconId", "getIconDescription", "getCloseLabel", "Ljava/util/List;", "getSecondaries", "getEnrichedSecondariesPair", "getEnrichedSecondaries", "getAnalytics", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class AdditionalInformation {

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final List<Pair<String, String>> analytics;

    @NotNull
    private final String closeLabel;

    @NotNull
    private final List<SDUIText> enrichedSecondaries;
    private final List<Pair<SDUIText, SDUIText>> enrichedSecondariesPair;
    private final String iconDescription;
    private final String iconId;

    @NotNull
    private final String primary;

    @NotNull
    private final List<String> secondaries;

    /* compiled from: AdditionalInformation.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/pricepresentation/AdditionalInformation$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/pricepresentation/AdditionalInformation;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<AdditionalInformation> serializer() {
            return AdditionalInformation$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        C66302x2 c66302x2 = C66302x2.f265857a;
        C66213f c66213f = new C66213f(c66302x2);
        SDUIText.Companion companion = SDUIText.INSTANCE;
        $childSerializers = new InterfaceC56343d[]{null, null, null, null, c66213f, new C66213f(new C66305y1(companion.serializer(), companion.serializer())), new C66213f(companion.serializer()), new C66213f(new C66305y1(c66302x2, c66302x2))};
    }

    public /* synthetic */ AdditionalInformation(int i14, String str, String str2, String str3, String str4, List list, List list2, List list3, List list4, C66281s2 c66281s2) {
        if (223 != (i14 & 223)) {
            C66206d2.m207664a(i14, 223, AdditionalInformation$$serializer.INSTANCE.getDescriptor());
        }
        this.primary = str;
        this.iconId = str2;
        this.iconDescription = str3;
        this.closeLabel = str4;
        this.secondaries = list;
        if ((i14 & 32) == 0) {
            this.enrichedSecondariesPair = null;
        } else {
            this.enrichedSecondariesPair = list2;
        }
        this.enrichedSecondaries = list3;
        this.analytics = list4;
    }

    public static /* synthetic */ AdditionalInformation copy$default(AdditionalInformation additionalInformation, String str, String str2, String str3, String str4, List list, List list2, List list3, List list4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = additionalInformation.primary;
        }
        if ((i14 & 2) != 0) {
            str2 = additionalInformation.iconId;
        }
        if ((i14 & 4) != 0) {
            str3 = additionalInformation.iconDescription;
        }
        if ((i14 & 8) != 0) {
            str4 = additionalInformation.closeLabel;
        }
        if ((i14 & 16) != 0) {
            list = additionalInformation.secondaries;
        }
        if ((i14 & 32) != 0) {
            list2 = additionalInformation.enrichedSecondariesPair;
        }
        if ((i14 & 64) != 0) {
            list3 = additionalInformation.enrichedSecondaries;
        }
        if ((i14 & 128) != 0) {
            list4 = additionalInformation.analytics;
        }
        List list5 = list3;
        List list6 = list4;
        List list7 = list;
        List list8 = list2;
        return additionalInformation.copy(str, str2, str3, str4, list7, list8, list5, list6);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(AdditionalInformation self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196984w(serialDesc, 0, self.primary);
        C66302x2 c66302x2 = C66302x2.f265857a;
        output.mo196987z(serialDesc, 1, c66302x2, self.iconId);
        output.mo196987z(serialDesc, 2, c66302x2, self.iconDescription);
        output.mo196984w(serialDesc, 3, self.closeLabel);
        output.mo196976o(serialDesc, 4, interfaceC56343dArr[4], self.secondaries);
        if (output.mo196960F(serialDesc, 5) || self.enrichedSecondariesPair != null) {
            output.mo196987z(serialDesc, 5, interfaceC56343dArr[5], self.enrichedSecondariesPair);
        }
        output.mo196976o(serialDesc, 6, interfaceC56343dArr[6], self.enrichedSecondaries);
        output.mo196987z(serialDesc, 7, interfaceC56343dArr[7], self.analytics);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    /* renamed from: component2, reason: from getter */
    public final String getIconId() {
        return this.iconId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getIconDescription() {
        return this.iconDescription;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getCloseLabel() {
        return this.closeLabel;
    }

    @NotNull
    public final List<String> component5() {
        return this.secondaries;
    }

    public final List<Pair<SDUIText, SDUIText>> component6() {
        return this.enrichedSecondariesPair;
    }

    @NotNull
    public final List<SDUIText> component7() {
        return this.enrichedSecondaries;
    }

    public final List<Pair<String, String>> component8() {
        return this.analytics;
    }

    @NotNull
    public final AdditionalInformation copy(@NotNull String primary, String iconId, String iconDescription, @NotNull String closeLabel, @NotNull List<String> secondaries, List<? extends Pair<? extends SDUIText, ? extends SDUIText>> enrichedSecondariesPair, @NotNull List<? extends SDUIText> enrichedSecondaries, List<Pair<String, String>> analytics) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(closeLabel, "closeLabel");
        Intrinsics.checkNotNullParameter(secondaries, "secondaries");
        Intrinsics.checkNotNullParameter(enrichedSecondaries, "enrichedSecondaries");
        return new AdditionalInformation(primary, iconId, iconDescription, closeLabel, secondaries, enrichedSecondariesPair, enrichedSecondaries, analytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdditionalInformation)) {
            return false;
        }
        AdditionalInformation additionalInformation = (AdditionalInformation) other;
        return Intrinsics.m123810e(this.primary, additionalInformation.primary) && Intrinsics.m123810e(this.iconId, additionalInformation.iconId) && Intrinsics.m123810e(this.iconDescription, additionalInformation.iconDescription) && Intrinsics.m123810e(this.closeLabel, additionalInformation.closeLabel) && Intrinsics.m123810e(this.secondaries, additionalInformation.secondaries) && Intrinsics.m123810e(this.enrichedSecondariesPair, additionalInformation.enrichedSecondariesPair) && Intrinsics.m123810e(this.enrichedSecondaries, additionalInformation.enrichedSecondaries) && Intrinsics.m123810e(this.analytics, additionalInformation.analytics);
    }

    public final List<Pair<String, String>> getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getCloseLabel() {
        return this.closeLabel;
    }

    @NotNull
    public final List<SDUIText> getEnrichedSecondaries() {
        return this.enrichedSecondaries;
    }

    public final List<Pair<SDUIText, SDUIText>> getEnrichedSecondariesPair() {
        return this.enrichedSecondariesPair;
    }

    public final String getIconDescription() {
        return this.iconDescription;
    }

    public final String getIconId() {
        return this.iconId;
    }

    @NotNull
    public final String getPrimary() {
        return this.primary;
    }

    @NotNull
    public final List<String> getSecondaries() {
        return this.secondaries;
    }

    public int hashCode() {
        int iHashCode = this.primary.hashCode() * 31;
        String str = this.iconId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.iconDescription;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.closeLabel.hashCode()) * 31) + this.secondaries.hashCode()) * 31;
        List<Pair<SDUIText, SDUIText>> list = this.enrichedSecondariesPair;
        int iHashCode4 = (((iHashCode3 + (list == null ? 0 : list.hashCode())) * 31) + this.enrichedSecondaries.hashCode()) * 31;
        List<Pair<String, String>> list2 = this.analytics;
        return iHashCode4 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AdditionalInformation(primary=" + this.primary + ", iconId=" + this.iconId + ", iconDescription=" + this.iconDescription + ", closeLabel=" + this.closeLabel + ", secondaries=" + this.secondaries + ", enrichedSecondariesPair=" + this.enrichedSecondariesPair + ", enrichedSecondaries=" + this.enrichedSecondaries + ", analytics=" + this.analytics + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AdditionalInformation(@NotNull String primary, String str, String str2, @NotNull String closeLabel, @NotNull List<String> secondaries, List<? extends Pair<? extends SDUIText, ? extends SDUIText>> list, @NotNull List<? extends SDUIText> enrichedSecondaries, List<Pair<String, String>> list2) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(closeLabel, "closeLabel");
        Intrinsics.checkNotNullParameter(secondaries, "secondaries");
        Intrinsics.checkNotNullParameter(enrichedSecondaries, "enrichedSecondaries");
        this.primary = primary;
        this.iconId = str;
        this.iconDescription = str2;
        this.closeLabel = closeLabel;
        this.secondaries = secondaries;
        this.enrichedSecondariesPair = list;
        this.enrichedSecondaries = enrichedSecondaries;
        this.analytics = list2;
    }

    public /* synthetic */ AdditionalInformation(String str, String str2, String str3, String str4, List list, List list2, List list3, List list4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, list, (i14 & 32) != 0 ? null : list2, list3, list4);
    }
}
