package com.expedia.account.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: MFAAccountErrorResponse.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/account/data/ErrorCode;", "", "<init>", "(Ljava/lang/String;I)V", "AUTHENTICATION_FAILED", "LOGIN_LIMIT_EXCEEDED", "SYSTEM_RESET_PASSWORD", "INTERNAL_SERVER_ERROR", "NOT_ALLOWED", "MFA_VERIFICATION_REQUIRED", "RESTRICTED_MOBILE_APP_VERSION", "OTP_GENERATION_LIMIT_EXCEEDED", "OTP_VERIFICATION_LIMIT_EXCEEDED", "INVALID_OTP", "INVALID_REQUEST", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ErrorCode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ErrorCode[] $VALUES;
    public static final ErrorCode AUTHENTICATION_FAILED = new ErrorCode("AUTHENTICATION_FAILED", 0);
    public static final ErrorCode LOGIN_LIMIT_EXCEEDED = new ErrorCode("LOGIN_LIMIT_EXCEEDED", 1);
    public static final ErrorCode SYSTEM_RESET_PASSWORD = new ErrorCode("SYSTEM_RESET_PASSWORD", 2);
    public static final ErrorCode INTERNAL_SERVER_ERROR = new ErrorCode("INTERNAL_SERVER_ERROR", 3);
    public static final ErrorCode NOT_ALLOWED = new ErrorCode("NOT_ALLOWED", 4);
    public static final ErrorCode MFA_VERIFICATION_REQUIRED = new ErrorCode("MFA_VERIFICATION_REQUIRED", 5);
    public static final ErrorCode RESTRICTED_MOBILE_APP_VERSION = new ErrorCode("RESTRICTED_MOBILE_APP_VERSION", 6);
    public static final ErrorCode OTP_GENERATION_LIMIT_EXCEEDED = new ErrorCode("OTP_GENERATION_LIMIT_EXCEEDED", 7);
    public static final ErrorCode OTP_VERIFICATION_LIMIT_EXCEEDED = new ErrorCode("OTP_VERIFICATION_LIMIT_EXCEEDED", 8);
    public static final ErrorCode INVALID_OTP = new ErrorCode("INVALID_OTP", 9);
    public static final ErrorCode INVALID_REQUEST = new ErrorCode("INVALID_REQUEST", 10);

    private static final /* synthetic */ ErrorCode[] $values() {
        return new ErrorCode[]{AUTHENTICATION_FAILED, LOGIN_LIMIT_EXCEEDED, SYSTEM_RESET_PASSWORD, INTERNAL_SERVER_ERROR, NOT_ALLOWED, MFA_VERIFICATION_REQUIRED, RESTRICTED_MOBILE_APP_VERSION, OTP_GENERATION_LIMIT_EXCEEDED, OTP_VERIFICATION_LIMIT_EXCEEDED, INVALID_OTP, INVALID_REQUEST};
    }

    static {
        ErrorCode[] errorCodeArr$values = $values();
        $VALUES = errorCodeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(errorCodeArr$values);
    }

    private ErrorCode(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<ErrorCode> getEntries() {
        return $ENTRIES;
    }

    public static ErrorCode valueOf(String str) {
        return (ErrorCode) Enum.valueOf(ErrorCode.class, str);
    }

    public static ErrorCode[] values() {
        return (ErrorCode[]) $VALUES.clone();
    }
}
