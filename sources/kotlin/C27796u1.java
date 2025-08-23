package kotlin;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.icu.text.Normalizer2;
import android.view.View;
import androidx.compose.foundation.C1882e;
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
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.text.C2370c;
import androidx.compose.foundation.text.C2644v;
import androidx.compose.foundation.text.InterfaceC2642u;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2797q1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.graphics.SolidColor;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.platform.InterfaceC3514p2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import androidx.constraintlayout.compose.InterfaceC3691y;
import cf3.C8145a;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18429g;
import com.expediagroup.egds.components.core.composables.C18449p0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18522g;
import com.expediagroup.egds.tokens.C18523h;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import db3.C21573d;
import dd3.EnumC21643f;
import du3.C23268a;
import ip2.C35298b;
import ip2.C35301e;
import ip2.EmptyResultAttributes;
import ip2.SearchLocationDefaultAttributes;
import java.util.List;
import java.util.Locale;
import jr3.C37921a;
import kotlin.C27796u1;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C72522f;
import kotlin.C73824t;
import kotlin.FontWeight;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.text.C41405k;
import kotlin.text.C41407m;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import md0.uh1;
import md3.AbstractC52077e;
import ob3.C57259a;
import org.jetbrains.annotations.NotNull;
import p166d2.InterfaceC21142b1;
import p166d2.InterfaceC21154h0;
import p166d2.TextFieldValue;
import p166d2.TransformedText;
import p275h1.AbstractC31158c;
import p307i2.C33519j;
import p307i2.C33529t;
import p396l2.C42759h;
import p607t1.C71326e;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.C77036u;
import p659v1.InterfaceC77038w;
import p724x1.C81400d;
import p724x1.C81433t0;
import p724x1.SpanStyle;
import p724x1.TextStyle;
import pc3.EnumC59867a;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qc3.EnumC62202d;
import qc3.EnumC62203e;
import s72.C68031g;
import tb3.EnumC72083a;
import uo2.C76118a;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;

