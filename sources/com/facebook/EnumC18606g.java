package com.facebook;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import java.util.Arrays;
import kotlin.Metadata;

/* compiled from: AccessTokenSource.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/facebook/g;", "", "", "canExtendToken", "<init>", "(Ljava/lang/String;IZ)V", "b", "()Z", "d", "Z", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: com.facebook.g */
/* loaded from: classes7.dex */
public enum EnumC18606g {
    NONE(false),
    FACEBOOK_APPLICATION_WEB(true),
    FACEBOOK_APPLICATION_NATIVE(true),
    FACEBOOK_APPLICATION_SERVICE(true),
    WEB_VIEW(true),
    CHROME_CUSTOM_TAB(true),
    TEST_USER(true),
    CLIENT_TOKEN(true),
    DEVICE_AUTH(true),
    INSTAGRAM_APPLICATION_WEB(true),
    INSTAGRAM_CUSTOM_CHROME_TAB(true),
    INSTAGRAM_WEB_VIEW(true);


    /* renamed from: d, reason: from kotlin metadata */
    public final boolean canExtendToken;

    EnumC18606g(boolean z14) {
        this.canExtendToken = z14;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static EnumC18606g[] valuesCustom() {
        EnumC18606g[] enumC18606gArrValuesCustom = values();
        return (EnumC18606g[]) Arrays.copyOf(enumC18606gArrValuesCustom, enumC18606gArrValuesCustom.length);
    }

    /* renamed from: b, reason: from getter */
    public final boolean getCanExtendToken() {
        return this.canExtendToken;
    }
}
