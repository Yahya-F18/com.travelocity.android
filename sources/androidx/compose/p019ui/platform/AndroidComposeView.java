package androidx.compose.p019ui.platform;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ScrollCaptureTarget;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import androidx.compose.p019ui.C3273j;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3111e;
import androidx.compose.p019ui.focus.C3123k;
import androidx.compose.p019ui.focus.C3126l0;
import androidx.compose.p019ui.focus.C3135q;
import androidx.compose.p019ui.focus.FocusOwnerImpl;
import androidx.compose.p019ui.focus.FocusTargetNode;
import androidx.compose.p019ui.focus.InterfaceC3133p;
import androidx.compose.p019ui.graphics.C3166e0;
import androidx.compose.p019ui.graphics.C3171f1;
import androidx.compose.p019ui.graphics.C3173g;
import androidx.compose.p019ui.graphics.C3217r1;
import androidx.compose.p019ui.graphics.InterfaceC3162d0;
import androidx.compose.p019ui.graphics.InterfaceC3241x0;
import androidx.compose.p019ui.input.key.C3252b;
import androidx.compose.p019ui.input.key.C3253c;
import androidx.compose.p019ui.input.key.C3254d;
import androidx.compose.p019ui.input.key.C3255e;
import androidx.compose.p019ui.input.key.C3256f;
import androidx.compose.p019ui.input.rotary.C3269a;
import androidx.compose.p019ui.input.rotary.RotaryScrollEvent;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3301d1;
import androidx.compose.p019ui.layout.RootMeasurePolicy;
import androidx.compose.p019ui.modifier.C3360e;
import androidx.compose.p019ui.node.C3384j;
import androidx.compose.p019ui.node.InterfaceC3387m;
import androidx.compose.p019ui.node.LayoutNode;
import androidx.compose.p019ui.platform.AndroidComposeView;
import androidx.compose.p019ui.platform.ViewLayer;
import androidx.compose.p019ui.semantics.EmptySemanticsElement;
import androidx.compose.p019ui.viewinterop.AndroidViewHolder;
import androidx.view.AbstractC4126q;
import androidx.view.C90393j1;
import androidx.view.C90395a;
import androidx.view.InterfaceC4096h;
import androidx.view.InterfaceC4149x;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.Navigation;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import kotlin.AbstractC7402n;
import kotlin.C53493s2;
import kotlin.C53513x2;
import kotlin.C7410r;
import kotlin.Deprecated;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC7400m;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import p003a1.C0092a;
import p003a1.C0094c;
import p003a1.C0098g;
import p003a1.C0100i;
import p003a1.InterfaceC0095d;
import p032b1.ViewOnAttachStateChangeListenerC5839b;
import p050c1.C7328a;
import p050c1.C7335h;
import p050c1.InterfaceC7330c;
import p165d1.C21061g;
import p165d1.C21062h;
import p165d1.C21063i;
import p165d1.C21067m;
import p166d2.C21176s0;
import p166d2.C21180u0;
import p226f1.InterfaceC26244f;
import p257g1.C28691c;
import p367k1.C38597c;
import p367k1.InterfaceC38595a;
import p395l1.C42628a;
import p395l1.C42630c;
import p395l1.InterfaceC42629b;
import p396l2.C42752a;
import p396l2.C42753b;
import p396l2.C42757f;
import p396l2.C42765n;
import p396l2.C42766o;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p421m1.C45847b0;
import p421m1.C45849c0;
import p421m1.C45858h;
import p421m1.C45859h0;
import p421m1.C45865k0;
import p421m1.C45885z;
import p421m1.InterfaceC45863j0;
import p421m1.InterfaceC45873o0;
import p421m1.InterfaceC45878s;
import p421m1.InterfaceC45880u;
import p421m1.PointerInputEventData;
import p423m3.C46013a;
import p423m3.C46023c1;
import p423m3.C46039g1;
import p461o1.C56809a;
import p500p0.C59138b;
import p501p1.AbstractC59275j;
import p501p1.C59255c0;
import p501p1.C59269h;
import p501p1.C59282l0;
import p501p1.C59293p0;
import p501p1.C59311y0;
import p501p1.InterfaceC59256c1;
import p501p1.InterfaceC59265f1;
import p501p1.InterfaceC59266g;
import p501p1.InterfaceC59307w0;
import p592s1.C67013b;
import p628u1.C74640k;
import p659v1.C77021f;
import p659v1.C77031p;
import p695w7.InterfaceC78944e;
import p760y0.AbstractC84454k;
import xv3.InterfaceC84103o0;

