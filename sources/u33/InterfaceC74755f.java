package u33;

import android.view.View;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p789yv.LodgingTripUpgradeCallToAction;

/* compiled from: LodgingUpgradesViewModel.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0011\u001a\u0004\u0018\u00010\t8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0014\u0010\n\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lu33/f;", "", "Landroid/view/View;", "view", "Lyv/b$a;", "prepareChangeCheckout", "", "onClick", "(Landroid/view/View;Lyv/b$a;)V", "", "isCached", "setCached", "(Z)V", "", "getItineraryNumber", "()Ljava/lang/String;", "itineraryNumber", "isImpressionTracked", "()Ljava/lang/Boolean;", "setImpressionTracked", "(Ljava/lang/Boolean;)V", "()Z", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u33.f */
/* loaded from: classes3.dex */
public interface InterfaceC74755f {
    String getItineraryNumber();

    boolean isCached();

    Boolean isImpressionTracked();

    void onClick(@NotNull View view, LodgingTripUpgradeCallToAction.Action prepareChangeCheckout);

    void setCached(boolean isCached);

    void setImpressionTracked(Boolean bool);
}
