package e52;

import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53493s2;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p760y0.SnapshotStateMap;

/* compiled from: FlightsDialogStateHandler.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\f\u0010\rJ)\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\u000e\u0010\rJ)\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\u000f\u0010\r¨\u0006\u0010"}, m122960d2 = {"Le52/m0;", "", "<init>", "()V", "Ly0/x;", "", "", "b", "()Ly0/x;", "dialogId", "dialogState", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ly0/x;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "d", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e52.m0 */
/* loaded from: classes19.dex */
public final class C24080m0 {

    /* renamed from: a */
    @NotNull
    public static final C24080m0 f85030a = new C24080m0();

    /* renamed from: a */
    public final void m70968a(@NotNull String dialogId, @NotNull SnapshotStateMap<String, Boolean> dialogState) {
        Intrinsics.checkNotNullParameter(dialogId, "dialogId");
        Intrinsics.checkNotNullParameter(dialogState, "dialogState");
        dialogState.put(dialogId, Boolean.FALSE);
    }

    @NotNull
    /* renamed from: b */
    public final SnapshotStateMap<String, Boolean> m70969b() {
        Boolean bool = Boolean.FALSE;
        return C53493s2.m167622i(TuplesKt.m122991a("AIRLINE_CREDITS", bool), TuplesKt.m122991a("FLIGHTS_DETAILS_AND_FARES", bool), TuplesKt.m122991a("BAGGAGE_DETAILS_DIALOG", bool), TuplesKt.m122991a("PAID_BAGS_DIALOG", bool), TuplesKt.m122991a(FlightsConstants.PMP_DIALOG_ID, bool), TuplesKt.m122991a("BAGGAGE_CLOSE_COMPLETE_DIALOG", bool), TuplesKt.m122991a("BAGGAGE_CLOSE_INCOMPLETE_DIALOG", bool), TuplesKt.m122991a("BAGGAGE_CONTINUE_BOOKING", bool), TuplesKt.m122991a("BAGS_POPUP_ON_CHECKOUT", bool), TuplesKt.m122991a("CHECK_CREDITS_DIALOG", bool), TuplesKt.m122991a("FORCED_CHOICE_MODAL", bool), TuplesKt.m122991a("HOW_CREDITS_WORK", bool), TuplesKt.m122991a("LEAVE_TO_COUPONS", bool), TuplesKt.m122991a("PMP_REMOVE_DIALOG", bool), TuplesKt.m122991a("SEATS_POPUP_ON_CHECKOUT", bool), TuplesKt.m122991a("SEAT_CLOSE_COMPLETE_DIALOG", bool), TuplesKt.m122991a("SEAT_CONTINUE_BOOKING", bool), TuplesKt.m122991a("SEAT_SELECTION_DIALOG", bool), TuplesKt.m122991a("TRAVELER_MISMATCH_DIALOG", bool), TuplesKt.m122991a("SKIP_TO_CKO_BAGS_DIALOG", bool), TuplesKt.m122991a("SKIP_TO_CKO_SEATS_DIALOG", bool), TuplesKt.m122991a("SKIP_TO_CKO_SEATS_AND_BAGS_DIALOG", bool), TuplesKt.m122991a("SKIP_TO_BAGS_SEATS_NO_SELECTION_DIALOG", bool), TuplesKt.m122991a("SKIP_TO_BAGS_SEATS_INCOMPLETE_SELECTION_DIALOG", bool), TuplesKt.m122991a("FLIGHTS_PRICE_SUMMARY_DIALOG", bool), TuplesKt.m122991a("FLIGHTS_POST_ANCILLARY_ERROR", bool));
    }

    /* renamed from: c */
    public final void m70970c(@NotNull String dialogId, @NotNull SnapshotStateMap<String, Boolean> dialogState) {
        Intrinsics.checkNotNullParameter(dialogId, "dialogId");
        Intrinsics.checkNotNullParameter(dialogState, "dialogState");
        dialogState.put(dialogId, Boolean.TRUE);
    }

    /* renamed from: d */
    public final void m70971d(@NotNull String dialogId, @NotNull SnapshotStateMap<String, Boolean> dialogState) {
        Intrinsics.checkNotNullParameter(dialogId, "dialogId");
        Intrinsics.checkNotNullParameter(dialogState, "dialogState");
        if (Intrinsics.m123810e(dialogState.get(dialogId), Boolean.TRUE)) {
            m70968a(dialogId, dialogState);
        } else {
            m70970c(dialogId, dialogState);
        }
    }
}
