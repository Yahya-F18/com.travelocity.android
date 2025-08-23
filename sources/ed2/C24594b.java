package ed2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ed2.AbstractC24599g;
import ge.EgdsStandardBadge;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingCardMediaSection;
import qr1.C62963h;
import s72.C68039o;
import vb3.EnumC77608b;
import wc3.AbstractC79166b;

/* compiled from: LodgingBadgeData.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0001*\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\t\u001a\u0004\u0018\u00010\b*\u00020\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0017\u0010\f\u001a\u0004\u0018\u00010\u000b*\u0004\u0018\u00010\bH\u0001¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Loy/x4$e;", "Led2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Loy/x4$e;)Led2/a;", "Loy/x4$i;", "d", "(Loy/x4$i;)Led2/a;", "Lge/r7$a;", "Led2/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lge/r7$a;)Led2/g;", "Lwc3/b;", "b", "(Led2/g;Landroidx/compose/runtime/a;I)Lwc3/b;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ed2.b */
/* loaded from: classes19.dex */
public final class C24594b {
    /* renamed from: a */
    public static final AbstractC24599g m72663a(@NotNull EgdsStandardBadge.Graphic graphic) {
        EgdsStandardBadge.OnIcon onIcon;
        Intrinsics.checkNotNullParameter(graphic, "<this>");
        if (graphic.getOnMark() != null) {
            EgdsStandardBadge.OnMark onMark = graphic.getOnMark();
            if (onMark != null) {
                return new AbstractC24599g.b(onMark.getMark().getToken(), onMark.getMark().getDescription(), null);
            }
            return null;
        }
        if (graphic.getOnIcon() == null || (onIcon = graphic.getOnIcon()) == null) {
            return null;
        }
        return new AbstractC24599g.a(C62963h.m195969j(onIcon.getIcon(), null, null, 3, null));
    }

    /* renamed from: b */
    public static final AbstractC79166b m72664b(AbstractC24599g abstractC24599g, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-619457757);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-619457757, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.badge.toGraphic (LodgingBadgeData.kt:79)");
        }
        if (abstractC24599g instanceof AbstractC24599g.a) {
            interfaceC3048a.mo12271u(38609377);
            AbstractC24599g.a aVar = (AbstractC24599g.a) abstractC24599g;
            Integer numM195972m = C62963h.m195972m(aVar.getData().getToken(), null, interfaceC3048a, 0, 1);
            bVar = numM195972m != null ? new AbstractC79166b.a(numM195972m.intValue(), null, aVar.getData().getContentDescription(), 2, null) : null;
            interfaceC3048a.mo12262r();
        } else if (abstractC24599g instanceof AbstractC24599g.b) {
            interfaceC3048a.mo12271u(38850898);
            AbstractC24599g.b bVar = (AbstractC24599g.b) abstractC24599g;
            Integer numM195972m2 = C62963h.m195972m(bVar.getToken(), null, interfaceC3048a, 0, 1);
            bVar = numM195972m2 != null ? new AbstractC79166b.b(numM195972m2.intValue(), bVar.getDescription()) : null;
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(39047468);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return bVar;
    }

    @NotNull
    /* renamed from: c */
    public static final LodgingBadgeData m72665c(@NotNull LodgingCardMediaSection.PrimaryBadge primaryBadge) {
        Intrinsics.checkNotNullParameter(primaryBadge, "<this>");
        EgdsStandardBadge.Graphic graphic = primaryBadge.getEgdsStandardBadge().getGraphic();
        return new LodgingBadgeData(primaryBadge.getEgdsStandardBadge().getAccessibility(), primaryBadge.getEgdsStandardBadge().getText(), C68039o.m213522b(primaryBadge.getEgdsStandardBadge().getTheme(), C68039o.m213521a(primaryBadge.getEgdsStandardBadge().getSize(), EnumC77608b.f316456j)), graphic != null ? m72663a(graphic) : null, primaryBadge.getEgdsStandardBadge().getTheme(), null, 32, null);
    }

    @NotNull
    /* renamed from: d */
    public static final LodgingBadgeData m72666d(@NotNull LodgingCardMediaSection.SecondaryBadge secondaryBadge) {
        Intrinsics.checkNotNullParameter(secondaryBadge, "<this>");
        EgdsStandardBadge.Graphic graphic = secondaryBadge.getEgdsStandardBadge().getGraphic();
        return new LodgingBadgeData(secondaryBadge.getEgdsStandardBadge().getAccessibility(), secondaryBadge.getEgdsStandardBadge().getText(), C68039o.m213522b(secondaryBadge.getEgdsStandardBadge().getTheme(), C68039o.m213521a(secondaryBadge.getEgdsStandardBadge().getSize(), EnumC77608b.f316456j)), graphic != null ? m72663a(graphic) : null, secondaryBadge.getEgdsStandardBadge().getTheme(), null, 32, null);
    }
}
