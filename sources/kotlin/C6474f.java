package kotlin;

import af3.C0808a;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.icu.text.Normalizer2;
import android.view.View;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2258n;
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
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.text.C2370c;
import androidx.compose.foundation.text.C2644v;
import androidx.compose.foundation.text.InterfaceC2642u;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2797q1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3091s;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.graphics.SolidColor;
import androidx.compose.p019ui.layout.C3297c0;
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
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import androidx.constraintlayout.compose.InterfaceC3691y;
import cf3.C8145a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18429g;
import com.expediagroup.egds.components.core.composables.C18430g0;
import com.expediagroup.egds.components.core.composables.C18449p0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18522g;
import com.expediagroup.egds.tokens.C18523h;
import com.expediagroup.egds.tokens.C18526k;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import db3.C21573d;
import db3.C21585p;
import db3.EGDSColorTheme;
import dd3.EnumC21643f;
import du3.C23268a;
import ef3.C24697a;
import ef3.C24702f;
import ef3.EGDSTeamTypeaheadCustomDefaultAttributes;
import ef3.EGDSTeamTypeaheadCustomList;
import ef3.EGDSTeamTypeaheadCustomListItem;
import ef3.EGDSTeamTypeaheadCustomNestedListItem;
import ef3.EmptyResultAttributes;
import ef3.InterfaceC24699c;
import gb3.C29275d;
import gb3.C29279h;
import io.ably.lib.transport.Defaults;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import jr3.C37921a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C72522f;
import kotlin.Deprecated;
import kotlin.FontWeight;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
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
import md3.AbstractC52077e;
import nd3.AbstractC54976y;
import nd3.EGDSToolBarAttributes;
import nd3.EGDSToolBarNavigationItem;
import nd3.EnumC54971t;
import nd3.EnumC54973v;
import nd3.EnumC54975x;
import ob3.C57259a;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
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
import p607t1.C71330i;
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
import xv3.C84143y0;
import xv3.InterfaceC84103o0;

