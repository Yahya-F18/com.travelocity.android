package com.expedia.account;

import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SignInBrandOptions.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/account/SignInBrandOptions;", "", "marketingText", "", "termsAndConditionsText", "spamOptInDefault", "", "isLoyaltyOptional", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZZ)V", "getMarketingText", "()Ljava/lang/CharSequence;", "getTermsAndConditionsText", "getSpamOptInDefault", "()Z", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class SignInBrandOptions {
    public static final int $stable = 8;
    private final boolean isLoyaltyOptional;

    @NotNull
    private final CharSequence marketingText;
    private final boolean spamOptInDefault;

    @NotNull
    private final CharSequence termsAndConditionsText;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SignInBrandOptions(@NotNull CharSequence marketingText, @NotNull CharSequence termsAndConditionsText) {
        this(marketingText, termsAndConditionsText, false, false, 12, null);
        Intrinsics.checkNotNullParameter(marketingText, "marketingText");
        Intrinsics.checkNotNullParameter(termsAndConditionsText, "termsAndConditionsText");
    }

    @NotNull
    public final CharSequence getMarketingText() {
        return this.marketingText;
    }

    public final boolean getSpamOptInDefault() {
        return this.spamOptInDefault;
    }

    @NotNull
    public final CharSequence getTermsAndConditionsText() {
        return this.termsAndConditionsText;
    }

    /* renamed from: isLoyaltyOptional, reason: from getter */
    public final boolean getIsLoyaltyOptional() {
        return this.isLoyaltyOptional;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SignInBrandOptions(@NotNull CharSequence marketingText, @NotNull CharSequence termsAndConditionsText, boolean z14) {
        this(marketingText, termsAndConditionsText, z14, false, 8, null);
        Intrinsics.checkNotNullParameter(marketingText, "marketingText");
        Intrinsics.checkNotNullParameter(termsAndConditionsText, "termsAndConditionsText");
    }

    @JvmOverloads
    public SignInBrandOptions(@NotNull CharSequence marketingText, @NotNull CharSequence termsAndConditionsText, boolean z14, boolean z15) {
        Intrinsics.checkNotNullParameter(marketingText, "marketingText");
        Intrinsics.checkNotNullParameter(termsAndConditionsText, "termsAndConditionsText");
        this.marketingText = marketingText;
        this.termsAndConditionsText = termsAndConditionsText;
        this.spamOptInDefault = z14;
        this.isLoyaltyOptional = z15;
    }

    public /* synthetic */ SignInBrandOptions(CharSequence charSequence, CharSequence charSequence2, boolean z14, boolean z15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(charSequence, charSequence2, (i14 & 4) != 0 ? false : z14, (i14 & 8) != 0 ? false : z15);
    }
}
