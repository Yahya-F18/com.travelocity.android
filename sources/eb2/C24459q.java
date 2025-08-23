package eb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import db2.C21565v;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s30.TripsActionContainerAction;
import s30.TripsModalDialog;
import s30.TripsOpenDialogAction;
import s30.TripsOpenMenuAction;
import za2.ClientSideAnalytics;

/* compiled from: TripsActionContainerActionFactory.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Leb2/q;", "", "<init>", "()V", "Ls30/e2;", "action", "Lza2/a;", "analytics", "Leb2/p;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ls30/e2;Lza2/a;)Leb2/p;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eb2.q */
/* loaded from: classes19.dex */
public final class C24459q {

    /* renamed from: a */
    @NotNull
    public static final C24459q f87074a = new C24459q();

    /* renamed from: a */
    public AbstractC24458p m72253a(TripsActionContainerAction action, @NotNull ClientSideAnalytics analytics) {
        TripsModalDialog tripsModalDialog;
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        TripsModalDialogVM tripsModalDialogVMM72201c = null;
        TripsOpenDialogAction tripsOpenDialogAction = action != null ? action.getTripsOpenDialogAction() : null;
        TripsOpenMenuAction tripsOpenMenuAction = action != null ? action.getTripsOpenMenuAction() : null;
        if (tripsOpenDialogAction == null) {
            if (tripsOpenMenuAction != null) {
                return (AbstractC24458p) C21565v.m63341a(tripsOpenMenuAction.get__typename());
            }
            return null;
        }
        TripsOpenDialogAction.ModalDialog modalDialog = tripsOpenDialogAction.getModalDialog();
        if (modalDialog != null && (tripsModalDialog = modalDialog.getTripsModalDialog()) != null) {
            tripsModalDialogVMM72201c = C24443h.m72201c(tripsModalDialog);
        }
        return new OpenDialogAction(analytics, tripsModalDialogVMM72201c);
    }
}
