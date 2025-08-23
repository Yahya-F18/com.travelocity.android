package com.expedia.universalloginv2.navigation;

import com.google.android.libraries.places.api.model.PlaceTypes;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;

/* compiled from: ULScreens.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\t\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00032\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\t\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/universalloginv2/navigation/ULScreens;", "", PlaceTypes.ROUTE, "", "<init>", "(Ljava/lang/String;)V", "getRoute", "()Ljava/lang/String;", "withStringArgument", "argument", "", "InitialAuth", "ConfirmEmail", "AccountMerge", "UserDetail", "ConfirmPassword", "SetPassword", "VerifyOtp", "ConfirmPhone", "InputPhone", "Lcom/expedia/universalloginv2/navigation/ULScreens$AccountMerge;", "Lcom/expedia/universalloginv2/navigation/ULScreens$ConfirmEmail;", "Lcom/expedia/universalloginv2/navigation/ULScreens$ConfirmPassword;", "Lcom/expedia/universalloginv2/navigation/ULScreens$ConfirmPhone;", "Lcom/expedia/universalloginv2/navigation/ULScreens$InitialAuth;", "Lcom/expedia/universalloginv2/navigation/ULScreens$InputPhone;", "Lcom/expedia/universalloginv2/navigation/ULScreens$SetPassword;", "Lcom/expedia/universalloginv2/navigation/ULScreens$UserDetail;", "Lcom/expedia/universalloginv2/navigation/ULScreens$VerifyOtp;", "universalloginv2_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public abstract class ULScreens {
    public static final int $stable = 0;

    @NotNull
    private final String route;

    /* compiled from: ULScreens.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/universalloginv2/navigation/ULScreens$AccountMerge;", "Lcom/expedia/universalloginv2/navigation/ULScreens;", "<init>", "()V", "universalloginv2_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class AccountMerge extends ULScreens {
        public static final int $stable = 0;

        @NotNull
        public static final AccountMerge INSTANCE = new AccountMerge();

        private AccountMerge() {
            super("AccountMerge?scenario={scenario}&cmstoken={cmstoken}&authstepvariant={authstepvariant}", null);
        }
    }

    /* compiled from: ULScreens.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/universalloginv2/navigation/ULScreens$ConfirmEmail;", "Lcom/expedia/universalloginv2/navigation/ULScreens;", "<init>", "()V", "universalloginv2_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ConfirmEmail extends ULScreens {
        public static final int $stable = 0;

        @NotNull
        public static final ConfirmEmail INSTANCE = new ConfirmEmail();

        private ConfirmEmail() {
            super("ConfirmEmail?scenario={scenario}&email={email}&formcontext={formcontext}", null);
        }
    }

    /* compiled from: ULScreens.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/universalloginv2/navigation/ULScreens$ConfirmPassword;", "Lcom/expedia/universalloginv2/navigation/ULScreens;", "<init>", "()V", "universalloginv2_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ConfirmPassword extends ULScreens {
        public static final int $stable = 0;

        @NotNull
        public static final ConfirmPassword INSTANCE = new ConfirmPassword();

        private ConfirmPassword() {
            super("ConfirmPassword?formcontext={formcontext}&email={email}", null);
        }
    }

    /* compiled from: ULScreens.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/universalloginv2/navigation/ULScreens$ConfirmPhone;", "Lcom/expedia/universalloginv2/navigation/ULScreens;", "<init>", "()V", "universalloginv2_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ConfirmPhone extends ULScreens {
        public static final int $stable = 0;

        @NotNull
        public static final ConfirmPhone INSTANCE = new ConfirmPhone();

        private ConfirmPhone() {
            super("ConfirmPhone?email={email}&phone={phone}", null);
        }
    }

    /* compiled from: ULScreens.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/universalloginv2/navigation/ULScreens$InitialAuth;", "Lcom/expedia/universalloginv2/navigation/ULScreens;", "<init>", "()V", "universalloginv2_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class InitialAuth extends ULScreens {
        public static final int $stable = 0;

        @NotNull
        public static final InitialAuth INSTANCE = new InitialAuth();

        private InitialAuth() {
            super("InitialAuth", null);
        }
    }

    /* compiled from: ULScreens.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/universalloginv2/navigation/ULScreens$InputPhone;", "Lcom/expedia/universalloginv2/navigation/ULScreens;", "<init>", "()V", "universalloginv2_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class InputPhone extends ULScreens {
        public static final int $stable = 0;

        @NotNull
        public static final InputPhone INSTANCE = new InputPhone();

        private InputPhone() {
            super("InputPhone?LOGIN_SCENARIO_TYPE={loginscenariotype}", null);
        }
    }

    /* compiled from: ULScreens.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/universalloginv2/navigation/ULScreens$SetPassword;", "Lcom/expedia/universalloginv2/navigation/ULScreens;", "<init>", "()V", "universalloginv2_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class SetPassword extends ULScreens {
        public static final int $stable = 0;

        @NotNull
        public static final SetPassword INSTANCE = new SetPassword();

        private SetPassword() {
            super("SetPassword?migrationcontext={migrationcontext}&migrationstepidentifier={migrationstepidentifier}", null);
        }
    }

    /* compiled from: ULScreens.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/universalloginv2/navigation/ULScreens$UserDetail;", "Lcom/expedia/universalloginv2/navigation/ULScreens;", "<init>", "()V", "universalloginv2_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class UserDetail extends ULScreens {
        public static final int $stable = 0;

        @NotNull
        public static final UserDetail INSTANCE = new UserDetail();

        private UserDetail() {
            super("UserDetail?scenario={scenario}&cmstoken={cmstoken}&authstepvariant={authstepvariant}&authstepidentifier={authstepidentifier}", null);
        }
    }

    /* compiled from: ULScreens.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/universalloginv2/navigation/ULScreens$VerifyOtp;", "Lcom/expedia/universalloginv2/navigation/ULScreens;", "<init>", "()V", "universalloginv2_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class VerifyOtp extends ULScreens {
        public static final int $stable = 0;

        @NotNull
        public static final VerifyOtp INSTANCE = new VerifyOtp();

        private VerifyOtp() {
            super("VerifyOtp?formcontext={formcontext}", null);
        }
    }

    public /* synthetic */ ULScreens(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @NotNull
    public final String getRoute() {
        return this.route;
    }

    @NotNull
    public final String withStringArgument(@NotNull Map<String, String> argument) {
        Intrinsics.checkNotNullParameter(argument, "argument");
        String str = this.route;
        String strM130407J = str;
        for (Map.Entry<String, String> entry : argument.entrySet()) {
            String key = entry.getKey();
            strM130407J = C41405k.m130407J(strM130407J, "{" + key + "}", entry.getValue(), false, 4, null);
        }
        return strM130407J;
    }

    private ULScreens(String str) {
        this.route = str;
    }
}
