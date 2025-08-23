package ap1;

import androidx.view.AbstractC4086d1;
import androidx.view.C4135s0;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import hz2.C33416e;
import java.util.Iterator;
import java.util.List;
import jm1.C37271s;
import jm1.CheckoutReloadModuleSignalPayload;
import jm1.ConflictBottomSheetData;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p287hd.PaymentConflictingSheetQuery;
import p346jd.ConflictingPaymentsListItem;
import uo1.C76117e;
import vj0.InterfaceC77835d;

/* compiled from: PaymentMethodConflictSheetViewModel.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 G2\u00020\u0001:\u0001HB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001c\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\"\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060+8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001c\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010)R\"\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0+8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b3\u0010-\u001a\u0004\b4\u0010/R\"\u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b060+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010-R\u0016\u0010;\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010=\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010:R \u0010C\u001a\b\u0012\u0004\u0012\u00020\r0>8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020\u000b068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bD\u0010E¨\u0006I"}, m122960d2 = {"Lap1/s;", "Landroidx/lifecycle/d1;", "Landroidx/lifecycle/s0;", "savedStateHandle", "<init>", "(Landroidx/lifecycle/s0;)V", "Lhd/a$d;", "data", "", "A3", "(Lhd/a$d;)V", "", "newSelectedPaymentMethod", "", "q3", "(Ljava/lang/String;)Z", "moduleName", "isApplied", "B3", "(Ljava/lang/String;Z)V", "paymentMethod", "Lhd/a$b;", "conflictingPayment", "x3", "(Ljava/lang/String;Ljava/lang/String;Lhd/a$b;)Z", "Ljd/c$a;", "method", "Ljm1/b0;", "r3", "(Ljd/c$a;Lhd/a$b;)Ljm1/b0;", "z3", "()V", "y3", "d", "Landroidx/lifecycle/s0;", "Lvj0/d;", "e", "Lvj0/d;", "signalProvider", "Law3/e0;", PhoneLaunchActivity.TAG, "Law3/e0;", "_paymentConflictBottomSheetData", "Law3/s0;", "g", "Law3/s0;", "getPaymentConflictBottomSheetData$checkout_productionRelease", "()Law3/s0;", "paymentConflictBottomSheetData", "h", "_conflictBottomSheetData", "i", "u3", "conflictBottomSheetData", "", "j", "_selectedPaymentMethodsList", "k", "Ljava/lang/String;", "paymentMethodToBeRemoved", "l", "newPaymentMethodSelected", "Ln0/i1;", "m", "Ln0/i1;", "v3", "()Ln0/i1;", "hasConflict", "w3", "()Ljava/util/List;", "selectedPaymentMethodsList", "n", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ap1.s */
/* loaded from: classes18.dex */
public final class C5042s extends AbstractC4086d1 {

    /* renamed from: o */
    public static final int f27392o = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C4135s0 savedStateHandle;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC77835d signalProvider;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<PaymentConflictingSheetQuery.Data> _paymentConflictBottomSheetData;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<PaymentConflictingSheetQuery.Data> paymentConflictBottomSheetData;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<ConflictBottomSheetData> _conflictBottomSheetData;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<ConflictBottomSheetData> conflictBottomSheetData;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5625s0<? extends List<String>> _selectedPaymentMethodsList;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public String paymentMethodToBeRemoved;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public String newPaymentMethodSelected;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Boolean> hasConflict;

    public C5042s(@NotNull C4135s0 savedStateHandle) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        this.savedStateHandle = savedStateHandle;
        this.signalProvider = C33416e.f126056a.m99023f();
        InterfaceC5597e0<PaymentConflictingSheetQuery.Data> interfaceC5597e0M25784a = C5629u0.m25784a(null);
        this._paymentConflictBottomSheetData = interfaceC5597e0M25784a;
        this.paymentConflictBottomSheetData = C5608k.m25678b(interfaceC5597e0M25784a);
        InterfaceC5597e0<ConflictBottomSheetData> interfaceC5597e0M25784a2 = C5629u0.m25784a(null);
        this._conflictBottomSheetData = interfaceC5597e0M25784a2;
        this.conflictBottomSheetData = C5608k.m25678b(interfaceC5597e0M25784a2);
        this._selectedPaymentMethodsList = savedStateHandle.m18774h("selectedPaymentMethodsList", C41063f.m123527n());
        this.paymentMethodToBeRemoved = "";
        this.newPaymentMethodSelected = "";
        this.hasConflict = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* renamed from: s3 */
    public static final Unit m23828s3() {
        return Unit.f159932a;
    }

    /* renamed from: t3 */
    public static final Unit m23829t3() {
        return Unit.f159932a;
    }

    /* renamed from: A3 */
    public final void m23830A3(PaymentConflictingSheetQuery.Data data) {
        this._paymentConflictBottomSheetData.setValue(data);
    }

