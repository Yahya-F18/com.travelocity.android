package com.expedia.bookings.apollographql.Checkout.fragment;

import com.expedia.bookings.apollographql.type.UISignal;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckoutUISignal.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\"#B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ>\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b \u0010\u000eR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b!\u0010\u000e¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/fragment/CheckoutUISignal;", "Lma/m0;", "Lcom/expedia/bookings/apollographql/type/UISignal;", "signal", "", "Lcom/expedia/bookings/apollographql/Checkout/fragment/CheckoutUISignal$DomainInfoList;", "domainInfoList", "Lcom/expedia/bookings/apollographql/Checkout/fragment/CheckoutUISignal$Payload;", "payload", "<init>", "(Lcom/expedia/bookings/apollographql/type/UISignal;Ljava/util/List;Ljava/util/List;)V", "component1", "()Lcom/expedia/bookings/apollographql/type/UISignal;", "component2", "()Ljava/util/List;", "component3", "copy", "(Lcom/expedia/bookings/apollographql/type/UISignal;Ljava/util/List;Ljava/util/List;)Lcom/expedia/bookings/apollographql/Checkout/fragment/CheckoutUISignal;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/apollographql/type/UISignal;", "getSignal", "Ljava/util/List;", "getDomainInfoList", "getPayload", "DomainInfoList", "Payload", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CheckoutUISignal implements InterfaceC46486m0 {
    private final List<DomainInfoList> domainInfoList;
    private final List<Payload> payload;

    @NotNull
    private final UISignal signal;

    /* compiled from: CheckoutUISignal.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/fragment/CheckoutUISignal$DomainInfoList;", "", "__typename", "", "checkoutDomainInfo", "Lcom/expedia/bookings/apollographql/Checkout/fragment/CheckoutDomainInfo;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/Checkout/fragment/CheckoutDomainInfo;)V", "get__typename", "()Ljava/lang/String;", "getCheckoutDomainInfo", "()Lcom/expedia/bookings/apollographql/Checkout/fragment/CheckoutDomainInfo;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class DomainInfoList {

        @NotNull
        private final String __typename;

        @NotNull
        private final CheckoutDomainInfo checkoutDomainInfo;

        public DomainInfoList(@NotNull String __typename, @NotNull CheckoutDomainInfo checkoutDomainInfo) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(checkoutDomainInfo, "checkoutDomainInfo");
            this.__typename = __typename;
            this.checkoutDomainInfo = checkoutDomainInfo;
        }

        public static /* synthetic */ DomainInfoList copy$default(DomainInfoList domainInfoList, String str, CheckoutDomainInfo checkoutDomainInfo, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = domainInfoList.__typename;
            }
            if ((i14 & 2) != 0) {
                checkoutDomainInfo = domainInfoList.checkoutDomainInfo;
            }
            return domainInfoList.copy(str, checkoutDomainInfo);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final CheckoutDomainInfo getCheckoutDomainInfo() {
            return this.checkoutDomainInfo;
        }

        @NotNull
        public final DomainInfoList copy(@NotNull String __typename, @NotNull CheckoutDomainInfo checkoutDomainInfo) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(checkoutDomainInfo, "checkoutDomainInfo");
            return new DomainInfoList(__typename, checkoutDomainInfo);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DomainInfoList)) {
                return false;
            }
            DomainInfoList domainInfoList = (DomainInfoList) other;
            return Intrinsics.m123810e(this.__typename, domainInfoList.__typename) && Intrinsics.m123810e(this.checkoutDomainInfo, domainInfoList.checkoutDomainInfo);
        }

        @NotNull
        public final CheckoutDomainInfo getCheckoutDomainInfo() {
            return this.checkoutDomainInfo;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.checkoutDomainInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "DomainInfoList(__typename=" + this.__typename + ", checkoutDomainInfo=" + this.checkoutDomainInfo + ")";
        }
    }

    /* compiled from: CheckoutUISignal.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/fragment/CheckoutUISignal$Payload;", "", "__typename", "", "signalDetail", "Lcom/expedia/bookings/apollographql/Checkout/fragment/SignalDetail;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/Checkout/fragment/SignalDetail;)V", "get__typename", "()Ljava/lang/String;", "getSignalDetail", "()Lcom/expedia/bookings/apollographql/Checkout/fragment/SignalDetail;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Payload {

        @NotNull
        private final String __typename;

        @NotNull
        private final SignalDetail signalDetail;

        public Payload(@NotNull String __typename, @NotNull SignalDetail signalDetail) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(signalDetail, "signalDetail");
            this.__typename = __typename;
            this.signalDetail = signalDetail;
        }

        public static /* synthetic */ Payload copy$default(Payload payload, String str, SignalDetail signalDetail, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = payload.__typename;
            }
            if ((i14 & 2) != 0) {
                signalDetail = payload.signalDetail;
            }
            return payload.copy(str, signalDetail);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final SignalDetail getSignalDetail() {
            return this.signalDetail;
        }

        @NotNull
        public final Payload copy(@NotNull String __typename, @NotNull SignalDetail signalDetail) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(signalDetail, "signalDetail");
            return new Payload(__typename, signalDetail);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Payload)) {
                return false;
            }
            Payload payload = (Payload) other;
            return Intrinsics.m123810e(this.__typename, payload.__typename) && Intrinsics.m123810e(this.signalDetail, payload.signalDetail);
        }

        @NotNull
        public final SignalDetail getSignalDetail() {
            return this.signalDetail;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.signalDetail.hashCode();
        }

        @NotNull
        public String toString() {
            return "Payload(__typename=" + this.__typename + ", signalDetail=" + this.signalDetail + ")";
        }
    }

    public CheckoutUISignal(@NotNull UISignal signal, List<DomainInfoList> list, List<Payload> list2) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        this.signal = signal;
        this.domainInfoList = list;
        this.payload = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CheckoutUISignal copy$default(CheckoutUISignal checkoutUISignal, UISignal uISignal, List list, List list2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            uISignal = checkoutUISignal.signal;
        }
        if ((i14 & 2) != 0) {
            list = checkoutUISignal.domainInfoList;
        }
        if ((i14 & 4) != 0) {
            list2 = checkoutUISignal.payload;
        }
        return checkoutUISignal.copy(uISignal, list, list2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final UISignal getSignal() {
        return this.signal;
    }

    public final List<DomainInfoList> component2() {
        return this.domainInfoList;
    }

    public final List<Payload> component3() {
        return this.payload;
    }

    @NotNull
    public final CheckoutUISignal copy(@NotNull UISignal signal, List<DomainInfoList> domainInfoList, List<Payload> payload) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        return new CheckoutUISignal(signal, domainInfoList, payload);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckoutUISignal)) {
            return false;
        }
        CheckoutUISignal checkoutUISignal = (CheckoutUISignal) other;
        return this.signal == checkoutUISignal.signal && Intrinsics.m123810e(this.domainInfoList, checkoutUISignal.domainInfoList) && Intrinsics.m123810e(this.payload, checkoutUISignal.payload);
    }

    public final List<DomainInfoList> getDomainInfoList() {
        return this.domainInfoList;
    }

    public final List<Payload> getPayload() {
        return this.payload;
    }

    @NotNull
    public final UISignal getSignal() {
        return this.signal;
    }

    public int hashCode() {
        int iHashCode = this.signal.hashCode() * 31;
        List<DomainInfoList> list = this.domainInfoList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<Payload> list2 = this.payload;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CheckoutUISignal(signal=" + this.signal + ", domainInfoList=" + this.domainInfoList + ", payload=" + this.payload + ")";
    }
}
