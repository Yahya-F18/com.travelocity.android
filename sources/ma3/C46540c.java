package ma3;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.C1960j0;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.C1914g0;
import androidx.compose.foundation.gestures.InterfaceC1951z;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2027m;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.layout.InterfaceC2030n;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2135l;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CarouselElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import ic3.EnumC34050b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jb3.C36375d;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C76914j;
import kotlin.C76945q2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import na3.AbstractC53901a;
import na3.CarouselFreeScrollItemSpacingStyle;
import na3.CarouselFreeScrollPeekStyle;
import na3.CarouselFreeScrollVisibleItemStyle;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p002a0.C0009e;
import p002a0.C0012h;
import p002a0.C0015k;
import p002a0.InterfaceC0016l;
import p165d1.C21063i;
import p396l2.C42759h;
import p396l2.C42765n;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p760y0.SnapshotStateList;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: EGDSCarouselFreeScroll.kt */
@Metadata(m122959d1 = {"\u0000®\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0082\u0002\u0010$\u001a\u00020\u00172\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u00132\u001a\b\u0002\u0010\u0018\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\u0016\u0012\u0004\u0012\u00020\u00170\u00152\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00170\u00152%\b\u0002\u0010\u001f\u001a\u001f\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u00152,\u0010#\u001a(\u0012\u0004\u0012\u00020!\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u00170 ¢\u0006\u0002\b\"H\u0007¢\u0006\u0004\b$\u0010%\u001a\u008c\u0002\u0010(\u001a\u00020\u00172\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010'\u001a\u00020&2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u00132\u001a\b\u0002\u0010\u0018\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\u0016\u0012\u0004\u0012\u00020\u00170\u00152\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00170\u00152%\b\u0002\u0010\u001f\u001a\u001f\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u00152,\u0010#\u001a(\u0012\u0004\u0012\u00020!\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u00170 ¢\u0006\u0002\b\"H\u0007¢\u0006\u0004\b(\u0010)\u001a\u000f\u0010*\u001a\u00020\u0006H\u0003¢\u0006\u0004\b*\u0010+\u001a\u000f\u0010,\u001a\u00020\bH\u0002¢\u0006\u0004\b,\u0010-\u001a\u000f\u0010.\u001a\u00020\nH\u0003¢\u0006\u0004\b.\u0010/\u001a\u000f\u00101\u001a\u000200H\u0003¢\u0006\u0004\b1\u00102\u001aÚ\u0001\u00104\u001a\u00020\u00172\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u00103\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u00132\u001a\b\u0002\u0010\u0018\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\u0016\u0012\u0004\u0012\u00020\u00170\u00152\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00170\u00152%\b\u0002\u0010\u001f\u001a\u001f\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u00152,\u0010#\u001a(\u0012\u0004\u0012\u00020!\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u00170 ¢\u0006\u0002\b\"H\u0007¢\u0006\u0004\b4\u00105\u001aä\u0001\u00106\u001a\u00020\u00172\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u00103\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010'\u001a\u00020&2\u001a\b\u0002\u0010\u0018\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\u0016\u0012\u0004\u0012\u00020\u00170\u00152\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00170\u00152%\b\u0002\u0010\u001f\u001a\u001f\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u00152,\u0010#\u001a(\u0012\u0004\u0012\u00020!\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u00170 ¢\u0006\u0002\b\"H\u0007¢\u0006\u0004\b6\u00107\u001aï\u0001\u0010<\u001a\u00020\u00172\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u00109\u001a\u0002082\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010'\u001a\u00020&2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00170\u00152\u0014\b\u0002\u0010;\u001a\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020\u00170\u00152\u001a\b\u0002\u0010\u0018\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\u0016\u0012\u0004\u0012\u00020\u00170\u00152,\u0010#\u001a(\u0012\u0004\u0012\u00020!\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u00170 ¢\u0006\u0002\b\"H\u0007¢\u0006\u0004\b<\u0010=\u001a±\u0001\u0010?\u001a\u00020\u00172\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010>\u001a\u0002082\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010'\u001a\u00020&2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00170\u00152\u001a\b\u0002\u0010\u0018\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\u0016\u0012\u0004\u0012\u00020\u00170\u00152,\u0010#\u001a(\u0012\u0004\u0012\u00020!\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u00170 ¢\u0006\u0002\b\"H\u0007¢\u0006\u0004\b?\u0010@\u001aô\u0001\u0010D\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010A\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010B\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00170\u00152\u0006\u0010'\u001a\u00020&2\u0018\u0010\u0018\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\u0016\u0012\u0004\u0012\u00020\u00170\u00152#\u0010\u001f\u001a\u001f\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u00152,\u0010#\u001a(\u0012\u0004\u0012\u00020!\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(C\u0012\u0004\u0012\u00020\u00170 ¢\u0006\u0002\b\"H\u0003¢\u0006\u0004\bD\u0010E\u001a1\u0010I\u001a\u00020\u0002*\u00020\u00022\u0006\u0010A\u001a\u0002082\u0006\u0010F\u001a\u00020:2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00100GH\u0002¢\u0006\u0004\bI\u0010J\u001aÛ\u0001\u0010K\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010A\u001a\u0002082\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00170\u00152\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020\u00170\u00152\u0018\u0010\u0018\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\u0016\u0012\u0004\u0012\u00020\u00170\u00152\u0006\u0010'\u001a\u00020&2,\u0010#\u001a(\u0012\u0004\u0012\u00020!\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(C\u0012\u0004\u0012\u00020\u00170 ¢\u0006\u0002\b\"H\u0003¢\u0006\u0004\bK\u0010L\u001a-\u0010O\u001a\u00020:2\u0006\u0010M\u001a\u00020:2\u0006\u0010F\u001a\u00020:2\f\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00100\u0016H\u0002¢\u0006\u0004\bO\u0010P\u001a@\u0010U\u001a\u00020\u0002*\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010Q\u001a\u00020\u00192\u0006\u0010R\u001a\u00020\u00192\u0006\u0010S\u001a\u00020\u00192\u0006\u0010T\u001a\u00020\u0019H\u0002ø\u0001\u0000¢\u0006\u0004\bU\u0010V\u001a7\u0010]\u001a\u00020\u00172\u0006\u0010W\u001a\u00020\u00042\u0006\u0010Y\u001a\u00020X2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010Z\u001a\u00020\u00002\u0006\u0010\\\u001a\u00020[H\u0002¢\u0006\u0004\b]\u0010^\u001a'\u0010a\u001a\u00020\u00102\u0006\u0010_\u001a\u00020\u00002\u0006\u0010`\u001a\u00020\u00002\u0006\u0010W\u001a\u00020\u0004H\u0002¢\u0006\u0004\ba\u0010b\u001a1\u0010c\u001a\u00020\u00172\u0006\u0010W\u001a\u00020\u00042\u0018\u0010\u0018\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\u0016\u0012\u0004\u0012\u00020\u00170\u0015H\u0003¢\u0006\u0004\bc\u0010d\u001a?\u0010f\u001a\u00020\u00172\u0006\u0010A\u001a\u0002082\f\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00100e2\u0018\u0010\u0018\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\u0016\u0012\u0004\u0012\u00020\u00170\u0015H\u0003¢\u0006\u0004\bf\u0010g\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006k²\u0006\f\u0010h\u001a\u00020\u00108\nX\u008a\u0084\u0002²\u0006\f\u0010i\u001a\u00020\u00108\nX\u008a\u0084\u0002²\u0006\f\u0010h\u001a\u00020\u00108\nX\u008a\u0084\u0002²\u0006\f\u0010i\u001a\u00020\u00108\nX\u008a\u0084\u0002²\u0006\u000e\u0010j\u001a\u00020\u00108\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "itemCount", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/lazy/LazyListState;", "adaptiveWidthCarouselState", "Lna3/b;", "itemSpacingStyle", "Lna3/d;", "visibleItemStyle", "Lna3/c;", "peekStyle", "Lna3/a;", "innerPaddingStyle", "Landroidx/compose/ui/graphics/f2;", "clipShape", "", "offsetButtonsInExpandedWindow", "persistButtons", "Landroidx/compose/foundation/gestures/z;", "flingBehavior", "Lkotlin/Function1;", "", "", "onPageChanged", "Ll2/h;", "onCarouselWidthChange", "Lkotlin/ParameterName;", "name", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "pageKey", "Lkotlin/Function2;", "Landroidx/compose/foundation/layout/k;", "Lkotlin/ExtensionFunctionType;", "pageContent", "g", "(ILandroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Lna3/b;Lna3/d;Lna3/c;Lna3/a;Landroidx/compose/ui/graphics/f2;ZZLandroidx/compose/foundation/gestures/z;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;III)V", "Landroidx/compose/ui/c$c;", "contentAlignment", "h", "(ILandroidx/compose/ui/Modifier;Landroidx/compose/ui/c$c;Landroidx/compose/foundation/lazy/LazyListState;Lna3/b;Lna3/d;Lna3/c;Lna3/a;Landroidx/compose/ui/graphics/f2;ZZLandroidx/compose/foundation/gestures/z;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;III)V", "z", "(Landroidx/compose/runtime/a;I)Lna3/b;", "B", "()Lna3/d;", "A", "(Landroidx/compose/runtime/a;I)Lna3/c;", "Lna3/a$a;", "y", "(Landroidx/compose/runtime/a;I)Lna3/a$a;", "naturalWidthCarouselState", PhoneLaunchActivity.TAG, "(ILandroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Lna3/a;Landroidx/compose/ui/graphics/f2;ZLandroidx/compose/foundation/gestures/z;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;III)V", "e", "(ILandroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Lna3/a;Landroidx/compose/ui/graphics/f2;ZLandroidx/compose/foundation/gestures/z;Landroidx/compose/ui/c$c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;III)V", "Landroidx/compose/foundation/ScrollState;", "adaptiveWidthCarouselScrollState", "", "onCarouselItemWidthChange", "d", "(ILandroidx/compose/foundation/ScrollState;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/c$c;Lna3/b;Lna3/d;Lna3/c;Lna3/a;Landroidx/compose/ui/graphics/f2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;III)V", "naturalWidthCarouselScrollState", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ILandroidx/compose/foundation/ScrollState;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/c$c;Lna3/a;Landroidx/compose/ui/graphics/f2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;II)V", "state", "offsetButtonsInExpandedCarousel", "indexes", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;ILandroidx/compose/foundation/lazy/LazyListState;ZZLna3/b;Lna3/d;Lna3/c;Lna3/a;Landroidx/compose/ui/graphics/f2;Landroidx/compose/foundation/gestures/z;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/c$c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;II)V", "carouselWindowWidthInPx", "Ln0/i1;", "isCompletelyVisible", "D", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/ScrollState;FLn0/i1;)Landroidx/compose/ui/Modifier;", "b", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/ScrollState;IZZLna3/b;Lna3/d;Lna3/c;Lna3/a;Landroidx/compose/ui/graphics/f2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/c$c;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;II)V", "itemWidthInPx", "visibilityList", "F", "(FFLjava/util/List;)F", "carouselWindowWidth", CarouselElement.JSON_PROPERTY_ITEM_SPACING, "leadingInnerPadding", "peekWidth", "x", "(Landroidx/compose/ui/Modifier;Lna3/d;FFFF)Landroidx/compose/ui/Modifier;", "lazyListState", "Lxv3/o0;", "scope", "itemSpacingInPx", "Lic3/b;", "scrollDirection", "E", "(Landroidx/compose/foundation/lazy/LazyListState;Lxv3/o0;IILic3/b;)V", "offset", "size", "C", "(IILandroidx/compose/foundation/lazy/LazyListState;)Z", "i", "(Landroidx/compose/foundation/lazy/LazyListState;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Ly0/v;", "l", "(Landroidx/compose/foundation/ScrollState;Ly0/v;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "isFocused", "hovered", "isFirstLaunch", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ma3.c */
/* loaded from: classes7.dex */
public final class C46540c {

    /* compiled from: EGDSCarouselFreeScroll.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/n;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/layout/n;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: ma3.c$a */
    public static final class a extends Lambda implements Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f186664d;

        /* renamed from: e */
        public final /* synthetic */ Function1<C42759h, Unit> f186665e;

        /* renamed from: f */
        public final /* synthetic */ CarouselFreeScrollPeekStyle f186666f;

        /* renamed from: g */
        public final /* synthetic */ CarouselFreeScrollItemSpacingStyle f186667g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC53901a f186668h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC3172f2 f186669i;

        /* renamed from: j */
        public final /* synthetic */ LazyListState f186670j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC3070c.c f186671k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC1951z f186672l;

        /* renamed from: m */
        public final /* synthetic */ Function1<Integer, Object> f186673m;

        /* renamed from: n */
        public final /* synthetic */ CarouselFreeScrollVisibleItemStyle f186674n;

        /* renamed from: o */
        public final /* synthetic */ Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> f186675o;

        /* renamed from: p */
        public final /* synthetic */ InterfaceC0016l f186676p;

        /* renamed from: q */
        public final /* synthetic */ boolean f186677q;

        /* renamed from: r */
        public final /* synthetic */ boolean f186678r;

        /* compiled from: EGDSCarouselFreeScroll.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.carousel.EGDSCarouselFreeScrollKt$CarouselFreeScrollLazyRowContainer$1$1$1", m123675f = "EGDSCarouselFreeScroll.kt", m123676l = {609}, m123677m = "invokeSuspend")
        /* renamed from: ma3.c$a$a, reason: collision with other inner class name */
        public static final class C89958a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f186679d;

            /* renamed from: e */
            public final /* synthetic */ float f186680e;

            /* renamed from: f */
            public final /* synthetic */ Function1<C42759h, Unit> f186681f;

            /* compiled from: EGDSCarouselFreeScroll.kt */
            @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Ll2/h;", "g", "()F"}, m122961k = 3, m122962mv = {1, 9, 0})
            /* renamed from: ma3.c$a$a$a, reason: collision with other inner class name */
            public static final class C89959a extends Lambda implements Function0<C42759h> {

