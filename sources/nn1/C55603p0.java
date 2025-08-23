package nn1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material.C2738f2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.NetworkExceptions;
import com.expedia.cars.utils.ReqResponseLog;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18461t0;
import com.expediagroup.egds.tokens.C18518c;
import com.google.android.gms.location.GeofenceStatusCodes;
import com.p063eg.shareduicomponents.checkout.common.ModuleNullDataEvent;
import com.p063eg.shareduicomponents.checkout.common.ModulePresentedEvent;
import com.p063eg.shareduicomponents.checkout.common.ModuleToggleClickedEvent;
import com.p063eg.shareduicomponents.checkout.common.composable.C9033a;
import com.p063eg.shareduicomponents.checkout.common.composable.C9039d;
import com.p063eg.shareduicomponents.checkout.common.composable.C9047j;
import du3.C23268a;
import ge.EgdsButton;
import ge.EgdsHeading;
import ge.EgdsStandardSwitch;
import iz2.InterfaceC35841c;
import jm1.C37230g1;
import jm1.C37256n;
import jm1.C37257n0;
import jm1.C37259o;
import jm1.C37270r1;
import jm1.C37271s;
import jm1.C37273s1;
import jm1.C37276t1;
import jm1.ConflictBottomSheetData;
import jm1.EnumC37216d;
import jm1.InterfaceC37222e1;
import ke.ClientSideAnalytics;
import ki.GiftCardConflictPopup;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.um0;
import md0.xx1;
import nn1.C55603p0;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Http2Connection;
import okio.Segment;
import on1.C57968b;
import on1.EnumC57967a;
import org.jetbrains.annotations.NotNull;
import p320ii.OneKeyCheckoutBurnQuery;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qn1.C62672i;
import qn1.C62675l;
import qq1.C62931l;
import rn1.LoyaltyBurnUiState;
import rz2.C66903q;
import s72.C68042r;
import sb3.EGDSCardContent;
import sb3.EnumC68178c;
import tz2.AbstractC74583o;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import vq1.C78226i;
import x12.C81455a;
import xv3.C84060e1;
import xv3.InterfaceC84103o0;

