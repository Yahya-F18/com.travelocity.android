package ht2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import ke.Mark;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import p40.TripsAttachSavingsSheetQuery;
import p415lq.UIGraphicFragment;
import qr1.C62963h;
import r40.EGDSSheet;
import r40.TripsUIAttachSavingsMessages;
import r40.TripsUIAttachSavingsScalableSheetContent;
import r40.TripsUIAttachSavingsSheetContent;
import t50.TripsUIButton;
import za2.C86982b;

/* compiled from: TripSavingsBottomSheetData.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004*\u00020\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0015\u0010\b\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\u0003\u001a\u0015\u0010\t\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\u0003\u001a\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n*\u00020\u0000H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0015\u0010\u000e\u001a\u0004\u0018\u00010\r*\u00020\u0000H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0015\u0010\u0010\u001a\u0004\u0018\u00010\r*\u00020\u0000H\u0000¢\u0006\u0004\b\u0010\u0010\u000f\u001a\u0015\u0010\u0011\u001a\u0004\u0018\u00010\r*\u00020\u0000H\u0000¢\u0006\u0004\b\u0011\u0010\u000f\u001a\u0015\u0010\u0013\u001a\u00020\u0012*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0015*\u00020\nH\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u0018*\u00020\nH\u0000¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lp40/b$c;", "", PhoneLaunchActivity.TAG, "(Lp40/b$c;)Ljava/lang/String;", "", "Lr40/d;", "i", "(Lp40/b$c;)Ljava/util/List;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Llq/fi;", "e", "(Lp40/b$c;)Llq/fi;", "Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lp40/b$c;)Lke/l;", "j", "d", "", "k", "(Lp40/b$c;)Z", "", "h", "(Llq/fi;Landroidx/compose/runtime/a;I)Ljava/lang/Integer;", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "g", "(Llq/fi;)Lcom/bex/graphqlmodels/egds/fragment/Icon;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ht2.a0 */
/* loaded from: classes2.dex */
public final class C32981a0 {
    /* renamed from: a */
    public static final String m97831a(@NotNull TripsAttachSavingsSheetQuery.Data data) {
        TripsAttachSavingsSheetQuery.OnTripsUIAttachSavingsSheet onTripsUIAttachSavingsSheet;
        TripsAttachSavingsSheetQuery.Content content;
        TripsUIAttachSavingsSheetContent tripsUIAttachSavingsSheetContent;
        TripsUIAttachSavingsSheetContent.Button button;
        TripsUIAttachSavingsSheetContent.Link link;
        UiLinkAction uiLinkAction;
        UiLinkAction.Resource resource;
        Uri uri;
        Intrinsics.checkNotNullParameter(data, "<this>");
        TripsAttachSavingsSheetQuery.TripsAttachSavings tripsAttachSavings = data.getTripsAttachSavings();
        if (tripsAttachSavings == null || (onTripsUIAttachSavingsSheet = tripsAttachSavings.getOnTripsUIAttachSavingsSheet()) == null || (content = onTripsUIAttachSavingsSheet.getContent()) == null || (tripsUIAttachSavingsSheetContent = content.getTripsUIAttachSavingsSheetContent()) == null || (button = tripsUIAttachSavingsSheetContent.getButton()) == null || (link = button.getLink()) == null || (uiLinkAction = link.getUiLinkAction()) == null || (resource = uiLinkAction.getResource()) == null || (uri = resource.getUri()) == null) {
            return null;
        }
        return uri.getValue();
    }

    /* renamed from: b */
    public static final String m97832b(@NotNull TripsAttachSavingsSheetQuery.Data data) {
        TripsAttachSavingsSheetQuery.OnTripsUIAttachSavingsSheet onTripsUIAttachSavingsSheet;
        TripsAttachSavingsSheetQuery.Content content;
        TripsUIAttachSavingsSheetContent tripsUIAttachSavingsSheetContent;
        TripsUIAttachSavingsSheetContent.Button button;
        TripsUIAttachSavingsSheetContent.Button1 button2;
        TripsUIButton tripsUIButton;
        Intrinsics.checkNotNullParameter(data, "<this>");
        TripsAttachSavingsSheetQuery.TripsAttachSavings tripsAttachSavings = data.getTripsAttachSavings();
        if (tripsAttachSavings == null || (onTripsUIAttachSavingsSheet = tripsAttachSavings.getOnTripsUIAttachSavingsSheet()) == null || (content = onTripsUIAttachSavingsSheet.getContent()) == null || (tripsUIAttachSavingsSheetContent = content.getTripsUIAttachSavingsSheetContent()) == null || (button = tripsUIAttachSavingsSheetContent.getButton()) == null || (button2 = button.getButton()) == null || (tripsUIButton = button2.getTripsUIButton()) == null) {
            return null;
        }
        return tripsUIButton.getPrimary();
    }

