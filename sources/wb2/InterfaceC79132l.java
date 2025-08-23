package wb2;

import aw3.InterfaceC5605i0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import md0.PropertySearchCriteriaInput;
import md0.n22;
import md0.r22;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import vb2.LodgingPriceAlertsState;
import xb2.StringResInt;

/* compiled from: LodgingPriceAlertsViewModel.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H&¢\u0006\u0004\b\u0011\u0010\fJ\u000f\u0010\u0012\u001a\u00020\u0004H&¢\u0006\u0004\b\u0012\u0010\fJ\u0019\u0010\u0014\u001a\u00020\u00042\b\b\u0002\u0010\u0013\u001a\u00020\u0002H&¢\u0006\u0004\b\u0014\u0010\u0006R\"\u0010\u001a\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00160\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u0019R.\u0010)\u001a\u0014\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00040\"8&@&X¦\u000e¢\u0006\f\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006*"}, m122960d2 = {"Lwb2/l;", "", "", "propertyId", "", "E1", "(Ljava/lang/String;)V", "Lmd0/w23;", "searchCriteriaInput", "N0", "(Lmd0/w23;)V", PhoneLaunchActivity.TAG, "()V", "", "freshInstall", "X", "(Z)V", "onClick", "V0", "newPropertyId", "U2", "Law3/s0;", "Luz2/d;", "Lvb2/k1;", "v2", "()Law3/s0;", "lodgingPriceAlertsState", "Law3/i0;", "M1", "()Law3/i0;", "hotelCurrentPrice", "Lxb2/b;", "R0", "toastResourceIdState", "Lkotlin/Function2;", "Lmd0/r22;", "Lmd0/n22;", "getToastAnalyticsCompletion", "()Lkotlin/jvm/functions/Function2;", "X0", "(Lkotlin/jvm/functions/Function2;)V", "toastAnalyticsCompletion", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wb2.l */
/* loaded from: classes19.dex */
public interface InterfaceC79132l {
    /* renamed from: E1 */
    void mo249433E1(String propertyId);

    @NotNull
    /* renamed from: M1 */
    InterfaceC5605i0<String> mo249434M1();

    /* renamed from: N0 */
    void mo249435N0(PropertySearchCriteriaInput searchCriteriaInput);

    @NotNull
    /* renamed from: R0 */
    InterfaceC5625s0<StringResInt> mo249436R0();

    /* renamed from: U2 */
    void mo249437U2(@NotNull String newPropertyId);

    /* renamed from: V0 */
    void mo249438V0();

    /* renamed from: X */
    void mo249439X(boolean freshInstall);

    /* renamed from: X0 */
    void mo249440X0(@NotNull Function2<? super r22, ? super n22, Unit> function2);

    /* renamed from: f */
    void mo249441f();

    void onClick();

    @NotNull
    /* renamed from: v2 */
    InterfaceC5625s0<AbstractC76863d<LodgingPriceAlertsState>> mo249442v2();
}
