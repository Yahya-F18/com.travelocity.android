package com.expedia.account.signin.viewmodel;

import android.text.SpannableStringBuilder;
import com.expedia.account.util.ClickableSpanUtil;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;

/* compiled from: CreateAccountConsentViewModel.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\u000e\u0010\u000fJE\u0010\u0018\u001a\u00020\u00172\b\b\u0001\u0010\u0011\u001a\u00020\u00102\"\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0012j\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013`\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u000b¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u0019\u0010 \u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010$\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010#R\u0019\u0010&\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b'\u0010#R\u0017\u0010(\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b(\u0010!\u001a\u0004\b)\u0010#R\"\u0010,\u001a\r\u0012\t\u0012\u00070\u000b¢\u0006\u0002\b+0*8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b,\u0010.R\"\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00061"}, m122960d2 = {"Lcom/expedia/account/signin/viewmodel/CreateAccountConsentViewModel;", "", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "posIPOSInfoProvider", "Lcom/expedia/account/util/ClickableSpanUtil;", "clickableSpanUtil", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "brandNameSource", "<init>", "(Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;Lcom/expedia/account/util/ClickableSpanUtil;Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;)V", "Lkotlin/Function1;", "", "", "completion", "setAgreeToAllCompletion", "(Lkotlin/jvm/functions/Function1;)V", "", "template", "Ljava/util/LinkedHashMap;", "", "Lkotlin/collections/LinkedHashMap;", "phrases", "isRequired", "Landroid/text/SpannableStringBuilder;", "getClickableSpan", "(ILjava/util/LinkedHashMap;Z)Landroid/text/SpannableStringBuilder;", "isTermsOfUseChecked", "isInformationCollectionChecked", "isInformationProvisionChecked", "setAgreeToAllCheckedState", "(ZZZ)V", "Lcom/expedia/account/util/ClickableSpanUtil;", "termsAndConditionsURL", "Ljava/lang/String;", "getTermsAndConditionsURL", "()Ljava/lang/String;", "loyaltyTermsAndConditionsURL", "getLoyaltyTermsAndConditionsURL", "privacyPolicyURL", "getPrivacyPolicyURL", "brandRewardsProgram", "getBrandRewardsProgram", "Lvt3/a;", "Lkotlin/jvm/internal/EnhancedNullability;", "isAgreedToAllSubject", "Lvt3/a;", "()Lvt3/a;", "agreeToAllCompletion", "Lkotlin/jvm/functions/Function1;", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class CreateAccountConsentViewModel {
    public static final int $stable = 8;

    @NotNull
    private Function1<? super Boolean, Unit> agreeToAllCompletion;

    @NotNull
    private final String brandRewardsProgram;

    @NotNull
    private final ClickableSpanUtil clickableSpanUtil;

    @NotNull
    private final C78331a<Boolean> isAgreedToAllSubject;
    private final String loyaltyTermsAndConditionsURL;
    private final String privacyPolicyURL;
    private final String termsAndConditionsURL;

    public CreateAccountConsentViewModel(@NotNull IPOSInfoProvider posIPOSInfoProvider, @NotNull ClickableSpanUtil clickableSpanUtil, @NotNull BrandNameSource brandNameSource) {
        Intrinsics.checkNotNullParameter(posIPOSInfoProvider, "posIPOSInfoProvider");
        Intrinsics.checkNotNullParameter(clickableSpanUtil, "clickableSpanUtil");
        Intrinsics.checkNotNullParameter(brandNameSource, "brandNameSource");
        this.clickableSpanUtil = clickableSpanUtil;
        this.termsAndConditionsURL = posIPOSInfoProvider.getTermsAndConditionsUrl();
        this.loyaltyTermsAndConditionsURL = posIPOSInfoProvider.getLoyaltyTermsAndConditionsUrl();
        this.privacyPolicyURL = posIPOSInfoProvider.getPrivacyPolicyUrl();
        this.brandRewardsProgram = brandNameSource.getBrandRewardsProgramName();
        C78331a<Boolean> c78331aM246047d = C78331a.m246047d(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d, "createDefault(...)");
        this.isAgreedToAllSubject = c78331aM246047d;
        this.agreeToAllCompletion = new Function1() { // from class: com.expedia.account.signin.viewmodel.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreateAccountConsentViewModel.agreeToAllCompletion$lambda$0(((Boolean) obj).booleanValue());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit agreeToAllCompletion$lambda$0(boolean z14) {
        return Unit.f159932a;
    }

    public static /* synthetic */ SpannableStringBuilder getClickableSpan$default(CreateAccountConsentViewModel createAccountConsentViewModel, int i14, LinkedHashMap linkedHashMap, boolean z14, int i15, Object obj) {
        if ((i15 & 4) != 0) {
            z14 = true;
        }
        return createAccountConsentViewModel.getClickableSpan(i14, linkedHashMap, z14);
    }

    @NotNull
    public final String getBrandRewardsProgram() {
        return this.brandRewardsProgram;
    }

    @NotNull
    public final SpannableStringBuilder getClickableSpan(int template, @NotNull LinkedHashMap<String, String> phrases, boolean isRequired) {
        Intrinsics.checkNotNullParameter(phrases, "phrases");
        return this.clickableSpanUtil.getClickableSpan(template, phrases, isRequired);
    }

    public final String getLoyaltyTermsAndConditionsURL() {
        return this.loyaltyTermsAndConditionsURL;
    }

    public final String getPrivacyPolicyURL() {
        return this.privacyPolicyURL;
    }

    public final String getTermsAndConditionsURL() {
        return this.termsAndConditionsURL;
    }

    @NotNull
    public final C78331a<Boolean> isAgreedToAllSubject() {
        return this.isAgreedToAllSubject;
    }

    public final void setAgreeToAllCheckedState(boolean isTermsOfUseChecked, boolean isInformationCollectionChecked, boolean isInformationProvisionChecked) {
        this.agreeToAllCompletion.invoke(Boolean.valueOf(isTermsOfUseChecked && isInformationCollectionChecked && isInformationProvisionChecked));
    }

    public final void setAgreeToAllCompletion(@NotNull Function1<? super Boolean, Unit> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        this.agreeToAllCompletion = completion;
    }
}
