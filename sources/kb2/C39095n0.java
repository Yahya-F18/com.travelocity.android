package kb2;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import eb2.AbstractC24458p;
import eb2.C24464v;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import md0.zs3;
import org.jetbrains.annotations.NotNull;
import qr1.C62959d;
import qr1.C62963h;
import s30.TripsButton;
import s30.TripsButtonFields;

/* compiled from: TripsButtonVM.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Ls30/d3;", "Lkb2/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ls30/d3;)Lkb2/l0;", "Lmd0/zs3;", "Lkb2/o0;", "b", "(Lmd0/zs3;)Lkb2/o0;", "Lkb2/m0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ls30/d3;)Lkb2/m0;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.n0 */
/* loaded from: classes19.dex */
public final class C39095n0 {

    /* compiled from: TripsButtonVM.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kb2.n0$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f151595a;

        static {
            int[] iArr = new int[zs3.values().length];
            try {
                iArr[zs3.f207841g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[zs3.f207842h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[zs3.f207843i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f151595a = iArr;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final TripsButtonVM m116772a(@NotNull TripsButton tripsButton) {
        Icon icon;
        Intrinsics.checkNotNullParameter(tripsButton, "<this>");
        TripsButtonFields tripsButtonFields = tripsButton.getTripsButtonFields();
        EnumC39087l0 enumC39087l0M116774c = m116774c(tripsButton);
        String primary = tripsButtonFields.getPrimary();
        EnumC39098o0 enumC39098o0M116773b = m116773b(tripsButtonFields.getWidth());
        TripsButtonFields.Icon icon2 = tripsButtonFields.getIcon();
        C62959d c62959dM195969j = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : C62963h.m195969j(icon, null, null, 3, null);
        boolean z14 = !tripsButtonFields.getDisabled();
        C24464v c24464v = C24464v.f87091a;
        TripsButton.ButtonAction buttonAction = tripsButton.getButtonAction();
        AbstractC24458p abstractC24458pM72279a = c24464v.m72279a(buttonAction != null ? buttonAction.getTripsActionOrActionContainerAction() : null);
        TripsButtonFields.Accessibility accessibility = tripsButtonFields.getAccessibility();
        return new TripsButtonVM(primary, enumC39098o0M116773b, c62959dM195969j, z14, abstractC24458pM72279a, enumC39087l0M116774c, accessibility != null ? accessibility.getLabel() : null);
    }

    @NotNull
    /* renamed from: b */
    public static final EnumC39098o0 m116773b(@NotNull zs3 zs3Var) {
        Intrinsics.checkNotNullParameter(zs3Var, "<this>");
        int i14 = a.f151595a[zs3Var.ordinal()];
        if (i14 == 1) {
            return EnumC39098o0.f151596d;
        }
        if (i14 == 2) {
            return EnumC39098o0.f151597e;
        }
        if (i14 == 3) {
            return EnumC39098o0.f151598f;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    /* renamed from: c */
    public static final EnumC39087l0 m116774c(@NotNull TripsButton tripsButton) {
        Intrinsics.checkNotNullParameter(tripsButton, "<this>");
        String str = tripsButton.get__typename();
        int iHashCode = str.hashCode();
        if (iHashCode != -1436260954) {
            if (iHashCode != -163594472) {
                if (iHashCode == 1569555090 && str.equals("TripsTertiaryButton")) {
                    return EnumC39087l0.f151567f;
                }
            } else if (str.equals("TripsSecondaryButton")) {
                return EnumC39087l0.f151566e;
            }
        } else if (str.equals("TripsPrimaryButton")) {
            return EnumC39087l0.f151565d;
        }
        return EnumC39087l0.f151568g;
    }
}
