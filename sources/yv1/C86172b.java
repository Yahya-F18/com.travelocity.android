package yv1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import tm.UniversalProfileButton;
import tm.UniversalProfileDashboardMessagingCard;
import tm.UniversalProfileRedirectAction;
import tm.UniversalProfileSignInAction;
import tm.UniversalProfileSignOutAction;
import tm.UniversalProfileSignOutDialogLaunchAction;
import yv1.AbstractC86171a;
import yv1.AbstractC86175e;

/* compiled from: AccountActionExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Ltm/g3$a;", "Lyv1/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltm/g3$a;)Lyv1/e;", "Ltm/o5$a;", "b", "(Ltm/o5$a;)Lyv1/e;", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yv1.b */
/* loaded from: classes18.dex */
public final class C86172b {
    @NotNull
    /* renamed from: a */
    public static final AbstractC86175e m270531a(@NotNull UniversalProfileButton.Action action) {
        Intrinsics.checkNotNullParameter(action, "<this>");
        if (action.getUniversalProfileRedirectAction() != null) {
            UniversalProfileRedirectAction universalProfileRedirectAction = action.getUniversalProfileRedirectAction();
            AbstractC86171a.Redirect redirect = new AbstractC86171a.Redirect(universalProfileRedirectAction.getLink());
            List<UniversalProfileRedirectAction.Analytic> listM231911a = universalProfileRedirectAction.m231911a();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM231911a, 10));
            Iterator<T> it = listM231911a.iterator();
            while (it.hasNext()) {
                arrayList.add(((UniversalProfileRedirectAction.Analytic) it.next()).getUniversalProfileAnalyticEvent());
            }
            return new AbstractC86175e.Action(redirect, arrayList);
        }
        if (action.getUniversalProfileSignInAction() != null) {
            UniversalProfileSignInAction universalProfileSignInAction = action.getUniversalProfileSignInAction();
            AbstractC86171a.SignIn signIn = new AbstractC86171a.SignIn(universalProfileSignInAction.getRedirectUrl());
            List<UniversalProfileSignInAction.Analytic> listM230986a = universalProfileSignInAction.m230986a();
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM230986a, 10));
            Iterator<T> it4 = listM230986a.iterator();
            while (it4.hasNext()) {
                arrayList2.add(((UniversalProfileSignInAction.Analytic) it4.next()).getUniversalProfileAnalyticEvent());
            }
            return new AbstractC86175e.Action(signIn, arrayList2);
        }
        if (action.getUniversalProfileSignOutAction() != null) {
            UniversalProfileSignOutAction universalProfileSignOutAction = action.getUniversalProfileSignOutAction();
            AbstractC86171a.SignOut signOut = new AbstractC86171a.SignOut(universalProfileSignOutAction.getRedirectUrl());
            List<UniversalProfileSignOutAction.Analytic> listM231493a = universalProfileSignOutAction.m231493a();
            ArrayList arrayList3 = new ArrayList(C41064g.m123540y(listM231493a, 10));
            Iterator<T> it5 = listM231493a.iterator();
            while (it5.hasNext()) {
                arrayList3.add(((UniversalProfileSignOutAction.Analytic) it5.next()).getUniversalProfileAnalyticEvent());
            }
            return new AbstractC86175e.Action(signOut, arrayList3);
        }
        if (action.getUniversalProfileSignOutDialogLaunchAction() == null) {
            return new AbstractC86175e.Unknown(action);
        }
        List<UniversalProfileSignOutDialogLaunchAction.Analytic> listM231915a = action.getUniversalProfileSignOutDialogLaunchAction().m231915a();
        ArrayList arrayList4 = new ArrayList(C41064g.m123540y(listM231915a, 10));
        Iterator<T> it6 = listM231915a.iterator();
        while (it6.hasNext()) {
            arrayList4.add(((UniversalProfileSignOutDialogLaunchAction.Analytic) it6.next()).getUniversalProfileAnalyticEvent());
        }
        return new AbstractC86175e.ShowSignOutDialog(arrayList4);
    }

    @NotNull
    /* renamed from: b */
    public static final AbstractC86175e m270532b(@NotNull UniversalProfileDashboardMessagingCard.Action action) {
        Intrinsics.checkNotNullParameter(action, "<this>");
        if (action.getUniversalProfileRedirectAction() == null) {
            return new AbstractC86175e.Unknown(action);
        }
        UniversalProfileRedirectAction universalProfileRedirectAction = action.getUniversalProfileRedirectAction();
        AbstractC86171a.Redirect redirect = new AbstractC86171a.Redirect(universalProfileRedirectAction.getLink());
        List<UniversalProfileRedirectAction.Analytic> listM231911a = universalProfileRedirectAction.m231911a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM231911a, 10));
        Iterator<T> it = listM231911a.iterator();
        while (it.hasNext()) {
            arrayList.add(((UniversalProfileRedirectAction.Analytic) it.next()).getUniversalProfileAnalyticEvent());
        }
        return new AbstractC86175e.Action(redirect, arrayList);
    }
}
