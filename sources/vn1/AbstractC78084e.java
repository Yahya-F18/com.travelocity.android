package vn1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import jm1.EnumC37216d;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.NotificationInModuleMessageInput;
import org.jetbrains.annotations.NotNull;
import p740xh.MessageModuleData;
import un1.CheckoutValidationState;

/* compiled from: ErrorMessageComponent.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m122960d2 = {"Lvn1/e;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lvn1/e$a;", "Lvn1/e$b;", "Lvn1/e$c;", "Lvn1/e$d;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vn1.e */
/* loaded from: classes18.dex */
public abstract class AbstractC78084e {

    /* compiled from: ErrorMessageComponent.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0016\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lvn1/e$a;", "Lvn1/e;", "", "errorToken", "Ljm1/d;", "signalType", "Lmd0/te2;", "inModuleMessageInput", "<init>", "(Ljava/lang/String;Ljm1/d;Lmd0/te2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljm1/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljm1/d;", "Lmd0/te2;", "()Lmd0/te2;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vn1.e$a, reason: from toString */
    public static final /* data */ class BackEndError extends AbstractC78084e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String errorToken;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EnumC37216d signalType;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final NotificationInModuleMessageInput inModuleMessageInput;

        public /* synthetic */ BackEndError(String str, EnumC37216d enumC37216d, NotificationInModuleMessageInput notificationInModuleMessageInput, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, enumC37216d, (i14 & 4) != 0 ? null : notificationInModuleMessageInput);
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
            return Intrinsics.m123810e(this.errorToken, backEndError.errorToken) && this.signalType == backEndError.signalType && Intrinsics.m123810e(this.inModuleMessageInput, backEndError.inModuleMessageInput);
        }

        public int hashCode() {
            String str = this.errorToken;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            EnumC37216d enumC37216d = this.signalType;
            int iHashCode2 = (iHashCode + (enumC37216d == null ? 0 : enumC37216d.hashCode())) * 31;
            NotificationInModuleMessageInput notificationInModuleMessageInput = this.inModuleMessageInput;
            return iHashCode2 + (notificationInModuleMessageInput != null ? notificationInModuleMessageInput.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "BackEndError(errorToken=" + this.errorToken + ", signalType=" + this.signalType + ", inModuleMessageInput=" + this.inModuleMessageInput + ")";
        }

        public BackEndError(String str, EnumC37216d enumC37216d, NotificationInModuleMessageInput notificationInModuleMessageInput) {
            super(null);
            this.errorToken = str;
            this.signalType = enumC37216d;
            this.inModuleMessageInput = notificationInModuleMessageInput;
        }
    }

    /* compiled from: ErrorMessageComponent.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lvn1/e$b;", "Lvn1/e;", "Lxh/v;", "data", "<init>", "(Lxh/v;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lxh/v;", "()Lxh/v;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vn1.e$b, reason: from toString */
    public static final /* data */ class GenericError extends AbstractC78084e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final MessageModuleData data;

        public GenericError(MessageModuleData messageModuleData) {
            super(null);
            this.data = messageModuleData;
        }

        /* renamed from: a, reason: from getter */
        public final MessageModuleData getData() {
            return this.data;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GenericError) && Intrinsics.m123810e(this.data, ((GenericError) other).data);
        }

        public int hashCode() {
            MessageModuleData messageModuleData = this.data;
            if (messageModuleData == null) {
                return 0;
            }
            return messageModuleData.hashCode();
        }

        @NotNull
        public String toString() {
            return "GenericError(data=" + this.data + ")";
        }
    }

    /* compiled from: ErrorMessageComponent.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lvn1/e$c;", "Lvn1/e;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vn1.e$c */
    public static final /* data */ class c extends AbstractC78084e {

        /* renamed from: a */
        @NotNull
        public static final c f319889a = new c();

        public c() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof c);
        }

        public int hashCode() {
            return 3261837;
        }

        @NotNull
        public String toString() {
            return "None";
        }
    }

    /* compiled from: ErrorMessageComponent.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lvn1/e$d;", "Lvn1/e;", "Lun1/a;", "validationState", "<init>", "(Lun1/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lun1/a;", "()Lun1/a;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vn1.e$d, reason: from toString */
    public static final /* data */ class ValidationError extends AbstractC78084e {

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
            this((i14 & 1) != 0 ? CheckoutValidationState.INSTANCE.m238217a() : checkoutValidationState);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ValidationError(@NotNull CheckoutValidationState validationState) {
            super(null);
            Intrinsics.checkNotNullParameter(validationState, "validationState");
            this.validationState = validationState;
        }
    }

    public /* synthetic */ AbstractC78084e(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC78084e() {
    }
}
