package rk0;

import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.EvaluationDataExtensionsKt;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.performance.tracker.model.KeyComponent;
import com.expedia.performance.tracker.model.ScreenId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.collections.C41081x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckoutKeyComponents.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/expedia/bookings/tnl/TnLEvaluator;)Ljava/util/List;", "", "Lcom/expedia/performance/tracker/model/KeyComponent;", "b", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)Ljava/util/Set;", "checkout_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rk0.d */
/* loaded from: classes17.dex */
public final class C65649d {
    @NotNull
    /* renamed from: a */
    public static final List<String> m205272a(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Set<KeyComponent> setM205273b = m205273b(tnLEvaluator);
        ArrayList arrayList = new ArrayList(C41064g.m123540y(setM205273b, 10));
        Iterator<T> it = setM205273b.iterator();
        while (it.hasNext()) {
            arrayList.add(((KeyComponent) it.next()).getComponentId().getId());
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: b */
    public static final Set<KeyComponent> m205273b(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        boolean zIsVariant = EvaluationDataExtensionsKt.isVariant(tnLEvaluator.evaluate(TnLMVTValue.NATIVE_HYBRID_CHECKOUT_ENABLE_COLLAPSIBLE_SF_CPM.getExperimentId()));
        ScreenId screenId = ScreenId.CHECKOUT_NATIVE;
        Set<KeyComponent> setM123632h = C41081x.m123632h(new KeyComponent(screenId, EnumC65646a.f262913e, C41062e.m123518e("ProductSummary"), null, 8, null), new KeyComponent(screenId, EnumC65646a.f262914f, C41062e.m123518e("PriceDetails"), null, 8, null));
        if (zIsVariant) {
            setM123632h.add(new KeyComponent(screenId, EnumC65646a.f262916h, C41062e.m123518e("SmartFormCollapsible"), null, 8, null));
            return setM123632h;
        }
        setM123632h.add(new KeyComponent(screenId, EnumC65646a.f262915g, C41062e.m123518e("SmartForm"), null, 8, null));
        return setM123632h;
    }
}
