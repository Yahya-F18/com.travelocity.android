package gb2;

import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2738f2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expedia.bookings.utils.Constants;
import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import db2.AbstractC21564u;
import db2.C21563t;
import du3.C23268a;
import eb2.AbstractC24458p;
import eb2.C24447j;
import eb2.C24462t;
import eb2.InterfaceC24461s;
import eb2.OpenSaveToTripDrawerAction;
import gb2.C29262r0;
import ge.EgdsHeading;
import ge.EgdsStylizedText;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kb2.AbstractC39090m;
import kb2.C39096n1;
import kb2.DescriptiveSheetButton;
import kb2.DescriptiveSheetToolbar;
import kb2.SavedTripSummarySectionViewData;
import kb2.TripsButtonVM;
import kb2.TripsImageVM;
import kb2.TripsSaveCohesionSheetViewData;
import kb2.TripsToolbarActionItem;
import kb2.TripsToolbarVM;
import kb2.TripsViewData;
import ke.UisPrimeClientSideAnalytics;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.ShareDestinationContextInput;
import md0.sk3;
import md0.sn3;
import md0.um0;
import md0.vr0;
import md0.xx1;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EGDSImageAttributes;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62199a;
import qc3.EnumC62202d;
import qc3.EnumC62203e;
import qq1.C62919e0;
import qq1.C62931l;
import qr1.C62959d;
import re.EgdsStylizedTextFragment;
import rz2.C66903q;
import s30.SavedTripSummarySection;
import s30.TripsView;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import sq2.C69565c;
import sq2.SocialShareActionArgument;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tv2.C74237f0;
import tv2.C74245j0;
import tv2.C74250m;
import tz2.InterfaceC74575g;
import tz2.InterfaceC74590v;
import vj0.InterfaceC77835d;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import za2.ClientSideImpressionAnalytics;
import za2.EgUisMicroMessage;
import za3.C87004d;
import zz2.C89027h;

