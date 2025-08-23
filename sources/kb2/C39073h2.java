package kb2;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import eb2.C24464v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nd3.EGDSToolBarNavigationItem;
import nd3.EnumC54971t;
import org.jetbrains.annotations.NotNull;
import qr1.C62959d;
import qr1.C62963h;
import s30.TripsActionOrActionContainerAction;
import s30.TripsButton;
import s30.TripsButtonFields;
import s30.TripsToolbar;
import s30.TripsToolbarActions;

/* compiled from: TripsToolbarVM.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0006\u001a\u00020\u0005*\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0015\u0010\n\u001a\u00020\t*\u0004\u0018\u00010\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0015\u0010\r\u001a\u00020\f*\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Ls30/io;", "Lkb2/g2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ls30/io;)Lkb2/g2;", "Ls30/d3;", "Lnd3/u;", "b", "(Ls30/d3;)Lnd3/u;", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "Lnd3/t;", "d", "(Lcom/bex/graphqlmodels/egds/fragment/Icon;)Lnd3/t;", "Lkb2/f2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ls30/d3;)Lkb2/f2;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kb2.h2 */
/* loaded from: classes19.dex */
public final class C39073h2 {
    @NotNull
    /* renamed from: a */
    public static final TripsToolbarVM m116685a(@NotNull TripsToolbar tripsToolbar) {
        List listM123527n;
        Intrinsics.checkNotNullParameter(tripsToolbar, "<this>");
        EGDSToolBarNavigationItem eGDSToolBarNavigationItemM116686b = m116686b(tripsToolbar.getActions().getTripsToolbarActions().getPrimary().getTripsButton());
        List<TripsToolbarActions.Secondary> listM211621b = tripsToolbar.getActions().getTripsToolbarActions().m211621b();
        if (listM211621b != null) {
            List<TripsToolbarActions.Secondary> list = listM211621b;
            listM123527n = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                listM123527n.add(m116687c(((TripsToolbarActions.Secondary) it.next()).getTripsButton()));
            }
        } else {
            listM123527n = C41063f.m123527n();
        }
        return new TripsToolbarVM(null, eGDSToolBarNavigationItemM116686b, listM123527n, m116687c(tripsToolbar.getActions().getTripsToolbarActions().getPrimary().getTripsButton()), 1, null);
    }

    @NotNull
    /* renamed from: b */
    public static final EGDSToolBarNavigationItem m116686b(TripsButton tripsButton) {
        TripsButtonFields tripsButtonFields;
        TripsButtonFields.Icon icon;
        Icon icon2;
        TripsButtonFields tripsButtonFields2;
        TripsButtonFields.Icon icon3;
        String description = null;
        EnumC54971t enumC54971tM116688d = m116688d((tripsButton == null || (tripsButtonFields2 = tripsButton.getTripsButtonFields()) == null || (icon3 = tripsButtonFields2.getIcon()) == null) ? null : icon3.getIcon());
        if (tripsButton != null && (tripsButtonFields = tripsButton.getTripsButtonFields()) != null && (icon = tripsButtonFields.getIcon()) != null && (icon2 = icon.getIcon()) != null) {
            description = icon2.getDescription();
        }
        if (description == null) {
            description = "";
        }
        return new EGDSToolBarNavigationItem(enumC54971tM116688d, null, false, description, null, 22, null);
    }

    @NotNull
    /* renamed from: c */
    public static final TripsToolbarActionItem m116687c(TripsButton tripsButton) {
        TripsButton.ButtonAction buttonAction;
        TripsButtonFields tripsButtonFields;
        TripsButtonFields.Icon icon;
        Icon icon2;
        TripsButtonFields tripsButtonFields2;
        TripsButtonFields tripsButtonFields3;
        TripsButtonFields.Icon icon3;
        Icon icon4;
        TripsActionOrActionContainerAction tripsActionOrActionContainerAction = null;
        C62959d c62959dM195969j = (tripsButton == null || (tripsButtonFields3 = tripsButton.getTripsButtonFields()) == null || (icon3 = tripsButtonFields3.getIcon()) == null || (icon4 = icon3.getIcon()) == null) ? null : C62963h.m195969j(icon4, null, null, 3, null);
        String primary = (tripsButton == null || (tripsButtonFields2 = tripsButton.getTripsButtonFields()) == null) ? null : tripsButtonFields2.getPrimary();
        String description = (tripsButton == null || (tripsButtonFields = tripsButton.getTripsButtonFields()) == null || (icon = tripsButtonFields.getIcon()) == null || (icon2 = icon.getIcon()) == null) ? null : icon2.getDescription();
        if (description == null) {
            description = "";
        }
        C24464v c24464v = C24464v.f87091a;
        if (tripsButton != null && (buttonAction = tripsButton.getButtonAction()) != null) {
            tripsActionOrActionContainerAction = buttonAction.getTripsActionOrActionContainerAction();
        }
        return new TripsToolbarActionItem(primary, c62959dM195969j, description, c24464v.m72279a(tripsActionOrActionContainerAction));
    }

    @NotNull
    /* renamed from: d */
    public static final EnumC54971t m116688d(Icon icon) {
        String id4 = icon != null ? icon.getId() : null;
        return Intrinsics.m123810e(id4, "arrow_back") ? EnumC54971t.f217475e : Intrinsics.m123810e(id4, "close") ? EnumC54971t.f217476f : EnumC54971t.f217475e;
    }
}