    /* renamed from: c */
    public static final ClientSideAnalytics m97833c(@NotNull TripsAttachSavingsSheetQuery.Data data) {
        TripsAttachSavingsSheetQuery.OnTripsUIAttachSavingsSheet onTripsUIAttachSavingsSheet;
        TripsAttachSavingsSheetQuery.Sheet sheet;
        EGDSSheet eGDSSheet;
        EGDSSheet.CloseAnalytics closeAnalytics;
        Intrinsics.checkNotNullParameter(data, "<this>");
        TripsAttachSavingsSheetQuery.TripsAttachSavings tripsAttachSavings = data.getTripsAttachSavings();
        if (tripsAttachSavings == null || (onTripsUIAttachSavingsSheet = tripsAttachSavings.getOnTripsUIAttachSavingsSheet()) == null || (sheet = onTripsUIAttachSavingsSheet.getSheet()) == null || (eGDSSheet = sheet.getEGDSSheet()) == null || (closeAnalytics = eGDSSheet.getCloseAnalytics()) == null) {
            return null;
        }
        return closeAnalytics.getClientSideAnalytics();
    }

    /* renamed from: d */
    public static final ClientSideAnalytics m97834d(@NotNull TripsAttachSavingsSheetQuery.Data data) {
        TripsAttachSavingsSheetQuery.OnTripsUIAttachSavingsSheet onTripsUIAttachSavingsSheet;
        TripsAttachSavingsSheetQuery.Content content;
        TripsUIAttachSavingsSheetContent tripsUIAttachSavingsSheetContent;
        TripsUIAttachSavingsSheetContent.Button button;
        TripsUIAttachSavingsSheetContent.Link link;
        UiLinkAction uiLinkAction;
        UiLinkAction.Analytics analytics;
        Intrinsics.checkNotNullParameter(data, "<this>");
        TripsAttachSavingsSheetQuery.TripsAttachSavings tripsAttachSavings = data.getTripsAttachSavings();
        if (tripsAttachSavings == null || (onTripsUIAttachSavingsSheet = tripsAttachSavings.getOnTripsUIAttachSavingsSheet()) == null || (content = onTripsUIAttachSavingsSheet.getContent()) == null || (tripsUIAttachSavingsSheetContent = content.getTripsUIAttachSavingsSheetContent()) == null || (button = tripsUIAttachSavingsSheetContent.getButton()) == null || (link = button.getLink()) == null || (uiLinkAction = link.getUiLinkAction()) == null || (analytics = uiLinkAction.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideAnalytics();
    }

    /* renamed from: e */
    public static final UIGraphicFragment m97835e(@NotNull TripsAttachSavingsSheetQuery.Data data) {
        TripsAttachSavingsSheetQuery.OnTripsUIAttachSavingsSheet onTripsUIAttachSavingsSheet;
        TripsAttachSavingsSheetQuery.Content content;
        TripsUIAttachSavingsSheetContent tripsUIAttachSavingsSheetContent;
        TripsUIAttachSavingsSheetContent.Graphic graphic;
        Intrinsics.checkNotNullParameter(data, "<this>");
        TripsAttachSavingsSheetQuery.TripsAttachSavings tripsAttachSavings = data.getTripsAttachSavings();
        if (tripsAttachSavings == null || (onTripsUIAttachSavingsSheet = tripsAttachSavings.getOnTripsUIAttachSavingsSheet()) == null || (content = onTripsUIAttachSavingsSheet.getContent()) == null || (tripsUIAttachSavingsSheetContent = content.getTripsUIAttachSavingsSheetContent()) == null || (graphic = tripsUIAttachSavingsSheetContent.getGraphic()) == null) {
            return null;
        }
        return graphic.getUIGraphicFragment();
    }

    /* renamed from: f */
    public static final String m97836f(@NotNull TripsAttachSavingsSheetQuery.Data data) {
        TripsAttachSavingsSheetQuery.OnTripsUIAttachSavingsSheet onTripsUIAttachSavingsSheet;
        TripsAttachSavingsSheetQuery.Content content;
        TripsUIAttachSavingsSheetContent tripsUIAttachSavingsSheetContent;
        Intrinsics.checkNotNullParameter(data, "<this>");
        TripsAttachSavingsSheetQuery.TripsAttachSavings tripsAttachSavings = data.getTripsAttachSavings();
        if (tripsAttachSavings == null || (onTripsUIAttachSavingsSheet = tripsAttachSavings.getOnTripsUIAttachSavingsSheet()) == null || (content = onTripsUIAttachSavingsSheet.getContent()) == null || (tripsUIAttachSavingsSheetContent = content.getTripsUIAttachSavingsSheetContent()) == null) {
            return null;
        }
        return tripsUIAttachSavingsSheetContent.getHeading();
    }

    /* renamed from: g */
    public static final Icon m97837g(@NotNull UIGraphicFragment uIGraphicFragment) {
        Intrinsics.checkNotNullParameter(uIGraphicFragment, "<this>");
        UIGraphicFragment.OnIcon onIcon = uIGraphicFragment.getOnIcon();
        if (onIcon != null) {
            return onIcon.getIcon();
        }
        return null;
    }

    /* renamed from: h */
    public static final Integer m97838h(@NotNull UIGraphicFragment uIGraphicFragment, InterfaceC3048a interfaceC3048a, int i14) {
        Mark mark;
        Intrinsics.checkNotNullParameter(uIGraphicFragment, "<this>");
        interfaceC3048a.mo12271u(-1094682329);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1094682329, i14, -1, "com.eg.shareduicomponents.trips.bottomsheet.getLocalResId (TripSavingsBottomSheetData.kt:55)");
        }
        UIGraphicFragment.OnMark onMark = uIGraphicFragment.getOnMark();
        String token = (onMark == null || (mark = onMark.getMark()) == null) ? null : mark.getToken();
        Integer numM195972m = token != null ? C62963h.m195972m(token, null, interfaceC3048a, 0, 1) : null;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return numM195972m;
    }

