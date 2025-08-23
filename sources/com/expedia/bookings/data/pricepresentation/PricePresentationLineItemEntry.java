package com.expedia.bookings.data.pricepresentation;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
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

/* compiled from: PricePresentationLineItemEntry.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0002+*B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bB5\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ,\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\tHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u0018R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010(\u001a\u0004\b)\u0010\u001a¨\u0006,"}, m122960d2 = {"Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItemEntry;", "", "Lcom/expedia/bookings/data/pricepresentation/PrimaryMessage;", "primaryMessage", "", "Lcom/expedia/bookings/data/pricepresentation/PriceLineText;", "secondaryMessages", "<init>", "(Lcom/expedia/bookings/data/pricepresentation/PrimaryMessage;Ljava/util/List;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/bookings/data/pricepresentation/PrimaryMessage;Ljava/util/List;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItemEntry;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/bookings/data/pricepresentation/PrimaryMessage;", "component2", "()Ljava/util/List;", "copy", "(Lcom/expedia/bookings/data/pricepresentation/PrimaryMessage;Ljava/util/List;)Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItemEntry;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/pricepresentation/PrimaryMessage;", "getPrimaryMessage", "Ljava/util/List;", "getSecondaryMessages", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class PricePresentationLineItemEntry {
    private final PrimaryMessage primaryMessage;

    @NotNull
    private final List<PriceLineText> secondaryMessages;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {null, new C66213f(PriceLineText$$serializer.INSTANCE)};

    /* compiled from: PricePresentationLineItemEntry.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItemEntry$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItemEntry;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<PricePresentationLineItemEntry> serializer() {
            return PricePresentationLineItemEntry$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ PricePresentationLineItemEntry(int i14, PrimaryMessage primaryMessage, List list, C66281s2 c66281s2) {
        if (1 != (i14 & 1)) {
            C66206d2.m207664a(i14, 1, PricePresentationLineItemEntry$$serializer.INSTANCE.getDescriptor());
        }
        this.primaryMessage = primaryMessage;
        if ((i14 & 2) == 0) {
            this.secondaryMessages = C41063f.m123527n();
        } else {
            this.secondaryMessages = list;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PricePresentationLineItemEntry copy$default(PricePresentationLineItemEntry pricePresentationLineItemEntry, PrimaryMessage primaryMessage, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            primaryMessage = pricePresentationLineItemEntry.primaryMessage;
        }
        if ((i14 & 2) != 0) {
            list = pricePresentationLineItemEntry.secondaryMessages;
        }
        return pricePresentationLineItemEntry.copy(primaryMessage, list);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(PricePresentationLineItemEntry self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196987z(serialDesc, 0, PrimaryMessage$$serializer.INSTANCE, self.primaryMessage);
        if (!output.mo196960F(serialDesc, 1) && Intrinsics.m123810e(self.secondaryMessages, C41063f.m123527n())) {
            return;
        }
        output.mo196976o(serialDesc, 1, interfaceC56343dArr[1], self.secondaryMessages);
    }

    /* renamed from: component1, reason: from getter */
    public final PrimaryMessage getPrimaryMessage() {
        return this.primaryMessage;
    }

    @NotNull
    public final List<PriceLineText> component2() {
        return this.secondaryMessages;
    }

    @NotNull
    public final PricePresentationLineItemEntry copy(PrimaryMessage primaryMessage, @NotNull List<PriceLineText> secondaryMessages) {
        Intrinsics.checkNotNullParameter(secondaryMessages, "secondaryMessages");
        return new PricePresentationLineItemEntry(primaryMessage, secondaryMessages);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PricePresentationLineItemEntry)) {
            return false;
        }
        PricePresentationLineItemEntry pricePresentationLineItemEntry = (PricePresentationLineItemEntry) other;
        return Intrinsics.m123810e(this.primaryMessage, pricePresentationLineItemEntry.primaryMessage) && Intrinsics.m123810e(this.secondaryMessages, pricePresentationLineItemEntry.secondaryMessages);
    }

    public final PrimaryMessage getPrimaryMessage() {
        return this.primaryMessage;
    }

    @NotNull
    public final List<PriceLineText> getSecondaryMessages() {
        return this.secondaryMessages;
    }

    public int hashCode() {
        PrimaryMessage primaryMessage = this.primaryMessage;
        return ((primaryMessage == null ? 0 : primaryMessage.hashCode()) * 31) + this.secondaryMessages.hashCode();
    }

    @NotNull
    public String toString() {
        return "PricePresentationLineItemEntry(primaryMessage=" + this.primaryMessage + ", secondaryMessages=" + this.secondaryMessages + ")";
    }

    public PricePresentationLineItemEntry(PrimaryMessage primaryMessage, @NotNull List<PriceLineText> secondaryMessages) {
        Intrinsics.checkNotNullParameter(secondaryMessages, "secondaryMessages");
        this.primaryMessage = primaryMessage;
        this.secondaryMessages = secondaryMessages;
    }

    public /* synthetic */ PricePresentationLineItemEntry(PrimaryMessage primaryMessage, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(primaryMessage, (i14 & 2) != 0 ? C41063f.m123527n() : list);
    }
}
