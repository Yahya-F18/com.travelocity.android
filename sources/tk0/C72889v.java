package tk0;

import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.tnl.EvaluationDataExtensionsKt;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckoutTnlEvaluator.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\rJ\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\rR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R \u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\t0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001aR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001a¨\u0006\u001d"}, m122960d2 = {"Ltk0/v;", "", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnlEvaluator", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "Lcom/expedia/bookings/data/tnl/TnLMVTValue;", "tnlValue", "", "e", "(Lcom/expedia/bookings/data/tnl/TnLMVTValue;)Z", "tnLMVTValue", PhoneLaunchActivity.TAG, "(Lcom/expedia/bookings/data/tnl/TnLMVTValue;)V", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lcom/expedia/bookings/tnl/TnLEvaluator;", "d", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "", "Ljava/util/Map;", "tnlEvaluationMap", "", "Ljava/util/List;", "tnlListBucket1", "tnlListBucket2", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tk0.v */
/* loaded from: classes17.dex */
public final class C72889v {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final TnLEvaluator tnlEvaluator;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Map<TnLMVTValue, Boolean> tnlEvaluationMap;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final List<TnLMVTValue> tnlListBucket1;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<TnLMVTValue> tnlListBucket2;

    public C72889v(@NotNull TnLEvaluator tnlEvaluator) {
        Intrinsics.checkNotNullParameter(tnlEvaluator, "tnlEvaluator");
        this.tnlEvaluator = tnlEvaluator;
        this.tnlEvaluationMap = new LinkedHashMap();
        this.tnlListBucket1 = C41063f.m123530q(TnLMVTValue.CHECKOUT_TEMPLATE_API_EXPERIENCE, TnLMVTValue.CHECKOUT_SEQUENTIAL_GET_SESSION_QUERY, TnLMVTValue.NATIVE_HYBRID_CHECKOUT_WIP, TnLMVTValue.NATIVE_CHEKOUT_ENABLE_OKCC, TnLMVTValue.NATIVE_HYBRID_CHECKOUT_REFACTORED_ERROR_MESSAGE, TnLMVTValue.NATIVE_HYBRID_CHECKOUT_ENABLE_COLLAPSIBLE_SF_CPM, TnLMVTValue.NATIVE_HYBRID_CHECKOUT_ENABLE_PRODUCT_COLLAPSIBLE, TnLMVTValue.NATIVE_HYBRID_CHECKOUT_ENABLE_DYNAMIC_ERROR_UPDATE, TnLMVTValue.NATIVE_HYBRID_CHECKOUT_ENABLE_MULTIPLE_ERROR_HANDLING, TnLMVTValue.CHECKOUT_PRICE_DETAILS_OPTIMISATION, TnLMVTValue.NATIVE_HYBRID_CHECKOUT_ENABLE_HAPTICS, TnLMVTValue.CHECKOUT_BOOK_BUTTON, TnLMVTValue.NEW_MESSAGE_MODULE_IN_MODULE_BANNER, TnLMVTValue.NATIVE_HYBRID_CHECKOUT_PAYPAL_FOP, TnLMVTValue.CHECKOUT_EXIT_SHEET, TnLMVTValue.CHECKOUT_SHOULD_HIDE_REDIRECT_BANNER, TnLMVTValue.CHECKOUT_ENABLE_BOOKING_FLOW_IDENTIFIER, TnLMVTValue.NATIVE_HYBRID_CHECKOUT_AFFIRM_FOP, TnLMVTValue.ONE_KEY_SAVE_YOUR_WAY_ENABLED, TnLMVTValue.CHECKOUT_RETRY_BOOK_MUTATION, TnLMVTValue.CHECKOUT_SMARTFORM_NAVIGATE_TO_CONFIRMATION_PAGE_BOOKING_EXISTS, TnLMVTValue.CHECKOUT_FULLY_REFUNDABLE_BANNER, TnLMVTValue.CHECKOUT_ENABLE_GOOD_CHOICE_BANNER_MESSAGE_MODULE, TnLMVTValue.CHECKOUT_ENABLE_REDIRECT_BANNER_MESSAGE_MODULE);
        this.tnlListBucket2 = C41062e.m123518e(TnLMVTValue.CHECKOUT_BIG_BATCH_TEST);
    }

    /* renamed from: a */
    public final void m229543a() {
        this.tnlEvaluationMap.clear();
        for (TnLMVTValue tnLMVTValue : this.tnlListBucket1) {
            this.tnlEvaluationMap.put(tnLMVTValue, Boolean.valueOf(m229544b(tnLMVTValue)));
        }
        for (TnLMVTValue tnLMVTValue2 : this.tnlListBucket2) {
            this.tnlEvaluationMap.put(tnLMVTValue2, Boolean.valueOf(m229545c(tnLMVTValue2)));
        }
    }

    /* renamed from: b */
    public final boolean m229544b(TnLMVTValue tnlValue) {
        return EvaluationDataExtensionsKt.isVariant(this.tnlEvaluator.evaluateAndLog(tnlValue.getExperimentId()));
    }

    /* renamed from: c */
    public final boolean m229545c(TnLMVTValue tnlValue) {
        return EvaluationDataExtensionsKt.isVariantTwo(this.tnlEvaluator.evaluateAndLog(tnlValue.getExperimentId()));
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final TnLEvaluator getTnlEvaluator() {
        return this.tnlEvaluator;
    }

    /* renamed from: e */
    public final boolean m229547e(@NotNull TnLMVTValue tnlValue) {
        Intrinsics.checkNotNullParameter(tnlValue, "tnlValue");
        Boolean bool = this.tnlEvaluationMap.get(tnlValue);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* renamed from: f */
    public final void m229548f(@NotNull TnLMVTValue tnLMVTValue) {
        Intrinsics.checkNotNullParameter(tnLMVTValue, "tnLMVTValue");
        this.tnlEvaluator.evaluateAndLog(tnLMVTValue.getExperimentId());
    }
}