/* compiled from: TripSaveCohesionBottomSheet.kt */
@Metadata(m122959d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u009e\u0001\u0010\u0016\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2#\b\u0002\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\t0\u000b2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001aD\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00182#\u0010\u001c\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u001a¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\t0\u000bH\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u009d\u0001\u0010*\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(H\u0007¢\u0006\u0004\b*\u0010+\u001a%\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020.*\b\u0012\u0004\u0012\u00020-0,H\u0002¢\u0006\u0004\b/\u00100\u001aD\u00101\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00182#\u0010\u001c\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u001a¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\t0\u000bH\u0000¢\u0006\u0004\b1\u0010\u001e\u001aR\u00102\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2#\u0010\u001c\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u001a¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\t0\u000bH\u0000¢\u0006\u0004\b2\u00103\u001ay\u00104\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b4\u00105\u001aY\u00108\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\u00107\u001a\u0004\u0018\u0001062\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b8\u00109\u001a=\u0010;\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010:\u001a\u0004\u0018\u0001062\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b;\u0010<\u001a-\u0010>\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010=\u001a\u00020\u00042\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b>\u0010?\u001a\u001f\u0010@\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010=\u001a\u00020\u0004H\u0003¢\u0006\u0004\b@\u0010A\u001a\u0017\u0010D\u001a\u00020\t2\u0006\u0010C\u001a\u00020BH\u0003¢\u0006\u0004\bD\u0010E\u001a-\u0010F\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010=\u001a\u00020\u00042\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\bF\u0010?\u001a5\u0010G\u001a\u00020\t2\b\u0010:\u001a\u0004\u0018\u0001062\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\bG\u0010H\u001a3\u0010L\u001a\u00020\t2\u0006\u0010J\u001a\u00020I2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010K\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\bL\u0010M\u001a\u000f\u0010O\u001a\u00020NH\u0003¢\u0006\u0004\bO\u0010P\u001aY\u0010U\u001a\u00020\t2\u0006\u0010Q\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0014\u0010R\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\t0\u000b2\u0006\u0010T\u001a\u00020S2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\bU\u0010V¨\u0006X²\u0006\u000e\u0010W\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "itemId", "Lkb2/m1;", "viewData", "", "showDialog", "Lkotlin/Function0;", "", "onClose", "Lkotlin/Function1;", "Lkb2/k2;", "Lkotlin/ParameterName;", "name", "tripsView", "onResult", "onActionPerformed", "Lgb2/s0;", "tripViewModel", "onShareSheetOpened", "onShareSheetDismissed", "r0", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkb2/m1;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lgb2/s0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Leb2/s;", "actionHandler", "Lke/m4;", "analytics", "trackAction", "c1", "(Lkb2/m1;Leb2/s;Lkotlin/jvm/functions/Function1;)V", "Ltz2/v;", "tracking", "moveTrip", "viewTrip", "continueBrowsing", "onCloseDrawer", "closeSheet", "Landroidx/compose/material/f2;", "bottomSheetState", "Lcq1/j;", "bottomSheetDialogHelper", "Y", "(Landroidx/compose/ui/Modifier;Ltz2/v;Lkb2/m1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/material/f2;Lcq1/j;Landroidx/compose/runtime/a;III)V", "", "Lza2/j;", "", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_PICK_UP_DATE_FORMAT_2, "(Ljava/util/List;)Ljava/util/Map;", "b1", "a1", "(Leb2/s;Lkb2/m1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "T0", "(Lkb2/m1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lkb2/m0;", "it", "o0", "(Landroidx/compose/ui/Modifier;Lkb2/m0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "data", "Q", "(Landroidx/compose/ui/Modifier;Lkb2/m0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "viewModel", "m0", "(Landroidx/compose/ui/Modifier;Lkb2/m1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "W", "(Landroidx/compose/ui/Modifier;Lkb2/m1;Landroidx/compose/runtime/a;I)V", "Lkb2/c1;", "thumbnail", "R0", "(Lkb2/c1;Landroidx/compose/runtime/a;I)V", "M0", "T", "(Lkb2/m0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lkb2/g2;", "toolbar", "closeSignalAction", "d0", "(Lkb2/g2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/graphics/Color;", "Z0", "(Landroidx/compose/runtime/a;I)J", "showDrawer", "onDrawerResult", "Lkb2/m;", "drawerStatus", "h0", "(ZLkb2/m1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkb2/m;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "isShowDrawer", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gb2.r0 */
/* loaded from: classes19.dex */
public final class C29262r0 {

    /* compiled from: TripSaveCohesionBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: gb2.r0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f108677d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f108678e;

        /* renamed from: f */
        public final /* synthetic */ TripsSaveCohesionSheetViewData f108679f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f108680g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f108681h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f108682i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f108683j;

        /* renamed from: k */
        public final /* synthetic */ Function0<Unit> f108684k;

        /* renamed from: l */
        public final /* synthetic */ Function0<Unit> f108685l;

        /* renamed from: m */
        public final /* synthetic */ Function0<Unit> f108686m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC74590v f108687n;

        /* compiled from: TripSaveCohesionBottomSheet.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: gb2.r0$a$a, reason: collision with other inner class name */
        public static final class C89723a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ TripsSaveCohesionSheetViewData f108688d;

            /* renamed from: e */
            public final /* synthetic */ Function0<Unit> f108689e;

            /* renamed from: f */
            public final /* synthetic */ Function0<Unit> f108690f;

            /* renamed from: g */
            public final /* synthetic */ Function0<Unit> f108691g;

            /* renamed from: h */
            public final /* synthetic */ Function0<Unit> f108692h;

            /* renamed from: i */
            public final /* synthetic */ Function0<Unit> f108693i;

            /* renamed from: j */
            public final /* synthetic */ Function0<Unit> f108694j;

            /* renamed from: k */
            public final /* synthetic */ Function0<Unit> f108695k;

            public C89723a(TripsSaveCohesionSheetViewData tripsSaveCohesionSheetViewData, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Function0<Unit> function04, Function0<Unit> function05, Function0<Unit> function06, Function0<Unit> function07) {
                this.f108688d = tripsSaveCohesionSheetViewData;
                this.f108689e = function0;
                this.f108690f = function02;
                this.f108691g = function03;
                this.f108692h = function04;
                this.f108693i = function05;
                this.f108694j = function06;
                this.f108695k = function07;
            }

            /* renamed from: a */
            public final void m87082a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-546428856, i14, -1, "com.eg.shareduicomponents.legacy.trips.bottomsheet.DescriptiveBottomSheet.<anonymous>.<anonymous> (TripSaveCohesionBottomSheet.kt:291)");
                }
                C29262r0.m87010T0(this.f108688d, this.f108689e, this.f108690f, this.f108691g, this.f108692h, this.f108693i, this.f108694j, this.f108695k, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m87082a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public a(Modifier modifier, C2738f2 c2738f2, TripsSaveCohesionSheetViewData tripsSaveCohesionSheetViewData, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Function0<Unit> function04, Function0<Unit> function05, Function0<Unit> function06, Function0<Unit> function07, InterfaceC74590v interfaceC74590v) {
            this.f108677d = modifier;
            this.f108678e = c2738f2;
            this.f108679f = tripsSaveCohesionSheetViewData;
            this.f108680g = function0;
            this.f108681h = function02;
            this.f108682i = function03;
            this.f108683j = function04;
            this.f108684k = function05;
            this.f108685l = function06;
            this.f108686m = function07;
            this.f108687n = interfaceC74590v;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m87080h(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241645k(semantics);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m87081g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(103490270, i14, -1, "com.eg.shareduicomponents.legacy.trips.bottomsheet.DescriptiveBottomSheet.<anonymous> (TripSaveCohesionBottomSheet.kt:287)");
            }
            AbstractC7990d.c cVar = new AbstractC7990d.c(false, C76975c.m241308e(-546428856, true, new C89723a(this.f108679f, this.f108680g, this.f108681h, this.f108682i, this.f108683j, this.f108684k, this.f108685l, this.f108686m), interfaceC3048a, 54));
            Modifier modifier = this.f108677d;
            interfaceC3048a.mo12271u(-545763054);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: gb2.q0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C29262r0.a.m87080h((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C87004d.m273024e(cVar, C77028m.m241498f(modifier, false, (Function1) objMo12199O, 1, null), this.f108678e, false, false, false, null, interfaceC3048a, 196608 | AbstractC7990d.c.f41033d | (C2738f2.f14586e << 6), 88);
            ClientSideImpressionAnalytics impressionAnalytics = this.f108679f.getImpressionAnalytics();
            if (impressionAnalytics != null) {
                InterfaceC74590v interfaceC74590v = this.f108687n;
                String referrerId = impressionAnalytics.getUisPrimeClientSideAnalytics().getReferrerId();
                String linkName = impressionAnalytics.getUisPrimeClientSideAnalytics().getLinkName();
                Map<String, String> mapM87034d1 = C29262r0.m87034d1(impressionAnalytics.getUisPrimeClientSideAnalytics().m273013c());
                vr0 eventType = impressionAnalytics.getEventType();
                interfaceC74590v.trackEvent(referrerId, linkName, eventType != null ? eventType.getRawValue() : null, mapM87034d1);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m87081g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripSaveCohesionBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: gb2.r0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f108696d;

        /* renamed from: e */
        public final /* synthetic */ TripsSaveCohesionSheetViewData f108697e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f108698f;

        public b(Modifier modifier, TripsSaveCohesionSheetViewData tripsSaveCohesionSheetViewData, Function0<Unit> function0) {
            this.f108696d = modifier;
            this.f108697e = tripsSaveCohesionSheetViewData;
            this.f108698f = function0;
        }

        /* renamed from: a */
        public final void m87083a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1994357621, i14, -1, "com.eg.shareduicomponents.legacy.trips.bottomsheet.SaveSheetImage.<anonymous> (TripSaveCohesionBottomSheet.kt:474)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(this.f108696d, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7351n = C1998d1.m7351n(modifierM7573h, c18518c.m48128C5(interfaceC3048a, i15), c18518c.m48128C5(interfaceC3048a, i15), c18518c.m48112A5(interfaceC3048a, i15), c18518c.m48461s5(interfaceC3048a, i15));
            TripsSaveCohesionSheetViewData tripsSaveCohesionSheetViewData = this.f108697e;
            Modifier modifier = this.f108696d;
            Function0<Unit> function0 = this.f108698f;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7351n);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            SavedTripSummarySectionViewData savedTripSummarySection = tripsSaveCohesionSheetViewData.getSavedTripSummarySection();
            TripsImageVM thumbnail = savedTripSummarySection != null ? savedTripSummarySection.getThumbnail() : null;
            interfaceC3048a.mo12271u(-1548139767);
            if (thumbnail != null) {
                C29262r0.m87006R0(thumbnail, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            C29262r0.m86996M0(modifier, tripsSaveCohesionSheetViewData, function0, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m87083a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripSaveCohesionBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.legacy.trips.bottomsheet.TripSaveCohesionBottomSheetKt$TripSaveCohesionBottomSheet$6$1", m123675f = "TripSaveCohesionBottomSheet.kt", m123676l = {146}, m123677m = "invokeSuspend")
    /* renamed from: gb2.r0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f108699d;

        /* renamed from: e */
        public final /* synthetic */ boolean f108700e;

        /* renamed from: f */
        public final /* synthetic */ C2738f2 f108701f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z14, C2738f2 c2738f2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f108700e = z14;
            this.f108701f = c2738f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f108700e, this.f108701f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f108699d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                if (this.f108700e) {
                    C2738f2 c2738f2 = this.f108701f;
                    this.f108699d = 1;
                    if (c2738f2.m10814n(this) == objM68194g) {
                        return objM68194g;
                    }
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
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripSaveCohesionBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.legacy.trips.bottomsheet.TripSaveCohesionBottomSheetKt$TripSaveCohesionBottomSheet$onDismiss$1", m123675f = "TripSaveCohesionBottomSheet.kt", m123676l = {152}, m123677m = "invokeSuspend")
    /* renamed from: gb2.r0$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f108702d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f108703e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C2738f2 c2738f2, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f108703e = c2738f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f108703e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f108702d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2738f2 c2738f2 = this.f108703e;
                this.f108702d = 1;
                if (c2738f2.m10810j(this) == objM68194g) {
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
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A0 */
    public static final Unit m86972A0(Function1 function1, TripsViewData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
        return Unit.f159932a;
    }

    /* renamed from: B0 */
    public static final Map m86974B0(Long l14) {
        return C89027h.m279694a(l14);
    }

    /* renamed from: C0 */
    public static final Unit m86976C0() {
        return Unit.f159932a;
    }

    /* renamed from: D0 */
    public static final Unit m86978D0(TripsSaveCohesionSheetViewData tripsSaveCohesionSheetViewData, InterfaceC74590v interfaceC74590v, UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
        tripsSaveCohesionSheetViewData.m116768j(interfaceC74590v, uisPrimeClientSideAnalytics);
        return Unit.f159932a;
    }

    /* renamed from: E0 */
    public static final Unit m86980E0(TripsSaveCohesionSheetViewData tripsSaveCohesionSheetViewData, C24462t c24462t, Function1 function1) {
        m87031c1(tripsSaveCohesionSheetViewData, c24462t, function1);
        return Unit.f159932a;
    }

    /* renamed from: F0 */
    public static final Unit m86982F0(TripsSaveCohesionSheetViewData tripsSaveCohesionSheetViewData, C24462t c24462t, Function1 function1) {
        m87028b1(tripsSaveCohesionSheetViewData, c24462t, function1);
        return Unit.f159932a;
    }

    /* renamed from: G0 */
    public static final Unit m86984G0(C24462t c24462t, TripsSaveCohesionSheetViewData tripsSaveCohesionSheetViewData, Function0 function0, Function1 function1) {
        m87025a1(c24462t, tripsSaveCohesionSheetViewData, function0, function1);
        return Unit.f159932a;
    }

    /* renamed from: H0 */
    public static final Unit m86986H0(Function1 function1, TripsSaveCohesionSheetViewData tripsSaveCohesionSheetViewData, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, C29264s0 c29264s0, InterfaceC53449i1 interfaceC53449i1) {
        DescriptiveSheetButton primaryButton;
        TripsButtonVM button;
        DescriptiveSheetButton primaryButton2;
        SavedTripSummarySectionViewData savedTripSummarySection = tripsSaveCohesionSheetViewData.getSavedTripSummarySection();
        AbstractC24458p action = null;
        function1.invoke((savedTripSummarySection == null || (primaryButton2 = savedTripSummarySection.getPrimaryButton()) == null) ? null : primaryButton2.getAnalytics());
        m86994L0(interfaceC84103o0, c2738f2);
        SavedTripSummarySectionViewData savedTripSummarySection2 = tripsSaveCohesionSheetViewData.getSavedTripSummarySection();
        if (savedTripSummarySection2 != null && (primaryButton = savedTripSummarySection2.getPrimaryButton()) != null && (button = primaryButton.getButton()) != null) {
            action = button.getAction();
        }
        Intrinsics.m123813h(action, "null cannot be cast to non-null type com.eg.shareduicomponents.legacy.trips.actions.OpenSaveToTripDrawerAction");
        c29264s0.m87084o3(new AbstractC39090m.DrawerInput(C24447j.m72218i(((OpenSaveToTripDrawerAction) action).getData())));
        m87068u0(interfaceC53449i1, !m87066t0(interfaceC53449i1));
        return Unit.f159932a;
    }

    /* renamed from: I0 */
    public static final Unit m86988I0(Modifier modifier, String str, TripsSaveCohesionSheetViewData tripsSaveCohesionSheetViewData, boolean z14, Function0 function0, Function1 function1, Function0 function02, C29264s0 c29264s0, Function0 function03, Function0 function04, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m87062r0(modifier, str, tripsSaveCohesionSheetViewData, z14, function0, function1, function02, c29264s0, function03, function04, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: J0 */
    public static final Unit m86990J0() {
        return Unit.f159932a;
    }

    /* renamed from: K0 */
    public static final Unit m86992K0() {
        return Unit.f159932a;
    }

    /* renamed from: L0 */
    public static final void m86994L0(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
        C84086k.m264625d(interfaceC84103o0, null, null, new d(c2738f2, null), 3, null);
    }

    /* renamed from: M0 */
    public static final void m86996M0(final Modifier modifier, final TripsSaveCohesionSheetViewData tripsSaveCohesionSheetViewData, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        boolean z14;
        TripsButtonVM tripsButtonVM;
        boolean z15;
        DescriptiveSheetButton primaryButton;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2089003610);
        int i17 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(tripsSaveCohesionSheetViewData) ? 32 : 16;
        }
        int i18 = 256;
        if ((i14 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        int i19 = i17;
        if ((i19 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2089003610, i19, -1, "com.eg.shareduicomponents.legacy.trips.bottomsheet.TripsImageSlimCardContent (TripSaveCohesionBottomSheet.kt:543)");
            }
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            boolean z16 = false;
            TripsButtonVM tripsButtonVM2 = null;
            Modifier modifierM7565I = C2043r1.m7565I(modifier, companion.m12808k(), false, 2, null);
            C18518c c18518c = C18518c.f60317a;
            int i24 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM7565I, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i24), 0.0f, c18518c.m48461s5(interfaceC3048aMo12172C, i24), 5, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            SavedTripSummarySectionViewData savedTripSummarySection = tripsSaveCohesionSheetViewData.getSavedTripSummarySection();
            List<SavedTripSummarySection.HeadingGroup> listM116603a = savedTripSummarySection != null ? savedTripSummarySection.m116603a() : null;
            interfaceC3048aMo12172C.mo12271u(1229745532);
            boolean z17 = true;
            if (listM116603a != null) {
                for (final SavedTripSummarySection.HeadingGroup headingGroup : listM116603a) {
                    interfaceC3048aMo12172C.mo12271u(1229747816);
                    EgdsStylizedTextFragment egdsStylizedTextFragment = headingGroup.getEgdsStylizedTextFragment();
                    if (egdsStylizedTextFragment.getTheme() == sn3.f200935l) {
                        interfaceC3048aMo12172C.mo12271u(-528031783);
                        int i25 = i19;
                        EgdsHeading egdsHeading = new EgdsHeading(egdsStylizedTextFragment.getText(), um0.f202306m);
                        C18518c c18518c2 = C18518c.f60317a;
                        int i26 = C18518c.f60318b;
                        Modifier modifierM7352o2 = C1998d1.m7352o(modifier, c18518c2.m48112A5(interfaceC3048aMo12172C, i26), 0.0f, c18518c2.m48112A5(interfaceC3048aMo12172C, i26), c18518c2.m48461s5(interfaceC3048aMo12172C, i26), 2, null);
                        i16 = i25;
                        z14 = z16;
                        tripsButtonVM = tripsButtonVM2;
                        z15 = z17;
                        i15 = i18;
                        C62931l.m195906b(modifierM7352o2, egdsHeading, null, null, 0, interfaceC3048aMo12172C, 0, 28);
                        interfaceC3048aMo12172C.mo12262r();
                    } else {
                        i15 = i18;
                        i16 = i19;
                        z14 = z16;
                        tripsButtonVM = tripsButtonVM2;
                        z15 = z17;
                        interfaceC3048aMo12172C.mo12271u(-527611020);
                        C18518c c18518c3 = C18518c.f60317a;
                        int i27 = C18518c.f60318b;
                        Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7351n(modifier, c18518c3.m48112A5(interfaceC3048aMo12172C, i27), c18518c3.m48469t5(interfaceC3048aMo12172C, i27), c18518c3.m48112A5(interfaceC3048aMo12172C, i27), c18518c3.m48461s5(interfaceC3048aMo12172C, i27)), "EGDSStylizedText");
                        interfaceC3048aMo12172C.mo12271u(398635544);
                        boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(headingGroup);
                        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function1() { // from class: gb2.c0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C29262r0.m86998N0(headingGroup, (InterfaceC77038w) obj);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        C62919e0.m195855b(C77028m.m241497e(modifierM15206a, z15, (Function1) objMo12199O), new EgdsStylizedText(headingGroup.getEgdsStylizedTextFragment().getText(), sn3.valueOf(String.valueOf(headingGroup.getEgdsStylizedTextFragment().getTheme())), C39096n1.m116776b(headingGroup.getEgdsStylizedTextFragment().getTheme()), C39096n1.m116775a()), 0, 0, 0, interfaceC3048aMo12172C, 0, 28);
                        interfaceC3048aMo12172C.mo12262r();
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    i19 = i16;
                    z16 = z14;
                    tripsButtonVM2 = tripsButtonVM;
                    i18 = i15;
                    z17 = z15;
                }
            }
            int i28 = i18;
            int i29 = i19;
            boolean z18 = z16;
            TripsButtonVM tripsButtonVM3 = tripsButtonVM2;
            boolean z19 = z17;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1229799989);
            SavedTripSummarySectionViewData savedTripSummarySection2 = tripsSaveCohesionSheetViewData.getSavedTripSummarySection();
            TripsButtonVM button = (savedTripSummarySection2 == null || (primaryButton = savedTripSummarySection2.getPrimaryButton()) == null) ? tripsButtonVM3 : primaryButton.getButton();
            final String accessibility = button != null ? button.getAccessibility() : tripsButtonVM3;
            AbstractC72106j.c cVar = new AbstractC72106j.c(String.valueOf(button != null ? button.getPrimary() : tripsButtonVM3), EnumC72105i.INSTANCE.m224998a(z18 ? 1 : 0), false, false, 0.0f, 0, null, 124, null);
            Modifier modifierM15206a2 = C3519q2.m15206a(Modifier.INSTANCE, "TripMoveTripButton");
            interfaceC3048aMo12172C.mo12271u(-1683714883);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(accessibility);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: gb2.d0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C29262r0.m87000O0(accessibility, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(modifierM15206a2, z19, (Function1) objMo12199O2);
            C18518c c18518c4 = C18518c.f60317a;
            int i34 = C18518c.f60318b;
            Modifier modifierM7352o3 = C1998d1.m7352o(C1998d1.m7349l(modifierM241497e, c18518c4.m48264T5(interfaceC3048aMo12172C, i34), c18518c4.m48264T5(interfaceC3048aMo12172C, i34)), 0.0f, 0.0f, 0.0f, c18518c4.m48240Q5(interfaceC3048aMo12172C, i34), 7, null);
            interfaceC3048aMo12172C.mo12271u(-1683720073);
            boolean z24 = (i29 & 896) == i28 ? z19 : z18 ? 1 : 0;
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z24 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function0() { // from class: gb2.e0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C29262r0.m87002P0(function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18409b0.m45711a(cVar, modifierM7352o3, (Function0) objMo12199O3, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k | 3072, 0);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gb2.f0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C29262r0.m87004Q0(modifier, tripsSaveCohesionSheetViewData, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: N0 */
    public static final Unit m86998N0(SavedTripSummarySection.HeadingGroup headingGroup, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, String.valueOf(headingGroup.getEgdsStylizedTextFragment().getAccessibility()));
        return Unit.f159932a;
    }

    /* renamed from: O0 */
    public static final Unit m87000O0(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, String.valueOf(str));
        return Unit.f159932a;
    }

    /* renamed from: P0 */
    public static final Unit m87002P0(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final void m87003Q(final Modifier modifier, final TripsButtonVM tripsButtonVM, final Function0<Unit> function0, final Function0<Unit> function02, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1453442389);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(tripsButtonVM) : interfaceC3048aMo12172C.mo12203Q(tripsButtonVM) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1453442389, i15, -1, "com.eg.shareduicomponents.legacy.trips.bottomsheet.ButtonContinueBrowsing (TripSaveCohesionBottomSheet.kt:445)");
            }
            AbstractC82441k.Secondary secondary = new AbstractC82441k.Secondary(EnumC82438h.f340253g);
            String primary = tripsButtonVM != null ? tripsButtonVM.getPrimary() : null;
            String accessibility = tripsButtonVM != null ? tripsButtonVM.getAccessibility() : null;
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "TripContinueBrowsingButton");
            interfaceC3048aMo12172C.mo12271u(1710504493);
            boolean z14 = ((i15 & 896) == 256) | ((i15 & 7168) == 2048);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: gb2.i0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C29262r0.m87005R(function0, function02);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            EGDSButtonKt.m45618g(secondary, (Function0) objMo12199O, modifierM15206a, null, primary, accessibility, false, false, false, null, interfaceC3048a2, 6, 968);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gb2.j0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C29262r0.m87007S(modifier, tripsButtonVM, function0, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Q0 */
    public static final Unit m87004Q0(Modifier modifier, TripsSaveCohesionSheetViewData tripsSaveCohesionSheetViewData, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m86996M0(modifier, tripsSaveCohesionSheetViewData, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m87005R(Function0 function0, Function0 function02) {
        function0.invoke();
        function02.invoke();
        return Unit.f159932a;
    }

    /* renamed from: R0 */
    public static final void m87006R0(final TripsImageVM tripsImageVM, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-6167905);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(tripsImageVM) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-6167905, i15, -1, "com.eg.shareduicomponents.legacy.trips.bottomsheet.TripsImageSlimCardThumbnail (TripSaveCohesionBottomSheet.kt:514)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C18399a0.m45665a(tripsImageVM.getContentDescription(), new EGDSImageAttributes(new AbstractC62206h.Remote(tripsImageVM.getUrl(), false, null, false, 14, null), new AbstractC62205g.SizeValue(c18518c.m48508y4(interfaceC3048aMo12172C, i16), c18518c.m48508y4(interfaceC3048aMo12172C, i16), null), EnumC62199a.f247572i, new EGDSImageRoundCorner(EnumC62203e.f247605f, C41062e.m123518e(EnumC62202d.f247593d)), null, 0, 48, null), C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), c18518c.m48461s5(interfaceC3048aMo12172C, i16), 3, null), "slim card thumbnail"), false, null, null, null, null, interfaceC3048aMo12172C, 0, 248);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gb2.g0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C29262r0.m87008S0(tripsImageVM, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: S */
    public static final Unit m87007S(Modifier modifier, TripsButtonVM tripsButtonVM, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m87003Q(modifier, tripsButtonVM, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: S0 */
    public static final Unit m87008S0(TripsImageVM tripsImageVM, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m87006R0(tripsImageVM, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final void m87009T(final TripsButtonVM tripsButtonVM, final Function0<Unit> function0, final Function0<Unit> function02, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-398912760);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(tripsButtonVM) : interfaceC3048aMo12172C.mo12203Q(tripsButtonVM) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-398912760, i15, -1, "com.eg.shareduicomponents.legacy.trips.bottomsheet.ButtonViewTrip (TripSaveCohesionBottomSheet.kt:609)");
            }
            AbstractC82441k.Primary primary = new AbstractC82441k.Primary(EnumC82438h.f340253g);
            String primary2 = tripsButtonVM != null ? tripsButtonVM.getPrimary() : null;
            String accessibility = tripsButtonVM != null ? tripsButtonVM.getAccessibility() : null;
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(C1998d1.m7352o(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48112A5(interfaceC3048aMo12172C, i16), c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 8, null), 0.0f, 1, null), "TripViewTripButton");
            interfaceC3048aMo12172C.mo12271u(-470198079);
            boolean z14 = ((i15 & 112) == 32) | ((i15 & 896) == 256);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: gb2.u
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C29262r0.m87011U(function0, function02);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45618g(primary, (Function0) objMo12199O, modifierM15206a, null, primary2, accessibility, false, false, false, null, interfaceC3048aMo12172C, 6, 968);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gb2.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C29262r0.m87013V(tripsButtonVM, function0, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: T0 */
    public static final void m87010T0(final TripsSaveCohesionSheetViewData tripsSaveCohesionSheetViewData, final Function0<Unit> function0, final Function0<Unit> function02, final Function0<Unit> function03, final Function0<Unit> function04, final Function0<Unit> function05, final Function0<Unit> function06, final Function0<Unit> function07, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Function0<Unit> function08;
        Function0<Unit> function09;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1832795848);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsSaveCohesionSheetViewData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function03) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function04) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function05) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            function08 = function06;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function08) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        } else {
            function08 = function06;
        }
        if ((12582912 & i14) == 0) {
            function09 = function07;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function09) ? 8388608 : 4194304;
        } else {
            function09 = function07;
        }
        if ((4793491 & i15) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1832795848, i15, -1, "com.eg.shareduicomponents.legacy.trips.bottomsheet.TripsSaveCohesionBottomSheetContent (TripSaveCohesionBottomSheet.kt:367)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "TripsSaveCohesionBottomSheetContent");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            int i16 = i15;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            DescriptiveSheetToolbar toolbar = tripsSaveCohesionSheetViewData.getToolbar();
            TripsToolbarVM sheetToolbar = toolbar != null ? toolbar.getSheetToolbar() : null;
            interfaceC3048aMo12172C.mo12271u(1602091605);
            if (sheetToolbar != null) {
                m87033d0(sheetToolbar, function04, function05, interfaceC3048aMo12172C, (i16 >> 9) & 1008);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i17 = i16 << 3;
            int i18 = (i17 & 112) | 6;
            m87052m0(C2043r1.m7573h(companion, 0.0f, 1, null), tripsSaveCohesionSheetViewData, function0, interfaceC3048aMo12172C, (i17 & 896) | i18);
            m87015W(companion, tripsSaveCohesionSheetViewData, interfaceC3048aMo12172C, i18);
            DescriptiveSheetButton primaryButton = tripsSaveCohesionSheetViewData.getPrimaryButton();
            interfaceC3048aMo12172C.mo12271u(1602099382);
            if (primaryButton != null) {
                m87009T(primaryButton.getButton(), function02, function04, interfaceC3048aMo12172C, C62959d.f251130g | ((i16 >> 3) & 112) | ((i16 >> 6) & 896));
            }
            interfaceC3048aMo12172C.mo12262r();
            C18518c c18518c = C18518c.f60317a;
            int i19 = C18518c.f60318b;
            Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7352o(C1998d1.m7349l(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i19), c18518c.m48112A5(interfaceC3048aMo12172C, i19)), 0.0f, 0.0f, 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i19), 7, null), 0.0f, 1, null);
            DescriptiveSheetButton secondaryButton = tripsSaveCohesionSheetViewData.getSecondaryButton();
            interfaceC3048aMo12172C.mo12271u(1602111055);
            if (secondaryButton != null) {
                TripsButtonVM button = secondaryButton.getButton();
                int i24 = i16 >> 3;
                int i25 = (C62959d.f251130g << 3) | (i24 & 896) | (i24 & 7168);
                int i26 = i16 >> 6;
                m87056o0(modifierM7573h, button, function03, function04, function08, function09, interfaceC3048aMo12172C, (i26 & 458752) | i25 | (57344 & i26));
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gb2.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C29262r0.m87012U0(tripsSaveCohesionSheetViewData, function0, function02, function03, function04, function05, function06, function07, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: U */
    public static final Unit m87011U(Function0 function0, Function0 function02) {
        function0.invoke();
        function02.invoke();
        return Unit.f159932a;
    }

    /* renamed from: U0 */
    public static final Unit m87012U0(TripsSaveCohesionSheetViewData tripsSaveCohesionSheetViewData, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Function0 function06, Function0 function07, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m87010T0(tripsSaveCohesionSheetViewData, function0, function02, function03, function04, function05, function06, function07, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m87013V(TripsButtonVM tripsButtonVM, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m87009T(tripsButtonVM, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final void m87015W(final Modifier modifier, final TripsSaveCohesionSheetViewData tripsSaveCohesionSheetViewData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1370673577);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tripsSaveCohesionSheetViewData) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1370673577, i15, -1, "com.eg.shareduicomponents.legacy.trips.bottomsheet.Description (TripSaveCohesionBottomSheet.kt:498)");
            }
            if (tripsSaveCohesionSheetViewData.getDescription() != null) {
                String description = tripsSaveCohesionSheetViewData.getDescription();
                AbstractC52073a.c cVar = new AbstractC52073a.c(EnumC52076d.f208148e, null, 0, null, 14, null);
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                C18465v0.m46468a(description, cVar, C1998d1.m7349l(modifier, c18518c.m48136D5(interfaceC3048aMo12172C, i16), c18518c.m48112A5(interfaceC3048aMo12172C, i16)), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gb2.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C29262r0.m87017X(modifier, tripsSaveCohesionSheetViewData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: X */
    public static final Unit m87017X(Modifier modifier, TripsSaveCohesionSheetViewData tripsSaveCohesionSheetViewData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m87015W(modifier, tripsSaveCohesionSheetViewData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:180:? A[RETURN, SYNTHETIC] */
    /* renamed from: Y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m87019Y(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r23, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74590v r24, @org.jetbrains.annotations.NotNull final kb2.TripsSaveCohesionSheetViewData r25, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r26, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r27, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r28, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r29, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r30, kotlin.jvm.functions.Function0<kotlin.Unit> r31, kotlin.jvm.functions.Function0<kotlin.Unit> r32, @org.jetbrains.annotations.NotNull final androidx.compose.material.C2738f2 r33, @org.jetbrains.annotations.NotNull final kotlin.C20475j r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37, final int r38) {
        /*
            Method dump skipped, instructions count: 697
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gb2.C29262r0.m87019Y(androidx.compose.ui.Modifier, tz2.v, kb2.m1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.material.f2, cq1.j, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: Z */
    public static final Unit m87021Z() {
        return Unit.f159932a;
    }

    /* renamed from: Z0 */
    public static final long m87022Z0(InterfaceC3048a interfaceC3048a, int i14) {
        long jM47375Yg;
        interfaceC3048a.mo12271u(1816237540);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1816237540, i14, -1, "com.eg.shareduicomponents.legacy.trips.bottomsheet.getIconColor (TripSaveCohesionBottomSheet.kt:666)");
        }
        if (C2654u.m10476a(interfaceC3048a, 0)) {
            interfaceC3048a.mo12271u(842683912);
            jM47375Yg = C18516a.f60310a.m47311W4(interfaceC3048a, C18516a.f60311b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(842728583);
            jM47375Yg = C18516a.f60310a.m47375Yg(interfaceC3048a, C18516a.f60311b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47375Yg;
    }

    /* renamed from: a0 */
    public static final Unit m87024a0() {
        return Unit.f159932a;
    }

    /* renamed from: a1 */
    public static final void m87025a1(@NotNull InterfaceC24461s actionHandler, @NotNull TripsSaveCohesionSheetViewData viewData, @NotNull Function0<Unit> onClose, @NotNull Function1<? super UisPrimeClientSideAnalytics, Unit> trackAction) {
        TripsToolbarVM sheetToolbar;
        TripsToolbarActionItem primaryActions;
        AbstractC24458p action;
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        Intrinsics.checkNotNullParameter(viewData, "viewData");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Intrinsics.checkNotNullParameter(trackAction, "trackAction");
        DescriptiveSheetToolbar toolbar = viewData.getToolbar();
        trackAction.invoke(toolbar != null ? toolbar.getAnalytics() : null);
        onClose.invoke();
        DescriptiveSheetToolbar toolbar2 = viewData.getToolbar();
        if (toolbar2 == null || (sheetToolbar = toolbar2.getSheetToolbar()) == null || (primaryActions = sheetToolbar.getPrimaryActions()) == null || (action = primaryActions.getAction()) == null) {
            return;
        }
        viewData.m116767i(action, actionHandler);
    }

    /* renamed from: b0 */
    public static final Unit m87027b0(C20475j c20475j) {
        c20475j.m59708g();
        return Unit.f159932a;
    }

    /* renamed from: b1 */
    public static final void m87028b1(@NotNull TripsSaveCohesionSheetViewData viewData, @NotNull InterfaceC24461s actionHandler, @NotNull Function1<? super UisPrimeClientSideAnalytics, Unit> trackAction) {
        TripsButtonVM button;
        AbstractC24458p action;
        Intrinsics.checkNotNullParameter(viewData, "viewData");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        Intrinsics.checkNotNullParameter(trackAction, "trackAction");
        DescriptiveSheetButton secondaryButton = viewData.getSecondaryButton();
        trackAction.invoke(secondaryButton != null ? secondaryButton.getAnalytics() : null);
        DescriptiveSheetButton secondaryButton2 = viewData.getSecondaryButton();
        if (secondaryButton2 == null || (button = secondaryButton2.getButton()) == null || (action = button.getAction()) == null) {
            return;
        }
        viewData.m116767i(action, actionHandler);
    }

    /* renamed from: c0 */
    public static final Unit m87030c0(Modifier modifier, InterfaceC74590v interfaceC74590v, TripsSaveCohesionSheetViewData tripsSaveCohesionSheetViewData, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Function0 function06, Function0 function07, C2738f2 c2738f2, C20475j c20475j, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m87019Y(modifier, interfaceC74590v, tripsSaveCohesionSheetViewData, function0, function02, function03, function04, function05, function06, function07, c2738f2, c20475j, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: c1 */
    public static final void m87031c1(@NotNull TripsSaveCohesionSheetViewData viewData, @NotNull InterfaceC24461s actionHandler, @NotNull Function1<? super UisPrimeClientSideAnalytics, Unit> trackAction) {
        TripsButtonVM button;
        AbstractC24458p action;
        Intrinsics.checkNotNullParameter(viewData, "viewData");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        Intrinsics.checkNotNullParameter(trackAction, "trackAction");
        DescriptiveSheetButton primaryButton = viewData.getPrimaryButton();
        trackAction.invoke(primaryButton != null ? primaryButton.getAnalytics() : null);
        DescriptiveSheetButton primaryButton2 = viewData.getPrimaryButton();
        if (primaryButton2 == null || (button = primaryButton2.getButton()) == null || (action = button.getAction()) == null) {
            return;
        }
        viewData.m116767i(action, actionHandler);
    }

    /* renamed from: d0 */
    public static final void m87033d0(final TripsToolbarVM tripsToolbarVM, final Function0<Unit> function0, final Function0<Unit> function02, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(343547399);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsToolbarVM) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(343547399, i15, -1, "com.eg.shareduicomponents.legacy.trips.bottomsheet.HeaderIcon (TripSaveCohesionBottomSheet.kt:633)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7422c(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            int i16 = C18515R.drawable.icon__close;
            long jM87022Z0 = m87022Z0(interfaceC3048aMo12172C, 0);
            String contentDescription = tripsToolbarVM.getNavButton().getContentDescription();
            EnumC59867a enumC59867a = EnumC59867a.f237977h;
            Modifier modifierM15206a = C3519q2.m15206a(FocusableKt.m6657c(companion, false, null, 3, null), "sheetCloseButton");
            interfaceC3048aMo12172C.mo12271u(1066741291);
            boolean z14 = ((i15 & 896) == 256) | ((i15 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: gb2.x
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C29262r0.m87036e0(function02, function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(modifierM15206a, false, null, null, (Function0) objMo12199O, 7, null);
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM8471d, c18518c.m48120B5(interfaceC3048aMo12172C, i17), c18518c.m48120B5(interfaceC3048aMo12172C, i17), c18518c.m48128C5(interfaceC3048aMo12172C, i17), 0.0f, 8, null);
            interfaceC3048aMo12172C.mo12271u(1066751627);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tripsToolbarVM);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: gb2.y
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C29262r0.m87038f0(tripsToolbarVM, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18470y.m46503d(i16, enumC59867a, C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O2, 1, null), contentDescription, jM87022Z0, interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gb2.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C29262r0.m87040g0(tripsToolbarVM, function0, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d1 */
    public static final Map<String, String> m87034d1(List<EgUisMicroMessage> list) {
        List<EgUisMicroMessage> list2 = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(list2, 10)), 16));
        for (EgUisMicroMessage egUisMicroMessage : list2) {
            Pair pairM122991a = TuplesKt.m122991a(egUisMicroMessage.getSchemaName(), egUisMicroMessage.getMessageContent());
            linkedHashMap.put(pairM122991a.m122970e(), pairM122991a.m122971f());
        }
        return C41077t.m123598r(linkedHashMap, new Pair(RewardsTrackingProviderFactoryKt.EVENTS, RewardsTrackingProviderFactoryKt.ANALYTICS_MICRO_MESSAGES));
    }

    /* renamed from: e0 */
    public static final Unit m87036e0(Function0 function0, Function0 function02) {
        function0.invoke();
        function02.invoke();
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final Unit m87038f0(TripsToolbarVM tripsToolbarVM, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        TripsToolbarActionItem primaryActions = tripsToolbarVM.getPrimaryActions();
        C77035t.m241632d0(semantics, String.valueOf(primaryActions != null ? primaryActions.getContentDescription() : null));
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        C77035t.m241600E0(semantics, -2.0f);
        return Unit.f159932a;
    }

    /* renamed from: g0 */
    public static final Unit m87040g0(TripsToolbarVM tripsToolbarVM, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m87033d0(tripsToolbarVM, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h0 */
    public static final void m87042h0(final boolean z14, @NotNull final TripsSaveCohesionSheetViewData viewData, @NotNull final Function0<Unit> onClose, @NotNull final Function1<? super TripsViewData, Unit> onDrawerResult, @NotNull final AbstractC39090m drawerStatus, @NotNull final Function0<Unit> onActionPerformed, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(viewData, "viewData");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Intrinsics.checkNotNullParameter(onDrawerResult, "onDrawerResult");
        Intrinsics.checkNotNullParameter(drawerStatus, "drawerStatus");
        Intrinsics.checkNotNullParameter(onActionPerformed, "onActionPerformed");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1055135964);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(viewData) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClose) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDrawerResult) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(drawerStatus) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onActionPerformed) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1055135964, i15, -1, "com.eg.shareduicomponents.legacy.trips.bottomsheet.PlanningDrawer (TripSaveCohesionBottomSheet.kt:682)");
            }
            if (z14) {
                SavedTripSummarySectionViewData savedTripSummarySection = viewData.getSavedTripSummarySection();
                if (savedTripSummarySection != null) {
                    savedTripSummarySection.getPrimaryButton();
                }
                AbstractC21564u.Plan plan = new AbstractC21564u.Plan(((AbstractC39090m.DrawerInput) drawerStatus).getInput(), false, 2, null);
                interfaceC3048aMo12172C.mo12271u(1530147168);
                boolean z15 = (i15 & 896) == 256;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: gb2.i
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C29262r0.m87044i0(onClose);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                Function0 function0 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(1530148955);
                boolean z16 = (i15 & 7168) == 2048;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z16 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: gb2.j
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C29262r0.m87046j0(onDrawerResult, (TripsViewData) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                Function1 function1 = (Function1) objMo12199O2;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(1530151694);
                boolean z17 = (458752 & i15) == 131072;
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (z17 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: gb2.k
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C29262r0.m87048k0(onActionPerformed);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C21563t.m63319l(null, null, plan, function0, function1, (Function0) objMo12199O3, interfaceC3048aMo12172C, 0, 3);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gb2.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C29262r0.m87050l0(z14, viewData, onClose, onDrawerResult, drawerStatus, onActionPerformed, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i0 */
    public static final Unit m87044i0(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: j0 */
    public static final Unit m87046j0(Function1 function1, TripsViewData tripsViewData) {
        function1.invoke(tripsViewData);
        return Unit.f159932a;
    }

    /* renamed from: k0 */
    public static final Unit m87048k0(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: l0 */
    public static final Unit m87050l0(boolean z14, TripsSaveCohesionSheetViewData tripsSaveCohesionSheetViewData, Function0 function0, Function1 function1, AbstractC39090m abstractC39090m, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m87042h0(z14, tripsSaveCohesionSheetViewData, function0, function1, abstractC39090m, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m0 */
    public static final void m87052m0(final Modifier modifier, final TripsSaveCohesionSheetViewData tripsSaveCohesionSheetViewData, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-87217956);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tripsSaveCohesionSheetViewData) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-87217956, i15, -1, "com.eg.shareduicomponents.legacy.trips.bottomsheet.SaveSheetImage (TripSaveCohesionBottomSheet.kt:463)");
            }
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(-1994357621, true, new b(modifier, tripsSaveCohesionSheetViewData, function0), interfaceC3048aMo12172C, 54), 2, null), EnumC68177b.f272714f, null, null, EnumC68178c.f272727d, false, false, 108, null), C1998d1.m7348k(C2043r1.m7573h(modifier, 0.0f, 1, null), C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b)), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gb2.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C29262r0.m87054n0(modifier, tripsSaveCohesionSheetViewData, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n0 */
    public static final Unit m87054n0(Modifier modifier, TripsSaveCohesionSheetViewData tripsSaveCohesionSheetViewData, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m87052m0(modifier, tripsSaveCohesionSheetViewData, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o0 */
    public static final void m87056o0(final Modifier modifier, final TripsButtonVM tripsButtonVM, final Function0<Unit> function0, final Function0<Unit> function02, final Function0<Unit> function03, final Function0<Unit> function04, InterfaceC3048a interfaceC3048a, final int i14) {
        Modifier modifier2;
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1629942100);
        if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(tripsButtonVM) : interfaceC3048aMo12172C.mo12203Q(tripsButtonVM) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function03) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function04) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1629942100, i15, -1, "com.eg.shareduicomponents.legacy.trips.bottomsheet.SecondaryButtonTrip (TripSaveCohesionBottomSheet.kt:409)");
            }
            if ((tripsButtonVM != null ? tripsButtonVM.getAction() : null) instanceof AbstractC24458p.TripsShareTripAction) {
                interfaceC3048aMo12172C.mo12271u(-414574681);
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "TripShareButton");
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
                InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2024l c2024l = C2024l.f10204a;
                ContextInput contextInput = ((InterfaceC74575g) interfaceC3048aMo12172C.mo12231e(C66903q.m209712K())).contextInput();
                AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
                AbstractC46506w0.Present presentM146518b = companion2.m146518b(Constants.OPTIONAL_PAGE_ID_HOTEL_PDP);
                sk3 sk3Var = sk3.f200872o;
                SocialShareActionArgument socialShareActionArgument = new SocialShareActionArgument(new ShareDestinationContextInput(null, null, null, null, null, companion2.m146518b(((AbstractC24458p.TripsShareTripAction) tripsButtonVM.getAction()).getTripId()), 31, null), xx1.f206408l, sk3Var, null, Constants.OPTIONAL_PAGE_ID_HOTEL_PDP, null, null, 104, null);
                EnumC82438h enumC82438h = EnumC82438h.f340253g;
                interfaceC3048aMo12172C.mo12271u(-1454499722);
                boolean z14 = ((458752 & i15) == 131072) | ((i15 & 7168) == 2048);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: gb2.s
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C29262r0.m87058p0(function04, function02);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                int i16 = i15 << 6;
                C69565c.m217260b(sk3Var, presentM146518b, null, null, contextInput, null, null, null, false, null, null, null, modifier2, socialShareActionArgument, enumC82438h, true, function03, (Function0) objMo12199O, interfaceC3048aMo12172C, 6, (i16 & 896) | 221184 | (SocialShareActionArgument.f278860h << 9) | (i16 & 3670016), 4076);
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-413475545);
                m87003Q(modifier, tripsButtonVM, function0, function02, interfaceC3048aMo12172C, (i15 & 14) | (C62959d.f251130g << 3) | (i15 & 112) | (i15 & 896) | (i15 & 7168));
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gb2.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C29262r0.m87060q0(modifier, tripsButtonVM, function0, function02, function03, function04, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p0 */
    public static final Unit m87058p0(Function0 function0, Function0 function02) {
        function0.invoke();
        function02.invoke();
        return Unit.f159932a;
    }

    /* renamed from: q0 */
    public static final Unit m87060q0(Modifier modifier, TripsButtonVM tripsButtonVM, Function0 function0, Function0 function02, Function0 function03, Function0 function04, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m87056o0(modifier, tripsButtonVM, function0, function02, function03, function04, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x051d  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0580  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x05c1  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x05fc  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x060e  */
    /* JADX WARN: Removed duplicated region for block: B:257:? A[RETURN, SYNTHETIC] */
    /* renamed from: r0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m87062r0(androidx.compose.p019ui.Modifier r42, @org.jetbrains.annotations.NotNull final java.lang.String r43, @org.jetbrains.annotations.NotNull final kb2.TripsSaveCohesionSheetViewData r44, final boolean r45, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r46, kotlin.jvm.functions.Function1<? super kb2.TripsViewData, kotlin.Unit> r47, kotlin.jvm.functions.Function0<kotlin.Unit> r48, gb2.C29264s0 r49, kotlin.jvm.functions.Function0<kotlin.Unit> r50, kotlin.jvm.functions.Function0<kotlin.Unit> r51, androidx.compose.runtime.InterfaceC3048a r52, final int r53, final int r54) {
        /*
            Method dump skipped, instructions count: 1571
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gb2.C29262r0.m87062r0(androidx.compose.ui.Modifier, java.lang.String, kb2.m1, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, gb2.s0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: s0 */
    public static final Unit m87064s0(TripsViewData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: t0 */
    public static final boolean m87066t0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: u0 */
    public static final void m87068u0(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: v0 */
    public static final Unit m87070v0(Function0 function0, InterfaceC53449i1 interfaceC53449i1) {
        m87068u0(interfaceC53449i1, false);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: w0 */
    public static final Unit m87072w0(final InterfaceC77835d interfaceC77835d, Function0 function0, Function1 function1, InterfaceC53449i1 interfaceC53449i1, TripsSaveCohesionSheetViewData tripsSaveCohesionSheetViewData, String str, TripsViewData tripsViewData) {
        List<TripsView.TripsSideEffect> listM116741d;
        if (tripsViewData != null) {
            function1.invoke(tripsViewData);
        }
        interfaceC77835d.publish(new C74250m());
        if (tripsViewData != null && (listM116741d = tripsViewData.m116741d()) != null) {
            for (TripsView.TripsSideEffect tripsSideEffect : listM116741d) {
                m87068u0(interfaceC53449i1, false);
                if (tripsSideEffect.getTripsChangeSaveItemState() != null) {
                    tripsSaveCohesionSheetViewData.m116766h(str, tripsSideEffect, new Function1() { // from class: gb2.g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C29262r0.m87074x0(interfaceC77835d, (C74245j0) obj);
                        }
                    });
                }
                if (tripsSideEffect.getTripsSaveActionSheet() != null) {
                    tripsSaveCohesionSheetViewData.m116765g(str, tripsSideEffect, new Function1() { // from class: gb2.h
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C29262r0.m87076y0(interfaceC77835d, (C74237f0) obj);
                        }
                    });
                }
            }
        }
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: x0 */
    public static final Unit m87074x0(InterfaceC77835d interfaceC77835d, C74245j0 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        interfaceC77835d.publish(signal);
        return Unit.f159932a;
    }

    /* renamed from: y0 */
    public static final Unit m87076y0(InterfaceC77835d interfaceC77835d, C74237f0 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        interfaceC77835d.publish(signal);
        return Unit.f159932a;
    }

    /* renamed from: z0 */
    public static final Unit m87078z0(Function1 function1, TripsViewData tripsViewData) {
        function1.invoke(tripsViewData);
        return Unit.f159932a;
    }
}
