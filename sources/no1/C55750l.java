package no1;

import android.content.Context;
import android.content.Intent;
import com.affirm.android.VcnCheckoutActivity;
import com.affirm.android.model.CardDetails;
import com.affirm.android.model.Checkout;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.PaymentAffirmConfigurationInput;
import org.jetbrains.annotations.NotNull;
import p255g.AbstractC28646a;

/* compiled from: AffirmVcnResultContract.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0001\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lno1/l;", "Lg/a;", "Lcom/affirm/android/model/Checkout;", "Lmd0/qm2;", "<init>", "()V", "Landroid/content/Context;", "context", "checkout", "Landroid/content/Intent;", "d", "(Landroid/content/Context;Lcom/affirm/android/model/Checkout;)Landroid/content/Intent;", "", "resultCode", CancelUrlParams.intent, "e", "(ILandroid/content/Intent;)Lmd0/qm2;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: no1.l */
/* loaded from: classes18.dex */
public final class C55750l extends AbstractC28646a<Checkout, PaymentAffirmConfigurationInput> {
    @Override // p255g.AbstractC28646a
    @NotNull
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent mo18220a(@NotNull Context context, @NotNull Checkout checkout) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(checkout, "checkout");
        Intent intent = new Intent(context, (Class<?>) VcnCheckoutActivity.class);
        intent.putExtra("checkout_extra", checkout);
        intent.putExtra("new_flow", false);
        return intent;
    }

    @Override // p255g.AbstractC28646a
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public PaymentAffirmConfigurationInput mo18221c(int resultCode, Intent intent) {
        if (resultCode == -1) {
            CardDetails cardDetails = intent != null ? (CardDetails) intent.getParcelableExtra("credit_details") : null;
            if (cardDetails != null) {
                AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                return new PaymentAffirmConfigurationInput(companion.m146518b(cardDetails.checkoutToken()), null, companion.m146518b("STATUS_SUCCESS"), 2, null);
            }
        }
        return null;
    }
}
