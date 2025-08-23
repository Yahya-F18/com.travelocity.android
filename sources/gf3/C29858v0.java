package gf3;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.widget.Toast;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.material3.C2922a0;
import androidx.compose.material3.C2926b0;
import androidx.compose.material3.C3017z0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.focus.InterfaceC3127m;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.media3.exoplayer.InterfaceC4371k;
import androidx.media3.exoplayer.source.C4426d;
import androidx.media3.exoplayer.source.InterfaceC4434l;
import androidx.media3.p022ui.PlayerView;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4147w;
import androidx.view.InterfaceC4149x;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import com.expedia.bookings.data.SuggestionResultType;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.sponsored_content.C18512R;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18526k;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import du3.C23268a;
import gb3.C29279h;
import gf3.C29858v0;
import hf3.C32050j;
import if3.C34199b;
import if3.InterfaceC34202e;
import java.util.List;
import jf3.AbstractC36591b;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53473n2;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53439g1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import lf3.AbstractC43826c;
import lf3.C43838o;
import lf3.EGDSTeamFileConfig;
import lf3.EGDSTeamLocalPlayerStateHolder;
import lf3.EGDSTeamOverlayContentAttributes;
import lf3.EGDSTeamPlayerStateAttributes;
import lf3.EGDSTeamSingleMediaItemConfig;
import lf3.EGDSTeamSubtitleConfig;
import lf3.EGDSTeamVideoCustomPlayerAttributes;
import lf3.EGDSTeamVideoParams;
import lf3.UserInActivityConfig;
import md3.AbstractC52073a;
import mf3.C52189a;
import nd3.AbstractC54976y;
import nd3.EnumC54971t;
import nd3.EnumC54973v;
import okhttp3.internal.http.StatusLine;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p163d.C21020d;
import p200e5.C24023t;
import p396l2.C42759h;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p723x0.C81225c;
import pc3.EnumC59867a;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import xv3.C84086k;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;

