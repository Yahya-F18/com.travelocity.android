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

/* compiled from: PrimaryMessage.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002*)B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J(\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b(\u0010\u0019¨\u0006+"}, m122960d2 = {"Lcom/expedia/bookings/data/pricepresentation/PrimaryMessage;", "", "Lcom/expedia/bookings/data/pricepresentation/PriceLineText;", "priceLineText", "Lcom/expedia/bookings/data/pricepresentation/PriceLineBadge;", "priceLineBadge", "<init>", "(Lcom/expedia/bookings/data/pricepresentation/PriceLineText;Lcom/expedia/bookings/data/pricepresentation/PriceLineBadge;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/bookings/data/pricepresentation/PriceLineText;Lcom/expedia/bookings/data/pricepresentation/PriceLineBadge;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/pricepresentation/PrimaryMessage;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/bookings/data/pricepresentation/PriceLineText;", "component2", "()Lcom/expedia/bookings/data/pricepresentation/PriceLineBadge;", "copy", "(Lcom/expedia/bookings/data/pricepresentation/PriceLineText;Lcom/expedia/bookings/data/pricepresentation/PriceLineBadge;)Lcom/expedia/bookings/data/pricepresentation/PrimaryMessage;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/pricepresentation/PriceLineText;", "getPriceLineText", "Lcom/expedia/bookings/data/pricepresentation/PriceLineBadge;", "getPriceLineBadge", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class PrimaryMessage {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final PriceLineBadge priceLineBadge;
    private final PriceLineText priceLineText;

    /* compiled from: PrimaryMessage.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/pricepresentation/PrimaryMessage$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/pricepresentation/PrimaryMessage;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<PrimaryMessage> serializer() {
            return PrimaryMessage$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ PrimaryMessage(int i14, PriceLineText priceLineText, PriceLineBadge priceLineBadge, C66281s2 c66281s2) {
        if (3 != (i14 & 3)) {
            C66206d2.m207664a(i14, 3, PrimaryMessage$$serializer.INSTANCE.getDescriptor());
        }
        this.priceLineText = priceLineText;
        this.priceLineBadge = priceLineBadge;
    }

    public static /* synthetic */ PrimaryMessage copy$default(PrimaryMessage primaryMessage, PriceLineText priceLineText, PriceLineBadge priceLineBadge, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            priceLineText = primaryMessage.priceLineText;
        }
        if ((i14 & 2) != 0) {
            priceLineBadge = primaryMessage.priceLineBadge;
        }
        return primaryMessage.copy(priceLineText, priceLineBadge);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(PrimaryMessage self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        output.mo196987z(serialDesc, 0, PriceLineText$$serializer.INSTANCE, self.priceLineText);
        output.mo196987z(serialDesc, 1, PriceLineBadge$$serializer.INSTANCE, self.priceLineBadge);
    }

    /* renamed from: component1, reason: from getter */
    public final PriceLineText getPriceLineText() {
        return this.priceLineText;
    }

    /* renamed from: component2, reason: from getter */
    public final PriceLineBadge getPriceLineBadge() {
        return this.priceLineBadge;
    }

    @NotNull
    public final PrimaryMessage copy(PriceLineText priceLineText, PriceLineBadge priceLineBadge) {
        return new PrimaryMessage(priceLineText, priceLineBadge);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrimaryMessage)) {
            return false;
        }
        PrimaryMessage primaryMessage = (PrimaryMessage) other;
        return Intrinsics.m123810e(this.priceLineText, primaryMessage.priceLineText) && Intrinsics.m123810e(this.priceLineBadge, primaryMessage.priceLineBadge);
    }

    public final PriceLineBadge getPriceLineBadge() {
        return this.priceLineBadge;
    }

    public final PriceLineText getPriceLineText() {
        return this.priceLineText;
    }

    public int hashCode() {
        PriceLineText priceLineText = this.priceLineText;
        int iHashCode = (priceLineText == null ? 0 : priceLineText.hashCode()) * 31;
        PriceLineBadge priceLineBadge = this.priceLineBadge;
        return iHashCode + (priceLineBadge != null ? priceLineBadge.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PrimaryMessage(priceLineText=" + this.priceLineText + ", priceLineBadge=" + this.priceLineBadge + ")";
    }

    public PrimaryMessage(PriceLineText priceLineText, PriceLineBadge priceLineBadge) {
        this.priceLineText = priceLineText;
        this.priceLineBadge = priceLineBadge;
    }
}
