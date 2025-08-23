package s30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsAction.kt */
@Metadata(m122959d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\be\b\u0086\b\u0018\u00002\u00020\u0001BÃ\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\b\u0010!\u001a\u0004\u0018\u00010 \u0012\b\u0010#\u001a\u0004\u0018\u00010\"\u0012\b\u0010%\u001a\u0004\u0018\u00010$\u0012\b\u0010'\u001a\u0004\u0018\u00010&\u0012\b\u0010)\u001a\u0004\u0018\u00010(\u0012\b\u0010+\u001a\u0004\u0018\u00010*\u0012\b\u0010-\u001a\u0004\u0018\u00010,\u0012\b\u0010/\u001a\u0004\u0018\u00010.\u0012\b\u00101\u001a\u0004\u0018\u000100\u0012\b\u00103\u001a\u0004\u0018\u000102\u0012\b\u00105\u001a\u0004\u0018\u000104\u0012\b\u00107\u001a\u0004\u0018\u000106\u0012\b\u00109\u001a\u0004\u0018\u000108\u0012\b\u0010;\u001a\u0004\u0018\u00010:\u0012\b\u0010=\u001a\u0004\u0018\u00010<\u0012\b\u0010?\u001a\u0004\u0018\u00010>\u0012\b\u0010A\u001a\u0004\u0018\u00010@¢\u0006\u0004\bB\u0010CJ\u0010\u0010D\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bD\u0010EJ\u0010\u0010G\u001a\u00020FHÖ\u0001¢\u0006\u0004\bG\u0010HJ\u001a\u0010L\u001a\u00020K2\b\u0010J\u001a\u0004\u0018\u00010IHÖ\u0003¢\u0006\u0004\bL\u0010MR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010ER\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\bW\u0010a\u001a\u0004\bb\u0010cR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b[\u0010d\u001a\u0004\be\u0010fR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b_\u0010g\u001a\u0004\bh\u0010iR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bl\u0010mR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\be\u0010n\u001a\u0004\bo\u0010pR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\bq\u0010r\u001a\u0004\bs\u0010tR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\bu\u0010v\u001a\u0004\bw\u0010xR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\by\u0010z\u001a\u0004\b{\u0010|R\u001a\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006¢\u0006\r\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006¢\u0006\u000f\n\u0005\b{\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001b\u0010!\u001a\u0004\u0018\u00010 8\u0006¢\u0006\u000e\n\u0005\bw\u0010\u0084\u0001\u001a\u0005\b]\u0010\u0085\u0001R\u001b\u0010#\u001a\u0004\u0018\u00010\"8\u0006¢\u0006\u000e\n\u0005\bh\u0010\u0086\u0001\u001a\u0005\by\u0010\u0087\u0001R\u001c\u0010%\u001a\u0004\u0018\u00010$8\u0006¢\u0006\u000f\n\u0005\b\u007f\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001c\u0010'\u001a\u0004\u0018\u00010&8\u0006¢\u0006\u000f\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0005\bU\u0010\u008d\u0001R\u001c\u0010)\u001a\u0004\u0018\u00010(8\u0006¢\u0006\u000f\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0005\bq\u0010\u0090\u0001R\u001d\u0010+\u001a\u0004\u0018\u00010*8\u0006¢\u0006\u0010\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u0006\b\u008e\u0001\u0010\u0093\u0001R\u001c\u0010-\u001a\u0004\u0018\u00010,8\u0006¢\u0006\u000f\n\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0005\bj\u0010\u0096\u0001R\u001c\u0010/\u001a\u0004\u0018\u00010.8\u0006¢\u0006\u000f\n\u0005\bo\u0010\u0097\u0001\u001a\u0006\b\u0094\u0001\u0010\u0098\u0001R\u001c\u00101\u001a\u0004\u0018\u0001008\u0006¢\u0006\u000f\n\u0006\b\u0089\u0001\u0010\u0099\u0001\u001a\u0005\bY\u0010\u009a\u0001R\u001d\u00103\u001a\u0004\u0018\u0001028\u0006¢\u0006\u0010\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001R\u001b\u00105\u001a\u0004\u0018\u0001048\u0006¢\u0006\u000e\n\u0005\bs\u0010\u009f\u0001\u001a\u0005\bu\u0010 \u0001R\u001c\u00107\u001a\u0004\u0018\u0001068\u0006¢\u0006\u000f\n\u0006\b\u0082\u0001\u0010¡\u0001\u001a\u0005\bQ\u0010¢\u0001R\u001c\u00109\u001a\u0004\u0018\u0001088\u0006¢\u0006\u000f\n\u0005\bl\u0010£\u0001\u001a\u0006\b\u0091\u0001\u0010¤\u0001R\u001b\u0010;\u001a\u0004\u0018\u00010:8\u0006¢\u0006\u000e\n\u0005\bP\u0010¥\u0001\u001a\u0005\b}\u0010¦\u0001R\u001c\u0010=\u001a\u0004\u0018\u00010<8\u0006¢\u0006\u000f\n\u0006\b§\u0001\u0010¨\u0001\u001a\u0005\bN\u0010©\u0001R\u001d\u0010?\u001a\u0004\u0018\u00010>8\u0006¢\u0006\u0010\n\u0006\bª\u0001\u0010«\u0001\u001a\u0006\b\u008b\u0001\u0010¬\u0001R\u001d\u0010A\u001a\u0004\u0018\u00010@8\u0006¢\u0006\u0010\n\u0006\b\u00ad\u0001\u0010®\u0001\u001a\u0006\b\u009b\u0001\u0010¯\u0001¨\u0006°\u0001"}, m122960d2 = {"Ls30/d2;", "Lma/m0;", "", "__typename", "Ls30/g2;", "tripsActionFields", "Ls30/td;", "tripsLinkAction", "Ls30/xd;", "tripsMapAction", "Ls30/ie;", "tripsMapDirectionsAction", "Ls30/l;", "copyToClipboardAction", "Ls30/wf;", "tripsNavigateToManageBookingAction", "Ls30/ch;", "tripsOpenFullScreenDialogAction", "Ls30/fq;", "tripsVirtualAgentInitAction", "Ls30/pk;", "tripsSaveItemToTripAction", "Ls30/po;", "tripsUnsaveItemFromTripAction", "Ls30/zg;", "tripsOpenEmailDrawerAction", "Ls30/wg;", "tripsOpenEditTripDrawerAction", "Ls30/fh;", "tripsOpenInviteDrawerAction", "Ls30/vo;", "tripsUpdateTripAction", "Ls30/od;", "tripsInviteAction", "Ls30/mg;", "tripsOpenCreateNewTripDrawerForItemAction", "Ls30/hl;", "tripsSaveNewTripAction", "Ls30/h6;", "tripsCreateTripFromItemAction", "Ls30/zf;", "tripsNavigateToViewAction", "Ls30/oh;", "tripsOpenMoveTripItemDrawerAction", "Ls30/qf;", "tripsMoveItemToTripAction", "Ls30/uh;", "tripsOpenSaveToTripDrawerAction", "Ls30/va;", "tripsFormAction", "Ls30/a2;", "tripsAcceptInviteAndNavigateToOverviewAction", "Ls30/eg;", "tripsOpenChangeDatesDatePickerAction", "Ls30/l4;", "tripsChangeItemDatesAction", "Ls30/rh;", "tripsOpenRequestSystemNotificationDialogAction", "Ls30/sg;", "tripsOpenDrawerAction", "Ls30/m2;", "tripsAddToCalendarAction", "Ls30/ih;", "tripsOpenInviteTripItemDrawerAction", "Ls30/am;", "tripsShareTripAction", "<init>", "(Ljava/lang/String;Ls30/g2;Ls30/td;Ls30/xd;Ls30/ie;Ls30/l;Ls30/wf;Ls30/ch;Ls30/fq;Ls30/pk;Ls30/po;Ls30/zg;Ls30/wg;Ls30/fh;Ls30/vo;Ls30/od;Ls30/mg;Ls30/hl;Ls30/h6;Ls30/zf;Ls30/oh;Ls30/qf;Ls30/uh;Ls30/va;Ls30/a2;Ls30/eg;Ls30/l4;Ls30/rh;Ls30/sg;Ls30/m2;Ls30/ih;Ls30/am;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "F", "e", "Ls30/g2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ls30/g2;", PhoneLaunchActivity.TAG, "Ls30/td;", "i", "()Ls30/td;", "g", "Ls30/xd;", "j", "()Ls30/xd;", "h", "Ls30/ie;", "k", "()Ls30/ie;", "Ls30/l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ls30/l;", "Ls30/wf;", "m", "()Ls30/wf;", "Ls30/ch;", "t", "()Ls30/ch;", "l", "Ls30/fq;", "E", "()Ls30/fq;", "Ls30/pk;", "z", "()Ls30/pk;", "n", "Ls30/po;", "C", "()Ls30/po;", "o", "Ls30/zg;", "s", "()Ls30/zg;", "p", "Ls30/wg;", "r", "()Ls30/wg;", "q", "Ls30/fh;", "u", "()Ls30/fh;", "Ls30/vo;", "D", "()Ls30/vo;", "Ls30/od;", "()Ls30/od;", "Ls30/mg;", "()Ls30/mg;", "Ls30/hl;", "A", "()Ls30/hl;", Defaults.ABLY_VERSION_PARAM, "Ls30/h6;", "()Ls30/h6;", "w", "Ls30/zf;", "()Ls30/zf;", "x", "Ls30/oh;", "()Ls30/oh;", "y", "Ls30/qf;", "()Ls30/qf;", "Ls30/uh;", "()Ls30/uh;", "Ls30/va;", "()Ls30/va;", "B", "Ls30/a2;", "b", "()Ls30/a2;", "Ls30/eg;", "()Ls30/eg;", "Ls30/l4;", "()Ls30/l4;", "Ls30/rh;", "()Ls30/rh;", "Ls30/sg;", "()Ls30/sg;", "G", "Ls30/m2;", "()Ls30/m2;", "H", "Ls30/ih;", "()Ls30/ih;", "I", "Ls30/am;", "()Ls30/am;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.d2, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsAction implements InterfaceC46486m0 {

    /* renamed from: A, reason: from kotlin metadata and from toString */
    public final TripsFormAction tripsFormAction;

    /* renamed from: B, reason: from kotlin metadata and from toString */
    public final TripsAcceptInviteAndNavigateToOverviewAction tripsAcceptInviteAndNavigateToOverviewAction;

    /* renamed from: C, reason: from kotlin metadata and from toString */
    public final TripsOpenChangeDatesDatePickerAction tripsOpenChangeDatesDatePickerAction;

    /* renamed from: D, reason: from kotlin metadata and from toString */
    public final TripsChangeItemDatesAction tripsChangeItemDatesAction;

    /* renamed from: E, reason: from kotlin metadata and from toString */
    public final TripsOpenRequestSystemNotificationDialogAction tripsOpenRequestSystemNotificationDialogAction;

    /* renamed from: F, reason: from kotlin metadata and from toString */
    public final TripsOpenDrawerAction tripsOpenDrawerAction;

    /* renamed from: G, reason: from kotlin metadata and from toString */
    public final TripsAddToCalendarAction tripsAddToCalendarAction;

    /* renamed from: H, reason: from kotlin metadata and from toString */
    public final TripsOpenInviteTripItemDrawerAction tripsOpenInviteTripItemDrawerAction;

    /* renamed from: I, reason: from kotlin metadata and from toString */
    public final TripsShareTripAction tripsShareTripAction;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final TripsActionFields tripsActionFields;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final TripsLinkAction tripsLinkAction;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final TripsMapAction tripsMapAction;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final TripsMapDirectionsAction tripsMapDirectionsAction;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final CopyToClipboardAction copyToClipboardAction;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final TripsNavigateToManageBookingAction tripsNavigateToManageBookingAction;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final TripsOpenFullScreenDialogAction tripsOpenFullScreenDialogAction;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final TripsVirtualAgentInitAction tripsVirtualAgentInitAction;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final TripsSaveItemToTripAction tripsSaveItemToTripAction;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final TripsUnsaveItemFromTripAction tripsUnsaveItemFromTripAction;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final TripsOpenEmailDrawerAction tripsOpenEmailDrawerAction;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final TripsOpenEditTripDrawerAction tripsOpenEditTripDrawerAction;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public final TripsOpenInviteDrawerAction tripsOpenInviteDrawerAction;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    public final TripsUpdateTripAction tripsUpdateTripAction;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    public final TripsInviteAction tripsInviteAction;

    /* renamed from: t, reason: from kotlin metadata and from toString */
    public final TripsOpenCreateNewTripDrawerForItemAction tripsOpenCreateNewTripDrawerForItemAction;

    /* renamed from: u, reason: from kotlin metadata and from toString */
    public final TripsSaveNewTripAction tripsSaveNewTripAction;

    /* renamed from: v, reason: from kotlin metadata and from toString */
    public final TripsCreateTripFromItemAction tripsCreateTripFromItemAction;

    /* renamed from: w, reason: from kotlin metadata and from toString */
    public final TripsNavigateToViewAction tripsNavigateToViewAction;

    /* renamed from: x, reason: from kotlin metadata and from toString */
    public final TripsOpenMoveTripItemDrawerAction tripsOpenMoveTripItemDrawerAction;

    /* renamed from: y, reason: from kotlin metadata and from toString */
    public final TripsMoveItemToTripAction tripsMoveItemToTripAction;

    /* renamed from: z, reason: from kotlin metadata and from toString */
    public final TripsOpenSaveToTripDrawerAction tripsOpenSaveToTripDrawerAction;

    public TripsAction(@NotNull String __typename, @NotNull TripsActionFields tripsActionFields, TripsLinkAction c67708td, TripsMapAction c67816xd, TripsMapDirectionsAction c67410ie, CopyToClipboardAction c67478l, TripsNavigateToManageBookingAction tripsNavigateToManageBookingAction, TripsOpenFullScreenDialogAction c67246ch, TripsVirtualAgentInitAction tripsVirtualAgentInitAction, TripsSaveItemToTripAction c67607pk, TripsUnsaveItemFromTripAction c67611po, TripsOpenEmailDrawerAction tripsOpenEmailDrawerAction, TripsOpenEditTripDrawerAction tripsOpenEditTripDrawerAction, TripsOpenInviteDrawerAction tripsOpenInviteDrawerAction, TripsUpdateTripAction c67773vo, TripsInviteAction tripsInviteAction, TripsOpenCreateNewTripDrawerForItemAction c67522mg, TripsSaveNewTripAction c67389hl, TripsCreateTripFromItemAction c67374h6, TripsNavigateToViewAction c67872zf, TripsOpenMoveTripItemDrawerAction c67577oh, TripsMoveItemToTripAction c67629qf, TripsOpenSaveToTripDrawerAction c67739uh, TripsFormAction c67759va, TripsAcceptInviteAndNavigateToOverviewAction tripsAcceptInviteAndNavigateToOverviewAction, TripsOpenChangeDatesDatePickerAction c67300eg, TripsChangeItemDatesAction c67483l4, TripsOpenRequestSystemNotificationDialogAction c67658rh, TripsOpenDrawerAction c67684sg, TripsAddToCalendarAction c67508m2, TripsOpenInviteTripItemDrawerAction tripsOpenInviteTripItemDrawerAction, TripsShareTripAction c67195am) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(tripsActionFields, "tripsActionFields");
        this.__typename = __typename;
        this.tripsActionFields = tripsActionFields;
        this.tripsLinkAction = c67708td;
        this.tripsMapAction = c67816xd;
        this.tripsMapDirectionsAction = c67410ie;
        this.copyToClipboardAction = c67478l;
        this.tripsNavigateToManageBookingAction = tripsNavigateToManageBookingAction;
        this.tripsOpenFullScreenDialogAction = c67246ch;
        this.tripsVirtualAgentInitAction = tripsVirtualAgentInitAction;
        this.tripsSaveItemToTripAction = c67607pk;
        this.tripsUnsaveItemFromTripAction = c67611po;
        this.tripsOpenEmailDrawerAction = tripsOpenEmailDrawerAction;
        this.tripsOpenEditTripDrawerAction = tripsOpenEditTripDrawerAction;
        this.tripsOpenInviteDrawerAction = tripsOpenInviteDrawerAction;
        this.tripsUpdateTripAction = c67773vo;
        this.tripsInviteAction = tripsInviteAction;
        this.tripsOpenCreateNewTripDrawerForItemAction = c67522mg;
        this.tripsSaveNewTripAction = c67389hl;
        this.tripsCreateTripFromItemAction = c67374h6;
        this.tripsNavigateToViewAction = c67872zf;
        this.tripsOpenMoveTripItemDrawerAction = c67577oh;
        this.tripsMoveItemToTripAction = c67629qf;
        this.tripsOpenSaveToTripDrawerAction = c67739uh;
        this.tripsFormAction = c67759va;
        this.tripsAcceptInviteAndNavigateToOverviewAction = tripsAcceptInviteAndNavigateToOverviewAction;
        this.tripsOpenChangeDatesDatePickerAction = c67300eg;
        this.tripsChangeItemDatesAction = c67483l4;
        this.tripsOpenRequestSystemNotificationDialogAction = c67658rh;
        this.tripsOpenDrawerAction = c67684sg;
        this.tripsAddToCalendarAction = c67508m2;
        this.tripsOpenInviteTripItemDrawerAction = tripsOpenInviteTripItemDrawerAction;
        this.tripsShareTripAction = c67195am;
    }

    /* renamed from: A, reason: from getter */
    public final TripsSaveNewTripAction getTripsSaveNewTripAction() {
        return this.tripsSaveNewTripAction;
    }

    /* renamed from: B, reason: from getter */
    public final TripsShareTripAction getTripsShareTripAction() {
        return this.tripsShareTripAction;
    }

    /* renamed from: C, reason: from getter */
    public final TripsUnsaveItemFromTripAction getTripsUnsaveItemFromTripAction() {
        return this.tripsUnsaveItemFromTripAction;
    }

    /* renamed from: D, reason: from getter */
    public final TripsUpdateTripAction getTripsUpdateTripAction() {
        return this.tripsUpdateTripAction;
    }

    /* renamed from: E, reason: from getter */
    public final TripsVirtualAgentInitAction getTripsVirtualAgentInitAction() {
        return this.tripsVirtualAgentInitAction;
    }

    @NotNull
    /* renamed from: F, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    /* renamed from: a, reason: from getter */
    public final CopyToClipboardAction getCopyToClipboardAction() {
        return this.copyToClipboardAction;
    }

    /* renamed from: b, reason: from getter */
    public final TripsAcceptInviteAndNavigateToOverviewAction getTripsAcceptInviteAndNavigateToOverviewAction() {
        return this.tripsAcceptInviteAndNavigateToOverviewAction;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final TripsActionFields getTripsActionFields() {
        return this.tripsActionFields;
    }

    /* renamed from: d, reason: from getter */
    public final TripsAddToCalendarAction getTripsAddToCalendarAction() {
        return this.tripsAddToCalendarAction;
    }

    /* renamed from: e, reason: from getter */
    public final TripsChangeItemDatesAction getTripsChangeItemDatesAction() {
        return this.tripsChangeItemDatesAction;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsAction)) {
            return false;
        }
        TripsAction tripsAction = (TripsAction) other;
        return Intrinsics.m123810e(this.__typename, tripsAction.__typename) && Intrinsics.m123810e(this.tripsActionFields, tripsAction.tripsActionFields) && Intrinsics.m123810e(this.tripsLinkAction, tripsAction.tripsLinkAction) && Intrinsics.m123810e(this.tripsMapAction, tripsAction.tripsMapAction) && Intrinsics.m123810e(this.tripsMapDirectionsAction, tripsAction.tripsMapDirectionsAction) && Intrinsics.m123810e(this.copyToClipboardAction, tripsAction.copyToClipboardAction) && Intrinsics.m123810e(this.tripsNavigateToManageBookingAction, tripsAction.tripsNavigateToManageBookingAction) && Intrinsics.m123810e(this.tripsOpenFullScreenDialogAction, tripsAction.tripsOpenFullScreenDialogAction) && Intrinsics.m123810e(this.tripsVirtualAgentInitAction, tripsAction.tripsVirtualAgentInitAction) && Intrinsics.m123810e(this.tripsSaveItemToTripAction, tripsAction.tripsSaveItemToTripAction) && Intrinsics.m123810e(this.tripsUnsaveItemFromTripAction, tripsAction.tripsUnsaveItemFromTripAction) && Intrinsics.m123810e(this.tripsOpenEmailDrawerAction, tripsAction.tripsOpenEmailDrawerAction) && Intrinsics.m123810e(this.tripsOpenEditTripDrawerAction, tripsAction.tripsOpenEditTripDrawerAction) && Intrinsics.m123810e(this.tripsOpenInviteDrawerAction, tripsAction.tripsOpenInviteDrawerAction) && Intrinsics.m123810e(this.tripsUpdateTripAction, tripsAction.tripsUpdateTripAction) && Intrinsics.m123810e(this.tripsInviteAction, tripsAction.tripsInviteAction) && Intrinsics.m123810e(this.tripsOpenCreateNewTripDrawerForItemAction, tripsAction.tripsOpenCreateNewTripDrawerForItemAction) && Intrinsics.m123810e(this.tripsSaveNewTripAction, tripsAction.tripsSaveNewTripAction) && Intrinsics.m123810e(this.tripsCreateTripFromItemAction, tripsAction.tripsCreateTripFromItemAction) && Intrinsics.m123810e(this.tripsNavigateToViewAction, tripsAction.tripsNavigateToViewAction) && Intrinsics.m123810e(this.tripsOpenMoveTripItemDrawerAction, tripsAction.tripsOpenMoveTripItemDrawerAction) && Intrinsics.m123810e(this.tripsMoveItemToTripAction, tripsAction.tripsMoveItemToTripAction) && Intrinsics.m123810e(this.tripsOpenSaveToTripDrawerAction, tripsAction.tripsOpenSaveToTripDrawerAction) && Intrinsics.m123810e(this.tripsFormAction, tripsAction.tripsFormAction) && Intrinsics.m123810e(this.tripsAcceptInviteAndNavigateToOverviewAction, tripsAction.tripsAcceptInviteAndNavigateToOverviewAction) && Intrinsics.m123810e(this.tripsOpenChangeDatesDatePickerAction, tripsAction.tripsOpenChangeDatesDatePickerAction) && Intrinsics.m123810e(this.tripsChangeItemDatesAction, tripsAction.tripsChangeItemDatesAction) && Intrinsics.m123810e(this.tripsOpenRequestSystemNotificationDialogAction, tripsAction.tripsOpenRequestSystemNotificationDialogAction) && Intrinsics.m123810e(this.tripsOpenDrawerAction, tripsAction.tripsOpenDrawerAction) && Intrinsics.m123810e(this.tripsAddToCalendarAction, tripsAction.tripsAddToCalendarAction) && Intrinsics.m123810e(this.tripsOpenInviteTripItemDrawerAction, tripsAction.tripsOpenInviteTripItemDrawerAction) && Intrinsics.m123810e(this.tripsShareTripAction, tripsAction.tripsShareTripAction);
    }

    /* renamed from: f, reason: from getter */
    public final TripsCreateTripFromItemAction getTripsCreateTripFromItemAction() {
        return this.tripsCreateTripFromItemAction;
    }

    /* renamed from: g, reason: from getter */
    public final TripsFormAction getTripsFormAction() {
        return this.tripsFormAction;
    }

    /* renamed from: h, reason: from getter */
    public final TripsInviteAction getTripsInviteAction() {
        return this.tripsInviteAction;
    }

    public int hashCode() {
        int iHashCode = ((this.__typename.hashCode() * 31) + this.tripsActionFields.hashCode()) * 31;
        TripsLinkAction c67708td = this.tripsLinkAction;
        int iHashCode2 = (iHashCode + (c67708td == null ? 0 : c67708td.hashCode())) * 31;
        TripsMapAction c67816xd = this.tripsMapAction;
        int iHashCode3 = (iHashCode2 + (c67816xd == null ? 0 : c67816xd.hashCode())) * 31;
        TripsMapDirectionsAction c67410ie = this.tripsMapDirectionsAction;
        int iHashCode4 = (iHashCode3 + (c67410ie == null ? 0 : c67410ie.hashCode())) * 31;
        CopyToClipboardAction c67478l = this.copyToClipboardAction;
        int iHashCode5 = (iHashCode4 + (c67478l == null ? 0 : c67478l.hashCode())) * 31;
        TripsNavigateToManageBookingAction tripsNavigateToManageBookingAction = this.tripsNavigateToManageBookingAction;
        int iHashCode6 = (iHashCode5 + (tripsNavigateToManageBookingAction == null ? 0 : tripsNavigateToManageBookingAction.hashCode())) * 31;
        TripsOpenFullScreenDialogAction c67246ch = this.tripsOpenFullScreenDialogAction;
        int iHashCode7 = (iHashCode6 + (c67246ch == null ? 0 : c67246ch.hashCode())) * 31;
        TripsVirtualAgentInitAction tripsVirtualAgentInitAction = this.tripsVirtualAgentInitAction;
        int iHashCode8 = (iHashCode7 + (tripsVirtualAgentInitAction == null ? 0 : tripsVirtualAgentInitAction.hashCode())) * 31;
        TripsSaveItemToTripAction c67607pk = this.tripsSaveItemToTripAction;
        int iHashCode9 = (iHashCode8 + (c67607pk == null ? 0 : c67607pk.hashCode())) * 31;
        TripsUnsaveItemFromTripAction c67611po = this.tripsUnsaveItemFromTripAction;
        int iHashCode10 = (iHashCode9 + (c67611po == null ? 0 : c67611po.hashCode())) * 31;
        TripsOpenEmailDrawerAction tripsOpenEmailDrawerAction = this.tripsOpenEmailDrawerAction;
        int iHashCode11 = (iHashCode10 + (tripsOpenEmailDrawerAction == null ? 0 : tripsOpenEmailDrawerAction.hashCode())) * 31;
        TripsOpenEditTripDrawerAction tripsOpenEditTripDrawerAction = this.tripsOpenEditTripDrawerAction;
        int iHashCode12 = (iHashCode11 + (tripsOpenEditTripDrawerAction == null ? 0 : tripsOpenEditTripDrawerAction.hashCode())) * 31;
        TripsOpenInviteDrawerAction tripsOpenInviteDrawerAction = this.tripsOpenInviteDrawerAction;
        int iHashCode13 = (iHashCode12 + (tripsOpenInviteDrawerAction == null ? 0 : tripsOpenInviteDrawerAction.hashCode())) * 31;
        TripsUpdateTripAction c67773vo = this.tripsUpdateTripAction;
        int iHashCode14 = (iHashCode13 + (c67773vo == null ? 0 : c67773vo.hashCode())) * 31;
        TripsInviteAction tripsInviteAction = this.tripsInviteAction;
        int iHashCode15 = (iHashCode14 + (tripsInviteAction == null ? 0 : tripsInviteAction.hashCode())) * 31;
        TripsOpenCreateNewTripDrawerForItemAction c67522mg = this.tripsOpenCreateNewTripDrawerForItemAction;
        int iHashCode16 = (iHashCode15 + (c67522mg == null ? 0 : c67522mg.hashCode())) * 31;
        TripsSaveNewTripAction c67389hl = this.tripsSaveNewTripAction;
        int iHashCode17 = (iHashCode16 + (c67389hl == null ? 0 : c67389hl.hashCode())) * 31;
        TripsCreateTripFromItemAction c67374h6 = this.tripsCreateTripFromItemAction;
        int iHashCode18 = (iHashCode17 + (c67374h6 == null ? 0 : c67374h6.hashCode())) * 31;
        TripsNavigateToViewAction c67872zf = this.tripsNavigateToViewAction;
        int iHashCode19 = (iHashCode18 + (c67872zf == null ? 0 : c67872zf.hashCode())) * 31;
        TripsOpenMoveTripItemDrawerAction c67577oh = this.tripsOpenMoveTripItemDrawerAction;
        int iHashCode20 = (iHashCode19 + (c67577oh == null ? 0 : c67577oh.hashCode())) * 31;
        TripsMoveItemToTripAction c67629qf = this.tripsMoveItemToTripAction;
        int iHashCode21 = (iHashCode20 + (c67629qf == null ? 0 : c67629qf.hashCode())) * 31;
        TripsOpenSaveToTripDrawerAction c67739uh = this.tripsOpenSaveToTripDrawerAction;
        int iHashCode22 = (iHashCode21 + (c67739uh == null ? 0 : c67739uh.hashCode())) * 31;
        TripsFormAction c67759va = this.tripsFormAction;
        int iHashCode23 = (iHashCode22 + (c67759va == null ? 0 : c67759va.hashCode())) * 31;
        TripsAcceptInviteAndNavigateToOverviewAction tripsAcceptInviteAndNavigateToOverviewAction = this.tripsAcceptInviteAndNavigateToOverviewAction;
        int iHashCode24 = (iHashCode23 + (tripsAcceptInviteAndNavigateToOverviewAction == null ? 0 : tripsAcceptInviteAndNavigateToOverviewAction.hashCode())) * 31;
        TripsOpenChangeDatesDatePickerAction c67300eg = this.tripsOpenChangeDatesDatePickerAction;
        int iHashCode25 = (iHashCode24 + (c67300eg == null ? 0 : c67300eg.hashCode())) * 31;
        TripsChangeItemDatesAction c67483l4 = this.tripsChangeItemDatesAction;
        int iHashCode26 = (iHashCode25 + (c67483l4 == null ? 0 : c67483l4.hashCode())) * 31;
        TripsOpenRequestSystemNotificationDialogAction c67658rh = this.tripsOpenRequestSystemNotificationDialogAction;
        int iHashCode27 = (iHashCode26 + (c67658rh == null ? 0 : c67658rh.hashCode())) * 31;
        TripsOpenDrawerAction c67684sg = this.tripsOpenDrawerAction;
        int iHashCode28 = (iHashCode27 + (c67684sg == null ? 0 : c67684sg.hashCode())) * 31;
        TripsAddToCalendarAction c67508m2 = this.tripsAddToCalendarAction;
        int iHashCode29 = (iHashCode28 + (c67508m2 == null ? 0 : c67508m2.hashCode())) * 31;
        TripsOpenInviteTripItemDrawerAction tripsOpenInviteTripItemDrawerAction = this.tripsOpenInviteTripItemDrawerAction;
        int iHashCode30 = (iHashCode29 + (tripsOpenInviteTripItemDrawerAction == null ? 0 : tripsOpenInviteTripItemDrawerAction.hashCode())) * 31;
        TripsShareTripAction c67195am = this.tripsShareTripAction;
        return iHashCode30 + (c67195am != null ? c67195am.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final TripsLinkAction getTripsLinkAction() {
        return this.tripsLinkAction;
    }

    /* renamed from: j, reason: from getter */
    public final TripsMapAction getTripsMapAction() {
        return this.tripsMapAction;
    }

    /* renamed from: k, reason: from getter */
    public final TripsMapDirectionsAction getTripsMapDirectionsAction() {
        return this.tripsMapDirectionsAction;
    }

    /* renamed from: l, reason: from getter */
    public final TripsMoveItemToTripAction getTripsMoveItemToTripAction() {
        return this.tripsMoveItemToTripAction;
    }

    /* renamed from: m, reason: from getter */
    public final TripsNavigateToManageBookingAction getTripsNavigateToManageBookingAction() {
        return this.tripsNavigateToManageBookingAction;
    }

    /* renamed from: n, reason: from getter */
    public final TripsNavigateToViewAction getTripsNavigateToViewAction() {
        return this.tripsNavigateToViewAction;
    }

    /* renamed from: o, reason: from getter */
    public final TripsOpenChangeDatesDatePickerAction getTripsOpenChangeDatesDatePickerAction() {
        return this.tripsOpenChangeDatesDatePickerAction;
    }

    /* renamed from: p, reason: from getter */
    public final TripsOpenCreateNewTripDrawerForItemAction getTripsOpenCreateNewTripDrawerForItemAction() {
        return this.tripsOpenCreateNewTripDrawerForItemAction;
    }

    /* renamed from: q, reason: from getter */
    public final TripsOpenDrawerAction getTripsOpenDrawerAction() {
        return this.tripsOpenDrawerAction;
    }

    /* renamed from: r, reason: from getter */
    public final TripsOpenEditTripDrawerAction getTripsOpenEditTripDrawerAction() {
        return this.tripsOpenEditTripDrawerAction;
    }

    /* renamed from: s, reason: from getter */
    public final TripsOpenEmailDrawerAction getTripsOpenEmailDrawerAction() {
        return this.tripsOpenEmailDrawerAction;
    }

    /* renamed from: t, reason: from getter */
    public final TripsOpenFullScreenDialogAction getTripsOpenFullScreenDialogAction() {
        return this.tripsOpenFullScreenDialogAction;
    }

    @NotNull
    public String toString() {
        return "TripsAction(__typename=" + this.__typename + ", tripsActionFields=" + this.tripsActionFields + ", tripsLinkAction=" + this.tripsLinkAction + ", tripsMapAction=" + this.tripsMapAction + ", tripsMapDirectionsAction=" + this.tripsMapDirectionsAction + ", copyToClipboardAction=" + this.copyToClipboardAction + ", tripsNavigateToManageBookingAction=" + this.tripsNavigateToManageBookingAction + ", tripsOpenFullScreenDialogAction=" + this.tripsOpenFullScreenDialogAction + ", tripsVirtualAgentInitAction=" + this.tripsVirtualAgentInitAction + ", tripsSaveItemToTripAction=" + this.tripsSaveItemToTripAction + ", tripsUnsaveItemFromTripAction=" + this.tripsUnsaveItemFromTripAction + ", tripsOpenEmailDrawerAction=" + this.tripsOpenEmailDrawerAction + ", tripsOpenEditTripDrawerAction=" + this.tripsOpenEditTripDrawerAction + ", tripsOpenInviteDrawerAction=" + this.tripsOpenInviteDrawerAction + ", tripsUpdateTripAction=" + this.tripsUpdateTripAction + ", tripsInviteAction=" + this.tripsInviteAction + ", tripsOpenCreateNewTripDrawerForItemAction=" + this.tripsOpenCreateNewTripDrawerForItemAction + ", tripsSaveNewTripAction=" + this.tripsSaveNewTripAction + ", tripsCreateTripFromItemAction=" + this.tripsCreateTripFromItemAction + ", tripsNavigateToViewAction=" + this.tripsNavigateToViewAction + ", tripsOpenMoveTripItemDrawerAction=" + this.tripsOpenMoveTripItemDrawerAction + ", tripsMoveItemToTripAction=" + this.tripsMoveItemToTripAction + ", tripsOpenSaveToTripDrawerAction=" + this.tripsOpenSaveToTripDrawerAction + ", tripsFormAction=" + this.tripsFormAction + ", tripsAcceptInviteAndNavigateToOverviewAction=" + this.tripsAcceptInviteAndNavigateToOverviewAction + ", tripsOpenChangeDatesDatePickerAction=" + this.tripsOpenChangeDatesDatePickerAction + ", tripsChangeItemDatesAction=" + this.tripsChangeItemDatesAction + ", tripsOpenRequestSystemNotificationDialogAction=" + this.tripsOpenRequestSystemNotificationDialogAction + ", tripsOpenDrawerAction=" + this.tripsOpenDrawerAction + ", tripsAddToCalendarAction=" + this.tripsAddToCalendarAction + ", tripsOpenInviteTripItemDrawerAction=" + this.tripsOpenInviteTripItemDrawerAction + ", tripsShareTripAction=" + this.tripsShareTripAction + ")";
    }

    /* renamed from: u, reason: from getter */
    public final TripsOpenInviteDrawerAction getTripsOpenInviteDrawerAction() {
        return this.tripsOpenInviteDrawerAction;
    }

    /* renamed from: v, reason: from getter */
    public final TripsOpenInviteTripItemDrawerAction getTripsOpenInviteTripItemDrawerAction() {
        return this.tripsOpenInviteTripItemDrawerAction;
    }

    /* renamed from: w, reason: from getter */
    public final TripsOpenMoveTripItemDrawerAction getTripsOpenMoveTripItemDrawerAction() {
        return this.tripsOpenMoveTripItemDrawerAction;
    }

    /* renamed from: x, reason: from getter */
    public final TripsOpenRequestSystemNotificationDialogAction getTripsOpenRequestSystemNotificationDialogAction() {
        return this.tripsOpenRequestSystemNotificationDialogAction;
    }

    /* renamed from: y, reason: from getter */
    public final TripsOpenSaveToTripDrawerAction getTripsOpenSaveToTripDrawerAction() {
        return this.tripsOpenSaveToTripDrawerAction;
    }

    /* renamed from: z, reason: from getter */
    public final TripsSaveItemToTripAction getTripsSaveItemToTripAction() {
        return this.tripsSaveItemToTripAction;
    }
}