/* compiled from: EGDSTeamVideoCustom.kt */
@Metadata(m122959d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a¶\u0001\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2#\b\u0002\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\f2#\b\u0002\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00110\f2#\b\u0002\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00110\fH\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001aÂ\u0001\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2#\b\u0002\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\f2#\b\u0002\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00110\f2#\b\u0002\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00110\fH\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001aÖ\u0001\u0010!\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2#\b\u0002\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\f2#\b\u0002\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00110\f2#\b\u0002\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00110\f2\u0012\b\u0002\u0010 \u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u001fH\u0007¢\u0006\u0004\b!\u0010\"\u001a»\u0001\u0010&\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u001b2#\b\u0002\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00110\f2#\b\u0002\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00110\f2\u0012\b\u0002\u0010 \u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u001f2\b\b\u0002\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b&\u0010'\u001a\u0097\u0001\u0010+\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\n2#\b\u0002\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00110\f2#\b\u0002\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00110\fH\u0003¢\u0006\u0004\b+\u0010,\u001a/\u00103\u001a\u00020\u0011*\u00020\u00002\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/2\n\b\u0002\u00102\u001a\u0004\u0018\u000101H\u0003¢\u0006\u0004\b3\u00104\u001a^\u0010;\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u00020\n2\u0006\u00108\u001a\u0002052\b\u0010:\u001a\u0004\u0018\u0001092#\b\u0002\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00110\fH\u0003¢\u0006\u0004\b;\u0010<\u001aH\u0010=\u001a\u00020\u0004*\u00020\u00042#\b\u0002\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00110\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b=\u0010>\u001a[\u0010F\u001a\u00020\u00112\u0006\u0010?\u001a\u00020/2\b\u0010@\u001a\u0004\u0018\u0001012\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00110A2\u0014\u0010C\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u000101\u0012\u0004\u0012\u00020\u00110\f2\u0014\u0010E\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010D\u0012\u0004\u0012\u00020\u00110\fH\u0003¢\u0006\u0004\bF\u0010G\u001a[\u0010J\u001a\u00020\u00112\u0006\u0010?\u001a\u00020/2\b\u0010@\u001a\u0004\u0018\u0001012\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00110A2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00110A2\u0014\u0010E\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010D\u0012\u0004\u0012\u00020\u00110\f2\u0006\u0010I\u001a\u00020\nH\u0003¢\u0006\u0004\bJ\u0010K\u001aK\u0010O\u001a\u00020\u00112\f\u0010M\u001a\b\u0012\u0004\u0012\u0002010L2\b\u0010@\u001a\u0004\u0018\u0001012\f\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00110A2\u0014\u0010C\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u000101\u0012\u0004\u0012\u00020\u00110\fH\u0003¢\u0006\u0004\bO\u0010P\u001a7\u0010S\u001a\u00020\u00112\b\u0010Q\u001a\u0004\u0018\u0001012\u0006\u0010R\u001a\u00020\n2\u0014\u0010C\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u000101\u0012\u0004\u0012\u00020\u00110\fH\u0003¢\u0006\u0004\bS\u0010T¨\u0006b²\u0006\f\u0010V\u001a\u00020U8\nX\u008a\u0084\u0002²\u0006\u000e\u0010W\u001a\u00020\n8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010*\u001a\u00020\n8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010Y\u001a\u00020X8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010Z\u001a\u0002058\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010[\u001a\u0002058\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\\\u001a\u0002058\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010]\u001a\u0002058\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010^\u001a\u0002058\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010@\u001a\u0004\u0018\u0001018\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010_\u001a\u00020\n8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010a\u001a\u00020`8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010I\u001a\u00020\n8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/media3/exoplayer/k;", "player", "Llf3/q;", "videoPlayerAttributes", "Landroidx/compose/ui/Modifier;", "modifier", "Llf3/r;", "videoParams", "Llf3/f;", "overlayContentAttributes", "", "configureClickEvent", "Lkotlin/Function1;", "Landroidx/lifecycle/q$a;", "Lkotlin/ParameterName;", "name", "event", "", "lifecycleEvent", "Ljf3/b;", "action", "interactionAction", "Llf3/k;", "playerStateAttributes", "onPlayerViewDisposed", "Y", "(Landroidx/media3/exoplayer/k;Llf3/q;Landroidx/compose/ui/Modifier;Llf3/r;Llf3/f;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Llf3/s;", "userInActivityConfig", "a0", "(Landroidx/media3/exoplayer/k;Llf3/q;Landroidx/compose/ui/Modifier;Llf3/r;Llf3/f;ZLlf3/s;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Law3/i0;", "externalEventFlow", "b0", "(Landroidx/media3/exoplayer/k;Llf3/q;Landroidx/compose/ui/Modifier;Llf3/r;Llf3/f;ZLlf3/s;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Law3/i0;Landroidx/compose/runtime/a;III)V", "userInactivityConfig", "Lif3/e;", "lifecycleObserverFactory", "Z", "(Landroidx/media3/exoplayer/k;Llf3/q;Landroidx/compose/ui/Modifier;Llf3/r;Llf3/f;ZLlf3/s;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Law3/i0;Lif3/e;Landroidx/compose/runtime/a;III)V", "Llf3/e;", "controlElementTokenHolder", "areControlsVisible", "c1", "(Landroidx/media3/exoplayer/k;Llf3/q;Landroidx/compose/ui/Modifier;Llf3/f;ZLlf3/e;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", C20312i.a.f69502e, "Llf3/l;", "singleMediaItemConfig", "Llf3/p;", "egdsSubtitleConfig", "W0", "(Landroidx/media3/exoplayer/k;Ljava/lang/String;Llf3/l;Llf3/p;Landroidx/compose/runtime/a;II)V", "", "resizableMode", "showPlayerController", "showBuffering", "", ImageElement.JSON_PROPERTY_ASPECT_RATIO, "g1", "(Landroidx/media3/exoplayer/k;IZILjava/lang/Float;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "N1", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "mediaItemConfig", "selectedSubtitleConfig", "Lkotlin/Function0;", "onDismissRequest", "onSubtitleConfigSelected", "Llf3/d;", "onTranscriptDownloadRequested", "s1", "(Llf3/l;Llf3/p;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "onClosedCaptionsClick", "shouldFocusCloseCaptioningRow", "m1", "(Llf3/l;Llf3/p;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/a;I)V", "", "subtitleConfigs", "onBackArrowClick", "V", "(Ljava/util/List;Llf3/p;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "subtitleConfig", "isSelected", "Y0", "(Llf3/p;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Landroidx/lifecycle/x;", "lifecycleOwner", "isPlayerPlaying", "", "resetControlHideTimer", "prevExternalEventHashCode", "playPauseTokenElement", "volumeControlTokenElement", "expandCollapseTokenElement", "closedCaptionTokenElement", "showVideoSettingsBottomSheet", "Lgf3/v1;", "uiContentState", "sponsored-content_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gf3.v0 */
/* loaded from: classes6.dex */
public final class C29858v0 {

    /* compiled from: EGDSTeamVideoCustom.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gf3.v0$a */
    public static final class a implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSTeamSubtitleConfig f111325d;

        /* renamed from: e */
        public final /* synthetic */ Function1<EGDSTeamSubtitleConfig, Unit> f111326e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(EGDSTeamSubtitleConfig eGDSTeamSubtitleConfig, Function1<? super EGDSTeamSubtitleConfig, Unit> function1) {
            this.f111325d = eGDSTeamSubtitleConfig;
            this.f111326e = function1;
        }

        /* renamed from: a */
        public final void m89041a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1979069098, i14, -1, "com.expediagroup.egds.components.sponsored_content.composables.video.ClosedCaptionOptions.<anonymous>.<anonymous>.<anonymous> (EGDSTeamVideoCustom.kt:817)");
            }
            C29858v0.m88960Y0(null, this.f111325d == null, this.f111326e, interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m89041a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: gf3.v0$b */
    public static final class b extends Lambda implements Function1 {

        /* renamed from: d */
        public static final b f111327d = new b();

        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke((EGDSTeamSubtitleConfig) obj);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Void invoke(EGDSTeamSubtitleConfig eGDSTeamSubtitleConfig) {
            return null;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: gf3.v0$c */
    public static final class c extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ Function1 f111328d;

        /* renamed from: e */
        public final /* synthetic */ List f111329e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Function1 function1, List list) {
            super(1);
            this.f111328d = function1;
            this.f111329e = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Object invoke(int i14) {
            return this.f111328d.invoke(this.f111329e.get(i14));
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: gf3.v0$d */
    public static final class d extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List f111330d;

        /* renamed from: e */
        public final /* synthetic */ EGDSTeamSubtitleConfig f111331e;

        /* renamed from: f */
        public final /* synthetic */ Function1 f111332f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(List list, EGDSTeamSubtitleConfig eGDSTeamSubtitleConfig, Function1 function1) {
            super(4);
            this.f111330d = list;
            this.f111331e = eGDSTeamSubtitleConfig;
            this.f111332f = function1;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) throws Resources.NotFoundException {
            invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2082c interfaceC2082c, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
            int i16;
            if ((i15 & 6) == 0) {
                i16 = (interfaceC3048a.mo12268t(interfaceC2082c) ? 4 : 2) | i15;
            } else {
                i16 = i15;
            }
            if ((i15 & 48) == 0) {
                i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i16 & 147) == 146 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-632812321, i16, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
            }
            EGDSTeamSubtitleConfig eGDSTeamSubtitleConfig = (EGDSTeamSubtitleConfig) this.f111330d.get(i14);
            interfaceC3048a.mo12271u(-65158113);
            C29858v0.m88960Y0(eGDSTeamSubtitleConfig, Intrinsics.m123810e(eGDSTeamSubtitleConfig, this.f111331e), this.f111332f, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTeamVideoCustom.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.sponsored_content.composables.video.EGDSTeamVideoCustomKt$EGDSTeamVideoCustom$19$1", m123675f = "EGDSTeamVideoCustom.kt", m123676l = {298}, m123677m = "invokeSuspend")
    /* renamed from: gf3.v0$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f111333d;

        /* renamed from: e */
        public final /* synthetic */ UserInActivityConfig f111334e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC4371k f111335f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f111336g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(UserInActivityConfig userInActivityConfig, InterfaceC4371k interfaceC4371k, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f111334e = userInActivityConfig;
            this.f111335f = interfaceC4371k;
            this.f111336g = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f111334e, this.f111335f, this.f111336g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f111333d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                long controlButtonInactivityTime = this.f111334e.getControlButtonInactivityTime();
                this.f111333d = 1;
                if (C84143y0.m264760b(controlButtonInactivityTime, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            if (this.f111335f.mo70615F() || this.f111335f.mo20974g0() == 2) {
                C29858v0.m89027v0(this.f111336g, false);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EGDSTeamVideoCustom.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gf3.v0$f */
    public /* synthetic */ class f extends FunctionReferenceImpl implements Function1<AbstractC36591b, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC4371k f111337d;

        /* renamed from: e */
        public final /* synthetic */ EGDSTeamLocalPlayerStateHolder f111338e;

        /* renamed from: f */
        public final /* synthetic */ UserInActivityConfig f111339f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC36591b, Unit> f111340g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f111341h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53434f1 f111342i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53434f1 f111343j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53434f1 f111344k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC53434f1 f111345l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f111346m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f111347n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC53439g1 f111348o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(InterfaceC4371k interfaceC4371k, EGDSTeamLocalPlayerStateHolder eGDSTeamLocalPlayerStateHolder, UserInActivityConfig userInActivityConfig, Function1<? super AbstractC36591b, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC53434f1 interfaceC53434f13, InterfaceC53434f1 interfaceC53434f14, InterfaceC53449i1<Boolean> interfaceC53449i12, InterfaceC53449i1<Boolean> interfaceC53449i13, InterfaceC53439g1 interfaceC53439g1) {
            super(1, Intrinsics.Kotlin.class, "handlePlayerInteractionAction", "EGDSTeamVideoCustom$handlePlayerInteractionAction(Landroidx/media3/exoplayer/ExoPlayer;Lcom/expediagroup/egds/components/sponsored_content/model/video/EGDSTeamLocalPlayerStateHolder;Lcom/expediagroup/egds/components/sponsored_content/model/video/UserInActivityConfig;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableIntState;Landroidx/compose/runtime/MutableIntState;Landroidx/compose/runtime/MutableIntState;Landroidx/compose/runtime/MutableIntState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableLongState;Lcom/expediagroup/egds/components/sponsored_content/model/EGDSTeamInteractionAction;)V", 0);
            this.f111337d = interfaceC4371k;
            this.f111338e = eGDSTeamLocalPlayerStateHolder;
            this.f111339f = userInActivityConfig;
            this.f111340g = function1;
            this.f111341h = interfaceC53449i1;
            this.f111342i = interfaceC53434f1;
            this.f111343j = interfaceC53434f12;
            this.f111344k = interfaceC53434f13;
            this.f111345l = interfaceC53434f14;
            this.f111346m = interfaceC53449i12;
            this.f111347n = interfaceC53449i13;
            this.f111348o = interfaceC53439g1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC36591b abstractC36591b) {
            m89042r(abstractC36591b);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m89042r(AbstractC36591b p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            C29858v0.m88970c0(this.f111337d, this.f111338e, this.f111339f, this.f111340g, this.f111341h, this.f111342i, this.f111343j, this.f111344k, this.f111345l, this.f111346m, this.f111347n, this.f111348o, p04);
        }
    }

    /* compiled from: EGDSTeamVideoCustom.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.sponsored_content.composables.video.EGDSTeamVideoCustomKt$EGDSTeamVideoCustom$26$1", m123675f = "EGDSTeamVideoCustom.kt", m123676l = {StatusLine.HTTP_MISDIRECTED_REQUEST}, m123677m = "invokeSuspend")
    /* renamed from: gf3.v0$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f111349d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC5605i0<AbstractC36591b> f111350e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53434f1 f111351f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC4371k f111352g;

        /* renamed from: h */
        public final /* synthetic */ EGDSTeamLocalPlayerStateHolder f111353h;

        /* renamed from: i */
        public final /* synthetic */ UserInActivityConfig f111354i;

        /* renamed from: j */
        public final /* synthetic */ Function1<AbstractC36591b, Unit> f111355j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f111356k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC53434f1 f111357l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC53434f1 f111358m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC53434f1 f111359n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC53434f1 f111360o;

        /* renamed from: p */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f111361p;

        /* renamed from: q */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f111362q;

        /* renamed from: r */
        public final /* synthetic */ InterfaceC53439g1 f111363r;

        /* compiled from: EGDSTeamVideoCustom.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: gf3.v0$g$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53434f1 f111364d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC4371k f111365e;

            /* renamed from: f */
            public final /* synthetic */ EGDSTeamLocalPlayerStateHolder f111366f;

            /* renamed from: g */
            public final /* synthetic */ UserInActivityConfig f111367g;

            /* renamed from: h */
            public final /* synthetic */ Function1<AbstractC36591b, Unit> f111368h;

            /* renamed from: i */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f111369i;

            /* renamed from: j */
            public final /* synthetic */ InterfaceC53434f1 f111370j;

            /* renamed from: k */
            public final /* synthetic */ InterfaceC53434f1 f111371k;

            /* renamed from: l */
            public final /* synthetic */ InterfaceC53434f1 f111372l;

            /* renamed from: m */
            public final /* synthetic */ InterfaceC53434f1 f111373m;

            /* renamed from: n */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f111374n;

            /* renamed from: o */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f111375o;

            /* renamed from: p */
            public final /* synthetic */ InterfaceC53439g1 f111376p;

            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC53434f1 interfaceC53434f1, InterfaceC4371k interfaceC4371k, EGDSTeamLocalPlayerStateHolder eGDSTeamLocalPlayerStateHolder, UserInActivityConfig userInActivityConfig, Function1<? super AbstractC36591b, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53434f1 interfaceC53434f12, InterfaceC53434f1 interfaceC53434f13, InterfaceC53434f1 interfaceC53434f14, InterfaceC53434f1 interfaceC53434f15, InterfaceC53449i1<Boolean> interfaceC53449i12, InterfaceC53449i1<Boolean> interfaceC53449i13, InterfaceC53439g1 interfaceC53439g1) {
                this.f111364d = interfaceC53434f1;
                this.f111365e = interfaceC4371k;
                this.f111366f = eGDSTeamLocalPlayerStateHolder;
                this.f111367g = userInActivityConfig;
                this.f111368h = function1;
                this.f111369i = interfaceC53449i1;
                this.f111370j = interfaceC53434f12;
                this.f111371k = interfaceC53434f13;
                this.f111372l = interfaceC53434f14;
                this.f111373m = interfaceC53434f15;
                this.f111374n = interfaceC53449i12;
                this.f111375o = interfaceC53449i13;
                this.f111376p = interfaceC53439g1;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC36591b abstractC36591b, Continuation<? super Unit> continuation) {
                if (abstractC36591b instanceof AbstractC36591b.OnClick) {
                    AbstractC36591b.OnClick onClick = (AbstractC36591b.OnClick) abstractC36591b;
                    if (C29858v0.m89039z0(this.f111364d) != onClick.hashCode()) {
                        C29858v0.m88897A0(this.f111364d, onClick.hashCode());
                        C29858v0.m88970c0(this.f111365e, this.f111366f, this.f111367g, this.f111368h, this.f111369i, this.f111370j, this.f111371k, this.f111372l, this.f111373m, this.f111374n, this.f111375o, this.f111376p, abstractC36591b);
                    }
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(InterfaceC5605i0<? extends AbstractC36591b> interfaceC5605i0, InterfaceC53434f1 interfaceC53434f1, InterfaceC4371k interfaceC4371k, EGDSTeamLocalPlayerStateHolder eGDSTeamLocalPlayerStateHolder, UserInActivityConfig userInActivityConfig, Function1<? super AbstractC36591b, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53434f1 interfaceC53434f12, InterfaceC53434f1 interfaceC53434f13, InterfaceC53434f1 interfaceC53434f14, InterfaceC53434f1 interfaceC53434f15, InterfaceC53449i1<Boolean> interfaceC53449i12, InterfaceC53449i1<Boolean> interfaceC53449i13, InterfaceC53439g1 interfaceC53439g1, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f111350e = interfaceC5605i0;
            this.f111351f = interfaceC53434f1;
            this.f111352g = interfaceC4371k;
            this.f111353h = eGDSTeamLocalPlayerStateHolder;
            this.f111354i = userInActivityConfig;
            this.f111355j = function1;
            this.f111356k = interfaceC53449i1;
            this.f111357l = interfaceC53434f12;
            this.f111358m = interfaceC53434f13;
            this.f111359n = interfaceC53434f14;
            this.f111360o = interfaceC53434f15;
            this.f111361p = interfaceC53449i12;
            this.f111362q = interfaceC53449i13;
            this.f111363r = interfaceC53439g1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f111350e, this.f111351f, this.f111352g, this.f111353h, this.f111354i, this.f111355j, this.f111356k, this.f111357l, this.f111358m, this.f111359n, this.f111360o, this.f111361p, this.f111362q, this.f111363r, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f111349d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<AbstractC36591b> interfaceC5605i0 = this.f111350e;
                if (interfaceC5605i0 == null) {
                    return Unit.f159932a;
                }
                a aVar = new a(this.f111351f, this.f111352g, this.f111353h, this.f111354i, this.f111355j, this.f111356k, this.f111357l, this.f111358m, this.f111359n, this.f111360o, this.f111361p, this.f111362q, this.f111363r);
                this.f111349d = 1;
                if (interfaceC5605i0.collect(aVar, this) == objM68194g) {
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
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"gf3/v0$h", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: gf3.v0$h */
    public static final class h implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ AbstractC4126q f111377a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC4147w f111378b;

        public h(AbstractC4126q abstractC4126q, InterfaceC4147w interfaceC4147w) {
            this.f111377a = abstractC4126q;
            this.f111378b = interfaceC4147w;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            this.f111377a.mo18746d(this.f111378b);
        }
    }

    /* compiled from: EGDSTeamVideoCustom.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.sponsored_content.composables.video.EGDSTeamVideoCustomKt$SingleMediaItemPlayerConfiguration$2$1", m123675f = "EGDSTeamVideoCustom.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: gf3.v0$i */
    public static final class i extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f111379d;

        /* renamed from: e */
        public /* synthetic */ Object f111380e;

        /* renamed from: f */
        public final /* synthetic */ EGDSTeamSingleMediaItemConfig f111381f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC4371k f111382g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(EGDSTeamSingleMediaItemConfig eGDSTeamSingleMediaItemConfig, InterfaceC4371k interfaceC4371k, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f111381f = eGDSTeamSingleMediaItemConfig;
            this.f111382g = interfaceC4371k;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            i iVar = new i(this.f111381f, this.f111382g, continuation);
            iVar.f111380e = obj;
            return iVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f111379d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            EGDSTeamSingleMediaItemConfig eGDSTeamSingleMediaItemConfig = this.f111381f;
            InterfaceC4371k interfaceC4371k = this.f111382g;
            if (eGDSTeamSingleMediaItemConfig.getAnalyticsListener() != null) {
                interfaceC4371k.mo20578e0(eGDSTeamSingleMediaItemConfig.getAnalyticsListener());
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((i) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EGDSTeamVideoCustom.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.sponsored_content.composables.video.EGDSTeamVideoCustomKt$SingleMediaItemPlayerConfiguration$3$1", m123675f = "EGDSTeamVideoCustom.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: gf3.v0$j */
    public static final class j extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f111383d;

        /* renamed from: e */
        public /* synthetic */ Object f111384e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC4371k f111385f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC4434l f111386g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(InterfaceC4371k interfaceC4371k, InterfaceC4434l interfaceC4434l, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f111385f = interfaceC4371k;
            this.f111386g = interfaceC4434l;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            j jVar = new j(this.f111385f, this.f111386g, continuation);
            jVar.f111384e = obj;
            return jVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f111383d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC4371k interfaceC4371k = this.f111385f;
            interfaceC4371k.mo20579k(this.f111386g, false);
            interfaceC4371k.mo20963b();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((j) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"gf3/v0$k", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: gf3.v0$k */
    public static final class k implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ PlayerView f111387a;

        /* renamed from: b */
        public final /* synthetic */ Function1 f111388b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC4371k f111389c;

        public k(PlayerView playerView, Function1 function1, InterfaceC4371k interfaceC4371k) {
            this.f111387a = playerView;
            this.f111388b = function1;
            this.f111389c = interfaceC4371k;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            this.f111387a.setPlayer(null);
            this.f111388b.invoke(new EGDSTeamPlayerStateAttributes(this.f111389c.mo20938J(), this.f111389c.mo20964b0()));
        }
    }

    /* compiled from: EGDSTeamVideoCustom.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.sponsored_content.composables.video.EGDSTeamVideoCustomKt$VideoSettingOptions$6$1", m123675f = "EGDSTeamVideoCustom.kt", m123676l = {796}, m123677m = "invokeSuspend")
    /* renamed from: gf3.v0$l */
    public static final class l extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f111390d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC3127m f111391e;

        /* renamed from: f */
        public final /* synthetic */ C3143y f111392f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(InterfaceC3127m interfaceC3127m, C3143y c3143y, Continuation<? super l> continuation) {
            super(2, continuation);
            this.f111391e = interfaceC3127m;
            this.f111392f = c3143y;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new l(this.f111391e, this.f111392f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f111390d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.f111391e.mo12901p(true);
                this.f111390d = 1;
                if (C84143y0.m264760b(100L, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            this.f111392f.m13095g();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((l) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EGDSTeamVideoCustom.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: gf3.v0$m */
    public static final class m implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3017z0 f111393d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<EnumC29859v1> f111394e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC84103o0 f111395f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f111396g;

        /* renamed from: h */
        public final /* synthetic */ EGDSTeamSingleMediaItemConfig f111397h;

        /* renamed from: i */
        public final /* synthetic */ EGDSTeamSubtitleConfig f111398i;

        /* renamed from: j */
        public final /* synthetic */ Function1<EGDSTeamFileConfig, Unit> f111399j;

        /* renamed from: k */
        public final /* synthetic */ Function1<EGDSTeamSubtitleConfig, Unit> f111400k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f111401l;

        /* compiled from: EGDSTeamVideoCustom.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: gf3.v0$m$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f111402a;

            static {
                int[] iArr = new int[EnumC29859v1.values().length];
                try {
                    iArr[EnumC29859v1.f111405d.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC29859v1.f111406e.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f111402a = iArr;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public m(C3017z0 c3017z0, InterfaceC53449i1<EnumC29859v1> interfaceC53449i1, InterfaceC84103o0 interfaceC84103o0, Function0<Unit> function0, EGDSTeamSingleMediaItemConfig eGDSTeamSingleMediaItemConfig, EGDSTeamSubtitleConfig eGDSTeamSubtitleConfig, Function1<? super EGDSTeamFileConfig, Unit> function1, Function1<? super EGDSTeamSubtitleConfig, Unit> function12, InterfaceC53449i1<Boolean> interfaceC53449i12) {
            this.f111393d = c3017z0;
            this.f111394e = interfaceC53449i1;
            this.f111395f = interfaceC84103o0;
            this.f111396g = function0;
            this.f111397h = eGDSTeamSingleMediaItemConfig;
            this.f111398i = eGDSTeamSubtitleConfig;
            this.f111399j = function1;
            this.f111400k = function12;
            this.f111401l = interfaceC53449i12;
        }

        /* renamed from: n */
        public static final Unit m89049n(InterfaceC53449i1 interfaceC53449i1, InterfaceC84103o0 interfaceC84103o0, C3017z0 c3017z0, Function0 function0) {
            int i14 = a.f111402a[C29858v0.m89031w1(interfaceC53449i1).ordinal()];
            if (i14 == 1) {
                C29858v0.m89022t1(interfaceC84103o0, c3017z0, function0);
            } else {
                if (i14 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                C29858v0.m89034x1(interfaceC53449i1, EnumC29859v1.f111405d);
            }
            return Unit.f159932a;
        }

        /* renamed from: r */
        public static final Unit m89050r(InterfaceC84103o0 interfaceC84103o0, C3017z0 c3017z0, Function0 function0) {
            C29858v0.m89022t1(interfaceC84103o0, c3017z0, function0);
            return Unit.f159932a;
        }

        /* renamed from: v */
        public static final Unit m89051v(InterfaceC53449i1 interfaceC53449i1) {
            C29858v0.m89034x1(interfaceC53449i1, EnumC29859v1.f111406e);
            return Unit.f159932a;
        }

        /* renamed from: w */
        public static final Unit m89052w(InterfaceC53449i1 interfaceC53449i1) {
            C29858v0.m89034x1(interfaceC53449i1, EnumC29859v1.f111405d);
            return Unit.f159932a;
        }

        /* renamed from: x */
        public static final Unit m89053x(Function1 function1, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, EGDSTeamSubtitleConfig eGDSTeamSubtitleConfig) {
            function1.invoke(eGDSTeamSubtitleConfig);
            C29858v0.m89040z1(interfaceC53449i1, true);
            C29858v0.m89034x1(interfaceC53449i12, EnumC29859v1.f111405d);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m89054m(interfaceC2039q, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: m */
        public final void m89054m(InterfaceC2039q ModalBottomSheet, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(ModalBottomSheet, "$this$ModalBottomSheet");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-219576515, i14, -1, "com.expediagroup.egds.components.sponsored_content.composables.video.VideoSettingsBottomSheet.<anonymous> (EGDSTeamVideoCustom.kt:643)");
            }
            boolean zM12144k = this.f111393d.m12144k();
            interfaceC3048a.mo12271u(-395938325);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f111394e) | interfaceC3048a.mo12203Q(this.f111395f) | interfaceC3048a.mo12268t(this.f111393d) | interfaceC3048a.mo12268t(this.f111396g);
            final InterfaceC53449i1<EnumC29859v1> interfaceC53449i1 = this.f111394e;
            final InterfaceC84103o0 interfaceC84103o0 = this.f111395f;
            final C3017z0 c3017z0 = this.f111393d;
            final Function0<Unit> function0 = this.f111396g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: gf3.w0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C29858v0.m.m89049n(interfaceC53449i1, interfaceC84103o0, c3017z0, function0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C21020d.m61607a(zM12144k, (Function0) objMo12199O, interfaceC3048a, 0, 0);
            int i15 = a.f111402a[C29858v0.m89031w1(this.f111394e).ordinal()];
            if (i15 == 1) {
                interfaceC3048a.mo12271u(611325160);
                EGDSTeamSingleMediaItemConfig eGDSTeamSingleMediaItemConfig = this.f111397h;
                EGDSTeamSubtitleConfig eGDSTeamSubtitleConfig = this.f111398i;
                interfaceC3048a.mo12271u(-395915939);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f111395f) | interfaceC3048a.mo12268t(this.f111393d) | interfaceC3048a.mo12268t(this.f111396g);
                final InterfaceC84103o0 interfaceC84103o02 = this.f111395f;
                final C3017z0 c3017z02 = this.f111393d;
                final Function0<Unit> function02 = this.f111396g;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: gf3.x0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C29858v0.m.m89050r(interfaceC84103o02, c3017z02, function02);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                Function0 function03 = (Function0) objMo12199O2;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-395912326);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f111394e);
                final InterfaceC53449i1<EnumC29859v1> interfaceC53449i12 = this.f111394e;
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: gf3.y0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C29858v0.m.m89051v(interfaceC53449i12);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                interfaceC3048a.mo12262r();
                C29858v0.m89001m1(eGDSTeamSingleMediaItemConfig, eGDSTeamSubtitleConfig, function03, (Function0) objMo12199O3, this.f111399j, C29858v0.m89037y1(this.f111401l), interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else {
                if (i15 != 2) {
                    interfaceC3048a.mo12271u(-395924115);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(612039152);
                List<EGDSTeamSubtitleConfig> listM137706e = this.f111397h.m137706e();
                if (listM137706e == null) {
                    listM137706e = C41063f.m123527n();
                }
                EGDSTeamSubtitleConfig eGDSTeamSubtitleConfig2 = this.f111398i;
                interfaceC3048a.mo12271u(-395891911);
                boolean zMo12268t3 = interfaceC3048a.mo12268t(this.f111394e);
                final InterfaceC53449i1<EnumC29859v1> interfaceC53449i13 = this.f111394e;
                Object objMo12199O4 = interfaceC3048a.mo12199O();
                if (zMo12268t3 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = new Function0() { // from class: gf3.z0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C29858v0.m.m89052w(interfaceC53449i13);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O4);
                }
                Function0 function04 = (Function0) objMo12199O4;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-395886183);
                boolean zMo12268t4 = interfaceC3048a.mo12268t(this.f111400k) | interfaceC3048a.mo12268t(this.f111394e);
                final Function1<EGDSTeamSubtitleConfig, Unit> function1 = this.f111400k;
                final InterfaceC53449i1<Boolean> interfaceC53449i14 = this.f111401l;
                final InterfaceC53449i1<EnumC29859v1> interfaceC53449i15 = this.f111394e;
                Object objMo12199O5 = interfaceC3048a.mo12199O();
                if (zMo12268t4 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O5 = new Function1() { // from class: gf3.a1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C29858v0.m.m89053x(function1, interfaceC53449i14, interfaceC53449i15, (EGDSTeamSubtitleConfig) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O5);
                }
                interfaceC3048a.mo12262r();
                C29858v0.m88953V(listM137706e, eGDSTeamSubtitleConfig2, function04, (Function1) objMo12199O5, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTeamVideoCustom.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.sponsored_content.composables.video.EGDSTeamVideoCustomKt$VideoSettingsBottomSheet$hideBottomSheet$1", m123675f = "EGDSTeamVideoCustom.kt", m123676l = {616}, m123677m = "invokeSuspend")
    /* renamed from: gf3.v0$n */
    public static final class n extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f111403d;

        /* renamed from: e */
        public final /* synthetic */ C3017z0 f111404e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(C3017z0 c3017z0, Continuation<? super n> continuation) {
            super(2, continuation);
            this.f111404e = c3017z0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new n(this.f111404e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f111403d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C3017z0 c3017z0 = this.f111404e;
                this.f111403d = 1;
                if (c3017z0.m12143j(this) == objM68194g) {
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
            return ((n) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A0 */
    public static final void m88897A0(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: A1 */
    public static final Unit m88898A1(EGDSTeamSingleMediaItemConfig eGDSTeamSingleMediaItemConfig, EGDSTeamSubtitleConfig eGDSTeamSubtitleConfig, Function0 function0, Function1 function1, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m89019s1(eGDSTeamSingleMediaItemConfig, eGDSTeamSubtitleConfig, function0, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: B0 */
    public static final int m88900B0(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: C0 */
    public static final void m88903C0(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: D0 */
    public static final int m88906D0(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: E0 */
    public static final void m88909E0(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: F0 */
    public static final int m88912F0(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: G0 */
    public static final void m88915G0(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: H0 */
    public static final int m88918H0(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: I0 */
    public static final void m88921I0(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: J0 */
    public static final InterfaceC53449i1 m88924J0() {
        return C53513x2.m167685f(null, null, 2, null);
    }

    /* renamed from: K0 */
    public static final EGDSTeamSubtitleConfig m88927K0(InterfaceC53449i1<EGDSTeamSubtitleConfig> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: L0 */
    public static final void m88930L0(InterfaceC53449i1<EGDSTeamSubtitleConfig> interfaceC53449i1, EGDSTeamSubtitleConfig eGDSTeamSubtitleConfig) {
        interfaceC53449i1.setValue(eGDSTeamSubtitleConfig);
    }

    /* renamed from: M0 */
    public static final InterfaceC53449i1 m88933M0() {
        return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* renamed from: N0 */
    public static final boolean m88936N0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    @SuppressLint({"ModifierFactoryUnreferencedReceiver"})
    /* renamed from: N1 */
    public static final Modifier m88937N1(Modifier modifier, final Function1<? super AbstractC36591b, Unit> function1, boolean z14, Modifier modifier2) {
        return z14 ? C2258n.m8471d(modifier2, false, null, null, new Function0() { // from class: gf3.o0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C29858v0.m88940O1(function1);
            }
        }, 7, null) : modifier2;
    }

    /* renamed from: O0 */
    public static final void m88939O0(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: O1 */
    public static final Unit m88940O1(Function1 function1) {
        function1.invoke(new AbstractC36591b.OnSurfaceClick(null, 1, null));
        return Unit.f159932a;
    }

    /* renamed from: P0 */
    public static final Unit m88942P0(InterfaceC4371k interfaceC4371k, EGDSTeamLocalPlayerStateHolder eGDSTeamLocalPlayerStateHolder, UserInActivityConfig userInActivityConfig, Function1 function1, InterfaceC53449i1 interfaceC53449i1, InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC53434f1 interfaceC53434f13, InterfaceC53434f1 interfaceC53434f14, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, InterfaceC53439g1 interfaceC53439g1, AbstractC36591b action) {
        Intrinsics.checkNotNullParameter(action, "action");
        m88970c0(interfaceC4371k, eGDSTeamLocalPlayerStateHolder, userInActivityConfig, function1, interfaceC53449i1, interfaceC53434f1, interfaceC53434f12, interfaceC53434f13, interfaceC53434f14, interfaceC53449i12, interfaceC53449i13, interfaceC53439g1, action);
        return Unit.f159932a;
    }

    /* renamed from: Q0 */
    public static final Unit m88944Q0(InterfaceC53449i1 interfaceC53449i1) {
        m88939O0(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: R0 */
    public static final Unit m88946R0(InterfaceC53449i1 interfaceC53449i1, EGDSTeamSubtitleConfig eGDSTeamSubtitleConfig) {
        m88930L0(interfaceC53449i1, eGDSTeamSubtitleConfig);
        return Unit.f159932a;
    }

    /* renamed from: S0 */
    public static final Unit m88948S0(Context context, EGDSTeamFileConfig eGDSTeamFileConfig) {
        if (C43838o.m137714g(eGDSTeamFileConfig) && C52189a.m164197a(context, eGDSTeamFileConfig)) {
            String string = context.getString(C18512R.string.sponsored_content_downloading_file);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Toast.makeText(context, string, 1).show();
        }
        return Unit.f159932a;
    }

    /* renamed from: T0 */
    public static final Unit m88950T0(AbstractC4126q.a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: U0 */
    public static final InterfaceC53418c0 m88952U0(InterfaceC34202e interfaceC34202e, InterfaceC53449i1 interfaceC53449i1, InterfaceC4371k interfaceC4371k, EGDSTeamLocalPlayerStateHolder eGDSTeamLocalPlayerStateHolder, UserInActivityConfig userInActivityConfig, Function1 function1, InterfaceC53449i1 interfaceC53449i12, InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC53434f1 interfaceC53434f13, InterfaceC53434f1 interfaceC53434f14, InterfaceC53449i1 interfaceC53449i13, InterfaceC53449i1 interfaceC53449i14, InterfaceC53439g1 interfaceC53439g1, InterfaceC53426d3 interfaceC53426d3, C53423d0 DisposableEffect) {
        InterfaceC4147w interfaceC4147wMo101912a;
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        if (interfaceC34202e instanceof C34199b) {
            C34199b c34199b = (C34199b) interfaceC34202e;
            c34199b.m101916g(interfaceC53449i1);
            c34199b.m101915f(new f(interfaceC4371k, eGDSTeamLocalPlayerStateHolder, userInActivityConfig, function1, interfaceC53449i12, interfaceC53434f1, interfaceC53434f12, interfaceC53434f13, interfaceC53434f14, interfaceC53449i13, interfaceC53449i14, interfaceC53439g1));
            interfaceC4147wMo101912a = c34199b.mo101912a(interfaceC4371k);
        } else {
            interfaceC4147wMo101912a = interfaceC34202e.mo101912a(interfaceC4371k);
        }
        AbstractC4126q lifecycle = m89012q0(interfaceC53426d3).getLifecycle();
        lifecycle.mo18743a(interfaceC4147wMo101912a);
        return new h(lifecycle, interfaceC4147wMo101912a);
    }

    /* renamed from: V */
    public static final void m88953V(final List<EGDSTeamSubtitleConfig> list, final EGDSTeamSubtitleConfig eGDSTeamSubtitleConfig, final Function0<Unit> function0, final Function1<? super EGDSTeamSubtitleConfig, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(152046782);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(eGDSTeamSubtitleConfig) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(152046782, i15, -1, "com.expediagroup.egds.components.sponsored_content.composables.video.ClosedCaptionOptions (EGDSTeamVideoCustom.kt:807)");
            }
            C29279h.m87161b(new AbstractC54976y.a(EnumC54973v.f217488e), EnumC54971t.f217475e, function0, null, C71330i.m223057b(C18512R.string.sponsored_content_closed_captioning, interfaceC3048aMo12172C, 0), null, null, false, C71330i.m223057b(C18512R.string.accessibility_cont_desc_back, interfaceC3048aMo12172C, 0), null, null, null, null, interfaceC3048aMo12172C, AbstractC54976y.a.f217507d | 48 | (i15 & 896), 0, 7912);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12271u(-665982266);
            boolean zMo12203Q = ((i15 & 112) == 32) | ((i15 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(list);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: gf3.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C29858v0.m88955W(list, eGDSTeamSubtitleConfig, function1, (InterfaceC2252x) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2080b.m7739a(null, null, null, false, null, null, null, false, (Function1) objMo12199O, interfaceC3048aMo12172C, 0, SuggestionResultType.REGION);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gf3.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C29858v0.m88957X(list, eGDSTeamSubtitleConfig, function0, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: V0 */
    public static final Unit m88954V0(InterfaceC4371k interfaceC4371k, EGDSTeamVideoCustomPlayerAttributes eGDSTeamVideoCustomPlayerAttributes, Modifier modifier, EGDSTeamVideoParams eGDSTeamVideoParams, EGDSTeamOverlayContentAttributes eGDSTeamOverlayContentAttributes, boolean z14, UserInActivityConfig userInActivityConfig, Function1 function1, Function1 function12, InterfaceC5605i0 interfaceC5605i0, InterfaceC34202e interfaceC34202e, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) throws Resources.NotFoundException {
        m88961Z(interfaceC4371k, eGDSTeamVideoCustomPlayerAttributes, modifier, eGDSTeamVideoParams, eGDSTeamOverlayContentAttributes, z14, userInActivityConfig, function1, function12, interfaceC5605i0, interfaceC34202e, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final Unit m88955W(List list, EGDSTeamSubtitleConfig eGDSTeamSubtitleConfig, Function1 function1, InterfaceC2252x LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(1979069098, true, new a(eGDSTeamSubtitleConfig, function1)), 3, null);
        LazyColumn.mo7967j(list.size(), null, new c(b.f111327d, list), C76975c.m241306c(-632812321, true, new d(list, eGDSTeamSubtitleConfig, function1)));
        return Unit.f159932a;
    }

    /* renamed from: W0 */
    public static final void m88956W0(final InterfaceC4371k interfaceC4371k, final String str, final EGDSTeamSingleMediaItemConfig eGDSTeamSingleMediaItemConfig, EGDSTeamSubtitleConfig eGDSTeamSubtitleConfig, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final EGDSTeamSubtitleConfig eGDSTeamSubtitleConfig2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1994643118);
        if ((i15 & Integer.MIN_VALUE) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(interfaceC4371k) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 1) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i15 & 2) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(eGDSTeamSingleMediaItemConfig) ? 256 : 128;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(eGDSTeamSubtitleConfig) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            eGDSTeamSubtitleConfig2 = eGDSTeamSubtitleConfig;
        } else {
            EGDSTeamSubtitleConfig eGDSTeamSubtitleConfig3 = i17 != 0 ? null : eGDSTeamSubtitleConfig;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1994643118, i16, -1, "com.expediagroup.egds.components.sponsored_content.composables.video.SingleMediaItemPlayerConfiguration (EGDSTeamVideoCustom.kt:494)");
            }
            C24023t.d clippingConfiguration = eGDSTeamSingleMediaItemConfig.getClippingConfiguration();
            C24023t.c cVarM70696h = new C24023t.c().m70692d(eGDSTeamSingleMediaItemConfig.getMediaId()).m70696h(str);
            Intrinsics.checkNotNullExpressionValue(cVarM70696h, "setUri(...)");
            if (eGDSTeamSubtitleConfig3 != null) {
                cVarM70696h.m70693e(C41062e.m123518e(eGDSTeamSubtitleConfig3.m137719e()));
            }
            if (clippingConfiguration != null) {
                cVarM70696h.m70690b(eGDSTeamSingleMediaItemConfig.getClippingConfiguration());
            }
            C24023t c24023tM70689a = cVarM70696h.m70689a();
            Intrinsics.checkNotNullExpressionValue(c24023tM70689a, "build(...)");
            InterfaceC4434l interfaceC4434lMo20414d = new C4426d(eGDSTeamSingleMediaItemConfig.getFactory()).mo20414d(c24023tM70689a);
            Intrinsics.checkNotNullExpressionValue(interfaceC4434lMo20414d, "createMediaSource(...)");
            interfaceC3048aMo12172C.mo12271u(-1276953134);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(eGDSTeamSingleMediaItemConfig) | interfaceC3048aMo12172C.mo12203Q(interfaceC4371k);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new i(eGDSTeamSingleMediaItemConfig, interfaceC4371k, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i18 = i16 & 14;
            C90423g0.m167427g(interfaceC4371k, (Function2) objMo12199O, interfaceC3048aMo12172C, i18);
            interfaceC3048aMo12172C.mo12271u(-1276944680);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(interfaceC4371k) | interfaceC3048aMo12172C.mo12203Q(interfaceC4434lMo20414d);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new j(interfaceC4371k, interfaceC4434lMo20414d, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167425e(interfaceC4371k, eGDSTeamSubtitleConfig3, clippingConfiguration, (Function2) objMo12199O2, interfaceC3048aMo12172C, i18 | ((i16 >> 6) & 112));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            eGDSTeamSubtitleConfig2 = eGDSTeamSubtitleConfig3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gf3.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C29858v0.m88958X0(interfaceC4371k, str, eGDSTeamSingleMediaItemConfig, eGDSTeamSubtitleConfig2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: X */
    public static final Unit m88957X(List list, EGDSTeamSubtitleConfig eGDSTeamSubtitleConfig, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m88953V(list, eGDSTeamSubtitleConfig, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: X0 */
    public static final Unit m88958X0(InterfaceC4371k interfaceC4371k, String str, EGDSTeamSingleMediaItemConfig eGDSTeamSingleMediaItemConfig, EGDSTeamSubtitleConfig eGDSTeamSubtitleConfig, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m88956W0(interfaceC4371k, str, eGDSTeamSingleMediaItemConfig, eGDSTeamSubtitleConfig, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0123  */
    /* renamed from: Y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m88959Y(@org.jetbrains.annotations.NotNull final androidx.media3.exoplayer.InterfaceC4371k r19, @org.jetbrains.annotations.NotNull final lf3.EGDSTeamVideoCustomPlayerAttributes r20, androidx.compose.p019ui.Modifier r21, @org.jetbrains.annotations.NotNull final lf3.EGDSTeamVideoParams r22, lf3.EGDSTeamOverlayContentAttributes r23, boolean r24, kotlin.jvm.functions.Function1<? super androidx.view.AbstractC4126q.a, kotlin.Unit> r25, kotlin.jvm.functions.Function1<? super jf3.AbstractC36591b, kotlin.Unit> r26, kotlin.jvm.functions.Function1<? super lf3.EGDSTeamPlayerStateAttributes, kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 535
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gf3.C29858v0.m88959Y(androidx.media3.exoplayer.k, lf3.q, androidx.compose.ui.Modifier, lf3.r, lf3.f, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: Y0 */
    public static final void m88960Y0(final EGDSTeamSubtitleConfig eGDSTeamSubtitleConfig, final boolean z14, final Function1<? super EGDSTeamSubtitleConfig, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        final String strM223057b;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-111094521);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(eGDSTeamSubtitleConfig) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-111094521, i15, -1, "com.expediagroup.egds.components.sponsored_content.composables.video.SubtitleListItem (EGDSTeamVideoCustom.kt:838)");
            }
            final String strM137712e = C43838o.m137712e(eGDSTeamSubtitleConfig, (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()));
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-639946993);
                strM223057b = C71330i.m223057b(C18512R.string.sponsored_content_selected, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-639874515);
                strM223057b = C71330i.m223057b(C18512R.string.sponsored_content_unselected, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-1683204936);
            boolean z15 = ((i15 & 14) == 4) | ((i15 & 896) == 256);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: gf3.t0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C29858v0.m88962Z0(function1, eGDSTeamSubtitleConfig);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(companion, false, null, null, (Function0) objMo12199O, 7, null);
            interfaceC3048aMo12172C.mo12271u(-1683201493);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(strM137712e) | interfaceC3048aMo12172C.mo12268t(strM223057b);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: gf3.u0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C29858v0.m88965a1(strM137712e, strM223057b, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7574i = C2043r1.m7574i(C2043r1.m7573h(C77028m.m241495c(modifierM8471d, (Function1) objMo12199O2), 0.0f, 1, null), C42759h.m134762p(42));
            float f14 = 24;
            float f15 = 12;
            Modifier modifierM7351n = C1998d1.m7351n(modifierM7574i, C42759h.m134762p(f14), C42759h.m134762p(f15), C42759h.m134762p(f14), C42759h.m134762p(f15));
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7351n);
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
            C18465v0.m46468a(strM137712e, new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 60);
            interfaceC3048aMo12172C.mo12271u(1371177012);
            if (z14) {
                C2049t1.m7612a(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), interfaceC3048aMo12172C, 0);
                C18470y.m46503d(C18515R.drawable.icon__done, EnumC59867a.f237980k, null, null, C18516a.f60310a.m47391Z6(interfaceC3048aMo12172C, C18516a.f60311b), interfaceC3048aMo12172C, 48, 12);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gf3.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C29858v0.m88968b1(eGDSTeamSubtitleConfig, z14, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x04b8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x04fe  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x054d  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0550  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x055c  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x055e  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0595  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x06a9  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x06bd  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x06c6  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x06cc A[PHI: r3
  0x06cc: PHI (r3v46 if3.e) = (r3v31 if3.e), (r3v47 if3.e) binds: [B:272:0x06ca, B:268:0x06c3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:275:0x06d2  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x06ee  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x06f1  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x06f9  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x06fc  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x070b  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0711  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0798  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x079b  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x07a3  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x07a6  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x07ba  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x07e1  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x07f8  */
    /* JADX WARN: Removed duplicated region for block: B:314:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0121  */
    /* renamed from: Z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m88961Z(@org.jetbrains.annotations.NotNull final androidx.media3.exoplayer.InterfaceC4371k r44, @org.jetbrains.annotations.NotNull final lf3.EGDSTeamVideoCustomPlayerAttributes r45, androidx.compose.p019ui.Modifier r46, @org.jetbrains.annotations.NotNull final lf3.EGDSTeamVideoParams r47, lf3.EGDSTeamOverlayContentAttributes r48, boolean r49, lf3.UserInActivityConfig r50, kotlin.jvm.functions.Function1<? super jf3.AbstractC36591b, kotlin.Unit> r51, kotlin.jvm.functions.Function1<? super lf3.EGDSTeamPlayerStateAttributes, kotlin.Unit> r52, aw3.InterfaceC5605i0<? extends jf3.AbstractC36591b> r53, if3.InterfaceC34202e r54, androidx.compose.runtime.InterfaceC3048a r55, final int r56, final int r57, final int r58) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2061
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gf3.C29858v0.m88961Z(androidx.media3.exoplayer.k, lf3.q, androidx.compose.ui.Modifier, lf3.r, lf3.f, boolean, lf3.s, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, aw3.i0, if3.e, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: Z0 */
    public static final Unit m88962Z0(Function1 function1, EGDSTeamSubtitleConfig eGDSTeamSubtitleConfig) {
        function1.invoke(eGDSTeamSubtitleConfig);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:154:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00ff  */
    @kotlin.Deprecated
    /* renamed from: a0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m88964a0(@org.jetbrains.annotations.NotNull final androidx.media3.exoplayer.InterfaceC4371k r20, @org.jetbrains.annotations.NotNull final lf3.EGDSTeamVideoCustomPlayerAttributes r21, androidx.compose.p019ui.Modifier r22, @org.jetbrains.annotations.NotNull final lf3.EGDSTeamVideoParams r23, lf3.EGDSTeamOverlayContentAttributes r24, boolean r25, lf3.UserInActivityConfig r26, kotlin.jvm.functions.Function1<? super androidx.view.AbstractC4126q.a, kotlin.Unit> r27, kotlin.jvm.functions.Function1<? super jf3.AbstractC36591b, kotlin.Unit> r28, kotlin.jvm.functions.Function1<? super lf3.EGDSTeamPlayerStateAttributes, kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 544
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gf3.C29858v0.m88964a0(androidx.media3.exoplayer.k, lf3.q, androidx.compose.ui.Modifier, lf3.r, lf3.f, boolean, lf3.s, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: a1 */
    public static final Unit m88965a1(String str, String str2, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, str + " \n " + str2);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:171:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011d  */
    @kotlin.Deprecated
    /* renamed from: b0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m88967b0(@org.jetbrains.annotations.NotNull final androidx.media3.exoplayer.InterfaceC4371k r22, @org.jetbrains.annotations.NotNull final lf3.EGDSTeamVideoCustomPlayerAttributes r23, androidx.compose.p019ui.Modifier r24, @org.jetbrains.annotations.NotNull final lf3.EGDSTeamVideoParams r25, lf3.EGDSTeamOverlayContentAttributes r26, boolean r27, lf3.UserInActivityConfig r28, kotlin.jvm.functions.Function1<? super androidx.view.AbstractC4126q.a, kotlin.Unit> r29, kotlin.jvm.functions.Function1<? super jf3.AbstractC36591b, kotlin.Unit> r30, kotlin.jvm.functions.Function1<? super lf3.EGDSTeamPlayerStateAttributes, kotlin.Unit> r31, aw3.InterfaceC5605i0<? extends jf3.AbstractC36591b> r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35, final int r36) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 622
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gf3.C29858v0.m88967b0(androidx.media3.exoplayer.k, lf3.q, androidx.compose.ui.Modifier, lf3.r, lf3.f, boolean, lf3.s, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, aw3.i0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: b1 */
    public static final Unit m88968b1(EGDSTeamSubtitleConfig eGDSTeamSubtitleConfig, boolean z14, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m88960Y0(eGDSTeamSubtitleConfig, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final void m88970c0(InterfaceC4371k interfaceC4371k, EGDSTeamLocalPlayerStateHolder eGDSTeamLocalPlayerStateHolder, UserInActivityConfig userInActivityConfig, Function1<? super AbstractC36591b, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC53434f1 interfaceC53434f13, InterfaceC53434f1 interfaceC53434f14, InterfaceC53449i1<Boolean> interfaceC53449i12, InterfaceC53449i1<Boolean> interfaceC53449i13, InterfaceC53439g1 interfaceC53439g1, AbstractC36591b abstractC36591b) {
        if (abstractC36591b instanceof AbstractC36591b.OnClick) {
            AbstractC36591b.OnClick onClick = (AbstractC36591b.OnClick) abstractC36591b;
            if (Intrinsics.m123810e(onClick.getElementType(), new AbstractC43826c.More(null, 1, null))) {
                m88939O0(interfaceC53449i1, true);
            } else {
                C29856u1.m88869V(interfaceC4371k, onClick.getElementType());
                EGDSTeamLocalPlayerStateHolder eGDSTeamLocalPlayerStateHolderM94915k = C32050j.m94915k(abstractC36591b, eGDSTeamLocalPlayerStateHolder);
                m88903C0(interfaceC53434f1, eGDSTeamLocalPlayerStateHolderM94915k.getPlayPauseTokenElement());
                m88909E0(interfaceC53434f12, eGDSTeamLocalPlayerStateHolderM94915k.getVolumeTokenElement());
                m88915G0(interfaceC53434f13, eGDSTeamLocalPlayerStateHolderM94915k.getExpandCollapseTokenElement());
                m88921I0(interfaceC53434f14, eGDSTeamLocalPlayerStateHolderM94915k.getClosedCaptionTokenElement());
                m89021t0(interfaceC53449i12, eGDSTeamLocalPlayerStateHolderM94915k.getIsPlayerPlaying());
            }
        }
        if (userInActivityConfig == null || !userInActivityConfig.getHasInactivityTimer() || m89024u0(interfaceC53449i13)) {
            function1.invoke(abstractC36591b);
        } else {
            m89027v0(interfaceC53449i13, true);
        }
        m89033x0(interfaceC53439g1, System.currentTimeMillis());
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:190:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00ef  */
    /* renamed from: c1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m88971c1(final androidx.media3.exoplayer.InterfaceC4371k r20, final lf3.EGDSTeamVideoCustomPlayerAttributes r21, androidx.compose.p019ui.Modifier r22, lf3.EGDSTeamOverlayContentAttributes r23, final boolean r24, final lf3.EGDSTeamLocalPlayerStateHolder r25, final boolean r26, kotlin.jvm.functions.Function1<? super jf3.AbstractC36591b, kotlin.Unit> r27, kotlin.jvm.functions.Function1<? super lf3.EGDSTeamPlayerStateAttributes, kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 986
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gf3.C29858v0.m88971c1(androidx.media3.exoplayer.k, lf3.q, androidx.compose.ui.Modifier, lf3.f, boolean, lf3.e, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d0 */
    public static final Unit m88973d0(AbstractC36591b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: d1 */
    public static final Unit m88974d1(AbstractC36591b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final Unit m88976e0(EGDSTeamPlayerStateAttributes it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: e1 */
    public static final Unit m88977e1(EGDSTeamPlayerStateAttributes it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final Unit m88979f0(InterfaceC4371k interfaceC4371k, EGDSTeamVideoCustomPlayerAttributes eGDSTeamVideoCustomPlayerAttributes, Modifier modifier, EGDSTeamVideoParams eGDSTeamVideoParams, EGDSTeamOverlayContentAttributes eGDSTeamOverlayContentAttributes, boolean z14, Function1 function1, Function1 function12, Function1 function13, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m88959Y(interfaceC4371k, eGDSTeamVideoCustomPlayerAttributes, modifier, eGDSTeamVideoParams, eGDSTeamOverlayContentAttributes, z14, function1, function12, function13, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: f1 */
    public static final Unit m88980f1(InterfaceC4371k interfaceC4371k, EGDSTeamVideoCustomPlayerAttributes eGDSTeamVideoCustomPlayerAttributes, Modifier modifier, EGDSTeamOverlayContentAttributes eGDSTeamOverlayContentAttributes, boolean z14, EGDSTeamLocalPlayerStateHolder eGDSTeamLocalPlayerStateHolder, boolean z15, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m88971c1(interfaceC4371k, eGDSTeamVideoCustomPlayerAttributes, modifier, eGDSTeamOverlayContentAttributes, z14, eGDSTeamLocalPlayerStateHolder, z15, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: g0 */
    public static final Unit m88982g0(AbstractC4126q.a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01a4  */
    /* renamed from: g1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m88983g1(final androidx.media3.exoplayer.InterfaceC4371k r16, final int r17, final boolean r18, final int r19, final java.lang.Float r20, kotlin.jvm.functions.Function1<? super lf3.EGDSTeamPlayerStateAttributes, kotlin.Unit> r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 510
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gf3.C29858v0.m88983g1(androidx.media3.exoplayer.k, int, boolean, int, java.lang.Float, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h0 */
    public static final Unit m88985h0(AbstractC36591b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: h1 */
    public static final InterfaceC53418c0 m88986h1(PlayerView playerView, InterfaceC4371k interfaceC4371k, Function1 function1, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        playerView.setPlayer(interfaceC4371k);
        return new k(playerView, function1, interfaceC4371k);
    }

    /* renamed from: i0 */
    public static final Unit m88988i0(EGDSTeamPlayerStateAttributes it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: i1 */
    public static final PlayerView m88989i1(PlayerView playerView, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return playerView;
    }

    /* renamed from: j0 */
    public static final Unit m88991j0(InterfaceC4371k interfaceC4371k, EGDSTeamVideoCustomPlayerAttributes eGDSTeamVideoCustomPlayerAttributes, Modifier modifier, EGDSTeamVideoParams eGDSTeamVideoParams, EGDSTeamOverlayContentAttributes eGDSTeamOverlayContentAttributes, boolean z14, UserInActivityConfig userInActivityConfig, Function1 function1, Function1 function12, Function1 function13, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m88964a0(interfaceC4371k, eGDSTeamVideoCustomPlayerAttributes, modifier, eGDSTeamVideoParams, eGDSTeamOverlayContentAttributes, z14, userInActivityConfig, function1, function12, function13, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j1 */
    public static final PlayerView m88992j1(PlayerView playerView, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return playerView;
    }

    /* renamed from: k0 */
    public static final Unit m88994k0(AbstractC4126q.a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: k1 */
    public static final Unit m88995k1(InterfaceC4371k interfaceC4371k, int i14, boolean z14, int i15, Float f14, Function1 function1, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m88983g1(interfaceC4371k, i14, z14, i15, f14, function1, interfaceC3048a, C53512x1.m167679a(i16 | 1), i17);
        return Unit.f159932a;
    }

    /* renamed from: l0 */
    public static final Unit m88997l0(AbstractC36591b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: l1 */
    public static final Unit m88998l1(EGDSTeamPlayerStateAttributes it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: m0 */
    public static final Unit m89000m0(EGDSTeamPlayerStateAttributes it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: m1 */
    public static final void m89001m1(final EGDSTeamSingleMediaItemConfig eGDSTeamSingleMediaItemConfig, final EGDSTeamSubtitleConfig eGDSTeamSubtitleConfig, final Function0<Unit> function0, final Function0<Unit> function02, final Function1<? super EGDSTeamFileConfig, Unit> function1, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(792366340);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(eGDSTeamSingleMediaItemConfig) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(eGDSTeamSubtitleConfig) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(792366340, i15, -1, "com.expediagroup.egds.components.sponsored_content.composables.video.VideoSettingOptions (EGDSTeamVideoCustom.kt:697)");
            }
            C29279h.m87161b(new AbstractC54976y.a(EnumC54973v.f217488e), EnumC54971t.f217476f, function0, null, C71330i.m223057b(C18512R.string.sponsored_content_video_settings, interfaceC3048aMo12172C, 0), null, null, false, C71330i.m223057b(C18512R.string.accessibility_cont_desc_close, interfaceC3048aMo12172C, 0), null, null, null, null, interfaceC3048aMo12172C, AbstractC54976y.a.f217507d | 48 | (i15 & 896), 0, 7912);
            interfaceC3048aMo12172C.mo12271u(1542956863);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3143y();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C3143y c3143y = (C3143y) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM6657c = FocusableKt.m6657c(C3144z.m13102a(companion2, c3143y), false, null, 3, null);
            interfaceC3048aMo12172C.mo12271u(1542962489);
            boolean z15 = (i15 & 7168) == 2048;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: gf3.w
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C29858v0.m89004n1(function02);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7573h = C2043r1.m7573h(C2258n.m8471d(modifierM6657c, false, null, null, (Function0) objMo12199O2, 7, null), 0.0f, 1, null);
            float f14 = 48;
            float f15 = 12;
            Modifier modifierM7348k = C1998d1.m7348k(C2043r1.m7574i(modifierM7573h, C42759h.m134762p(f14)), C42759h.m134762p(f15));
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion3.m12806i();
            C2008g c2008g = C2008g.f10113a;
            int i16 = i15;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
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
            int i17 = C18515R.drawable.icon__closed_caption;
            EnumC59867a enumC59867a = EnumC59867a.f237977h;
            float f16 = 8;
            Modifier modifierM7352o = C1998d1.m7352o(companion2, 0.0f, 0.0f, C42759h.m134762p(f16), 0.0f, 11, null);
            C18516a c18516a = C18516a.f60310a;
            int i18 = C18516a.f60311b;
            C18470y.m46503d(i17, enumC59867a, modifierM7352o, null, c18516a.m47391Z6(interfaceC3048aMo12172C, i18), interfaceC3048aMo12172C, 432, 8);
            String strM223057b = C71330i.m223057b(C18512R.string.sponsored_content_closed_captioning, interfaceC3048aMo12172C, 0);
            AbstractC52073a.c cVar = new AbstractC52073a.c(null, null, 0, null, 15, null);
            int i19 = AbstractC52073a.c.f208127f;
            C18465v0.m46468a(strM223057b, cVar, null, 0, 0, null, interfaceC3048aMo12172C, i19 << 3, 60);
            C2049t1.m7612a(InterfaceC2035o1.m7538e(c2038p1, companion2, 1.0f, false, 2, null), interfaceC3048aMo12172C, 0);
            C18465v0.m46468a(C43838o.m137712e(eGDSTeamSubtitleConfig, (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g())), new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, i19 << 3, 60);
            C18470y.m46503d(C18515R.drawable.icon__chevron_right, enumC59867a, null, null, c18516a.m47391Z6(interfaceC3048aMo12172C, i18), interfaceC3048aMo12172C, 48, 12);
            interfaceC3048aMo12172C.mo12244l();
            final boolean zM137714g = C43838o.m137714g(eGDSTeamSingleMediaItemConfig.getTranscriptFileConfig());
            final String strM223057b2 = C71330i.m223057b(C18512R.string.sponsored_content_video_transcript, interfaceC3048aMo12172C, 0);
            final String strM223057b3 = C71330i.m223057b(C18512R.string.sponsored_content_download, interfaceC3048aMo12172C, 0);
            final String strM223057b4 = C71330i.m223057b(C18512R.string.sponsored_content_not_available, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(1543008869);
            int i24 = i16 & 57344;
            boolean zMo12203Q = (i24 == 16384) | interfaceC3048aMo12172C.mo12203Q(eGDSTeamSingleMediaItemConfig);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: gf3.h0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C29858v0.m89007o1(function1, eGDSTeamSingleMediaItemConfig);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(companion2, false, null, null, (Function0) objMo12199O3, 7, null);
            interfaceC3048aMo12172C.mo12271u(1543013295);
            boolean zMo12274v = interfaceC3048aMo12172C.mo12274v(zM137714g) | interfaceC3048aMo12172C.mo12268t(strM223057b2) | interfaceC3048aMo12172C.mo12268t(strM223057b3) | interfaceC3048aMo12172C.mo12268t(strM223057b4);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12274v || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: gf3.p0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C29858v0.m89010p1(zM137714g, strM223057b2, strM223057b3, strM223057b4, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7348k2 = C1998d1.m7348k(C2043r1.m7574i(C2043r1.m7573h(C77028m.m241495c(modifierM8471d, (Function1) objMo12199O4), 0.0f, 1, null), C42759h.m134762p(f14)), C42759h.m134762p(f15));
            InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(c2008g.m7426g(), companion3.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k2);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b2, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            C18470y.m46503d(C18515R.drawable.icon__document, enumC59867a, C1998d1.m7352o(companion2, 0.0f, 0.0f, C42759h.m134762p(f16), 0.0f, 11, null), null, c18516a.m47391Z6(interfaceC3048aMo12172C, i18), interfaceC3048aMo12172C, 432, 8);
            C18465v0.m46468a(C71330i.m223057b(C18512R.string.sponsored_content_video_transcript, interfaceC3048aMo12172C, 0), new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, i19 << 3, 60);
            C2049t1.m7612a(InterfaceC2035o1.m7538e(c2038p1, companion2, 1.0f, false, 2, null), interfaceC3048aMo12172C, 0);
            AbstractC72106j.c cVar2 = new AbstractC72106j.c(zM137714g ? strM223057b3 : strM223057b4, EnumC72105i.f289076g, false, zM137714g, 0.0f, 0, null, 116, null);
            Modifier modifierM7352o2 = C1998d1.m7352o(companion2, 0.0f, 0.0f, C42759h.m134762p(f16), 0.0f, 11, null);
            interfaceC3048aMo12172C.mo12271u(905395172);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(eGDSTeamSingleMediaItemConfig) | (i24 == 16384);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function0() { // from class: gf3.q0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C29858v0.m89013q1(function1, eGDSTeamSingleMediaItemConfig);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18409b0.m45711a(cVar2, modifierM7352o2, (Function0) objMo12199O5, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k | 48, 8);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            if (z14) {
                InterfaceC3127m interfaceC3127m = (InterfaceC3127m) interfaceC3048aMo12172C.mo12231e(C3448c1.m14927h());
                Unit unit = Unit.f159932a;
                interfaceC3048aMo12172C.mo12271u(1543062413);
                boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(interfaceC3127m);
                Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q3 || objMo12199O6 == companion.m12453a()) {
                    objMo12199O6 = new l(interfaceC3127m, c3143y, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O6);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(unit, (Function2) objMo12199O6, interfaceC3048aMo12172C, 6);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gf3.r0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C29858v0.m89016r1(eGDSTeamSingleMediaItemConfig, eGDSTeamSubtitleConfig, function0, function02, function1, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n0 */
    public static final Unit m89003n0(InterfaceC4371k interfaceC4371k, EGDSTeamVideoCustomPlayerAttributes eGDSTeamVideoCustomPlayerAttributes, Modifier modifier, EGDSTeamVideoParams eGDSTeamVideoParams, EGDSTeamOverlayContentAttributes eGDSTeamOverlayContentAttributes, boolean z14, UserInActivityConfig userInActivityConfig, Function1 function1, Function1 function12, Function1 function13, InterfaceC5605i0 interfaceC5605i0, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) throws Resources.NotFoundException {
        m88967b0(interfaceC4371k, eGDSTeamVideoCustomPlayerAttributes, modifier, eGDSTeamVideoParams, eGDSTeamOverlayContentAttributes, z14, userInActivityConfig, function1, function12, function13, interfaceC5605i0, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: n1 */
    public static final Unit m89004n1(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: o0 */
    public static final Unit m89006o0(AbstractC36591b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: o1 */
    public static final Unit m89007o1(Function1 function1, EGDSTeamSingleMediaItemConfig eGDSTeamSingleMediaItemConfig) {
        function1.invoke(eGDSTeamSingleMediaItemConfig.getTranscriptFileConfig());
        return Unit.f159932a;
    }

    /* renamed from: p0 */
    public static final Unit m89009p0(EGDSTeamPlayerStateAttributes it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: p1 */
    public static final Unit m89010p1(boolean z14, String str, String str2, String str3, InterfaceC77038w clearAndSetSemantics) {
        String str4;
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        if (z14) {
            str4 = str + " \n " + str2;
        } else {
            str4 = str + " \n " + str3;
        }
        C77035t.m241632d0(clearAndSetSemantics, str4);
        return Unit.f159932a;
    }

    /* renamed from: q0 */
    public static final InterfaceC4149x m89012q0(InterfaceC53426d3<? extends InterfaceC4149x> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: q1 */
    public static final Unit m89013q1(Function1 function1, EGDSTeamSingleMediaItemConfig eGDSTeamSingleMediaItemConfig) {
        function1.invoke(eGDSTeamSingleMediaItemConfig.getTranscriptFileConfig());
        return Unit.f159932a;
    }

    /* renamed from: r0 */
    public static final InterfaceC53449i1 m89015r0() {
        return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* renamed from: r1 */
    public static final Unit m89016r1(EGDSTeamSingleMediaItemConfig eGDSTeamSingleMediaItemConfig, EGDSTeamSubtitleConfig eGDSTeamSubtitleConfig, Function0 function0, Function0 function02, Function1 function1, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m89001m1(eGDSTeamSingleMediaItemConfig, eGDSTeamSubtitleConfig, function0, function02, function1, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s0 */
    public static final boolean m89018s0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: s1 */
    public static final void m89019s1(final EGDSTeamSingleMediaItemConfig eGDSTeamSingleMediaItemConfig, final EGDSTeamSubtitleConfig eGDSTeamSubtitleConfig, final Function0<Unit> function0, final Function1<? super EGDSTeamSubtitleConfig, Unit> function1, final Function1<? super EGDSTeamFileConfig, Unit> function12, InterfaceC3048a interfaceC3048a, final int i14) {
        EGDSTeamSingleMediaItemConfig eGDSTeamSingleMediaItemConfig2;
        int i15;
        EGDSTeamSubtitleConfig eGDSTeamSubtitleConfig2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-559001888);
        if ((i14 & 6) == 0) {
            eGDSTeamSingleMediaItemConfig2 = eGDSTeamSingleMediaItemConfig;
            i15 = (interfaceC3048aMo12172C.mo12203Q(eGDSTeamSingleMediaItemConfig2) ? 4 : 2) | i14;
        } else {
            eGDSTeamSingleMediaItemConfig2 = eGDSTeamSingleMediaItemConfig;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            eGDSTeamSubtitleConfig2 = eGDSTeamSubtitleConfig;
            i15 |= interfaceC3048aMo12172C.mo12268t(eGDSTeamSubtitleConfig2) ? 32 : 16;
        } else {
            eGDSTeamSubtitleConfig2 = eGDSTeamSubtitleConfig;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-559001888, i15, -1, "com.expediagroup.egds.components.sponsored_content.composables.video.VideoSettingsBottomSheet (EGDSTeamVideoCustom.kt:609)");
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            C3017z0 c3017z0M11561l = C2922a0.m11561l(false, null, interfaceC3048aMo12172C, 0, 3);
            Object[] objArr = new Object[0];
            interfaceC3048aMo12172C.mo12271u(1114883513);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: gf3.u
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C29858v0.m89028v1();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O2, interfaceC3048aMo12172C, 3072, 6);
            interfaceC3048aMo12172C.mo12271u(1114887775);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2922a0.m11550a(function0, C1998d1.m7347j(Modifier.INSTANCE, C1998d1.m7342e(0.0f, C42759h.m134762p(C42759h.m134762p(((Configuration) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenHeightDp) / 4), 0.0f, 0.0f, 13, null)), c3017z0M11561l, 0.0f, null, C18516a.f60310a.m47148Pn(interfaceC3048aMo12172C, C18516a.f60311b), 0L, C18526k.f60332a.m48613f(interfaceC3048aMo12172C, C18526k.f60333b).getElevation(), 0L, null, null, new C2926b0(false), C76975c.m241308e(-219576515, true, new m(c3017z0M11561l, interfaceC53449i1, coroutineScope, function0, eGDSTeamSingleMediaItemConfig2, eGDSTeamSubtitleConfig2, function12, function1, (InterfaceC53449i1) objMo12199O3), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i15 >> 6) & 14) | 805306368, 432, 1368);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gf3.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C29858v0.m88898A1(eGDSTeamSingleMediaItemConfig, eGDSTeamSubtitleConfig, function0, function1, function12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t0 */
    public static final void m89021t0(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: t1 */
    public static final void m89022t1(InterfaceC84103o0 interfaceC84103o0, final C3017z0 c3017z0, final Function0<Unit> function0) {
        C84086k.m264625d(interfaceC84103o0, null, null, new n(c3017z0, null), 3, null).mo264438x(new Function1() { // from class: gf3.s0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C29858v0.m89025u1(c3017z0, function0, (Throwable) obj);
            }
        });
    }

    /* renamed from: u0 */
    public static final boolean m89024u0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: u1 */
    public static final Unit m89025u1(C3017z0 c3017z0, Function0 function0, Throwable th4) {
        if (!c3017z0.m12144k()) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: v0 */
    public static final void m89027v0(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: v1 */
    public static final InterfaceC53449i1 m89028v1() {
        return C53513x2.m167685f(EnumC29859v1.f111405d, null, 2, null);
    }

    /* renamed from: w0 */
    public static final long m89030w0(InterfaceC53439g1 interfaceC53439g1) {
        return interfaceC53439g1.mo12781b();
    }

    /* renamed from: w1 */
    public static final EnumC29859v1 m89031w1(InterfaceC53449i1<EnumC29859v1> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: x0 */
    public static final void m89033x0(InterfaceC53439g1 interfaceC53439g1, long j14) {
        interfaceC53439g1.mo12783x(j14);
    }

    /* renamed from: x1 */
    public static final void m89034x1(InterfaceC53449i1<EnumC29859v1> interfaceC53449i1, EnumC29859v1 enumC29859v1) {
        interfaceC53449i1.setValue(enumC29859v1);
    }

    /* renamed from: y0 */
    public static final InterfaceC53434f1 m89036y0() {
        return C53473n2.m167575a(0);
    }

    /* renamed from: y1 */
    public static final boolean m89037y1(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: z0 */
    public static final int m89039z0(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: z1 */
    public static final void m89040z1(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }
}
