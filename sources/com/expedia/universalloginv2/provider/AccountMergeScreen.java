package com.expedia.universalloginv2.provider;

import com.expedia.universalloginv2.navigation.ULScreensKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NavigationProvider.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/universalloginv2/provider/AccountMergeScreen;", "Lcom/expedia/universalloginv2/provider/NavigationData;", "cmsToken", "", "authStepVariant", ULScreensKt.SCENARIO, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCmsToken", "()Ljava/lang/String;", "getAuthStepVariant", "getScenario", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "universalloginv2_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class AccountMergeScreen extends NavigationData {
    public static final int $stable = 0;

    @NotNull
    private final String authStepVariant;

    @NotNull
    private final String cmsToken;

    @NotNull
    private final String scenario;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountMergeScreen(@NotNull String cmsToken, @NotNull String authStepVariant, @NotNull String scenario) {
        super(null);
        Intrinsics.checkNotNullParameter(cmsToken, "cmsToken");
        Intrinsics.checkNotNullParameter(authStepVariant, "authStepVariant");
        Intrinsics.checkNotNullParameter(scenario, "scenario");
        this.cmsToken = cmsToken;
        this.authStepVariant = authStepVariant;
        this.scenario = scenario;
    }

    public static /* synthetic */ AccountMergeScreen copy$default(AccountMergeScreen accountMergeScreen, String str, String str2, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = accountMergeScreen.cmsToken;
        }
        if ((i14 & 2) != 0) {
            str2 = accountMergeScreen.authStepVariant;
        }
        if ((i14 & 4) != 0) {
            str3 = accountMergeScreen.scenario;
        }
        return accountMergeScreen.copy(str, str2, str3);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getCmsToken() {
        return this.cmsToken;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getAuthStepVariant() {
        return this.authStepVariant;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getScenario() {
        return this.scenario;
    }

    @NotNull
    public final AccountMergeScreen copy(@NotNull String cmsToken, @NotNull String authStepVariant, @NotNull String scenario) {
        Intrinsics.checkNotNullParameter(cmsToken, "cmsToken");
        Intrinsics.checkNotNullParameter(authStepVariant, "authStepVariant");
        Intrinsics.checkNotNullParameter(scenario, "scenario");
        return new AccountMergeScreen(cmsToken, authStepVariant, scenario);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountMergeScreen)) {
            return false;
        }
        AccountMergeScreen accountMergeScreen = (AccountMergeScreen) other;
        return Intrinsics.m123810e(this.cmsToken, accountMergeScreen.cmsToken) && Intrinsics.m123810e(this.authStepVariant, accountMergeScreen.authStepVariant) && Intrinsics.m123810e(this.scenario, accountMergeScreen.scenario);
    }

    @NotNull
    public final String getAuthStepVariant() {
        return this.authStepVariant;
    }

    @NotNull
    public final String getCmsToken() {
        return this.cmsToken;
    }

    @NotNull
    public final String getScenario() {
        return this.scenario;
    }

    public int hashCode() {
        return (((this.cmsToken.hashCode() * 31) + this.authStepVariant.hashCode()) * 31) + this.scenario.hashCode();
    }

    @NotNull
    public String toString() {
        return "AccountMergeScreen(cmsToken=" + this.cmsToken + ", authStepVariant=" + this.authStepVariant + ", scenario=" + this.scenario + ")";
    }
}
