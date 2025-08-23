package com.expedia.packages.data;

import com.expedia.bookings.data.pricepresentation.PricePresentation;
import com.expedia.bookings.data.pricepresentation.PricePresentation$$serializer;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66281s2;
import rw3.C66302x2;

/* compiled from: PricePresentationDialogData.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 32\u00020\u0001:\u000243B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bBC\b\u0010\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u0010J'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b \u0010!J:\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b$\u0010!J\u0010\u0010%\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010-\u001a\u0004\b.\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010/\u001a\u0004\b0\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u00101\u001a\u0004\b2\u0010!¨\u00065"}, m122960d2 = {"Lcom/expedia/packages/data/PricePresentationDialogData;", "", "Lcom/expedia/packages/data/Analytics;", "closeAnalytics", "Lcom/expedia/bookings/data/pricepresentation/PricePresentation;", "content", "Lcom/expedia/packages/data/ToolbarData;", "toolbarData", "", "totalPrice", "<init>", "(Lcom/expedia/packages/data/Analytics;Lcom/expedia/bookings/data/pricepresentation/PricePresentation;Lcom/expedia/packages/data/ToolbarData;Ljava/lang/String;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/packages/data/Analytics;Lcom/expedia/bookings/data/pricepresentation/PricePresentation;Lcom/expedia/packages/data/ToolbarData;Ljava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$packages_release", "(Lcom/expedia/packages/data/PricePresentationDialogData;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/packages/data/Analytics;", "component2", "()Lcom/expedia/bookings/data/pricepresentation/PricePresentation;", "component3", "()Lcom/expedia/packages/data/ToolbarData;", "component4", "()Ljava/lang/String;", "copy", "(Lcom/expedia/packages/data/Analytics;Lcom/expedia/bookings/data/pricepresentation/PricePresentation;Lcom/expedia/packages/data/ToolbarData;Ljava/lang/String;)Lcom/expedia/packages/data/PricePresentationDialogData;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/packages/data/Analytics;", "getCloseAnalytics", "Lcom/expedia/bookings/data/pricepresentation/PricePresentation;", "getContent", "Lcom/expedia/packages/data/ToolbarData;", "getToolbarData", "Ljava/lang/String;", "getTotalPrice", "Companion", "$serializer", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes6.dex */
public final /* data */ class PricePresentationDialogData {

    @NotNull
    private final Analytics closeAnalytics;

    @NotNull
    private final PricePresentation content;

    @NotNull
    private final ToolbarData toolbarData;
    private final String totalPrice;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: PricePresentationDialogData.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/packages/data/PricePresentationDialogData$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/packages/data/PricePresentationDialogData;", "serializer", "()Lnw3/d;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<PricePresentationDialogData> serializer() {
            return PricePresentationDialogData$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ PricePresentationDialogData(int i14, Analytics analytics, PricePresentation pricePresentation, ToolbarData toolbarData, String str, C66281s2 c66281s2) {
        if (7 != (i14 & 7)) {
            C66206d2.m207664a(i14, 7, PricePresentationDialogData$$serializer.INSTANCE.getDescriptor());
        }
        this.closeAnalytics = analytics;
        this.content = pricePresentation;
        this.toolbarData = toolbarData;
        if ((i14 & 8) == 0) {
            this.totalPrice = null;
        } else {
            this.totalPrice = str;
        }
    }

    public static /* synthetic */ PricePresentationDialogData copy$default(PricePresentationDialogData pricePresentationDialogData, Analytics analytics, PricePresentation pricePresentation, ToolbarData toolbarData, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            analytics = pricePresentationDialogData.closeAnalytics;
        }
        if ((i14 & 2) != 0) {
            pricePresentation = pricePresentationDialogData.content;
        }
        if ((i14 & 4) != 0) {
            toolbarData = pricePresentationDialogData.toolbarData;
        }
        if ((i14 & 8) != 0) {
            str = pricePresentationDialogData.totalPrice;
        }
        return pricePresentationDialogData.copy(analytics, pricePresentation, toolbarData, str);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$packages_release(PricePresentationDialogData self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        output.mo196976o(serialDesc, 0, Analytics$$serializer.INSTANCE, self.closeAnalytics);
        output.mo196976o(serialDesc, 1, PricePresentation$$serializer.INSTANCE, self.content);
        output.mo196976o(serialDesc, 2, ToolbarData$$serializer.INSTANCE, self.toolbarData);
        if (!output.mo196960F(serialDesc, 3) && self.totalPrice == null) {
            return;
        }
        output.mo196987z(serialDesc, 3, C66302x2.f265857a, self.totalPrice);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Analytics getCloseAnalytics() {
        return this.closeAnalytics;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final PricePresentation getContent() {
        return this.content;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final ToolbarData getToolbarData() {
        return this.toolbarData;
    }

    /* renamed from: component4, reason: from getter */
    public final String getTotalPrice() {
        return this.totalPrice;
    }

    @NotNull
    public final PricePresentationDialogData copy(@NotNull Analytics closeAnalytics, @NotNull PricePresentation content, @NotNull ToolbarData toolbarData, String totalPrice) {
        Intrinsics.checkNotNullParameter(closeAnalytics, "closeAnalytics");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(toolbarData, "toolbarData");
        return new PricePresentationDialogData(closeAnalytics, content, toolbarData, totalPrice);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PricePresentationDialogData)) {
            return false;
        }
        PricePresentationDialogData pricePresentationDialogData = (PricePresentationDialogData) other;
        return Intrinsics.m123810e(this.closeAnalytics, pricePresentationDialogData.closeAnalytics) && Intrinsics.m123810e(this.content, pricePresentationDialogData.content) && Intrinsics.m123810e(this.toolbarData, pricePresentationDialogData.toolbarData) && Intrinsics.m123810e(this.totalPrice, pricePresentationDialogData.totalPrice);
    }

    @NotNull
    public final Analytics getCloseAnalytics() {
        return this.closeAnalytics;
    }

    @NotNull
    public final PricePresentation getContent() {
        return this.content;
    }

    @NotNull
    public final ToolbarData getToolbarData() {
        return this.toolbarData;
    }

    public final String getTotalPrice() {
        return this.totalPrice;
    }

    public int hashCode() {
        int iHashCode = ((((this.closeAnalytics.hashCode() * 31) + this.content.hashCode()) * 31) + this.toolbarData.hashCode()) * 31;
        String str = this.totalPrice;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "PricePresentationDialogData(closeAnalytics=" + this.closeAnalytics + ", content=" + this.content + ", toolbarData=" + this.toolbarData + ", totalPrice=" + this.totalPrice + ")";
    }

    public PricePresentationDialogData(@NotNull Analytics closeAnalytics, @NotNull PricePresentation content, @NotNull ToolbarData toolbarData, String str) {
        Intrinsics.checkNotNullParameter(closeAnalytics, "closeAnalytics");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(toolbarData, "toolbarData");
        this.closeAnalytics = closeAnalytics;
        this.content = content;
        this.toolbarData = toolbarData;
        this.totalPrice = str;
    }

    public /* synthetic */ PricePresentationDialogData(Analytics analytics, PricePresentation pricePresentation, ToolbarData toolbarData, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(analytics, pricePresentation, toolbarData, (i14 & 8) != 0 ? null : str);
    }
}
