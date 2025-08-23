package hf2;

import a03.InterfaceC0087n;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2774l3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.window.AndroidDialog_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cc3.EnumC7844b;
import ce3.C8058v;
import ce3.DayRate;
import com.expedia.android.maps.api.configuration.DefaultTileServerConfiguration;
import com.expedia.bookings.launch.referral.landing.IdentifiersLandingPage;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.lodging.C9324R;
import du3.C23268a;
import ec3.C24584e;
import ec3.InterfaceC24583d;
import ec3.Selection;
import fc3.DayState;
import fe3.EGDSTeamThemedRateTemplate;
import fe3.EnumC27055a;
import fe3.EnumC27056b;
import fe3.EnumC27057c;
import hf2.AbstractC32026e;
import hf2.C32024c;
import hf2.C32039r;
import if2.C34197a;
import ja3.EnumC36354b;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.temporal.ChronoUnit;
import java.time.temporal.Temporal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jb3.C36374c;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.text.C41399e;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import lc3.AbstractC43620d;
import lc3.EGDSDateSelectorAttributes;
import lc3.EnumC43619c;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.DateInput;
import md0.DateRangeInput;
import md0.PrimaryPropertyCriteriaInput;
import md0.PropertyDateRangeInput;
import md0.PropertySearchCriteriaInput;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p556qy.PropertyRatesDateSelectorQuery;
import p607t1.C71327f;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import ra3.EnumC63917a;
import ra3.EnumC63918b;
import ra3.EnumC63919c;
import ra3.EnumC63921e;
import rz2.C66903q;
import sy.PropertyRatesDateSelectorData;
import tz2.AbstractC74583o;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import w12.EnumC78671a;
import wz2.EnumC81214a;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;
import zb3.EGDSCalendarAttributes;
import zb3.EGDSCalendarWeekdaysAttributes;
import zb3.EGDSDayCellAttributes;
import zb3.EGDSMonthHeaderAttributes;
import zb3.EnumC87075k;
import zb3.EnumC87076l;
import zz2.C89027h;

