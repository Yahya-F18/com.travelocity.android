package com.expedia.bookings.apollographql.Checkout.fragment;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: UISignalSharedType.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/fragment/UISignalSharedType;", "Lma/m0;", "", "topic", "Lcom/expedia/bookings/apollographql/Checkout/fragment/UISignalSharedType$Payload;", "payload", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/Checkout/fragment/UISignalSharedType$Payload;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/expedia/bookings/apollographql/Checkout/fragment/UISignalSharedType$Payload;", "copy", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/Checkout/fragment/UISignalSharedType$Payload;)Lcom/expedia/bookings/apollographql/Checkout/fragment/UISignalSharedType;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTopic", "Lcom/expedia/bookings/apollographql/Checkout/fragment/UISignalSharedType$Payload;", "getPayload", "Payload", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class UISignalSharedType implements InterfaceC46486m0 {

    @NotNull
    private final Payload payload;

    @NotNull
    private final String topic;

    /* compiled from: UISignalSharedType.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/fragment/UISignalSharedType$Payload;", "", "__typename", "", "uISignalPayloadSharedType", "Lcom/expedia/bookings/apollographql/Checkout/fragment/UISignalPayloadSharedType;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/Checkout/fragment/UISignalPayloadSharedType;)V", "get__typename", "()Ljava/lang/String;", "getUISignalPayloadSharedType", "()Lcom/expedia/bookings/apollographql/Checkout/fragment/UISignalPayloadSharedType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Payload {

        @NotNull
        private final String __typename;

        @NotNull
        private final UISignalPayloadSharedType uISignalPayloadSharedType;

        public Payload(@NotNull String __typename, @NotNull UISignalPayloadSharedType uISignalPayloadSharedType) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uISignalPayloadSharedType, "uISignalPayloadSharedType");
            this.__typename = __typename;
            this.uISignalPayloadSharedType = uISignalPayloadSharedType;
        }

        public static /* synthetic */ Payload copy$default(Payload payload, String str, UISignalPayloadSharedType uISignalPayloadSharedType, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = payload.__typename;
            }
            if ((i14 & 2) != 0) {
                uISignalPayloadSharedType = payload.uISignalPayloadSharedType;
            }
            return payload.copy(str, uISignalPayloadSharedType);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final UISignalPayloadSharedType getUISignalPayloadSharedType() {
            return this.uISignalPayloadSharedType;
        }

        @NotNull
        public final Payload copy(@NotNull String __typename, @NotNull UISignalPayloadSharedType uISignalPayloadSharedType) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uISignalPayloadSharedType, "uISignalPayloadSharedType");
            return new Payload(__typename, uISignalPayloadSharedType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Payload)) {
                return false;
            }
            Payload payload = (Payload) other;
            return Intrinsics.m123810e(this.__typename, payload.__typename) && Intrinsics.m123810e(this.uISignalPayloadSharedType, payload.uISignalPayloadSharedType);
        }

        @NotNull
        public final UISignalPayloadSharedType getUISignalPayloadSharedType() {
            return this.uISignalPayloadSharedType;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uISignalPayloadSharedType.hashCode();
        }

        @NotNull
        public String toString() {
            return "Payload(__typename=" + this.__typename + ", uISignalPayloadSharedType=" + this.uISignalPayloadSharedType + ")";
        }
    }

    public UISignalSharedType(@NotNull String topic, @NotNull Payload payload) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.topic = topic;
        this.payload = payload;
    }

    public static /* synthetic */ UISignalSharedType copy$default(UISignalSharedType uISignalSharedType, String str, Payload payload, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = uISignalSharedType.topic;
        }
        if ((i14 & 2) != 0) {
            payload = uISignalSharedType.payload;
        }
        return uISignalSharedType.copy(str, payload);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getTopic() {
        return this.topic;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Payload getPayload() {
        return this.payload;
    }

    @NotNull
    public final UISignalSharedType copy(@NotNull String topic, @NotNull Payload payload) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(payload, "payload");
        return new UISignalSharedType(topic, payload);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UISignalSharedType)) {
            return false;
        }
        UISignalSharedType uISignalSharedType = (UISignalSharedType) other;
        return Intrinsics.m123810e(this.topic, uISignalSharedType.topic) && Intrinsics.m123810e(this.payload, uISignalSharedType.payload);
    }

    @NotNull
    public final Payload getPayload() {
        return this.payload;
    }

    @NotNull
    public final String getTopic() {
        return this.topic;
    }

    public int hashCode() {
        return (this.topic.hashCode() * 31) + this.payload.hashCode();
    }

    @NotNull
    public String toString() {
        return "UISignalSharedType(topic=" + this.topic + ", payload=" + this.payload + ")";
    }
}
