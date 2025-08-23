package ig2;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.pricesummary.PriceSummaryActionPatternObject;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p497oy.RatePlanMessages;
import sy.LodgingCategorizedUnit;
import sy.LodgingDialogTriggerMessage;
import sy.LodgingOfferOption;
import sy.LodgingReviewSection;
import sy.Offer;
import sy.OfferNotifications;
import sy.PropertyInfoItem;
import sy.PropertyUnit;
import sy.PropertyUnitDetailsDialog;
import sy.RatePlan;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import w12.EnumC78671a;

/* compiled from: RatePlanViewModel.kt */
@Metadata(m122959d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b5\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0013*\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u0004\u0018\u00010\u001f*\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b&\u0010'J\u0011\u0010)\u001a\u0004\u0018\u00010(H\u0000¢\u0006\u0004\b)\u0010*J\u0015\u0010,\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\"¢\u0006\u0004\b,\u0010-J\u001f\u00102\u001a\u0002012\u0006\u0010.\u001a\u00020\u00112\b\b\u0002\u00100\u001a\u00020/¢\u0006\u0004\b2\u00103J\u0015\u00105\u001a\u0002012\u0006\u00104\u001a\u00020\u0011¢\u0006\u0004\b5\u00106J\u0015\u00108\u001a\u0002012\u0006\u00107\u001a\u00020\u0011¢\u0006\u0004\b8\u00106J\r\u00109\u001a\u00020/¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020/¢\u0006\u0004\b;\u0010:J\r\u0010<\u001a\u00020/¢\u0006\u0004\b<\u0010:J\r\u0010=\u001a\u00020/¢\u0006\u0004\b=\u0010:J\u0015\u0010@\u001a\u00020/2\u0006\u0010?\u001a\u00020>¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u00020/¢\u0006\u0004\bB\u0010:J\u000f\u0010D\u001a\u0004\u0018\u00010C¢\u0006\u0004\bD\u0010EJ\r\u0010F\u001a\u00020/¢\u0006\u0004\bF\u0010:J\u0015\u0010G\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0013¢\u0006\u0004\bG\u0010HJ\u0015\u0010J\u001a\n\u0012\u0004\u0012\u00020I\u0018\u00010\u0013¢\u0006\u0004\bJ\u0010HR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bK\u0010MR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bD\u0010N\u001a\u0004\bO\u0010PR+\u0010W\u001a\u00020\u00112\u0006\u0010Q\u001a\u00020\u00118F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u00106R+\u0010Z\u001a\u00020\u00112\u0006\u0010Q\u001a\u00020\u00118F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010S\u001a\u0004\bX\u0010U\"\u0004\bY\u00106R+\u0010^\u001a\u00020\u00112\u0006\u0010Q\u001a\u00020\u00118F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b[\u0010S\u001a\u0004\b\\\u0010U\"\u0004\b]\u00106R/\u0010c\u001a\u0004\u0018\u00010\b2\b\u0010Q\u001a\u0004\u0018\u00010\b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b_\u0010S\u001a\u0004\b`\u0010\n\"\u0004\ba\u0010bR/\u0010g\u001a\u0004\u0018\u00010\u000b2\b\u0010Q\u001a\u0004\u0018\u00010\u000b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bT\u0010S\u001a\u0004\bd\u0010\r\"\u0004\be\u0010fR+\u0010l\u001a\u00020/2\u0006\u0010Q\u001a\u00020/8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bh\u0010S\u001a\u0004\bi\u0010:\"\u0004\bj\u0010kR*\u0010q\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\b_\u0010H\"\u0004\bo\u0010pR$\u0010w\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR*\u0010z\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010n\u001a\u0004\bx\u0010H\"\u0004\by\u0010pR*\u0010~\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b{\u0010n\u001a\u0004\b|\u0010H\"\u0004\b}\u0010pR)\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u007f8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b,\u0010\u0080\u0001\u001a\u0005\b[\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001d\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0085\u00018\u0006¢\u0006\u000e\n\u0005\bd\u0010\u0086\u0001\u001a\u0005\bh\u0010\u0087\u0001R\u001d\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0085\u00018\u0006¢\u0006\u000e\n\u0005\bi\u0010\u0086\u0001\u001a\u0005\bm\u0010\u0087\u0001R\u0019\u0010\u008b\u0001\u001a\t\u0012\u0005\u0012\u00030\u008a\u00010\u00138F¢\u0006\u0006\u001a\u0004\b{\u0010HR\u0012\u0010\u008c\u0001\u001a\u00020/8F¢\u0006\u0006\u001a\u0004\bR\u0010:¨\u0006\u008d\u0001"}, m122960d2 = {"Lig2/j7;", "", "Lsy/i4;", "data", "Ltz2/v;", "absTracking", "<init>", "(Lsy/i4;Ltz2/v;)V", "Lsy/mp;", "x", "()Lsy/mp;", "Lsy/mp$q;", Defaults.ABLY_VERSION_PARAM, "()Lsy/mp$q;", "", "d", "()Ljava/lang/String;", "", "selectedPrimarySelection", "", "Lsy/b7;", "s", "(I)Ljava/util/List;", "selectedSecondarySelection", "A", "(II)Ljava/util/List;", "Lsy/rr$e;", "Lsy/i4$c;", "T", "(Lsy/rr$e;)Ljava/util/List;", "Lsy/rr$g;", "Lsy/fl$b;", "U", "(Lsy/rr$g;)Lsy/fl$b;", "Lsy/qt;", "r", "()Lsy/qt;", "Lsy/ca;", "q", "()Lsy/ca;", "Lsy/hc;", "w", "()Lsy/hc;", "ratePlan", "m", "(Lsy/qt;)I", "primaryIndex", "", "tracking", "", "F", "(IZ)V", "secondaryIndex", "K", "(I)V", "tertiaryIndex", "M", "Q", "()Z", "R", "S", "O", "Ltz2/o;", "experimentProvider", "P", "(Ltz2/o;)Z", "D", "Lke/l;", "b", "()Lke/l;", "C", "k", "()Ljava/util/List;", "Lsy/rr$k;", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsy/i4;", "()Lsy/i4;", "Ltz2/v;", "getAbsTracking", "()Ltz2/v;", "<set-?>", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ln0/i1;", "g", "()I", "H", "primarySelected", "t", "L", "secondarySelected", "e", "B", "N", "tertiarySelected", PhoneLaunchActivity.TAG, "p", "J", "(Lsy/mp;)V", "roomOfferSelected", "n", "I", "(Lsy/mp$q;)V", "ratePlanSelected", "h", "o", "setRoomOfferNotInterested", "(Z)V", "roomOfferNotInterested", "i", "Ljava/util/List;", "setPrimaryOptions", "(Ljava/util/List;)V", "primaryOptions", "Lsy/b7;", "u", "()Lsy/b7;", "setSelectedPrimaryOption", "(Lsy/b7;)V", "selectedPrimaryOption", "y", "setSelectedSecondaryOptions", "selectedSecondaryOptions", "l", "z", "setSelectedTertiaryOptions", "selectedTertiaryOptions", "Lcom/eg/shareduicomponents/pricesummary/b;", "Lcom/eg/shareduicomponents/pricesummary/b;", "()Lcom/eg/shareduicomponents/pricesummary/b;", "E", "(Lcom/eg/shareduicomponents/pricesummary/b;)V", "priceSummaryActionPattern", "Lsy/t8;", "Lsy/t8;", "()Lsy/t8;", "prominentRoomScore", "prominentRoomScoreDetailsDialog", "Loy/qd;", "ratePlanMessages", "hasRatePlanMessages", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ig2.j7 */
/* loaded from: classes19.dex */
public final class C34337j7 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final LodgingCategorizedUnit data;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v absTracking;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 primarySelected;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 secondarySelected;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 tertiarySelected;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 roomOfferSelected;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 ratePlanSelected;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 roomOfferNotInterested;

    /* renamed from: i, reason: from kotlin metadata */
    public List<LodgingOfferOption> primaryOptions;

    /* renamed from: j, reason: from kotlin metadata */
    public LodgingOfferOption selectedPrimaryOption;

    /* renamed from: k, reason: from kotlin metadata */
    public List<LodgingOfferOption> selectedSecondaryOptions;

    /* renamed from: l, reason: from kotlin metadata */
    public List<LodgingOfferOption> selectedTertiaryOptions;

    /* renamed from: m, reason: from kotlin metadata */
    public PriceSummaryActionPatternObject priceSummaryActionPattern;

    /* renamed from: n, reason: from kotlin metadata */
    public final LodgingReviewSection prominentRoomScore;

    /* renamed from: o, reason: from kotlin metadata */
    public final LodgingReviewSection prominentRoomScoreDetailsDialog;

    /* JADX WARN: Removed duplicated region for block: B:44:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C34337j7(@org.jetbrains.annotations.NotNull sy.LodgingCategorizedUnit r5, @org.jetbrains.annotations.NotNull tz2.InterfaceC74590v r6) {
        /*
            r4 = this;
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "absTracking"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r4.<init>()
            r4.data = r5
            r4.absTracking = r6
            r6 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            r1 = 0
            r2 = 2
            n0.i1 r3 = kotlin.C53493s2.m167624k(r0, r1, r2, r1)
            r4.primarySelected = r3
            n0.i1 r3 = kotlin.C53493s2.m167624k(r0, r1, r2, r1)
            r4.secondarySelected = r3
            n0.i1 r0 = kotlin.C53493s2.m167624k(r0, r1, r2, r1)
            r4.tertiarySelected = r0
            sy.mp r0 = r4.m102229x()
            n0.i1 r0 = kotlin.C53493s2.m167624k(r0, r1, r2, r1)
            r4.roomOfferSelected = r0
            sy.mp$q r0 = r4.m102227v()
            n0.i1 r0 = kotlin.C53493s2.m167624k(r0, r1, r2, r1)
            r4.ratePlanSelected = r0
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            n0.i1 r0 = kotlin.C53493s2.m167624k(r0, r1, r2, r1)
            r4.roomOfferNotInterested = r0
            sy.i4$l r0 = r5.getLodgingReview()
            if (r0 == 0) goto L51
            sy.t8 r0 = r0.getLodgingReviewSection()
            goto L52
        L51:
            r0 = r1
        L52:
            r4.prominentRoomScore = r0
            sy.mp r0 = r4.m102221p()
            if (r0 == 0) goto L65
            sy.mp$p r0 = r0.getLodgingReview()
            if (r0 == 0) goto L65
            sy.t8 r0 = r0.getLodgingReviewSection()
            goto L66
        L65:
            r0 = r1
        L66:
            r4.prominentRoomScoreDetailsDialog = r0
            java.util.List r5 = r5.m220234l()
            if (r5 == 0) goto L97
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r5 = r5.iterator()
        L79:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L98
            java.lang.Object r2 = r5.next()
            sy.i4$q r2 = (sy.LodgingCategorizedUnit.PrimarySelection) r2
            sy.i4$p r2 = r2.getPrimarySelection()
            if (r2 == 0) goto L90
            sy.b7 r2 = r2.getLodgingOfferOption()
            goto L91
        L90:
            r2 = r1
        L91:
            if (r2 == 0) goto L79
            r0.add(r2)
            goto L79
        L97:
            r0 = r1
        L98:
            r4.primaryOptions = r0
            if (r0 == 0) goto Lc3
            java.util.Iterator r5 = r0.iterator()
            r0 = r6
        La1:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto Lbd
            java.lang.Object r2 = r5.next()
            sy.b7 r2 = (sy.LodgingOfferOption) r2
            boolean r3 = r2.getSelected()
            if (r3 == 0) goto Lba
            boolean r2 = r2.getEnabled()
            if (r2 == 0) goto Lba
            goto Lbe
        Lba:
            int r0 = r0 + 1
            goto La1
        Lbd:
            r0 = -1
        Lbe:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            goto Lc4
        Lc3:
            r5 = r1
        Lc4:
            if (r5 == 0) goto Ld4
            int r0 = r5.intValue()
            if (r0 <= 0) goto Lcd
            r1 = r5
        Lcd:
            if (r1 == 0) goto Ld4
            int r5 = r1.intValue()
            goto Ld5
        Ld4:
            r5 = r6
        Ld5:
            r4.m102191F(r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ig2.C34337j7.<init>(sy.i4, tz2.v):void");
    }

    /* renamed from: G */
    public static /* synthetic */ void m102185G(C34337j7 c34337j7, int i14, boolean z14, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            z14 = true;
        }
        c34337j7.m102191F(i14, z14);
    }

    /* renamed from: A */
    public final List<LodgingOfferOption> m102186A(int selectedPrimarySelection, int selectedSecondarySelection) {
        LodgingCategorizedUnit.PrimarySelection primarySelection;
        List<LodgingCategorizedUnit.SecondarySelection> listM220276c;
        LodgingCategorizedUnit.SecondarySelection secondarySelection;
        List<LodgingCategorizedUnit.TertiarySelection> listM220286b;
        List<LodgingCategorizedUnit.PrimarySelection> listM220234l = this.data.m220234l();
        if (listM220234l == null || (primarySelection = (LodgingCategorizedUnit.PrimarySelection) CollectionsKt.m123365x0(listM220234l, selectedPrimarySelection)) == null || (listM220276c = primarySelection.m220276c()) == null || (secondarySelection = (LodgingCategorizedUnit.SecondarySelection) CollectionsKt.m123365x0(listM220276c, selectedSecondarySelection)) == null || (listM220286b = secondarySelection.m220286b()) == null) {
            return null;
        }
        List<LodgingCategorizedUnit.TertiarySelection> list = listM220286b;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((LodgingCategorizedUnit.TertiarySelection) it.next()).getLodgingOfferOption());
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: B */
    public final int m102187B() {
        return ((Number) this.tertiarySelected.getValue()).intValue();
    }

    /* renamed from: C */
    public final boolean m102188C() {
        if (m102201Q() || m102203S() || !m102202R()) {
            return (m102201Q() || !m102203S() || m102202R()) ? false : true;
        }
        return true;
    }

    /* renamed from: D */
    public final boolean m102189D() {
        return this.data.getFooterButton() != null;
    }

    /* renamed from: E */
    public final void m102190E(PriceSummaryActionPatternObject priceSummaryActionPatternObject) {
        this.priceSummaryActionPattern = priceSummaryActionPatternObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00bb  */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m102191F(int r9, boolean r10) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ig2.C34337j7.m102191F(int, boolean):void");
    }

    /* renamed from: H */
    public final void m102192H(int i14) {
        this.primarySelected.setValue(Integer.valueOf(i14));
    }

    /* renamed from: I */
    public final void m102193I(PropertyUnit.RatePlan ratePlan) {
        this.ratePlanSelected.setValue(ratePlan);
    }

    /* renamed from: J */
    public final void m102194J(PropertyUnit propertyUnit) {
        this.roomOfferSelected.setValue(propertyUnit);
    }

    /* renamed from: K */
    public final void m102195K(int secondaryIndex) {
        Integer numValueOf;
        List<LodgingOfferOption> list = this.selectedSecondaryOptions;
        if (list == null || secondaryIndex >= list.size()) {
            return;
        }
        m102196L(secondaryIndex);
        List<LodgingOfferOption> listM102186A = m102186A(m102212g(), m102225t());
        this.selectedTertiaryOptions = listM102186A;
        int iIntValue = 0;
        if (listM102186A != null) {
            Iterator<LodgingOfferOption> it = listM102186A.iterator();
            int i14 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i14 = -1;
                    break;
                } else if (it.next().getEnabled()) {
                    break;
                } else {
                    i14++;
                }
            }
            numValueOf = Integer.valueOf(i14);
        } else {
            numValueOf = null;
        }
        if (numValueOf != null && numValueOf.intValue() >= 0) {
            iIntValue = numValueOf.intValue();
        }
        m102198N(iIntValue);
        m102193I(m102227v());
        LodgingOfferOption.ClientSideAnalytics clientSideAnalytics = list.get(secondaryIndex).getClientSideAnalytics();
        if (clientSideAnalytics != null) {
            InterfaceC74590v.a.m234672f(this.absTracking, clientSideAnalytics.getReferrerId(), clientSideAnalytics.getLinkName(), null, null, 12, null);
        }
    }

    /* renamed from: L */
    public final void m102196L(int i14) {
        this.secondarySelected.setValue(Integer.valueOf(i14));
    }

    /* renamed from: M */
    public final void m102197M(int tertiaryIndex) {
        LodgingOfferOption lodgingOfferOption;
        List<LodgingOfferOption> list = this.selectedTertiaryOptions;
        if (list == null || (lodgingOfferOption = (LodgingOfferOption) CollectionsKt.m123365x0(list, tertiaryIndex)) == null || !lodgingOfferOption.getEnabled()) {
            return;
        }
        m102198N(tertiaryIndex);
        m102193I(m102227v());
        LodgingOfferOption.ClientSideAnalytics clientSideAnalytics = lodgingOfferOption.getClientSideAnalytics();
        if (clientSideAnalytics != null) {
            InterfaceC74590v.a.m234672f(this.absTracking, clientSideAnalytics.getReferrerId(), clientSideAnalytics.getLinkName(), null, null, 12, null);
        }
    }

    /* renamed from: N */
    public final void m102198N(int i14) {
        this.tertiarySelected.setValue(Integer.valueOf(i14));
    }

    /* renamed from: O */
    public final boolean m102199O() {
        return m102217l().size() > 1 || m102201Q() || m102202R() || m102203S();
    }

    /* renamed from: P */
    public final boolean m102200P(@NotNull AbstractC74583o experimentProvider) {
        Intrinsics.checkNotNullParameter(experimentProvider, "experimentProvider");
        return experimentProvider.resolveExperiment(EnumC78671a.f322588x.getId()).isVariant1();
    }

    /* renamed from: Q */
    public final boolean m102201Q() {
        List<LodgingOfferOption> list = this.primaryOptions;
        return !(list == null || list.isEmpty());
    }

    /* renamed from: R */
    public final boolean m102202R() {
        List<LodgingOfferOption> list = this.selectedSecondaryOptions;
        return !(list == null || list.isEmpty());
    }

    /* renamed from: S */
    public final boolean m102203S() {
        List<LodgingOfferOption> list = this.selectedTertiaryOptions;
        return !(list == null || list.isEmpty());
    }

    /* renamed from: T */
    public final List<LodgingCategorizedUnit.Feature> m102204T(PropertyUnitDetailsDialog.DialogFeatures dialogFeatures) {
        List<PropertyUnitDetailsDialog.ListItem1> listM221826a;
        if (dialogFeatures == null || (listM221826a = dialogFeatures.m221826a()) == null) {
            return null;
        }
        List<PropertyUnitDetailsDialog.ListItem1> list = listM221826a;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (PropertyUnitDetailsDialog.ListItem1 listItem1 : list) {
            arrayList.add(new LodgingCategorizedUnit.Feature("", new PropertyInfoItem(listItem1.getText(), null, m102205U(listItem1.getIcon()), null, null, null)));
        }
        return arrayList;
    }

    /* renamed from: U */
    public final PropertyInfoItem.Icon m102205U(PropertyUnitDetailsDialog.Icon1 icon1) {
        Icon icon;
        if (icon1 == null || (icon = icon1.getIcon()) == null) {
            return null;
        }
        return new PropertyInfoItem.Icon(icon1.get__typename(), icon);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final LodgingCategorizedUnit getData() {
        return this.data;
    }

    /* renamed from: b */
    public final ClientSideAnalytics m102207b() {
        PropertyUnit.DetailsDialog detailsDialog;
        PropertyUnitDetailsDialog propertyUnitDetailsDialog;
        PropertyUnitDetailsDialog.Trigger trigger;
        LodgingDialogTriggerMessage lodgingDialogTriggerMessage;
        LodgingDialogTriggerMessage.ClientSideAnalytics clientSideAnalytics;
        PropertyUnit propertyUnitM102221p = m102221p();
        if (propertyUnitM102221p == null || (detailsDialog = propertyUnitM102221p.getDetailsDialog()) == null || (propertyUnitDetailsDialog = detailsDialog.getPropertyUnitDetailsDialog()) == null || (trigger = propertyUnitDetailsDialog.getTrigger()) == null || (lodgingDialogTriggerMessage = trigger.getLodgingDialogTriggerMessage()) == null || (clientSideAnalytics = lodgingDialogTriggerMessage.getClientSideAnalytics()) == null) {
            return null;
        }
        return clientSideAnalytics.getClientSideAnalytics();
    }

    /* renamed from: c */
    public final boolean m102208c() {
        List<RatePlanMessages> listM102217l = m102217l();
        if ((listM102217l instanceof Collection) && listM102217l.isEmpty()) {
            return false;
        }
        for (RatePlanMessages ratePlanMessages : listM102217l) {
            if (ratePlanMessages.getLodgingEnrichedMessage() != null || ratePlanMessages.getLodgingPlainDialog() != null || ratePlanMessages.getLodgingPlainMessage() != null || ratePlanMessages.getLodgingPolicyDialog() != null) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public final String m102209d() {
        List<LodgingOfferOption> list = this.selectedTertiaryOptions;
        LodgingOfferOption lodgingOfferOption = list != null ? (LodgingOfferOption) CollectionsKt.m123365x0(list, m102187B()) : null;
        if (lodgingOfferOption == null) {
            List<LodgingOfferOption> list2 = this.selectedSecondaryOptions;
            lodgingOfferOption = list2 != null ? (LodgingOfferOption) CollectionsKt.m123365x0(list2, m102225t()) : null;
        }
        if (lodgingOfferOption == null) {
            List<LodgingOfferOption> list3 = this.primaryOptions;
            lodgingOfferOption = list3 != null ? (LodgingOfferOption) CollectionsKt.m123365x0(list3, m102212g()) : null;
        }
        if (lodgingOfferOption != null) {
            return lodgingOfferOption.getOptionId();
        }
        return null;
    }

    /* renamed from: e, reason: from getter */
    public final PriceSummaryActionPatternObject getPriceSummaryActionPattern() {
        return this.priceSummaryActionPattern;
    }

    /* renamed from: f */
    public final List<LodgingOfferOption> m102211f() {
        return this.primaryOptions;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public final int m102212g() {
        return ((Number) this.primarySelected.getValue()).intValue();
    }

    /* renamed from: h, reason: from getter */
    public final LodgingReviewSection getProminentRoomScore() {
        return this.prominentRoomScore;
    }

    /* renamed from: i, reason: from getter */
    public final LodgingReviewSection getProminentRoomScoreDetailsDialog() {
        return this.prominentRoomScoreDetailsDialog;
    }

    /* renamed from: j */
    public final List<PropertyUnitDetailsDialog.ListItem> m102215j() {
        LodgingCategorizedUnit.PrimarySelection primarySelection;
        LodgingCategorizedUnit.PropertyUnit propertyUnit;
        PropertyUnit propertyUnit2;
        PropertyUnit.DetailsDialog detailsDialog;
        PropertyUnitDetailsDialog propertyUnitDetailsDialog;
        PropertyUnitDetailsDialog.Content content;
        PropertyUnitDetailsDialog.BaseDialogFeatures baseDialogFeatures;
        List<LodgingCategorizedUnit.PrimarySelection> listM220234l = this.data.m220234l();
        if (listM220234l == null || (primarySelection = (LodgingCategorizedUnit.PrimarySelection) CollectionsKt.firstOrNull(listM220234l)) == null || (propertyUnit = primarySelection.getPropertyUnit()) == null || (propertyUnit2 = propertyUnit.getPropertyUnit()) == null || (detailsDialog = propertyUnit2.getDetailsDialog()) == null || (propertyUnitDetailsDialog = detailsDialog.getPropertyUnitDetailsDialog()) == null || (content = propertyUnitDetailsDialog.getContent()) == null || (baseDialogFeatures = content.getBaseDialogFeatures()) == null) {
            return null;
        }
        return baseDialogFeatures.m221817a();
    }

    /* renamed from: k */
    public final List<LodgingCategorizedUnit.Feature> m102216k() {
        LodgingCategorizedUnit.PrimarySelection primarySelection;
        LodgingCategorizedUnit.PropertyUnit propertyUnit;
        PropertyUnit propertyUnit2;
        PropertyUnit.DetailsDialog detailsDialog;
        PropertyUnitDetailsDialog propertyUnitDetailsDialog;
        PropertyUnitDetailsDialog.Content content;
        List<LodgingCategorizedUnit.PrimarySelection> listM220234l = this.data.m220234l();
        return m102204T((listM220234l == null || (primarySelection = (LodgingCategorizedUnit.PrimarySelection) CollectionsKt.firstOrNull(listM220234l)) == null || (propertyUnit = primarySelection.getPropertyUnit()) == null || (propertyUnit2 = propertyUnit.getPropertyUnit()) == null || (detailsDialog = propertyUnit2.getDetailsDialog()) == null || (propertyUnitDetailsDialog = detailsDialog.getPropertyUnitDetailsDialog()) == null || (content = propertyUnitDetailsDialog.getContent()) == null) ? null : content.getDialogFeatures());
    }

    @NotNull
    /* renamed from: l */
    public final List<RatePlanMessages> m102217l() {
        List<LodgingCategorizedUnit.HighlightedMessage> listM220231i = this.data.m220231i();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM220231i, 10));
        Iterator<T> it = listM220231i.iterator();
        while (it.hasNext()) {
            arrayList.add(((LodgingCategorizedUnit.HighlightedMessage) it.next()).getRatePlanMessages());
        }
        return arrayList;
    }

    /* renamed from: m */
    public final int m102218m(@NotNull RatePlan ratePlan) {
        List<PropertyUnit.RatePlan> listM220913i;
        Intrinsics.checkNotNullParameter(ratePlan, "ratePlan");
        PropertyUnit propertyUnitM102221p = m102221p();
        if (propertyUnitM102221p == null || (listM220913i = propertyUnitM102221p.m220913i()) == null) {
            return -1;
        }
        int i14 = 0;
        for (Object obj : listM220913i) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            if (Intrinsics.m123810e(((PropertyUnit.RatePlan) obj).getRatePlan(), ratePlan)) {
                return i14;
            }
            i14 = i15;
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: n */
    public final PropertyUnit.RatePlan m102219n() {
        return (PropertyUnit.RatePlan) this.ratePlanSelected.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: o */
    public final boolean m102220o() {
        return ((Boolean) this.roomOfferNotInterested.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: p */
    public final PropertyUnit m102221p() {
        return (PropertyUnit) this.roomOfferSelected.getValue();
    }

    /* renamed from: q */
    public final Offer m102222q() {
        List<RatePlan.PriceDetail> listM221648q;
        RatePlan.PriceDetail priceDetail;
        RatePlan ratePlanM102223r = m102223r();
        if (ratePlanM102223r == null || (listM221648q = ratePlanM102223r.m221648q()) == null || (priceDetail = (RatePlan.PriceDetail) CollectionsKt.firstOrNull(listM221648q)) == null) {
            return null;
        }
        return priceDetail.getOffer();
    }

    /* renamed from: r */
    public final RatePlan m102223r() {
        PropertyUnit.RatePlan ratePlanM102219n = m102219n();
        if (ratePlanM102219n != null) {
            return ratePlanM102219n.getRatePlan();
        }
        return null;
    }

    /* renamed from: s */
    public final List<LodgingOfferOption> m102224s(int selectedPrimarySelection) {
        LodgingCategorizedUnit.PrimarySelection primarySelection;
        List<LodgingCategorizedUnit.SecondarySelection> listM220276c;
        List<LodgingCategorizedUnit.PrimarySelection> listM220234l = this.data.m220234l();
        if (listM220234l == null || (primarySelection = (LodgingCategorizedUnit.PrimarySelection) CollectionsKt.m123365x0(listM220234l, selectedPrimarySelection)) == null || (listM220276c = primarySelection.m220276c()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM220276c.iterator();
        while (it.hasNext()) {
            LodgingCategorizedUnit.SecondarySelection1 secondarySelection = ((LodgingCategorizedUnit.SecondarySelection) it.next()).getSecondarySelection();
            LodgingOfferOption lodgingOfferOption = secondarySelection != null ? secondarySelection.getLodgingOfferOption() : null;
            if (lodgingOfferOption != null) {
                arrayList.add(lodgingOfferOption);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: t */
    public final int m102225t() {
        return ((Number) this.secondarySelected.getValue()).intValue();
    }

    /* renamed from: u, reason: from getter */
    public final LodgingOfferOption getSelectedPrimaryOption() {
        return this.selectedPrimaryOption;
    }

    /* renamed from: v */
    public final PropertyUnit.RatePlan m102227v() {
        PropertyUnit propertyUnitM102221p = m102221p();
        List<PropertyUnit.RatePlan> listM220913i = propertyUnitM102221p != null ? propertyUnitM102221p.m220913i() : null;
        String strM102209d = m102209d();
        if (strM102209d != null && listM220913i != null) {
            for (PropertyUnit.RatePlan ratePlan : listM220913i) {
                if (Intrinsics.m123810e(strM102209d, ratePlan.getRatePlan().getId())) {
                    return ratePlan;
                }
            }
        }
        if (m102225t() == 0 && m102187B() == 0 && listM220913i != null) {
            return (PropertyUnit.RatePlan) CollectionsKt.m123365x0(listM220913i, 0);
        }
        return null;
    }

    /* renamed from: w */
    public final OfferNotifications m102228w() {
        RatePlan ratePlan;
        RatePlan.OfferNotifications offerNotifications;
        PropertyUnit.RatePlan ratePlanM102219n = m102219n();
        if (ratePlanM102219n == null || (ratePlan = ratePlanM102219n.getRatePlan()) == null || (offerNotifications = ratePlan.getOfferNotifications()) == null) {
            return null;
        }
        return offerNotifications.getOfferNotifications();
    }

    /* renamed from: x */
    public final PropertyUnit m102229x() {
        LodgingCategorizedUnit.PropertyUnit propertyUnit;
        List<LodgingCategorizedUnit.PrimarySelection> listM220234l = this.data.m220234l();
        LodgingCategorizedUnit.PrimarySelection primarySelection = listM220234l != null ? (LodgingCategorizedUnit.PrimarySelection) CollectionsKt.m123365x0(listM220234l, m102212g()) : null;
        if (primarySelection == null || (propertyUnit = primarySelection.getPropertyUnit()) == null) {
            return null;
        }
        return propertyUnit.getPropertyUnit();
    }

    /* renamed from: y */
    public final List<LodgingOfferOption> m102230y() {
        return this.selectedSecondaryOptions;
    }

    /* renamed from: z */
    public final List<LodgingOfferOption> m102231z() {
        return this.selectedTertiaryOptions;
    }
}
