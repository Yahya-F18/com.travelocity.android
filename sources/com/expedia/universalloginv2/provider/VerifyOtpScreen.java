package com.expedia.universalloginv2.provider;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NavigationProvider.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/universalloginv2/provider/VerifyOtpScreen;", "Lcom/expedia/universalloginv2/provider/NavigationData;", "formContext", "", "<init>", "(Ljava/lang/String;)V", "getFormContext", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "universalloginv2_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class VerifyOtpScreen extends NavigationData {
    public static final int $stable = 0;

    @NotNull
    private final String formContext;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerifyOtpScreen(@NotNull String formContext) {
        super(null);
        Intrinsics.checkNotNullParameter(formContext, "formContext");
        this.formContext = formContext;
    }

    public static /* synthetic */ VerifyOtpScreen copy$default(VerifyOtpScreen verifyOtpScreen, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = verifyOtpScreen.formContext;
        }
        return verifyOtpScreen.copy(str);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getFormContext() {
        return this.formContext;
    }

    @NotNull
    public final VerifyOtpScreen copy(@NotNull String formContext) {
        Intrinsics.checkNotNullParameter(formContext, "formContext");
        return new VerifyOtpScreen(formContext);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof VerifyOtpScreen) && Intrinsics.m123810e(this.formContext, ((VerifyOtpScreen) other).formContext);
    }

    @NotNull
    public final String getFormContext() {
        return this.formContext;
    }

    public int hashCode() {
        return this.formContext.hashCode();
    }

    @NotNull
    public String toString() {
        return "VerifyOtpScreen(formContext=" + this.formContext + ")";
    }
}
