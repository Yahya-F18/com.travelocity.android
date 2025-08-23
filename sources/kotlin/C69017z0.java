package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClientSideValidationBannerHandling.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lsk0/y0;", "Lsk0/a1;", "state", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lsk0/y0;Lsk0/a1;)Lsk0/y0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "", "b", "(Lsk0/y0;)Ljava/lang/String;", "checkout_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sk0.z0 */
/* loaded from: classes17.dex */
public final class C69017z0 {
    @NotNull
    /* renamed from: a */
    public static final CheckoutValidationState m215882a(@NotNull CheckoutValidationState checkoutValidationState, @NotNull ModuleValidationState state) {
        Intrinsics.checkNotNullParameter(checkoutValidationState, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        int totalErrorCount = checkoutValidationState.getTotalErrorCount() + state.getErrorCount();
        List listT1 = CollectionsKt.m123358t1(checkoutValidationState.m215878d());
        listT1.add(state);
        Unit unit = Unit.f159932a;
        return CheckoutValidationState.m215876c(checkoutValidationState, totalErrorCount, listT1, false, 4, null);
    }

    /* renamed from: b */
    public static final String m215883b(@NotNull CheckoutValidationState checkoutValidationState) {
        Intrinsics.checkNotNullParameter(checkoutValidationState, "<this>");
        List listM123530q = C41063f.m123530q("smartform_collapsible", "smartform", "payment_collapsible", "insurance", "payment");
        int i14 = -1;
        for (int i15 = 0; i14 == -1 && i15 < listM123530q.size(); i15++) {
            Iterator<ModuleValidationState> it = checkoutValidationState.m215878d().iterator();
            int i16 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i14 = -1;
                    break;
                }
                if (Intrinsics.m123810e(it.next().getModuleName(), listM123530q.get(i15))) {
                    i14 = i16;
                    break;
                }
                i16++;
            }
        }
        if (i14 > -1) {
            return checkoutValidationState.m215878d().get(i14).getModuleName();
        }
        return null;
    }

    @NotNull
    /* renamed from: c */
    public static final CheckoutValidationState m215884c(@NotNull CheckoutValidationState checkoutValidationState, @NotNull ModuleValidationState state) {
        Intrinsics.checkNotNullParameter(checkoutValidationState, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        List<ModuleValidationState> listT1 = CollectionsKt.m123358t1(checkoutValidationState.m215878d());
        Iterator<ModuleValidationState> it = listT1.iterator();
        while (it.hasNext()) {
            if (Intrinsics.m123810e(it.next().getModuleName(), state.getModuleName())) {
                it.remove();
            }
        }
        if (state.getErrorCount() != 0) {
            listT1.add(state);
        }
        Iterator<T> it4 = listT1.iterator();
        int errorCount = 0;
        while (it4.hasNext()) {
            errorCount += ((ModuleValidationState) it4.next()).getErrorCount();
        }
        return checkoutValidationState.m215877b(errorCount, listT1, false);
    }
}
