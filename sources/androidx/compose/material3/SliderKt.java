package androidx.compose.material3;

import android.content.res.Resources;
import androidx.compose.foundation.C1964k1;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.gestures.C1900a0;
import androidx.compose.foundation.gestures.C1934q0;
import androidx.compose.foundation.gestures.C1945w;
import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.foundation.gestures.InterfaceC1908d0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.material3.internal.C2950a;
import androidx.compose.material3.internal.C2965p;
import androidx.compose.material3.internal.C2966q;
import androidx.compose.p019ui.C3067R;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3351x0;
import androidx.compose.p019ui.layout.C3352y;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.List;
import java.util.NoSuchElementException;
import ju3.C38171b;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.IntRange;
import lu3.C45420c;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0005a;
import p002a0.InterfaceC0016l;
import p165d1.C21061g;
import p394l0.C42556q;
import p396l2.C42753b;
import p396l2.C42754c;
import p396l2.C42759h;
import p396l2.C42760i;
import p396l2.C42769r;
import p396l2.EnumC42771t;
import p421m1.C45869m0;
import p421m1.C45870n;
import p421m1.InterfaceC45848c;
import p421m1.InterfaceC45853e0;
import p421m1.PointerInputChange;
import p437n2.C53612b;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: Slider.kt */
@Metadata(m122959d1 = {"\u0000\u0088\u0001\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\u001a«\u0001\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0003\u0010\u0010\u001a\u00020\u000f2\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00030\u00022\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00000\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001ak\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00112\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00030\u00022\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a×\u0001\u0010 \u001a\u00020\u00032\f\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u00000\u00142\u0018\u0010\u0004\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\u0014\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00000\u00142\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u001b\u001a\u00020\r2\b\b\u0002\u0010\u001c\u001a\u00020\r2\u0014\b\u0002\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00030\u00022\u0014\b\u0002\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00030\u00022\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0003\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b \u0010!\u001a\u008b\u0001\u0010\"\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u001d2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u001b\u001a\u00020\r2\b\b\u0002\u0010\u001c\u001a\u00020\r2\u0014\b\u0002\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00030\u00022\u0014\b\u0002\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00030\u00022\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\"\u0010#\u001aW\u0010$\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b$\u0010%\u001as\u0010&\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u001d2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\r2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b&\u0010'\u001a/\u0010-\u001a\u00020\u00002\u0006\u0010(\u001a\u00020\u00002\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\u0000H\u0002¢\u0006\u0004\b-\u0010.\u001a5\u00106\u001a\u0010\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u0000\u0018\u000104*\u00020/2\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u000202H\u0082@ø\u0001\u0000¢\u0006\u0004\b6\u00107\u001a\u0017\u00108\u001a\u00020)2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b8\u00109\u001a7\u0010?\u001a\u00020\u00002\u0006\u0010:\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\u00002\u0006\u0010<\u001a\u00020\u00002\u0006\u0010=\u001a\u00020\u00002\u0006\u0010>\u001a\u00020\u0000H\u0002¢\u0006\u0004\b?\u0010@\u001a:\u0010C\u001a\u00020A2\u0006\u0010:\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\u00002\u0006\u0010B\u001a\u00020A2\u0006\u0010=\u001a\u00020\u00002\u0006\u0010>\u001a\u00020\u0000H\u0002ø\u0001\u0000¢\u0006\u0004\bC\u0010D\u001a'\u0010F\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u00002\u0006\u0010E\u001a\u00020\u0000H\u0002¢\u0006\u0004\bF\u0010G\u001a#\u0010H\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\bH\u0010I\u001a#\u0010J\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u001d2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\bJ\u0010K\u001a#\u0010L\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u001d2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\bL\u0010K\u001a+\u0010M\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\bM\u0010N\u001a3\u0010B\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\bB\u0010O\u001a\u001f\u0010R\u001a\u00020A2\u0006\u0010P\u001a\u00020\u00002\u0006\u0010Q\u001a\u00020\u0000H\u0001¢\u0006\u0004\bR\u0010S\"\u001a\u0010X\u001a\u00020T8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\"\u0010U\u001a\u0004\bV\u0010W\"\u001a\u0010Z\u001a\u00020T8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010U\u001a\u0004\bY\u0010W\"\u0014\u0010[\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010U\"\u0014\u0010^\u001a\u00020\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010]\"\u0014\u0010_\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010U\"\u0014\u0010`\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010U\"\u001e\u0010e\u001a\u00020\u0007*\u00020A8@X\u0081\u0004¢\u0006\f\u0012\u0004\bc\u0010d\u001a\u0004\ba\u0010b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006f"}, m122960d2 = {"", "value", "Lkotlin/Function1;", "", "onValueChange", "Landroidx/compose/ui/Modifier;", "modifier", "", "enabled", "Lkotlin/Function0;", "onValueChangeFinished", "Landroidx/compose/material3/b1;", "colors", "La0/l;", "interactionSource", "", "steps", "Landroidx/compose/material3/f1;", "thumb", "track", "Lkotlin/ranges/ClosedFloatingPointRange;", "valueRange", "d", "(FLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function0;Landroidx/compose/material3/b1;La0/l;ILkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/ranges/ClosedFloatingPointRange;Landroidx/compose/runtime/a;III)V", "state", "e", "(Landroidx/compose/material3/f1;Landroidx/compose/ui/Modifier;ZLandroidx/compose/material3/b1;La0/l;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "startInteractionSource", "endInteractionSource", "Landroidx/compose/material3/k0;", "startThumb", "endThumb", "b", "(Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLkotlin/ranges/ClosedFloatingPointRange;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/b1;La0/l;La0/l;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;ILandroidx/compose/runtime/a;III)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/material3/k0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/material3/b1;La0/l;La0/l;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;Landroidx/compose/material3/f1;ZLa0/l;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/material3/k0;ZLa0/l;La0/l;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "current", "", "tickFractions", "minPx", "maxPx", "D", "(F[FFF)F", "Lm1/c;", "Lm1/w;", "id", "Lm1/i0;", "type", "Lkotlin/Pair;", "Lm1/x;", "s", "(Lm1/c;JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "E", "(I)[F", "a1", "b1", "x1", "a2", "b2", "z", "(FFFFF)F", "Landroidx/compose/material3/e1;", "x", "A", "(FFJFF)J", "pos", "t", "(FFF)F", "B", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material3/f1;Z)Landroidx/compose/ui/Modifier;", "y", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material3/k0;Z)Landroidx/compose/ui/Modifier;", "w", "C", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material3/f1;La0/l;Z)Landroidx/compose/ui/Modifier;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material3/k0;La0/l;La0/l;Z)Landroidx/compose/ui/Modifier;", "start", "endInclusive", "g", "(FF)J", "Ll2/h;", "F", "u", "()F", "TrackHeight", "getThumbWidth", "ThumbWidth", "ThumbHeight", "Ll2/k;", "J", "ThumbSize", "ThumbTrackGapSize", "TrackInsideCornerSize", Defaults.ABLY_VERSION_PARAM, "(J)Z", "isSpecified-If1S1O4$annotations", "(J)V", "isSpecified", "material3_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class SliderKt {

    /* renamed from: a */
    public static final float f16130a;

    /* renamed from: b */
    public static final float f16131b;

    /* renamed from: c */
    public static final float f16132c;

    /* renamed from: d */
    public static final long f16133d;

    /* renamed from: e */
    public static final float f16134e;

    /* renamed from: f */
    public static final float f16135f;

    /* compiled from: Slider.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/material3/e1;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.SliderKt$a */
    public static final class C2871a extends Lambda implements Function1<C2936e1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<ClosedFloatingPointRange<Float>, Unit> f16153d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2871a(Function1<? super ClosedFloatingPointRange<Float>, Unit> function1) {
            super(1);
            this.f16153d = function1;
        }

        /* renamed from: a */
        public final void m11468a(long j14) {
            this.f16153d.invoke(C45420c.m143229b(C2936e1.m11698g(j14), C2936e1.m11697f(j14)));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C2936e1 c2936e1) {
            m11468a(c2936e1.getPackedValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1", m123675f = "Slider.kt", m123676l = {1651}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.material3.SliderKt$a0 */
    public static final class C2872a0 extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f16154d;

        /* renamed from: e */
        public /* synthetic */ Object f16155e;

        /* renamed from: f */
        public final /* synthetic */ C2973k0 f16156f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC0016l f16157g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC0016l f16158h;

        /* compiled from: Slider.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1", m123675f = "Slider.kt", m123676l = {1652}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.material3.SliderKt$a0$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f16159d;

            /* renamed from: e */
            public /* synthetic */ Object f16160e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC45853e0 f16161f;

            /* renamed from: g */
            public final /* synthetic */ C2973k0 f16162g;

            /* renamed from: h */
            public final /* synthetic */ C2970j0 f16163h;

            /* compiled from: Slider.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/c;", "", "<anonymous>", "(Lm1/c;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1$1", m123675f = "Slider.kt", m123676l = {1653, 1665, 1687}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.material3.SliderKt$a0$a$a, reason: collision with other inner class name */
            public static final class C89201a extends RestrictedSuspendLambda implements Function2<InterfaceC45848c, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public Object f16164d;

                /* renamed from: e */
                public Object f16165e;

                /* renamed from: f */
                public Object f16166f;

                /* renamed from: g */
                public Object f16167g;

                /* renamed from: h */
                public int f16168h;

                /* renamed from: i */
                public /* synthetic */ Object f16169i;

                /* renamed from: j */
                public final /* synthetic */ C2973k0 f16170j;

                /* renamed from: k */
                public final /* synthetic */ C2970j0 f16171k;

                /* renamed from: l */
                public final /* synthetic */ InterfaceC84103o0 f16172l;

                /* compiled from: Slider.kt */
                @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
                @DebugMetadata(m123674c = "androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1$1$2", m123675f = "Slider.kt", m123676l = {1705}, m123677m = "invokeSuspend")
                /* renamed from: androidx.compose.material3.SliderKt$a0$a$a$a, reason: collision with other inner class name */
                public static final class C89202a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                    /* renamed from: d */
                    public int f16173d;

                    /* renamed from: e */
                    public final /* synthetic */ C2970j0 f16174e;

                    /* renamed from: f */
                    public final /* synthetic */ Ref.BooleanRef f16175f;

                    /* renamed from: g */
                    public final /* synthetic */ InterfaceC0005a f16176g;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C89202a(C2970j0 c2970j0, Ref.BooleanRef booleanRef, InterfaceC0005a interfaceC0005a, Continuation<? super C89202a> continuation) {
                        super(2, continuation);
                        this.f16174e = c2970j0;
                        this.f16175f = booleanRef;
                        this.f16176g = interfaceC0005a;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @NotNull
                    public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                        return new C89202a(this.f16174e, this.f16175f, this.f16176g, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(@NotNull Object obj) {
                        Object objM68194g = C23268a.m68194g();
                        int i14 = this.f16173d;
                        if (i14 == 0) {
                            ResultKt.m122984b(obj);
                            InterfaceC0016l interfaceC0016lM11889a = this.f16174e.m11889a(this.f16175f.f160321d);
                            InterfaceC0005a interfaceC0005a = this.f16176g;
                            this.f16173d = 1;
                            if (interfaceC0016lM11889a.mo18b(interfaceC0005a, this) == objM68194g) {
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
                        return ((C89202a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                    }
                }

                /* compiled from: Slider.kt */
                @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lm1/x;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lm1/x;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
                /* renamed from: androidx.compose.material3.SliderKt$a0$a$a$b */
                public static final class b extends Lambda implements Function1<PointerInputChange, Unit> {

                    /* renamed from: d */
                    public final /* synthetic */ C2973k0 f16177d;

                    /* renamed from: e */
                    public final /* synthetic */ Ref.BooleanRef f16178e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public b(C2973k0 c2973k0, Ref.BooleanRef booleanRef) {
                        super(1);
                        this.f16177d = c2973k0;
                        this.f16178e = booleanRef;
                    }

                    /* renamed from: a */
                    public final void m11469a(@NotNull PointerInputChange pointerInputChange) {
                        float fM61896m = C21061g.m61896m(C45870n.m144493g(pointerInputChange));
                        C2973k0 c2973k0 = this.f16177d;
                        boolean z14 = this.f16178e.f160321d;
                        if (c2973k0.m11939w()) {
                            fM61896m = -fM61896m;
                        }
                        c2973k0.m11940x(z14, fM61896m);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(PointerInputChange pointerInputChange) {
                        m11469a(pointerInputChange);
                        return Unit.f159932a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89201a(C2973k0 c2973k0, C2970j0 c2970j0, InterfaceC84103o0 interfaceC84103o0, Continuation<? super C89201a> continuation) {
                    super(2, continuation);
                    this.f16170j = c2973k0;
                    this.f16171k = c2970j0;
                    this.f16172l = interfaceC84103o0;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    C89201a c89201a = new C89201a(this.f16170j, this.f16171k, this.f16172l, continuation);
                    c89201a.f16169i = obj;
                    return c89201a;
                }

                /* JADX WARN: Removed duplicated region for block: B:37:0x00e0  */
                /* JADX WARN: Removed duplicated region for block: B:54:0x0166  */
                /* JADX WARN: Removed duplicated region for block: B:57:0x0170 A[Catch: CancellationException -> 0x017e, TryCatch #2 {CancellationException -> 0x017e, blocks: (B:55:0x0168, B:57:0x0170, B:58:0x0176), top: B:70:0x0168 }] */
                /* JADX WARN: Removed duplicated region for block: B:58:0x0176 A[Catch: CancellationException -> 0x017e, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x017e, blocks: (B:55:0x0168, B:57:0x0170, B:58:0x0176), top: B:70:0x0168 }] */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r15) {
                    /*
                        Method dump skipped, instructions count: 421
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SliderKt.C2872a0.a.C89201a.invokeSuspend(java.lang.Object):java.lang.Object");
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(@NotNull InterfaceC45848c interfaceC45848c, Continuation<? super Unit> continuation) {
                    return ((C89201a) create(interfaceC45848c, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC45853e0 interfaceC45853e0, C2973k0 c2973k0, C2970j0 c2970j0, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f16161f = interfaceC45853e0;
                this.f16162g = c2973k0;
                this.f16163h = c2970j0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                a aVar = new a(this.f16161f, this.f16162g, this.f16163h, continuation);
                aVar.f16160e = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f16159d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f16160e;
                    InterfaceC45853e0 interfaceC45853e0 = this.f16161f;
                    C89201a c89201a = new C89201a(this.f16162g, this.f16163h, interfaceC84103o0, null);
                    this.f16159d = 1;
                    if (C1900a0.m6816d(interfaceC45853e0, c89201a, this) == objM68194g) {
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
        public C2872a0(C2973k0 c2973k0, InterfaceC0016l interfaceC0016l, InterfaceC0016l interfaceC0016l2, Continuation<? super C2872a0> continuation) {
            super(2, continuation);
            this.f16156f = c2973k0;
            this.f16157g = interfaceC0016l;
            this.f16158h = interfaceC0016l2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            C2872a0 c2872a0 = new C2872a0(this.f16156f, this.f16157g, this.f16158h, continuation);
            c2872a0.f16155e = obj;
            return c2872a0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f16154d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                a aVar = new a((InterfaceC45853e0) this.f16155e, this.f16156f, new C2970j0(this.f16156f, this.f16157g, this.f16158h), null);
                this.f16154d = 1;
                if (C84107p0.m264718e(aVar, this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
            return ((C2872a0) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.SliderKt$b */
    public static final class C2873b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ClosedFloatingPointRange<Float> f16179d;

        /* renamed from: e */
        public final /* synthetic */ Function1<ClosedFloatingPointRange<Float>, Unit> f16180e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f16181f;

        /* renamed from: g */
        public final /* synthetic */ boolean f16182g;

        /* renamed from: h */
        public final /* synthetic */ ClosedFloatingPointRange<Float> f16183h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f16184i;

        /* renamed from: j */
        public final /* synthetic */ C2927b1 f16185j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC0016l f16186k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC0016l f16187l;

        /* renamed from: m */
        public final /* synthetic */ Function3<C2973k0, InterfaceC3048a, Integer, Unit> f16188m;

        /* renamed from: n */
        public final /* synthetic */ Function3<C2973k0, InterfaceC3048a, Integer, Unit> f16189n;

        /* renamed from: o */
        public final /* synthetic */ Function3<C2973k0, InterfaceC3048a, Integer, Unit> f16190o;

        /* renamed from: p */
        public final /* synthetic */ int f16191p;

        /* renamed from: q */
        public final /* synthetic */ int f16192q;

        /* renamed from: r */
        public final /* synthetic */ int f16193r;

        /* renamed from: s */
        public final /* synthetic */ int f16194s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2873b(ClosedFloatingPointRange<Float> closedFloatingPointRange, Function1<? super ClosedFloatingPointRange<Float>, Unit> function1, Modifier modifier, boolean z14, ClosedFloatingPointRange<Float> closedFloatingPointRange2, Function0<Unit> function0, C2927b1 c2927b1, InterfaceC0016l interfaceC0016l, InterfaceC0016l interfaceC0016l2, Function3<? super C2973k0, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function3<? super C2973k0, ? super InterfaceC3048a, ? super Integer, Unit> function32, Function3<? super C2973k0, ? super InterfaceC3048a, ? super Integer, Unit> function33, int i14, int i15, int i16, int i17) {
            super(2);
            this.f16179d = closedFloatingPointRange;
            this.f16180e = function1;
            this.f16181f = modifier;
            this.f16182g = z14;
            this.f16183h = closedFloatingPointRange2;
            this.f16184i = function0;
            this.f16185j = c2927b1;
            this.f16186k = interfaceC0016l;
            this.f16187l = interfaceC0016l2;
            this.f16188m = function3;
            this.f16189n = function32;
            this.f16190o = function33;
            this.f16191p = i14;
            this.f16192q = i15;
            this.f16193r = i16;
            this.f16194s = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            SliderKt.m11441b(this.f16179d, this.f16180e, this.f16181f, this.f16182g, this.f16183h, this.f16184i, this.f16185j, this.f16186k, this.f16187l, this.f16188m, this.f16189n, this.f16190o, this.f16191p, interfaceC3048a, C53512x1.m167679a(this.f16192q | 1), C53512x1.m167679a(this.f16193r), this.f16194s);
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.SliderKt$b0 */
    public static final class C2874b0 extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f16195d;

        /* renamed from: e */
        public final /* synthetic */ ClosedFloatingPointRange<Float> f16196e;

        /* renamed from: f */
        public final /* synthetic */ C2973k0 f16197f;

        /* compiled from: Slider.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "targetValue", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: androidx.compose.material3.SliderKt$b0$a */
        public static final class a extends Lambda implements Function1<Float, Boolean> {

            /* renamed from: d */
            public final /* synthetic */ ClosedFloatingPointRange<Float> f16198d;

            /* renamed from: e */
            public final /* synthetic */ C2973k0 f16199e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ClosedFloatingPointRange<Float> closedFloatingPointRange, C2973k0 c2973k0) {
                super(1);
                this.f16198d = closedFloatingPointRange;
                this.f16199e = c2973k0;
            }

            @NotNull
            /* renamed from: a */
            public final Boolean m11470a(float f14) {
                int iM11932p;
                float fM123978p = C41123b.m123978p(f14, this.f16198d.getStart().floatValue(), this.f16198d.mo123923k().floatValue());
                boolean z14 = false;
                if (this.f16199e.m11932p() > 0 && (iM11932p = this.f16199e.m11932p() + 1) >= 0) {
                    float fAbs = fM123978p;
                    float f15 = fAbs;
                    int i14 = 0;
                    while (true) {
                        float fM168073b = C53612b.m168073b(this.f16198d.getStart().floatValue(), this.f16198d.mo123923k().floatValue(), i14 / (this.f16199e.m11932p() + 1));
                        float f16 = fM168073b - fM123978p;
                        if (Math.abs(f16) <= fAbs) {
                            fAbs = Math.abs(f16);
                            f15 = fM168073b;
                        }
                        if (i14 == iM11932p) {
                            break;
                        }
                        i14++;
                    }
                    fM123978p = f15;
                }
                if (fM123978p != this.f16199e.m11919c()) {
                    long jM11446g = SliderKt.m11446g(fM123978p, this.f16199e.m11917a());
                    if (!C2936e1.m11696e(jM11446g, SliderKt.m11446g(this.f16199e.m11919c(), this.f16199e.m11917a()))) {
                        if (this.f16199e.m11928l() != null) {
                            Function1<C2936e1, Unit> function1M11928l = this.f16199e.m11928l();
                            if (function1M11928l != null) {
                                function1M11928l.invoke(C2936e1.m11693b(jM11446g));
                            }
                        } else {
                            this.f16199e.m11903C(C2936e1.m11698g(jM11446g));
                            this.f16199e.m11901A(C2936e1.m11697f(jM11446g));
                        }
                    }
                    Function0<Unit> function0M11929m = this.f16199e.m11929m();
                    if (function0M11929m != null) {
                        function0M11929m.invoke();
                    }
                    z14 = true;
                }
                return Boolean.valueOf(z14);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Float f14) {
                return m11470a(f14.floatValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2874b0(boolean z14, ClosedFloatingPointRange<Float> closedFloatingPointRange, C2973k0 c2973k0) {
            super(1);
            this.f16195d = z14;
            this.f16196e = closedFloatingPointRange;
            this.f16197f = c2973k0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w interfaceC77038w) {
            if (!this.f16195d) {
                C77035t.m241647l(interfaceC77038w);
            }
            C77035t.m241650m0(interfaceC77038w, null, new a(this.f16196e, this.f16197f), 1, null);
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.SliderKt$c */
    public static final class C2875c extends Lambda implements Function3<C2973k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC0016l f16200d;

        /* renamed from: e */
        public final /* synthetic */ C2927b1 f16201e;

        /* renamed from: f */
        public final /* synthetic */ boolean f16202f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2875c(InterfaceC0016l interfaceC0016l, C2927b1 c2927b1, boolean z14) {
            super(3);
            this.f16200d = interfaceC0016l;
            this.f16201e = c2927b1;
            this.f16202f = z14;
        }

        /* renamed from: a */
        public final void m11471a(@NotNull C2973k0 c2973k0, InterfaceC3048a interfaceC3048a, int i14) {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1884205643, i14, -1, "androidx.compose.material3.RangeSlider.<anonymous> (Slider.kt:620)");
            }
            C2933d1.f16675a.m11629a(this.f16200d, null, this.f16201e, this.f16202f, 0L, interfaceC3048a, 196608, 18);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C2973k0 c2973k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m11471a(c2973k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.SliderKt$c0 */
    public static final class C2876c0 extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f16203d;

        /* renamed from: e */
        public final /* synthetic */ C2939f1 f16204e;

        /* compiled from: Slider.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "targetValue", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: androidx.compose.material3.SliderKt$c0$a */
        public static final class a extends Lambda implements Function1<Float, Boolean> {

            /* renamed from: d */
            public final /* synthetic */ C2939f1 f16205d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2939f1 c2939f1) {
                super(1);
                this.f16205d = c2939f1;
            }

            @NotNull
            /* renamed from: a */
            public final Boolean m11472a(float f14) {
                int iM11744l;
                float fM123978p = C41123b.m123978p(f14, this.f16205d.m11750r().getStart().floatValue(), this.f16205d.m11750r().mo123923k().floatValue());
                boolean z14 = false;
                if (this.f16205d.getSteps() > 0 && (iM11744l = this.f16205d.getSteps() + 1) >= 0) {
                    float fAbs = fM123978p;
                    float f15 = fAbs;
                    int i14 = 0;
                    while (true) {
                        float fM168073b = C53612b.m168073b(this.f16205d.m11750r().getStart().floatValue(), this.f16205d.m11750r().mo123923k().floatValue(), i14 / (this.f16205d.getSteps() + 1));
                        float f16 = fM168073b - fM123978p;
                        if (Math.abs(f16) <= fAbs) {
                            fAbs = Math.abs(f16);
                            f15 = fM168073b;
                        }
                        if (i14 == iM11744l) {
                            break;
                        }
                        i14++;
                    }
                    fM123978p = f15;
                }
                if (fM123978p != this.f16205d.m11749q()) {
                    if (fM123978p != this.f16205d.m11749q()) {
                        if (this.f16205d.m11740h() != null) {
                            Function1<Float, Unit> function1M11740h = this.f16205d.m11740h();
                            if (function1M11740h != null) {
                                function1M11740h.invoke(Float.valueOf(fM123978p));
                            }
                        } else {
                            this.f16205d.m11734H(fM123978p);
                        }
                    }
                    Function0<Unit> function0M11741i = this.f16205d.m11741i();
                    if (function0M11741i != null) {
                        function0M11741i.invoke();
                    }
                    z14 = true;
                }
                return Boolean.valueOf(z14);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Float f14) {
                return m11472a(f14.floatValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2876c0(boolean z14, C2939f1 c2939f1) {
            super(1);
            this.f16203d = z14;
            this.f16204e = c2939f1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w interfaceC77038w) {
            if (!this.f16203d) {
                C77035t.m241647l(interfaceC77038w);
            }
            C77035t.m241650m0(interfaceC77038w, null, new a(this.f16204e), 1, null);
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.SliderKt$d */
    public static final class C2877d extends Lambda implements Function3<C2973k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC0016l f16206d;

        /* renamed from: e */
        public final /* synthetic */ C2927b1 f16207e;

        /* renamed from: f */
        public final /* synthetic */ boolean f16208f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2877d(InterfaceC0016l interfaceC0016l, C2927b1 c2927b1, boolean z14) {
            super(3);
            this.f16206d = interfaceC0016l;
            this.f16207e = c2927b1;
            this.f16208f = z14;
        }

        /* renamed from: a */
        public final void m11473a(@NotNull C2973k0 c2973k0, InterfaceC3048a interfaceC3048a, int i14) {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1016457138, i14, -1, "androidx.compose.material3.RangeSlider.<anonymous> (Slider.kt:627)");
            }
            C2933d1.f16675a.m11629a(this.f16206d, null, this.f16207e, this.f16208f, 0L, interfaceC3048a, 196608, 18);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C2973k0 c2973k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m11473a(c2973k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material3.SliderKt$sliderTapModifier$1", m123675f = "Slider.kt", m123676l = {1627}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.material3.SliderKt$d0 */
    public static final class C2878d0 extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f16209d;

        /* renamed from: e */
        public /* synthetic */ Object f16210e;

        /* renamed from: f */
        public final /* synthetic */ C2939f1 f16211f;

        /* compiled from: Slider.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/foundation/gestures/d0;", "Ld1/g;", "it", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/d0;Ld1/g;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.material3.SliderKt$sliderTapModifier$1$1", m123675f = "Slider.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.material3.SliderKt$d0$a */
        public static final class a extends SuspendLambda implements Function3<InterfaceC1908d0, C21061g, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f16212d;

            /* renamed from: e */
            public /* synthetic */ long f16213e;

            /* renamed from: f */
            public final /* synthetic */ C2939f1 f16214f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2939f1 c2939f1, Continuation<? super a> continuation) {
                super(3, continuation);
                this.f16214f = c2939f1;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(InterfaceC1908d0 interfaceC1908d0, C21061g c21061g, Continuation<? super Unit> continuation) {
                return m279765invoked4ec7I(interfaceC1908d0, c21061g.getPackedValue(), continuation);
            }

            /* renamed from: invoke-d-4ec7I, reason: not valid java name */
            public final Object m279765invoked4ec7I(@NotNull InterfaceC1908d0 interfaceC1908d0, long j14, Continuation<? super Unit> continuation) {
                a aVar = new a(this.f16214f, continuation);
                aVar.f16213e = j14;
                return aVar.invokeSuspend(Unit.f159932a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                C23268a.m68194g();
                if (this.f16212d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.f16214f.m11754v(this.f16213e);
                return Unit.f159932a;
            }
        }

        /* compiled from: Slider.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld1/g;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material3.SliderKt$d0$b */
        public static final class b extends Lambda implements Function1<C21061g, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C2939f1 f16215d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C2939f1 c2939f1) {
                super(1);
                this.f16215d = c2939f1;
            }

            /* renamed from: a */
            public final void m11474a(long j14) {
                this.f16215d.m11737e(0.0f);
                this.f16215d.m11739g().invoke();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C21061g c21061g) {
                m11474a(c21061g.getPackedValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2878d0(C2939f1 c2939f1, Continuation<? super C2878d0> continuation) {
            super(2, continuation);
            this.f16211f = c2939f1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            C2878d0 c2878d0 = new C2878d0(this.f16211f, continuation);
            c2878d0.f16210e = obj;
            return c2878d0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f16209d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f16210e;
                a aVar = new a(this.f16211f, null);
                b bVar = new b(this.f16211f);
                this.f16209d = 1;
                if (C1934q0.m7069j(interfaceC45853e0, null, null, aVar, bVar, this, 3, null) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
            return ((C2878d0) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.SliderKt$e */
    public static final class C2879e extends Lambda implements Function3<C2973k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f16216d;

        /* renamed from: e */
        public final /* synthetic */ C2927b1 f16217e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2879e(boolean z14, C2927b1 c2927b1) {
            super(3);
            this.f16216d = z14;
            this.f16217e = c2927b1;
        }

        /* renamed from: a */
        public final void m11475a(@NotNull C2973k0 c2973k0, InterfaceC3048a interfaceC3048a, int i14) {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1617375262, i14, -1, "androidx.compose.material3.RangeSlider.<anonymous> (Slider.kt:634)");
            }
            C2933d1.f16675a.m11630b(c2973k0, null, this.f16216d, this.f16217e, null, null, 0.0f, 0.0f, interfaceC3048a, (i14 & 14) | 100663296, 242);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C2973k0 c2973k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m11475a(c2973k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.SliderKt$f */
    public static final class C2880f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2973k0 f16218d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f16219e;

        /* renamed from: f */
        public final /* synthetic */ boolean f16220f;

        /* renamed from: g */
        public final /* synthetic */ C2927b1 f16221g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC0016l f16222h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC0016l f16223i;

        /* renamed from: j */
        public final /* synthetic */ Function3<C2973k0, InterfaceC3048a, Integer, Unit> f16224j;

        /* renamed from: k */
        public final /* synthetic */ Function3<C2973k0, InterfaceC3048a, Integer, Unit> f16225k;

        /* renamed from: l */
        public final /* synthetic */ Function3<C2973k0, InterfaceC3048a, Integer, Unit> f16226l;

        /* renamed from: m */
        public final /* synthetic */ int f16227m;

        /* renamed from: n */
        public final /* synthetic */ int f16228n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2880f(C2973k0 c2973k0, Modifier modifier, boolean z14, C2927b1 c2927b1, InterfaceC0016l interfaceC0016l, InterfaceC0016l interfaceC0016l2, Function3<? super C2973k0, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function3<? super C2973k0, ? super InterfaceC3048a, ? super Integer, Unit> function32, Function3<? super C2973k0, ? super InterfaceC3048a, ? super Integer, Unit> function33, int i14, int i15) {
            super(2);
            this.f16218d = c2973k0;
            this.f16219e = modifier;
            this.f16220f = z14;
            this.f16221g = c2927b1;
            this.f16222h = interfaceC0016l;
            this.f16223i = interfaceC0016l2;
            this.f16224j = function3;
            this.f16225k = function32;
            this.f16226l = function33;
            this.f16227m = i14;
            this.f16228n = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            SliderKt.m11440a(this.f16218d, this.f16219e, this.f16220f, this.f16221g, this.f16222h, this.f16223i, this.f16224j, this.f16225k, this.f16226l, interfaceC3048a, C53512x1.m167679a(this.f16227m | 1), this.f16228n);
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.SliderKt$g */
    public static final class C2881g extends Lambda implements Function3<C2973k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC0016l f16229d;

        /* renamed from: e */
        public final /* synthetic */ C2927b1 f16230e;

        /* renamed from: f */
        public final /* synthetic */ boolean f16231f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2881g(InterfaceC0016l interfaceC0016l, C2927b1 c2927b1, boolean z14) {
            super(3);
            this.f16229d = interfaceC0016l;
            this.f16230e = c2927b1;
            this.f16231f = z14;
        }

        /* renamed from: a */
        public final void m11476a(@NotNull C2973k0 c2973k0, InterfaceC3048a interfaceC3048a, int i14) {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1963073082, i14, -1, "androidx.compose.material3.RangeSlider.<anonymous> (Slider.kt:515)");
            }
            C2933d1.f16675a.m11629a(this.f16229d, null, this.f16230e, this.f16231f, 0L, interfaceC3048a, 196608, 18);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C2973k0 c2973k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m11476a(c2973k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.SliderKt$h */
    public static final class C2882h extends Lambda implements Function3<C2973k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC0016l f16232d;

        /* renamed from: e */
        public final /* synthetic */ C2927b1 f16233e;

        /* renamed from: f */
        public final /* synthetic */ boolean f16234f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2882h(InterfaceC0016l interfaceC0016l, C2927b1 c2927b1, boolean z14) {
            super(3);
            this.f16232d = interfaceC0016l;
            this.f16233e = c2927b1;
            this.f16234f = z14;
        }

        /* renamed from: a */
        public final void m11477a(@NotNull C2973k0 c2973k0, InterfaceC3048a interfaceC3048a, int i14) {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1908709951, i14, -1, "androidx.compose.material3.RangeSlider.<anonymous> (Slider.kt:522)");
            }
            C2933d1.f16675a.m11629a(this.f16232d, null, this.f16233e, this.f16234f, 0L, interfaceC3048a, 196608, 18);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C2973k0 c2973k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m11477a(c2973k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.SliderKt$i */
    public static final class C2883i extends Lambda implements Function3<C2973k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f16235d;

        /* renamed from: e */
        public final /* synthetic */ C2927b1 f16236e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2883i(boolean z14, C2927b1 c2927b1) {
            super(3);
            this.f16235d = z14;
            this.f16236e = c2927b1;
        }

        /* renamed from: a */
        public final void m11478a(@NotNull C2973k0 c2973k0, InterfaceC3048a interfaceC3048a, int i14) {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-429193201, i14, -1, "androidx.compose.material3.RangeSlider.<anonymous> (Slider.kt:529)");
            }
            C2933d1.f16675a.m11630b(c2973k0, null, this.f16235d, this.f16236e, null, null, 0.0f, 0.0f, interfaceC3048a, (i14 & 14) | 100663296, 242);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C2973k0 c2973k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m11478a(c2973k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ll2/r;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.SliderKt$j */
    public static final class C2884j extends Lambda implements Function1<C42769r, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2973k0 f16237d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2884j(C2973k0 c2973k0) {
            super(1);
            this.f16237d = c2973k0;
        }

        /* renamed from: a */
        public final void m11479a(long j14) {
            this.f16237d.m11913M(C42769r.m134846g(j14));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C42769r c42769r) {
            m11479a(c42769r.getPackedValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.SliderKt$k */
    public static final class C2885k extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f16238d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2885k(String str) {
            super(1);
            this.f16238d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w interfaceC77038w) {
            C77035t.m241632d0(interfaceC77038w, this.f16238d);
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ll2/r;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.SliderKt$l */
    public static final class C2886l extends Lambda implements Function1<C42769r, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2973k0 f16239d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2886l(C2973k0 c2973k0) {
            super(1);
            this.f16239d = c2973k0;
        }

        /* renamed from: a */
        public final void m11480a(long j14) {
            this.f16239d.m11905E(C42769r.m134846g(j14));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C42769r c42769r) {
            m11480a(c42769r.getPackedValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.SliderKt$m */
    public static final class C2887m extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f16240d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2887m(String str) {
            super(1);
            this.f16240d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w interfaceC77038w) {
            C77035t.m241632d0(interfaceC77038w, this.f16240d);
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.SliderKt$n */
    public static final class C2888n extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f16241d;

        /* renamed from: e */
        public final /* synthetic */ C2973k0 f16242e;

        /* renamed from: f */
        public final /* synthetic */ boolean f16243f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC0016l f16244g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC0016l f16245h;

        /* renamed from: i */
        public final /* synthetic */ Function3<C2973k0, InterfaceC3048a, Integer, Unit> f16246i;

        /* renamed from: j */
        public final /* synthetic */ Function3<C2973k0, InterfaceC3048a, Integer, Unit> f16247j;

        /* renamed from: k */
        public final /* synthetic */ Function3<C2973k0, InterfaceC3048a, Integer, Unit> f16248k;

        /* renamed from: l */
        public final /* synthetic */ int f16249l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2888n(Modifier modifier, C2973k0 c2973k0, boolean z14, InterfaceC0016l interfaceC0016l, InterfaceC0016l interfaceC0016l2, Function3<? super C2973k0, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function3<? super C2973k0, ? super InterfaceC3048a, ? super Integer, Unit> function32, Function3<? super C2973k0, ? super InterfaceC3048a, ? super Integer, Unit> function33, int i14) {
            super(2);
            this.f16241d = modifier;
            this.f16242e = c2973k0;
            this.f16243f = z14;
            this.f16244g = interfaceC0016l;
            this.f16245h = interfaceC0016l2;
            this.f16246i = function3;
            this.f16247j = function32;
            this.f16248k = function33;
            this.f16249l = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            SliderKt.m11442c(this.f16241d, this.f16242e, this.f16243f, this.f16244g, this.f16245h, this.f16246i, this.f16247j, this.f16248k, interfaceC3048a, C53512x1.m167679a(this.f16249l | 1));
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.SliderKt$o */
    public static final class C2889o extends Lambda implements Function3<C2939f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC0016l f16250d;

        /* renamed from: e */
        public final /* synthetic */ C2927b1 f16251e;

        /* renamed from: f */
        public final /* synthetic */ boolean f16252f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2889o(InterfaceC0016l interfaceC0016l, C2927b1 c2927b1, boolean z14) {
            super(3);
            this.f16250d = interfaceC0016l;
            this.f16251e = c2927b1;
            this.f16252f = z14;
        }

        /* renamed from: a */
        public final void m11481a(@NotNull C2939f1 c2939f1, InterfaceC3048a interfaceC3048a, int i14) {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1426271326, i14, -1, "androidx.compose.material3.Slider.<anonymous> (Slider.kt:342)");
            }
            C2933d1.f16675a.m11629a(this.f16250d, null, this.f16251e, this.f16252f, 0L, interfaceC3048a, 196608, 18);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C2939f1 c2939f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m11481a(c2939f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.SliderKt$p */
    public static final class C2890p extends Lambda implements Function3<C2939f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f16253d;

        /* renamed from: e */
        public final /* synthetic */ C2927b1 f16254e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2890p(boolean z14, C2927b1 c2927b1) {
            super(3);
            this.f16253d = z14;
            this.f16254e = c2927b1;
        }

        /* renamed from: a */
        public final void m11482a(@NotNull C2939f1 c2939f1, InterfaceC3048a interfaceC3048a, int i14) {
            if (C3049b.m12463J()) {
                C3049b.m12472S(577038345, i14, -1, "androidx.compose.material3.Slider.<anonymous> (Slider.kt:349)");
            }
            C2933d1.f16675a.m11631c(c2939f1, null, this.f16253d, this.f16254e, null, null, 0.0f, 0.0f, interfaceC3048a, (i14 & 14) | 100663296, 242);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C2939f1 c2939f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m11482a(c2939f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.SliderKt$q */
    public static final class C2891q extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2939f1 f16255d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f16256e;

        /* renamed from: f */
        public final /* synthetic */ boolean f16257f;

        /* renamed from: g */
        public final /* synthetic */ C2927b1 f16258g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC0016l f16259h;

        /* renamed from: i */
        public final /* synthetic */ Function3<C2939f1, InterfaceC3048a, Integer, Unit> f16260i;

        /* renamed from: j */
        public final /* synthetic */ Function3<C2939f1, InterfaceC3048a, Integer, Unit> f16261j;

        /* renamed from: k */
        public final /* synthetic */ int f16262k;

        /* renamed from: l */
        public final /* synthetic */ int f16263l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2891q(C2939f1 c2939f1, Modifier modifier, boolean z14, C2927b1 c2927b1, InterfaceC0016l interfaceC0016l, Function3<? super C2939f1, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function3<? super C2939f1, ? super InterfaceC3048a, ? super Integer, Unit> function32, int i14, int i15) {
            super(2);
            this.f16255d = c2939f1;
            this.f16256e = modifier;
            this.f16257f = z14;
            this.f16258g = c2927b1;
            this.f16259h = interfaceC0016l;
            this.f16260i = function3;
            this.f16261j = function32;
            this.f16262k = i14;
            this.f16263l = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            SliderKt.m11444e(this.f16255d, this.f16256e, this.f16257f, this.f16258g, this.f16259h, this.f16260i, this.f16261j, interfaceC3048a, C53512x1.m167679a(this.f16262k | 1), this.f16263l);
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.SliderKt$r */
    public static final class C2892r extends Lambda implements Function3<C2939f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC0016l f16264d;

        /* renamed from: e */
        public final /* synthetic */ C2927b1 f16265e;

        /* renamed from: f */
        public final /* synthetic */ boolean f16266f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2892r(InterfaceC0016l interfaceC0016l, C2927b1 c2927b1, boolean z14) {
            super(3);
            this.f16264d = interfaceC0016l;
            this.f16265e = c2927b1;
            this.f16266f = z14;
        }

        /* renamed from: a */
        public final void m11483a(@NotNull C2939f1 c2939f1, InterfaceC3048a interfaceC3048a, int i14) {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1756326375, i14, -1, "androidx.compose.material3.Slider.<anonymous> (Slider.kt:260)");
            }
            C2933d1.f16675a.m11629a(this.f16264d, null, this.f16265e, this.f16266f, 0L, interfaceC3048a, 196608, 18);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C2939f1 c2939f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m11483a(c2939f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.SliderKt$s */
    public static final class C2893s extends Lambda implements Function3<C2939f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f16267d;

        /* renamed from: e */
        public final /* synthetic */ C2927b1 f16268e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2893s(boolean z14, C2927b1 c2927b1) {
            super(3);
            this.f16267d = z14;
            this.f16268e = c2927b1;
        }

        /* renamed from: a */
        public final void m11484a(@NotNull C2939f1 c2939f1, InterfaceC3048a interfaceC3048a, int i14) {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2083675534, i14, -1, "androidx.compose.material3.Slider.<anonymous> (Slider.kt:267)");
            }
            C2933d1.f16675a.m11631c(c2939f1, null, this.f16267d, this.f16268e, null, null, 0.0f, 0.0f, interfaceC3048a, (i14 & 14) | 100663296, 242);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C2939f1 c2939f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m11484a(c2939f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.SliderKt$t */
    public static final class C2894t extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f16269d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Float, Unit> f16270e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f16271f;

        /* renamed from: g */
        public final /* synthetic */ boolean f16272g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f16273h;

        /* renamed from: i */
        public final /* synthetic */ C2927b1 f16274i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC0016l f16275j;

        /* renamed from: k */
        public final /* synthetic */ int f16276k;

        /* renamed from: l */
        public final /* synthetic */ Function3<C2939f1, InterfaceC3048a, Integer, Unit> f16277l;

        /* renamed from: m */
        public final /* synthetic */ Function3<C2939f1, InterfaceC3048a, Integer, Unit> f16278m;

        /* renamed from: n */
        public final /* synthetic */ ClosedFloatingPointRange<Float> f16279n;

        /* renamed from: o */
        public final /* synthetic */ int f16280o;

        /* renamed from: p */
        public final /* synthetic */ int f16281p;

        /* renamed from: q */
        public final /* synthetic */ int f16282q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2894t(float f14, Function1<? super Float, Unit> function1, Modifier modifier, boolean z14, Function0<Unit> function0, C2927b1 c2927b1, InterfaceC0016l interfaceC0016l, int i14, Function3<? super C2939f1, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function3<? super C2939f1, ? super InterfaceC3048a, ? super Integer, Unit> function32, ClosedFloatingPointRange<Float> closedFloatingPointRange, int i15, int i16, int i17) {
            super(2);
            this.f16269d = f14;
            this.f16270e = function1;
            this.f16271f = modifier;
            this.f16272g = z14;
            this.f16273h = function0;
            this.f16274i = c2927b1;
            this.f16275j = interfaceC0016l;
            this.f16276k = i14;
            this.f16277l = function3;
            this.f16278m = function32;
            this.f16279n = closedFloatingPointRange;
            this.f16280o = i15;
            this.f16281p = i16;
            this.f16282q = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            SliderKt.m11443d(this.f16269d, this.f16270e, this.f16271f, this.f16272g, this.f16273h, this.f16274i, this.f16275j, this.f16276k, this.f16277l, this.f16278m, this.f16279n, interfaceC3048a, C53512x1.m167679a(this.f16280o | 1), C53512x1.m167679a(this.f16281p), this.f16282q);
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ll2/r;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.SliderKt$u */
    public static final class C2895u extends Lambda implements Function1<C42769r, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2939f1 f16283d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2895u(C2939f1 c2939f1) {
            super(1);
            this.f16283d = c2939f1;
        }

        /* renamed from: a */
        public final void m11485a(long j14) {
            this.f16283d.m11731E(C42769r.m134846g(j14));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C42769r c42769r) {
            m11485a(c42769r.getPackedValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.SliderKt$v */
    public static final class C2896v extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f16284d;

        /* renamed from: e */
        public final /* synthetic */ C2939f1 f16285e;

        /* renamed from: f */
        public final /* synthetic */ boolean f16286f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC0016l f16287g;

        /* renamed from: h */
        public final /* synthetic */ Function3<C2939f1, InterfaceC3048a, Integer, Unit> f16288h;

        /* renamed from: i */
        public final /* synthetic */ Function3<C2939f1, InterfaceC3048a, Integer, Unit> f16289i;

        /* renamed from: j */
        public final /* synthetic */ int f16290j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2896v(Modifier modifier, C2939f1 c2939f1, boolean z14, InterfaceC0016l interfaceC0016l, Function3<? super C2939f1, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function3<? super C2939f1, ? super InterfaceC3048a, ? super Integer, Unit> function32, int i14) {
            super(2);
            this.f16284d = modifier;
            this.f16285e = c2939f1;
            this.f16286f = z14;
            this.f16287g = interfaceC0016l;
            this.f16288h = function3;
            this.f16289i = function32;
            this.f16290j = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            SliderKt.m11445f(this.f16284d, this.f16285e, this.f16286f, this.f16287g, this.f16288h, this.f16289i, interfaceC3048a, C53512x1.m167679a(this.f16290j | 1));
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lxv3/o0;", "", "it", "", "<anonymous>", "(Lxv3/o0;F)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material3.SliderKt$SliderImpl$drag$1$1", m123675f = "Slider.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.material3.SliderKt$w */
    public static final class C2897w extends SuspendLambda implements Function3<InterfaceC84103o0, Float, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f16291d;

        /* renamed from: e */
        public final /* synthetic */ C2939f1 f16292e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2897w(C2939f1 c2939f1, Continuation<? super C2897w> continuation) {
            super(3, continuation);
            this.f16292e = c2939f1;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC84103o0 interfaceC84103o0, Float f14, Continuation<? super Unit> continuation) {
            return invoke(interfaceC84103o0, f14.floatValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f16291d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f16292e.m11739g().invoke();
            return Unit.f159932a;
        }

        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, float f14, Continuation<? super Unit> continuation) {
            return new C2897w(this.f16292e, continuation).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.material3.SliderKt", m123675f = "Slider.kt", m123676l = {1426}, m123677m = "awaitSlop-8vUncbI")
    /* renamed from: androidx.compose.material3.SliderKt$x */
    public static final class C2898x extends ContinuationImpl {

        /* renamed from: d */
        public Object f16293d;

        /* renamed from: e */
        public /* synthetic */ Object f16294e;

        /* renamed from: f */
        public int f16295f;

        public C2898x(Continuation<? super C2898x> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f16294e = obj;
            this.f16295f |= Integer.MIN_VALUE;
            return SliderKt.m11458s(null, 0L, 0, this);
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lm1/x;", "pointerInput", "", "offset", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lm1/x;F)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.SliderKt$y */
    public static final class C2899y extends Lambda implements Function2<PointerInputChange, Float, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Ref.FloatRef f16296d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2899y(Ref.FloatRef floatRef) {
            super(2);
            this.f16296d = floatRef;
        }

        /* renamed from: a */
        public final void m11486a(@NotNull PointerInputChange pointerInputChange, float f14) {
            pointerInputChange.m144570a();
            this.f16296d.f160325d = f14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(PointerInputChange pointerInputChange, Float f14) {
            m11486a(pointerInputChange, f14.floatValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.SliderKt$z */
    public static final class C2900z extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f16297d;

        /* renamed from: e */
        public final /* synthetic */ ClosedFloatingPointRange<Float> f16298e;

        /* renamed from: f */
        public final /* synthetic */ C2973k0 f16299f;

        /* compiled from: Slider.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "targetValue", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: androidx.compose.material3.SliderKt$z$a */
        public static final class a extends Lambda implements Function1<Float, Boolean> {

            /* renamed from: d */
            public final /* synthetic */ ClosedFloatingPointRange<Float> f16300d;

            /* renamed from: e */
            public final /* synthetic */ C2973k0 f16301e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ClosedFloatingPointRange<Float> closedFloatingPointRange, C2973k0 c2973k0) {
                super(1);
                this.f16300d = closedFloatingPointRange;
                this.f16301e = c2973k0;
            }

            @NotNull
            /* renamed from: a */
            public final Boolean m11487a(float f14) {
                int iM11923g;
                float fM123978p = C41123b.m123978p(f14, this.f16300d.getStart().floatValue(), this.f16300d.mo123923k().floatValue());
                boolean z14 = false;
                if (this.f16301e.m11923g() > 0 && (iM11923g = this.f16301e.m11923g() + 1) >= 0) {
                    float fAbs = fM123978p;
                    float f15 = fAbs;
                    int i14 = 0;
                    while (true) {
                        float fM168073b = C53612b.m168073b(this.f16300d.getStart().floatValue(), this.f16300d.mo123923k().floatValue(), i14 / (this.f16301e.m11923g() + 1));
                        float f16 = fM168073b - fM123978p;
                        if (Math.abs(f16) <= fAbs) {
                            fAbs = Math.abs(f16);
                            f15 = fM168073b;
                        }
                        if (i14 == iM11923g) {
                            break;
                        }
                        i14++;
                    }
                    fM123978p = f15;
                }
                if (fM123978p != this.f16301e.m11917a()) {
                    long jM11446g = SliderKt.m11446g(this.f16301e.m11919c(), fM123978p);
                    if (!C2936e1.m11696e(jM11446g, SliderKt.m11446g(this.f16301e.m11919c(), this.f16301e.m11917a()))) {
                        if (this.f16301e.m11928l() != null) {
                            Function1<C2936e1, Unit> function1M11928l = this.f16301e.m11928l();
                            if (function1M11928l != null) {
                                function1M11928l.invoke(C2936e1.m11693b(jM11446g));
                            }
                        } else {
                            this.f16301e.m11903C(C2936e1.m11698g(jM11446g));
                            this.f16301e.m11901A(C2936e1.m11697f(jM11446g));
                        }
                    }
                    Function0<Unit> function0M11929m = this.f16301e.m11929m();
                    if (function0M11929m != null) {
                        function0M11929m.invoke();
                    }
                    z14 = true;
                }
                return Boolean.valueOf(z14);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Float f14) {
                return m11487a(f14.floatValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2900z(boolean z14, ClosedFloatingPointRange<Float> closedFloatingPointRange, C2973k0 c2973k0) {
            super(1);
            this.f16297d = z14;
            this.f16298e = closedFloatingPointRange;
            this.f16299f = c2973k0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w interfaceC77038w) {
            if (!this.f16297d) {
                C77035t.m241647l(interfaceC77038w);
            }
            C77035t.m241650m0(interfaceC77038w, null, new a(this.f16298e, this.f16299f), 1, null);
        }
    }

    static {
        C42556q c42556q = C42556q.f169424a;
        f16130a = c42556q.m134042n();
        float fM134040l = c42556q.m134040l();
        f16131b = fM134040l;
        float fM134038j = c42556q.m134038j();
        f16132c = fM134038j;
        f16133d = C42760i.m134774b(fM134040l, fM134038j);
        f16134e = c42556q.m134029a();
        f16135f = C42759h.m134762p(2);
    }

    /* renamed from: A */
    public static final long m11435A(float f14, float f15, long j14, float f16, float f17) {
        return m11446g(m11465z(f14, f15, C2936e1.m11698g(j14), f16, f17), m11465z(f14, f15, C2936e1.m11697f(j14), f16, f17));
    }

    /* renamed from: B */
    public static final Modifier m11436B(Modifier modifier, C2939f1 c2939f1, boolean z14) {
        return C1964k1.m7191b(C77028m.m241498f(modifier, false, new C2876c0(z14, c2939f1), 1, null).then(C2950a.m11792b()), c2939f1.m11749q(), C45420c.m143229b(c2939f1.m11750r().getStart().floatValue(), c2939f1.m11750r().mo123923k().floatValue()), c2939f1.getSteps());
    }

    /* renamed from: C */
    public static final Modifier m11437C(Modifier modifier, C2939f1 c2939f1, InterfaceC0016l interfaceC0016l, boolean z14) {
        return z14 ? C45869m0.m144484c(modifier, c2939f1, interfaceC0016l, new C2878d0(c2939f1, null)) : modifier;
    }

    /* renamed from: D */
    public static final float m11438D(float f14, float[] fArr, float f15, float f16) {
        Float fValueOf;
        if (fArr.length == 0) {
            fValueOf = null;
        } else {
            float f17 = fArr[0];
            int iM123245a0 = ArraysKt___ArraysKt.m123245a0(fArr);
            if (iM123245a0 == 0) {
                fValueOf = Float.valueOf(f17);
            } else {
                float fAbs = Math.abs(C53612b.m168073b(f15, f16, f17) - f14);
                IntIterator it = new IntRange(1, iM123245a0).iterator();
                while (it.hasNext()) {
                    float f18 = fArr[it.nextInt()];
                    float fAbs2 = Math.abs(C53612b.m168073b(f15, f16, f18) - f14);
                    if (Float.compare(fAbs, fAbs2) > 0) {
                        f17 = f18;
                        fAbs = fAbs2;
                    }
                }
                fValueOf = Float.valueOf(f17);
            }
        }
        return fValueOf != null ? C53612b.m168073b(f15, f16, fValueOf.floatValue()) : f14;
    }

    /* renamed from: E */
    public static final float[] m11439E(int i14) {
        if (i14 == 0) {
            return new float[0];
        }
        int i15 = i14 + 2;
        float[] fArr = new float[i15];
        for (int i16 = 0; i16 < i15; i16++) {
            fArr[i16] = i16 / (i14 + 1);
        }
        return fArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:160:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00fc  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m11440a(@org.jetbrains.annotations.NotNull androidx.compose.material3.C2973k0 r22, androidx.compose.p019ui.Modifier r23, boolean r24, androidx.compose.material3.C2927b1 r25, p002a0.InterfaceC0016l r26, p002a0.InterfaceC0016l r27, kotlin.jvm.functions.Function3<? super androidx.compose.material3.C2973k0, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r28, kotlin.jvm.functions.Function3<? super androidx.compose.material3.C2973k0, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r29, kotlin.jvm.functions.Function3<? super androidx.compose.material3.C2973k0, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r30, androidx.compose.runtime.InterfaceC3048a r31, int r32, int r33) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 587
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SliderKt.m11440a(androidx.compose.material3.k0, androidx.compose.ui.Modifier, boolean, androidx.compose.material3.b1, a0.l, a0.l, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:243:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011a  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m11441b(@org.jetbrains.annotations.NotNull kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r31, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super kotlin.ranges.ClosedFloatingPointRange<java.lang.Float>, kotlin.Unit> r32, androidx.compose.p019ui.Modifier r33, boolean r34, kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r35, kotlin.jvm.functions.Function0<kotlin.Unit> r36, androidx.compose.material3.C2927b1 r37, p002a0.InterfaceC0016l r38, p002a0.InterfaceC0016l r39, kotlin.jvm.functions.Function3<? super androidx.compose.material3.C2973k0, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r40, kotlin.jvm.functions.Function3<? super androidx.compose.material3.C2973k0, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r41, kotlin.jvm.functions.Function3<? super androidx.compose.material3.C2973k0, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r42, int r43, androidx.compose.runtime.InterfaceC3048a r44, int r45, int r46, int r47) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 996
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SliderKt.m11441b(kotlin.ranges.ClosedFloatingPointRange, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, kotlin.ranges.ClosedFloatingPointRange, kotlin.jvm.functions.Function0, androidx.compose.material3.b1, a0.l, a0.l, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, int, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final void m11442c(Modifier modifier, final C2973k0 c2973k0, boolean z14, InterfaceC0016l interfaceC0016l, InterfaceC0016l interfaceC0016l2, Function3<? super C2973k0, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function3<? super C2973k0, ? super InterfaceC3048a, ? super Integer, Unit> function32, Function3<? super C2973k0, ? super InterfaceC3048a, ? super Integer, Unit> function33, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        Modifier modifier2;
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1411725677);
        if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c2973k0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC0016l) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC0016l2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function32) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function33) ? 8388608 : 4194304;
        }
        if ((4793491 & i15) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1411725677, i15, -1, "androidx.compose.material3.RangeSliderImpl (Slider.kt:735)");
            }
            c2973k0.m11912L(interfaceC3048aMo12172C.mo12231e(C3448c1.m14932m()) == EnumC42771t.Rtl);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM11463x = m11463x(companion, c2973k0, interfaceC0016l, interfaceC0016l2, z14);
            C2965p.Companion companion2 = C2965p.INSTANCE;
            String strM11878a = C2966q.m11878a(C2965p.m11877a(C3067R.string.range_start), interfaceC3048aMo12172C, 0);
            String strM11878a2 = C2966q.m11878a(C2965p.m11877a(C3067R.string.range_end), interfaceC3048aMo12172C, 0);
            Modifier modifierThen = C2043r1.m7583r(C2998t.m12048b(modifier2), f16131b, f16130a, 0.0f, 0.0f, 12, null).then(modifierM11463x);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c2973k0);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new InterfaceC3321k0() { // from class: androidx.compose.material3.SliderKt$RangeSliderImpl$2$1

                    /* compiled from: Slider.kt */
                    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
                    /* renamed from: androidx.compose.material3.SliderKt$RangeSliderImpl$2$1$a */
                    public static final class C2869a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

                        /* renamed from: d */
                        public final /* synthetic */ AbstractC3298c1 f16137d;

                        /* renamed from: e */
                        public final /* synthetic */ int f16138e;

                        /* renamed from: f */
                        public final /* synthetic */ int f16139f;

                        /* renamed from: g */
                        public final /* synthetic */ AbstractC3298c1 f16140g;

                        /* renamed from: h */
                        public final /* synthetic */ int f16141h;

                        /* renamed from: i */
                        public final /* synthetic */ int f16142i;

                        /* renamed from: j */
                        public final /* synthetic */ AbstractC3298c1 f16143j;

                        /* renamed from: k */
                        public final /* synthetic */ int f16144k;

                        /* renamed from: l */
                        public final /* synthetic */ int f16145l;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C2869a(AbstractC3298c1 abstractC3298c1, int i14, int i15, AbstractC3298c1 abstractC3298c12, int i16, int i17, AbstractC3298c1 abstractC3298c13, int i18, int i19) {
                            super(1);
                            this.f16137d = abstractC3298c1;
                            this.f16138e = i14;
                            this.f16139f = i15;
                            this.f16140g = abstractC3298c12;
                            this.f16141h = i16;
                            this.f16142i = i17;
                            this.f16143j = abstractC3298c13;
                            this.f16144k = i18;
                            this.f16145l = i19;
                        }

                        /* renamed from: a */
                        public final void m11466a(@NotNull AbstractC3298c1.a aVar) {
                            AbstractC3298c1.a.m14006m(aVar, this.f16137d, this.f16138e, this.f16139f, 0.0f, 4, null);
                            AbstractC3298c1.a.m14006m(aVar, this.f16140g, this.f16141h, this.f16142i, 0.0f, 4, null);
                            AbstractC3298c1.a.m14006m(aVar, this.f16143j, this.f16144k, this.f16145l, 0.0f, 4, null);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
                            m11466a(aVar);
                            return Unit.f159932a;
                        }
                    }

                    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
                    @NotNull
                    /* renamed from: c */
                    public final InterfaceC3324l0 mo6306c(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull List<? extends InterfaceC3318j0> list, long j14) {
                        long j15 = j14;
                        int size = list.size();
                        int i16 = 0;
                        int i17 = 0;
                        while (i17 < size) {
                            InterfaceC3318j0 interfaceC3318j0 = list.get(i17);
                            if (C3352y.m14164a(interfaceC3318j0) == EnumC2947i0.STARTTHUMB) {
                                AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(j15);
                                int size2 = list.size();
                                int i18 = 0;
                                while (i18 < size2) {
                                    InterfaceC3318j0 interfaceC3318j02 = list.get(i18);
                                    if (C3352y.m14164a(interfaceC3318j02) == EnumC2947i0.ENDTHUMB) {
                                        AbstractC3298c1 abstractC3298c1Mo14089Y02 = interfaceC3318j02.mo14089Y0(j15);
                                        int size3 = list.size();
                                        while (i16 < size3) {
                                            InterfaceC3318j0 interfaceC3318j03 = list.get(i16);
                                            if (C3352y.m14164a(interfaceC3318j03) == EnumC2947i0.TRACK) {
                                                AbstractC3298c1 abstractC3298c1Mo14089Y03 = interfaceC3318j03.mo14089Y0(C42753b.m134719d(C42754c.m134754p(j15, (-(abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() + abstractC3298c1Mo14089Y02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String())) / 2, 0, 2, null), 0, 0, 0, 0, 11, null));
                                                int i19 = abstractC3298c1Mo14089Y03.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() + ((abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() + abstractC3298c1Mo14089Y02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / 2);
                                                int iMax = Math.max(abstractC3298c1Mo14089Y03.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), Math.max(abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), abstractC3298c1Mo14089Y02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()));
                                                c2973k0.m11915O(abstractC3298c1Mo14089Y03.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String());
                                                c2973k0.m11914N(i19);
                                                c2973k0.m11916P();
                                                return InterfaceC3327m0.m14130T0(interfaceC3327m0, i19, iMax, null, new C2869a(abstractC3298c1Mo14089Y03, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() / 2, (iMax - abstractC3298c1Mo14089Y03.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) / 2, abstractC3298c1Mo14089Y0, C38171b.m114355d(abstractC3298c1Mo14089Y03.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() * c2973k0.m11922f()), (iMax - abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) / 2, abstractC3298c1Mo14089Y02, C38171b.m114355d((abstractC3298c1Mo14089Y03.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() * c2973k0.m11921e()) + ((abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() - abstractC3298c1Mo14089Y02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / 2)), (iMax - abstractC3298c1Mo14089Y02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) / 2), 4, null);
                                            }
                                            i16++;
                                            j15 = j14;
                                        }
                                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                                    }
                                    i18++;
                                    j15 = j14;
                                }
                                throw new NoSuchElementException("Collection contains no element matching the predicate.");
                            }
                            i17++;
                            j15 = j14;
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC3321k0 interfaceC3321k0 = (InterfaceC3321k0) objMo12199O;
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierThen);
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
            int i16 = i15;
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            Modifier modifierM7565I = C2043r1.m7565I(C3352y.m14165b(companion, EnumC2947i0.STARTTHUMB), null, false, 3, null);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(c2973k0);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new C2884j(c2973k0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Modifier modifierM11464y = m11464y(C3351x0.m14163a(modifierM7565I, (Function1) objMo12199O2), c2973k0, z14);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(strM11878a);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new C2885k(strM11878a);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            Modifier modifierM6656b = FocusableKt.m6656b(C77028m.m241497e(modifierM11464y, true, (Function1) objMo12199O3), z14, interfaceC0016l);
            InterfaceC3070c.Companion companion4 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion4.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6656b);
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
            int i17 = (i16 >> 3) & 14;
            function3.invoke(c2973k0, interfaceC3048aMo12172C, Integer.valueOf(((i16 >> 12) & 112) | i17));
            interfaceC3048aMo12172C.mo12244l();
            Modifier modifierM7565I2 = C2043r1.m7565I(C3352y.m14165b(companion, EnumC2947i0.ENDTHUMB), null, false, 3, null);
            boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(c2973k0);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new C2886l(c2973k0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            Modifier modifierM11462w = m11462w(C3351x0.m14163a(modifierM7565I2, (Function1) objMo12199O4), c2973k0, z14);
            boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(strM11878a2);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t2 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O5 = new C2887m(strM11878a2);
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            Modifier modifierM6656b2 = FocusableKt.m6656b(C77028m.m241497e(modifierM11462w, true, (Function1) objMo12199O5), z14, interfaceC0016l2);
            InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion4.m12812o(), false);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6656b2);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a3);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7207h2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            function32.invoke(c2973k0, interfaceC3048aMo12172C, Integer.valueOf(((i16 >> 15) & 112) | i17));
            interfaceC3048aMo12172C.mo12244l();
            Modifier modifierM14165b = C3352y.m14165b(companion, EnumC2947i0.TRACK);
            InterfaceC3321k0 interfaceC3321k0M7207h3 = BoxKt.m7207h(companion4.m12812o(), false);
            int iM167445a4 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM14165b);
            Function0<InterfaceC3377c> function0M14357a4 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a4);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7207h3, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion3.m14358b();
            if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
            }
            C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion3.m14362f());
            function33.invoke(c2973k0, interfaceC3048aMo12172C, Integer.valueOf(((i16 >> 18) & 112) | i17));
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new C2888n(modifier, c2973k0, z14, interfaceC0016l, interfaceC0016l2, function3, function32, function33, i14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:197:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f8  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m11443d(float r27, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r28, androidx.compose.p019ui.Modifier r29, boolean r30, kotlin.jvm.functions.Function0<kotlin.Unit> r31, androidx.compose.material3.C2927b1 r32, p002a0.InterfaceC0016l r33, int r34, kotlin.jvm.functions.Function3<? super androidx.compose.material3.C2939f1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r35, kotlin.jvm.functions.Function3<? super androidx.compose.material3.C2939f1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r36, kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r37, androidx.compose.runtime.InterfaceC3048a r38, int r39, int r40, int r41) {
        /*
            Method dump skipped, instructions count: 727
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SliderKt.m11443d(float, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function0, androidx.compose.material3.b1, a0.l, int, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, kotlin.ranges.ClosedFloatingPointRange, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0108  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m11444e(@org.jetbrains.annotations.NotNull androidx.compose.material3.C2939f1 r17, androidx.compose.p019ui.Modifier r18, boolean r19, androidx.compose.material3.C2927b1 r20, p002a0.InterfaceC0016l r21, kotlin.jvm.functions.Function3<? super androidx.compose.material3.C2939f1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r22, kotlin.jvm.functions.Function3<? super androidx.compose.material3.C2939f1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, int r25, int r26) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SliderKt.m11444e(androidx.compose.material3.f1, androidx.compose.ui.Modifier, boolean, androidx.compose.material3.b1, a0.l, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final void m11445f(Modifier modifier, final C2939f1 c2939f1, boolean z14, InterfaceC0016l interfaceC0016l, Function3<? super C2939f1, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function3<? super C2939f1, ? super InterfaceC3048a, ? super Integer, Unit> function32, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1390990089);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c2939f1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC0016l) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function3) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function32) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1390990089, i15, -1, "androidx.compose.material3.SliderImpl (Slider.kt:664)");
            }
            c2939f1.m11730D(interfaceC3048aMo12172C.mo12231e(C3448c1.m14932m()) == EnumC42771t.Rtl);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM11437C = m11437C(companion, c2939f1, interfaceC0016l, z14);
            int i16 = i15;
            EnumC1906c0 enumC1906c0 = EnumC1906c0.Horizontal;
            boolean zM11753u = c2939f1.getIsRtl();
            boolean zM11752t = c2939f1.m11752t();
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c2939f1);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new C2897w(c2939f1, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Modifier modifierThen = FocusableKt.m6656b(m11436B(C2043r1.m7583r(C2998t.m12048b(modifier), f16131b, f16130a, 0.0f, 0.0f, 12, null), c2939f1, z14), z14, interfaceC0016l).then(modifierM11437C).then(C1945w.m7117h(companion, c2939f1, enumC1906c0, z14, interfaceC0016l, zM11752t, null, (Function3) objMo12199O, zM11753u, 32, null));
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(c2939f1);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new InterfaceC3321k0() { // from class: androidx.compose.material3.SliderKt$SliderImpl$2$1

                    /* compiled from: Slider.kt */
                    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
                    /* renamed from: androidx.compose.material3.SliderKt$SliderImpl$2$1$a */
                    public static final class C2870a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

                        /* renamed from: d */
                        public final /* synthetic */ AbstractC3298c1 f16147d;

                        /* renamed from: e */
                        public final /* synthetic */ int f16148e;

                        /* renamed from: f */
                        public final /* synthetic */ int f16149f;

                        /* renamed from: g */
                        public final /* synthetic */ AbstractC3298c1 f16150g;

                        /* renamed from: h */
                        public final /* synthetic */ int f16151h;

                        /* renamed from: i */
                        public final /* synthetic */ int f16152i;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C2870a(AbstractC3298c1 abstractC3298c1, int i14, int i15, AbstractC3298c1 abstractC3298c12, int i16, int i17) {
                            super(1);
                            this.f16147d = abstractC3298c1;
                            this.f16148e = i14;
                            this.f16149f = i15;
                            this.f16150g = abstractC3298c12;
                            this.f16151h = i16;
                            this.f16152i = i17;
                        }

                        /* renamed from: a */
                        public final void m11467a(@NotNull AbstractC3298c1.a aVar) {
                            AbstractC3298c1.a.m14006m(aVar, this.f16147d, this.f16148e, this.f16149f, 0.0f, 4, null);
                            AbstractC3298c1.a.m14006m(aVar, this.f16150g, this.f16151h, this.f16152i, 0.0f, 4, null);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
                            m11467a(aVar);
                            return Unit.f159932a;
                        }
                    }

                    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
                    @NotNull
                    /* renamed from: c */
                    public final InterfaceC3324l0 mo6306c(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull List<? extends InterfaceC3318j0> list, long j14) {
                        int size = list.size();
                        int i17 = 0;
                        for (int i18 = 0; i18 < size; i18++) {
                            InterfaceC3318j0 interfaceC3318j0 = list.get(i18);
                            if (C3352y.m14164a(interfaceC3318j0) == EnumC2930c1.THUMB) {
                                long j15 = j14;
                                AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(j15);
                                int size2 = list.size();
                                while (i17 < size2) {
                                    InterfaceC3318j0 interfaceC3318j02 = list.get(i17);
                                    if (C3352y.m14164a(interfaceC3318j02) == EnumC2930c1.TRACK) {
                                        AbstractC3298c1 abstractC3298c1Mo14089Y02 = interfaceC3318j02.mo14089Y0(C42753b.m134719d(C42754c.m134754p(j15, -abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), 0, 2, null), 0, 0, 0, 0, 11, null));
                                        int i19 = abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() + abstractC3298c1Mo14089Y02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
                                        int iMax = Math.max(abstractC3298c1Mo14089Y02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String());
                                        c2939f1.m11736J(abstractC3298c1Mo14089Y02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), i19);
                                        return InterfaceC3327m0.m14130T0(interfaceC3327m0, i19, iMax, null, new C2870a(abstractC3298c1Mo14089Y02, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() / 2, (iMax - abstractC3298c1Mo14089Y02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) / 2, abstractC3298c1Mo14089Y0, C38171b.m114355d(abstractC3298c1Mo14089Y02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() * c2939f1.m11738f()), (iMax - abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) / 2), 4, null);
                                    }
                                    i17++;
                                    j15 = j14;
                                }
                                throw new NoSuchElementException("Collection contains no element matching the predicate.");
                            }
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC3321k0 interfaceC3321k0 = (InterfaceC3321k0) objMo12199O2;
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierThen);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            Modifier modifierM7565I = C2043r1.m7565I(C3352y.m14165b(companion, EnumC2930c1.THUMB), null, false, 3, null);
            boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(c2939f1);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new C2895u(c2939f1);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            Modifier modifierM14163a = C3351x0.m14163a(modifierM7565I, (Function1) objMo12199O3);
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion3.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM14163a);
            Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            int i17 = (i16 >> 3) & 14;
            function3.invoke(c2939f1, interfaceC3048aMo12172C, Integer.valueOf(((i16 >> 9) & 112) | i17));
            interfaceC3048aMo12172C.mo12244l();
            Modifier modifierM14165b = C3352y.m14165b(companion, EnumC2930c1.TRACK);
            InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion3.m12812o(), false);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM14165b);
            Function0<InterfaceC3377c> function0M14357a3 = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a3);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7207h2, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion2.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion2.m14362f());
            function32.invoke(c2939f1, interfaceC3048aMo12172C, Integer.valueOf(((i16 >> 12) & 112) | i17));
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new C2896v(modifier, c2939f1, z14, interfaceC0016l, function3, function32, i14));
        }
    }

    /* renamed from: g */
    public static final long m11446g(float f14, float f15) {
        if ((Float.isNaN(f14) && Float.isNaN(f15)) || f14 <= f15 + 1.0E-4d) {
            return C2936e1.m11694c((Float.floatToRawIntBits(f15) & 4294967295L) | (Float.floatToRawIntBits(f14) << 32));
        }
        throw new IllegalArgumentException(("start(" + f14 + ") must be <= endInclusive(" + f15 + ')').toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m11458s(p421m1.InterfaceC45848c r8, long r9, int r11, kotlin.coroutines.Continuation<? super kotlin.Pair<p421m1.PointerInputChange, java.lang.Float>> r12) {
        /*
            boolean r0 = r12 instanceof androidx.compose.material3.SliderKt.C2898x
            if (r0 == 0) goto L14
            r0 = r12
            androidx.compose.material3.SliderKt$x r0 = (androidx.compose.material3.SliderKt.C2898x) r0
            int r1 = r0.f16295f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f16295f = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            androidx.compose.material3.SliderKt$x r0 = new androidx.compose.material3.SliderKt$x
            r0.<init>(r12)
            goto L12
        L1a:
            java.lang.Object r12 = r6.f16294e
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r6.f16295f
            r2 = 1
            if (r1 == 0) goto L37
            if (r1 != r2) goto L2f
            java.lang.Object r8 = r6.f16293d
            kotlin.jvm.internal.Ref$FloatRef r8 = (kotlin.jvm.internal.Ref.FloatRef) r8
            kotlin.ResultKt.m122984b(r12)
            goto L55
        L2f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L37:
            kotlin.ResultKt.m122984b(r12)
            kotlin.jvm.internal.Ref$FloatRef r12 = new kotlin.jvm.internal.Ref$FloatRef
            r12.<init>()
            androidx.compose.material3.SliderKt$y r5 = new androidx.compose.material3.SliderKt$y
            r5.<init>(r12)
            r6.f16293d = r12
            r6.f16295f = r2
            r1 = r8
            r2 = r9
            r4 = r11
            java.lang.Object r8 = androidx.compose.material3.internal.C2956g.m11848a(r1, r2, r4, r5, r6)
            if (r8 != r0) goto L52
            return r0
        L52:
            r7 = r12
            r12 = r8
            r8 = r7
        L55:
            m1.x r12 = (p421m1.PointerInputChange) r12
            if (r12 == 0) goto L64
            float r8 = r8.f160325d
            java.lang.Float r8 = kotlin.coroutines.jvm.internal.Boxing.m123671c(r8)
            kotlin.Pair r8 = kotlin.TuplesKt.m122991a(r12, r8)
            return r8
        L64:
            r8 = 0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SliderKt.m11458s(m1.c, long, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: t */
    public static final float m11459t(float f14, float f15, float f16) {
        float f17 = f15 - f14;
        return C41123b.m123978p(f17 == 0.0f ? 0.0f : (f16 - f14) / f17, 0.0f, 1.0f);
    }

    /* renamed from: u */
    public static final float m11460u() {
        return f16130a;
    }

    /* renamed from: v */
    public static final boolean m11461v(long j14) {
        return j14 != C2936e1.INSTANCE.m11702a();
    }

    /* renamed from: w */
    public static final Modifier m11462w(Modifier modifier, C2973k0 c2973k0, boolean z14) {
        ClosedFloatingPointRange<Float> closedFloatingPointRangeM143229b = C45420c.m143229b(c2973k0.m11919c(), c2973k0.m11938v().mo123923k().floatValue());
        return C1964k1.m7191b(C77028m.m241498f(modifier, false, new C2900z(z14, closedFloatingPointRangeM143229b, c2973k0), 1, null).then(C2950a.m11792b()), c2973k0.m11917a(), closedFloatingPointRangeM143229b, c2973k0.m11923g());
    }

    /* renamed from: x */
    public static final Modifier m11463x(Modifier modifier, C2973k0 c2973k0, InterfaceC0016l interfaceC0016l, InterfaceC0016l interfaceC0016l2, boolean z14) {
        return z14 ? C45869m0.m144486e(modifier, new Object[]{interfaceC0016l, interfaceC0016l2, c2973k0}, new C2872a0(c2973k0, interfaceC0016l, interfaceC0016l2, null)) : modifier;
    }

    /* renamed from: y */
    public static final Modifier m11464y(Modifier modifier, C2973k0 c2973k0, boolean z14) {
        ClosedFloatingPointRange<Float> closedFloatingPointRangeM143229b = C45420c.m143229b(c2973k0.m11938v().getStart().floatValue(), c2973k0.m11917a());
        return C1964k1.m7191b(C77028m.m241498f(modifier, false, new C2874b0(z14, closedFloatingPointRangeM143229b, c2973k0), 1, null).then(C2950a.m11792b()), c2973k0.m11919c(), closedFloatingPointRangeM143229b, c2973k0.m11932p());
    }

    /* renamed from: z */
    public static final float m11465z(float f14, float f15, float f16, float f17, float f18) {
        return C53612b.m168073b(f17, f18, m11459t(f14, f15, f16));
    }
}
