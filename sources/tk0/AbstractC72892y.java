package tk0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import jm1.EnumC37216d;
import kotlin.CheckoutValidationState;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.NotificationInModuleMessageInput;
import org.jetbrains.annotations.NotNull;
import p740xh.MessageModuleData;

/* compiled from: CheckoutScreenState.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m122960d2 = {"Ltk0/y;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ltk0/y$a;", "Ltk0/y$b;", "Ltk0/y$c;", "Ltk0/y$d;", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tk0.y */
/* loaded from: classes17.dex */
public abstract class AbstractC72892y {

    /* compiled from: CheckoutScreenState.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\u001dR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001b\u0010\f¨\u0006\u001e"}, m122960d2 = {"Ltk0/y$a;", "Ltk0/y;", "", "errorToken", "Ljm1/d;", "signalType", "Lmd0/te2;", "inModuleMessageInput", "reasonUrn", "<init>", "(Ljava/lang/String;Ljm1/d;Lmd0/te2;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljm1/d;", "d", "()Ljm1/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/te2;", "()Lmd0/te2;", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tk0.y$a, reason: from toString */
    public static final /* data */ class BackEndError extends AbstractC72892y {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String errorToken;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EnumC37216d signalType;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final NotificationInModuleMessageInput inModuleMessageInput;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String reasonUrn;

        public /* synthetic */ BackEndError(String str, EnumC37216d enumC37216d, NotificationInModuleMessageInput notificationInModuleMessageInput, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, enumC37216d, (i14 & 4) != 0 ? null : notificationInModuleMessageInput, (i14 & 8) != 0 ? null : str2);
        }

        /* renamed from: a, reason: from getter */
        public final String getErrorToken() {
            return this.errorToken;
        }

        /* renamed from: b, reason: from getter */
        public final NotificationInModuleMessageInput getInModuleMessageInput() {
            return this.inModuleMessageInput;
        }

        /* renamed from: c, reason: from getter */
        public final String getReasonUrn() {
            return this.reasonUrn;
        }

        /* renamed from: d, reason: from getter */
        public final EnumC37216d getSignalType() {
            return this.signalType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BackEndError)) {
                return false;
            }
            BackEndError backEndError = (BackEndError) other;
            return Intrinsics.m123810e(this.errorToken, backEndError.errorToken) && this.signalType == backEndError.signalType && Intrinsics.m123810e(this.inModuleMessageInput, backEndError.inModuleMessageInput) && Intrinsics.m123810e(this.reasonUrn, backEndError.reasonUrn);
        }

        public int hashCode() {
            String str = this.errorToken;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            EnumC37216d enumC37216d = this.signalType;
            int iHashCode2 = (iHashCode + (enumC37216d == null ? 0 : enumC37216d.hashCode())) * 31;
            NotificationInModuleMessageInput notificationInModuleMessageInput = this.inModuleMessageInput;
            int iHashCode3 = (iHashCode2 + (notificationInModuleMessageInput == null ? 0 : notificationInModuleMessageInput.hashCode())) * 31;
            String str2 = this.reasonUrn;
            return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "BackEndError(errorToken=" + this.errorToken + ", signalType=" + this.signalType + ", inModuleMessageInput=" + this.inModuleMessageInput + ", reasonUrn=" + this.reasonUrn + ")";
        }

        public BackEndError(String str, EnumC37216d enumC37216d, NotificationInModuleMessageInput notificationInModuleMessageInput, String str2) {
            super(null);
            this.errorToken = str;
            this.signalType = enumC37216d;
            this.inModuleMessageInput = notificationInModuleMessageInput;
            this.reasonUrn = str2;
        }
    }

    /* compiled from: CheckoutScreenState.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\t¨\u0006\u0017"}, m122960d2 = {"Ltk0/y$b;", "Ltk0/y;", "Lxh/v;", "data", "", "reasonUrn", "<init>", "(Lxh/v;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lxh/v;", "()Lxh/v;", "b", "Ljava/lang/String;", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tk0.y$b, reason: from toString */
    public static final /* data */ class GenericError extends AbstractC72892y {

        /* renamed from: c */
        public static final int f294211c = MessageModuleData.f342405j;

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final MessageModuleData data;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String reasonUrn;

        public /* synthetic */ GenericError(MessageModuleData messageModuleData, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(messageModuleData, (i14 & 2) != 0 ? null : str);
        }

        /* renamed from: a, reason: from getter */
        public final MessageModuleData getData() {
            return this.data;
        }

        /* renamed from: b, reason: from getter */
        public final String getReasonUrn() {
            return this.reasonUrn;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GenericError)) {
                return false;
            }
            GenericError genericError = (GenericError) other;
            return Intrinsics.m123810e(this.data, genericError.data) && Intrinsics.m123810e(this.reasonUrn, genericError.reasonUrn);
        }

        public int hashCode() {
            MessageModuleData messageModuleData = this.data;
            int iHashCode = (messageModuleData == null ? 0 : messageModuleData.hashCode()) * 31;
            String str = this.reasonUrn;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "GenericError(data=" + this.data + ", reasonUrn=" + this.reasonUrn + ")";
        }

        public GenericError(MessageModuleData messageModuleData, String str) {
            super(null);
            this.data = messageModuleData;
            this.reasonUrn = str;
        }
    }

    /* compiled from: CheckoutScreenState.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Ltk0/y$c;", "Ltk0/y;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tk0.y$c */
    public static final /* data */ class c extends AbstractC72892y {

        /* renamed from: a */
        @NotNull
        public static final c f294214a = new c();

        public c() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof c);
        }

        public int hashCode() {
            return 962487443;
        }

        @NotNull
        public String toString() {
            return "None";
        }
    }

    /* compiled from: CheckoutScreenState.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Ltk0/y$d;", "Ltk0/y;", "Lsk0/y0;", "validationState", "<init>", "(Lsk0/y0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsk0/y0;", "()Lsk0/y0;", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tk0.y$d, reason: from toString */
    public static final /* data */ class ValidationError extends AbstractC72892y {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final CheckoutValidationState validationState;

        /* JADX WARN: Multi-variable type inference failed */
        public ValidationError() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CheckoutValidationState getValidationState() {
            return this.validationState;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ValidationError) && Intrinsics.m123810e(this.validationState, ((ValidationError) other).validationState);
        }

        public int hashCode() {
            return this.validationState.hashCode();
        }

        @NotNull
        public String toString() {
            return "ValidationError(validationState=" + this.validationState + ")";
        }

        public /* synthetic */ ValidationError(CheckoutValidationState checkoutValidationState, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? CheckoutValidationState.INSTANCE.m215881a() : checkoutValidationState);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ValidationError(@NotNull CheckoutValidationState validationState) {
            super(null);
            Intrinsics.checkNotNullParameter(validationState, "validationState");
            this.validationState = validationState;
        }
    }

    public /* synthetic */ AbstractC72892y(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC72892y() {
    }
}
