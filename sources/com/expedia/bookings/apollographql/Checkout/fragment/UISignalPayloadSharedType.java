package com.expedia.bookings.apollographql.Checkout.fragment;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: UISignalPayloadSharedType.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001fB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ6\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u000bJ\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001e\u0010\u000b¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/fragment/UISignalPayloadSharedType;", "Lma/m0;", "", "publisherModule", "", "Lcom/expedia/bookings/apollographql/Checkout/fragment/UISignalPayloadSharedType$SignalDetail;", "signalDetails", "signalUrn", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Lcom/expedia/bookings/apollographql/Checkout/fragment/UISignalPayloadSharedType;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPublisherModule", "Ljava/util/List;", "getSignalDetails", "getSignalUrn", "SignalDetail", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class UISignalPayloadSharedType implements InterfaceC46486m0 {

    @NotNull
    private final String publisherModule;
    private final List<SignalDetail> signalDetails;

    @NotNull
    private final String signalUrn;

    /* compiled from: UISignalPayloadSharedType.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/fragment/UISignalPayloadSharedType$SignalDetail;", "", "__typename", "", "uISignalSummary", "Lcom/expedia/bookings/apollographql/Checkout/fragment/UISignalSummary;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/Checkout/fragment/UISignalSummary;)V", "get__typename", "()Ljava/lang/String;", "getUISignalSummary", "()Lcom/expedia/bookings/apollographql/Checkout/fragment/UISignalSummary;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class SignalDetail {

        @NotNull
        private final String __typename;

        @NotNull
        private final UISignalSummary uISignalSummary;

        public SignalDetail(@NotNull String __typename, @NotNull UISignalSummary uISignalSummary) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uISignalSummary, "uISignalSummary");
            this.__typename = __typename;
            this.uISignalSummary = uISignalSummary;
        }

        public static /* synthetic */ SignalDetail copy$default(SignalDetail signalDetail, String str, UISignalSummary uISignalSummary, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = signalDetail.__typename;
            }
            if ((i14 & 2) != 0) {
                uISignalSummary = signalDetail.uISignalSummary;
            }
            return signalDetail.copy(str, uISignalSummary);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final UISignalSummary getUISignalSummary() {
            return this.uISignalSummary;
        }

        @NotNull
        public final SignalDetail copy(@NotNull String __typename, @NotNull UISignalSummary uISignalSummary) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uISignalSummary, "uISignalSummary");
            return new SignalDetail(__typename, uISignalSummary);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SignalDetail)) {
                return false;
            }
            SignalDetail signalDetail = (SignalDetail) other;
            return Intrinsics.m123810e(this.__typename, signalDetail.__typename) && Intrinsics.m123810e(this.uISignalSummary, signalDetail.uISignalSummary);
        }

        @NotNull
        public final UISignalSummary getUISignalSummary() {
            return this.uISignalSummary;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uISignalSummary.hashCode();
        }

        @NotNull
        public String toString() {
            return "SignalDetail(__typename=" + this.__typename + ", uISignalSummary=" + this.uISignalSummary + ")";
        }
    }

    public UISignalPayloadSharedType(@NotNull String publisherModule, List<SignalDetail> list, @NotNull String signalUrn) {
        Intrinsics.checkNotNullParameter(publisherModule, "publisherModule");
        Intrinsics.checkNotNullParameter(signalUrn, "signalUrn");
        this.publisherModule = publisherModule;
        this.signalDetails = list;
        this.signalUrn = signalUrn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UISignalPayloadSharedType copy$default(UISignalPayloadSharedType uISignalPayloadSharedType, String str, List list, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = uISignalPayloadSharedType.publisherModule;
        }
        if ((i14 & 2) != 0) {
            list = uISignalPayloadSharedType.signalDetails;
        }
        if ((i14 & 4) != 0) {
            str2 = uISignalPayloadSharedType.signalUrn;
        }
        return uISignalPayloadSharedType.copy(str, list, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getPublisherModule() {
        return this.publisherModule;
    }

    public final List<SignalDetail> component2() {
        return this.signalDetails;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getSignalUrn() {
        return this.signalUrn;
    }

    @NotNull
    public final UISignalPayloadSharedType copy(@NotNull String publisherModule, List<SignalDetail> signalDetails, @NotNull String signalUrn) {
        Intrinsics.checkNotNullParameter(publisherModule, "publisherModule");
        Intrinsics.checkNotNullParameter(signalUrn, "signalUrn");
        return new UISignalPayloadSharedType(publisherModule, signalDetails, signalUrn);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UISignalPayloadSharedType)) {
            return false;
        }
        UISignalPayloadSharedType uISignalPayloadSharedType = (UISignalPayloadSharedType) other;
        return Intrinsics.m123810e(this.publisherModule, uISignalPayloadSharedType.publisherModule) && Intrinsics.m123810e(this.signalDetails, uISignalPayloadSharedType.signalDetails) && Intrinsics.m123810e(this.signalUrn, uISignalPayloadSharedType.signalUrn);
    }

    @NotNull
    public final String getPublisherModule() {
        return this.publisherModule;
    }

    public final List<SignalDetail> getSignalDetails() {
        return this.signalDetails;
    }

    @NotNull
    public final String getSignalUrn() {
        return this.signalUrn;
    }

    public int hashCode() {
        int iHashCode = this.publisherModule.hashCode() * 31;
        List<SignalDetail> list = this.signalDetails;
        return ((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.signalUrn.hashCode();
    }

    @NotNull
    public String toString() {
        return "UISignalPayloadSharedType(publisherModule=" + this.publisherModule + ", signalDetails=" + this.signalDetails + ", signalUrn=" + this.signalUrn + ")";
    }
}