    /* renamed from: i */
    public static final List<TripsUIAttachSavingsMessages> m97839i(@NotNull TripsAttachSavingsSheetQuery.Data data) {
        TripsAttachSavingsSheetQuery.OnTripsUIAttachSavingsSheet onTripsUIAttachSavingsSheet;
        TripsAttachSavingsSheetQuery.Content content;
        TripsUIAttachSavingsSheetContent tripsUIAttachSavingsSheetContent;
        List<TripsUIAttachSavingsSheetContent.Message> listM198138e;
        Intrinsics.checkNotNullParameter(data, "<this>");
        TripsAttachSavingsSheetQuery.TripsAttachSavings tripsAttachSavings = data.getTripsAttachSavings();
        if (tripsAttachSavings == null || (onTripsUIAttachSavingsSheet = tripsAttachSavings.getOnTripsUIAttachSavingsSheet()) == null || (content = onTripsUIAttachSavingsSheet.getContent()) == null || (tripsUIAttachSavingsSheetContent = content.getTripsUIAttachSavingsSheetContent()) == null || (listM198138e = tripsUIAttachSavingsSheetContent.m198138e()) == null) {
            return null;
        }
        List<TripsUIAttachSavingsSheetContent.Message> list = listM198138e;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((TripsUIAttachSavingsSheetContent.Message) it.next()).getTripsUIAttachSavingsMessages());
        }
        return arrayList;
    }

    /* renamed from: j */
    public static final ClientSideAnalytics m97840j(@NotNull TripsAttachSavingsSheetQuery.Data data) {
        TripsAttachSavingsSheetQuery.OnTripsUIAttachSavingsSheet onTripsUIAttachSavingsSheet;
        TripsAttachSavingsSheetQuery.ImpressionAnalytics impressionAnalytics;
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics;
        Intrinsics.checkNotNullParameter(data, "<this>");
        TripsAttachSavingsSheetQuery.TripsAttachSavings tripsAttachSavings = data.getTripsAttachSavings();
        if (tripsAttachSavings == null || (onTripsUIAttachSavingsSheet = tripsAttachSavings.getOnTripsUIAttachSavingsSheet()) == null || (impressionAnalytics = onTripsUIAttachSavingsSheet.getImpressionAnalytics()) == null || (clientSideImpressionEventAnalytics = impressionAnalytics.getClientSideImpressionEventAnalytics()) == null) {
            return null;
        }
        return C86982b.m272981b(clientSideImpressionEventAnalytics, vr0.f205001h);
    }

    /* renamed from: k */
    public static final boolean m97841k(TripsAttachSavingsSheetQuery.Data data) {
        TripsAttachSavingsSheetQuery.TripsAttachSavings tripsAttachSavings;
        TripsAttachSavingsSheetQuery.OnTripsUIAttachSavingsSheet onTripsUIAttachSavingsSheet;
        TripsAttachSavingsSheetQuery.SheetContent sheetContent;
        TripsUIAttachSavingsScalableSheetContent tripsUIAttachSavingsScalableSheetContent;
        List<TripsUIAttachSavingsScalableSheetContent.Section> listM198109b;
        return (data == null || (tripsAttachSavings = data.getTripsAttachSavings()) == null || (onTripsUIAttachSavingsSheet = tripsAttachSavings.getOnTripsUIAttachSavingsSheet()) == null || (sheetContent = onTripsUIAttachSavingsSheet.getSheetContent()) == null || (tripsUIAttachSavingsScalableSheetContent = sheetContent.getTripsUIAttachSavingsScalableSheetContent()) == null || (listM198109b = tripsUIAttachSavingsScalableSheetContent.m198109b()) == null || !(listM198109b.isEmpty() ^ true)) ? false : true;
    }
}
