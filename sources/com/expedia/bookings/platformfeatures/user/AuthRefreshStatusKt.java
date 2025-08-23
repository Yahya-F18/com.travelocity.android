package com.expedia.bookings.platformfeatures.user;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AuthRefreshStatus.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, m122960d2 = {"shouldSignOutUser", "", "Lcom/expedia/bookings/platformfeatures/user/AuthRefreshStatus;", "PlatformFeatures_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class AuthRefreshStatusKt {

    /* compiled from: AuthRefreshStatus.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AuthRefreshStatus.values().length];
            try {
                iArr[AuthRefreshStatus.SYSTEM_PASSWORD_RESET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AuthRefreshStatus.USER_PASSWORD_RESET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AuthRefreshStatus.AUTH_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final boolean shouldSignOutUser(@NotNull AuthRefreshStatus authRefreshStatus) {
        Intrinsics.checkNotNullParameter(authRefreshStatus, "<this>");
        int i14 = WhenMappings.$EnumSwitchMapping$0[authRefreshStatus.ordinal()];
        return i14 == 1 || i14 == 2 || i14 == 3;
    }
}
