package p421m1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.input.pointer.PointerInputResetException;
import androidx.compose.p019ui.platform.InterfaceC3450c3;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21067m;
import p165d1.C21068n;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p500p0.C59138b;
import p501p1.C59269h;
import xv3.C84086k;
import xv3.C84106p;
import xv3.EnumC84111q0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84098n;
import xv3.InterfaceC84103o0;

/* compiled from: SuspendingPointerInputFilter.kt */
@Metadata(m122959d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001WB^\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0005\u0018\u00010\b\u0012'\u0010\u000e\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00050\n¢\u0006\u0002\b\r¢\u0006\u0004\b\u000f\u0010\u0010J`\u0010\u0011\u001a\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0012\u0010\t\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0005\u0018\u00010\b2'\u0010\u000e\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00050\n¢\u0006\u0002\b\rH\u0000¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0013J*\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001f\u0010\u0013J?\u0010#\u001a\u00028\u0000\"\u0004\b\u0000\u0010 2'\u0010\"\u001a#\b\u0001\u0012\u0004\u0012\u00020!\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00050\n¢\u0006\u0002\b\rH\u0096@¢\u0006\u0004\b#\u0010$J\u001f\u0010%\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b%\u0010&R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010(R\"\u0010\t\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0005\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R7\u0010.\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00050\n¢\u0006\u0002\b\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00105\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\"\u0010:\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u000307R\u00020\u0000068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\"\u0010<\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u000307R\u00020\u0000068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00109R\u0018\u0010>\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u00104R\u001c\u0010A\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b?\u0010@Rf\u0010\u000e\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00050\n¢\u0006\u0002\b\r2'\u0010B\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00050\n¢\u0006\u0002\b\r8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u0014\u0010J\u001a\u00020G8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u0010IR\u0014\u0010L\u001a\u00020G8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u0010IR\u0014\u0010P\u001a\u00020M8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bN\u0010OR\u001a\u0010S\u001a\u00020\u001b8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bQ\u0010RR\u001a\u0010V\u001a\u00020T8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bU\u0010R\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006X"}, m122960d2 = {"Lm1/p0;", "Landroidx/compose/ui/Modifier$a;", "Lm1/o0;", "Lm1/e0;", "Ll2/d;", "", "key1", "key2", "", C20312i.a.f69511n, "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "pointerInputHandler", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "M1", "onDetach", "()V", "s1", "E1", "Y0", "Lm1/m;", "pointerEvent", "Lm1/o;", "pass", "Ll2/r;", "bounds", "R0", "(Lm1/m;Lm1/o;J)V", "m0", "R", "Lm1/c;", "block", "F0", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "K1", "(Lm1/m;Lm1/o;)V", "d", "Ljava/lang/Object;", "e", PhoneLaunchActivity.TAG, "[Ljava/lang/Object;", "g", "Lkotlin/jvm/functions/Function2;", "_pointerInputHandler", "Lxv3/b2;", "h", "Lxv3/b2;", "pointerInputJob", "i", "Lm1/m;", "currentEvent", "Lp0/b;", "Lm1/p0$a;", "j", "Lp0/b;", "pointerHandlers", "k", "dispatchingPointerHandlers", "l", "lastPointerEvent", "m", "J", "boundsSize", "value", "L1", "()Lkotlin/jvm/functions/Function2;", "setPointerInputHandler", "(Lkotlin/jvm/functions/Function2;)V", "", "getDensity", "()F", "density", "t1", "fontScale", "Landroidx/compose/ui/platform/c3;", "getViewConfiguration", "()Landroidx/compose/ui/platform/c3;", "viewConfiguration", "b", "()J", "size", "Ld1/m;", "O0", "extendedTouchPadding", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m1.p0 */
/* loaded from: classes.dex */
public final class C45875p0 extends Modifier.AbstractC3066a implements InterfaceC45873o0, InterfaceC45853e0, InterfaceC42755d {

    /* renamed from: d, reason: from kotlin metadata */
    public Object key1;

    /* renamed from: e, reason: from kotlin metadata */
    public Object key2;

    /* renamed from: f, reason: from kotlin metadata */
    public Object[] keys;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public Function2<? super InterfaceC45853e0, ? super Continuation<? super Unit>, ? extends Object> _pointerInputHandler;

    /* renamed from: h, reason: from kotlin metadata */
    public InterfaceC84046b2 pointerInputJob;

    /* renamed from: l, reason: from kotlin metadata */
    public C45868m lastPointerEvent;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public C45868m currentEvent = C45869m0.f184209a;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final C59138b<a<?>> pointerHandlers = new C59138b<>(new a[16], 0);

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final C59138b<a<?>> dispatchingPointerHandlers = new C59138b<>(new a[16], 0);

    /* renamed from: m, reason: from kotlin metadata */
    public long boundsSize = C42769r.INSTANCE.m134850a();

    /* compiled from: SuspendingPointerInputFilter.kt */
    @Metadata(m122959d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t*\u00020\bH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t*\u00020\fH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b*\u00020\fH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\b*\u00020\u0011H\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0014\u001a\u00020\b*\u00020\tH\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u0017*\u00020\u0016H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u0011*\u00020\bH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u0013J\u0017\u0010\u001b\u001a\u00020\u0011*\u00020\fH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u0010J\u0017\u0010\u001c\u001a\u00020\u0016*\u00020\u0017H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\f*\u00020\bH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\u001f\u001a\u00020\f*\u00020\u0011H\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010\u001eJ\u001d\u0010%\u001a\u00020$2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020$2\b\u0010(\u001a\u0004\u0018\u00010'¢\u0006\u0004\b)\u0010*J\u001d\u0010-\u001a\u00020$2\f\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000+H\u0016¢\u0006\u0004\b-\u0010.J\u0018\u0010/\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0096@¢\u0006\u0004\b/\u00100JI\u00108\u001a\u0004\u0018\u00018\u0001\"\u0004\b\u0001\u001012\u0006\u00103\u001a\u0002022'\u00107\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010504¢\u0006\u0002\b6H\u0096@¢\u0006\u0004\b8\u00109JG\u0010:\u001a\u00028\u0001\"\u0004\b\u0001\u001012\u0006\u00103\u001a\u0002022'\u00107\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010504¢\u0006\u0002\b6H\u0096@¢\u0006\u0004\b:\u00109R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u001e\u0010@\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010C\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u001a\u0010I\u001a\u00020D8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u0014\u0010L\u001a\u00020\u00118\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\bJ\u0010KR\u0014\u0010N\u001a\u00020\u00118\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\bM\u0010KR\u0014\u0010Q\u001a\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bO\u0010PR\u001a\u0010U\u001a\u00020R8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bS\u0010TR\u0014\u0010Y\u001a\u00020V8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bW\u0010XR\u001a\u0010[\u001a\u00020\u00168VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bZ\u0010T\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\\"}, m122960d2 = {"Lm1/p0$a;", "R", "Lm1/c;", "Ll2/d;", "Lkotlin/coroutines/Continuation;", "completion", "<init>", "(Lm1/p0;Lkotlin/coroutines/Continuation;)V", "Ll2/h;", "", "S0", "(F)I", "Ll2/v;", "B1", "(J)I", "o", "(J)F", "", "x", "(F)F", "w", "(I)F", "Ld1/m;", "Ll2/k;", "n", "(J)J", "w1", "X0", "A", "B", "(F)J", "q", "Lm1/m;", "event", "Lm1/o;", "pass", "", "o0", "(Lm1/m;Lm1/o;)V", "", "cause", "m0", "(Ljava/lang/Throwable;)V", "Lkotlin/Result;", "result", "resumeWith", "(Ljava/lang/Object;)V", "b0", "(Lm1/o;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "", "timeMillis", "Lkotlin/Function2;", "", "Lkotlin/ExtensionFunctionType;", "block", "J0", "(JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "X", "d", "Lkotlin/coroutines/Continuation;", "Lxv3/n;", PhoneLaunchActivity.TAG, "Lxv3/n;", "pointerAwaiter", "g", "Lm1/o;", "awaitPass", "Lkotlin/coroutines/CoroutineContext;", "h", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "context", "getDensity", "()F", "density", "t1", "fontScale", "b1", "()Lm1/m;", "currentEvent", "Ll2/r;", "b", "()J", "size", "Landroidx/compose/ui/platform/c3;", "getViewConfiguration", "()Landroidx/compose/ui/platform/c3;", "viewConfiguration", "O0", "extendedTouchPadding", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: m1.p0$a */
    public final class a<R> implements InterfaceC45848c, InterfaceC42755d, Continuation<R> {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final Continuation<R> completion;

        /* renamed from: e */
        public final /* synthetic */ C45875p0 f184234e;

        /* renamed from: f, reason: from kotlin metadata */
        public InterfaceC84098n<? super C45868m> pointerAwaiter;

        /* renamed from: g, reason: from kotlin metadata */
        @NotNull
        public EnumC45872o awaitPass = EnumC45872o.Main;

        /* renamed from: h, reason: from kotlin metadata */
        @NotNull
        public final CoroutineContext context = EmptyCoroutineContext.f160155d;

        /* compiled from: SuspendingPointerInputFilter.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine", m123675f = "SuspendingPointerInputFilter.kt", m123676l = {782}, m123677m = "withTimeout")
        /* renamed from: m1.p0$a$a, reason: collision with other inner class name */
        public static final class C89950a<T> extends ContinuationImpl {

            /* renamed from: d */
            public Object f184239d;

            /* renamed from: e */
            public /* synthetic */ Object f184240e;

            /* renamed from: f */
            public final /* synthetic */ a<R> f184241f;

            /* renamed from: g */
            public int f184242g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89950a(a<R> aVar, Continuation<? super C89950a> continuation) {
                super(continuation);
                this.f184241f = aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                this.f184240e = obj;
                this.f184242g |= Integer.MIN_VALUE;
                return this.f184241f.mo144394X(0L, null, this);
            }
        }

        /* compiled from: SuspendingPointerInputFilter.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "R", "Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$job$1", m123675f = "SuspendingPointerInputFilter.kt", m123676l = {774, 775}, m123677m = "invokeSuspend")
        /* renamed from: m1.p0$a$b */
        public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f184243d;

            /* renamed from: e */
            public final /* synthetic */ long f184244e;

            /* renamed from: f */
            public final /* synthetic */ a<R> f184245f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(long j14, a<R> aVar, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f184244e = j14;
                this.f184245f = aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new b(this.f184244e, this.f184245f, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0035, code lost:
            
                if (xv3.C84143y0.m264760b(1, r8) == r0) goto L15;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
                /*
                    r8 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r8.f184243d
                    r2 = 1
                    r4 = 2
                    r5 = 1
                    if (r1 == 0) goto L20
                    if (r1 == r5) goto L1c
                    if (r1 != r4) goto L14
                    kotlin.ResultKt.m122984b(r9)
                    goto L38
                L14:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r9)
                    throw r8
                L1c:
                    kotlin.ResultKt.m122984b(r9)
                    goto L2f
                L20:
                    kotlin.ResultKt.m122984b(r9)
                    long r6 = r8.f184244e
                    long r6 = r6 - r2
                    r8.f184243d = r5
                    java.lang.Object r9 = xv3.C84143y0.m264760b(r6, r8)
                    if (r9 != r0) goto L2f
                    goto L37
                L2f:
                    r8.f184243d = r4
                    java.lang.Object r9 = xv3.C84143y0.m264760b(r2, r8)
                    if (r9 != r0) goto L38
                L37:
                    return r0
                L38:
                    m1.p0$a<R> r9 = r8.f184245f
                    xv3.n r9 = p421m1.C45875p0.a.m144526Z(r9)
                    if (r9 == 0) goto L54
                    kotlin.Result$Companion r0 = kotlin.Result.INSTANCE
                    androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException r0 = new androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException
                    long r1 = r8.f184244e
                    r0.<init>(r1)
                    java.lang.Object r8 = kotlin.ResultKt.m122983a(r0)
                    java.lang.Object r8 = kotlin.Result.m122974b(r8)
                    r9.resumeWith(r8)
                L54:
                    kotlin.Unit r8 = kotlin.Unit.f159932a
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: p421m1.C45875p0.a.b.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: SuspendingPointerInputFilter.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine", m123675f = "SuspendingPointerInputFilter.kt", m123676l = {753}, m123677m = "withTimeoutOrNull")
        /* renamed from: m1.p0$a$c */
        public static final class c<T> extends ContinuationImpl {

            /* renamed from: d */
            public /* synthetic */ Object f184246d;

            /* renamed from: e */
            public final /* synthetic */ a<R> f184247e;

            /* renamed from: f */
            public int f184248f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(a<R> aVar, Continuation<? super c> continuation) {
                super(continuation);
                this.f184247e = aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                this.f184246d = obj;
                this.f184248f |= Integer.MIN_VALUE;
                return this.f184247e.mo144392J0(0L, null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull Continuation<? super R> continuation) {
            this.completion = continuation;
            this.f184234e = C45875p0.this;
        }

        @Override // p396l2.InterfaceC42755d
        /* renamed from: A */
        public long mo6753A(long j14) {
            return this.f184234e.mo6753A(j14);
        }

        @Override // p396l2.InterfaceC42763l
        /* renamed from: B */
        public long mo6754B(float f14) {
            return this.f184234e.mo6754B(f14);
        }

        @Override // p396l2.InterfaceC42755d
        /* renamed from: B1 */
        public int mo6755B1(long j14) {
            return this.f184234e.mo6755B1(j14);
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // p421m1.InterfaceC45848c
        /* renamed from: J0 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public <T> java.lang.Object mo144392J0(long r5, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super p421m1.InterfaceC45848c, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super T> r8) throws java.lang.Throwable {
            /*
                r4 = this;
                boolean r0 = r8 instanceof p421m1.C45875p0.a.c
                if (r0 == 0) goto L13
                r0 = r8
                m1.p0$a$c r0 = (p421m1.C45875p0.a.c) r0
                int r1 = r0.f184248f
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f184248f = r1
                goto L18
            L13:
                m1.p0$a$c r0 = new m1.p0$a$c
                r0.<init>(r4, r8)
            L18:
                java.lang.Object r8 = r0.f184246d
                java.lang.Object r1 = du3.C23268a.m68194g()
                int r2 = r0.f184248f
                r3 = 1
                if (r2 == 0) goto L31
                if (r2 != r3) goto L29
                kotlin.ResultKt.m122984b(r8)     // Catch: androidx.compose.p019ui.input.pointer.PointerEventTimeoutCancellationException -> L3e
                return r8
            L29:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L31:
                kotlin.ResultKt.m122984b(r8)
                r0.f184248f = r3     // Catch: androidx.compose.p019ui.input.pointer.PointerEventTimeoutCancellationException -> L3e
                java.lang.Object r4 = r4.mo144394X(r5, r7, r0)     // Catch: androidx.compose.p019ui.input.pointer.PointerEventTimeoutCancellationException -> L3e
                if (r4 != r1) goto L3d
                return r1
            L3d:
                return r4
            L3e:
                r4 = 0
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: p421m1.C45875p0.a.mo144392J0(long, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // p421m1.InterfaceC45848c
        /* renamed from: O0 */
        public long mo144393O0() {
            return C45875p0.this.m144524O0();
        }

        @Override // p396l2.InterfaceC42755d
        /* renamed from: S0 */
        public int mo6757S0(float f14) {
            return this.f184234e.mo6757S0(f14);
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // p421m1.InterfaceC45848c
        /* renamed from: X */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public <T> java.lang.Object mo144394X(long r12, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super p421m1.InterfaceC45848c, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r14, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super T> r15) throws java.lang.Throwable {
            /*
                r11 = this;
                boolean r0 = r15 instanceof p421m1.C45875p0.a.C89950a
                if (r0 == 0) goto L13
                r0 = r15
                m1.p0$a$a r0 = (p421m1.C45875p0.a.C89950a) r0
                int r1 = r0.f184242g
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f184242g = r1
                goto L18
            L13:
                m1.p0$a$a r0 = new m1.p0$a$a
                r0.<init>(r11, r15)
            L18:
                java.lang.Object r15 = r0.f184240e
                java.lang.Object r1 = du3.C23268a.m68194g()
                int r2 = r0.f184242g
                r3 = 1
                if (r2 == 0) goto L38
                if (r2 != r3) goto L30
                java.lang.Object r11 = r0.f184239d
                xv3.b2 r11 = (xv3.InterfaceC84046b2) r11
                kotlin.ResultKt.m122984b(r15)     // Catch: java.lang.Throwable -> L2d
                goto L77
            L2d:
                r0 = move-exception
                r12 = r0
                goto L82
            L30:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L38:
                kotlin.ResultKt.m122984b(r15)
                r4 = 0
                int r15 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
                if (r15 > 0) goto L57
                xv3.n<? super m1.m> r15 = r11.pointerAwaiter
                if (r15 == 0) goto L57
                kotlin.Result$Companion r2 = kotlin.Result.INSTANCE
                androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException r2 = new androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException
                r2.<init>(r12)
                java.lang.Object r2 = kotlin.ResultKt.m122983a(r2)
                java.lang.Object r2 = kotlin.Result.m122974b(r2)
                r15.resumeWith(r2)
            L57:
                m1.p0 r15 = p421m1.C45875p0.this
                xv3.o0 r4 = r15.getCoroutineScope()
                m1.p0$a$b r7 = new m1.p0$a$b
                r15 = 0
                r7.<init>(r12, r11, r15)
                r8 = 3
                r9 = 0
                r5 = 0
                r6 = 0
                xv3.b2 r12 = xv3.C84078i.m264603d(r4, r5, r6, r7, r8, r9)
                r0.f184239d = r12     // Catch: java.lang.Throwable -> L7d
                r0.f184242g = r3     // Catch: java.lang.Throwable -> L7d
                java.lang.Object r15 = r14.invoke(r11, r0)     // Catch: java.lang.Throwable -> L7d
                if (r15 != r1) goto L76
                return r1
            L76:
                r11 = r12
            L77:
                androidx.compose.ui.input.pointer.CancelTimeoutCancellationException r12 = androidx.compose.p019ui.input.pointer.CancelTimeoutCancellationException.f18689d
                r11.mo264434d(r12)
                return r15
            L7d:
                r0 = move-exception
                r11 = r0
                r10 = r12
                r12 = r11
                r11 = r10
            L82:
                androidx.compose.ui.input.pointer.CancelTimeoutCancellationException r13 = androidx.compose.p019ui.input.pointer.CancelTimeoutCancellationException.f18689d
                r11.mo264434d(r13)
                throw r12
            */
            throw new UnsupportedOperationException("Method not decompiled: p421m1.C45875p0.a.mo144394X(long, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // p396l2.InterfaceC42755d
        /* renamed from: X0 */
        public float mo6758X0(long j14) {
            return this.f184234e.mo6758X0(j14);
        }

        @Override // p421m1.InterfaceC45848c
        /* renamed from: b */
        public long mo144395b() {
            return C45875p0.this.boundsSize;
        }

        @Override // p421m1.InterfaceC45848c
        /* renamed from: b0 */
        public Object mo144396b0(@NotNull EnumC45872o enumC45872o, @NotNull Continuation<? super C45868m> continuation) {
            C84106p c84106p = new C84106p(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation), 1);
            c84106p.m264689B();
            this.awaitPass = enumC45872o;
            this.pointerAwaiter = c84106p;
            Object objM264711u = c84106p.m264711u();
            if (objM264711u == C23268a.m68194g()) {
                DebugProbesKt.c(continuation);
            }
            return objM264711u;
        }

        @Override // p421m1.InterfaceC45848c
        @NotNull
        /* renamed from: b1 */
        public C45868m mo144397b1() {
            return C45875p0.this.currentEvent;
        }

        @Override // kotlin.coroutines.Continuation
        @NotNull
        public CoroutineContext getContext() {
            return this.context;
        }

        @Override // p396l2.InterfaceC42755d
        public float getDensity() {
            return this.f184234e.getDensity();
        }

        @Override // p421m1.InterfaceC45848c
        @NotNull
        public InterfaceC3450c3 getViewConfiguration() {
            return C45875p0.this.getViewConfiguration();
        }

        /* renamed from: m0 */
        public final void m144529m0(Throwable cause) {
            InterfaceC84098n<? super C45868m> interfaceC84098n = this.pointerAwaiter;
            if (interfaceC84098n != null) {
                interfaceC84098n.mo106804G(cause);
            }
            this.pointerAwaiter = null;
        }

        @Override // p396l2.InterfaceC42755d
        /* renamed from: n */
        public long mo6760n(long j14) {
            return this.f184234e.mo6760n(j14);
        }

        @Override // p396l2.InterfaceC42763l
        /* renamed from: o */
        public float mo6761o(long j14) {
            return this.f184234e.mo6761o(j14);
        }

        /* renamed from: o0 */
        public final void m144530o0(@NotNull C45868m event, @NotNull EnumC45872o pass) {
            InterfaceC84098n<? super C45868m> interfaceC84098n;
            if (pass != this.awaitPass || (interfaceC84098n = this.pointerAwaiter) == null) {
                return;
            }
            this.pointerAwaiter = null;
            interfaceC84098n.resumeWith(Result.m122974b(event));
        }

        @Override // p396l2.InterfaceC42755d
        /* renamed from: q */
        public long mo6762q(float f14) {
            return this.f184234e.mo6762q(f14);
        }

        @Override // kotlin.coroutines.Continuation
        public void resumeWith(@NotNull Object result) {
            C59138b c59138b = C45875p0.this.pointerHandlers;
            C45875p0 c45875p0 = C45875p0.this;
            synchronized (c59138b) {
                c45875p0.pointerHandlers.m185085w(this);
                Unit unit = Unit.f159932a;
            }
            this.completion.resumeWith(result);
        }

        @Override // p396l2.InterfaceC42763l
        /* renamed from: t1 */
        public float getFontScale() {
            return this.f184234e.getFontScale();
        }

        @Override // p396l2.InterfaceC42755d
        /* renamed from: w */
        public float mo6764w(int i14) {
            return this.f184234e.mo6764w(i14);
        }

        @Override // p396l2.InterfaceC42755d
        /* renamed from: w1 */
        public float mo6765w1(float f14) {
            return this.f184234e.mo6765w1(f14);
        }

        @Override // p396l2.InterfaceC42755d
        /* renamed from: x */
        public float mo6766x(float f14) {
            return this.f184234e.mo6766x(f14);
        }
    }

    /* compiled from: SuspendingPointerInputFilter.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: m1.p0$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f184249a;

        static {
            int[] iArr = new int[EnumC45872o.values().length];
            try {
                iArr[EnumC45872o.Initial.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC45872o.Final.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC45872o.Main.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f184249a = iArr;
        }
    }

    /* compiled from: SuspendingPointerInputFilter.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0002\b\u0005"}, m122960d2 = {"<anonymous>", "", "R", "it", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: m1.p0$c */
    public static final class c extends Lambda implements Function1<Throwable, Unit> {

        /* renamed from: d */
        public final /* synthetic */ a<R> f184250d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(a<R> aVar) {
            super(1);
            this.f184250d = aVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4) {
            invoke2(th4);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th4) {
            this.f184250d.m144529m0(th4);
        }
    }

    /* compiled from: SuspendingPointerInputFilter.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$onPointerEvent$1", m123675f = "SuspendingPointerInputFilter.kt", m123676l = {616}, m123677m = "invokeSuspend")
    /* renamed from: m1.p0$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f184251d;

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C45875p0.this.new d(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f184251d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> function2M144522L1 = C45875p0.this.m144522L1();
                C45875p0 c45875p0 = C45875p0.this;
                this.f184251d = 1;
                if (function2M144522L1.invoke(c45875p0, this) == objM68194g) {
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
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C45875p0(Object obj, Object obj2, Object[] objArr, @NotNull Function2<? super InterfaceC45853e0, ? super Continuation<? super Unit>, ? extends Object> function2) {
        this.key1 = obj;
        this.key2 = obj2;
        this.keys = objArr;
        this._pointerInputHandler = function2;
    }

    @Override // p501p1.InterfaceC59256c1
    /* renamed from: E1 */
    public void mo144520E1() {
        mo144500Y0();
    }

    @Override // p421m1.InterfaceC45853e0
    /* renamed from: F0 */
    public <R> Object mo6756F0(@NotNull Function2<? super InterfaceC45848c, ? super Continuation<? super R>, ? extends Object> function2, @NotNull Continuation<? super R> continuation) {
        C84106p c84106p = new C84106p(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation), 1);
        c84106p.m264689B();
        a aVar = new a(c84106p);
        synchronized (this.pointerHandlers) {
            this.pointerHandlers.m185067c(aVar);
            Continuation<Unit> continuationM123653a = ContinuationKt.m123653a(function2, aVar, aVar);
            Result.Companion companion = Result.INSTANCE;
            continuationM123653a.resumeWith(Result.m122974b(Unit.f159932a));
        }
        c84106p.mo106807O(new c(aVar));
        Object objM264711u = c84106p.m264711u();
        if (objM264711u == C23268a.m68194g()) {
            DebugProbesKt.c(continuation);
        }
        return objM264711u;
    }

    /* renamed from: K1 */
    public final void m144521K1(C45868m pointerEvent, EnumC45872o pass) {
        C59138b<a<?>> c59138b;
        int size;
        synchronized (this.pointerHandlers) {
            C59138b<a<?>> c59138b2 = this.dispatchingPointerHandlers;
            c59138b2.m185070h(c59138b2.getSize(), this.pointerHandlers);
        }
        try {
            int i14 = b.f184249a[pass.ordinal()];
            if (i14 == 1 || i14 == 2) {
                C59138b<a<?>> c59138b3 = this.dispatchingPointerHandlers;
                int size2 = c59138b3.getSize();
                if (size2 > 0) {
                    a<?>[] aVarArrM185078p = c59138b3.m185078p();
                    int i15 = 0;
                    do {
                        aVarArrM185078p[i15].m144530o0(pointerEvent, pass);
                        i15++;
                    } while (i15 < size2);
                }
            } else if (i14 == 3 && (size = (c59138b = this.dispatchingPointerHandlers).getSize()) > 0) {
                int i16 = size - 1;
                a<?>[] aVarArrM185078p2 = c59138b.m185078p();
                do {
                    aVarArrM185078p2[i16].m144530o0(pointerEvent, pass);
                    i16--;
                } while (i16 >= 0);
            }
        } finally {
            this.dispatchingPointerHandlers.m185073k();
        }
    }

    @NotNull
    /* renamed from: L1 */
    public Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> m144522L1() {
        return this._pointerInputHandler;
    }

    /* renamed from: M1 */
    public final void m144523M1(Object key1, Object key2, Object[] keys, @NotNull Function2<? super InterfaceC45853e0, ? super Continuation<? super Unit>, ? extends Object> pointerInputHandler) {
        boolean z14 = !Intrinsics.m123810e(this.key1, key1);
        this.key1 = key1;
        if (!Intrinsics.m123810e(this.key2, key2)) {
            z14 = true;
        }
        this.key2 = key2;
        Object[] objArr = this.keys;
        if (objArr != null && keys == null) {
            z14 = true;
        }
        if (objArr == null && keys != null) {
            z14 = true;
        }
        boolean z15 = (objArr == null || keys == null || Arrays.equals(keys, objArr)) ? z14 : true;
        this.keys = keys;
        if (z15) {
            mo144500Y0();
        }
        this._pointerInputHandler = pointerInputHandler;
    }

    /* renamed from: O0 */
    public long m144524O0() {
        long jMo6753A = mo6753A(getViewConfiguration().mo14334g());
        long boundsSize = getBoundsSize();
        return C21068n.m61976a(Math.max(0.0f, C21067m.m61968i(jMo6753A) - C42769r.m134846g(boundsSize)) / 2.0f, Math.max(0.0f, C21067m.m61966g(jMo6753A) - C42769r.m134845f(boundsSize)) / 2.0f);
    }

    @Override // p501p1.InterfaceC59256c1
    /* renamed from: R0 */
    public void mo6698R0(@NotNull C45868m pointerEvent, @NotNull EnumC45872o pass, long bounds) {
        this.boundsSize = bounds;
        if (pass == EnumC45872o.Initial) {
            this.currentEvent = pointerEvent;
        }
        if (this.pointerInputJob == null) {
            this.pointerInputJob = C84086k.m264625d(getCoroutineScope(), null, EnumC84111q0.f346806g, new d(null), 1, null);
        }
        m144521K1(pointerEvent, pass);
        List<PointerInputChange> listM144477c = pointerEvent.m144477c();
        int size = listM144477c.size();
        boolean z14 = false;
        int i14 = 0;
        while (true) {
            if (i14 >= size) {
                z14 = true;
                break;
            } else if (!C45870n.m144490d(listM144477c.get(i14))) {
                break;
            } else {
                i14++;
            }
        }
        if (z14) {
            pointerEvent = null;
        }
        this.lastPointerEvent = pointerEvent;
    }

    @Override // p421m1.InterfaceC45873o0
    /* renamed from: Y0 */
    public void mo144500Y0() {
        InterfaceC84046b2 interfaceC84046b2 = this.pointerInputJob;
        if (interfaceC84046b2 != null) {
            interfaceC84046b2.mo264434d(new PointerInputResetException());
            this.pointerInputJob = null;
        }
    }

    @Override // p421m1.InterfaceC45853e0
    /* renamed from: b, reason: from getter */
    public long getBoundsSize() {
        return this.boundsSize;
    }

    @Override // p396l2.InterfaceC42755d
    public float getDensity() {
        return C59269h.m185271m(this).getDensity().getDensity();
    }

    @Override // p421m1.InterfaceC45853e0
    @NotNull
    public InterfaceC3450c3 getViewConfiguration() {
        return C59269h.m185271m(this).getViewConfiguration();
    }

    @Override // p501p1.InterfaceC59256c1
    /* renamed from: m0 */
    public void mo6710m0() {
        C45868m c45868m = this.lastPointerEvent;
        if (c45868m == null) {
            return;
        }
        List<PointerInputChange> listM144477c = c45868m.m144477c();
        int size = listM144477c.size();
        for (int i14 = 0; i14 < size; i14++) {
            if (listM144477c.get(i14).getPressed()) {
                List<PointerInputChange> listM144477c2 = c45868m.m144477c();
                ArrayList arrayList = new ArrayList(listM144477c2.size());
                int size2 = listM144477c2.size();
                for (int i15 = 0; i15 < size2; i15++) {
                    PointerInputChange pointerInputChange = listM144477c2.get(i15);
                    arrayList.add(new PointerInputChange(pointerInputChange.getId(), pointerInputChange.getUptimeMillis(), pointerInputChange.getPosition(), false, pointerInputChange.getPressure(), pointerInputChange.getUptimeMillis(), pointerInputChange.getPosition(), pointerInputChange.getPressed(), pointerInputChange.getPressed(), 0, 0L, 1536, (DefaultConstructorMarker) null));
                }
                C45868m c45868m2 = new C45868m(arrayList);
                this.currentEvent = c45868m2;
                m144521K1(c45868m2, EnumC45872o.Initial);
                m144521K1(c45868m2, EnumC45872o.Main);
                m144521K1(c45868m2, EnumC45872o.Final);
                this.lastPointerEvent = null;
                return;
            }
        }
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onDetach() {
        mo144500Y0();
        super.onDetach();
    }

    @Override // p501p1.InterfaceC59256c1
    /* renamed from: s1 */
    public void mo144525s1() {
        mo144500Y0();
    }

    @Override // p396l2.InterfaceC42763l
    /* renamed from: t1 */
    public float getFontScale() {
        return C59269h.m185271m(this).getDensity().getFontScale();
    }
}