                /* renamed from: d */
                public final /* synthetic */ float f186682d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89959a(float f14) {
                    super(0);
                    this.f186682d = f14;
                }

                /* renamed from: g */
                public final float m146604g() {
                    return this.f186682d;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ C42759h invoke() {
                    return C42759h.m134760k(m146604g());
                }
            }

            /* compiled from: EGDSCarouselFreeScroll.kt */
            @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ll2/h;", "collectedWidth", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 9, 0})
            /* renamed from: ma3.c$a$a$b */
            public static final class b<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ Function1<C42759h, Unit> f186683d;

                /* JADX WARN: Multi-variable type inference failed */
                public b(Function1<? super C42759h, Unit> function1) {
                    this.f186683d = function1;
                }

                /* renamed from: a */
                public final Object m146605a(float f14, @NotNull Continuation<? super Unit> continuation) {
                    this.f186683d.invoke(C42759h.m134760k(f14));
                    return Unit.f159932a;
                }

                @Override // aw3.InterfaceC5606j
                public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                    return m146605a(((C42759h) obj).m134769v(), continuation);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C89958a(float f14, Function1<? super C42759h, Unit> function1, Continuation<? super C89958a> continuation) {
                super(2, continuation);
                this.f186680e = f14;
                this.f186681f = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new C89958a(this.f186680e, this.f186681f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f186679d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(C53493s2.m167632s(new C89959a(this.f186680e)));
                    b bVar = new b(this.f186681f);
                    this.f186679d = 1;
                    if (interfaceC5604iM25707t.collect(bVar, this) == objM68194g) {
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
                return ((C89958a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: EGDSCarouselFreeScroll.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/lazy/x;", "", "invoke", "(Landroidx/compose/foundation/lazy/x;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: ma3.c$a$b */
        public static final class b extends Lambda implements Function1<InterfaceC2252x, Unit> {

            /* renamed from: d */
            public final /* synthetic */ int f186684d;

            /* renamed from: e */
            public final /* synthetic */ Function1<Integer, Object> f186685e;

            /* renamed from: f */
            public final /* synthetic */ float f186686f;

            /* renamed from: g */
            public final /* synthetic */ CarouselFreeScrollVisibleItemStyle f186687g;

            /* renamed from: h */
            public final /* synthetic */ float f186688h;

            /* renamed from: i */
            public final /* synthetic */ float f186689i;

            /* renamed from: j */
            public final /* synthetic */ float f186690j;

            /* renamed from: k */
            public final /* synthetic */ Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> f186691k;

            /* compiled from: EGDSCarouselFreeScroll.kt */
            @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u000b¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/foundation/lazy/c;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
            @SourceDebugExtension
            /* renamed from: ma3.c$a$b$a, reason: collision with other inner class name */
            public static final class C89960a extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ float f186692d;

                /* renamed from: e */
                public final /* synthetic */ int f186693e;

                /* renamed from: f */
                public final /* synthetic */ CarouselFreeScrollVisibleItemStyle f186694f;

                /* renamed from: g */
                public final /* synthetic */ float f186695g;

                /* renamed from: h */
                public final /* synthetic */ float f186696h;

                /* renamed from: i */
                public final /* synthetic */ float f186697i;

                /* renamed from: j */
                public final /* synthetic */ Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> f186698j;

                /* compiled from: EGDSCarouselFreeScroll.kt */
                @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
                /* renamed from: ma3.c$a$b$a$a, reason: collision with other inner class name */
                public static final class C89961a extends Lambda implements Function1<InterfaceC77038w, Unit> {

                    /* renamed from: d */
                    public final /* synthetic */ Context f186699d;

                    /* renamed from: e */
                    public final /* synthetic */ int f186700e;

                    /* renamed from: f */
                    public final /* synthetic */ int f186701f;

                    /* renamed from: g */
                    public final /* synthetic */ String f186702g;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C89961a(Context context, int i14, int i15, String str) {
                        super(1);
                        this.f186699d = context;
                        this.f186700e = i14;
                        this.f186701f = i15;
                        this.f186702g = str;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                        invoke2(interfaceC77038w);
                        return Unit.f159932a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull InterfaceC77038w semantics) {
                        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                        C77035t.m241632d0(semantics, C46538a.m146563a(this.f186699d, this.f186700e, this.f186701f));
                        C77035t.m241664t0(semantics, this.f186702g);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C89960a(float f14, int i14, CarouselFreeScrollVisibleItemStyle carouselFreeScrollVisibleItemStyle, float f15, float f16, float f17, Function4<? super InterfaceC2021k, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function4) {
                    super(4);
                    this.f186692d = f14;
                    this.f186693e = i14;
                    this.f186694f = carouselFreeScrollVisibleItemStyle;
                    this.f186695g = f15;
                    this.f186696h = f16;
                    this.f186697i = f17;
                    this.f186698j = function4;
                }

                /* renamed from: a */
                private static final boolean m146606a(InterfaceC53426d3<Boolean> interfaceC53426d3) {
                    return interfaceC53426d3.getValue().booleanValue();
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) throws Resources.NotFoundException {
                    invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(@NotNull InterfaceC2082c items, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
                    int i16;
                    Intrinsics.checkNotNullParameter(items, "$this$items");
                    if ((i15 & 14) == 0) {
                        i16 = i15 | (interfaceC3048a.mo12268t(items) ? 4 : 2);
                    } else {
                        i16 = i15;
                    }
                    if ((i15 & 112) == 0) {
                        i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
                    }
                    if ((i16 & 731) == 146 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-1261277505, i16, -1, "com.expediagroup.egds.components.core.composables.carousel.CarouselFreeScrollLazyRowContainer.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EGDSCarouselFreeScroll.kt:639)");
                    }
                    interfaceC3048a.mo12271u(-205455041);
                    if (i14 == 0) {
                        C2049t1.m7612a(C2043r1.m7557A(Modifier.INSTANCE, this.f186692d), interfaceC3048a, 0);
                    }
                    interfaceC3048a.mo12262r();
                    Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
                    int i17 = i16 & 112;
                    String strM146564b = C46538a.m146564b(this.f186693e, i14, interfaceC3048a, i17);
                    interfaceC3048a.mo12271u(-205443297);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = C0015k.m16a();
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    InterfaceC0016l interfaceC0016l = (InterfaceC0016l) objMo12199O;
                    interfaceC3048a.mo12262r();
                    InterfaceC53426d3<Boolean> interfaceC53426d3M10a = C0009e.m10a(interfaceC0016l, interfaceC3048a, 6);
                    Modifier.Companion companion = Modifier.INSTANCE;
                    Modifier modifierM241497e = C77028m.m241497e(C46540c.m146599x(FocusableKt.m6657c(C36375d.m108757d(items.mo7750a(companion, null, C76914j.m240972l(0.0f, 400.0f, C42765n.m134802b(C76945q2.m241077e(C42765n.INSTANCE)), 1, null), null), m146606a(interfaceC53426d3M10a)), false, interfaceC0016l, 1, null), this.f186694f, this.f186695g, this.f186696h, this.f186692d, this.f186697i), true, new C89961a(context, i14, this.f186693e, strM146564b));
                    Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> function4 = this.f186698j;
                    InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                    int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM241497e);
                    InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                    if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                    function4.invoke(C2024l.f10204a, Integer.valueOf(i14), interfaceC3048a, Integer.valueOf(6 | i17));
                    interfaceC3048a.mo12244l();
                    if (i14 == this.f186693e - 1) {
                        C2049t1.m7612a(C2043r1.m7557A(companion, this.f186692d), interfaceC3048a, 0);
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(int i14, Function1<? super Integer, ? extends Object> function1, float f14, CarouselFreeScrollVisibleItemStyle carouselFreeScrollVisibleItemStyle, float f15, float f16, float f17, Function4<? super InterfaceC2021k, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function4) {
                super(1);
                this.f186684d = i14;
                this.f186685e = function1;
                this.f186686f = f14;
                this.f186687g = carouselFreeScrollVisibleItemStyle;
                this.f186688h = f15;
                this.f186689i = f16;
                this.f186690j = f17;
                this.f186691k = function4;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2252x interfaceC2252x) {
                invoke2(interfaceC2252x);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC2252x LazyRow) {
                Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
                int i14 = this.f186684d;
                InterfaceC2252x.m8446e(LazyRow, i14, this.f186685e, null, C76975c.m241306c(-1261277505, true, new C89960a(this.f186686f, i14, this.f186687g, this.f186688h, this.f186689i, this.f186690j, this.f186691k)), 4, null);
            }
        }

        /* compiled from: EGDSCarouselFreeScroll.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: ma3.c$a$c */
        public static final class c extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ LazyListState f186703d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC84103o0 f186704e;

            /* renamed from: f */
            public final /* synthetic */ int f186705f;

            /* renamed from: g */
            public final /* synthetic */ int f186706g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(LazyListState lazyListState, InterfaceC84103o0 interfaceC84103o0, int i14, int i15) {
                super(0);
                this.f186703d = lazyListState;
                this.f186704e = interfaceC84103o0;
                this.f186705f = i14;
                this.f186706g = i15;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                C46540c.m146574E(this.f186703d, this.f186704e, this.f186705f, this.f186706g, EnumC34050b.f129301f);
            }
        }

        /* compiled from: EGDSCarouselFreeScroll.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: ma3.c$a$d */
        public static final class d extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ LazyListState f186707d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC84103o0 f186708e;

            /* renamed from: f */
            public final /* synthetic */ int f186709f;

            /* renamed from: g */
            public final /* synthetic */ int f186710g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(LazyListState lazyListState, InterfaceC84103o0 interfaceC84103o0, int i14, int i15) {
                super(0);
                this.f186707d = lazyListState;
                this.f186708e = interfaceC84103o0;
                this.f186709f = i14;
                this.f186710g = i15;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                C46540c.m146574E(this.f186707d, this.f186708e, this.f186709f, this.f186710g, EnumC34050b.f129300e);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(int i14, Function1<? super C42759h, Unit> function1, CarouselFreeScrollPeekStyle carouselFreeScrollPeekStyle, CarouselFreeScrollItemSpacingStyle carouselFreeScrollItemSpacingStyle, AbstractC53901a abstractC53901a, InterfaceC3172f2 interfaceC3172f2, LazyListState lazyListState, InterfaceC3070c.c cVar, InterfaceC1951z interfaceC1951z, Function1<? super Integer, ? extends Object> function12, CarouselFreeScrollVisibleItemStyle carouselFreeScrollVisibleItemStyle, Function4<? super InterfaceC2021k, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function4, InterfaceC0016l interfaceC0016l, boolean z14, boolean z15) {
            super(3);
            this.f186664d = i14;
            this.f186665e = function1;
            this.f186666f = carouselFreeScrollPeekStyle;
            this.f186667g = carouselFreeScrollItemSpacingStyle;
            this.f186668h = abstractC53901a;
            this.f186669i = interfaceC3172f2;
            this.f186670j = lazyListState;
            this.f186671k = cVar;
            this.f186672l = interfaceC1951z;
            this.f186673m = function12;
            this.f186674n = carouselFreeScrollVisibleItemStyle;
            this.f186675o = function4;
            this.f186676p = interfaceC0016l;
            this.f186677q = z14;
            this.f186678r = z15;
        }

        /* renamed from: g */
        private static final boolean m146602g(InterfaceC53426d3<Boolean> interfaceC53426d3) {
            return interfaceC53426d3.getValue().booleanValue();
        }

        /* renamed from: a */
        public final void m146603a(@NotNull InterfaceC2030n BoxWithConstraints, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            float fM134762p;
            int i16;
            boolean z14;
            InterfaceC3070c.c cVar;
            Object bVar;
            float f14;
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((i14 & 14) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(BoxWithConstraints) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 91) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1072900598, i15, -1, "com.expediagroup.egds.components.core.composables.carousel.CarouselFreeScrollLazyRowContainer.<anonymous> (EGDSCarouselFreeScroll.kt:602)");
            }
            float fMo7530f = BoxWithConstraints.mo7530f();
            boolean z15 = this.f186664d > 1;
            Unit unit = Unit.f159932a;
            interfaceC3048a.mo12271u(1441652803);
            boolean zMo12277w = interfaceC3048a.mo12277w(fMo7530f) | interfaceC3048a.mo12268t(this.f186665e);
            Function1<C42759h, Unit> function1 = this.f186665e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12277w || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new C89958a(fMo7530f, function1, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048a, 70);
            interfaceC3048a.mo12271u(1441660961);
            if (z15) {
                CarouselFreeScrollPeekStyle carouselFreeScrollPeekStyle = this.f186666f;
                C42759h c42759hM134760k = carouselFreeScrollPeekStyle == null ? null : C42759h.m134760k(carouselFreeScrollPeekStyle.m168908a(fMo7530f, interfaceC3048a, 0));
                fM134762p = c42759hM134760k != null ? c42759hM134760k.m134769v() : C42759h.m134762p(0);
            } else {
                fM134762p = C42759h.m134762p(0);
            }
            interfaceC3048a.mo12262r();
            float fM168907a = this.f186667g.m168907a(fMo7530f, interfaceC3048a, 0);
            float fMo168906a = this.f186668h.mo168906a(fMo7530f, interfaceC3048a, 0);
            interfaceC3048a.mo12271u(1441674227);
            float f15 = 0;
            int iMo6757S0 = (C42759h.m134764r(fMo168906a, C42759h.m134762p(f15)) && C42759h.m134764r(fM134762p, C42759h.m134762p(f15))) ? 0 : ((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).mo6757S0(fM168907a);
            interfaceC3048a.mo12262r();
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(fM168907a);
            if (this.f186664d > 1) {
                i16 = iMo6757S0;
                z14 = true;
            } else {
                i16 = iMo6757S0;
                z14 = false;
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(C3080h.m12843a(companion, this.f186669i), 0.0f, 1, null);
            LazyListState lazyListState = this.f186670j;
            InterfaceC3070c.c cVar2 = this.f186671k;
            InterfaceC1951z interfaceC1951z = this.f186672l;
            interfaceC3048a.mo12271u(1441692041);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f186673m) | interfaceC3048a.mo12283y(this.f186664d) | interfaceC3048a.mo12277w(fMo168906a) | interfaceC3048a.mo12268t(this.f186674n) | interfaceC3048a.mo12277w(fMo7530f) | interfaceC3048a.mo12277w(fM168907a) | interfaceC3048a.mo12277w(fM134762p) | interfaceC3048a.mo12268t(this.f186675o);
            int i17 = this.f186664d;
            Function1<Integer, Object> function12 = this.f186673m;
            CarouselFreeScrollVisibleItemStyle carouselFreeScrollVisibleItemStyle = this.f186674n;
            Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> function4 = this.f186675o;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                cVar = cVar2;
                bVar = new b(i17, function12, fMo168906a, carouselFreeScrollVisibleItemStyle, fMo7530f, fM168907a, fM134762p, function4);
                f14 = fMo7530f;
                interfaceC3048a.mo12187I(bVar);
            } else {
                bVar = objMo12199O2;
                cVar = cVar2;
                f14 = fMo7530f;
            }
            interfaceC3048a.mo12262r();
            int i18 = i16;
            C2080b.m7740b(modifierM7573h, lazyListState, null, false, fVarM7434o, cVar, interfaceC1951z, z14, (Function1) bVar, interfaceC3048a, 0, 12);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a));
                interfaceC3048a.mo12187I(c53498u);
                objMo12199O3 = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O3).getCoroutineScope();
            InterfaceC53426d3<Boolean> interfaceC53426d3M13a = C0012h.m13a(this.f186676p, interfaceC3048a, 6);
            float fM146567c = C46539b.m146567c(this.f186677q, f14, interfaceC3048a, 0);
            boolean z16 = (this.f186678r || m146602g(interfaceC53426d3M13a)) && z15;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            C46539b.m146566b(BoxWithConstraints.mo7508d(companion, companion2.m12805h()), C42759h.m134762p((-1) * fM146567c), this.f186670j.getCanScrollBackward() && z16, new c(this.f186670j, coroutineScope, this.f186664d, i18), interfaceC3048a, 0, 0);
            C46539b.m146565a(BoxWithConstraints.mo7508d(companion, companion2.m12803f()), fM146567c, this.f186670j.getCanScrollForward() && z16, new d(this.f186670j, coroutineScope, this.f186664d, i18), interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, Integer num) {
            m146603a(interfaceC2030n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSCarouselFreeScroll.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.carousel.EGDSCarouselFreeScrollKt$ObserveRowPageChanges$1$1", m123675f = "EGDSCarouselFreeScroll.kt", m123676l = {1044}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: ma3.c$a0 */
    public static final class a0 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f186711d;

        /* renamed from: e */
        public final /* synthetic */ SnapshotStateList<Boolean> f186712e;

        /* renamed from: f */
        public final /* synthetic */ ScrollState f186713f;

        /* renamed from: g */
        public final /* synthetic */ Function1<List<Integer>, Unit> f186714g;

        /* compiled from: EGDSCarouselFreeScroll.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lkotlin/Pair;", "", "", "g", "()Lkotlin/Pair;"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: ma3.c$a0$a */
        public static final class a extends Lambda implements Function0<Pair<? extends List<? extends Boolean>, ? extends Boolean>> {

            /* renamed from: d */
            public final /* synthetic */ SnapshotStateList<Boolean> f186715d;

            /* renamed from: e */
            public final /* synthetic */ ScrollState f186716e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(SnapshotStateList<Boolean> snapshotStateList, ScrollState scrollState) {
                super(0);
                this.f186715d = snapshotStateList;
                this.f186716e = scrollState;
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Pair<List<Boolean>, Boolean> invoke() {
                return new Pair<>(this.f186715d.m265897s(), Boolean.valueOf(this.f186716e.isScrollInProgress()));
            }
        }

        /* compiled from: EGDSCarouselFreeScroll.kt */
        @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0018\u0010\u0003\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lkotlin/Pair;", "", "", "<name for destructuring parameter 0>", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/Pair;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: ma3.c$a0$b */
        public static final class b<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ Function1<List<Integer>, Unit> f186717d;

            /* JADX WARN: Multi-variable type inference failed */
            public b(Function1<? super List<Integer>, Unit> function1) {
                this.f186717d = function1;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(@NotNull Pair<? extends List<Boolean>, Boolean> pair, @NotNull Continuation<? super Unit> continuation) {
                List<Boolean> listM122967a = pair.m122967a();
                Function1<List<Integer>, Unit> function1 = this.f186717d;
                List<Boolean> list = listM122967a;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                int i14 = 0;
                for (T t14 : list) {
                    int i15 = i14 + 1;
                    if (i14 < 0) {
                        C41063f.m123537x();
                    }
                    arrayList.add(((Boolean) t14).booleanValue() ? Boxing.m123672d(i14) : null);
                    i14 = i15;
                }
                function1.invoke(CollectionsKt.m123355s0(arrayList));
                return Unit.f159932a;
            }
        }

        /* compiled from: SafeCollector.common.kt */
        @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: ma3.c$a0$c */
        public static final class c implements InterfaceC5604i<Pair<? extends List<? extends Boolean>, ? extends Boolean>> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5604i f186718d;

            /* compiled from: Emitters.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "R", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
            @SourceDebugExtension
            /* renamed from: ma3.c$a0$c$a */
            public static final class a<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC5606j f186719d;

                /* compiled from: Emitters.kt */
                @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.carousel.EGDSCarouselFreeScrollKt$ObserveRowPageChanges$1$1$invokeSuspend$$inlined$filter$1$2", m123675f = "EGDSCarouselFreeScroll.kt", m123676l = {223}, m123677m = "emit")
                @SourceDebugExtension
                /* renamed from: ma3.c$a0$c$a$a, reason: collision with other inner class name */
                public static final class C89962a extends ContinuationImpl {

                    /* renamed from: d */
                    public /* synthetic */ Object f186720d;

                    /* renamed from: e */
                    public int f186721e;

                    public C89962a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.f186720d = obj;
                        this.f186721e |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC5606j interfaceC5606j) {
                    this.f186719d = interfaceC5606j;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof ma3.C46540c.a0.c.a.C89962a
                        if (r0 == 0) goto L13
                        r0 = r6
                        ma3.c$a0$c$a$a r0 = (ma3.C46540c.a0.c.a.C89962a) r0
                        int r1 = r0.f186721e
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f186721e = r1
                        goto L18
                    L13:
                        ma3.c$a0$c$a$a r0 = new ma3.c$a0$c$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.f186720d
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.f186721e
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L83
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.f186719d
                        r6 = r5
                        kotlin.Pair r6 = (kotlin.Pair) r6
                        java.lang.Object r2 = r6.m122967a()
                        java.util.List r2 = (java.util.List) r2
                        java.lang.Object r6 = r6.m122968b()
                        java.lang.Boolean r6 = (java.lang.Boolean) r6
                        boolean r6 = r6.booleanValue()
                        if (r6 != 0) goto L83
                        r6 = r2
                        java.util.Collection r6 = (java.util.Collection) r6
                        boolean r6 = r6.isEmpty()
                        if (r6 != 0) goto L83
                        java.lang.Iterable r2 = (java.lang.Iterable) r2
                        boolean r6 = r2 instanceof java.util.Collection
                        if (r6 == 0) goto L64
                        r6 = r2
                        java.util.Collection r6 = (java.util.Collection) r6
                        boolean r6 = r6.isEmpty()
                        if (r6 == 0) goto L64
                        goto L83
                    L64:
                        java.util.Iterator r6 = r2.iterator()
                    L68:
                        boolean r2 = r6.hasNext()
                        if (r2 == 0) goto L83
                        java.lang.Object r2 = r6.next()
                        java.lang.Boolean r2 = (java.lang.Boolean) r2
                        boolean r2 = r2.booleanValue()
                        if (r2 == 0) goto L68
                        r0.f186721e = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L83
                        return r1
                    L83:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: ma3.C46540c.a0.c.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public c(InterfaceC5604i interfaceC5604i) {
                this.f186718d = interfaceC5604i;
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(@NotNull InterfaceC5606j<? super Pair<? extends List<? extends Boolean>, ? extends Boolean>> interfaceC5606j, @NotNull Continuation continuation) {
                Object objCollect = this.f186718d.collect(new a(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a0(SnapshotStateList<Boolean> snapshotStateList, ScrollState scrollState, Function1<? super List<Integer>, Unit> function1, Continuation<? super a0> continuation) {
            super(2, continuation);
            this.f186712e = snapshotStateList;
            this.f186713f = scrollState;
            this.f186714g = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new a0(this.f186712e, this.f186713f, this.f186714g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f186711d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                c cVar = new c(C5608k.m25707t(C5608k.m25710w(C53493s2.m167632s(new a(this.f186712e, this.f186713f)), 1)));
                b bVar = new b(this.f186714g);
                this.f186711d = 1;
                if (cVar.collect(bVar, this) == objM68194g) {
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
            return ((a0) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EGDSCarouselFreeScroll.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ma3.c$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f186723d;

        /* renamed from: e */
        public final /* synthetic */ int f186724e;

        /* renamed from: f */
        public final /* synthetic */ LazyListState f186725f;

        /* renamed from: g */
        public final /* synthetic */ boolean f186726g;

        /* renamed from: h */
        public final /* synthetic */ boolean f186727h;

        /* renamed from: i */
        public final /* synthetic */ CarouselFreeScrollItemSpacingStyle f186728i;

        /* renamed from: j */
        public final /* synthetic */ CarouselFreeScrollVisibleItemStyle f186729j;

        /* renamed from: k */
        public final /* synthetic */ CarouselFreeScrollPeekStyle f186730k;

        /* renamed from: l */
        public final /* synthetic */ AbstractC53901a f186731l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC3172f2 f186732m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC1951z f186733n;

        /* renamed from: o */
        public final /* synthetic */ Function1<C42759h, Unit> f186734o;

        /* renamed from: p */
        public final /* synthetic */ InterfaceC3070c.c f186735p;

        /* renamed from: q */
        public final /* synthetic */ Function1<List<Integer>, Unit> f186736q;

        /* renamed from: r */
        public final /* synthetic */ Function1<Integer, Object> f186737r;

        /* renamed from: s */
        public final /* synthetic */ Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> f186738s;

        /* renamed from: t */
        public final /* synthetic */ int f186739t;

        /* renamed from: u */
        public final /* synthetic */ int f186740u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Modifier modifier, int i14, LazyListState lazyListState, boolean z14, boolean z15, CarouselFreeScrollItemSpacingStyle carouselFreeScrollItemSpacingStyle, CarouselFreeScrollVisibleItemStyle carouselFreeScrollVisibleItemStyle, CarouselFreeScrollPeekStyle carouselFreeScrollPeekStyle, AbstractC53901a abstractC53901a, InterfaceC3172f2 interfaceC3172f2, InterfaceC1951z interfaceC1951z, Function1<? super C42759h, Unit> function1, InterfaceC3070c.c cVar, Function1<? super List<Integer>, Unit> function12, Function1<? super Integer, ? extends Object> function13, Function4<? super InterfaceC2021k, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function4, int i15, int i16) {
            super(2);
            this.f186723d = modifier;
            this.f186724e = i14;
            this.f186725f = lazyListState;
            this.f186726g = z14;
            this.f186727h = z15;
            this.f186728i = carouselFreeScrollItemSpacingStyle;
            this.f186729j = carouselFreeScrollVisibleItemStyle;
            this.f186730k = carouselFreeScrollPeekStyle;
            this.f186731l = abstractC53901a;
            this.f186732m = interfaceC3172f2;
            this.f186733n = interfaceC1951z;
            this.f186734o = function1;
            this.f186735p = cVar;
            this.f186736q = function12;
            this.f186737r = function13;
            this.f186738s = function4;
            this.f186739t = i15;
            this.f186740u = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C46540c.m146576a(this.f186723d, this.f186724e, this.f186725f, this.f186726g, this.f186727h, this.f186728i, this.f186729j, this.f186730k, this.f186731l, this.f186732m, this.f186733n, this.f186734o, this.f186735p, this.f186736q, this.f186737r, this.f186738s, interfaceC3048a, C53512x1.m167679a(this.f186739t | 1), C53512x1.m167679a(this.f186740u));
        }
    }

    /* compiled from: EGDSCarouselFreeScroll.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ma3.c$b0 */
    public static final class b0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ScrollState f186741d;

        /* renamed from: e */
        public final /* synthetic */ SnapshotStateList<Boolean> f186742e;

        /* renamed from: f */
        public final /* synthetic */ Function1<List<Integer>, Unit> f186743f;

        /* renamed from: g */
        public final /* synthetic */ int f186744g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b0(ScrollState scrollState, SnapshotStateList<Boolean> snapshotStateList, Function1<? super List<Integer>, Unit> function1, int i14) {
            super(2);
            this.f186741d = scrollState;
            this.f186742e = snapshotStateList;
            this.f186743f = function1;
            this.f186744g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C46540c.m146587l(this.f186741d, this.f186742e, this.f186743f, interfaceC3048a, C53512x1.m167679a(this.f186744g | 1));
        }
    }

    /* compiled from: EGDSCarouselFreeScroll.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/n;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/layout/n;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: ma3.c$c */
    public static final class c extends Lambda implements Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f186745d;

        /* renamed from: e */
        public final /* synthetic */ Function1<C42759h, Unit> f186746e;

        /* renamed from: f */
        public final /* synthetic */ CarouselFreeScrollPeekStyle f186747f;

        /* renamed from: g */
        public final /* synthetic */ CarouselFreeScrollItemSpacingStyle f186748g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC53901a f186749h;

        /* renamed from: i */
        public final /* synthetic */ CarouselFreeScrollVisibleItemStyle f186750i;

        /* renamed from: j */
        public final /* synthetic */ Function1<Float, Unit> f186751j;

        /* renamed from: k */
        public final /* synthetic */ ScrollState f186752k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC3172f2 f186753l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC3070c.c f186754m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC0016l f186755n;

        /* renamed from: o */
        public final /* synthetic */ boolean f186756o;

        /* renamed from: p */
        public final /* synthetic */ boolean f186757p;

        /* renamed from: q */
        public final /* synthetic */ Function1<List<Integer>, Unit> f186758q;

        /* renamed from: r */
        public final /* synthetic */ Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> f186759r;

        /* compiled from: EGDSCarouselFreeScroll.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.carousel.EGDSCarouselFreeScrollKt$CarouselFreeScrollRowContainer$1$1$1", m123675f = "EGDSCarouselFreeScroll.kt", m123676l = {777}, m123677m = "invokeSuspend")
        /* renamed from: ma3.c$c$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f186760d;

            /* renamed from: e */
            public final /* synthetic */ float f186761e;

            /* renamed from: f */
            public final /* synthetic */ Function1<C42759h, Unit> f186762f;

            /* compiled from: EGDSCarouselFreeScroll.kt */
            @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Ll2/h;", "g", "()F"}, m122961k = 3, m122962mv = {1, 9, 0})
            /* renamed from: ma3.c$c$a$a, reason: collision with other inner class name */
            public static final class C89963a extends Lambda implements Function0<C42759h> {

                /* renamed from: d */
                public final /* synthetic */ float f186763d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89963a(float f14) {
                    super(0);
                    this.f186763d = f14;
                }

                /* renamed from: g */
                public final float m146612g() {
                    return this.f186763d;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ C42759h invoke() {
                    return C42759h.m134760k(m146612g());
                }
            }

            /* compiled from: EGDSCarouselFreeScroll.kt */
            @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ll2/h;", "collectedWidth", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 9, 0})
            /* renamed from: ma3.c$c$a$b */
            public static final class b<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ Function1<C42759h, Unit> f186764d;

                /* JADX WARN: Multi-variable type inference failed */
                public b(Function1<? super C42759h, Unit> function1) {
                    this.f186764d = function1;
                }

                /* renamed from: a */
                public final Object m146613a(float f14, @NotNull Continuation<? super Unit> continuation) {
                    this.f186764d.invoke(C42759h.m134760k(f14));
                    return Unit.f159932a;
                }

                @Override // aw3.InterfaceC5606j
                public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                    return m146613a(((C42759h) obj).m134769v(), continuation);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(float f14, Function1<? super C42759h, Unit> function1, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f186761e = f14;
                this.f186762f = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new a(this.f186761e, this.f186762f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f186760d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(C53493s2.m167632s(new C89963a(this.f186761e)));
                    b bVar = new b(this.f186762f);
                    this.f186760d = 1;
                    if (interfaceC5604iM25707t.collect(bVar, this) == objM68194g) {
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
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: EGDSCarouselFreeScroll.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.carousel.EGDSCarouselFreeScrollKt$CarouselFreeScrollRowContainer$1$2$1", m123675f = "EGDSCarouselFreeScroll.kt", m123676l = {807}, m123677m = "invokeSuspend")
        /* renamed from: ma3.c$c$b */
        public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f186765d;

            /* renamed from: e */
            public final /* synthetic */ float f186766e;

            /* renamed from: f */
            public final /* synthetic */ Function1<Float, Unit> f186767f;

            /* compiled from: EGDSCarouselFreeScroll.kt */
            @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
            /* renamed from: ma3.c$c$b$a */
            public static final class a extends Lambda implements Function0<Float> {

                /* renamed from: d */
                public final /* synthetic */ float f186768d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(float f14) {
                    super(0);
                    this.f186768d = f14;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final Float invoke() {
                    return Float.valueOf(this.f186768d);
                }
            }

            /* compiled from: EGDSCarouselFreeScroll.kt */
            @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "itemWidth", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 9, 0})
            /* renamed from: ma3.c$c$b$b, reason: collision with other inner class name */
            public static final class C89964b<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ Function1<Float, Unit> f186769d;

                /* JADX WARN: Multi-variable type inference failed */
                public C89964b(Function1<? super Float, Unit> function1) {
                    this.f186769d = function1;
                }

                /* renamed from: a */
                public final Object m146614a(float f14, @NotNull Continuation<? super Unit> continuation) {
                    this.f186769d.invoke(Boxing.m123671c(f14));
                    return Unit.f159932a;
                }

                @Override // aw3.InterfaceC5606j
                public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                    return m146614a(((Number) obj).floatValue(), continuation);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(float f14, Function1<? super Float, Unit> function1, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f186766e = f14;
                this.f186767f = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new b(this.f186766e, this.f186767f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f186765d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(C53493s2.m167632s(new a(this.f186766e)));
                    C89964b c89964b = new C89964b(this.f186767f);
                    this.f186765d = 1;
                    if (interfaceC5604iM25707t.collect(c89964b, this) == objM68194g) {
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
                return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: EGDSCarouselFreeScroll.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: ma3.c$c$c, reason: collision with other inner class name */
        public static final class C89965c extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Context f186770d;

            /* renamed from: e */
            public final /* synthetic */ int f186771e;

            /* renamed from: f */
            public final /* synthetic */ int f186772f;

            /* renamed from: g */
            public final /* synthetic */ String f186773g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89965c(Context context, int i14, int i15, String str) {
                super(1);
                this.f186770d = context;
                this.f186771e = i14;
                this.f186772f = i15;
                this.f186773g = str;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C77035t.m241632d0(semantics, C46538a.m146563a(this.f186770d, this.f186771e, this.f186772f));
                C77035t.m241664t0(semantics, this.f186773g);
            }
        }

        /* compiled from: EGDSCarouselFreeScroll.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: ma3.c$c$d */
        public static final class d extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC84103o0 f186774d;

            /* renamed from: e */
            public final /* synthetic */ float f186775e;

            /* renamed from: f */
            public final /* synthetic */ float f186776f;

            /* renamed from: g */
            public final /* synthetic */ SnapshotStateList<Boolean> f186777g;

            /* renamed from: h */
            public final /* synthetic */ ScrollState f186778h;

            /* compiled from: EGDSCarouselFreeScroll.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
            @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.carousel.EGDSCarouselFreeScrollKt$CarouselFreeScrollRowContainer$1$4$1", m123675f = "EGDSCarouselFreeScroll.kt", m123676l = {899}, m123677m = "invokeSuspend")
            /* renamed from: ma3.c$c$d$a */
            public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f186779d;

                /* renamed from: e */
                public final /* synthetic */ float f186780e;

                /* renamed from: f */
                public final /* synthetic */ float f186781f;

                /* renamed from: g */
                public final /* synthetic */ SnapshotStateList<Boolean> f186782g;

                /* renamed from: h */
                public final /* synthetic */ ScrollState f186783h;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(float f14, float f15, SnapshotStateList<Boolean> snapshotStateList, ScrollState scrollState, Continuation<? super a> continuation) {
                    super(2, continuation);
                    this.f186780e = f14;
                    this.f186781f = f15;
                    this.f186782g = snapshotStateList;
                    this.f186783h = scrollState;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new a(this.f186780e, this.f186781f, this.f186782g, this.f186783h, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f186779d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        float fM146575F = C46540c.m146575F(this.f186780e, this.f186781f, this.f186782g);
                        this.f186779d = 1;
                        if (C1914g0.m6875b(this.f186783h, -fM146575F, null, this, 2, null) == objM68194g) {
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
                    return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(InterfaceC84103o0 interfaceC84103o0, float f14, float f15, SnapshotStateList<Boolean> snapshotStateList, ScrollState scrollState) {
                super(0);
                this.f186774d = interfaceC84103o0;
                this.f186775e = f14;
                this.f186776f = f15;
                this.f186777g = snapshotStateList;
                this.f186778h = scrollState;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                C84086k.m264625d(this.f186774d, null, null, new a(this.f186775e, this.f186776f, this.f186777g, this.f186778h, null), 3, null);
            }
        }

        /* compiled from: EGDSCarouselFreeScroll.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: ma3.c$c$e */
        public static final class e extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC84103o0 f186784d;

            /* renamed from: e */
            public final /* synthetic */ float f186785e;

            /* renamed from: f */
            public final /* synthetic */ float f186786f;

            /* renamed from: g */
            public final /* synthetic */ SnapshotStateList<Boolean> f186787g;

            /* renamed from: h */
            public final /* synthetic */ ScrollState f186788h;

            /* compiled from: EGDSCarouselFreeScroll.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
            @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.carousel.EGDSCarouselFreeScrollKt$CarouselFreeScrollRowContainer$1$5$1", m123675f = "EGDSCarouselFreeScroll.kt", m123676l = {915}, m123677m = "invokeSuspend")
            /* renamed from: ma3.c$c$e$a */
            public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f186789d;

                /* renamed from: e */
                public final /* synthetic */ float f186790e;

                /* renamed from: f */
                public final /* synthetic */ float f186791f;

                /* renamed from: g */
                public final /* synthetic */ SnapshotStateList<Boolean> f186792g;

                /* renamed from: h */
                public final /* synthetic */ ScrollState f186793h;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(float f14, float f15, SnapshotStateList<Boolean> snapshotStateList, ScrollState scrollState, Continuation<? super a> continuation) {
                    super(2, continuation);
                    this.f186790e = f14;
                    this.f186791f = f15;
                    this.f186792g = snapshotStateList;
                    this.f186793h = scrollState;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new a(this.f186790e, this.f186791f, this.f186792g, this.f186793h, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f186789d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        float fM146575F = C46540c.m146575F(this.f186790e, this.f186791f, this.f186792g);
                        ScrollState scrollState = this.f186793h;
                        this.f186789d = 1;
                        if (C1914g0.m6875b(scrollState, fM146575F, null, this, 2, null) == objM68194g) {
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
                    return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(InterfaceC84103o0 interfaceC84103o0, float f14, float f15, SnapshotStateList<Boolean> snapshotStateList, ScrollState scrollState) {
                super(0);
                this.f186784d = interfaceC84103o0;
                this.f186785e = f14;
                this.f186786f = f15;
                this.f186787g = snapshotStateList;
                this.f186788h = scrollState;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                C84086k.m264625d(this.f186784d, null, null, new a(this.f186785e, this.f186786f, this.f186787g, this.f186788h, null), 3, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(int i14, Function1<? super C42759h, Unit> function1, CarouselFreeScrollPeekStyle carouselFreeScrollPeekStyle, CarouselFreeScrollItemSpacingStyle carouselFreeScrollItemSpacingStyle, AbstractC53901a abstractC53901a, CarouselFreeScrollVisibleItemStyle carouselFreeScrollVisibleItemStyle, Function1<? super Float, Unit> function12, ScrollState scrollState, InterfaceC3172f2 interfaceC3172f2, InterfaceC3070c.c cVar, InterfaceC0016l interfaceC0016l, boolean z14, boolean z15, Function1<? super List<Integer>, Unit> function13, Function4<? super InterfaceC2021k, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function4) {
            super(3);
            this.f186745d = i14;
            this.f186746e = function1;
            this.f186747f = carouselFreeScrollPeekStyle;
            this.f186748g = carouselFreeScrollItemSpacingStyle;
            this.f186749h = abstractC53901a;
            this.f186750i = carouselFreeScrollVisibleItemStyle;
            this.f186751j = function12;
            this.f186752k = scrollState;
            this.f186753l = interfaceC3172f2;
            this.f186754m = cVar;
            this.f186755n = interfaceC0016l;
            this.f186756o = z14;
            this.f186757p = z15;
            this.f186758q = function13;
            this.f186759r = function4;
        }

        /* renamed from: g */
        public static final boolean m146609g(InterfaceC53426d3<Boolean> interfaceC53426d3) {
            return interfaceC53426d3.getValue().booleanValue();
        }

        /* renamed from: h */
        public static final boolean m146610h(InterfaceC53426d3<Boolean> interfaceC53426d3) {
            return interfaceC53426d3.getValue().booleanValue();
        }

        /* JADX WARN: Removed duplicated region for block: B:61:0x017d  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void m146611a(@org.jetbrains.annotations.NotNull androidx.compose.foundation.layout.InterfaceC2030n r30, androidx.compose.runtime.InterfaceC3048a r31, int r32) throws android.content.res.Resources.NotFoundException {
            /*
                Method dump skipped, instructions count: 1161
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ma3.C46540c.c.m146611a(androidx.compose.foundation.layout.n, androidx.compose.runtime.a, int):void");
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m146611a(interfaceC2030n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSCarouselFreeScroll.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ma3.c$c0 */
    public static final class c0 extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ CarouselFreeScrollVisibleItemStyle f186794d;

        /* renamed from: e */
        public final /* synthetic */ float f186795e;

        /* renamed from: f */
        public final /* synthetic */ float f186796f;

        /* renamed from: g */
        public final /* synthetic */ float f186797g;

        /* renamed from: h */
        public final /* synthetic */ float f186798h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c0(CarouselFreeScrollVisibleItemStyle carouselFreeScrollVisibleItemStyle, float f14, float f15, float f16, float f17) {
            super(3);
            this.f186794d = carouselFreeScrollVisibleItemStyle;
            this.f186795e = f14;
            this.f186796f = f15;
            this.f186797g = f16;
            this.f186798h = f17;
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m146615a(@NotNull Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2;
            Modifier modifierM7557A;
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(66156165);
            if (C3049b.m12463J()) {
                C3049b.m12472S(66156165, i14, -1, "com.expediagroup.egds.components.core.composables.carousel.buildItemWidthModifier.<anonymous> (EGDSCarouselFreeScroll.kt:944)");
            }
            CarouselFreeScrollVisibleItemStyle carouselFreeScrollVisibleItemStyle = this.f186794d;
            if (carouselFreeScrollVisibleItemStyle == null) {
                modifierM7557A = null;
                interfaceC3048a2 = interfaceC3048a;
            } else {
                interfaceC3048a2 = interfaceC3048a;
                modifierM7557A = C2043r1.m7557A(Modifier.INSTANCE, carouselFreeScrollVisibleItemStyle.m168909a(this.f186795e, this.f186796f, this.f186797g, this.f186798h, interfaceC3048a2, 0));
            }
            if (modifierM7557A == null) {
                modifierM7557A = C2043r1.m7565I(Modifier.INSTANCE, null, false, 3, null);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a2.mo12262r();
            return modifierM7557A;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m146615a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: EGDSCarouselFreeScroll.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ma3.c$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f186799d;

        /* renamed from: e */
        public final /* synthetic */ ScrollState f186800e;

        /* renamed from: f */
        public final /* synthetic */ int f186801f;

        /* renamed from: g */
        public final /* synthetic */ boolean f186802g;

        /* renamed from: h */
        public final /* synthetic */ boolean f186803h;

        /* renamed from: i */
        public final /* synthetic */ CarouselFreeScrollItemSpacingStyle f186804i;

        /* renamed from: j */
        public final /* synthetic */ CarouselFreeScrollVisibleItemStyle f186805j;

        /* renamed from: k */
        public final /* synthetic */ CarouselFreeScrollPeekStyle f186806k;

        /* renamed from: l */
        public final /* synthetic */ AbstractC53901a f186807l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC3172f2 f186808m;

        /* renamed from: n */
        public final /* synthetic */ Function1<C42759h, Unit> f186809n;

        /* renamed from: o */
        public final /* synthetic */ Function1<Float, Unit> f186810o;

        /* renamed from: p */
        public final /* synthetic */ Function1<List<Integer>, Unit> f186811p;

        /* renamed from: q */
        public final /* synthetic */ InterfaceC3070c.c f186812q;

        /* renamed from: r */
        public final /* synthetic */ Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> f186813r;

        /* renamed from: s */
        public final /* synthetic */ int f186814s;

        /* renamed from: t */
        public final /* synthetic */ int f186815t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(Modifier modifier, ScrollState scrollState, int i14, boolean z14, boolean z15, CarouselFreeScrollItemSpacingStyle carouselFreeScrollItemSpacingStyle, CarouselFreeScrollVisibleItemStyle carouselFreeScrollVisibleItemStyle, CarouselFreeScrollPeekStyle carouselFreeScrollPeekStyle, AbstractC53901a abstractC53901a, InterfaceC3172f2 interfaceC3172f2, Function1<? super C42759h, Unit> function1, Function1<? super Float, Unit> function12, Function1<? super List<Integer>, Unit> function13, InterfaceC3070c.c cVar, Function4<? super InterfaceC2021k, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function4, int i15, int i16) {
            super(2);
            this.f186799d = modifier;
            this.f186800e = scrollState;
            this.f186801f = i14;
            this.f186802g = z14;
            this.f186803h = z15;
            this.f186804i = carouselFreeScrollItemSpacingStyle;
            this.f186805j = carouselFreeScrollVisibleItemStyle;
            this.f186806k = carouselFreeScrollPeekStyle;
            this.f186807l = abstractC53901a;
            this.f186808m = interfaceC3172f2;
            this.f186809n = function1;
            this.f186810o = function12;
            this.f186811p = function13;
            this.f186812q = cVar;
            this.f186813r = function4;
            this.f186814s = i15;
            this.f186815t = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C46540c.m146577b(this.f186799d, this.f186800e, this.f186801f, this.f186802g, this.f186803h, this.f186804i, this.f186805j, this.f186806k, this.f186807l, this.f186808m, this.f186809n, this.f186810o, this.f186811p, this.f186812q, this.f186813r, interfaceC3048a, C53512x1.m167679a(this.f186814s | 1), C53512x1.m167679a(this.f186815t));
        }
    }

    /* compiled from: EGDSCarouselFreeScroll.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: ma3.c$d0 */
    public static final class d0 extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ ScrollState f186816d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f186817e;

        /* renamed from: f */
        public final /* synthetic */ float f186818f;

        /* compiled from: EGDSCarouselFreeScroll.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/layout/w;", "layoutCoordinates", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/w;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: ma3.c$d0$a */
        public static final class a extends Lambda implements Function1<InterfaceC3348w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ ScrollState f186819d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f186820e;

            /* renamed from: f */
            public final /* synthetic */ float f186821f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ScrollState scrollState, InterfaceC53449i1<Boolean> interfaceC53449i1, float f14) {
                super(1);
                this.f186819d = scrollState;
                this.f186820e = interfaceC53449i1;
                this.f186821f = f14;
            }

            /* renamed from: a */
            public final void m146617a(@NotNull InterfaceC3348w layoutCoordinates) {
                Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
                int iM6678j = this.f186819d.m6678j();
                C21063i c21063iM14156a = C3350x.m14156a(layoutCoordinates);
                float f14 = iM6678j;
                this.f186820e.setValue(Boolean.valueOf(0.0f <= c21063iM14156a.m61930o() - f14 && c21063iM14156a.m61931p() - f14 <= this.f186821f));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3348w interfaceC3348w) {
                m146617a(interfaceC3348w);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d0(ScrollState scrollState, InterfaceC53449i1<Boolean> interfaceC53449i1, float f14) {
            super(3);
            this.f186816d = scrollState;
            this.f186817e = interfaceC53449i1;
            this.f186818f = f14;
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m146616a(@NotNull Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(363745034);
            if (C3049b.m12463J()) {
                C3049b.m12472S(363745034, i14, -1, "com.expediagroup.egds.components.core.composables.carousel.observeItemVisibility.<anonymous> (EGDSCarouselFreeScroll.kt:733)");
            }
            interfaceC3048a.mo12271u(-121325342);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f186816d) | interfaceC3048a.mo12268t(this.f186817e) | interfaceC3048a.mo12277w(this.f186818f);
            ScrollState scrollState = this.f186816d;
            InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f186817e;
            float f14 = this.f186818f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(scrollState, interfaceC53449i1, f14);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(composed, (Function1) objMo12199O);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM14150a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m146616a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: EGDSCarouselFreeScroll.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ma3.c$e */
    public static final class e extends Lambda implements Function1<List<? extends Integer>, Unit> {

        /* renamed from: d */
        public static final e f186822d = new e();

        public e() {
            super(1);
        }

        /* renamed from: a */
        public final void m146618a(@NotNull List<Integer> it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends Integer> list) {
            m146618a(list);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSCarouselFreeScroll.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.carousel.EGDSCarouselFreeScrollKt$scrollBy$1", m123675f = "EGDSCarouselFreeScroll.kt", m123676l = {987}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: ma3.c$e0 */
    public static final class e0 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f186823d;

        /* renamed from: e */
        public final /* synthetic */ LazyListState f186824e;

        /* renamed from: f */
        public final /* synthetic */ EnumC34050b f186825f;

        /* renamed from: g */
        public final /* synthetic */ int f186826g;

        /* renamed from: h */
        public final /* synthetic */ int f186827h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e0(LazyListState lazyListState, EnumC34050b enumC34050b, int i14, int i15, Continuation<? super e0> continuation) {
            super(2, continuation);
            this.f186824e = lazyListState;
            this.f186825f = enumC34050b;
            this.f186826g = i14;
            this.f186827h = i15;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new e0(this.f186824e, this.f186825f, this.f186826g, this.f186827h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f186823d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                List<InterfaceC2135l> listMo7673h = this.f186824e.m7718t().mo7673h();
                LazyListState lazyListState = this.f186824e;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listMo7673h) {
                    InterfaceC2135l interfaceC2135l = (InterfaceC2135l) obj2;
                    if (C46540c.m146572C(interfaceC2135l.getOffset(), interfaceC2135l.getSize(), lazyListState)) {
                        arrayList.add(obj2);
                    }
                }
                int size = arrayList.size();
                int iM7713o = this.f186824e.m7713o();
                int iM7712n = this.f186824e.m7712n();
                if (!arrayList.isEmpty()) {
                    iM7712n = ((InterfaceC2135l) CollectionsKt.m123361v0(arrayList)).getIndex() + (size * this.f186825f.getMovementFactor());
                } else if (this.f186825f == EnumC34050b.f129300e) {
                    iM7712n++;
                } else if (iM7713o <= 0) {
                    iM7712n--;
                }
                int iM123979q = C41123b.m123979q(iM7712n, 0, this.f186826g - 1);
                LazyListState lazyListState2 = this.f186824e;
                int i15 = -((int) (this.f186827h / 2.0d));
                this.f186823d = 1;
                if (lazyListState2.m7707g(iM123979q, i15, this) == objM68194g) {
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
            return ((e0) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EGDSCarouselFreeScroll.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ma3.c$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f186829d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f186830e;

        /* renamed from: f */
        public final /* synthetic */ LazyListState f186831f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC53901a f186832g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC3172f2 f186833h;

        /* renamed from: i */
        public final /* synthetic */ boolean f186834i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC1951z f186835j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC3070c.c f186836k;

        /* renamed from: l */
        public final /* synthetic */ Function1<List<Integer>, Unit> f186837l;

        /* renamed from: m */
        public final /* synthetic */ Function1<C42759h, Unit> f186838m;

        /* renamed from: n */
        public final /* synthetic */ Function1<Integer, Object> f186839n;

        /* renamed from: o */
        public final /* synthetic */ Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> f186840o;

        /* renamed from: p */
        public final /* synthetic */ int f186841p;

        /* renamed from: q */
        public final /* synthetic */ int f186842q;

        /* renamed from: r */
        public final /* synthetic */ int f186843r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(int i14, Modifier modifier, LazyListState lazyListState, AbstractC53901a abstractC53901a, InterfaceC3172f2 interfaceC3172f2, boolean z14, InterfaceC1951z interfaceC1951z, InterfaceC3070c.c cVar, Function1<? super List<Integer>, Unit> function1, Function1<? super C42759h, Unit> function12, Function1<? super Integer, ? extends Object> function13, Function4<? super InterfaceC2021k, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function4, int i15, int i16, int i17) {
            super(2);
            this.f186829d = i14;
            this.f186830e = modifier;
            this.f186831f = lazyListState;
            this.f186832g = abstractC53901a;
            this.f186833h = interfaceC3172f2;
            this.f186834i = z14;
            this.f186835j = interfaceC1951z;
            this.f186836k = cVar;
            this.f186837l = function1;
            this.f186838m = function12;
            this.f186839n = function13;
            this.f186840o = function4;
            this.f186841p = i15;
            this.f186842q = i16;
            this.f186843r = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C46540c.m146580e(this.f186829d, this.f186830e, this.f186831f, this.f186832g, this.f186833h, this.f186834i, this.f186835j, this.f186836k, this.f186837l, this.f186838m, this.f186839n, this.f186840o, interfaceC3048a, C53512x1.m167679a(this.f186841p | 1), C53512x1.m167679a(this.f186842q), this.f186843r);
        }
    }

    /* compiled from: EGDSCarouselFreeScroll.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ma3.c$j */
    public static final class j extends Lambda implements Function1<List<? extends Integer>, Unit> {

        /* renamed from: d */
        public static final j f186846d = new j();

        public j() {
            super(1);
        }

        /* renamed from: a */
        public final void m146622a(@NotNull List<Integer> it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends Integer> list) {
            m146622a(list);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSCarouselFreeScroll.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ma3.c$k */
    public static final class k extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f186847d;

        /* renamed from: e */
        public final /* synthetic */ ScrollState f186848e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f186849f;

        /* renamed from: g */
        public final /* synthetic */ boolean f186850g;

        /* renamed from: h */
        public final /* synthetic */ boolean f186851h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC3070c.c f186852i;

        /* renamed from: j */
        public final /* synthetic */ CarouselFreeScrollItemSpacingStyle f186853j;

        /* renamed from: k */
        public final /* synthetic */ CarouselFreeScrollVisibleItemStyle f186854k;

        /* renamed from: l */
        public final /* synthetic */ CarouselFreeScrollPeekStyle f186855l;

        /* renamed from: m */
        public final /* synthetic */ AbstractC53901a f186856m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC3172f2 f186857n;

        /* renamed from: o */
        public final /* synthetic */ Function1<C42759h, Unit> f186858o;

        /* renamed from: p */
        public final /* synthetic */ Function1<Float, Unit> f186859p;

        /* renamed from: q */
        public final /* synthetic */ Function1<List<Integer>, Unit> f186860q;

        /* renamed from: r */
        public final /* synthetic */ Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> f186861r;

        /* renamed from: s */
        public final /* synthetic */ int f186862s;

        /* renamed from: t */
        public final /* synthetic */ int f186863t;

        /* renamed from: u */
        public final /* synthetic */ int f186864u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k(int i14, ScrollState scrollState, Modifier modifier, boolean z14, boolean z15, InterfaceC3070c.c cVar, CarouselFreeScrollItemSpacingStyle carouselFreeScrollItemSpacingStyle, CarouselFreeScrollVisibleItemStyle carouselFreeScrollVisibleItemStyle, CarouselFreeScrollPeekStyle carouselFreeScrollPeekStyle, AbstractC53901a abstractC53901a, InterfaceC3172f2 interfaceC3172f2, Function1<? super C42759h, Unit> function1, Function1<? super Float, Unit> function12, Function1<? super List<Integer>, Unit> function13, Function4<? super InterfaceC2021k, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function4, int i15, int i16, int i17) {
            super(2);
            this.f186847d = i14;
            this.f186848e = scrollState;
            this.f186849f = modifier;
            this.f186850g = z14;
            this.f186851h = z15;
            this.f186852i = cVar;
            this.f186853j = carouselFreeScrollItemSpacingStyle;
            this.f186854k = carouselFreeScrollVisibleItemStyle;
            this.f186855l = carouselFreeScrollPeekStyle;
            this.f186856m = abstractC53901a;
            this.f186857n = interfaceC3172f2;
            this.f186858o = function1;
            this.f186859p = function12;
            this.f186860q = function13;
            this.f186861r = function4;
            this.f186862s = i15;
            this.f186863t = i16;
            this.f186864u = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C46540c.m146579d(this.f186847d, this.f186848e, this.f186849f, this.f186850g, this.f186851h, this.f186852i, this.f186853j, this.f186854k, this.f186855l, this.f186856m, this.f186857n, this.f186858o, this.f186859p, this.f186860q, this.f186861r, interfaceC3048a, C53512x1.m167679a(this.f186862s | 1), C53512x1.m167679a(this.f186863t), this.f186864u);
        }
    }

    /* compiled from: EGDSCarouselFreeScroll.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ma3.c$m */
    public static final class m extends Lambda implements Function1<List<? extends Integer>, Unit> {

        /* renamed from: d */
        public static final m f186866d = new m();

        public m() {
            super(1);
        }

        /* renamed from: a */
        public final void m146624a(@NotNull List<Integer> it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends Integer> list) {
            m146624a(list);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSCarouselFreeScroll.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ma3.c$o */
    public static final class o extends Lambda implements Function1<List<? extends Integer>, Unit> {

        /* renamed from: d */
        public static final o f186868d = new o();

        public o() {
            super(1);
        }

        /* renamed from: a */
        public final void m146626a(@NotNull List<Integer> it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends Integer> list) {
            m146626a(list);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSCarouselFreeScroll.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ma3.c$p */
    public static final class p extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f186869d;

        /* renamed from: e */
        public final /* synthetic */ ScrollState f186870e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f186871f;

        /* renamed from: g */
        public final /* synthetic */ boolean f186872g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC3070c.c f186873h;

        /* renamed from: i */
        public final /* synthetic */ AbstractC53901a f186874i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC3172f2 f186875j;

        /* renamed from: k */
        public final /* synthetic */ Function1<C42759h, Unit> f186876k;

        /* renamed from: l */
        public final /* synthetic */ Function1<List<Integer>, Unit> f186877l;

        /* renamed from: m */
        public final /* synthetic */ Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> f186878m;

        /* renamed from: n */
        public final /* synthetic */ int f186879n;

        /* renamed from: o */
        public final /* synthetic */ int f186880o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public p(int i14, ScrollState scrollState, Modifier modifier, boolean z14, InterfaceC3070c.c cVar, AbstractC53901a abstractC53901a, InterfaceC3172f2 interfaceC3172f2, Function1<? super C42759h, Unit> function1, Function1<? super List<Integer>, Unit> function12, Function4<? super InterfaceC2021k, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function4, int i15, int i16) {
            super(2);
            this.f186869d = i14;
            this.f186870e = scrollState;
            this.f186871f = modifier;
            this.f186872g = z14;
            this.f186873h = cVar;
            this.f186874i = abstractC53901a;
            this.f186875j = interfaceC3172f2;
            this.f186876k = function1;
            this.f186877l = function12;
            this.f186878m = function4;
            this.f186879n = i15;
            this.f186880o = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C46540c.m146578c(this.f186869d, this.f186870e, this.f186871f, this.f186872g, this.f186873h, this.f186874i, this.f186875j, this.f186876k, this.f186877l, this.f186878m, interfaceC3048a, C53512x1.m167679a(this.f186879n | 1), this.f186880o);
        }
    }

    /* compiled from: EGDSCarouselFreeScroll.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ma3.c$r */
    public static final class r extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f186882d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f186883e;

        /* renamed from: f */
        public final /* synthetic */ LazyListState f186884f;

        /* renamed from: g */
        public final /* synthetic */ CarouselFreeScrollItemSpacingStyle f186885g;

        /* renamed from: h */
        public final /* synthetic */ CarouselFreeScrollVisibleItemStyle f186886h;

        /* renamed from: i */
        public final /* synthetic */ CarouselFreeScrollPeekStyle f186887i;

        /* renamed from: j */
        public final /* synthetic */ AbstractC53901a f186888j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC3172f2 f186889k;

        /* renamed from: l */
        public final /* synthetic */ boolean f186890l;

        /* renamed from: m */
        public final /* synthetic */ boolean f186891m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC1951z f186892n;

        /* renamed from: o */
        public final /* synthetic */ Function1<List<Integer>, Unit> f186893o;

        /* renamed from: p */
        public final /* synthetic */ Function1<C42759h, Unit> f186894p;

        /* renamed from: q */
        public final /* synthetic */ Function1<Integer, Object> f186895q;

        /* renamed from: r */
        public final /* synthetic */ Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> f186896r;

        /* renamed from: s */
        public final /* synthetic */ int f186897s;

        /* renamed from: t */
        public final /* synthetic */ int f186898t;

        /* renamed from: u */
        public final /* synthetic */ int f186899u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public r(int i14, Modifier modifier, LazyListState lazyListState, CarouselFreeScrollItemSpacingStyle carouselFreeScrollItemSpacingStyle, CarouselFreeScrollVisibleItemStyle carouselFreeScrollVisibleItemStyle, CarouselFreeScrollPeekStyle carouselFreeScrollPeekStyle, AbstractC53901a abstractC53901a, InterfaceC3172f2 interfaceC3172f2, boolean z14, boolean z15, InterfaceC1951z interfaceC1951z, Function1<? super List<Integer>, Unit> function1, Function1<? super C42759h, Unit> function12, Function1<? super Integer, ? extends Object> function13, Function4<? super InterfaceC2021k, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function4, int i15, int i16, int i17) {
            super(2);
            this.f186882d = i14;
            this.f186883e = modifier;
            this.f186884f = lazyListState;
            this.f186885g = carouselFreeScrollItemSpacingStyle;
            this.f186886h = carouselFreeScrollVisibleItemStyle;
            this.f186887i = carouselFreeScrollPeekStyle;
            this.f186888j = abstractC53901a;
            this.f186889k = interfaceC3172f2;
            this.f186890l = z14;
            this.f186891m = z15;
            this.f186892n = interfaceC1951z;
            this.f186893o = function1;
            this.f186894p = function12;
            this.f186895q = function13;
            this.f186896r = function4;
            this.f186897s = i15;
            this.f186898t = i16;
            this.f186899u = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C46540c.m146582g(this.f186882d, this.f186883e, this.f186884f, this.f186885g, this.f186886h, this.f186887i, this.f186888j, this.f186889k, this.f186890l, this.f186891m, this.f186892n, this.f186893o, this.f186894p, this.f186895q, this.f186896r, interfaceC3048a, C53512x1.m167679a(this.f186897s | 1), C53512x1.m167679a(this.f186898t), this.f186899u);
        }
    }

    /* compiled from: EGDSCarouselFreeScroll.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ma3.c$s */
    public static final class s extends Lambda implements Function1<List<? extends Integer>, Unit> {

        /* renamed from: d */
        public static final s f186900d = new s();

        public s() {
            super(1);
        }

        /* renamed from: a */
        public final void m146628a(@NotNull List<Integer> it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends Integer> list) {
            m146628a(list);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSCarouselFreeScroll.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ma3.c$u */
    public static final class u extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f186902d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f186903e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC3070c.c f186904f;

        /* renamed from: g */
        public final /* synthetic */ LazyListState f186905g;

        /* renamed from: h */
        public final /* synthetic */ CarouselFreeScrollItemSpacingStyle f186906h;

        /* renamed from: i */
        public final /* synthetic */ CarouselFreeScrollVisibleItemStyle f186907i;

        /* renamed from: j */
        public final /* synthetic */ CarouselFreeScrollPeekStyle f186908j;

        /* renamed from: k */
        public final /* synthetic */ AbstractC53901a f186909k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC3172f2 f186910l;

        /* renamed from: m */
        public final /* synthetic */ boolean f186911m;

        /* renamed from: n */
        public final /* synthetic */ boolean f186912n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC1951z f186913o;

        /* renamed from: p */
        public final /* synthetic */ Function1<List<Integer>, Unit> f186914p;

        /* renamed from: q */
        public final /* synthetic */ Function1<C42759h, Unit> f186915q;

        /* renamed from: r */
        public final /* synthetic */ Function1<Integer, Object> f186916r;

        /* renamed from: s */
        public final /* synthetic */ Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> f186917s;

        /* renamed from: t */
        public final /* synthetic */ int f186918t;

        /* renamed from: u */
        public final /* synthetic */ int f186919u;

        /* renamed from: v */
        public final /* synthetic */ int f186920v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public u(int i14, Modifier modifier, InterfaceC3070c.c cVar, LazyListState lazyListState, CarouselFreeScrollItemSpacingStyle carouselFreeScrollItemSpacingStyle, CarouselFreeScrollVisibleItemStyle carouselFreeScrollVisibleItemStyle, CarouselFreeScrollPeekStyle carouselFreeScrollPeekStyle, AbstractC53901a abstractC53901a, InterfaceC3172f2 interfaceC3172f2, boolean z14, boolean z15, InterfaceC1951z interfaceC1951z, Function1<? super List<Integer>, Unit> function1, Function1<? super C42759h, Unit> function12, Function1<? super Integer, ? extends Object> function13, Function4<? super InterfaceC2021k, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function4, int i15, int i16, int i17) {
            super(2);
            this.f186902d = i14;
            this.f186903e = modifier;
            this.f186904f = cVar;
            this.f186905g = lazyListState;
            this.f186906h = carouselFreeScrollItemSpacingStyle;
            this.f186907i = carouselFreeScrollVisibleItemStyle;
            this.f186908j = carouselFreeScrollPeekStyle;
            this.f186909k = abstractC53901a;
            this.f186910l = interfaceC3172f2;
            this.f186911m = z14;
            this.f186912n = z15;
            this.f186913o = interfaceC1951z;
            this.f186914p = function1;
            this.f186915q = function12;
            this.f186916r = function13;
            this.f186917s = function4;
            this.f186918t = i15;
            this.f186919u = i16;
            this.f186920v = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C46540c.m146583h(this.f186902d, this.f186903e, this.f186904f, this.f186905g, this.f186906h, this.f186907i, this.f186908j, this.f186909k, this.f186910l, this.f186911m, this.f186912n, this.f186913o, this.f186914p, this.f186915q, this.f186916r, this.f186917s, interfaceC3048a, C53512x1.m167679a(this.f186918t | 1), C53512x1.m167679a(this.f186919u), this.f186920v);
        }
    }

    /* compiled from: EGDSCarouselFreeScroll.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ma3.c$v */
    public static final class v extends Lambda implements Function1<List<? extends Integer>, Unit> {

        /* renamed from: d */
        public static final v f186921d = new v();

        public v() {
            super(1);
        }

        /* renamed from: a */
        public final void m146630a(@NotNull List<Integer> it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends Integer> list) {
            m146630a(list);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSCarouselFreeScroll.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ma3.c$x */
    public static final class x extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f186923d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f186924e;

        /* renamed from: f */
        public final /* synthetic */ LazyListState f186925f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC53901a f186926g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC3172f2 f186927h;

        /* renamed from: i */
        public final /* synthetic */ boolean f186928i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC1951z f186929j;

        /* renamed from: k */
        public final /* synthetic */ Function1<List<Integer>, Unit> f186930k;

        /* renamed from: l */
        public final /* synthetic */ Function1<C42759h, Unit> f186931l;

        /* renamed from: m */
        public final /* synthetic */ Function1<Integer, Object> f186932m;

        /* renamed from: n */
        public final /* synthetic */ Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> f186933n;

        /* renamed from: o */
        public final /* synthetic */ int f186934o;

        /* renamed from: p */
        public final /* synthetic */ int f186935p;

        /* renamed from: q */
        public final /* synthetic */ int f186936q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public x(int i14, Modifier modifier, LazyListState lazyListState, AbstractC53901a abstractC53901a, InterfaceC3172f2 interfaceC3172f2, boolean z14, InterfaceC1951z interfaceC1951z, Function1<? super List<Integer>, Unit> function1, Function1<? super C42759h, Unit> function12, Function1<? super Integer, ? extends Object> function13, Function4<? super InterfaceC2021k, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function4, int i15, int i16, int i17) {
            super(2);
            this.f186923d = i14;
            this.f186924e = modifier;
            this.f186925f = lazyListState;
            this.f186926g = abstractC53901a;
            this.f186927h = interfaceC3172f2;
            this.f186928i = z14;
            this.f186929j = interfaceC1951z;
            this.f186930k = function1;
            this.f186931l = function12;
            this.f186932m = function13;
            this.f186933n = function4;
            this.f186934o = i15;
            this.f186935p = i16;
            this.f186936q = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C46540c.m146581f(this.f186923d, this.f186924e, this.f186925f, this.f186926g, this.f186927h, this.f186928i, this.f186929j, this.f186930k, this.f186931l, this.f186932m, this.f186933n, interfaceC3048a, C53512x1.m167679a(this.f186934o | 1), C53512x1.m167679a(this.f186935p), this.f186936q);
        }
    }

    /* compiled from: EGDSCarouselFreeScroll.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.carousel.EGDSCarouselFreeScrollKt$ObserveLazyRowPageChanges$1$1", m123675f = "EGDSCarouselFreeScroll.kt", m123676l = {1013}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: ma3.c$y */
    public static final class y extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f186937d;

        /* renamed from: e */
        public final /* synthetic */ LazyListState f186938e;

        /* renamed from: f */
        public final /* synthetic */ Function1<List<Integer>, Unit> f186939f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f186940g;

        /* compiled from: EGDSCarouselFreeScroll.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: ma3.c$y$a */
        public static final class a extends Lambda implements Function0<Boolean> {

            /* renamed from: d */
            public final /* synthetic */ LazyListState f186941d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(LazyListState lazyListState) {
                super(0);
                this.f186941d = lazyListState;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(this.f186941d.isScrollInProgress());
            }
        }

        /* compiled from: EGDSCarouselFreeScroll.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: ma3.c$y$b */
        public static final class b<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ LazyListState f186942d;

            /* renamed from: e */
            public final /* synthetic */ Function1<List<Integer>, Unit> f186943e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f186944f;

            /* JADX WARN: Multi-variable type inference failed */
            public b(LazyListState lazyListState, Function1<? super List<Integer>, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1) {
                this.f186942d = lazyListState;
                this.f186943e = function1;
                this.f186944f = interfaceC53449i1;
            }

            /* renamed from: a */
            public final Object m146632a(boolean z14, @NotNull Continuation<? super Unit> continuation) {
                if (this.f186942d.m7718t().mo7673h().isEmpty() && C46540c.m146585j(this.f186944f)) {
                    C46540c.m146586k(this.f186944f, false);
                    return Unit.f159932a;
                }
                List<InterfaceC2135l> listMo7673h = this.f186942d.m7718t().mo7673h();
                LazyListState lazyListState = this.f186942d;
                ArrayList arrayList = new ArrayList();
                for (T t14 : listMo7673h) {
                    InterfaceC2135l interfaceC2135l = (InterfaceC2135l) t14;
                    if (C46540c.m146572C(interfaceC2135l.getOffset(), interfaceC2135l.getSize(), lazyListState)) {
                        arrayList.add(t14);
                    }
                }
                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
                Iterator<T> it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(Boxing.m123672d(((InterfaceC2135l) it.next()).getIndex()));
                }
                this.f186943e.invoke(arrayList2);
                return Unit.f159932a;
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return m146632a(((Boolean) obj).booleanValue(), continuation);
            }
        }

        /* compiled from: SafeCollector.common.kt */
        @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: ma3.c$y$c */
        public static final class c implements InterfaceC5604i<Boolean> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5604i f186945d;

            /* compiled from: Emitters.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "R", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
            @SourceDebugExtension
            /* renamed from: ma3.c$y$c$a */
            public static final class a<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC5606j f186946d;

                /* compiled from: Emitters.kt */
                @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.carousel.EGDSCarouselFreeScrollKt$ObserveLazyRowPageChanges$1$1$invokeSuspend$$inlined$filter$1$2", m123675f = "EGDSCarouselFreeScroll.kt", m123676l = {223}, m123677m = "emit")
                @SourceDebugExtension
                /* renamed from: ma3.c$y$c$a$a, reason: collision with other inner class name */
                public static final class C89966a extends ContinuationImpl {

                    /* renamed from: d */
                    public /* synthetic */ Object f186947d;

                    /* renamed from: e */
                    public int f186948e;

                    public C89966a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.f186947d = obj;
                        this.f186948e |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC5606j interfaceC5606j) {
                    this.f186946d = interfaceC5606j;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof ma3.C46540c.y.c.a.C89966a
                        if (r0 == 0) goto L13
                        r0 = r6
                        ma3.c$y$c$a$a r0 = (ma3.C46540c.y.c.a.C89966a) r0
                        int r1 = r0.f186948e
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f186948e = r1
                        goto L18
                    L13:
                        ma3.c$y$c$a$a r0 = new ma3.c$y$c$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.f186947d
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.f186948e
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L48
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.f186946d
                        r6 = r5
                        java.lang.Boolean r6 = (java.lang.Boolean) r6
                        boolean r6 = r6.booleanValue()
                        if (r6 != 0) goto L48
                        r0.f186948e = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L48
                        return r1
                    L48:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: ma3.C46540c.y.c.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public c(InterfaceC5604i interfaceC5604i) {
                this.f186945d = interfaceC5604i;
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(@NotNull InterfaceC5606j<? super Boolean> interfaceC5606j, @NotNull Continuation continuation) {
                Object objCollect = this.f186945d.collect(new a(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public y(LazyListState lazyListState, Function1<? super List<Integer>, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super y> continuation) {
            super(2, continuation);
            this.f186938e = lazyListState;
            this.f186939f = function1;
            this.f186940g = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new y(this.f186938e, this.f186939f, this.f186940g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f186937d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                c cVar = new c(C5608k.m25707t(C53493s2.m167632s(new a(this.f186938e))));
                b bVar = new b(this.f186938e, this.f186939f, this.f186940g);
                this.f186937d = 1;
                if (cVar.collect(bVar, this) == objM68194g) {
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
            return ((y) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EGDSCarouselFreeScroll.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ma3.c$z */
    public static final class z extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LazyListState f186950d;

        /* renamed from: e */
        public final /* synthetic */ Function1<List<Integer>, Unit> f186951e;

        /* renamed from: f */
        public final /* synthetic */ int f186952f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public z(LazyListState lazyListState, Function1<? super List<Integer>, Unit> function1, int i14) {
            super(2);
            this.f186950d = lazyListState;
            this.f186951e = function1;
            this.f186952f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C46540c.m146584i(this.f186950d, this.f186951e, interfaceC3048a, C53512x1.m167679a(this.f186952f | 1));
        }
    }

    /* renamed from: A */
    public static final CarouselFreeScrollPeekStyle m146570A(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1423816814);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1423816814, i14, -1, "com.expediagroup.egds.components.core.composables.carousel.defaultPeekStyle (EGDSCarouselFreeScroll.kt:247)");
        }
        C18518c c18518c = C18518c.f60317a;
        int i15 = C18518c.f60318b;
        CarouselFreeScrollPeekStyle carouselFreeScrollPeekStyle = new CarouselFreeScrollPeekStyle(c18518c.m48444q4(interfaceC3048a, i15), c18518c.m48215N4(interfaceC3048a, i15), c18518c.m48152F5(interfaceC3048a, i15), null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return carouselFreeScrollPeekStyle;
    }

    /* renamed from: B */
    public static final CarouselFreeScrollVisibleItemStyle m146571B() {
        return new CarouselFreeScrollVisibleItemStyle(1, 3, 4);
    }

    /* renamed from: C */
    public static final boolean m146572C(int i14, int i15, LazyListState lazyListState) {
        return i14 >= lazyListState.m7718t().getViewportStartOffset() && i14 + i15 <= lazyListState.m7718t().getViewportEndOffset();
    }

    /* renamed from: D */
    public static final Modifier m146573D(Modifier modifier, ScrollState scrollState, float f14, InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return C3093f.m12880c(modifier, null, new d0(scrollState, interfaceC53449i1, f14), 1, null);
    }

    /* renamed from: E */
    public static final void m146574E(LazyListState lazyListState, InterfaceC84103o0 interfaceC84103o0, int i14, int i15, EnumC34050b enumC34050b) {
        C84086k.m264625d(interfaceC84103o0, null, null, new e0(lazyListState, enumC34050b, i14, i15, null), 3, null);
    }

    /* renamed from: F */
    public static final float m146575F(float f14, float f15, List<Boolean> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Boolean) obj).booleanValue()) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        return (f14 <= 0.0f || size <= 0) ? f15 / 2.0f : size * f14;
    }

    /* renamed from: a */
    public static final void m146576a(Modifier modifier, int i14, LazyListState lazyListState, boolean z14, boolean z15, CarouselFreeScrollItemSpacingStyle carouselFreeScrollItemSpacingStyle, CarouselFreeScrollVisibleItemStyle carouselFreeScrollVisibleItemStyle, CarouselFreeScrollPeekStyle carouselFreeScrollPeekStyle, AbstractC53901a abstractC53901a, InterfaceC3172f2 interfaceC3172f2, InterfaceC1951z interfaceC1951z, Function1<? super C42759h, Unit> function1, InterfaceC3070c.c cVar, Function1<? super List<Integer>, Unit> function12, Function1<? super Integer, ? extends Object> function13, Function4<? super InterfaceC2021k, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function4, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        int i17;
        int i18;
        boolean z16;
        int i19;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2048489268);
        if ((i15 & 14) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i15;
        } else {
            i17 = i15;
        }
        if ((i15 & 112) == 0) {
            i18 = i14;
            i17 |= interfaceC3048aMo12172C.mo12283y(i18) ? 32 : 16;
        } else {
            i18 = i14;
        }
        if ((i15 & 896) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(lazyListState) ? 256 : 128;
        }
        if ((i15 & 7168) == 0) {
            z16 = z14;
            i17 |= interfaceC3048aMo12172C.mo12274v(z16) ? 2048 : 1024;
        } else {
            z16 = z14;
        }
        int i24 = i15 & 57344;
        int i25 = Segment.SIZE;
        if (i24 == 0) {
            i17 |= interfaceC3048aMo12172C.mo12274v(z15) ? 16384 : 8192;
        }
        if ((i15 & 458752) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(carouselFreeScrollItemSpacingStyle) ? 131072 : 65536;
        }
        if ((i15 & 3670016) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(carouselFreeScrollVisibleItemStyle) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((i15 & 29360128) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(carouselFreeScrollPeekStyle) ? 8388608 : 4194304;
        }
        if ((i15 & 234881024) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(abstractC53901a) ? 67108864 : 33554432;
        }
        if ((i15 & 1879048192) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(interfaceC3172f2) ? 536870912 : 268435456;
        }
        if ((i16 & 14) == 0) {
            i19 = i16 | (interfaceC3048aMo12172C.mo12268t(interfaceC1951z) ? 4 : 2);
        } else {
            i19 = i16;
        }
        if ((i16 & 112) == 0) {
            i19 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i16 & 896) == 0) {
            i19 |= interfaceC3048aMo12172C.mo12268t(cVar) ? 256 : 128;
        }
        if ((i16 & 7168) == 0) {
            i19 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 2048 : 1024;
        }
        if ((i16 & 57344) == 0) {
            if (interfaceC3048aMo12172C.mo12203Q(function13)) {
                i25 = 16384;
            }
            i19 |= i25;
        }
        if ((i16 & 458752) == 0) {
            i19 |= interfaceC3048aMo12172C.mo12203Q(function4) ? 131072 : 65536;
        }
        int i26 = i19;
        if ((i17 & 1533916891) == 306783378 && (374491 & i26) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2048489268, i17, i26, "com.expediagroup.egds.components.core.composables.carousel.CarouselFreeScrollLazyRowContainer (EGDSCarouselFreeScroll.kt:589)");
            }
            m146584i(lazyListState, function12, interfaceC3048aMo12172C, ((i26 >> 6) & 112) | ((i17 >> 6) & 14));
            interfaceC3048aMo12172C.mo12271u(263617091);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C0015k.m16a();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC0016l interfaceC0016l = (InterfaceC0016l) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2027m.m7517a(C3519q2.m15206a(C1960j0.m7180b(C2043r1.m7573h(modifier, 0.0f, 1, null), interfaceC0016l, false, 2, null), "EGDSCarousel"), null, false, C76975c.m241308e(-1072900598, true, new a(i18, function1, carouselFreeScrollPeekStyle, carouselFreeScrollItemSpacingStyle, abstractC53901a, interfaceC3172f2, lazyListState, cVar, interfaceC1951z, function13, carouselFreeScrollVisibleItemStyle, function4, interfaceC0016l, z15, z16), interfaceC3048a2, 54), interfaceC3048a2, 3072, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(modifier, i14, lazyListState, z14, z15, carouselFreeScrollItemSpacingStyle, carouselFreeScrollVisibleItemStyle, carouselFreeScrollPeekStyle, abstractC53901a, interfaceC3172f2, interfaceC1951z, function1, cVar, function12, function13, function4, i15, i16));
        }
    }

    /* renamed from: b */
    public static final void m146577b(Modifier modifier, ScrollState scrollState, int i14, boolean z14, boolean z15, CarouselFreeScrollItemSpacingStyle carouselFreeScrollItemSpacingStyle, CarouselFreeScrollVisibleItemStyle carouselFreeScrollVisibleItemStyle, CarouselFreeScrollPeekStyle carouselFreeScrollPeekStyle, AbstractC53901a abstractC53901a, InterfaceC3172f2 interfaceC3172f2, Function1<? super C42759h, Unit> function1, Function1<? super Float, Unit> function12, Function1<? super List<Integer>, Unit> function13, InterfaceC3070c.c cVar, Function4<? super InterfaceC2021k, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function4, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        int i17;
        ScrollState scrollState2;
        boolean z16;
        int i18;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-770350529);
        if ((i15 & 14) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i15;
        } else {
            i17 = i15;
        }
        if ((i15 & 112) == 0) {
            scrollState2 = scrollState;
            i17 |= interfaceC3048aMo12172C.mo12268t(scrollState2) ? 32 : 16;
        } else {
            scrollState2 = scrollState;
        }
        if ((i15 & 896) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i14) ? 256 : 128;
        }
        if ((i15 & 7168) == 0) {
            z16 = z14;
            i17 |= interfaceC3048aMo12172C.mo12274v(z16) ? 2048 : 1024;
        } else {
            z16 = z14;
        }
        int i19 = i15 & 57344;
        int i24 = Segment.SIZE;
        if (i19 == 0) {
            i17 |= interfaceC3048aMo12172C.mo12274v(z15) ? 16384 : 8192;
        }
        if ((i15 & 458752) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(carouselFreeScrollItemSpacingStyle) ? 131072 : 65536;
        }
        if ((i15 & 3670016) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(carouselFreeScrollVisibleItemStyle) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((i15 & 29360128) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(carouselFreeScrollPeekStyle) ? 8388608 : 4194304;
        }
        if ((i15 & 234881024) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(abstractC53901a) ? 67108864 : 33554432;
        }
        if ((i15 & 1879048192) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(interfaceC3172f2) ? 536870912 : 268435456;
        }
        if ((i16 & 14) == 0) {
            i18 = i16 | (interfaceC3048aMo12172C.mo12203Q(function1) ? 4 : 2);
        } else {
            i18 = i16;
        }
        if ((i16 & 112) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 32 : 16;
        }
        if ((i16 & 896) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12203Q(function13) ? 256 : 128;
        }
        if ((i16 & 7168) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12268t(cVar) ? 2048 : 1024;
        }
        if ((i16 & 57344) == 0) {
            if (interfaceC3048aMo12172C.mo12203Q(function4)) {
                i24 = 16384;
            }
            i18 |= i24;
        }
        int i25 = i18;
        if ((i17 & 1533916891) == 306783378 && (46811 & i25) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-770350529, i17, i25, "com.expediagroup.egds.components.core.composables.carousel.CarouselFreeScrollRowContainer (EGDSCarouselFreeScroll.kt:759)");
            }
            interfaceC3048aMo12172C.mo12271u(-1434544593);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C0015k.m16a();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC0016l interfaceC0016l = (InterfaceC0016l) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            C2027m.m7517a(C3519q2.m15206a(C2043r1.m7573h(C1960j0.m7180b(modifier, interfaceC0016l, false, 2, null), 0.0f, 1, null), "EGDSCarousel"), null, false, C76975c.m241308e(-353368043, true, new c(i14, function1, carouselFreeScrollPeekStyle, carouselFreeScrollItemSpacingStyle, abstractC53901a, carouselFreeScrollVisibleItemStyle, function12, scrollState2, interfaceC3172f2, cVar, interfaceC0016l, z15, z16, function13, function4), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 3072, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new d(modifier, scrollState, i14, z14, z15, carouselFreeScrollItemSpacingStyle, carouselFreeScrollVisibleItemStyle, carouselFreeScrollPeekStyle, abstractC53901a, interfaceC3172f2, function1, function12, function13, cVar, function4, i15, i16));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:160:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0110  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m146578c(int r21, @org.jetbrains.annotations.NotNull androidx.compose.foundation.ScrollState r22, androidx.compose.p019ui.Modifier r23, boolean r24, androidx.compose.p019ui.InterfaceC3070c.c r25, na3.AbstractC53901a r26, androidx.compose.p019ui.graphics.InterfaceC3172f2 r27, kotlin.jvm.functions.Function1<? super p396l2.C42759h, kotlin.Unit> r28, kotlin.jvm.functions.Function1<? super java.util.List<java.lang.Integer>, kotlin.Unit> r29, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function4<? super androidx.compose.foundation.layout.InterfaceC2021k, ? super java.lang.Integer, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r30, androidx.compose.runtime.InterfaceC3048a r31, int r32, int r33) {
        /*
            Method dump skipped, instructions count: 610
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ma3.C46540c.m146578c(int, androidx.compose.foundation.ScrollState, androidx.compose.ui.Modifier, boolean, androidx.compose.ui.c$c, na3.a, androidx.compose.ui.graphics.f2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function4, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:243:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012f  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m146579d(int r33, @org.jetbrains.annotations.NotNull androidx.compose.foundation.ScrollState r34, androidx.compose.p019ui.Modifier r35, boolean r36, boolean r37, androidx.compose.p019ui.InterfaceC3070c.c r38, na3.CarouselFreeScrollItemSpacingStyle r39, na3.CarouselFreeScrollVisibleItemStyle r40, na3.CarouselFreeScrollPeekStyle r41, na3.AbstractC53901a r42, androidx.compose.p019ui.graphics.InterfaceC3172f2 r43, kotlin.jvm.functions.Function1<? super p396l2.C42759h, kotlin.Unit> r44, kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r45, kotlin.jvm.functions.Function1<? super java.util.List<java.lang.Integer>, kotlin.Unit> r46, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function4<? super androidx.compose.foundation.layout.InterfaceC2021k, ? super java.lang.Integer, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r47, androidx.compose.runtime.InterfaceC3048a r48, int r49, int r50, int r51) {
        /*
            Method dump skipped, instructions count: 920
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ma3.C46540c.m146579d(int, androidx.compose.foundation.ScrollState, androidx.compose.ui.Modifier, boolean, boolean, androidx.compose.ui.c$c, na3.b, na3.d, na3.c, na3.a, androidx.compose.ui.graphics.f2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function4, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:201:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0122  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m146580e(int r28, androidx.compose.p019ui.Modifier r29, androidx.compose.foundation.lazy.LazyListState r30, na3.AbstractC53901a r31, androidx.compose.p019ui.graphics.InterfaceC3172f2 r32, boolean r33, androidx.compose.foundation.gestures.InterfaceC1951z r34, androidx.compose.p019ui.InterfaceC3070c.c r35, kotlin.jvm.functions.Function1<? super java.util.List<java.lang.Integer>, kotlin.Unit> r36, kotlin.jvm.functions.Function1<? super p396l2.C42759h, kotlin.Unit> r37, kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends java.lang.Object> r38, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function4<? super androidx.compose.foundation.layout.InterfaceC2021k, ? super java.lang.Integer, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r39, androidx.compose.runtime.InterfaceC3048a r40, int r41, int r42, int r43) {
        /*
            Method dump skipped, instructions count: 780
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ma3.C46540c.m146580e(int, androidx.compose.ui.Modifier, androidx.compose.foundation.lazy.LazyListState, na3.a, androidx.compose.ui.graphics.f2, boolean, androidx.compose.foundation.gestures.z, androidx.compose.ui.c$c, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function4, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:188:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0114  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m146581f(int r25, androidx.compose.p019ui.Modifier r26, androidx.compose.foundation.lazy.LazyListState r27, na3.AbstractC53901a r28, androidx.compose.p019ui.graphics.InterfaceC3172f2 r29, boolean r30, androidx.compose.foundation.gestures.InterfaceC1951z r31, kotlin.jvm.functions.Function1<? super java.util.List<java.lang.Integer>, kotlin.Unit> r32, kotlin.jvm.functions.Function1<? super p396l2.C42759h, kotlin.Unit> r33, kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends java.lang.Object> r34, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function4<? super androidx.compose.foundation.layout.InterfaceC2021k, ? super java.lang.Integer, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r35, androidx.compose.runtime.InterfaceC3048a r36, int r37, int r38, int r39) {
        /*
            Method dump skipped, instructions count: 723
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ma3.C46540c.m146581f(int, androidx.compose.ui.Modifier, androidx.compose.foundation.lazy.LazyListState, na3.a, androidx.compose.ui.graphics.f2, boolean, androidx.compose.foundation.gestures.z, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function4, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:253:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0128  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m146582g(int r33, androidx.compose.p019ui.Modifier r34, androidx.compose.foundation.lazy.LazyListState r35, na3.CarouselFreeScrollItemSpacingStyle r36, na3.CarouselFreeScrollVisibleItemStyle r37, na3.CarouselFreeScrollPeekStyle r38, na3.AbstractC53901a r39, androidx.compose.p019ui.graphics.InterfaceC3172f2 r40, boolean r41, boolean r42, androidx.compose.foundation.gestures.InterfaceC1951z r43, kotlin.jvm.functions.Function1<? super java.util.List<java.lang.Integer>, kotlin.Unit> r44, kotlin.jvm.functions.Function1<? super p396l2.C42759h, kotlin.Unit> r45, kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends java.lang.Object> r46, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function4<? super androidx.compose.foundation.layout.InterfaceC2021k, ? super java.lang.Integer, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r47, androidx.compose.runtime.InterfaceC3048a r48, int r49, int r50, int r51) {
        /*
            Method dump skipped, instructions count: 1009
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ma3.C46540c.m146582g(int, androidx.compose.ui.Modifier, androidx.compose.foundation.lazy.LazyListState, na3.b, na3.d, na3.c, na3.a, androidx.compose.ui.graphics.f2, boolean, boolean, androidx.compose.foundation.gestures.z, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function4, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:268:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0120  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m146583h(int r33, androidx.compose.p019ui.Modifier r34, androidx.compose.p019ui.InterfaceC3070c.c r35, androidx.compose.foundation.lazy.LazyListState r36, na3.CarouselFreeScrollItemSpacingStyle r37, na3.CarouselFreeScrollVisibleItemStyle r38, na3.CarouselFreeScrollPeekStyle r39, na3.AbstractC53901a r40, androidx.compose.p019ui.graphics.InterfaceC3172f2 r41, boolean r42, boolean r43, androidx.compose.foundation.gestures.InterfaceC1951z r44, kotlin.jvm.functions.Function1<? super java.util.List<java.lang.Integer>, kotlin.Unit> r45, kotlin.jvm.functions.Function1<? super p396l2.C42759h, kotlin.Unit> r46, kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends java.lang.Object> r47, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function4<? super androidx.compose.foundation.layout.InterfaceC2021k, ? super java.lang.Integer, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r48, androidx.compose.runtime.InterfaceC3048a r49, int r50, int r51, int r52) {
        /*
            Method dump skipped, instructions count: 1032
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ma3.C46540c.m146583h(int, androidx.compose.ui.Modifier, androidx.compose.ui.c$c, androidx.compose.foundation.lazy.LazyListState, na3.b, na3.d, na3.c, na3.a, androidx.compose.ui.graphics.f2, boolean, boolean, androidx.compose.foundation.gestures.z, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function4, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: i */
    public static final void m146584i(LazyListState lazyListState, Function1<? super List<Integer>, Unit> function1, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(37295074);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(lazyListState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(37295074, i15, -1, "com.expediagroup.egds.components.core.composables.carousel.ObserveLazyRowPageChanges (EGDSCarouselFreeScroll.kt:1006)");
            }
            interfaceC3048aMo12172C.mo12271u(1271252291);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Boolean boolValueOf = Boolean.valueOf(m146585j(interfaceC53449i1));
            interfaceC3048aMo12172C.mo12271u(1271255325);
            boolean z14 = ((i15 & 14) == 4) | ((i15 & 112) == 32);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new y(lazyListState, function1, interfaceC53449i1, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(boolValueOf, (Function2) objMo12199O2, interfaceC3048aMo12172C, 64);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new z(lazyListState, function1, i14));
        }
    }

    /* renamed from: j */
    public static final boolean m146585j(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: k */
    public static final void m146586k(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: l */
    public static final void m146587l(ScrollState scrollState, SnapshotStateList<Boolean> snapshotStateList, Function1<? super List<Integer>, Unit> function1, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1391919982);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(scrollState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(snapshotStateList) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1391919982, i15, -1, "com.expediagroup.egds.components.core.composables.carousel.ObserveRowPageChanges (EGDSCarouselFreeScroll.kt:1035)");
            }
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(350880101);
            boolean z14 = ((i15 & 14) == 4) | ((i15 & 112) == 32) | ((i15 & 896) == 256);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a0(snapshotStateList, scrollState, function1, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 70);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b0(scrollState, snapshotStateList, function1, i14));
        }
    }

    /* renamed from: x */
    public static final Modifier m146599x(Modifier modifier, CarouselFreeScrollVisibleItemStyle carouselFreeScrollVisibleItemStyle, float f14, float f15, float f16, float f17) {
        return C3093f.m12880c(modifier, null, new c0(carouselFreeScrollVisibleItemStyle, f14, f15, f16, f17), 1, null);
    }

    /* renamed from: y */
    public static final AbstractC53901a.a m146600y(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1385534319);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1385534319, i14, -1, "com.expediagroup.egds.components.core.composables.carousel.defaultInnerPaddingStyle (EGDSCarouselFreeScroll.kt:254)");
        }
        C18518c c18518c = C18518c.f60317a;
        int i15 = C18518c.f60318b;
        AbstractC53901a.a aVar = new AbstractC53901a.a(c18518c.m48144E5(interfaceC3048a, i15), c18518c.m48152F5(interfaceC3048a, i15), c18518c.m48444q4(interfaceC3048a, i15), null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return aVar;
    }

    /* renamed from: z */
    public static final CarouselFreeScrollItemSpacingStyle m146601z(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(2082384036);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2082384036, i14, -1, "com.expediagroup.egds.components.core.composables.carousel.defaultItemSpacingStyle (EGDSCarouselFreeScroll.kt:234)");
        }
        C18518c c18518c = C18518c.f60317a;
        int i15 = C18518c.f60318b;
        CarouselFreeScrollItemSpacingStyle carouselFreeScrollItemSpacingStyle = new CarouselFreeScrollItemSpacingStyle(c18518c.m48128C5(interfaceC3048a, i15), c18518c.m48128C5(interfaceC3048a, i15), c18518c.m48128C5(interfaceC3048a, i15), null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return carouselFreeScrollItemSpacingStyle;
    }

    /* compiled from: EGDSCarouselFreeScroll.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ma3.c$f */
    public static final class f extends Lambda implements Function1<C42759h, Unit> {

        /* renamed from: d */
        public static final f f186828d = new f();

        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C42759h c42759h) {
            m146619a(c42759h.m134769v());
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m146619a(float f14) {
        }
    }

    /* compiled from: EGDSCarouselFreeScroll.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ma3.c$h */
    public static final class h extends Lambda implements Function1<C42759h, Unit> {

        /* renamed from: d */
        public static final h f186844d = new h();

        public h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C42759h c42759h) {
            m146620a(c42759h.m134769v());
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m146620a(float f14) {
        }
    }

    /* compiled from: EGDSCarouselFreeScroll.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ma3.c$i */
    public static final class i extends Lambda implements Function1<Float, Unit> {

        /* renamed from: d */
        public static final i f186845d = new i();

        public i() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Float f14) {
            m146621a(f14.floatValue());
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m146621a(float f14) {
        }
    }

    /* compiled from: EGDSCarouselFreeScroll.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ma3.c$l */
    public static final class l extends Lambda implements Function1<C42759h, Unit> {

        /* renamed from: d */
        public static final l f186865d = new l();

        public l() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C42759h c42759h) {
            m146623a(c42759h.m134769v());
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m146623a(float f14) {
        }
    }

    /* compiled from: EGDSCarouselFreeScroll.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ma3.c$n */
    public static final class n extends Lambda implements Function1<Float, Unit> {

        /* renamed from: d */
        public static final n f186867d = new n();

        public n() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Float f14) {
            m146625a(f14.floatValue());
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m146625a(float f14) {
        }
    }

    /* compiled from: EGDSCarouselFreeScroll.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ma3.c$q */
    public static final class q extends Lambda implements Function1<C42759h, Unit> {

        /* renamed from: d */
        public static final q f186881d = new q();

        public q() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C42759h c42759h) {
            m146627a(c42759h.m134769v());
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m146627a(float f14) {
        }
    }

    /* compiled from: EGDSCarouselFreeScroll.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ma3.c$t */
    public static final class t extends Lambda implements Function1<C42759h, Unit> {

        /* renamed from: d */
        public static final t f186901d = new t();

        public t() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C42759h c42759h) {
            m146629a(c42759h.m134769v());
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m146629a(float f14) {
        }
    }

    /* compiled from: EGDSCarouselFreeScroll.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ma3.c$w */
    public static final class w extends Lambda implements Function1<C42759h, Unit> {

        /* renamed from: d */
        public static final w f186922d = new w();

        public w() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C42759h c42759h) {
            m146631a(c42759h.m134769v());
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m146631a(float f14) {
        }
    }
}
