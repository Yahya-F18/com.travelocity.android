package lr1;

import com.expedia.bookings.utils.ShoppingDeeplinkValues;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import md0.ContextInput;
import md0.PropertyNaturalKeyInput;
import org.jetbrains.annotations.NotNull;
import sy.LodgingPrepareCheckoutAction;
import sy.Offer;

/* compiled from: PrepareCheckoutViewModel.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001JZ\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u000bH&¢\u0006\u0004\b\u0012\u0010\u0013J`\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\b2\u0006\u0010\u0017\u001a\u00020\u00162\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u000bH&¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Llr1/b;", "", "Lmd0/u40;", "contextInput", "Lsy/ca;", "offer", "", ShoppingDeeplinkValues.PARAMS_SHOP_WITH_POINTS, "", "", "groundTransportationToken", "Lkotlin/Function1;", "Llr1/a;", "Lkotlin/ParameterName;", "name", "state", "", "emission", "W0", "(Lmd0/u40;Lsy/ca;ZLjava/util/List;Lkotlin/jvm/functions/Function1;)V", "Lmd0/t13;", "propertyNaturalKeysInput", "Lsy/b8;", "lodgingPrepareCheckoutAction", "S0", "(Lmd0/u40;Ljava/util/List;Lsy/b8;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lr1.b */
/* loaded from: classes18.dex */
public interface InterfaceC45099b {

    /* compiled from: PrepareCheckoutViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lr1.b$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ void m142363a(InterfaceC45099b interfaceC45099b, ContextInput contextInput, List list, LodgingPrepareCheckoutAction lodgingPrepareCheckoutAction, List list2, Function1 function1, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: prepareCheckout");
            }
            if ((i14 & 8) != 0) {
                list2 = C41063f.m123527n();
            }
            interfaceC45099b.mo142361S0(contextInput, list, lodgingPrepareCheckoutAction, list2, function1);
        }
    }

    /* renamed from: S0 */
    void mo142361S0(@NotNull ContextInput contextInput, @NotNull List<PropertyNaturalKeyInput> propertyNaturalKeysInput, @NotNull LodgingPrepareCheckoutAction lodgingPrepareCheckoutAction, @NotNull List<String> groundTransportationToken, @NotNull Function1<? super AbstractC45098a, Unit> emission);

    /* renamed from: W0 */
    void mo142362W0(@NotNull ContextInput contextInput, @NotNull Offer offer, boolean shopWithPoints, @NotNull List<String> groundTransportationToken, @NotNull Function1<? super AbstractC45098a, Unit> emission);
}
