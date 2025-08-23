package qa3;

import ac3.AbstractC0653a;
import android.content.Context;
import android.content.res.Resources;
import android.text.format.DateFormat;
import android.view.View;
import androidx.compose.foundation.C1882e;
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
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import bc3.C6361b;
import cc3.EnumC7844b;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21585p;
import du3.C23268a;
import ec3.C24584e;
import ec3.InterfaceC24583d;
import ec3.Selection;
import gc3.EGDSCalendarNavigationAttributes;
import ik3.C34874g;
import ik3.PagerState;
import io.ably.lib.transport.Defaults;
import ja3.C36353a;
import ja3.EnumC36354b;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Locale;
import jb3.C36375d;
import jr3.C37921a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53482q;
import kotlin.C53493s2;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import lc3.AbstractC43620d;
import lc3.C43618b;
import lc3.EGDSDateSelectorAttributes;
import lc3.EnumC43619c;
import org.jetbrains.annotations.NotNull;
import p002a0.C0009e;
import p002a0.C0015k;
import p002a0.InterfaceC0016l;
import p396l2.C42759h;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.C77036u;
import p659v1.InterfaceC77038w;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;
import zb3.C87070f;
import zb3.DatesAccessibilityLabels;
import zb3.EGDSCalendarAttributes;
import zb3.EGDSCalendarDates;