/* compiled from: EGDSTeamTypeaheadCustom.kt */
@Metadata(m122959d1 = {"\u0000¾\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aý\u0001\u0010\u001e\u001a\u00020\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00060\t2\b\b\u0002\u0010\u0015\u001a\u00020\u00102\b\b\u0002\u0010\u0016\u001a\u00020\u00132\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00102\b\b\u0002\u0010\u001a\u001a\u00020\u00102\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00060\u001bH\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u009b\u0002\u0010#\u001a\u00020\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00060\t2\b\b\u0002\u0010\u0015\u001a\u00020\u00102\b\b\u0002\u0010\u0016\u001a\u00020\u00132\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00102\b\b\u0002\u0010\u001a\u001a\u00020\u00102\b\b\u0002\u0010 \u001a\u00020\u00102\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00060\u001b2\b\b\u0002\u0010!\u001a\u00020\u00102\b\b\u0002\u0010\"\u001a\u00020\u0010H\u0007¢\u0006\u0004\b#\u0010$\u001aý\u0001\u0010'\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010%\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00060\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00102\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t2\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010 \u001a\u00020\u00102\b\u0010&\u001a\u0004\u0018\u00010\u00132\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00060\u001b2\u0006\u0010\u001a\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u0010H\u0003¢\u0006\u0004\b'\u0010(\u001a©\u0001\u0010)\u001a\u00020\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0016\u001a\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t2\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0015\u001a\u00020\u00102\b\b\u0002\u0010\u001a\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u0010H\u0001¢\u0006\u0004\b)\u0010*\u001aq\u0010,\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00060\t2\u0006\u0010+\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00102\b\u0010&\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010 \u001a\u00020\u00102\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00060\u001b2\u0006\u0010!\u001a\u00020\u0010H\u0003¢\u0006\u0004\b,\u0010-\u001ai\u0010/\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00060\t2\u0006\u0010.\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00102\b\b\u0002\u0010 \u001a\u00020\u00102\b\u0010&\u001a\u0004\u0018\u00010\u00132\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00060\u001bH\u0003¢\u0006\u0004\b/\u00100\u001a\u001f\u00101\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010.\u001a\u00020\u0013H\u0001¢\u0006\u0004\b1\u00102\u001a/\u00105\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u00103\u001a\u00020\u00102\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u0013H\u0001¢\u0006\u0004\b5\u00106\u001a-\u00108\u001a\u00020\u00062\u0006\u00107\u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u00102\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0003¢\u0006\u0004\b8\u00109\u001a\u008f\u0001\u0010<\u001a\u00020\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t2\b\b\u0002\u0010\u0015\u001a\u00020\u00102\b\b\u0002\u0010\u0016\u001a\u00020\u00132\n\b\u0002\u0010;\u001a\u0004\u0018\u00010:2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u0010H\u0003¢\u0006\u0004\b<\u0010=\u001a)\u0010?\u001a\u00020\u00062\u0006\u0010>\u001a\u00020\u00102\b\u0010;\u001a\u0004\u0018\u00010:2\u0006\u0010!\u001a\u00020\u0010H\u0003¢\u0006\u0004\b?\u0010@\u001a\u000f\u0010A\u001a\u00020\u0010H\u0001¢\u0006\u0004\bA\u0010B\u001a1\u0010G\u001a\u00020\u0006*\u00020C2\u0006\u0010E\u001a\u00020D2\u0006\u0010\u0016\u001a\u00020\u00132\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0001¢\u0006\u0004\bG\u0010H\u001a\u0017\u0010I\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0010H\u0003¢\u0006\u0004\bI\u0010J\u001a\u0019\u0010K\u001a\u00020\u00062\b\u0010;\u001a\u0004\u0018\u00010:H\u0003¢\u0006\u0004\bK\u0010L\u001a\u0019\u0010M\u001a\u00020\u00062\b\u0010;\u001a\u0004\u0018\u00010:H\u0003¢\u0006\u0004\bM\u0010L\u001aW\u0010O\u001a\u00020\u00062\f\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t2\u0006\u0010!\u001a\u00020\u0010H\u0003¢\u0006\u0004\bO\u0010P\u001aY\u0010T\u001a\u00020\u00062\u0006\u0010Q\u001a\u00020\u00012\u0006\u0010S\u001a\u00020R2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010!\u001a\u00020\u00102\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\tH\u0003¢\u0006\u0004\bT\u0010U\u001a=\u0010X\u001a\u00020\u00062\u0006\u0010W\u001a\u00020V2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010!\u001a\u00020\u00102\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\tH\u0003¢\u0006\u0004\bX\u0010Y\u001a\u001b\u0010[\u001a\u00020\u0006*\u00020C2\u0006\u0010Z\u001a\u00020DH\u0003¢\u0006\u0004\b[\u0010\\\u001aC\u0010_\u001a\u00020\u0006*\u00020C2\u0006\u0010]\u001a\u00020D2\u0006\u0010^\u001a\u00020D2\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u0013H\u0003¢\u0006\u0004\b_\u0010`\u001a\u000f\u0010b\u001a\u00020aH\u0001¢\u0006\u0004\bb\u0010c\u001a#\u0010f\u001a\u00020\r*\u00020C2\u0006\u0010d\u001a\u00020D2\u0006\u0010e\u001a\u00020DH\u0001¢\u0006\u0004\bf\u0010g\u001a3\u0010i\u001a\u00020\r*\u00020C2\u0006\u0010h\u001a\u00020\u00102\u0006\u0010^\u001a\u00020D2\u0006\u0010Z\u001a\u00020D2\u0006\u0010]\u001a\u00020DH\u0003¢\u0006\u0004\bi\u0010j\u001a\u0017\u0010k\u001a\u00020a2\u0006\u0010!\u001a\u00020\u0010H\u0001¢\u0006\u0004\bk\u0010l\u001a'\u0010p\u001a\u00020\u00132\u0006\u0010n\u001a\u00020m2\u0006\u0010h\u001a\u00020\u00102\u0006\u0010o\u001a\u00020\u0013H\u0000¢\u0006\u0004\bp\u0010q\u001a\u0017\u0010s\u001a\u00020\u00062\u0006\u0010r\u001a\u00020\u0013H\u0001¢\u0006\u0004\bs\u0010t\u001a%\u0010w\u001a\u00020\u00132\u0006\u0010v\u001a\u00020u2\f\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0002¢\u0006\u0004\bw\u0010x\u001a#\u0010{\u001a\u00020\r*\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010z\u001a\u00020yH\u0000¢\u0006\u0004\b{\u0010|\u001aK\u0010\u0083\u0001\u001a\u00030\u0082\u00012\b\u0010&\u001a\u0004\u0018\u00010\u00132\u0006\u0010}\u001a\u00020\u00132\u0006\u0010\u007f\u001a\u00020~2\u0007\u0010\u0080\u0001\u001a\u00020~2\u0013\u0010\u0081\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00060\tH\u0002¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a'\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u00132\b\u0010&\u001a\u0004\u0018\u00010\u00132\u0007\u0010\u0085\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a(\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u00102\t\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u00132\u0007\u0010\u0089\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a\u0018\u0010\u008c\u0001\u001a\u00020\u0013*\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a8\u0010\u0090\u0001\u001a\u00030\u008f\u00012\u0007\u0010\u008e\u0001\u001a\u00020\u00132\u0006\u0010\u007f\u001a\u00020~2\t\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u00132\u0007\u0010\u0080\u0001\u001a\u00020~H\u0002¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0012\u0010\u0093\u0001\u001a\u00030\u0092\u0001H\u0001¢\u0006\u0005\b\u0093\u0001\u0010c¨\u0006\u0096\u0001²\u0006\u0010\u0010\u0095\u0001\u001a\u00030\u0094\u00018\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "Lef3/d;", "items", "Lef3/b;", "defaultAttributes", "Lkotlin/Function0;", "", "onDismissRequest", "onMyLocationClick", "Lkotlin/Function1;", "Lef3/c;", "onItemClick", "onDeleteItemClick", "Landroidx/compose/ui/Modifier;", "modifier", "defaultItems", "", "showTypeahead", "googleAttribution", "", "onInputChange", "showLoadingContent", "inputText", "Lef3/f;", "multiSelectAttributes", "focusInputWhenShown", "showSearchInputTextItem", "Lkotlin/Function2;", "", "onKeyboardDone", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;Lef3/b;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Ljava/util/List;ZZLkotlin/jvm/functions/Function1;ZLjava/lang/String;Lef3/f;ZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;III)V", "useCustomInputTextFeatures", "isAppShellLayoutSpacing", "isAppShellBottomSheet", "d", "(Ljava/util/List;Lef3/b;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Ljava/util/List;ZZLkotlin/jvm/functions/Function1;ZLjava/lang/String;Lef3/f;ZZZLkotlin/jvm/functions/Function2;ZZLandroidx/compose/runtime/a;III)V", "navContentDescription", "suggestionOnTop", "n", "(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lef3/b;ZLjava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZZLef3/f;ZLjava/lang/String;Lkotlin/jvm/functions/Function2;ZZLandroidx/compose/runtime/a;III)V", "o", "(Ljava/util/List;Lef3/b;Ljava/util/List;Ljava/lang/String;Lef3/f;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZZZZLandroidx/compose/runtime/a;III)V", "placeholder", "w", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;ZLjava/lang/String;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/runtime/a;II)V", "inputPlaceholder", "s", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;ZZLjava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "h", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "usesGoogleApi", "googleAttributeDescription", "r", "(Lef3/f;ZLjava/lang/String;Landroidx/compose/runtime/a;II)V", "myLocationText", "l", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lef3/i;", "emptyResultAttributes", "p", "(Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLjava/lang/String;Lef3/i;Lef3/f;ZZLandroidx/compose/runtime/a;II)V", "isInputEmpty", "g", "(ZLef3/i;ZLandroidx/compose/runtime/a;I)V", "Y", "(Landroidx/compose/runtime/a;I)Z", "Landroidx/constraintlayout/compose/ConstraintLayoutScope;", "Landroidx/constraintlayout/compose/g;", "inputCloseBtnRef", "onClearClick", "b", "(Landroidx/constraintlayout/compose/ConstraintLayoutScope;Landroidx/constraintlayout/compose/g;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "k", "(ZLandroidx/compose/runtime/a;I)V", "e", "(Lef3/i;Landroidx/compose/runtime/a;I)V", PhoneLaunchActivity.TAG, "listItems", "i", "(Ljava/util/List;Lef3/f;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/a;I)V", "dataItem", "Lef3/e;", "listItem", "j", "(Lef3/d;Lef3/e;Lef3/f;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lef3/g;", "nestedListItem", "m", "(Lef3/g;Lef3/f;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "inputDividerRef", Defaults.ABLY_VERSION_PARAM, "(Landroidx/constraintlayout/compose/ConstraintLayoutScope;Landroidx/constraintlayout/compose/g;Landroidx/compose/runtime/a;I)V", "bottomRef", "innerContentRef", "q", "(Landroidx/constraintlayout/compose/ConstraintLayoutScope;Landroidx/constraintlayout/compose/g;Landroidx/constraintlayout/compose/g;ZLef3/f;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Ll2/h;", "b0", "(Landroidx/compose/runtime/a;I)F", "inputTextRef", "clearInputRef", "X", "(Landroidx/constraintlayout/compose/ConstraintLayoutScope;Landroidx/constraintlayout/compose/g;Landroidx/constraintlayout/compose/g;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;", "multiSelect", "Q", "(Landroidx/constraintlayout/compose/ConstraintLayoutScope;ZLandroidx/constraintlayout/compose/g;Landroidx/constraintlayout/compose/g;Landroidx/constraintlayout/compose/g;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;", "c0", "(ZLandroidx/compose/runtime/a;I)F", "Landroid/content/Context;", "context", TextNodeElement.JSON_PROPERTY_TEXT, "Z", "(Landroid/content/Context;ZLjava/lang/String;)Ljava/lang/String;", "triggerLabel", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Landroid/content/res/Resources;", "resources", "R", "(Landroid/content/res/Resources;Ljava/util/List;)Ljava/lang/String;", "Landroidx/compose/ui/focus/y;", "focusRequester", "P", "(Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/focus/y;)Landroidx/compose/ui/Modifier;", "newTypedTextSubstringValue", "Lx1/e0;", "typedTextSpanStyle", "suggestionTextSpanStyle", "onCurrentSuggestionTextChanged", "Ld2/z0;", "V", "(Ljava/lang/String;Ljava/lang/String;Lx1/e0;Lx1/e0;Lkotlin/jvm/functions/Function1;)Ld2/z0;", "newTypedTextSubstring", "U", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "suggestion", "typed", "S", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Boolean;", "a0", "(Ljava/lang/String;)Ljava/lang/String;", "typedText", "Lx1/d;", "T", "(Ljava/lang/String;Lx1/e0;Ljava/lang/String;Lx1/e0;)Lx1/d;", "", "W", "Ld2/q0;", "textFieldValueState", "search-experience_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bf3.f */
/* loaded from: classes9.dex */
public final class C6474f {

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.f$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f33830d;

        /* renamed from: e */
        public final /* synthetic */ int f33831e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, int i14) {
            super(2);
            this.f33830d = str;
            this.f33831e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C6474f.m28162a(this.f33830d, interfaceC3048a, C53512x1.m167679a(this.f33831e | 1));
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: bf3.f$a0 */
    public static final class a0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSTeamTypeaheadCustomListItem f33832d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a0(EGDSTeamTypeaheadCustomListItem eGDSTeamTypeaheadCustomListItem) {
            super(2);
            this.f33832d = eGDSTeamTypeaheadCustomListItem;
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
                C3049b.m12472S(-1334047202, i14, -1, "com.expediagroup.egds.components.search_experience.composables.ListItems.<anonymous>.<anonymous> (EGDSTeamTypeaheadCustom.kt:1239)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7349l = C1998d1.m7349l(companion, c18518c.m48144E5(interfaceC3048a, i15), c18518c.m48120B5(interfaceC3048a, i15));
            AbstractC31158c abstractC31158cM48569q = C18522g.f60324a.m48569q(interfaceC3048a, C18522g.f60325b);
            EnumC59867a enumC59867a = EnumC59867a.f237976g;
            long jM73035f = C24697a.f88182a.m73035f(interfaceC3048a, 6);
            String deleteButtonDescription = this.f33832d.getDeleteButtonDescription();
            if (deleteButtonDescription == null) {
                deleteButtonDescription = "";
            }
            C18470y.m46502c(abstractC31158cM48569q, enumC59867a, jM73035f, modifierM7349l, deleteButtonDescription, interfaceC3048a, 56, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lx1/d;", "it", "Ld2/z0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx1/d;)Ld2/z0;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: bf3.f$a1 */
    public static final class a1 implements InterfaceC21142b1 {

        /* renamed from: b */
        public final /* synthetic */ boolean f33833b;

        /* renamed from: c */
        public final /* synthetic */ String f33834c;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<String> f33835d;

        /* renamed from: e */
        public final /* synthetic */ SpanStyle f33836e;

        /* renamed from: f */
        public final /* synthetic */ SpanStyle f33837f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<String> f33838g;

        /* compiled from: EGDSTeamTypeaheadCustom.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "it", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: bf3.f$a1$a */
        public static final class a extends Lambda implements Function1<String, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53449i1<String> f33839d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC53449i1<String> interfaceC53449i1) {
                super(1);
                this.f33839d = interfaceC53449i1;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                this.f33839d.setValue(it);
            }
        }

        public a1(boolean z14, String str, InterfaceC53449i1<String> interfaceC53449i1, SpanStyle spanStyle, SpanStyle spanStyle2, InterfaceC53449i1<String> interfaceC53449i12) {
            this.f33833b = z14;
            this.f33834c = str;
            this.f33835d = interfaceC53449i1;
            this.f33836e = spanStyle;
            this.f33837f = spanStyle2;
            this.f33838g = interfaceC53449i12;
        }

        @Override // p166d2.InterfaceC21142b1
        @NotNull
        /* renamed from: a */
        public final TransformedText mo28191a(@NotNull C81400d it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return this.f33833b ? C6474f.m28157V(this.f33834c, this.f33835d.getValue(), this.f33836e, this.f33837f, new a(this.f33838g)) : new TransformedText(new C81400d(this.f33835d.getValue(), null, null, 6, null), InterfaceC21154h0.INSTANCE.m62075a());
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: bf3.f$b */
    public static final class b extends Lambda implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final b f33840d = new b();

        public b() {
            super(1);
        }

        /* renamed from: a */
        public final void m28192a(@NotNull C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m28192a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.f$b0 */
    public static final class b0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSTeamTypeaheadCustomList f33841d;

        /* renamed from: e */
        public final /* synthetic */ EGDSTeamTypeaheadCustomListItem f33842e;

        /* renamed from: f */
        public final /* synthetic */ boolean f33843f;

        /* renamed from: g */
        public final /* synthetic */ Function1<InterfaceC24699c, Unit> f33844g;

        /* renamed from: h */
        public final /* synthetic */ Function1<InterfaceC24699c, Unit> f33845h;

        /* renamed from: i */
        public final /* synthetic */ int f33846i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b0(EGDSTeamTypeaheadCustomList eGDSTeamTypeaheadCustomList, EGDSTeamTypeaheadCustomListItem eGDSTeamTypeaheadCustomListItem, C24702f c24702f, boolean z14, Function1<? super InterfaceC24699c, Unit> function1, Function1<? super InterfaceC24699c, Unit> function12, int i14) {
            super(2);
            this.f33841d = eGDSTeamTypeaheadCustomList;
            this.f33842e = eGDSTeamTypeaheadCustomListItem;
            this.f33843f = z14;
            this.f33844g = function1;
            this.f33845h = function12;
            this.f33846i = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C6474f.m28174j(this.f33841d, this.f33842e, null, this.f33843f, this.f33844g, this.f33845h, interfaceC3048a, C53512x1.m167679a(this.f33846i | 1));
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld2/q0;", "newTextFieldValue", "", "invoke", "(Ld2/q0;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: bf3.f$b1 */
    public static final class b1 extends Lambda implements Function1<TextFieldValue, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<String> f33847d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53434f1 f33848e;

        /* renamed from: f */
        public final /* synthetic */ String f33849f;

        /* renamed from: g */
        public final /* synthetic */ Function1<String, Unit> f33850g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<TextFieldValue> f33851h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b1(InterfaceC53449i1<String> interfaceC53449i1, InterfaceC53434f1 interfaceC53434f1, String str, Function1<? super String, Unit> function1, InterfaceC53449i1<TextFieldValue> interfaceC53449i12) {
            super(1);
            this.f33847d = interfaceC53449i1;
            this.f33848e = interfaceC53434f1;
            this.f33849f = str;
            this.f33850g = function1;
            this.f33851h = interfaceC53449i12;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
            invoke2(textFieldValue);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull TextFieldValue newTextFieldValue) {
            Intrinsics.checkNotNullParameter(newTextFieldValue, "newTextFieldValue");
            C6474f.m28185u(this.f33851h, newTextFieldValue);
            this.f33847d.setValue(newTextFieldValue.m62133h());
            this.f33848e.setIntValue(newTextFieldValue.m62133h().length());
            if (Intrinsics.m123810e(this.f33849f, newTextFieldValue.m62133h())) {
                return;
            }
            this.f33850g.invoke(newTextFieldValue.m62133h());
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.f$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ConstraintLayoutScope f33852d;

        /* renamed from: e */
        public final /* synthetic */ C3662g f33853e;

        /* renamed from: f */
        public final /* synthetic */ String f33854f;

        /* renamed from: g */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f33855g;

        /* renamed from: h */
        public final /* synthetic */ int f33856h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ConstraintLayoutScope constraintLayoutScope, C3662g c3662g, String str, kotlin.jvm.functions.Function0<Unit> function0, int i14) {
            super(2);
            this.f33852d = constraintLayoutScope;
            this.f33853e = c3662g;
            this.f33854f = str;
            this.f33855g = function0;
            this.f33856h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C6474f.m28164b(this.f33852d, this.f33853e, this.f33854f, this.f33855g, interfaceC3048a, C53512x1.m167679a(this.f33856h | 1));
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.f$c0 */
    public static final class c0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f33857d;

        /* renamed from: e */
        public final /* synthetic */ int f33858e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c0(boolean z14, int i14) {
            super(2);
            this.f33857d = z14;
            this.f33858e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C6474f.m28175k(this.f33857d, interfaceC3048a, C53512x1.m167679a(this.f33858e | 1));
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lkotlin/Function0;", "", "innerTextField", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: bf3.f$c1, reason: from Kotlin metadata */
    public static final class Function0 extends Lambda implements Function3<Function2<? super InterfaceC3048a, ? super Integer, ? extends Unit>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f33859d;

        /* renamed from: e */
        public final /* synthetic */ String f33860e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Function0(String str, String str2) {
            super(3);
            this.f33859d = str;
            this.f33860e = str2;
        }

        /* renamed from: a */
        public final void m28193a(@NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> innerTextField, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(innerTextField, "innerTextField");
            if ((i14 & 14) == 0) {
                i14 |= interfaceC3048a.mo12203Q(innerTextField) ? 4 : 2;
            }
            if ((i14 & 91) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1047178044, i14, -1, "com.expediagroup.egds.components.search_experience.composables.TypeaheadInput.<anonymous>.<anonymous> (EGDSTeamTypeaheadCustom.kt:723)");
            }
            innerTextField.invoke(interfaceC3048a, Integer.valueOf(i14 & 14));
            C6474f.m28172h(this.f33859d, this.f33860e, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Function2<? super InterfaceC3048a, ? super Integer, ? extends Unit> function2, InterfaceC3048a interfaceC3048a, Integer num) {
            m28193a(function2, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: bf3.f$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f33861d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            super(2);
            this.f33861d = function2;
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
                C3049b.m12472S(1777402822, i14, -1, "com.expediagroup.egds.components.search_experience.composables.EGDSTeamTypeaheadCustom.<anonymous> (EGDSTeamTypeaheadCustom.kt:407)");
            }
            this.f33861d.invoke(interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: bf3.f$d0 */
    public static final class d0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f33862d;

        /* renamed from: e */
        public final /* synthetic */ String f33863e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d0(boolean z14, String str) {
            super(2);
            this.f33862d = z14;
            this.f33863e = str;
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
                C3049b.m12472S(1351353444, i14, -1, "com.expediagroup.egds.components.search_experience.composables.MyLocationItem.<anonymous> (EGDSTeamTypeaheadCustom.kt:833)");
            }
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7350m = C1998d1.m7350m(C2043r1.m7573h(companion, 0.0f, 1, null), C6474f.m28167c0(this.f33862d, interfaceC3048a, 0), 0.0f, 2, null);
            String str = this.f33863e;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7350m);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C24697a c24697a = C24697a.f88182a;
            C18470y.m46502c(abstractC31158cM48535D, enumC59867a, c24697a.m73037h(interfaceC3048a, 6), null, null, interfaceC3048a, 56, 24);
            C2049t1.m7612a(C2043r1.m7557A(companion, C18518c.f60317a.m48225O6(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
            C2711a4.m10603b(str, null, c24697a.m73038i(interfaceC3048a, 6), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C72522f.f292892a.m228471P0(interfaceC3048a, C72522f.f292893b), interfaceC3048a, 0, 0, 65530);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.search_experience.composables.EGDSTeamTypeaheadCustomKt$TypeaheadInput$2$1", m123675f = "EGDSTeamTypeaheadCustom.kt", m123676l = {767}, m123677m = "invokeSuspend")
    /* renamed from: bf3.f$d1 */
    public static final class d1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f33864d;

        /* renamed from: e */
        public final /* synthetic */ C3143y f33865e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC3514p2 f33866f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d1(C3143y c3143y, InterfaceC3514p2 interfaceC3514p2, Continuation<? super d1> continuation) {
            super(2, continuation);
            this.f33865e = c3143y;
            this.f33866f = interfaceC3514p2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new d1(this.f33865e, this.f33866f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f33864d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.f33865e.m13095g();
                this.f33864d = 1;
                if (C84143y0.m264760b(100L, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            InterfaceC3514p2 interfaceC3514p2 = this.f33866f;
            if (interfaceC3514p2 != null) {
                interfaceC3514p2.mo14994a();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: bf3.f$e */
    public static final class e extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final e f33867d = new e();

        public e() {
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

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.f$e0 */
    public static final class e0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f33868d;

        /* renamed from: e */
        public final /* synthetic */ boolean f33869e;

        /* renamed from: f */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f33870f;

        /* renamed from: g */
        public final /* synthetic */ int f33871g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e0(String str, boolean z14, kotlin.jvm.functions.Function0<Unit> function0, int i14) {
            super(2);
            this.f33868d = str;
            this.f33869e = z14;
            this.f33870f = function0;
            this.f33871g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C6474f.m28176l(this.f33868d, this.f33869e, this.f33870f, interfaceC3048a, C53512x1.m167679a(this.f33871g | 1));
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.f$e1 */
    public static final class e1 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f33872d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f33873e;

        /* renamed from: f */
        public final /* synthetic */ String f33874f;

        /* renamed from: g */
        public final /* synthetic */ boolean f33875g;

        /* renamed from: h */
        public final /* synthetic */ boolean f33876h;

        /* renamed from: i */
        public final /* synthetic */ String f33877i;

        /* renamed from: j */
        public final /* synthetic */ Function2<InterfaceC24699c, Integer, Unit> f33878j;

        /* renamed from: k */
        public final /* synthetic */ int f33879k;

        /* renamed from: l */
        public final /* synthetic */ int f33880l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e1(String str, Function1<? super String, Unit> function1, String str2, boolean z14, boolean z15, String str3, Function2<? super InterfaceC24699c, ? super Integer, Unit> function2, int i14, int i15) {
            super(2);
            this.f33872d = str;
            this.f33873e = function1;
            this.f33874f = str2;
            this.f33875g = z14;
            this.f33876h = z15;
            this.f33877i = str3;
            this.f33878j = function2;
            this.f33879k = i14;
            this.f33880l = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C6474f.m28183s(this.f33872d, this.f33873e, this.f33874f, this.f33875g, this.f33876h, this.f33877i, this.f33878j, interfaceC3048a, C53512x1.m167679a(this.f33879k | 1), this.f33880l);
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: bf3.f$f */
    public static final class f extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final f f33881d = new f();

        public f() {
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

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.f$f0 */
    public static final class f0 extends Lambda implements kotlin.jvm.functions.Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<InterfaceC24699c, Unit> f33882d;

        /* renamed from: e */
        public final /* synthetic */ EGDSTeamTypeaheadCustomNestedListItem f33883e;

        /* renamed from: f */
        public final /* synthetic */ View f33884f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f0(Function1<? super InterfaceC24699c, Unit> function1, EGDSTeamTypeaheadCustomNestedListItem eGDSTeamTypeaheadCustomNestedListItem, View view, C24702f c24702f) {
            super(0);
            this.f33882d = function1;
            this.f33883e = eGDSTeamTypeaheadCustomNestedListItem;
            this.f33884f = view;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f33882d.invoke(this.f33883e);
            View view = this.f33884f;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            view.announceForAccessibility(C6474f.m28161Z(context, false, this.f33883e.getText()));
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: bf3.f$f1 */
    public static final class f1 extends Lambda implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final f1 f33885d = new f1();

        public f1() {
            super(1);
        }

        /* renamed from: a */
        public final void m28194a(@NotNull C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m28194a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.f$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSTeamTypeaheadCustomList> f33886d;

        /* renamed from: e */
        public final /* synthetic */ EGDSTeamTypeaheadCustomDefaultAttributes f33887e;

        /* renamed from: f */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f33888f;

        /* renamed from: g */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f33889g;

        /* renamed from: h */
        public final /* synthetic */ Function1<InterfaceC24699c, Unit> f33890h;

        /* renamed from: i */
        public final /* synthetic */ Function1<InterfaceC24699c, Unit> f33891i;

        /* renamed from: j */
        public final /* synthetic */ Modifier f33892j;

        /* renamed from: k */
        public final /* synthetic */ List<EGDSTeamTypeaheadCustomList> f33893k;

        /* renamed from: l */
        public final /* synthetic */ boolean f33894l;

        /* renamed from: m */
        public final /* synthetic */ boolean f33895m;

        /* renamed from: n */
        public final /* synthetic */ Function1<String, Unit> f33896n;

        /* renamed from: o */
        public final /* synthetic */ boolean f33897o;

        /* renamed from: p */
        public final /* synthetic */ String f33898p;

        /* renamed from: q */
        public final /* synthetic */ boolean f33899q;

        /* renamed from: r */
        public final /* synthetic */ boolean f33900r;

        /* renamed from: s */
        public final /* synthetic */ boolean f33901s;

        /* renamed from: t */
        public final /* synthetic */ Function2<InterfaceC24699c, Integer, Unit> f33902t;

        /* renamed from: u */
        public final /* synthetic */ boolean f33903u;

        /* renamed from: v */
        public final /* synthetic */ boolean f33904v;

        /* renamed from: w */
        public final /* synthetic */ int f33905w;

        /* renamed from: x */
        public final /* synthetic */ int f33906x;

        /* renamed from: y */
        public final /* synthetic */ int f33907y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(List<EGDSTeamTypeaheadCustomList> list, EGDSTeamTypeaheadCustomDefaultAttributes eGDSTeamTypeaheadCustomDefaultAttributes, kotlin.jvm.functions.Function0<Unit> function0, kotlin.jvm.functions.Function0<Unit> function02, Function1<? super InterfaceC24699c, Unit> function1, Function1<? super InterfaceC24699c, Unit> function12, Modifier modifier, List<EGDSTeamTypeaheadCustomList> list2, boolean z14, boolean z15, Function1<? super String, Unit> function13, boolean z16, String str, C24702f c24702f, boolean z17, boolean z18, boolean z19, Function2<? super InterfaceC24699c, ? super Integer, Unit> function2, boolean z24, boolean z25, int i14, int i15, int i16) {
            super(2);
            this.f33886d = list;
            this.f33887e = eGDSTeamTypeaheadCustomDefaultAttributes;
            this.f33888f = function0;
            this.f33889g = function02;
            this.f33890h = function1;
            this.f33891i = function12;
            this.f33892j = modifier;
            this.f33893k = list2;
            this.f33894l = z14;
            this.f33895m = z15;
            this.f33896n = function13;
            this.f33897o = z16;
            this.f33898p = str;
            this.f33899q = z17;
            this.f33900r = z18;
            this.f33901s = z19;
            this.f33902t = function2;
            this.f33903u = z24;
            this.f33904v = z25;
            this.f33905w = i14;
            this.f33906x = i15;
            this.f33907y = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            C6474f.m28168d(this.f33886d, this.f33887e, this.f33888f, this.f33889g, this.f33890h, this.f33891i, this.f33892j, this.f33893k, this.f33894l, this.f33895m, this.f33896n, this.f33897o, this.f33898p, null, this.f33899q, this.f33900r, this.f33901s, this.f33902t, this.f33903u, this.f33904v, interfaceC3048a, C53512x1.m167679a(this.f33905w | 1), C53512x1.m167679a(this.f33906x), this.f33907y);
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: bf3.f$g0 */
    public static final class g0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f33908d;

        /* renamed from: e */
        public final /* synthetic */ EGDSTeamTypeaheadCustomNestedListItem f33909e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g0(boolean z14, EGDSTeamTypeaheadCustomNestedListItem eGDSTeamTypeaheadCustomNestedListItem) {
            super(2);
            this.f33908d = z14;
            this.f33909e = eGDSTeamTypeaheadCustomNestedListItem;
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
                C3049b.m12472S(1845386811, i14, -1, "com.expediagroup.egds.components.search_experience.composables.NestedListItems.<anonymous>.<anonymous> (EGDSTeamTypeaheadCustom.kt:1282)");
            }
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion.m12806i();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion2, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7350m = C1998d1.m7350m(modifierM7573h, C42759h.m134762p(c18518c.m48233P6(interfaceC3048a, i15) + C6474f.m28167c0(this.f33908d, interfaceC3048a, 0)), 0.0f, 2, null);
            EGDSTeamTypeaheadCustomNestedListItem eGDSTeamTypeaheadCustomNestedListItem = this.f33909e;
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7350m);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C24697a c24697a = C24697a.f88182a;
            C18470y.m46502c(abstractC31158cM48546O, enumC59867a, c24697a.m73039j(interfaceC3048a, 6), null, null, interfaceC3048a, 56, 24);
            C2049t1.m7612a(C2043r1.m7557A(companion2, c18518c.m48225O6(interfaceC3048a, i15)), interfaceC3048a, 0);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7421b(), companion.m12808k(), interfaceC3048a, 6);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, companion2);
            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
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
            String text = eGDSTeamTypeaheadCustomNestedListItem.getText();
            long jM73040k = c24697a.m73040k(interfaceC3048a, 6);
            long jM178521b = C57259a.m178521b(C18376R.dimen.typeahead__list_item__font_line_height, interfaceC3048a, 0);
            long jM178521b2 = C57259a.m178521b(C18376R.dimen.typeahead__list_item__font_size, interfaceC3048a, 0);
            C18523h c18523h = C18523h.f60326a;
            int i16 = C18523h.f60327b;
            C2711a4.m10603b(text, null, jM73040k, jM178521b2, null, new FontWeight(c18523h.m48590l(interfaceC3048a, i16)), C21573d.m63398a(), 0L, null, null, jM178521b, 0, false, 0, 0, null, null, interfaceC3048a, 0, 0, 129938);
            C2711a4.m10603b(eGDSTeamTypeaheadCustomNestedListItem.getSubtext(), null, c24697a.m73040k(interfaceC3048a, 6), C57259a.m178521b(C18376R.dimen.typeahead__list_item__font_size, interfaceC3048a, 0), null, new FontWeight(c18523h.m48590l(interfaceC3048a, i16)), C21573d.m63398a(), 0L, null, null, C57259a.m178521b(C18376R.dimen.typeahead__list_item__font_line_height, interfaceC3048a, 0), 0, false, 0, 0, null, null, interfaceC3048a, 0, 0, 129938);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.f$g1 */
    public static final class g1 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ConstraintLayoutScope f33910d;

        /* renamed from: e */
        public final /* synthetic */ C3662g f33911e;

        /* renamed from: f */
        public final /* synthetic */ int f33912f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g1(ConstraintLayoutScope constraintLayoutScope, C3662g c3662g, int i14) {
            super(2);
            this.f33910d = constraintLayoutScope;
            this.f33911e = c3662g;
            this.f33912f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C6474f.m28186v(this.f33910d, this.f33911e, interfaceC3048a, C53512x1.m167679a(this.f33912f | 1));
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.f$h */
    public static final class h extends Lambda implements Function1<String, Unit> {

        /* renamed from: d */
        public static final h f33913d = new h();

        public h() {
            super(1);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull String it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.f$h0 */
    public static final class h0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSTeamTypeaheadCustomNestedListItem f33914d;

        /* renamed from: e */
        public final /* synthetic */ boolean f33915e;

        /* renamed from: f */
        public final /* synthetic */ Function1<InterfaceC24699c, Unit> f33916f;

        /* renamed from: g */
        public final /* synthetic */ int f33917g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h0(EGDSTeamTypeaheadCustomNestedListItem eGDSTeamTypeaheadCustomNestedListItem, C24702f c24702f, boolean z14, Function1<? super InterfaceC24699c, Unit> function1, int i14) {
            super(2);
            this.f33914d = eGDSTeamTypeaheadCustomNestedListItem;
            this.f33915e = z14;
            this.f33916f = function1;
            this.f33917g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C6474f.m28177m(this.f33914d, null, this.f33915e, this.f33916f, interfaceC3048a, C53512x1.m167679a(this.f33917g | 1));
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: bf3.f$h1 */
    public static final class h1 extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final h1 f33918d = new h1();

        public h1() {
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
            C77035t.m241666u0(semantics, "TeamTypeaheadToolbarInput");
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.f$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSTeamTypeaheadCustomList> f33919d;

        /* renamed from: e */
        public final /* synthetic */ EGDSTeamTypeaheadCustomDefaultAttributes f33920e;

        /* renamed from: f */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f33921f;

        /* renamed from: g */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f33922g;

        /* renamed from: h */
        public final /* synthetic */ Function1<InterfaceC24699c, Unit> f33923h;

        /* renamed from: i */
        public final /* synthetic */ Function1<InterfaceC24699c, Unit> f33924i;

        /* renamed from: j */
        public final /* synthetic */ Modifier f33925j;

        /* renamed from: k */
        public final /* synthetic */ List<EGDSTeamTypeaheadCustomList> f33926k;

        /* renamed from: l */
        public final /* synthetic */ boolean f33927l;

        /* renamed from: m */
        public final /* synthetic */ boolean f33928m;

        /* renamed from: n */
        public final /* synthetic */ Function1<String, Unit> f33929n;

        /* renamed from: o */
        public final /* synthetic */ boolean f33930o;

        /* renamed from: p */
        public final /* synthetic */ String f33931p;

        /* renamed from: q */
        public final /* synthetic */ boolean f33932q;

        /* renamed from: r */
        public final /* synthetic */ boolean f33933r;

        /* renamed from: s */
        public final /* synthetic */ Function2<InterfaceC24699c, Integer, Unit> f33934s;

        /* renamed from: t */
        public final /* synthetic */ int f33935t;

        /* renamed from: u */
        public final /* synthetic */ int f33936u;

        /* renamed from: v */
        public final /* synthetic */ int f33937v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(List<EGDSTeamTypeaheadCustomList> list, EGDSTeamTypeaheadCustomDefaultAttributes eGDSTeamTypeaheadCustomDefaultAttributes, kotlin.jvm.functions.Function0<Unit> function0, kotlin.jvm.functions.Function0<Unit> function02, Function1<? super InterfaceC24699c, Unit> function1, Function1<? super InterfaceC24699c, Unit> function12, Modifier modifier, List<EGDSTeamTypeaheadCustomList> list2, boolean z14, boolean z15, Function1<? super String, Unit> function13, boolean z16, String str, C24702f c24702f, boolean z17, boolean z18, Function2<? super InterfaceC24699c, ? super Integer, Unit> function2, int i14, int i15, int i16) {
            super(2);
            this.f33919d = list;
            this.f33920e = eGDSTeamTypeaheadCustomDefaultAttributes;
            this.f33921f = function0;
            this.f33922g = function02;
            this.f33923h = function1;
            this.f33924i = function12;
            this.f33925j = modifier;
            this.f33926k = list2;
            this.f33927l = z14;
            this.f33928m = z15;
            this.f33929n = function13;
            this.f33930o = z16;
            this.f33931p = str;
            this.f33932q = z17;
            this.f33933r = z18;
            this.f33934s = function2;
            this.f33935t = i14;
            this.f33936u = i15;
            this.f33937v = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C6474f.m28166c(this.f33919d, this.f33920e, this.f33921f, this.f33922g, this.f33923h, this.f33924i, this.f33925j, this.f33926k, this.f33927l, this.f33928m, this.f33929n, this.f33930o, this.f33931p, null, this.f33932q, this.f33933r, this.f33934s, interfaceC3048a, C53512x1.m167679a(this.f33935t | 1), C53512x1.m167679a(this.f33936u), this.f33937v);
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.f$i0 */
    public static final class i0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f33938d;

        /* renamed from: e */
        public final /* synthetic */ String f33939e;

        /* renamed from: f */
        public final /* synthetic */ String f33940f;

        /* renamed from: g */
        public final /* synthetic */ Function1<String, Unit> f33941g;

        /* renamed from: h */
        public final /* synthetic */ EGDSTeamTypeaheadCustomDefaultAttributes f33942h;

        /* renamed from: i */
        public final /* synthetic */ boolean f33943i;

        /* renamed from: j */
        public final /* synthetic */ List<EGDSTeamTypeaheadCustomList> f33944j;

        /* renamed from: k */
        public final /* synthetic */ List<EGDSTeamTypeaheadCustomList> f33945k;

        /* renamed from: l */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f33946l;

        /* renamed from: m */
        public final /* synthetic */ Function1<InterfaceC24699c, Unit> f33947m;

        /* renamed from: n */
        public final /* synthetic */ Function1<InterfaceC24699c, Unit> f33948n;

        /* renamed from: o */
        public final /* synthetic */ boolean f33949o;

        /* renamed from: p */
        public final /* synthetic */ boolean f33950p;

        /* renamed from: q */
        public final /* synthetic */ boolean f33951q;

        /* renamed from: r */
        public final /* synthetic */ String f33952r;

        /* renamed from: s */
        public final /* synthetic */ Function2<InterfaceC24699c, Integer, Unit> f33953s;

        /* renamed from: t */
        public final /* synthetic */ boolean f33954t;

        /* renamed from: u */
        public final /* synthetic */ boolean f33955u;

        /* renamed from: v */
        public final /* synthetic */ int f33956v;

        /* renamed from: w */
        public final /* synthetic */ int f33957w;

        /* renamed from: x */
        public final /* synthetic */ int f33958x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i0(kotlin.jvm.functions.Function0<Unit> function0, String str, String str2, Function1<? super String, Unit> function1, EGDSTeamTypeaheadCustomDefaultAttributes eGDSTeamTypeaheadCustomDefaultAttributes, boolean z14, List<EGDSTeamTypeaheadCustomList> list, List<EGDSTeamTypeaheadCustomList> list2, kotlin.jvm.functions.Function0<Unit> function02, Function1<? super InterfaceC24699c, Unit> function12, Function1<? super InterfaceC24699c, Unit> function13, boolean z15, boolean z16, C24702f c24702f, boolean z17, String str3, Function2<? super InterfaceC24699c, ? super Integer, Unit> function2, boolean z18, boolean z19, int i14, int i15, int i16) {
            super(2);
            this.f33938d = function0;
            this.f33939e = str;
            this.f33940f = str2;
            this.f33941g = function1;
            this.f33942h = eGDSTeamTypeaheadCustomDefaultAttributes;
            this.f33943i = z14;
            this.f33944j = list;
            this.f33945k = list2;
            this.f33946l = function02;
            this.f33947m = function12;
            this.f33948n = function13;
            this.f33949o = z15;
            this.f33950p = z16;
            this.f33951q = z17;
            this.f33952r = str3;
            this.f33953s = function2;
            this.f33954t = z18;
            this.f33955u = z19;
            this.f33956v = i14;
            this.f33957w = i15;
            this.f33958x = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C6474f.m28178n(this.f33938d, this.f33939e, this.f33940f, this.f33941g, this.f33942h, this.f33943i, this.f33944j, this.f33945k, this.f33946l, this.f33947m, this.f33948n, this.f33949o, this.f33950p, null, this.f33951q, this.f33952r, this.f33953s, this.f33954t, this.f33955u, interfaceC3048a, C53512x1.m167679a(this.f33956v | 1), C53512x1.m167679a(this.f33957w), this.f33958x);
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.f$i1 */
    public static final class i1 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f33959d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f33960e;

        /* renamed from: f */
        public final /* synthetic */ String f33961f;

        /* renamed from: g */
        public final /* synthetic */ boolean f33962g;

        /* renamed from: h */
        public final /* synthetic */ String f33963h;

        /* renamed from: i */
        public final /* synthetic */ boolean f33964i;

        /* renamed from: j */
        public final /* synthetic */ Function2<InterfaceC24699c, Integer, Unit> f33965j;

        /* renamed from: k */
        public final /* synthetic */ boolean f33966k;

        /* renamed from: l */
        public final /* synthetic */ int f33967l;

        /* renamed from: m */
        public final /* synthetic */ int f33968m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i1(String str, Function1<? super String, Unit> function1, String str2, boolean z14, String str3, boolean z15, Function2<? super InterfaceC24699c, ? super Integer, Unit> function2, boolean z16, int i14, int i15) {
            super(2);
            this.f33959d = str;
            this.f33960e = function1;
            this.f33961f = str2;
            this.f33962g = z14;
            this.f33963h = str3;
            this.f33964i = z15;
            this.f33965j = function2;
            this.f33966k = z16;
            this.f33967l = i14;
            this.f33968m = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C6474f.m28187w(this.f33959d, this.f33960e, this.f33961f, this.f33962g, this.f33963h, this.f33964i, this.f33965j, this.f33966k, interfaceC3048a, C53512x1.m167679a(this.f33967l | 1), this.f33968m);
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.f$j */
    public static final class j extends Lambda implements Function1<String, Unit> {

        /* renamed from: d */
        public static final j f33969d = new j();

        public j() {
            super(1);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull String it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.f$j0 */
    public static final class j0 extends Lambda implements Function1<InterfaceC24699c, Unit> {

        /* renamed from: d */
        public static final j0 f33970d = new j0();

        public j0() {
            super(1);
        }

        /* renamed from: a */
        public final void m28195a(@NotNull InterfaceC24699c it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC24699c interfaceC24699c) {
            m28195a(interfaceC24699c);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: bf3.f$j1 */
    public static final class j1 extends Lambda implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f33971d;

        /* renamed from: e */
        public final /* synthetic */ C3662g f33972e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j1(C3662g c3662g, C3662g c3662g2) {
            super(1);
            this.f33971d = c3662g;
            this.f33972e = c3662g2;
        }

        /* renamed from: a */
        public final void m28196a(@NotNull C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f33971d.getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f33972e.getTop(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m28196a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.search_experience.composables.EGDSTeamTypeaheadCustomKt$EGDSTeamTypeaheadCustom$6$1", m123675f = "EGDSTeamTypeaheadCustom.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: bf3.f$k */
    public static final class k extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f33973d;

        /* renamed from: e */
        public final /* synthetic */ boolean f33974e;

        /* renamed from: f */
        public final /* synthetic */ C8145a f33975f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(boolean z14, C8145a c8145a, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f33974e = z14;
            this.f33975f = c8145a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new k(this.f33974e, this.f33975f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f33973d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f33974e) {
                this.f33975f.m33442h();
            } else {
                this.f33975f.m33440f();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((k) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.f$k0 */
    public static final class k0 extends Lambda implements Function1<InterfaceC24699c, Unit> {

        /* renamed from: d */
        public static final k0 f33976d = new k0();

        public k0() {
            super(1);
        }

        /* renamed from: a */
        public final void m28197a(@NotNull InterfaceC24699c it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC24699c interfaceC24699c) {
            m28197a(interfaceC24699c);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: bf3.f$k1 */
    public static final class k1 extends Lambda implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f33977d;

        /* renamed from: e */
        public final /* synthetic */ C3662g f33978e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k1(C3662g c3662g, C3662g c3662g2) {
            super(1);
            this.f33977d = c3662g;
            this.f33978e = c3662g2;
        }

        /* renamed from: a */
        public final void m28198a(@NotNull C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f33977d.getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f33978e.getTop(), 0.0f, 0.0f, 6, null);
            constrainAs.m15652s(InterfaceC3691y.INSTANCE.m15787c());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m28198a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: bf3.f$l */
    public static final class l extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final l f33979d = new l();

        public l() {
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

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/lazy/x;", "", "invoke", "(Landroidx/compose/foundation/lazy/x;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: bf3.f$l0 */
    public static final class l0 extends Lambda implements Function1<InterfaceC2252x, Unit> {

        /* renamed from: d */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f33980d;

        /* renamed from: e */
        public final /* synthetic */ EGDSTeamTypeaheadCustomDefaultAttributes f33981e;

        /* renamed from: f */
        public final /* synthetic */ List<EGDSTeamTypeaheadCustomList> f33982f;

        /* renamed from: g */
        public final /* synthetic */ List<EGDSTeamTypeaheadCustomList> f33983g;

        /* renamed from: h */
        public final /* synthetic */ Function1<InterfaceC24699c, Unit> f33984h;

        /* renamed from: i */
        public final /* synthetic */ Function1<InterfaceC24699c, Unit> f33985i;

        /* renamed from: j */
        public final /* synthetic */ boolean f33986j;

        /* renamed from: k */
        public final /* synthetic */ String f33987k;

        /* renamed from: l */
        public final /* synthetic */ boolean f33988l;

        /* renamed from: m */
        public final /* synthetic */ boolean f33989m;

        /* compiled from: EGDSTeamTypeaheadCustom.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/lazy/c;", "", "invoke", "(Landroidx/compose/foundation/lazy/c;Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: bf3.f$l0$a */
        public static final class a extends Lambda implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f33990d;

            /* renamed from: e */
            public final /* synthetic */ EGDSTeamTypeaheadCustomDefaultAttributes f33991e;

            /* renamed from: f */
            public final /* synthetic */ List<EGDSTeamTypeaheadCustomList> f33992f;

            /* renamed from: g */
            public final /* synthetic */ List<EGDSTeamTypeaheadCustomList> f33993g;

            /* renamed from: h */
            public final /* synthetic */ Function1<InterfaceC24699c, Unit> f33994h;

            /* renamed from: i */
            public final /* synthetic */ Function1<InterfaceC24699c, Unit> f33995i;

            /* renamed from: j */
            public final /* synthetic */ boolean f33996j;

            /* renamed from: k */
            public final /* synthetic */ String f33997k;

            /* renamed from: l */
            public final /* synthetic */ boolean f33998l;

            /* renamed from: m */
            public final /* synthetic */ boolean f33999m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(kotlin.jvm.functions.Function0<Unit> function0, C24702f c24702f, EGDSTeamTypeaheadCustomDefaultAttributes eGDSTeamTypeaheadCustomDefaultAttributes, List<EGDSTeamTypeaheadCustomList> list, List<EGDSTeamTypeaheadCustomList> list2, Function1<? super InterfaceC24699c, Unit> function1, Function1<? super InterfaceC24699c, Unit> function12, boolean z14, String str, boolean z15, boolean z16) {
                super(3);
                this.f33990d = function0;
                this.f33991e = eGDSTeamTypeaheadCustomDefaultAttributes;
                this.f33992f = list;
                this.f33993g = list2;
                this.f33994h = function1;
                this.f33995i = function12;
                this.f33996j = z14;
                this.f33997k = str;
                this.f33998l = z15;
                this.f33999m = z16;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC2082c, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(@NotNull InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(item, "$this$item");
                if ((i14 & 81) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1011266591, i14, -1, "com.expediagroup.egds.components.search_experience.composables.Typeahead.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EGDSTeamTypeaheadCustom.kt:596)");
                }
                kotlin.jvm.functions.Function0<Unit> function0 = this.f33990d;
                interfaceC3048a.mo12271u(1151627423);
                if (function0 != null) {
                    EGDSTeamTypeaheadCustomDefaultAttributes eGDSTeamTypeaheadCustomDefaultAttributes = this.f33991e;
                    C6474f.m28176l(eGDSTeamTypeaheadCustomDefaultAttributes.getMyLocationLabel(), this.f33999m, function0, interfaceC3048a, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(1151632955);
                interfaceC3048a.mo12262r();
                C6474f.m28180p(this.f33992f, this.f33993g, this.f33994h, this.f33995i, this.f33996j, this.f33997k, this.f33991e.getEmptyResultAttributes(), null, this.f33998l, this.f33999m, interfaceC3048a, 16777288, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public l0(kotlin.jvm.functions.Function0<Unit> function0, C24702f c24702f, EGDSTeamTypeaheadCustomDefaultAttributes eGDSTeamTypeaheadCustomDefaultAttributes, List<EGDSTeamTypeaheadCustomList> list, List<EGDSTeamTypeaheadCustomList> list2, Function1<? super InterfaceC24699c, Unit> function1, Function1<? super InterfaceC24699c, Unit> function12, boolean z14, String str, boolean z15, boolean z16) {
            super(1);
            this.f33980d = function0;
            this.f33981e = eGDSTeamTypeaheadCustomDefaultAttributes;
            this.f33982f = list;
            this.f33983g = list2;
            this.f33984h = function1;
            this.f33985i = function12;
            this.f33986j = z14;
            this.f33987k = str;
            this.f33988l = z15;
            this.f33989m = z16;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2252x interfaceC2252x) {
            invoke2(interfaceC2252x);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC2252x LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(1011266591, true, new a(this.f33980d, null, this.f33981e, this.f33982f, this.f33983g, this.f33984h, this.f33985i, this.f33986j, this.f33987k, this.f33988l, this.f33989m)), 3, null);
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0005¨\u0006\u0007"}, m122960d2 = {"bf3/f$l1", "Ld2/h0;", "", "offset", "b", "(I)I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "search-experience_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.f$l1 */
    public static final class l1 implements InterfaceC21154h0 {

        /* renamed from: b */
        public final /* synthetic */ String f34000b;

        public l1(String str) {
            this.f34000b = str;
        }

        @Override // p166d2.InterfaceC21154h0
        /* renamed from: a */
        public int mo9797a(int offset) {
            return offset > this.f34000b.length() ? this.f34000b.length() : offset;
        }

        @Override // p166d2.InterfaceC21154h0
        /* renamed from: b */
        public int mo9798b(int offset) {
            return offset > this.f34000b.length() ? this.f34000b.length() : offset;
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.f$m */
    public static final class m extends Lambda implements kotlin.jvm.functions.Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C8145a f34001d;

        /* renamed from: e */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f34002e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(C8145a c8145a, kotlin.jvm.functions.Function0<Unit> function0) {
            super(0);
            this.f34001d = c8145a;
            this.f34002e = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (this.f34001d.m33438d()) {
                return;
            }
            this.f34002e.invoke();
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.f$m0 */
    public static final class m0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSTeamTypeaheadCustomList> f34003d;

        /* renamed from: e */
        public final /* synthetic */ EGDSTeamTypeaheadCustomDefaultAttributes f34004e;

        /* renamed from: f */
        public final /* synthetic */ List<EGDSTeamTypeaheadCustomList> f34005f;

        /* renamed from: g */
        public final /* synthetic */ String f34006g;

        /* renamed from: h */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f34007h;

        /* renamed from: i */
        public final /* synthetic */ Function1<InterfaceC24699c, Unit> f34008i;

        /* renamed from: j */
        public final /* synthetic */ Function1<InterfaceC24699c, Unit> f34009j;

        /* renamed from: k */
        public final /* synthetic */ boolean f34010k;

        /* renamed from: l */
        public final /* synthetic */ boolean f34011l;

        /* renamed from: m */
        public final /* synthetic */ boolean f34012m;

        /* renamed from: n */
        public final /* synthetic */ boolean f34013n;

        /* renamed from: o */
        public final /* synthetic */ int f34014o;

        /* renamed from: p */
        public final /* synthetic */ int f34015p;

        /* renamed from: q */
        public final /* synthetic */ int f34016q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public m0(List<EGDSTeamTypeaheadCustomList> list, EGDSTeamTypeaheadCustomDefaultAttributes eGDSTeamTypeaheadCustomDefaultAttributes, List<EGDSTeamTypeaheadCustomList> list2, String str, C24702f c24702f, kotlin.jvm.functions.Function0<Unit> function0, Function1<? super InterfaceC24699c, Unit> function1, Function1<? super InterfaceC24699c, Unit> function12, boolean z14, boolean z15, boolean z16, boolean z17, int i14, int i15, int i16) {
            super(2);
            this.f34003d = list;
            this.f34004e = eGDSTeamTypeaheadCustomDefaultAttributes;
            this.f34005f = list2;
            this.f34006g = str;
            this.f34007h = function0;
            this.f34008i = function1;
            this.f34009j = function12;
            this.f34010k = z14;
            this.f34011l = z15;
            this.f34012m = z16;
            this.f34013n = z17;
            this.f34014o = i14;
            this.f34015p = i15;
            this.f34016q = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C6474f.m28179o(this.f34003d, this.f34004e, this.f34005f, this.f34006g, null, this.f34007h, this.f34008i, this.f34009j, this.f34010k, this.f34011l, this.f34012m, this.f34013n, interfaceC3048a, C53512x1.m167679a(this.f34014o | 1), C53512x1.m167679a(this.f34015p), this.f34016q);
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: bf3.f$m1 */
    public static final class m1 extends Lambda implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f34017d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m1(C3662g c3662g) {
            super(1);
            this.f34017d = c3662g;
        }

        /* renamed from: a */
        public final void m28199a(@NotNull C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), this.f34017d.getStart(), 0.0f, 0.0f, 6, null);
            C3660f.m15635e(constrainAs, this.f34017d, 0.0f, 2, null);
            constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15787c());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m28199a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.f$n */
    public static final class n extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSTeamTypeaheadCustomList> f34018d;

        /* renamed from: e */
        public final /* synthetic */ EGDSTeamTypeaheadCustomDefaultAttributes f34019e;

        /* renamed from: f */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f34020f;

        /* renamed from: g */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f34021g;

        /* renamed from: h */
        public final /* synthetic */ Function1<InterfaceC24699c, Unit> f34022h;

        /* renamed from: i */
        public final /* synthetic */ Function1<InterfaceC24699c, Unit> f34023i;

        /* renamed from: j */
        public final /* synthetic */ Modifier f34024j;

        /* renamed from: k */
        public final /* synthetic */ List<EGDSTeamTypeaheadCustomList> f34025k;

        /* renamed from: l */
        public final /* synthetic */ boolean f34026l;

        /* renamed from: m */
        public final /* synthetic */ boolean f34027m;

        /* renamed from: n */
        public final /* synthetic */ Function1<String, Unit> f34028n;

        /* renamed from: o */
        public final /* synthetic */ boolean f34029o;

        /* renamed from: p */
        public final /* synthetic */ String f34030p;

        /* renamed from: q */
        public final /* synthetic */ boolean f34031q;

        /* renamed from: r */
        public final /* synthetic */ boolean f34032r;

        /* renamed from: s */
        public final /* synthetic */ boolean f34033s;

        /* renamed from: t */
        public final /* synthetic */ Function2<InterfaceC24699c, Integer, Unit> f34034t;

        /* renamed from: u */
        public final /* synthetic */ boolean f34035u;

        /* renamed from: v */
        public final /* synthetic */ boolean f34036v;

        /* renamed from: w */
        public final /* synthetic */ int f34037w;

        /* renamed from: x */
        public final /* synthetic */ int f34038x;

        /* renamed from: y */
        public final /* synthetic */ int f34039y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public n(List<EGDSTeamTypeaheadCustomList> list, EGDSTeamTypeaheadCustomDefaultAttributes eGDSTeamTypeaheadCustomDefaultAttributes, kotlin.jvm.functions.Function0<Unit> function0, kotlin.jvm.functions.Function0<Unit> function02, Function1<? super InterfaceC24699c, Unit> function1, Function1<? super InterfaceC24699c, Unit> function12, Modifier modifier, List<EGDSTeamTypeaheadCustomList> list2, boolean z14, boolean z15, Function1<? super String, Unit> function13, boolean z16, String str, C24702f c24702f, boolean z17, boolean z18, boolean z19, Function2<? super InterfaceC24699c, ? super Integer, Unit> function2, boolean z24, boolean z25, int i14, int i15, int i16) {
            super(2);
            this.f34018d = list;
            this.f34019e = eGDSTeamTypeaheadCustomDefaultAttributes;
            this.f34020f = function0;
            this.f34021g = function02;
            this.f34022h = function1;
            this.f34023i = function12;
            this.f34024j = modifier;
            this.f34025k = list2;
            this.f34026l = z14;
            this.f34027m = z15;
            this.f34028n = function13;
            this.f34029o = z16;
            this.f34030p = str;
            this.f34031q = z17;
            this.f34032r = z18;
            this.f34033s = z19;
            this.f34034t = function2;
            this.f34035u = z24;
            this.f34036v = z25;
            this.f34037w = i14;
            this.f34038x = i15;
            this.f34039y = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            C6474f.m28168d(this.f34018d, this.f34019e, this.f34020f, this.f34021g, this.f34022h, this.f34023i, this.f34024j, this.f34025k, this.f34026l, this.f34027m, this.f34028n, this.f34029o, this.f34030p, null, this.f34031q, this.f34032r, this.f34033s, this.f34034t, this.f34035u, this.f34036v, interfaceC3048a, C53512x1.m167679a(this.f34037w | 1), C53512x1.m167679a(this.f34038x), this.f34039y);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: bf3.f$n0 */
    public static final class n0 extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f34040d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n0(C3673l0 c3673l0) {
            super(1);
            this.f34040d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f34040d);
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: bf3.f$o */
    public static final class o extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSTeamTypeaheadCustomDefaultAttributes f34041d;

        /* renamed from: e */
        public final /* synthetic */ String f34042e;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f34043f;

        /* renamed from: g */
        public final /* synthetic */ boolean f34044g;

        /* renamed from: h */
        public final /* synthetic */ String f34045h;

        /* renamed from: i */
        public final /* synthetic */ boolean f34046i;

        /* renamed from: j */
        public final /* synthetic */ Function2<InterfaceC24699c, Integer, Unit> f34047j;

        /* renamed from: k */
        public final /* synthetic */ boolean f34048k;

        /* renamed from: l */
        public final /* synthetic */ List<EGDSTeamTypeaheadCustomList> f34049l;

        /* renamed from: m */
        public final /* synthetic */ List<EGDSTeamTypeaheadCustomList> f34050m;

        /* renamed from: n */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f34051n;

        /* renamed from: o */
        public final /* synthetic */ Function1<InterfaceC24699c, Unit> f34052o;

        /* renamed from: p */
        public final /* synthetic */ boolean f34053p;

        /* renamed from: q */
        public final /* synthetic */ boolean f34054q;

        /* renamed from: r */
        public final /* synthetic */ boolean f34055r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public o(EGDSTeamTypeaheadCustomDefaultAttributes eGDSTeamTypeaheadCustomDefaultAttributes, String str, Function1<? super String, Unit> function1, boolean z14, String str2, boolean z15, Function2<? super InterfaceC24699c, ? super Integer, Unit> function2, boolean z16, List<EGDSTeamTypeaheadCustomList> list, List<EGDSTeamTypeaheadCustomList> list2, C24702f c24702f, kotlin.jvm.functions.Function0<Unit> function0, Function1<? super InterfaceC24699c, Unit> function12, boolean z17, boolean z18, boolean z19) {
            super(2);
            this.f34041d = eGDSTeamTypeaheadCustomDefaultAttributes;
            this.f34042e = str;
            this.f34043f = function1;
            this.f34044g = z14;
            this.f34045h = str2;
            this.f34046i = z15;
            this.f34047j = function2;
            this.f34048k = z16;
            this.f34049l = list;
            this.f34050m = list2;
            this.f34051n = function0;
            this.f34052o = function12;
            this.f34053p = z17;
            this.f34054q = z18;
            this.f34055r = z19;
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
                C3049b.m12472S(1718378567, i14, -1, "com.expediagroup.egds.components.search_experience.composables.EGDSTeamTypeaheadCustom.<anonymous> (EGDSTeamTypeaheadCustom.kt:420)");
            }
            Modifier modifierM7569d = C2043r1.m7569d(Modifier.INSTANCE, 0.0f, 1, null);
            EGDSTeamTypeaheadCustomDefaultAttributes eGDSTeamTypeaheadCustomDefaultAttributes = this.f34041d;
            String str = this.f34042e;
            Function1<String, Unit> function1 = this.f34043f;
            boolean z14 = this.f34044g;
            String str2 = this.f34045h;
            boolean z15 = this.f34046i;
            Function2<InterfaceC24699c, Integer, Unit> function2 = this.f34047j;
            boolean z16 = this.f34048k;
            List<EGDSTeamTypeaheadCustomList> list = this.f34049l;
            List<EGDSTeamTypeaheadCustomList> list2 = this.f34050m;
            kotlin.jvm.functions.Function0<Unit> function0 = this.f34051n;
            Function1<InterfaceC24699c, Unit> function12 = this.f34052o;
            boolean z17 = this.f34053p;
            boolean z18 = this.f34054q;
            boolean z19 = this.f34055r;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7569d);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C6474f.m28187w(str, function1, eGDSTeamTypeaheadCustomDefaultAttributes.getInputPlaceholder(), z14, str2, z15, function2, z16, interfaceC3048a, 0, 0);
            C6474f.m28179o(list, eGDSTeamTypeaheadCustomDefaultAttributes, list2, str, null, function0, function12, null, z17, z18, z19, z16, interfaceC3048a, 33288, 0, 128);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: bf3.f$o0 */
    public static final class o0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f34056d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f34057e;

        /* renamed from: f */
        public final /* synthetic */ kotlin.jvm.functions.Function0 f34058f;

        /* renamed from: g */
        public final /* synthetic */ boolean f34059g;

        /* renamed from: h */
        public final /* synthetic */ EGDSTeamTypeaheadCustomDefaultAttributes f34060h;

        /* renamed from: i */
        public final /* synthetic */ boolean f34061i;

        /* renamed from: j */
        public final /* synthetic */ int f34062j;

        /* renamed from: k */
        public final /* synthetic */ kotlin.jvm.functions.Function0 f34063k;

        /* renamed from: l */
        public final /* synthetic */ List f34064l;

        /* renamed from: m */
        public final /* synthetic */ List f34065m;

        /* renamed from: n */
        public final /* synthetic */ Function1 f34066n;

        /* renamed from: o */
        public final /* synthetic */ Function1 f34067o;

        /* renamed from: p */
        public final /* synthetic */ boolean f34068p;

        /* renamed from: q */
        public final /* synthetic */ String f34069q;

        /* renamed from: r */
        public final /* synthetic */ boolean f34070r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o0(ConstraintLayoutScope constraintLayoutScope, int i14, kotlin.jvm.functions.Function0 function0, boolean z14, C24702f c24702f, EGDSTeamTypeaheadCustomDefaultAttributes eGDSTeamTypeaheadCustomDefaultAttributes, boolean z15, int i15, kotlin.jvm.functions.Function0 function02, List list, List list2, Function1 function1, Function1 function12, boolean z16, String str, boolean z17) {
            super(2);
            this.f34057e = constraintLayoutScope;
            this.f34058f = function0;
            this.f34059g = z14;
            this.f34060h = eGDSTeamTypeaheadCustomDefaultAttributes;
            this.f34061i = z15;
            this.f34062j = i15;
            this.f34063k = function02;
            this.f34064l = list;
            this.f34065m = list2;
            this.f34066n = function1;
            this.f34067o = function12;
            this.f34068p = z16;
            this.f34069q = str;
            this.f34070r = z17;
            this.f34056d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            float fM48461s5;
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f34057e.getHelpersHashCode();
            this.f34057e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f34057e;
            interfaceC3048a.mo12271u(-1146398387);
            if (this.f34059g) {
                interfaceC3048a.mo12271u(-1146393211);
                float fM2632a = C0808a.m2632a(interfaceC3048a, 0);
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                C42759h c42759hM134760k = C42759h.m134760k(C42759h.m134762p(fM2632a - c18518c.m48343e(interfaceC3048a, i15)));
                if (C42759h.m134761m(c42759hM134760k.m134769v(), C42759h.m134762p(0)) <= 0) {
                    c42759hM134760k = null;
                }
                fM48461s5 = c42759hM134760k == null ? c18518c.m48461s5(interfaceC3048a, i15) : c42759hM134760k.m134769v();
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-868257976);
                fM48461s5 = C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            }
            float f14 = fM48461s5;
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            C3662g c3662gM15585c = c3648aM15582q.m15585c();
            int i16 = ConstraintLayoutScope.f20191i;
            C6474f.m28186v(constraintLayoutScope, c3662gM15583a, interfaceC3048a, i16 | 8);
            C2080b.m7739a(C6474f.m28152Q(constraintLayoutScope, false, c3662gM15584b, c3662gM15583a, c3662gM15585c, interfaceC3048a, i16 | 8), null, C1998d1.m7339b(f14, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b)), false, null, null, null, false, new l0(this.f34063k, null, this.f34060h, this.f34064l, this.f34065m, this.f34066n, this.f34067o, this.f34068p, this.f34069q, this.f34070r, this.f34059g), interfaceC3048a, 0, Constants.SWIPE_THRESHOLD_VELOCITY);
            C6474f.m28181q(constraintLayoutScope, c3662gM15585c, c3662gM15584b, this.f34061i, null, this.f34060h.getGoogleAttributeDescription(), interfaceC3048a, 32776 | i16 | ((this.f34062j >> 15) & 7168), 0);
            interfaceC3048a.mo12262r();
            if (this.f34057e.getHelpersHashCode() != helpersHashCode) {
                this.f34058f.invoke();
            }
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: bf3.f$p */
    public static final class p extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f34071d;

        /* renamed from: e */
        public final /* synthetic */ C8145a f34072e;

        /* renamed from: f */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f34073f;

        /* renamed from: g */
        public final /* synthetic */ String f34074g;

        /* renamed from: h */
        public final /* synthetic */ String f34075h;

        /* renamed from: i */
        public final /* synthetic */ Function1<String, Unit> f34076i;

        /* renamed from: j */
        public final /* synthetic */ EGDSTeamTypeaheadCustomDefaultAttributes f34077j;

        /* renamed from: k */
        public final /* synthetic */ boolean f34078k;

        /* renamed from: l */
        public final /* synthetic */ List<EGDSTeamTypeaheadCustomList> f34079l;

        /* renamed from: m */
        public final /* synthetic */ List<EGDSTeamTypeaheadCustomList> f34080m;

        /* renamed from: n */
        public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f34081n;

        /* renamed from: o */
        public final /* synthetic */ Function1<InterfaceC24699c, Unit> f34082o;

        /* renamed from: p */
        public final /* synthetic */ Function1<InterfaceC24699c, Unit> f34083p;

        /* renamed from: q */
        public final /* synthetic */ boolean f34084q;

        /* renamed from: r */
        public final /* synthetic */ boolean f34085r;

        /* renamed from: s */
        public final /* synthetic */ boolean f34086s;

        /* renamed from: t */
        public final /* synthetic */ String f34087t;

        /* renamed from: u */
        public final /* synthetic */ Function2<InterfaceC24699c, Integer, Unit> f34088u;

        /* renamed from: v */
        public final /* synthetic */ boolean f34089v;

        /* renamed from: w */
        public final /* synthetic */ boolean f34090w;

        /* compiled from: EGDSTeamTypeaheadCustom.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: bf3.f$p$a */
        public static final class a extends Lambda implements kotlin.jvm.functions.Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ boolean f34091d;

            /* renamed from: e */
            public final /* synthetic */ C8145a f34092e;

            /* renamed from: f */
            public final /* synthetic */ kotlin.jvm.functions.Function0<Unit> f34093f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z14, C8145a c8145a, kotlin.jvm.functions.Function0<Unit> function0) {
                super(0);
                this.f34091d = z14;
                this.f34092e = c8145a;
                this.f34093f = function0;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                if (this.f34091d) {
                    this.f34092e.m33440f();
                } else {
                    this.f34093f.invoke();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public p(boolean z14, C8145a c8145a, kotlin.jvm.functions.Function0<Unit> function0, String str, String str2, Function1<? super String, Unit> function1, EGDSTeamTypeaheadCustomDefaultAttributes eGDSTeamTypeaheadCustomDefaultAttributes, boolean z15, List<EGDSTeamTypeaheadCustomList> list, List<EGDSTeamTypeaheadCustomList> list2, kotlin.jvm.functions.Function0<Unit> function02, Function1<? super InterfaceC24699c, Unit> function12, Function1<? super InterfaceC24699c, Unit> function13, boolean z16, boolean z17, C24702f c24702f, boolean z18, String str3, Function2<? super InterfaceC24699c, ? super Integer, Unit> function2, boolean z19, boolean z24) {
            super(2);
            this.f34071d = z14;
            this.f34072e = c8145a;
            this.f34073f = function0;
            this.f34074g = str;
            this.f34075h = str2;
            this.f34076i = function1;
            this.f34077j = eGDSTeamTypeaheadCustomDefaultAttributes;
            this.f34078k = z15;
            this.f34079l = list;
            this.f34080m = list2;
            this.f34081n = function02;
            this.f34082o = function12;
            this.f34083p = function13;
            this.f34084q = z16;
            this.f34085r = z17;
            this.f34086s = z18;
            this.f34087t = str3;
            this.f34088u = function2;
            this.f34089v = z19;
            this.f34090w = z24;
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
                C3049b.m12472S(721368932, i14, -1, "com.expediagroup.egds.components.search_experience.composables.EGDSTeamTypeaheadCustom.<anonymous> (EGDSTeamTypeaheadCustom.kt:345)");
            }
            interfaceC3048a.mo12271u(-471427779);
            boolean zMo12274v = interfaceC3048a.mo12274v(this.f34071d) | interfaceC3048a.mo12268t(this.f34072e) | interfaceC3048a.mo12268t(this.f34073f);
            boolean z14 = this.f34071d;
            C8145a c8145a = this.f34072e;
            kotlin.jvm.functions.Function0<Unit> function0 = this.f34073f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12274v || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(z14, c8145a, function0);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C6474f.m28178n((kotlin.jvm.functions.Function0) objMo12199O, this.f34074g, this.f34075h, this.f34076i, this.f34077j, this.f34078k, this.f34079l, this.f34080m, this.f34081n, this.f34082o, this.f34083p, this.f34084q, this.f34085r, null, this.f34086s, this.f34087t, this.f34088u, this.f34089v, this.f34090w, interfaceC3048a, 18874368, 4096, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.f$p0 */
    public static final class p0 extends Lambda implements kotlin.jvm.functions.Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<InterfaceC24699c, Unit> f34094d;

        /* renamed from: e */
        public final /* synthetic */ String f34095e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public p0(Function1<? super InterfaceC24699c, Unit> function1, String str) {
            super(0);
            this.f34094d = function1;
            this.f34095e = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f34094d.invoke(new EGDSTeamTypeaheadCustomListItem(this.f34095e, null, false, null, null, 28, null));
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.f$q */
    public static final class q extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EmptyResultAttributes f34096d;

        /* renamed from: e */
        public final /* synthetic */ int f34097e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(EmptyResultAttributes emptyResultAttributes, int i14) {
            super(2);
            this.f34096d = emptyResultAttributes;
            this.f34097e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C6474f.m28169e(this.f34096d, interfaceC3048a, C53512x1.m167679a(this.f34097e | 1));
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: bf3.f$q0 */
    public static final class q0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f34098d;

        /* renamed from: e */
        public final /* synthetic */ Function1<InterfaceC24699c, Unit> f34099e;

        /* renamed from: f */
        public final /* synthetic */ String f34100f;

        /* compiled from: EGDSTeamTypeaheadCustom.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: bf3.f$q0$a */
        public static final class a extends Lambda implements kotlin.jvm.functions.Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function1<InterfaceC24699c, Unit> f34101d;

            /* renamed from: e */
            public final /* synthetic */ String f34102e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super InterfaceC24699c, Unit> function1, String str) {
                super(0);
                this.f34101d = function1;
                this.f34102e = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f34101d.invoke(new EGDSTeamTypeaheadCustomListItem(this.f34102e, null, false, null, null, 30, null));
            }
        }

        /* compiled from: EGDSTeamTypeaheadCustom.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: bf3.f$q0$b */
        public static final class b extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public static final b f34103d = new b();

            public b() {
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
                C77035t.m241666u0(semantics, "TeamTypeaheadSearchContentRow");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public q0(boolean z14, Function1<? super InterfaceC24699c, Unit> function1, String str) {
            super(2);
            this.f34098d = z14;
            this.f34099e = function1;
            this.f34100f = str;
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
                C3049b.m12472S(550509594, i14, -1, "com.expediagroup.egds.components.search_experience.composables.TypeaheadContent.<anonymous> (EGDSTeamTypeaheadCustom.kt:953)");
            }
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7350m = C1998d1.m7350m(C2043r1.m7573h(companion, 0.0f, 1, null), C6474f.m28167c0(this.f34098d, interfaceC3048a, 0), 0.0f, 2, null);
            interfaceC3048a.mo12271u(-714608651);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f34099e) | interfaceC3048a.mo12268t(this.f34100f);
            Function1<InterfaceC24699c, Unit> function1 = this.f34099e;
            String str = this.f34100f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(function1, str);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(C2258n.m8471d(modifierM7350m, false, null, null, (kotlin.jvm.functions.Function0) objMo12199O, 7, null), false, b.f34103d, 1, null);
            String str2 = this.f34100f;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM241498f);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            AbstractC31158c abstractC31158cM48543L = C18522g.f60324a.m48543L(interfaceC3048a, C18522g.f60325b);
            EnumC59867a enumC59867a = EnumC59867a.f237977h;
            C24697a c24697a = C24697a.f88182a;
            C18470y.m46502c(abstractC31158cM48543L, enumC59867a, c24697a.m73039j(interfaceC3048a, 6), null, null, interfaceC3048a, 56, 24);
            C2049t1.m7612a(C2043r1.m7557A(companion, C18518c.f60317a.m48225O6(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
            C2711a4.m10603b(C71330i.m223057b(C18376R.string.typeahead_search, interfaceC3048a, 0) + " \"" + str2 + "\"", null, c24697a.m73042m(interfaceC3048a, 6), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C72522f.f292892a.m228471P0(interfaceC3048a, C72522f.f292893b), interfaceC3048a, 0, 0, 65530);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.f$r */
    public static final class r extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EmptyResultAttributes f34104d;

        /* renamed from: e */
        public final /* synthetic */ int f34105e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(EmptyResultAttributes emptyResultAttributes, int i14) {
            super(2);
            this.f34104d = emptyResultAttributes;
            this.f34105e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C6474f.m28170f(this.f34104d, interfaceC3048a, C53512x1.m167679a(this.f34105e | 1));
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.f$r0 */
    public static final class r0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSTeamTypeaheadCustomList> f34106d;

        /* renamed from: e */
        public final /* synthetic */ List<EGDSTeamTypeaheadCustomList> f34107e;

        /* renamed from: f */
        public final /* synthetic */ Function1<InterfaceC24699c, Unit> f34108f;

        /* renamed from: g */
        public final /* synthetic */ Function1<InterfaceC24699c, Unit> f34109g;

        /* renamed from: h */
        public final /* synthetic */ boolean f34110h;

        /* renamed from: i */
        public final /* synthetic */ String f34111i;

        /* renamed from: j */
        public final /* synthetic */ EmptyResultAttributes f34112j;

        /* renamed from: k */
        public final /* synthetic */ boolean f34113k;

        /* renamed from: l */
        public final /* synthetic */ boolean f34114l;

        /* renamed from: m */
        public final /* synthetic */ int f34115m;

        /* renamed from: n */
        public final /* synthetic */ int f34116n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public r0(List<EGDSTeamTypeaheadCustomList> list, List<EGDSTeamTypeaheadCustomList> list2, Function1<? super InterfaceC24699c, Unit> function1, Function1<? super InterfaceC24699c, Unit> function12, boolean z14, String str, EmptyResultAttributes emptyResultAttributes, C24702f c24702f, boolean z15, boolean z16, int i14, int i15) {
            super(2);
            this.f34106d = list;
            this.f34107e = list2;
            this.f34108f = function1;
            this.f34109g = function12;
            this.f34110h = z14;
            this.f34111i = str;
            this.f34112j = emptyResultAttributes;
            this.f34113k = z15;
            this.f34114l = z16;
            this.f34115m = i14;
            this.f34116n = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C6474f.m28180p(this.f34106d, this.f34107e, this.f34108f, this.f34109g, this.f34110h, this.f34111i, this.f34112j, null, this.f34113k, this.f34114l, interfaceC3048a, C53512x1.m167679a(this.f34115m | 1), this.f34116n);
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.f$s */
    public static final class s extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f34117d;

        /* renamed from: e */
        public final /* synthetic */ EmptyResultAttributes f34118e;

        /* renamed from: f */
        public final /* synthetic */ boolean f34119f;

        /* renamed from: g */
        public final /* synthetic */ int f34120g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(boolean z14, EmptyResultAttributes emptyResultAttributes, boolean z15, int i14) {
            super(2);
            this.f34117d = z14;
            this.f34118e = emptyResultAttributes;
            this.f34119f = z15;
            this.f34120g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C6474f.m28171g(this.f34117d, this.f34118e, this.f34119f, interfaceC3048a, C53512x1.m167679a(this.f34120g | 1));
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.f$s0 */
    public static final class s0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ConstraintLayoutScope f34121d;

        /* renamed from: e */
        public final /* synthetic */ C3662g f34122e;

        /* renamed from: f */
        public final /* synthetic */ C3662g f34123f;

        /* renamed from: g */
        public final /* synthetic */ boolean f34124g;

        /* renamed from: h */
        public final /* synthetic */ String f34125h;

        /* renamed from: i */
        public final /* synthetic */ int f34126i;

        /* renamed from: j */
        public final /* synthetic */ int f34127j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s0(ConstraintLayoutScope constraintLayoutScope, C3662g c3662g, C3662g c3662g2, boolean z14, C24702f c24702f, String str, int i14, int i15) {
            super(2);
            this.f34121d = constraintLayoutScope;
            this.f34122e = c3662g;
            this.f34123f = c3662g2;
            this.f34124g = z14;
            this.f34125h = str;
            this.f34126i = i14;
            this.f34127j = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C6474f.m28181q(this.f34121d, this.f34122e, this.f34123f, this.f34124g, null, this.f34125h, interfaceC3048a, C53512x1.m167679a(this.f34126i | 1), this.f34127j);
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.f$t */
    public static final class t extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f34128d;

        /* renamed from: e */
        public final /* synthetic */ String f34129e;

        /* renamed from: f */
        public final /* synthetic */ int f34130f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(String str, String str2, int i14) {
            super(2);
            this.f34128d = str;
            this.f34129e = str2;
            this.f34130f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C6474f.m28172h(this.f34128d, this.f34129e, interfaceC3048a, C53512x1.m167679a(this.f34130f | 1));
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: bf3.f$t0 */
    public static final class t0 extends Lambda implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f34131d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t0(C3662g c3662g) {
            super(1);
            this.f34131d = c3662g;
        }

        /* renamed from: a */
        public final void m28200a(@NotNull C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f34131d.getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m28200a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: bf3.f$u */
    public static final class u extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final u f34132d = new u();

        public u() {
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
            C77035t.m241666u0(semantics, "TeamTypeaheadContentList");
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: bf3.f$u0 */
    public static final class u0 extends Lambda implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final u0 f34133d = new u0();

        public u0() {
            super(1);
        }

        /* renamed from: a */
        public final void m28201a(@NotNull C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m28201a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: bf3.f$v */
    public static final class v extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final v f34134d = new v();

        public v() {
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
            C77035t.m241667v(semantics);
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.f$v0 */
    public static final class v0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f34135d;

        /* renamed from: e */
        public final /* synthetic */ String f34136e;

        /* renamed from: f */
        public final /* synthetic */ int f34137f;

        /* renamed from: g */
        public final /* synthetic */ int f34138g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v0(C24702f c24702f, boolean z14, String str, int i14, int i15) {
            super(2);
            this.f34135d = z14;
            this.f34136e = str;
            this.f34137f = i14;
            this.f34138g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C6474f.m28182r(null, this.f34135d, this.f34136e, interfaceC3048a, C53512x1.m167679a(this.f34137f | 1), this.f34138g);
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.f$w */
    public static final class w extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSTeamTypeaheadCustomList> f34139d;

        /* renamed from: e */
        public final /* synthetic */ Function1<InterfaceC24699c, Unit> f34140e;

        /* renamed from: f */
        public final /* synthetic */ Function1<InterfaceC24699c, Unit> f34141f;

        /* renamed from: g */
        public final /* synthetic */ boolean f34142g;

        /* renamed from: h */
        public final /* synthetic */ int f34143h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public w(List<EGDSTeamTypeaheadCustomList> list, C24702f c24702f, Function1<? super InterfaceC24699c, Unit> function1, Function1<? super InterfaceC24699c, Unit> function12, boolean z14, int i14) {
            super(2);
            this.f34139d = list;
            this.f34140e = function1;
            this.f34141f = function12;
            this.f34142g = z14;
            this.f34143h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C6474f.m28173i(this.f34139d, null, this.f34140e, this.f34141f, this.f34142g, interfaceC3048a, C53512x1.m167679a(this.f34143h | 1));
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: bf3.f$w0 */
    public static final class w0 extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f34144d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w0(C3673l0 c3673l0) {
            super(1);
            this.f34144d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f34144d);
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.f$x */
    public static final class x extends Lambda implements kotlin.jvm.functions.Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<InterfaceC24699c, Unit> f34145d;

        /* renamed from: e */
        public final /* synthetic */ EGDSTeamTypeaheadCustomListItem f34146e;

        /* renamed from: f */
        public final /* synthetic */ View f34147f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public x(Function1<? super InterfaceC24699c, Unit> function1, EGDSTeamTypeaheadCustomListItem eGDSTeamTypeaheadCustomListItem, View view, C24702f c24702f) {
            super(0);
            this.f34145d = function1;
            this.f34146e = eGDSTeamTypeaheadCustomListItem;
            this.f34147f = view;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f34145d.invoke(this.f34146e);
            View view = this.f34147f;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            view.announceForAccessibility(C6474f.m28161Z(context, false, this.f34146e.getText()));
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: bf3.f$x0 */
    public static final class x0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f34148d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f34149e;

        /* renamed from: f */
        public final /* synthetic */ kotlin.jvm.functions.Function0 f34150f;

        /* renamed from: g */
        public final /* synthetic */ String f34151g;

        /* renamed from: h */
        public final /* synthetic */ int f34152h;

        /* renamed from: i */
        public final /* synthetic */ boolean f34153i;

        /* renamed from: j */
        public final /* synthetic */ C3143y f34154j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC3048a f34155k;

        /* renamed from: l */
        public final /* synthetic */ SpanStyle f34156l;

        /* renamed from: m */
        public final /* synthetic */ SpanStyle f34157m;

        /* renamed from: n */
        public final /* synthetic */ Function1 f34158n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC53449i1 f34159o;

        /* renamed from: p */
        public final /* synthetic */ InterfaceC53449i1 f34160p;

        /* renamed from: q */
        public final /* synthetic */ boolean f34161q;

        /* renamed from: r */
        public final /* synthetic */ InterfaceC53449i1 f34162r;

        /* renamed from: s */
        public final /* synthetic */ Function2 f34163s;

        /* renamed from: t */
        public final /* synthetic */ InterfaceC53434f1 f34164t;

        /* renamed from: u */
        public final /* synthetic */ String f34165u;

        /* renamed from: v */
        public final /* synthetic */ String f34166v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x0(ConstraintLayoutScope constraintLayoutScope, int i14, kotlin.jvm.functions.Function0 function0, String str, int i15, boolean z14, C3143y c3143y, InterfaceC3048a interfaceC3048a, SpanStyle spanStyle, SpanStyle spanStyle2, Function1 function1, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, boolean z15, InterfaceC53449i1 interfaceC53449i13, Function2 function2, InterfaceC53434f1 interfaceC53434f1, String str2, String str3) {
            super(2);
            this.f34149e = constraintLayoutScope;
            this.f34150f = function0;
            this.f34151g = str;
            this.f34152h = i15;
            this.f34153i = z14;
            this.f34154j = c3143y;
            this.f34155k = interfaceC3048a;
            this.f34156l = spanStyle;
            this.f34157m = spanStyle2;
            this.f34158n = function1;
            this.f34159o = interfaceC53449i1;
            this.f34160p = interfaceC53449i12;
            this.f34161q = z15;
            this.f34162r = interfaceC53449i13;
            this.f34163s = function2;
            this.f34164t = interfaceC53434f1;
            this.f34165u = str2;
            this.f34166v = str3;
            this.f34148d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f34149e.getHelpersHashCode();
            this.f34149e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f34149e;
            interfaceC3048a.mo12271u(565954180);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            String str = this.f34151g;
            interfaceC3048a.mo12271u(710993873);
            boolean z14 = (this.f34152h & 112) == 32;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new y0(this.f34158n, this.f34159o, this.f34160p);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            int i16 = ConstraintLayoutScope.f20191i;
            C6474f.m28164b(constraintLayoutScope, c3662gM15584b, str, (kotlin.jvm.functions.Function0) objMo12199O, interfaceC3048a, i16 | 8 | ((this.f34152h << 6) & 896));
            TextFieldValue textFieldValueM28184t = C6474f.m28184t(this.f34160p);
            TextStyle textStyleM228469O0 = C72522f.f292892a.m228469O0(interfaceC3048a, C72522f.f292893b);
            C24697a c24697a = C24697a.f88182a;
            TextStyle textStyleM257796c = TextStyle.m257796c(textStyleM228469O0, c24697a.m73034e(interfaceC3048a, 6), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
            SolidColor solidColor = new SolidColor(c24697a.m73030a(interfaceC3048a, 6), null);
            Modifier modifierM28151P = C6474f.m28151P(C6474f.m28159X(constraintLayoutScope, c3662gM15583a, c3662gM15584b, interfaceC3048a, i16 | 8), this.f34153i, this.f34154j);
            interfaceC3048a.mo12271u(711032950);
            int i17 = this.f34152h;
            boolean z15 = ((i17 & 3670016) == 1048576) | ((i17 & 57344) == 16384);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                i15 = 57344;
                objMo12199O2 = new z0(this.f34161q, this.f34162r, this.f34163s, this.f34164t);
                interfaceC3048a.mo12187I(objMo12199O2);
            } else {
                i15 = 57344;
            }
            interfaceC3048a.mo12262r();
            C2644v c2644v = new C2644v((Function1) objMo12199O2, null, null, null, null, null, 62, null);
            interfaceC3048a.mo12271u(711048696);
            int i18 = this.f34152h;
            boolean zMo12268t = ((i18 & 458752) == 131072) | ((i18 & i15) == 16384) | this.f34155k.mo12268t(this.f34156l) | this.f34155k.mo12268t(this.f34157m);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new a1(this.f34161q, this.f34165u, this.f34159o, this.f34156l, this.f34157m, this.f34162r);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            InterfaceC21142b1 interfaceC21142b1 = (InterfaceC21142b1) objMo12199O3;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(711001502);
            int i19 = this.f34152h;
            boolean z16 = ((i19 & 14) == 4) | ((i19 & 112) == 32);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (z16 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new b1(this.f34159o, this.f34164t, this.f34151g, this.f34158n, this.f34160p);
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            C2370c.m8913c(textFieldValueM28184t, (Function1) objMo12199O4, modifierM28151P, false, false, textStyleM257796c, null, c2644v, true, 0, 0, interfaceC21142b1, null, null, solidColor, C76975c.m241308e(-1047178044, true, new Function0(this.f34151g, this.f34166v), interfaceC3048a, 54), interfaceC3048a, 100663296, 196608, 13912);
            interfaceC3048a.mo12262r();
            if (this.f34149e.getHelpersHashCode() != helpersHashCode) {
                this.f34150f.invoke();
            }
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: bf3.f$y */
    public static final class y extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f34167d;

        /* renamed from: e */
        public final /* synthetic */ EGDSTeamTypeaheadCustomListItem f34168e;

        /* renamed from: f */
        public final /* synthetic */ int f34169f;

        /* renamed from: g */
        public final /* synthetic */ EnumC59867a f34170g;

        /* renamed from: h */
        public final /* synthetic */ String f34171h;

        /* compiled from: EGDSTeamTypeaheadCustom.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: bf3.f$y$a */
        public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ EGDSTeamTypeaheadCustomListItem f34172d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(EGDSTeamTypeaheadCustomListItem eGDSTeamTypeaheadCustomListItem) {
                super(1);
                this.f34172d = eGDSTeamTypeaheadCustomListItem;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                String itemDescription = this.f34172d.getItemDescription();
                if (itemDescription != null) {
                    C77035t.m241632d0(semantics, itemDescription);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(boolean z14, EGDSTeamTypeaheadCustomListItem eGDSTeamTypeaheadCustomListItem, int i14, EnumC59867a enumC59867a, String str) {
            super(2);
            this.f34167d = z14;
            this.f34168e = eGDSTeamTypeaheadCustomListItem;
            this.f34169f = i14;
            this.f34170g = enumC59867a;
            this.f34171h = str;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            float fM28167c0;
            Modifier.Companion companion;
            EGDSTeamTypeaheadCustomListItem eGDSTeamTypeaheadCustomListItem;
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(985905962, i14, -1, "com.expediagroup.egds.components.search_experience.composables.ListItems.<anonymous>.<anonymous> (EGDSTeamTypeaheadCustom.kt:1176)");
            }
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion2.m12806i();
            Modifier.Companion companion3 = Modifier.INSTANCE;
            Modifier modifierM7561E = C2043r1.m7561E(C2043r1.m7573h(companion3, 0.0f, 1, null), null, false, 3, null);
            float fM28167c02 = C6474f.m28167c0(this.f34167d, interfaceC3048a, 0);
            if (this.f34168e.getHasDeleteButton()) {
                interfaceC3048a.mo12271u(-273347036);
                fM28167c0 = C18518c.f60317a.m48485v5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-273345713);
                fM28167c0 = C6474f.m28167c0(this.f34167d, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            }
            Modifier modifierM7352o = C1998d1.m7352o(modifierM7561E, fM28167c02, 0.0f, fM28167c0, 0.0f, 10, null);
            EGDSTeamTypeaheadCustomListItem eGDSTeamTypeaheadCustomListItem2 = this.f34168e;
            int i15 = this.f34169f;
            EnumC59867a enumC59867a = this.f34170g;
            String str = this.f34171h;
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7352o);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            if (eGDSTeamTypeaheadCustomListItem2.getUrl() == null) {
                interfaceC3048a.mo12271u(407004657);
                C18470y.m46503d(i15, enumC59867a, null, String.valueOf(str), C24697a.f88182a.m73036g(interfaceC3048a, 6), interfaceC3048a, 0, 4);
                interfaceC3048a.mo12262r();
                companion = companion3;
                eGDSTeamTypeaheadCustomListItem = eGDSTeamTypeaheadCustomListItem2;
            } else {
                interfaceC3048a.mo12271u(407335706);
                AbstractC62206h.Remote remote = new AbstractC62206h.Remote(eGDSTeamTypeaheadCustomListItem2.getUrl(), false, null, false, 6, null);
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                companion = companion3;
                eGDSTeamTypeaheadCustomListItem = eGDSTeamTypeaheadCustomListItem2;
                C18399a0.m45666b(remote, null, String.valueOf(str), new AbstractC62205g.SizeValue(c18518c.m48444q4(interfaceC3048a, i16), c18518c.m48484v4(interfaceC3048a, i16), null), EnumC62199a.f247571h, new EGDSImageRoundCorner(EnumC62203e.f247605f, C41062e.m123518e(EnumC62202d.f247593d)), EnumC62201c.f247587e, 0, false, null, null, null, null, interfaceC3048a, 1794048, 0, 8066);
                interfaceC3048a.mo12262r();
            }
            Modifier.Companion companion5 = companion;
            C2049t1.m7612a(C2043r1.m7557A(companion5, C18518c.f60317a.m48225O6(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
            C2008g.f fVarM7421b = c2008g.m7421b();
            EGDSTeamTypeaheadCustomListItem eGDSTeamTypeaheadCustomListItem3 = eGDSTeamTypeaheadCustomListItem;
            Modifier modifierM241498f = C77028m.m241498f(companion5, false, new a(eGDSTeamTypeaheadCustomListItem3), 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7421b, companion2.m12808k(), interfaceC3048a, 6);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM241498f);
            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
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
            String text = eGDSTeamTypeaheadCustomListItem3.getText();
            C24697a c24697a = C24697a.f88182a;
            long jM73042m = c24697a.m73042m(interfaceC3048a, 6);
            C72522f c72522f = C72522f.f292892a;
            int i17 = C72522f.f292893b;
            C2711a4.m10603b(text, null, jM73042m, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c72522f.m228471P0(interfaceC3048a, i17), interfaceC3048a, 0, 0, 65530);
            String subtext = eGDSTeamTypeaheadCustomListItem3.getSubtext();
            interfaceC3048a.mo12271u(-406095430);
            if (subtext != null) {
                C2711a4.m10603b(subtext, null, c24697a.m73041l(interfaceC3048a, 6), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c72522f.m228473Q0(interfaceC3048a, i17), interfaceC3048a, 0, 0, 65530);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.f$y0 */
    public static final class y0 extends Lambda implements kotlin.jvm.functions.Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<String, Unit> f34173d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<String> f34174e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<TextFieldValue> f34175f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public y0(Function1<? super String, Unit> function1, InterfaceC53449i1<String> interfaceC53449i1, InterfaceC53449i1<TextFieldValue> interfaceC53449i12) {
            super(0);
            this.f34173d = function1;
            this.f34174e = interfaceC53449i1;
            this.f34175f = interfaceC53449i12;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f34173d.invoke("");
            C6474f.m28185u(this.f34175f, new TextFieldValue((String) null, 0L, (C81433t0) null, 7, (DefaultConstructorMarker) null));
            this.f34174e.setValue("");
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.f$z */
    public static final class z extends Lambda implements kotlin.jvm.functions.Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<InterfaceC24699c, Unit> f34176d;

        /* renamed from: e */
        public final /* synthetic */ EGDSTeamTypeaheadCustomListItem f34177e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public z(Function1<? super InterfaceC24699c, Unit> function1, EGDSTeamTypeaheadCustomListItem eGDSTeamTypeaheadCustomListItem) {
            super(0);
            this.f34176d = function1;
            this.f34177e = eGDSTeamTypeaheadCustomListItem;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f34176d.invoke(this.f34177e);
        }
    }

    /* compiled from: EGDSTeamTypeaheadCustom.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/text/u;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/text/u;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: bf3.f$z0 */
    public static final class z0 extends Lambda implements Function1<InterfaceC2642u, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f34178d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<String> f34179e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC24699c, Integer, Unit> f34180f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53434f1 f34181g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public z0(boolean z14, InterfaceC53449i1<String> interfaceC53449i1, Function2<? super InterfaceC24699c, ? super Integer, Unit> function2, InterfaceC53434f1 interfaceC53434f1) {
            super(1);
            this.f34178d = z14;
            this.f34179e = interfaceC53449i1;
            this.f34180f = function2;
            this.f34181g = interfaceC53434f1;
        }

        /* renamed from: a */
        public final void m28202a(@NotNull InterfaceC2642u $receiver) {
            Intrinsics.checkNotNullParameter($receiver, "$this$$receiver");
            if (!this.f34178d || StringsKt.m130339n0(this.f34179e.getValue())) {
                return;
            }
            this.f34180f.invoke(new EGDSTeamTypeaheadCustomListItem(this.f34179e.getValue(), null, false, null, null, 30, null), Integer.valueOf(this.f34181g.getIntValue()));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2642u interfaceC2642u) {
            m28202a(interfaceC2642u);
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: P */
    public static final Modifier m28151P(@NotNull Modifier modifier, boolean z14, @NotNull C3143y focusRequester) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(focusRequester, "focusRequester");
        return z14 ? C3144z.m13102a(modifier, focusRequester) : modifier;
    }

    /* renamed from: Q */
    public static final Modifier m28152Q(ConstraintLayoutScope constraintLayoutScope, boolean z14, C3662g c3662g, C3662g c3662g2, C3662g c3662g3, InterfaceC3048a interfaceC3048a, int i14) {
        Modifier modifierM15580o;
        interfaceC3048a.mo12271u(923008989);
        if (C3049b.m12463J()) {
            C3049b.m12472S(923008989, i14, -1, "com.expediagroup.egds.components.search_experience.composables.contentModifier (EGDSTeamTypeaheadCustom.kt:1418)");
        }
        if (m28160Y(interfaceC3048a, 0) || z14) {
            interfaceC3048a.mo12271u(-1286363693);
            Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
            interfaceC3048a.mo12271u(-2119702495);
            boolean z15 = ((((i14 & 7168) ^ 3072) > 2048 && interfaceC3048a.mo12268t(c3662g2)) || (i14 & 3072) == 2048) | ((((57344 & i14) ^ 24576) > 16384 && interfaceC3048a.mo12268t(c3662g3)) || (i14 & 24576) == 16384);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new k1(c3662g2, c3662g3);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            modifierM15580o = constraintLayoutScope.m15580o(modifierM7571f, c3662g, (Function1) objMo12199O);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-1286606485);
            Modifier modifierM7563G = C2043r1.m7563G(Modifier.INSTANCE, null, false, 3, null);
            interfaceC3048a.mo12271u(-2119710203);
            boolean z16 = ((((i14 & 7168) ^ 3072) > 2048 && interfaceC3048a.mo12268t(c3662g2)) || (i14 & 3072) == 2048) | ((((57344 & i14) ^ 24576) > 16384 && interfaceC3048a.mo12268t(c3662g3)) || (i14 & 24576) == 16384);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (z16 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new j1(c3662g2, c3662g3);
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

    /* renamed from: R */
    public static final String m28153R(Resources resources, List<EGDSTeamTypeaheadCustomList> list) throws Resources.NotFoundException {
        List<EGDSTeamTypeaheadCustomList> list2 = list;
        String quantityString = resources.getQuantityString(C18376R.plurals.accessibility_typeahead_content_results_TEMPLATE, list2.size());
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return C37921a.m113653e(quantityString).m113661k("count", list2.size()).m113657b().toString();
    }

    /* renamed from: S */
    public static final Boolean m28154S(String str, String str2) {
        String strM28163a0;
        if (str != null) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = str.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase != null && (strM28163a0 = m28163a0(lowerCase)) != null) {
                Locale locale2 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
                String lowerCase2 = str2.toLowerCase(locale2);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                return Boolean.valueOf(C41405k.m130413P(strM28163a0, m28163a0(lowerCase2), false, 2, null));
            }
        }
        return null;
    }

    /* renamed from: T */
    public static final C81400d m28155T(String str, SpanStyle spanStyle, String str2, SpanStyle spanStyle2) {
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

    /* renamed from: U */
    public static final String m28156U(String str, String str2) {
        if (Intrinsics.m123810e(m28154S(str, str2), Boolean.TRUE)) {
            return str;
        }
        return null;
    }

    /* renamed from: V */
    public static final TransformedText m28157V(String str, String str2, SpanStyle spanStyle, SpanStyle spanStyle2, Function1<? super String, Unit> function1) {
        String strM28156U = m28156U(str, str2);
        boolean z14 = strM28156U != null && str2.length() > 0;
        String str3 = "";
        if (z14 && strM28156U != null) {
            str3 = strM28156U;
        }
        function1.invoke(str3);
        if (!z14) {
            strM28156U = null;
        }
        return new TransformedText(m28155T(str2, spanStyle, strM28156U, spanStyle2), new l1(str2));
    }

    /* renamed from: W */
    public static final float m28158W(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1053980592);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1053980592, i14, -1, "com.expediagroup.egds.components.search_experience.composables.getSystemFontScale (EGDSTeamTypeaheadCustom.kt:1674)");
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

    @NotNull
    /* renamed from: X */
    public static final Modifier m28159X(@NotNull ConstraintLayoutScope constraintLayoutScope, @NotNull C3662g inputTextRef, @NotNull C3662g clearInputRef, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(constraintLayoutScope, "<this>");
        Intrinsics.checkNotNullParameter(inputTextRef, "inputTextRef");
        Intrinsics.checkNotNullParameter(clearInputRef, "clearInputRef");
        interfaceC3048a.mo12271u(-1855395030);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1855395030, i14, -1, "com.expediagroup.egds.components.search_experience.composables.inputTextModifier (EGDSTeamTypeaheadCustom.kt:1397)");
        }
        boolean z14 = true;
        Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, C18518c.f60317a.m48217N6(interfaceC3048a, C18518c.f60318b), 0.0f, 11, null);
        interfaceC3048a.mo12271u(503082779);
        if ((((i14 & 896) ^ 384) <= 256 || !interfaceC3048a.mo12268t(clearInputRef)) && (i14 & 384) != 256) {
            z14 = false;
        }
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new m1(clearInputRef);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        Modifier modifierM15206a = C3519q2.m15206a(constraintLayoutScope.m15580o(modifierM7352o, inputTextRef, (Function1) objMo12199O), "TeamTypeaheadInput");
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifierM15206a;
    }

    /* renamed from: Y */
    public static final boolean m28160Y(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1492045028);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1492045028, i14, -1, "com.expediagroup.egds.components.search_experience.composables.isSmallScreenSize (EGDSTeamTypeaheadCustom.kt:1009)");
        }
        boolean z14 = ((Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenWidthDp <= ((int) C18518c.f60317a.m48234Q(interfaceC3048a, C18518c.f60318b));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z14;
    }

    @NotNull
    /* renamed from: Z */
    public static final String m28161Z(@NotNull Context context, boolean z14, @NotNull String text) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        return z14 ? C37921a.m113651c(context, C18376R.string.accessibility_typeahead_item_selected_multi_select).m113662l("list_item", text).m113657b().toString() : C37921a.m113651c(context, C18376R.string.accessibility_typeahead_item_selected_default).m113662l("list_item", text).m113657b().toString();
    }

    /* renamed from: a */
    public static final void m28162a(@NotNull String triggerLabel, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(triggerLabel, "triggerLabel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1219628562);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(triggerLabel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1219628562, i15, -1, "com.expediagroup.egds.components.search_experience.composables.AnnounceTypeaheadShown (EGDSTeamTypeaheadCustom.kt:1477)");
            }
            View view = (View) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
            view.announceForAccessibility(C37921a.m113651c(view.getContext(), C18376R.string.accessibility_typeahead_open).m113662l(PillElement.JSON_PROPERTY_LABEL, triggerLabel).m113657b().toString());
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a(triggerLabel, i14));
        }
    }

    /* renamed from: a0 */
    public static final String m28163a0(String str) {
        String strNormalize = Normalizer2.getNFDInstance().normalize(str);
        Intrinsics.checkNotNullExpressionValue(strNormalize, "normalize(...)");
        return new Regex("\\p{Mn}+").replace(strNormalize, "");
    }

    /* renamed from: b */
    public static final void m28164b(@NotNull ConstraintLayoutScope constraintLayoutScope, @NotNull C3662g inputCloseBtnRef, @NotNull String inputText, @NotNull kotlin.jvm.functions.Function0<Unit> onClearClick, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        kotlin.jvm.functions.Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(constraintLayoutScope, "<this>");
        Intrinsics.checkNotNullParameter(inputCloseBtnRef, "inputCloseBtnRef");
        Intrinsics.checkNotNullParameter(inputText, "inputText");
        Intrinsics.checkNotNullParameter(onClearClick, "onClearClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-693525746);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(constraintLayoutScope) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(inputCloseBtnRef) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(inputText) ? 256 : 128;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClearClick) ? 2048 : 1024;
        }
        if ((i15 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function0 = onClearClick;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-693525746, i15, -1, "com.expediagroup.egds.components.search_experience.composables.ClearInputButton (EGDSTeamTypeaheadCustom.kt:1021)");
            }
            if (inputText.length() > 0) {
                C2797q1.m11118a(onClearClick, C3519q2.m15206a(constraintLayoutScope.m15580o(C2043r1.m7587v(Modifier.INSTANCE, C18518c.f60317a.m48493w5(interfaceC3048aMo12172C, C18518c.f60318b)), inputCloseBtnRef, b.f33840d), "TeamTypeaheadClearInputButton"), false, null, C6469a.f33662a.m28072a(), interfaceC3048aMo12172C, ((i15 >> 9) & 14) | 24576, 12);
                function0 = onClearClick;
            } else {
                function0 = onClearClick;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new c(constraintLayoutScope, inputCloseBtnRef, inputText, function0, i14));
        }
    }

    /* renamed from: b0 */
    public static final float m28165b0(InterfaceC3048a interfaceC3048a, int i14) {
        float fM48444q4;
        interfaceC3048a.mo12271u(1026227502);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1026227502, i14, -1, "com.expediagroup.egds.components.search_experience.composables.toolBarMinHeight (EGDSTeamTypeaheadCustom.kt:1389)");
        }
        if (m28160Y(interfaceC3048a, 0)) {
            interfaceC3048a.mo12271u(990113037);
            fM48444q4 = C18518c.f60317a.m48444q4(interfaceC3048a, C18518c.f60318b);
        } else {
            interfaceC3048a.mo12271u(990111523);
            fM48444q4 = C18518c.f60317a.m48249R6(interfaceC3048a, C18518c.f60318b);
        }
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48444q4;
    }

    @Deprecated
    /* renamed from: c */
    public static final void m28166c(@NotNull List<EGDSTeamTypeaheadCustomList> items, @NotNull EGDSTeamTypeaheadCustomDefaultAttributes defaultAttributes, @NotNull kotlin.jvm.functions.Function0<Unit> onDismissRequest, kotlin.jvm.functions.Function0<Unit> function0, @NotNull Function1<? super InterfaceC24699c, Unit> onItemClick, @NotNull Function1<? super InterfaceC24699c, Unit> onDeleteItemClick, Modifier modifier, List<EGDSTeamTypeaheadCustomList> list, boolean z14, boolean z15, Function1<? super String, Unit> function1, boolean z16, String str, C24702f c24702f, boolean z17, boolean z18, @NotNull Function2<? super InterfaceC24699c, ? super Integer, Unit> onKeyboardDone, InterfaceC3048a interfaceC3048a, int i14, int i15, int i16) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(defaultAttributes, "defaultAttributes");
        Intrinsics.checkNotNullParameter(onDismissRequest, "onDismissRequest");
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        Intrinsics.checkNotNullParameter(onDeleteItemClick, "onDeleteItemClick");
        Intrinsics.checkNotNullParameter(onKeyboardDone, "onKeyboardDone");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(135119867);
        Modifier modifier2 = (i16 & 64) != 0 ? Modifier.INSTANCE : modifier;
        List<EGDSTeamTypeaheadCustomList> listM123527n = (i16 & 128) != 0 ? C41063f.m123527n() : list;
        boolean z19 = (i16 & 256) != 0 ? false : z14;
        boolean z24 = (i16 & 512) != 0 ? false : z15;
        Function1<? super String, Unit> function12 = (i16 & 1024) != 0 ? h.f33913d : function1;
        boolean z25 = (i16 & 2048) != 0 ? false : z16;
        String str2 = (i16 & 4096) != 0 ? "" : str;
        C24702f c24702f2 = (i16 & Segment.SIZE) != 0 ? null : c24702f;
        boolean z26 = (i16 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? false : z17;
        boolean z27 = (32768 & i16) != 0 ? true : z18;
        if (C3049b.m12463J()) {
            C3049b.m12472S(135119867, i14, i15, "com.expediagroup.egds.components.search_experience.composables.EGDSTeamTypeaheadCustom (EGDSTeamTypeaheadCustom.kt:189)");
        }
        Function1<? super String, Unit> function13 = function12;
        boolean z28 = z25;
        boolean z29 = z24;
        m28168d(items, defaultAttributes, onDismissRequest, function0, onItemClick, onDeleteItemClick, modifier2, listM123527n, z19, z29, function13, z28, str2, c24702f2, z26, z27, false, onKeyboardDone, false, false, interfaceC3048aMo12172C, (i14 & 112) | 16777224 | (i14 & 896) | (i14 & 7168) | (i14 & 57344) | (i14 & 458752) | (i14 & 3670016) | (i14 & 234881024) | (i14 & 1879048192), (i15 & 14) | 905973760 | (i15 & 112) | (i15 & 896) | (i15 & 57344) | (i15 & 458752) | ((i15 << 3) & 29360128), 65536);
        Modifier modifier3 = modifier2;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new i(items, defaultAttributes, onDismissRequest, function0, onItemClick, onDeleteItemClick, modifier3, listM123527n, z19, z29, function13, z28, str2, c24702f2, z26, z27, onKeyboardDone, i14, i15, i16));
        }
    }

    /* renamed from: c0 */
    public static final float m28167c0(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        float fM134762p;
        interfaceC3048a.mo12271u(532117407);
        if (C3049b.m12463J()) {
            C3049b.m12472S(532117407, i14, -1, "com.expediagroup.egds.components.search_experience.composables.typeaheadContentInnerSpacing (EGDSTeamTypeaheadCustom.kt:1440)");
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

    /* JADX WARN: Removed duplicated region for block: B:127:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0176 A[PHI: r5
  0x0176: PHI (r5v16 boolean) = (r5v14 boolean), (r5v17 boolean) binds: [B:75:0x0174, B:71:0x016e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x018f  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m28168d(@org.jetbrains.annotations.NotNull java.util.List<ef3.EGDSTeamTypeaheadCustomList> r31, @org.jetbrains.annotations.NotNull ef3.EGDSTeamTypeaheadCustomDefaultAttributes r32, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r33, kotlin.jvm.functions.Function0<kotlin.Unit> r34, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super ef3.InterfaceC24699c, kotlin.Unit> r35, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super ef3.InterfaceC24699c, kotlin.Unit> r36, androidx.compose.p019ui.Modifier r37, java.util.List<ef3.EGDSTeamTypeaheadCustomList> r38, boolean r39, boolean r40, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r41, boolean r42, java.lang.String r43, ef3.C24702f r44, boolean r45, boolean r46, boolean r47, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super ef3.InterfaceC24699c, ? super java.lang.Integer, kotlin.Unit> r48, boolean r49, boolean r50, androidx.compose.runtime.InterfaceC3048a r51, int r52, int r53, int r54) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1024
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C6474f.m28168d(java.util.List, ef3.b, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, java.util.List, boolean, boolean, kotlin.jvm.functions.Function1, boolean, java.lang.String, ef3.f, boolean, boolean, boolean, kotlin.jvm.functions.Function2, boolean, boolean, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: e */
    public static final void m28169e(EmptyResultAttributes emptyResultAttributes, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1183594929);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(emptyResultAttributes) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1183594929, i15, -1, "com.expediagroup.egds.components.search_experience.composables.EmptyResultFallback (EGDSTeamTypeaheadCustom.kt:1060)");
            }
            if (emptyResultAttributes != null) {
                C18470y.m46502c(C71326e.m223049c(emptyResultAttributes.getEmptyResultsIcon(), interfaceC3048aMo12172C, 0), EnumC59867a.f237979j, C24697a.f88182a.m73036g(interfaceC3048aMo12172C, 6), null, null, interfaceC3048aMo12172C, 56, 24);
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
            interfaceC53450i2Mo12181F.mo12535a(new q(emptyResultAttributes, i14));
        }
    }

    /* renamed from: f */
    public static final void m28170f(EmptyResultAttributes emptyResultAttributes, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1222829098);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(emptyResultAttributes) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1222829098, i15, -1, "com.expediagroup.egds.components.search_experience.composables.EmptyResultPlaceHolder (EGDSTeamTypeaheadCustom.kt:1088)");
            }
            if (emptyResultAttributes != null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18470y.m46502c(C71326e.m223049c(emptyResultAttributes.getEmptyResultsIcon(), interfaceC3048aMo12172C, 0), EnumC59867a.f237979j, C24697a.f88182a.m73036g(interfaceC3048aMo12172C, 6), null, null, interfaceC3048a2, 56, 24);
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
            interfaceC53450i2Mo12181F.mo12535a(new r(emptyResultAttributes, i14));
        }
    }

    /* renamed from: g */
    public static final void m28171g(boolean z14, EmptyResultAttributes emptyResultAttributes, boolean z15, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-62414622);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(emptyResultAttributes) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 256 : 128;
        }
        if ((i15 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-62414622, i15, -1, "com.expediagroup.egds.components.search_experience.composables.EmptyResults (EGDSTeamTypeaheadCustom.kt:988)");
            }
            Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7349l = C1998d1.m7349l(modifierM7571f, C42759h.m134762p(c18518c.m48343e(interfaceC3048aMo12172C, i16) + m28167c0(z15, interfaceC3048aMo12172C, (i15 >> 6) & 14)), c18518c.m48144E5(interfaceC3048aMo12172C, i16));
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7421b(), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7349l);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
                interfaceC3048aMo12172C.mo12271u(-418436337);
                m28170f(emptyResultAttributes, interfaceC3048aMo12172C, (i15 >> 3) & 14);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-418362030);
                m28169e(emptyResultAttributes, interfaceC3048aMo12172C, (i15 >> 3) & 14);
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new s(z14, emptyResultAttributes, z15, i14));
        }
    }

    /* renamed from: h */
    public static final void m28172h(@NotNull String inputText, @NotNull String inputPlaceholder, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(inputText, "inputText");
        Intrinsics.checkNotNullParameter(inputPlaceholder, "inputPlaceholder");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2131277813);
        if ((i14 & 14) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(inputText) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(inputPlaceholder) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2131277813, i15, -1, "com.expediagroup.egds.components.search_experience.composables.InputPlaceholder (EGDSTeamTypeaheadCustom.kt:776)");
            }
            if (inputText.length() == 0) {
                TextStyle textStyleM228469O0 = C72522f.f292892a.m228469O0(interfaceC3048aMo12172C, C72522f.f292893b);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C2711a4.m10603b(inputPlaceholder, C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, "TeamTypeaheadInputPlaceholder"), 0.0f, 0.0f, C18518c.f60317a.m48201L6(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 11, null), C24697a.f88182a.m73033d(interfaceC3048aMo12172C, 6), 0L, null, null, null, 0L, null, null, 0L, C33529t.INSTANCE.m99604b(), false, 1, 0, null, textStyleM228469O0, interfaceC3048a2, (i15 >> 3) & 14, 3120, 55288);
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new t(inputText, inputPlaceholder, i14));
        }
    }

    /* renamed from: i */
    public static final void m28173i(List<EGDSTeamTypeaheadCustomList> list, C24702f c24702f, Function1<? super InterfaceC24699c, Unit> function1, Function1<? super InterfaceC24699c, Unit> function12, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-641581115);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-641581115, i14, -1, "com.expediagroup.egds.components.search_experience.composables.ListContent (EGDSTeamTypeaheadCustom.kt:1112)");
        }
        Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "TeamTypeaheadContent");
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
        InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
        kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
        interfaceC3048aMo12172C.mo12271u(2108778232);
        for (EGDSTeamTypeaheadCustomList eGDSTeamTypeaheadCustomList : list) {
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM241497e = C77028m.m241497e(companion2, true, u.f34132d);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241497e);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s2 = C2044s.f10280a;
            String listTitle = eGDSTeamTypeaheadCustomList.getListTitle();
            interfaceC3048aMo12172C.mo12271u(2132779787);
            if (listTitle != null) {
                long jM73043n = C24697a.f88182a.m73043n(interfaceC3048aMo12172C, 6);
                TextStyle textStyleM228475R0 = C72522f.f292892a.m228475R0(interfaceC3048aMo12172C, C72522f.f292893b);
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                C2711a4.m10603b(listTitle, C77028m.m241498f(C1998d1.m7349l(companion2, C42759h.m134762p(c18518c.m48343e(interfaceC3048aMo12172C, i15) + m28167c0(z14, interfaceC3048aMo12172C, (i14 >> 12) & 14)), c18518c.m48120B5(interfaceC3048aMo12172C, i15)), false, v.f34134d, 1, null), jM73043n, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyleM228475R0, interfaceC3048a2, 0, 0, 65528);
                interfaceC3048aMo12172C = interfaceC3048a2;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(2132804733);
            Iterator<T> it = eGDSTeamTypeaheadCustomList.m73057f().iterator();
            while (it.hasNext()) {
                int i16 = i14 << 6;
                m28174j(eGDSTeamTypeaheadCustomList, (EGDSTeamTypeaheadCustomListItem) it.next(), c24702f, z14, function1, function12, interfaceC3048aMo12172C, ((i14 >> 3) & 7168) | 584 | (57344 & i16) | (i16 & 458752));
            }
            InterfaceC3048a interfaceC3048a3 = interfaceC3048aMo12172C;
            interfaceC3048a3.mo12262r();
            interfaceC3048a3.mo12244l();
        }
        InterfaceC3048a interfaceC3048a4 = interfaceC3048aMo12172C;
        interfaceC3048a4.mo12262r();
        interfaceC3048a4.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a4.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new w(list, c24702f, function1, function12, z14, i14));
        }
    }

    /* renamed from: j */
    public static final void m28174j(EGDSTeamTypeaheadCustomList eGDSTeamTypeaheadCustomList, EGDSTeamTypeaheadCustomListItem eGDSTeamTypeaheadCustomListItem, C24702f c24702f, boolean z14, Function1<? super InterfaceC24699c, Unit> function1, Function1<? super InterfaceC24699c, Unit> function12, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-516530757);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-516530757, i14, -1, "com.expediagroup.egds.components.search_experience.composables.ListItems (EGDSTeamTypeaheadCustom.kt:1160)");
        }
        int listItemIcon = eGDSTeamTypeaheadCustomList.getListItemIcon();
        EnumC59867a listItemIconSize = eGDSTeamTypeaheadCustomList.getListItemIconSize();
        String listItemIconContentDescription = eGDSTeamTypeaheadCustomList.getListItemIconContentDescription();
        View view = (View) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
        Modifier.Companion companion = Modifier.INSTANCE;
        InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
        InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
        InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
        kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
        InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
        C18429g.m45916c(null, null, false, false, false, new x(function1, eGDSTeamTypeaheadCustomListItem, view, c24702f), C76975c.m241308e(985905962, true, new y(z14, eGDSTeamTypeaheadCustomListItem, listItemIcon, listItemIconSize, listItemIconContentDescription), interfaceC3048aMo12172C, 54), interfaceC3048a2, 1572864, 31);
        interfaceC3048a2.mo12271u(-1126140631);
        if (eGDSTeamTypeaheadCustomListItem.getHasDeleteButton()) {
            C2797q1.m11118a(new z(function12, eGDSTeamTypeaheadCustomListItem), c2024l.mo7508d(companion, companion2.m12803f()), false, null, C76975c.m241308e(-1334047202, true, new a0(eGDSTeamTypeaheadCustomListItem), interfaceC3048a2, 54), interfaceC3048a2, 24576, 12);
            interfaceC3048a2 = interfaceC3048a2;
        }
        interfaceC3048a2.mo12262r();
        interfaceC3048a2.mo12244l();
        Iterator<T> it = eGDSTeamTypeaheadCustomListItem.m73065h().iterator();
        while (it.hasNext()) {
            int i15 = i14 >> 3;
            m28177m((EGDSTeamTypeaheadCustomNestedListItem) it.next(), c24702f, z14, function1, interfaceC3048a2, (i15 & 896) | 64 | (i15 & 7168));
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b0(eGDSTeamTypeaheadCustomList, eGDSTeamTypeaheadCustomListItem, c24702f, z14, function1, function12, i14));
        }
    }

    /* renamed from: k */
    public static final void m28175k(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-35415803);
        int i15 = (i14 & 14) == 0 ? (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14 : i14;
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-35415803, i15, -1, "com.expediagroup.egds.components.search_experience.composables.LoadingContent (EGDSTeamTypeaheadCustom.kt:1043)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "TeamTypeaheadLoadingContent");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            interfaceC3048aMo12172C.mo12271u(-1647104216);
            for (int i16 = 0; i16 < 3; i16++) {
                Modifier.Companion companion2 = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i17 = C18518c.f60318b;
                Modifier modifierM7349l = C1998d1.m7349l(companion2, C42759h.m134762p(c18518c.m48343e(interfaceC3048aMo12172C, i17) + m28167c0(z14, interfaceC3048aMo12172C, i15 & 14)), c18518c.m48128C5(interfaceC3048aMo12172C, i17));
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7349l);
                InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
                kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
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
            interfaceC53450i2Mo12181F.mo12535a(new c0(z14, i14));
        }
    }

    /* renamed from: l */
    public static final void m28176l(String str, boolean z14, kotlin.jvm.functions.Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        kotlin.jvm.functions.Function0<Unit> function02;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1707680455);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i15 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function02 = function0;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1707680455, i15, -1, "com.expediagroup.egds.components.search_experience.composables.MyLocationItem (EGDSTeamTypeaheadCustom.kt:828)");
            }
            function02 = function0;
            C18429g.m45916c(C3519q2.m15206a(Modifier.INSTANCE, "TeamTypeaheadMyLocation"), null, false, false, false, function02, C76975c.m241308e(1351353444, true, new d0(z14, str), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i15 << 9) & 458752) | 1572870, 30);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new e0(str, z14, function02, i14));
        }
    }

    /* renamed from: m */
    public static final void m28177m(EGDSTeamTypeaheadCustomNestedListItem eGDSTeamTypeaheadCustomNestedListItem, C24702f c24702f, boolean z14, Function1<? super InterfaceC24699c, Unit> function1, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(896148778);
        if (C3049b.m12463J()) {
            i15 = i14;
            C3049b.m12472S(896148778, i15, -1, "com.expediagroup.egds.components.search_experience.composables.NestedListItems (EGDSTeamTypeaheadCustom.kt:1269)");
        } else {
            i15 = i14;
        }
        View view = (View) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
        Modifier.Companion companion = Modifier.INSTANCE;
        InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
        InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
        kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
        C18429g.m45916c(null, null, false, false, false, new f0(function1, eGDSTeamTypeaheadCustomNestedListItem, view, c24702f), C76975c.m241308e(1845386811, true, new g0(z14, eGDSTeamTypeaheadCustomNestedListItem), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572864, 31);
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new h0(eGDSTeamTypeaheadCustomNestedListItem, c24702f, z14, function1, i15));
        }
    }

    /* renamed from: n */
    public static final void m28178n(kotlin.jvm.functions.Function0<Unit> function0, String str, String str2, Function1<? super String, Unit> function1, EGDSTeamTypeaheadCustomDefaultAttributes eGDSTeamTypeaheadCustomDefaultAttributes, boolean z14, List<EGDSTeamTypeaheadCustomList> list, List<EGDSTeamTypeaheadCustomList> list2, kotlin.jvm.functions.Function0<Unit> function02, Function1<? super InterfaceC24699c, Unit> function12, Function1<? super InterfaceC24699c, Unit> function13, boolean z15, boolean z16, C24702f c24702f, boolean z17, String str3, Function2<? super InterfaceC24699c, ? super Integer, Unit> function2, boolean z18, boolean z19, InterfaceC3048a interfaceC3048a, int i14, int i15, int i16) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(497911714);
        boolean z24 = (i16 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? true : z17;
        if (C3049b.m12463J()) {
            C3049b.m12472S(497911714, i14, i15, "com.expediagroup.egds.components.search_experience.composables.SheetContent (EGDSTeamTypeaheadCustom.kt:496)");
        }
        Modifier.Companion companion = Modifier.INSTANCE;
        Modifier modifierM6778d = C1882e.m6778d(companion, ((EGDSColorTheme) interfaceC3048aMo12172C.mo12231e(C21585p.m63423d())).getSurface(), null, 2, null);
        C2008g c2008g = C2008g.f10113a;
        C2008g.m mVarM7427h = c2008g.m7427h();
        InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6778d);
        InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
        kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
        Modifier modifierM6778d2 = C1882e.m6778d(companion, C24697a.f88182a.m73044o(interfaceC3048aMo12172C, 6), null, 2, null);
        InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
        int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6778d2);
        kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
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
        C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
        if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
            interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
            interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
        }
        C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
        if (z19) {
            interfaceC3048aMo12172C.mo12271u(-1832326368);
            C29279h.m87161b(new AbstractC54976y.a(m28160Y(interfaceC3048aMo12172C, 0) ? EnumC54973v.f217488e : EnumC54973v.f217489f), EnumC54971t.f217476f, function0, null, null, null, null, false, str, null, null, null, null, interfaceC3048aMo12172C, AbstractC54976y.a.f217507d | 48 | ((i14 << 6) & 896) | ((i14 << 21) & 234881024), 0, 7928);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12262r();
        } else {
            interfaceC3048aMo12172C.mo12271u(-1831808947);
            C29275d.m87111b(new EGDSToolBarAttributes(EnumC54975x.f217496e, new EGDSToolBarNavigationItem(EnumC54971t.f217476f, null, false, str, function0, 6, null), null, null, 12, null), null, null, interfaceC3048aMo12172C, 0, 6);
            interfaceC3048aMo12172C.mo12262r();
        }
        int i17 = i15 >> 3;
        boolean z25 = z24;
        m28187w(str2, function1, eGDSTeamTypeaheadCustomDefaultAttributes.getInputPlaceholder(), z14, str3, z25, function2, z19, interfaceC3048aMo12172C, ((i14 >> 6) & 7294) | (57344 & i17) | ((i15 << 3) & 458752) | (i15 & 3670016) | (i17 & 29360128), 0);
        interfaceC3048aMo12172C.mo12244l();
        int i18 = i14 >> 9;
        int i19 = i15 << 21;
        InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
        m28179o(list, eGDSTeamTypeaheadCustomDefaultAttributes, list2, str2, c24702f, function02, function12, function13, z15, z16, z18, z19, interfaceC3048a2, (234881024 & i19) | (i18 & 3670016) | (i18 & 112) | 33288 | ((i14 << 3) & 7168) | (i18 & 458752) | (i19 & 29360128) | (1879048192 & i19), (i15 >> 21) & WebSocketProtocol.PAYLOAD_SHORT, 0);
        interfaceC3048a2.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new i0(function0, str, str2, function1, eGDSTeamTypeaheadCustomDefaultAttributes, z14, list, list2, function02, function12, function13, z15, z16, c24702f, z25, str3, function2, z18, z19, i14, i15, i16));
        }
    }

    /* renamed from: o */
    public static final void m28179o(@NotNull List<EGDSTeamTypeaheadCustomList> items, @NotNull EGDSTeamTypeaheadCustomDefaultAttributes defaultAttributes, @NotNull List<EGDSTeamTypeaheadCustomList> defaultItems, @NotNull String inputText, C24702f c24702f, kotlin.jvm.functions.Function0<Unit> function0, Function1<? super InterfaceC24699c, Unit> function1, Function1<? super InterfaceC24699c, Unit> function12, boolean z14, boolean z15, boolean z16, boolean z17, InterfaceC3048a interfaceC3048a, int i14, int i15, int i16) {
        int i17;
        int i18;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(defaultAttributes, "defaultAttributes");
        Intrinsics.checkNotNullParameter(defaultItems, "defaultItems");
        Intrinsics.checkNotNullParameter(inputText, "inputText");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(801826398);
        kotlin.jvm.functions.Function0<Unit> function02 = (i16 & 32) != 0 ? null : function0;
        Function1<? super InterfaceC24699c, Unit> function13 = (i16 & 64) != 0 ? j0.f33970d : function1;
        Function1<? super InterfaceC24699c, Unit> function14 = (i16 & 128) != 0 ? k0.f33976d : function12;
        boolean z18 = (i16 & 256) != 0 ? false : z14;
        boolean z19 = (i16 & 512) != 0 ? false : z15;
        boolean z24 = (i16 & 1024) != 0 ? true : z16;
        if (C3049b.m12463J()) {
            i17 = i14;
            i18 = i15;
            C3049b.m12472S(801826398, i17, i18, "com.expediagroup.egds.components.search_experience.composables.Typeahead (EGDSTeamTypeaheadCustom.kt:566)");
        } else {
            i17 = i14;
            i18 = i15;
        }
        Modifier.Companion companion = Modifier.INSTANCE;
        C6475g c6475g = C6475g.f34182a;
        Modifier modifierM7566a = C2043r1.m7566a(companion, c6475g.m28204b(), c6475g.m28203a());
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7566a);
        InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
        kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
        interfaceC3048aMo12172C.mo12197N(-270267587);
        interfaceC3048aMo12172C.mo12197N(-3687241);
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion3.m12453a()) {
            objMo12199O = new C3673l0();
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        interfaceC3048aMo12172C.mo12221Z();
        C3673l0 c3673l0 = (C3673l0) objMo12199O;
        interfaceC3048aMo12172C.mo12197N(-3687241);
        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
        if (objMo12199O2 == companion3.m12453a()) {
            objMo12199O2 = new ConstraintLayoutScope();
            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
        }
        interfaceC3048aMo12172C.mo12221Z();
        ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O2;
        interfaceC3048aMo12172C.mo12197N(-3687241);
        Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
        if (objMo12199O3 == companion3.m12453a()) {
            objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
            interfaceC3048aMo12172C.mo12187I(objMo12199O3);
        }
        interfaceC3048aMo12172C.mo12221Z();
        Pair<InterfaceC3321k0, kotlin.jvm.functions.Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O3, c3673l0, interfaceC3048aMo12172C, 4544);
        boolean z25 = z19;
        C3297c0.m13978a(C77028m.m241498f(companion, false, new n0(c3673l0), 1, null), C76975c.m241305b(interfaceC3048aMo12172C, -819894182, true, new o0(constraintLayoutScope, 0, pairM15574j.m122968b(), z17, c24702f, defaultAttributes, z18, i17, function02, items, defaultItems, function13, function14, z19, inputText, z24)), pairM15574j.m122967a(), interfaceC3048aMo12172C, 48, 0);
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new m0(items, defaultAttributes, defaultItems, inputText, c24702f, function02, function13, function14, z18, z25, z24, z17, i14, i18, i16));
        }
    }

    /* renamed from: p */
    public static final void m28180p(List<EGDSTeamTypeaheadCustomList> list, List<EGDSTeamTypeaheadCustomList> list2, Function1<? super InterfaceC24699c, Unit> function1, Function1<? super InterfaceC24699c, Unit> function12, boolean z14, String str, EmptyResultAttributes emptyResultAttributes, C24702f c24702f, boolean z15, boolean z16, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-175041496);
        boolean z17 = (i15 & 16) != 0 ? false : z14;
        String str2 = (i15 & 32) != 0 ? "" : str;
        EmptyResultAttributes emptyResultAttributes2 = (i15 & 64) != 0 ? null : emptyResultAttributes;
        boolean z18 = (i15 & 256) != 0 ? true : z15;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-175041496, i14, -1, "com.expediagroup.egds.components.search_experience.composables.TypeaheadContent (EGDSTeamTypeaheadCustom.kt:931)");
        }
        if (z17) {
            interfaceC3048aMo12172C.mo12271u(1572212659);
            m28175k(z16, interfaceC3048aMo12172C, (i14 >> 27) & 14);
            interfaceC3048aMo12172C.mo12262r();
        } else {
            interfaceC3048aMo12172C.mo12271u(1572344130);
            if (list.isEmpty() && list2.isEmpty()) {
                interfaceC3048aMo12172C.mo12271u(1572331265);
                m28171g(str2.length() == 0, emptyResultAttributes2, z16, interfaceC3048aMo12172C, ((i14 >> 15) & 112) | ((i14 >> 21) & 896));
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1572505392);
                List<EGDSTeamTypeaheadCustomList> list3 = list;
                if (list3.isEmpty()) {
                    list3 = list2;
                }
                List<EGDSTeamTypeaheadCustomList> list4 = list3;
                int i16 = i14 & 896;
                m28173i(list4, c24702f, function1, function12, z16, interfaceC3048aMo12172C, i16 | 72 | (i14 & 7168) | (57344 & (i14 >> 15)));
                View view = (View) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
                Resources resources = view.getResources();
                Intrinsics.m123812g(resources);
                view.announceForAccessibility(m28153R(resources, list4));
                if (str2.length() > 0 && z18) {
                    interfaceC3048aMo12172C.mo12271u(1851861700);
                    boolean z19 = (((i16 ^ 384) > 256 && interfaceC3048aMo12172C.mo12268t(function1)) || (i14 & 384) == 256) | ((((458752 & i14) ^ 196608) > 131072 && interfaceC3048aMo12172C.mo12268t(str2)) || (i14 & 196608) == 131072);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (z19 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new p0(function1, str2);
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C18429g.m45916c(null, null, false, false, false, (kotlin.jvm.functions.Function0) objMo12199O, C76975c.m241308e(550509594, true, new q0(z16, function1, str2), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572864, 31);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new r0(list, list2, function1, function12, z17, str2, emptyResultAttributes2, c24702f, z18, z16, i14, i15));
        }
    }

    /* renamed from: q */
    public static final void m28181q(ConstraintLayoutScope constraintLayoutScope, C3662g c3662g, C3662g c3662g2, boolean z14, C24702f c24702f, String str, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Modifier modifierM15580o;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2052669596);
        boolean z15 = (i15 & 4) != 0 ? false : z14;
        String str2 = (i15 & 16) != 0 ? null : str;
        if (C3049b.m12463J()) {
            C3049b.m12472S(2052669596, i14, -1, "com.expediagroup.egds.components.search_experience.composables.TypeaheadFooter (EGDSTeamTypeaheadCustom.kt:1343)");
        }
        interfaceC3048aMo12172C.mo12271u(1162186475);
        if (m28160Y(interfaceC3048aMo12172C, 0)) {
            modifierM15580o = constraintLayoutScope.m15580o(Modifier.INSTANCE, c3662g, u0.f34133d);
        } else {
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(1162189494);
            boolean z16 = (((i14 & 896) ^ 384) > 256 && interfaceC3048aMo12172C.mo12268t(c3662g2)) || (i14 & 384) == 256;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z16 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new t0(c3662g2);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            modifierM15580o = constraintLayoutScope.m15580o(companion, c3662g, (Function1) objMo12199O);
        }
        interfaceC3048aMo12172C.mo12262r();
        C18518c c18518c = C18518c.f60317a;
        int i16 = C18518c.f60318b;
        RoundedCornerShape roundedCornerShapeM8722f = C2329e.m8722f(c18518c.m48294X3(interfaceC3048aMo12172C, i16), c18518c.m48294X3(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 12, null);
        Modifier modifierM6777c = C1882e.m6777c(C3091s.m12877b(Modifier.INSTANCE, C18526k.f60332a.m48612e(interfaceC3048aMo12172C, C18526k.f60333b).getElevation(), roundedCornerShapeM8722f, true, 0L, 0L, 24, null), C24697a.f88182a.m73031b(interfaceC3048aMo12172C, 6), roundedCornerShapeM8722f);
        interfaceC3048aMo12172C.mo12271u(1162212650);
        InterfaceC2006f1 interfaceC2006f1M7340c = C1998d1.m7340c(0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 1, null);
        interfaceC3048aMo12172C.mo12262r();
        InterfaceC3070c.b bVarM12807j = InterfaceC3070c.INSTANCE.m12807j();
        Modifier modifierM7573h = C2043r1.m7573h(modifierM15580o, 0.0f, 1, null);
        if (z15) {
            modifierM7573h = C1998d1.m7347j(modifierM7573h.then(modifierM6777c), interfaceC2006f1M7340c);
        }
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12807j, interfaceC3048aMo12172C, 48);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
        InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
        kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
        m28182r(c24702f, z15, str2, interfaceC3048aMo12172C, ((i14 >> 6) & 112) | 8 | ((i14 >> 9) & 896), 0);
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new s0(constraintLayoutScope, c3662g, c3662g2, z15, c24702f, str2, i14, i15));
        }
    }

    /* renamed from: r */
    public static final void m28182r(C24702f c24702f, boolean z14, String str, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-370962538);
        if ((i15 & 2) != 0) {
            z14 = false;
        }
        String str2 = (i15 & 4) != 0 ? null : str;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-370962538, i14, -1, "com.expediagroup.egds.components.search_experience.composables.TypeaheadFooterContent (EGDSTeamTypeaheadCustom.kt:796)");
        }
        interfaceC3048aMo12172C.mo12271u(431348686);
        if (z14) {
            int i16 = C18376R.drawable.mark__google_logo;
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            C18430g0.m45932a(i16, FocusableKt.m6657c(C3519q2.m15206a(C2043r1.m7574i(C1998d1.m7350m(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i17), 0.0f, 2, null), C42759h.m134762p(c18518c.m48314a2(interfaceC3048aMo12172C, i17) * m28158W(interfaceC3048aMo12172C, 0))), "TeamTypeaheadGoogleLogo"), true, null, 2, null), str2, interfaceC3048aMo12172C, i14 & 896, 0);
        }
        String str3 = str2;
        interfaceC3048aMo12172C.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new v0(c24702f, z14, str3, i14, i15));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0186  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m28183s(java.lang.String r29, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r30, java.lang.String r31, boolean r32, boolean r33, java.lang.String r34, kotlin.jvm.functions.Function2<? super ef3.InterfaceC24699c, ? super java.lang.Integer, kotlin.Unit> r35, androidx.compose.runtime.InterfaceC3048a r36, int r37, int r38) {
        /*
            Method dump skipped, instructions count: 756
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C6474f.m28183s(java.lang.String, kotlin.jvm.functions.Function1, java.lang.String, boolean, boolean, java.lang.String, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: t */
    public static final TextFieldValue m28184t(InterfaceC53449i1<TextFieldValue> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: u */
    public static final void m28185u(InterfaceC53449i1<TextFieldValue> interfaceC53449i1, TextFieldValue textFieldValue) {
        interfaceC53449i1.setValue(textFieldValue);
    }

    /* renamed from: v */
    public static final void m28186v(ConstraintLayoutScope constraintLayoutScope, C3662g c3662g, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1146528890);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(constraintLayoutScope) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c3662g) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1146528890, i15, -1, "com.expediagroup.egds.components.search_experience.composables.TypeaheadInputDivider (EGDSTeamTypeaheadCustom.kt:1324)");
            }
            BoxKt.m7200a(C2043r1.m7573h(C2043r1.m7574i(C1882e.m6778d(constraintLayoutScope.m15580o(Modifier.INSTANCE, c3662g, f1.f33885d), C24697a.f88182a.m73045p(interfaceC3048aMo12172C, 6), null, 2, null), C18518c.f60317a.m48241Q6(interfaceC3048aMo12172C, C18518c.f60318b)), 0.0f, 1, null), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new g1(constraintLayoutScope, c3662g, i14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0129  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m28187w(java.lang.String r26, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r27, java.lang.String r28, boolean r29, java.lang.String r30, boolean r31, kotlin.jvm.functions.Function2<? super ef3.InterfaceC24699c, ? super java.lang.Integer, kotlin.Unit> r32, boolean r33, androidx.compose.runtime.InterfaceC3048a r34, int r35, int r36) {
        /*
            Method dump skipped, instructions count: 580
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C6474f.m28187w(java.lang.String, kotlin.jvm.functions.Function1, java.lang.String, boolean, java.lang.String, boolean, kotlin.jvm.functions.Function2, boolean, androidx.compose.runtime.a, int, int):void");
    }
}
