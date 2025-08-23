package eb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fb2.C26723b;
import fb2.TripsValidatedInputChangeAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kb2.C39076i1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.cw3;
import org.jetbrains.annotations.NotNull;
import s30.TripsCreateTripFromItem;
import s30.TripsFormAction;
import za2.ClientSideAnalytics;

/* compiled from: TripsFormActionFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Leb2/e0;", "", "<init>", "()V", "Ls30/va;", "action", "Leb2/p;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ls30/va;)Leb2/p;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: eb2.e0 */
/* loaded from: classes19.dex */
public final class C24438e0 {

    /* renamed from: a */
    @NotNull
    public static final C24438e0 f86948a = new C24438e0();

    /* compiled from: TripsFormActionFactory.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eb2.e0$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f86949a;

        static {
            int[] iArr = new int[cw3.values().length];
            try {
                iArr[cw3.f189436g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[cw3.f189439j.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f86949a = iArr;
        }
    }

    /* renamed from: a */
    public AbstractC24458p m72181a(@NotNull TripsFormAction action) {
        TripsCreateTripFromItem tripsCreateTripFromItem;
        TripsCreateTripFromItem.Input input;
        Intrinsics.checkNotNullParameter(action, "action");
        ClientSideAnalytics clientSideAnalyticsM116693a = C39076i1.m116693a(action.getAnalytics().getClientSideAnalytics());
        int i14 = a.f86949a[action.getType().ordinal()];
        ArrayList arrayList = null;
        if (i14 != 1) {
            if (i14 != 2) {
                return null;
            }
            List<String> listM212730e = action.m212730e();
            List<TripsFormAction.ValidatedInputAnalytic> listM212729d = action.m212729d();
            if (listM212729d == null) {
                listM212729d = null;
            }
            if (listM212729d != null) {
                arrayList = new ArrayList();
                Iterator<T> it = listM212729d.iterator();
                while (it.hasNext()) {
                    TripsValidatedInputChangeAnalytics tripsValidatedInputChangeAnalyticsM79239a = C26723b.m79239a((TripsFormAction.ValidatedInputAnalytic) it.next());
                    if (tripsValidatedInputChangeAnalyticsM79239a != null) {
                        arrayList.add(tripsValidatedInputChangeAnalyticsM79239a);
                    }
                }
            }
            return new CreateNewTripAction(clientSideAnalyticsM116693a, listM212730e, arrayList);
        }
        TripsFormAction.FormData formData = action.getFormData();
        if (formData == null || (tripsCreateTripFromItem = formData.getTripsCreateTripFromItem()) == null || (input = tripsCreateTripFromItem.getInput()) == null) {
            return null;
        }
        List<String> listM212730e2 = action.m212730e();
        TripsPlan tripsPlanM72170b = C24433c.m72170b(input);
        List<TripsFormAction.ValidatedInputAnalytic> listM212729d2 = action.m212729d();
        if (listM212729d2 == null) {
            listM212729d2 = null;
        }
        if (listM212729d2 != null) {
            arrayList = new ArrayList();
            Iterator<T> it4 = listM212729d2.iterator();
            while (it4.hasNext()) {
                TripsValidatedInputChangeAnalytics tripsValidatedInputChangeAnalyticsM79239a2 = C26723b.m79239a((TripsFormAction.ValidatedInputAnalytic) it4.next());
                if (tripsValidatedInputChangeAnalyticsM79239a2 != null) {
                    arrayList.add(tripsValidatedInputChangeAnalyticsM79239a2);
                }
            }
        }
        return new CreateTripFromItemAction(clientSideAnalyticsM116693a, listM212730e2, tripsPlanM72170b, arrayList);
    }
}