/* compiled from: EGDSDateSelector.kt */
@Metadata(m122959d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\u001aÏ\u0001\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n28\b\u0002\u0010\u0013\u001a2\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\f2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u00162\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00120\u00162\u0014\b\u0002\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00120\u00192\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00120\u0019H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a×\u0001\u0010!\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n28\b\u0002\u0010\u0013\u001a2\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\f2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u00162\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00120\u00162\u0014\b\u0002\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00120\u00192\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00120\u0019H\u0007¢\u0006\u0004\b!\u0010\"\u001a+\u0010)\u001a\u00020\u00122\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'H\u0002¢\u0006\u0004\b)\u0010*\u001a\u001f\u0010+\u001a\u00020\u00122\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0003¢\u0006\u0004\b+\u0010,\u001aQ\u0010-\u001a\u00020\u00122\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00120\u00192\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u0016H\u0003¢\u0006\u0004\b-\u0010.\u001a\u0013\u00100\u001a\u00020/*\u00020\u0002H\u0003¢\u0006\u0004\b0\u00101\u001aO\u00104\u001a\u00020\u00142\u0006\u00103\u001a\u00020226\u0010\u0013\u001a2\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\fH\u0007¢\u0006\u0004\b4\u00105\u001a\u0099\u0001\u00106\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u000b\u001a\u00020\n2\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00120\u00162\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00120\u00192\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u00162\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00120\u0019H\u0003¢\u0006\u0004\b6\u00107\u001a;\u00108\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00120\u00192\u0006\u0010\u0015\u001a\u00020\u0014H\u0003¢\u0006\u0004\b8\u00109\u001a;\u0010<\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00120\u00192\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010;\u001a\u00020:H\u0003¢\u0006\u0004\b<\u0010=\u001a\u001b\u0010>\u001a\u00020\n*\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b>\u0010?\u001a;\u0010@\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00120\u00192\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010;\u001a\u00020:H\u0003¢\u0006\u0004\b@\u0010=\u001a#\u0010C\u001a\u00020\n*\u00020\n2\u0006\u0010A\u001a\u0002022\u0006\u0010B\u001a\u00020:H\u0002¢\u0006\u0004\bC\u0010D\u001aK\u0010H\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010F\u001a\u00020E2\u0006\u0010G\u001a\u00020E2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00120\u00192\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\bH\u0010I\u001a/\u0010K\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010J\u001a\u00020E2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\bK\u0010L\u001aw\u0010V\u001a\u00020\u00122\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010M\u001a\u0002022\b\b\u0002\u0010J\u001a\u00020E2\b\b\u0002\u0010N\u001a\u00020E2\n\b\u0002\u0010P\u001a\u0004\u0018\u00010O2\b\b\u0002\u0010Q\u001a\u00020E2\u000e\b\u0002\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00120\u00162\b\b\u0002\u0010T\u001a\u00020S2\b\b\u0002\u0010U\u001a\u000202H\u0003¢\u0006\u0004\bV\u0010W\u001a\u0017\u0010Z\u001a\u00020Y2\u0006\u0010X\u001a\u000202H\u0003¢\u0006\u0004\bZ\u0010[\u001a9\u0010]\u001a\u00020E2\u0006\u0010T\u001a\u00020S2\u0006\u0010X\u001a\u0002022\b\u0010P\u001a\u0004\u0018\u00010O2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\\\u001a\u000202H\u0003¢\u0006\u0004\b]\u0010^\u001a\u001f\u0010a\u001a\u00020E2\u0006\u0010T\u001a\u00020S2\u0006\u0010`\u001a\u00020_H\u0003¢\u0006\u0004\ba\u0010b\u001a\u0017\u0010d\u001a\u00020E2\u0006\u0010c\u001a\u00020\u0014H\u0002¢\u0006\u0004\bd\u0010e\u001a\u0017\u0010f\u001a\u00020E2\u0006\u0010c\u001a\u00020\u0014H\u0002¢\u0006\u0004\bf\u0010e\u001a\u0017\u0010i\u001a\n h*\u0004\u0018\u00010g0gH\u0002¢\u0006\u0004\bi\u0010j\u001a\u0017\u0010l\u001a\u00020k2\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\bl\u0010m¨\u0006z²\u0006\u000e\u0010n\u001a\u0002028\n@\nX\u008a\u008e\u0002²\u0006\f\u0010o\u001a\u0002028\nX\u008a\u0084\u0002²\u0006\f\u0010p\u001a\u0002028\nX\u008a\u0084\u0002²\u0006\f\u0010q\u001a\u0002028\nX\u008a\u0084\u0002²\u0006\u000e\u0010r\u001a\u0002028\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010s\u001a\u0002028\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010t\u001a\u0002028\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010u\u001a\u00020E8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010v\u001a\u00020E8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010x\u001a\u00020w8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010y\u001a\u0002028\nX\u008a\u0084\u0002"}, m122960d2 = {"Lzb3/g;", "dates", "Lzb3/e;", "calendarAttributes", "Lbc3/b;", "scroller", "Lgc3/a;", "calendarNavigationAttributes", "Llc3/a;", "dateSelectorAttributes", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function2;", "Lec3/c;", "Lkotlin/ParameterName;", "name", "oldSelection", "newSelection", "", "onSelectionChanged", "Lec3/d;", "selectionState", "Lkotlin/Function0;", "onSheetDismissed", "onFirstLaunch", "Lkotlin/Function1;", "Llc3/c;", "onPlaybackSelected", "selectedDates", "r", "(Lzb3/g;Lzb3/e;Lbc3/b;Lgc3/a;Llc3/a;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lec3/d;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "Lik3/f;", "pagerState", "s", "(Lzb3/g;Lzb3/e;Lbc3/b;Lik3/f;Lgc3/a;Llc3/a;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lec3/d;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "Landroid/content/Context;", "context", "Landroid/view/View;", "view", "Lqa3/a;", "autoSubmit", "O", "(Landroid/content/Context;Landroid/view/View;Lqa3/a;)V", "Q", "(Landroid/content/Context;Landroid/view/View;Landroidx/compose/runtime/a;I)V", "T", "(Landroid/content/Context;Landroid/view/View;Llc3/a;Lec3/d;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Ll2/h;", "b0", "(Lzb3/e;Landroidx/compose/runtime/a;I)F", "", "isSingle", "U", "(ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)Lec3/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lzb3/g;Lzb3/e;Lbc3/b;Lik3/f;Lgc3/a;Llc3/a;Lec3/d;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "d", "(Llc3/a;Lzb3/e;Lkotlin/jvm/functions/Function1;Lec3/d;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/focus/y;", "footerFocusRequester", "t", "(Llc3/a;Lkotlin/jvm/functions/Function1;Lec3/d;Landroidx/compose/ui/focus/y;Landroidx/compose/runtime/a;I)V", "a0", "(Landroidx/compose/ui/Modifier;Llc3/a;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;", Defaults.ABLY_VERSION_PARAM, "shouldAttach", "focusRequester", "R", "(Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/focus/y;)Landroidx/compose/ui/Modifier;", "", "startPlaceholder", "endPlaceholder", "e", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lec3/d;Lzb3/e;Landroidx/compose/runtime/a;I)V", "placeholder", "A", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lec3/d;Lzb3/e;Landroidx/compose/runtime/a;I)V", "focused", "inputValue", "Ljava/time/LocalDate;", "date", "testTag", "onClick", "Lqa3/c;", "playbackType", "enabled", "y", "(Landroidx/compose/ui/Modifier;Lzb3/e;ZLjava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lqa3/c;ZLandroidx/compose/runtime/a;II)V", "hasInputText", "Landroidx/compose/ui/graphics/Color;", "W", "(ZLandroidx/compose/runtime/a;I)J", "isEndDateClickable", "Z", "(Lqa3/c;ZLjava/time/LocalDate;Lzb3/e;ZLandroidx/compose/runtime/a;I)Ljava/lang/String;", "Lzb3/d;", "datesAccessibilityLabels", "Y", "(Lqa3/c;Lzb3/d;Landroidx/compose/runtime/a;I)Ljava/lang/String;", "selection", "c0", "(Lec3/d;)Ljava/lang/String;", "V", "Ljava/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "X", "()Ljava/time/format/DateTimeFormatter;", "Landroidx/compose/foundation/layout/f1;", "S", "(Llc3/a;Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/layout/f1;", "firstCreated", "isAlertContentFocused", "isSubmitButtonFocused", "isClearButtonFocused", "focusStart", "focusEnd", "manualFocus", "startDateFormatted", "endDateFormatted", "", "oldSizeHash", "isFocused", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qa3.b */
/* loaded from: classes7.dex */
public final class C62169b {

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qa3.b$a */
    public static final class a extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final a f247245d = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qa3.b$a0 */
    public static final class a0 extends Lambda implements Function1<EnumC43619c, Unit> {

        /* renamed from: d */
        public static final a0 f247246d = new a0();

        public a0() {
            super(1);
        }

        /* renamed from: a */
        public final void m193739a(@NotNull EnumC43619c it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(EnumC43619c enumC43619c) {
            m193739a(enumC43619c);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qa3.b$b */
    public static final class b extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final b f247247d = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qa3.b$b0 */
    public static final class b0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSCalendarDates f247248d;

        /* renamed from: e */
        public final /* synthetic */ EGDSCalendarAttributes f247249e;

        /* renamed from: f */
        public final /* synthetic */ C6361b f247250f;

        /* renamed from: g */
        public final /* synthetic */ EGDSCalendarNavigationAttributes f247251g;

        /* renamed from: h */
        public final /* synthetic */ EGDSDateSelectorAttributes f247252h;

        /* renamed from: i */
        public final /* synthetic */ Modifier f247253i;

        /* renamed from: j */
        public final /* synthetic */ Function2<Selection, Selection, Unit> f247254j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC24583d f247255k;

        /* renamed from: l */
        public final /* synthetic */ Function0<Unit> f247256l;

        /* renamed from: m */
        public final /* synthetic */ Function0<Unit> f247257m;

        /* renamed from: n */
        public final /* synthetic */ Function1<EnumC43619c, Unit> f247258n;

        /* renamed from: o */
        public final /* synthetic */ Function1<InterfaceC24583d, Unit> f247259o;

        /* renamed from: p */
        public final /* synthetic */ int f247260p;

        /* renamed from: q */
        public final /* synthetic */ int f247261q;

        /* renamed from: r */
        public final /* synthetic */ int f247262r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b0(EGDSCalendarDates eGDSCalendarDates, EGDSCalendarAttributes eGDSCalendarAttributes, C6361b c6361b, EGDSCalendarNavigationAttributes eGDSCalendarNavigationAttributes, EGDSDateSelectorAttributes eGDSDateSelectorAttributes, Modifier modifier, Function2<? super Selection, ? super Selection, Unit> function2, InterfaceC24583d interfaceC24583d, Function0<Unit> function0, Function0<Unit> function02, Function1<? super EnumC43619c, Unit> function1, Function1<? super InterfaceC24583d, Unit> function12, int i14, int i15, int i16) {
            super(2);
            this.f247248d = eGDSCalendarDates;
            this.f247249e = eGDSCalendarAttributes;
            this.f247250f = c6361b;
            this.f247251g = eGDSCalendarNavigationAttributes;
            this.f247252h = eGDSDateSelectorAttributes;
            this.f247253i = modifier;
            this.f247254j = function2;
            this.f247255k = interfaceC24583d;
            this.f247256l = function0;
            this.f247257m = function02;
            this.f247258n = function1;
            this.f247259o = function12;
            this.f247260p = i14;
            this.f247261q = i15;
            this.f247262r = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            C62169b.m193730r(this.f247248d, this.f247249e, this.f247250f, this.f247251g, this.f247252h, this.f247253i, this.f247254j, this.f247255k, this.f247256l, this.f247257m, this.f247258n, this.f247259o, interfaceC3048a, C53512x1.m167679a(this.f247260p | 1), C53512x1.m167679a(this.f247261q), this.f247262r);
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qa3.b$c */
    public static final class c extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f247263d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Function0<Unit> function0) {
            super(0);
            this.f247263d = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f247263d.invoke();
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qa3.b$c0 */
    public static final class c0 extends Lambda implements Function2<Selection, Selection, Unit> {

        /* renamed from: d */
        public static final c0 f247264d = new c0();

        public c0() {
            super(2);
        }

        /* renamed from: a */
        public final void m193740a(@NotNull Selection selection, @NotNull Selection selection2) {
            Intrinsics.checkNotNullParameter(selection, "<anonymous parameter 0>");
            Intrinsics.checkNotNullParameter(selection2, "<anonymous parameter 1>");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Selection selection, Selection selection2) {
            m193740a(selection, selection2);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: qa3.b$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f247265d;

        /* renamed from: e */
        public final /* synthetic */ EGDSDateSelectorAttributes f247266e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC24583d f247267f;

        /* renamed from: g */
        public final /* synthetic */ EGDSCalendarAttributes f247268g;

        /* renamed from: h */
        public final /* synthetic */ EGDSCalendarNavigationAttributes f247269h;

        /* renamed from: i */
        public final /* synthetic */ EGDSCalendarDates f247270i;

        /* renamed from: j */
        public final /* synthetic */ C6361b f247271j;

        /* renamed from: k */
        public final /* synthetic */ PagerState f247272k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Modifier modifier, EGDSDateSelectorAttributes eGDSDateSelectorAttributes, InterfaceC24583d interfaceC24583d, EGDSCalendarAttributes eGDSCalendarAttributes, EGDSCalendarNavigationAttributes eGDSCalendarNavigationAttributes, EGDSCalendarDates eGDSCalendarDates, C6361b c6361b, PagerState pagerState) {
            super(2);
            this.f247265d = modifier;
            this.f247266e = eGDSDateSelectorAttributes;
            this.f247267f = interfaceC24583d;
            this.f247268g = eGDSCalendarAttributes;
            this.f247269h = eGDSCalendarNavigationAttributes;
            this.f247270i = eGDSCalendarDates;
            this.f247271j = c6361b;
            this.f247272k = pagerState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1724460669, i14, -1, "com.expediagroup.egds.components.core.composables.dateSelector.DateSelectorContent.<anonymous>.<anonymous>.<anonymous> (EGDSDateSelector.kt:483)");
            }
            C36353a.m108734a(this.f247267f, this.f247268g, this.f247269h, C1998d1.m7347j(C2043r1.m7573h(this.f247265d, 0.0f, 1, null), C62169b.m193702S(this.f247266e, interfaceC3048a, 0)), this.f247270i, this.f247271j, this.f247272k, interfaceC3048a, 32768, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qa3.b$d0 */
    public static final class d0 extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final d0 f247273d = new d0();

        public d0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qa3.b$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSCalendarDates f247274d;

        /* renamed from: e */
        public final /* synthetic */ EGDSCalendarAttributes f247275e;

        /* renamed from: f */
        public final /* synthetic */ C6361b f247276f;

        /* renamed from: g */
        public final /* synthetic */ PagerState f247277g;

        /* renamed from: h */
        public final /* synthetic */ EGDSCalendarNavigationAttributes f247278h;

        /* renamed from: i */
        public final /* synthetic */ EGDSDateSelectorAttributes f247279i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC24583d f247280j;

        /* renamed from: k */
        public final /* synthetic */ Modifier f247281k;

        /* renamed from: l */
        public final /* synthetic */ Function0<Unit> f247282l;

        /* renamed from: m */
        public final /* synthetic */ Function1<EnumC43619c, Unit> f247283m;

        /* renamed from: n */
        public final /* synthetic */ Function0<Unit> f247284n;

        /* renamed from: o */
        public final /* synthetic */ Function1<InterfaceC24583d, Unit> f247285o;

        /* renamed from: p */
        public final /* synthetic */ int f247286p;

        /* renamed from: q */
        public final /* synthetic */ int f247287q;

        /* renamed from: r */
        public final /* synthetic */ int f247288r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(EGDSCalendarDates eGDSCalendarDates, EGDSCalendarAttributes eGDSCalendarAttributes, C6361b c6361b, PagerState pagerState, EGDSCalendarNavigationAttributes eGDSCalendarNavigationAttributes, EGDSDateSelectorAttributes eGDSDateSelectorAttributes, InterfaceC24583d interfaceC24583d, Modifier modifier, Function0<Unit> function0, Function1<? super EnumC43619c, Unit> function1, Function0<Unit> function02, Function1<? super InterfaceC24583d, Unit> function12, int i14, int i15, int i16) {
            super(2);
            this.f247274d = eGDSCalendarDates;
            this.f247275e = eGDSCalendarAttributes;
            this.f247276f = c6361b;
            this.f247277g = pagerState;
            this.f247278h = eGDSCalendarNavigationAttributes;
            this.f247279i = eGDSDateSelectorAttributes;
            this.f247280j = interfaceC24583d;
            this.f247281k = modifier;
            this.f247282l = function0;
            this.f247283m = function1;
            this.f247284n = function02;
            this.f247285o = function12;
            this.f247286p = i14;
            this.f247287q = i15;
            this.f247288r = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            C62169b.m193710a(this.f247274d, this.f247275e, this.f247276f, this.f247277g, this.f247278h, this.f247279i, this.f247280j, this.f247281k, this.f247282l, this.f247283m, this.f247284n, this.f247285o, interfaceC3048a, C53512x1.m167679a(this.f247286p | 1), C53512x1.m167679a(this.f247287q), this.f247288r);
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qa3.b$e0 */
    public static final class e0 extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final e0 f247289d = new e0();

        public e0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qa3.b$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSDateSelectorAttributes f247290d;

        /* renamed from: e */
        public final /* synthetic */ EGDSCalendarAttributes f247291e;

        /* renamed from: f */
        public final /* synthetic */ Function1<EnumC43619c, Unit> f247292f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC24583d f247293g;

        /* renamed from: h */
        public final /* synthetic */ int f247294h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(EGDSDateSelectorAttributes eGDSDateSelectorAttributes, EGDSCalendarAttributes eGDSCalendarAttributes, Function1<? super EnumC43619c, Unit> function1, InterfaceC24583d interfaceC24583d, int i14) {
            super(2);
            this.f247290d = eGDSDateSelectorAttributes;
            this.f247291e = eGDSCalendarAttributes;
            this.f247292f = function1;
            this.f247293g = interfaceC24583d;
            this.f247294h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            C62169b.m193716d(this.f247290d, this.f247291e, this.f247292f, this.f247293g, interfaceC3048a, C53512x1.m167679a(this.f247294h | 1));
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qa3.b$f0 */
    public static final class f0 extends Lambda implements Function1<EnumC43619c, Unit> {

        /* renamed from: d */
        public static final f0 f247295d = new f0();

        public f0() {
            super(1);
        }

        /* renamed from: a */
        public final void m193741a(@NotNull EnumC43619c it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(EnumC43619c enumC43619c) {
            m193741a(enumC43619c);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qa3.b$g */
    public static final class g extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC24583d f247296d;

        /* renamed from: e */
        public final /* synthetic */ Function1<EnumC43619c, Unit> f247297e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f247298f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f247299g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f247300h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(InterfaceC24583d interfaceC24583d, Function1<? super EnumC43619c, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12, InterfaceC53449i1<Boolean> interfaceC53449i13) {
            super(0);
            this.f247296d = interfaceC24583d;
            this.f247297e = function1;
            this.f247298f = interfaceC53449i1;
            this.f247299g = interfaceC53449i12;
            this.f247300h = interfaceC53449i13;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C62169b.m193723k(this.f247298f, true);
            C62169b.m193719g(this.f247299g, true);
            C62169b.m193721i(this.f247300h, false);
            this.f247296d.mo72604f(true);
            this.f247296d.mo72607i(false);
            this.f247297e.invoke(EnumC43619c.f174683d);
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qa3.b$g0 */
    public static final class g0 extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSDateSelectorAttributes f247301d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC24583d f247302e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g0(EGDSDateSelectorAttributes eGDSDateSelectorAttributes, InterfaceC24583d interfaceC24583d) {
            super(0);
            this.f247301d = eGDSDateSelectorAttributes;
            this.f247302e = interfaceC24583d;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f247301d.m137024b().invoke(this.f247302e);
            this.f247302e.mo72601c();
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qa3.b$h */
    public static final class h extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC24583d f247303d;

        /* renamed from: e */
        public final /* synthetic */ Function1<EnumC43619c, Unit> f247304e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f247305f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f247306g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f247307h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(InterfaceC24583d interfaceC24583d, Function1<? super EnumC43619c, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12, InterfaceC53449i1<Boolean> interfaceC53449i13) {
            super(0);
            this.f247303d = interfaceC24583d;
            this.f247304e = function1;
            this.f247305f = interfaceC53449i1;
            this.f247306g = interfaceC53449i12;
            this.f247307h = interfaceC53449i13;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C62169b.m193723k(this.f247305f, this.f247303d.getSelection().m72622b().size() != 1);
            if (C62169b.m193722j(this.f247305f)) {
                C62169b.m193719g(this.f247306g, false);
                C62169b.m193721i(this.f247307h, true);
            }
            this.f247303d.mo72604f(false);
            this.f247303d.mo72607i(true);
            this.f247304e.invoke(EnumC43619c.f174684e);
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: qa3.b$h0 */
    public static final class h0 extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f247308d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h0(String str) {
            super(1);
            this.f247308d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241598D0(semantics, true);
            C77035t.m241632d0(semantics, this.f247308d);
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qa3.b$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f247309d;

        /* renamed from: e */
        public final /* synthetic */ String f247310e;

        /* renamed from: f */
        public final /* synthetic */ String f247311f;

        /* renamed from: g */
        public final /* synthetic */ Function1<EnumC43619c, Unit> f247312g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC24583d f247313h;

        /* renamed from: i */
        public final /* synthetic */ EGDSCalendarAttributes f247314i;

        /* renamed from: j */
        public final /* synthetic */ int f247315j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(Modifier modifier, String str, String str2, Function1<? super EnumC43619c, Unit> function1, InterfaceC24583d interfaceC24583d, EGDSCalendarAttributes eGDSCalendarAttributes, int i14) {
            super(2);
            this.f247309d = modifier;
            this.f247310e = str;
            this.f247311f = str2;
            this.f247312g = function1;
            this.f247313h = interfaceC24583d;
            this.f247314i = eGDSCalendarAttributes;
            this.f247315j = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            C62169b.m193717e(this.f247309d, this.f247310e, this.f247311f, this.f247312g, this.f247313h, this.f247314i, interfaceC3048a, C53512x1.m167679a(this.f247315j | 1));
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qa3.b$i0 */
    public static final class i0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSDateSelectorAttributes f247316d;

        /* renamed from: e */
        public final /* synthetic */ Function1<InterfaceC24583d, Unit> f247317e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC24583d f247318f;

        /* renamed from: g */
        public final /* synthetic */ C3143y f247319g;

        /* renamed from: h */
        public final /* synthetic */ int f247320h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i0(EGDSDateSelectorAttributes eGDSDateSelectorAttributes, Function1<? super InterfaceC24583d, Unit> function1, InterfaceC24583d interfaceC24583d, C3143y c3143y, int i14) {
            super(2);
            this.f247316d = eGDSDateSelectorAttributes;
            this.f247317e = function1;
            this.f247318f = interfaceC24583d;
            this.f247319g = c3143y;
            this.f247320h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            C62169b.m193732t(this.f247316d, this.f247317e, this.f247318f, this.f247319g, interfaceC3048a, C53512x1.m167679a(this.f247320h | 1));
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ln0/i1;", "", "g", "()Ln0/i1;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: qa3.b$j */
    public static final class j extends Lambda implements Function0<InterfaceC53449i1<Boolean>> {

        /* renamed from: d */
        public static final j f247321d = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53449i1<Boolean> invoke() {
            return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qa3.b$j0 */
    public static final class j0 extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Context f247322d;

        /* renamed from: e */
        public final /* synthetic */ View f247323e;

        /* renamed from: f */
        public final /* synthetic */ Function1<InterfaceC24583d, Unit> f247324f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC24583d f247325g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j0(Context context, View view, Function1<? super InterfaceC24583d, Unit> function1, InterfaceC24583d interfaceC24583d) {
            super(0);
            this.f247322d = context;
            this.f247323e = view;
            this.f247324f = function1;
            this.f247325g = interfaceC24583d;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C62169b.m193699P(this.f247322d, this.f247323e, null, 4, null);
            this.f247324f.invoke(this.f247325g);
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ln0/i1;", "", "g", "()Ln0/i1;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: qa3.b$k */
    public static final class k extends Lambda implements Function0<InterfaceC53449i1<Boolean>> {

        /* renamed from: d */
        public static final k f247326d = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53449i1<Boolean> invoke() {
            return C53513x2.m167685f(Boolean.TRUE, null, 2, null);
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qa3.b$k0 */
    public static final class k0 extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSDateSelectorAttributes f247327d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC24583d f247328e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k0(EGDSDateSelectorAttributes eGDSDateSelectorAttributes, InterfaceC24583d interfaceC24583d) {
            super(0);
            this.f247327d = eGDSDateSelectorAttributes;
            this.f247328e = interfaceC24583d;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f247327d.m137024b().invoke(this.f247328e);
            this.f247328e.mo72601c();
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ln0/i1;", "", "g", "()Ln0/i1;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: qa3.b$l */
    public static final class l extends Lambda implements Function0<InterfaceC53449i1<Boolean>> {

        /* renamed from: d */
        public static final l f247329d = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53449i1<Boolean> invoke() {
            return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qa3.b$l0 */
    public static final class l0 extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Context f247330d;

        /* renamed from: e */
        public final /* synthetic */ View f247331e;

        /* renamed from: f */
        public final /* synthetic */ Function1<InterfaceC24583d, Unit> f247332f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC24583d f247333g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public l0(Context context, View view, Function1<? super InterfaceC24583d, Unit> function1, InterfaceC24583d interfaceC24583d) {
            super(0);
            this.f247330d = context;
            this.f247331e = view;
            this.f247332f = function1;
            this.f247333g = interfaceC24583d;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C62169b.m193699P(this.f247330d, this.f247331e, null, 4, null);
            this.f247332f.invoke(this.f247333g);
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: qa3.b$m */
    public static final class m extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final m f247334d = new m();

        public m() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77036u.m241678a(semantics, true);
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qa3.b$m0 */
    public static final class m0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSDateSelectorAttributes f247335d;

        /* renamed from: e */
        public final /* synthetic */ Function1<InterfaceC24583d, Unit> f247336e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC24583d f247337f;

        /* renamed from: g */
        public final /* synthetic */ C3143y f247338g;

        /* renamed from: h */
        public final /* synthetic */ int f247339h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public m0(EGDSDateSelectorAttributes eGDSDateSelectorAttributes, Function1<? super InterfaceC24583d, Unit> function1, InterfaceC24583d interfaceC24583d, C3143y c3143y, int i14) {
            super(2);
            this.f247335d = eGDSDateSelectorAttributes;
            this.f247336e = function1;
            this.f247337f = interfaceC24583d;
            this.f247338g = c3143y;
            this.f247339h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C62169b.m193734v(this.f247335d, this.f247336e, this.f247337f, this.f247338g, interfaceC3048a, C53512x1.m167679a(this.f247339h | 1));
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qa3.b$n */
    public static final class n extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Context f247340d;

        /* renamed from: e */
        public final /* synthetic */ View f247341e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f247342f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(Context context, View view, Function0<Unit> function0) {
            super(0);
            this.f247340d = context;
            this.f247341e = view;
            this.f247342f = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C62169b.m193699P(this.f247340d, this.f247341e, null, 4, null);
            this.f247342f.invoke();
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qa3.b$n0 */
    public static final class n0 extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final n0 f247343d = new n0();

        public n0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: qa3.b$o */
    public static final class o extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSCalendarDates f247344d;

        /* renamed from: e */
        public final /* synthetic */ EGDSCalendarAttributes f247345e;

        /* renamed from: f */
        public final /* synthetic */ C6361b f247346f;

        /* renamed from: g */
        public final /* synthetic */ PagerState f247347g;

        /* renamed from: h */
        public final /* synthetic */ EGDSCalendarNavigationAttributes f247348h;

        /* renamed from: i */
        public final /* synthetic */ EGDSDateSelectorAttributes f247349i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC24583d f247350j;

        /* renamed from: k */
        public final /* synthetic */ Modifier f247351k;

        /* renamed from: l */
        public final /* synthetic */ Function0<Unit> f247352l;

        /* renamed from: m */
        public final /* synthetic */ Function1<EnumC43619c, Unit> f247353m;

        /* renamed from: n */
        public final /* synthetic */ Function0<Unit> f247354n;

        /* renamed from: o */
        public final /* synthetic */ Function1<InterfaceC24583d, Unit> f247355o;

        /* compiled from: EGDSDateSelector.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lec3/d;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lec3/d;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: qa3.b$o$a */
        public static final class a extends Lambda implements Function1<InterfaceC24583d, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function1<InterfaceC24583d, Unit> f247356d;

            /* renamed from: e */
            public final /* synthetic */ Function0<Unit> f247357e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super InterfaceC24583d, Unit> function1, Function0<Unit> function0) {
                super(1);
                this.f247356d = function1;
                this.f247357e = function0;
            }

            /* renamed from: a */
            public final void m193745a(@NotNull InterfaceC24583d it) {
                Intrinsics.checkNotNullParameter(it, "it");
                this.f247356d.invoke(it);
                this.f247357e.invoke();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC24583d interfaceC24583d) {
                m193745a(interfaceC24583d);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public o(EGDSCalendarDates eGDSCalendarDates, EGDSCalendarAttributes eGDSCalendarAttributes, C6361b c6361b, PagerState pagerState, EGDSCalendarNavigationAttributes eGDSCalendarNavigationAttributes, EGDSDateSelectorAttributes eGDSDateSelectorAttributes, InterfaceC24583d interfaceC24583d, Modifier modifier, Function0<Unit> function0, Function1<? super EnumC43619c, Unit> function1, Function0<Unit> function02, Function1<? super InterfaceC24583d, Unit> function12) {
            super(2);
            this.f247344d = eGDSCalendarDates;
            this.f247345e = eGDSCalendarAttributes;
            this.f247346f = c6361b;
            this.f247347g = pagerState;
            this.f247348h = eGDSCalendarNavigationAttributes;
            this.f247349i = eGDSDateSelectorAttributes;
            this.f247350j = interfaceC24583d;
            this.f247351k = modifier;
            this.f247352l = function0;
            this.f247353m = function1;
            this.f247354n = function02;
            this.f247355o = function12;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(691984275, i14, -1, "com.expediagroup.egds.components.core.composables.dateSelector.EGDSDateSelector.<anonymous> (EGDSDateSelector.kt:210)");
            }
            EGDSCalendarDates eGDSCalendarDates = this.f247344d;
            EGDSCalendarAttributes eGDSCalendarAttributes = this.f247345e;
            C6361b c6361b = this.f247346f;
            PagerState pagerState = this.f247347g;
            EGDSCalendarNavigationAttributes eGDSCalendarNavigationAttributes = this.f247348h;
            EGDSDateSelectorAttributes eGDSDateSelectorAttributes = this.f247349i;
            InterfaceC24583d interfaceC24583d = this.f247350j;
            Modifier modifier = this.f247351k;
            Function0<Unit> function0 = this.f247352l;
            Function1<EnumC43619c, Unit> function1 = this.f247353m;
            Function0<Unit> function02 = this.f247354n;
            interfaceC3048a.mo12271u(-245472533);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f247355o) | interfaceC3048a.mo12268t(this.f247354n);
            Function1<InterfaceC24583d, Unit> function12 = this.f247355o;
            Function0<Unit> function03 = this.f247354n;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(function12, function03);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C62169b.m193710a(eGDSCalendarDates, eGDSCalendarAttributes, c6361b, pagerState, eGDSCalendarNavigationAttributes, eGDSDateSelectorAttributes, interfaceC24583d, modifier, function0, function1, function02, (Function1) objMo12199O, interfaceC3048a, 8, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: qa3.b$o0 */
    public static final class o0 extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f247358d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o0(String str) {
            super(1);
            this.f247358d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, this.f247358d);
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qa3.b$p */
    public static final class p extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Context f247359d;

        /* renamed from: e */
        public final /* synthetic */ View f247360e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f247361f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(Context context, View view, Function0<Unit> function0) {
            super(0);
            this.f247359d = context;
            this.f247360e = view;
            this.f247361f = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C62169b.m193699P(this.f247359d, this.f247360e, null, 4, null);
            this.f247361f.invoke();
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qa3.b$p0 */
    public static final class p0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f247362d;

        /* renamed from: e */
        public final /* synthetic */ EGDSCalendarAttributes f247363e;

        /* renamed from: f */
        public final /* synthetic */ boolean f247364f;

        /* renamed from: g */
        public final /* synthetic */ String f247365g;

        /* renamed from: h */
        public final /* synthetic */ String f247366h;

        /* renamed from: i */
        public final /* synthetic */ LocalDate f247367i;

        /* renamed from: j */
        public final /* synthetic */ String f247368j;

        /* renamed from: k */
        public final /* synthetic */ Function0<Unit> f247369k;

        /* renamed from: l */
        public final /* synthetic */ EnumC62170c f247370l;

        /* renamed from: m */
        public final /* synthetic */ boolean f247371m;

        /* renamed from: n */
        public final /* synthetic */ int f247372n;

        /* renamed from: o */
        public final /* synthetic */ int f247373o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p0(Modifier modifier, EGDSCalendarAttributes eGDSCalendarAttributes, boolean z14, String str, String str2, LocalDate localDate, String str3, Function0<Unit> function0, EnumC62170c enumC62170c, boolean z15, int i14, int i15) {
            super(2);
            this.f247362d = modifier;
            this.f247363e = eGDSCalendarAttributes;
            this.f247364f = z14;
            this.f247365g = str;
            this.f247366h = str2;
            this.f247367i = localDate;
            this.f247368j = str3;
            this.f247369k = function0;
            this.f247370l = enumC62170c;
            this.f247371m = z15;
            this.f247372n = i14;
            this.f247373o = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            C62169b.m193737y(this.f247362d, this.f247363e, this.f247364f, this.f247365g, this.f247366h, this.f247367i, this.f247368j, this.f247369k, this.f247370l, this.f247371m, interfaceC3048a, C53512x1.m167679a(this.f247372n | 1), this.f247373o);
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qa3.b$q */
    public static final class q extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Context f247374d;

        /* renamed from: e */
        public final /* synthetic */ View f247375e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f247376f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(Context context, View view, Function0<Unit> function0) {
            super(0);
            this.f247374d = context;
            this.f247375e = view;
            this.f247376f = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C62169b.m193699P(this.f247374d, this.f247375e, null, 4, null);
            this.f247376f.invoke();
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qa3.b$q0 */
    public static final class q0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f247377d;

        /* renamed from: e */
        public final /* synthetic */ String f247378e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC24583d f247379f;

        /* renamed from: g */
        public final /* synthetic */ EGDSCalendarAttributes f247380g;

        /* renamed from: h */
        public final /* synthetic */ int f247381h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q0(Modifier modifier, String str, InterfaceC24583d interfaceC24583d, EGDSCalendarAttributes eGDSCalendarAttributes, int i14) {
            super(2);
            this.f247377d = modifier;
            this.f247378e = str;
            this.f247379f = interfaceC24583d;
            this.f247380g = eGDSCalendarAttributes;
            this.f247381h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            C62169b.m193684A(this.f247377d, this.f247378e, this.f247379f, this.f247380g, interfaceC3048a, C53512x1.m167679a(this.f247381h | 1));
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: qa3.b$r */
    public static final class r extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSCalendarDates f247382d;

        /* renamed from: e */
        public final /* synthetic */ EGDSCalendarAttributes f247383e;

        /* renamed from: f */
        public final /* synthetic */ C6361b f247384f;

        /* renamed from: g */
        public final /* synthetic */ PagerState f247385g;

        /* renamed from: h */
        public final /* synthetic */ EGDSCalendarNavigationAttributes f247386h;

        /* renamed from: i */
        public final /* synthetic */ EGDSDateSelectorAttributes f247387i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC24583d f247388j;

        /* renamed from: k */
        public final /* synthetic */ Modifier f247389k;

        /* renamed from: l */
        public final /* synthetic */ Function0<Unit> f247390l;

        /* renamed from: m */
        public final /* synthetic */ Function1<EnumC43619c, Unit> f247391m;

        /* renamed from: n */
        public final /* synthetic */ Function0<Unit> f247392n;

        /* renamed from: o */
        public final /* synthetic */ Function1<InterfaceC24583d, Unit> f247393o;

        /* compiled from: EGDSDateSelector.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lec3/d;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lec3/d;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: qa3.b$r$a */
        public static final class a extends Lambda implements Function1<InterfaceC24583d, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function1<InterfaceC24583d, Unit> f247394d;

            /* renamed from: e */
            public final /* synthetic */ Function0<Unit> f247395e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super InterfaceC24583d, Unit> function1, Function0<Unit> function0) {
                super(1);
                this.f247394d = function1;
                this.f247395e = function0;
            }

            /* renamed from: a */
            public final void m193746a(@NotNull InterfaceC24583d it) {
                Intrinsics.checkNotNullParameter(it, "it");
                this.f247394d.invoke(it);
                this.f247395e.invoke();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC24583d interfaceC24583d) {
                m193746a(interfaceC24583d);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public r(EGDSCalendarDates eGDSCalendarDates, EGDSCalendarAttributes eGDSCalendarAttributes, C6361b c6361b, PagerState pagerState, EGDSCalendarNavigationAttributes eGDSCalendarNavigationAttributes, EGDSDateSelectorAttributes eGDSDateSelectorAttributes, InterfaceC24583d interfaceC24583d, Modifier modifier, Function0<Unit> function0, Function1<? super EnumC43619c, Unit> function1, Function0<Unit> function02, Function1<? super InterfaceC24583d, Unit> function12) {
            super(2);
            this.f247382d = eGDSCalendarDates;
            this.f247383e = eGDSCalendarAttributes;
            this.f247384f = c6361b;
            this.f247385g = pagerState;
            this.f247386h = eGDSCalendarNavigationAttributes;
            this.f247387i = eGDSDateSelectorAttributes;
            this.f247388j = interfaceC24583d;
            this.f247389k = modifier;
            this.f247390l = function0;
            this.f247391m = function1;
            this.f247392n = function02;
            this.f247393o = function12;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2078261629, i14, -1, "com.expediagroup.egds.components.core.composables.dateSelector.EGDSDateSelector.<anonymous> (EGDSDateSelector.kt:249)");
            }
            EGDSCalendarDates eGDSCalendarDates = this.f247382d;
            EGDSCalendarAttributes eGDSCalendarAttributes = this.f247383e;
            C6361b c6361b = this.f247384f;
            PagerState pagerState = this.f247385g;
            EGDSCalendarNavigationAttributes eGDSCalendarNavigationAttributes = this.f247386h;
            EGDSDateSelectorAttributes eGDSDateSelectorAttributes = this.f247387i;
            InterfaceC24583d interfaceC24583d = this.f247388j;
            Modifier modifier = this.f247389k;
            Function0<Unit> function0 = this.f247390l;
            Function1<EnumC43619c, Unit> function1 = this.f247391m;
            Function0<Unit> function02 = this.f247392n;
            interfaceC3048a.mo12271u(-245421237);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f247393o) | interfaceC3048a.mo12268t(this.f247392n);
            Function1<InterfaceC24583d, Unit> function12 = this.f247393o;
            Function0<Unit> function03 = this.f247392n;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(function12, function03);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C62169b.m193710a(eGDSCalendarDates, eGDSCalendarAttributes, c6361b, pagerState, eGDSCalendarNavigationAttributes, eGDSDateSelectorAttributes, interfaceC24583d, modifier, function0, function1, function02, (Function1) objMo12199O, interfaceC3048a, 8, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qa3.b$r0 */
    public /* synthetic */ class r0 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f247396a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f247397b;

        static {
            int[] iArr = new int[EnumC7844b.values().length];
            try {
                iArr[EnumC7844b.f40264f.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f247396a = iArr;
            int[] iArr2 = new int[EnumC62170c.values().length];
            try {
                iArr2[EnumC62170c.f247472d.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[EnumC62170c.f247473e.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[EnumC62170c.f247474f.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            f247397b = iArr2;
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qa3.b$s */
    public static final class s extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Context f247398d;

        /* renamed from: e */
        public final /* synthetic */ View f247399e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f247400f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(Context context, View view, Function0<Unit> function0) {
            super(0);
            this.f247398d = context;
            this.f247399e = view;
            this.f247400f = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C62169b.m193699P(this.f247398d, this.f247399e, null, 4, null);
            this.f247400f.invoke();
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.dateSelector.EGDSDateSelectorKt$announceDateSelectorOpened$1", m123675f = "EGDSDateSelector.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: qa3.b$s0 */
    public static final class s0 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f247401d;

        /* renamed from: e */
        public final /* synthetic */ View f247402e;

        /* renamed from: f */
        public final /* synthetic */ Context f247403f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s0(View view, Context context, Continuation<? super s0> continuation) {
            super(2, continuation);
            this.f247402e = view;
            this.f247403f = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new s0(this.f247402e, this.f247403f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f247401d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f247402e.announceForAccessibility(this.f247403f.getString(C18376R.string.accessibility_date_selector_opened));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((s0) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: qa3.b$t */
    public static final class t extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSCalendarDates f247404d;

        /* renamed from: e */
        public final /* synthetic */ EGDSCalendarAttributes f247405e;

        /* renamed from: f */
        public final /* synthetic */ C6361b f247406f;

        /* renamed from: g */
        public final /* synthetic */ PagerState f247407g;

        /* renamed from: h */
        public final /* synthetic */ EGDSCalendarNavigationAttributes f247408h;

        /* renamed from: i */
        public final /* synthetic */ EGDSDateSelectorAttributes f247409i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC24583d f247410j;

        /* renamed from: k */
        public final /* synthetic */ Modifier f247411k;

        /* renamed from: l */
        public final /* synthetic */ Function0<Unit> f247412l;

        /* renamed from: m */
        public final /* synthetic */ Function1<EnumC43619c, Unit> f247413m;

        /* renamed from: n */
        public final /* synthetic */ Function0<Unit> f247414n;

        /* renamed from: o */
        public final /* synthetic */ Function1<InterfaceC24583d, Unit> f247415o;

        /* compiled from: EGDSDateSelector.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lec3/d;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lec3/d;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: qa3.b$t$a */
        public static final class a extends Lambda implements Function1<InterfaceC24583d, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function1<InterfaceC24583d, Unit> f247416d;

            /* renamed from: e */
            public final /* synthetic */ Function0<Unit> f247417e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super InterfaceC24583d, Unit> function1, Function0<Unit> function0) {
                super(1);
                this.f247416d = function1;
                this.f247417e = function0;
            }

            /* renamed from: a */
            public final void m193747a(@NotNull InterfaceC24583d it) {
                Intrinsics.checkNotNullParameter(it, "it");
                this.f247416d.invoke(it);
                this.f247417e.invoke();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC24583d interfaceC24583d) {
                m193747a(interfaceC24583d);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public t(EGDSCalendarDates eGDSCalendarDates, EGDSCalendarAttributes eGDSCalendarAttributes, C6361b c6361b, PagerState pagerState, EGDSCalendarNavigationAttributes eGDSCalendarNavigationAttributes, EGDSDateSelectorAttributes eGDSDateSelectorAttributes, InterfaceC24583d interfaceC24583d, Modifier modifier, Function0<Unit> function0, Function1<? super EnumC43619c, Unit> function1, Function0<Unit> function02, Function1<? super InterfaceC24583d, Unit> function12) {
            super(2);
            this.f247404d = eGDSCalendarDates;
            this.f247405e = eGDSCalendarAttributes;
            this.f247406f = c6361b;
            this.f247407g = pagerState;
            this.f247408h = eGDSCalendarNavigationAttributes;
            this.f247409i = eGDSDateSelectorAttributes;
            this.f247410j = interfaceC24583d;
            this.f247411k = modifier;
            this.f247412l = function0;
            this.f247413m = function1;
            this.f247414n = function02;
            this.f247415o = function12;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1089374811, i14, -1, "com.expediagroup.egds.components.core.composables.dateSelector.EGDSDateSelector.<anonymous> (EGDSDateSelector.kt:281)");
            }
            EGDSCalendarDates eGDSCalendarDates = this.f247404d;
            EGDSCalendarAttributes eGDSCalendarAttributes = this.f247405e;
            C6361b c6361b = this.f247406f;
            PagerState pagerState = this.f247407g;
            EGDSCalendarNavigationAttributes eGDSCalendarNavigationAttributes = this.f247408h;
            EGDSDateSelectorAttributes eGDSDateSelectorAttributes = this.f247409i;
            InterfaceC24583d interfaceC24583d = this.f247410j;
            Modifier modifier = this.f247411k;
            Function0<Unit> function0 = this.f247412l;
            Function1<EnumC43619c, Unit> function1 = this.f247413m;
            Function0<Unit> function02 = this.f247414n;
            interfaceC3048a.mo12271u(-245379317);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f247415o) | interfaceC3048a.mo12268t(this.f247414n);
            Function1<InterfaceC24583d, Unit> function12 = this.f247415o;
            Function0<Unit> function03 = this.f247414n;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(function12, function03);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C62169b.m193710a(eGDSCalendarDates, eGDSCalendarAttributes, c6361b, pagerState, eGDSCalendarNavigationAttributes, eGDSDateSelectorAttributes, interfaceC24583d, modifier, function0, function1, function02, (Function1) objMo12199O, interfaceC3048a, 8, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qa3.b$t0 */
    public static final class t0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Context f247418d;

        /* renamed from: e */
        public final /* synthetic */ View f247419e;

        /* renamed from: f */
        public final /* synthetic */ int f247420f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t0(Context context, View view, int i14) {
            super(2);
            this.f247418d = context;
            this.f247419e = view;
            this.f247420f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C62169b.m193700Q(this.f247418d, this.f247419e, interfaceC3048a, C53512x1.m167679a(this.f247420f | 1));
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qa3.b$u */
    public static final class u extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Context f247421d;

        /* renamed from: e */
        public final /* synthetic */ View f247422e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f247423f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(Context context, View view, Function0<Unit> function0) {
            super(0);
            this.f247421d = context;
            this.f247422e = view;
            this.f247423f = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C62169b.m193699P(this.f247421d, this.f247422e, null, 4, null);
            this.f247423f.invoke();
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.dateSelector.EGDSDateSelectorKt$configureAutoSubmit$1", m123675f = "EGDSDateSelector.kt", m123676l = {393}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: qa3.b$u0 */
    public static final class u0 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f247424d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC24583d f247425e;

        /* renamed from: f */
        public final /* synthetic */ Function1<InterfaceC24583d, Unit> f247426f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f247427g;

        /* renamed from: h */
        public final /* synthetic */ Context f247428h;

        /* renamed from: i */
        public final /* synthetic */ View f247429i;

        /* compiled from: EGDSDateSelector.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lec3/c;", "g", "()Lec3/c;"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: qa3.b$u0$a */
        public static final class a extends Lambda implements Function0<Selection> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC24583d f247430d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC24583d interfaceC24583d) {
                super(0);
                this.f247430d = interfaceC24583d;
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Selection invoke() {
                return this.f247430d.getSelection();
            }
        }

        /* compiled from: EGDSDateSelector.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lec3/c;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lec3/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: qa3.b$u0$b */
        public static final class b<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ Function1<InterfaceC24583d, Unit> f247431d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC24583d f247432e;

            /* renamed from: f */
            public final /* synthetic */ Function0<Unit> f247433f;

            /* renamed from: g */
            public final /* synthetic */ Context f247434g;

            /* renamed from: h */
            public final /* synthetic */ View f247435h;

            /* JADX WARN: Multi-variable type inference failed */
            public b(Function1<? super InterfaceC24583d, Unit> function1, InterfaceC24583d interfaceC24583d, Function0<Unit> function0, Context context, View view) {
                this.f247431d = function1;
                this.f247432e = interfaceC24583d;
                this.f247433f = function0;
                this.f247434g = context;
                this.f247435h = view;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(@NotNull Selection selection, @NotNull Continuation<? super Unit> continuation) {
                this.f247431d.invoke(this.f247432e);
                this.f247433f.invoke();
                C62169b.m193698O(this.f247434g, this.f247435h, new AutoSubmit(this.f247432e.getSelectionMode()));
                return Unit.f159932a;
            }
        }

        /* compiled from: EGDSDateSelector.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: qa3.b$u0$c */
        public /* synthetic */ class c {

            /* renamed from: a */
            public static final /* synthetic */ int[] f247436a;

            static {
                int[] iArr = new int[EnumC7844b.values().length];
                try {
                    iArr[EnumC7844b.f40263e.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC7844b.f40264f.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f247436a = iArr;
            }
        }

        /* compiled from: SafeCollector.common.kt */
        @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: qa3.b$u0$d */
        public static final class d implements InterfaceC5604i<Selection> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5604i f247437d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC24583d f247438e;

            /* compiled from: Emitters.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "R", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
            @SourceDebugExtension
            /* renamed from: qa3.b$u0$d$a */
            public static final class a<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC5606j f247439d;

                /* renamed from: e */
                public final /* synthetic */ InterfaceC24583d f247440e;

                /* compiled from: Emitters.kt */
                @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.dateSelector.EGDSDateSelectorKt$configureAutoSubmit$1$invokeSuspend$$inlined$filter$1$2", m123675f = "EGDSDateSelector.kt", m123676l = {223}, m123677m = "emit")
                @SourceDebugExtension
                /* renamed from: qa3.b$u0$d$a$a, reason: collision with other inner class name */
                public static final class C90060a extends ContinuationImpl {

                    /* renamed from: d */
                    public /* synthetic */ Object f247441d;

                    /* renamed from: e */
                    public int f247442e;

                    public C90060a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.f247441d = obj;
                        this.f247442e |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC5606j interfaceC5606j, InterfaceC24583d interfaceC24583d) {
                    this.f247439d = interfaceC5606j;
                    this.f247440e = interfaceC24583d;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r8) {
                    /*
                        r6 = this;
                        boolean r0 = r8 instanceof qa3.C62169b.u0.d.a.C90060a
                        if (r0 == 0) goto L13
                        r0 = r8
                        qa3.b$u0$d$a$a r0 = (qa3.C62169b.u0.d.a.C90060a) r0
                        int r1 = r0.f247442e
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f247442e = r1
                        goto L18
                    L13:
                        qa3.b$u0$d$a$a r0 = new qa3.b$u0$d$a$a
                        r0.<init>(r8)
                    L18:
                        java.lang.Object r8 = r0.f247441d
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.f247442e
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r8)
                        goto L80
                    L29:
                        java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                        java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                        r6.<init>(r7)
                        throw r6
                    L31:
                        kotlin.ResultKt.m122984b(r8)
                        aw3.j r8 = r6.f247439d
                        r2 = r7
                        ec3.c r2 = (ec3.Selection) r2
                        ec3.d r4 = r6.f247440e
                        cc3.b r4 = r4.getSelectionMode()
                        int[] r5 = qa3.C62169b.u0.c.f247436a
                        int r4 = r4.ordinal()
                        r4 = r5[r4]
                        if (r4 == r3) goto L6b
                        r5 = 2
                        if (r4 == r5) goto L4d
                        goto L77
                    L4d:
                        ec3.d r6 = r6.f247440e
                        boolean r6 = r6.mo72606h()
                        if (r6 == 0) goto L60
                        java.util.List r6 = r2.m72622b()
                        int r6 = r6.size()
                        if (r6 != r3) goto L80
                        goto L77
                    L60:
                        java.util.List r6 = r2.m72622b()
                        int r6 = r6.size()
                        if (r6 < r5) goto L80
                        goto L77
                    L6b:
                        java.util.List r6 = r2.m72622b()
                        java.util.Collection r6 = (java.util.Collection) r6
                        boolean r6 = r6.isEmpty()
                        if (r6 != 0) goto L80
                    L77:
                        r0.f247442e = r3
                        java.lang.Object r6 = r8.emit(r7, r0)
                        if (r6 != r1) goto L80
                        return r1
                    L80:
                        kotlin.Unit r6 = kotlin.Unit.f159932a
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: qa3.C62169b.u0.d.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public d(InterfaceC5604i interfaceC5604i, InterfaceC24583d interfaceC24583d) {
                this.f247437d = interfaceC5604i;
                this.f247438e = interfaceC24583d;
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(@NotNull InterfaceC5606j<? super Selection> interfaceC5606j, @NotNull Continuation continuation) {
                Object objCollect = this.f247437d.collect(new a(interfaceC5606j, this.f247438e), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public u0(InterfaceC24583d interfaceC24583d, Function1<? super InterfaceC24583d, Unit> function1, Function0<Unit> function0, Context context, View view, Continuation<? super u0> continuation) {
            super(2, continuation);
            this.f247425e = interfaceC24583d;
            this.f247426f = function1;
            this.f247427g = function0;
            this.f247428h = context;
            this.f247429i = view;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new u0(this.f247425e, this.f247426f, this.f247427g, this.f247428h, this.f247429i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f247424d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                d dVar = new d(C5608k.m25710w(C53493s2.m167632s(new a(this.f247425e)), 1), this.f247425e);
                b bVar = new b(this.f247426f, this.f247425e, this.f247427g, this.f247428h, this.f247429i);
                this.f247424d = 1;
                if (dVar.collect(bVar, this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((u0) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lec3/d;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lec3/d;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: qa3.b$v */
    public static final class v extends Lambda implements Function1<InterfaceC24583d, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<InterfaceC24583d, Unit> f247444d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f247445e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public v(Function1<? super InterfaceC24583d, Unit> function1, Function0<Unit> function0) {
            super(1);
            this.f247444d = function1;
            this.f247445e = function0;
        }

        /* renamed from: a */
        public final void m193750a(@NotNull InterfaceC24583d it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.f247444d.invoke(it);
            this.f247445e.invoke();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC24583d interfaceC24583d) {
            m193750a(interfaceC24583d);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qa3.b$v0 */
    public static final class v0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Context f247446d;

        /* renamed from: e */
        public final /* synthetic */ View f247447e;

        /* renamed from: f */
        public final /* synthetic */ EGDSDateSelectorAttributes f247448f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC24583d f247449g;

        /* renamed from: h */
        public final /* synthetic */ Function1<InterfaceC24583d, Unit> f247450h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f247451i;

        /* renamed from: j */
        public final /* synthetic */ int f247452j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public v0(Context context, View view, EGDSDateSelectorAttributes eGDSDateSelectorAttributes, InterfaceC24583d interfaceC24583d, Function1<? super InterfaceC24583d, Unit> function1, Function0<Unit> function0, int i14) {
            super(2);
            this.f247446d = context;
            this.f247447e = view;
            this.f247448f = eGDSDateSelectorAttributes;
            this.f247449g = interfaceC24583d;
            this.f247450h = function1;
            this.f247451i = function0;
            this.f247452j = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C62169b.m193703T(this.f247446d, this.f247447e, this.f247448f, this.f247449g, this.f247450h, this.f247451i, interfaceC3048a, C53512x1.m167679a(this.f247452j | 1));
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qa3.b$w */
    public static final class w extends Lambda implements Function2<Selection, Selection, Unit> {

        /* renamed from: d */
        public static final w f247453d = new w();

        public w() {
            super(2);
        }

        /* renamed from: a */
        public final void m193751a(@NotNull Selection selection, @NotNull Selection selection2) {
            Intrinsics.checkNotNullParameter(selection, "<anonymous parameter 0>");
            Intrinsics.checkNotNullParameter(selection2, "<anonymous parameter 1>");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Selection selection, Selection selection2) {
            m193751a(selection, selection2);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qa3.b$x */
    public static final class x extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSCalendarDates f247454d;

        /* renamed from: e */
        public final /* synthetic */ EGDSCalendarAttributes f247455e;

        /* renamed from: f */
        public final /* synthetic */ C6361b f247456f;

        /* renamed from: g */
        public final /* synthetic */ PagerState f247457g;

        /* renamed from: h */
        public final /* synthetic */ EGDSCalendarNavigationAttributes f247458h;

        /* renamed from: i */
        public final /* synthetic */ EGDSDateSelectorAttributes f247459i;

        /* renamed from: j */
        public final /* synthetic */ Modifier f247460j;

        /* renamed from: k */
        public final /* synthetic */ Function2<Selection, Selection, Unit> f247461k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC24583d f247462l;

        /* renamed from: m */
        public final /* synthetic */ Function0<Unit> f247463m;

        /* renamed from: n */
        public final /* synthetic */ Function0<Unit> f247464n;

        /* renamed from: o */
        public final /* synthetic */ Function1<EnumC43619c, Unit> f247465o;

        /* renamed from: p */
        public final /* synthetic */ Function1<InterfaceC24583d, Unit> f247466p;

        /* renamed from: q */
        public final /* synthetic */ int f247467q;

        /* renamed from: r */
        public final /* synthetic */ int f247468r;

        /* renamed from: s */
        public final /* synthetic */ int f247469s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public x(EGDSCalendarDates eGDSCalendarDates, EGDSCalendarAttributes eGDSCalendarAttributes, C6361b c6361b, PagerState pagerState, EGDSCalendarNavigationAttributes eGDSCalendarNavigationAttributes, EGDSDateSelectorAttributes eGDSDateSelectorAttributes, Modifier modifier, Function2<? super Selection, ? super Selection, Unit> function2, InterfaceC24583d interfaceC24583d, Function0<Unit> function0, Function0<Unit> function02, Function1<? super EnumC43619c, Unit> function1, Function1<? super InterfaceC24583d, Unit> function12, int i14, int i15, int i16) {
            super(2);
            this.f247454d = eGDSCalendarDates;
            this.f247455e = eGDSCalendarAttributes;
            this.f247456f = c6361b;
            this.f247457g = pagerState;
            this.f247458h = eGDSCalendarNavigationAttributes;
            this.f247459i = eGDSDateSelectorAttributes;
            this.f247460j = modifier;
            this.f247461k = function2;
            this.f247462l = interfaceC24583d;
            this.f247463m = function0;
            this.f247464n = function02;
            this.f247465o = function1;
            this.f247466p = function12;
            this.f247467q = i14;
            this.f247468r = i15;
            this.f247469s = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            C62169b.m193731s(this.f247454d, this.f247455e, this.f247456f, this.f247457g, this.f247458h, this.f247459i, this.f247460j, this.f247461k, this.f247462l, this.f247463m, this.f247464n, this.f247465o, this.f247466p, interfaceC3048a, C53512x1.m167679a(this.f247467q | 1), C53512x1.m167679a(this.f247468r), this.f247469s);
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qa3.b$y */
    public static final class y extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final y f247470d = new y();

        public y() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    /* compiled from: EGDSDateSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qa3.b$z */
    public static final class z extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final z f247471d = new z();

        public z() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    /* renamed from: A */
    public static final void m193684A(@NotNull Modifier modifier, @NotNull String placeholder, @NotNull InterfaceC24583d selectionState, @NotNull EGDSCalendarAttributes calendarAttributes, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(placeholder, "placeholder");
        Intrinsics.checkNotNullParameter(selectionState, "selectionState");
        Intrinsics.checkNotNullParameter(calendarAttributes, "calendarAttributes");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2106256209);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(placeholder) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(selectionState) ? 256 : 128;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(calendarAttributes) ? 2048 : 1024;
        }
        if ((i15 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2106256209, i15, -1, "com.expediagroup.egds.components.core.composables.dateSelector.SinglePlayback (EGDSDateSelector.kt:855)");
            }
            m193737y(modifier, calendarAttributes, true, placeholder, m193715c0(selectionState), (LocalDate) CollectionsKt.firstOrNull(selectionState.getSelection().m72622b()), null, null, EnumC62170c.f247474f, false, interfaceC3048aMo12172C, 100925824 | (i15 & 14) | ((i15 >> 6) & 112) | ((i15 << 6) & 7168), 704);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new q0(modifier, placeholder, selectionState, calendarAttributes, i14));
        }
    }

    /* renamed from: O */
    public static final void m193698O(Context context, View view, AutoSubmit autoSubmit) {
        int i14;
        if (autoSubmit != null) {
            i14 = r0.f247396a[autoSubmit.getSelectionMode().ordinal()] == 1 ? C18376R.string.accessibility_date_selector_date_range_auto_submit_closed : C18376R.string.accessibility_date_selector_single_date_auto_submit_closed;
        } else {
            i14 = C18376R.string.accessibility_date_selector_closed;
        }
        view.announceForAccessibility(context.getString(i14));
    }

    /* renamed from: P */
    public static /* synthetic */ void m193699P(Context context, View view, AutoSubmit autoSubmit, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            autoSubmit = null;
        }
        m193698O(context, view, autoSubmit);
    }

    /* renamed from: Q */
    public static final void m193700Q(Context context, View view, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-97667164);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-97667164, i14, -1, "com.expediagroup.egds.components.core.composables.dateSelector.announceDateSelectorOpened (EGDSDateSelector.kt:358)");
        }
        C90423g0.m167427g(Unit.f159932a, new s0(view, context, null), interfaceC3048aMo12172C, 70);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new t0(context, view, i14));
        }
    }

    /* renamed from: R */
    public static final Modifier m193701R(Modifier modifier, boolean z14, C3143y c3143y) {
        return z14 ? C3144z.m13102a(modifier, c3143y) : modifier;
    }

    /* renamed from: S */
    public static final InterfaceC2006f1 m193702S(EGDSDateSelectorAttributes eGDSDateSelectorAttributes, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC2006f1 interfaceC2006f1M7340c;
        interfaceC3048a.mo12271u(178926826);
        if (C3049b.m12463J()) {
            C3049b.m12472S(178926826, i14, -1, "com.expediagroup.egds.components.core.composables.dateSelector.calendarNavigationPadding (EGDSDateSelector.kt:1078)");
        }
        AbstractC43620d type = eGDSDateSelectorAttributes.getType();
        if (type instanceof AbstractC43620d.c) {
            interfaceC3048a.mo12271u(1281340820);
            interfaceC2006f1M7340c = C1998d1.m7340c(C18518c.f60317a.m48449r1(interfaceC3048a, C18518c.f60318b), 0.0f, 2, null);
            interfaceC3048a.mo12262r();
        } else if (type instanceof AbstractC43620d.a) {
            interfaceC3048a.mo12271u(1281345396);
            interfaceC2006f1M7340c = C1998d1.m7340c(C18518c.f60317a.m48449r1(interfaceC3048a, C18518c.f60318b), 0.0f, 2, null);
            interfaceC3048a.mo12262r();
        } else if (type instanceof AbstractC43620d.d) {
            interfaceC3048a.mo12271u(1281349940);
            interfaceC2006f1M7340c = C1998d1.m7340c(C18518c.f60317a.m48449r1(interfaceC3048a, C18518c.f60318b), 0.0f, 2, null);
            interfaceC3048a.mo12262r();
        } else {
            if (!Intrinsics.m123810e(type, AbstractC43620d.b.f174689a)) {
                interfaceC3048a.mo12271u(1279907460);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(1281353907);
            interfaceC2006f1M7340c = C1998d1.m7340c(C18518c.f60317a.m48380i4(interfaceC3048a, C18518c.f60318b), 0.0f, 2, null);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC2006f1M7340c;
    }

    /* renamed from: T */
    public static final void m193703T(Context context, View view, EGDSDateSelectorAttributes eGDSDateSelectorAttributes, InterfaceC24583d interfaceC24583d, Function1<? super InterfaceC24583d, Unit> function1, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1394280269);
        if (C3049b.m12463J()) {
            i15 = i14;
            C3049b.m12472S(1394280269, i15, -1, "com.expediagroup.egds.components.core.composables.dateSelector.configureAutoSubmit (EGDSDateSelector.kt:373)");
        } else {
            i15 = i14;
        }
        String submitButtonLabel = eGDSDateSelectorAttributes.getSubmitButtonLabel();
        boolean z14 = submitButtonLabel == null || submitButtonLabel.length() == 0;
        if (eGDSDateSelectorAttributes.getAutoSubmit() && z14) {
            C90423g0.m167427g(interfaceC24583d.getSelection(), new u0(interfaceC24583d, function1, function0, context, view, null), interfaceC3048aMo12172C, 64);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new v0(context, view, eGDSDateSelectorAttributes, interfaceC24583d, function1, function0, i15));
        }
    }

    @NotNull
    /* renamed from: U */
    public static final InterfaceC24583d m193704U(boolean z14, @NotNull Function2<? super Selection, ? super Selection, Unit> onSelectionChanged, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(onSelectionChanged, "onSelectionChanged");
        interfaceC3048a.mo12271u(1010411663);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1010411663, i14, -1, "com.expediagroup.egds.components.core.composables.dateSelector.defaultDateSelectorSelectionState (EGDSDateSelector.kt:422)");
        }
        InterfaceC24583d interfaceC24583dM72624a = C24584e.m72624a(false, null, z14 ? EnumC7844b.f40263e : EnumC7844b.f40264f, null, true, onSelectionChanged, null, interfaceC3048a, ((i14 << 12) & 458752) | 24576, 75);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC24583dM72624a;
    }

    /* renamed from: V */
    public static final String m193705V(InterfaceC24583d interfaceC24583d) {
        LocalDate localDate = (LocalDate) CollectionsKt.m123306I0(interfaceC24583d.getSelection().m72622b());
        String str = localDate != null ? localDate.format(m193707X()) : null;
        return str == null ? "" : str;
    }

    /* renamed from: W */
    public static final long m193706W(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        long jM137040b;
        interfaceC3048a.mo12271u(1990161801);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1990161801, i14, -1, "com.expediagroup.egds.components.core.composables.dateSelector.getColor (EGDSDateSelector.kt:937)");
        }
        if (z14) {
            interfaceC3048a.mo12271u(679135929);
            jM137040b = C43618b.f174682a.m137041c(interfaceC3048a, 6);
        } else {
            interfaceC3048a.mo12271u(679137412);
            jM137040b = C43618b.f174682a.m137040b(interfaceC3048a, 6);
        }
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM137040b;
    }

    /* renamed from: X */
    public static final DateTimeFormatter m193707X() {
        return DateTimeFormatter.ofPattern(DateFormat.getBestDateTimePattern(Locale.getDefault(), "EE, MMM d"));
    }

    /* renamed from: Y */
    public static final String m193708Y(EnumC62170c enumC62170c, DatesAccessibilityLabels datesAccessibilityLabels, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        String string;
        interfaceC3048a.mo12271u(-239185276);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-239185276, i14, -1, "com.expediagroup.egds.components.core.composables.dateSelector.getOnClickLabel (EGDSDateSelector.kt:1028)");
        }
        Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        int i15 = r0.f247397b[enumC62170c.ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(797129501);
            C37921a c37921aM113651c = C37921a.m113651c(context, C18376R.string.accessibility_date_selector_double_tap_to_modify_start_date);
            String startDateAccessibilityLabel = datesAccessibilityLabels.getDateRangeAccessibilityLabels().getStartDateAccessibilityLabel();
            if (startDateAccessibilityLabel == null) {
                startDateAccessibilityLabel = C71330i.m223057b(C18376R.string.accessibility_calendar_default_start_date_label, interfaceC3048a, 0);
            }
            string = c37921aM113651c.m113662l("start_date_label", startDateAccessibilityLabel).m113657b().toString();
            interfaceC3048a.mo12262r();
        } else if (i15 != 2) {
            interfaceC3048a.mo12271u(798104728);
            interfaceC3048a.mo12262r();
            string = "";
        } else {
            interfaceC3048a.mo12271u(797634181);
            C37921a c37921aM113651c2 = C37921a.m113651c(context, C18376R.string.accessibility_date_selector_double_tap_to_modify_end_date);
            String endDateAccessibilityLabel = datesAccessibilityLabels.getDateRangeAccessibilityLabels().getEndDateAccessibilityLabel();
            if (endDateAccessibilityLabel == null) {
                endDateAccessibilityLabel = C71330i.m223057b(C18376R.string.accessibility_calendar_default_end_date_label, interfaceC3048a, 0);
            }
            string = c37921aM113651c2.m113662l("end_date_label", endDateAccessibilityLabel).m113657b().toString();
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return string;
    }

    /* renamed from: Z */
    public static final String m193709Z(EnumC62170c enumC62170c, boolean z14, LocalDate localDate, EGDSCalendarAttributes eGDSCalendarAttributes, boolean z15, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        String string;
        String string2;
        interfaceC3048a.mo12271u(-1357354976);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1357354976, i14, -1, "com.expediagroup.egds.components.core.composables.dateSelector.getPlaybackContentDescription (EGDSDateSelector.kt:948)");
        }
        Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        DatesAccessibilityLabels datesAccessibilityLabels = eGDSCalendarAttributes.getDatesAccessibilityLabels();
        String strM223057b = localDate != null ? DateTimeFormatter.ofLocalizedDate(FormatStyle.FULL).format(localDate) : null;
        if (strM223057b == null) {
            strM223057b = "";
        }
        int i15 = r0.f247397b[enumC62170c.ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(-550701201);
            if (z14) {
                interfaceC3048a.mo12271u(108585547);
                C37921a c37921aM113662l = C37921a.m113651c(context, C18376R.string.accessibility_date_selector_start_date_selected).m113662l("date_description", strM223057b);
                String startDateAccessibilityLabel = datesAccessibilityLabels.getDateRangeAccessibilityLabels().getStartDateAccessibilityLabel();
                if (startDateAccessibilityLabel == null) {
                    startDateAccessibilityLabel = C71330i.m223057b(C18376R.string.accessibility_calendar_default_start_date_label, interfaceC3048a, 0);
                }
                string = c37921aM113662l.m113662l("start_date_label", startDateAccessibilityLabel).m113657b().toString();
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(108134218);
                C37921a c37921aM113651c = C37921a.m113651c(context, C18376R.string.accessibility_date_selector_choose_start_date_below);
                String startDateAccessibilityLabel2 = datesAccessibilityLabels.getDateRangeAccessibilityLabels().getStartDateAccessibilityLabel();
                if (startDateAccessibilityLabel2 == null) {
                    startDateAccessibilityLabel2 = C71330i.m223057b(C18376R.string.accessibility_calendar_default_start_date_label, interfaceC3048a, 0);
                }
                string = c37921aM113651c.m113662l("start_date_label", startDateAccessibilityLabel2).m113657b().toString();
                interfaceC3048a.mo12262r();
            }
            strM223057b = string;
            interfaceC3048a.mo12262r();
        } else if (i15 == 2) {
            interfaceC3048a.mo12271u(-550667856);
            if (!z14 && !z15) {
                interfaceC3048a.mo12271u(109188187);
                C37921a c37921aM113651c2 = C37921a.m113651c(context, C18376R.string.accessibility_date_selector_end_date_not_editable);
                String startDateAccessibilityLabel3 = datesAccessibilityLabels.getDateRangeAccessibilityLabels().getStartDateAccessibilityLabel();
                interfaceC3048a.mo12271u(-550661545);
                if (startDateAccessibilityLabel3 == null) {
                    startDateAccessibilityLabel3 = C71330i.m223057b(C18376R.string.accessibility_calendar_default_start_date_label, interfaceC3048a, 0);
                }
                interfaceC3048a.mo12262r();
                C37921a c37921aM113662l2 = c37921aM113651c2.m113662l("start_date_label", startDateAccessibilityLabel3);
                String endDateAccessibilityLabel = datesAccessibilityLabels.getDateRangeAccessibilityLabels().getEndDateAccessibilityLabel();
                if (endDateAccessibilityLabel == null) {
                    endDateAccessibilityLabel = C71330i.m223057b(C18376R.string.accessibility_calendar_default_end_date_label, interfaceC3048a, 0);
                }
                string2 = c37921aM113662l2.m113662l("end_date_label", endDateAccessibilityLabel).m113657b().toString();
                interfaceC3048a.mo12262r();
            } else if (z14 || !z15) {
                interfaceC3048a.mo12271u(110502091);
                C37921a c37921aM113662l3 = C37921a.m113651c(context, C18376R.string.accessibility_date_selector_end_date_selected).m113662l("date_description", strM223057b);
                String endDateAccessibilityLabel2 = datesAccessibilityLabels.getDateRangeAccessibilityLabels().getEndDateAccessibilityLabel();
                if (endDateAccessibilityLabel2 == null) {
                    endDateAccessibilityLabel2 = C71330i.m223057b(C18376R.string.accessibility_calendar_default_end_date_label, interfaceC3048a, 0);
                }
                string2 = c37921aM113662l3.m113662l("end_date_label", endDateAccessibilityLabel2).m113657b().toString();
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(110006990);
                C37921a c37921aM113651c3 = C37921a.m113651c(context, C18376R.string.accessibility_date_selector_choose_end_date_below);
                String endDateAccessibilityLabel3 = datesAccessibilityLabels.getDateRangeAccessibilityLabels().getEndDateAccessibilityLabel();
                if (endDateAccessibilityLabel3 == null) {
                    endDateAccessibilityLabel3 = C71330i.m223057b(C18376R.string.accessibility_calendar_default_end_date_label, interfaceC3048a, 0);
                }
                string2 = c37921aM113651c3.m113662l("end_date_label", endDateAccessibilityLabel3).m113657b().toString();
                interfaceC3048a.mo12262r();
            }
            strM223057b = string2;
            interfaceC3048a.mo12262r();
        } else {
            if (i15 != 3) {
                interfaceC3048a.mo12271u(-551973319);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(111070755);
            if (!z14) {
                strM223057b = C71330i.m223057b(C18376R.string.accessibility_date_selector_choose_date_below, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return strM223057b;
    }

    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [boolean, int] */
    /* renamed from: a */
    public static final void m193710a(EGDSCalendarDates eGDSCalendarDates, EGDSCalendarAttributes eGDSCalendarAttributes, C6361b c6361b, PagerState pagerState, EGDSCalendarNavigationAttributes eGDSCalendarNavigationAttributes, EGDSDateSelectorAttributes eGDSDateSelectorAttributes, InterfaceC24583d interfaceC24583d, Modifier modifier, Function0<Unit> function0, Function1<? super EnumC43619c, Unit> function1, Function0<Unit> function02, Function1<? super InterfaceC24583d, Unit> function12, InterfaceC3048a interfaceC3048a, int i14, int i15, int i16) throws Resources.NotFoundException {
        ?? r74;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1175306537);
        Modifier modifier2 = (i16 & 128) != 0 ? Modifier.INSTANCE : modifier;
        Function0<Unit> function03 = (i16 & 256) != 0 ? a.f247245d : function0;
        Function0<Unit> function04 = (i16 & 1024) != 0 ? b.f247247d : function02;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1175306537, i14, i15, "com.expediagroup.egds.components.core.composables.dateSelector.DateSelectorContent (EGDSDateSelector.kt:448)");
        }
        interfaceC3048aMo12172C.mo12271u(-542157134);
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048aMo12172C.mo12262r();
        interfaceC3048aMo12172C.mo12271u(-542155058);
        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
        if (objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new C3143y();
            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
        }
        C3143y c3143y = (C3143y) objMo12199O2;
        interfaceC3048aMo12172C.mo12262r();
        boolean zM137035m = eGDSDateSelectorAttributes.m137035m();
        Modifier.Companion companion2 = Modifier.INSTANCE;
        interfaceC3048aMo12172C.mo12271u(-542149266);
        boolean z14 = (((i15 & 14) ^ 6) > 4 && interfaceC3048aMo12172C.mo12268t(function04)) || (i15 & 6) == 4;
        Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
        if (z14 || objMo12199O3 == companion.m12453a()) {
            objMo12199O3 = new c(function04);
            interfaceC3048aMo12172C.mo12187I(objMo12199O3);
        }
        interfaceC3048aMo12172C.mo12262r();
        Modifier modifierM6778d = C1882e.m6778d(C36375d.m108755b(companion2, (Function0) objMo12199O3), C87070f.f359992a.m273292a(interfaceC3048aMo12172C, 6), null, 2, null);
        C2008g c2008g = C2008g.f10113a;
        C2008g.m mVarM7427h = c2008g.m7427h();
        InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion3.m12808k(), interfaceC3048aMo12172C, 0);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6778d);
        InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion4.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
        Modifier modifierMo7547a = C2044s.f10280a.mo7547a(companion2, 1.0f, false);
        InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion3.m12808k(), interfaceC3048aMo12172C, 0);
        int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierMo7547a);
        Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
        if (interfaceC3048aMo12172C.mo12178E() == null) {
            C53447i.m167447c();
        }
        interfaceC3048aMo12172C.mo12250n();
        if (interfaceC3048aMo12172C.getInserting()) {
            interfaceC3048aMo12172C.mo12213V(function0M14357a2);
        } else {
            interfaceC3048aMo12172C.mo12241j();
        }
        InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
        C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion4.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
        if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
            interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
            interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
        }
        C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
        interfaceC3048aMo12172C.mo12271u(1259956865);
        if (eGDSDateSelectorAttributes.getHasDatePlayback()) {
            r74 = 1;
            m193716d(eGDSDateSelectorAttributes, eGDSCalendarAttributes, function1, interfaceC24583d, interfaceC3048aMo12172C, ((i14 >> 15) & 14) | (i14 & 112) | ((i14 >> 21) & 896) | ((i14 >> 9) & 7168));
        } else {
            r74 = 1;
        }
        interfaceC3048aMo12172C.mo12262r();
        C18452r.m46347a(C1882e.m6778d(C2043r1.m7573h(companion2, 0.0f, r74, null), C43618b.f174682a.m137042d(interfaceC3048aMo12172C, 6), null, 2, null), interfaceC3048aMo12172C, 0);
        C2049t1.m7612a(C2043r1.m7574i(companion2, C18518c.f60317a.m48473u1(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
        C53482q.m167586b(new C53504v1[]{C21585p.m63431l().m167645d(zM137035m ? c3143y : null), C21585p.m63422c().m167645d(Boolean.valueOf(eGDSDateSelectorAttributes.getAutoSubmit())), C21585p.m63420a().m167645d(Boolean.TRUE)}, C76975c.m241308e(-1724460669, r74, new d(modifier2, eGDSDateSelectorAttributes, interfaceC24583d, eGDSCalendarAttributes, eGDSCalendarNavigationAttributes, eGDSCalendarDates, c6361b, pagerState), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, C53504v1.f214261i | 48);
        if (!interfaceC24583d.getSelection().m72622b().isEmpty() && eGDSCalendarNavigationAttributes.getCalendarNavigationType() == EnumC36354b.f139615f && m193712b(interfaceC53449i1)) {
            function03.invoke();
        }
        m193714c(interfaceC53449i1, false);
        interfaceC3048aMo12172C.mo12244l();
        interfaceC3048aMo12172C.mo12271u(490822931);
        if (zM137035m) {
            m193732t(eGDSDateSelectorAttributes, function12, interfaceC24583d, c3143y, interfaceC3048aMo12172C, ((i14 >> 15) & 14) | 3072 | (i15 & 112) | ((i14 >> 12) & 896));
        }
        interfaceC3048aMo12172C.mo12262r();
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new e(eGDSCalendarDates, eGDSCalendarAttributes, c6361b, pagerState, eGDSCalendarNavigationAttributes, eGDSDateSelectorAttributes, interfaceC24583d, modifier2, function03, function1, function04, function12, i14, i15, i16));
        }
    }

    /* renamed from: a0 */
    public static final Modifier m193711a0(Modifier modifier, EGDSDateSelectorAttributes eGDSDateSelectorAttributes, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(443649994);
        if (C3049b.m12463J()) {
            C3049b.m12472S(443649994, i14, -1, "com.expediagroup.egds.components.core.composables.dateSelector.resolveFooterPadding (EGDSDateSelector.kt:606)");
        }
        interfaceC3048a.mo12271u(-392444982);
        if (eGDSDateSelectorAttributes.getWithAlertContentDefaultPadding()) {
            modifier = C1998d1.m7350m(modifier, C18518c.f60317a.m48216N5(interfaceC3048a, C18518c.f60318b), 0.0f, 2, null);
        }
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifier;
    }

    /* renamed from: b */
    public static final boolean m193712b(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: b0 */
    public static final float m193713b0(EGDSCalendarAttributes eGDSCalendarAttributes, InterfaceC3048a interfaceC3048a, int i14) {
        float fM134772c;
        interfaceC3048a.mo12271u(970671835);
        if (C3049b.m12463J()) {
            C3049b.m12472S(970671835, i14, -1, "com.expediagroup.egds.components.core.composables.dateSelector.resolvePopoverSheetWidth (EGDSDateSelector.kt:406)");
        }
        if (eGDSCalendarAttributes.getColumns() instanceof AbstractC0653a.Fixed) {
            int amount = ((AbstractC0653a.Fixed) eGDSCalendarAttributes.getColumns()).getAmount();
            if (amount == 1) {
                interfaceC3048a.mo12271u(1203045700);
                fM134772c = C18518c.f60317a.m48287W4(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            } else if (amount != 2) {
                interfaceC3048a.mo12271u(1203048006);
                interfaceC3048a.mo12262r();
                fM134772c = C42759h.INSTANCE.m134772c();
            } else {
                interfaceC3048a.mo12271u(1203046917);
                fM134772c = C18518c.f60317a.m48500x4(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            }
        } else {
            fM134772c = C42759h.INSTANCE.m134772c();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM134772c;
    }

    /* renamed from: c */
    public static final void m193714c(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: c0 */
    public static final String m193715c0(InterfaceC24583d interfaceC24583d) {
        LocalDate localDate = (LocalDate) CollectionsKt.firstOrNull(interfaceC24583d.getSelection().m72622b());
        String str = localDate != null ? localDate.format(m193707X()) : null;
        return str == null ? "" : str;
    }

    /* renamed from: d */
    public static final void m193716d(EGDSDateSelectorAttributes eGDSDateSelectorAttributes, EGDSCalendarAttributes eGDSCalendarAttributes, Function1<? super EnumC43619c, Unit> function1, InterfaceC24583d interfaceC24583d, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        EGDSDateSelectorAttributes eGDSDateSelectorAttributes2;
        int i15;
        Function1<? super EnumC43619c, Unit> function12;
        InterfaceC24583d interfaceC24583d2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1174891976);
        if ((i14 & 14) == 0) {
            eGDSDateSelectorAttributes2 = eGDSDateSelectorAttributes;
            i15 = (interfaceC3048aMo12172C.mo12268t(eGDSDateSelectorAttributes2) ? 4 : 2) | i14;
        } else {
            eGDSDateSelectorAttributes2 = eGDSDateSelectorAttributes;
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(eGDSCalendarAttributes) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            function12 = function1;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 256 : 128;
        } else {
            function12 = function1;
        }
        if ((i14 & 7168) == 0) {
            interfaceC24583d2 = interfaceC24583d;
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC24583d2) ? 2048 : 1024;
        } else {
            interfaceC24583d2 = interfaceC24583d;
        }
        if ((i15 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1174891976, i15, -1, "com.expediagroup.egds.components.core.composables.dateSelector.DateSelectorPlayback (EGDSDateSelector.kt:526)");
            }
            if (eGDSDateSelectorAttributes2.getIsSingle()) {
                interfaceC3048aMo12172C.mo12271u(192995495);
                Modifier.Companion companion = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                m193684A(C3519q2.m15206a(C2043r1.m7572g(C1998d1.m7352o(companion, c18518c.m48216N5(interfaceC3048aMo12172C, i16), c18518c.m48505y1(interfaceC3048aMo12172C, i16), c18518c.m48216N5(interfaceC3048aMo12172C, i16), 0.0f, 8, null), 0.5f), "DateSelector_Playback"), eGDSDateSelectorAttributes2.getStartDatePlaceholder(), interfaceC24583d2, eGDSCalendarAttributes, interfaceC3048aMo12172C, ((i15 >> 3) & 896) | ((i15 << 6) & 7168));
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(193599623);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                C18518c c18518c2 = C18518c.f60317a;
                int i17 = C18518c.f60318b;
                m193717e(C3519q2.m15206a(C1998d1.m7352o(companion2, c18518c2.m48216N5(interfaceC3048aMo12172C, i17), c18518c2.m48505y1(interfaceC3048aMo12172C, i17), c18518c2.m48216N5(interfaceC3048aMo12172C, i17), 0.0f, 8, null), "DateSelector_DualPlayback"), eGDSDateSelectorAttributes2.getStartDatePlaceholder(), eGDSDateSelectorAttributes2.getEndDatePlaceholder(), function12, interfaceC24583d, eGDSCalendarAttributes, interfaceC3048aMo12172C, ((i15 << 3) & 64512) | ((i15 << 12) & 458752));
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new f(eGDSDateSelectorAttributes2, eGDSCalendarAttributes, function1, interfaceC24583d, i14));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x050d  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m193717e(@org.jetbrains.annotations.NotNull androidx.compose.p019ui.Modifier r38, @org.jetbrains.annotations.NotNull java.lang.String r39, @org.jetbrains.annotations.NotNull java.lang.String r40, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super lc3.EnumC43619c, kotlin.Unit> r41, @org.jetbrains.annotations.NotNull ec3.InterfaceC24583d r42, @org.jetbrains.annotations.NotNull zb3.EGDSCalendarAttributes r43, androidx.compose.runtime.InterfaceC3048a r44, int r45) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qa3.C62169b.m193717e(androidx.compose.ui.Modifier, java.lang.String, java.lang.String, kotlin.jvm.functions.Function1, ec3.d, zb3.e, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: f */
    public static final boolean m193718f(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: g */
    public static final void m193719g(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: h */
    public static final boolean m193720h(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: i */
    public static final void m193721i(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: j */
    public static final boolean m193722j(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: k */
    public static final void m193723k(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: l */
    public static final String m193724l(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: m */
    public static final void m193725m(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: n */
    public static final String m193726n(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: o */
    public static final void m193727o(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: p */
    public static final int m193728p(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: q */
    public static final void m193729q(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: r */
    public static final void m193730r(@NotNull EGDSCalendarDates dates, @NotNull EGDSCalendarAttributes calendarAttributes, @NotNull C6361b scroller, @NotNull EGDSCalendarNavigationAttributes calendarNavigationAttributes, @NotNull EGDSDateSelectorAttributes dateSelectorAttributes, Modifier modifier, Function2<? super Selection, ? super Selection, Unit> function2, InterfaceC24583d interfaceC24583d, Function0<Unit> function0, Function0<Unit> function02, Function1<? super EnumC43619c, Unit> function1, @NotNull Function1<? super InterfaceC24583d, Unit> selectedDates, InterfaceC3048a interfaceC3048a, int i14, int i15, int i16) throws Resources.NotFoundException {
        InterfaceC24583d interfaceC24583dM193704U;
        int i17;
        Intrinsics.checkNotNullParameter(dates, "dates");
        Intrinsics.checkNotNullParameter(calendarAttributes, "calendarAttributes");
        Intrinsics.checkNotNullParameter(scroller, "scroller");
        Intrinsics.checkNotNullParameter(calendarNavigationAttributes, "calendarNavigationAttributes");
        Intrinsics.checkNotNullParameter(dateSelectorAttributes, "dateSelectorAttributes");
        Intrinsics.checkNotNullParameter(selectedDates, "selectedDates");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(74572407);
        Modifier modifier2 = (i16 & 32) != 0 ? Modifier.INSTANCE : modifier;
        Function2<? super Selection, ? super Selection, Unit> function22 = (i16 & 64) != 0 ? w.f247453d : function2;
        if ((i16 & 128) != 0) {
            i17 = i14 & (-29360129);
            interfaceC24583dM193704U = m193704U(dateSelectorAttributes.getIsSingle(), function22, interfaceC3048aMo12172C, (i14 >> 15) & 112);
        } else {
            interfaceC24583dM193704U = interfaceC24583d;
            i17 = i14;
        }
        Function0<Unit> function03 = (i16 & 256) != 0 ? y.f247470d : function0;
        Function0<Unit> function04 = (i16 & 512) != 0 ? z.f247471d : function02;
        Function1<? super EnumC43619c, Unit> function12 = (i16 & 1024) != 0 ? a0.f247246d : function1;
        if (C3049b.m12463J()) {
            C3049b.m12472S(74572407, i17, i15, "com.expediagroup.egds.components.core.composables.dateSelector.EGDSDateSelector (EGDSDateSelector.kt:131)");
        }
        int i18 = i17 << 3;
        int i19 = (i17 & 112) | 8 | (i17 & 896) | (57344 & i18) | (458752 & i18) | (3670016 & i18) | (29360128 & i18) | (234881024 & i18) | (i18 & 1879048192);
        int i24 = i15 << 3;
        Function2<? super Selection, ? super Selection, Unit> function23 = function22;
        m193731s(dates, calendarAttributes, scroller, C34874g.m104334a(calendarNavigationAttributes.getInitialPage(), interfaceC3048aMo12172C, 0, 0), calendarNavigationAttributes, dateSelectorAttributes, modifier2, function23, interfaceC24583dM193704U, function03, function04, function12, selectedDates, interfaceC3048aMo12172C, i19, ((i17 >> 27) & 14) | (i24 & 112) | (i24 & 896), 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b0(dates, calendarAttributes, scroller, calendarNavigationAttributes, dateSelectorAttributes, modifier2, function23, interfaceC24583dM193704U, function03, function04, function12, selectedDates, i14, i15, i16));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:98:? A[RETURN, SYNTHETIC] */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m193731s(@org.jetbrains.annotations.NotNull zb3.EGDSCalendarDates r40, @org.jetbrains.annotations.NotNull zb3.EGDSCalendarAttributes r41, @org.jetbrains.annotations.NotNull bc3.C6361b r42, @org.jetbrains.annotations.NotNull ik3.PagerState r43, @org.jetbrains.annotations.NotNull gc3.EGDSCalendarNavigationAttributes r44, @org.jetbrains.annotations.NotNull lc3.EGDSDateSelectorAttributes r45, androidx.compose.p019ui.Modifier r46, kotlin.jvm.functions.Function2<? super ec3.Selection, ? super ec3.Selection, kotlin.Unit> r47, ec3.InterfaceC24583d r48, kotlin.jvm.functions.Function0<kotlin.Unit> r49, kotlin.jvm.functions.Function0<kotlin.Unit> r50, kotlin.jvm.functions.Function1<? super lc3.EnumC43619c, kotlin.Unit> r51, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super ec3.InterfaceC24583d, kotlin.Unit> r52, androidx.compose.runtime.InterfaceC3048a r53, int r54, int r55, int r56) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1112
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qa3.C62169b.m193731s(zb3.g, zb3.e, bc3.b, ik3.f, gc3.a, lc3.a, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function2, ec3.d, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: t */
    public static final void m193732t(EGDSDateSelectorAttributes eGDSDateSelectorAttributes, Function1<? super InterfaceC24583d, Unit> function1, InterfaceC24583d interfaceC24583d, C3143y c3143y, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        int i15;
        Function1<? super InterfaceC24583d, Unit> function12;
        InterfaceC24583d interfaceC24583d2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-318285505);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(eGDSDateSelectorAttributes) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            function12 = function1;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 32 : 16;
        } else {
            function12 = function1;
        }
        if ((i14 & 896) == 0) {
            interfaceC24583d2 = interfaceC24583d;
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC24583d2) ? 256 : 128;
        } else {
            interfaceC24583d2 = interfaceC24583d;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c3143y) ? 2048 : 1024;
        }
        if ((i15 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-318285505, i15, -1, "com.expediagroup.egds.components.core.composables.dateSelector.EGDSDateSelectorFooter (EGDSDateSelector.kt:565)");
            }
            Function2<InterfaceC3048a, Integer, Unit> function2M137029g = eGDSDateSelectorAttributes.m137029g();
            interfaceC3048aMo12172C.mo12271u(-219098729);
            if (function2M137029g != null) {
                if (eGDSDateSelectorAttributes.getType() instanceof AbstractC43620d.d) {
                    interfaceC3048aMo12172C.mo12271u(1537005447);
                    C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48457s1(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(1536831940);
                    Modifier.Companion companion = Modifier.INSTANCE;
                    C18452r.m46347a(C2043r1.m7573h(companion, 0.0f, 1, null), interfaceC3048aMo12172C, 6);
                    C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48489w1(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12271u(-1890077129);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion2.m12453a()) {
                    objMo12199O = C0015k.m16a();
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                InterfaceC0016l interfaceC0016l = (InterfaceC0016l) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                InterfaceC53426d3<Boolean> interfaceC53426d3M10a = C0009e.m10a(interfaceC0016l, interfaceC3048aMo12172C, 6);
                String strM223057b = C71330i.m223057b(C18376R.string.accessibility_calendar_footer, interfaceC3048aMo12172C, 0);
                Modifier modifierM15206a = C3519q2.m15206a(C36375d.m108757d(FocusableKt.m6657c(C3144z.m13102a(m193711a0(Modifier.INSTANCE, eGDSDateSelectorAttributes, interfaceC3048aMo12172C, ((i15 << 3) & 112) | 6), c3143y), false, interfaceC0016l, 1, null), m193733u(interfaceC53426d3M10a)), "DateSelector_Footer");
                interfaceC3048aMo12172C.mo12271u(-1890056773);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(strM223057b);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O2 == companion2.m12453a()) {
                    objMo12199O2 = new h0(strM223057b);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM241497e = C77028m.m241497e(modifierM15206a, true, (Function1) objMo12199O2);
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241497e);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
                C2024l c2024l = C2024l.f10204a;
                function2M137029g.invoke(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12244l();
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            if (eGDSDateSelectorAttributes.m137035m()) {
                interfaceC3048aMo12172C.mo12271u(1799137307);
                m193734v(eGDSDateSelectorAttributes, function12, interfaceC24583d2, c3143y, interfaceC3048aMo12172C, i15 & 8190);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                String submitButtonLabel = eGDSDateSelectorAttributes.getSubmitButtonLabel();
                if ((submitButtonLabel == null || submitButtonLabel.length() == 0) && !(eGDSDateSelectorAttributes.getType() instanceof AbstractC43620d.d)) {
                    interfaceC3048aMo12172C.mo12271u(1799461412);
                    C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48481v1(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(1799563278);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new i0(eGDSDateSelectorAttributes, function1, interfaceC24583d, c3143y, i14));
        }
    }

    /* renamed from: u */
    public static final boolean m193733u(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: v */
    public static final void m193734v(EGDSDateSelectorAttributes eGDSDateSelectorAttributes, Function1<? super InterfaceC24583d, Unit> function1, InterfaceC24583d interfaceC24583d, C3143y c3143y, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        Context context;
        Modifier.Companion companion;
        InterfaceC0016l interfaceC0016l;
        View view;
        Object obj;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        Function1<? super InterfaceC24583d, Unit> function12 = function1;
        InterfaceC24583d interfaceC24583d2 = interfaceC24583d;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1031542642);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(eGDSDateSelectorAttributes) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC24583d2) ? 256 : 128;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c3143y) ? 2048 : 1024;
        }
        if ((i15 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1031542642, i15, -1, "com.expediagroup.egds.components.core.composables.dateSelector.EGDSDateSelectorSubmitButton (EGDSDateSelector.kt:620)");
            }
            Context context2 = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            View view2 = (View) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
            interfaceC3048aMo12172C.mo12271u(1117345863);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = C0015k.m16a();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC0016l interfaceC0016l2 = (InterfaceC0016l) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC53426d3<Boolean> interfaceC53426d3M10a = C0009e.m10a(interfaceC0016l2, interfaceC3048aMo12172C, 6);
            if (eGDSDateSelectorAttributes.getType() instanceof AbstractC43620d.d) {
                interfaceC3048aMo12172C.mo12271u(279559923);
                Modifier.Companion companion3 = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i17 = C18518c.f60318b;
                C2049t1.m7612a(C2043r1.m7574i(companion3, c18518c.m48465t1(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
                C18452r.m46347a(C2043r1.m7573h(companion3, 0.0f, 1, null), interfaceC3048aMo12172C, 6);
                C2008g.e eVarM7422c = C2008g.f10113a.m7422c();
                Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7348k(companion3, c18518c.m48216N5(interfaceC3048aMo12172C, i17)), 0.0f, 1, null);
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7422c, InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 6);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
                InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                interfaceC3048aMo12172C.mo12271u(-800293245);
                if (eGDSDateSelectorAttributes.getIsDateless()) {
                    interfaceC3048aMo12172C.mo12271u(-800291802);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O2 == companion2.m12453a()) {
                        objMo12199O2 = C0015k.m16a();
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    InterfaceC0016l interfaceC0016l3 = (InterfaceC0016l) objMo12199O2;
                    interfaceC3048aMo12172C.mo12262r();
                    InterfaceC53426d3<Boolean> interfaceC53426d3M10a2 = C0009e.m10a(interfaceC0016l3, interfaceC3048aMo12172C, 6);
                    String clearButtonLabel = eGDSDateSelectorAttributes.getClearButtonLabel();
                    Modifier modifierM15206a = C3519q2.m15206a(C36375d.m108757d(FocusableKt.m6657c(m193701R(companion3, !eGDSDateSelectorAttributes.m137034l(), c3143y), false, interfaceC0016l3, 1, null), m193736x(interfaceC53426d3M10a2)), "DateSelector_PopoverSheet_ClearButton");
                    AbstractC82441k.Tertiary tertiary = new AbstractC82441k.Tertiary(EnumC82438h.f340253g, null, 2, null);
                    boolean z14 = !interfaceC24583d2.getSelection().m72622b().isEmpty();
                    interfaceC3048aMo12172C.mo12271u(-800257181);
                    boolean z15 = ((i15 & 896) == 256) | ((i15 & 14) == 4);
                    Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                    if (z15 || objMo12199O3 == companion2.m12453a()) {
                        objMo12199O3 = new k0(eGDSDateSelectorAttributes, interfaceC24583d2);
                        interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    context = context2;
                    interfaceC0016l = interfaceC0016l2;
                    companion = companion3;
                    view = view2;
                    i16 = 1;
                    obj = null;
                    EGDSButtonKt.m45618g(tertiary, (Function0) objMo12199O3, modifierM15206a, null, clearButtonLabel, null, false, z14, false, null, interfaceC3048aMo12172C, 6, 872);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    C2049t1.m7612a(C2043r1.m7557A(companion, c18518c.m48441q1(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
                } else {
                    context = context2;
                    companion = companion3;
                    interfaceC0016l = interfaceC0016l2;
                    view = view2;
                    obj = null;
                    i16 = 1;
                }
                interfaceC3048aMo12172C.mo12262r();
                String submitButtonLabel = eGDSDateSelectorAttributes.getSubmitButtonLabel();
                Modifier modifierM15206a2 = C3519q2.m15206a(C36375d.m108757d(FocusableKt.m6657c(m193701R(companion, (eGDSDateSelectorAttributes.getIsDateless() || eGDSDateSelectorAttributes.m137034l()) ? 0 : i16, c3143y), false, interfaceC0016l, i16, obj), m193735w(interfaceC53426d3M10a)), "DateSelector_PopoverSheet_Button");
                interfaceC3048a2 = interfaceC3048aMo12172C;
                function12 = function1;
                interfaceC24583d2 = interfaceC24583d;
                EGDSButtonKt.m45618g(new AbstractC82441k.Primary(EnumC82438h.f340253g), new l0(context, view, function12, interfaceC24583d2), modifierM15206a2, null, submitButtonLabel, null, false, false, false, null, interfaceC3048a2, 6, 1000);
                interfaceC3048a2.mo12244l();
                interfaceC3048a2.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(278221653);
                Modifier.Companion companion5 = Modifier.INSTANCE;
                C18518c c18518c2 = C18518c.f60317a;
                int i18 = C18518c.f60318b;
                C2049t1.m7612a(C2043r1.m7574i(companion5, c18518c2.m48481v1(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, 0);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                EGDSButtonKt.m45618g(AbstractC82441k.d.f340283b, new j0(context2, view2, function12, interfaceC24583d2), C3519q2.m15206a(C36375d.m108757d(FocusableKt.m6657c(m193701R(C2043r1.m7573h(C1998d1.m7350m(companion5, c18518c2.m48120B5(interfaceC3048aMo12172C, i18), 0.0f, 2, null), 0.0f, 1, null), !eGDSDateSelectorAttributes.m137034l(), c3143y), false, interfaceC0016l2, 1, null), m193735w(interfaceC53426d3M10a)), "DateSelector_FullCentralSheet_Button"), null, eGDSDateSelectorAttributes.getSubmitButtonLabel(), null, false, false, false, null, interfaceC3048a2, 6, 1000);
                interfaceC3048a2.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new m0(eGDSDateSelectorAttributes, function12, interfaceC24583d2, c3143y, i14));
        }
    }

    /* renamed from: w */
    public static final boolean m193735w(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: x */
    public static final boolean m193736x(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:189:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0117  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m193737y(androidx.compose.p019ui.Modifier r42, zb3.EGDSCalendarAttributes r43, boolean r44, java.lang.String r45, java.lang.String r46, java.time.LocalDate r47, java.lang.String r48, kotlin.jvm.functions.Function0<kotlin.Unit> r49, qa3.EnumC62170c r50, boolean r51, androidx.compose.runtime.InterfaceC3048a r52, int r53, int r54) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1049
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qa3.C62169b.m193737y(androidx.compose.ui.Modifier, zb3.e, boolean, java.lang.String, java.lang.String, java.time.LocalDate, java.lang.String, kotlin.jvm.functions.Function0, qa3.c, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: z */
    public static final boolean m193738z(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }
}
