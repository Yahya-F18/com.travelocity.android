package kb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import eb2.AbstractC24458p;
import eb2.C24460r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.Image;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.kt3;
import org.jetbrains.annotations.NotNull;
import s30.ClientSideImpressionAnalytics;
import s30.TripsActionOrActionContainerAction;
import s30.TripsCardIcon;
import s30.TripsImageSlimCard;
import za2.C86984d;

/* compiled from: TripsImageSlimCardVM.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lmd0/kt3;", "Lkb2/p0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/kt3;)Lkb2/p0;", "Ls30/pc;", "Lkb2/a1;", "b", "(Ls30/pc;)Lkb2/a1;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kb2.b1 */
/* loaded from: classes19.dex */
public final class C39048b1 {

    /* compiled from: TripsImageSlimCardVM.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kb2.b1$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f151430a;

        static {
            int[] iArr = new int[kt3.values().length];
            try {
                iArr[kt3.f194559g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[kt3.f194560h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[kt3.f194561i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f151430a = iArr;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final EnumC39101p0 m116606a(@NotNull kt3 kt3Var) {
        Intrinsics.checkNotNullParameter(kt3Var, "<this>");
        int i14 = a.f151430a[kt3Var.ordinal()];
        if (i14 == 1) {
            return EnumC39101p0.f151624d;
        }
        if (i14 == 2) {
            return EnumC39101p0.f151625e;
        }
        if (i14 == 3) {
            return EnumC39101p0.f151626f;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: b */
    public static final TripsImageSlimCardVM m116607b(@NotNull TripsImageSlimCard tripsImageSlimCard) {
        List<String> listM212052i;
        ArrayList arrayList;
        ClientSideImpressionAnalytics clientSideImpressionAnalytics;
        TripsCardIcon tripsCardIcon;
        Image image;
        TripsActionOrActionContainerAction tripsActionOrActionContainerAction;
        TripsActionOrActionContainerAction tripsActionOrActionContainerAction2;
        Intrinsics.checkNotNullParameter(tripsImageSlimCard, "<this>");
        String primary = tripsImageSlimCard.getPrimary();
        za2.ClientSideImpressionAnalytics clientSideImpressionAnalyticsM272987a = null;
        if (primary == null || (listM212052i = tripsImageSlimCard.m212052i()) == null) {
            return null;
        }
        C24460r c24460r = C24460r.f87075a;
        TripsImageSlimCard.PrimaryAction primaryAction = tripsImageSlimCard.getPrimaryAction();
        AbstractC24458p abstractC24458pM72254a = c24460r.m72254a((primaryAction == null || (tripsActionOrActionContainerAction2 = primaryAction.getTripsActionOrActionContainerAction()) == null) ? null : tripsActionOrActionContainerAction2.getTripsAction());
        TripsImageSlimCard.SecondaryAction secondaryAction = tripsImageSlimCard.getSecondaryAction();
        AbstractC24458p abstractC24458pM72254a2 = c24460r.m72254a((secondaryAction == null || (tripsActionOrActionContainerAction = secondaryAction.getTripsActionOrActionContainerAction()) == null) ? null : tripsActionOrActionContainerAction.getTripsAction());
        List<TripsImageSlimCard.BadgeList> listM212044a = tripsImageSlimCard.m212044a();
        if (listM212044a != null) {
            List<TripsImageSlimCard.BadgeList> list = listM212044a;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(C39083k0.m116722a(((TripsImageSlimCard.BadgeList) it.next()).getTripsEgdsBadge()));
            }
        } else {
            arrayList = null;
        }
        TripsImageSlimCard.Thumbnail thumbnail = tripsImageSlimCard.getThumbnail();
        TripsImageVM tripsImageVMM116625a = (thumbnail == null || (image = thumbnail.getImage()) == null) ? null : C39056d1.m116625a(image);
        kt3 state = tripsImageSlimCard.getState();
        EnumC39101p0 enumC39101p0M116606a = state != null ? m116606a(state) : null;
        TripsImageSlimCard.CardIcon cardIcon = tripsImageSlimCard.getCardIcon();
        TripsIconVM tripsIconVMM116888a = (cardIcon == null || (tripsCardIcon = cardIcon.getTripsCardIcon()) == null) ? null : C39125x0.m116888a(tripsCardIcon);
        TripsImageSlimCard.ImpressionTracking impressionTracking = tripsImageSlimCard.getImpressionTracking();
        if (impressionTracking != null && (clientSideImpressionAnalytics = impressionTracking.getClientSideImpressionAnalytics()) != null) {
            clientSideImpressionAnalyticsM272987a = C86984d.m272987a(clientSideImpressionAnalytics);
        }
        return new TripsImageSlimCardVM(primary, listM212052i, abstractC24458pM72254a, abstractC24458pM72254a2, arrayList, tripsImageVMM116625a, enumC39101p0M116606a, tripsIconVMM116888a, null, clientSideImpressionAnalyticsM272987a, 256, null);
    }
}
