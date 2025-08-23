package com.expedia.bookings.creditcard.utils;

import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.EvaluationDataExtensionsKt;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.creditcard.application.data.model.CreditCardNavigationType;
import com.expedia.mobile.egtnl.bucket.EvaluationData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OKCCApplicationNavigationTypeEvaluator.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/creditcard/utils/OKCCApplicationNavigationTypeEvaluator;", "Lcom/expedia/bookings/creditcard/utils/NavigationTypeEvaluator;", "tnlEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "webViewVsNativeEvaluation", "Lcom/expedia/mobile/egtnl/bucket/EvaluationData;", "getWebViewVsNativeEvaluation", "()Lcom/expedia/mobile/egtnl/bucket/EvaluationData;", "webViewVsNativeEvaluation$delegate", "Lkotlin/Lazy;", "getNavigationType", "Lcom/expedia/creditcard/application/data/model/CreditCardNavigationType;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class OKCCApplicationNavigationTypeEvaluator implements NavigationTypeEvaluator {
    public static final int $stable = 8;

    @NotNull
    private final TnLEvaluator tnlEvaluator;

    /* renamed from: webViewVsNativeEvaluation$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy webViewVsNativeEvaluation;

    public OKCCApplicationNavigationTypeEvaluator(@NotNull TnLEvaluator tnlEvaluator) {
        Intrinsics.checkNotNullParameter(tnlEvaluator, "tnlEvaluator");
        this.tnlEvaluator = tnlEvaluator;
        this.webViewVsNativeEvaluation = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.creditcard.utils.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OKCCApplicationNavigationTypeEvaluator.webViewVsNativeEvaluation_delegate$lambda$0(this.f48228d);
            }
        });
    }

    private final EvaluationData getWebViewVsNativeEvaluation() {
        return (EvaluationData) this.webViewVsNativeEvaluation.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EvaluationData webViewVsNativeEvaluation_delegate$lambda$0(OKCCApplicationNavigationTypeEvaluator oKCCApplicationNavigationTypeEvaluator) {
        return TnLEvaluator.DefaultImpls.getEvaluationData$default(oKCCApplicationNavigationTypeEvaluator.tnlEvaluator, TnLMVTValue.OKCC_WEBVIEW_VS_NATIVE, false, 2, null);
    }

    @Override // com.expedia.bookings.creditcard.utils.NavigationTypeEvaluator
    @NotNull
    public CreditCardNavigationType getNavigationType() {
        return EvaluationDataExtensionsKt.isVariantOne(getWebViewVsNativeEvaluation()) ? CreditCardNavigationType.NATIVE : CreditCardNavigationType.WEBVIEW;
    }
}
