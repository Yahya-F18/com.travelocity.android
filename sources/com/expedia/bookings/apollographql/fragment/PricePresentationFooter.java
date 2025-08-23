package com.expedia.bookings.apollographql.fragment;

import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PricePresentationFooter.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001cB\u001f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ,\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\f¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/PricePresentationFooter;", "Lma/m0;", "", "header", "", "Lcom/expedia/bookings/apollographql/fragment/PricePresentationFooter$Message;", C20312i.f69494e, "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lcom/expedia/bookings/apollographql/fragment/PricePresentationFooter;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getHeader", "Ljava/util/List;", "getMessages", "Message", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PricePresentationFooter implements InterfaceC46486m0 {
    private final String header;

    @NotNull
    private final List<Message> messages;

    /* compiled from: PricePresentationFooter.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/PricePresentationFooter$Message;", "", "__typename", "", "priceLineText", "Lcom/expedia/bookings/apollographql/fragment/PriceLineText;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/PriceLineText;)V", "get__typename", "()Ljava/lang/String;", "getPriceLineText", "()Lcom/expedia/bookings/apollographql/fragment/PriceLineText;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Message {

        @NotNull
        private final String __typename;
        private final PriceLineText priceLineText;

        public Message(@NotNull String __typename, PriceLineText priceLineText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.priceLineText = priceLineText;
        }

        public static /* synthetic */ Message copy$default(Message message, String str, PriceLineText priceLineText, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = message.__typename;
            }
            if ((i14 & 2) != 0) {
                priceLineText = message.priceLineText;
            }
            return message.copy(str, priceLineText);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        /* renamed from: component2, reason: from getter */
        public final PriceLineText getPriceLineText() {
            return this.priceLineText;
        }

        @NotNull
        public final Message copy(@NotNull String __typename, PriceLineText priceLineText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            return new Message(__typename, priceLineText);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Message)) {
                return false;
            }
            Message message = (Message) other;
            return Intrinsics.m123810e(this.__typename, message.__typename) && Intrinsics.m123810e(this.priceLineText, message.priceLineText);
        }

        public final PriceLineText getPriceLineText() {
            return this.priceLineText;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            PriceLineText priceLineText = this.priceLineText;
            return iHashCode + (priceLineText == null ? 0 : priceLineText.hashCode());
        }

        @NotNull
        public String toString() {
            return "Message(__typename=" + this.__typename + ", priceLineText=" + this.priceLineText + ")";
        }
    }

    public PricePresentationFooter(String str, @NotNull List<Message> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        this.header = str;
        this.messages = messages;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PricePresentationFooter copy$default(PricePresentationFooter pricePresentationFooter, String str, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = pricePresentationFooter.header;
        }
        if ((i14 & 2) != 0) {
            list = pricePresentationFooter.messages;
        }
        return pricePresentationFooter.copy(str, list);
    }

    /* renamed from: component1, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    @NotNull
    public final List<Message> component2() {
        return this.messages;
    }

    @NotNull
    public final PricePresentationFooter copy(String header, @NotNull List<Message> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        return new PricePresentationFooter(header, messages);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PricePresentationFooter)) {
            return false;
        }
        PricePresentationFooter pricePresentationFooter = (PricePresentationFooter) other;
        return Intrinsics.m123810e(this.header, pricePresentationFooter.header) && Intrinsics.m123810e(this.messages, pricePresentationFooter.messages);
    }

    public final String getHeader() {
        return this.header;
    }

    @NotNull
    public final List<Message> getMessages() {
        return this.messages;
    }

    public int hashCode() {
        String str = this.header;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.messages.hashCode();
    }

    @NotNull
    public String toString() {
        return "PricePresentationFooter(header=" + this.header + ", messages=" + this.messages + ")";
    }
}
