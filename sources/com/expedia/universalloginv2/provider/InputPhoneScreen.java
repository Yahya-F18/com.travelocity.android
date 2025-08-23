package com.expedia.universalloginv2.provider;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NavigationProvider.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/universalloginv2/provider/InputPhoneScreen;", "Lcom/expedia/universalloginv2/provider/NavigationData;", "loginScenarioType", "", "<init>", "(Ljava/lang/String;)V", "getLoginScenarioType", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "universalloginv2_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class InputPhoneScreen extends NavigationData {
    public static final int $stable = 0;

    @NotNull
    private final String loginScenarioType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputPhoneScreen(@NotNull String loginScenarioType) {
        super(null);
        Intrinsics.checkNotNullParameter(loginScenarioType, "loginScenarioType");
        this.loginScenarioType = loginScenarioType;
    }

    public static /* synthetic */ InputPhoneScreen copy$default(InputPhoneScreen inputPhoneScreen, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = inputPhoneScreen.loginScenarioType;
        }
        return inputPhoneScreen.copy(str);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getLoginScenarioType() {
        return this.loginScenarioType;
    }

    @NotNull
    public final InputPhoneScreen copy(@NotNull String loginScenarioType) {
        Intrinsics.checkNotNullParameter(loginScenarioType, "loginScenarioType");
        return new InputPhoneScreen(loginScenarioType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof InputPhoneScreen) && Intrinsics.m123810e(this.loginScenarioType, ((InputPhoneScreen) other).loginScenarioType);
    }

    @NotNull
    public final String getLoginScenarioType() {
        return this.loginScenarioType;
    }

    public int hashCode() {
        return this.loginScenarioType.hashCode();
    }

    @NotNull
    public String toString() {
        return "InputPhoneScreen(loginScenarioType=" + this.loginScenarioType + ")";
    }
}
