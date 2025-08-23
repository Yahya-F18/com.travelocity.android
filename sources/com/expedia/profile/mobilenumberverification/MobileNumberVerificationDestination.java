package com.expedia.profile.mobilenumberverification;

import com.expediagroup.p150ui.platform.mojo.protocol.model.Condition;
import java.util.List;
import kotlin.AbstractC33731g0;
import kotlin.C33728f;
import kotlin.C33730g;
import kotlin.C33742m;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MobileNumberVerificationDestination.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0016\u0017\u0018B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\r\u0010\fR\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\fR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\u0082\u0001\u0003\u0019\u001a\u001b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/profile/mobilenumberverification/MobileNumberVerificationDestination;", "", "", "destinationId", "formContextArgumentKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "formContext", "buildRoute", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/lang/String;", "getDestinationId", "()Ljava/lang/String;", "getFormContextArgumentKey", "routePattern", "getRoutePattern", "", "Li7/f;", Condition.JSON_PROPERTY_ARGUMENTS, "Ljava/util/List;", "getArguments", "()Ljava/util/List;", "VerifyByOTPDestination", "InputPhoneNumberDestination", "ConfirmPhoneNumberDestination", "Lcom/expedia/profile/mobilenumberverification/MobileNumberVerificationDestination$ConfirmPhoneNumberDestination;", "Lcom/expedia/profile/mobilenumberverification/MobileNumberVerificationDestination$InputPhoneNumberDestination;", "Lcom/expedia/profile/mobilenumberverification/MobileNumberVerificationDestination$VerifyByOTPDestination;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public abstract class MobileNumberVerificationDestination {
    public static final int $stable = 8;

    @NotNull
    private final List<C33728f> arguments;

    @NotNull
    private final String destinationId;

    @NotNull
    private final String formContextArgumentKey;

    @NotNull
    private final String routePattern;

    /* compiled from: MobileNumberVerificationDestination.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/profile/mobilenumberverification/MobileNumberVerificationDestination$ConfirmPhoneNumberDestination;", "Lcom/expedia/profile/mobilenumberverification/MobileNumberVerificationDestination;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ConfirmPhoneNumberDestination extends MobileNumberVerificationDestination {
        public static final int $stable = 0;

        @NotNull
        public static final ConfirmPhoneNumberDestination INSTANCE = new ConfirmPhoneNumberDestination();

        private ConfirmPhoneNumberDestination() {
            super("confirmPhoneNumber", "confirmPhoneNumberFormContext", null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ConfirmPhoneNumberDestination);
        }

        public int hashCode() {
            return 1495537909;
        }

        @NotNull
        public String toString() {
            return "ConfirmPhoneNumberDestination";
        }
    }

    /* compiled from: MobileNumberVerificationDestination.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/profile/mobilenumberverification/MobileNumberVerificationDestination$InputPhoneNumberDestination;", "Lcom/expedia/profile/mobilenumberverification/MobileNumberVerificationDestination;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class InputPhoneNumberDestination extends MobileNumberVerificationDestination {
        public static final int $stable = 0;

        @NotNull
        public static final InputPhoneNumberDestination INSTANCE = new InputPhoneNumberDestination();

        private InputPhoneNumberDestination() {
            super("inputPhoneNumber", "inputPhoneNumberFormContext", null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof InputPhoneNumberDestination);
        }

        public int hashCode() {
            return -1855560193;
        }

        @NotNull
        public String toString() {
            return "InputPhoneNumberDestination";
        }
    }

    /* compiled from: MobileNumberVerificationDestination.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/profile/mobilenumberverification/MobileNumberVerificationDestination$VerifyByOTPDestination;", "Lcom/expedia/profile/mobilenumberverification/MobileNumberVerificationDestination;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class VerifyByOTPDestination extends MobileNumberVerificationDestination {
        public static final int $stable = 0;

        @NotNull
        public static final VerifyByOTPDestination INSTANCE = new VerifyByOTPDestination();

        private VerifyByOTPDestination() {
            super("verifyByOTP", "verifyByOTPFormContext", null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof VerifyByOTPDestination);
        }

        public int hashCode() {
            return 1763181461;
        }

        @NotNull
        public String toString() {
            return "VerifyByOTPDestination";
        }
    }

    public /* synthetic */ MobileNumberVerificationDestination(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit arguments$lambda$0(C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(AbstractC33731g0.f127391m);
        navArgument.m100204c(true);
        return Unit.f159932a;
    }

    public static /* synthetic */ String buildRoute$default(MobileNumberVerificationDestination mobileNumberVerificationDestination, String str, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildRoute");
        }
        if ((i14 & 1) != 0) {
            str = null;
        }
        return mobileNumberVerificationDestination.buildRoute(str);
    }

    @NotNull
    public final String buildRoute(String formContext) {
        if (formContext != null) {
            String str = this.destinationId + "?" + this.formContextArgumentKey + "=" + formContext;
            if (str != null) {
                return str;
            }
        }
        return this.destinationId;
    }

    @NotNull
    public final List<C33728f> getArguments() {
        return this.arguments;
    }

    @NotNull
    public final String getDestinationId() {
        return this.destinationId;
    }

    @NotNull
    public final String getFormContextArgumentKey() {
        return this.formContextArgumentKey;
    }

    @NotNull
    public final String getRoutePattern() {
        return this.routePattern;
    }

    private MobileNumberVerificationDestination(String str, String str2) {
        this.destinationId = str;
        this.formContextArgumentKey = str2;
        this.routePattern = str + "?" + str2 + "={" + str2 + "}";
        this.arguments = C41062e.m123518e(C33730g.m100094a(str2, new Function1() { // from class: com.expedia.profile.mobilenumberverification.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MobileNumberVerificationDestination.arguments$lambda$0((C33742m) obj);
            }
        }));
    }
}
