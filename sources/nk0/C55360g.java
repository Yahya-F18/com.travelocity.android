package nk0;

import aw3.C5608k;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.android.core.template.models.TemplateRequestInput;
import com.p063eg.checkout.C8904R;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xj0.EnumC83038a;
import xj0.InterfaceC83041d;
import xv3.InterfaceC84103o0;

/* compiled from: PrefetchCheckoutTemplateUseCase.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lnk0/g;", "", "Lxj0/d;", "templateDataProvider", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnlEvaluator", "<init>", "(Lxj0/d;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Lxv3/o0;", "scope", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lxv3/o0;)V", "Lxj0/d;", "b", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nk0.g */
/* loaded from: classes17.dex */
public final class C55360g {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC83041d templateDataProvider;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final TnLEvaluator tnlEvaluator;

    public C55360g(@NotNull InterfaceC83041d templateDataProvider, @NotNull TnLEvaluator tnlEvaluator) {
        Intrinsics.checkNotNullParameter(templateDataProvider, "templateDataProvider");
        Intrinsics.checkNotNullParameter(tnlEvaluator, "tnlEvaluator");
        this.templateDataProvider = templateDataProvider;
        this.tnlEvaluator = tnlEvaluator;
    }

    /* renamed from: a */
    public final void m172446a(@NotNull InterfaceC84103o0 scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        if (TnLEvaluator.DefaultImpls.isVariant$default(this.tnlEvaluator, TnLMVTValue.NATIVE_CHECKOUT_EXPERIENCE, false, 2, null) || TnLEvaluator.DefaultImpls.isVariant$default(this.tnlEvaluator, TnLMVTValue.HYBRID_CHECKOUT_TRAFFIC_CONTROLLER, false, 2, null)) {
            C5608k.m25664O(this.templateDataProvider.mo262181a(EnumC83038a.f342674d, new TemplateRequestInput("checkout/checkout-app-default", null, Integer.valueOf(C8904R.raw.template_response_prod), 2, null), C41077t.m123590j()), scope);
        }
    }
}