    /* renamed from: B3 */
    public final void m23831B3(@NotNull String moduleName, boolean isApplied) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        List listT1 = CollectionsKt.m123358t1(this._selectedPaymentMethodsList.getValue());
        if (isApplied) {
            if (listT1.contains(moduleName)) {
                return;
            }
            listT1.add(moduleName);
            this.savedStateHandle.m18777l("selectedPaymentMethodsList", listT1);
            m23839z3();
            return;
        }
        if (listT1.contains(moduleName)) {
            listT1.remove(moduleName);
            this.savedStateHandle.m18777l("selectedPaymentMethodsList", listT1);
            this.hasConflict.setValue(Boolean.FALSE);
        }
    }

    /* renamed from: q3 */
    public final boolean m23832q3(@NotNull String newSelectedPaymentMethod) {
        PaymentConflictingSheetQuery.PaymentConflictingSheet paymentConflictingSheet;
        Intrinsics.checkNotNullParameter(newSelectedPaymentMethod, "newSelectedPaymentMethod");
        PaymentConflictingSheetQuery.Data value = this.paymentConflictBottomSheetData.getValue();
        List<PaymentConflictingSheetQuery.ConflictingPaymentsList> listM94488a = (value == null || (paymentConflictingSheet = value.getPaymentConflictingSheet()) == null) ? null : paymentConflictingSheet.m94488a();
        this.newPaymentMethodSelected = newSelectedPaymentMethod;
        if (m23836w3().isEmpty()) {
            return false;
        }
        for (String str : m23836w3()) {
            if (listM94488a != null) {
                Iterator<T> it = listM94488a.iterator();
                while (it.hasNext()) {
                    if (m23837x3(str, newSelectedPaymentMethod, (PaymentConflictingSheetQuery.ConflictingPaymentsList) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: r3 */
    public final ConflictBottomSheetData m23833r3(ConflictingPaymentsListItem.ConflictingPaymentMethod method, PaymentConflictingSheetQuery.ConflictingPaymentsList conflictingPayment) {
        return new ConflictBottomSheetData(method.getConflictingPaymentMethods().getPaymentHeadingText(), method.getConflictingPaymentMethods().getPaymentDescriptionText(), method.getConflictingPaymentMethods().getPaymentPrimaryButtonText(), conflictingPayment.getConflictingPaymentsListItem().getPaymentTertiaryButtonText(), new Function0() { // from class: ap1.q
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C5042s.m23828s3();
            }
        }, new Function0() { // from class: ap1.r
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C5042s.m23829t3();
            }
        }, this.paymentMethodToBeRemoved, null, method.getConflictingPaymentMethods().getShowDescription(), 128, null);
    }

    @NotNull
    /* renamed from: u3 */
    public final InterfaceC5625s0<ConflictBottomSheetData> m23834u3() {
        return this.conflictBottomSheetData;
    }

    @NotNull
    /* renamed from: v3 */
    public final InterfaceC53449i1<Boolean> m23835v3() {
        return this.hasConflict;
    }

    @NotNull
    /* renamed from: w3 */
    public final List<String> m23836w3() {
        return this._selectedPaymentMethodsList.getValue();
    }

    /* renamed from: x3 */
    public final boolean m23837x3(String paymentMethod, String newSelectedPaymentMethod, PaymentConflictingSheetQuery.ConflictingPaymentsList conflictingPayment) {
        if (!Intrinsics.m123810e(C76117e.m238285c(conflictingPayment.getConflictingPaymentsListItem().getPaymentMethodUrn()), paymentMethod)) {
            return false;
        }
        for (ConflictingPaymentsListItem.ConflictingPaymentMethod conflictingPaymentMethod : conflictingPayment.getConflictingPaymentsListItem().m109061a()) {
            if (Intrinsics.m123810e(C76117e.m238285c(conflictingPaymentMethod.getConflictingPaymentMethods().getPaymentMethodUrn()), newSelectedPaymentMethod)) {
                this.paymentMethodToBeRemoved = paymentMethod;
                this._conflictBottomSheetData.setValue(m23833r3(conflictingPaymentMethod, conflictingPayment));
                this.hasConflict.setValue(Boolean.TRUE);
                return true;
            }
        }
        return false;
    }

    /* renamed from: y3 */
    public final void m23838y3() {
        this.signalProvider.publish(new C37271s("PayPal", new CheckoutReloadModuleSignalPayload(this.paymentMethodToBeRemoved)));
    }

    /* renamed from: z3 */
    public final void m23839z3() {
        if (this.hasConflict.getValue().booleanValue()) {
            if (Intrinsics.m123810e(this.newPaymentMethodSelected, "PayPal")) {
                m23838y3();
            }
            List listT1 = CollectionsKt.m123358t1(m23836w3());
            listT1.remove(this.paymentMethodToBeRemoved);
            this.savedStateHandle.m18777l("selectedPaymentMethodsList", listT1);
            this.hasConflict.setValue(Boolean.FALSE);
        }
    }
}
