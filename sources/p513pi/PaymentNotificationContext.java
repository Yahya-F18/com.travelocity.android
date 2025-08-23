package p513pi;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentNotificationContext.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0018B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lpi/l4;", "Lma/m0;", "", "notificationModuleName", "", "Lpi/l4$a;", C20312i.f69494e, "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "b", "e", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pi.l4, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class PaymentNotificationContext implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String notificationModuleName;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Message> messages;

    /* compiled from: PaymentNotificationContext.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpi/l4$a;", "", "", "__typename", "Lpi/o4;", "paymentNotificationMessage", "<init>", "(Ljava/lang/String;Lpi/o4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lpi/o4;", "()Lpi/o4;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pi.l4$a, reason: from toString */
    public static final /* data */ class Message {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PaymentNotificationMessage paymentNotificationMessage;

        public Message(@NotNull String __typename, @NotNull PaymentNotificationMessage paymentNotificationMessage) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(paymentNotificationMessage, "paymentNotificationMessage");
            this.__typename = __typename;
            this.paymentNotificationMessage = paymentNotificationMessage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PaymentNotificationMessage getPaymentNotificationMessage() {
            return this.paymentNotificationMessage;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Message)) {
                return false;
            }
            Message message = (Message) other;
            return Intrinsics.m123810e(this.__typename, message.__typename) && Intrinsics.m123810e(this.paymentNotificationMessage, message.paymentNotificationMessage);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.paymentNotificationMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "Message(__typename=" + this.__typename + ", paymentNotificationMessage=" + this.paymentNotificationMessage + ")";
        }
    }

    public PaymentNotificationContext(@NotNull String notificationModuleName, @NotNull List<Message> messages) {
        Intrinsics.checkNotNullParameter(notificationModuleName, "notificationModuleName");
        Intrinsics.checkNotNullParameter(messages, "messages");
        this.notificationModuleName = notificationModuleName;
        this.messages = messages;
    }

    @NotNull
    /* renamed from: a */
    public final List<Message> m187901a() {
        return this.messages;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getNotificationModuleName() {
        return this.notificationModuleName;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentNotificationContext)) {
            return false;
        }
        PaymentNotificationContext paymentNotificationContext = (PaymentNotificationContext) other;
        return Intrinsics.m123810e(this.notificationModuleName, paymentNotificationContext.notificationModuleName) && Intrinsics.m123810e(this.messages, paymentNotificationContext.messages);
    }

    public int hashCode() {
        return (this.notificationModuleName.hashCode() * 31) + this.messages.hashCode();
    }

    @NotNull
    public String toString() {
        return "PaymentNotificationContext(notificationModuleName=" + this.notificationModuleName + ", messages=" + this.messages + ")";
    }
}
