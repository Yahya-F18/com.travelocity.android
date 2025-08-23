package com.expedia.bookings.data.pricepresentation;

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

/* compiled from: PricePresentationLineItem.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0002'&B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J&\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0016R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b%\u0010\u0016¨\u0006("}, m122960d2 = {"Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItem;", "", "Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItemEntry;", "name", "enrichedValue", "<init>", "(Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItemEntry;Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItemEntry;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/bookings/data/pricepresentation/PricePresentationLineItemEntry;Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItemEntry;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItem;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItemEntry;", "component2", "copy", "(Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItemEntry;Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItemEntry;)Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItem;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItemEntry;", "getName", "getEnrichedValue", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class PricePresentationLineItem {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final PricePresentationLineItemEntry enrichedValue;

    @NotNull
    private final PricePresentationLineItemEntry name;

    /* compiled from: PricePresentationLineItem.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItem$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItem;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<PricePresentationLineItem> serializer() {
            return PricePresentationLineItem$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ PricePresentationLineItem(int i14, PricePresentationLineItemEntry pricePresentationLineItemEntry, PricePresentationLineItemEntry pricePresentationLineItemEntry2, C66281s2 c66281s2) {
        if (3 != (i14 & 3)) {
            C66206d2.m207664a(i14, 3, PricePresentationLineItem$$serializer.INSTANCE.getDescriptor());
        }
        this.name = pricePresentationLineItemEntry;
        this.enrichedValue = pricePresentationLineItemEntry2;
    }

    public static /* synthetic */ PricePresentationLineItem copy$default(PricePresentationLineItem pricePresentationLineItem, PricePresentationLineItemEntry pricePresentationLineItemEntry, PricePresentationLineItemEntry pricePresentationLineItemEntry2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            pricePresentationLineItemEntry = pricePresentationLineItem.name;
        }
        if ((i14 & 2) != 0) {
            pricePresentationLineItemEntry2 = pricePresentationLineItem.enrichedValue;
        }
        return pricePresentationLineItem.copy(pricePresentationLineItemEntry, pricePresentationLineItemEntry2);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(PricePresentationLineItem self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        PricePresentationLineItemEntry$$serializer pricePresentationLineItemEntry$$serializer = PricePresentationLineItemEntry$$serializer.INSTANCE;
        output.mo196976o(serialDesc, 0, pricePresentationLineItemEntry$$serializer, self.name);
        output.mo196987z(serialDesc, 1, pricePresentationLineItemEntry$$serializer, self.enrichedValue);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final PricePresentationLineItemEntry getName() {
        return this.name;
    }

    /* renamed from: component2, reason: from getter */
    public final PricePresentationLineItemEntry getEnrichedValue() {
        return this.enrichedValue;
    }

    @NotNull
    public final PricePresentationLineItem copy(@NotNull PricePresentationLineItemEntry name, PricePresentationLineItemEntry enrichedValue) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new PricePresentationLineItem(name, enrichedValue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PricePresentationLineItem)) {
            return false;
        }
        PricePresentationLineItem pricePresentationLineItem = (PricePresentationLineItem) other;
        return Intrinsics.m123810e(this.name, pricePresentationLineItem.name) && Intrinsics.m123810e(this.enrichedValue, pricePresentationLineItem.enrichedValue);
    }

    public final PricePresentationLineItemEntry getEnrichedValue() {
        return this.enrichedValue;
    }

    @NotNull
    public final PricePresentationLineItemEntry getName() {
        return this.name;
    }

    public int hashCode() {
        int iHashCode = this.name.hashCode() * 31;
        PricePresentationLineItemEntry pricePresentationLineItemEntry = this.enrichedValue;
        return iHashCode + (pricePresentationLineItemEntry == null ? 0 : pricePresentationLineItemEntry.hashCode());
    }

    @NotNull
    public String toString() {
        return "PricePresentationLineItem(name=" + this.name + ", enrichedValue=" + this.enrichedValue + ")";
    }

    public PricePresentationLineItem(@NotNull PricePresentationLineItemEntry name, PricePresentationLineItemEntry pricePresentationLineItemEntry) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.enrichedValue = pricePresentationLineItemEntry;
    }
}
