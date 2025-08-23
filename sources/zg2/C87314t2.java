package zg2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18515R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.kl0;
import org.jetbrains.annotations.NotNull;
import q10.EGDSBasicCheckBoxFragment;
import q10.EGDSBasicTravelerSelectorFragment;
import q10.EGDSOpenTravelerSelectorActionFragment;
import q10.EGDSTravelerStepInputFragment;
import q10.EGDSTravelersFragment;
import q10.EgdsSearchFormTravelersField;
import qr1.C62963h;
import sb3.IconData;

/* compiled from: TravelerSelectorExtensions.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\t\u001a\u00020\b*\u00020\u0005¢\u0006\u0004\b\t\u0010\n\u001a\u0011\u0010\f\u001a\u00020\u000b*\u00020\u0005¢\u0006\u0004\b\f\u0010\r\u001a\u0011\u0010\u000e\u001a\u00020\b*\u00020\u0005¢\u0006\u0004\b\u000e\u0010\n\u001a\u0019\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f*\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/bex/graphqlmodels/egds/fragment/Icon;", "Lsb3/s;", "e", "(Lcom/bex/graphqlmodels/egds/fragment/Icon;Landroidx/compose/runtime/a;I)Lsb3/s;", "Lq10/k1;", "Lq10/i;", "b", "(Lq10/k1;)Lq10/i;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lq10/i;)I", "", PhoneLaunchActivity.TAG, "(Lq10/i;)Z", "d", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lq10/i;)Ljava/util/List;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zg2.t2 */
/* loaded from: classes19.dex */
public final class C87314t2 {
    /* renamed from: a */
    public static final int m274289a(@NotNull EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment) {
        EGDSTravelersFragment eGDSTravelersFragment;
        EGDSTravelersFragment.Adults adults;
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment;
        Intrinsics.checkNotNullParameter(eGDSBasicTravelerSelectorFragment, "<this>");
        EGDSBasicTravelerSelectorFragment.Travelers travelers = eGDSBasicTravelerSelectorFragment.getTravelers();
        if (travelers == null || (eGDSTravelersFragment = travelers.getEGDSTravelersFragment()) == null || (adults = eGDSTravelersFragment.getAdults()) == null || (eGDSTravelerStepInputFragment = adults.getEGDSTravelerStepInputFragment()) == null) {
            return 0;
        }
        return eGDSTravelerStepInputFragment.getValue();
    }

    /* renamed from: b */
    public static final EGDSBasicTravelerSelectorFragment m274290b(EgdsSearchFormTravelersField egdsSearchFormTravelersField) {
        EgdsSearchFormTravelersField.Action action;
        EGDSOpenTravelerSelectorActionFragment eGDSOpenTravelerSelectorActionFragment;
        EGDSOpenTravelerSelectorActionFragment.TravelerSelector travelerSelector;
        if (egdsSearchFormTravelersField == null || (action = egdsSearchFormTravelersField.getAction()) == null || (eGDSOpenTravelerSelectorActionFragment = action.getEGDSOpenTravelerSelectorActionFragment()) == null || (travelerSelector = eGDSOpenTravelerSelectorActionFragment.getTravelerSelector()) == null) {
            return null;
        }
        return travelerSelector.getEGDSBasicTravelerSelectorFragment();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0088  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<java.lang.Integer> m274291c(@org.jetbrains.annotations.NotNull q10.EGDSBasicTravelerSelectorFragment r4) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            q10.i$c r4 = r4.getTravelers()
            r0 = 0
            if (r4 == 0) goto L90
            q10.c1 r4 = r4.getEGDSTravelersFragment()
            if (r4 == 0) goto L90
            q10.c1$b r4 = r4.getChildren()
            if (r4 == 0) goto L90
            q10.d0 r4 = r4.getEGDSTravelerChildrenFragment()
            if (r4 == 0) goto L90
            q10.d0$c r1 = r4.getCount()
            q10.w0 r1 = r1.getEGDSTravelerStepInputFragment()
            if (r1 == 0) goto L2d
            int r1 = r1.getValue()
            goto L35
        L2d:
            java.util.List r1 = r4.m192645d()
            int r1 = r1.size()
        L35:
            java.util.List r4 = r4.m192645d()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.List r4 = kotlin.collections.CollectionsKt.m123336i1(r4, r1)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r4 = r4.iterator()
        L4a:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L8f
            java.lang.Object r2 = r4.next()
            q10.d0$a r2 = (q10.EGDSTravelerChildrenFragment.Age) r2
            q10.z r2 = r2.getEGDSTravelerChildAgeSelectFragment()
            if (r2 == 0) goto L6f
            java.util.List r2 = r2.m192924e()
            if (r2 == 0) goto L6f
            java.lang.Object r2 = kotlin.collections.CollectionsKt.firstOrNull(r2)
            q10.z$b r2 = (q10.EGDSTravelerChildAgeSelectFragment.Option) r2
            if (r2 == 0) goto L6f
            q10.f r2 = r2.getEGDSBasicOptionFragment()
            goto L70
        L6f:
            r2 = r0
        L70:
            if (r2 == 0) goto L88
            java.lang.String r2 = r2.getValue()     // Catch: java.lang.Exception -> L81
            if (r2 == 0) goto L88
            int r2 = java.lang.Integer.parseInt(r2)     // Catch: java.lang.Exception -> L81
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> L81
            goto L89
        L81:
            java.lang.String r2 = "Value not parsable"
            java.io.PrintStream r3 = java.lang.System.out
            r3.println(r2)
        L88:
            r2 = r0
        L89:
            if (r2 == 0) goto L4a
            r1.add(r2)
            goto L4a
        L8f:
            return r1
        L90:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: zg2.C87314t2.m274291c(q10.i):java.util.List");
    }

    /* renamed from: d */
    public static final int m274292d(@NotNull EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment) {
        Intrinsics.checkNotNullParameter(eGDSBasicTravelerSelectorFragment, "<this>");
        List<Integer> listM274291c = m274291c(eGDSBasicTravelerSelectorFragment);
        if (listM274291c != null) {
            return listM274291c.size();
        }
        return 0;
    }

    @NotNull
    /* renamed from: e */
    public static final IconData m274293e(@NotNull Icon icon, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(icon, "<this>");
        interfaceC3048a.mo12271u(-262686161);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-262686161, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertypricesummary.toIconData (TravelerSelectorExtensions.kt:17)");
        }
        Integer numM195972m = C62963h.m195972m(icon.getToken(), null, interfaceC3048a, 0, 1);
        IconData iconData = new IconData(numM195972m != null ? numM195972m.intValue() : C18515R.drawable.icon__person, icon.getDescription(), null, 4, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return iconData;
    }

    /* renamed from: f */
    public static final boolean m274294f(@NotNull EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment) {
        EGDSTravelersFragment eGDSTravelersFragment;
        EGDSTravelersFragment.Pets pets;
        EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment;
        Intrinsics.checkNotNullParameter(eGDSBasicTravelerSelectorFragment, "<this>");
        EGDSBasicTravelerSelectorFragment.Travelers travelers = eGDSBasicTravelerSelectorFragment.getTravelers();
        return ((travelers == null || (eGDSTravelersFragment = travelers.getEGDSTravelersFragment()) == null || (pets = eGDSTravelersFragment.getPets()) == null || (eGDSBasicCheckBoxFragment = pets.getEGDSBasicCheckBoxFragment()) == null) ? null : eGDSBasicCheckBoxFragment.getState()) == kl0.f194392g;
    }
}