/* compiled from: AndroidComposeView.android.kt */
@Metadata(m122959d1 = {"\u0000Ì\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0002³\u0004\b\u0000\u0018\u0000 í\u00042\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0002:;B\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J&\u0010\u001a\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0011H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ;\u0010'\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0017\u0010&\u001a\u0013\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u001c0#¢\u0006\u0002\b%H\u0002ø\u0001\u0000¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020\u0001H\u0002¢\u0006\u0004\b*\u0010+J'\u00101\u001a\u00020\u001c2\u0006\u0010,\u001a\u00020\u00142\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102J\u001b\u00105\u001a\u00020\u001c2\n\b\u0002\u00104\u001a\u0004\u0018\u000103H\u0002¢\u0006\u0004\b5\u00106J\u0013\u00107\u001a\u00020\u000e*\u000203H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u001cH\u0002¢\u0006\u0004\b9\u0010\u001eJ%\u0010=\u001a\u00020<2\u0006\u0010:\u001a\u00020\u00142\u0006\u0010;\u001a\u00020\u0014H\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b=\u0010>J\u001d\u0010@\u001a\u00020<2\u0006\u0010?\u001a\u00020\u0014H\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u001cH\u0002¢\u0006\u0004\bB\u0010\u001eJ\u0017\u0010D\u001a\u00020\u001c2\u0006\u0010C\u001a\u000203H\u0002¢\u0006\u0004\bD\u00106J\u0017\u0010E\u001a\u00020\u001c2\u0006\u0010C\u001a\u000203H\u0002¢\u0006\u0004\bE\u00106J\u0017\u0010H\u001a\u00020\u000e2\u0006\u0010G\u001a\u00020FH\u0002¢\u0006\u0004\bH\u0010IJ\u001d\u0010L\u001a\u00020K2\u0006\u0010J\u001a\u00020FH\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bL\u0010MJ\u001f\u0010O\u001a\u00020\u000e2\u0006\u0010G\u001a\u00020F2\u0006\u0010N\u001a\u00020FH\u0002¢\u0006\u0004\bO\u0010PJ\u0017\u0010Q\u001a\u00020\u000e2\u0006\u0010G\u001a\u00020FH\u0002¢\u0006\u0004\bQ\u0010IJ\u001d\u0010R\u001a\u00020K2\u0006\u0010J\u001a\u00020FH\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bR\u0010MJ1\u0010W\u001a\u00020\u001c2\u0006\u0010J\u001a\u00020F2\u0006\u0010S\u001a\u00020\u00142\u0006\u0010U\u001a\u00020T2\b\b\u0002\u0010V\u001a\u00020\u000eH\u0002¢\u0006\u0004\bW\u0010XJ\u0017\u0010Y\u001a\u00020\u000e2\u0006\u0010J\u001a\u00020FH\u0002¢\u0006\u0004\bY\u0010IJ\u000f\u0010Z\u001a\u00020\u001cH\u0002¢\u0006\u0004\bZ\u0010\u001eJ\u0017\u0010[\u001a\u00020\u001c2\u0006\u0010J\u001a\u00020FH\u0002¢\u0006\u0004\b[\u0010\\J\u000f\u0010]\u001a\u00020\u001cH\u0002¢\u0006\u0004\b]\u0010\u001eJ\u000f\u0010^\u001a\u00020\u000eH\u0002¢\u0006\u0004\b^\u0010_J\u0017\u0010`\u001a\u00020\u000e2\u0006\u0010G\u001a\u00020FH\u0002¢\u0006\u0004\b`\u0010IJ\u0017\u0010a\u001a\u00020\u000e2\u0006\u0010G\u001a\u00020FH\u0002¢\u0006\u0004\ba\u0010IJ9\u0010h\u001a\u00020e2'\u0010g\u001a#\b\u0001\u0012\u0004\u0012\u00020c\u0012\n\u0012\b\u0012\u0004\u0012\u00020e0d\u0012\u0006\u0012\u0004\u0018\u00010f0b¢\u0006\u0002\b%H\u0096@¢\u0006\u0004\bh\u0010iJ\u0017\u0010l\u001a\u00020\u001c2\u0006\u0010k\u001a\u00020jH\u0016¢\u0006\u0004\bl\u0010mJ\u0017\u0010p\u001a\u00020\u001c2\u0006\u0010o\u001a\u00020nH\u0016¢\u0006\u0004\bp\u0010qJ-\u0010x\u001a\u00020\u001c2\u0006\u0010r\u001a\u00020j2\u0006\u0010t\u001a\u00020s2\f\u0010w\u001a\b\u0012\u0004\u0012\u00020v0uH\u0016¢\u0006\u0004\bx\u0010yJ\u0017\u0010|\u001a\u00020\u001c2\u0006\u0010{\u001a\u00020zH\u0016¢\u0006\u0004\b|\u0010}J$\u0010\u007f\u001a\u0004\u0018\u00010\u00162\b\u0010~\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0005\b\u007f\u0010\u0080\u0001J$\u0010\u0081\u0001\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010jH\u0016¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J-\u0010\u0084\u0001\u001a\u00020\u001c2\u0007\u0010\u0083\u0001\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010jH\u0014¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u001b\u0010\u0087\u0001\u001a\u00020\u001c2\u0007\u0010\u0086\u0001\u001a\u00020\u000eH\u0016¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u001b\u0010\u008a\u0001\u001a\u00020\u000e2\u0007\u0010G\u001a\u00030\u0089\u0001H\u0016¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u001b\u0010\u008c\u0001\u001a\u00020\u000e2\u0007\u0010G\u001a\u00030\u0089\u0001H\u0016¢\u0006\u0006\b\u008c\u0001\u0010\u008b\u0001J\u001b\u0010\u008e\u0001\u001a\u00020\u001c2\u0007\u0010\u008d\u0001\u001a\u00020TH\u0016¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u0019\u0010\u0090\u0001\u001a\u00020\u001c2\u0006\u0010C\u001a\u000203H\u0016¢\u0006\u0005\b\u0090\u0001\u00106J\u0019\u0010\u0091\u0001\u001a\u00020\u001c2\u0006\u0010C\u001a\u000203H\u0016¢\u0006\u0005\b\u0091\u0001\u00106J\u000f\u0010\u0092\u0001\u001a\u00020\u001c¢\u0006\u0005\b\u0092\u0001\u0010\u001eJ\u0011\u0010\u0093\u0001\u001a\u00020\u001cH\u0016¢\u0006\u0005\b\u0093\u0001\u0010\u001eJ\"\u0010\u0096\u0001\u001a\u00020\u001c2\u000e\u0010\u0095\u0001\u001a\t\u0012\u0004\u0012\u00020\u001c0\u0094\u0001H\u0016¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J\u001d\u0010\u0099\u0001\u001a\u00020\u001c2\t\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J&\u0010\u0099\u0001\u001a\u00020\u001c2\t\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u00162\u0007\u0010\u009b\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0006\b\u0099\u0001\u0010\u009c\u0001J/\u0010\u0099\u0001\u001a\u00020\u001c2\t\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u00162\u0007\u0010\u009d\u0001\u001a\u00020\u00142\u0007\u0010\u009e\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0006\b\u0099\u0001\u0010\u009f\u0001J)\u0010\u0099\u0001\u001a\u00020\u001c2\t\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u00162\n\u0010¡\u0001\u001a\u0005\u0018\u00010 \u0001H\u0016¢\u0006\u0006\b\u0099\u0001\u0010¢\u0001J2\u0010\u0099\u0001\u001a\u00020\u001c2\t\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u00162\u0007\u0010\u009b\u0001\u001a\u00020\u00142\n\u0010¡\u0001\u001a\u0005\u0018\u00010 \u0001H\u0016¢\u0006\u0006\b\u0099\u0001\u0010£\u0001J#\u0010§\u0001\u001a\u00020\u001c2\b\u0010¥\u0001\u001a\u00030¤\u00012\u0007\u0010¦\u0001\u001a\u000203¢\u0006\u0006\b§\u0001\u0010¨\u0001J\u001a\u0010©\u0001\u001a\u00020\u001c2\b\u0010¥\u0001\u001a\u00030¤\u0001¢\u0006\u0006\b©\u0001\u0010ª\u0001J$\u0010\u00ad\u0001\u001a\u00020\u001c2\b\u0010¥\u0001\u001a\u00030¤\u00012\b\u0010¬\u0001\u001a\u00030«\u0001¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J\u0019\u0010:\u001a\u00020\u001c2\u0007\u0010¯\u0001\u001a\u00020\u000eH\u0016¢\u0006\u0005\b:\u0010\u0088\u0001J(\u0010²\u0001\u001a\u00020\u001c2\u0007\u0010¦\u0001\u001a\u0002032\b\u0010±\u0001\u001a\u00030°\u0001H\u0016ø\u0001\u0000¢\u0006\u0006\b²\u0001\u0010³\u0001J$\u0010µ\u0001\u001a\u00020\u001c2\u0007\u0010¦\u0001\u001a\u0002032\u0007\u0010´\u0001\u001a\u00020\u000eH\u0016¢\u0006\u0006\bµ\u0001\u0010¶\u0001J6\u0010¹\u0001\u001a\u00020\u001c2\u0007\u0010¦\u0001\u001a\u0002032\u0007\u0010´\u0001\u001a\u00020\u000e2\u0007\u0010·\u0001\u001a\u00020\u000e2\u0007\u0010¸\u0001\u001a\u00020\u000eH\u0016¢\u0006\u0006\b¹\u0001\u0010º\u0001J-\u0010»\u0001\u001a\u00020\u001c2\u0007\u0010¦\u0001\u001a\u0002032\u0007\u0010´\u0001\u001a\u00020\u000e2\u0007\u0010·\u0001\u001a\u00020\u000eH\u0016¢\u0006\u0006\b»\u0001\u0010¼\u0001J\u001a\u0010½\u0001\u001a\u00020\u001c2\u0007\u0010¦\u0001\u001a\u000203H\u0016¢\u0006\u0005\b½\u0001\u00106J$\u0010À\u0001\u001a\u00020\u001c2\u0007\u0010¾\u0001\u001a\u00020\u00142\u0007\u0010¿\u0001\u001a\u00020\u0014H\u0014¢\u0006\u0006\bÀ\u0001\u0010Á\u0001J>\u0010Å\u0001\u001a\u00020\u001c2\u0007\u0010Â\u0001\u001a\u00020\u000e2\u0007\u0010\u0093\u0001\u001a\u00020\u00142\u0007\u0010Ã\u0001\u001a\u00020\u00142\u0007\u0010Ä\u0001\u001a\u00020\u00142\u0006\u0010;\u001a\u00020\u0014H\u0014¢\u0006\u0006\bÅ\u0001\u0010Æ\u0001J\u001c\u0010Ç\u0001\u001a\u00020\u001c2\b\u0010¬\u0001\u001a\u00030«\u0001H\u0014¢\u0006\u0006\bÇ\u0001\u0010È\u0001Jr\u0010Ò\u0001\u001a\u00030Ñ\u00012A\u0010Î\u0001\u001a<\u0012\u0017\u0012\u00150É\u0001¢\u0006\u000f\bÊ\u0001\u0012\n\bË\u0001\u0012\u0005\b\b(¬\u0001\u0012\u0019\u0012\u0017\u0018\u00010Ì\u0001¢\u0006\u000f\bÊ\u0001\u0012\n\bË\u0001\u0012\u0005\b\b(Í\u0001\u0012\u0004\u0012\u00020\u001c0b2\u000e\u0010Ï\u0001\u001a\t\u0012\u0004\u0012\u00020\u001c0\u0094\u00012\n\u0010Ð\u0001\u001a\u0005\u0018\u00010Ì\u0001H\u0016¢\u0006\u0006\bÒ\u0001\u0010Ó\u0001J\u001c\u0010Õ\u0001\u001a\u00020\u000e2\b\u0010Ô\u0001\u001a\u00030Ñ\u0001H\u0000¢\u0006\u0006\bÕ\u0001\u0010Ö\u0001J\u0011\u0010×\u0001\u001a\u00020\u001cH\u0016¢\u0006\u0005\b×\u0001\u0010\u001eJ\u001a\u0010Ø\u0001\u001a\u00020\u001c2\u0007\u0010¦\u0001\u001a\u000203H\u0016¢\u0006\u0005\bØ\u0001\u00106J \u0010Ú\u0001\u001a\u00020\u001c2\f\u0010¥\u0001\u001a\u00070\u0016j\u0003`Ù\u0001H\u0016¢\u0006\u0006\bÚ\u0001\u0010\u009a\u0001J\u001c\u0010Ü\u0001\u001a\u00020\u001c2\b\u0010\u0095\u0001\u001a\u00030Û\u0001H\u0016¢\u0006\u0006\bÜ\u0001\u0010Ý\u0001J!\u0010à\u0001\u001a\u0004\u0018\u00010\f2\b\u0010ß\u0001\u001a\u00030Þ\u0001H\u0016ø\u0001\u0000¢\u0006\u0006\bà\u0001\u0010á\u0001J\u001c\u0010â\u0001\u001a\u00020\u001c2\b\u0010¬\u0001\u001a\u00030«\u0001H\u0014¢\u0006\u0006\bâ\u0001\u0010È\u0001J%\u0010ä\u0001\u001a\u00020\u001c2\b\u0010Ô\u0001\u001a\u00030Ñ\u00012\u0007\u0010ã\u0001\u001a\u00020\u000eH\u0000¢\u0006\u0006\bä\u0001\u0010å\u0001J&\u0010è\u0001\u001a\u00020\u001c2\u0014\u0010ç\u0001\u001a\u000f\u0012\u0005\u0012\u00030æ\u0001\u0012\u0004\u0012\u00020\u001c0#¢\u0006\u0006\bè\u0001\u0010é\u0001J\u0013\u0010ê\u0001\u001a\u00020\u001cH\u0086@¢\u0006\u0006\bê\u0001\u0010ë\u0001J\u0013\u0010ì\u0001\u001a\u00020\u001cH\u0086@¢\u0006\u0006\bì\u0001\u0010ë\u0001J\u0011\u0010í\u0001\u001a\u00020\u001cH\u0016¢\u0006\u0005\bí\u0001\u0010\u001eJ\u0011\u0010î\u0001\u001a\u00020\u001cH\u0014¢\u0006\u0005\bî\u0001\u0010\u001eJ\u0011\u0010ï\u0001\u001a\u00020\u001cH\u0014¢\u0006\u0005\bï\u0001\u0010\u001eJ%\u0010ñ\u0001\u001a\u00020\u001c2\b\u0010o\u001a\u0004\u0018\u00010n2\u0007\u0010ð\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0006\bñ\u0001\u0010ò\u0001J#\u0010ö\u0001\u001a\u00020\u001c2\u000f\u0010õ\u0001\u001a\n\u0012\u0005\u0012\u00030ô\u00010ó\u0001H\u0016¢\u0006\u0006\bö\u0001\u0010÷\u0001J8\u0010þ\u0001\u001a\u00020\u001c2\b\u0010ù\u0001\u001a\u00030ø\u00012\b\u0010û\u0001\u001a\u00030ú\u00012\u0010\u0010ý\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010ü\u00010uH\u0017¢\u0006\u0006\bþ\u0001\u0010ÿ\u0001J%\u0010\u0083\u0002\u001a\u00020\u001c2\u0011\u0010\u0082\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0081\u00020\u0080\u0002H\u0017¢\u0006\u0006\b\u0083\u0002\u0010\u0084\u0002J\u0019\u0010\u0085\u0002\u001a\u00020\u000e2\u0006\u0010J\u001a\u00020FH\u0016¢\u0006\u0005\b\u0085\u0002\u0010IJ\u0019\u0010\u0086\u0002\u001a\u00020\u000e2\u0006\u0010J\u001a\u00020FH\u0016¢\u0006\u0005\b\u0086\u0002\u0010IJ\u0019\u0010\u0087\u0002\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0005\b\u0087\u0002\u0010\u0010J\u0019\u0010\u0088\u0002\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0005\b\u0088\u0002\u0010\u0010J \u0010\u008b\u0002\u001a\u00030\u0089\u00022\b\u0010\u008a\u0002\u001a\u00030\u0089\u0002H\u0016ø\u0001\u0000¢\u0006\u0006\b\u008b\u0002\u0010\u008c\u0002J\u001f\u0010\u008f\u0002\u001a\u00020\u001c2\b\u0010\u008e\u0002\u001a\u00030\u008d\u0002H\u0016ø\u0001\u0000¢\u0006\u0006\b\u008f\u0002\u0010\u0090\u0002J \u0010Ä\u0001\u001a\u00030\u0089\u00022\b\u0010\u0091\u0002\u001a\u00030\u0089\u0002H\u0016ø\u0001\u0000¢\u0006\u0006\bÄ\u0001\u0010\u008c\u0002J\u0011\u0010\u0092\u0002\u001a\u00020\u000eH\u0016¢\u0006\u0005\b\u0092\u0002\u0010_J\u001f\u0010\u0096\u0002\u001a\u0005\u0018\u00010\u0095\u00022\b\u0010\u0094\u0002\u001a\u00030\u0093\u0002H\u0016¢\u0006\u0006\b\u0096\u0002\u0010\u0097\u0002J \u0010\u0099\u0002\u001a\u00030\u0089\u00022\b\u0010\u0098\u0002\u001a\u00030\u0089\u0002H\u0016ø\u0001\u0000¢\u0006\u0006\b\u0099\u0002\u0010\u008c\u0002J \u0010\u009a\u0002\u001a\u00030\u0089\u00022\b\u0010\u008a\u0002\u001a\u00030\u0089\u0002H\u0016ø\u0001\u0000¢\u0006\u0006\b\u009a\u0002\u0010\u008c\u0002J\u001c\u0010\u009d\u0002\u001a\u00020\u001c2\b\u0010\u009c\u0002\u001a\u00030\u009b\u0002H\u0014¢\u0006\u0006\b\u009d\u0002\u0010\u009e\u0002J\u001b\u0010 \u0002\u001a\u00020\u001c2\u0007\u0010\u009f\u0002\u001a\u00020\u0014H\u0016¢\u0006\u0006\b \u0002\u0010¡\u0002J\u0019\u0010¢\u0002\u001a\u00020\u000e2\u0006\u0010G\u001a\u00020FH\u0016¢\u0006\u0005\b¢\u0002\u0010IJ\u001a\u0010¤\u0002\u001a\u0004\u0018\u00010\u00162\u0007\u0010£\u0002\u001a\u00020\u0014¢\u0006\u0005\b¤\u0002\u0010\u0018J\u0011\u0010¥\u0002\u001a\u00020\u000eH\u0016¢\u0006\u0005\b¥\u0002\u0010_R \u0010§\u0002\u001a\u00030\u0089\u00028\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\b\n\u0006\bÚ\u0001\u0010¦\u0002R\u0018\u0010©\u0002\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¨\u0002\u0010^R \u0010®\u0002\u001a\u00030ª\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u008f\u0002\u0010«\u0002\u001a\u0006\b¬\u0002\u0010\u00ad\u0002R5\u0010¶\u0002\u001a\u00030¯\u00022\b\u0010°\u0002\u001a\u00030¯\u00028V@RX\u0096\u008e\u0002¢\u0006\u0018\n\u0006\bÜ\u0001\u0010±\u0002\u001a\u0006\b²\u0002\u0010³\u0002\"\u0006\b´\u0002\u0010µ\u0002R\u0018\u0010¹\u0002\u001a\u00030·\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÒ\u0001\u0010¸\u0002R\u0018\u0010¼\u0002\u001a\u00030º\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b²\u0001\u0010»\u0002R \u0010Á\u0002\u001a\u00030½\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0099\u0002\u0010¾\u0002\u001a\u0006\b¿\u0002\u0010À\u0002R\u0018\u0010Ä\u0002\u001a\u00030Â\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¹\u0001\u0010Ã\u0002R1\u0010\t\u001a\u00020\b2\u0007\u0010Å\u0002\u001a\u00020\b8\u0016@VX\u0096\u000e¢\u0006\u0018\n\u0006\b\u0093\u0001\u0010Æ\u0002\u001a\u0006\bÇ\u0002\u0010È\u0002\"\u0006\bÉ\u0002\u0010Ê\u0002R \u0010Ð\u0002\u001a\u00030Ë\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÌ\u0002\u0010Í\u0002\u001a\u0006\bÎ\u0002\u0010Ï\u0002R\u0018\u0010Ó\u0002\u001a\u00030Ñ\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b»\u0001\u0010Ò\u0002R\u0018\u0010×\u0002\u001a\u00030Ô\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÕ\u0002\u0010Ö\u0002R\u0018\u0010Ø\u0002\u001a\u00030Ô\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0002\u0010Ö\u0002R\u0018\u0010Û\u0002\u001a\u00030Ù\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bØ\u0001\u0010Ú\u0002R\u001f\u0010ß\u0002\u001a\u0002038\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÄ\u0001\u0010Ü\u0002\u001a\u0006\bÝ\u0002\u0010Þ\u0002R \u0010ä\u0002\u001a\u00030à\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bµ\u0001\u0010á\u0002\u001a\u0006\bâ\u0002\u0010ã\u0002R \u0010é\u0002\u001a\u00030å\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÃ\u0001\u0010æ\u0002\u001a\u0006\bç\u0002\u0010è\u0002R\u0017\u0010ì\u0002\u001a\u00030ê\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bh\u0010ë\u0002R*\u0010ó\u0002\u001a\u00030í\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0090\u0001\u0010î\u0002\u001a\u0006\bï\u0002\u0010ð\u0002\"\u0006\bñ\u0002\u0010ò\u0002R \u0010ø\u0002\u001a\u00030ô\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0091\u0001\u0010õ\u0002\u001a\u0006\bö\u0002\u0010÷\u0002R \u0010ý\u0002\u001a\u00030ù\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0096\u0001\u0010ú\u0002\u001a\u0006\bû\u0002\u0010ü\u0002R \u0010\u0082\u0003\u001a\u00030þ\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b×\u0001\u0010ÿ\u0002\u001a\u0006\b\u0080\u0003\u0010\u0081\u0003R\u001f\u0010\u0086\u0003\u001a\n\u0012\u0005\u0012\u00030Ñ\u00010\u0083\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0003\u0010\u0085\u0003R#\u0010\u0088\u0003\u001a\f\u0012\u0005\u0012\u00030Ñ\u0001\u0018\u00010\u0083\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0003\u0010\u0085\u0003R\u0018\u0010\u008a\u0003\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0089\u0003\u0010^R\u0018\u0010\u008c\u0003\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008b\u0003\u0010^R\u0018\u0010\u0090\u0003\u001a\u00030\u008d\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008e\u0003\u0010\u008f\u0003R\u0018\u0010\u0094\u0003\u001a\u00030\u0091\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0003\u0010\u0093\u0003R6\u0010\u009a\u0003\u001a\u000f\u0012\u0005\u0012\u00030\u009b\u0002\u0012\u0004\u0012\u00020\u001c0#8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0095\u0003\u0010\u0096\u0003\u001a\u0006\b\u0097\u0003\u0010\u0098\u0003\"\u0006\b\u0099\u0003\u0010é\u0001R\u001a\u0010\u009e\u0003\u001a\u0005\u0018\u00010\u009b\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0003\u0010\u009d\u0003R\u0018\u0010 \u0003\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009f\u0003\u0010^R \u0010¦\u0003\u001a\u00030¡\u00038\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¢\u0003\u0010£\u0003\u001a\u0006\b¤\u0003\u0010¥\u0003R \u0010«\u0003\u001a\u00030§\u00038\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¦\u0002\u0010¨\u0003\u001a\u0006\b©\u0003\u0010ª\u0003R.\u0010°\u0003\u001a\u00020\u000e8\u0016@\u0016X\u0096\u000e¢\u0006\u001d\n\u0005\b¬\u0003\u0010^\u0012\u0005\b¯\u0003\u0010\u001e\u001a\u0005\b\u00ad\u0003\u0010_\"\u0006\b®\u0003\u0010\u0088\u0001R\u001c\u0010´\u0003\u001a\u0005\u0018\u00010±\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b²\u0003\u0010³\u0003R\u001c\u0010¸\u0003\u001a\u0005\u0018\u00010µ\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0003\u0010·\u0003R\"\u0010»\u0003\u001a\u0005\u0018\u00010°\u00018\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\b\n\u0006\b¹\u0003\u0010º\u0003R\u0018\u0010½\u0003\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¼\u0003\u0010^R\u0018\u0010Á\u0003\u001a\u00030¾\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¿\u0003\u0010À\u0003R \u0010Ç\u0003\u001a\u00030Â\u00038\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÃ\u0003\u0010Ä\u0003\u001a\u0006\bÅ\u0003\u0010Æ\u0003R \u0010Ê\u0003\u001a\u00030È\u00038\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\b\n\u0006\bÉ\u0003\u0010¦\u0002R\u0018\u0010Í\u0003\u001a\u00030ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bË\u0003\u0010Ì\u0003R\u001e\u0010Ð\u0003\u001a\u00030\u008d\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\b\n\u0006\bÎ\u0003\u0010Ï\u0003R\u001e\u0010Ò\u0003\u001a\u00030\u008d\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\b\n\u0006\bÑ\u0003\u0010Ï\u0003R\u001e\u0010Ô\u0003\u001a\u00030\u008d\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\b\n\u0006\bÓ\u0003\u0010Ï\u0003R0\u0010Ú\u0003\u001a\u00020T8\u0000@\u0000X\u0081\u000e¢\u0006\u001f\n\u0006\bÕ\u0003\u0010¦\u0002\u0012\u0005\bÙ\u0003\u0010\u001e\u001a\u0006\bÖ\u0003\u0010×\u0003\"\u0006\bØ\u0003\u0010\u008f\u0001R\u0017\u0010Û\u0003\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010^R\u001f\u0010Ü\u0003\u001a\u00030\u0089\u00028\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0007\n\u0005\ba\u0010¦\u0002R\u0018\u0010Ý\u0003\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008b\u0002\u0010^R9\u0010â\u0003\u001a\u0005\u0018\u00010æ\u00012\n\u0010°\u0002\u001a\u0005\u0018\u00010æ\u00018B@BX\u0082\u008e\u0002¢\u0006\u0018\n\u0006\bä\u0001\u0010±\u0002\u001a\u0006\bÞ\u0003\u0010ß\u0003\"\u0006\bà\u0003\u0010á\u0003R\"\u0010å\u0003\u001a\u0005\u0018\u00010æ\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u001d\u0010ã\u0003\u001a\u0006\bä\u0003\u0010ß\u0003R'\u0010æ\u0003\u001a\u0011\u0012\u0005\u0012\u00030æ\u0001\u0012\u0004\u0012\u00020\u001c\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0012\u0010\u0096\u0003R\u0017\u0010é\u0003\u001a\u00030ç\u00038\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010è\u0003R\u0017\u0010ì\u0003\u001a\u00030ê\u00038\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001a\u0010ë\u0003R\u0017\u0010ï\u0003\u001a\u00030í\u00038\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b=\u0010î\u0003R\u0017\u0010ò\u0003\u001a\u00030ð\u00038\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bZ\u0010ñ\u0003R\u001f\u0010÷\u0003\u001a\u00030ó\u00038\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b[\u0010ô\u0003\u001a\u0006\bõ\u0003\u0010ö\u0003R$\u0010û\u0003\u001a\n\u0012\u0005\u0012\u00030ù\u00030ø\u00038\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0007\n\u0005\b]\u0010ú\u0003R \u0010\u0080\u0004\u001a\u00030ü\u00038\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÕ\u0001\u0010ý\u0003\u001a\u0006\bþ\u0003\u0010ÿ\u0003R'\u0010\u0086\u0004\u001a\u00030\u0081\u00048\u0016X\u0097\u0004¢\u0006\u0017\n\u0006\b©\u0001\u0010\u0082\u0004\u0012\u0005\b\u0085\u0004\u0010\u001e\u001a\u0006\b\u0083\u0004\u0010\u0084\u0004R5\u0010\u008c\u0004\u001a\u00030\u0087\u00042\b\u0010°\u0002\u001a\u00030\u0087\u00048V@RX\u0096\u008e\u0002¢\u0006\u0018\n\u0006\b\u0092\u0001\u0010±\u0002\u001a\u0006\b\u0088\u0004\u0010\u0089\u0004\"\u0006\b\u008a\u0004\u0010\u008b\u0004R\u0018\u0010\u008d\u0004\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b5\u0010¢\u0003R5\u0010\u009f\u0002\u001a\u00030\u008e\u00042\b\u0010°\u0002\u001a\u00030\u008e\u00048V@RX\u0096\u008e\u0002¢\u0006\u0018\n\u0006\b\u008f\u0004\u0010±\u0002\u001a\u0006\b\u0090\u0004\u0010\u0091\u0004\"\u0006\b\u0092\u0004\u0010\u0093\u0004R \u0010\u0099\u0004\u001a\u00030\u0094\u00048\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0095\u0004\u0010\u0096\u0004\u001a\u0006\b\u0097\u0004\u0010\u0098\u0004R\u0018\u0010\u009d\u0004\u001a\u00030\u009a\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0004\u0010\u009c\u0004R\u001f\u0010¢\u0004\u001a\u00030\u009e\u00048\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\bR\u0010\u009f\u0004\u001a\u0006\b \u0004\u0010¡\u0004R\u001f\u0010§\u0004\u001a\u00030£\u00048\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\bW\u0010¤\u0004\u001a\u0006\b¥\u0004\u0010¦\u0004R\u001b\u0010ª\u0004\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0004\u0010©\u0004R\u0018\u0010«\u0004\u001a\u00020T8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b'\u0010¦\u0002R\u001f\u0010¯\u0004\u001a\n\u0012\u0005\u0012\u00030Ñ\u00010¬\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u00ad\u0004\u0010®\u0004R&\u0010²\u0004\u001a\u0012\u0012\r\u0012\u000b\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u0094\u00010°\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bB\u0010±\u0004R\u0018\u0010¶\u0004\u001a\u00030³\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b´\u0004\u0010µ\u0004R\u0018\u0010º\u0004\u001a\u00030·\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¸\u0004\u0010¹\u0004R\u0018\u0010¼\u0004\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b»\u0004\u0010^R\u001e\u0010¿\u0004\u001a\t\u0012\u0004\u0012\u00020\u001c0\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b½\u0004\u0010¾\u0004R\u0018\u0010Ã\u0004\u001a\u00030À\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÁ\u0004\u0010Â\u0004R\u0018\u0010Å\u0004\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÄ\u0004\u0010^R\u001a\u0010É\u0004\u001a\u0005\u0018\u00010Æ\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÇ\u0004\u0010È\u0004R \u0010Ï\u0004\u001a\u00030Ê\u00048\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bË\u0004\u0010Ì\u0004\u001a\u0006\bÍ\u0004\u0010Î\u0004R\u001c\u0010Ò\u0004\u001a\u00020\u0014*\u00030\u009b\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\bÐ\u0004\u0010Ñ\u0004R\u0017\u0010¥\u0001\u001a\u00020\u00168VX\u0096\u0004¢\u0006\b\u001a\u0006\bÓ\u0004\u0010Ô\u0004R\u0018\u0010Ø\u0004\u001a\u00030Õ\u00048VX\u0096\u0004¢\u0006\b\u001a\u0006\bÖ\u0004\u0010×\u0004R\u001a\u0010ö\u0001\u001a\u0005\u0018\u00010Ù\u00048VX\u0096\u0004¢\u0006\b\u001a\u0006\bÚ\u0004\u0010Û\u0004R\u0018\u0010Þ\u0004\u001a\u00030±\u00038@X\u0080\u0004¢\u0006\b\u001a\u0006\bÜ\u0004\u0010Ý\u0004R\u0017\u0010à\u0004\u001a\u00020T8VX\u0096\u0004¢\u0006\b\u001a\u0006\bß\u0004\u0010×\u0003R\u0016\u0010â\u0004\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bá\u0004\u0010_R\u0018\u0010æ\u0004\u001a\u00030ã\u00048VX\u0096\u0004¢\u0006\b\u001a\u0006\bä\u0004\u0010å\u0004R\u0018\u0010ê\u0004\u001a\u00030ç\u00048VX\u0096\u0004¢\u0006\b\u001a\u0006\bè\u0004\u0010é\u0004R\u0016\u0010ì\u0004\u001a\u00020\u000e8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bë\u0004\u0010_\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006î\u0004"}, m122960d2 = {"Landroidx/compose/ui/platform/AndroidComposeView;", "Landroid/view/ViewGroup;", "Landroidx/compose/ui/node/m;", "Landroidx/compose/ui/platform/h3;", "Lm1/j0;", "Landroidx/lifecycle/h;", "Landroid/content/Context;", "context", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "<init>", "(Landroid/content/Context;Lkotlin/coroutines/CoroutineContext;)V", "Landroidx/compose/ui/focus/e;", "focusDirection", "", "A0", "(I)Z", "Ld1/i;", "z0", "()Ld1/i;", "", LayoutFlexElement.JSON_PROPERTY_DIRECTION, "Landroid/view/View;", "h0", "(I)Landroid/view/View;", "previouslyFocusedRect", "B0", "(Landroidx/compose/ui/focus/e;Ld1/i;)Z", "", "y0", "()V", "Lc1/h;", "transferData", "Ld1/m;", "decorationSize", "Lkotlin/Function1;", "Lf1/f;", "Lkotlin/ExtensionFunctionType;", "drawDragDecoration", "Q0", "(Lc1/h;JLkotlin/jvm/functions/Function1;)Z", "viewGroup", "d0", "(Landroid/view/ViewGroup;)V", "virtualViewId", "Landroid/view/accessibility/AccessibilityNodeInfo;", "info", "", "extraDataKey", "Y", "(ILandroid/view/accessibility/AccessibilityNodeInfo;Ljava/lang/String;)V", "Landroidx/compose/ui/node/LayoutNode;", "nodeToRemeasure", "J0", "(Landroidx/compose/ui/node/LayoutNode;)V", "c0", "(Landroidx/compose/ui/node/LayoutNode;)Z", "f0", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "Lkotlin/ULong;", "C0", "(II)J", "measureSpec", "e0", "(I)J", "S0", "node", "r0", "q0", "Landroid/view/MotionEvent;", "event", "n0", "(Landroid/view/MotionEvent;)Z", "motionEvent", "Lm1/k0;", "m0", "(Landroid/view/MotionEvent;)I", "lastEvent", "o0", "(Landroid/view/MotionEvent;Landroid/view/MotionEvent;)Z", "t0", "N0", "action", "", "eventTime", "forceHover", "O0", "(Landroid/view/MotionEvent;IJZ)V", "u0", "D0", "E0", "(Landroid/view/MotionEvent;)V", "F0", "Z", "()Z", "s0", "v0", "Lkotlin/Function2;", "Landroidx/compose/ui/platform/g2;", "Lkotlin/coroutines/Continuation;", "", "", "session", "u", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/graphics/Rect;", "rect", "getFocusedRect", "(Landroid/graphics/Rect;)V", "Landroid/view/ViewStructure;", "structure", "dispatchProvideStructure", "(Landroid/view/ViewStructure;)V", "localVisibleRect", "Landroid/graphics/Point;", "windowOffset", "Ljava/util/function/Consumer;", "Landroid/view/ScrollCaptureTarget;", "targets", "onScrollCaptureSearch", "(Landroid/graphics/Rect;Landroid/graphics/Point;Ljava/util/function/Consumer;)V", "Landroidx/lifecycle/x;", "owner", "onResume", "(Landroidx/lifecycle/x;)V", "focused", "focusSearch", "(Landroid/view/View;I)Landroid/view/View;", "requestFocus", "(ILandroid/graphics/Rect;)Z", "gainFocus", "onFocusChanged", "(ZILandroid/graphics/Rect;)V", "hasWindowFocus", "onWindowFocusChanged", "(Z)V", "Landroid/view/KeyEvent;", "dispatchKeyEvent", "(Landroid/view/KeyEvent;)Z", "dispatchKeyEventPreIme", "intervalMillis", "setAccessibilityEventBatchIntervalMillis", "(J)V", Defaults.ABLY_VERSION_PARAM, "w", "I0", "l", "Lkotlin/Function0;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "x", "(Lkotlin/jvm/functions/Function0;)V", "child", "addView", "(Landroid/view/View;)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "(Landroid/view/View;I)V", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "(Landroid/view/View;II)V", "Landroid/view/ViewGroup$LayoutParams;", Navigation.CAR_SEARCH_PARAMS, "(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V", "(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V", "Landroidx/compose/ui/viewinterop/AndroidViewHolder;", "view", "layoutNode", "X", "(Landroidx/compose/ui/viewinterop/AndroidViewHolder;Landroidx/compose/ui/node/LayoutNode;)V", "H0", "(Landroidx/compose/ui/viewinterop/AndroidViewHolder;)V", "Landroid/graphics/Canvas;", "canvas", "g0", "(Landroidx/compose/ui/viewinterop/AndroidViewHolder;Landroid/graphics/Canvas;)V", "sendPointerUpdate", "Ll2/b;", "constraints", "i", "(Landroidx/compose/ui/node/LayoutNode;J)V", "affectsLookahead", "s", "(Landroidx/compose/ui/node/LayoutNode;Z)V", "forceRequest", "scheduleMeasureAndLayout", "k", "(Landroidx/compose/ui/node/LayoutNode;ZZZ)V", "n", "(Landroidx/compose/ui/node/LayoutNode;ZZ)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "changed", "t", "r", "onLayout", "(ZIIII)V", "onDraw", "(Landroid/graphics/Canvas;)V", "Landroidx/compose/ui/graphics/d0;", "Lkotlin/ParameterName;", "name", "Lg1/c;", "parentLayer", "drawBlock", "invalidateParentLayer", "explicitLayer", "Lp1/w0;", "h", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lg1/c;)Lp1/w0;", "layer", "G0", "(Lp1/w0;)Z", "y", "q", "Landroidx/compose/ui/viewinterop/InteropView;", "d", "Landroidx/compose/ui/node/m$b;", "g", "(Landroidx/compose/ui/node/m$b;)V", "Landroidx/compose/ui/input/key/c;", "keyEvent", "i0", "(Landroid/view/KeyEvent;)Landroidx/compose/ui/focus/e;", "dispatchDraw", "isDirty", "x0", "(Lp1/w0;Z)V", "Landroidx/compose/ui/platform/AndroidComposeView$b;", "callback", "setOnViewTreeOwnersAvailable", "(Lkotlin/jvm/functions/Function1;)V", "b0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a0", "p0", "onAttachedToWindow", "onDetachedFromWindow", "flags", "onProvideAutofillVirtualStructure", "(Landroid/view/ViewStructure;I)V", "Landroid/util/SparseArray;", "Landroid/view/autofill/AutofillValue;", "values", "autofill", "(Landroid/util/SparseArray;)V", "", "virtualIds", "", "supportedFormats", "Landroid/view/translation/ViewTranslationRequest;", "requestsCollector", "onCreateVirtualViewTranslationRequests", "([J[ILjava/util/function/Consumer;)V", "Landroid/util/LongSparseArray;", "Landroid/view/translation/ViewTranslationResponse;", ReqResponseLog.KEY_RESPONSE, "onVirtualViewTranslationResponses", "(Landroid/util/LongSparseArray;)V", "dispatchGenericMotionEvent", "dispatchTouchEvent", "canScrollHorizontally", "canScrollVertically", "Ld1/g;", "localPosition", "w0", "(J)J", "Landroidx/compose/ui/graphics/f1;", "localTransform", PhoneLaunchActivity.TAG, "([F)V", "positionOnScreen", "onCheckIsTextEditor", "Landroid/view/inputmethod/EditorInfo;", "outAttrs", "Landroid/view/inputmethod/InputConnection;", "onCreateInputConnection", "(Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection;", "positionInWindow", "j", "p", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "layoutDirection", "onRtlPropertiesChanged", "(I)V", "dispatchHoverEvent", "accessibilityId", "findViewByAccessibilityIdTraversal", "shouldDelayChildPressedState", "J", "lastDownPointerPosition", "e", "superclassInitComplete", "Lp1/c0;", "Lp1/c0;", "getSharedDrawScope", "()Lp1/c0;", "sharedDrawScope", "Ll2/d;", "<set-?>", "Ln0/i1;", "getDensity", "()Ll2/d;", "setDensity", "(Ll2/d;)V", "density", "Lv1/f;", "Lv1/f;", "rootSemanticsNode", "Landroidx/compose/ui/semantics/EmptySemanticsElement;", "Landroidx/compose/ui/semantics/EmptySemanticsElement;", "semanticsModifier", "Landroidx/compose/ui/focus/p;", "Landroidx/compose/ui/focus/p;", "getFocusOwner", "()Landroidx/compose/ui/focus/p;", "focusOwner", "Landroidx/compose/ui/platform/DragAndDropModifierOnDragListener;", "Landroidx/compose/ui/platform/DragAndDropModifierOnDragListener;", "dragAndDropModifierOnDragListener", "value", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "setCoroutineContext", "(Lkotlin/coroutines/CoroutineContext;)V", "Lc1/c;", "m", "Lc1/c;", "getDragAndDropManager", "()Lc1/c;", "dragAndDropManager", "Landroidx/compose/ui/platform/k3;", "Landroidx/compose/ui/platform/k3;", "_windowInfo", "Landroidx/compose/ui/Modifier;", "o", "Landroidx/compose/ui/Modifier;", "keyInputModifier", "rotaryInputModifier", "Landroidx/compose/ui/graphics/e0;", "Landroidx/compose/ui/graphics/e0;", "canvasHolder", "Landroidx/compose/ui/node/LayoutNode;", "getRoot", "()Landroidx/compose/ui/node/LayoutNode;", "root", "Lp1/f1;", "Lp1/f1;", "getRootForTest", "()Lp1/f1;", "rootForTest", "Lv1/p;", "Lv1/p;", "getSemanticsOwner", "()Lv1/p;", "semanticsOwner", "Landroidx/compose/ui/platform/v;", "Landroidx/compose/ui/platform/v;", "composeAccessibilityDelegate", "Lb1/b;", "Lb1/b;", "getContentCaptureManager$ui_release", "()Lb1/b;", "setContentCaptureManager$ui_release", "(Lb1/b;)V", "contentCaptureManager", "Landroidx/compose/ui/platform/i;", "Landroidx/compose/ui/platform/i;", "getAccessibilityManager", "()Landroidx/compose/ui/platform/i;", "accessibilityManager", "Landroidx/compose/ui/graphics/x0;", "Landroidx/compose/ui/graphics/x0;", "getGraphicsContext", "()Landroidx/compose/ui/graphics/x0;", "graphicsContext", "La1/i;", "La1/i;", "getAutofillTree", "()La1/i;", "autofillTree", "", "z", "Ljava/util/List;", "dirtyLayers", "A", "postponedDirtyLayers", "B", "isDrawingContent", "C", "isPendingInteropViewLayoutChangeDispatch", "Lm1/h;", "D", "Lm1/h;", "motionEventAdapter", "Lm1/b0;", "E", "Lm1/b0;", "pointerInputEventProcessor", "F", "Lkotlin/jvm/functions/Function1;", "getConfigurationChangeObserver", "()Lkotlin/jvm/functions/Function1;", "setConfigurationChangeObserver", "configurationChangeObserver", "La1/a;", "G", "La1/a;", "_autofill", "H", "observationClearRequested", "Landroidx/compose/ui/platform/j;", "I", "Landroidx/compose/ui/platform/j;", "getClipboardManager", "()Landroidx/compose/ui/platform/j;", "clipboardManager", "Lp1/y0;", "Lp1/y0;", "getSnapshotObserver", "()Lp1/y0;", "snapshotObserver", "K", "getShowLayoutBounds", "setShowLayoutBounds", "getShowLayoutBounds$annotations", "showLayoutBounds", "Landroidx/compose/ui/platform/AndroidViewsHandler;", "L", "Landroidx/compose/ui/platform/AndroidViewsHandler;", "_androidViewsHandler", "Landroidx/compose/ui/platform/DrawChildContainer;", "M", "Landroidx/compose/ui/platform/DrawChildContainer;", "viewLayersContainer", "N", "Ll2/b;", "onMeasureConstraints", "O", "wasMeasuredWithMultipleConstraints", "Landroidx/compose/ui/node/j;", "P", "Landroidx/compose/ui/node/j;", "measureAndLayoutDelegate", "Landroidx/compose/ui/platform/c3;", "Q", "Landroidx/compose/ui/platform/c3;", "getViewConfiguration", "()Landroidx/compose/ui/platform/c3;", "viewConfiguration", "Ll2/n;", "R", "globalPosition", "S", "[I", "tmpPositionArray", "T", "[F", "tmpMatrix", "U", "viewToWindowMatrix", "V", "windowToViewMatrix", "W", "getLastMatrixRecalculationAnimationTime$ui_release", "()J", "setLastMatrixRecalculationAnimationTime$ui_release", "getLastMatrixRecalculationAnimationTime$ui_release$annotations", "lastMatrixRecalculationAnimationTime", "forceUseMatrixCache", "windowPosition", "isRenderNodeCompatible", "get_viewTreeOwners", "()Landroidx/compose/ui/platform/AndroidComposeView$b;", "set_viewTreeOwners", "(Landroidx/compose/ui/platform/AndroidComposeView$b;)V", "_viewTreeOwners", "Ln0/d3;", "getViewTreeOwners", "viewTreeOwners", "onViewTreeOwnersAvailable", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "globalLayoutListener", "Landroid/view/ViewTreeObserver$OnScrollChangedListener;", "Landroid/view/ViewTreeObserver$OnScrollChangedListener;", "scrollChangedListener", "Landroid/view/ViewTreeObserver$OnTouchModeChangeListener;", "Landroid/view/ViewTreeObserver$OnTouchModeChangeListener;", "touchModeChangeListener", "Ld2/u0;", "Ld2/u0;", "legacyTextInputServiceAndroid", "Ld2/s0;", "Ld2/s0;", "getTextInputService", "()Ld2/s0;", "textInputService", "Landroidx/compose/ui/j;", "Landroidx/compose/ui/platform/k0;", "Ljava/util/concurrent/atomic/AtomicReference;", "textInputSessionMutex", "Landroidx/compose/ui/platform/p2;", "Landroidx/compose/ui/platform/p2;", "getSoftwareKeyboardController", "()Landroidx/compose/ui/platform/p2;", "softwareKeyboardController", "Lc2/m$b;", "Lc2/m$b;", "getFontLoader", "()Lc2/m$b;", "getFontLoader$annotations", "fontLoader", "Lc2/n$b;", "getFontFamilyResolver", "()Lc2/n$b;", "setFontFamilyResolver", "(Lc2/n$b;)V", "fontFamilyResolver", "currentFontWeightAdjustment", "Ll2/t;", "K0", "getLayoutDirection", "()Ll2/t;", "setLayoutDirection", "(Ll2/t;)V", "Lk1/a;", "L0", "Lk1/a;", "getHapticFeedBack", "()Lk1/a;", "hapticFeedBack", "Ll1/c;", "M0", "Ll1/c;", "_inputModeManager", "Landroidx/compose/ui/modifier/e;", "Landroidx/compose/ui/modifier/e;", "getModifierLocalManager", "()Landroidx/compose/ui/modifier/e;", "modifierLocalManager", "Landroidx/compose/ui/platform/s2;", "Landroidx/compose/ui/platform/s2;", "getTextToolbar", "()Landroidx/compose/ui/platform/s2;", "textToolbar", "P0", "Landroid/view/MotionEvent;", "previousMotionEvent", "relayoutTime", "Landroidx/compose/ui/platform/i3;", "R0", "Landroidx/compose/ui/platform/i3;", "layerCache", "Lp0/b;", "Lp0/b;", "endApplyChangesListeners", "androidx/compose/ui/platform/AndroidComposeView$u", "T0", "Landroidx/compose/ui/platform/AndroidComposeView$u;", "resendMotionEventRunnable", "Ljava/lang/Runnable;", "U0", "Ljava/lang/Runnable;", "sendHoverExitEvent", "V0", "hoverExitReceived", "W0", "Lkotlin/jvm/functions/Function0;", "resendMotionEventOnLayout", "Landroidx/compose/ui/platform/v0;", "X0", "Landroidx/compose/ui/platform/v0;", "matrixToWindow", "Y0", "keyboardModifiersRequireUpdate", "Lu1/k;", "Z0", "Lu1/k;", "scrollCapture", "Lm1/u;", "a1", "Lm1/u;", "getPointerIconService", "()Lm1/u;", "pointerIconService", "j0", "(Landroid/content/res/Configuration;)I", "fontWeightAdjustmentCompat", "getView", "()Landroid/view/View;", "Landroidx/compose/ui/platform/j3;", "getWindowInfo", "()Landroidx/compose/ui/platform/j3;", "windowInfo", "La1/d;", "getAutofill", "()La1/d;", "getAndroidViewsHandler$ui_release", "()Landroidx/compose/ui/platform/AndroidViewsHandler;", "androidViewsHandler", "getMeasureIteration", "measureIteration", "getHasPendingMeasureOrLayout", "hasPendingMeasureOrLayout", "Landroidx/compose/ui/layout/c1$a;", "getPlacementScope", "()Landroidx/compose/ui/layout/c1$a;", "placementScope", "Ll1/b;", "getInputModeManager", "()Ll1/b;", "inputModeManager", "getScrollCaptureInProgress$ui_release", "scrollCaptureInProgress", "b1", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class AndroidComposeView extends ViewGroup implements InterfaceC3387m, InterfaceC3475h3, InterfaceC45863j0, InterfaceC4096h {

    /* renamed from: b1, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c1 */
    public static final int f19240c1 = 8;

    /* renamed from: d1 */
    public static Class<?> f19241d1;

    /* renamed from: e1 */
    public static Method f19242e1;

    /* renamed from: A, reason: from kotlin metadata */
    public List<InterfaceC59307w0> postponedDirtyLayers;

    /* renamed from: A0, reason: from kotlin metadata */
    @NotNull
    public final ViewTreeObserver.OnGlobalLayoutListener globalLayoutListener;

    /* renamed from: B, reason: from kotlin metadata */
    public boolean isDrawingContent;

    /* renamed from: B0, reason: from kotlin metadata */
    @NotNull
    public final ViewTreeObserver.OnScrollChangedListener scrollChangedListener;

    /* renamed from: C, reason: from kotlin metadata */
    public boolean isPendingInteropViewLayoutChangeDispatch;

    /* renamed from: C0, reason: from kotlin metadata */
    @NotNull
    public final ViewTreeObserver.OnTouchModeChangeListener touchModeChangeListener;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final C45858h motionEventAdapter;

    /* renamed from: D0, reason: from kotlin metadata */
    @NotNull
    public final C21180u0 legacyTextInputServiceAndroid;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final C45847b0 pointerInputEventProcessor;

    /* renamed from: E0, reason: from kotlin metadata */
    @NotNull
    public final C21176s0 textInputService;

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public Function1<? super Configuration, Unit> configurationChangeObserver;

    /* renamed from: F0, reason: from kotlin metadata */
    @NotNull
    public final AtomicReference textInputSessionMutex;

    /* renamed from: G, reason: from kotlin metadata */
    public final C0092a _autofill;

    /* renamed from: G0, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3514p2 softwareKeyboardController;

    /* renamed from: H, reason: from kotlin metadata */
    public boolean observationClearRequested;

    /* renamed from: H0, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC7400m.b fontLoader;

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public final C3481j clipboardManager;

    /* renamed from: I0, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 fontFamilyResolver;

    /* renamed from: J, reason: from kotlin metadata */
    @NotNull
    public final C59311y0 snapshotObserver;

    /* renamed from: J0, reason: from kotlin metadata */
    public int currentFontWeightAdjustment;

    /* renamed from: K, reason: from kotlin metadata */
    public boolean showLayoutBounds;

    /* renamed from: K0, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 layoutDirection;

    /* renamed from: L, reason: from kotlin metadata */
    public AndroidViewsHandler _androidViewsHandler;

    /* renamed from: L0, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC38595a hapticFeedBack;

    /* renamed from: M, reason: from kotlin metadata */
    public DrawChildContainer viewLayersContainer;

    /* renamed from: M0, reason: from kotlin metadata */
    @NotNull
    public final C42630c _inputModeManager;

    /* renamed from: N, reason: from kotlin metadata */
    public C42753b onMeasureConstraints;

    /* renamed from: N0, reason: from kotlin metadata */
    @NotNull
    public final C3360e modifierLocalManager;

    /* renamed from: O, reason: from kotlin metadata */
    public boolean wasMeasuredWithMultipleConstraints;

    /* renamed from: O0, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3528s2 textToolbar;

    /* renamed from: P, reason: from kotlin metadata */
    @NotNull
    public final C3384j measureAndLayoutDelegate;

    /* renamed from: P0, reason: from kotlin metadata */
    public MotionEvent previousMotionEvent;

    /* renamed from: Q, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3450c3 viewConfiguration;

    /* renamed from: Q0, reason: from kotlin metadata */
    public long relayoutTime;

    /* renamed from: R, reason: from kotlin metadata */
    public long globalPosition;

    /* renamed from: R0, reason: from kotlin metadata */
    @NotNull
    public final C3480i3<InterfaceC59307w0> layerCache;

    /* renamed from: S, reason: from kotlin metadata */
    @NotNull
    public final int[] tmpPositionArray;

    /* renamed from: S0, reason: from kotlin metadata */
    @NotNull
    public final C59138b<Function0<Unit>> endApplyChangesListeners;

    /* renamed from: T, reason: from kotlin metadata */
    @NotNull
    public final float[] tmpMatrix;

    /* renamed from: T0, reason: from kotlin metadata */
    @NotNull
    public final RunnableC3409u resendMotionEventRunnable;

    /* renamed from: U, reason: from kotlin metadata */
    @NotNull
    public final float[] viewToWindowMatrix;

    /* renamed from: U0, reason: from kotlin metadata */
    @NotNull
    public final Runnable sendHoverExitEvent;

    /* renamed from: V, reason: from kotlin metadata */
    @NotNull
    public final float[] windowToViewMatrix;

    /* renamed from: V0, reason: from kotlin metadata */
    public boolean hoverExitReceived;

    /* renamed from: W, reason: from kotlin metadata */
    public long lastMatrixRecalculationAnimationTime;

    /* renamed from: W0, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> resendMotionEventOnLayout;

    /* renamed from: X0, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3538v0 matrixToWindow;

    /* renamed from: Y0, reason: from kotlin metadata */
    public boolean keyboardModifiersRequireUpdate;

    /* renamed from: Z0, reason: from kotlin metadata */
    public final C74640k scrollCapture;

    /* renamed from: a1, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC45880u pointerIconService;

    /* renamed from: d, reason: from kotlin metadata */
    public long lastDownPointerPosition;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean superclassInitComplete;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C59255c0 sharedDrawScope;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 density;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C77021f rootSemanticsNode;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final EmptySemanticsElement semanticsModifier;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3133p focusOwner;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final DragAndDropModifierOnDragListener dragAndDropModifierOnDragListener;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public CoroutineContext coroutineContext;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC7330c dragAndDropManager;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final C3490k3 _windowInfo;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Modifier keyInputModifier;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Modifier rotaryInputModifier;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final C3166e0 canvasHolder;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final LayoutNode root;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC59265f1 rootForTest;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final C77031p semanticsOwner;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final C3537v composeAccessibilityDelegate;

    /* renamed from: u0, reason: from kotlin metadata */
    public boolean forceUseMatrixCache;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public ViewOnAttachStateChangeListenerC5839b contentCaptureManager;

    /* renamed from: v0, reason: from kotlin metadata */
    public long windowPosition;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final C3476i accessibilityManager;

    /* renamed from: w0, reason: from kotlin metadata */
    public boolean isRenderNodeCompatible;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3241x0 graphicsContext;

    /* renamed from: x0, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 _viewTreeOwners;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final C0100i autofillTree;

    /* renamed from: y0, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3 viewTreeOwners;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceC59307w0> dirtyLayers;

    /* renamed from: z0, reason: from kotlin metadata */
    public Function1<? super C3390b, Unit> onViewTreeOwnersAvailable;

    /* compiled from: AndroidComposeView.android.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u001c\u0010\u000b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Landroidx/compose/ui/platform/AndroidComposeView$a;", "", "<init>", "()V", "", "b", "()Z", "Ljava/lang/reflect/Method;", "getBooleanMethod", "Ljava/lang/reflect/Method;", "Ljava/lang/Class;", "systemPropertiesClass", "Ljava/lang/Class;", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.AndroidComposeView$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public final boolean m14790b() {
            try {
                if (AndroidComposeView.f19241d1 == null) {
                    AndroidComposeView.f19241d1 = Class.forName("android.os.SystemProperties");
                    Class cls = AndroidComposeView.f19241d1;
                    AndroidComposeView.f19242e1 = cls != null ? cls.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE) : null;
                }
                Method method = AndroidComposeView.f19242e1;
                Object objInvoke = method != null ? method.invoke(null, "debug.layout", Boolean.FALSE) : null;
                Boolean bool = objInvoke instanceof Boolean ? (Boolean) objInvoke : null;
                if (bool != null) {
                    return bool.booleanValue();
                }
                return false;
            } catch (Exception unused) {
                return false;
            }
        }

        public Companion() {
        }
    }

    /* compiled from: AndroidComposeView.android.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m122960d2 = {"Landroidx/compose/ui/platform/AndroidComposeView$b;", "", "Landroidx/lifecycle/x;", "lifecycleOwner", "Lw7/e;", "savedStateRegistryOwner", "<init>", "(Landroidx/lifecycle/x;Lw7/e;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/lifecycle/x;", "()Landroidx/lifecycle/x;", "b", "Lw7/e;", "()Lw7/e;", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.AndroidComposeView$b */
    public static final class C3390b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC4149x lifecycleOwner;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC78944e savedStateRegistryOwner;

        public C3390b(@NotNull InterfaceC4149x interfaceC4149x, @NotNull InterfaceC78944e interfaceC78944e) {
            this.lifecycleOwner = interfaceC4149x;
            this.savedStateRegistryOwner = interfaceC78944e;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InterfaceC4149x getLifecycleOwner() {
            return this.lifecycleOwner;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final InterfaceC78944e getSavedStateRegistryOwner() {
            return this.savedStateRegistryOwner;
        }
    }

    /* compiled from: AndroidComposeView.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ll1/a;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.AndroidComposeView$c */
    public static final class C3391c extends Lambda implements Function1<C42628a, Boolean> {
        public C3391c() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Boolean m14793a(int i14) {
            C42628a.Companion companion = C42628a.INSTANCE;
            return Boolean.valueOf(C42628a.m134308f(i14, companion.m134313b()) ? AndroidComposeView.this.isInTouchMode() : C42628a.m134308f(i14, companion.m134312a()) ? AndroidComposeView.this.isInTouchMode() ? AndroidComposeView.this.requestFocusFromTouch() : true : false);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(C42628a c42628a) {
            return m14793a(c42628a.getValue());
        }
    }

    /* compiled from: AndroidComposeView.android.kt */
    @Metadata(m122959d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"androidx/compose/ui/platform/AndroidComposeView$d", "Lm3/a;", "Landroid/view/View;", "host", "Ln3/j;", "info", "", "onInitializeAccessibilityNodeInfo", "(Landroid/view/View;Ln3/j;)V", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.AndroidComposeView$d */
    public static final class C3392d extends C46013a {

        /* renamed from: b */
        public final /* synthetic */ LayoutNode f19326b;

        /* renamed from: c */
        public final /* synthetic */ AndroidComposeView f19327c;

        /* compiled from: AndroidComposeView.android.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/node/LayoutNode;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/node/LayoutNode;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: androidx.compose.ui.platform.AndroidComposeView$d$a */
        public static final class a extends Lambda implements Function1<LayoutNode, Boolean> {

            /* renamed from: d */
            public static final a f19328d = new a();

            public a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(@NotNull LayoutNode layoutNode) {
                return Boolean.valueOf(layoutNode.getNodes().m185352r(C59293p0.m185387a(8)));
            }
        }

        public C3392d(LayoutNode layoutNode, AndroidComposeView androidComposeView) {
            this.f19326b = layoutNode;
            this.f19327c = androidComposeView;
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x003e  */
        @Override // p423m3.C46013a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onInitializeAccessibilityNodeInfo(@org.jetbrains.annotations.NotNull android.view.View r5, @org.jetbrains.annotations.NotNull p438n3.C53645j r6) {
            /*
                r4 = this;
                super.onInitializeAccessibilityNodeInfo(r5, r6)
                androidx.compose.ui.platform.AndroidComposeView r5 = androidx.compose.p019ui.platform.AndroidComposeView.this
                androidx.compose.ui.platform.v r5 = androidx.compose.p019ui.platform.AndroidComposeView.m14724H(r5)
                boolean r5 = r5.m15298a0()
                if (r5 == 0) goto L13
                r5 = 0
                r6.m168168U0(r5)
            L13:
                androidx.compose.ui.node.LayoutNode r5 = r4.f19326b
                androidx.compose.ui.platform.AndroidComposeView$d$a r0 = androidx.compose.p019ui.platform.AndroidComposeView.C3392d.a.f19328d
                androidx.compose.ui.node.LayoutNode r5 = p659v1.C77030o.m241537f(r5, r0)
                if (r5 == 0) goto L26
                int r5 = r5.getSemanticsId()
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                goto L27
            L26:
                r5 = 0
            L27:
                r0 = -1
                if (r5 == 0) goto L3e
                androidx.compose.ui.platform.AndroidComposeView r1 = androidx.compose.p019ui.platform.AndroidComposeView.this
                v1.p r1 = r1.getSemanticsOwner()
                v1.n r1 = r1.m241541a()
                int r1 = r1.getId()
                int r2 = r5.intValue()
                if (r2 != r1) goto L42
            L3e:
                java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            L42:
                androidx.compose.ui.platform.AndroidComposeView r1 = r4.f19327c
                int r5 = r5.intValue()
                r6.m168135D0(r1, r5)
                androidx.compose.ui.node.LayoutNode r5 = r4.f19326b
                int r5 = r5.getSemanticsId()
                androidx.compose.ui.platform.AndroidComposeView r1 = androidx.compose.p019ui.platform.AndroidComposeView.this
                androidx.compose.ui.platform.v r1 = androidx.compose.p019ui.platform.AndroidComposeView.m14724H(r1)
                androidx.collection.c0 r1 = r1.getIdToBeforeMap()
                int r1 = r1.m6121e(r5, r0)
                if (r1 == r0) goto L89
                androidx.compose.ui.platform.AndroidComposeView r2 = androidx.compose.p019ui.platform.AndroidComposeView.this
                androidx.compose.ui.platform.AndroidViewsHandler r2 = r2.getAndroidViewsHandler$ui_release()
                android.view.View r2 = androidx.compose.p019ui.platform.C3504n2.m15173h(r2, r1)
                if (r2 == 0) goto L71
                r6.m168163R0(r2)
                goto L76
            L71:
                androidx.compose.ui.platform.AndroidComposeView r2 = r4.f19327c
                r6.m168165S0(r2, r1)
            L76:
                androidx.compose.ui.platform.AndroidComposeView r1 = androidx.compose.p019ui.platform.AndroidComposeView.this
                android.view.accessibility.AccessibilityNodeInfo r2 = r6.m168169V0()
                androidx.compose.ui.platform.AndroidComposeView r3 = androidx.compose.p019ui.platform.AndroidComposeView.this
                androidx.compose.ui.platform.v r3 = androidx.compose.p019ui.platform.AndroidComposeView.m14724H(r3)
                java.lang.String r3 = r3.getExtraDataTestTraversalBeforeVal()
                androidx.compose.p019ui.platform.AndroidComposeView.m14721E(r1, r5, r2, r3)
            L89:
                androidx.compose.ui.platform.AndroidComposeView r1 = androidx.compose.p019ui.platform.AndroidComposeView.this
                androidx.compose.ui.platform.v r1 = androidx.compose.p019ui.platform.AndroidComposeView.m14724H(r1)
                androidx.collection.c0 r1 = r1.getIdToAfterMap()
                int r1 = r1.m6121e(r5, r0)
                if (r1 == r0) goto Lc1
                androidx.compose.ui.platform.AndroidComposeView r0 = androidx.compose.p019ui.platform.AndroidComposeView.this
                androidx.compose.ui.platform.AndroidViewsHandler r0 = r0.getAndroidViewsHandler$ui_release()
                android.view.View r0 = androidx.compose.p019ui.platform.C3504n2.m15173h(r0, r1)
                if (r0 == 0) goto La9
                r6.m168159P0(r0)
                goto Lae
            La9:
                androidx.compose.ui.platform.AndroidComposeView r0 = r4.f19327c
                r6.m168161Q0(r0, r1)
            Lae:
                androidx.compose.ui.platform.AndroidComposeView r0 = androidx.compose.p019ui.platform.AndroidComposeView.this
                android.view.accessibility.AccessibilityNodeInfo r6 = r6.m168169V0()
                androidx.compose.ui.platform.AndroidComposeView r4 = androidx.compose.p019ui.platform.AndroidComposeView.this
                androidx.compose.ui.platform.v r4 = androidx.compose.p019ui.platform.AndroidComposeView.m14724H(r4)
                java.lang.String r4 = r4.getExtraDataTestTraversalAfterVal()
                androidx.compose.p019ui.platform.AndroidComposeView.m14721E(r0, r5, r6, r4)
            Lc1:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.platform.AndroidComposeView.C3392d.onInitializeAccessibilityNodeInfo(android.view.View, n3.j):void");
        }
    }

    /* compiled from: AndroidComposeView.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.AndroidComposeView$f */
    public /* synthetic */ class C3394f extends FunctionReferenceImpl implements Function0<C67013b> {
        public C3394f(Object obj) {
            super(0, obj, C3477i0.class, "getContentCaptureSessionCompat", "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/platform/coreshims/ContentCaptureSessionCompat;", 1);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final C67013b invoke() {
            return C3477i0.m15058f((View) this.receiver);
        }
    }

    /* compiled from: AndroidComposeView.android.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.AndroidComposeView$g */
    public static final class C3395g extends Lambda implements Function0<Boolean> {

        /* renamed from: e */
        public final /* synthetic */ KeyEvent f19331e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3395g(KeyEvent keyEvent) {
            super(0);
            this.f19331e = keyEvent;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            return Boolean.valueOf(AndroidComposeView.super.dispatchKeyEvent(this.f19331e));
        }
    }

    /* compiled from: AndroidComposeView.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.AndroidComposeView$h */
    public /* synthetic */ class C3396h extends FunctionReferenceImpl implements Function3<C7335h, C21067m, Function1<? super InterfaceC26244f, ? extends Unit>, Boolean> {
        public C3396h(Object obj) {
            super(3, obj, AndroidComposeView.class, "startDrag", "startDrag-12SF9DM(Landroidx/compose/ui/draganddrop/DragAndDropTransferData;JLkotlin/jvm/functions/Function1;)Z", 0);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Boolean invoke(C7335h c7335h, C21067m c21067m, Function1<? super InterfaceC26244f, ? extends Unit> function1) {
            return m14797r(c7335h, c21067m.getPackedValue(), function1);
        }

        @NotNull
        /* renamed from: r */
        public final Boolean m14797r(@NotNull C7335h c7335h, long j14, @NotNull Function1<? super InterfaceC26244f, Unit> function1) {
            return Boolean.valueOf(((AndroidComposeView) this.receiver).m14758Q0(c7335h, j14, function1));
        }
    }

    /* compiled from: AndroidComposeView.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.AndroidComposeView$i */
    public /* synthetic */ class C3397i extends FunctionReferenceImpl implements Function1<Function0<? extends Unit>, Unit> {
        public C3397i(Object obj) {
            super(1, obj, AndroidComposeView.class, "registerOnEndApplyChangesListener", "registerOnEndApplyChangesListener(Lkotlin/jvm/functions/Function0;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Function0<? extends Unit> function0) {
            m14798r(function0);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m14798r(@NotNull Function0<Unit> function0) {
            ((AndroidComposeView) this.receiver).mo14714x(function0);
        }
    }

    /* compiled from: AndroidComposeView.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.AndroidComposeView$j */
    public /* synthetic */ class C3398j extends FunctionReferenceImpl implements Function2<C3111e, C21063i, Boolean> {
        public C3398j(Object obj) {
            super(2, obj, AndroidComposeView.class, "onRequestFocusForOwner", "onRequestFocusForOwner-7o62pno(Landroidx/compose/ui/focus/FocusDirection;Landroidx/compose/ui/geometry/Rect;)Z", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        @NotNull
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(C3111e c3111e, C21063i c21063i) {
            return Boolean.valueOf(((AndroidComposeView) this.receiver).m14747B0(c3111e, c21063i));
        }
    }

    /* compiled from: AndroidComposeView.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.AndroidComposeView$k */
    public /* synthetic */ class C3399k extends FunctionReferenceImpl implements Function1<C3111e, Boolean> {
        public C3399k(Object obj) {
            super(1, obj, AndroidComposeView.class, "onMoveFocusInChildren", "onMoveFocusInChildren-3ESFkO8(I)Z", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(C3111e c3111e) {
            return m14800r(c3111e.getValue());
        }

        @NotNull
        /* renamed from: r */
        public final Boolean m14800r(int i14) {
            return Boolean.valueOf(((AndroidComposeView) this.receiver).m14746A0(i14));
        }
    }

    /* compiled from: AndroidComposeView.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.AndroidComposeView$l */
    public /* synthetic */ class C3400l extends FunctionReferenceImpl implements Function0<Unit> {
        public C3400l(Object obj) {
            super(0, obj, AndroidComposeView.class, "onClearFocusForOwner", "onClearFocusForOwner()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((AndroidComposeView) this.receiver).m14787y0();
        }
    }

    /* compiled from: AndroidComposeView.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.AndroidComposeView$m */
    public /* synthetic */ class C3401m extends FunctionReferenceImpl implements Function0<C21063i> {
        public C3401m(Object obj) {
            super(0, obj, AndroidComposeView.class, "onFetchFocusRect", "onFetchFocusRect()Landroidx/compose/ui/geometry/Rect;", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final C21063i invoke() {
            return ((AndroidComposeView) this.receiver).m14788z0();
        }
    }

    /* compiled from: AndroidComposeView.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/focus/FocusTargetNode;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/focus/FocusTargetNode;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.AndroidComposeView$o */
    public static final class C3403o extends Lambda implements Function1<FocusTargetNode, Boolean> {

        /* renamed from: d */
        public static final C3403o f19332d = new C3403o();

        public C3403o() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull FocusTargetNode focusTargetNode) {
            return Boolean.TRUE;
        }
    }

    /* compiled from: AndroidComposeView.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/input/key/c;", "keyEvent", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/KeyEvent;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.ui.platform.AndroidComposeView$p */
    public static final class C3404p extends Lambda implements Function1<C3253c, Boolean> {

        /* compiled from: AndroidComposeView.android.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/focus/FocusTargetNode;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/focus/FocusTargetNode;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.ui.platform.AndroidComposeView$p$a */
        public static final class a extends Lambda implements Function1<FocusTargetNode, Boolean> {

            /* renamed from: d */
            public final /* synthetic */ C3111e f19334d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C3111e c3111e) {
                super(1);
                this.f19334d = c3111e;
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(@NotNull FocusTargetNode focusTargetNode) {
                Boolean boolM13019l = C3126l0.m13019l(focusTargetNode, this.f19334d.getValue());
                return Boolean.valueOf(boolM13019l != null ? boolM13019l.booleanValue() : true);
            }
        }

        /* compiled from: AndroidComposeView.android.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/focus/FocusTargetNode;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/focus/FocusTargetNode;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.ui.platform.AndroidComposeView$p$b */
        public static final class b extends Lambda implements Function1<FocusTargetNode, Boolean> {

            /* renamed from: d */
            public final /* synthetic */ C3111e f19335d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C3111e c3111e) {
                super(1);
                this.f19335d = c3111e;
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(@NotNull FocusTargetNode focusTargetNode) {
                Boolean boolM13019l = C3126l0.m13019l(focusTargetNode, this.f19335d.getValue());
                return Boolean.valueOf(boolM13019l != null ? boolM13019l.booleanValue() : true);
            }
        }

        public C3404p() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Boolean m14803a(@NotNull KeyEvent keyEvent) {
            C3111e c3111eM14772i0 = AndroidComposeView.this.m14772i0(keyEvent);
            if (c3111eM14772i0 == null || !C3254d.m13819e(C3255e.m13824b(keyEvent), C3254d.INSTANCE.m13820a())) {
                return Boolean.FALSE;
            }
            C21063i c21063iM14788z0 = AndroidComposeView.this.m14788z0();
            Boolean boolMo12888a = AndroidComposeView.this.getFocusOwner().mo12888a(c3111eM14772i0.getValue(), c21063iM14788z0, new b(c3111eM14772i0));
            if (boolMo12888a != null ? boolMo12888a.booleanValue() : true) {
                return Boolean.TRUE;
            }
            if (!C3135q.m13066a(c3111eM14772i0.getValue())) {
                return Boolean.FALSE;
            }
            Integer numM12988c = C3123k.m12988c(c3111eM14772i0.getValue());
            if (numM12988c == null) {
                throw new IllegalStateException("Invalid focus direction");
            }
            int iIntValue = numM12988c.intValue();
            Rect rectM13551a = c21063iM14788z0 != null ? C3217r1.m13551a(c21063iM14788z0) : null;
            if (rectM13551a == null) {
                throw new IllegalStateException("Invalid rect");
            }
            View viewM14771h0 = AndroidComposeView.this.m14771h0(iIntValue);
            if (Intrinsics.m123810e(viewM14771h0, AndroidComposeView.this)) {
                viewM14771h0 = null;
            }
            if (viewM14771h0 != null && C3123k.m12987b(viewM14771h0, Integer.valueOf(iIntValue), rectM13551a)) {
                return Boolean.TRUE;
            }
            if (!AndroidComposeView.this.getFocusOwner().mo12892g(false, true, false, c3111eM14772i0.getValue())) {
                return Boolean.TRUE;
            }
            Boolean boolMo12888a2 = AndroidComposeView.this.getFocusOwner().mo12888a(c3111eM14772i0.getValue(), null, new a(c3111eM14772i0));
            return Boolean.valueOf(boolMo12888a2 != null ? boolMo12888a2.booleanValue() : true);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(C3253c c3253c) {
            return m14803a(c3253c.getNativeKeyEvent());
        }
    }

    /* compiled from: AndroidComposeView.android.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\b\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007¨\u0006\t"}, m122960d2 = {"androidx/compose/ui/platform/AndroidComposeView$q", "Lm1/u;", "Lm1/s;", "value", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lm1/s;)V", "Lm1/s;", "currentIcon", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.AndroidComposeView$q */
    public static final class C3405q implements InterfaceC45880u {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public InterfaceC45878s currentIcon = InterfaceC45878s.INSTANCE.m144553a();

        public C3405q() {
        }

        @Override // p421m1.InterfaceC45880u
        /* renamed from: a */
        public void mo14806a(InterfaceC45878s value) {
            if (value == null) {
                value = InterfaceC45878s.INSTANCE.m144553a();
            }
            this.currentIcon = value;
            C3467g0.f19538a.m15048a(AndroidComposeView.this, value);
        }
    }

    /* compiled from: AndroidComposeView.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.AndroidComposeView$r */
    public static final class C3406r extends Lambda implements Function0<Unit> {

        /* renamed from: e */
        public final /* synthetic */ AndroidViewHolder f19339e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3406r(AndroidViewHolder androidViewHolder) {
            super(0);
            this.f19339e = androidViewHolder;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AndroidComposeView.this.getAndroidViewsHandler$ui_release().removeViewInLayout(this.f19339e);
            HashMap<LayoutNode, AndroidViewHolder> layoutNodeToHolder = AndroidComposeView.this.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder();
            TypeIntrinsics.m123875d(layoutNodeToHolder).remove(AndroidComposeView.this.getAndroidViewsHandler$ui_release().getHolderToLayoutNode().remove(this.f19339e));
            this.f19339e.setImportantForAccessibility(0);
        }
    }

    /* compiled from: AndroidComposeView.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/focus/FocusTargetNode;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/focus/FocusTargetNode;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.AndroidComposeView$s */
    public static final class C3407s extends Lambda implements Function1<FocusTargetNode, Boolean> {

        /* renamed from: d */
        public final /* synthetic */ int f19340d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3407s(int i14) {
            super(1);
            this.f19340d = i14;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull FocusTargetNode focusTargetNode) {
            Boolean boolM13019l = C3126l0.m13019l(focusTargetNode, this.f19340d);
            return Boolean.valueOf(boolM13019l != null ? boolM13019l.booleanValue() : false);
        }
    }

    /* compiled from: AndroidComposeView.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.AndroidComposeView$t */
    public static final class C3408t extends Lambda implements Function0<Unit> {
        public C3408t() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            MotionEvent motionEvent = AndroidComposeView.this.previousMotionEvent;
            if (motionEvent != null) {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 7 || actionMasked == 9) {
                    AndroidComposeView.this.relayoutTime = SystemClock.uptimeMillis();
                    AndroidComposeView androidComposeView = AndroidComposeView.this;
                    androidComposeView.post(androidComposeView.resendMotionEventRunnable);
                }
            }
        }
    }

    /* compiled from: AndroidComposeView.android.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"androidx/compose/ui/platform/AndroidComposeView$u", "Ljava/lang/Runnable;", "", "run", "()V", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.AndroidComposeView$u */
    public static final class RunnableC3409u implements Runnable {
        public RunnableC3409u() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AndroidComposeView.this.removeCallbacks(this);
            MotionEvent motionEvent = AndroidComposeView.this.previousMotionEvent;
            if (motionEvent != null) {
                boolean z14 = motionEvent.getToolType(0) == 3;
                int actionMasked = motionEvent.getActionMasked();
                if (z14) {
                    if (actionMasked == 10 || actionMasked == 1) {
                        return;
                    }
                } else if (actionMasked == 1) {
                    return;
                }
                int i14 = 7;
                if (actionMasked != 7 && actionMasked != 9) {
                    i14 = 2;
                }
                AndroidComposeView androidComposeView = AndroidComposeView.this;
                androidComposeView.m14757O0(motionEvent, i14, androidComposeView.relayoutTime, false);
            }
        }
    }

    /* compiled from: AndroidComposeView.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/input/rotary/d;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/input/rotary/d;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.AndroidComposeView$v */
    public static final class C3410v extends Lambda implements Function1<RotaryScrollEvent, Boolean> {

        /* renamed from: d */
        public static final C3410v f19343d = new C3410v();

        public C3410v() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull RotaryScrollEvent rotaryScrollEvent) {
            return Boolean.FALSE;
        }
    }

    /* compiled from: AndroidComposeView.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lkotlin/Function0;", "", "command", "g", "(Lkotlin/jvm/functions/Function0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.AndroidComposeView$w */
    public static final class C3411w extends Lambda implements Function1<Function0<? extends Unit>, Unit> {
        public C3411w() {
            super(1);
        }

        /* renamed from: h */
        public static final void m14810h(Function0 function0) {
            function0.invoke();
        }

        /* renamed from: g */
        public final void m14811g(@NotNull final Function0<Unit> function0) {
            Handler handler = AndroidComposeView.this.getHandler();
            if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                function0.invoke();
                return;
            }
            Handler handler2 = AndroidComposeView.this.getHandler();
            if (handler2 != null) {
                handler2.post(new Runnable() { // from class: androidx.compose.ui.platform.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        AndroidComposeView.C3411w.m14810h(function0);
                    }
                });
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Function0<? extends Unit> function0) {
            m14811g(function0);
            return Unit.f159932a;
        }
    }

    /* compiled from: AndroidComposeView.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.ui.platform.AndroidComposeView", m123675f = "AndroidComposeView.android.kt", m123676l = {592}, m123677m = "textInputSession")
    /* renamed from: androidx.compose.ui.platform.AndroidComposeView$x */
    public static final class C3412x extends ContinuationImpl {

        /* renamed from: d */
        public /* synthetic */ Object f19345d;

        /* renamed from: f */
        public int f19347f;

        public C3412x(Continuation<? super C3412x> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f19345d = obj;
            this.f19347f |= Integer.MIN_VALUE;
            return AndroidComposeView.this.mo14711u(null, this);
        }
    }

    /* compiled from: AndroidComposeView.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lxv3/o0;", "it", "Landroidx/compose/ui/platform/k0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lxv3/o0;)Landroidx/compose/ui/platform/k0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.AndroidComposeView$y */
    public static final class C3413y extends Lambda implements Function1<InterfaceC84103o0, C3487k0> {
        public C3413y() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C3487k0 invoke(@NotNull InterfaceC84103o0 interfaceC84103o0) {
            AndroidComposeView androidComposeView = AndroidComposeView.this;
            return new C3487k0(androidComposeView, androidComposeView.getTextInputService(), interfaceC84103o0);
        }
    }

    /* compiled from: AndroidComposeView.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/platform/AndroidComposeView$b;", "g", "()Landroidx/compose/ui/platform/AndroidComposeView$b;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.AndroidComposeView$z */
    public static final class C3414z extends Lambda implements Function0<C3390b> {
        public C3414z() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C3390b invoke() {
            return AndroidComposeView.this.get_viewTreeOwners();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidComposeView(@NotNull Context context, @NotNull CoroutineContext coroutineContext) {
        super(context);
        C21061g.Companion companion = C21061g.INSTANCE;
        this.lastDownPointerPosition = companion.m61907b();
        this.superclassInitComplete = true;
        Object[] objArr = 0;
        this.sharedDrawScope = new C59255c0(0 == true ? 1 : 0, 1, 0 == true ? 1 : 0);
        this.density = C53493s2.m167623j(C42752a.m134715a(context), C53493s2.m167630q());
        C77021f c77021f = new C77021f();
        this.rootSemanticsNode = c77021f;
        EmptySemanticsElement emptySemanticsElement = new EmptySemanticsElement(c77021f);
        this.semanticsModifier = emptySemanticsElement;
        this.focusOwner = new FocusOwnerImpl(new C3397i(this), new C3398j(this), new C3399k(this), new C3400l(this), new C3401m(this), new MutablePropertyReference0Impl(this) { // from class: androidx.compose.ui.platform.AndroidComposeView.n
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((AndroidComposeView) this.receiver).getLayoutDirection();
            }
        });
        DragAndDropModifierOnDragListener dragAndDropModifierOnDragListener = new DragAndDropModifierOnDragListener(new C3396h(this));
        this.dragAndDropModifierOnDragListener = dragAndDropModifierOnDragListener;
        this.coroutineContext = coroutineContext;
        this.dragAndDropManager = dragAndDropModifierOnDragListener;
        this._windowInfo = new C3490k3();
        Modifier.Companion companion2 = Modifier.INSTANCE;
        Modifier modifierM13829a = C3256f.m13829a(companion2, new C3404p());
        this.keyInputModifier = modifierM13829a;
        Modifier modifierM13881a = C3269a.m13881a(companion2, C3410v.f19343d);
        this.rotaryInputModifier = modifierM13881a;
        this.canvasHolder = new C3166e0();
        LayoutNode layoutNode = new LayoutNode(false, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        layoutNode.mo14277g(RootMeasurePolicy.f18767b);
        layoutNode.mo14267c(getDensity());
        layoutNode.mo14280h(companion2.then(emptySemanticsElement).then(modifierM13881a).then(modifierM13829a).then(getFocusOwner().getModifier()).then(dragAndDropModifierOnDragListener.getModifier()));
        this.root = layoutNode;
        this.rootForTest = this;
        this.semanticsOwner = new C77031p(getRoot(), c77021f);
        C3537v c3537v = new C3537v(this);
        this.composeAccessibilityDelegate = c3537v;
        this.contentCaptureManager = new ViewOnAttachStateChangeListenerC5839b(this, new C3394f(this));
        this.accessibilityManager = new C3476i(context);
        this.graphicsContext = C3173g.m13298a(this);
        this.autofillTree = new C0100i();
        this.dirtyLayers = new ArrayList();
        this.motionEventAdapter = new C45858h();
        this.pointerInputEventProcessor = new C45847b0(getRoot());
        this.configurationChangeObserver = C3393e.f19329d;
        this._autofill = m14762Z() ? new C0092a(this, getAutofillTree()) : null;
        this.clipboardManager = new C3481j(context);
        this.snapshotObserver = new C59311y0(new C3411w());
        this.measureAndLayoutDelegate = new C3384j(getRoot());
        this.viewConfiguration = new C3517q0(ViewConfiguration.get(context));
        this.globalPosition = C42766o.m134819a(Integer.MAX_VALUE, Integer.MAX_VALUE);
        this.tmpPositionArray = new int[]{0, 0};
        this.tmpMatrix = C3171f1.m13282c(null, 1, null);
        this.viewToWindowMatrix = C3171f1.m13282c(null, 1, null);
        this.windowToViewMatrix = C3171f1.m13282c(null, 1, null);
        this.lastMatrixRecalculationAnimationTime = -1L;
        this.windowPosition = companion.m61906a();
        this.isRenderNodeCompatible = true;
        this._viewTreeOwners = C53513x2.m167685f(null, null, 2, null);
        this.viewTreeOwners = C53493s2.m167617d(new C3414z());
        this.globalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: androidx.compose.ui.platform.m
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                AndroidComposeView.m14745k0(this.f19646d);
            }
        };
        this.scrollChangedListener = new ViewTreeObserver.OnScrollChangedListener() { // from class: androidx.compose.ui.platform.n
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                AndroidComposeView.m14730L0(this.f19671d);
            }
        };
        this.touchModeChangeListener = new ViewTreeObserver.OnTouchModeChangeListener() { // from class: androidx.compose.ui.platform.o
            @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
            public final void onTouchModeChanged(boolean z14) {
                AndroidComposeView.m14739R0(this.f19682d, z14);
            }
        };
        C21180u0 c21180u0 = new C21180u0(getView(), this);
        this.legacyTextInputServiceAndroid = c21180u0;
        this.textInputService = new C21176s0(C3477i0.m15059g().invoke(c21180u0));
        this.textInputSessionMutex = C3273j.m13886a();
        this.softwareKeyboardController = new C3458e1(getTextInputService());
        this.fontLoader = new C3482j0(context);
        this.fontFamilyResolver = C53493s2.m167623j(C7410r.m31146a(context), C53493s2.m167630q());
        this.currentFontWeightAdjustment = m14773j0(context.getResources().getConfiguration());
        EnumC42771t enumC42771tM12990e = C3123k.m12990e(context.getResources().getConfiguration().getLayoutDirection());
        this.layoutDirection = C53513x2.m167685f(enumC42771tM12990e == null ? EnumC42771t.Ltr : enumC42771tM12990e, null, 2, null);
        this.hapticFeedBack = new C38597c(this);
        this._inputModeManager = new C42630c(isInTouchMode() ? C42628a.INSTANCE.m134313b() : C42628a.INSTANCE.m134312a(), new C3391c(), objArr == true ? 1 : 0);
        this.modifierLocalManager = new C3360e(this);
        this.textToolbar = new C3492l0(this);
        this.layerCache = new C3480i3<>();
        this.endApplyChangesListeners = new C59138b<>(new Function0[16], 0);
        this.resendMotionEventRunnable = new RunnableC3409u();
        this.sendHoverExitEvent = new Runnable() { // from class: androidx.compose.ui.platform.p
            @Override // java.lang.Runnable
            public final void run() {
                AndroidComposeView.m14732M0(this.f19727d);
            }
        };
        this.resendMotionEventOnLayout = new C3408t();
        int i14 = Build.VERSION.SDK_INT;
        this.matrixToWindow = new C3542w0();
        addOnAttachStateChangeListener(this.contentCaptureManager);
        setWillNotDraw(false);
        setFocusable(true);
        C3472h0.f19541a.m15051a(this, 1, false);
        setFocusableInTouchMode(true);
        setClipChildren(false);
        C46023c1.m145021n0(this, c3537v);
        Function1<InterfaceC3475h3, Unit> function1M15052a = InterfaceC3475h3.INSTANCE.m15052a();
        if (function1M15052a != null) {
            function1M15052a.invoke(this);
        }
        setOnDragListener(dragAndDropModifierOnDragListener);
        getRoot().m14306s(this);
        C3553z.f19899a.m15389a(this);
        this.scrollCapture = i14 >= 31 ? new C74640k() : null;
        this.pointerIconService = new C3405q();
    }

    /* renamed from: K0 */
    public static /* synthetic */ void m14728K0(AndroidComposeView androidComposeView, LayoutNode layoutNode, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            layoutNode = null;
        }
        androidComposeView.m14755J0(layoutNode);
    }

    /* renamed from: L0 */
    public static final void m14730L0(AndroidComposeView androidComposeView) {
        androidComposeView.m14759S0();
    }

    /* renamed from: M0 */
    public static final void m14732M0(AndroidComposeView androidComposeView) {
        androidComposeView.hoverExitReceived = false;
        MotionEvent motionEvent = androidComposeView.previousMotionEvent;
        Intrinsics.m123812g(motionEvent);
        if (motionEvent.getActionMasked() != 10) {
            throw new IllegalStateException("The ACTION_HOVER_EXIT event was not cleared.");
        }
        androidComposeView.m14756N0(motionEvent);
    }

    /* renamed from: P0 */
    public static /* synthetic */ void m14736P0(AndroidComposeView androidComposeView, MotionEvent motionEvent, int i14, long j14, boolean z14, int i15, Object obj) {
        if ((i15 & 8) != 0) {
            z14 = true;
        }
        androidComposeView.m14757O0(motionEvent, i14, j14, z14);
    }

    /* renamed from: R0 */
    public static final void m14739R0(AndroidComposeView androidComposeView, boolean z14) {
        androidComposeView._inputModeManager.m134315b(z14 ? C42628a.INSTANCE.m134313b() : C42628a.INSTANCE.m134312a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final C3390b get_viewTreeOwners() {
        return (C3390b) this._viewTreeOwners.getValue();
    }

    /* renamed from: k0 */
    public static final void m14745k0(AndroidComposeView androidComposeView) {
        androidComposeView.m14759S0();
    }

    private void setDensity(InterfaceC42755d interfaceC42755d) {
        this.density.setValue(interfaceC42755d);
    }

    private void setFontFamilyResolver(AbstractC7402n.b bVar) {
        this.fontFamilyResolver.setValue(bVar);
    }

    private void setLayoutDirection(EnumC42771t enumC42771t) {
        this.layoutDirection.setValue(enumC42771t);
    }

    private final void set_viewTreeOwners(C3390b c3390b) {
        this._viewTreeOwners.setValue(c3390b);
    }

    /* renamed from: A0 */
    public final boolean m14746A0(int focusDirection) {
        C3111e.Companion companion = C3111e.INSTANCE;
        if (C3111e.m12953l(focusDirection, companion.m12958b()) || C3111e.m12953l(focusDirection, companion.m12959c())) {
            return false;
        }
        Integer numM12988c = C3123k.m12988c(focusDirection);
        if (numM12988c == null) {
            throw new IllegalStateException("Invalid focus direction");
        }
        int iIntValue = numM12988c.intValue();
        C21063i c21063iM14788z0 = m14788z0();
        Rect rectM13551a = c21063iM14788z0 != null ? C3217r1.m13551a(c21063iM14788z0) : null;
        FocusFinder focusFinder = FocusFinder.getInstance();
        View viewFindNextFocus = rectM13551a == null ? focusFinder.findNextFocus(this, findFocus(), iIntValue) : focusFinder.findNextFocusFromRect(this, rectM13551a, iIntValue);
        if (viewFindNextFocus != null) {
            return C3123k.m12987b(viewFindNextFocus, Integer.valueOf(iIntValue), rectM13551a);
        }
        return false;
    }

    /* renamed from: B0 */
    public final boolean m14747B0(C3111e focusDirection, C21063i previouslyFocusedRect) {
        Integer numM12988c;
        if (isFocused() || hasFocus()) {
            return true;
        }
        return super.requestFocus((focusDirection == null || (numM12988c = C3123k.m12988c(focusDirection.getValue())) == null) ? 130 : numM12988c.intValue(), previouslyFocusedRect != null ? C3217r1.m13551a(previouslyFocusedRect) : null);
    }

    /* renamed from: C0 */
    public final long m14748C0(int a14, int b14) {
        return ULong.m123039b(ULong.m123039b(ULong.m123039b(a14) << 32) | ULong.m123039b(b14));
    }

    /* renamed from: D0 */
    public final void m14749D0() {
        if (this.forceUseMatrixCache) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (jCurrentAnimationTimeMillis != this.lastMatrixRecalculationAnimationTime) {
            this.lastMatrixRecalculationAnimationTime = jCurrentAnimationTimeMillis;
            m14751F0();
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            view.getLocationOnScreen(this.tmpPositionArray);
            int[] iArr = this.tmpPositionArray;
            float f14 = iArr[0];
            float f15 = iArr[1];
            view.getLocationInWindow(iArr);
            int[] iArr2 = this.tmpPositionArray;
            this.windowPosition = C21062h.m61909a(f14 - iArr2[0], f15 - iArr2[1]);
        }
    }

    /* renamed from: E0 */
    public final void m14750E0(MotionEvent motionEvent) {
        this.lastMatrixRecalculationAnimationTime = AnimationUtils.currentAnimationTimeMillis();
        m14751F0();
        long jM13285f = C3171f1.m13285f(this.viewToWindowMatrix, C21062h.m61909a(motionEvent.getX(), motionEvent.getY()));
        this.windowPosition = C21062h.m61909a(motionEvent.getRawX() - C21061g.m61896m(jM13285f), motionEvent.getRawY() - C21061g.m61897n(jM13285f));
    }

    /* renamed from: F0 */
    public final void m14751F0() {
        this.matrixToWindow.mo15341a(this, this.viewToWindowMatrix);
        C3531t1.m15221a(this.viewToWindowMatrix, this.windowToViewMatrix);
    }

    /* renamed from: G0 */
    public final boolean m14752G0(@NotNull InterfaceC59307w0 layer) {
        if (this.viewLayersContainer != null) {
            ViewLayer.INSTANCE.m14871b();
        }
        this.layerCache.m15074c(layer);
        return true;
    }

    /* renamed from: H0 */
    public final void m14753H0(@NotNull AndroidViewHolder view) {
        mo14714x(new C3406r(view));
    }

    /* renamed from: I0 */
    public final void m14754I0() {
        this.observationClearRequested = true;
    }

    /* renamed from: J0 */
    public final void m14755J0(LayoutNode nodeToRemeasure) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (nodeToRemeasure != null) {
            while (nodeToRemeasure != null && nodeToRemeasure.m14281h0() == LayoutNode.EnumC3371e.InMeasureBlock && m14765c0(nodeToRemeasure)) {
                nodeToRemeasure = nodeToRemeasure.m14301q0();
            }
            if (nodeToRemeasure == getRoot()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    /* renamed from: N0 */
    public final int m14756N0(MotionEvent motionEvent) {
        PointerInputEventData pointerInputEventData;
        if (this.keyboardModifiersRequireUpdate) {
            this.keyboardModifiersRequireUpdate = false;
            this._windowInfo.m15120b(C45859h0.m144435b(motionEvent.getMetaState()));
        }
        C45885z c45885zM144428c = this.motionEventAdapter.m144428c(motionEvent, this);
        if (c45885zM144428c == null) {
            this.pointerInputEventProcessor.m144388c();
            return C45849c0.m144398a(false, false);
        }
        List<PointerInputEventData> listM144591b = c45885zM144428c.m144591b();
        int size = listM144591b.size() - 1;
        if (size >= 0) {
            while (true) {
                int i14 = size - 1;
                pointerInputEventData = listM144591b.get(size);
                if (pointerInputEventData.getDown()) {
                    break;
                }
                if (i14 < 0) {
                    break;
                }
                size = i14;
            }
            pointerInputEventData = null;
        } else {
            pointerInputEventData = null;
        }
        PointerInputEventData pointerInputEventData2 = pointerInputEventData;
        if (pointerInputEventData2 != null) {
            this.lastDownPointerPosition = pointerInputEventData2.getPosition();
        }
        int iM144387b = this.pointerInputEventProcessor.m144387b(c45885zM144428c, this, m14783u0(motionEvent));
        int actionMasked = motionEvent.getActionMasked();
        if ((actionMasked == 0 || actionMasked == 5) && !C45865k0.m144471c(iM144387b)) {
            this.motionEventAdapter.m144430e(motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return iM144387b;
    }

    /* renamed from: O0 */
    public final void m14757O0(MotionEvent motionEvent, int action, long eventTime, boolean forceHover) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                actionIndex = motionEvent.getActionIndex();
            }
        } else if (action != 9 && action != 10) {
            actionIndex = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (actionIndex >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i14 = 0; i14 < pointerCount; i14++) {
            pointerPropertiesArr[i14] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i15 = 0; i15 < pointerCount; i15++) {
            pointerCoordsArr[i15] = new MotionEvent.PointerCoords();
        }
        int i16 = 0;
        while (i16 < pointerCount) {
            int i17 = ((actionIndex < 0 || i16 < actionIndex) ? 0 : 1) + i16;
            motionEvent.getPointerProperties(i17, pointerPropertiesArr[i16]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i16];
            motionEvent.getPointerCoords(i17, pointerCoords);
            long jM14785w0 = m14785w0(C21062h.m61909a(pointerCoords.x, pointerCoords.y));
            pointerCoords.x = C21061g.m61896m(jM14785w0);
            pointerCoords.y = C21061g.m61897n(jM14785w0);
            i16++;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? eventTime : motionEvent.getDownTime(), eventTime, action, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), forceHover ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        C45885z c45885zM144428c = this.motionEventAdapter.m144428c(motionEventObtain, this);
        Intrinsics.m123812g(c45885zM144428c);
        this.pointerInputEventProcessor.m144387b(c45885zM144428c, this, true);
        motionEventObtain.recycle();
    }

    /* renamed from: Q0 */
    public final boolean m14758Q0(C7335h transferData, long decorationSize, Function1<? super InterfaceC26244f, Unit> drawDragDecoration) {
        Resources resources = getContext().getResources();
        return C3437a0.f19436a.m14886a(this, transferData, new C7328a(C42757f.m134755a(resources.getDisplayMetrics().density, resources.getConfiguration().fontScale), decorationSize, drawDragDecoration, null));
    }

    /* renamed from: S0 */
    public final void m14759S0() {
        getLocationOnScreen(this.tmpPositionArray);
        long j14 = this.globalPosition;
        int iM134810j = C42765n.m134810j(j14);
        int iM134811k = C42765n.m134811k(j14);
        int[] iArr = this.tmpPositionArray;
        boolean z14 = false;
        int i14 = iArr[0];
        if (iM134810j != i14 || iM134811k != iArr[1]) {
            this.globalPosition = C42766o.m134819a(i14, iArr[1]);
            if (iM134810j != Integer.MAX_VALUE && iM134811k != Integer.MAX_VALUE) {
                getRoot().getLayoutDelegate().getMeasurePassDelegate().m14510Z1();
                z14 = true;
            }
        }
        this.measureAndLayoutDelegate.m14580c(z14);
    }

    /* renamed from: X */
    public final void m14760X(@NotNull AndroidViewHolder view, @NotNull LayoutNode layoutNode) {
        getAndroidViewsHandler$ui_release().getHolderToLayoutNode().put(view, layoutNode);
        getAndroidViewsHandler$ui_release().addView(view);
        getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().put(layoutNode, view);
        view.setImportantForAccessibility(1);
        C46023c1.m145021n0(view, new C3392d(layoutNode, this));
    }

    /* renamed from: Y */
    public final void m14761Y(int virtualViewId, AccessibilityNodeInfo info, String extraDataKey) {
        int iM6121e;
        if (Intrinsics.m123810e(extraDataKey, this.composeAccessibilityDelegate.getExtraDataTestTraversalBeforeVal())) {
            int iM6121e2 = this.composeAccessibilityDelegate.getIdToBeforeMap().m6121e(virtualViewId, -1);
            if (iM6121e2 != -1) {
                info.getExtras().putInt(extraDataKey, iM6121e2);
                return;
            }
            return;
        }
        if (!Intrinsics.m123810e(extraDataKey, this.composeAccessibilityDelegate.getExtraDataTestTraversalAfterVal()) || (iM6121e = this.composeAccessibilityDelegate.getIdToAfterMap().m6121e(virtualViewId, -1)) == -1) {
            return;
        }
        info.getExtras().putInt(extraDataKey, iM6121e);
    }

    /* renamed from: Z */
    public final boolean m14762Z() {
        return true;
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3387m
    /* renamed from: a */
    public void mo14698a(boolean sendPointerUpdate) {
        Function0<Unit> function0;
        if (this.measureAndLayoutDelegate.m14589m() || this.measureAndLayoutDelegate.m14590n()) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            if (sendPointerUpdate) {
                try {
                    function0 = this.resendMotionEventOnLayout;
                } finally {
                    Trace.endSection();
                }
            } else {
                function0 = null;
            }
            if (this.measureAndLayoutDelegate.m14594r(function0)) {
                requestLayout();
            }
            C3384j.m14569d(this.measureAndLayoutDelegate, false, 1, null);
            m14769f0();
            Unit unit = Unit.f159932a;
        }
    }

    /* renamed from: a0 */
    public final Object m14763a0(@NotNull Continuation<? super Unit> continuation) {
        Object objM15319z = this.composeAccessibilityDelegate.m15319z(continuation);
        return objM15319z == C23268a.m68194g() ? objM15319z : Unit.f159932a;
    }

    @Override // android.view.ViewGroup
    public void addView(View child) {
        addView(child, -1);
    }

    @Override // android.view.View
    public void autofill(@NotNull SparseArray<AutofillValue> values) {
        C0092a c0092a;
        if (!m14762Z() || (c0092a = this._autofill) == null) {
            return;
        }
        C0094c.m263a(c0092a, values);
    }

    /* renamed from: b0 */
    public final Object m14764b0(@NotNull Continuation<? super Unit> continuation) {
        Object objM26423b = this.contentCaptureManager.m26423b(continuation);
        return objM26423b == C23268a.m68194g() ? objM26423b : Unit.f159932a;
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3387m
    /* renamed from: c */
    public void mo14699c(@NotNull LayoutNode layoutNode) {
        this.measureAndLayoutDelegate.m14575E(layoutNode);
        m14728K0(this, null, 1, null);
    }

    /* renamed from: c0 */
    public final boolean m14765c0(LayoutNode layoutNode) {
        if (this.wasMeasuredWithMultipleConstraints) {
            return true;
        }
        LayoutNode layoutNodeM14301q0 = layoutNode.m14301q0();
        return (layoutNodeM14301q0 == null || layoutNodeM14301q0.m14239O()) ? false : true;
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int direction) {
        return this.composeAccessibilityDelegate.m15260A(false, direction, this.lastDownPointerPosition);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int direction) {
        return this.composeAccessibilityDelegate.m15260A(true, direction, this.lastDownPointerPosition);
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3387m
    /* renamed from: d */
    public void mo14700d(@NotNull View view) {
        this.isPendingInteropViewLayoutChangeDispatch = true;
    }

    /* renamed from: d0 */
    public final void m14766d0(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = viewGroup.getChildAt(i14);
            if (childAt instanceof AndroidComposeView) {
                ((AndroidComposeView) childAt).mo14706l();
            } else if (childAt instanceof ViewGroup) {
                m14766d0((ViewGroup) childAt);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(@NotNull Canvas canvas) {
        if (!isAttachedToWindow()) {
            m14778q0(getRoot());
        }
        InterfaceC3387m.m14693b(this, false, 1, null);
        AbstractC84454k.INSTANCE.m265776n();
        this.isDrawingContent = true;
        C3166e0 c3166e0 = this.canvasHolder;
        Canvas canvasM13192B = c3166e0.getAndroidCanvas().getInternalCanvas();
        c3166e0.getAndroidCanvas().m13193C(canvas);
        getRoot().m14321z(c3166e0.getAndroidCanvas(), null);
        c3166e0.getAndroidCanvas().m13193C(canvasM13192B);
        if (!this.dirtyLayers.isEmpty()) {
            int size = this.dirtyLayers.size();
            for (int i14 = 0; i14 < size; i14++) {
                this.dirtyLayers.get(i14).mo14865k();
            }
        }
        if (ViewLayer.INSTANCE.m14871b()) {
            int iSave = canvas.save();
            canvas.clipRect(0.0f, 0.0f, 0.0f, 0.0f);
            super.dispatchDraw(canvas);
            canvas.restoreToCount(iSave);
        }
        this.dirtyLayers.clear();
        this.isDrawingContent = false;
        List<InterfaceC59307w0> list = this.postponedDirtyLayers;
        if (list != null) {
            Intrinsics.m123812g(list);
            this.dirtyLayers.addAll(list);
            list.clear();
        }
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(@NotNull MotionEvent motionEvent) {
        if (this.hoverExitReceived) {
            removeCallbacks(this.sendHoverExitEvent);
            if (motionEvent.getActionMasked() == 8) {
                this.hoverExitReceived = false;
            } else {
                this.sendHoverExitEvent.run();
            }
        }
        return motionEvent.getActionMasked() == 8 ? (m14781s0(motionEvent) || !isAttachedToWindow()) ? super.dispatchGenericMotionEvent(motionEvent) : motionEvent.isFromSource(4194304) ? m14775n0(motionEvent) : C45865k0.m144471c(m14774m0(motionEvent)) : super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchHoverEvent(@NotNull MotionEvent event) {
        if (this.hoverExitReceived) {
            removeCallbacks(this.sendHoverExitEvent);
            this.sendHoverExitEvent.run();
        }
        if (m14781s0(event) || !isAttachedToWindow()) {
            return false;
        }
        this.composeAccessibilityDelegate.m15272G(event);
        int actionMasked = event.getActionMasked();
        if (actionMasked != 7) {
            if (actionMasked == 10 && m14783u0(event)) {
                if (event.getToolType(0) == 3 && event.getButtonState() != 0) {
                    return false;
                }
                MotionEvent motionEvent = this.previousMotionEvent;
                if (motionEvent != null) {
                    motionEvent.recycle();
                }
                this.previousMotionEvent = MotionEvent.obtainNoHistory(event);
                this.hoverExitReceived = true;
                postDelayed(this.sendHoverExitEvent, 8L);
                return false;
            }
        } else if (!m14784v0(event)) {
            return false;
        }
        return C45865k0.m144471c(m14774m0(event));
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(@NotNull KeyEvent event) {
        if (!isFocused()) {
            return getFocusOwner().mo12896k(C3253c.m13810b(event), new C3395g(event));
        }
        this._windowInfo.m15120b(C45859h0.m144435b(event.getMetaState()));
        return InterfaceC3133p.m13044c(getFocusOwner(), C3253c.m13810b(event), null, 2, null) || super.dispatchKeyEvent(event);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEventPreIme(@NotNull KeyEvent event) {
        return (isFocused() && getFocusOwner().mo12890d(C3253c.m13810b(event))) || super.dispatchKeyEventPreIme(event);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideStructure(@NotNull ViewStructure structure) {
        super.dispatchProvideStructure(structure);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(@NotNull MotionEvent motionEvent) {
        if (this.hoverExitReceived) {
            removeCallbacks(this.sendHoverExitEvent);
            MotionEvent motionEvent2 = this.previousMotionEvent;
            Intrinsics.m123812g(motionEvent2);
            if (motionEvent.getActionMasked() != 0 || m14776o0(motionEvent, motionEvent2)) {
                this.sendHoverExitEvent.run();
            } else {
                this.hoverExitReceived = false;
            }
        }
        if (m14781s0(motionEvent) || !isAttachedToWindow()) {
            return false;
        }
        if (motionEvent.getActionMasked() == 2 && !m14784v0(motionEvent)) {
            return false;
        }
        int iM14774m0 = m14774m0(motionEvent);
        if (C45865k0.m144470b(iM14774m0)) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return C45865k0.m144471c(iM14774m0);
    }

    /* renamed from: e0 */
    public final long m14767e0(int measureSpec) {
        int mode = View.MeasureSpec.getMode(measureSpec);
        int size = View.MeasureSpec.getSize(measureSpec);
        if (mode == Integer.MIN_VALUE) {
            return m14748C0(0, size);
        }
        if (mode == 0) {
            return m14748C0(0, Integer.MAX_VALUE);
        }
        if (mode == 1073741824) {
            return m14748C0(size, size);
        }
        throw new IllegalStateException();
    }

    @Override // p421m1.InterfaceC45863j0
    /* renamed from: f */
    public void mo14768f(@NotNull float[] localTransform) {
        m14749D0();
        C3171f1.m13293n(localTransform, this.viewToWindowMatrix);
        C3477i0.m15061i(localTransform, C21061g.m61896m(this.windowPosition), C21061g.m61897n(this.windowPosition), this.tmpMatrix);
    }

    /* renamed from: f0 */
    public final void m14769f0() {
        if (this.isPendingInteropViewLayoutChangeDispatch) {
            getViewTreeObserver().dispatchOnGlobalLayout();
            this.isPendingInteropViewLayoutChangeDispatch = false;
        }
    }

    public final View findViewByAccessibilityIdTraversal(int accessibilityId) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(this, Integer.valueOf(accessibilityId));
            if (objInvoke instanceof View) {
                return (View) objInvoke;
            }
        } catch (NoSuchMethodException unused) {
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View focused, int direction) {
        if (focused != null) {
            C21063i c21063iM12986a = C3123k.m12986a(focused);
            C3111e c3111eM12989d = C3123k.m12989d(direction);
            if (Intrinsics.m123810e(getFocusOwner().mo12888a(c3111eM12989d != null ? c3111eM12989d.getValue() : C3111e.INSTANCE.m12957a(), c21063iM12986a, C3403o.f19332d), Boolean.TRUE)) {
                return this;
            }
        }
        return super.focusSearch(focused, direction);
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3387m
    /* renamed from: g */
    public void mo14701g(@NotNull InterfaceC3387m.b listener) {
        this.measureAndLayoutDelegate.m14600x(listener);
        m14728K0(this, null, 1, null);
    }

    /* renamed from: g0 */
    public final void m14770g0(@NotNull AndroidViewHolder view, @NotNull Canvas canvas) {
        getAndroidViewsHandler$ui_release().m14838a(view, canvas);
    }

    @NotNull
    public final AndroidViewsHandler getAndroidViewsHandler$ui_release() {
        if (this._androidViewsHandler == null) {
            AndroidViewsHandler androidViewsHandler = new AndroidViewsHandler(getContext());
            this._androidViewsHandler = androidViewsHandler;
            addView(androidViewsHandler);
            requestLayout();
        }
        AndroidViewsHandler androidViewsHandler2 = this._androidViewsHandler;
        Intrinsics.m123812g(androidViewsHandler2);
        return androidViewsHandler2;
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3387m
    public InterfaceC0095d getAutofill() {
        return this._autofill;
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3387m
    @NotNull
    public C0100i getAutofillTree() {
        return this.autofillTree;
    }

    @NotNull
    public final Function1<Configuration, Unit> getConfigurationChangeObserver() {
        return this.configurationChangeObserver;
    }

    @NotNull
    /* renamed from: getContentCaptureManager$ui_release, reason: from getter */
    public final ViewOnAttachStateChangeListenerC5839b getContentCaptureManager() {
        return this.contentCaptureManager;
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3387m
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3387m
    @NotNull
    public InterfaceC42755d getDensity() {
        return (InterfaceC42755d) this.density.getValue();
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3387m
    @NotNull
    public InterfaceC7330c getDragAndDropManager() {
        return this.dragAndDropManager;
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3387m
    @NotNull
    public InterfaceC3133p getFocusOwner() {
        return this.focusOwner;
    }

    @Override // android.view.View
    public void getFocusedRect(@NotNull Rect rect) {
        Unit unit;
        C21063i c21063iM14788z0 = m14788z0();
        if (c21063iM14788z0 != null) {
            rect.left = Math.round(c21063iM14788z0.m61930o());
            rect.top = Math.round(c21063iM14788z0.m61933r());
            rect.right = Math.round(c21063iM14788z0.m61931p());
            rect.bottom = Math.round(c21063iM14788z0.m61924i());
            unit = Unit.f159932a;
        } else {
            unit = null;
        }
        if (unit == null) {
            super.getFocusedRect(rect);
        }
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3387m
    @NotNull
    public AbstractC7402n.b getFontFamilyResolver() {
        return (AbstractC7402n.b) this.fontFamilyResolver.getValue();
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3387m
    @NotNull
    public InterfaceC7400m.b getFontLoader() {
        return this.fontLoader;
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3387m
    @NotNull
    public InterfaceC3241x0 getGraphicsContext() {
        return this.graphicsContext;
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3387m
    @NotNull
    public InterfaceC38595a getHapticFeedBack() {
        return this.hapticFeedBack;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return this.measureAndLayoutDelegate.m14589m();
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3387m
    @NotNull
    public InterfaceC42629b getInputModeManager() {
        return this._inputModeManager;
    }

    /* renamed from: getLastMatrixRecalculationAnimationTime$ui_release, reason: from getter */
    public final long getLastMatrixRecalculationAnimationTime() {
        return this.lastMatrixRecalculationAnimationTime;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View, android.view.ViewParent, androidx.compose.p019ui.node.InterfaceC3387m
    @NotNull
    public EnumC42771t getLayoutDirection() {
        return (EnumC42771t) this.layoutDirection.getValue();
    }

    public long getMeasureIteration() {
        return this.measureAndLayoutDelegate.m14593q();
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3387m
    @NotNull
    public C3360e getModifierLocalManager() {
        return this.modifierLocalManager;
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3387m
    @NotNull
    public AbstractC3298c1.a getPlacementScope() {
        return C3301d1.m14030b(this);
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3387m
    @NotNull
    public InterfaceC45880u getPointerIconService() {
        return this.pointerIconService;
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3387m
    @NotNull
    public LayoutNode getRoot() {
        return this.root;
    }

    @NotNull
    public InterfaceC59265f1 getRootForTest() {
        return this.rootForTest;
    }

    public final boolean getScrollCaptureInProgress$ui_release() {
        C74640k c74640k;
        if (Build.VERSION.SDK_INT < 31 || (c74640k = this.scrollCapture) == null) {
            return false;
        }
        return c74640k.m234770c();
    }

    @NotNull
    public C77031p getSemanticsOwner() {
        return this.semanticsOwner;
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3387m
    @NotNull
    public C59255c0 getSharedDrawScope() {
        return this.sharedDrawScope;
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3387m
    public boolean getShowLayoutBounds() {
        return this.showLayoutBounds;
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3387m
    @NotNull
    public C59311y0 getSnapshotObserver() {
        return this.snapshotObserver;
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3387m
    @NotNull
    public InterfaceC3514p2 getSoftwareKeyboardController() {
        return this.softwareKeyboardController;
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3387m
    @NotNull
    public C21176s0 getTextInputService() {
        return this.textInputService;
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3387m
    @NotNull
    public InterfaceC3528s2 getTextToolbar() {
        return this.textToolbar;
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3387m
    @NotNull
    public InterfaceC3450c3 getViewConfiguration() {
        return this.viewConfiguration;
    }

    public final C3390b getViewTreeOwners() {
        return (C3390b) this.viewTreeOwners.getValue();
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3387m
    @NotNull
    public InterfaceC3485j3 getWindowInfo() {
        return this._windowInfo;
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3387m
    @NotNull
    /* renamed from: h */
    public InterfaceC59307w0 mo14702h(@NotNull Function2<? super InterfaceC3162d0, ? super C28691c, Unit> drawBlock, @NotNull Function0<Unit> invalidateParentLayer, C28691c explicitLayer) {
        if (explicitLayer != null) {
            return new C3493l1(explicitLayer, null, this, drawBlock, invalidateParentLayer);
        }
        InterfaceC59307w0 interfaceC59307w0M15073b = this.layerCache.m15073b();
        if (interfaceC59307w0M15073b != null) {
            interfaceC59307w0M15073b.mo14858d(drawBlock, invalidateParentLayer);
            return interfaceC59307w0M15073b;
        }
        if (isHardwareAccelerated()) {
            return new C3493l1(getGraphicsContext().mo12871a(), getGraphicsContext(), this, drawBlock, invalidateParentLayer);
        }
        if (isHardwareAccelerated() && this.isRenderNodeCompatible) {
            try {
                return new C3484j2(this, drawBlock, invalidateParentLayer);
            } catch (Throwable unused) {
                this.isRenderNodeCompatible = false;
            }
        }
        if (this.viewLayersContainer == null) {
            ViewLayer.Companion companion = ViewLayer.INSTANCE;
            if (!companion.m14870a()) {
                companion.m14873d(new View(getContext()));
            }
            DrawChildContainer drawChildContainer = companion.m14871b() ? new DrawChildContainer(getContext()) : new ViewLayerContainer(getContext());
            this.viewLayersContainer = drawChildContainer;
            addView(drawChildContainer);
        }
        DrawChildContainer drawChildContainer2 = this.viewLayersContainer;
        Intrinsics.m123812g(drawChildContainer2);
        return new ViewLayer(this, drawChildContainer2, drawBlock, invalidateParentLayer);
    }

    /* renamed from: h0 */
    public final View m14771h0(int direction) {
        View viewFindNextFocus = this;
        while (viewFindNextFocus != null) {
            FocusFinder focusFinder = FocusFinder.getInstance();
            View rootView = getRootView();
            Intrinsics.m123813h(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
            viewFindNextFocus = focusFinder.findNextFocus((ViewGroup) rootView, viewFindNextFocus, direction);
            if (viewFindNextFocus != null && !C3477i0.m15056d(this, viewFindNextFocus)) {
                return viewFindNextFocus;
            }
        }
        return null;
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3387m
    /* renamed from: i */
    public void mo14703i(@NotNull LayoutNode layoutNode, long constraints) {
        Trace.beginSection("AndroidOwner:measureAndLayout");
        try {
            this.measureAndLayoutDelegate.m14595s(layoutNode, constraints);
            if (!this.measureAndLayoutDelegate.m14589m()) {
                C3384j.m14569d(this.measureAndLayoutDelegate, false, 1, null);
                m14769f0();
            }
            Unit unit = Unit.f159932a;
        } finally {
            Trace.endSection();
        }
    }

    /* renamed from: i0 */
    public C3111e m14772i0(@NotNull KeyEvent keyEvent) {
        long jM13823a = C3255e.m13823a(keyEvent);
        C3252b.Companion companion = C3252b.INSTANCE;
        if (C3252b.m13793p(jM13823a, companion.m13808l())) {
            return C3111e.m12950i(C3255e.m13828f(keyEvent) ? C3111e.INSTANCE.m12962f() : C3111e.INSTANCE.m12961e());
        }
        if (C3252b.m13793p(jM13823a, companion.m13801e())) {
            return C3111e.m12950i(C3111e.INSTANCE.m12963g());
        }
        if (C3252b.m13793p(jM13823a, companion.m13800d())) {
            return C3111e.m12950i(C3111e.INSTANCE.m12960d());
        }
        if (C3252b.m13793p(jM13823a, companion.m13802f()) ? true : C3252b.m13793p(jM13823a, companion.m13807k())) {
            return C3111e.m12950i(C3111e.INSTANCE.m12964h());
        }
        if (C3252b.m13793p(jM13823a, companion.m13799c()) ? true : C3252b.m13793p(jM13823a, companion.m13806j())) {
            return C3111e.m12950i(C3111e.INSTANCE.m12957a());
        }
        if (C3252b.m13793p(jM13823a, companion.m13798b()) ? true : C3252b.m13793p(jM13823a, companion.m13803g()) ? true : C3252b.m13793p(jM13823a, companion.m13805i())) {
            return C3111e.m12950i(C3111e.INSTANCE.m12958b());
        }
        if (C3252b.m13793p(jM13823a, companion.m13797a()) ? true : C3252b.m13793p(jM13823a, companion.m13804h())) {
            return C3111e.m12950i(C3111e.INSTANCE.m12959c());
        }
        return null;
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3387m
    /* renamed from: j */
    public long mo14704j(long positionInWindow) {
        m14749D0();
        return C3171f1.m13285f(this.windowToViewMatrix, positionInWindow);
    }

    /* renamed from: j0 */
    public final int m14773j0(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            return configuration.fontWeightAdjustment;
        }
        return 0;
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3387m
    /* renamed from: k */
    public void mo14705k(@NotNull LayoutNode layoutNode, boolean affectsLookahead, boolean forceRequest, boolean scheduleMeasureAndLayout) {
        if (affectsLookahead) {
            if (this.measureAndLayoutDelegate.m14574D(layoutNode, forceRequest) && scheduleMeasureAndLayout) {
                m14755J0(layoutNode);
                return;
            }
            return;
        }
        if (this.measureAndLayoutDelegate.m14577G(layoutNode, forceRequest) && scheduleMeasureAndLayout) {
            m14755J0(layoutNode);
        }
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3387m
    /* renamed from: l */
    public void mo14706l() {
        if (this.observationClearRequested) {
            getSnapshotObserver().m185479b();
            this.observationClearRequested = false;
        }
        AndroidViewsHandler androidViewsHandler = this._androidViewsHandler;
        if (androidViewsHandler != null) {
            m14766d0(androidViewsHandler);
        }
        while (this.endApplyChangesListeners.m185082t()) {
            int iM185079q = this.endApplyChangesListeners.getSize();
            for (int i14 = 0; i14 < iM185079q; i14++) {
                Function0<Unit> function0 = this.endApplyChangesListeners.m185078p()[i14];
                this.endApplyChangesListeners.m185063B(i14, null);
                if (function0 != null) {
                    function0.invoke();
                }
            }
            this.endApplyChangesListeners.m185088z(0, iM185079q);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0043  */
    /* renamed from: m0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int m14774m0(android.view.MotionEvent r17) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.platform.AndroidComposeView.m14774m0(android.view.MotionEvent):int");
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3387m
    /* renamed from: n */
    public void mo14707n(@NotNull LayoutNode layoutNode, boolean affectsLookahead, boolean forceRequest) {
        if (affectsLookahead) {
            if (this.measureAndLayoutDelegate.m14573C(layoutNode, forceRequest)) {
                m14728K0(this, null, 1, null);
            }
        } else if (this.measureAndLayoutDelegate.m14576F(layoutNode, forceRequest)) {
            m14728K0(this, null, 1, null);
        }
    }

    /* renamed from: n0 */
    public final boolean m14775n0(MotionEvent event) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        float f14 = -event.getAxisValue(26);
        return getFocusOwner().mo12891f(new RotaryScrollEvent(C46039g1.m145275h(viewConfiguration, getContext()) * f14, f14 * C46039g1.m145272e(viewConfiguration, getContext()), event.getEventTime(), event.getDeviceId()));
    }

    /* renamed from: o0 */
    public final boolean m14776o0(MotionEvent event, MotionEvent lastEvent) {
        return (lastEvent.getSource() == event.getSource() && lastEvent.getToolType(0) == event.getToolType(0)) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        InterfaceC4149x lifecycleOwner;
        AbstractC4126q lifecycle;
        InterfaceC4149x lifecycleOwner2;
        C0092a c0092a;
        super.onAttachedToWindow();
        this._windowInfo.m15121c(hasWindowFocus());
        m14780r0(getRoot());
        m14778q0(getRoot());
        getSnapshotObserver().m185485k();
        if (m14762Z() && (c0092a = this._autofill) != null) {
            C0098g.f405a.m278a(c0092a);
        }
        InterfaceC4149x interfaceC4149xM18707a = C90393j1.m18707a(this);
        InterfaceC78944e interfaceC78944eM22833a = C90395a.m22833a(this);
        C3390b viewTreeOwners = getViewTreeOwners();
        AbstractC4126q lifecycle2 = null;
        if (viewTreeOwners == null || (interfaceC4149xM18707a != null && interfaceC78944eM22833a != null && (interfaceC4149xM18707a != viewTreeOwners.getLifecycleOwner() || interfaceC78944eM22833a != viewTreeOwners.getLifecycleOwner()))) {
            if (interfaceC4149xM18707a == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
            }
            if (interfaceC78944eM22833a == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!");
            }
            if (viewTreeOwners != null && (lifecycleOwner = viewTreeOwners.getLifecycleOwner()) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                lifecycle.mo18746d(this);
            }
            interfaceC4149xM18707a.getLifecycle().mo18743a(this);
            C3390b c3390b = new C3390b(interfaceC4149xM18707a, interfaceC78944eM22833a);
            set_viewTreeOwners(c3390b);
            Function1<? super C3390b, Unit> function1 = this.onViewTreeOwnersAvailable;
            if (function1 != null) {
                function1.invoke(c3390b);
            }
            this.onViewTreeOwnersAvailable = null;
        }
        this._inputModeManager.m134315b(isInTouchMode() ? C42628a.INSTANCE.m134313b() : C42628a.INSTANCE.m134312a());
        C3390b viewTreeOwners2 = getViewTreeOwners();
        if (viewTreeOwners2 != null && (lifecycleOwner2 = viewTreeOwners2.getLifecycleOwner()) != null) {
            lifecycle2 = lifecycleOwner2.getLifecycle();
        }
        if (lifecycle2 == null) {
            C56809a.m177184c("No lifecycle owner exists");
            throw new KotlinNothingValueException();
        }
        lifecycle2.mo18743a(this);
        lifecycle2.mo18743a(this.contentCaptureManager);
        getViewTreeObserver().addOnGlobalLayoutListener(this.globalLayoutListener);
        getViewTreeObserver().addOnScrollChangedListener(this.scrollChangedListener);
        getViewTreeObserver().addOnTouchModeChangeListener(this.touchModeChangeListener);
        if (Build.VERSION.SDK_INT >= 31) {
            C3462f0.f19532a.m15002b(this);
        }
    }

    @Override // android.view.View
    public boolean onCheckIsTextEditor() {
        C3487k0 c3487k0 = (C3487k0) C3273j.m13888c(this.textInputSessionMutex);
        return c3487k0 == null ? this.legacyTextInputServiceAndroid.getEditorHasFocus() : c3487k0.m15105e();
    }

    @Override // android.view.View
    public void onConfigurationChanged(@NotNull Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        setDensity(C42752a.m134715a(getContext()));
        if (m14773j0(newConfig) != this.currentFontWeightAdjustment) {
            this.currentFontWeightAdjustment = m14773j0(newConfig);
            setFontFamilyResolver(C7410r.m31146a(getContext()));
        }
        this.configurationChangeObserver.invoke(newConfig);
    }

    @Override // android.view.View
    public InputConnection onCreateInputConnection(@NotNull EditorInfo outAttrs) {
        C3487k0 c3487k0 = (C3487k0) C3273j.m13888c(this.textInputSessionMutex);
        return c3487k0 == null ? this.legacyTextInputServiceAndroid.m62198o(outAttrs) : c3487k0.m15104d(outAttrs);
    }

    @Override // android.view.View
    public void onCreateVirtualViewTranslationRequests(@NotNull long[] virtualIds, @NotNull int[] supportedFormats, @NotNull Consumer<ViewTranslationRequest> requestsCollector) {
        this.contentCaptureManager.m26435p(virtualIds, supportedFormats, requestsCollector);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        C0092a c0092a;
        InterfaceC4149x lifecycleOwner;
        super.onDetachedFromWindow();
        getSnapshotObserver().m185486l();
        C3390b viewTreeOwners = getViewTreeOwners();
        AbstractC4126q lifecycle = (viewTreeOwners == null || (lifecycleOwner = viewTreeOwners.getLifecycleOwner()) == null) ? null : lifecycleOwner.getLifecycle();
        if (lifecycle == null) {
            C56809a.m177184c("No lifecycle owner exists");
            throw new KotlinNothingValueException();
        }
        lifecycle.mo18746d(this.contentCaptureManager);
        lifecycle.mo18746d(this);
        if (m14762Z() && (c0092a = this._autofill) != null) {
            C0098g.f405a.m279b(c0092a);
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this.globalLayoutListener);
        getViewTreeObserver().removeOnScrollChangedListener(this.scrollChangedListener);
        getViewTreeObserver().removeOnTouchModeChangeListener(this.touchModeChangeListener);
        if (Build.VERSION.SDK_INT >= 31) {
            C3462f0.f19532a.m15001a(this);
        }
    }

    @Override // android.view.View
    public void onFocusChanged(boolean gainFocus, int direction, Rect previouslyFocusedRect) {
        super.onFocusChanged(gainFocus, direction, previouslyFocusedRect);
        if (gainFocus || hasFocus()) {
            return;
        }
        getFocusOwner().mo12900o();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l14, int t14, int r14, int b14) throws Throwable {
        this.measureAndLayoutDelegate.m14594r(this.resendMotionEventOnLayout);
        this.onMeasureConstraints = null;
        m14759S0();
        if (this._androidViewsHandler != null) {
            getAndroidViewsHandler$ui_release().layout(0, 0, r14 - l14, b14 - t14);
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!isAttachedToWindow()) {
                m14780r0(getRoot());
            }
            long jM14767e0 = m14767e0(widthMeasureSpec);
            int iM123039b = (int) ULong.m123039b(jM14767e0 >>> 32);
            int iM123039b2 = (int) ULong.m123039b(jM14767e0 & 4294967295L);
            long jM14767e02 = m14767e0(heightMeasureSpec);
            long jM134734a = C42753b.INSTANCE.m134734a(iM123039b, iM123039b2, (int) ULong.m123039b(jM14767e02 >>> 32), (int) ULong.m123039b(4294967295L & jM14767e02));
            C42753b c42753b = this.onMeasureConstraints;
            boolean zM134721f = false;
            if (c42753b == null) {
                this.onMeasureConstraints = C42753b.m134716a(jM134734a);
                this.wasMeasuredWithMultipleConstraints = false;
            } else {
                if (c42753b != null) {
                    zM134721f = C42753b.m134721f(c42753b.getValue(), jM134734a);
                }
                if (!zM134721f) {
                    this.wasMeasuredWithMultipleConstraints = true;
                }
            }
            this.measureAndLayoutDelegate.m14578I(jM134734a);
            this.measureAndLayoutDelegate.m14596t();
            setMeasuredDimension(getRoot().m14314v0(), getRoot().m14241P());
            if (this._androidViewsHandler != null) {
                getAndroidViewsHandler$ui_release().measure(View.MeasureSpec.makeMeasureSpec(getRoot().m14314v0(), 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().m14241P(), 1073741824));
            }
            Unit unit = Unit.f159932a;
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.view.View
    public void onProvideAutofillVirtualStructure(ViewStructure structure, int flags) {
        C0092a c0092a;
        if (!m14762Z() || structure == null || (c0092a = this._autofill) == null) {
            return;
        }
        C0094c.m264b(c0092a, structure);
    }

    @Override // androidx.view.InterfaceC4096h
    public void onResume(@NotNull InterfaceC4149x owner) {
        setShowLayoutBounds(INSTANCE.m14790b());
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int layoutDirection) {
        if (this.superclassInitComplete) {
            EnumC42771t enumC42771tM12990e = C3123k.m12990e(layoutDirection);
            if (enumC42771tM12990e == null) {
                enumC42771tM12990e = EnumC42771t.Ltr;
            }
            setLayoutDirection(enumC42771tM12990e);
        }
    }

    @Override // android.view.View
    public void onScrollCaptureSearch(@NotNull Rect localVisibleRect, @NotNull Point windowOffset, @NotNull Consumer<ScrollCaptureTarget> targets) {
        C74640k c74640k;
        if (Build.VERSION.SDK_INT < 31 || (c74640k = this.scrollCapture) == null) {
            return;
        }
        c74640k.m234771d(this, getSemanticsOwner(), getCoroutineContext(), targets);
    }

    @Override // android.view.View
    public void onVirtualViewTranslationResponses(@NotNull LongSparseArray<ViewTranslationResponse> response) {
        ViewOnAttachStateChangeListenerC5839b viewOnAttachStateChangeListenerC5839b = this.contentCaptureManager;
        viewOnAttachStateChangeListenerC5839b.m26440u(viewOnAttachStateChangeListenerC5839b, response);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean hasWindowFocus) {
        boolean zM14790b;
        this._windowInfo.m15121c(hasWindowFocus);
        this.keyboardModifiersRequireUpdate = true;
        super.onWindowFocusChanged(hasWindowFocus);
        if (!hasWindowFocus || getShowLayoutBounds() == (zM14790b = INSTANCE.m14790b())) {
            return;
        }
        setShowLayoutBounds(zM14790b);
        m14777p0();
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3387m
    /* renamed from: p */
    public long mo14708p(long localPosition) {
        m14749D0();
        return C3171f1.m13285f(this.viewToWindowMatrix, localPosition);
    }

    /* renamed from: p0 */
    public void m14777p0() {
        m14778q0(getRoot());
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3387m
    /* renamed from: q */
    public void mo14709q(@NotNull LayoutNode layoutNode) {
        this.composeAccessibilityDelegate.m15302e0(layoutNode);
        this.contentCaptureManager.m26437r(layoutNode);
    }

    /* renamed from: q0 */
    public final void m14778q0(LayoutNode node) {
        node.m14218G0();
        C59138b<LayoutNode> c59138bM14320y0 = node.m14320y0();
        int iM185079q = c59138bM14320y0.getSize();
        if (iM185079q > 0) {
            LayoutNode[] layoutNodeArrM185078p = c59138bM14320y0.m185078p();
            int i14 = 0;
            do {
                m14778q0(layoutNodeArrM185078p[i14]);
                i14++;
            } while (i14 < iM185079q);
        }
    }

    @Override // p421m1.InterfaceC45863j0
    /* renamed from: r */
    public long mo14779r(long positionOnScreen) {
        m14749D0();
        return C3171f1.m13285f(this.windowToViewMatrix, C21062h.m61909a(C21061g.m61896m(positionOnScreen) - C21061g.m61896m(this.windowPosition), C21061g.m61897n(positionOnScreen) - C21061g.m61897n(this.windowPosition)));
    }

    /* renamed from: r0 */
    public final void m14780r0(LayoutNode node) {
        int i14 = 0;
        C3384j.m14567H(this.measureAndLayoutDelegate, node, false, 2, null);
        C59138b<LayoutNode> c59138bM14320y0 = node.m14320y0();
        int iM185079q = c59138bM14320y0.getSize();
        if (iM185079q > 0) {
            LayoutNode[] layoutNodeArrM185078p = c59138bM14320y0.m185078p();
            do {
                m14780r0(layoutNodeArrM185078p[i14]);
                i14++;
            } while (i14 < iM185079q);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int direction, Rect previouslyFocusedRect) {
        if (isFocused()) {
            return true;
        }
        if (getFocusOwner().mo12897l().mo12973b()) {
            return super.requestFocus(direction, previouslyFocusedRect);
        }
        C3111e c3111eM12989d = C3123k.m12989d(direction);
        int value = c3111eM12989d != null ? c3111eM12989d.getValue() : C3111e.INSTANCE.m12958b();
        Boolean boolMo12888a = getFocusOwner().mo12888a(value, previouslyFocusedRect != null ? C3217r1.m13555e(previouslyFocusedRect) : null, new C3407s(value));
        if (boolMo12888a != null) {
            return boolMo12888a.booleanValue();
        }
        return false;
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3387m
    /* renamed from: s */
    public void mo14710s(@NotNull LayoutNode layoutNode, boolean affectsLookahead) {
        this.measureAndLayoutDelegate.m14585i(layoutNode, affectsLookahead);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007c A[LOOP:0: B:22:0x004c->B:37:0x007c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007f A[EDGE_INSN: B:39:0x007f->B:38:0x007f BREAK  A[LOOP:0: B:22:0x004c->B:37:0x007c], SYNTHETIC] */
    /* renamed from: s0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m14781s0(android.view.MotionEvent r6) {
        /*
            r5 = this;
            float r5 = r6.getX()
            boolean r0 = java.lang.Float.isInfinite(r5)
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L44
            boolean r5 = java.lang.Float.isNaN(r5)
            if (r5 != 0) goto L44
            float r5 = r6.getY()
            boolean r0 = java.lang.Float.isInfinite(r5)
            if (r0 != 0) goto L44
            boolean r5 = java.lang.Float.isNaN(r5)
            if (r5 != 0) goto L44
            float r5 = r6.getRawX()
            boolean r0 = java.lang.Float.isInfinite(r5)
            if (r0 != 0) goto L44
            boolean r5 = java.lang.Float.isNaN(r5)
            if (r5 != 0) goto L44
            float r5 = r6.getRawY()
            boolean r0 = java.lang.Float.isInfinite(r5)
            if (r0 != 0) goto L44
            boolean r5 = java.lang.Float.isNaN(r5)
            if (r5 != 0) goto L44
            r5 = r1
            goto L45
        L44:
            r5 = r2
        L45:
            if (r5 != 0) goto L7f
            int r0 = r6.getPointerCount()
            r3 = r2
        L4c:
            if (r3 >= r0) goto L7f
            float r5 = r6.getX(r3)
            boolean r4 = java.lang.Float.isInfinite(r5)
            if (r4 != 0) goto L79
            boolean r5 = java.lang.Float.isNaN(r5)
            if (r5 != 0) goto L79
            float r5 = r6.getY(r3)
            boolean r4 = java.lang.Float.isInfinite(r5)
            if (r4 != 0) goto L79
            boolean r5 = java.lang.Float.isNaN(r5)
            if (r5 != 0) goto L79
            androidx.compose.ui.platform.x1 r5 = androidx.compose.p019ui.platform.C3547x1.f19864a
            boolean r5 = r5.m15355a(r6, r3)
            if (r5 != 0) goto L77
            goto L79
        L77:
            r5 = r1
            goto L7a
        L79:
            r5 = r2
        L7a:
            if (r5 != 0) goto L7f
            int r3 = r3 + 1
            goto L4c
        L7f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.platform.AndroidComposeView.m14781s0(android.view.MotionEvent):boolean");
    }

    public void setAccessibilityEventBatchIntervalMillis(long intervalMillis) {
        this.composeAccessibilityDelegate.m15265C0(intervalMillis);
    }

    public final void setConfigurationChangeObserver(@NotNull Function1<? super Configuration, Unit> function1) {
        this.configurationChangeObserver = function1;
    }

    public final void setContentCaptureManager$ui_release(@NotNull ViewOnAttachStateChangeListenerC5839b viewOnAttachStateChangeListenerC5839b) {
        this.contentCaptureManager = viewOnAttachStateChangeListenerC5839b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [androidx.compose.ui.Modifier$a] */
    public void setCoroutineContext(@NotNull CoroutineContext coroutineContext) {
        this.coroutineContext = coroutineContext;
        InterfaceC59266g head = getRoot().getNodes().getHead();
        if (head instanceof InterfaceC45873o0) {
            ((InterfaceC45873o0) head).mo144500Y0();
        }
        int iM185387a = C59293p0.m185387a(16);
        if (!head.getNode().getIsAttached()) {
            C56809a.m177183b("visitSubtree called on an unattached node");
        }
        Modifier.AbstractC3066a child = head.getNode().getChild();
        LayoutNode layoutNodeM185271m = C59269h.m185271m(head);
        C59282l0 c59282l0 = new C59282l0();
        while (layoutNodeM185271m != null) {
            if (child == null) {
                child = layoutNodeM185271m.getNodes().getHead();
            }
            if ((child.getAggregateChildKindSet() & iM185387a) != 0) {
                while (child != null) {
                    if ((child.getKindSet() & iM185387a) != 0) {
                        AbstractC59275j abstractC59275jM185265g = child;
                        C59138b c59138b = null;
                        while (abstractC59275jM185265g != 0) {
                            if (abstractC59275jM185265g instanceof InterfaceC59256c1) {
                                InterfaceC59256c1 interfaceC59256c1 = (InterfaceC59256c1) abstractC59275jM185265g;
                                if (interfaceC59256c1 instanceof InterfaceC45873o0) {
                                    ((InterfaceC45873o0) interfaceC59256c1).mo144500Y0();
                                }
                            } else if ((abstractC59275jM185265g.getKindSet() & iM185387a) != 0 && (abstractC59275jM185265g instanceof AbstractC59275j)) {
                                Modifier.AbstractC3066a delegate$ui_release = abstractC59275jM185265g.getDelegate();
                                int i14 = 0;
                                abstractC59275jM185265g = abstractC59275jM185265g;
                                while (delegate$ui_release != null) {
                                    if ((delegate$ui_release.getKindSet() & iM185387a) != 0) {
                                        i14++;
                                        if (i14 == 1) {
                                            abstractC59275jM185265g = delegate$ui_release;
                                        } else {
                                            if (c59138b == null) {
                                                c59138b = new C59138b(new Modifier.AbstractC3066a[16], 0);
                                            }
                                            if (abstractC59275jM185265g != 0) {
                                                c59138b.m185067c(abstractC59275jM185265g);
                                                abstractC59275jM185265g = 0;
                                            }
                                            c59138b.m185067c(delegate$ui_release);
                                        }
                                    }
                                    delegate$ui_release = delegate$ui_release.getChild();
                                    abstractC59275jM185265g = abstractC59275jM185265g;
                                }
                                if (i14 == 1) {
                                }
                            }
                            abstractC59275jM185265g = C59269h.m185265g(c59138b);
                        }
                    }
                    child = child.getChild();
                }
            }
            c59282l0.m185324c(layoutNodeM185271m.m14320y0());
            layoutNodeM185271m = c59282l0.m185322a() ? (LayoutNode) c59282l0.m185323b() : null;
            child = null;
        }
    }

    public final void setLastMatrixRecalculationAnimationTime$ui_release(long j14) {
        this.lastMatrixRecalculationAnimationTime = j14;
    }

    public final void setOnViewTreeOwnersAvailable(@NotNull Function1<? super C3390b, Unit> callback) {
        C3390b viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null) {
            callback.invoke(viewTreeOwners);
        }
        if (isAttachedToWindow()) {
            return;
        }
        this.onViewTreeOwnersAvailable = callback;
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3387m
    public void setShowLayoutBounds(boolean z14) {
        this.showLayoutBounds = z14;
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* renamed from: t0 */
    public final boolean m14782t0(MotionEvent event) {
        int actionMasked;
        return event.getButtonState() != 0 || (actionMasked = event.getActionMasked()) == 0 || actionMasked == 2 || actionMasked == 6;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.compose.p019ui.node.InterfaceC3387m
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo14711u(@org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super androidx.compose.p019ui.platform.InterfaceC3469g2, ? super kotlin.coroutines.Continuation<?>, ? extends java.lang.Object> r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<?> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof androidx.compose.p019ui.platform.AndroidComposeView.C3412x
            if (r0 == 0) goto L13
            r0 = r6
            androidx.compose.ui.platform.AndroidComposeView$x r0 = (androidx.compose.p019ui.platform.AndroidComposeView.C3412x) r0
            int r1 = r0.f19347f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f19347f = r1
            goto L18
        L13:
            androidx.compose.ui.platform.AndroidComposeView$x r0 = new androidx.compose.ui.platform.AndroidComposeView$x
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f19345d
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f19347f
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2d:
            kotlin.ResultKt.m122984b(r6)
            goto L44
        L31:
            kotlin.ResultKt.m122984b(r6)
            java.util.concurrent.atomic.AtomicReference r6 = r4.textInputSessionMutex
            androidx.compose.ui.platform.AndroidComposeView$y r2 = new androidx.compose.ui.platform.AndroidComposeView$y
            r2.<init>()
            r0.f19347f = r3
            java.lang.Object r4 = androidx.compose.p019ui.C3273j.m13889d(r6, r2, r5, r0)
            if (r4 != r1) goto L44
            return r1
        L44:
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.platform.AndroidComposeView.mo14711u(kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: u0 */
    public final boolean m14783u0(MotionEvent motionEvent) {
        float x14 = motionEvent.getX();
        float y14 = motionEvent.getY();
        return 0.0f <= x14 && x14 <= ((float) getWidth()) && 0.0f <= y14 && y14 <= ((float) getHeight());
    }

    /* renamed from: v0 */
    public final boolean m14784v0(MotionEvent event) {
        MotionEvent motionEvent;
        return (event.getPointerCount() == 1 && (motionEvent = this.previousMotionEvent) != null && motionEvent.getPointerCount() == event.getPointerCount() && event.getRawX() == motionEvent.getRawX() && event.getRawY() == motionEvent.getRawY()) ? false : true;
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3387m
    /* renamed from: w */
    public void mo14713w(@NotNull LayoutNode node) {
        this.measureAndLayoutDelegate.m14598v(node);
        m14754I0();
    }

    /* renamed from: w0 */
    public long m14785w0(long localPosition) {
        m14749D0();
        long jM13285f = C3171f1.m13285f(this.viewToWindowMatrix, localPosition);
        return C21062h.m61909a(C21061g.m61896m(jM13285f) + C21061g.m61896m(this.windowPosition), C21061g.m61897n(jM13285f) + C21061g.m61897n(this.windowPosition));
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3387m
    /* renamed from: x */
    public void mo14714x(@NotNull Function0<Unit> listener) {
        if (this.endApplyChangesListeners.m185074l(listener)) {
            return;
        }
        this.endApplyChangesListeners.m185067c(listener);
    }

    /* renamed from: x0 */
    public final void m14786x0(@NotNull InterfaceC59307w0 layer, boolean isDirty) {
        if (!isDirty) {
            if (this.isDrawingContent) {
                return;
            }
            this.dirtyLayers.remove(layer);
            List<InterfaceC59307w0> list = this.postponedDirtyLayers;
            if (list != null) {
                list.remove(layer);
                return;
            }
            return;
        }
        if (!this.isDrawingContent) {
            this.dirtyLayers.add(layer);
            return;
        }
        List arrayList = this.postponedDirtyLayers;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.postponedDirtyLayers = arrayList;
        }
        arrayList.add(layer);
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3387m
    /* renamed from: y */
    public void mo14715y() {
        this.composeAccessibilityDelegate.m15303f0();
        this.contentCaptureManager.m26438s();
    }

    /* renamed from: y0 */
    public final void m14787y0() {
        if (isFocused() || hasFocus()) {
            super.clearFocus();
        }
    }

    /* renamed from: z0 */
    public final C21063i m14788z0() {
        if (isFocused()) {
            return getFocusOwner().mo12899n();
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus != null) {
            return C3123k.m12986a(viewFindFocus);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int index) {
        Intrinsics.m123812g(child);
        ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        addView(child, index, layoutParams);
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3387m
    @NotNull
    public C3476i getAccessibilityManager() {
        return this.accessibilityManager;
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3387m
    @NotNull
    public C3481j getClipboardManager() {
        return this.clipboardManager;
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int width, int height) {
        ViewGroup.LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        layoutParamsGenerateDefaultLayoutParams.width = width;
        layoutParamsGenerateDefaultLayoutParams.height = height;
        Unit unit = Unit.f159932a;
        addView(child, -1, layoutParamsGenerateDefaultLayoutParams);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View child, ViewGroup.LayoutParams params) {
        addView(child, -1, params);
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int index, ViewGroup.LayoutParams params) {
        addViewInLayout(child, index, params, true);
    }

    @Deprecated
    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui_release$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    @NotNull
    public View getView() {
        return this;
    }

    /* compiled from: AndroidComposeView.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroid/content/res/Configuration;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/res/Configuration;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.AndroidComposeView$e */
    public static final class C3393e extends Lambda implements Function1<Configuration, Unit> {

        /* renamed from: d */
        public static final C3393e f19329d = new C3393e();

        public C3393e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Configuration configuration) {
            m14795a(configuration);
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m14795a(@NotNull Configuration configuration) {
        }
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3387m
    /* renamed from: v */
    public void mo14712v(@NotNull LayoutNode node) {
    }
}
