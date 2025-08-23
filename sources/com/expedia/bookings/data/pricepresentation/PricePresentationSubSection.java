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

/* compiled from: PricePresentationSubSection.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002*)B\u001f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B5\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J,\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0017R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b(\u0010\u0019¨\u0006+"}, m122960d2 = {"Lcom/expedia/bookings/data/pricepresentation/PricePresentationSubSection;", "", "Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItem;", "header", "", "items", "<init>", "(Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItem;Ljava/util/List;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/bookings/data/pricepresentation/PricePresentationLineItem;Ljava/util/List;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/pricepresentation/PricePresentationSubSection;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItem;", "component2", "()Ljava/util/List;", "copy", "(Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItem;Ljava/util/List;)Lcom/expedia/bookings/data/pricepresentation/PricePresentationSubSection;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItem;", "getHeader", "Ljava/util/List;", "getItems", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class PricePresentationSubSection {
    private final PricePresentationLineItem header;

    @NotNull
    private final List<PricePresentationLineItem> items;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {null, new C66213f(PricePresentationLineItem$$serializer.INSTANCE)};

    /* compiled from: PricePresentationSubSection.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/pricepresentation/PricePresentationSubSection$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/pricepresentation/PricePresentationSubSection;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<PricePresentationSubSection> serializer() {
            return PricePresentationSubSection$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ PricePresentationSubSection(int i14, PricePresentationLineItem pricePresentationLineItem, List list, C66281s2 c66281s2) {
        if (3 != (i14 & 3)) {
            C66206d2.m207664a(i14, 3, PricePresentationSubSection$$serializer.INSTANCE.getDescriptor());
        }
        this.header = pricePresentationLineItem;
        this.items = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PricePresentationSubSection copy$default(PricePresentationSubSection pricePresentationSubSection, PricePresentationLineItem pricePresentationLineItem, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            pricePresentationLineItem = pricePresentationSubSection.header;
        }
        if ((i14 & 2) != 0) {
            list = pricePresentationSubSection.items;
        }
        return pricePresentationSubSection.copy(pricePresentationLineItem, list);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(PricePresentationSubSection self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196987z(serialDesc, 0, PricePresentationLineItem$$serializer.INSTANCE, self.header);
        output.mo196976o(serialDesc, 1, interfaceC56343dArr[1], self.items);
    }

    /* renamed from: component1, reason: from getter */
    public final PricePresentationLineItem getHeader() {
        return this.header;
    }

    @NotNull
    public final List<PricePresentationLineItem> component2() {
        return this.items;
    }

    @NotNull
    public final PricePresentationSubSection copy(PricePresentationLineItem header, @NotNull List<PricePresentationLineItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        return new PricePresentationSubSection(header, items);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PricePresentationSubSection)) {
            return false;
        }
        PricePresentationSubSection pricePresentationSubSection = (PricePresentationSubSection) other;
        return Intrinsics.m123810e(this.header, pricePresentationSubSection.header) && Intrinsics.m123810e(this.items, pricePresentationSubSection.items);
    }

    public final PricePresentationLineItem getHeader() {
        return this.header;
    }

    @NotNull
    public final List<PricePresentationLineItem> getItems() {
        return this.items;
    }

    public int hashCode() {
        PricePresentationLineItem pricePresentationLineItem = this.header;
        return ((pricePresentationLineItem == null ? 0 : pricePresentationLineItem.hashCode()) * 31) + this.items.hashCode();
    }

    @NotNull
    public String toString() {
        return "PricePresentationSubSection(header=" + this.header + ", items=" + this.items + ")";
    }

    public PricePresentationSubSection(PricePresentationLineItem pricePresentationLineItem, @NotNull List<PricePresentationLineItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.header = pricePresentationLineItem;
        this.items = items;
    }
}