/* compiled from: SearchLocation.kt */
@Metadata(m122959d1 = {"\u0000À\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u009b\u0002\u0010!\u001a\u00020\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00060\t2\b\b\u0002\u0010\u0015\u001a\u00020\u00102\b\b\u0002\u0010\u0016\u001a\u00020\u00132\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00102\b\b\u0002\u0010\u001a\u001a\u00020\u00102\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00060\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u00102\b\b\u0002\u0010\u001f\u001a\u00020\u00102\b\b\u0002\u0010 \u001a\u00020\u0010H\u0001¢\u0006\u0004\b!\u0010\"\u001a\u0085\u0002\u0010%\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010#\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00060\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00102\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t2\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00102\b\u0010$\u001a\u0004\u0018\u00010\u00132\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00060\u001b2\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u0010H\u0003¢\u0006\u0004\b%\u0010&\u001a\u009f\u0001\u0010'\u001a\u00020\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0016\u001a\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t2\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u0010H\u0003¢\u0006\u0004\b'\u0010(\u001ay\u0010*\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00060\t2\u0006\u0010)\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00102\b\b\u0002\u0010\u001a\u001a\u00020\u00102\b\u0010$\u001a\u0004\u0018\u00010\u00132\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00060\u001b2\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u0010H\u0003¢\u0006\u0004\b*\u0010+\u001aq\u0010-\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00060\t2\u0006\u0010,\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00102\b\b\u0002\u0010\u001a\u001a\u00020\u00102\b\u0010$\u001a\u0004\u0018\u00010\u00132\u0006\u0010 \u001a\u00020\u00102\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00060\u001bH\u0003¢\u0006\u0004\b-\u0010.\u001a\u001f\u0010/\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010,\u001a\u00020\u0013H\u0003¢\u0006\u0004\b/\u00100\u001a/\u00103\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u00101\u001a\u00020\u00102\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u0013H\u0003¢\u0006\u0004\b3\u00104\u001a-\u00106\u001a\u00020\u00062\u0006\u00105\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u00102\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0003¢\u0006\u0004\b6\u00107\u001a\u0085\u0001\u0010:\u001a\u00020\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t2\b\b\u0002\u0010\u0015\u001a\u00020\u00102\b\b\u0002\u0010\u0016\u001a\u00020\u00132\n\b\u0002\u00109\u001a\u0004\u0018\u0001082\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001e\u001a\u00020\u0010H\u0003¢\u0006\u0004\b:\u0010;\u001a)\u0010=\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\u00102\b\u00109\u001a\u0004\u0018\u0001082\u0006\u0010\u001e\u001a\u00020\u0010H\u0003¢\u0006\u0004\b=\u0010>\u001a\u000f\u0010?\u001a\u00020\u0010H\u0003¢\u0006\u0004\b?\u0010@\u001a1\u0010E\u001a\u00020\u0006*\u00020A2\u0006\u0010C\u001a\u00020B2\u0006\u0010\u0016\u001a\u00020\u00132\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0003¢\u0006\u0004\bE\u0010F\u001a\u0017\u0010G\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0010H\u0003¢\u0006\u0004\bG\u0010H\u001a\u0019\u0010I\u001a\u00020\u00062\b\u00109\u001a\u0004\u0018\u000108H\u0003¢\u0006\u0004\bI\u0010J\u001a\u0019\u0010K\u001a\u00020\u00062\b\u00109\u001a\u0004\u0018\u000108H\u0003¢\u0006\u0004\bK\u0010J\u001aa\u0010M\u001a\u00020\u00062\f\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t2\b\b\u0002\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u0010H\u0003¢\u0006\u0004\bM\u0010N\u001a[\u0010Q\u001a\u00020\u00062\u0006\u0010P\u001a\u00020O2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001e\u001a\u00020\u00102\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t2\b\b\u0002\u0010\u0016\u001a\u00020\u0013H\u0003¢\u0006\u0004\bQ\u0010R\u001a=\u0010U\u001a\u00020\u00062\u0006\u0010T\u001a\u00020S2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001e\u001a\u00020\u00102\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\tH\u0003¢\u0006\u0004\bU\u0010V\u001a\u000f\u0010W\u001a\u00020\u0006H\u0003¢\u0006\u0004\bW\u0010X\u001aC\u0010[\u001a\u00020\u0006*\u00020A2\u0006\u0010Y\u001a\u00020B2\u0006\u0010Z\u001a\u00020B2\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u0013H\u0003¢\u0006\u0004\b[\u0010\\\u001a\u000f\u0010^\u001a\u00020]H\u0003¢\u0006\u0004\b^\u0010_\u001a#\u0010b\u001a\u00020\r*\u00020A2\u0006\u0010`\u001a\u00020B2\u0006\u0010a\u001a\u00020BH\u0003¢\u0006\u0004\bb\u0010c\u001a+\u0010e\u001a\u00020\r*\u00020A2\u0006\u0010d\u001a\u00020\u00102\u0006\u0010Z\u001a\u00020B2\u0006\u0010Y\u001a\u00020BH\u0003¢\u0006\u0004\be\u0010f\u001a\u0017\u0010g\u001a\u00020]2\u0006\u0010\u001e\u001a\u00020\u0010H\u0003¢\u0006\u0004\bg\u0010h\u001a'\u0010l\u001a\u00020\u00132\u0006\u0010j\u001a\u00020i2\u0006\u0010d\u001a\u00020\u00102\u0006\u0010k\u001a\u00020\u0013H\u0002¢\u0006\u0004\bl\u0010m\u001a\u0017\u0010o\u001a\u00020\u00062\u0006\u0010n\u001a\u00020\u0013H\u0003¢\u0006\u0004\bo\u0010p\u001a%\u0010s\u001a\u00020\u00132\u0006\u0010r\u001a\u00020q2\f\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0002¢\u0006\u0004\bs\u0010t\u001a#\u0010w\u001a\u00020\r*\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010v\u001a\u00020uH\u0002¢\u0006\u0004\bw\u0010x\u001a\u000f\u0010z\u001a\u00020yH\u0003¢\u0006\u0004\bz\u0010_\u001aI\u0010\u0081\u0001\u001a\u00030\u0080\u00012\b\u0010$\u001a\u0004\u0018\u00010\u00132\u0006\u0010{\u001a\u00020\u00132\u0006\u0010}\u001a\u00020|2\u0006\u0010~\u001a\u00020|2\u0012\u0010\u007f\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00060\tH\u0002¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a'\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u00132\b\u0010$\u001a\u0004\u0018\u00010\u00132\u0007\u0010\u0083\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a(\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u00102\t\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u00132\u0007\u0010\u0087\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0018\u0010\u008a\u0001\u001a\u00020\u0013*\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a7\u0010\u008e\u0001\u001a\u00030\u008d\u00012\u0007\u0010\u008c\u0001\u001a\u00020\u00132\u0006\u0010}\u001a\u00020|2\t\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u00132\u0006\u0010~\u001a\u00020|H\u0002¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a$\u0010\u0092\u0001\u001a\u00020O2\u0007\u0010\u0090\u0001\u001a\u00020O2\u0007\u0010\u0091\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001¨\u0006\u0096\u0001²\u0006\u0010\u0010\u0095\u0001\u001a\u00030\u0094\u00018\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "Lfp2/e0;", "items", "Lip2/d;", "defaultAttributes", "Lkotlin/Function0;", "", "onDismissRequest", "onMyLocationClick", "Lkotlin/Function1;", "Lfp2/j;", "onItemClick", "onDeleteItemClick", "Landroidx/compose/ui/Modifier;", "modifier", "defaultItems", "", "showTypeahead", "googleAttribution", "", "onInputChange", "showLoadingContent", "inputText", "Lip2/e;", "multiSelectAttributes", "focusInputWhenShown", "useCustomInputTextFeatures", "Lkotlin/Function2;", "", "onKeyboardDone", "isAppShellLayoutSpacing", "isAppShellBottomSheet", "isAllowKeyBoardDoneAction", "j0", "(Ljava/util/List;Lip2/d;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Ljava/util/List;ZZLkotlin/jvm/functions/Function1;ZLjava/lang/String;Lip2/e;ZZLkotlin/jvm/functions/Function2;ZZZLandroidx/compose/runtime/a;III)V", "navContentDescription", "suggestionOnTop", "S0", "(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lip2/d;ZLjava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZZLip2/e;ZLjava/lang/String;Lkotlin/jvm/functions/Function2;ZZZLandroidx/compose/runtime/a;III)V", "A0", "(Ljava/util/List;Lip2/d;Ljava/util/List;Ljava/lang/String;Lip2/e;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZZZLandroidx/compose/runtime/a;III)V", "placeholder", "N0", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;ZZLjava/lang/String;Lkotlin/jvm/functions/Function2;ZZLandroidx/compose/runtime/a;II)V", "inputPlaceholder", "J0", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;ZZLjava/lang/String;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "x0", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "usesGoogleApi", "googleAttributeDescription", "H0", "(Lip2/e;ZLjava/lang/String;Landroidx/compose/runtime/a;II)V", "myLocationText", "e0", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lip2/a;", "emptyResultAttributes", "E0", "(Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLjava/lang/String;Lip2/a;Lip2/e;ZLandroidx/compose/runtime/a;II)V", "isInputEmpty", "S", "(ZLip2/a;ZLandroidx/compose/runtime/a;I)V", "z0", "(Landroidx/compose/runtime/a;I)Z", "Landroidx/constraintlayout/compose/ConstraintLayoutScope;", "Landroidx/constraintlayout/compose/g;", "inputCloseBtnRef", "onClearClick", "t0", "(Landroidx/constraintlayout/compose/ConstraintLayoutScope;Landroidx/constraintlayout/compose/g;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "c0", "(ZLandroidx/compose/runtime/a;I)V", "O", "(Lip2/a;Landroidx/compose/runtime/a;I)V", "Q", "listItems", "U", "(Ljava/util/List;Lip2/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/lang/String;ZLandroidx/compose/runtime/a;II)V", "Lfp2/d0;", "listItem", "Y", "(Lfp2/d0;Lip2/e;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Lfp2/w1;", "nestedListItem", "g0", "(Lfp2/w1;Lip2/e;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Q0", "(Landroidx/compose/runtime/a;I)V", "bottomRef", "innerContentRef", "U0", "(Landroidx/constraintlayout/compose/ConstraintLayoutScope;Landroidx/constraintlayout/compose/g;Landroidx/constraintlayout/compose/g;ZLip2/e;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Ll2/h;", "B1", "(Landroidx/compose/runtime/a;I)F", "inputTextRef", "clearInputRef", "x1", "(Landroidx/constraintlayout/compose/ConstraintLayoutScope;Landroidx/constraintlayout/compose/g;Landroidx/constraintlayout/compose/g;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;", "multiSelect", "o1", "(Landroidx/constraintlayout/compose/ConstraintLayoutScope;ZLandroidx/constraintlayout/compose/g;Landroidx/constraintlayout/compose/g;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;", "G0", "(ZLandroidx/compose/runtime/a;I)F", "Landroid/content/Context;", "context", TextNodeElement.JSON_PROPERTY_TEXT, "z1", "(Landroid/content/Context;ZLjava/lang/String;)Ljava/lang/String;", "triggerLabel", "r0", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Landroid/content/res/Resources;", "resources", "r1", "(Landroid/content/res/Resources;Ljava/util/List;)Ljava/lang/String;", "Landroidx/compose/ui/focus/y;", "focusRequester", "w1", "(Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/focus/y;)Landroidx/compose/ui/Modifier;", "", "w0", "newTypedTextSubstringValue", "Lx1/e0;", "typedTextSpanStyle", "suggestionTextSpanStyle", "onCurrentSuggestionTextChanged", "Ld2/z0;", "v1", "(Ljava/lang/String;Ljava/lang/String;Lx1/e0;Lx1/e0;Lkotlin/jvm/functions/Function1;)Ld2/z0;", "newTypedTextSubstring", "u1", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "suggestion", "typed", "s1", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Boolean;", "A1", "(Ljava/lang/String;)Ljava/lang/String;", "typedText", "Lx1/d;", "t1", "(Ljava/lang/String;Lx1/e0;Ljava/lang/String;Lx1/e0;)Lx1/d;", "item", "input", "C1", "(Lfp2/d0;Ljava/lang/String;)Lfp2/d0;", "Ld2/q0;", "textFieldValueState", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fp2.u1 */
/* loaded from: classes2.dex */
public final class C27796u1 {

    /* compiled from: SearchLocation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: fp2.u1$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f102787d;

        /* renamed from: e */
        public final /* synthetic */ SearchLocationItem f102788e;

        public a(boolean z14, SearchLocationItem searchLocationItem) {
            this.f102787d = z14;
            this.f102788e = searchLocationItem;
        }

        /* renamed from: h */
        public static final Unit m82883h(SearchLocationItem searchLocationItem, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            String description = searchLocationItem.getDescription();
            if (description != null) {
                C77035t.m241632d0(semantics, description);
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m82884g(InterfaceC3048a interfaceC3048a, int i14) throws NoSuchFieldException {
            float fM82765G0;
            Modifier.Companion companion;
            SearchLocationItem searchLocationItem;
            long jM105532l;
            long jM105526f;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(244756720, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.location.ListItems.<anonymous>.<anonymous> (SearchLocation.kt:1020)");
            }
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion2.m12806i();
            Modifier.Companion companion3 = Modifier.INSTANCE;
            Modifier modifierM7561E = C2043r1.m7561E(C2043r1.m7573h(companion3, 0.0f, 1, null), null, false, 3, null);
            float fM82765G02 = C27796u1.m82765G0(this.f102787d, interfaceC3048a, 0);
            if (this.f102788e.getHasRemoveButton()) {
                interfaceC3048a.mo12271u(-1529486897);
                fM82765G0 = C18518c.f60317a.m48485v5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1529485560);
                fM82765G0 = C27796u1.m82765G0(this.f102787d, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            }
            Modifier modifierM7352o = C1998d1.m7352o(modifierM7561E, fM82765G02, 0.0f, fM82765G0, 0.0f, 10, null);
            SearchLocationItem searchLocationItem2 = this.f102788e;
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7352o);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            ImageData imageData = searchLocationItem2.getImageData();
            if ((imageData != null ? imageData.getUrl() : null) == null) {
                interfaceC3048a.mo12271u(1212469626);
                IconData iconData = searchLocationItem2.getIconData();
                if (iconData != null) {
                    int iM232870b = C73824t.m232870b(iconData.getId());
                    uh1 size = iconData.getSize();
                    if (size == null) {
                        size = uh1.MEDIUM;
                    }
                    EnumC59867a enumC59867aM213507b = C68031g.m213507b(size);
                    String strValueOf = String.valueOf(iconData.getDescription());
                    if (searchLocationItem2.getLink() != null) {
                        interfaceC3048a.mo12271u(-2033865478);
                        jM105526f = C18516a.f60310a.m48062yh(interfaceC3048a, C18516a.f60311b);
                        interfaceC3048a.mo12262r();
                    } else {
                        interfaceC3048a.mo12271u(-2033862797);
                        jM105526f = C35298b.f134843a.m105526f(interfaceC3048a, 6);
                        interfaceC3048a.mo12262r();
                    }
                    C18470y.m46503d(iM232870b, enumC59867aM213507b, null, strValueOf, jM105526f, interfaceC3048a, 0, 4);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
                companion = companion3;
                searchLocationItem = searchLocationItem2;
            } else {
                interfaceC3048a.mo12271u(1213061788);
                AbstractC62206h.Remote remote = new AbstractC62206h.Remote(searchLocationItem2.getImageData().getUrl().toString(), false, null, false, 6, null);
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                companion = companion3;
                searchLocationItem = searchLocationItem2;
                C18399a0.m45666b(remote, null, String.valueOf(searchLocationItem2.getImageData().getDescription()), new AbstractC62205g.SizeValue(c18518c.m48444q4(interfaceC3048a, i15), c18518c.m48484v4(interfaceC3048a, i15), null), EnumC62199a.f247571h, new EGDSImageRoundCorner(EnumC62203e.f247605f, C41062e.m123518e(EnumC62202d.f247593d)), EnumC62201c.f247587e, 0, false, null, null, null, null, interfaceC3048a, 1794048, 0, 8066);
                interfaceC3048a.mo12262r();
                Unit unit2 = Unit.f159932a;
            }
            Modifier.Companion companion5 = companion;
            C2049t1.m7612a(C2043r1.m7557A(companion5, C18518c.f60317a.m48225O6(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
            C2008g.f fVarM7421b = c2008g.m7421b();
            interfaceC3048a.mo12271u(731904194);
            final SearchLocationItem searchLocationItem3 = searchLocationItem;
            boolean zMo12203Q = interfaceC3048a.mo12203Q(searchLocationItem3);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: fp2.t1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C27796u1.a.m82883h(searchLocationItem3, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(companion5, false, (Function1) objMo12199O, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7421b, companion2.m12808k(), interfaceC3048a, 6);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM241498f);
            Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            String text = searchLocationItem3.getText();
            if (searchLocationItem3.getLink() != null) {
                interfaceC3048a.mo12271u(-2033812394);
                jM105532l = C18516a.f60310a.m48088zh(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-2033809964);
                jM105532l = C35298b.f134843a.m105532l(interfaceC3048a, 6);
                interfaceC3048a.mo12262r();
            }
            C72522f c72522f = C72522f.f292892a;
            int i16 = C72522f.f292893b;
            C2711a4.m10603b(text, null, jM105532l, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c72522f.m228471P0(interfaceC3048a, i16), interfaceC3048a, 0, 0, 65530);
            String subtext = searchLocationItem3.getSubtext();
            interfaceC3048a.mo12271u(-2033804958);
            if (subtext != null) {
                C2711a4.m10603b(subtext, null, C35298b.f134843a.m105531k(interfaceC3048a, 6), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c72522f.m228473Q0(interfaceC3048a, i16), interfaceC3048a, 0, 0, 65530);
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws NoSuchFieldException {
            m82884g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SearchLocation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fp2.u1$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ SearchLocationItem f102789d;

        public b(SearchLocationItem searchLocationItem) {
            this.f102789d = searchLocationItem;
        }

        /* renamed from: a */
        public final void m82885a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(22370437, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.location.ListItems.<anonymous>.<anonymous> (SearchLocation.kt:1090)");
            }
            IconData removeIconData = this.f102789d.getRemoveIconData();
            if (removeIconData != null) {
                Modifier.Companion companion = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                Modifier modifierM7349l = C1998d1.m7349l(companion, c18518c.m48144E5(interfaceC3048a, i15), c18518c.m48120B5(interfaceC3048a, i15));
                AbstractC31158c abstractC31158cM48569q = C18522g.f60324a.m48569q(interfaceC3048a, C18522g.f60325b);
                EnumC59867a enumC59867aM213507b = C68031g.m213507b(removeIconData.getSize());
                long jM105525e = C35298b.f134843a.m105525e(interfaceC3048a, 6);
                String description = removeIconData.getDescription();
                if (description == null) {
                    description = "";
                }
                C18470y.m46502c(abstractC31158cM48569q, enumC59867aM213507b, jM105525e, modifierM7349l, description, interfaceC3048a, 0, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m82885a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SearchLocation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: fp2.u1$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f102790d;

        /* renamed from: e */
        public final /* synthetic */ String f102791e;

        public c(boolean z14, String str) {
            this.f102790d = z14;
            this.f102791e = str;
        }

        /* renamed from: a */
        public final void m82886a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1406286231, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.location.MyLocationItem.<anonymous> (SearchLocation.kt:691)");
            }
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7350m = C1998d1.m7350m(C2043r1.m7573h(companion, 0.0f, 1, null), C27796u1.m82765G0(this.f102790d, interfaceC3048a, 0), 0.0f, 2, null);
            String str = this.f102791e;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7350m);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            AbstractC31158c abstractC31158cM48535D = C18522g.f60324a.m48535D(interfaceC3048a, C18522g.f60325b);
            EnumC59867a enumC59867a = EnumC59867a.f237977h;
            C35298b c35298b = C35298b.f134843a;
            C18470y.m46502c(abstractC31158cM48535D, enumC59867a, c35298b.m105527g(interfaceC3048a, 6), null, null, interfaceC3048a, 48, 24);
            C2049t1.m7612a(C2043r1.m7557A(companion, C18518c.f60317a.m48225O6(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
            C2711a4.m10603b(str, null, c35298b.m105528h(interfaceC3048a, 6), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C72522f.f292892a.m228471P0(interfaceC3048a, C72522f.f292893b), interfaceC3048a, 0, 0, 65530);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m82886a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SearchLocation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: fp2.u1$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f102792d;

        /* renamed from: e */
        public final /* synthetic */ SearchLocationSubItem f102793e;

        public d(boolean z14, SearchLocationSubItem searchLocationSubItem) {
            this.f102792d = z14;
            this.f102793e = searchLocationSubItem;
        }

        /* renamed from: a */
        public final void m82887a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(310367356, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.location.NestedListItems.<anonymous>.<anonymous> (SearchLocation.kt:1136)");
            }
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion.m12806i();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion2, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7350m = C1998d1.m7350m(modifierM7573h, C42759h.m134762p(c18518c.m48233P6(interfaceC3048a, i15) + C27796u1.m82765G0(this.f102792d, interfaceC3048a, 0)), 0.0f, 2, null);
            SearchLocationSubItem searchLocationSubItem = this.f102793e;
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7350m);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            AbstractC31158c abstractC31158cM48546O = C18522g.f60324a.m48546O(interfaceC3048a, C18522g.f60325b);
            EnumC59867a enumC59867a = EnumC59867a.f237977h;
            C35298b c35298b = C35298b.f134843a;
            C18470y.m46502c(abstractC31158cM48546O, enumC59867a, c35298b.m105529i(interfaceC3048a, 6), null, null, interfaceC3048a, 48, 24);
            C2049t1.m7612a(C2043r1.m7557A(companion2, c18518c.m48225O6(interfaceC3048a, i15)), interfaceC3048a, 0);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7421b(), companion.m12808k(), interfaceC3048a, 6);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, companion2);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            String text = searchLocationSubItem.getText();
            long jM105530j = c35298b.m105530j(interfaceC3048a, 6);
            long jM178521b = C57259a.m178521b(C18376R.dimen.typeahead__list_item__font_line_height, interfaceC3048a, 0);
            long jM178521b2 = C57259a.m178521b(C18376R.dimen.typeahead__list_item__font_size, interfaceC3048a, 0);
            C18523h c18523h = C18523h.f60326a;
            int i16 = C18523h.f60327b;
            C2711a4.m10603b(text, null, jM105530j, jM178521b2, null, new FontWeight(c18523h.m48590l(interfaceC3048a, i16)), C21573d.m63398a(), 0L, null, null, jM178521b, 0, false, 0, 0, null, null, interfaceC3048a, 0, 0, 129938);
            String subtext = searchLocationSubItem.getSubtext();
            if (subtext == null) {
                subtext = "";
            }
            C2711a4.m10603b(subtext, null, c35298b.m105530j(interfaceC3048a, 6), C57259a.m178521b(C18376R.dimen.typeahead__list_item__font_size, interfaceC3048a, 0), null, new FontWeight(c18523h.m48590l(interfaceC3048a, i16)), C21573d.m63398a(), 0L, null, null, C57259a.m178521b(C18376R.dimen.typeahead__list_item__font_line_height, interfaceC3048a, 0), 0, false, 0, 0, null, null, interfaceC3048a, 0, 0, 129938);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m82887a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SearchLocation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.internal.fields.location.SearchLocationKt$SearchLocation$2$1", m123675f = "SearchLocation.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: fp2.u1$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f102794d;

        /* renamed from: e */
        public final /* synthetic */ boolean f102795e;

        /* renamed from: f */
        public final /* synthetic */ C8145a f102796f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z14, C8145a c8145a, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f102795e = z14;
            this.f102796f = c8145a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f102795e, this.f102796f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f102794d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f102795e) {
                this.f102796f.m33442h();
            } else {
                this.f102796f.m33440f();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SearchLocation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fp2.u1$f */
    public static final class f implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f102797d;

        /* JADX WARN: Multi-variable type inference failed */
        public f(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.f102797d = function2;
        }

        /* renamed from: a */
        public final void m82888a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(4049474, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.location.SearchLocation.<anonymous> (SearchLocation.kt:258)");
            }
            this.f102797d.invoke(interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m82888a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SearchLocation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: fp2.u1$g */
    public static final class g implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f102798d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f102799e;

        /* renamed from: f */
        public final /* synthetic */ SearchLocationDefaultAttributes f102800f;

        /* renamed from: g */
        public final /* synthetic */ boolean f102801g;

        /* renamed from: h */
        public final /* synthetic */ boolean f102802h;

        /* renamed from: i */
        public final /* synthetic */ String f102803i;

        /* renamed from: j */
        public final /* synthetic */ Function2<InterfaceC27756j, Integer, Unit> f102804j;

        /* renamed from: k */
        public final /* synthetic */ boolean f102805k;

        /* renamed from: l */
        public final /* synthetic */ boolean f102806l;

        /* renamed from: m */
        public final /* synthetic */ List<SearchLocationItemsGroup> f102807m;

        /* renamed from: n */
        public final /* synthetic */ List<SearchLocationItemsGroup> f102808n;

        /* renamed from: o */
        public final /* synthetic */ Function0<Unit> f102809o;

        /* renamed from: p */
        public final /* synthetic */ Function1<InterfaceC27756j, Unit> f102810p;

        /* renamed from: q */
        public final /* synthetic */ boolean f102811q;

        /* renamed from: r */
        public final /* synthetic */ boolean f102812r;

        /* JADX WARN: Multi-variable type inference failed */
        public g(String str, Function1<? super String, Unit> function1, SearchLocationDefaultAttributes searchLocationDefaultAttributes, boolean z14, boolean z15, String str2, Function2<? super InterfaceC27756j, ? super Integer, Unit> function2, boolean z16, boolean z17, List<SearchLocationItemsGroup> list, List<SearchLocationItemsGroup> list2, C35301e c35301e, Function0<Unit> function0, Function1<? super InterfaceC27756j, Unit> function12, boolean z18, boolean z19) {
            this.f102798d = str;
            this.f102799e = function1;
            this.f102800f = searchLocationDefaultAttributes;
            this.f102801g = z14;
            this.f102802h = z15;
            this.f102803i = str2;
            this.f102804j = function2;
            this.f102805k = z16;
            this.f102806l = z17;
            this.f102807m = list;
            this.f102808n = list2;
            this.f102809o = function0;
            this.f102810p = function12;
            this.f102811q = z18;
            this.f102812r = z19;
        }

        /* renamed from: a */
        public final void m82889a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-694333821, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.location.SearchLocation.<anonymous> (SearchLocation.kt:271)");
            }
            Modifier modifierM7569d = C2043r1.m7569d(Modifier.INSTANCE, 0.0f, 1, null);
            String str = this.f102798d;
            Function1<String, Unit> function1 = this.f102799e;
            SearchLocationDefaultAttributes searchLocationDefaultAttributes = this.f102800f;
            boolean z14 = this.f102801g;
            boolean z15 = this.f102802h;
            String str2 = this.f102803i;
            Function2<InterfaceC27756j, Integer, Unit> function2 = this.f102804j;
            boolean z16 = this.f102805k;
            boolean z17 = this.f102806l;
            List<SearchLocationItemsGroup> list = this.f102807m;
            List<SearchLocationItemsGroup> list2 = this.f102808n;
            Function0<Unit> function0 = this.f102809o;
            Function1<InterfaceC27756j, Unit> function12 = this.f102810p;
            boolean z18 = this.f102811q;
            boolean z19 = this.f102812r;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7569d);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C27796u1.m82779N0(str, function1, searchLocationDefaultAttributes.getInputPlaceholder(), z14, z15, str2, function2, z16, z17, interfaceC3048a, 0, 0);
            C27796u1.m82785Q0(interfaceC3048a, 0);
            C27796u1.m82750A0(list, searchLocationDefaultAttributes, list2, str, null, function0, function12, null, z18, z19, z16, interfaceC3048a, 0, 0, 128);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m82889a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SearchLocation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: fp2.u1$h */
    public static final class h implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f102813d;

        /* renamed from: e */
        public final /* synthetic */ C8145a f102814e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f102815f;

        /* renamed from: g */
        public final /* synthetic */ String f102816g;

        /* renamed from: h */
        public final /* synthetic */ String f102817h;

        /* renamed from: i */
        public final /* synthetic */ Function1<String, Unit> f102818i;

        /* renamed from: j */
        public final /* synthetic */ SearchLocationDefaultAttributes f102819j;

        /* renamed from: k */
        public final /* synthetic */ boolean f102820k;

        /* renamed from: l */
        public final /* synthetic */ List<SearchLocationItemsGroup> f102821l;

        /* renamed from: m */
        public final /* synthetic */ List<SearchLocationItemsGroup> f102822m;

        /* renamed from: n */
        public final /* synthetic */ Function0<Unit> f102823n;

        /* renamed from: o */
        public final /* synthetic */ Function1<InterfaceC27756j, Unit> f102824o;

        /* renamed from: p */
        public final /* synthetic */ Function1<InterfaceC27756j, Unit> f102825p;

        /* renamed from: q */
        public final /* synthetic */ boolean f102826q;

        /* renamed from: r */
        public final /* synthetic */ boolean f102827r;

        /* renamed from: s */
        public final /* synthetic */ boolean f102828s;

        /* renamed from: t */
        public final /* synthetic */ String f102829t;

        /* renamed from: u */
        public final /* synthetic */ Function2<InterfaceC27756j, Integer, Unit> f102830u;

        /* renamed from: v */
        public final /* synthetic */ boolean f102831v;

        /* renamed from: w */
        public final /* synthetic */ boolean f102832w;

        /* JADX WARN: Multi-variable type inference failed */
        public h(boolean z14, C8145a c8145a, Function0<Unit> function0, String str, String str2, Function1<? super String, Unit> function1, SearchLocationDefaultAttributes searchLocationDefaultAttributes, boolean z15, List<SearchLocationItemsGroup> list, List<SearchLocationItemsGroup> list2, Function0<Unit> function02, Function1<? super InterfaceC27756j, Unit> function12, Function1<? super InterfaceC27756j, Unit> function13, boolean z16, boolean z17, C35301e c35301e, boolean z18, String str3, Function2<? super InterfaceC27756j, ? super Integer, Unit> function2, boolean z19, boolean z24) {
            this.f102813d = z14;
            this.f102814e = c8145a;
            this.f102815f = function0;
            this.f102816g = str;
            this.f102817h = str2;
            this.f102818i = function1;
            this.f102819j = searchLocationDefaultAttributes;
            this.f102820k = z15;
            this.f102821l = list;
            this.f102822m = list2;
            this.f102823n = function02;
            this.f102824o = function12;
            this.f102825p = function13;
            this.f102826q = z16;
            this.f102827r = z17;
            this.f102828s = z18;
            this.f102829t = str3;
            this.f102830u = function2;
            this.f102831v = z19;
            this.f102832w = z24;
        }

        /* renamed from: h */
        public static final Unit m82891h(boolean z14, C8145a c8145a, Function0 function0) {
            if (z14) {
                c8145a.m33440f();
            } else {
                function0.invoke();
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m82892g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1719091233, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.location.SearchLocation.<anonymous> (SearchLocation.kt:196)");
            }
            interfaceC3048a.mo12271u(678609201);
            boolean zMo12274v = interfaceC3048a.mo12274v(this.f102813d) | interfaceC3048a.mo12268t(this.f102814e) | interfaceC3048a.mo12268t(this.f102815f);
            final boolean z14 = this.f102813d;
            final C8145a c8145a = this.f102814e;
            final Function0<Unit> function0 = this.f102815f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12274v || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: fp2.v1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C27796u1.h.m82891h(z14, c8145a, function0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C27796u1.m82789S0((Function0) objMo12199O, this.f102816g, this.f102817h, this.f102818i, this.f102819j, this.f102820k, this.f102821l, this.f102822m, this.f102823n, this.f102824o, this.f102825p, this.f102826q, this.f102827r, null, this.f102828s, this.f102829t, this.f102830u, this.f102831v, this.f102813d, this.f102832w, interfaceC3048a, 0, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m82892g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SearchLocation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fp2.u1$i */
    public static final class i implements Function1<InterfaceC2252x, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f102833d;

        /* renamed from: e */
        public final /* synthetic */ SearchLocationDefaultAttributes f102834e;

        /* renamed from: f */
        public final /* synthetic */ List<SearchLocationItemsGroup> f102835f;

        /* renamed from: g */
        public final /* synthetic */ List<SearchLocationItemsGroup> f102836g;

        /* renamed from: h */
        public final /* synthetic */ Function1<InterfaceC27756j, Unit> f102837h;

        /* renamed from: i */
        public final /* synthetic */ Function1<InterfaceC27756j, Unit> f102838i;

        /* renamed from: j */
        public final /* synthetic */ boolean f102839j;

        /* renamed from: k */
        public final /* synthetic */ String f102840k;

        /* renamed from: l */
        public final /* synthetic */ boolean f102841l;

        /* compiled from: SearchLocation.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: fp2.u1$i$a */
        public static final class a implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function0<Unit> f102842d;

            /* renamed from: e */
            public final /* synthetic */ SearchLocationDefaultAttributes f102843e;

            /* renamed from: f */
            public final /* synthetic */ List<SearchLocationItemsGroup> f102844f;

            /* renamed from: g */
            public final /* synthetic */ List<SearchLocationItemsGroup> f102845g;

            /* renamed from: h */
            public final /* synthetic */ Function1<InterfaceC27756j, Unit> f102846h;

            /* renamed from: i */
            public final /* synthetic */ Function1<InterfaceC27756j, Unit> f102847i;

            /* renamed from: j */
            public final /* synthetic */ boolean f102848j;

            /* renamed from: k */
            public final /* synthetic */ String f102849k;

            /* renamed from: l */
            public final /* synthetic */ boolean f102850l;

            /* JADX WARN: Multi-variable type inference failed */
            public a(Function0<Unit> function0, C35301e c35301e, SearchLocationDefaultAttributes searchLocationDefaultAttributes, List<SearchLocationItemsGroup> list, List<SearchLocationItemsGroup> list2, Function1<? super InterfaceC27756j, Unit> function1, Function1<? super InterfaceC27756j, Unit> function12, boolean z14, String str, boolean z15) {
                this.f102842d = function0;
                this.f102843e = searchLocationDefaultAttributes;
                this.f102844f = list;
                this.f102845g = list2;
                this.f102846h = function1;
                this.f102847i = function12;
                this.f102848j = z14;
                this.f102849k = str;
                this.f102850l = z15;
            }

            /* renamed from: a */
            public final void m82894a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(item, "$this$item");
                if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(10316312, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.location.SearchLocationTypeahead.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SearchLocation.kt:449)");
                }
                Function0<Unit> function0 = this.f102842d;
                interfaceC3048a.mo12271u(-597056212);
                if (function0 != null) {
                    SearchLocationDefaultAttributes searchLocationDefaultAttributes = this.f102843e;
                    C27796u1.m82817e0(searchLocationDefaultAttributes.getMyLocationLabel(), this.f102850l, function0, interfaceC3048a, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-597050680);
                interfaceC3048a.mo12262r();
                C27796u1.m82761E0(this.f102844f, this.f102845g, this.f102846h, this.f102847i, this.f102848j, this.f102849k, this.f102843e.getEmptyResultAttributes(), null, this.f102850l, interfaceC3048a, 0, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
                m82894a(interfaceC2082c, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public i(Function0<Unit> function0, C35301e c35301e, SearchLocationDefaultAttributes searchLocationDefaultAttributes, List<SearchLocationItemsGroup> list, List<SearchLocationItemsGroup> list2, Function1<? super InterfaceC27756j, Unit> function1, Function1<? super InterfaceC27756j, Unit> function12, boolean z14, String str, boolean z15) {
            this.f102833d = function0;
            this.f102834e = searchLocationDefaultAttributes;
            this.f102835f = list;
            this.f102836g = list2;
            this.f102837h = function1;
            this.f102838i = function12;
            this.f102839j = z14;
            this.f102840k = str;
            this.f102841l = z15;
        }

        /* renamed from: a */
        public final void m82893a(InterfaceC2252x LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(10316312, true, new a(this.f102833d, null, this.f102834e, this.f102835f, this.f102836g, this.f102837h, this.f102838i, this.f102839j, this.f102840k, this.f102841l)), 3, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2252x interfaceC2252x) {
            m82893a(interfaceC2252x);
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fp2.u1$j */
    public static final class j extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f102851d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(C3673l0 c3673l0) {
            super(1);
            this.f102851d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f102851d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: fp2.u1$k */
    public static final class k extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f102852d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f102853e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f102854f;

        /* renamed from: g */
        public final /* synthetic */ Function0 f102855g;

        /* renamed from: h */
        public final /* synthetic */ SearchLocationDefaultAttributes f102856h;

        /* renamed from: i */
        public final /* synthetic */ boolean f102857i;

        /* renamed from: j */
        public final /* synthetic */ List f102858j;

        /* renamed from: k */
        public final /* synthetic */ List f102859k;

        /* renamed from: l */
        public final /* synthetic */ Function1 f102860l;

        /* renamed from: m */
        public final /* synthetic */ Function1 f102861m;

        /* renamed from: n */
        public final /* synthetic */ boolean f102862n;

        /* renamed from: o */
        public final /* synthetic */ String f102863o;

        /* renamed from: p */
        public final /* synthetic */ boolean f102864p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, C35301e c35301e, Function0 function02, SearchLocationDefaultAttributes searchLocationDefaultAttributes, boolean z14, List list, List list2, Function1 function1, Function1 function12, boolean z15, String str, boolean z16) {
            super(2);
            this.f102853e = constraintLayoutScope;
            this.f102854f = function0;
            this.f102855g = function02;
            this.f102856h = searchLocationDefaultAttributes;
            this.f102857i = z14;
            this.f102858j = list;
            this.f102859k = list2;
            this.f102860l = function1;
            this.f102861m = function12;
            this.f102862n = z15;
            this.f102863o = str;
            this.f102864p = z16;
            this.f102852d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f102853e.getHelpersHashCode();
            this.f102853e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f102853e;
            interfaceC3048a.mo12271u(-1720145749);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            int i15 = ConstraintLayoutScope.f20191i;
            Modifier modifierM82848o1 = C27796u1.m82848o1(constraintLayoutScope, false, c3662gM15583a, c3662gM15584b, interfaceC3048a, i15 | 8);
            InterfaceC2006f1 interfaceC2006f1M7340c = C1998d1.m7340c(0.0f, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b), 1, null);
            interfaceC3048a.mo12271u(637259915);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f102855g) | interfaceC3048a.mo12268t(this.f102856h) | interfaceC3048a.mo12274v(this.f102857i) | interfaceC3048a.mo12203Q(null) | interfaceC3048a.mo12203Q(this.f102858j) | interfaceC3048a.mo12203Q(this.f102859k) | interfaceC3048a.mo12268t(this.f102860l) | interfaceC3048a.mo12268t(this.f102861m) | interfaceC3048a.mo12274v(this.f102862n) | interfaceC3048a.mo12268t(this.f102863o);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new i(this.f102855g, null, this.f102856h, this.f102858j, this.f102859k, this.f102860l, this.f102861m, this.f102862n, this.f102863o, this.f102857i);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C2080b.m7739a(modifierM82848o1, null, interfaceC2006f1M7340c, false, null, null, null, false, (Function1) objMo12199O, interfaceC3048a, 0, Constants.SWIPE_THRESHOLD_VELOCITY);
            C27796u1.m82793U0(constraintLayoutScope, c3662gM15584b, c3662gM15583a, this.f102864p, null, this.f102856h.getGoogleAttributeDescription(), interfaceC3048a, i15 | 8, 0);
            interfaceC3048a.mo12262r();
            if (this.f102853e.getHelpersHashCode() != helpersHashCode) {
                this.f102854f.invoke();
            }
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fp2.u1$l */
    public static final class l extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f102865d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(C3673l0 c3673l0) {
            super(1);
            this.f102865d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f102865d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: fp2.u1$m */
    public static final class m extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f102866d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f102867e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f102868f;

        /* renamed from: g */
        public final /* synthetic */ String f102869g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f102870h;

        /* renamed from: i */
        public final /* synthetic */ boolean f102871i;

        /* renamed from: j */
        public final /* synthetic */ C3143y f102872j;

        /* renamed from: k */
        public final /* synthetic */ boolean f102873k;

        /* renamed from: l */
        public final /* synthetic */ boolean f102874l;

        /* renamed from: m */
        public final /* synthetic */ Function2 f102875m;

        /* renamed from: n */
        public final /* synthetic */ String f102876n;

        /* renamed from: o */
        public final /* synthetic */ SpanStyle f102877o;

        /* renamed from: p */
        public final /* synthetic */ SpanStyle f102878p;

        /* renamed from: q */
        public final /* synthetic */ InterfaceC53449i1 f102879q;

        /* renamed from: r */
        public final /* synthetic */ InterfaceC53449i1 f102880r;

        /* renamed from: s */
        public final /* synthetic */ InterfaceC53449i1 f102881s;

        /* renamed from: t */
        public final /* synthetic */ InterfaceC53434f1 f102882t;

        /* renamed from: u */
        public final /* synthetic */ String f102883u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, String str, Function1 function1, boolean z14, C3143y c3143y, boolean z15, boolean z16, Function2 function2, String str2, SpanStyle spanStyle, SpanStyle spanStyle2, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, InterfaceC53434f1 interfaceC53434f1, String str3) {
            super(2);
            this.f102867e = constraintLayoutScope;
            this.f102868f = function0;
            this.f102869g = str;
            this.f102870h = function1;
            this.f102871i = z14;
            this.f102872j = c3143y;
            this.f102873k = z15;
            this.f102874l = z16;
            this.f102875m = function2;
            this.f102876n = str2;
            this.f102877o = spanStyle;
            this.f102878p = spanStyle2;
            this.f102879q = interfaceC53449i1;
            this.f102880r = interfaceC53449i12;
            this.f102881s = interfaceC53449i13;
            this.f102882t = interfaceC53434f1;
            this.f102883u = str3;
            this.f102866d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f102867e.getHelpersHashCode();
            this.f102867e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f102867e;
            interfaceC3048a.mo12271u(-1110696655);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            String str = this.f102869g;
            interfaceC3048a.mo12271u(-1698396029);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f102870h);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new n(this.f102870h, this.f102879q, this.f102880r);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            int i15 = ConstraintLayoutScope.f20191i;
            C27796u1.m82862t0(constraintLayoutScope, c3662gM15584b, str, (Function0) objMo12199O, interfaceC3048a, i15 | 8);
            TextFieldValue textFieldValueM82773K0 = C27796u1.m82773K0(this.f102880r);
            TextStyle textStyleM228469O0 = C72522f.f292892a.m228469O0(interfaceC3048a, C72522f.f292893b);
            C35298b c35298b = C35298b.f134843a;
            TextStyle textStyleM257796c = TextStyle.m257796c(textStyleM228469O0, c35298b.m105524d(interfaceC3048a, 6), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
            SolidColor solidColor = new SolidColor(c35298b.m105521a(interfaceC3048a, 6), null);
            Modifier modifierM82872w1 = C27796u1.m82872w1(C27796u1.m82875x1(constraintLayoutScope, c3662gM15583a, c3662gM15584b, interfaceC3048a, i15 | 8), this.f102871i, this.f102872j);
            interfaceC3048a.mo12271u(-1698355657);
            boolean zMo12274v = interfaceC3048a.mo12274v(this.f102873k) | interfaceC3048a.mo12274v(this.f102874l) | interfaceC3048a.mo12268t(this.f102875m);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12274v || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new o(this.f102873k, this.f102881s, this.f102874l, this.f102875m, this.f102882t);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C2644v c2644v = new C2644v((Function1) objMo12199O2, null, null, null, null, null, 62, null);
            interfaceC3048a.mo12271u(-1698335478);
            boolean zMo12274v2 = interfaceC3048a.mo12274v(this.f102873k) | interfaceC3048a.mo12268t(this.f102876n) | interfaceC3048a.mo12268t(this.f102877o) | interfaceC3048a.mo12268t(this.f102878p);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12274v2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new p(this.f102873k, this.f102876n, this.f102879q, this.f102877o, this.f102878p, this.f102881s);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            InterfaceC21142b1 interfaceC21142b1 = (InterfaceC21142b1) objMo12199O3;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-1698388400);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f102869g) | interfaceC3048a.mo12268t(this.f102870h);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new q(this.f102879q, this.f102882t, this.f102869g, this.f102870h, this.f102880r);
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            C2370c.m8913c(textFieldValueM82773K0, (Function1) objMo12199O4, modifierM82872w1, false, false, textStyleM257796c, null, c2644v, true, 0, 0, interfaceC21142b1, null, null, solidColor, C76975c.m241308e(1423541638, true, new r(this.f102869g, this.f102883u), interfaceC3048a, 54), interfaceC3048a, 100663296, 196608, 13912);
            interfaceC3048a.mo12262r();
            if (this.f102867e.getHelpersHashCode() != helpersHashCode) {
                this.f102868f.invoke();
            }
        }
    }

    /* compiled from: SearchLocation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fp2.u1$n */
    public static final class n implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<String, Unit> f102884d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<String> f102885e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<TextFieldValue> f102886f;

        /* JADX WARN: Multi-variable type inference failed */
        public n(Function1<? super String, Unit> function1, InterfaceC53449i1<String> interfaceC53449i1, InterfaceC53449i1<TextFieldValue> interfaceC53449i12) {
            this.f102884d = function1;
            this.f102885e = interfaceC53449i1;
            this.f102886f = interfaceC53449i12;
        }

        /* renamed from: a */
        public final void m82895a() {
            this.f102884d.invoke("");
            C27796u1.m82775L0(this.f102886f, new TextFieldValue((String) null, 0L, (C81433t0) null, 7, (DefaultConstructorMarker) null));
            this.f102885e.setValue("");
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m82895a();
            return Unit.f159932a;
        }
    }

    /* compiled from: SearchLocation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fp2.u1$o */
    public static final class o implements Function1<InterfaceC2642u, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f102887d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<String> f102888e;

        /* renamed from: f */
        public final /* synthetic */ boolean f102889f;

        /* renamed from: g */
        public final /* synthetic */ Function2<InterfaceC27756j, Integer, Unit> f102890g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53434f1 f102891h;

        /* JADX WARN: Multi-variable type inference failed */
        public o(boolean z14, InterfaceC53449i1<String> interfaceC53449i1, boolean z15, Function2<? super InterfaceC27756j, ? super Integer, Unit> function2, InterfaceC53434f1 interfaceC53434f1) {
            this.f102887d = z14;
            this.f102888e = interfaceC53449i1;
            this.f102889f = z15;
            this.f102890g = function2;
            this.f102891h = interfaceC53434f1;
        }

        /* renamed from: a */
        public final void m82896a(InterfaceC2642u KeyboardActions) {
            Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
            if (this.f102887d) {
                if (!StringsKt.m130339n0(this.f102888e.getValue()) || this.f102889f) {
                    this.f102890g.invoke(new SearchLocationItem(this.f102888e.getValue(), null, false, null, null, null, null, null, null, 510, null), Integer.valueOf(this.f102891h.getIntValue()));
                }
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2642u interfaceC2642u) {
            m82896a(interfaceC2642u);
            return Unit.f159932a;
        }
    }

    /* compiled from: SearchLocation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fp2.u1$p */
    public static final class p implements InterfaceC21142b1 {

        /* renamed from: b */
        public final /* synthetic */ boolean f102892b;

        /* renamed from: c */
        public final /* synthetic */ String f102893c;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<String> f102894d;

        /* renamed from: e */
        public final /* synthetic */ SpanStyle f102895e;

        /* renamed from: f */
        public final /* synthetic */ SpanStyle f102896f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<String> f102897g;

        /* compiled from: SearchLocation.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: fp2.u1$p$a */
        public static final class a implements Function1<String, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53449i1<String> f102898d;

            public a(InterfaceC53449i1<String> interfaceC53449i1) {
                this.f102898d = interfaceC53449i1;
            }

            /* renamed from: a */
            public final void m82897a(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                this.f102898d.setValue(it);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                m82897a(str);
                return Unit.f159932a;
            }
        }

        public p(boolean z14, String str, InterfaceC53449i1<String> interfaceC53449i1, SpanStyle spanStyle, SpanStyle spanStyle2, InterfaceC53449i1<String> interfaceC53449i12) {
            this.f102892b = z14;
            this.f102893c = str;
            this.f102894d = interfaceC53449i1;
            this.f102895e = spanStyle;
            this.f102896f = spanStyle2;
            this.f102897g = interfaceC53449i12;
        }

        @Override // p166d2.InterfaceC21142b1
        /* renamed from: a */
        public final TransformedText mo28191a(C81400d it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return this.f102892b ? C27796u1.m82869v1(this.f102893c, this.f102894d.getValue(), this.f102895e, this.f102896f, new a(this.f102897g)) : new TransformedText(new C81400d(this.f102894d.getValue(), null, null, 6, null), InterfaceC21154h0.INSTANCE.m62075a());
        }
    }

    /* compiled from: SearchLocation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fp2.u1$q */
    public static final class q implements Function1<TextFieldValue, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<String> f102899d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53434f1 f102900e;

        /* renamed from: f */
        public final /* synthetic */ String f102901f;

        /* renamed from: g */
        public final /* synthetic */ Function1<String, Unit> f102902g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<TextFieldValue> f102903h;

        /* JADX WARN: Multi-variable type inference failed */
        public q(InterfaceC53449i1<String> interfaceC53449i1, InterfaceC53434f1 interfaceC53434f1, String str, Function1<? super String, Unit> function1, InterfaceC53449i1<TextFieldValue> interfaceC53449i12) {
            this.f102899d = interfaceC53449i1;
            this.f102900e = interfaceC53434f1;
            this.f102901f = str;
            this.f102902g = function1;
            this.f102903h = interfaceC53449i12;
        }

        /* renamed from: a */
        public final void m82898a(TextFieldValue newTextFieldValue) {
            Intrinsics.checkNotNullParameter(newTextFieldValue, "newTextFieldValue");
            C27796u1.m82775L0(this.f102903h, newTextFieldValue);
            this.f102899d.setValue(newTextFieldValue.m62133h());
            this.f102900e.setIntValue(newTextFieldValue.m62133h().length());
            if (Intrinsics.m123810e(this.f102901f, newTextFieldValue.m62133h())) {
                return;
            }
            this.f102902g.invoke(newTextFieldValue.m62133h());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
            m82898a(textFieldValue);
            return Unit.f159932a;
        }
    }

    /* compiled from: SearchLocation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fp2.u1$r */
    public static final class r implements Function3<Function2<? super InterfaceC3048a, ? super Integer, ? extends Unit>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f102904d;

        /* renamed from: e */
        public final /* synthetic */ String f102905e;

        public r(String str, String str2) {
            this.f102904d = str;
            this.f102905e = str2;
        }

        /* renamed from: a */
        public final void m82899a(Function2<? super InterfaceC3048a, ? super Integer, Unit> innerTextField, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(innerTextField, "innerTextField");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12203Q(innerTextField) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1423541638, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.location.SearchLocationTypeaheadInput.<anonymous>.<anonymous> (SearchLocation.kt:579)");
            }
            innerTextField.invoke(interfaceC3048a, Integer.valueOf(i14 & 14));
            C27796u1.m82874x0(this.f102904d, this.f102905e, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Function2<? super InterfaceC3048a, ? super Integer, ? extends Unit> function2, InterfaceC3048a interfaceC3048a, Integer num) {
            m82899a(function2, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SearchLocation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.internal.fields.location.SearchLocationKt$SearchLocationTypeaheadInput$2$1", m123675f = "SearchLocation.kt", m123676l = {624}, m123677m = "invokeSuspend")
    /* renamed from: fp2.u1$s */
    public static final class s extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f102906d;

        /* renamed from: e */
        public final /* synthetic */ C3143y f102907e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC3514p2 f102908f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(C3143y c3143y, InterfaceC3514p2 interfaceC3514p2, Continuation<? super s> continuation) {
            super(2, continuation);
            this.f102907e = c3143y;
            this.f102908f = interfaceC3514p2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new s(this.f102907e, this.f102908f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f102906d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.f102907e.m13095g();
                this.f102906d = 1;
                if (C84143y0.m264760b(100L, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            InterfaceC3514p2 interfaceC3514p2 = this.f102908f;
            if (interfaceC3514p2 != null) {
                interfaceC3514p2.mo14994a();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((s) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SearchLocation.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0005¨\u0006\u0007"}, m122960d2 = {"fp2/u1$t", "Ld2/h0;", "", "offset", "b", "(I)I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fp2.u1$t */
    public static final class t implements InterfaceC21154h0 {

        /* renamed from: b */
        public final /* synthetic */ String f102909b;

        public t(String str) {
            this.f102909b = str;
        }

        @Override // p166d2.InterfaceC21154h0
        /* renamed from: a */
        public int mo9797a(int offset) {
            return offset > this.f102909b.length() ? this.f102909b.length() : offset;
        }

        @Override // p166d2.InterfaceC21154h0
        /* renamed from: b */
        public int mo9798b(int offset) {
            return offset > this.f102909b.length() ? this.f102909b.length() : offset;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:185:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00ff  */
    /* renamed from: A0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m82750A0(final java.util.List<kotlin.SearchLocationItemsGroup> r22, final ip2.SearchLocationDefaultAttributes r23, final java.util.List<kotlin.SearchLocationItemsGroup> r24, final java.lang.String r25, final ip2.C35301e r26, kotlin.jvm.functions.Function0<kotlin.Unit> r27, kotlin.jvm.functions.Function1<? super kotlin.InterfaceC27756j, kotlin.Unit> r28, kotlin.jvm.functions.Function1<? super kotlin.InterfaceC27756j, kotlin.Unit> r29, boolean r30, boolean r31, final boolean r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35, final int r36) {
        /*
            Method dump skipped, instructions count: 868
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C27796u1.m82750A0(java.util.List, ip2.d, java.util.List, java.lang.String, ip2.e, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, boolean, boolean, boolean, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: A1 */
    public static final String m82751A1(String str) {
        String strNormalize = Normalizer2.getNFDInstance().normalize(str);
        Intrinsics.checkNotNullExpressionValue(strNormalize, "normalize(...)");
        return new Regex("\\p{Mn}+").replace(strNormalize, "");
    }

    /* renamed from: B0 */
    public static final Unit m82753B0(InterfaceC27756j it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: B1 */
    public static final float m82754B1(InterfaceC3048a interfaceC3048a, int i14) {
        float fM48444q4;
        interfaceC3048a.mo12271u(885598347);
        if (C3049b.m12463J()) {
            C3049b.m12472S(885598347, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.location.searchLocationToolBarMinHeight (SearchLocation.kt:1226)");
        }
        if (m82880z0(interfaceC3048a, 0)) {
            interfaceC3048a.mo12271u(1182840287);
            fM48444q4 = C18518c.f60317a.m48444q4(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(1182838645);
            fM48444q4 = C18518c.f60317a.m48249R6(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48444q4;
    }

    /* renamed from: C0 */
    public static final Unit m82756C0(InterfaceC27756j it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: C1 */
    public static final SearchLocationItem m82757C1(SearchLocationItem searchLocationItem, String str) {
        String upperCase;
        String id4;
        IconData iconData = searchLocationItem.getIconData();
        if (iconData == null || (id4 = iconData.getId()) == null) {
            upperCase = null;
        } else {
            upperCase = id4.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        }
        return Intrinsics.m123810e(upperCase, "SEARCH") ? SearchLocationItem.m82666c(searchLocationItem, str, null, false, null, null, null, null, null, null, 510, null) : searchLocationItem;
    }

    /* renamed from: D0 */
    public static final Unit m82759D0(List list, SearchLocationDefaultAttributes searchLocationDefaultAttributes, List list2, String str, C35301e c35301e, Function0 function0, Function1 function1, Function1 function12, boolean z14, boolean z15, boolean z16, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m82750A0(list, searchLocationDefaultAttributes, list2, str, c35301e, function0, function1, function12, z14, z15, z16, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f0  */
    /* renamed from: E0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m82761E0(final java.util.List<kotlin.SearchLocationItemsGroup> r18, final java.util.List<kotlin.SearchLocationItemsGroup> r19, final kotlin.jvm.functions.Function1<? super kotlin.InterfaceC27756j, kotlin.Unit> r20, final kotlin.jvm.functions.Function1<? super kotlin.InterfaceC27756j, kotlin.Unit> r21, boolean r22, java.lang.String r23, ip2.EmptyResultAttributes r24, final ip2.C35301e r25, final boolean r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 580
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C27796u1.m82761E0(java.util.List, java.util.List, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, boolean, java.lang.String, ip2.a, ip2.e, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: F0 */
    public static final Unit m82763F0(List list, List list2, Function1 function1, Function1 function12, boolean z14, String str, EmptyResultAttributes emptyResultAttributes, C35301e c35301e, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m82761E0(list, list2, function1, function12, z14, str, emptyResultAttributes, c35301e, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: G0 */
    public static final float m82765G0(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        float fM134762p;
        interfaceC3048a.mo12271u(1102127936);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1102127936, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.location.SearchLocationTypeaheadContentInnerSpacing (SearchLocation.kt:1275)");
        }
        if (z14) {
            fM134762p = C42759h.m134762p(0);
        } else {
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            fM134762p = C42759h.m134762p(c18518c.m48209M6(interfaceC3048a, i15) - c18518c.m48343e(interfaceC3048a, i15));
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM134762p;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /* renamed from: H0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m82767H0(final ip2.C35301e r14, boolean r15, java.lang.String r16, androidx.compose.runtime.InterfaceC3048a r17, final int r18, final int r19) {
        /*
            Method dump skipped, instructions count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C27796u1.m82767H0(ip2.e, boolean, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: I0 */
    public static final Unit m82769I0(C35301e c35301e, boolean z14, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m82767H0(c35301e, z14, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0120  */
    /* renamed from: J0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m82771J0(final java.lang.String r28, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r29, final java.lang.String r30, final boolean r31, boolean r32, final java.lang.String r33, final boolean r34, final kotlin.jvm.functions.Function2<? super kotlin.InterfaceC27756j, ? super java.lang.Integer, kotlin.Unit> r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38) {
        /*
            Method dump skipped, instructions count: 778
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C27796u1.m82771J0(java.lang.String, kotlin.jvm.functions.Function1, java.lang.String, boolean, boolean, java.lang.String, boolean, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: K0 */
    public static final TextFieldValue m82773K0(InterfaceC53449i1<TextFieldValue> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: L0 */
    public static final void m82775L0(InterfaceC53449i1<TextFieldValue> interfaceC53449i1, TextFieldValue textFieldValue) {
        interfaceC53449i1.setValue(textFieldValue);
    }

    /* renamed from: M0 */
    public static final Unit m82777M0(String str, Function1 function1, String str2, boolean z14, boolean z15, String str3, boolean z16, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m82771J0(str, function1, str2, z14, z15, str3, z16, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f2  */
    /* renamed from: N0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m82779N0(final java.lang.String r25, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r26, final java.lang.String r27, final boolean r28, boolean r29, final java.lang.String r30, final kotlin.jvm.functions.Function2<? super kotlin.InterfaceC27756j, ? super java.lang.Integer, kotlin.Unit> r31, final boolean r32, final boolean r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) {
        /*
            Method dump skipped, instructions count: 643
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C27796u1.m82779N0(java.lang.String, kotlin.jvm.functions.Function1, java.lang.String, boolean, boolean, java.lang.String, kotlin.jvm.functions.Function2, boolean, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: O */
    public static final void m82780O(final EmptyResultAttributes emptyResultAttributes, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1596356021);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(emptyResultAttributes) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1596356021, i15, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.location.EmptyResultFallback (SearchLocation.kt:896)");
            }
            if (emptyResultAttributes != null) {
                C18470y.m46502c(C71326e.m223049c(emptyResultAttributes.getEmptyResultsIcon(), interfaceC3048aMo12172C, 0), EnumC59867a.f237979j, C35298b.f134843a.m105526f(interfaceC3048aMo12172C, 6), null, null, interfaceC3048aMo12172C, 48, 24);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                String emptyResultsMessage1 = emptyResultAttributes.getEmptyResultsMessage1();
                C33519j.Companion companion = C33519j.INSTANCE;
                EGDSTypographyAttributes eGDSTypographyAttributes = new EGDSTypographyAttributes(emptyResultsMessage1, null, false, null, null, companion.m99525a(), 30, null);
                AbstractC52077e.p pVar = AbstractC52077e.p.f208300b;
                Modifier.Companion companion2 = Modifier.INSTANCE;
                int i16 = EGDSTypographyAttributes.f58720g;
                int i17 = AbstractC52077e.p.f208309k;
                C18400a1.m45685a(companion2, eGDSTypographyAttributes, pVar, interfaceC3048aMo12172C, (i17 << 6) | (i16 << 3) | 6, 0);
                C18400a1.m45685a(companion2, new EGDSTypographyAttributes(emptyResultAttributes.getEmptyResultsMessage2(), null, false, null, null, companion.m99525a(), 30, null), pVar, interfaceC3048aMo12172C, (i16 << 3) | 6 | (i17 << 6), 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fp2.m1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27796u1.m82782P(emptyResultAttributes, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: O0 */
    public static final Unit m82781O0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241666u0(semantics, "SearchLocationToolbarInput");
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m82782P(EmptyResultAttributes emptyResultAttributes, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m82780O(emptyResultAttributes, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: P0 */
    public static final Unit m82783P0(String str, Function1 function1, String str2, boolean z14, boolean z15, String str3, Function2 function2, boolean z16, boolean z17, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m82779N0(str, function1, str2, z14, z15, str3, function2, z16, z17, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final void m82784Q(final EmptyResultAttributes emptyResultAttributes, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1640326542);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(emptyResultAttributes) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1640326542, i15, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.location.EmptyResultPlaceHolder (SearchLocation.kt:924)");
            }
            if (emptyResultAttributes != null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18470y.m46502c(C71326e.m223049c(emptyResultAttributes.getEmptyResultsIcon(), interfaceC3048aMo12172C, 0), EnumC59867a.f237979j, C35298b.f134843a.m105526f(interfaceC3048aMo12172C, 6), null, null, interfaceC3048a2, 48, 24);
                C18400a1.m45685a(null, new EGDSTypographyAttributes(emptyResultAttributes.getEmptyResultsPlaceholder(), null, false, null, null, C33519j.INSTANCE.m99525a(), 30, null), AbstractC52077e.p.f208300b, interfaceC3048a2, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.p.f208309k << 6), 1);
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fp2.n1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27796u1.m82786R(emptyResultAttributes, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Q0 */
    public static final void m82785Q0(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1656948596);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1656948596, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.location.SearchLocatonTypeaheadInputDivider (SearchLocation.kt:1176)");
            }
            BoxKt.m7200a(C2043r1.m7573h(C2043r1.m7574i(C1882e.m6778d(Modifier.INSTANCE, C35298b.f134843a.m105535o(interfaceC3048aMo12172C, 6), null, 2, null), C18518c.f60317a.m48241Q6(interfaceC3048aMo12172C, C18518c.f60318b)), 0.0f, 1, null), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fp2.l0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27796u1.m82787R0(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: R */
    public static final Unit m82786R(EmptyResultAttributes emptyResultAttributes, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m82784Q(emptyResultAttributes, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: R0 */
    public static final Unit m82787R0(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m82785Q0(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final void m82788S(final boolean z14, final EmptyResultAttributes emptyResultAttributes, final boolean z15, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1732630714);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(emptyResultAttributes) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1732630714, i15, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.location.EmptyResults (SearchLocation.kt:824)");
            }
            Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7349l = C1998d1.m7349l(modifierM7571f, C42759h.m134762p(c18518c.m48343e(interfaceC3048aMo12172C, i16) + m82765G0(z15, interfaceC3048aMo12172C, (i15 >> 6) & 14)), c18518c.m48144E5(interfaceC3048aMo12172C, i16));
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7421b(), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7349l);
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
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-1686399174);
                m82784Q(emptyResultAttributes, interfaceC3048aMo12172C, (i15 >> 3) & 14);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1686324867);
                m82780O(emptyResultAttributes, interfaceC3048aMo12172C, (i15 >> 3) & 14);
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fp2.e1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27796u1.m82790T(z14, emptyResultAttributes, z15, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0538  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:270:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x011f  */
    /* renamed from: S0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m82789S0(final kotlin.jvm.functions.Function0<kotlin.Unit> r43, final java.lang.String r44, final java.lang.String r45, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r46, final ip2.SearchLocationDefaultAttributes r47, final boolean r48, final java.util.List<kotlin.SearchLocationItemsGroup> r49, final java.util.List<kotlin.SearchLocationItemsGroup> r50, final kotlin.jvm.functions.Function0<kotlin.Unit> r51, final kotlin.jvm.functions.Function1<? super kotlin.InterfaceC27756j, kotlin.Unit> r52, final kotlin.jvm.functions.Function1<? super kotlin.InterfaceC27756j, kotlin.Unit> r53, final boolean r54, final boolean r55, final ip2.C35301e r56, boolean r57, final java.lang.String r58, final kotlin.jvm.functions.Function2<? super kotlin.InterfaceC27756j, ? super java.lang.Integer, kotlin.Unit> r59, final boolean r60, final boolean r61, final boolean r62, androidx.compose.runtime.InterfaceC3048a r63, final int r64, final int r65, final int r66) {
        /*
            Method dump skipped, instructions count: 1396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C27796u1.m82789S0(kotlin.jvm.functions.Function0, java.lang.String, java.lang.String, kotlin.jvm.functions.Function1, ip2.d, boolean, java.util.List, java.util.List, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, boolean, boolean, ip2.e, boolean, java.lang.String, kotlin.jvm.functions.Function2, boolean, boolean, boolean, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: T */
    public static final Unit m82790T(boolean z14, EmptyResultAttributes emptyResultAttributes, boolean z15, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m82788S(z14, emptyResultAttributes, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: T0 */
    public static final Unit m82791T0(Function0 function0, String str, String str2, Function1 function1, SearchLocationDefaultAttributes searchLocationDefaultAttributes, boolean z14, List list, List list2, Function0 function02, Function1 function12, Function1 function13, boolean z15, boolean z16, C35301e c35301e, boolean z17, String str3, Function2 function2, boolean z18, boolean z19, boolean z24, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m82789S0(function0, str, str2, function1, searchLocationDefaultAttributes, z14, list, list2, function02, function12, function13, z15, z16, c35301e, z17, str3, function2, z18, z19, z24, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x016d  */
    /* renamed from: U */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m82792U(final java.util.List<kotlin.SearchLocationItemsGroup> r33, final ip2.C35301e r34, final kotlin.jvm.functions.Function1<? super kotlin.InterfaceC27756j, kotlin.Unit> r35, final kotlin.jvm.functions.Function1<? super kotlin.InterfaceC27756j, kotlin.Unit> r36, java.lang.String r37, final boolean r38, androidx.compose.runtime.InterfaceC3048a r39, final int r40, final int r41) {
        /*
            Method dump skipped, instructions count: 828
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C27796u1.m82792U(java.util.List, ip2.e, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, java.lang.String, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011f  */
    /* renamed from: U0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m82793U0(final androidx.constraintlayout.compose.ConstraintLayoutScope r17, final androidx.constraintlayout.compose.C3662g r18, final androidx.constraintlayout.compose.C3662g r19, boolean r20, final ip2.C35301e r21, java.lang.String r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C27796u1.m82793U0(androidx.constraintlayout.compose.ConstraintLayoutScope, androidx.constraintlayout.compose.g, androidx.constraintlayout.compose.g, boolean, ip2.e, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: V */
    public static final Unit m82794V(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241666u0(semantics, "SearchLocationContentList");
        return Unit.f159932a;
    }

    /* renamed from: V0 */
    public static final Unit m82795V0(C3662g c3662g, C3660f constrainAs) {
        Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
        InterfaceC3661f0.a.m15662a(constrainAs.getTop(), c3662g.getBottom(), 0.0f, 0.0f, 6, null);
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final Unit m82796W(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    /* renamed from: W0 */
    public static final Unit m82797W0(C3660f constrainAs) {
        Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
        InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final Unit m82798X(List list, C35301e c35301e, Function1 function1, Function1 function12, String str, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m82792U(list, c35301e, function1, function12, str, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: X0 */
    public static final Unit m82799X0(ConstraintLayoutScope constraintLayoutScope, C3662g c3662g, C3662g c3662g2, boolean z14, C35301e c35301e, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m82793U0(constraintLayoutScope, c3662g, c3662g2, z14, c35301e, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x023e A[LOOP:0: B:118:0x0238->B:120:0x023e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0172  */
    /* renamed from: Y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m82800Y(final kotlin.SearchLocationItem r22, final ip2.C35301e r23, final boolean r24, final kotlin.jvm.functions.Function1<? super kotlin.InterfaceC27756j, kotlin.Unit> r25, final kotlin.jvm.functions.Function1<? super kotlin.InterfaceC27756j, kotlin.Unit> r26, java.lang.String r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 637
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C27796u1.m82800Y(fp2.d0, ip2.e, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: Z */
    public static final Unit m82802Z(Function1 function1, SearchLocationItem searchLocationItem, String str, View view, C35301e c35301e) {
        function1.invoke(m82757C1(searchLocationItem, str));
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        view.announceForAccessibility(m82881z1(context, false, searchLocationItem.getText()));
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final Unit m82805a0(Function1 function1, SearchLocationItem searchLocationItem) {
        function1.invoke(searchLocationItem);
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final Unit m82808b0(SearchLocationItem searchLocationItem, C35301e c35301e, boolean z14, Function1 function1, Function1 function12, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m82800Y(searchLocationItem, c35301e, z14, function1, function12, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final void m82811c0(final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-194344073);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-194344073, i15, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.location.LoadingContent (SearchLocation.kt:879)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "SearchLocationLoadingContent");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            interfaceC3048aMo12172C.mo12271u(-2072317685);
            for (int i16 = 0; i16 < 3; i16++) {
                Modifier.Companion companion2 = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i17 = C18518c.f60318b;
                Modifier modifierM7349l = C1998d1.m7349l(companion2, C42759h.m134762p(c18518c.m48343e(interfaceC3048aMo12172C, i17) + m82765G0(z14, interfaceC3048aMo12172C, i15 & 14)), c18518c.m48128C5(interfaceC3048aMo12172C, i17));
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7349l);
                InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                C2024l c2024l = C2024l.f10204a;
                C18449p0.m46231a(EnumC21643f.f74846d, null, null, interfaceC3048aMo12172C, 6, 6);
                interfaceC3048aMo12172C.mo12244l();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fp2.d1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27796u1.m82814d0(z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d0 */
    public static final Unit m82814d0(boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m82811c0(z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final void m82817e0(final String str, final boolean z14, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(481612739);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(481612739, i15, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.location.MyLocationItem (SearchLocation.kt:685)");
            }
            C18429g.m45917d(EnumC72083a.f288976e, C3519q2.m15206a(Modifier.INSTANCE, "SearchLocationMyLocation"), null, false, false, function0, null, C76975c.m241308e(1406286231, true, new c(z14, str), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i15 << 9) & 458752) | 12582966, 92);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fp2.x0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27796u1.m82820f0(str, z14, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f0 */
    public static final Unit m82820f0(String str, boolean z14, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m82817e0(str, z14, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g0 */
    public static final void m82823g0(final SearchLocationSubItem searchLocationSubItem, final C35301e c35301e, final boolean z14, final Function1<? super InterfaceC27756j, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(482478059);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(searchLocationSubItem) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c35301e) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(482478059, i15, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.location.NestedListItems (SearchLocation.kt:1123)");
            }
            final View view = (View) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            interfaceC3048aMo12172C.mo12271u(1486692647);
            boolean zMo12203Q = ((i15 & 7168) == 2048) | ((i15 & 14) == 4) | interfaceC3048aMo12172C.mo12203Q(view) | interfaceC3048aMo12172C.mo12203Q(c35301e);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0(searchLocationSubItem, view, c35301e) { // from class: fp2.o1

                    /* renamed from: e */
                    public final /* synthetic */ SearchLocationSubItem f102732e;

                    /* renamed from: f */
                    public final /* synthetic */ View f102733f;

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C27796u1.m82826h0(this.f102731d, this.f102732e, this.f102733f, null);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18429g.m45916c(null, null, false, false, false, (Function0) objMo12199O, C76975c.m241308e(310367356, true, new d(z14, searchLocationSubItem), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572864, 31);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2(c35301e, z14, function1, i14) { // from class: fp2.p1

                /* renamed from: e */
                public final /* synthetic */ boolean f102738e;

                /* renamed from: f */
                public final /* synthetic */ Function1 f102739f;

                /* renamed from: g */
                public final /* synthetic */ int f102740g;

                {
                    this.f102738e = z14;
                    this.f102739f = function1;
                    this.f102740g = i14;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27796u1.m82829i0(this.f102737d, null, this.f102738e, this.f102739f, this.f102740g, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h0 */
    public static final Unit m82826h0(Function1 function1, SearchLocationSubItem searchLocationSubItem, View view, C35301e c35301e) {
        function1.invoke(searchLocationSubItem);
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        view.announceForAccessibility(m82881z1(context, false, searchLocationSubItem.getText()));
        return Unit.f159932a;
    }

    /* renamed from: i0 */
    public static final Unit m82829i0(SearchLocationSubItem searchLocationSubItem, C35301e c35301e, boolean z14, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m82823g0(searchLocationSubItem, c35301e, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0681  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0696  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x06b3  */
    /* JADX WARN: Removed duplicated region for block: B:335:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0139  */
    /* renamed from: j0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m82832j0(@org.jetbrains.annotations.NotNull final java.util.List<kotlin.SearchLocationItemsGroup> r40, @org.jetbrains.annotations.NotNull final ip2.SearchLocationDefaultAttributes r41, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r42, final kotlin.jvm.functions.Function0<kotlin.Unit> r43, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super kotlin.InterfaceC27756j, kotlin.Unit> r44, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super kotlin.InterfaceC27756j, kotlin.Unit> r45, androidx.compose.p019ui.Modifier r46, java.util.List<kotlin.SearchLocationItemsGroup> r47, boolean r48, boolean r49, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r50, boolean r51, java.lang.String r52, ip2.C35301e r53, boolean r54, boolean r55, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super kotlin.InterfaceC27756j, ? super java.lang.Integer, kotlin.Unit> r56, boolean r57, boolean r58, boolean r59, androidx.compose.runtime.InterfaceC3048a r60, final int r61, final int r62, final int r63) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1749
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C27796u1.m82832j0(java.util.List, ip2.d, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, java.util.List, boolean, boolean, kotlin.jvm.functions.Function1, boolean, java.lang.String, ip2.e, boolean, boolean, kotlin.jvm.functions.Function2, boolean, boolean, boolean, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: k0 */
    public static final Unit m82835k0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: l0 */
    public static final Unit m82838l0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77036u.m241678a(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: m0 */
    public static final Unit m82841m0(List list, SearchLocationDefaultAttributes searchLocationDefaultAttributes, Function0 function0, Function0 function02, Function1 function1, Function1 function12, Modifier modifier, List list2, boolean z14, boolean z15, Function1 function13, boolean z16, String str, C35301e c35301e, boolean z17, boolean z18, Function2 function2, boolean z19, boolean z24, boolean z25, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) throws Resources.NotFoundException {
        m82832j0(list, searchLocationDefaultAttributes, function0, function02, function1, function12, modifier, list2, z14, z15, function13, z16, str, c35301e, z17, z18, function2, z19, z24, z25, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: n0 */
    public static final Unit m82844n0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77036u.m241678a(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: o0 */
    public static final Unit m82847o0(C8145a c8145a, Function0 function0) {
        if (!c8145a.m33438d()) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: o1 */
    public static final Modifier m82848o1(ConstraintLayoutScope constraintLayoutScope, boolean z14, C3662g c3662g, final C3662g c3662g2, InterfaceC3048a interfaceC3048a, int i14) {
        boolean z15;
        Modifier modifierM15580o;
        interfaceC3048a.mo12271u(1836091316);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1836091316, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.location.contentModifier (SearchLocation.kt:1253)");
        }
        if (C76118a.m238297j(interfaceC3048a, 0) || z14) {
            interfaceC3048a.mo12271u(-238122860);
            Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
            interfaceC3048a.mo12271u(685058368);
            z15 = (((i14 & 7168) ^ 3072) > 2048 && interfaceC3048a.mo12268t(c3662g2)) || (i14 & 3072) == 2048;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: fp2.t0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C27796u1.m82854q1(c3662g2, (C3660f) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            modifierM15580o = constraintLayoutScope.m15580o(modifierM7571f, c3662g, (Function1) objMo12199O);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-238353748);
            Modifier modifierM7563G = C2043r1.m7563G(Modifier.INSTANCE, null, false, 3, null);
            interfaceC3048a.mo12271u(685051044);
            z15 = (((i14 & 7168) ^ 3072) > 2048 && interfaceC3048a.mo12268t(c3662g2)) || (i14 & 3072) == 2048;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: fp2.s0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C27796u1.m82851p1(c3662g2, (C3660f) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            modifierM15580o = constraintLayoutScope.m15580o(modifierM7563G, c3662g, (Function1) objMo12199O2);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifierM15580o;
    }

    /* renamed from: p0 */
    public static final Unit m82850p0(List list, SearchLocationDefaultAttributes searchLocationDefaultAttributes, Function0 function0, Function0 function02, Function1 function1, Function1 function12, Modifier modifier, List list2, boolean z14, boolean z15, Function1 function13, boolean z16, String str, C35301e c35301e, boolean z17, boolean z18, Function2 function2, boolean z19, boolean z24, boolean z25, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) throws Resources.NotFoundException {
        m82832j0(list, searchLocationDefaultAttributes, function0, function02, function1, function12, modifier, list2, z14, z15, function13, z16, str, c35301e, z17, z18, function2, z19, z24, z25, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: p1 */
    public static final Unit m82851p1(C3662g c3662g, C3660f constrainAs) {
        Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
        InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
        InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), c3662g.getTop(), 0.0f, 0.0f, 6, null);
        return Unit.f159932a;
    }

    /* renamed from: q0 */
    public static final Unit m82853q0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77036u.m241678a(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: q1 */
    public static final Unit m82854q1(C3662g c3662g, C3660f constrainAs) {
        Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
        InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
        InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), c3662g.getTop(), 0.0f, 0.0f, 6, null);
        constrainAs.m15652s(InterfaceC3691y.INSTANCE.m15787c());
        return Unit.f159932a;
    }

    /* renamed from: r0 */
    public static final void m82856r0(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1439748967);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1439748967, i15, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.location.SearchLocationAnnounceTypeaheadShown (SearchLocation.kt:1312)");
            }
            View view = (View) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
            view.announceForAccessibility(C37921a.m113651c(view.getContext(), C18376R.string.accessibility_typeahead_open).m113662l(PillElement.JSON_PROPERTY_LABEL, str).m113657b().toString());
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fp2.k0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27796u1.m82859s0(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r1 */
    public static final String m82857r1(Resources resources, List<SearchLocationItemsGroup> list) throws Resources.NotFoundException {
        List<SearchLocationItemsGroup> list2 = list;
        String quantityString = resources.getQuantityString(C18376R.plurals.accessibility_typeahead_content_results_TEMPLATE, list2.size());
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return C37921a.m113653e(quantityString).m113661k("count", list2.size()).m113657b().toString();
    }

    /* renamed from: s0 */
    public static final Unit m82859s0(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m82856r0(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s1 */
    public static final Boolean m82860s1(String str, String str2) {
        String strM82751A1;
        if (str != null) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = str.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase != null && (strM82751A1 = m82751A1(lowerCase)) != null) {
                Locale locale2 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
                String lowerCase2 = str2.toLowerCase(locale2);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                return Boolean.valueOf(C41405k.m130413P(strM82751A1, m82751A1(lowerCase2), false, 2, null));
            }
        }
        return null;
    }

    /* renamed from: t0 */
    public static final void m82862t0(final ConstraintLayoutScope constraintLayoutScope, final C3662g c3662g, final String str, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function0<Unit> function02;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-940417455);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(constraintLayoutScope) : interfaceC3048aMo12172C.mo12203Q(constraintLayoutScope) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c3662g) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function02 = function0;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-940417455, i15, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.location.SearchLocationClearInputButton (SearchLocation.kt:857)");
            }
            if (str.length() > 0) {
                Modifier modifierM7587v = C2043r1.m7587v(Modifier.INSTANCE, C18518c.f60317a.m48493w5(interfaceC3048aMo12172C, C18518c.f60318b));
                interfaceC3048aMo12172C.mo12271u(-1374220731);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: fp2.h1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C27796u1.m82865u0((C3660f) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C2797q1.m11118a(function0, C3519q2.m15206a(constraintLayoutScope.m15580o(modifierM7587v, c3662g, (Function1) objMo12199O), "SearchLocationClearInputButton"), false, null, C27720a.f102457a.m82618a(), interfaceC3048aMo12172C, ((i15 >> 9) & 14) | 24576, 12);
                function02 = function0;
            } else {
                function02 = function0;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fp2.i1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27796u1.m82868v0(constraintLayoutScope, c3662g, str, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t1 */
    public static final C81400d m82863t1(String str, SpanStyle spanStyle, String str2, SpanStyle spanStyle2) {
        String strM130429H1;
        C81400d.a aVar = new C81400d.a(0, 1, null);
        int iM257456o = aVar.m257456o(spanStyle);
        if (str2 != null) {
            try {
                strM130429H1 = C41407m.m130429H1(str2, str.length());
                if (strM130429H1 == null) {
                    strM130429H1 = str;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        } else {
            strM130429H1 = str;
        }
        aVar.m257448g(strM130429H1);
        Unit unit = Unit.f159932a;
        aVar.m257453l(iM257456o);
        iM257456o = aVar.m257456o(spanStyle2);
        if (str2 != null) {
            try {
                if (str2.length() >= str.length()) {
                    String strSubstring = str2.substring(str.length());
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    aVar.m257448g(strSubstring);
                }
            } finally {
                aVar.m257453l(iM257456o);
            }
        }
        aVar.m257453l(iM257456o);
        return aVar.m257458q();
    }

    /* renamed from: u0 */
    public static final Unit m82865u0(C3660f constrainAs) {
        Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
        InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
        return Unit.f159932a;
    }

    /* renamed from: u1 */
    public static final String m82866u1(String str, String str2) {
        if (Intrinsics.m123810e(m82860s1(str, str2), Boolean.TRUE)) {
            return str;
        }
        return null;
    }

    /* renamed from: v0 */
    public static final Unit m82868v0(ConstraintLayoutScope constraintLayoutScope, C3662g c3662g, String str, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m82862t0(constraintLayoutScope, c3662g, str, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v1 */
    public static final TransformedText m82869v1(String str, String str2, SpanStyle spanStyle, SpanStyle spanStyle2, Function1<? super String, Unit> function1) {
        String strM82866u1 = m82866u1(str, str2);
        boolean z14 = strM82866u1 != null && str2.length() > 0;
        String str3 = "";
        if (z14 && strM82866u1 != null) {
            str3 = strM82866u1;
        }
        function1.invoke(str3);
        if (!z14) {
            strM82866u1 = null;
        }
        return new TransformedText(m82863t1(str2, spanStyle, strM82866u1, spanStyle2), new t(str2));
    }

    /* renamed from: w0 */
    public static final float m82871w0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1637428751);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1637428751, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.location.SearchLocationGetSystemFontScale (SearchLocation.kt:1373)");
        }
        float fM123968f = 1.0f;
        try {
            fM123968f = C41123b.m123968f(((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getConfiguration().fontScale, 1.0f);
        } catch (Exception unused) {
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM123968f;
    }

    /* renamed from: w1 */
    public static final Modifier m82872w1(Modifier modifier, boolean z14, C3143y c3143y) {
        return z14 ? C3144z.m13102a(modifier, c3143y) : modifier;
    }

    /* renamed from: x0 */
    public static final void m82874x0(final String str, final String str2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-736906166);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-736906166, i15, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.location.SearchLocationInputPlaceholder (SearchLocation.kt:633)");
            }
            if (str.length() == 0) {
                TextStyle textStyleM228469O0 = C72522f.f292892a.m228469O0(interfaceC3048aMo12172C, C72522f.f292893b);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C2711a4.m10603b(str2, C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, "SearchLocationInputPlaceholder"), 0.0f, 0.0f, C18518c.f60317a.m48201L6(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 11, null), C35298b.f134843a.m105523c(interfaceC3048aMo12172C, 6), 0L, null, null, null, 0L, null, null, 0L, C33529t.INSTANCE.m99604b(), false, 1, 0, null, textStyleM228469O0, interfaceC3048a2, (i15 >> 3) & 14, 3120, 55288);
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fp2.f1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27796u1.m82877y0(str, str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x1 */
    public static final Modifier m82875x1(ConstraintLayoutScope constraintLayoutScope, C3662g c3662g, final C3662g c3662g2, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(99763407);
        if (C3049b.m12463J()) {
            C3049b.m12472S(99763407, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.location.searchLocationInputTextModifier (SearchLocation.kt:1235)");
        }
        boolean z14 = true;
        Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, C18518c.f60317a.m48217N6(interfaceC3048a, C18518c.f60318b), 0.0f, 11, null);
        interfaceC3048a.mo12271u(-2105678603);
        if ((((i14 & 896) ^ 384) <= 256 || !interfaceC3048a.mo12268t(c3662g2)) && (i14 & 384) != 256) {
            z14 = false;
        }
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: fp2.c1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C27796u1.m82878y1(c3662g2, (C3660f) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        Modifier modifierM15206a = C3519q2.m15206a(constraintLayoutScope.m15580o(modifierM7352o, c3662g, (Function1) objMo12199O), "SearchLocationInput");
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifierM15206a;
    }

    /* renamed from: y0 */
    public static final Unit m82877y0(String str, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m82874x0(str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y1 */
    public static final Unit m82878y1(C3662g c3662g, C3660f constrainAs) {
        Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
        InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
        InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), c3662g.getStart(), 0.0f, 0.0f, 6, null);
        C3660f.m15635e(constrainAs, c3662g, 0.0f, 2, null);
        constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15787c());
        return Unit.f159932a;
    }

    /* renamed from: z0 */
    public static final boolean m82880z0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1215767485);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1215767485, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.location.SearchLocationIsSmallScreenSize (SearchLocation.kt:845)");
        }
        boolean z14 = ((Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenWidthDp <= ((int) C18518c.f60317a.m48234Q(interfaceC3048a, C18518c.f60318b));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z14;
    }

    /* renamed from: z1 */
    public static final String m82881z1(Context context, boolean z14, String str) {
        return z14 ? C37921a.m113651c(context, C18376R.string.accessibility_typeahead_item_selected_multi_select).m113662l("list_item", str).m113657b().toString() : C37921a.m113651c(context, C18376R.string.accessibility_typeahead_item_selected_default).m113662l("list_item", str).m113657b().toString();
    }
}
