package com.expedia.account.handler;

import com.expedia.account.data.ErrorCode;
import com.expedia.account.tracking.SignInTracking;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SignInTrackingHandler.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/account/handler/SignInTrackingHandler;", "", "signInTracking", "Lcom/expedia/account/tracking/SignInTracking;", "<init>", "(Lcom/expedia/account/tracking/SignInTracking;)V", "handle", "", "errorCode", "Lcom/expedia/account/data/ErrorCode;", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class SignInTrackingHandler {
    public static final int $stable = 8;

    @NotNull
    private final SignInTracking signInTracking;

    /* compiled from: SignInTrackingHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ErrorCode.values().length];
            try {
                iArr[ErrorCode.OTP_GENERATION_LIMIT_EXCEEDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ErrorCode.OTP_VERIFICATION_LIMIT_EXCEEDED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ErrorCode.INVALID_OTP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ErrorCode.AUTHENTICATION_FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public SignInTrackingHandler(@NotNull SignInTracking signInTracking) {
        Intrinsics.checkNotNullParameter(signInTracking, "signInTracking");
        this.signInTracking = signInTracking;
    }

    public final void handle(@NotNull ErrorCode errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        int i14 = WhenMappings.$EnumSwitchMapping$0[errorCode.ordinal()];
        if (i14 == 1) {
            this.signInTracking.resendFailed();
            return;
        }
        if (i14 == 2) {
            this.signInTracking.verifyFailedLimit();
            return;
        }
        if (i14 == 3) {
            this.signInTracking.verifyFailedInvalid();
        } else if (i14 != 4) {
            this.signInTracking.generic(errorCode.name());
        } else {
            this.signInTracking.signInFailed();
        }
    }
}
