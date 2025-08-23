package wo1;

import androidx.view.AbstractC4086d1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p735xc.CheckoutDetailsBookButtonQuery;
import uo1.C76117e;
import uo1.CheckoutBookingDialogData;

/* compiled from: CheckoutDialogViewModel.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001f\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR(\u0010!\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u00060\u001c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m122960d2 = {"Lwo1/g;", "Landroidx/lifecycle/d1;", "<init>", "()V", "Lxc/a$d;", "dialogData", "", "r3", "(Lxc/a$d;)V", "Law3/e0;", "", "d", "Law3/e0;", "_dialogContent", "Law3/s0;", "e", "Law3/s0;", "p3", "()Law3/s0;", "dialogContent", "", "Luo1/b;", PhoneLaunchActivity.TAG, "Ljava/util/List;", "dialogList", "g", "Ljava/lang/String;", "lastUpdatedPaymentMethodUrn", "Lkotlin/Function1;", "h", "Lkotlin/jvm/functions/Function1;", "q3", "()Lkotlin/jvm/functions/Function1;", "updateDialogContent", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wo1.g */
/* loaded from: classes18.dex */
public final class C80107g extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<String> _dialogContent;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<String> dialogContent;

    /* renamed from: f, reason: from kotlin metadata */
    public List<CheckoutBookingDialogData> dialogList;

    /* renamed from: g, reason: from kotlin metadata */
    public String lastUpdatedPaymentMethodUrn;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Function1<String, Unit> updateDialogContent;

    public C80107g() {
        InterfaceC5597e0<String> interfaceC5597e0M25784a = C5629u0.m25784a(null);
        this._dialogContent = interfaceC5597e0M25784a;
        this.dialogContent = C5608k.m25678b(interfaceC5597e0M25784a);
        this.updateDialogContent = new Function1() { // from class: wo1.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C80107g.m252995s3(this.f330942d, (String) obj);
            }
        };
    }

    /* renamed from: s3 */
    public static final Unit m252995s3(C80107g c80107g, String str) {
        Object next;
        InterfaceC5597e0<String> interfaceC5597e0 = c80107g._dialogContent;
        List<CheckoutBookingDialogData> list = c80107g.dialogList;
        String text = null;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(((CheckoutBookingDialogData) next).getPaymentMethod(), str)) {
                    break;
                }
            }
            CheckoutBookingDialogData checkoutBookingDialogData = (CheckoutBookingDialogData) next;
            if (checkoutBookingDialogData != null) {
                text = checkoutBookingDialogData.getText();
            }
        }
        interfaceC5597e0.setValue(text);
        c80107g.lastUpdatedPaymentMethodUrn = str;
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: p3 */
    public final InterfaceC5625s0<String> m252996p3() {
        return this.dialogContent;
    }

    @NotNull
    /* renamed from: q3 */
    public final Function1<String, Unit> m252997q3() {
        return this.updateDialogContent;
    }

    /* renamed from: r3 */
    public final void m252998r3(CheckoutDetailsBookButtonQuery.CheckoutBookingDialogGroup dialogData) {
        Object next;
        String text = null;
        List<CheckoutBookingDialogData> listM238287e = dialogData != null ? C76117e.m238287e(dialogData) : null;
        this.dialogList = listM238287e;
        InterfaceC5597e0<String> interfaceC5597e0 = this._dialogContent;
        if (listM238287e != null) {
            Iterator<T> it = listM238287e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((CheckoutBookingDialogData) next).getIsDefault()) {
                        break;
                    }
                }
            }
            CheckoutBookingDialogData checkoutBookingDialogData = (CheckoutBookingDialogData) next;
            if (checkoutBookingDialogData != null) {
                text = checkoutBookingDialogData.getText();
            }
        }
        interfaceC5597e0.setValue(text);
        String str = this.lastUpdatedPaymentMethodUrn;
        if (str != null) {
            this.updateDialogContent.invoke(str);
        }
    }
}
