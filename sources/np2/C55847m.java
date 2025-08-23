package np2;

import androidx.compose.foundation.lazy.LazyListState;
import aw3.C5608k;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5604i;
import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.BottomSheetElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.google.android.libraries.places.api.model.PlaceTypes;
import du3.C23268a;
import ge.CardinalTemplate;
import ge.EgdsButton;
import ge.EgdsCardinalLocalizedText;
import ge.EgdsLocalizedText;
import hq2.SoftPackagesState;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kp2.C41472b0;
import kp2.C41508n0;
import kp2.C41523s0;
import l10.ClientSideImpressionEventAnalyticsFragment;
import l10.EGDSErrorSummaryFragment;
import l10.EGDSInputValidationFragment;
import l10.EGDSTravelersInputValidationFragment;
import lp2.InterfaceC44539a;
import lp2.InterfaceC44540b;
import md0.kr2;
import md0.nr0;
import md0.vr0;
import mp2.AddButtonState;
import mp2.RoomState;
import mp2.RoomTravelerSelectorState;
import mp2.ToolbarState;
import mp2.ValidationCallback;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import q10.EGDSBasicOptionFragment;
import q10.EGDSRoomsTravelerSelectorFragment;
import q10.EGDSTravelerChildrenFragment;
import q10.EGDSTravelerInfantFragment;
import q10.EGDSTravelerSelectorRoomFragment;
import q10.EGDSTravelerStepInputFragment;
import s72.C68042r;
import sb3.Option;
import tz2.InterfaceC74590v;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import yp2.C85872a;
import yp2.C85874c;
import yp2.C85879h;

