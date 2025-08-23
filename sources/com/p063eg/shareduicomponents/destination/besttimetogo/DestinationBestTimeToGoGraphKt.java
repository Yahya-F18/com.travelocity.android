package com.p063eg.shareduicomponents.destination.besttimetogo;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.compose.animation.C1829o;
import androidx.compose.foundation.C1965l;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.gestures.C1914g0;
import androidx.compose.foundation.gestures.C1922k0;
import androidx.compose.foundation.gestures.C1930o0;
import androidx.compose.foundation.gestures.C1934q0;
import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.foundation.gestures.InterfaceC1928n0;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3073a;
import androidx.compose.p019ui.graphics.C3157c;
import androidx.compose.p019ui.graphics.C3182i0;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.semantics.ScrollAxisRange;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.eg.sharedui.NoTestCoverageGenerated;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18519d;
import com.p063eg.shareduicomponents.destination.besttimetogo.DestinationBestTimeToGoGraphKt;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C76886c;
import kotlin.C76914j;
import kotlin.C76927m0;
import kotlin.C76969y1;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ly1.C45622e0;
import ly1.C45657t;
import ly1.ExternalDestinationAnalyticsData;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p034b3.C5939h;
import p165d1.C21056b;
import p165d1.C21061g;
import p165d1.C21062h;
import p165d1.C21068n;
import p167d3.C21210b;
import p183dn.BestTimeToGoMonthForecastTab;
import p183dn.BestTimeToGoMonthlyHistoricalForecast;
import p183dn.DestinationRecommendationAnalytics;
import p183dn.DestinationRecommendationIcon;
import p226f1.InterfaceC26242d;
import p226f1.InterfaceC26244f;
import p273h.C31123a;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;
import p421m1.C45869m0;
import p421m1.InterfaceC45853e0;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import rz2.C66903q;
import s72.C68036l;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: DestinationBestTimeToGoGraph.kt */
@Metadata(m122959d1 = {"\u0000Ä\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a1\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a¡\u0001\u0010!\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u000e2\u0006\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0003¢\u0006\u0004\b!\u0010\"\u001a\u0099\u0001\u0010'\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u001c2\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u000e2\u0006\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%H\u0003¢\u0006\u0004\b'\u0010(\u001a-\u0010+\u001a\u00020\b2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010*\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b+\u0010,\u001a\u0017\u0010/\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100\u001a1\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u000204032\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b5\u00106\u001a\u001f\u00109\u001a\u00020\b2\u0006\u00107\u001a\u00020\u001c2\u0006\u00108\u001a\u00020\u001cH\u0002¢\u0006\u0004\b9\u0010:\u001a+\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c0<2\u0006\u00108\u001a\u00020\u001c2\u0006\u0010;\u001a\u00020\u0018H\u0002¢\u0006\u0004\b=\u0010>\u001a\u001f\u0010@\u001a\u00020\u001c2\u0006\u00108\u001a\u00020\u001c2\u0006\u0010?\u001a\u00020\u001cH\u0002¢\u0006\u0004\b@\u0010A\u001a\u001f\u0010C\u001a\u00020\u001c2\u0006\u0010;\u001a\u00020\u00182\u0006\u0010B\u001a\u00020\u001cH\u0002¢\u0006\u0004\bC\u0010D\u001aW\u0010I\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0H2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020E0\u000e2\u0006\u0010G\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u000f2\u0006\u00108\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\bI\u0010J\u001a\u0093\u0001\u0010R\u001a\u00020\b2\u0006\u0010K\u001a\u00020\u000f2\u0006\u0010L\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f2\f\u0010M\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u00108\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010N\u001a\u00020\u000f2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00180\u000e2\u0006\u0010O\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010P\u001a\u00020\u00182\u0006\u0010Q\u001a\u00020\u000f2\u0006\u0010G\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\bR\u0010S\u001a\u0083\u0001\u0010U\u001a\u00020\b2\u0006\u0010T\u001a\u00020\u00182\u0006\u0010L\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u00108\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010N\u001a\u00020\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u000e2\u0006\u0010O\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010Q\u001a\u00020\u000f2\u0006\u0010G\u001a\u00020\u000fH\u0002¢\u0006\u0004\bU\u0010V\u001a?\u0010X\u001a\u00020\u00182\u0006\u0010N\u001a\u00020\u000f2\u0006\u0010W\u001a\u00020\u000f2\u0006\u0010M\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010O\u001a\u00020\u000f2\u0006\u0010P\u001a\u00020\u0018H\u0002¢\u0006\u0004\bX\u0010Y\u001a'\u0010[\u001a\u00020\b2\u0006\u0010Z\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b[\u0010\\\u001a\u0017\u0010_\u001a\u00020-2\u0006\u0010^\u001a\u00020]H\u0003¢\u0006\u0004\b_\u0010`\u001aA\u0010h\u001a\u00020\b*\u00020a2\u0006\u0010K\u001a\u00020\u000f2\u0006\u0010b\u001a\u00020\u000f2\u0006\u0010c\u001a\u00020\u000f2\f\u0010e\u001a\b\u0012\u0004\u0012\u00020d0\u000b2\u0006\u0010g\u001a\u00020fH\u0003¢\u0006\u0004\bh\u0010i\u001a\u008d\u0001\u0010x\u001a\u00020d*\u00020a2\u0006\u0010k\u001a\u00020j2\u0006\u0010l\u001a\u00020\u000f2\u0006\u0010O\u001a\u00020\u000f2\u0006\u0010m\u001a\u00020\u000f2\u0006\u0010n\u001a\u00020f2\u0006\u0010o\u001a\u00020f2\u0006\u0010.\u001a\u00020-2\u0006\u0010p\u001a\u00020-2\u0006\u0010q\u001a\u00020\u00002\u0006\u0010r\u001a\u00020\u00002\u0006\u0010s\u001a\u00020\u000f2\u0006\u0010t\u001a\u00020\u000f2\u0006\u0010u\u001a\u00020E2\u0006\u0010v\u001a\u00020\u000f2\b\u0010w\u001a\u0004\u0018\u000104H\u0003¢\u0006\u0004\bx\u0010y\u001a\u001b\u0010|\u001a\u00020z*\u00020z2\u0006\u0010{\u001a\u00020EH\u0002¢\u0006\u0004\b|\u0010}\"\u0015\u0010\u0080\u0001\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010\u007f\"\u0015\u0010v\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010\u007f\"\u0015\u0010O\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010\u007f\"\u0016\u0010\u0084\u0001\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010\u007f\"\u0015\u0010s\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010\u007f\"\u0016\u0010\u0087\u0001\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010\u007f\"\u001a\u0010\u008b\u0001\u001a\u00030\u0088\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u0018\u0010\u008d\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008c\u0001\u0010\u007f¨\u0006\u008f\u0001²\u0006\r\u0010\u008e\u0001\u001a\u00020\u000f8\nX\u008a\u0084\u0002"}, m122960d2 = {"", "description", "Ldn/q$c;", "forecast", "Lly1/f0;", "externalAnalyticsData", "Lcom/eg/shareduicomponents/destination/besttimetogo/j1;", "destinationBestTimeToGoViewModel", "", "t", "(Ljava/lang/String;Ldn/q$c;Lly1/f0;Lcom/eg/shareduicomponents/destination/besttimetogo/j1;Landroidx/compose/runtime/a;I)V", "", "Ldn/q$d;", "monthsTabs", "Ln0/i1;", "", "scrollOffsetState", "Landroidx/compose/foundation/gestures/n0;", "scrollableState", "startLineXOffsetPx", "lineXOffsetState", "screenWidthPx", "graphWidthPx", "offsetOnSidesPx", "", "selectedMonthIndexState", "pillWidthPx", "spaceBetweenPillsCentersPx", "Ll2/h;", "spaceBetweenPillsCenters", "maxLineScrollWidthPx", "Lxv3/o0;", "coroutineScope", "E", "(Ljava/util/List;Ln0/i1;Landroidx/compose/foundation/gestures/n0;FLn0/i1;FFFLn0/i1;FFFFLxv3/o0;Lly1/f0;Landroidx/compose/runtime/a;II)V", "graphWidth", "monthsForecast", "Lcom/eg/shareduicomponents/destination/besttimetogo/a;", "analyticsData", "y", "(FLandroidx/compose/foundation/gestures/n0;Ln0/i1;Ln0/i1;Lxv3/o0;FFFLn0/i1;FFLdn/q$c;FFLcom/eg/shareduicomponents/destination/besttimetogo/a;Landroidx/compose/runtime/a;II)V", "monthTabs", "selectedMonthIndex", "C", "(Ljava/util/List;ILcom/eg/shareduicomponents/destination/besttimetogo/j1;Landroidx/compose/runtime/a;I)V", "Landroid/graphics/Paint;", "textPaint", "b0", "(Landroid/graphics/Paint;)F", "Landroid/content/Context;", "context", "", "Landroid/graphics/Bitmap;", "Y", "(Ljava/util/List;Landroid/content/Context;)Ljava/util/Map;", "startedGraphWidth", "screenWidth", "V", "(FF)V", "pillsNumber", "Lkotlin/Pair;", "d0", "(FI)Lkotlin/Pair;", "preOffsetOnSides", "e0", "(FF)F", "spaceBetweenPills", "W", "(IF)F", "", "stopScrollState", "maxLineScrollWidth", "Lkotlin/Function1;", "Z", "(Ln0/i1;Ln0/i1;FFFLcom/eg/shareduicomponents/destination/besttimetogo/a;)Lkotlin/jvm/functions/Function1;", "xOffset", "lineXOffset", "scrollOffset", "offsetOnSides", "pillWidth", "numberOfPills", "startLineXOffset", "g0", "(FFLxv3/o0;Ln0/i1;Landroidx/compose/foundation/gestures/n0;FFFLn0/i1;FFIFFLcom/eg/shareduicomponents/destination/besttimetogo/a;)V", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "h0", "(IFLxv3/o0;Ln0/i1;Landroidx/compose/foundation/gestures/n0;FFFLn0/i1;FFFF)V", "tapXOffset", "X", "(FFFFFI)I", "delta", "f0", "(FLxv3/o0;Landroidx/compose/foundation/gestures/n0;)V", "Ll2/d;", "density", "c0", "(Ll2/d;Landroidx/compose/runtime/a;I)Landroid/graphics/Paint;", "Lf1/f;", "yOffsetStart", "yOffsetEnd", "Landroid/graphics/Rect;", "pillCutouts", "Landroidx/compose/ui/graphics/Color;", "color", "S", "(Lf1/f;FFFLjava/util/List;J)V", "Ld1/g;", "pillOffset", "pillCornerRadius", "pillHeight", "pillColor", "pillColorSelected", "iconPaint", "minTemperatureText", "maxTemperatureText", "textYOffsetFromPill", "textYOffset", "isPillSelected", "iconSize", "iconBitmap", "U", "(Lf1/f;JFFFJJLandroid/graphics/Paint;Landroid/graphics/Paint;Ljava/lang/String;Ljava/lang/String;FFZFLandroid/graphics/Bitmap;)Landroid/graphics/Rect;", "Landroidx/compose/ui/Modifier;", "isSelected", "i0", "(Landroidx/compose/ui/Modifier;Z)Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "graphHeight", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "minPillHeight", "e", PhoneLaunchActivity.TAG, "startedSpaceBetweenPills", "Lcom/eg/shareduicomponents/destination/besttimetogo/k1;", "g", "Lcom/eg/shareduicomponents/destination/besttimetogo/k1;", "mode", "h", "reducedScrollDeltaRate", "alpha", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes18.dex */
public final class DestinationBestTimeToGoGraphKt {

    /* renamed from: c */
    public static final float f45024c;

    /* renamed from: d */
    public static final float f45025d;

    /* renamed from: a */
    public static final float f45022a = C42759h.m134762p(244);

    /* renamed from: b */
    public static final float f45023b = C42759h.m134762p(16);

    /* renamed from: e */
    public static final float f45026e = C42759h.m134762p(4);

    /* renamed from: f */
    public static final float f45027f = C42759h.m134762p(40);

    /* renamed from: g */
    @NotNull
    public static EnumC9183k1 f45028g = EnumC9183k1.f45170f;

    /* renamed from: h */
    public static float f45029h = 1.0f;

    /* compiled from: DestinationBestTimeToGoGraph.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.besttimetogo.DestinationBestTimeToGoGraphKt$DestinationBestTimeToGoGraph$1$1", m123675f = "DestinationBestTimeToGoGraph.kt", m123676l = {196}, m123677m = "invokeSuspend")
    /* renamed from: com.eg.shareduicomponents.destination.besttimetogo.DestinationBestTimeToGoGraphKt$a */
    public static final class C9144a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f45033d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC1928n0 f45034e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f45035f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C9144a(InterfaceC1928n0 interfaceC1928n0, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super C9144a> continuation) {
            super(2, continuation);
            this.f45034e = interfaceC1928n0;
            this.f45035f = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C9144a(this.f45034e, this.f45035f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f45033d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC1928n0 interfaceC1928n0 = this.f45034e;
                this.f45033d = 1;
                if (C1914g0.m6878e(interfaceC1928n0, null, this, 1, null) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            this.f45035f.setValue(Boxing.m123669a(false));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C9144a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"com/eg/shareduicomponents/destination/besttimetogo/DestinationBestTimeToGoGraphKt$b", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.eg.shareduicomponents.destination.besttimetogo.DestinationBestTimeToGoGraphKt$b */
    public static final class C9145b implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC53449i1 f45036a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC84103o0 f45037b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC53449i1 f45038c;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC1928n0 f45039d;

        /* renamed from: e */
        public final /* synthetic */ float f45040e;

        /* renamed from: f */
        public final /* synthetic */ float f45041f;

        /* renamed from: g */
        public final /* synthetic */ float f45042g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1 f45043h;

        /* renamed from: i */
        public final /* synthetic */ float f45044i;

        /* renamed from: j */
        public final /* synthetic */ float f45045j;

        /* renamed from: k */
        public final /* synthetic */ int f45046k;

        /* renamed from: l */
        public final /* synthetic */ float f45047l;

        /* renamed from: m */
        public final /* synthetic */ float f45048m;

        /* renamed from: n */
        public final /* synthetic */ AnalyticsData f45049n;

        public C9145b(InterfaceC53449i1 interfaceC53449i1, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1 interfaceC53449i12, InterfaceC1928n0 interfaceC1928n0, float f14, float f15, float f16, InterfaceC53449i1 interfaceC53449i13, float f17, float f18, int i14, float f19, float f24, AnalyticsData analyticsData) {
            this.f45036a = interfaceC53449i1;
            this.f45037b = interfaceC84103o0;
            this.f45038c = interfaceC53449i12;
            this.f45039d = interfaceC1928n0;
            this.f45040e = f14;
            this.f45041f = f15;
            this.f45042g = f16;
            this.f45043h = interfaceC53449i13;
            this.f45044i = f17;
            this.f45045j = f18;
            this.f45046k = i14;
            this.f45047l = f19;
            this.f45048m = f24;
            this.f45049n = analyticsData;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            DestinationBestTimeToGoGraphKt.m36091g0(((Number) this.f45036a.getValue()).floatValue(), ((Number) this.f45036a.getValue()).floatValue(), this.f45037b, this.f45038c, this.f45039d, this.f45040e, this.f45041f, this.f45042g, this.f45043h, this.f45044i, this.f45045j, this.f45046k, this.f45047l, this.f45048m, this.f45049n);
        }
    }

    /* compiled from: DestinationBestTimeToGoGraph.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.besttimetogo.DestinationBestTimeToGoGraphKt$Graph$2$1", m123675f = "DestinationBestTimeToGoGraph.kt", m123676l = {493}, m123677m = "invokeSuspend")
    /* renamed from: com.eg.shareduicomponents.destination.besttimetogo.DestinationBestTimeToGoGraphKt$c */
    public static final class C9146c extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f45050d;

        /* renamed from: e */
        public /* synthetic */ Object f45051e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Float> f45052f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC84103o0 f45053g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Float> f45054h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC1928n0 f45055i;

        /* renamed from: j */
        public final /* synthetic */ float f45056j;

        /* renamed from: k */
        public final /* synthetic */ float f45057k;

        /* renamed from: l */
        public final /* synthetic */ float f45058l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC53449i1<Integer> f45059m;

        /* renamed from: n */
        public final /* synthetic */ float f45060n;

        /* renamed from: o */
        public final /* synthetic */ float f45061o;

        /* renamed from: p */
        public final /* synthetic */ BestTimeToGoMonthlyHistoricalForecast.MonthsForecast f45062p;

        /* renamed from: q */
        public final /* synthetic */ float f45063q;

        /* renamed from: r */
        public final /* synthetic */ float f45064r;

        /* renamed from: s */
        public final /* synthetic */ AnalyticsData f45065s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C9146c(InterfaceC53449i1<Float> interfaceC53449i1, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1<Float> interfaceC53449i12, InterfaceC1928n0 interfaceC1928n0, float f14, float f15, float f16, InterfaceC53449i1<Integer> interfaceC53449i13, float f17, float f18, BestTimeToGoMonthlyHistoricalForecast.MonthsForecast monthsForecast, float f19, float f24, AnalyticsData analyticsData, Continuation<? super C9146c> continuation) {
            super(2, continuation);
            this.f45052f = interfaceC53449i1;
            this.f45053g = interfaceC84103o0;
            this.f45054h = interfaceC53449i12;
            this.f45055i = interfaceC1928n0;
            this.f45056j = f14;
            this.f45057k = f15;
            this.f45058l = f16;
            this.f45059m = interfaceC53449i13;
            this.f45060n = f17;
            this.f45061o = f18;
            this.f45062p = monthsForecast;
            this.f45063q = f19;
            this.f45064r = f24;
            this.f45065s = analyticsData;
        }

        /* renamed from: n */
        public static final Unit m36116n(InterfaceC53449i1 interfaceC53449i1, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1 interfaceC53449i12, InterfaceC1928n0 interfaceC1928n0, float f14, float f15, float f16, InterfaceC53449i1 interfaceC53449i13, float f17, float f18, BestTimeToGoMonthlyHistoricalForecast.MonthsForecast monthsForecast, float f19, float f24, AnalyticsData analyticsData, C21061g c21061g) {
            DestinationBestTimeToGoGraphKt.m36091g0(C21061g.m61896m(c21061g.getPackedValue()), ((Number) interfaceC53449i1.getValue()).floatValue(), interfaceC84103o0, interfaceC53449i12, interfaceC1928n0, f14, f15, f16, interfaceC53449i13, f17, f18, monthsForecast.m66359c().size(), f19, f24, analyticsData);
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C9146c c9146c = new C9146c(this.f45052f, this.f45053g, this.f45054h, this.f45055i, this.f45056j, this.f45057k, this.f45058l, this.f45059m, this.f45060n, this.f45061o, this.f45062p, this.f45063q, this.f45064r, this.f45065s, continuation);
            c9146c.f45051e = obj;
            return c9146c;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f45050d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f45051e;
                final InterfaceC53449i1<Float> interfaceC53449i1 = this.f45052f;
                final InterfaceC84103o0 interfaceC84103o0 = this.f45053g;
                final InterfaceC53449i1<Float> interfaceC53449i12 = this.f45054h;
                final InterfaceC1928n0 interfaceC1928n0 = this.f45055i;
                final float f14 = this.f45056j;
                final float f15 = this.f45057k;
                final float f16 = this.f45058l;
                final InterfaceC53449i1<Integer> interfaceC53449i13 = this.f45059m;
                final float f17 = this.f45060n;
                final float f18 = this.f45061o;
                final BestTimeToGoMonthlyHistoricalForecast.MonthsForecast monthsForecast = this.f45062p;
                final float f19 = this.f45063q;
                final float f24 = this.f45064r;
                final AnalyticsData analyticsData = this.f45065s;
                Function1 function1 = new Function1() { // from class: com.eg.shareduicomponents.destination.besttimetogo.w0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return DestinationBestTimeToGoGraphKt.C9146c.m36116n(interfaceC53449i1, interfaceC84103o0, interfaceC53449i12, interfaceC1928n0, f14, f15, f16, interfaceC53449i13, f17, f18, monthsForecast, f19, f24, analyticsData, (C21061g) obj2);
                    }
                };
                this.f45050d = 1;
                if (C1934q0.m7069j(interfaceC45853e0, null, null, null, function1, this, 7, null) == objM68194g) {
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
        public final Object invoke(InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
            return ((C9146c) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DestinationBestTimeToGoGraph.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.eg.shareduicomponents.destination.besttimetogo.DestinationBestTimeToGoGraphKt$d */
    public static final class C9147d implements Function3<Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<BestTimeToGoMonthlyHistoricalForecast.MonthsTab> f45066d;

        /* renamed from: e */
        public final /* synthetic */ C9180j1 f45067e;

        /* renamed from: f */
        public final /* synthetic */ int f45068f;

        /* renamed from: g */
        public final /* synthetic */ boolean f45069g;

        public C9147d(List<BestTimeToGoMonthlyHistoricalForecast.MonthsTab> list, C9180j1 c9180j1, int i14, boolean z14) {
            this.f45066d = list;
            this.f45067e = c9180j1;
            this.f45068f = i14;
            this.f45069g = z14;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m36118h(InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241666u0(clearAndSetSemantics, "BestTimeToGoGraphSelectedMonthInfo");
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m36119g(int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
            int i16;
            long jM47250Tl;
            long jM47544f;
            BestTimeToGoMonthForecastTab.Graphic graphic;
            DestinationRecommendationIcon destinationRecommendationIcon;
            if ((i15 & 6) == 0) {
                i16 = i15 | (interfaceC3048a.mo12283y(i14) ? 4 : 2);
            } else {
                i16 = i15;
            }
            if ((i16 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(425572679, i16, -1, "com.eg.shareduicomponents.destination.besttimetogo.SelectedMonthInfo.<anonymous> (DestinationBestTimeToGoGraph.kt:579)");
            }
            BestTimeToGoMonthForecastTab bestTimeToGoMonthForecastTab = this.f45066d.get(i14).getBestTimeToGoMonthForecastTab();
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(-189186258);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.eg.shareduicomponents.destination.besttimetogo.x0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DestinationBestTimeToGoGraphKt.C9147d.m36118h((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(companion, (Function1) objMo12199O);
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM241495c, c18518c.m48144E5(interfaceC3048a, i17), 0.0f, 0.0f, 0.0f, 14, null);
            boolean z14 = this.f45069g;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7352o);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion2.m12806i(), interfaceC3048a, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, companion);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C18400a1.m45686b(bestTimeToGoMonthForecastTab.getMonthName(), AbstractC52077e.h.f208223b, null, null, true, null, null, 0, interfaceC3048a, (AbstractC52077e.h.f208232k << 3) | 24576, 236);
            BestTimeToGoMonthForecastTab.Badge badge = (BestTimeToGoMonthForecastTab.Badge) CollectionsKt.firstOrNull(bestTimeToGoMonthForecastTab.m66011b());
            String text = badge != null ? badge.getText() : null;
            String token = (badge == null || (graphic = badge.getGraphic()) == null || (destinationRecommendationIcon = graphic.getDestinationRecommendationIcon()) == null) ? null : destinationRecommendationIcon.getToken();
            interfaceC3048a.mo12271u(-1733443523);
            Integer numValueOf = token != null ? Integer.valueOf(C68036l.m213517a((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), token)) : null;
            interfaceC3048a.mo12262r();
            C2049t1.m7612a(C2043r1.m7557A(companion, c18518c.m48120B5(interfaceC3048a, i17)), interfaceC3048a, 0);
            if (z14) {
                interfaceC3048a.mo12271u(-1733429118);
                jM47250Tl = C18516a.f60310a.m47433am(interfaceC3048a, C18516a.f60311b);
            } else {
                interfaceC3048a.mo12271u(-1733428191);
                jM47250Tl = C18516a.f60310a.m47250Tl(interfaceC3048a, C18516a.f60311b);
            }
            interfaceC3048a.mo12262r();
            if (z14) {
                interfaceC3048a.mo12271u(-1733425695);
                jM47544f = C18516a.f60310a.m47198Rl(interfaceC3048a, C18516a.f60311b);
            } else {
                interfaceC3048a.mo12271u(-1733424801);
                jM47544f = C18516a.f60310a.m47544f(interfaceC3048a, C18516a.f60311b);
            }
            interfaceC3048a.mo12262r();
            C45657t.m143865f(text, numValueOf, jM47250Tl, jM47544f, interfaceC3048a, 0, 0);
            interfaceC3048a.mo12244l();
            String description = bestTimeToGoMonthForecastTab.getDescription();
            interfaceC3048a.mo12271u(739507443);
            if (description != null) {
                C18400a1.m45686b(description, AbstractC52077e.p.f208300b, C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, c18518c.m48120B5(interfaceC3048a, i17), 0.0f, 0.0f, 13, null), "BestTimeToGoGraphSelectedMonthInfoDescription"), null, true, null, null, 0, interfaceC3048a, (AbstractC52077e.p.f208309k << 3) | 24576, 232);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            this.f45067e.m36157e(this.f45068f);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, InterfaceC3048a interfaceC3048a, Integer num2) throws Resources.NotFoundException {
            m36119g(num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DestinationBestTimeToGoGraph.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.destination.besttimetogo.DestinationBestTimeToGoGraphKt$e */
    public /* synthetic */ class C9148e {

        /* renamed from: a */
        public static final /* synthetic */ int[] f45070a;

        static {
            int[] iArr = new int[EnumC9183k1.values().length];
            try {
                iArr[EnumC9183k1.f45168d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC9183k1.f45169e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC9183k1.f45170f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f45070a = iArr;
        }
    }

    /* compiled from: DestinationBestTimeToGoGraph.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.besttimetogo.DestinationBestTimeToGoGraphKt$scroll$1", m123675f = "DestinationBestTimeToGoGraph.kt", m123676l = {903}, m123677m = "invokeSuspend")
    /* renamed from: com.eg.shareduicomponents.destination.besttimetogo.DestinationBestTimeToGoGraphKt$f */
    public static final class C9149f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f45071d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC1928n0 f45072e;

        /* renamed from: f */
        public final /* synthetic */ float f45073f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C9149f(InterfaceC1928n0 interfaceC1928n0, float f14, Continuation<? super C9149f> continuation) {
            super(2, continuation);
            this.f45072e = interfaceC1928n0;
            this.f45073f = f14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C9149f(this.f45072e, this.f45073f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f45071d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC1928n0 interfaceC1928n0 = this.f45072e;
                float f14 = (-this.f45073f) * (1 / DestinationBestTimeToGoGraphKt.f45029h);
                C76969y1 c76969y1M240974n = C76914j.m240974n(600, 0, C76927m0.m241042d(), 2, null);
                this.f45071d = 1;
                if (C1914g0.m6874a(interfaceC1928n0, f14, c76969y1M240974n, this) == objM68194g) {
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
            return ((C9149f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DestinationBestTimeToGoGraph.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.eg.shareduicomponents.destination.besttimetogo.DestinationBestTimeToGoGraphKt$g */
    public static final class C9150g implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ boolean f45074d;

        public C9150g(boolean z14) {
            this.f45074d = z14;
        }

        /* renamed from: g */
        private static final float m36120g(InterfaceC53426d3<Float> interfaceC53426d3) {
            return interfaceC53426d3.getValue().floatValue();
        }

        /* renamed from: a */
        public final Modifier m36121a(Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(-2126061415);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2126061415, i14, -1, "com.eg.shareduicomponents.destination.besttimetogo.tabSelectionAnimation.<anonymous> (DestinationBestTimeToGoGraph.kt:1043)");
            }
            Modifier modifierM12816a = C3073a.m12816a(composed, m36120g(C76886c.m240890d(this.f45074d ? 1.0f : 0.0f, C76914j.m240974n(600, 0, C76927m0.m241043e(), 2, null), 0.0f, null, null, interfaceC3048a, 0, 28)));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM12816a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m36121a(modifier, interfaceC3048a, num.intValue());
        }
    }

    static {
        float f14 = 24;
        f45024c = C42759h.m134762p(f14);
        f45025d = C42759h.m134762p(f14);
    }

    /* renamed from: A */
    public static final Unit m36052A(float f14, float f15, BestTimeToGoMonthlyHistoricalForecast.MonthsForecast monthsForecast, InterfaceC53449i1 interfaceC53449i1, long j14, float f16, float f17, InterfaceC53449i1 interfaceC53449i12, float f18, float f19, float f24, long j15, long j16, Paint paint, Paint paint2, float f25, float f26, InterfaceC53449i1 interfaceC53449i13, float f27, Map map, float f28, InterfaceC26244f interfaceC26244f) {
        float fFloatValue;
        InterfaceC26244f Canvas = interfaceC26244f;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        int i14 = 2;
        float f29 = f14 - (2 * f15);
        int overallMaxTemperature = monthsForecast.getOverallMaxTemperature() - monthsForecast.getOverallMinTemperature();
        ArrayList arrayList = new ArrayList();
        int i15 = 0;
        for (Object obj : monthsForecast.m66359c()) {
            int i16 = i15 + 1;
            if (i15 < 0) {
                C41063f.m123537x();
            }
            BestTimeToGoMonthlyHistoricalForecast.MonthsTab monthsTab = (BestTimeToGoMonthlyHistoricalForecast.MonthsTab) obj;
            int max = monthsTab.getBestTimeToGoMonthForecastTab().getTemperature().getMax();
            int min = monthsTab.getBestTimeToGoMonthForecastTab().getTemperature().getMin();
            float f34 = f29 / overallMaxTemperature;
            int overallMinTemperature = overallMaxTemperature - (max - monthsForecast.getOverallMinTemperature());
            int i17 = C9148e.f45070a[f45028g.ordinal()];
            if (i17 == 1) {
                fFloatValue = f16 + (i15 * f17);
            } else {
                if (i17 != i14 && i17 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                fFloatValue = (f16 + (i15 * f17)) - ((Number) interfaceC53449i12.getValue()).floatValue();
            }
            float fMax = Float.max((max - min) * f34, f18);
            ArrayList arrayList2 = arrayList;
            arrayList2.add(m36072U(Canvas, C21062h.m61909a(fFloatValue, Float.min((overallMinTemperature * f34) + f15, f14 - (((fMax + f25) + f28) + f26))), f19, f24, fMax, j15, j16, paint, paint2, monthsTab.getBestTimeToGoMonthForecastTab().getTemperature().getMinTempText(), monthsTab.getBestTimeToGoMonthForecastTab().getTemperature().getMaxTempText(), f25, f26, ((Number) interfaceC53449i13.getValue()).intValue() == i15, f27, (Bitmap) map.get(monthsTab.getBestTimeToGoMonthForecastTab().getTemperature().getWeatherIcon().getDestinationRecommendationIcon().getToken())));
            Canvas = interfaceC26244f;
            arrayList = arrayList2;
            i15 = i16;
            overallMaxTemperature = overallMaxTemperature;
            i14 = 2;
        }
        m36070S(interfaceC26244f, ((Number) interfaceC53449i1.getValue()).floatValue(), 0.0f, f14, arrayList, j14);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m36053B(float f14, InterfaceC1928n0 interfaceC1928n0, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC84103o0 interfaceC84103o0, float f15, float f16, float f17, InterfaceC53449i1 interfaceC53449i13, float f18, float f19, BestTimeToGoMonthlyHistoricalForecast.MonthsForecast monthsForecast, float f24, float f25, AnalyticsData analyticsData, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m36111y(f14, interfaceC1928n0, interfaceC53449i1, interfaceC53449i12, interfaceC84103o0, f15, f16, f17, interfaceC53449i13, f18, f19, monthsForecast, f24, f25, analyticsData, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m36054C(final List<BestTimeToGoMonthlyHistoricalForecast.MonthsTab> list, final int i14, final C9180j1 c9180j1, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-256636095);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(c9180j1) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-256636095, i16, -1, "com.eg.shareduicomponents.destination.besttimetogo.SelectedMonthInfo (DestinationBestTimeToGoGraph.kt:576)");
            }
            C1829o.m6473a(Integer.valueOf(i14), null, null, null, C76975c.m241308e(425572679, true, new C9147d(list, c9180j1, i14, C2654u.m10476a(interfaceC3048aMo12172C, 0)), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i16 >> 3) & 14) | 24576, 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.destination.besttimetogo.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DestinationBestTimeToGoGraphKt.m36055D(list, i14, c9180j1, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m36055D(List list, int i14, C9180j1 c9180j1, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m36054C(list, i14, c9180j1, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:181:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0727  */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m36056E(final java.util.List<p183dn.BestTimeToGoMonthlyHistoricalForecast.MonthsTab> r64, final kotlin.InterfaceC53449i1<java.lang.Float> r65, final androidx.compose.foundation.gestures.InterfaceC1928n0 r66, final float r67, final kotlin.InterfaceC53449i1<java.lang.Float> r68, final float r69, final float r70, final float r71, final kotlin.InterfaceC53449i1<java.lang.Integer> r72, final float r73, final float r74, final float r75, final float r76, final xv3.InterfaceC84103o0 r77, final ly1.ExternalDestinationAnalyticsData r78, androidx.compose.runtime.InterfaceC3048a r79, final int r80, final int r81) {
        /*
            Method dump skipped, instructions count: 1888
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.destination.besttimetogo.DestinationBestTimeToGoGraphKt.m36056E(java.util.List, n0.i1, androidx.compose.foundation.gestures.n0, float, n0.i1, float, float, float, n0.i1, float, float, float, float, xv3.o0, ly1.f0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: F */
    public static final Unit m36057F(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m36058G(BestTimeToGoMonthlyHistoricalForecast.MonthsTab monthsTab, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, String.valueOf(monthsTab.getBestTimeToGoMonthForecastTab().getTemperature().getAccessibility()));
        C77035t.m241666u0(clearAndSetSemantics, "BestTimeToGoGraphTab");
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m36059H(List list, int i14, InterfaceC74590v interfaceC74590v, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, InterfaceC53449i1 interfaceC53449i1, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1 interfaceC53449i12, InterfaceC1928n0 interfaceC1928n0, float f14, float f15, float f16, InterfaceC53449i1 interfaceC53449i13, float f17, float f18, float f19, float f24) {
        C45622e0.m143640A1(interfaceC74590v, ((BestTimeToGoMonthlyHistoricalForecast.MonthsTab) list.get(i14)).getBestTimeToGoMonthForecastTab().getClick().getDestinationRecommendationAnalytics(), externalDestinationAnalyticsData);
        m36093h0(i14, ((Number) interfaceC53449i1.getValue()).floatValue(), interfaceC84103o0, interfaceC53449i12, interfaceC1928n0, f14, f15, f16, interfaceC53449i13, f17, f18, f19, f24);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m36060I(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m36061J(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m36062K(final InterfaceC53449i1 interfaceC53449i1, final float f14, final InterfaceC53449i1 interfaceC53449i12, final int i14, final List list, final InterfaceC53449i1 interfaceC53449i13, final InterfaceC84103o0 interfaceC84103o0, final InterfaceC1928n0 interfaceC1928n0, final float f15, final float f16, final float f17, final float f18, final float f19, final float f24, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241642i0(semantics, new ScrollAxisRange(new Function0() { // from class: com.eg.shareduicomponents.destination.besttimetogo.k0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(DestinationBestTimeToGoGraphKt.m36063L(interfaceC53449i1));
            }
        }, new Function0() { // from class: com.eg.shareduicomponents.destination.besttimetogo.l0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(DestinationBestTimeToGoGraphKt.m36064M(f14));
            }
        }, false));
        C77035t.m241620V(semantics, null, new Function2() { // from class: com.eg.shareduicomponents.destination.besttimetogo.m0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(DestinationBestTimeToGoGraphKt.m36065N(interfaceC53449i12, i14, list, interfaceC53449i13, interfaceC84103o0, interfaceC53449i1, interfaceC1928n0, f15, f14, f16, f17, f18, f19, f24, ((Float) obj).floatValue(), ((Float) obj2).floatValue()));
            }
        }, 1, null);
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final float m36063L(InterfaceC53449i1 interfaceC53449i1) {
        return ((Number) interfaceC53449i1.getValue()).floatValue();
    }

    /* renamed from: N */
    public static final boolean m36065N(InterfaceC53449i1 interfaceC53449i1, int i14, List list, InterfaceC53449i1 interfaceC53449i12, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1 interfaceC53449i13, InterfaceC1928n0 interfaceC1928n0, float f14, float f15, float f16, float f17, float f18, float f19, float f24, float f25, float f26) {
        int iMin = f25 > 0.0f ? Math.min((((Number) interfaceC53449i1.getValue()).intValue() + i14) - 1, list.size() - 1) : f25 < 0.0f ? Math.max((((Number) interfaceC53449i1.getValue()).intValue() - i14) + 1, 0) : ((Number) interfaceC53449i1.getValue()).intValue();
        if (((Number) interfaceC53449i1.getValue()).intValue() == iMin) {
            return false;
        }
        m36093h0(iMin, ((Number) interfaceC53449i12.getValue()).floatValue(), interfaceC84103o0, interfaceC53449i13, interfaceC1928n0, f14, f15, f16, interfaceC53449i1, f17, f18, f19, f24);
        return true;
    }

    /* renamed from: O */
    public static final Unit m36066O(List list, InterfaceC53449i1 interfaceC53449i1, InterfaceC1928n0 interfaceC1928n0, float f14, InterfaceC53449i1 interfaceC53449i12, float f15, float f16, float f17, InterfaceC53449i1 interfaceC53449i13, float f18, float f19, float f24, float f25, InterfaceC84103o0 interfaceC84103o0, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m36056E(list, interfaceC53449i1, interfaceC1928n0, f14, interfaceC53449i12, f15, f16, f17, interfaceC53449i13, f18, f19, f24, f25, interfaceC84103o0, externalDestinationAnalyticsData, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15));
        return Unit.f159932a;
    }

    @NoTestCoverageGenerated
    /* renamed from: S */
    public static final void m36070S(InterfaceC26244f interfaceC26244f, float f14, float f15, float f16, List<Rect> list, long j14) {
        int i14 = (int) f14;
        int i15 = -1;
        int i16 = 0;
        for (Object obj : list) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                C41063f.m123537x();
            }
            Rect rect = (Rect) obj;
            int i18 = rect.left;
            if (i14 <= rect.right && i18 <= i14) {
                i15 = i16;
            }
            i16 = i17;
        }
        if (i15 < 0) {
            m36071T(interfaceC26244f, j14, f14, f15, f16);
            return;
        }
        Rect rect2 = list.get(i15);
        float f17 = rect2.left;
        float f18 = rect2.top;
        float f19 = rect2.right;
        float f24 = rect2.bottom;
        int iM13368a = C3182i0.INSTANCE.m13368a();
        InterfaceC26242d drawContext = interfaceC26244f.getDrawContext();
        long jMo77859d = drawContext.mo77859d();
        drawContext.mo77857b().mo13211v();
        try {
            drawContext.getTransform().mo77867a(f17, f18, f19, f24, iM13368a);
            m36071T(interfaceC26244f, j14, f14, f15, f16);
        } finally {
            drawContext.mo77857b().mo13207n();
            drawContext.mo77860e(jMo77859d);
        }
    }

    @NoTestCoverageGenerated
    /* renamed from: T */
    public static final void m36071T(InterfaceC26244f interfaceC26244f, long j14, float f14, float f15, float f16) {
        InterfaceC26244f.m77890q0(interfaceC26244f, j14, C21062h.m61909a(f14, f15), C21062h.m61909a(f14, f16), 4.0f, 0, null, 0.0f, null, 0, 496, null);
    }

    @NoTestCoverageGenerated
    /* renamed from: U */
    public static final Rect m36072U(InterfaceC26244f interfaceC26244f, long j14, float f14, float f15, float f16, long j15, long j16, Paint paint, Paint paint2, String str, String str2, float f17, float f18, boolean z14, float f19, Bitmap bitmap) {
        String str3 = " " + str;
        Rect rect = new Rect();
        paint.getTextBounds(str3, 0, str3.length(), rect);
        float fHeight = rect.height();
        float fWidth = rect.width();
        String str4 = " " + str2;
        Rect rect2 = new Rect();
        paint.getTextBounds(str4, 0, str4.length(), rect2);
        float fHeight2 = rect2.height();
        float fWidth2 = rect2.width();
        InterfaceC26244f.m77881P(interfaceC26244f, z14 ? j16 : j15, j14, C21068n.m61976a(f15, f16), C21056b.m61868a(f14, f14), null, 0.0f, null, 0, 240, null);
        float f24 = 2;
        float fM61896m = C21061g.m61896m(j14) + (f15 / f24);
        float fM61897n = C21061g.m61897n(j14) - f17;
        float fM61897n2 = C21061g.m61897n(j14) + f16 + fHeight + f17;
        float fM61896m2 = C21061g.m61896m(j14) + ((f15 - f19) / f24);
        float fM61897n3 = C21061g.m61897n(j14) + ((f16 - f19) / f24);
        Rect rect3 = new Rect((int) fM61896m2, (int) fM61897n3, (int) (fM61896m2 + f19), (int) (fM61897n3 + f19));
        Canvas canvasM13233d = C3157c.m13233d(interfaceC26244f.getDrawContext().mo77857b());
        canvasM13233d.drawText(str4, fM61896m, fM61897n, paint);
        canvasM13233d.drawText(str3, fM61896m, fM61897n2, paint);
        if (bitmap != null) {
            canvasM13233d.drawBitmap(bitmap, (Rect) null, rect3, paint2);
        }
        float fM61896m3 = C21061g.m61896m(j14);
        float fMax = Math.max(fWidth2, Math.max(fWidth, f15)) + fM61896m3;
        float fM61897n4 = ((C21061g.m61897n(j14) - fHeight2) - f17) - f18;
        return new Rect((int) fM61896m3, (int) fM61897n4, (int) fMax, (int) (((f17 + f18) * f24) + fM61897n4 + fHeight2 + f16 + fHeight));
    }

    /* renamed from: V */
    public static final void m36073V(float f14, float f15) {
        Pair pairM122991a = C42759h.m134761m(f14, C42759h.m134762p(1.1f * f15)) < 0 ? TuplesKt.m122991a(EnumC9183k1.f45168d, Float.valueOf(0.8f)) : C42759h.m134761m(f14, C42759h.m134762p(f15 * 1.35f)) < 0 ? TuplesKt.m122991a(EnumC9183k1.f45169e, Float.valueOf(0.2f)) : TuplesKt.m122991a(EnumC9183k1.f45170f, Float.valueOf(0.3f));
        EnumC9183k1 enumC9183k1 = (EnumC9183k1) pairM122991a.m122967a();
        float fFloatValue = ((Number) pairM122991a.m122968b()).floatValue();
        f45028g = enumC9183k1;
        f45029h = fFloatValue;
    }

    /* renamed from: W */
    public static final float m36074W(int i14, float f14) {
        return C42759h.m134762p(C42759h.m134762p(f14 + f45024c) * i14);
    }

    /* renamed from: X */
    public static final int m36075X(float f14, float f15, float f16, float f17, float f18, int i14) {
        float f19;
        for (int i15 = 0; i15 < i14; i15++) {
            int i16 = C9148e.f45070a[f45028g.ordinal()];
            if (i16 == 1) {
                f19 = (i15 * f17) + f14;
            } else {
                if (i16 != 2 && i16 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                f19 = ((i15 * f17) + f14) - f16;
            }
            float f24 = (f17 - f18) / 2.0f;
            if (f15 > f19 - f24 && f15 < f19 + f18 + f24) {
                return i15;
            }
        }
        return 0;
    }

    /* renamed from: Y */
    public static final Map<String, Bitmap> m36076Y(List<BestTimeToGoMonthlyHistoricalForecast.MonthsTab> list, Context context) {
        Bitmap bitmapM62348b;
        List<BestTimeToGoMonthlyHistoricalForecast.MonthsTab> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            String token = ((BestTimeToGoMonthlyHistoricalForecast.MonthsTab) it.next()).getBestTimeToGoMonthForecastTab().getTemperature().getWeatherIcon().getDestinationRecommendationIcon().getToken();
            Drawable drawableM92802b = C31123a.m92802b(context, C68036l.m213517a(context, token));
            arrayList.add((drawableM92802b == null || (bitmapM62348b = C21210b.m62348b(drawableM92802b, 0, 0, null, 7, null)) == null) ? null : TuplesKt.m122991a(token, bitmapM62348b));
        }
        return C41077t.m123602v(CollectionsKt.m123355s0(arrayList));
    }

    /* renamed from: Z */
    public static final Function1<Float, Float> m36077Z(final InterfaceC53449i1<Float> interfaceC53449i1, final InterfaceC53449i1<Boolean> interfaceC53449i12, final float f14, float f15, float f16, final AnalyticsData analyticsData) {
        int i14 = C9148e.f45070a[f45028g.ordinal()];
        if (i14 != 1) {
            if (i14 != 2 && i14 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            f14 = f15 - f16;
        }
        return new Function1() { // from class: com.eg.shareduicomponents.destination.besttimetogo.j0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Float.valueOf(DestinationBestTimeToGoGraphKt.m36079a0(interfaceC53449i1, f14, interfaceC53449i12, analyticsData, ((Float) obj).floatValue()));
            }
        };
    }

    /* renamed from: a0 */
    public static final float m36079a0(InterfaceC53449i1<Float> interfaceC53449i1, float f14, InterfaceC53449i1<Boolean> interfaceC53449i12, AnalyticsData analyticsData, float f15) {
        boolean z14 = false;
        float f16 = 0.0f;
        boolean z15 = interfaceC53449i1.getValue().floatValue() == f14 && f15 <= 0.0f;
        if (interfaceC53449i1.getValue().floatValue() == 0.0f && f15 >= 0.0f) {
            z14 = true;
        }
        if (!z15 && !z14) {
            float fFloatValue = interfaceC53449i1.getValue().floatValue() - (f45029h * f15);
            if (fFloatValue <= f14) {
                f14 = fFloatValue;
            } else if (!interfaceC53449i12.getValue().booleanValue()) {
                interfaceC53449i12.setValue(Boolean.TRUE);
                C45622e0.m143640A1(analyticsData.getTracking(), (DestinationRecommendationAnalytics) CollectionsKt.m123304G0(analyticsData.m36122a()), analyticsData.getExternalAnalyticsData());
            }
            if (f14 > 0.0f) {
                f16 = f14;
            } else if (!interfaceC53449i12.getValue().booleanValue()) {
                interfaceC53449i12.setValue(Boolean.TRUE);
                C45622e0.m143640A1(analyticsData.getTracking(), (DestinationRecommendationAnalytics) CollectionsKt.m123361v0(analyticsData.m36122a()), analyticsData.getExternalAnalyticsData());
            }
            interfaceC53449i1.setValue(Float.valueOf(f16));
        }
        return f15;
    }

    /* renamed from: b0 */
    public static final float m36081b0(Paint paint) {
        paint.getTextBounds("0123456789°", 0, 11, new Rect());
        return r0.height();
    }

    /* renamed from: c0 */
    public static final Paint m36083c0(InterfaceC42755d interfaceC42755d, InterfaceC3048a interfaceC3048a, int i14) {
        long jM47198Rl;
        interfaceC3048a.mo12271u(2063101539);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2063101539, i14, -1, "com.eg.shareduicomponents.destination.besttimetogo.getTextPaint (DestinationBestTimeToGoGraph.kt:910)");
        }
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setTextAlign(Paint.Align.CENTER);
        interfaceC3048a.mo12271u(-1315974329);
        float fFloatValue = Float.valueOf(interfaceC42755d.mo6758X0(C18519d.f60319a.m48523e(interfaceC3048a, C18519d.f60320b))).floatValue();
        interfaceC3048a.mo12262r();
        paint.setTextSize(fFloatValue);
        paint.setTypeface(C5939h.m26625g((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), C18515R.font.regular));
        if (C2654u.m10476a(interfaceC3048a, 0)) {
            interfaceC3048a.mo12271u(760276604);
            jM47198Rl = C18516a.f60310a.m47433am(interfaceC3048a, C18516a.f60311b);
        } else {
            interfaceC3048a.mo12271u(760277788);
            jM47198Rl = C18516a.f60310a.m47198Rl(interfaceC3048a, C18516a.f60311b);
        }
        int iM279789toArgb8_81llA = ColorKt.m279789toArgb8_81llA(jM47198Rl);
        interfaceC3048a.mo12262r();
        paint.setColor(iM279789toArgb8_81llA);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return paint;
    }

    /* renamed from: d0 */
    public static final Pair<C42759h, C42759h> m36085d0(float f14, int i14) {
        int i15 = i14 - 1;
        int i16 = C9148e.f45070a[f45028g.ordinal()];
        if (i16 == 1) {
            float f15 = f45024c;
            return TuplesKt.m122991a(C42759h.m134760k(C42759h.m134762p(C42759h.m134762p(C42759h.m134762p(C42759h.m134762p(f14 - C42759h.m134762p(i15 * f15)) - f15) / ((i15 * 2) + 2)) * 2)), C42759h.m134760k(f14));
        }
        if (i16 != 2) {
            if (i16 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            float fM36087e0 = m36087e0(f14, C42759h.m134762p(f45027f / 2));
            return TuplesKt.m122991a(C42759h.m134760k(fM36087e0), C42759h.m134760k(m36074W(i14, fM36087e0)));
        }
        float fM134762p = C42759h.m134762p(1.35f * f14);
        float f16 = f45024c;
        float fM36087e02 = m36087e0(f14, C42759h.m134762p(C42759h.m134762p(C42759h.m134762p(fM134762p - C42759h.m134762p(i15 * f16)) - f16) / ((i15 * 2) + 2)));
        return TuplesKt.m122991a(C42759h.m134760k(fM36087e02), C42759h.m134760k(m36074W(i14, fM36087e02)));
    }

    /* renamed from: e0 */
    public static final float m36087e0(float f14, float f15) {
        float fM134762p = C42759h.m134762p(f14 - f15);
        float f16 = f45024c;
        float f17 = 2;
        float f18 = f15 * f17;
        float fM134762p2 = (int) (fM134762p / C42759h.m134762p(C42759h.m134762p(f18) + f16));
        float fM134762p3 = C42759h.m134762p(f14 - C42759h.m134762p(C42759h.m134762p(C42759h.m134762p(C42759h.m134762p(f18) + f16) * fM134762p2) + f15));
        float f19 = 3;
        if (C42759h.m134761m(fM134762p3, C42759h.m134762p(f16 / f19)) < 0) {
            return C42759h.m134762p(C42759h.m134762p(f18) - C42759h.m134762p(C42759h.m134762p(C42759h.m134762p(f16 / f19) - fM134762p3) / fM134762p2));
        }
        if (C42759h.m134761m(fM134762p3, C42759h.m134762p(C42759h.m134762p(f16 * f17) / f19)) > 0 && C42759h.m134761m(fM134762p3, C42759h.m134762p(f16 + f15)) < 0) {
            return C42759h.m134762p(C42759h.m134762p(f18) + C42759h.m134762p(C42759h.m134762p(fM134762p3 - C42759h.m134762p(C42759h.m134762p(f16 * f17) / f19)) / fM134762p2));
        }
        if (C42759h.m134761m(fM134762p3, C42759h.m134762p(f15 + f16)) < 0) {
            return C42759h.m134762p(f18);
        }
        return C42759h.m134762p(C42759h.m134762p(f18) - C42759h.m134762p(C42759h.m134762p(C42759h.m134762p(C42759h.m134762p(f18) - C42759h.m134762p(fM134762p3 - f16)) + C42759h.m134762p(C42759h.m134762p(f16 * 1) / f19)) / (r0 + 1)));
    }

    /* renamed from: f0 */
    public static final void m36089f0(float f14, InterfaceC84103o0 interfaceC84103o0, InterfaceC1928n0 interfaceC1928n0) {
        C84086k.m264625d(interfaceC84103o0, null, null, new C9149f(interfaceC1928n0, f14, null), 3, null);
    }

    /* renamed from: g0 */
    public static final void m36091g0(float f14, float f15, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1<Float> interfaceC53449i1, InterfaceC1928n0 interfaceC1928n0, float f16, float f17, float f18, InterfaceC53449i1<Integer> interfaceC53449i12, float f19, float f24, int i14, float f25, float f26, AnalyticsData analyticsData) {
        float fFloatValue;
        int iM36075X = m36075X(f18, f14, interfaceC53449i1.getValue().floatValue(), f24, f19, i14);
        if (iM36075X != interfaceC53449i12.getValue().intValue()) {
            interfaceC53449i12.setValue(Integer.valueOf(iM36075X));
        }
        int i15 = C9148e.f45070a[f45028g.ordinal()];
        if (i15 == 1) {
            if (f14 != f15) {
                f14 = f15;
            }
            fFloatValue = f18 + (interfaceC53449i12.getValue().floatValue() * f24) + (f19 / 2);
        } else {
            if (i15 != 2 && i15 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            fFloatValue = (((f18 + (interfaceC53449i12.getValue().floatValue() * f24)) + (f19 / 2)) - f25) / ((f26 / (f17 - f16)) + 1);
            f14 = interfaceC53449i1.getValue().floatValue();
        }
        float f27 = fFloatValue - f14;
        if (Math.abs(f27) < 1.0f) {
            return;
        }
        C45622e0.m143640A1(analyticsData.getTracking(), analyticsData.m36122a().get(iM36075X), analyticsData.getExternalAnalyticsData());
        m36089f0(f27, interfaceC84103o0, interfaceC1928n0);
    }

    /* renamed from: h0 */
    public static final void m36093h0(int i14, float f14, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1<Float> interfaceC53449i1, InterfaceC1928n0 interfaceC1928n0, float f15, float f16, float f17, InterfaceC53449i1<Integer> interfaceC53449i12, float f18, float f19, float f24, float f25) {
        float fFloatValue;
        if (i14 != interfaceC53449i12.getValue().intValue()) {
            interfaceC53449i12.setValue(Integer.valueOf(i14));
        }
        int i15 = C9148e.f45070a[f45028g.ordinal()];
        if (i15 == 1) {
            fFloatValue = ((f17 + (interfaceC53449i12.getValue().floatValue() * f19)) + (f18 / 2)) - f14;
        } else {
            if (i15 != 2 && i15 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            fFloatValue = ((((f17 + (interfaceC53449i12.getValue().floatValue() * f19)) + (f18 / 2)) - f24) / ((f25 / (f16 - f15)) + 1)) - interfaceC53449i1.getValue().floatValue();
        }
        if (Math.abs(fFloatValue) < 1.0f) {
            return;
        }
        m36089f0(fFloatValue, interfaceC84103o0, interfaceC1928n0);
    }

    /* renamed from: i0 */
    public static final Modifier m36095i0(Modifier modifier, boolean z14) {
        return C3093f.m12880c(modifier, null, new C9150g(z14), 1, null);
    }

    /* renamed from: t */
    public static final void m36106t(@NotNull final String description, @NotNull final BestTimeToGoMonthlyHistoricalForecast.MonthsForecast forecast, final ExternalDestinationAnalyticsData externalDestinationAnalyticsData, @NotNull final C9180j1 destinationBestTimeToGoViewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        float f14;
        InterfaceC53449i1 interfaceC53449i1;
        int i16;
        float fFloatValue;
        InterfaceC53449i1 interfaceC53449i12;
        final float f15;
        final float f16;
        final float f17;
        final float f18;
        final float f19;
        InterfaceC84103o0 interfaceC84103o0;
        final InterfaceC53449i1 interfaceC53449i13;
        InterfaceC1928n0 interfaceC1928n0;
        float f24;
        final float f25;
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(forecast, "forecast");
        Intrinsics.checkNotNullParameter(destinationBestTimeToGoViewModel, "destinationBestTimeToGoViewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1240422983);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(description) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(forecast) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(externalDestinationAnalyticsData) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(destinationBestTimeToGoViewModel) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1240422983, i15, -1, "com.eg.shareduicomponents.destination.besttimetogo.DestinationBestTimeToGoGraph (DestinationBestTimeToGoGraph.kt:137)");
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g());
            Configuration configuration = (Configuration) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14819f());
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            List<BestTimeToGoMonthlyHistoricalForecast.MonthsTab> listM66359c = forecast.m66359c();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM66359c, 10));
            Iterator<T> it = listM66359c.iterator();
            while (it.hasNext()) {
                arrayList.add(((BestTimeToGoMonthlyHistoricalForecast.MonthsTab) it.next()).getBestTimeToGoMonthForecastTab().getTemperature().getInteraction().getDestinationRecommendationAnalytics());
            }
            AnalyticsData analyticsData = new AnalyticsData(tracking, arrayList, externalDestinationAnalyticsData);
            float fM134762p = C42759h.m134762p(configuration.screenWidthDp);
            float fMo6765w1 = interfaceC42755d.mo6765w1(fM134762p);
            float f26 = f45024c;
            float fMo6765w12 = interfaceC42755d.mo6765w1(f26);
            final int size = forecast.m66359c().size();
            m36073V(m36074W(size, f45027f), fM134762p);
            Pair<C42759h, C42759h> pairM36085d0 = m36085d0(fM134762p, size);
            float fM134769v = pairM36085d0.m122970e().m134769v();
            float fM134769v2 = pairM36085d0.m122971f().m134769v();
            float fM134762p2 = C42759h.m134762p(f26 + fM134769v);
            float f27 = 2;
            float fMo6765w13 = interfaceC42755d.mo6765w1(C42759h.m134762p(fM134769v / f27));
            float fMo6765w14 = interfaceC42755d.mo6765w1(fM134762p2);
            float fMo6765w15 = interfaceC42755d.mo6765w1(fM134769v2);
            EnumC9183k1 enumC9183k1 = f45028g;
            int[] iArr = C9148e.f45070a;
            int i17 = iArr[enumC9183k1.ordinal()];
            if (i17 == 1) {
                f14 = fMo6765w15 - (fMo6765w13 * f27);
            } else {
                if (i17 != 2 && i17 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                f14 = fMo6765w1 - (fMo6765w13 * f27);
            }
            final float f28 = f14 - fMo6765w12;
            interfaceC3048aMo12172C.mo12271u(1749700900);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(0, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53449i1 interfaceC53449i14 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1749702728);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                interfaceC53449i1 = interfaceC53449i14;
                InterfaceC53449i1 interfaceC53449i1M167685f = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(interfaceC53449i1M167685f);
                objMo12199O3 = interfaceC53449i1M167685f;
            } else {
                interfaceC53449i1 = interfaceC53449i14;
            }
            InterfaceC53449i1 interfaceC53449i15 = (InterfaceC53449i1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1749704741);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = C53513x2.m167685f(Float.valueOf(0.0f), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            final InterfaceC53449i1 interfaceC53449i16 = (InterfaceC53449i1) objMo12199O4;
            interfaceC3048aMo12172C.mo12262r();
            int i18 = i15;
            final AnalyticsData analyticsData2 = analyticsData;
            final InterfaceC1928n0 interfaceC1928n0M6977b = C1930o0.m6977b(m36077Z(interfaceC53449i16, interfaceC53449i15, f28, fMo6765w15, fMo6765w1, analyticsData), interfaceC3048aMo12172C, 0);
            float f29 = (fMo6765w12 / 2.0f) + fMo6765w13;
            interfaceC3048aMo12172C.mo12271u(1749721397);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O5 == companion.m12453a()) {
                i16 = 2;
                objMo12199O5 = C53513x2.m167685f(Float.valueOf(f29), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            } else {
                i16 = 2;
            }
            InterfaceC53449i1 interfaceC53449i17 = (InterfaceC53449i1) objMo12199O5;
            interfaceC3048aMo12172C.mo12262r();
            int i19 = iArr[f45028g.ordinal()];
            if (i19 == 1) {
                fFloatValue = ((Number) interfaceC53449i16.getValue()).floatValue();
            } else {
                if (i19 != i16 && i19 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                fFloatValue = (((Number) interfaceC53449i16.getValue()).floatValue() * f28) / (fMo6765w15 - fMo6765w1);
            }
            interfaceC53449i17.setValue(Float.valueOf(fFloatValue + f29));
            interfaceC3048aMo12172C.mo12271u(1749734106);
            if (((Boolean) interfaceC53449i15.getValue()).booleanValue() && interfaceC1928n0M6977b.isScrollInProgress()) {
                Unit unit = Unit.f159932a;
                interfaceC3048aMo12172C.mo12271u(1749737540);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC1928n0M6977b);
                Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O6 == companion.m12453a()) {
                    interfaceC53449i12 = interfaceC53449i17;
                    objMo12199O6 = new C9144a(interfaceC1928n0M6977b, interfaceC53449i15, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O6);
                } else {
                    interfaceC53449i12 = interfaceC53449i17;
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(unit, (Function2) objMo12199O6, interfaceC3048aMo12172C, 6);
            } else {
                interfaceC53449i12 = interfaceC53449i17;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1749741851);
            if (interfaceC1928n0M6977b.isScrollInProgress()) {
                Unit unit2 = Unit.f159932a;
                interfaceC3048aMo12172C.mo12271u(1749744108);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(coroutineScope) | interfaceC3048aMo12172C.mo12203Q(interfaceC1928n0M6977b) | interfaceC3048aMo12172C.mo12277w(fMo6765w1) | interfaceC3048aMo12172C.mo12277w(fMo6765w15) | interfaceC3048aMo12172C.mo12277w(fMo6765w13) | interfaceC3048aMo12172C.mo12277w(fMo6765w12) | interfaceC3048aMo12172C.mo12277w(fMo6765w14) | interfaceC3048aMo12172C.mo12283y(size) | interfaceC3048aMo12172C.mo12277w(f29) | interfaceC3048aMo12172C.mo12277w(f28) | interfaceC3048aMo12172C.mo12203Q(analyticsData2);
                Object objMo12199O7 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O7 == companion.m12453a()) {
                    f15 = fMo6765w1;
                    f16 = f29;
                    f17 = fMo6765w15;
                    f18 = fMo6765w12;
                    f19 = fMo6765w13;
                    final InterfaceC53449i1 interfaceC53449i18 = interfaceC53449i12;
                    interfaceC53449i13 = interfaceC53449i1;
                    f25 = fMo6765w14;
                    Function1 function1 = new Function1() { // from class: com.eg.shareduicomponents.destination.besttimetogo.d0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DestinationBestTimeToGoGraphKt.m36107u(interfaceC53449i18, coroutineScope, interfaceC53449i16, interfaceC1928n0M6977b, f15, f17, f19, interfaceC53449i13, f18, f25, size, f16, f28, analyticsData2, (C53423d0) obj);
                        }
                    };
                    interfaceC53449i12 = interfaceC53449i18;
                    f24 = f28;
                    interfaceC84103o0 = coroutineScope;
                    interfaceC1928n0 = interfaceC1928n0M6977b;
                    analyticsData2 = analyticsData2;
                    interfaceC3048aMo12172C.mo12187I(function1);
                    objMo12199O7 = function1;
                } else {
                    f15 = fMo6765w1;
                    f16 = f29;
                    f17 = fMo6765w15;
                    f18 = fMo6765w12;
                    f19 = fMo6765w13;
                    interfaceC84103o0 = coroutineScope;
                    interfaceC53449i13 = interfaceC53449i1;
                    interfaceC1928n0 = interfaceC1928n0M6977b;
                    f24 = f28;
                    f25 = fMo6765w14;
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167423c(unit2, (Function1) objMo12199O7, interfaceC3048aMo12172C, 6);
            } else {
                f15 = fMo6765w1;
                f16 = f29;
                f17 = fMo6765w15;
                f18 = fMo6765w12;
                f19 = fMo6765w13;
                interfaceC84103o0 = coroutineScope;
                interfaceC53449i13 = interfaceC53449i1;
                interfaceC1928n0 = interfaceC1928n0M6977b;
                f24 = f28;
                f25 = fMo6765w14;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(1749776188);
            boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(forecast);
            Object objMo12199O8 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O8 == companion.m12453a()) {
                objMo12199O8 = new Function1() { // from class: com.eg.shareduicomponents.destination.besttimetogo.n0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DestinationBestTimeToGoGraphKt.m36108v(forecast, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O8);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241497e(companion2, true, (Function1) objMo12199O8), "BestTimeToGoGraph");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            float f34 = f16;
            float f35 = f24;
            m36056E(forecast.m66359c(), interfaceC53449i16, interfaceC1928n0, f34, interfaceC53449i12, f15, f17, f19, interfaceC53449i13, f18, f25, fM134762p2, f35, interfaceC84103o0, externalDestinationAnalyticsData, interfaceC3048aMo12172C, 100687920, (i18 << 6) & 57344);
            C18518c c18518c = C18518c.f60317a;
            int i24 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48144E5(interfaceC3048aMo12172C, i24)), interfaceC3048aMo12172C, 0);
            m36054C(forecast.m66359c(), ((Number) interfaceC53449i13.getValue()).intValue(), destinationBestTimeToGoViewModel, interfaceC3048aMo12172C, (i18 >> 3) & 896);
            C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48144E5(interfaceC3048aMo12172C, i24)), interfaceC3048aMo12172C, 0);
            m36111y(fM134769v2, interfaceC1928n0, interfaceC53449i16, interfaceC53449i12, interfaceC84103o0, f15, f17, f19, interfaceC53449i13, f18, f25, forecast, f34, f35, analyticsData2, interfaceC3048aMo12172C, 100666752, i18 & 112);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48128C5(interfaceC3048aMo12172C, i24)), interfaceC3048aMo12172C, 0);
            AbstractC52073a.b bVar = new AbstractC52073a.b(null, null, 0, null, 15, null);
            interfaceC3048aMo12172C.mo12271u(-502209515);
            Object objMo12199O9 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O9 == companion.m12453a()) {
                objMo12199O9 = new Function1() { // from class: com.eg.shareduicomponents.destination.besttimetogo.o0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DestinationBestTimeToGoGraphKt.m36109w((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O9);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(description, bVar, C1998d1.m7350m(C77028m.m241495c(companion2, (Function1) objMo12199O9), c18518c.m48144E5(interfaceC3048aMo12172C, i24), 0.0f, 2, null), 0, 0, null, interfaceC3048aMo12172C, (i18 & 14) | (AbstractC52073a.b.f208126f << 3), 56);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.destination.besttimetogo.p0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DestinationBestTimeToGoGraphKt.m36110x(description, forecast, externalDestinationAnalyticsData, destinationBestTimeToGoViewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final InterfaceC53418c0 m36107u(InterfaceC53449i1 interfaceC53449i1, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1 interfaceC53449i12, InterfaceC1928n0 interfaceC1928n0, float f14, float f15, float f16, InterfaceC53449i1 interfaceC53449i13, float f17, float f18, int i14, float f19, float f24, AnalyticsData analyticsData, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new C9145b(interfaceC53449i1, interfaceC84103o0, interfaceC53449i12, interfaceC1928n0, f14, f15, f16, interfaceC53449i13, f17, f18, i14, f19, f24, analyticsData);
    }

    /* renamed from: v */
    public static final Unit m36108v(BestTimeToGoMonthlyHistoricalForecast.MonthsForecast monthsForecast, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, String.valueOf(monthsForecast.getAccessibility()));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m36109w(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241666u0(clearAndSetSemantics, "BestTimeToGoGraphDescription");
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m36110x(String str, BestTimeToGoMonthlyHistoricalForecast.MonthsForecast monthsForecast, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, C9180j1 c9180j1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36106t(str, monthsForecast, externalDestinationAnalyticsData, c9180j1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m36111y(final float f14, final InterfaceC1928n0 interfaceC1928n0, final InterfaceC53449i1<Float> interfaceC53449i1, final InterfaceC53449i1<Float> interfaceC53449i12, final InterfaceC84103o0 interfaceC84103o0, final float f15, final float f16, final float f17, final InterfaceC53449i1<Integer> interfaceC53449i13, final float f18, final float f19, final BestTimeToGoMonthlyHistoricalForecast.MonthsForecast monthsForecast, final float f24, final float f25, final AnalyticsData analyticsData, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        int i17;
        int i18;
        long jM47042Ll;
        long jM47198Rl;
        long jM47598h;
        int i19;
        long jM47433am;
        int i24;
        Unit unit;
        int i25;
        Modifier modifier;
        int i26;
        int i27;
        int i28;
        InterfaceC3048a interfaceC3048a2;
        BestTimeToGoMonthlyHistoricalForecast.MonthsForecast monthsForecast2 = monthsForecast;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1480077157);
        if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12277w(f14) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(interfaceC1928n0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i12) ? 2048 : 1024;
        }
        int i29 = i14 & 24576;
        int i34 = Segment.SIZE;
        if (i29 == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(interfaceC84103o0) ? 16384 : 8192;
        }
        if ((196608 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12277w(f15) ? 131072 : 65536;
        }
        if ((i14 & 1572864) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12277w(f16) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((i14 & 12582912) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12277w(f17) ? 8388608 : 4194304;
        }
        if ((i14 & 100663296) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i13) ? 67108864 : 33554432;
        }
        if ((i14 & 805306368) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12277w(f18) ? 536870912 : 268435456;
        }
        if ((i15 & 6) == 0) {
            i17 = i15 | (interfaceC3048aMo12172C.mo12277w(f19) ? 4 : 2);
        } else {
            i17 = i15;
        }
        if ((i15 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(monthsForecast2) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12277w(f24) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12277w(f25) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            if (interfaceC3048aMo12172C.mo12203Q(analyticsData)) {
                i34 = 16384;
            }
            i17 |= i34;
        }
        int i35 = i17;
        if ((i16 & 306783379) == 306783378 && (i35 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1480077157, i16, i35, "com.eg.shareduicomponents.destination.besttimetogo.Graph (DestinationBestTimeToGoGraph.kt:458)");
            }
            InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g());
            boolean zM10476a = C2654u.m10476a(interfaceC3048aMo12172C, 0);
            if (zM10476a) {
                interfaceC3048aMo12172C.mo12271u(-1707308449);
                i18 = i16;
                jM47042Ll = C18516a.f60310a.m47146Pl(interfaceC3048aMo12172C, C18516a.f60311b);
            } else {
                i18 = i16;
                interfaceC3048aMo12172C.mo12271u(-1707307553);
                jM47042Ll = C18516a.f60310a.m47042Ll(interfaceC3048aMo12172C, C18516a.f60311b);
            }
            interfaceC3048aMo12172C.mo12262r();
            final long j14 = jM47042Ll;
            if (zM10476a) {
                interfaceC3048aMo12172C.mo12271u(-1707305665);
                jM47198Rl = C18516a.f60310a.m47068Ml(interfaceC3048aMo12172C, C18516a.f60311b);
            } else {
                interfaceC3048aMo12172C.mo12271u(-1707304769);
                jM47198Rl = C18516a.f60310a.m47198Rl(interfaceC3048aMo12172C, C18516a.f60311b);
            }
            interfaceC3048aMo12172C.mo12262r();
            final long j15 = jM47198Rl;
            if (zM10476a) {
                interfaceC3048aMo12172C.mo12271u(-1707302626);
                jM47598h = C18516a.f60310a.m47491d(interfaceC3048aMo12172C, C18516a.f60311b);
            } else {
                interfaceC3048aMo12172C.mo12271u(-1707301762);
                jM47598h = C18516a.f60310a.m47598h(interfaceC3048aMo12172C, C18516a.f60311b);
            }
            interfaceC3048aMo12172C.mo12262r();
            final long j16 = jM47598h;
            final Paint paintM36083c0 = m36083c0((InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g()), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-1707298561);
            final Paint paint = new Paint();
            if (zM10476a) {
                i19 = i35;
                interfaceC3048aMo12172C.mo12271u(1815974235);
                jM47433am = C18516a.f60310a.m47406Zl(interfaceC3048aMo12172C, C18516a.f60311b);
            } else {
                i19 = i35;
                interfaceC3048aMo12172C.mo12271u(1815975451);
                jM47433am = C18516a.f60310a.m47433am(interfaceC3048aMo12172C, C18516a.f60311b);
            }
            int iM279789toArgb8_81llA = ColorKt.m279789toArgb8_81llA(jM47433am);
            interfaceC3048aMo12172C.mo12262r();
            paint.setColorFilter(new PorterDuffColorFilter(iM279789toArgb8_81llA, PorterDuff.Mode.SRC_IN));
            interfaceC3048aMo12172C.mo12262r();
            final float fMo6765w1 = interfaceC42755d.mo6765w1(f45023b);
            float f26 = 2;
            final float fMo6765w12 = interfaceC42755d.mo6765w1(C42759h.m134762p(f45024c / f26));
            final float fMo6765w13 = interfaceC42755d.mo6765w1(f45025d);
            final float fMo6765w14 = interfaceC42755d.mo6765w1(f45026e);
            final float f27 = f26 * fMo6765w14;
            final float fM36081b0 = m36081b0(m36083c0(interfaceC42755d, interfaceC3048aMo12172C, 0));
            final float f28 = fMo6765w14 + fM36081b0 + f27;
            float f29 = f45022a;
            final float fMo6765w15 = interfaceC42755d.mo6765w1(f29);
            final Map<String, Bitmap> mapM36076Y = m36076Y(monthsForecast2.m66359c(), (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()));
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-1707268553);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = new Function1() { // from class: com.eg.shareduicomponents.destination.besttimetogo.q0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DestinationBestTimeToGoGraphKt.m36112z((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i36 = i19;
            int i37 = i18;
            Modifier modifierM6937i = C1922k0.m6937i(C2043r1.m7557A(C2043r1.m7574i(C77028m.m241495c(companion, (Function1) objMo12199O), f29), f14), interfaceC1928n0, EnumC1906c0.Horizontal, false, false, null, null, 60, null);
            Unit unit2 = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-1707260145);
            int i38 = i37 & 7168;
            int i39 = i37 & 896;
            int i44 = 29360128 & i37;
            int i45 = i37 & 234881024;
            boolean zMo12203Q = (i38 == 2048) | interfaceC3048aMo12172C.mo12203Q(interfaceC84103o0) | (i39 == 256) | interfaceC3048aMo12172C.mo12203Q(interfaceC1928n0) | ((458752 & i37) == 131072) | ((3670016 & i37) == 1048576) | (i44 == 8388608) | (i45 == 67108864);
            int i46 = i37 & 1879048192;
            int i47 = i36 & 14;
            boolean zMo12203Q2 = zMo12203Q | (i46 == 536870912) | (i47 == 4) | interfaceC3048aMo12172C.mo12203Q(monthsForecast2) | ((i36 & 896) == 256) | ((i36 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(analyticsData);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == companion2.m12453a()) {
                i24 = i47;
                unit = unit2;
                i25 = i38;
                modifier = modifierM6937i;
                i26 = i39;
                i27 = i44;
                i28 = i45;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C9146c c9146c = new C9146c(interfaceC53449i12, interfaceC84103o0, interfaceC53449i1, interfaceC1928n0, f15, f16, f17, interfaceC53449i13, f18, f19, monthsForecast2, f24, f25, analyticsData, null);
                monthsForecast2 = monthsForecast2;
                interfaceC3048a2.mo12187I(c9146c);
                objMo12199O2 = c9146c;
            } else {
                i24 = i47;
                modifier = modifierM6937i;
                unit = unit2;
                i25 = i38;
                i26 = i39;
                i27 = i44;
                i28 = i45;
                interfaceC3048a2 = interfaceC3048aMo12172C;
            }
            interfaceC3048a2.mo12262r();
            Modifier modifierM144485d = C45869m0.m144485d(modifier, unit, (Function2) objMo12199O2);
            interfaceC3048a2.mo12271u(-1707221442);
            boolean zMo12277w = interfaceC3048a2.mo12277w(fMo6765w15) | interfaceC3048a2.mo12277w(f28) | interfaceC3048a2.mo12203Q(monthsForecast2) | (i27 == 8388608) | (i24 == 4) | (i26 == 256) | interfaceC3048a2.mo12277w(fMo6765w13) | interfaceC3048a2.mo12277w(fMo6765w14) | interfaceC3048a2.mo12277w(fM36081b0) | interfaceC3048a2.mo12277w(f27) | interfaceC3048a2.mo12277w(fMo6765w12) | (i46 == 536870912) | interfaceC3048a2.mo12286z(j15) | interfaceC3048a2.mo12286z(j16) | interfaceC3048a2.mo12203Q(paintM36083c0) | interfaceC3048a2.mo12203Q(paint) | (i28 == 67108864) | interfaceC3048a2.mo12277w(fMo6765w1) | interfaceC3048a2.mo12203Q(mapM36076Y) | (i25 == 2048) | interfaceC3048a2.mo12286z(j14);
            Object objMo12199O3 = interfaceC3048a2.mo12199O();
            if (zMo12277w || objMo12199O3 == companion2.m12453a()) {
                final BestTimeToGoMonthlyHistoricalForecast.MonthsForecast monthsForecast3 = monthsForecast2;
                objMo12199O3 = new Function1() { // from class: com.eg.shareduicomponents.destination.besttimetogo.r0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DestinationBestTimeToGoGraphKt.m36052A(fMo6765w15, f28, monthsForecast3, interfaceC53449i12, j14, f17, f19, interfaceC53449i1, fMo6765w13, fMo6765w12, f18, j15, j16, paintM36083c0, paint, fMo6765w14, f27, interfaceC53449i13, fMo6765w1, mapM36076Y, fM36081b0, (InterfaceC26244f) obj);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O3);
            }
            interfaceC3048a2.mo12262r();
            C1965l.m7193a(modifierM144485d, (Function1) objMo12199O3, interfaceC3048a2, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.destination.besttimetogo.s0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DestinationBestTimeToGoGraphKt.m36053B(f14, interfaceC1928n0, interfaceC53449i1, interfaceC53449i12, interfaceC84103o0, f15, f16, f17, interfaceC53449i13, f18, f19, monthsForecast, f24, f25, analyticsData, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m36112z(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241666u0(clearAndSetSemantics, "BestTimeToGoGraphItself");
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final float m36064M(float f14) {
        return f14;
    }
}
