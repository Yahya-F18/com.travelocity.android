package com.expedia.bookings.platformfeatures.user;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SignInType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/platformfeatures/user/SignInType;", "", "<init>", "(Ljava/lang/String;I)V", "BRAND_SIGN_IN", "FACEBOOK_SIGN_IN", "GOOGLE_SIGN_IN", "ANONYMOUS", "PlatformFeatures_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SignInType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SignInType[] $VALUES;
    public static final SignInType BRAND_SIGN_IN = new SignInType("BRAND_SIGN_IN", 0);
    public static final SignInType FACEBOOK_SIGN_IN = new SignInType("FACEBOOK_SIGN_IN", 1);
    public static final SignInType GOOGLE_SIGN_IN = new SignInType("GOOGLE_SIGN_IN", 2);
    public static final SignInType ANONYMOUS = new SignInType("ANONYMOUS", 3);

    private static final /* synthetic */ SignInType[] $values() {
        return new SignInType[]{BRAND_SIGN_IN, FACEBOOK_SIGN_IN, GOOGLE_SIGN_IN, ANONYMOUS};
    }

    static {
        SignInType[] signInTypeArr$values = $values();
        $VALUES = signInTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(signInTypeArr$values);
    }

    private SignInType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<SignInType> getEntries() {
        return $ENTRIES;
    }

    public static SignInType valueOf(String str) {
        return (SignInType) Enum.valueOf(SignInType.class, str);
    }

    public static SignInType[] values() {
        return (SignInType[]) $VALUES.clone();
    }
}
