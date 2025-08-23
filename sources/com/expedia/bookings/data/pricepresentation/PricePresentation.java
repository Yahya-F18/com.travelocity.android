package com.expedia.bookings.data.pricepresentation;

import java.util.List;
import kotlin.Metadata;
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

/* compiled from: PricePresentation.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 42\u00020\u0001:\u000254B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fBI\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0011J'\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b!\u0010\"JB\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b%\u0010\u001cJ\u0010\u0010&\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b*\u0010+R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010\u001cR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010.\u001a\u0004\b/\u0010\u001eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u00100\u001a\u0004\b1\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u00102\u001a\u0004\b3\u0010\"¨\u00066"}, m122960d2 = {"Lcom/expedia/bookings/data/pricepresentation/PricePresentation;", "", "", "header", "", "Lcom/expedia/bookings/data/pricepresentation/PricePresentationSection;", "sections", "Lcom/expedia/bookings/data/pricepresentation/PricePresentationFooter;", "footer", "Lcom/expedia/bookings/data/pricepresentation/PricePresentationReassuranceCard;", "reassuranceCard", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/data/pricepresentation/PricePresentationFooter;Lcom/expedia/bookings/data/pricepresentation/PricePresentationReassuranceCard;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/util/List;Lcom/expedia/bookings/data/pricepresentation/PricePresentationFooter;Lcom/expedia/bookings/data/pricepresentation/PricePresentationReassuranceCard;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/pricepresentation/PricePresentation;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "()Lcom/expedia/bookings/data/pricepresentation/PricePresentationFooter;", "component4", "()Lcom/expedia/bookings/data/pricepresentation/PricePresentationReassuranceCard;", "copy", "(Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/data/pricepresentation/PricePresentationFooter;Lcom/expedia/bookings/data/pricepresentation/PricePresentationReassuranceCard;)Lcom/expedia/bookings/data/pricepresentation/PricePresentation;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getHeader", "Ljava/util/List;", "getSections", "Lcom/expedia/bookings/data/pricepresentation/PricePresentationFooter;", "getFooter", "Lcom/expedia/bookings/data/pricepresentation/PricePresentationReassuranceCard;", "getReassuranceCard", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class PricePresentation {
    private final PricePresentationFooter footer;

    @NotNull
    private final String header;
    private final PricePresentationReassuranceCard reassuranceCard;

    @NotNull
    private final List<PricePresentationSection> sections;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {null, new C66213f(PricePresentationSection$$serializer.INSTANCE), null, null};

    /* compiled from: PricePresentation.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/pricepresentation/PricePresentation$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/pricepresentation/PricePresentation;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<PricePresentation> serializer() {
            return PricePresentation$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ PricePresentation(int i14, String str, List list, PricePresentationFooter pricePresentationFooter, PricePresentationReassuranceCard pricePresentationReassuranceCard, C66281s2 c66281s2) {
        if (7 != (i14 & 7)) {
            C66206d2.m207664a(i14, 7, PricePresentation$$serializer.INSTANCE.getDescriptor());
        }
        this.header = str;
        this.sections = list;
        this.footer = pricePresentationFooter;
        if ((i14 & 8) == 0) {
            this.reassuranceCard = null;
        } else {
            this.reassuranceCard = pricePresentationReassuranceCard;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PricePresentation copy$default(PricePresentation pricePresentation, String str, List list, PricePresentationFooter pricePresentationFooter, PricePresentationReassuranceCard pricePresentationReassuranceCard, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = pricePresentation.header;
        }
        if ((i14 & 2) != 0) {
            list = pricePresentation.sections;
        }
        if ((i14 & 4) != 0) {
            pricePresentationFooter = pricePresentation.footer;
        }
        if ((i14 & 8) != 0) {
            pricePresentationReassuranceCard = pricePresentation.reassuranceCard;
        }
        return pricePresentation.copy(str, list, pricePresentationFooter, pricePresentationReassuranceCard);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(PricePresentation self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196984w(serialDesc, 0, self.header);
        output.mo196976o(serialDesc, 1, interfaceC56343dArr[1], self.sections);
        output.mo196987z(serialDesc, 2, PricePresentationFooter$$serializer.INSTANCE, self.footer);
        if (!output.mo196960F(serialDesc, 3) && self.reassuranceCard == null) {
            return;
        }
        output.mo196987z(serialDesc, 3, PricePresentationReassuranceCard$$serializer.INSTANCE, self.reassuranceCard);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    @NotNull
    public final List<PricePresentationSection> component2() {
        return this.sections;
    }

    /* renamed from: component3, reason: from getter */
    public final PricePresentationFooter getFooter() {
        return this.footer;
    }

    /* renamed from: component4, reason: from getter */
    public final PricePresentationReassuranceCard getReassuranceCard() {
        return this.reassuranceCard;
    }

    @NotNull
    public final PricePresentation copy(@NotNull String header, @NotNull List<PricePresentationSection> sections, PricePresentationFooter footer, PricePresentationReassuranceCard reassuranceCard) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(sections, "sections");
        return new PricePresentation(header, sections, footer, reassuranceCard);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PricePresentation)) {
            return false;
        }
        PricePresentation pricePresentation = (PricePresentation) other;
        return Intrinsics.m123810e(this.header, pricePresentation.header) && Intrinsics.m123810e(this.sections, pricePresentation.sections) && Intrinsics.m123810e(this.footer, pricePresentation.footer) && Intrinsics.m123810e(this.reassuranceCard, pricePresentation.reassuranceCard);
    }

    public final PricePresentationFooter getFooter() {
        return this.footer;
    }

    @NotNull
    public final String getHeader() {
        return this.header;
    }

    public final PricePresentationReassuranceCard getReassuranceCard() {
        return this.reassuranceCard;
    }

    @NotNull
    public final List<PricePresentationSection> getSections() {
        return this.sections;
    }

    public int hashCode() {
        int iHashCode = ((this.header.hashCode() * 31) + this.sections.hashCode()) * 31;
        PricePresentationFooter pricePresentationFooter = this.footer;
        int iHashCode2 = (iHashCode + (pricePresentationFooter == null ? 0 : pricePresentationFooter.hashCode())) * 31;
        PricePresentationReassuranceCard pricePresentationReassuranceCard = this.reassuranceCard;
        return iHashCode2 + (pricePresentationReassuranceCard != null ? pricePresentationReassuranceCard.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PricePresentation(header=" + this.header + ", sections=" + this.sections + ", footer=" + this.footer + ", reassuranceCard=" + this.reassuranceCard + ")";
    }

    public PricePresentation(@NotNull String header, @NotNull List<PricePresentationSection> sections, PricePresentationFooter pricePresentationFooter, PricePresentationReassuranceCard pricePresentationReassuranceCard) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(sections, "sections");
        this.header = header;
        this.sections = sections;
        this.footer = pricePresentationFooter;
        this.reassuranceCard = pricePresentationReassuranceCard;
    }

    public /* synthetic */ PricePresentation(String str, List list, PricePresentationFooter pricePresentationFooter, PricePresentationReassuranceCard pricePresentationReassuranceCard, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, pricePresentationFooter, (i14 & 8) != 0 ? null : pricePresentationReassuranceCard);
    }
}
