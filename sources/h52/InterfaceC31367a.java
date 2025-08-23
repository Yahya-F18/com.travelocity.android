package h52;

import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p415lq.ClientActionFragment;

/* compiled from: FlightsDetailsAndFaresPresentation.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lh52/a;", "", "", "toggledOn", "Llq/j;", "action", "", "token", "", "onToggleStatusChanged", "(ZLlq/j;Ljava/lang/String;)V", "footerOnClick", "()V", "", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "selectedTabId", "onCodeShareOfferSelection", "(ILjava/lang/String;)V", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h52.a */
/* loaded from: classes19.dex */
public interface InterfaceC31367a {
    void footerOnClick();

    void onCodeShareOfferSelection(int selectedIndex, String selectedTabId);

    void onToggleStatusChanged(boolean toggledOn, @NotNull ClientActionFragment action, String token);
}