/* compiled from: RoomTravelerSelectorViewModel.kt */
@Metadata(m122959d1 = {"\u0000ð\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001a\u001a\u00020\u00192\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\fH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\"\u0010\u001eJ\u000f\u0010#\u001a\u00020\u001cH\u0002¢\u0006\u0004\b#\u0010\u001eJ\u0017\u0010&\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010*\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020(2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b*\u0010+J\u001f\u0010.\u001a\u00020\u001c2\u0006\u0010-\u001a\u00020,2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b.\u0010/J\u001f\u00102\u001a\u00020\u001c2\u0006\u00101\u001a\u0002002\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b2\u00103J\u001f\u00105\u001a\u00020\u001c2\u0006\u00104\u001a\u0002002\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b5\u00103J\u000f\u00106\u001a\u00020\u001cH\u0002¢\u0006\u0004\b6\u0010\u001eJ\u000f\u00107\u001a\u00020\u001cH\u0002¢\u0006\u0004\b7\u0010\u001eJ\u000f\u00108\u001a\u00020\u001cH\u0002¢\u0006\u0004\b8\u0010\u001eJ\u000f\u00109\u001a\u00020\u0002H\u0002¢\u0006\u0004\b9\u0010:J\u001d\u0010;\u001a\u00020\u00192\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0013H\u0002¢\u0006\u0004\b;\u0010\u001bJ\u000f\u0010<\u001a\u00020\u0019H\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0019H\u0002¢\u0006\u0004\b>\u0010=J\u000f\u0010?\u001a\u00020\u0019H\u0002¢\u0006\u0004\b?\u0010=J\u000f\u0010@\u001a\u00020\u001cH\u0002¢\u0006\u0004\b@\u0010\u001eJ=\u0010H\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020F0\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020G0\u00130E2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020A0\u00132\u0006\u0010D\u001a\u00020CH\u0002¢\u0006\u0004\bH\u0010IJ?\u0010K\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020F0\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020G0\u00130E2\u000e\u0010B\u001a\n\u0012\u0004\u0012\u00020J\u0018\u00010\u00132\u0006\u0010D\u001a\u00020CH\u0002¢\u0006\u0004\bK\u0010IJ\u000f\u0010L\u001a\u00020$H\u0002¢\u0006\u0004\bL\u0010MJ\u001f\u0010P\u001a\u00020\u00192\u0006\u0010N\u001a\u00020C2\u0006\u0010O\u001a\u00020$H\u0002¢\u0006\u0004\bP\u0010QJ\u001f\u0010U\u001a\u00020\u00162\u0006\u0010R\u001a\u00020\u00162\u0006\u0010T\u001a\u00020SH\u0002¢\u0006\u0004\bU\u0010VJ\u0019\u0010W\u001a\u00020$*\b\u0012\u0004\u0012\u00020\u00160\u0013H\u0002¢\u0006\u0004\bW\u0010XJ\u0017\u0010Y\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\bY\u0010'J\u0017\u0010[\u001a\u00020\f2\u0006\u0010Z\u001a\u00020$H\u0002¢\u0006\u0004\b[\u0010\\J#\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00160\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0013H\u0002¢\u0006\u0004\b]\u0010\u0018J\u000f\u0010^\u001a\u00020\u001cH\u0002¢\u0006\u0004\b^\u0010\u001eJ#\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00160\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0013H\u0002¢\u0006\u0004\b_\u0010\u0018Jk\u0010f\u001a\b\u0012\u0004\u0012\u00020\u00160\u0013*\b\u0012\u0004\u0012\u00020\u00160\u00132J\u0010e\u001aF\u0012\u0015\u0012\u0013\u0018\u000100¢\u0006\f\ba\u0012\b\bb\u0012\u0004\b\b(c\u0012\u0015\u0012\u0013\u0018\u000100¢\u0006\f\ba\u0012\b\bb\u0012\u0004\b\b(d\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u000100\u0012\u0006\u0012\u0004\u0018\u0001000E0`H\u0002¢\u0006\u0004\bf\u0010gJ%\u0010j\u001a\u0004\u0018\u0001002\b\u00101\u001a\u0004\u0018\u0001002\b\u0010i\u001a\u0004\u0018\u00010hH\u0002¢\u0006\u0004\bj\u0010kJ%\u0010l\u001a\u0004\u0018\u0001002\b\u00104\u001a\u0004\u0018\u0001002\b\u0010i\u001a\u0004\u0018\u00010hH\u0002¢\u0006\u0004\bl\u0010kJ#\u0010o\u001a\u0004\u0018\u0001002\b\u0010m\u001a\u0004\u0018\u0001002\u0006\u0010n\u001a\u00020$H\u0002¢\u0006\u0004\bo\u0010pJ\u000f\u0010q\u001a\u00020\u001cH\u0002¢\u0006\u0004\bq\u0010\u001eJ\u0017\u0010s\u001a\u00020\f2\u0006\u0010r\u001a\u00020$H\u0002¢\u0006\u0004\bs\u0010\\J\u000f\u0010t\u001a\u00020\u001cH\u0002¢\u0006\u0004\bt\u0010\u001eJ\u000f\u0010u\u001a\u00020\u001cH\u0002¢\u0006\u0004\bu\u0010\u001eJ\u000f\u0010v\u001a\u00020\u001cH\u0002¢\u0006\u0004\bv\u0010\u001eJ\u000f\u0010w\u001a\u00020\u001cH\u0002¢\u0006\u0004\bw\u0010\u001eJ\u000f\u0010x\u001a\u00020\u001cH\u0002¢\u0006\u0004\bx\u0010\u001eJ\u0017\u0010{\u001a\u00020\u001c2\u0006\u0010z\u001a\u00020yH\u0002¢\u0006\u0004\b{\u0010|J\u001f\u0010}\u001a\u00020\u00162\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0005\u001a\u00020\u0016H\u0002¢\u0006\u0004\b}\u0010~J\u0010\u0010\u0080\u0001\u001a\u00020\u007f¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u0019\u0010\u0083\u0001\u001a\u00020\u001c2\u0007\u0010\u0082\u0001\u001a\u00020\u007f¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u001a\u0010\u0087\u0001\u001a\u00020\u001c2\b\u0010\u0086\u0001\u001a\u00030\u0085\u0001¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u0010\u0010\u0089\u0001\u001a\u00020\f¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0016\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0016\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0016\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0016\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0093\u0001R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010jR\u0015\u0010\u0094\u0001\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010 R\u0015\u0010\u0095\u0001\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010 R'\u0010\u0097\u0001\u001a\u00020\f2\u0006\u0010n\u001a\u00020\f8G@BX\u0086\u000e¢\u0006\u000e\n\u0004\b7\u0010j\u001a\u0006\b\u0096\u0001\u0010\u008a\u0001R\u001d\u0010\u009a\u0001\u001a\t\u0012\u0004\u0012\u00020y0\u0098\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b}\u0010\u0099\u0001R\u001e\u0010\u009d\u0001\u001a\t\u0012\u0004\u0012\u00020\u00100\u009b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u009c\u0001R!\u0010z\u001a\t\u0012\u0004\u0012\u00020y0\u009e\u00018\u0006¢\u0006\u000f\n\u0005\b8\u0010\u009f\u0001\u001a\u0006\b \u0001\u0010¡\u0001R\"\u0010¦\u0001\u001a\t\u0012\u0004\u0012\u00020\u00100¢\u00018\u0006¢\u0006\u000f\n\u0005\b{\u0010£\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001¨\u0006§\u0001"}, m122960d2 = {"Lnp2/m;", "", "Lq10/s;", "travelerSelector", "Lq10/n0;", "baseRoom", "Lhq2/v;", "softPackagesState", "Ltz2/v;", "tracking", "Lxv3/o0;", "coroutineScope", "", "addingOneTypeOfInfantsOnly", "<init>", "(Lq10/s;Lq10/n0;Lhq2/v;Ltz2/v;Lxv3/o0;Z)V", "Lmp2/c;", "E", "()Lmp2/c;", "", "Lq10/s$d;", ShareLogConstants.ROOMS, "Lmp2/b;", "D", "(Ljava/util/List;)Ljava/util/List;", "Lmp2/e;", "C", "(Ljava/util/List;)Lmp2/e;", "", "H", "()V", BottomSheetElement.JSON_PROPERTY_IS_MODAL, "I", "(Z)V", "G", "J", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "K", "(I)V", "Lq10/w0;", "adults", "W", "(Lq10/w0;I)V", "Lq10/d0;", "children", "Y", "(Lq10/d0;I)V", "Lq10/i0;", "infantsInSeat", "c0", "(Lq10/i0;I)V", "infantsOnLap", "d0", PhoneLaunchActivity.TAG, "i", "l", "o", "()Lq10/s;", "B", "q", "()Lmp2/e;", "z", "A", "X", "Lq10/d0$a;", "ages", "Ll10/n1;", "validation", "Lkotlin/Pair;", "Lsb3/t;", "", "r", "(Ljava/util/List;Ll10/n1;)Lkotlin/Pair;", "Lq10/i0$a;", "t", "p", "()I", "eGDSTravelersInputValidationFragment", "errorCount", "n", "(Ll10/n1;I)Lmp2/e;", PlaceTypes.ROOM, "Lnp2/b;", "allChildrenErrors", "y", "(Lmp2/b;Lnp2/b;)Lmp2/b;", "T", "(Ljava/util/List;)I", "L", "roomCount", "Q", "(I)Z", "M", "e0", "w", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "inSeat", "onLap", "transformInfants", "S", "(Ljava/util/List;Lkotlin/jvm/functions/Function2;)Ljava/util/List;", "Lnp2/a;", "addedInfantType", "Z", "(Lq10/i0;Lnp2/a;)Lq10/i0;", "b0", "infant", "value", "a0", "(Lq10/i0;I)Lq10/i0;", "R", "roomsCount", "P", "h", "g", "F", "V", "U", "Llp2/b;", "effect", "m", "(Llp2/b;)V", "j", "(ILmp2/b;)Lmp2/b;", "Lnp2/f;", "u", "()Lnp2/f;", "savableState", "O", "(Lnp2/f;)V", "Llp2/a;", "action", "e", "(Llp2/a;)V", "k", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lq10/s;", "b", "Lq10/n0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lhq2/v;", "d", "Ltz2/v;", "Lxv3/o0;", "defaultMaxCountInfantsInSeat", "defaultMaxCountInfantsOnLap", "getAttemptToClose", "attemptToClose", "Law3/d0;", "Law3/d0;", "_effect", "Ln0/i1;", "Ln0/i1;", "_state", "Law3/i;", "Law3/i;", "s", "()Law3/i;", "Ln0/d3;", "Ln0/d3;", Defaults.ABLY_VERSION_PARAM, "()Ln0/d3;", "state", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: np2.m */
/* loaded from: classes2.dex */
public final class C55847m {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final EGDSRoomsTravelerSelectorFragment travelerSelector;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final EGDSTravelerSelectorRoomFragment baseRoom;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final SoftPackagesState softPackagesState;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 coroutineScope;

    /* renamed from: f, reason: from kotlin metadata */
    public final boolean addingOneTypeOfInfantsOnly;

    /* renamed from: g, reason: from kotlin metadata */
    public final int defaultMaxCountInfantsInSeat;

    /* renamed from: h, reason: from kotlin metadata */
    public final int defaultMaxCountInfantsOnLap;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean attemptToClose;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<InterfaceC44540b> _effect;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<RoomTravelerSelectorState> _state;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5604i<InterfaceC44540b> effect;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3<RoomTravelerSelectorState> state;

    /* compiled from: RoomTravelerSelectorViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.internal.fields.travelers.viewmodel.RoomTravelerSelectorViewModel$emitEffect$1", m123675f = "RoomTravelerSelectorViewModel.kt", m123676l = {711}, m123677m = "invokeSuspend")
    /* renamed from: np2.m$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f221497d;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC44540b f221499f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC44540b interfaceC44540b, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f221499f = interfaceC44540b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C55847m.this.new a(this.f221499f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f221497d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = C55847m.this._effect;
                InterfaceC44540b interfaceC44540b = this.f221499f;
                this.f221497d = 1;
                if (interfaceC5595d0.emit(interfaceC44540b, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: RoomTravelerSelectorViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.internal.fields.travelers.viewmodel.RoomTravelerSelectorViewModel$triggerAddButtonFocusRequest$1", m123675f = "RoomTravelerSelectorViewModel.kt", m123676l = {704}, m123677m = "invokeSuspend")
    /* renamed from: np2.m$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f221500d;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C55847m.this.new b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            b bVar;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f221500d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                LazyListState listState = C55847m.this.m174260v().getValue().getListState();
                int size = C55847m.this.m174260v().getValue().m166388i().size() - 1;
                this.f221500d = 1;
                bVar = this;
                if (LazyListState.m7693h(listState, size, 0, bVar, 2, null) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                bVar = this;
            }
            C55847m.this.m174251m(InterfaceC44540b.c.f178883a);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: RoomTravelerSelectorViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.internal.fields.travelers.viewmodel.RoomTravelerSelectorViewModel$triggerErrorFocusRequest$1", m123675f = "RoomTravelerSelectorViewModel.kt", m123676l = {697}, m123677m = "invokeSuspend")
    /* renamed from: np2.m$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f221502d;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C55847m.this.new c(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            c cVar;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f221502d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                LazyListState listState = C55847m.this.m174260v().getValue().getListState();
                this.f221502d = 1;
                cVar = this;
                if (LazyListState.m7693h(listState, 0, 0, cVar, 2, null) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                cVar = this;
            }
            C55847m.this.m174251m(InterfaceC44540b.d.f178884a);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C55847m(@NotNull EGDSRoomsTravelerSelectorFragment travelerSelector, @NotNull EGDSTravelerSelectorRoomFragment baseRoom, @NotNull SoftPackagesState softPackagesState, @NotNull InterfaceC74590v tracking, @NotNull InterfaceC84103o0 coroutineScope, boolean z14) {
        Intrinsics.checkNotNullParameter(travelerSelector, "travelerSelector");
        Intrinsics.checkNotNullParameter(baseRoom, "baseRoom");
        Intrinsics.checkNotNullParameter(softPackagesState, "softPackagesState");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.travelerSelector = travelerSelector;
        this.baseRoom = baseRoom;
        this.softPackagesState = softPackagesState;
        this.tracking = tracking;
        this.coroutineScope = coroutineScope;
        this.addingOneTypeOfInfantsOnly = z14;
        EGDSTravelerSelectorRoomFragment.InfantsInSeat infantsInSeat = baseRoom.getInfantsInSeat();
        this.defaultMaxCountInfantsInSeat = C85872a.m269599g(C85879h.m269632D(infantsInSeat != null ? infantsInSeat.getEGDSTravelerInfantFragment() : null));
        EGDSTravelerSelectorRoomFragment.InfantsOnLap infantsOnLap = baseRoom.getInfantsOnLap();
        this.defaultMaxCountInfantsOnLap = C85872a.m269599g(C85879h.m269632D(infantsOnLap != null ? infantsOnLap.getEGDSTravelerInfantFragment() : null));
        InterfaceC5595d0<InterfaceC44540b> interfaceC5595d0M25715b = C5609k0.m25715b(0, 0, null, 7, null);
        this._effect = interfaceC5595d0M25715b;
        InterfaceC53449i1<RoomTravelerSelectorState> interfaceC53449i1M167685f = C53513x2.m167685f(m174217E(), null, 2, null);
        this._state = interfaceC53449i1M167685f;
        this.effect = C5608k.m25676a(interfaceC5595d0M25715b);
        this.state = interfaceC53449i1M167685f;
    }

    /* renamed from: N */
    public static final Pair m174207N(C55847m c55847m, EGDSTravelerInfantFragment eGDSTravelerInfantFragment, EGDSTravelerInfantFragment eGDSTravelerInfantFragment2) {
        return TuplesKt.m122991a(c55847m.m174238a0(eGDSTravelerInfantFragment, c55847m.defaultMaxCountInfantsInSeat), c55847m.m174238a0(eGDSTravelerInfantFragment2, c55847m.defaultMaxCountInfantsOnLap));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: x */
    public static final Pair m174212x(C55847m c55847m, Ref.ObjectRef objectRef, EGDSTravelerInfantFragment eGDSTravelerInfantFragment, EGDSTravelerInfantFragment eGDSTravelerInfantFragment2) {
        return TuplesKt.m122991a(c55847m.m174237Z(eGDSTravelerInfantFragment, (EnumC55835a) objectRef.f160328d), c55847m.m174239b0(eGDSTravelerInfantFragment2, (EnumC55835a) objectRef.f160328d));
    }

    /* renamed from: A */
    public final ValidationCallback m174213A() {
        List<RoomState> listM166388i = this.state.getValue().m166388i();
        EGDSTravelersInputValidationFragment eGDSTravelersInputValidationFragmentM269631C = C85879h.m269631C(this.travelerSelector);
        List<RoomState> list = listM166388i;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((RoomState) it.next()).getAdults());
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it4 = list.iterator();
        while (it4.hasNext()) {
            arrayList2.add(((RoomState) it4.next()).getChildren());
        }
        ArrayList arrayList3 = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it5 = list.iterator();
        while (it5.hasNext()) {
            arrayList3.add(((RoomState) it5.next()).getInfantsOnLap());
        }
        return C41472b0.m130796c(eGDSTravelersInputValidationFragmentM269631C, arrayList, arrayList2, arrayList3);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004a  */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final mp2.ValidationCallback m174214B(java.util.List<mp2.RoomState> r8) {
        /*
            r7 = this;
            mp2.e r0 = new mp2.e
            r4 = 7
            r5 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            q10.s r1 = r7.travelerSelector
            java.util.List r1 = r1.m192850j()
            if (r1 == 0) goto L4a
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L18:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L3a
            java.lang.Object r3 = r1.next()
            r4 = r3
            q10.s$e r4 = (q10.EGDSRoomsTravelerSelectorFragment.Validation) r4
            l10.o r4 = r4.getEGDSInputValidationFragment()
            l10.n1 r4 = r4.getEGDSTravelersInputValidationFragment()
            if (r4 == 0) goto L34
            md0.nr0 r4 = r4.getType()
            goto L35
        L34:
            r4 = r2
        L35:
            md0.nr0 r5 = md0.nr0.f196550j
            if (r4 != r5) goto L18
            goto L3b
        L3a:
            r3 = r2
        L3b:
            q10.s$e r3 = (q10.EGDSRoomsTravelerSelectorFragment.Validation) r3
            if (r3 == 0) goto L4a
            l10.o r1 = r3.getEGDSInputValidationFragment()
            if (r1 == 0) goto L4a
            l10.n1 r1 = r1.getEGDSTravelersInputValidationFragment()
            goto L4b
        L4a:
            r1 = r2
        L4b:
            r3 = 2147483647(0x7fffffff, float:NaN)
            if (r1 == 0) goto L5b
            java.lang.Integer r4 = r1.getMaxCount()
            if (r4 == 0) goto L5b
            int r4 = r4.intValue()
            goto L5c
        L5b:
            r4 = r3
        L5c:
            hq2.v r5 = r7.softPackagesState
            java.lang.Integer r5 = r5.getMaxBookableTravelers()
            if (r5 == 0) goto L68
            int r3 = r5.intValue()
        L68:
            hq2.v r5 = r7.softPackagesState
            boolean r5 = yp2.C85881j.m269686h(r5)
            r6 = 1
            if (r5 == 0) goto L87
            if (r3 >= r4) goto L87
            int r8 = r7.m174231T(r8)
            if (r8 <= r3) goto L9b
            mp2.e r8 = new mp2.e
            hq2.v r7 = r7.softPackagesState
            java.lang.String r7 = r7.getMaxTravelersErrorMessage()
            md0.nr0 r0 = md0.nr0.f196550j
            r8.<init>(r6, r7, r0)
            return r8
        L87:
            int r7 = r7.m174231T(r8)
            if (r7 <= r4) goto L9b
            mp2.e r7 = new mp2.e
            if (r1 == 0) goto L95
            java.lang.String r2 = r1.getErrorMessage()
        L95:
            md0.nr0 r8 = md0.nr0.f196550j
            r7.<init>(r6, r2, r8)
            return r7
        L9b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: np2.C55847m.m174214B(java.util.List):mp2.e");
    }

    /* renamed from: C */
    public final ValidationCallback m174215C(List<RoomState> rooms) {
        ValidationCallback validationCallbackM174214B = m174214B(rooms);
        return validationCallbackM174214B.getShowValidationError() ? validationCallbackM174214B : new ValidationCallback(false, null, null, 7, null);
    }

    /* renamed from: D */
    public final List<RoomState> m174216D(List<EGDSRoomsTravelerSelectorFragment.Room> rooms) {
        EGDSTravelerChildrenFragment eGDSTravelerChildrenFragmentM269665n;
        EgdsButton egdsButton;
        ArrayList arrayList = new ArrayList();
        int i14 = 0;
        for (Object obj : rooms) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            EGDSRoomsTravelerSelectorFragment.Room room = (EGDSRoomsTravelerSelectorFragment.Room) obj;
            EGDSTravelerStepInputFragment eGDSTravelerStepInputFragmentM269660i = C85879h.m269660i(room);
            RoomState roomState = null;
            primary = null;
            String primary = null;
            roomState = null;
            if (eGDSTravelerStepInputFragmentM269660i != null && (eGDSTravelerChildrenFragmentM269665n = C85879h.m269665n(room)) != null) {
                EGDSTravelerInfantFragment eGDSTravelerInfantFragmentM269676y = C85879h.m269676y(room);
                EGDSTravelerInfantFragment eGDSTravelerInfantFragmentM269674w = C85879h.m269674w(room);
                String strM269639K = C85879h.m269639K(room.getEGDSTravelerSelectorRoomFragment(), i14);
                EGDSTravelerSelectorRoomFragment.RemoveRoomButton removeRoomButton = room.getEGDSTravelerSelectorRoomFragment().getRemoveRoomButton();
                if (removeRoomButton != null && (egdsButton = removeRoomButton.getEgdsButton()) != null) {
                    primary = egdsButton.getPrimary();
                }
                roomState = new RoomState(eGDSTravelerStepInputFragmentM269660i, eGDSTravelerChildrenFragmentM269665n, eGDSTravelerInfantFragmentM269676y, eGDSTravelerInfantFragmentM269674w, strM269639K, primary);
            }
            if (roomState != null) {
                arrayList.add(roomState);
            }
            i14 = i15;
        }
        return m174261w(arrayList);
    }

    /* renamed from: E */
    public final RoomTravelerSelectorState m174217E() {
        List<RoomState> listM174216D = m174216D(this.travelerSelector.m192848h());
        String title = this.travelerSelector.getTitle();
        String accessibility = this.travelerSelector.getCloseButton().getEgdsButton().getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        return new RoomTravelerSelectorState(new ToolbarState(title, accessibility), new AddButtonState(this.travelerSelector.getAddAnotherRoomButton().getEgdsButton().getPrimary(), m174227P(this.travelerSelector.m192848h().size())), this.travelerSelector.getDoneButton().getEgdsButton().getPrimary(), m174228Q(listM174216D.size()), listM174216D, m174215C(listM174216D), null, null, null, null, 960, null);
    }

    /* renamed from: F */
    public final void m174218F() {
        this.attemptToClose = true;
    }

    /* renamed from: G */
    public final void m174219G() {
        m174247i();
    }

    /* renamed from: H */
    public final void m174220H() {
        m174245g();
        m174247i();
    }

    /* renamed from: I */
    public final void m174221I(boolean isModal) {
        m174218F();
        if (m174249k()) {
            m174251m(new InterfaceC44540b.Close(m174253o()));
        } else {
            if (isModal) {
                return;
            }
            m174233V();
        }
    }

    /* renamed from: J */
    public final void m174222J() {
        m174246h();
        m174250l();
    }

    /* renamed from: K */
    public final void m174223K(int index) {
        m174224L(index);
        m174232U();
    }

    /* renamed from: L */
    public final void m174224L(int index) {
        EgdsButton egdsButton;
        EgdsButton.Analytics analytics;
        InterfaceC74590v interfaceC74590v = this.tracking;
        EGDSTravelerSelectorRoomFragment.RemoveRoomButton removeRoomButton = this.baseRoom.getRemoveRoomButton();
        C68042r.m213549l(interfaceC74590v, (removeRoomButton == null || (egdsButton = removeRoomButton.getEgdsButton()) == null || (analytics = egdsButton.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics());
        List<RoomState> listM166388i = this.state.getValue().m166388i();
        ArrayList arrayList = new ArrayList();
        int iM269599g = 0;
        int i14 = 0;
        for (Object obj : listM166388i) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            if (index != i14) {
                arrayList.add(obj);
            }
            i14 = i15;
        }
        ArrayList<RoomState> arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        int i16 = 0;
        for (Object obj2 : arrayList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                C41063f.m123537x();
            }
            arrayList2.add(RoomState.m166372b((RoomState) obj2, null, null, null, null, C85879h.m269639K(this.baseRoom, i16), null, 47, null));
            i16 = i17;
        }
        this._state.setValue(RoomTravelerSelectorState.m166380b(this.state.getValue(), null, AddButtonState.m166368b(this.state.getValue().getAddButtonState(), null, m174227P(arrayList2.size()), 1, null), null, m174228Q(arrayList2.size()), arrayList2, null, null, null, null, null, 997, null));
        m174249k();
        for (RoomState roomState : arrayList2) {
            iM269599g += C85872a.m269599g(C85879h.m269642N(roomState.getInfantsOnLap())) + C85872a.m269599g(C85879h.m269642N(roomState.getInfantsInSeat()));
        }
        if (iM269599g == 0) {
            m174243e0();
        }
    }

    /* renamed from: M */
    public final List<RoomState> m174225M(List<RoomState> rooms) {
        return m174230S(rooms, new Function2() { // from class: np2.l
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C55847m.m174207N(this.f221483d, (EGDSTravelerInfantFragment) obj, (EGDSTravelerInfantFragment) obj2);
            }
        });
    }

    /* renamed from: O */
    public final void m174226O(@NotNull RoomTravelerSelectionVMSavableState savableState) {
        Intrinsics.checkNotNullParameter(savableState, "savableState");
        this._state.setValue(RoomTravelerSelectorState.m166380b(this.state.getValue(), null, null, null, m174228Q(savableState.m174197c().size()), savableState.m174197c(), null, savableState.getListState(), null, null, null, 935, null));
        boolean attemptToClose = savableState.getAttemptToClose();
        this.attemptToClose = attemptToClose;
        if (attemptToClose) {
            m174249k();
        }
    }

    /* renamed from: P */
    public final boolean m174227P(int roomsCount) {
        Integer maxRoomCount = this.travelerSelector.getMaxRoomCount();
        return roomsCount < (maxRoomCount != null ? maxRoomCount.intValue() : 1);
    }

    /* renamed from: Q */
    public final boolean m174228Q(int roomCount) {
        return roomCount > 1;
    }

    /* renamed from: R */
    public final void m174229R() {
        Object type;
        EGDSInputValidationFragment eGDSInputValidationFragment;
        EGDSTravelersInputValidationFragment eGDSTravelersInputValidationFragment;
        EGDSTravelersInputValidationFragment.ErrorSummary errorSummary;
        EGDSErrorSummaryFragment eGDSErrorSummaryFragment;
        EGDSErrorSummaryFragment.ImpressionAnalytics impressionAnalytics;
        ClientSideImpressionEventAnalyticsFragment clientSideImpressionEventAnalyticsFragment;
        Object next;
        List<EGDSRoomsTravelerSelectorFragment.Validation> listM192850j = this.travelerSelector.m192850j();
        if (listM192850j != null) {
            Iterator<T> it = listM192850j.iterator();
            do {
                if (!it.hasNext()) {
                    break;
                }
                next = it.next();
                EGDSTravelersInputValidationFragment eGDSTravelersInputValidationFragment2 = ((EGDSRoomsTravelerSelectorFragment.Validation) next).getEGDSInputValidationFragment().getEGDSTravelersInputValidationFragment();
                type = eGDSTravelersInputValidationFragment2 != null ? eGDSTravelersInputValidationFragment2.getType() : null;
                if (type == nr0.f196547g) {
                    break;
                }
            } while (type != nr0.f196550j);
            type = next;
            EGDSRoomsTravelerSelectorFragment.Validation validation = (EGDSRoomsTravelerSelectorFragment.Validation) type;
            if (validation == null || (eGDSInputValidationFragment = validation.getEGDSInputValidationFragment()) == null || (eGDSTravelersInputValidationFragment = eGDSInputValidationFragment.getEGDSTravelersInputValidationFragment()) == null || (errorSummary = eGDSTravelersInputValidationFragment.getErrorSummary()) == null || (eGDSErrorSummaryFragment = errorSummary.getEGDSErrorSummaryFragment()) == null || (impressionAnalytics = eGDSErrorSummaryFragment.getImpressionAnalytics()) == null || (clientSideImpressionEventAnalyticsFragment = impressionAnalytics.getClientSideImpressionEventAnalyticsFragment()) == null) {
                return;
            }
            InterfaceC74590v interfaceC74590v = this.tracking;
            String referrerId = clientSideImpressionEventAnalyticsFragment.getReferrerId();
            String linkName = clientSideImpressionEventAnalyticsFragment.getLinkName();
            if (linkName == null) {
                linkName = "";
            }
            C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics(linkName, referrerId, vr0.f205001h));
        }
    }

    /* renamed from: S */
    public final List<RoomState> m174230S(List<RoomState> list, Function2<? super EGDSTravelerInfantFragment, ? super EGDSTravelerInfantFragment, Pair<EGDSTravelerInfantFragment, EGDSTravelerInfantFragment>> function2) {
        List<RoomState> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (RoomState roomState : list2) {
            Pair<EGDSTravelerInfantFragment, EGDSTravelerInfantFragment> pairInvoke = function2.invoke(roomState.getInfantsInSeat(), roomState.getInfantsOnLap());
            arrayList.add(RoomState.m166372b(roomState, null, null, pairInvoke.m122968b(), pairInvoke.m122967a(), null, null, 51, null));
        }
        return arrayList;
    }

    /* renamed from: T */
    public final int m174231T(List<RoomState> list) {
        int value = 0;
        for (RoomState roomState : list) {
            value = value + roomState.getAdults().getValue() + roomState.getChildren().m192645d().size();
            EGDSTravelerInfantFragment infantsInSeat = roomState.getInfantsInSeat();
            if (infantsInSeat != null) {
                value += infantsInSeat.m192707d().size();
            }
            EGDSTravelerInfantFragment infantsOnLap = roomState.getInfantsOnLap();
            if (infantsOnLap != null) {
                value += infantsOnLap.m192707d().size();
            }
        }
        return value;
    }

    /* renamed from: U */
    public final void m174232U() {
        C84086k.m264625d(this.coroutineScope, null, null, new b(null), 3, null);
    }

    /* renamed from: V */
    public final void m174233V() {
        C84086k.m264625d(this.coroutineScope, null, null, new c(null), 3, null);
    }

    /* renamed from: W */
    public final void m174234W(EGDSTravelerStepInputFragment adults, int index) {
        InterfaceC53449i1<RoomTravelerSelectorState> interfaceC53449i1 = this._state;
        RoomTravelerSelectorState value = this.state.getValue();
        List listT1 = CollectionsKt.m123358t1(this.state.getValue().m166388i());
        listT1.set(index, RoomState.m166372b((RoomState) listT1.get(index), adults, null, null, null, null, null, 62, null));
        Unit unit = Unit.f159932a;
        interfaceC53449i1.setValue(RoomTravelerSelectorState.m166380b(value, null, null, null, false, listT1, null, null, null, null, null, 1007, null));
        m174249k();
    }

    /* renamed from: X */
    public final void m174235X() {
        EGDSTravelersInputValidationFragment eGDSTravelersInputValidationFragmentM269663l;
        if (m174254p() == 0 || (eGDSTravelersInputValidationFragmentM269663l = C85879h.m269663l(this.travelerSelector)) == null) {
            return;
        }
        List<RoomState> listM166388i = this.state.getValue().m166388i();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM166388i, 10));
        for (RoomState roomState : listM166388i) {
            Pair<List<Option>, List<String>> pairM174256r = m174256r(roomState.getChildren().m192645d(), eGDSTravelersInputValidationFragmentM269663l);
            EGDSTravelerInfantFragment infantsOnLap = roomState.getInfantsOnLap();
            List<EGDSTravelerInfantFragment.Age> listM192707d = null;
            Pair<List<Option>, List<String>> pairM174258t = m174258t(infantsOnLap != null ? infantsOnLap.m192707d() : null, eGDSTravelersInputValidationFragmentM269663l);
            EGDSTravelerInfantFragment infantsInSeat = roomState.getInfantsInSeat();
            if (infantsInSeat != null) {
                listM192707d = infantsInSeat.m192707d();
            }
            arrayList.add(m174262y(roomState, new AllChildrenSelectedAgesWithErrors(pairM174256r, pairM174258t, m174258t(listM192707d, eGDSTravelersInputValidationFragmentM269663l))));
        }
        this._state.setValue(RoomTravelerSelectorState.m166380b(this.state.getValue(), null, null, null, false, arrayList, null, null, null, null, null, 1007, null));
    }

    /* renamed from: Y */
    public final void m174236Y(EGDSTravelerChildrenFragment children, int index) {
        if (m174254p() == 0) {
            this.attemptToClose = false;
        }
        InterfaceC53449i1<RoomTravelerSelectorState> interfaceC53449i1 = this._state;
        RoomTravelerSelectorState value = this.state.getValue();
        List listT1 = CollectionsKt.m123358t1(this.state.getValue().m166388i());
        listT1.set(index, RoomState.m166372b((RoomState) listT1.get(index), null, children, null, null, null, null, 61, null));
        Unit unit = Unit.f159932a;
        interfaceC53449i1.setValue(RoomTravelerSelectorState.m166380b(value, null, null, null, false, listT1, null, null, null, null, null, 1007, null));
        m174249k();
    }

    /* renamed from: Z */
    public final EGDSTravelerInfantFragment m174237Z(EGDSTravelerInfantFragment infantsInSeat, EnumC55835a addedInfantType) {
        if (infantsInSeat == null) {
            return null;
        }
        return m174238a0(infantsInSeat, (this.addingOneTypeOfInfantsOnly && addedInfantType == EnumC55835a.f221441d) ? 0 : this.defaultMaxCountInfantsInSeat);
    }

    /* renamed from: a0 */
    public final EGDSTravelerInfantFragment m174238a0(EGDSTravelerInfantFragment infant, int value) {
        if (infant == null) {
            return null;
        }
        EGDSTravelerInfantFragment.Count count = infant.getCount();
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment = infant.getCount().getEGDSTravelerStepInputFragment();
        return EGDSTravelerInfantFragment.m192704b(infant, null, null, EGDSTravelerInfantFragment.Count.m192713b(count, null, eGDSTravelerStepInputFragment != null ? eGDSTravelerStepInputFragment.m192889a((6655 & 1) != 0 ? eGDSTravelerStepInputFragment.decreaseAnalytics : null, (6655 & 2) != 0 ? eGDSTravelerStepInputFragment.decreaseText : null, (6655 & 4) != 0 ? eGDSTravelerStepInputFragment.decreaseTextTemplate : null, (6655 & 8) != 0 ? eGDSTravelerStepInputFragment.egdsElementId : null, (6655 & 16) != 0 ? eGDSTravelerStepInputFragment.increaseAnalytics : null, (6655 & 32) != 0 ? eGDSTravelerStepInputFragment.increaseText : null, (6655 & 64) != 0 ? eGDSTravelerStepInputFragment.increaseTextTemplate : null, (6655 & 128) != 0 ? eGDSTravelerStepInputFragment.key : null, (6655 & 256) != 0 ? eGDSTravelerStepInputFragment.label : null, (6655 & 512) != 0 ? eGDSTravelerStepInputFragment.max : Integer.valueOf(value), (6655 & 1024) != 0 ? eGDSTravelerStepInputFragment.min : null, (6655 & 2048) != 0 ? eGDSTravelerStepInputFragment.step : 0, (6655 & 4096) != 0 ? eGDSTravelerStepInputFragment.subLabel : null, (6655 & Segment.SIZE) != 0 ? eGDSTravelerStepInputFragment.value : 0) : null, 1, null), 3, null);
    }

    /* renamed from: b0 */
    public final EGDSTravelerInfantFragment m174239b0(EGDSTravelerInfantFragment infantsOnLap, EnumC55835a addedInfantType) {
        if (infantsOnLap == null) {
            return null;
        }
        return m174238a0(infantsOnLap, (this.addingOneTypeOfInfantsOnly && addedInfantType == EnumC55835a.f221442e) ? 0 : this.defaultMaxCountInfantsOnLap);
    }

    /* renamed from: c0 */
    public final void m174240c0(EGDSTravelerInfantFragment infantsInSeat, int index) {
        if (m174254p() == 0) {
            this.attemptToClose = false;
        }
        InterfaceC53449i1<RoomTravelerSelectorState> interfaceC53449i1 = this._state;
        RoomTravelerSelectorState value = this.state.getValue();
        List listT1 = CollectionsKt.m123358t1(this.state.getValue().m166388i());
        listT1.set(index, RoomState.m166372b((RoomState) listT1.get(index), null, null, null, infantsInSeat, null, null, 55, null));
        Unit unit = Unit.f159932a;
        interfaceC53449i1.setValue(RoomTravelerSelectorState.m166380b(value, null, null, null, false, listT1, null, null, null, null, null, 1007, null));
        m174249k();
        if (C85872a.m269599g(C85879h.m269642N(infantsInSeat)) <= 1) {
            m174243e0();
        }
    }

    /* renamed from: d0 */
    public final void m174241d0(EGDSTravelerInfantFragment infantsOnLap, int index) {
        if (m174254p() == 0) {
            this.attemptToClose = false;
        }
        InterfaceC53449i1<RoomTravelerSelectorState> interfaceC53449i1 = this._state;
        RoomTravelerSelectorState value = this.state.getValue();
        List listT1 = CollectionsKt.m123358t1(this.state.getValue().m166388i());
        listT1.set(index, RoomState.m166372b((RoomState) listT1.get(index), null, null, infantsOnLap, null, null, null, 59, null));
        Unit unit = Unit.f159932a;
        interfaceC53449i1.setValue(RoomTravelerSelectorState.m166380b(value, null, null, null, false, listT1, null, null, null, null, null, 1007, null));
        m174249k();
        if (C85872a.m269599g(C85879h.m269642N(infantsOnLap)) <= 1) {
            m174243e0();
        }
    }

    /* renamed from: e */
    public final void m174242e(@NotNull InterfaceC44539a action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (Intrinsics.m123810e(action, InterfaceC44539a.c.f178869a)) {
            m174220H();
            return;
        }
        if (action instanceof InterfaceC44539a.OnDismissed) {
            m174221I(((InterfaceC44539a.OnDismissed) action).getIsModal());
            return;
        }
        if (Intrinsics.m123810e(action, InterfaceC44539a.b.f178868a)) {
            m174219G();
            return;
        }
        if (Intrinsics.m123810e(action, InterfaceC44539a.e.f178871a)) {
            m174222J();
            return;
        }
        if (action instanceof InterfaceC44539a.OnRemoveRoomClicked) {
            m174223K(((InterfaceC44539a.OnRemoveRoomClicked) action).getIndex());
            return;
        }
        if (action instanceof InterfaceC44539a.UpdateAdultsInRoom) {
            InterfaceC44539a.UpdateAdultsInRoom updateAdultsInRoom = (InterfaceC44539a.UpdateAdultsInRoom) action;
            m174234W(updateAdultsInRoom.getAdults(), updateAdultsInRoom.getIndex());
            return;
        }
        if (action instanceof InterfaceC44539a.UpdateChildrenInRoom) {
            InterfaceC44539a.UpdateChildrenInRoom updateChildrenInRoom = (InterfaceC44539a.UpdateChildrenInRoom) action;
            m174236Y(updateChildrenInRoom.getChildren(), updateChildrenInRoom.getIndex());
            return;
        }
        if (action instanceof InterfaceC44539a.UpdateInfantsInSeat) {
            InterfaceC44539a.UpdateInfantsInSeat updateInfantsInSeat = (InterfaceC44539a.UpdateInfantsInSeat) action;
            m174240c0(updateInfantsInSeat.getInfantsInSeat(), updateInfantsInSeat.getIndex());
        } else if (action instanceof InterfaceC44539a.UpdateInfantsOnLap) {
            InterfaceC44539a.UpdateInfantsOnLap updateInfantsOnLap = (InterfaceC44539a.UpdateInfantsOnLap) action;
            m174241d0(updateInfantsOnLap.getInfantsOnLap(), updateInfantsOnLap.getIndex());
        } else {
            if (!Intrinsics.m123810e(action, InterfaceC44539a.a.f178867a)) {
                throw new NoWhenBranchMatchedException();
            }
            m174244f();
        }
    }

    /* renamed from: e0 */
    public final void m174243e0() {
        this._state.setValue(RoomTravelerSelectorState.m166380b(this.state.getValue(), null, null, null, false, m174261w(this.state.getValue().m166388i()), null, null, null, null, null, 1007, null));
    }

    /* renamed from: f */
    public final void m174244f() {
        Integer maxRoomCount = this.travelerSelector.getMaxRoomCount();
        if (maxRoomCount != null) {
            int iIntValue = maxRoomCount.intValue();
            List<RoomState> listM166388i = this.state.getValue().m166388i();
            if (listM166388i.isEmpty() || listM166388i.size() >= iIntValue) {
                return;
            }
            InterfaceC74590v interfaceC74590v = this.tracking;
            EgdsButton.Analytics analytics = this.travelerSelector.getAddAnotherRoomButton().getEgdsButton().getAnalytics();
            C68042r.m213549l(interfaceC74590v, analytics != null ? analytics.getClientSideAnalytics() : null);
            this._state.setValue(RoomTravelerSelectorState.m166380b(this.state.getValue(), null, AddButtonState.m166368b(this.state.getValue().getAddButtonState(), null, m174227P(listM166388i.size() + 1), 1, null), null, m174228Q(listM166388i.size() + 1), CollectionsKt.m123320W0(listM166388i, m174248j(listM166388i.size(), (RoomState) CollectionsKt.m123361v0(listM166388i))), null, null, null, null, null, 997, null));
            m174249k();
        }
    }

    /* renamed from: g */
    public final void m174245g() {
        InterfaceC74590v interfaceC74590v = this.tracking;
        EgdsButton.Analytics analytics = this.travelerSelector.getCloseButton().getEgdsButton().getAnalytics();
        C68042r.m213549l(interfaceC74590v, analytics != null ? analytics.getClientSideAnalytics() : null);
    }

    /* renamed from: h */
    public final void m174246h() {
        InterfaceC74590v interfaceC74590v = this.tracking;
        EgdsButton.Analytics analytics = this.travelerSelector.getDoneButton().getEgdsButton().getAnalytics();
        C68042r.m213549l(interfaceC74590v, analytics != null ? analytics.getClientSideAnalytics() : null);
    }

    /* renamed from: i */
    public final void m174247i() {
        m174218F();
        if (m174249k()) {
            m174251m(new InterfaceC44540b.Close(m174253o()));
        } else {
            m174233V();
        }
    }

    /* renamed from: j */
    public final RoomState m174248j(int index, RoomState baseRoom) {
        EGDSTravelerStepInputFragment adults = baseRoom.getAdults();
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragmentM192889a = adults.m192889a((6655 & 1) != 0 ? adults.decreaseAnalytics : null, (6655 & 2) != 0 ? adults.decreaseText : null, (6655 & 4) != 0 ? adults.decreaseTextTemplate : null, (6655 & 8) != 0 ? adults.egdsElementId : null, (6655 & 16) != 0 ? adults.increaseAnalytics : null, (6655 & 32) != 0 ? adults.increaseText : null, (6655 & 64) != 0 ? adults.increaseTextTemplate : null, (6655 & 128) != 0 ? adults.key : null, (6655 & 256) != 0 ? adults.label : null, (6655 & 512) != 0 ? adults.max : null, (6655 & 1024) != 0 ? adults.min : null, (6655 & 2048) != 0 ? adults.step : 0, (6655 & 4096) != 0 ? adults.subLabel : null, (6655 & Segment.SIZE) != 0 ? adults.value : 1);
        EGDSTravelerChildrenFragment eGDSTravelerChildrenFragmentM130820l = C41508n0.m130820l(baseRoom.getChildren(), 0, null, null, 12, null);
        EGDSTravelerInfantFragment infantsInSeat = baseRoom.getInfantsInSeat();
        EGDSTravelerInfantFragment eGDSTravelerInfantFragmentM130835l = infantsInSeat != null ? C41523s0.m130835l(infantsInSeat, 0, null, null, 12, null) : null;
        EGDSTravelerInfantFragment infantsOnLap = baseRoom.getInfantsOnLap();
        return new RoomState(eGDSTravelerStepInputFragmentM192889a, eGDSTravelerChildrenFragmentM130820l, infantsOnLap != null ? C41523s0.m130835l(infantsOnLap, 0, null, null, 12, null) : null, eGDSTravelerInfantFragmentM130835l, C85879h.m269639K(this.baseRoom, index), baseRoom.getRemoveRoomButtonTitle());
    }

    /* renamed from: k */
    public final boolean m174249k() {
        ValidationCallback validationCallback;
        ValidationCallback validationCallbackM174214B = m174214B(this.state.getValue().m166388i());
        ValidationCallback validationCallbackM174255q = this.attemptToClose ? m174255q() : new ValidationCallback(false, null, null, 7, null);
        ValidationCallback validationCallbackM174213A = m174213A();
        ValidationCallback validationCallbackM174263z = m174263z();
        boolean z14 = (validationCallbackM174214B.getShowValidationError() || validationCallbackM174255q.getShowValidationError() || validationCallbackM174213A.getShowValidationError() || validationCallbackM174263z.getShowValidationError()) ? false : true;
        if (z14) {
            this._state.setValue(RoomTravelerSelectorState.m166380b(this.state.getValue(), null, null, null, false, null, new ValidationCallback(false, null, null, 7, null), null, null, null, null, 991, null));
            return z14;
        }
        if (!this.state.getValue().getValidationErrorSummary().getShowValidationError()) {
            m174229R();
        }
        if (validationCallbackM174255q.getShowValidationError()) {
            m174235X();
            validationCallback = validationCallbackM174255q;
        } else {
            validationCallback = validationCallbackM174214B.getShowValidationError() ? validationCallbackM174214B : validationCallbackM174213A.getShowValidationError() ? validationCallbackM174213A : validationCallbackM174263z.getShowValidationError() ? validationCallbackM174263z : new ValidationCallback(false, null, null, 7, null);
        }
        this._state.setValue(RoomTravelerSelectorState.m166380b(this.state.getValue(), null, null, null, false, null, validationCallback, null, null, null, null, 991, null));
        return z14;
    }

    /* renamed from: l */
    public final void m174250l() {
        m174218F();
        if (m174249k()) {
            m174251m(new InterfaceC44540b.Done(m174253o()));
        } else {
            m174233V();
        }
    }

    /* renamed from: m */
    public final void m174251m(InterfaceC44540b effect) {
        C84086k.m264625d(this.coroutineScope, null, null, new a(effect, null), 3, null);
    }

    /* renamed from: n */
    public final ValidationCallback m174252n(EGDSTravelersInputValidationFragment eGDSTravelersInputValidationFragment, int errorCount) {
        EGDSErrorSummaryFragment eGDSErrorSummaryFragment;
        EGDSErrorSummaryFragment.HeadingTemplate headingTemplate;
        EgdsLocalizedText egdsLocalizedText;
        EgdsCardinalLocalizedText egdsCardinalLocalizedText;
        List<EgdsCardinalLocalizedText.Template> listM88236e;
        String strM130407J;
        Object next;
        CardinalTemplate cardinalTemplate;
        String template;
        ValidationCallback validationCallback = new ValidationCallback(false, null, null, 7, null);
        EGDSTravelersInputValidationFragment.ErrorSummary errorSummary = eGDSTravelersInputValidationFragment.getErrorSummary();
        if (errorSummary == null || (eGDSErrorSummaryFragment = errorSummary.getEGDSErrorSummaryFragment()) == null || (headingTemplate = eGDSErrorSummaryFragment.getHeadingTemplate()) == null || (egdsLocalizedText = headingTemplate.getEgdsLocalizedText()) == null || (egdsCardinalLocalizedText = egdsLocalizedText.getEgdsCardinalLocalizedText()) == null || (listM88236e = egdsCardinalLocalizedText.m88236e()) == null) {
            return validationCallback;
        }
        kr2 kr2VarM269606c = C85874c.m269606c(errorCount);
        Iterator<T> it = listM88236e.iterator();
        while (true) {
            strM130407J = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((EgdsCardinalLocalizedText.Template) next).getCardinalTemplate().getCategory() == kr2VarM269606c) {
                break;
            }
        }
        EgdsCardinalLocalizedText.Template template2 = (EgdsCardinalLocalizedText.Template) next;
        if (template2 != null && (cardinalTemplate = template2.getCardinalTemplate()) != null && (template = cardinalTemplate.getTemplate()) != null) {
            strM130407J = C41405k.m130407J(template, "${errorCount}", String.valueOf(errorCount), false, 4, null);
        }
        return new ValidationCallback(true, strM130407J, nr0.f196547g);
    }

    /* renamed from: o */
    public final EGDSRoomsTravelerSelectorFragment m174253o() {
        return C55848n.m174265b(m174225M(this.state.getValue().m166388i()), this.travelerSelector, this.baseRoom);
    }

    /* renamed from: p */
    public final int m174254p() {
        List<EGDSTravelerInfantFragment.Age> listM192707d;
        List<EGDSTravelerInfantFragment.Age> listM192707d2;
        ArrayList arrayList = new ArrayList();
        for (RoomState roomState : this.state.getValue().m166388i()) {
            Iterator<T> it = roomState.getChildren().m192645d().iterator();
            while (it.hasNext()) {
                EGDSBasicOptionFragment eGDSBasicOptionFragmentM269668q = C85879h.m269668q((EGDSTravelerChildrenFragment.Age) it.next());
                if (eGDSBasicOptionFragmentM269668q != null) {
                    arrayList.add(eGDSBasicOptionFragmentM269668q.getValue());
                }
            }
            EGDSTravelerInfantFragment infantsOnLap = roomState.getInfantsOnLap();
            if (infantsOnLap != null && (listM192707d2 = infantsOnLap.m192707d()) != null) {
                Iterator<T> it4 = listM192707d2.iterator();
                while (it4.hasNext()) {
                    EGDSBasicOptionFragment eGDSBasicOptionFragmentM269669r = C85879h.m269669r((EGDSTravelerInfantFragment.Age) it4.next());
                    if (eGDSBasicOptionFragmentM269669r != null) {
                        arrayList.add(eGDSBasicOptionFragmentM269669r.getValue());
                    }
                }
            }
            EGDSTravelerInfantFragment infantsInSeat = roomState.getInfantsInSeat();
            if (infantsInSeat != null && (listM192707d = infantsInSeat.m192707d()) != null) {
                Iterator<T> it5 = listM192707d.iterator();
                while (it5.hasNext()) {
                    EGDSBasicOptionFragment eGDSBasicOptionFragmentM269669r2 = C85879h.m269669r((EGDSTravelerInfantFragment.Age) it5.next());
                    if (eGDSBasicOptionFragmentM269669r2 != null) {
                        arrayList.add(eGDSBasicOptionFragmentM269669r2.getValue());
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            String str = (String) obj;
            if (Intrinsics.m123810e(str, "default") || Intrinsics.m123810e(str, "default")) {
                arrayList2.add(obj);
            }
        }
        return arrayList2.size();
    }

    /* renamed from: q */
    public final ValidationCallback m174255q() {
        List<EGDSRoomsTravelerSelectorFragment.Validation> listM192850j;
        Object obj;
        EGDSInputValidationFragment eGDSInputValidationFragment;
        EGDSTravelersInputValidationFragment eGDSTravelersInputValidationFragment;
        ValidationCallback validationCallback = new ValidationCallback(false, null, null, 7, null);
        int iM174254p = m174254p();
        if (iM174254p != 0 && (listM192850j = this.travelerSelector.m192850j()) != null) {
            Iterator<T> it = listM192850j.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                EGDSTravelersInputValidationFragment eGDSTravelersInputValidationFragment2 = ((EGDSRoomsTravelerSelectorFragment.Validation) next).getEGDSInputValidationFragment().getEGDSTravelersInputValidationFragment();
                if ((eGDSTravelersInputValidationFragment2 != null ? eGDSTravelersInputValidationFragment2.getType() : null) == nr0.f196547g) {
                    obj = next;
                    break;
                }
            }
            EGDSRoomsTravelerSelectorFragment.Validation validation = (EGDSRoomsTravelerSelectorFragment.Validation) obj;
            if (validation != null && (eGDSInputValidationFragment = validation.getEGDSInputValidationFragment()) != null && (eGDSTravelersInputValidationFragment = eGDSInputValidationFragment.getEGDSTravelersInputValidationFragment()) != null) {
                return m174252n(eGDSTravelersInputValidationFragment, iM174254p);
            }
        }
        return validationCallback;
    }

    /* renamed from: r */
    public final Pair<List<Option>, List<String>> m174256r(List<EGDSTravelerChildrenFragment.Age> ages, EGDSTravelersInputValidationFragment validation) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = ages.iterator();
        while (it.hasNext()) {
            EGDSBasicOptionFragment eGDSBasicOptionFragmentM269671t = C85879h.m269671t((EGDSTravelerChildrenFragment.Age) it.next());
            if (eGDSBasicOptionFragmentM269671t != null) {
                arrayList.add(new Option(eGDSBasicOptionFragmentM269671t.getLabel(), eGDSBasicOptionFragmentM269671t.getValue()));
                arrayList2.add(Intrinsics.m123810e(eGDSBasicOptionFragmentM269671t.getLabel(), "-1") ? validation.getErrorMessage() : "");
            }
        }
        return TuplesKt.m122991a(arrayList, arrayList2);
    }

    @NotNull
    /* renamed from: s */
    public final InterfaceC5604i<InterfaceC44540b> m174257s() {
        return this.effect;
    }

    /* renamed from: t */
    public final Pair<List<Option>, List<String>> m174258t(List<EGDSTravelerInfantFragment.Age> ages, EGDSTravelersInputValidationFragment validation) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (ages != null) {
            Iterator<T> it = ages.iterator();
            while (it.hasNext()) {
                EGDSBasicOptionFragment eGDSBasicOptionFragmentM269672u = C85879h.m269672u((EGDSTravelerInfantFragment.Age) it.next());
                if (eGDSBasicOptionFragmentM269672u != null) {
                    arrayList.add(new Option(eGDSBasicOptionFragmentM269672u.getLabel(), eGDSBasicOptionFragmentM269672u.getValue()));
                    arrayList2.add(Intrinsics.m123810e(eGDSBasicOptionFragmentM269672u.getLabel(), "-1") ? validation.getErrorMessage() : "");
                }
            }
        }
        return TuplesKt.m122991a(arrayList, arrayList2);
    }

    @NotNull
    /* renamed from: u */
    public final RoomTravelerSelectionVMSavableState m174259u() {
        return new RoomTravelerSelectionVMSavableState(this.state.getValue().m166388i(), this.attemptToClose, this.state.getValue().getListState());
    }

    @NotNull
    /* renamed from: v */
    public final InterfaceC53426d3<RoomTravelerSelectorState> m174260v() {
        return this.state;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [T, np2.a] */
    /* JADX WARN: Type inference failed for: r2v7, types: [T, np2.a] */
    /* renamed from: w */
    public final List<RoomState> m174261w(List<RoomState> rooms) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        for (RoomState roomState : rooms) {
            if (C85872a.m269599g(C85879h.m269642N(roomState.getInfantsInSeat())) > 0) {
                objectRef.f160328d = EnumC55835a.f221442e;
            } else if (C85872a.m269599g(C85879h.m269642N(roomState.getInfantsOnLap())) > 0) {
                objectRef.f160328d = EnumC55835a.f221441d;
            }
        }
        return m174230S(rooms, new Function2() { // from class: np2.k
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C55847m.m174212x(this.f221481d, objectRef, (EGDSTravelerInfantFragment) obj, (EGDSTravelerInfantFragment) obj2);
            }
        });
    }

    /* renamed from: y */
    public final RoomState m174262y(RoomState room, AllChildrenSelectedAgesWithErrors allChildrenErrors) {
        EGDSTravelerChildrenFragment eGDSTravelerChildrenFragmentM130819k = C41508n0.m130819k(room.getChildren(), C85872a.m269599g(C85879h.m269641M(room.getChildren())), allChildrenErrors.m174139a().m122971f(), allChildrenErrors.m174139a().m122970e());
        EGDSTravelerInfantFragment infantsInSeat = room.getInfantsInSeat();
        EGDSTravelerInfantFragment eGDSTravelerInfantFragmentM130834k = infantsInSeat != null ? C41523s0.m130834k(infantsInSeat, C85872a.m269599g(C85879h.m269642N(infantsInSeat)), allChildrenErrors.m174140b().m122971f(), allChildrenErrors.m174140b().m122970e()) : null;
        EGDSTravelerInfantFragment infantsOnLap = room.getInfantsOnLap();
        return RoomState.m166372b(room, null, eGDSTravelerChildrenFragmentM130819k, infantsOnLap != null ? C41523s0.m130834k(infantsOnLap, C85872a.m269599g(C85879h.m269642N(infantsOnLap)), allChildrenErrors.m174141c().m122971f(), allChildrenErrors.m174141c().m122970e()) : null, eGDSTravelerInfantFragmentM130834k, null, null, 49, null);
    }

    /* renamed from: z */
    public final ValidationCallback m174263z() {
        List<RoomState> listM166388i = this.state.getValue().m166388i();
        EGDSTravelersInputValidationFragment eGDSTravelersInputValidationFragmentM269629A = C85879h.m269629A(this.travelerSelector);
        List<RoomState> list = listM166388i;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((RoomState) it.next()).getAdults());
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it4 = list.iterator();
        while (it4.hasNext()) {
            arrayList2.add(((RoomState) it4.next()).getChildren());
        }
        ArrayList arrayList3 = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it5 = list.iterator();
        while (it5.hasNext()) {
            arrayList3.add(((RoomState) it5.next()).getInfantsInSeat());
        }
        return C41472b0.m130795b(eGDSTravelersInputValidationFragmentM269629A, arrayList, arrayList2, arrayList3);
    }

    public /* synthetic */ C55847m(EGDSRoomsTravelerSelectorFragment eGDSRoomsTravelerSelectorFragment, EGDSTravelerSelectorRoomFragment eGDSTravelerSelectorRoomFragment, SoftPackagesState softPackagesState, InterfaceC74590v interfaceC74590v, InterfaceC84103o0 interfaceC84103o0, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(eGDSRoomsTravelerSelectorFragment, eGDSTravelerSelectorRoomFragment, (i14 & 4) != 0 ? new SoftPackagesState(null, null, null, null, null, null, null, 127, null) : softPackagesState, interfaceC74590v, interfaceC84103o0, (i14 & 32) != 0 ? true : z14);
    }
}