/* compiled from: LoyaltyBurnModule.kt */
@Metadata(m122959d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a¯\u0001\u0010\u0018\u001a\u00020\f2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000b2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001aÑ\u0001\u0010*\u001a\u00020\f2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u001a2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b2\u001a\u0010\u001d\u001a\u0016\u0012\u0004\u0012\u00020\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\f0\u001b2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&2\u0006\u0010\u0015\u001a\u00020\u000b2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010)\u001a\u00020(H\u0003¢\u0006\u0004\b*\u0010+\u001aÓ\u0001\u0010/\u001a\u00020\f2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010,2\b\u0010.\u001a\u0004\u0018\u00010-2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b2\u001a\u0010\u001d\u001a\u0016\u0012\u0004\u0012\u00020\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\f0\u001b2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&2\u0006\u0010\u0015\u001a\u00020\u000b2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0003¢\u0006\u0004\b/\u00100\u001aa\u00103\u001a\u00020\f2\u0006\u00101\u001a\u00020\u000b2\u0006\u00102\u001a\u00020-2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\"2\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010%\u001a\u00020$2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b3\u00104\u001a§\u0001\u00105\u001a\u00020\f2\u0006\u00102\u001a\u00020-2\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b2\u001a\u0010\u001d\u001a\u0016\u0012\u0004\u0012\u00020\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\f0\u001b2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&2\u0006\u0010\u0015\u001a\u00020\u000b2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0003¢\u0006\u0004\b5\u00106\u001aM\u0010<\u001a\u00020\f2\b\u00108\u001a\u0004\u0018\u0001072\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010)\u001a\u00020(2\u0006\u0010!\u001a\u00020 2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\f092\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\f09H\u0003¢\u0006\u0004\b<\u0010=\u001aC\u0010@\u001a\u00020\f2\u0006\u0010?\u001a\u00020>2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\f092\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\f092\u0006\u0010!\u001a\u00020 2\u0006\u0010)\u001a\u00020(H\u0003¢\u0006\u0004\b@\u0010A\u001ao\u0010C\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u00102\u001a\u00020-2\u0006\u00101\u001a\u00020\u000b2\u0012\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\u0004\u001a\u00020\u00032\u001a\u0010\u001d\u001a\u0016\u0012\u0004\u0012\u00020\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\f0\u001b2\u0006\u0010\u0014\u001a\u00020\u000bH\u0003¢\u0006\u0004\bC\u0010D\u001ao\u0010G\u001a\u00020\f2\u0006\u00101\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020E2\u001a\u0010\u001d\u001a\u0016\u0012\u0004\u0012\u00020\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\f0\u001b2\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\u0014\u001a\u00020\u000bH\u0003¢\u0006\u0004\bG\u0010H\u001a\u0017\u0010I\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\bI\u0010J\u001a\u0017\u0010L\u001a\u00020\f2\u0006\u0010K\u001a\u00020\u0006H\u0003¢\u0006\u0004\bL\u0010M\u001aK\u0010P\u001a\u00020\f2\u0006\u0010F\u001a\u00020N2\u0006\u00101\u001a\u00020\u000b2\u0012\u0010O\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$H\u0003¢\u0006\u0004\bP\u0010Q\u001a-\u0010T\u001a\u00020\f2\u0006\u0010'\u001a\u00020&2\u0006\u0010R\u001a\u00020\u001e2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020\f09H\u0002¢\u0006\u0004\bT\u0010U¨\u0006X²\u0006\f\u0010W\u001a\u00020V8\nX\u008a\u0084\u0002²\u0006\u000e\u0010.\u001a\u0004\u0018\u00010-8\nX\u008a\u0084\u0002"}, m122960d2 = {"Luz2/d;", "Lii/b$b;", "result", "Lmd0/xx1;", "lineOfBusinessDomain", "Lma/w0;", "", "checkoutSessionId", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "", "", "enableLoyaltyBurnToggleLoadingState", "Lnn1/s0;", "loyaltyBurnViewModel", "Lqn1/l;", "loyaltyPartialBurnViewModel", "Liz2/c;", "refreshDataAction", "shouldShowCompressedBurnModule", "isPaypalTnlEnabled", "toggleCentreLoadingSpinner", "partialBurnInputFocusState", "b0", "(Luz2/d;Lmd0/xx1;Lma/w0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lnn1/s0;Lqn1/l;Liz2/c;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "Luz2/d$c;", "Lkotlin/Function2;", "Lon1/a;", "trackLoyaltyBurnModuleEvent", "Lxv3/o0;", "coroutineScope", "Landroidx/compose/material/f2;", "bottomSheetDialogState", "Lmd0/u40;", "contextInput", "Ltz2/u;", "telemetryProvider", "Lvj0/d;", "signalProvider", "Lcq1/j;", "bottomSheetDialogHelper", "R", "(Luz2/d$c;Lkotlin/jvm/functions/Function1;Lnn1/s0;Lqn1/l;Lma/w0;Lmd0/xx1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lxv3/o0;Landroidx/compose/material/f2;ZLmd0/u40;Ltz2/u;Lvj0/d;ZLkotlin/jvm/functions/Function1;Lcq1/j;Landroidx/compose/runtime/a;II)V", "Luz2/d$a;", "Lii/b$h;", "oneKeyCheckoutBurnStateResponse", "O", "(Luz2/d$a;Lii/b$h;Lkotlin/jvm/functions/Function1;Lnn1/s0;Lqn1/l;Lma/w0;Lmd0/xx1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lxv3/o0;Landroidx/compose/material/f2;ZLmd0/u40;Ltz2/u;Lvj0/d;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "isLoyaltyBurnApplied", ReqResponseLog.KEY_RESPONSE, "J0", "(ZLii/b$h;Lnn1/s0;Lmd0/u40;Lma/w0;Lmd0/xx1;Ltz2/u;Lkotlin/jvm/functions/Function1;)V", "s0", "(Lii/b$h;Lnn1/s0;Lma/w0;Lmd0/xx1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lxv3/o0;Landroidx/compose/material/f2;ZLmd0/u40;Ltz2/u;Lvj0/d;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lii/b$d;", "giftCardConflictPopup", "Lkotlin/Function0;", "onUseLoyaltyCashClick", "onUseGiftCardClick", "z0", "(Lii/b$d;Lxv3/o0;Lcq1/j;Landroidx/compose/material/f2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lki/i;", "data", "K", "(Lki/i;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/material/f2;Lcq1/j;Landroidx/compose/runtime/a;I)V", "onLoyaltyBurnToggleChanged", "r0", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lii/b$h;ZLkotlin/jvm/functions/Function1;Lmd0/xx1;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/runtime/a;I)V", "Lii/b$f;", "switch", "o0", "(ZLii/b$f;Lkotlin/jvm/functions/Function2;Ltz2/u;Ljava/lang/String;Lmd0/xx1;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/a;I)V", "Z", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "title", "X", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lge/u8;", "onLoyaltyBurnToggle", "j0", "(Lge/u8;ZLkotlin/jvm/functions/Function1;ZLjava/lang/String;Ltz2/u;Landroidx/compose/runtime/a;I)V", "scope", "onModuleRefreshRequested", "F0", "(Lvj0/d;Lxv3/o0;Lkotlin/jvm/functions/Function0;)V", "Lrn1/a;", "loyaltyBurnUiState", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nn1.p0 */
/* loaded from: classes18.dex */
public final class C55603p0 {

    /* compiled from: LoyaltyBurnModule.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.loyalty.LoyaltyBurnModuleKt$LoyaltyBurnModule$4$1", m123675f = "LoyaltyBurnModule.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: nn1.p0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f220239d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC77835d f220240e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC84103o0 f220241f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC35841c f220242g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC77835d interfaceC77835d, InterfaceC84103o0 interfaceC84103o0, InterfaceC35841c interfaceC35841c, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f220240e = interfaceC77835d;
            this.f220241f = interfaceC84103o0;
            this.f220242g = interfaceC35841c;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: n */
        public static final Unit m173468n(InterfaceC35841c interfaceC35841c) {
            interfaceC35841c.invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f220240e, this.f220241f, this.f220242g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f220239d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC77835d interfaceC77835d = this.f220240e;
            InterfaceC84103o0 interfaceC84103o0 = this.f220241f;
            final InterfaceC35841c interfaceC35841c = this.f220242g;
            C55603p0.m173389F0(interfaceC77835d, interfaceC84103o0, new Function0() { // from class: nn1.o0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C55603p0.a.m173468n(interfaceC35841c);
                }
            });
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LoyaltyBurnModule.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.loyalty.LoyaltyBurnModuleKt$SectionContainer$1$1", m123675f = "LoyaltyBurnModule.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: nn1.p0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f220243d;

        /* renamed from: e */
        public final /* synthetic */ C55612s0 f220244e;

        /* renamed from: f */
        public final /* synthetic */ OneKeyCheckoutBurnQuery.OneKeyCheckoutBurn f220245f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC77835d f220246g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C55612s0 c55612s0, OneKeyCheckoutBurnQuery.OneKeyCheckoutBurn oneKeyCheckoutBurn, InterfaceC77835d interfaceC77835d, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f220244e = c55612s0;
            this.f220245f = oneKeyCheckoutBurn;
            this.f220246g = interfaceC77835d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f220244e, this.f220245f, this.f220246g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            EgdsStandardSwitch egdsStandardSwitch;
            EgdsStandardSwitch egdsStandardSwitch2;
            C23268a.m68194g();
            if (this.f220243d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C55612s0 c55612s0 = this.f220244e;
            OneKeyCheckoutBurnQuery.OnEGDSStandardSwitch onEGDSStandardSwitch = this.f220245f.getElement().getOnEGDSStandardSwitch();
            boolean checked = false;
            c55612s0.m173500G3((onEGDSStandardSwitch == null || (egdsStandardSwitch2 = onEGDSStandardSwitch.getEgdsStandardSwitch()) == null) ? false : egdsStandardSwitch2.getChecked());
            OneKeyCheckoutBurnQuery.OnEGDSStandardSwitch onEGDSStandardSwitch2 = this.f220245f.getElement().getOnEGDSStandardSwitch();
            if (onEGDSStandardSwitch2 != null && (egdsStandardSwitch = onEGDSStandardSwitch2.getEgdsStandardSwitch()) != null) {
                checked = egdsStandardSwitch.getChecked();
            }
            this.f220244e.m173495B3().setValue(Boxing.m123669a(checked));
            if (checked) {
                this.f220246g.publish(new C37273s1("loyalty_burn", null));
            } else {
                this.f220246g.publish(new C37270r1("loyalty_burn", null));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LoyaltyBurnModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nn1.p0$c */
    public static final class c implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f220247d;

        /* renamed from: e */
        public final /* synthetic */ OneKeyCheckoutBurnQuery.OnEGDSStandardSwitch f220248e;

        /* renamed from: f */
        public final /* synthetic */ Function2<EnumC57967a, String, Unit> f220249f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74589u f220250g;

        /* renamed from: h */
        public final /* synthetic */ String f220251h;

        /* renamed from: i */
        public final /* synthetic */ xx1 f220252i;

        /* renamed from: j */
        public final /* synthetic */ Function1<Boolean, Unit> f220253j;

        /* renamed from: k */
        public final /* synthetic */ boolean f220254k;

        /* compiled from: LoyaltyBurnModule.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: nn1.p0$c$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ boolean f220255d;

            /* renamed from: e */
            public final /* synthetic */ OneKeyCheckoutBurnQuery.OnEGDSStandardSwitch f220256e;

            /* renamed from: f */
            public final /* synthetic */ Function2<EnumC57967a, String, Unit> f220257f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC74589u f220258g;

            /* renamed from: h */
            public final /* synthetic */ String f220259h;

            /* renamed from: i */
            public final /* synthetic */ xx1 f220260i;

            /* renamed from: j */
            public final /* synthetic */ Function1<Boolean, Unit> f220261j;

            /* renamed from: k */
            public final /* synthetic */ boolean f220262k;

            /* JADX WARN: Multi-variable type inference failed */
            public a(boolean z14, OneKeyCheckoutBurnQuery.OnEGDSStandardSwitch onEGDSStandardSwitch, Function2<? super EnumC57967a, ? super String, Unit> function2, InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, Function1<? super Boolean, Unit> function1, boolean z15) {
                this.f220255d = z14;
                this.f220256e = onEGDSStandardSwitch;
                this.f220257f = function2;
                this.f220258g = interfaceC74589u;
                this.f220259h = str;
                this.f220260i = xx1Var;
                this.f220261j = function1;
                this.f220262k = z15;
            }

            /* renamed from: a */
            public final void m173470a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-902304061, i14, -1, "com.eg.shareduicomponents.checkout.loyalty.SectionContainer.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LoyaltyBurnModule.kt:612)");
                }
                C55603p0.m173444o0(this.f220255d, this.f220256e, this.f220257f, this.f220258g, this.f220259h, this.f220260i, this.f220261j, this.f220262k, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m173470a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c(boolean z14, OneKeyCheckoutBurnQuery.OnEGDSStandardSwitch onEGDSStandardSwitch, Function2<? super EnumC57967a, ? super String, Unit> function2, InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, Function1<? super Boolean, Unit> function1, boolean z15) {
            this.f220247d = z14;
            this.f220248e = onEGDSStandardSwitch;
            this.f220249f = function2;
            this.f220250g = interfaceC74589u;
            this.f220251h = str;
            this.f220252i = xx1Var;
            this.f220253j = function1;
            this.f220254k = z15;
        }

        /* renamed from: a */
        public final void m173469a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1780064513, i14, -1, "com.eg.shareduicomponents.checkout.loyalty.SectionContainer.<anonymous>.<anonymous>.<anonymous> (LoyaltyBurnModule.kt:608)");
            }
            C18436j.m46011a(new EGDSCardContent(true, null, C76975c.m241308e(-902304061, true, new a(this.f220247d, this.f220248e, this.f220249f, this.f220250g, this.f220251h, this.f220252i, this.f220253j, this.f220254k), interfaceC3048a, 54), 2, null), null, interfaceC3048a, EGDSCardContent.f272734d, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m173469a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LoyaltyBurnModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nn1.p0$d */
    public /* synthetic */ class d {

        /* renamed from: a */
        public static final /* synthetic */ int[] f220263a;

        static {
            int[] iArr = new int[EnumC37216d.values().length];
            try {
                iArr[EnumC37216d.f143029o.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC37216d.f143028n.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC37216d.f143037w.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC37216d.f143033s.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f220263a = iArr;
        }
    }

    /* renamed from: A0 */
    public static final Unit m173379A0(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, Function0 function0) {
        C9033a.m35720a(interfaceC84103o0, c2738f2);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: B0 */
    public static final Unit m173381B0(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, Function0 function0) {
        C9033a.m35720a(interfaceC84103o0, c2738f2);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: C0 */
    public static final Unit m173383C0(OneKeyCheckoutBurnQuery.GiftCardConflictPopup giftCardConflictPopup, InterfaceC84103o0 interfaceC84103o0, C20475j c20475j, C2738f2 c2738f2, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m173466z0(giftCardConflictPopup, interfaceC84103o0, c20475j, c2738f2, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F0 */
    public static final void m173389F0(InterfaceC77835d interfaceC77835d, InterfaceC84103o0 interfaceC84103o0, final Function0<Unit> function0) {
        Function1 function1 = new Function1() { // from class: nn1.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C55603p0.m173391G0(function0, (C37276t1) obj);
            }
        };
        interfaceC77835d.subscribe(Reflection.m123839c(C37276t1.class), interfaceC84103o0, C84060e1.m264496c(), null, function1);
        Function1 function12 = new Function1() { // from class: nn1.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C55603p0.m173393H0(function0, (C37259o) obj);
            }
        };
        interfaceC77835d.subscribe(Reflection.m123839c(C37259o.class), interfaceC84103o0, C84060e1.m264496c(), null, function12);
        Function1 function13 = new Function1() { // from class: nn1.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C55603p0.m173395I0(function0, (C37271s) obj);
            }
        };
        interfaceC77835d.subscribe(Reflection.m123839c(C37271s.class), interfaceC84103o0, C84060e1.m264496c(), null, function13);
    }

    /* renamed from: G0 */
    public static final Unit m173391G0(Function0 function0, C37276t1 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        int i14 = d.f220263a[signal.getPayload().getSignal().ordinal()];
        if (i14 == 1 || i14 == 2 || i14 == 3) {
            function0.invoke();
        } else if (i14 == 4 && Intrinsics.m123810e(signal.getModuleName(), "LOYALTY_BURN_MODULE")) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: H0 */
    public static final Unit m173393H0(Function0 function0, C37259o signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (signal.getModuleName().equals("gift_card_module")) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: I0 */
    public static final Unit m173395I0(Function0 function0, C37271s signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (signal.getPayload().getTargetModule().equals("loyalty_burn")) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: J0 */
    public static final void m173397J0(boolean z14, @NotNull final OneKeyCheckoutBurnQuery.OneKeyCheckoutBurn response, @NotNull final C55612s0 loyaltyBurnViewModel, @NotNull ContextInput contextInput, @NotNull AbstractC46506w0<String> checkoutSessionId, @NotNull xx1 lineOfBusinessDomain, @NotNull InterfaceC74589u telemetryProvider, @NotNull Function1<? super Boolean, Unit> toggleCentreLoadingSpinner) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(loyaltyBurnViewModel, "loyaltyBurnViewModel");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(lineOfBusinessDomain, "lineOfBusinessDomain");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        Intrinsics.checkNotNullParameter(toggleCentreLoadingSpinner, "toggleCentreLoadingSpinner");
        String strM146515a = checkoutSessionId.m146515a();
        if (strM146515a == null) {
            strM146515a = "";
        }
        loyaltyBurnViewModel.m173501H3(z14, contextInput, strM146515a, lineOfBusinessDomain, telemetryProvider, new Function0() { // from class: nn1.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C55603p0.m173399K0(loyaltyBurnViewModel, response);
            }
        }, toggleCentreLoadingSpinner);
    }

    /* renamed from: K */
    public static final void m173398K(final GiftCardConflictPopup giftCardConflictPopup, final Function0<Unit> function0, final Function0<Unit> function02, final C2738f2 c2738f2, final C20475j c20475j, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1095840802);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(giftCardConflictPopup) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(c2738f2) : interfaceC3048aMo12172C.mo12203Q(c2738f2) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= (32768 & i14) == 0 ? interfaceC3048aMo12172C.mo12268t(c20475j) : interfaceC3048aMo12172C.mo12203Q(c20475j) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1095840802, i15, -1, "com.eg.shareduicomponents.checkout.loyalty.ConflictGiftCardSheet (LoyaltyBurnModule.kt:517)");
            }
            String str = "";
            String str2 = str;
            for (GiftCardConflictPopup.ChoiceButton choiceButton : giftCardConflictPopup.m121597a()) {
                EgdsButton egdsButton = choiceButton.getEgdsButton();
                if (Intrinsics.m123810e(egdsButton != null ? egdsButton.get__typename() : null, ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE)) {
                    String primary = choiceButton.getEgdsButton().getPrimary();
                    str = primary == null ? "" : primary;
                }
                EgdsButton egdsButton2 = choiceButton.getEgdsButton();
                if (Intrinsics.m123810e(egdsButton2 != null ? egdsButton2.get__typename() : null, ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE)) {
                    String primary2 = choiceButton.getEgdsButton().getPrimary();
                    str2 = primary2 == null ? "" : primary2;
                }
            }
            interfaceC3048aMo12172C.mo12271u(566512039);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(giftCardConflictPopup);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                ConflictBottomSheetData conflictBottomSheetData = new ConflictBottomSheetData(giftCardConflictPopup.getHeading(), giftCardConflictPopup.getMessage(), str, str2, new Function0() { // from class: nn1.m
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C55603p0.m173400L(function0);
                    }
                }, new Function0() { // from class: nn1.n
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C55603p0.m173401M(function02);
                    }
                }, null, null, false, 448, null);
                interfaceC3048aMo12172C.mo12187I(conflictBottomSheetData);
                objMo12199O = conflictBottomSheetData;
            }
            interfaceC3048aMo12172C.mo12262r();
            int i16 = i15 >> 3;
            C9047j.m35744e(null, (ConflictBottomSheetData) objMo12199O, c2738f2, c20475j, interfaceC3048aMo12172C, (C2738f2.f14586e << 6) | (i16 & 896) | (C20475j.f70343e << 9) | (i16 & 7168), 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nn1.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55603p0.m173402N(giftCardConflictPopup, function0, function02, c2738f2, c20475j, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: K0 */
    public static final Unit m173399K0(C55612s0 c55612s0, OneKeyCheckoutBurnQuery.OneKeyCheckoutBurn oneKeyCheckoutBurn) {
        c55612s0.m173503v3(oneKeyCheckoutBurn);
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m173400L(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m173401M(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m173402N(GiftCardConflictPopup giftCardConflictPopup, Function0 function0, Function0 function02, C2738f2 c2738f2, C20475j c20475j, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m173398K(giftCardConflictPopup, function0, function02, c2738f2, c20475j, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final void m173403O(final AbstractC76863d.Error<OneKeyCheckoutBurnQuery.Data> error, final OneKeyCheckoutBurnQuery.OneKeyCheckoutBurn oneKeyCheckoutBurn, final Function1<? super Boolean, Unit> function1, final C55612s0 c55612s0, final C62675l c62675l, final AbstractC46506w0<String> abstractC46506w0, final xx1 xx1Var, final Modifier modifier, Function2<? super EnumC57967a, ? super String, Unit> function2, final InterfaceC84103o0 interfaceC84103o0, final C2738f2 c2738f2, final boolean z14, final ContextInput contextInput, final InterfaceC74589u interfaceC74589u, final InterfaceC77835d interfaceC77835d, final boolean z15, final Function1<? super Boolean, Unit> function12, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        C62675l c62675l2;
        int i17;
        final Function2<? super EnumC57967a, ? super String, Unit> function22 = function2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1116054154);
        if ((i14 & 6) == 0) {
            i16 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(error) : interfaceC3048aMo12172C.mo12203Q(error) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(oneKeyCheckoutBurn) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(c55612s0) ? 2048 : 1024;
        }
        int i18 = i14 & 24576;
        int i19 = Segment.SIZE;
        if (i18 == 0) {
            c62675l2 = c62675l;
            i16 |= interfaceC3048aMo12172C.mo12203Q(c62675l2) ? 16384 : 8192;
        } else {
            c62675l2 = c62675l;
        }
        if ((i14 & 196608) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(abstractC46506w0) ? 131072 : 65536;
        }
        if ((i14 & 1572864) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(xx1Var) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((i14 & 12582912) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 8388608 : 4194304;
        }
        if ((i14 & 100663296) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function22) ? 67108864 : 33554432;
        }
        if ((i14 & 805306368) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(interfaceC84103o0) ? 536870912 : 268435456;
        }
        if ((i15 & 6) == 0) {
            i17 = i15 | ((i15 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(c2738f2) : interfaceC3048aMo12172C.mo12203Q(c2738f2) ? 4 : 2);
        } else {
            i17 = i15;
        }
        if ((i15 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(contextInput) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            if (interfaceC3048aMo12172C.mo12203Q(interfaceC77835d)) {
                i19 = 16384;
            }
            i17 |= i19;
        }
        if ((i15 & 196608) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12274v(z15) ? 131072 : 65536;
        }
        if ((i15 & 1572864) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(function12) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        int i24 = i17;
        if ((i16 & 306783379) == 306783378 && (599187 & i24) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1116054154, i16, i24, "com.eg.shareduicomponents.checkout.loyalty.HandleError (LoyaltyBurnModule.kt:326)");
            }
            if ((Intrinsics.m123810e(error.getThrowable().getClass().getSimpleName(), NetworkExceptions.APOLLO_NO_NETWORK_HTTP_EXCEPTION) || Intrinsics.m123810e(error.getThrowable().getClass().getSimpleName(), NetworkExceptions.UNKNOWN_HOST_EXCEPTION)) && oneKeyCheckoutBurn != null) {
                if (oneKeyCheckoutBurn.getElement().getOnOneKeyCheckoutPartialBurnToggle() != null) {
                    interfaceC3048aMo12172C.mo12271u(-1741482167);
                    C62672i.m195011i(oneKeyCheckoutBurn, abstractC46506w0, c62675l2, function1, interfaceC3048aMo12172C, ((i16 >> 12) & 112) | ((i16 >> 6) & 896) | ((i16 << 3) & 7168), 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-1741226293);
                    interfaceC3048aMo12172C.mo12271u(1190775905);
                    boolean z16 = ((458752 & i24) == 131072) | ((3670016 & i24) == 1048576);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (z16 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: nn1.j0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C55603p0.m173404P(z15, function12, ((Boolean) obj).booleanValue());
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    Function1 function13 = (Function1) objMo12199O;
                    interfaceC3048aMo12172C.mo12262r();
                    int i25 = i16 >> 9;
                    int i26 = ((i16 >> 6) & 112) | (i25 & 896) | (i25 & 7168) | (57344 & i25) | (458752 & i25) | (i25 & 3670016) | (C2738f2.f14586e << 21);
                    int i27 = i24 << 21;
                    m173452s0(oneKeyCheckoutBurn, c55612s0, abstractC46506w0, xx1Var, modifier, function22, interfaceC84103o0, c2738f2, z14, contextInput, interfaceC74589u, interfaceC77835d, z15, function13, interfaceC3048aMo12172C, i26 | (29360128 & i27) | (234881024 & i27) | (i27 & 1879048192), (i24 >> 9) & 1022);
                    function22 = function22;
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            function22.invoke(EnumC57967a.f230521l, null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nn1.k0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55603p0.m173405Q(error, oneKeyCheckoutBurn, function1, c55612s0, c62675l, abstractC46506w0, xx1Var, modifier, function22, interfaceC84103o0, c2738f2, z14, contextInput, interfaceC74589u, interfaceC77835d, z15, function12, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: P */
    public static final Unit m173404P(boolean z14, Function1 function1, boolean z15) {
        if (z14) {
            function1.invoke(Boolean.valueOf(z15));
        }
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m173405Q(AbstractC76863d.Error error, OneKeyCheckoutBurnQuery.OneKeyCheckoutBurn oneKeyCheckoutBurn, Function1 function1, C55612s0 c55612s0, C62675l c62675l, AbstractC46506w0 abstractC46506w0, xx1 xx1Var, Modifier modifier, Function2 function2, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, boolean z14, ContextInput contextInput, InterfaceC74589u interfaceC74589u, InterfaceC77835d interfaceC77835d, boolean z15, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m173403O(error, oneKeyCheckoutBurn, function1, c55612s0, c62675l, abstractC46506w0, xx1Var, modifier, function2, interfaceC84103o0, c2738f2, z14, contextInput, interfaceC74589u, interfaceC77835d, z15, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15));
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final void m173406R(final AbstractC76863d.Success<OneKeyCheckoutBurnQuery.Data> success, final Function1<? super Boolean, Unit> function1, C55612s0 c55612s0, final C62675l c62675l, final AbstractC46506w0<String> abstractC46506w0, final xx1 xx1Var, final Modifier modifier, final Function2<? super EnumC57967a, ? super String, Unit> function2, final InterfaceC84103o0 interfaceC84103o0, final C2738f2 c2738f2, final boolean z14, final ContextInput contextInput, InterfaceC74589u interfaceC74589u, final InterfaceC77835d interfaceC77835d, final boolean z15, final Function1<? super Boolean, Unit> function12, final C20475j c20475j, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        int i17;
        int i18;
        int i19;
        OneKeyCheckoutBurnQuery.OneKeyCheckoutBurn oneKeyCheckoutBurn;
        C55612s0 c55612s02;
        AbstractC46506w0<String> abstractC46506w02;
        InterfaceC3048a interfaceC3048a2;
        final C55612s0 c55612s03;
        Unit unit;
        ContextInput contextInput2 = contextInput;
        final InterfaceC74589u interfaceC74589u2 = interfaceC74589u;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1577626828);
        if ((i14 & 6) == 0) {
            i16 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(success) : interfaceC3048aMo12172C.mo12203Q(success) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(c55612s0) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(c62675l) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(abstractC46506w0) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(xx1Var) ? 131072 : 65536;
        }
        if ((i14 & 1572864) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((i14 & 12582912) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 8388608 : 4194304;
        }
        if ((i14 & 100663296) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(interfaceC84103o0) ? 67108864 : 33554432;
        }
        if ((i14 & 805306368) == 0) {
            i16 |= (i14 & 1073741824) == 0 ? interfaceC3048aMo12172C.mo12268t(c2738f2) : interfaceC3048aMo12172C.mo12203Q(c2738f2) ? 536870912 : 268435456;
        }
        if ((i15 & 6) == 0) {
            i17 = i15 | (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2);
        } else {
            i17 = i15;
        }
        if ((i15 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(contextInput2) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74589u2) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12274v(z15) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i15) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 131072 : 65536;
        }
        if ((1572864 & i15) == 0) {
            i17 |= (2097152 & i15) == 0 ? interfaceC3048aMo12172C.mo12268t(c20475j) : interfaceC3048aMo12172C.mo12203Q(c20475j) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        int i24 = i17;
        if ((i16 & 306783379) == 306783378 && (599187 & i24) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c55612s03 = c55612s0;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1577626828, i16, i24, "com.eg.shareduicomponents.checkout.loyalty.HandleSuccess (LoyaltyBurnModule.kt:240)");
            }
            OneKeyCheckoutBurnQuery.OneKeyCheckoutBurn oneKeyCheckoutBurn2 = success.mo240752a().getOneKeyCheckoutBurn();
            if (oneKeyCheckoutBurn2 == null) {
                unit = null;
                c55612s03 = c55612s0;
            } else {
                if (oneKeyCheckoutBurn2.getElement().getOnOneKeyCheckoutPartialBurnToggle() != null) {
                    interfaceC3048aMo12172C.mo12271u(-1454261942);
                    i18 = i24;
                    i19 = i16;
                    C62672i.m195011i(oneKeyCheckoutBurn2, abstractC46506w0, c62675l, function1, interfaceC3048aMo12172C, ((i16 >> 3) & 896) | ((i16 >> 9) & 112) | ((i16 << 6) & 7168), 0);
                    interfaceC3048aMo12172C.mo12262r();
                    abstractC46506w02 = abstractC46506w0;
                    oneKeyCheckoutBurn = oneKeyCheckoutBurn2;
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    c55612s02 = c55612s0;
                } else {
                    i18 = i24;
                    i19 = i16;
                    interfaceC3048aMo12172C.mo12271u(-1454035580);
                    interfaceC3048aMo12172C.mo12271u(-462529716);
                    boolean z16 = ((i18 & 57344) == 16384) | ((i18 & 458752) == 131072);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (z16 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: nn1.p
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C55603p0.m173407S(z15, function12, ((Boolean) obj).booleanValue());
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    int i25 = i19 >> 6;
                    int i26 = ((i19 >> 3) & 112) | (i25 & 896) | (i25 & 7168) | (57344 & i25) | (i25 & 458752) | (3670016 & i25) | (C2738f2.f14586e << 21) | (i25 & 29360128);
                    int i27 = i18 << 24;
                    oneKeyCheckoutBurn = oneKeyCheckoutBurn2;
                    c55612s02 = c55612s0;
                    m173452s0(oneKeyCheckoutBurn, c55612s02, abstractC46506w0, xx1Var, modifier, function2, interfaceC84103o0, c2738f2, z14, contextInput2, interfaceC74589u2, interfaceC77835d, z15, (Function1) objMo12199O, interfaceC3048aMo12172C, i26 | (234881024 & i27) | (i27 & 1879048192), (i18 >> 6) & 1022);
                    abstractC46506w02 = abstractC46506w0;
                    interfaceC74589u2 = interfaceC74589u2;
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    contextInput2 = contextInput2;
                    interfaceC3048a2.mo12262r();
                }
                interfaceC3048a2.mo12271u(-877294145);
                if (z15) {
                    interfaceC3048aMo12172C = interfaceC3048a2;
                    c55612s03 = c55612s02;
                } else {
                    OneKeyCheckoutBurnQuery.GiftCardConflictPopup giftCardConflictPopup = oneKeyCheckoutBurn.getGiftCardConflictPopup();
                    interfaceC3048a2.mo12271u(-462511593);
                    boolean zMo12203Q = interfaceC3048a2.mo12203Q(oneKeyCheckoutBurn) | interfaceC3048a2.mo12203Q(c55612s02) | interfaceC3048a2.mo12203Q(contextInput2) | interfaceC3048a2.mo12203Q(abstractC46506w02) | ((i19 & 458752) == 131072) | interfaceC3048a2.mo12203Q(interfaceC74589u2);
                    Object objMo12199O2 = interfaceC3048a2.mo12199O();
                    if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        final OneKeyCheckoutBurnQuery.OneKeyCheckoutBurn oneKeyCheckoutBurn3 = oneKeyCheckoutBurn;
                        final C55612s0 c55612s04 = c55612s02;
                        final AbstractC46506w0<String> abstractC46506w03 = abstractC46506w02;
                        final ContextInput contextInput3 = contextInput2;
                        final InterfaceC74589u interfaceC74589u3 = interfaceC74589u2;
                        Function0 function0 = new Function0() { // from class: nn1.a0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C55603p0.m173408T(oneKeyCheckoutBurn3, c55612s04, contextInput3, abstractC46506w03, xx1Var, interfaceC74589u3);
                            }
                        };
                        c55612s03 = c55612s04;
                        interfaceC3048a2.mo12187I(function0);
                        objMo12199O2 = function0;
                    } else {
                        c55612s03 = c55612s02;
                    }
                    Function0 function02 = (Function0) objMo12199O2;
                    interfaceC3048a2.mo12262r();
                    interfaceC3048a2.mo12271u(-462492981);
                    boolean zMo12203Q2 = interfaceC3048a2.mo12203Q(c55612s03);
                    Object objMo12199O3 = interfaceC3048a2.mo12199O();
                    if (zMo12203Q2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O3 = new Function0() { // from class: nn1.h0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C55603p0.m173410V(c55612s03);
                            }
                        };
                        interfaceC3048a2.mo12187I(objMo12199O3);
                    }
                    interfaceC3048a2.mo12262r();
                    interfaceC3048aMo12172C = interfaceC3048a2;
                    m173466z0(giftCardConflictPopup, interfaceC84103o0, c20475j, c2738f2, function02, (Function0) objMo12199O3, interfaceC3048aMo12172C, ((i19 >> 18) & 7168) | ((i19 >> 21) & 112) | (C20475j.f70343e << 6) | ((i18 >> 12) & 896) | (C2738f2.f14586e << 9));
                }
                interfaceC3048aMo12172C.mo12262r();
                unit = Unit.f159932a;
            }
            if (unit == null) {
                C37256n c37256n = C37256n.f143137a;
                String strM146515a = abstractC46506w0.m146515a();
                if (strM146515a == null) {
                    strM146515a = "";
                }
                c37256n.m111428d(interfaceC74589u2, new ModuleNullDataEvent("loyalty", "burn", null, strM146515a, null, xx1Var, 20, null));
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final C55612s0 c55612s05 = c55612s03;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nn1.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55603p0.m173411W(success, function1, c55612s05, c62675l, abstractC46506w0, xx1Var, modifier, function2, interfaceC84103o0, c2738f2, z14, contextInput, interfaceC74589u2, interfaceC77835d, z15, function12, c20475j, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: S */
    public static final Unit m173407S(boolean z14, Function1 function1, boolean z15) {
        if (z14) {
            function1.invoke(Boolean.valueOf(z15));
        }
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final Unit m173408T(OneKeyCheckoutBurnQuery.OneKeyCheckoutBurn oneKeyCheckoutBurn, C55612s0 c55612s0, ContextInput contextInput, AbstractC46506w0 abstractC46506w0, xx1 xx1Var, InterfaceC74589u interfaceC74589u) {
        m173397J0(true, oneKeyCheckoutBurn, c55612s0, contextInput, abstractC46506w0, xx1Var, interfaceC74589u, new Function1() { // from class: nn1.n0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C55603p0.m173409U(((Boolean) obj).booleanValue());
            }
        });
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m173409U(boolean z14) {
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m173410V(C55612s0 c55612s0) {
        c55612s0.m173495B3().setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final Unit m173411W(AbstractC76863d.Success success, Function1 function1, C55612s0 c55612s0, C62675l c62675l, AbstractC46506w0 abstractC46506w0, xx1 xx1Var, Modifier modifier, Function2 function2, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, boolean z14, ContextInput contextInput, InterfaceC74589u interfaceC74589u, InterfaceC77835d interfaceC77835d, boolean z15, Function1 function12, C20475j c20475j, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m173406R(success, function1, c55612s0, c62675l, abstractC46506w0, xx1Var, modifier, function2, interfaceC84103o0, c2738f2, z14, contextInput, interfaceC74589u, interfaceC77835d, z15, function12, c20475j, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15));
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final void m173412X(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1137362085);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1137362085, i15, -1, "com.eg.shareduicomponents.checkout.loyalty.HeadingContainer (LoyaltyBurnModule.kt:685)");
            }
            C62931l.m195906b(C3519q2.m15206a(Modifier.INSTANCE, "LoyaltyBurnModuleHeading"), new EgdsHeading(str, null), null, C81455a.m257918a((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M())) ? um0.f202304k : um0.f202303j, 0, interfaceC3048aMo12172C, 6, 20);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nn1.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55603p0.m173413Y(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Y */
    public static final Unit m173413Y(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m173412X(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final void m173414Z(final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(260879717);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(260879717, i15, -1, "com.eg.shareduicomponents.checkout.loyalty.LoadingContainer (LoyaltyBurnModule.kt:676)");
            }
            C37257n0.m111430b(C3519q2.m15206a(C2043r1.m7573h(modifier, 0.0f, 1, null), "LoadingCard"), null, interfaceC3048aMo12172C, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nn1.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55603p0.m173416a0(modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: a0 */
    public static final Unit m173416a0(Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m173414Z(modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x053b  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x05c2  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x05d5  */
    /* JADX WARN: Removed duplicated region for block: B:259:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0115  */
    /* renamed from: b0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m173418b0(@org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<p320ii.OneKeyCheckoutBurnQuery.Data> r40, @org.jetbrains.annotations.NotNull final md0.xx1 r41, @org.jetbrains.annotations.NotNull final ma.AbstractC46506w0<java.lang.String> r42, androidx.compose.p019ui.Modifier r43, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r44, nn1.C55612s0 r45, qn1.C62675l r46, iz2.InterfaceC35841c r47, boolean r48, final boolean r49, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r50, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r51, androidx.compose.runtime.InterfaceC3048a r52, final int r53, final int r54, final int r55) {
        /*
            Method dump skipped, instructions count: 1539
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nn1.C55603p0.m173418b0(uz2.d, md0.xx1, ma.w0, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, nn1.s0, qn1.l, iz2.c, boolean, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c0 */
    public static final Unit m173420c0(boolean z14) {
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final Unit m173424e0(AbstractC76863d abstractC76863d, xx1 xx1Var, AbstractC46506w0 abstractC46506w0, Modifier modifier, Function1 function1, C55612s0 c55612s0, C62675l c62675l, InterfaceC35841c interfaceC35841c, boolean z14, boolean z15, Function1 function12, Function1 function13, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m173418b0(abstractC76863d, xx1Var, abstractC46506w0, modifier, function1, c55612s0, c62675l, interfaceC35841c, z14, z15, function12, function13, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final Unit m173426f0(boolean z14) {
        return Unit.f159932a;
    }

    /* renamed from: g0 */
    public static final LoyaltyBurnUiState m173428g0(InterfaceC53426d3<LoyaltyBurnUiState> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: h0 */
    public static final OneKeyCheckoutBurnQuery.OneKeyCheckoutBurn m173430h0(InterfaceC53426d3<OneKeyCheckoutBurnQuery.OneKeyCheckoutBurn> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: i0 */
    public static final Unit m173432i0(xx1 xx1Var, AbstractC46506w0 abstractC46506w0, InterfaceC74590v interfaceC74590v, EnumC57967a event, String str) {
        Intrinsics.checkNotNullParameter(event, "event");
        String strName = xx1Var.name();
        String str2 = (String) abstractC46506w0.m146515a();
        if (str2 == null) {
            str2 = "";
        }
        InterfaceC74590v.a.m234671e(interfaceC74590v, C57968b.m181276a(event, str, str2, xx1Var), strName, null, 4, null);
        return Unit.f159932a;
    }

    /* renamed from: j0 */
    public static final void m173434j0(final EgdsStandardSwitch egdsStandardSwitch, final boolean z14, final Function1<? super Boolean, Unit> function1, final boolean z15, final String str, final InterfaceC74589u interfaceC74589u, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Modifier modifierM15206a;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-408147983);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(egdsStandardSwitch) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) ? 131072 : 65536;
        }
        int i16 = i15;
        if ((74899 & i16) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-408147983, i16, -1, "com.eg.shareduicomponents.checkout.loyalty.LoyaltySwitch (LoyaltyBurnModule.kt:704)");
            }
            final InterfaceC37222e1 interfaceC37222e1 = (InterfaceC37222e1) interfaceC3048aMo12172C.mo12231e(C37230g1.m111383c());
            final InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(1768736681);
            int i17 = i16 & 112;
            boolean z16 = i17 == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z16 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = z14 ? egdsStandardSwitch.getCheckedLabel() : egdsStandardSwitch.getUncheckedLabel();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            String str2 = (String) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1768741475);
            boolean z17 = i17 == 32;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z17 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = z14 ? egdsStandardSwitch.getCheckedAccessibilityLabel() : egdsStandardSwitch.getUncheckedAccessibilityLabel();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final String str3 = (String) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1768747223);
            boolean z18 = ((i16 & 7168) == 2048) | (i17 == 32);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z18 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = z15 ? null : z14 ? egdsStandardSwitch.getCheckedDescription() : egdsStandardSwitch.getUncheckedDescription();
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            String str4 = (String) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1768756550);
            if (str3 == null || str3.length() == 0) {
                modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "loyaltySwitch_" + z14);
            } else {
                Modifier modifierM15206a2 = C3519q2.m15206a(Modifier.INSTANCE, "LoyaltyBurnModuleSwitch");
                interfaceC3048aMo12172C.mo12271u(1768760637);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(str3);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = new Function1() { // from class: nn1.x
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C55603p0.m173436k0(str3, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                modifierM15206a = C77028m.m241495c(modifierM15206a2, (Function1) objMo12199O4);
            }
            Modifier modifier = modifierM15206a;
            interfaceC3048aMo12172C.mo12262r();
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifier, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i18), 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i18), 5, null);
            boolean enabled = egdsStandardSwitch.getEnabled();
            interfaceC3048aMo12172C.mo12271u(1768774275);
            boolean zMo12203Q = ((57344 & i16) == 16384) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) | interfaceC3048aMo12172C.mo12203Q(interfaceC37222e1) | interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) | ((i16 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(egdsStandardSwitch) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                Function1 function12 = new Function1() { // from class: nn1.y
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C55603p0.m173438l0(str, interfaceC77835d, interfaceC37222e1, interfaceC74589u, function1, egdsStandardSwitch, tracking, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function12);
                objMo12199O5 = function12;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18461t0.m46410a(str2, (Function1) objMo12199O5, modifierM7352o, z14, str4, enabled, null, interfaceC3048a2, (i16 << 6) & 7168, 64);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nn1.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55603p0.m173442n0(egdsStandardSwitch, z14, function1, z15, str, interfaceC74589u, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k0 */
    public static final Unit m173436k0(String str, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, str);
        C77035t.m241591A(clearAndSetSemantics, "", null);
        return Unit.f159932a;
    }

    /* renamed from: l0 */
    public static final Unit m173438l0(String str, InterfaceC77835d interfaceC77835d, InterfaceC37222e1 interfaceC37222e1, InterfaceC74589u interfaceC74589u, final Function1 function1, final EgdsStandardSwitch egdsStandardSwitch, final InterfaceC74590v interfaceC74590v, final boolean z14) {
        C9039d.m35723c("updateLoyaltyBurn", "loyalty_burn", str, interfaceC77835d, interfaceC37222e1, interfaceC74589u, new Function0() { // from class: nn1.b0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C55603p0.m173440m0(function1, z14, egdsStandardSwitch, interfaceC74590v);
            }
        });
        return Unit.f159932a;
    }

    /* renamed from: m0 */
    public static final Unit m173440m0(Function1 function1, boolean z14, EgdsStandardSwitch egdsStandardSwitch, InterfaceC74590v interfaceC74590v) {
        ClientSideAnalytics clientSideAnalytics;
        ClientSideAnalytics clientSideAnalytics2;
        function1.invoke(Boolean.valueOf(z14));
        if (z14) {
            EgdsStandardSwitch.CheckedAnalytics checkedAnalytics = egdsStandardSwitch.getCheckedAnalytics();
            if (checkedAnalytics != null && (clientSideAnalytics2 = checkedAnalytics.getClientSideAnalytics()) != null) {
                C68042r.m213549l(interfaceC74590v, clientSideAnalytics2);
            }
        } else {
            EgdsStandardSwitch.UncheckedAnalytics uncheckedAnalytics = egdsStandardSwitch.getUncheckedAnalytics();
            if (uncheckedAnalytics != null && (clientSideAnalytics = uncheckedAnalytics.getClientSideAnalytics()) != null) {
                C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: n0 */
    public static final Unit m173442n0(EgdsStandardSwitch egdsStandardSwitch, boolean z14, Function1 function1, boolean z15, String str, InterfaceC74589u interfaceC74589u, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m173434j0(egdsStandardSwitch, z14, function1, z15, str, interfaceC74589u, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o0 */
    public static final void m173444o0(final boolean z14, final OneKeyCheckoutBurnQuery.OnEGDSStandardSwitch onEGDSStandardSwitch, final Function2<? super EnumC57967a, ? super String, Unit> function2, final InterfaceC74589u interfaceC74589u, final String str, final xx1 xx1Var, final Function1<? super Boolean, Unit> function1, final boolean z15, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Function2<? super EnumC57967a, ? super String, Unit> function22;
        String str2;
        xx1 xx1Var2;
        Function1<? super Boolean, Unit> function12;
        boolean z16;
        Object obj;
        int i16;
        int i17;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1198923844);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onEGDSStandardSwitch) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            function22 = function2;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function22) ? 256 : 128;
        } else {
            function22 = function2;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            str2 = str;
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 16384 : Segment.SIZE;
        } else {
            str2 = str;
        }
        if ((196608 & i14) == 0) {
            xx1Var2 = xx1Var;
            i15 |= interfaceC3048aMo12172C.mo12268t(xx1Var2) ? 131072 : 65536;
        } else {
            xx1Var2 = xx1Var;
        }
        if ((1572864 & i14) == 0) {
            function12 = function1;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        } else {
            function12 = function1;
        }
        if ((12582912 & i14) == 0) {
            z16 = z15;
            i15 |= interfaceC3048aMo12172C.mo12274v(z16) ? 8388608 : 4194304;
        } else {
            z16 = z15;
        }
        if ((i15 & 4793491) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1198923844, i15, -1, "com.eg.shareduicomponents.checkout.loyalty.LoyaltySwitchContainer (LoyaltyBurnModule.kt:641)");
            }
            EgdsStandardSwitch egdsStandardSwitch = onEGDSStandardSwitch.getEgdsStandardSwitch();
            interfaceC3048aMo12172C.mo12271u(783959104);
            int i18 = 57344 & i15;
            boolean zMo12203Q = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) | (i18 == 16384) | ((i15 & 458752) == 131072) | ((3670016 & i15) == 1048576);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                final xx1 xx1Var3 = xx1Var2;
                i16 = i18;
                i17 = i15;
                final Function2<? super EnumC57967a, ? super String, Unit> function23 = function22;
                final String str3 = str2;
                final Function1<? super Boolean, Unit> function13 = function12;
                obj = new Function1() { // from class: nn1.v
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C55603p0.m173446p0(function23, interfaceC74589u, str3, xx1Var3, function13, ((Boolean) obj2).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(obj);
            } else {
                i16 = i18;
                obj = objMo12199O;
                i17 = i15;
            }
            interfaceC3048aMo12172C.mo12262r();
            m173434j0(egdsStandardSwitch, z14, (Function1) obj, z16, str, interfaceC74589u, interfaceC3048aMo12172C, ((i17 << 3) & 112) | ((i17 >> 12) & 7168) | i16 | ((i17 << 6) & 458752));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nn1.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C55603p0.m173448q0(z14, onEGDSStandardSwitch, function2, interfaceC74589u, str, xx1Var, function1, z15, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: p0 */
    public static final Unit m173446p0(Function2 function2, InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, Function1 function1, boolean z14) {
        if (z14) {
            function2.invoke(EnumC57967a.f230522m, null);
        } else {
            function2.invoke(EnumC57967a.f230523n, null);
        }
        C37256n.f143137a.m111428d(interfaceC74589u, new ModuleToggleClickedEvent("loyalty", "burn", null, str, null, z14, xx1Var, 20, null));
        function1.invoke(Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* renamed from: q0 */
    public static final Unit m173448q0(boolean z14, OneKeyCheckoutBurnQuery.OnEGDSStandardSwitch onEGDSStandardSwitch, Function2 function2, InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, Function1 function1, boolean z15, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m173444o0(z14, onEGDSStandardSwitch, function2, interfaceC74589u, str, xx1Var, function1, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r0 */
    public static final void m173450r0(final Modifier modifier, final String str, final OneKeyCheckoutBurnQuery.OneKeyCheckoutBurn oneKeyCheckoutBurn, final boolean z14, final Function1<? super Boolean, Unit> function1, final xx1 xx1Var, final Function2<? super EnumC57967a, ? super String, Unit> function2, final boolean z15, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        xx1 xx1Var2;
        Function2<? super EnumC57967a, ? super String, Unit> function22;
        Object obj;
        InterfaceC74589u interfaceC74589u;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1485271747);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(oneKeyCheckoutBurn) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            xx1Var2 = xx1Var;
            i15 |= interfaceC3048aMo12172C.mo12268t(xx1Var2) ? 131072 : 65536;
        } else {
            xx1Var2 = xx1Var;
        }
        if ((1572864 & i14) == 0) {
            function22 = function2;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function22) ? 1048576 : 524288;
        } else {
            function22 = function2;
        }
        if ((12582912 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 8388608 : 4194304;
        }
        int i16 = i15;
        if ((4793491 & i16) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1485271747, i16, -1, "com.eg.shareduicomponents.checkout.loyalty.SectionContainer (LoyaltyBurnModule.kt:560)");
            }
            final InterfaceC74589u interfaceC74589u2 = (InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T());
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b));
            interfaceC3048aMo12172C.mo12271u(990772057);
            int i17 = i16 & 458752;
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(oneKeyCheckoutBurn) | ((i16 & 3670016) == 1048576) | interfaceC3048aMo12172C.mo12203Q(interfaceC74589u2) | ((i16 & 112) == 32) | (i17 == 131072);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                final xx1 xx1Var3 = xx1Var2;
                final Function2<? super EnumC57967a, ? super String, Unit> function23 = function22;
                obj = new Function0() { // from class: nn1.r
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C55603p0.m173462x0(oneKeyCheckoutBurn, function23, interfaceC74589u2, str, xx1Var3);
                    }
                };
                interfaceC74589u = interfaceC74589u2;
                interfaceC3048aMo12172C.mo12187I(obj);
            } else {
                interfaceC74589u = interfaceC74589u2;
                obj = objMo12199O;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C78226i.m245676g(modifier, "loyalty_burn", true, true, (Function0) obj), "LoyaltyBurnModule");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            OneKeyCheckoutBurnQuery.OnEGDSStandardSwitch onEGDSStandardSwitch = oneKeyCheckoutBurn.getElement().getOnEGDSStandardSwitch();
            interfaceC3048aMo12172C.mo12271u(-52583353);
            if (onEGDSStandardSwitch == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else if (z15) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC3048a2.mo12271u(962573081);
                C18436j.m46020j(false, C3519q2.m15206a(Modifier.INSTANCE, "LoyaltyBurnModuleCard"), null, null, EnumC68178c.f272728e, false, false, false, null, null, C76975c.m241308e(1780064513, true, new c(z14, onEGDSStandardSwitch, function2, interfaceC74589u, str, xx1Var, function1, z15), interfaceC3048a2, 54), interfaceC3048a2, 24630, 6, GeofenceStatusCodes.GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION);
                interfaceC3048a2.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(962091372);
                m173412X(oneKeyCheckoutBurn.getTitle(), interfaceC3048aMo12172C, 0);
                m173444o0(z14, onEGDSStandardSwitch, function2, interfaceC74589u, str, xx1Var, function1, z15, interfaceC3048aMo12172C, ((i16 >> 9) & 14) | ((i16 >> 12) & 896) | (57344 & (i16 << 9)) | i17 | ((i16 << 6) & 3670016) | (29360128 & i16));
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC3048a2.mo12262r();
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nn1.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C55603p0.m173464y0(modifier, str, oneKeyCheckoutBurn, z14, function1, xx1Var, function2, z15, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: s0 */
    public static final void m173452s0(final OneKeyCheckoutBurnQuery.OneKeyCheckoutBurn oneKeyCheckoutBurn, final C55612s0 c55612s0, final AbstractC46506w0<String> abstractC46506w0, final xx1 xx1Var, final Modifier modifier, final Function2<? super EnumC57967a, ? super String, Unit> function2, final InterfaceC84103o0 interfaceC84103o0, final C2738f2 c2738f2, final boolean z14, final ContextInput contextInput, final InterfaceC74589u interfaceC74589u, final InterfaceC77835d interfaceC77835d, final boolean z15, final Function1<? super Boolean, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        xx1 xx1Var2;
        int i17;
        int i18;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(873404945);
        if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(oneKeyCheckoutBurn) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(c55612s0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(abstractC46506w0) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            xx1Var2 = xx1Var;
            i16 |= interfaceC3048aMo12172C.mo12268t(xx1Var2) ? 2048 : 1024;
        } else {
            xx1Var2 = xx1Var;
        }
        if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i14 & 196608) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 131072 : 65536;
        }
        if ((i14 & 1572864) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(interfaceC84103o0) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((i14 & 12582912) == 0) {
            i16 |= (i14 & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) == 0 ? interfaceC3048aMo12172C.mo12268t(c2738f2) : interfaceC3048aMo12172C.mo12203Q(c2738f2) ? 8388608 : 4194304;
        }
        if ((i14 & 100663296) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 67108864 : 33554432;
        }
        if ((i14 & 805306368) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(contextInput) ? 536870912 : 268435456;
        }
        if ((i15 & 6) == 0) {
            i17 = i15 | (interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) ? 4 : 2);
        } else {
            i17 = i15;
        }
        if ((i15 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12274v(z15) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        int i19 = i17;
        if ((i16 & 306783379) == 306783378 && (i19 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(873404945, i16, i19, "com.eg.shareduicomponents.checkout.loyalty.SectionContainer (LoyaltyBurnModule.kt:410)");
            }
            interfaceC3048aMo12172C.mo12271u(990567477);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c55612s0) | interfaceC3048aMo12172C.mo12203Q(oneKeyCheckoutBurn) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new b(c55612s0, oneKeyCheckoutBurn, interfaceC77835d, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(oneKeyCheckoutBurn, (Function2) objMo12199O, interfaceC3048aMo12172C, i16 & 14);
            boolean zBooleanValue = c55612s0.m173495B3().getValue().booleanValue();
            String strM146515a = abstractC46506w0.m146515a();
            if (strM146515a == null) {
                strM146515a = "";
            }
            String str = strM146515a;
            interfaceC3048aMo12172C.mo12271u(990611619);
            boolean zMo12203Q2 = ((i16 & 29360128) == 8388608 || ((i16 & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0 && interfaceC3048aMo12172C.mo12203Q(c2738f2))) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) | ((i19 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(c55612s0) | interfaceC3048aMo12172C.mo12203Q(oneKeyCheckoutBurn) | interfaceC3048aMo12172C.mo12203Q(interfaceC84103o0) | interfaceC3048aMo12172C.mo12203Q(contextInput) | interfaceC3048aMo12172C.mo12203Q(abstractC46506w0) | ((i16 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) | ((i19 & 7168) == 2048);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                final xx1 xx1Var3 = xx1Var2;
                i18 = i16;
                Function1 function12 = new Function1() { // from class: nn1.l0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C55603p0.m173454t0(interfaceC77835d, z15, c55612s0, oneKeyCheckoutBurn, interfaceC84103o0, c2738f2, contextInput, abstractC46506w0, xx1Var3, interfaceC74589u, function1, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function12);
                objMo12199O2 = function12;
            } else {
                i18 = i16;
            }
            Function1 function13 = (Function1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            int i24 = i18 << 6;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            m173450r0(modifier, str, oneKeyCheckoutBurn, zBooleanValue, function13, xx1Var, function2, z14, interfaceC3048a2, ((i18 >> 12) & 14) | (i24 & 896) | (i24 & 458752) | ((i18 << 3) & 3670016) | ((i18 >> 3) & 29360128));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nn1.m0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55603p0.m173460w0(oneKeyCheckoutBurn, c55612s0, abstractC46506w0, xx1Var, modifier, function2, interfaceC84103o0, c2738f2, z14, contextInput, interfaceC74589u, interfaceC77835d, z15, function1, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t0 */
    public static final Unit m173454t0(InterfaceC77835d interfaceC77835d, final boolean z14, final C55612s0 c55612s0, final OneKeyCheckoutBurnQuery.OneKeyCheckoutBurn oneKeyCheckoutBurn, final InterfaceC84103o0 interfaceC84103o0, final C2738f2 c2738f2, final ContextInput contextInput, final AbstractC46506w0 abstractC46506w0, final xx1 xx1Var, final InterfaceC74589u interfaceC74589u, final Function1 function1, final boolean z15) {
        C9039d.m35725e("loyalty_burn", interfaceC77835d, z14, new Function0() { // from class: nn1.q
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C55603p0.m173456u0(c55612s0, z15, oneKeyCheckoutBurn, z14, interfaceC84103o0, c2738f2, contextInput, abstractC46506w0, xx1Var, interfaceC74589u, function1);
            }
        });
        return Unit.f159932a;
    }

    /* renamed from: u0 */
    public static final Unit m173456u0(C55612s0 c55612s0, boolean z14, OneKeyCheckoutBurnQuery.OneKeyCheckoutBurn oneKeyCheckoutBurn, final boolean z15, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, ContextInput contextInput, AbstractC46506w0 abstractC46506w0, xx1 xx1Var, InterfaceC74589u interfaceC74589u, final Function1 function1) {
        c55612s0.m173495B3().setValue(Boolean.valueOf(z14));
        if (!z14 || oneKeyCheckoutBurn.getGiftCardConflictPopup() == null || z15) {
            m173397J0(z14, oneKeyCheckoutBurn, c55612s0, contextInput, abstractC46506w0, xx1Var, interfaceC74589u, new Function1() { // from class: nn1.u
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C55603p0.m173458v0(z15, function1, ((Boolean) obj).booleanValue());
                }
            });
        } else {
            C9033a.m35720a(interfaceC84103o0, c2738f2);
        }
        return Unit.f159932a;
    }

    /* renamed from: v0 */
    public static final Unit m173458v0(boolean z14, Function1 function1, boolean z15) {
        if (z14) {
            function1.invoke(Boolean.valueOf(z15));
        }
        return Unit.f159932a;
    }

    /* renamed from: w0 */
    public static final Unit m173460w0(OneKeyCheckoutBurnQuery.OneKeyCheckoutBurn oneKeyCheckoutBurn, C55612s0 c55612s0, AbstractC46506w0 abstractC46506w0, xx1 xx1Var, Modifier modifier, Function2 function2, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, boolean z14, ContextInput contextInput, InterfaceC74589u interfaceC74589u, InterfaceC77835d interfaceC77835d, boolean z15, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m173452s0(oneKeyCheckoutBurn, c55612s0, abstractC46506w0, xx1Var, modifier, function2, interfaceC84103o0, c2738f2, z14, contextInput, interfaceC74589u, interfaceC77835d, z15, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15));
        return Unit.f159932a;
    }

    /* renamed from: x0 */
    public static final Unit m173462x0(OneKeyCheckoutBurnQuery.OneKeyCheckoutBurn oneKeyCheckoutBurn, Function2 function2, InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var) {
        EgdsStandardSwitch egdsStandardSwitch;
        OneKeyCheckoutBurnQuery.OnEGDSStandardSwitch onEGDSStandardSwitch = oneKeyCheckoutBurn.getElement().getOnEGDSStandardSwitch();
        function2.invoke(EnumC57967a.f230520k, (onEGDSStandardSwitch == null || (egdsStandardSwitch = onEGDSStandardSwitch.getEgdsStandardSwitch()) == null) ? false : egdsStandardSwitch.getChecked() ? "Burn" : "Save");
        C37256n.f143137a.m111428d(interfaceC74589u, new ModulePresentedEvent("loyalty", "burn", null, str, null, xx1Var, 20, null));
        return Unit.f159932a;
    }

    /* renamed from: y0 */
    public static final Unit m173464y0(Modifier modifier, String str, OneKeyCheckoutBurnQuery.OneKeyCheckoutBurn oneKeyCheckoutBurn, boolean z14, Function1 function1, xx1 xx1Var, Function2 function2, boolean z15, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m173450r0(modifier, str, oneKeyCheckoutBurn, z14, function1, xx1Var, function2, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z0 */
    public static final void m173466z0(final OneKeyCheckoutBurnQuery.GiftCardConflictPopup giftCardConflictPopup, final InterfaceC84103o0 interfaceC84103o0, final C20475j c20475j, final C2738f2 c2738f2, final Function0<Unit> function0, final Function0<Unit> function02, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2130930892);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(giftCardConflictPopup) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC84103o0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(c20475j) : interfaceC3048aMo12172C.mo12203Q(c20475j) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(c2738f2) : interfaceC3048aMo12172C.mo12203Q(c2738f2) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 16384 : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2130930892, i15, -1, "com.eg.shareduicomponents.checkout.loyalty.ShowGiftCardConflictPopup (LoyaltyBurnModule.kt:489)");
            }
            if (giftCardConflictPopup != null) {
                GiftCardConflictPopup giftCardConflictPopup2 = giftCardConflictPopup.getGiftCardConflictPopup();
                interfaceC3048aMo12172C.mo12271u(-1666718691);
                int i16 = i15 & 7168;
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC84103o0) | (i16 == 2048 || ((i15 & 4096) != 0 && interfaceC3048aMo12172C.mo12203Q(c2738f2))) | ((i15 & 57344) == 16384);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: nn1.i
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C55603p0.m173379A0(interfaceC84103o0, c2738f2, function0);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                Function0 function03 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-1666706946);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(interfaceC84103o0) | (i16 == 2048 || ((i15 & 4096) != 0 && interfaceC3048aMo12172C.mo12203Q(c2738f2))) | ((458752 & i15) == 131072);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: nn1.j
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C55603p0.m173381B0(interfaceC84103o0, c2738f2, function02);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                m173398K(giftCardConflictPopup2, function03, (Function0) objMo12199O2, c2738f2, c20475j, interfaceC3048aMo12172C, i16 | (C2738f2.f14586e << 9) | (C20475j.f70343e << 12) | ((i15 << 6) & 57344));
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nn1.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55603p0.m173383C0(giftCardConflictPopup, interfaceC84103o0, c20475j, c2738f2, function0, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d0 */
    public static final boolean m173422d0(boolean z14) {
        return z14;
    }
}