/* compiled from: PropertyRateDateSelector.kt */
@Metadata(m122959d1 = {"\u0000\u0096\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u008c\u0001\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00170\u0012H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a¬\u0001\u0010*\u001a\u00020\u00172\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\u0016\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001d0\u001cj\u0002`\u001e2\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\"\u001a\u00020\n2\u0006\u0010$\u001a\u00020#2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010)\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010'2!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00170\u0012H\u0001¢\u0006\u0004\b*\u0010+\u001aZ\u00100\u001a\u0014\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u00170.2\u0006\u0010\"\u001a\u00020\n2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001a0,2!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00170\u0012H\u0003¢\u0006\u0004\b0\u00101\u001aQ\u00108\u001a\u00020\u00172\u000e\u00103\u001a\n\u0012\u0004\u0012\u000202\u0018\u00010'2\u0006\u00105\u001a\u0002042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u00107\u001a\u0002062\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010'H\u0002¢\u0006\u0004\b8\u00109\u001av\u0010;\u001a\u00020\u00172\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010:\u001a\u00020/2\u0016\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001d0\u001cj\u0002`\u001e2\u0006\u00107\u001a\u0002062\u0010\b\u0002\u0010)\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010'2!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00170\u0012H\u0001¢\u0006\u0004\b;\u0010<\u001a5\u0010>\u001a\b\u0012\u0004\u0012\u00020=0'2\u0006\u0010!\u001a\u00020/2\u0016\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001d0\u001cj\u0002`\u001eH\u0001¢\u0006\u0004\b>\u0010?\u001a\u0019\u0010A\u001a\u00020@2\b\u0010%\u001a\u0004\u0018\u00010\u0004H\u0001¢\u0006\u0004\bA\u0010B\u001aA\u0010F\u001a\u00020E2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010D\u001a\u00020C2\u0016\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001d0\u001cj\u0002`\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0003¢\u0006\u0004\bF\u0010G\u001ad\u0010K\u001a\u00020J2\b\u0010H\u001a\u0004\u0018\u00010C2\b\u0010I\u001a\u0004\u0018\u00010C2\u0006\u0010\"\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001a2!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00170\u00122\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001a0,H\u0003¢\u0006\u0004\bK\u0010L\u001a%\u0010N\u001a\u00020\u00172\f\u0010M\u001a\b\u0012\u0004\u0012\u00020\u001a0,2\u0006\u0010&\u001a\u00020\u0004H\u0001¢\u0006\u0004\bN\u0010O\u001aT\u0010R\u001a\u00020\u00172\u0006\u0010Q\u001a\u00020P2\u0006\u00107\u001a\u0002062\u0010\b\u0002\u0010)\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010'2!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00170\u0012H\u0001¢\u0006\u0004\bR\u0010S\u001a#\u0010T\u001a\u00020\u001a*\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001d0\u001cj\u0002`\u001eH\u0001¢\u0006\u0004\bT\u0010U\u001a!\u0010X\u001a\u00020\u001a2\b\u0010V\u001a\u0004\u0018\u00010 2\u0006\u0010W\u001a\u00020/H\u0001¢\u0006\u0004\bX\u0010Y\u001a+\u0010Z\u001a\u00020/2\b\u0010H\u001a\u0004\u0018\u00010C2\b\u0010I\u001a\u0004\u0018\u00010C2\u0006\u0010\u001b\u001a\u00020\u001aH\u0001¢\u0006\u0004\bZ\u0010[\u001a/\u0010]\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001d0\u001cj\u0002`\u001e2\u000e\u0010\\\u001a\n\u0012\u0004\u0012\u000202\u0018\u00010'H\u0002¢\u0006\u0004\b]\u0010^\u001a\u001b\u0010`\u001a\u0004\u0018\u00010 2\b\u0010_\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b`\u0010a\u001aM\u0010g\u001a\u00020f2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010D\u001a\u00020C2\b\b\u0002\u0010c\u001a\u00020b2\u0006\u0010e\u001a\u00020d2\u001a\u0010\u001f\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cj\u0004\u0018\u0001`\u001eH\u0003¢\u0006\u0004\bg\u0010h\u001a\u000f\u0010i\u001a\u00020\u001aH\u0007¢\u0006\u0004\bi\u0010j\u001a\u0017\u0010k\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u0004H\u0001¢\u0006\u0004\bk\u0010l\u001a'\u0010o\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010D\u001a\u00020C2\u0006\u0010n\u001a\u00020mH\u0007¢\u0006\u0004\bo\u0010p\u001a\u000f\u0010r\u001a\u00020qH\u0007¢\u0006\u0004\br\u0010s\u001a'\u0010u\u001a\u00020t2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010D\u001a\u00020C2\u0006\u0010n\u001a\u00020mH\u0007¢\u0006\u0004\bu\u0010v\u001a\u001f\u0010x\u001a\u00020w2\u0006\u0010D\u001a\u00020C2\u0006\u0010n\u001a\u00020mH\u0007¢\u0006\u0004\bx\u0010y\u001a\u0017\u0010{\u001a\u00020z2\u0006\u0010n\u001a\u00020mH\u0007¢\u0006\u0004\b{\u0010|\u001a\u0013\u0010~\u001a\u00020C*\u00020}H\u0002¢\u0006\u0004\b~\u0010\u007f*#\u0010\u0080\u0001\"\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001d0\u001c2\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001d0\u001c¨\u0006\u0081\u0001"}, m122960d2 = {"Lmd0/u40;", "context", "Landroidx/compose/ui/Modifier;", "modifier", "", "propertyId", "Lmd0/lc0;", "dateRange", "Lmd0/w23;", "propertySearchCriteriaInput", "", "monthsToShow", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "Lkotlin/Function1;", "Lhf2/e;", "Lkotlin/ParameterName;", "name", "action", "", "q", "(Lmd0/u40;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lmd0/lc0;Lmd0/w23;JLwz2/a;Luz2/f;Lvz2/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", IdentifiersLandingPage.TEST_TAG_LOADING, "", "Lhf2/c;", "Lcom/eg/shareduicomponents/lodging/propertyRateDateSelector/CalendarData;", "calendarData", "Lhf2/a;", "datesSelected", "maxNights", "Lja3/b;", "navigationType", "disclaimer", "validationDialog", "", "Lsy/fn$a;", "analyticsPayload", "p", "(Landroidx/compose/ui/Modifier;ZLjava/util/Map;Lhf2/a;JJLja3/b;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "Ln0/i1;", "showValidationDialogState", "Lkotlin/Function2;", "Lec3/c;", "R", "(JLn0/i1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Lkotlin/jvm/functions/Function2;", "Lsy/fn$e;", "calendarDays", "Ltz2/u;", "telemetry", "Ltz2/v;", "tracking", "Z", "(Ljava/util/List;Ltz2/u;Ljava/lang/String;Lmd0/w23;Ltz2/v;Ljava/util/List;)V", "selection", "T", "(Lhf2/a;Lec3/c;Ljava/util/Map;Ltz2/v;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "Lfe3/c;", "M", "(Lec3/c;Ljava/util/Map;)Ljava/util/List;", "Llc3/a;", "H", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)Llc3/a;", "Ljava/time/LocalDate;", "today", "Lzb3/e;", "F", "(ZLjava/time/LocalDate;Ljava/util/Map;Lhf2/a;Landroidx/compose/runtime/a;I)Lzb3/e;", "checkInDate", "checkOutDate", "Lec3/d;", "C", "(Ljava/time/LocalDate;Ljava/time/LocalDate;JZLkotlin/jvm/functions/Function1;Ln0/i1;Landroidx/compose/runtime/a;I)Lec3/d;", "dialogVisible", "x", "(Ln0/i1;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Llc3/c;", "playbackSection", "U", "(Llc3/c;Ltz2/v;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "B", "(Ljava/util/Map;)Z", "originalSelection", "newSelection", "X", "(Lhf2/a;Lec3/c;)Z", "L", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Z)Lec3/c;", "data", "G", "(Ljava/util/List;)Ljava/util/Map;", "searchCriteriaInput", "I", "(Lmd0/w23;)Lhf2/a;", "Lfe3/b;", "contentType", "Lfe3/a;", "backgroundShape", "Lzb3/n;", "D", "(ZLjava/time/LocalDate;Lfe3/b;Lfe3/a;Ljava/util/Map;Landroidx/compose/runtime/a;II)Lzb3/n;", "W", "(Landroidx/compose/runtime/a;I)Z", "m", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lfc3/b;", "dayState", "V", "(ZLjava/time/LocalDate;Lfc3/b;)Z", "Lra3/c;", "P", "()Lra3/c;", "Lra3/e;", "Q", "(ZLjava/time/LocalDate;Lfc3/b;)Lra3/e;", "Lra3/b;", "K", "(Ljava/time/LocalDate;Lfc3/b;)Lra3/b;", "Lra3/a;", "J", "(Lfc3/b;)Lra3/a;", "Lmd0/fc0;", "Y", "(Lmd0/fc0;)Ljava/time/LocalDate;", "CalendarData", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hf2.r */
/* loaded from: classes19.dex */
public final class C32039r {

    /* compiled from: PropertyRateDateSelector.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyRateDateSelector.PropertyRateDateSelectorKt$PropertyRateDateSelector$2$1", m123675f = "PropertyRateDateSelector.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: hf2.r$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f120421d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<PropertyRatesDateSelectorQuery.Data> f120422e;

        /* renamed from: f */
        public final /* synthetic */ PropertyRatesDateSelectorQuery f120423f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f120424g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f120425h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<PropertyRatesDateSelectorQuery.Data> interfaceC0087n, PropertyRatesDateSelectorQuery propertyRatesDateSelectorQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f120422e = interfaceC0087n;
            this.f120423f = propertyRatesDateSelectorQuery;
            this.f120424g = enumC81214a;
            this.f120425h = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f120422e, this.f120423f, this.f120424g, this.f120425h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f120421d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC0087n.a.m243a(this.f120422e, this.f120423f, this.f120424g, this.f120425h, false, 8, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PropertyRateDateSelector.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyRateDateSelector.PropertyRateDateSelectorKt$PropertyRateDateSelector$4", m123675f = "PropertyRateDateSelector.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: hf2.r$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f120426d;

        /* renamed from: e */
        public final /* synthetic */ Ref.ObjectRef<List<PropertyRatesDateSelectorData.Day>> f120427e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74589u f120428f;

        /* renamed from: g */
        public final /* synthetic */ String f120429g;

        /* renamed from: h */
        public final /* synthetic */ PropertySearchCriteriaInput f120430h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC74590v f120431i;

        /* renamed from: j */
        public final /* synthetic */ Ref.ObjectRef<List<PropertyRatesDateSelectorData.AnalyticsPayload>> f120432j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Ref.ObjectRef<List<PropertyRatesDateSelectorData.Day>> objectRef, InterfaceC74589u interfaceC74589u, String str, PropertySearchCriteriaInput propertySearchCriteriaInput, InterfaceC74590v interfaceC74590v, Ref.ObjectRef<List<PropertyRatesDateSelectorData.AnalyticsPayload>> objectRef2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f120427e = objectRef;
            this.f120428f = interfaceC74589u;
            this.f120429g = str;
            this.f120430h = propertySearchCriteriaInput;
            this.f120431i = interfaceC74590v;
            this.f120432j = objectRef2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f120427e, this.f120428f, this.f120429g, this.f120430h, this.f120431i, this.f120432j, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f120426d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C32039r.m94861Z(this.f120427e.f160328d, this.f120428f, this.f120429g, this.f120430h, this.f120431i, this.f120432j.f160328d);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PropertyRateDateSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hf2.r$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f120433d;

        /* compiled from: PropertyRateDateSelector.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: hf2.r$c$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ String f120434d;

            public a(String str) {
                this.f120434d = str;
            }

            /* renamed from: a */
            public final void m94891a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-482595823, i14, -1, "com.eg.shareduicomponents.lodging.propertyRateDateSelector.ValidationDialog.<anonymous>.<anonymous> (PropertyRateDateSelector.kt:444)");
                }
                Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                Modifier modifierM7349l = C1998d1.m7349l(modifierM7573h, c18518c.m48128C5(interfaceC3048a, i15), c18518c.m48112A5(interfaceC3048a, i15));
                InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
                C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
                String str = this.f120434d;
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7421b, cVarM12806i, interfaceC3048a, 54);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7349l);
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
                C18465v0.m46468a(str, new AbstractC52073a.c(EnumC52076d.f208150g, null, C33519j.INSTANCE.m99525a(), null, 10, null), null, 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 60);
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m94891a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public c(String str) {
            this.f120433d = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m94889h(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241666u0(semantics, "Dates are over 28 nights");
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m94890g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-960116523, i14, -1, "com.eg.shareduicomponents.lodging.propertyRateDateSelector.ValidationDialog.<anonymous> (PropertyRateDateSelector.kt:435)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            interfaceC3048a.mo12271u(-996322467);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: hf2.s
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C32039r.c.m94889h((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C2774l3.m10993a(C77028m.m241498f(modifierM7573h, false, (Function1) objMo12199O, 1, null), C2329e.m8720d(C71327f.m223050a(C18515R.dimen.corner_radius__1x__half, interfaceC3048a, 0)), C18516a.f60310a.m47704kp(interfaceC3048a, C18516a.f60311b), 0L, null, 0.0f, C76975c.m241308e(-482595823, true, new a(this.f120433d), interfaceC3048a, 54), interfaceC3048a, 1572864, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m94890g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PropertyRateDateSelector.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyRateDateSelector.PropertyRateDateSelectorKt$ValidationDialog$3$1", m123675f = "PropertyRateDateSelector.kt", m123676l = {467}, m123677m = "invokeSuspend")
    /* renamed from: hf2.r$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f120435d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f120436e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f120436e = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f120436e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f120435d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.f120435d = 1;
                if (C84143y0.m264760b(DefaultTileServerConfiguration.timeout, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            this.f120436e.setValue(Boxing.m123669a(false));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PropertyRateDateSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hf2.r$e */
    public /* synthetic */ class e {

        /* renamed from: a */
        public static final /* synthetic */ int[] f120437a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f120438b;

        static {
            int[] iArr = new int[EnumC27057c.values().length];
            try {
                iArr[EnumC27057c.f99204f.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC27057c.f99203e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f120437a = iArr;
            int[] iArr2 = new int[EnumC43619c.values().length];
            try {
                iArr2[EnumC43619c.f174683d.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[EnumC43619c.f174684e.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            f120438b = iArr2;
        }
    }

    /* compiled from: PropertyRateDateSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hf2.r$f */
    public static final class f implements Function4<InterfaceC2021k, DayState, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Map<String, C32024c> f120439d;

        /* renamed from: e */
        public final /* synthetic */ EnumC27056b f120440e;

        /* renamed from: f */
        public final /* synthetic */ EnumC27055a f120441f;

        /* renamed from: g */
        public final /* synthetic */ LocalDate f120442g;

        /* renamed from: h */
        public final /* synthetic */ boolean f120443h;

        public f(Map<String, C32024c> map, EnumC27056b enumC27056b, EnumC27055a enumC27055a, LocalDate localDate, boolean z14) {
            this.f120439d = map;
            this.f120440e = enumC27056b;
            this.f120441f = enumC27055a;
            this.f120442g = localDate;
            this.f120443h = z14;
        }

        /* renamed from: a */
        public final void m94892a(InterfaceC2021k EGDSDayCellAttributes, DayState dayState, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(EGDSDayCellAttributes, "$this$EGDSDayCellAttributes");
            Intrinsics.checkNotNullParameter(dayState, "dayState");
            if ((i14 & 48) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(dayState) ? 32 : 16);
            } else {
                i15 = i14;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(571907647, i15, -1, "com.eg.shareduicomponents.lodging.propertyRateDateSelector.dayCellAttributesAndTemplate.<anonymous> (PropertyRateDateSelector.kt:561)");
            }
            Map<String, C32024c> map = this.f120439d;
            C32024c c32024c = map != null ? map.get(dayState.getDate().toString()) : null;
            LocalDate date = dayState.getDate();
            DayRate dayRateM94821c = (!C32039r.m94858W(interfaceC3048a, 0) || c32024c == null) ? null : c32024c.m94821c();
            EGDSTeamThemedRateTemplate eGDSTeamThemedRateTemplate = new EGDSTeamThemedRateTemplate(this.f120440e, EnumC27057c.f99202d, this.f120441f, c32024c != null ? c32024c.getAccessibilityLabel() : null);
            EnumC63918b enumC63918bM94846K = C32039r.m94846K(this.f120442g, dayState);
            EnumC63917a enumC63917aM94845J = C32039r.m94845J(dayState);
            EnumC63921e enumC63921eM94852Q = C32039r.m94852Q(this.f120443h, this.f120442g, dayState);
            EnumC63919c enumC63919cM94851P = C32039r.m94851P();
            Modifier.Companion companion = Modifier.INSTANCE;
            String string = dayState.getDate().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C8058v.m33129f(C3519q2.m15206a(companion, string), date, this.f120443h, dayRateM94821c, eGDSTeamThemedRateTemplate, enumC63918bM94846K, enumC63917aM94845J, enumC63919cM94851P, enumC63921eM94852Q, interfaceC3048a, (DayRate.f41337c << 9) | (EGDSTeamThemedRateTemplate.f99210e << 12), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, DayState dayState, InterfaceC3048a interfaceC3048a, Integer num) {
            m94892a(interfaceC2021k, dayState, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PropertyRateDateSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hf2.r$g */
    public static final class g implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f120444d;

        public g(String str) {
            this.f120444d = str;
        }

        /* renamed from: a */
        public final void m94893a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1603206465, i14, -1, "com.eg.shareduicomponents.lodging.propertyRateDateSelector.getDateSelectorAttributes.<anonymous>.<anonymous> (PropertyRateDateSelector.kt:373)");
            }
            C32039r.m94874m(this.f120444d, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m94893a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: B */
    public static final boolean m94837B(@NotNull Map<String, C32024c> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        if (map.isEmpty()) {
            return false;
        }
        for (Map.Entry<String, C32024c> entry : map.entrySet()) {
            if (!StringsKt.m130339n0(entry.getValue().getDisplayPrice()) && !entry.getValue().getRoomIsUnavailable()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: C */
    public static final InterfaceC24583d m94838C(LocalDate localDate, LocalDate localDate2, long j14, boolean z14, Function1<? super AbstractC32026e, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(144635863);
        if (C3049b.m12463J()) {
            C3049b.m12472S(144635863, i14, -1, "com.eg.shareduicomponents.lodging.propertyRateDateSelector.createSelectionStateStrategy (PropertyRateDateSelector.kt:422)");
        }
        EnumC7844b enumC7844b = EnumC7844b.f40264f;
        Selection selectionM94847L = m94847L(localDate, localDate2, z14);
        int i15 = i14 >> 6;
        InterfaceC24583d interfaceC24583dM72624a = C24584e.m72624a(false, selectionM94847L, enumC7844b, new C32025d(j14), false, m94853R(j14, interfaceC53449i1, function1, interfaceC3048a, ((i14 >> 12) & 112) | (i15 & 14) | (i15 & 896)), null, interfaceC3048a, 384, 81);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC24583dM72624a;
    }

    /* renamed from: D */
    public static final EGDSDayCellAttributes m94839D(final boolean z14, final LocalDate localDate, EnumC27056b enumC27056b, EnumC27055a enumC27055a, Map<String, C32024c> map, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(-589184497);
        EnumC27056b enumC27056b2 = (i15 & 4) != 0 ? EnumC27056b.f99197d : enumC27056b;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-589184497, i14, -1, "com.eg.shareduicomponents.lodging.propertyRateDateSelector.dayCellAttributesAndTemplate (PropertyRateDateSelector.kt:554)");
        }
        interfaceC3048a.mo12271u(1961701220);
        boolean zMo12203Q = ((((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12274v(z14)) || (i14 & 6) == 4) | interfaceC3048a.mo12203Q(localDate);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: hf2.q
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(C32039r.m94840E(z14, localDate, (DayState) obj));
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        EGDSDayCellAttributes eGDSDayCellAttributes = new EGDSDayCellAttributes(null, null, (Function1) objMo12199O, null, null, C76975c.m241308e(571907647, true, new f(map, enumC27056b2, enumC27055a, localDate, z14), interfaceC3048a, 54), 27, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eGDSDayCellAttributes;
    }

    /* renamed from: E */
    public static final boolean m94840E(boolean z14, LocalDate localDate, DayState dayState) {
        Intrinsics.checkNotNullParameter(dayState, "dayState");
        return m94857V(z14, localDate, dayState);
    }

    /* renamed from: F */
    public static final EGDSCalendarAttributes m94841F(boolean z14, LocalDate localDate, Map<String, C32024c> map, DatesSelected datesSelected, InterfaceC3048a interfaceC3048a, int i14) {
        LocalDate startDate;
        interfaceC3048a.mo12271u(-871676240);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-871676240, i14, -1, "com.eg.shareduicomponents.lodging.propertyRateDateSelector.getCalendarAttributes (PropertyRateDateSelector.kt:383)");
        }
        C32024c.Companion companion = C32024c.INSTANCE;
        EGDSCalendarAttributes eGDSCalendarAttributes = new EGDSCalendarAttributes(null, m94839D(z14, localDate, companion.m94829c(), companion.m94828b(), map, interfaceC3048a, (i14 & 14) | 3456 | (i14 & 112) | ((i14 << 6) & 57344), 0), EnumC87075k.f360010e, new EGDSMonthHeaderAttributes(null, new EGDSCalendarWeekdaysAttributes(EnumC87076l.f360015d, null, 2, null), 1, null), false, false, false, (datesSelected == null || (startDate = datesSelected.getStartDate()) == null) ? 0 : (int) ChronoUnit.MONTHS.between(YearMonth.now(), YearMonth.from(startDate)), 113, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eGDSCalendarAttributes;
    }

    /* renamed from: G */
    public static final Map<String, C32024c> m94842G(List<PropertyRatesDateSelectorData.Day> list) {
        if (list == null) {
            return C41077t.m123590j();
        }
        List<PropertyRatesDateSelectorData.Day> list2 = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(list2, 10)), 16));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            C32024c c32024cM94827a = C32024c.INSTANCE.m94827a(((PropertyRatesDateSelectorData.Day) it.next()).getPropertyCalendarRate());
            Pair pairM122991a = TuplesKt.m122991a(c32024cM94827a.getDate().toString(), c32024cM94827a);
            linkedHashMap.put(pairM122991a.m122970e(), pairM122991a.m122971f());
        }
        return linkedHashMap;
    }

    @NotNull
    /* renamed from: H */
    public static final EGDSDateSelectorAttributes m94843H(String str, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1321509280);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1321509280, i14, -1, "com.eg.shareduicomponents.lodging.propertyRateDateSelector.getDateSelectorAttributes (PropertyRateDateSelector.kt:366)");
        }
        EGDSDateSelectorAttributes eGDSDateSelectorAttributes = new EGDSDateSelectorAttributes(false, true, false, C71330i.m223057b(C9324R.string.availability_calendar_start_date_placeholder, interfaceC3048a, 0), C71330i.m223057b(C9324R.string.availability_calendar_end_date_placeholder, interfaceC3048a, 0), (String) null, (String) null, (Function1) null, C71330i.m223057b(C9324R.string.availability_calendar_submit_button, interfaceC3048a, 0), (AbstractC43620d) new AbstractC43620d.c(false, 1, null), (Function2) (str != null ? C76975c.m241308e(-1603206465, true, new g(str), interfaceC3048a, 54) : null), 229, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eGDSDateSelectorAttributes;
    }

    /* renamed from: I */
    public static final DatesSelected m94844I(PropertySearchCriteriaInput propertySearchCriteriaInput) {
        PrimaryPropertyCriteriaInput primary;
        AbstractC46506w0<PropertyDateRangeInput> abstractC46506w0M153515c;
        PropertyDateRangeInput propertyDateRangeInputM146515a;
        if (propertySearchCriteriaInput == null || (primary = propertySearchCriteriaInput.getPrimary()) == null || (abstractC46506w0M153515c = primary.m153515c()) == null || (propertyDateRangeInputM146515a = abstractC46506w0M153515c.m146515a()) == null) {
            return null;
        }
        return new DatesSelected(m94860Y(propertyDateRangeInputM146515a.getCheckInDate()), m94860Y(propertyDateRangeInputM146515a.getCheckOutDate()));
    }

    @NotNull
    /* renamed from: J */
    public static final EnumC63917a m94845J(@NotNull DayState dayState) {
        Intrinsics.checkNotNullParameter(dayState, "dayState");
        return dayState.m80094f() ? EnumC63917a.f254859f : dayState.m80093e() ? EnumC63917a.f254858e : EnumC63917a.f254857d;
    }

    @NotNull
    /* renamed from: K */
    public static final EnumC63918b m94846K(@NotNull LocalDate today, @NotNull DayState dayState) {
        Intrinsics.checkNotNullParameter(today, "today");
        Intrinsics.checkNotNullParameter(dayState, "dayState");
        return dayState.getDate().isBefore(today) ? EnumC63918b.f254863e : dayState.getDate().isEqual(today) ? EnumC63918b.f254864f : EnumC63918b.f254865g;
    }

    @NotNull
    /* renamed from: L */
    public static final Selection m94847L(LocalDate localDate, LocalDate localDate2, boolean z14) {
        return (z14 || localDate == null || localDate2 == null) ? new Selection(null, false, 3, null) : new Selection(C36374c.m108750a(localDate, localDate2), false, 2, null);
    }

    @NotNull
    /* renamed from: M */
    public static final List<EnumC27057c> m94848M(@NotNull Selection datesSelected, @NotNull Map<String, C32024c> calendarData) {
        Intrinsics.checkNotNullParameter(datesSelected, "datesSelected");
        Intrinsics.checkNotNullParameter(calendarData, "calendarData");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, C32024c> entry : calendarData.entrySet()) {
            C32024c value = entry.getValue();
            if (m94850O(datesSelected, value) && m94849N(value)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(((C32024c) ((Map.Entry) it.next()).getValue()).getTheme());
        }
        return CollectionsKt.m123352q1(arrayList);
    }

    /* renamed from: N */
    public static final boolean m94849N(C32024c c32024c) {
        int i14 = e.f120437a[c32024c.getTheme().ordinal()];
        return i14 == 1 || i14 == 2;
    }

    /* renamed from: O */
    public static final boolean m94850O(Selection selection, C32024c c32024c) {
        return selection.m72622b().contains(c32024c.getDate());
    }

    @NotNull
    /* renamed from: P */
    public static final EnumC63919c m94851P() {
        return EnumC63919c.f254868d;
    }

    @NotNull
    /* renamed from: Q */
    public static final EnumC63921e m94852Q(boolean z14, @NotNull LocalDate today, @NotNull DayState dayState) {
        Intrinsics.checkNotNullParameter(today, "today");
        Intrinsics.checkNotNullParameter(dayState, "dayState");
        return dayState.m80093e() && !dayState.m80094f() ? EnumC63921e.f254906e : m94857V(z14, today, dayState) ? EnumC63921e.f254905d : EnumC63921e.f254907f;
    }

    /* renamed from: R */
    public static final Function2<Selection, Selection, Unit> m94853R(final long j14, final InterfaceC53449i1<Boolean> interfaceC53449i1, final Function1<? super AbstractC32026e, Unit> function1, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1169872296);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1169872296, i14, -1, "com.eg.shareduicomponents.lodging.propertyRateDateSelector.handleDateSelection (PropertyRateDateSelector.kt:289)");
        }
        interfaceC3048a.mo12271u(2109797654);
        boolean z14 = ((((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12286z(j14)) || (i14 & 6) == 4) | ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12268t(interfaceC53449i1)) || (i14 & 48) == 32) | ((((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12268t(function1)) || (i14 & 384) == 256);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function2() { // from class: hf2.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32039r.m94854S(j14, interfaceC53449i1, function1, (Selection) obj, (Selection) obj2);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        Function2<Selection, Selection, Unit> function2 = (Function2) objMo12199O;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return function2;
    }

    /* renamed from: S */
    public static final Unit m94854S(long j14, InterfaceC53449i1 interfaceC53449i1, Function1 function1, Selection old, Selection selection) {
        Intrinsics.checkNotNullParameter(old, "old");
        Intrinsics.checkNotNullParameter(selection, "new");
        if (ChronoUnit.DAYS.between((Temporal) CollectionsKt.firstOrNull(selection.m72622b()), (Temporal) CollectionsKt.m123306I0(selection.m72622b())) >= j14 - 1) {
            interfaceC53449i1.setValue(Boolean.TRUE);
        }
        function1.invoke(new AbstractC32026e.OnSelectedDates(old, selection));
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final void m94855T(DatesSelected datesSelected, @NotNull Selection selection, @NotNull Map<String, C32024c> calendarData, @NotNull InterfaceC74590v tracking, List<PropertyRatesDateSelectorData.AnalyticsPayload> list, @NotNull Function1<? super AbstractC32026e, Unit> action) {
        Intrinsics.checkNotNullParameter(selection, "selection");
        Intrinsics.checkNotNullParameter(calendarData, "calendarData");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(action, "action");
        if (m94859X(datesSelected, selection)) {
            C34197a.m101909k(tracking, m94848M(selection, calendarData), list);
        }
        C34197a.m101902d(tracking, list);
        action.invoke(AbstractC32026e.d.f120361a);
    }

    /* renamed from: U */
    public static final void m94856U(@NotNull EnumC43619c playbackSection, @NotNull InterfaceC74590v tracking, List<PropertyRatesDateSelectorData.AnalyticsPayload> list, @NotNull Function1<? super AbstractC32026e, Unit> action) {
        Intrinsics.checkNotNullParameter(playbackSection, "playbackSection");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(action, "action");
        int i14 = e.f120438b[playbackSection.ordinal()];
        if (i14 == 1) {
            C34197a.m101900b(tracking, list);
        } else {
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            C34197a.m101901c(tracking, list);
        }
        action.invoke(new AbstractC32026e.OnPlaybackClick(playbackSection));
    }

    /* renamed from: V */
    public static final boolean m94857V(boolean z14, @NotNull LocalDate today, @NotNull DayState dayState) {
        Intrinsics.checkNotNullParameter(today, "today");
        Intrinsics.checkNotNullParameter(dayState, "dayState");
        if (z14) {
            return false;
        }
        return dayState.getDate().isAfter(today) || dayState.getIsCurrentDay();
    }

    /* renamed from: W */
    public static final boolean m94858W(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1706236459);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1706236459, i14, -1, "com.eg.shareduicomponents.lodging.propertyRateDateSelector.isRateCalendarEnabled (PropertyRateDateSelector.kt:584)");
        }
        boolean z14 = !((AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M())).resolveExperimentAndLog(EnumC78671a.f322404I2.getId()).isControl();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z14;
    }

    /* renamed from: X */
    public static final boolean m94859X(DatesSelected datesSelected, @NotNull Selection newSelection) {
        Intrinsics.checkNotNullParameter(newSelection, "newSelection");
        return (Intrinsics.m123810e(datesSelected != null ? datesSelected.getStartDate() : null, CollectionsKt.firstOrNull(newSelection.m72622b())) && Intrinsics.m123810e(datesSelected != null ? datesSelected.getEndDate() : null, CollectionsKt.m123306I0(newSelection.m72622b()))) ? false : true;
    }

    /* renamed from: Y */
    public static final LocalDate m94860Y(DateInput dateInput) {
        LocalDate localDateOf = LocalDate.of(dateInput.getYear(), dateInput.getMonth(), dateInput.getDay());
        Intrinsics.checkNotNullExpressionValue(localDateOf, "of(...)");
        return localDateOf;
    }

    /* renamed from: Z */
    public static final void m94861Z(List<PropertyRatesDateSelectorData.Day> list, InterfaceC74589u interfaceC74589u, String str, PropertySearchCriteriaInput propertySearchCriteriaInput, InterfaceC74590v interfaceC74590v, List<PropertyRatesDateSelectorData.AnalyticsPayload> list2) {
        if (list != null) {
            C34197a.m101906h(interfaceC74590v, list2);
            C34197a.m101905g(interfaceC74590v);
            return;
        }
        String strM130387f = C41399e.m130387f("\n                        No PropertyRateDateSelector found for propertyId: " + str + " \n                        and searchCriteria: " + propertySearchCriteriaInput + "\"\n            ");
        String strLineSeparator = System.lineSeparator();
        Intrinsics.checkNotNullExpressionValue(strLineSeparator, "lineSeparator(...)");
        C89027h.m279699f(interfaceC74589u, "PropertyRateDateSelector", C41405k.m130407J(strM130387f, strLineSeparator, "", false, 4, null), null, 4, null);
        C34197a.m101904f(interfaceC74590v, null, 1, null);
    }

    /* renamed from: m */
    public static final void m94874m(@NotNull final String disclaimer, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(disclaimer, "disclaimer");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-617327979);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(disclaimer) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-617327979, i15, -1, "com.eg.shareduicomponents.lodging.propertyRateDateSelector.DateSelectorAttributesAlertDialog (PropertyRateDateSelector.kt:593)");
            }
            C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            Modifier modifierM7350m = C1998d1.m7350m(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null);
            interfaceC3048aMo12172C.mo12271u(1776703193);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: hf2.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C32039r.m94875n((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM7350m, false, (Function1) objMo12199O, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7421b, bVarM12804g, interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241498f);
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
            C18465v0.m46468a(disclaimer, new AbstractC52073a.b(EnumC52076d.f208148e, null, C33519j.INSTANCE.m99525a(), null, 10, null), null, 0, 3, null, interfaceC3048aMo12172C, (i15 & 14) | 24576 | (AbstractC52073a.b.f208126f << 3), 44);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hf2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32039r.m94876o(disclaimer, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m94875n(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241666u0(semantics, "Lowest price in the past 24 hours");
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m94876o(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m94874m(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:205:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012e  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m94877p(androidx.compose.p019ui.Modifier r30, boolean r31, @org.jetbrains.annotations.NotNull final java.util.Map<java.lang.String, hf2.C32024c> r32, final hf2.DatesSelected r33, final long r34, long r36, @org.jetbrains.annotations.NotNull final ja3.EnumC36354b r38, java.lang.String r39, java.lang.String r40, java.util.List<sy.PropertyRatesDateSelectorData.AnalyticsPayload> r41, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super hf2.AbstractC32026e, kotlin.Unit> r42, androidx.compose.runtime.InterfaceC3048a r43, final int r44, final int r45, final int r46) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1009
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hf2.C32039r.m94877p(androidx.compose.ui.Modifier, boolean, java.util.Map, hf2.a, long, long, ja3.b, java.lang.String, java.lang.String, java.util.List, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:196:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x011c  */
    /* JADX WARN: Type inference failed for: r0v21, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v22, types: [T, java.util.List] */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m94878q(@org.jetbrains.annotations.NotNull final md0.ContextInput r26, androidx.compose.p019ui.Modifier r27, @org.jetbrains.annotations.NotNull final java.lang.String r28, md0.DateRangeInput r29, md0.PropertySearchCriteriaInput r30, long r31, wz2.EnumC81214a r33, uz2.EnumC76865f r34, vz2.AbstractC78634e r35, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super hf2.AbstractC32026e, kotlin.Unit> r36, androidx.compose.runtime.InterfaceC3048a r37, final int r38, final int r39) {
        /*
            Method dump skipped, instructions count: 966
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hf2.C32039r.m94878q(md0.u40, androidx.compose.ui.Modifier, java.lang.String, md0.lc0, md0.w23, long, wz2.a, uz2.f, vz2.e, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: r */
    public static final Unit m94879r(ContextInput contextInput, Modifier modifier, String str, DateRangeInput dateRangeInput, PropertySearchCriteriaInput propertySearchCriteriaInput, long j14, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m94878q(contextInput, modifier, str, dateRangeInput, propertySearchCriteriaInput, j14, enumC81214a, enumC76865f, abstractC78634e, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m94880s(InterfaceC74590v interfaceC74590v, List list, Function1 function1, EnumC43619c playbackSection) {
        Intrinsics.checkNotNullParameter(playbackSection, "playbackSection");
        m94856U(playbackSection, interfaceC74590v, list, function1);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m94881t(Function1 function1, InterfaceC24583d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(new AbstractC32026e.OnDatesSubmitted(it));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m94882u(Modifier modifier, boolean z14, Map map, DatesSelected datesSelected, long j14, long j15, EnumC36354b enumC36354b, String str, String str2, List list, Function1 function1, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) throws Resources.NotFoundException {
        m94877p(modifier, z14, map, datesSelected, j14, j15, enumC36354b, str, str2, list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m94883v(ContextInput contextInput, Modifier modifier, String str, DateRangeInput dateRangeInput, PropertySearchCriteriaInput propertySearchCriteriaInput, long j14, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m94878q(contextInput, modifier, str, dateRangeInput, propertySearchCriteriaInput, j14, enumC81214a, enumC76865f, abstractC78634e, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m94884w(DatesSelected datesSelected, InterfaceC24583d interfaceC24583d, Map map, InterfaceC74590v interfaceC74590v, List list, Function1 function1) {
        m94855T(datesSelected, interfaceC24583d.getSelection(), map, interfaceC74590v, list, function1);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m94885x(@NotNull final InterfaceC53449i1<Boolean> dialogVisible, @NotNull final String validationDialog, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(dialogVisible, "dialogVisible");
        Intrinsics.checkNotNullParameter(validationDialog, "validationDialog");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1943481949);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(dialogVisible) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(validationDialog) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1943481949, i15, -1, "com.eg.shareduicomponents.lodging.propertyRateDateSelector.ValidationDialog (PropertyRateDateSelector.kt:432)");
            }
            if (dialogVisible.getValue().booleanValue()) {
                interfaceC3048aMo12172C.mo12271u(1287937466);
                int i16 = i15 & 14;
                boolean z14 = i16 == 4;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: hf2.o
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C32039r.m94886y(dialogVisible);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                AndroidDialog_androidKt.m15483a((Function0) objMo12199O, null, C76975c.m241308e(-960116523, true, new c(validationDialog), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 384, 2);
                Boolean bool = Boolean.TRUE;
                interfaceC3048aMo12172C.mo12271u(1287979334);
                boolean z15 = i16 == 4;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new d(dialogVisible, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(bool, (Function2) objMo12199O2, interfaceC3048aMo12172C, 6);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hf2.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32039r.m94887z(dialogVisible, validationDialog, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m94886y(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m94887z(InterfaceC53449i1 interfaceC53449i1, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m94885x(interfaceC53449i1, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
