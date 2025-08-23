package a92;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.relocation.InterfaceC2306b;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import b92.InsurtechOptInRadioState;
import b92.InsurtechUI;
import b92.ResidencyData;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.clickstream.schema_v5.Event;
import com.p063eg.shareduicomponents.checkout.common.composable.C9039d;
import du3.C23268a;
import e92.C24345a;
import e92.EnumC24347c;
import e92.InsuranceTrackingData;
import f92.BreadCrumbLogEvent;
import f92.C26619d;
import f92.EnumC26617b;
import f92.ModulePresentedEvent;
import g92.C29156g;
import g92.EnumC29150a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jm1.C37210b1;
import jm1.C37246k1;
import jm1.C37275t0;
import jm1.C37276t1;
import jm1.C37278u0;
import jm1.C37287x0;
import jm1.C37293z0;
import jm1.EnumC37258n1;
import jm1.InterfaceC37222e1;
import jm1.UpdateSignalPayload;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.DebugContextInput;
import md0.ExposureInput;
import md0.ResidencyDetailsInput;
import md0.m53;
import md0.xr1;
import md0.xx1;
import nu.InsurtechNudgeAcceptanceView;
import nu.InsurtechNudgeRejectedView;
import o92.InsurtechUpdateProductSelectionData;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p165d1.C21063i;
import p390ku.InsurtechMessageInfo;
import p390ku.InsurtechNudgeRejectedCollapsedView;
import p390ku.InsurtechRadioGroupWrapper;
import p518pu.InsuranceQuery;
import p92.C59781c;
import pq1.C60875j;
import rz2.C66903q;
import tz2.AbstractC74583o;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import w12.EnumC78671a;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: InsurtechContainer.kt */
@Metadata(m122959d1 = {"\u0000ø\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u009b\u0001\u0010\u0018\u001a\u00020\u000f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000f0\r2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a³\u0003\u0010A\u001a\u00020\u000f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\"\u0010 \u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0012\u0004\u0012\u00020\u000f0\u001e2\u0014\u0010!\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u000f0\r2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000f0\"2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000f0\"2\u001e\u0010&\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u000f0\u001e2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000f0\"2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\"2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000f0\"2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000e0\"2\u0014\u0010-\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010,\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u0002002\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u000e0\"2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u000f0\"2\b\b\u0002\u00104\u001a\u00020\u00022$\u00109\u001a \u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u000106\u0012\u0006\u0012\u0004\u0018\u000107\u0012\u0006\u0012\u0004\u0018\u000108050\"2\u001c\b\u0002\u0010=\u001a\u0016\u0012\u0004\u0012\u00020;\u0018\u00010:j\n\u0012\u0004\u0012\u00020;\u0018\u0001`<2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0017\u001a\u00020\u000e2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00020\"2\u000e\b\u0002\u0010@\u001a\b\u0012\u0004\u0012\u00020\u000f0\"H\u0001¢\u0006\u0004\bA\u0010B\u001aû\u0001\u0010F\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\"2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u001e\u0010&\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u000f0\u001e2\u001a\u0010D\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u000f0C2\u0014\u0010-\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010,\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010E\u001a\u00020\u00042\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u0002002\u0006\u00104\u001a\u00020\u00022$\u00109\u001a \u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u000106\u0012\u0006\u0012\u0004\u0018\u000107\u0012\u0006\u0012\u0004\u0018\u000108050\"2\u001c\b\u0002\u0010=\u001a\u0016\u0012\u0004\u0012\u00020;\u0018\u00010:j\n\u0012\u0004\u0012\u00020;\u0018\u0001`<2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u000f0\"H\u0003¢\u0006\u0004\bF\u0010G\u001a!\u0010I\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010H\u001a\u00020\u0000H\u0003¢\u0006\u0004\bI\u0010J\u001aµ\u0001\u0010K\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010!\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010/\u001a\u00020.2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000f0\"2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000f0\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000f0\"2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u000e0\"2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u000f0\"2\u0006\u0010\u0017\u001a\u00020\u000e2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00020\"H\u0003¢\u0006\u0004\bK\u0010L\u001aÍ\u0001\u0010U\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u000e0\"2\u0006\u0010N\u001a\u00020M2\u0006\u0010P\u001a\u00020O2\u0006\u0010R\u001a\u00020Q2\u0014\u0010!\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u000f0\r2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000f0\"2\u0006\u0010/\u001a\u00020.2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000f0\"2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u000f0\"2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000f0\"2\u0006\u0010T\u001a\u00020S2\u0006\u0010\u0017\u001a\u00020\u000e2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00020\"H\u0002¢\u0006\u0004\bU\u0010V\u001a;\u0010Y\u001a\u00020\u000f2\u0006\u0010X\u001a\u00020W2\u0014\u0010!\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u000f0\r2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000f0\"H\u0002¢\u0006\u0004\bY\u0010Z\u001a-\u0010[\u001a\u00020\u000f2\u0006\u0010X\u001a\u00020W2\u0014\u0010!\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u000f0\rH\u0002¢\u0006\u0004\b[\u0010\\\u001a1\u0010`\u001a\u00020\u000f2\b\u0010]\u001a\u0004\u0018\u00010,2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010_\u001a\u00020^2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b`\u0010a\u001a'\u0010f\u001a\u00020\u00022\u000e\u0010d\u001a\n\u0012\u0004\u0012\u00020c\u0018\u00010b2\u0006\u0010e\u001a\u00020\u0002H\u0002¢\u0006\u0004\bf\u0010g\u001a\u001f\u0010l\u001a\u00020j2\u0006\u0010i\u001a\u00020h2\u0006\u0010k\u001a\u00020jH\u0002¢\u0006\u0004\bl\u0010m¨\u0006n"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "checkoutSessionId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Lmd0/xr1;", "insurtechClientId", "Lma/w0;", "Lmd0/l53;", "residencyDetails", "Lmd0/m53;", "residencyState", "Lkotlin/Function1;", "", "", "onInsuranceSelectionChanged", "onShowToast", "La92/h0;", "insurtechViewModel", "Lp92/c;", "insurtechUpdateProductSelectionViewModel", "isDynamicErrorUpdateEnabled", "isBookingWithIdentifierEnabled", "A", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lmd0/xx1;Lmd0/xr1;Lma/w0;Lma/w0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;La92/h0;Lp92/c;ZZLandroidx/compose/runtime/a;III)V", "Lb92/f;", "insurtechUI", "Lpu/a$m;", "fallbackResponse", "Lkotlin/Function3;", "Lku/e6;", "onResidencyUpdate", "onBookingFailure", "Lkotlin/Function0;", "onModuleRefetch", "onValidate", "", "onInsuranceSelectionUpdate", "onInsuranceSelectionUpdateRetry", "Lb92/c;", "insurtechOptInRadioState", "onModulePresented", "hasResidencyError", "Le92/b;", "onCoverageListLinkClick", "Landroidx/compose/foundation/relocation/b;", "bringIntoViewRequester", "Lo92/a;", "insurtechUpdateActionData", "hasValidationStep", "resetOptInState", "compactViewType", "Lkotlin/Triple;", "Lnu/b1;", "Lnu/m1;", "Lku/j4;", "insurtechCompactNudgeView", "Ljava/util/ArrayList;", "Lnu/r;", "Lkotlin/collections/ArrayList;", "clickStreamEventList", "updateBookingIdentifierId", "getBookingIdentifier", "switchBackToInitialView", "V", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lmd0/xx1;Lb92/f;Lpu/a$m;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/relocation/b;Lo92/a;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/util/ArrayList;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;IIII)V", "Lkotlin/Function2;", "onResidencyChange", "lineOfBusinessDomain", "a0", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lpu/a$m;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lmd0/xx1;Landroidx/compose/foundation/relocation/b;Lo92/a;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/util/ArrayList;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;III)V", "skeletonModifier", "e0", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "c0", "(Lb92/f;Ljava/lang/String;Lmd0/xx1;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/relocation/b;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Ltz2/u;", "telemetryProvider", "Lvj0/d;", "signalProvider", "Lxv3/o0;", "scope", "", "screenHeight", "q0", "(Ljava/lang/String;Lmd0/xx1;Lkotlin/jvm/functions/Function0;Ltz2/u;Lvj0/d;Lxv3/o0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/relocation/b;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;FZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Ljm1/t1;", "signal", "y0", "(Ljm1/t1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "x0", "(Ljm1/t1;Lkotlin/jvm/functions/Function1;)V", "trackingData", "Ltz2/v;", "tracking", "z0", "(Le92/b;Ljava/lang/String;Ltz2/v;Lmd0/xx1;)V", "", "Lpu/a$j;", "messageInfo", "defaultErrorMessage", "p0", "(Ljava/util/List;Ljava/lang/String;)Ljava/lang/String;", "Ltz2/o;", "experimentProvider", "Lmd0/u40;", "baseContext", "o0", "(Ltz2/o;Lmd0/u40;)Lmd0/u40;", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: a92.a0 */
/* loaded from: classes19.dex */
public final class C0370a0 {

    /* compiled from: InsurtechContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a92.a0$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C0384h0 f1699d;

        /* renamed from: e */
        public final /* synthetic */ ContextInput f1700e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C0384h0 c0384h0, ContextInput contextInput) {
            super(0, Intrinsics.Kotlin.class, "onInsuranceSelectionUpdateRetry", "InsuranceContainer$onInsuranceSelectionUpdateRetry(Lcom/eg/shareduicomponents/insurtech/checkout/InsurtechViewModel;Lcom/bex/graphqlmodels/type/ContextInput;)V", 0);
            this.f1699d = c0384h0;
            this.f1700e = contextInput;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C0370a0.m1026P(this.f1699d, this.f1700e);
        }
    }

    /* compiled from: InsurtechContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a92.a0$b */
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C0384h0 f1701d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C0384h0 c0384h0) {
            super(0, Intrinsics.Kotlin.class, "resetOptInState", "InsuranceContainer$resetOptInState(Lcom/eg/shareduicomponents/insurtech/checkout/InsurtechViewModel;)V", 0);
            this.f1701d = c0384h0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C0370a0.m1030T(this.f1701d);
        }
    }

    /* compiled from: InsurtechContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a92.a0$c */
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function0<Triple<? extends InsurtechNudgeAcceptanceView, ? extends InsurtechNudgeRejectedView, ? extends InsurtechNudgeRejectedCollapsedView>> {

        /* renamed from: d */
        public final /* synthetic */ InsuranceQuery.ShopInsurtechOffers f1702d;

        /* renamed from: e */
        public final /* synthetic */ C0384h0 f1703e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InsuranceQuery.ShopInsurtechOffers shopInsurtechOffers, C0384h0 c0384h0) {
            super(0, Intrinsics.Kotlin.class, "insurtechCompactNudgeView", "InsuranceContainer$insurtechCompactNudgeView(Lcom/bex/graphqlmodels/spinner/insurtech/insuranceModule/InsuranceQuery$ShopInsurtechOffers;Lcom/eg/shareduicomponents/insurtech/checkout/InsurtechViewModel;)Lkotlin/Triple;", 0);
            this.f1702d = shopInsurtechOffers;
            this.f1703e = c0384h0;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final Triple<InsurtechNudgeAcceptanceView, InsurtechNudgeRejectedView, InsurtechNudgeRejectedCollapsedView> invoke() {
            return C0370a0.m1012B(this.f1702d, this.f1703e);
        }
    }

    /* compiled from: InsurtechContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.checkout.InsurtechContainerKt$InsuranceContainer$2$1", m123675f = "InsurtechContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: a92.a0$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f1704d;

        /* renamed from: e */
        public final /* synthetic */ C0384h0 f1705e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74589u f1706f;

        /* renamed from: g */
        public final /* synthetic */ ContextInput f1707g;

        /* renamed from: h */
        public final /* synthetic */ String f1708h;

        /* renamed from: i */
        public final /* synthetic */ xr1 f1709i;

        /* renamed from: j */
        public final /* synthetic */ xx1 f1710j;

        /* renamed from: k */
        public final /* synthetic */ AbstractC46506w0<ResidencyDetailsInput> f1711k;

        /* renamed from: l */
        public final /* synthetic */ AbstractC46506w0<m53> f1712l;

        /* renamed from: m */
        public final /* synthetic */ String f1713m;

        /* renamed from: n */
        public final /* synthetic */ InsurtechUpdateProductSelectionData f1714n;

        /* renamed from: o */
        public final /* synthetic */ boolean f1715o;

        /* renamed from: p */
        public final /* synthetic */ boolean f1716p;

        /* renamed from: q */
        public final /* synthetic */ boolean f1717q;

        /* renamed from: r */
        public final /* synthetic */ boolean f1718r;

        /* renamed from: s */
        public final /* synthetic */ boolean f1719s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(C0384h0 c0384h0, InterfaceC74589u interfaceC74589u, ContextInput contextInput, String str, xr1 xr1Var, xx1 xx1Var, AbstractC46506w0<ResidencyDetailsInput> abstractC46506w0, AbstractC46506w0<? extends m53> abstractC46506w02, String str2, InsurtechUpdateProductSelectionData insurtechUpdateProductSelectionData, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f1705e = c0384h0;
            this.f1706f = interfaceC74589u;
            this.f1707g = contextInput;
            this.f1708h = str;
            this.f1709i = xr1Var;
            this.f1710j = xx1Var;
            this.f1711k = abstractC46506w0;
            this.f1712l = abstractC46506w02;
            this.f1713m = str2;
            this.f1714n = insurtechUpdateProductSelectionData;
            this.f1715o = z14;
            this.f1716p = z15;
            this.f1717q = z16;
            this.f1718r = z17;
            this.f1719s = z18;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f1705e, this.f1706f, this.f1707g, this.f1708h, this.f1709i, this.f1710j, this.f1711k, this.f1712l, this.f1713m, this.f1714n, this.f1715o, this.f1716p, this.f1717q, this.f1718r, this.f1719s, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f1704d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f1705e.m1186t4(this.f1706f, this.f1707g, this.f1708h, this.f1709i, this.f1710j, this.f1711k, this.f1712l, this.f1713m, this.f1714n, this.f1715o, this.f1716p, this.f1717q, this.f1718r, this.f1719s);
            C0384h0.m1137w4(this.f1705e, null, 1, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InsurtechContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a92.a0$e */
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C0384h0 f1720d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C0384h0 c0384h0) {
            super(0, Intrinsics.Kotlin.class, "switchBackToInitialView", "InsuranceContainer$switchBackToInitialView(Lcom/eg/shareduicomponents/insurtech/checkout/InsurtechViewModel;)V", 0);
            this.f1720d = c0384h0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C0370a0.m1031U(this.f1720d);
        }
    }

    /* compiled from: InsurtechContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.checkout.InsurtechContainerKt$InsuranceContainer$3$1", m123675f = "InsurtechContainer.kt", m123676l = {166}, m123677m = "invokeSuspend")
    /* renamed from: a92.a0$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f1721d;

        /* renamed from: e */
        public final /* synthetic */ C0384h0 f1722e;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f1723f;

        /* renamed from: g */
        public final /* synthetic */ View f1724g;

        /* compiled from: InsurtechContainer.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: a92.a0$f$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ Function1<String, Unit> f1725d;

            /* renamed from: e */
            public final /* synthetic */ View f1726e;

            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super String, Unit> function1, View view) {
                this.f1725d = function1;
                this.f1726e = view;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(String str, Continuation<? super Unit> continuation) {
                this.f1725d.invoke(str);
                this.f1726e.announceForAccessibility(str);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(C0384h0 c0384h0, Function1<? super String, Unit> function1, View view, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f1722e = c0384h0;
            this.f1723f = function1;
            this.f1724g = view;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f1722e, this.f1723f, this.f1724g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f1721d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<String> interfaceC5605i0M1182o4 = this.f1722e.m1182o4();
                a aVar = new a(this.f1723f, this.f1724g);
                this.f1721d = 1;
                if (interfaceC5605i0M1182o4.collect(aVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InsurtechContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.checkout.InsurtechContainerKt$InsuranceContainer$4$1", m123675f = "InsurtechContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: a92.a0$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f1727d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Boolean, Unit> f1728e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<InsurtechOptInRadioState> f1729f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(Function1<? super Boolean, Unit> function1, InterfaceC53426d3<InsurtechOptInRadioState> interfaceC53426d3, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f1728e = function1;
            this.f1729f = interfaceC53426d3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f1728e, this.f1729f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f1727d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f1728e.invoke(Boxing.m123669a(this.f1729f.getValue().getIsRadioGroupLoading()));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InsurtechContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a92.a0$h */
    public /* synthetic */ class h extends FunctionReferenceImpl implements Function3<ResidencyDetailsInput, m53, InsurtechRadioGroupWrapper, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f1730d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC77835d f1731e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC37222e1 f1732f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74589u f1733g;

        /* renamed from: h */
        public final /* synthetic */ C0384h0 f1734h;

        /* renamed from: i */
        public final /* synthetic */ ContextInput f1735i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, InterfaceC77835d interfaceC77835d, InterfaceC37222e1 interfaceC37222e1, InterfaceC74589u interfaceC74589u, C0384h0 c0384h0, ContextInput contextInput) {
            super(3, Intrinsics.Kotlin.class, "onResidencyUpdate", "InsuranceContainer$onResidencyUpdate(Ljava/lang/String;Lcom/eg/android/core/signals/SignalProvider;Lcom/eg/shareduicomponents/checkout/common/NetworkStatusProvider;Lcom/eg/shareduicore/providers/TelemetryProvider;Lcom/eg/shareduicomponents/insurtech/checkout/InsurtechViewModel;Lcom/bex/graphqlmodels/type/ContextInput;Lcom/bex/graphqlmodels/type/ResidencyDetailsInput;Lcom/bex/graphqlmodels/type/ResidencyState;Lcom/bex/graphqlmodels/spinner/insurtech/common/fragment/InsurtechRadioGroupWrapper;)V", 0);
            this.f1730d = str;
            this.f1731e = interfaceC77835d;
            this.f1732f = interfaceC37222e1;
            this.f1733g = interfaceC74589u;
            this.f1734h = c0384h0;
            this.f1735i = contextInput;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ResidencyDetailsInput residencyDetailsInput, m53 m53Var, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper) {
            m1091r(residencyDetailsInput, m53Var, insurtechRadioGroupWrapper);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m1091r(ResidencyDetailsInput p04, m53 m53Var, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            C0370a0.m1027Q(this.f1730d, this.f1731e, this.f1732f, this.f1733g, this.f1734h, this.f1735i, p04, m53Var, insurtechRadioGroupWrapper);
        }
    }

    /* compiled from: InsurtechContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a92.a0$i */
    public /* synthetic */ class i extends FunctionReferenceImpl implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<InsurtechUI> f1736d;

        /* renamed from: e */
        public final /* synthetic */ String f1737e;

        /* renamed from: f */
        public final /* synthetic */ C0384h0 f1738f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(InterfaceC53426d3<InsurtechUI> interfaceC53426d3, String str, C0384h0 c0384h0) {
            super(0, Intrinsics.Kotlin.class, "onValidateInsurance", "InsuranceContainer$onValidateInsurance(Landroidx/compose/runtime/State;Ljava/lang/String;Lcom/eg/shareduicomponents/insurtech/checkout/InsurtechViewModel;)V", 0);
            this.f1736d = interfaceC53426d3;
            this.f1737e = str;
            this.f1738f = c0384h0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C0370a0.m1029S(this.f1736d, this.f1737e, this.f1738f);
        }
    }

    /* compiled from: InsurtechContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a92.a0$j */
    public /* synthetic */ class j extends FunctionReferenceImpl implements Function3<String, InsurtechRadioGroupWrapper, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<String> f1739d;

        /* renamed from: e */
        public final /* synthetic */ C0384h0 f1740e;

        /* renamed from: f */
        public final /* synthetic */ ContextInput f1741f;

        /* renamed from: g */
        public final /* synthetic */ String f1742g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC77835d f1743h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC37222e1 f1744i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC74589u f1745j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(InterfaceC53426d3<String> interfaceC53426d3, C0384h0 c0384h0, ContextInput contextInput, String str, InterfaceC77835d interfaceC77835d, InterfaceC37222e1 interfaceC37222e1, InterfaceC74589u interfaceC74589u) {
            super(3, Intrinsics.Kotlin.class, "onInsuranceSelectionUpdate", "InsuranceContainer$onInsuranceSelectionUpdate(Landroidx/compose/runtime/State;Lcom/eg/shareduicomponents/insurtech/checkout/InsurtechViewModel;Lcom/bex/graphqlmodels/type/ContextInput;Ljava/lang/String;Lcom/eg/android/core/signals/SignalProvider;Lcom/eg/shareduicomponents/checkout/common/NetworkStatusProvider;Lcom/eg/shareduicore/providers/TelemetryProvider;Ljava/lang/String;Lcom/bex/graphqlmodels/spinner/insurtech/common/fragment/InsurtechRadioGroupWrapper;I)V", 0);
            this.f1739d = interfaceC53426d3;
            this.f1740e = c0384h0;
            this.f1741f = contextInput;
            this.f1742g = str;
            this.f1743h = interfaceC77835d;
            this.f1744i = interfaceC37222e1;
            this.f1745j = interfaceC74589u;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(String str, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, Integer num) {
            m1092r(str, insurtechRadioGroupWrapper, num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m1092r(String p04, InsurtechRadioGroupWrapper p14, int i14) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            Intrinsics.checkNotNullParameter(p14, "p1");
            C0370a0.m1024N(this.f1739d, this.f1740e, this.f1741f, this.f1742g, this.f1743h, this.f1744i, this.f1745j, p04, p14, i14);
        }
    }

    /* compiled from: InsurtechContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.checkout.InsurtechContainerKt$InsurtechMonitoring$1$1", m123675f = "InsurtechContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: a92.a0$k */
    public static final class k extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f1746d;

        /* renamed from: e */
        public /* synthetic */ Object f1747e;

        /* renamed from: f */
        public final /* synthetic */ String f1748f;

        /* renamed from: g */
        public final /* synthetic */ xx1 f1749g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Boolean> f1750h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC74589u f1751i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC77835d f1752j;

        /* renamed from: k */
        public final /* synthetic */ Function1<String, Unit> f1753k;

        /* renamed from: l */
        public final /* synthetic */ Function0<Unit> f1754l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC2306b f1755m;

        /* renamed from: n */
        public final /* synthetic */ Function0<Unit> f1756n;

        /* renamed from: o */
        public final /* synthetic */ Function0<Unit> f1757o;

        /* renamed from: p */
        public final /* synthetic */ Function0<Unit> f1758p;

        /* renamed from: q */
        public final /* synthetic */ float f1759q;

        /* renamed from: r */
        public final /* synthetic */ boolean f1760r;

        /* renamed from: s */
        public final /* synthetic */ Function1<String, Boolean> f1761s;

        /* renamed from: t */
        public final /* synthetic */ Function0<String> f1762t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k(String str, xx1 xx1Var, Function0<Boolean> function0, InterfaceC74589u interfaceC74589u, InterfaceC77835d interfaceC77835d, Function1<? super String, Unit> function1, Function0<Unit> function02, InterfaceC2306b interfaceC2306b, Function0<Unit> function03, Function0<Unit> function04, Function0<Unit> function05, float f14, boolean z14, Function1<? super String, Boolean> function12, Function0<String> function06, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f1748f = str;
            this.f1749g = xx1Var;
            this.f1750h = function0;
            this.f1751i = interfaceC74589u;
            this.f1752j = interfaceC77835d;
            this.f1753k = function1;
            this.f1754l = function02;
            this.f1755m = interfaceC2306b;
            this.f1756n = function03;
            this.f1757o = function04;
            this.f1758p = function05;
            this.f1759q = f14;
            this.f1760r = z14;
            this.f1761s = function12;
            this.f1762t = function06;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            k kVar = new k(this.f1748f, this.f1749g, this.f1750h, this.f1751i, this.f1752j, this.f1753k, this.f1754l, this.f1755m, this.f1756n, this.f1757o, this.f1758p, this.f1759q, this.f1760r, this.f1761s, this.f1762t, continuation);
            kVar.f1747e = obj;
            return kVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f1746d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C0370a0.m1070q0(this.f1748f, this.f1749g, this.f1750h, this.f1751i, this.f1752j, (InterfaceC84103o0) this.f1747e, this.f1753k, this.f1754l, this.f1755m, this.f1756n, this.f1757o, this.f1758p, this.f1759q, this.f1760r, this.f1761s, this.f1762t);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((k) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InsurtechContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a92.a0$l */
    public static final class l implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f1763d;

        public l(Modifier modifier) {
            this.f1763d = modifier;
        }

        /* renamed from: a */
        public final void m1093a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(373740539, i14, -1, "com.eg.shareduicomponents.insurtech.checkout.LoadingCard.<anonymous> (InsurtechContainer.kt:510)");
            }
            C60875j.m190242r(this.f1763d, null, null, null, null, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), null, interfaceC3048a, 0, 94);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m1093a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: InsurtechContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.checkout.InsurtechContainerKt$insurtechSignalHandling$4$1", m123675f = "InsurtechContainer.kt", m123676l = {658}, m123677m = "invokeSuspend")
    /* renamed from: a92.a0$m */
    public static final class m extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f1764d;

        /* renamed from: e */
        public final /* synthetic */ float f1765e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC2306b f1766f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(float f14, InterfaceC2306b interfaceC2306b, Continuation<? super m> continuation) {
            super(2, continuation);
            this.f1765e = f14;
            this.f1766f = interfaceC2306b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new m(this.f1765e, this.f1766f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f1764d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C21063i c21063i = new C21063i(0.0f, 0.0f, 0.0f, this.f1765e * 1.5f);
                InterfaceC2306b interfaceC2306b = this.f1766f;
                this.f1764d = 1;
                if (interfaceC2306b.mo8647a(c21063i, this) == objM68194g) {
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
            return ((m) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x047b  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x04df  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0500  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0540  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0547  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0563  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x056a  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x05b2  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x05f0  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0615  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x064e  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0675  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0678  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x069c  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x06ce  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x06f3  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x070f  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0712  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x071a  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x071d  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0730  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0753  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x076a  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x076f  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0778  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x077b  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x078a  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x07ad  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x07d0  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x07fa  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x081f  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0844  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0869  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x08c4  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x08d5  */
    /* JADX WARN: Removed duplicated region for block: B:361:? A[RETURN, SYNTHETIC] */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m1011A(androidx.compose.p019ui.Modifier r46, @org.jetbrains.annotations.NotNull final java.lang.String r47, @org.jetbrains.annotations.NotNull final md0.xx1 r48, @org.jetbrains.annotations.NotNull final md0.xr1 r49, @org.jetbrains.annotations.NotNull final ma.AbstractC46506w0<md0.ResidencyDetailsInput> r50, @org.jetbrains.annotations.NotNull final ma.AbstractC46506w0<? extends md0.m53> r51, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r52, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r53, a92.C0384h0 r54, p92.C59781c r55, final boolean r56, final boolean r57, androidx.compose.runtime.InterfaceC3048a r58, final int r59, final int r60, final int r61) {
        /*
            Method dump skipped, instructions count: 2297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a92.C0370a0.m1011A(androidx.compose.ui.Modifier, java.lang.String, md0.xx1, md0.xr1, ma.w0, ma.w0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, a92.h0, p92.c, boolean, boolean, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: B */
    public static final Triple<InsurtechNudgeAcceptanceView, InsurtechNudgeRejectedView, InsurtechNudgeRejectedCollapsedView> m1012B(InsuranceQuery.ShopInsurtechOffers shopInsurtechOffers, C0384h0 c0384h0) {
        return shopInsurtechOffers != null ? c0384h0.m1187u4(shopInsurtechOffers) : new Triple<>(null, null, null);
    }

    /* renamed from: C */
    public static final Unit m1013C(boolean z14) {
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m1014D(C0384h0 c0384h0, String str) {
        c0384h0.m1164Z4(EnumC24347c.f86509m.getValue(), str);
        c0384h0.m1188v4("reshop_update");
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m1015E(C0384h0 c0384h0) {
        c0384h0.m1188v4("reshop_update");
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final InsurtechOptInRadioState m1016F(InterfaceC53426d3 interfaceC53426d3) {
        return (InsurtechOptInRadioState) interfaceC53426d3.getValue();
    }

    /* renamed from: G */
    public static final Unit m1017G(InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, C0384h0 c0384h0) {
        C26619d.f97075a.m78981d(interfaceC74589u, new ModulePresentedEvent("insurance", null, null, str, null, xx1Var, 22, null));
        C0384h0.m1123a5(c0384h0, EnumC24347c.f86501e.getValue(), null, 2, null);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final boolean m1018H(InterfaceC53426d3 interfaceC53426d3) {
        return ((ResidencyData) interfaceC53426d3.getValue()).getHasResidencyError();
    }

    /* renamed from: I */
    public static final Unit m1019I(String str, InterfaceC74590v interfaceC74590v, xx1 xx1Var, InsuranceTrackingData insuranceTrackingData) {
        m1088z0(insuranceTrackingData, str, interfaceC74590v, xx1Var);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final boolean m1020J(C0384h0 c0384h0) {
        return c0384h0.getHasValidationStep();
    }

    /* renamed from: K */
    public static final boolean m1021K(C0384h0 c0384h0, String bookingIdentifier) {
        Intrinsics.checkNotNullParameter(bookingIdentifier, "bookingIdentifier");
        return c0384h0.m1166b5(bookingIdentifier);
    }

    /* renamed from: L */
    public static final String m1022L(C0384h0 c0384h0) {
        return c0384h0.getBookingIdentifierId();
    }

    /* renamed from: M */
    public static final Unit m1023M(Modifier modifier, String str, xx1 xx1Var, xr1 xr1Var, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, Function1 function1, Function1 function12, C0384h0 c0384h0, C59781c c59781c, boolean z14, boolean z15, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m1011A(modifier, str, xx1Var, xr1Var, abstractC46506w0, abstractC46506w02, function1, function12, c0384h0, c59781c, z14, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final void m1024N(InterfaceC53426d3<String> interfaceC53426d3, final C0384h0 c0384h0, final ContextInput contextInput, String str, InterfaceC77835d interfaceC77835d, InterfaceC37222e1 interfaceC37222e1, InterfaceC74589u interfaceC74589u, final String str2, final InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, final int i14) {
        if (c0384h0.m1161X4(1, interfaceC53426d3.getValue(), str2)) {
            c0384h0.m1146F4(str2, insurtechRadioGroupWrapper, i14, contextInput);
        } else {
            C9039d.m35723c("onInsuranceSelectionUpdate", "insurance", str, interfaceC77835d, interfaceC37222e1, interfaceC74589u, new Function0() { // from class: a92.n
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C0370a0.m1025O(c0384h0, str2, insurtechRadioGroupWrapper, i14, contextInput);
                }
            });
        }
    }

    /* renamed from: O */
    public static final Unit m1025O(C0384h0 c0384h0, String str, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, int i14, ContextInput contextInput) {
        c0384h0.m1146F4(str, insurtechRadioGroupWrapper, i14, contextInput);
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final void m1026P(C0384h0 c0384h0, ContextInput contextInput) {
        c0384h0.m1147G4(contextInput);
    }

    /* renamed from: Q */
    public static final void m1027Q(String str, InterfaceC77835d interfaceC77835d, InterfaceC37222e1 interfaceC37222e1, InterfaceC74589u interfaceC74589u, final C0384h0 c0384h0, final ContextInput contextInput, final ResidencyDetailsInput residencyDetailsInput, final m53 m53Var, final InsurtechRadioGroupWrapper insurtechRadioGroupWrapper) {
        C9039d.m35723c("onInsuranceResidencyUpdate", "insurance", str, interfaceC77835d, interfaceC37222e1, interfaceC74589u, new Function0() { // from class: a92.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C0370a0.m1028R(c0384h0, residencyDetailsInput, m53Var, insurtechRadioGroupWrapper, contextInput);
            }
        });
    }

    /* renamed from: R */
    public static final Unit m1028R(C0384h0 c0384h0, ResidencyDetailsInput residencyDetailsInput, m53 m53Var, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, ContextInput contextInput) {
        c0384h0.m1148H4(residencyDetailsInput, m53Var, insurtechRadioGroupWrapper, contextInput);
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final void m1029S(InterfaceC53426d3<InsurtechUI> interfaceC53426d3, String str, C0384h0 c0384h0) {
        InsuranceQuery.ShopInsurtechOffers shopInsurtechOffers;
        InsuranceQuery.Data dataMo240752a = interfaceC53426d3.getValue().m27497b().mo240752a();
        c0384h0.m1175h5(m1068p0((dataMo240752a == null || (shopInsurtechOffers = dataMo240752a.getShopInsurtechOffers()) == null) ? null : shopInsurtechOffers.m190524i(), str));
    }

    /* renamed from: T */
    public static final void m1030T(C0384h0 c0384h0) {
        c0384h0.m1155R4();
    }

    /* renamed from: U */
    public static final void m1031U(C0384h0 c0384h0) {
        c0384h0.m1162Y4();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x053b  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x054e  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x06b4  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x06c5  */
    /* JADX WARN: Removed duplicated region for block: B:362:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0194  */
    /* renamed from: V */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m1032V(androidx.compose.p019ui.Modifier r37, @org.jetbrains.annotations.NotNull final java.lang.String r38, @org.jetbrains.annotations.NotNull final md0.xx1 r39, @org.jetbrains.annotations.NotNull final b92.InsurtechUI r40, final p518pu.InsuranceQuery.ShopInsurtechOffers r41, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function3<? super md0.ResidencyDetailsInput, ? super md0.m53, ? super p390ku.InsurtechRadioGroupWrapper, kotlin.Unit> r42, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r43, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r44, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r45, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function3<? super java.lang.String, ? super p390ku.InsurtechRadioGroupWrapper, ? super java.lang.Integer, kotlin.Unit> r46, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r47, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<b92.InsurtechOptInRadioState> r48, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r49, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<java.lang.Boolean> r50, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super e92.InsuranceTrackingData, kotlin.Unit> r51, @org.jetbrains.annotations.NotNull final androidx.compose.foundation.relocation.InterfaceC2306b r52, @org.jetbrains.annotations.NotNull final o92.InsurtechUpdateProductSelectionData r53, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<java.lang.Boolean> r54, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r55, java.lang.String r56, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Triple<nu.InsurtechNudgeAcceptanceView, nu.InsurtechNudgeRejectedView, p390ku.InsurtechNudgeRejectedCollapsedView>> r57, java.util.ArrayList<nu.InsurtechClickstreamAnalyticsData> r58, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, java.lang.Boolean> r59, final boolean r60, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<java.lang.String> r61, kotlin.jvm.functions.Function0<kotlin.Unit> r62, androidx.compose.runtime.InterfaceC3048a r63, final int r64, final int r65, final int r66, final int r67) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1799
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a92.C0370a0.m1032V(androidx.compose.ui.Modifier, java.lang.String, md0.xx1, b92.f, pu.a$m, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.foundation.relocation.b, o92.a, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, java.lang.String, kotlin.jvm.functions.Function0, java.util.ArrayList, kotlin.jvm.functions.Function1, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int, int, int):void");
    }

    /* renamed from: W */
    public static final Unit m1033W() {
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final Unit m1034X(Function3 function3, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, ResidencyDetailsInput residencyDetailsInput, m53 m53Var) {
        Intrinsics.checkNotNullParameter(residencyDetailsInput, "residencyDetailsInput");
        function3.invoke(residencyDetailsInput, m53Var, insurtechRadioGroupWrapper);
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final Unit m1035Y(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final Unit m1036Z(Modifier modifier, String str, xx1 xx1Var, InsurtechUI insurtechUI, InsuranceQuery.ShopInsurtechOffers shopInsurtechOffers, Function3 function3, Function1 function1, Function0 function0, Function0 function02, Function3 function32, Function0 function03, Function0 function04, Function0 function05, Function0 function06, Function1 function12, InterfaceC2306b interfaceC2306b, InsurtechUpdateProductSelectionData insurtechUpdateProductSelectionData, Function0 function07, Function0 function08, String str2, Function0 function09, ArrayList arrayList, Function1 function13, boolean z14, Function0 function010, Function0 function011, int i14, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) throws Resources.NotFoundException {
        m1032V(modifier, str, xx1Var, insurtechUI, shopInsurtechOffers, function3, function1, function0, function02, function32, function03, function04, function05, function06, function12, interfaceC2306b, insurtechUpdateProductSelectionData, function07, function08, str2, function09, arrayList, function13, z14, function010, function011, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:186:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0101  */
    /* renamed from: a0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m1038a0(final androidx.compose.p019ui.Modifier r27, final kotlin.jvm.functions.Function0<b92.InsurtechOptInRadioState> r28, final p518pu.InsuranceQuery.ShopInsurtechOffers r29, final kotlin.jvm.functions.Function3<? super java.lang.String, ? super p390ku.InsurtechRadioGroupWrapper, ? super java.lang.Integer, kotlin.Unit> r30, final kotlin.jvm.functions.Function2<? super md0.ResidencyDetailsInput, ? super md0.m53, kotlin.Unit> r31, final kotlin.jvm.functions.Function1<? super e92.InsuranceTrackingData, kotlin.Unit> r32, final java.lang.String r33, final md0.xx1 r34, final androidx.compose.foundation.relocation.InterfaceC2306b r35, final o92.InsurtechUpdateProductSelectionData r36, final java.lang.String r37, final kotlin.jvm.functions.Function0<kotlin.Triple<nu.InsurtechNudgeAcceptanceView, nu.InsurtechNudgeRejectedView, p390ku.InsurtechNudgeRejectedCollapsedView>> r38, java.util.ArrayList<nu.InsurtechClickstreamAnalyticsData> r39, final kotlin.jvm.functions.Function0<kotlin.Unit> r40, androidx.compose.runtime.InterfaceC3048a r41, final int r42, final int r43, final int r44) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 741
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a92.C0370a0.m1038a0(androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, pu.a$m, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, java.lang.String, md0.xx1, androidx.compose.foundation.relocation.b, o92.a, java.lang.String, kotlin.jvm.functions.Function0, java.util.ArrayList, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: b0 */
    public static final Unit m1040b0(Modifier modifier, Function0 function0, InsuranceQuery.ShopInsurtechOffers shopInsurtechOffers, Function3 function3, Function2 function2, Function1 function1, String str, xx1 xx1Var, InterfaceC2306b interfaceC2306b, InsurtechUpdateProductSelectionData insurtechUpdateProductSelectionData, String str2, Function0 function02, ArrayList arrayList, Function0 function03, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) throws Resources.NotFoundException {
        m1038a0(modifier, function0, shopInsurtechOffers, function3, function2, function1, str, xx1Var, interfaceC2306b, insurtechUpdateProductSelectionData, str2, function02, arrayList, function03, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final void m1042c0(final InsurtechUI insurtechUI, final String str, final xx1 xx1Var, final Function1<? super String, Unit> function1, final InterfaceC2306b interfaceC2306b, final Function0<Unit> function0, final Function0<Unit> function02, final Function0<Unit> function03, final Function0<Boolean> function04, final Function0<Unit> function05, final boolean z14, final Function1<? super String, Boolean> function12, final Function0<String> function06, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        xx1 xx1Var2;
        int i17;
        int i18;
        int i19;
        float f14;
        int i24;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC74589u interfaceC74589u;
        Object kVar;
        InterfaceC3048a interfaceC3048a3;
        Unit unit;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-103176112);
        if ((i14 & 6) == 0) {
            i16 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(insurtechUI) : interfaceC3048aMo12172C.mo12203Q(insurtechUI) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            xx1Var2 = xx1Var;
            i16 |= interfaceC3048aMo12172C.mo12268t(xx1Var2) ? 256 : 128;
        } else {
            xx1Var2 = xx1Var;
        }
        if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(interfaceC2306b) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 131072 : 65536;
        }
        if ((i14 & 1572864) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function02) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((i14 & 12582912) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function03) ? 8388608 : 4194304;
        }
        if ((i14 & 100663296) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function04) ? 67108864 : 33554432;
        }
        if ((i14 & 805306368) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function05) ? 536870912 : 268435456;
        }
        if ((i15 & 6) == 0) {
            i17 = i15 | (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2);
        } else {
            i17 = i15;
        }
        if ((i15 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(function06) ? 256 : 128;
        }
        int i25 = i17;
        if ((i16 & 306783379) == 306783378 && (i25 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a3 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-103176112, i16, i25, "com.eg.shareduicomponents.insurtech.checkout.InsurtechMonitoring (InsurtechContainer.kt:534)");
            }
            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            InterfaceC74589u interfaceC74589u2 = (InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T());
            float f15 = ((Configuration) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenHeightDp;
            interfaceC3048aMo12172C.mo12271u(478841615);
            if (insurtechUI.getDataSource() == EnumC26617b.f97071d) {
                i18 = i16;
                i19 = i25;
                interfaceC74589u = interfaceC74589u2;
                f14 = f15;
                i24 = 32;
                C29156g.m86795f(insurtechUI.m27497b(), "insurance", null, EnumC29150a.f108247e, xx1Var2, str, function04, null, null, false, null, null, interfaceC3048aMo12172C, AbstractC76863d.f311893d | 3120 | ((i18 << 6) & 57344) | ((i18 << 12) & 458752) | ((i18 >> 6) & 3670016), 0, 3972);
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                i18 = i16;
                i19 = i25;
                f14 = f15;
                i24 = 32;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC74589u = interfaceC74589u2;
            }
            interfaceC3048a2.mo12262r();
            Unit unit2 = Unit.f159932a;
            interfaceC3048a2.mo12271u(478856394);
            boolean zMo12203Q = ((i18 & 3670016) == 1048576) | ((i18 & 112) == i24) | ((i18 & 896) == 256) | ((234881024 & i18) == 67108864) | interfaceC3048a2.mo12203Q(interfaceC74589u) | interfaceC3048a2.mo12203Q(interfaceC77835d) | ((i18 & 7168) == 2048) | ((29360128 & i18) == 8388608) | interfaceC3048a2.mo12203Q(interfaceC2306b) | ((i18 & 458752) == 131072) | ((1879048192 & i18) == 536870912) | interfaceC3048a2.mo12277w(f14) | ((i19 & 14) == 4) | ((i19 & 112) == i24) | ((i19 & 896) == 256);
            Object objMo12199O = interfaceC3048a2.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                interfaceC3048a3 = interfaceC3048a2;
                unit = unit2;
                kVar = new k(str, xx1Var, function04, interfaceC74589u, interfaceC77835d, function1, function03, interfaceC2306b, function0, function05, function02, f14, z14, function12, function06, null);
                interfaceC3048a3.mo12187I(kVar);
            } else {
                kVar = objMo12199O;
                interfaceC3048a3 = interfaceC3048a2;
                unit = unit2;
            }
            interfaceC3048a3.mo12262r();
            C90423g0.m167427g(unit, (Function2) kVar, interfaceC3048a3, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a3.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: a92.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C0370a0.m1044d0(insurtechUI, str, xx1Var, function1, interfaceC2306b, function0, function02, function03, function04, function05, z14, function12, function06, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d0 */
    public static final Unit m1044d0(InsurtechUI insurtechUI, String str, xx1 xx1Var, Function1 function1, InterfaceC2306b interfaceC2306b, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, boolean z14, Function1 function12, Function0 function06, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m1042c0(insurtechUI, str, xx1Var, function1, interfaceC2306b, function0, function02, function03, function04, function05, z14, function12, function06, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c1  */
    /* renamed from: e0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m1046e0(final androidx.compose.p019ui.Modifier r20, androidx.compose.p019ui.Modifier r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 211
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a92.C0370a0.m1046e0(androidx.compose.ui.Modifier, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f0 */
    public static final Unit m1048f0(Modifier modifier, Modifier modifier2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m1046e0(modifier, modifier2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o0 */
    public static final ContextInput m1066o0(AbstractC74583o abstractC74583o, ContextInput contextInput) {
        DebugContextInput debugContextInput;
        List<EnumC78671a> listM123530q = C41063f.m123530q(EnumC78671a.f322509e2, EnumC78671a.f322500c2, EnumC78671a.f322514f2);
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM123530q, 10));
        for (EnumC78671a enumC78671a : listM123530q) {
            arrayList.add(new ExposureInput(abstractC74583o.resolveExperiment(enumC78671a.getId()).getBucketValue().value(), enumC78671a.getId()));
        }
        DebugContextInput debugContextInputM146515a = contextInput.m158961e().m146515a();
        if (debugContextInputM146515a == null || (debugContextInput = DebugContextInput.m162243b(debugContextInputM146515a, CollectionsKt.m123319V0(debugContextInputM146515a.m162245c(), arrayList), null, 2, null)) == null) {
            debugContextInput = new DebugContextInput(arrayList, null, 2, null);
        }
        return ContextInput.m158957b(contextInput, null, null, new AbstractC46506w0.Present(debugContextInput), null, null, null, null, null, 0, null, 1019, null);
    }

    /* renamed from: p0 */
    public static final String m1068p0(List<InsuranceQuery.MessageInfo> list, String str) {
        Object next;
        InsurtechMessageInfo insurtechMessageInfo;
        String value;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(((InsuranceQuery.MessageInfo) next).getInsurtechMessageInfo().getName(), "ERROR_MESSAGE_MANDATORY_SELECTION")) {
                    break;
                }
            }
            InsuranceQuery.MessageInfo messageInfo = (InsuranceQuery.MessageInfo) next;
            if (messageInfo != null && (insurtechMessageInfo = messageInfo.getInsurtechMessageInfo()) != null && (value = insurtechMessageInfo.getValue()) != null) {
                return value;
            }
        }
        return str;
    }

    /* renamed from: q0 */
    public static final void m1070q0(final String str, final xx1 xx1Var, final Function0<Boolean> function0, final InterfaceC74589u interfaceC74589u, final InterfaceC77835d interfaceC77835d, final InterfaceC84103o0 interfaceC84103o0, final Function1<? super String, Unit> function1, final Function0<Unit> function02, final InterfaceC2306b interfaceC2306b, final Function0<Unit> function03, final Function0<Unit> function04, final Function0<Unit> function05, final float f14, final boolean z14, final Function1<? super String, Boolean> function12, final Function0<String> function06) {
        Function1 function13 = new Function1() { // from class: a92.t
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C0370a0.m1072r0(function0, z14, function12, function05, interfaceC74589u, str, xx1Var, (C37293z0) obj);
            }
        };
        interfaceC77835d.subscribe(Reflection.m123839c(C37293z0.class), interfaceC84103o0, C84060e1.m264496c(), null, function13);
        Function1 function14 = new Function1() { // from class: a92.u
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C0370a0.m1074s0(interfaceC77835d, function06, (C37210b1) obj);
            }
        };
        interfaceC77835d.subscribe(Reflection.m123839c(C37210b1.class), interfaceC84103o0, C84060e1.m264496c(), null, function14);
        Function1 function15 = new Function1() { // from class: a92.v
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C0370a0.m1076t0(function03, (C37275t0) obj);
            }
        };
        interfaceC77835d.subscribe(Reflection.m123839c(C37275t0.class), interfaceC84103o0, C84060e1.m264496c(), null, function15);
        Function1 function16 = new Function1() { // from class: a92.w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C0370a0.m1078u0(interfaceC84103o0, f14, interfaceC2306b, (C37278u0) obj);
            }
        };
        interfaceC77835d.subscribe(Reflection.m123839c(C37278u0.class), interfaceC84103o0, C84060e1.m264496c(), null, function16);
        Function1 function17 = new Function1() { // from class: a92.x
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C0370a0.m1080v0(function1, function02, (C37276t1) obj);
            }
        };
        interfaceC77835d.subscribe(Reflection.m123839c(C37276t1.class), interfaceC84103o0, C84060e1.m264496c(), null, function17);
        Function1 function18 = new Function1() { // from class: a92.y
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C0370a0.m1082w0(function04, (C37246k1) obj);
            }
        };
        interfaceC77835d.subscribe(Reflection.m123839c(C37246k1.class), interfaceC84103o0, C84060e1.m264496c(), null, function18);
    }

    /* renamed from: r0 */
    public static final Unit m1072r0(Function0 function0, boolean z14, Function1 function1, Function0 function02, InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, C37293z0 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (Intrinsics.m123810e(signal.getTopic(), "checkout") && ((Boolean) function0.invoke()).booleanValue()) {
            if (!z14 || ((Boolean) function1.invoke(signal.getPayload().getBookingIdentifier())).booleanValue()) {
                function02.invoke();
            } else {
                C26619d.m78978c(C26619d.f97075a, interfaceC74589u, new BreadCrumbLogEvent("insurance", "multiple_booking_flow_with_same_bookingIdentifier", null, str, xx1Var, C41076s.m123584f(new Pair("bookingIdentifier", signal.getPayload().getBookingIdentifier())), 4, null), null, 4, null);
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: s0 */
    public static final Unit m1074s0(InterfaceC77835d interfaceC77835d, Function0 function0, C37210b1 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (Intrinsics.m123810e(signal.getTopic(), "checkout")) {
            interfaceC77835d.publish(new C37287x0("insurance", new UpdateSignalPayload(null, EnumC37258n1.f143139d, null, null, null, (String) function0.invoke(), 29, null)));
        }
        return Unit.f159932a;
    }

    /* renamed from: t0 */
    public static final Unit m1076t0(Function0 function0, C37275t0 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (Intrinsics.m123810e(signal.getTopic(), "insurance")) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: u0 */
    public static final Unit m1078u0(InterfaceC84103o0 interfaceC84103o0, float f14, InterfaceC2306b interfaceC2306b, C37278u0 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (Intrinsics.m123810e(signal.getTopic(), "insurance")) {
            C84086k.m264625d(interfaceC84103o0, null, null, new m(f14, interfaceC2306b, null), 3, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: v0 */
    public static final Unit m1080v0(Function1 function1, Function0 function0, C37276t1 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        m1086y0(signal, function1, function0);
        return Unit.f159932a;
    }

    /* renamed from: w0 */
    public static final Unit m1082w0(Function0 function0, C37246k1 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (Intrinsics.m123810e(signal.getTopic(), "insurance")) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: x0 */
    public static final void m1084x0(C37276t1 c37276t1, Function1<? super String, Unit> function1) {
        Object payload = c37276t1.getPayload();
        Map map = payload instanceof Map ? (Map) payload : null;
        if (map == null || !map.containsKey("moduleName") || Intrinsics.m123810e(map.get("moduleName"), "LOYALTY_BURN_MODULE")) {
            return;
        }
        function1.invoke("price_change");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* renamed from: y0 */
    public static final void m1086y0(C37276t1 c37276t1, Function1<? super String, Unit> function1, Function0<Unit> function0) {
        String strName = c37276t1.getPayload().getSignal().name();
        switch (strName.hashCode()) {
            case -1532445807:
                if (strName.equals("OFFER_CHANGED")) {
                    function0.invoke();
                    break;
                }
                break;
            case 289483667:
                if (strName.equals("GENERIC_DOWNSTREAM_ERROR")) {
                    function1.invoke(null);
                    break;
                }
                break;
            case 886716971:
                if (strName.equals("INSURANCE_UNAVAILABLE")) {
                    function1.invoke("unavailability");
                    break;
                }
                break;
            case 1042355582:
                if (strName.equals("PRICE_CHANGED")) {
                    m1084x0(c37276t1, function1);
                    break;
                }
                break;
        }
    }

    /* renamed from: z0 */
    public static final void m1088z0(InsuranceTrackingData insuranceTrackingData, String str, InterfaceC74590v interfaceC74590v, xx1 xx1Var) {
        Event eventM71946a;
        if (insuranceTrackingData == null || (eventM71946a = C24345a.f86497a.m71946a(str, insuranceTrackingData, xx1Var)) == null) {
            return;
        }
        InterfaceC74590v.a.m234668b(interfaceC74590v, eventM71946a, null, 2, null);
    }
}
