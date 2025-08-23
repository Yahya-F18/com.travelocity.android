package un1;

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
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lun1/a;", "Lun1/d;", "state", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lun1/a;Lun1/d;)Lun1/a;", "", "b", "(Lun1/a;)Ljava/lang/String;", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: un1.b */
/* loaded from: classes18.dex */
public final class C76094b {
    @NotNull
    /* renamed from: a */
    public static final CheckoutValidationState m238218a(@NotNull CheckoutValidationState checkoutValidationState, @NotNull ModuleValidationState state) {
        Intrinsics.checkNotNullParameter(checkoutValidationState, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        int totalErrorCount = checkoutValidationState.getTotalErrorCount() + state.getErrorCount();
        List<ModuleValidationState> listT1 = CollectionsKt.m123358t1(checkoutValidationState.m238215c());
        listT1.add(state);
        Unit unit = Unit.f159932a;
        return checkoutValidationState.m238214b(totalErrorCount, listT1);
    }

    /* renamed from: b */
    public static final String m238219b(@NotNull CheckoutValidationState checkoutValidationState) {
        Intrinsics.checkNotNullParameter(checkoutValidationState, "<this>");
        List listM123530q = C41063f.m123530q("smartform_collapsible", "smartform", "insurance", "payment_collapsible", "payment");
        int i14 = -1;
        for (int i15 = 0; i14 == -1 && i15 < listM123530q.size(); i15++) {
            Iterator<ModuleValidationState> it = checkoutValidationState.m238215c().iterator();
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
            return checkoutValidationState.m238215c().get(i14).getModuleName();
        }
        return null;
    }
}
