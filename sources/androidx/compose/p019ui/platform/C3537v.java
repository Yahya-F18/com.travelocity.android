package androidx.compose.p019ui.platform;

import android.R;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.text.SpannableString;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.collection.AbstractC1765m;
import androidx.collection.AbstractC1769o;
import androidx.collection.C1740b;
import androidx.collection.C1742b1;
import androidx.collection.C1744c0;
import androidx.collection.C1750e0;
import androidx.collection.C1752f0;
import androidx.collection.C1762k0;
import androidx.collection.C1767n;
import androidx.collection.C1771p;
import androidx.compose.p019ui.C3067R;
import androidx.compose.p019ui.node.InterfaceC3387m;
import androidx.compose.p019ui.node.LayoutNode;
import androidx.compose.p019ui.platform.AndroidComposeView;
import androidx.compose.p019ui.semantics.ScrollAxisRange;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4149x;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Condition;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41067j;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.ranges.ClosedFloatingPointRange;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p165d1.C21063i;
import p227f2.C26263a;
import p227f2.C26285w;
import p423m3.C46013a;
import p437n2.C53611a;
import p438n3.C53645j;
import p438n3.C53646k;
import p461o1.C56809a;
import p501p1.C59269h;
import p501p1.C59293p0;
import p501p1.C59296r;
import p659v1.AccessibilityAction;
import p659v1.C77024i;
import p659v1.C77025j;
import p659v1.C77026k;
import p659v1.C77027l;
import p659v1.C77029n;
import p659v1.C77030o;
import p659v1.C77032q;
import p659v1.ProgressBarRangeInfo;
import p689w1.EnumC78664a;
import p724x1.C81400d;
import p724x1.C81433t0;
import p724x1.TextLayoutResult;
import zv3.C88751j;
import zv3.InterfaceC88748g;

/* compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
@Metadata(m122959d1 = {"\u0000ü\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 \u0097\u00022\u00020\u0001:\u0010º\u0001Á\u0001Ê\u0001Î\u0001Õ\u0001Ü\u0001à\u0001å\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J8\u0010\u000f\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0018JK\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001f2\u0006\u0010\u0019\u001a\u00020\t2\u0016\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u001b0\u001aj\b\u0012\u0004\u0012\u00020\u001b`\u001c2\u0014\b\u0002\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001f0\u001eH\u0002¢\u0006\u0004\b!\u0010\"JC\u0010'\u001a\u00020&2\u0006\u0010#\u001a\u00020\u001b2\u0016\u0010$\u001a\u0012\u0012\u0004\u0012\u00020\u001b0\u001aj\b\u0012\u0004\u0012\u00020\u001b`\u001c2\u0012\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001f0\u001eH\u0002¢\u0006\u0004\b'\u0010(J+\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001f2\u0006\u0010\u0019\u001a\u00020\t2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001fH\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020&H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u001bH\u0002¢\u0006\u0004\b.\u0010/J'\u00102\u001a\u00020&2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u00100\u001a\u00020\u00122\u0006\u00101\u001a\u00020\u001bH\u0002¢\u0006\u0004\b2\u00103J\u001f\u00104\u001a\u00020&2\u0006\u0010\u0015\u001a\u00020\u001b2\u0006\u00100\u001a\u00020\u0012H\u0002¢\u0006\u0004\b4\u00105J\u0019\u00107\u001a\u0004\u0018\u0001062\u0006\u0010\u0015\u001a\u00020\u001bH\u0002¢\u0006\u0004\b7\u00108J\u0019\u00109\u001a\u0004\u0018\u0001062\u0006\u0010\u0015\u001a\u00020\u001bH\u0002¢\u0006\u0004\b9\u00108J\u001f\u0010:\u001a\u00020&2\u0006\u0010\u0015\u001a\u00020\u001b2\u0006\u00100\u001a\u00020\u0012H\u0002¢\u0006\u0004\b:\u00105J\u0017\u0010;\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u001bH\u0002¢\u0006\u0004\b;\u0010/J\u001f\u0010<\u001a\u00020&2\u0006\u0010\u0015\u001a\u00020\u001b2\u0006\u00100\u001a\u00020\u0012H\u0002¢\u0006\u0004\b<\u00105J\u0019\u0010>\u001a\u0004\u0018\u00010=2\u0006\u0010\u0015\u001a\u00020\u001bH\u0002¢\u0006\u0004\b>\u0010?J\u0015\u0010A\u001a\u0004\u0018\u00010@*\u00020=H\u0002¢\u0006\u0004\bA\u0010BJ\u001f\u0010C\u001a\u00020&2\u0006\u0010\u0015\u001a\u00020\u001b2\u0006\u00100\u001a\u00020\u0012H\u0002¢\u0006\u0004\bC\u00105J\u0017\u0010D\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\bD\u0010EJ\u0017\u0010F\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\bF\u0010EJ=\u0010K\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010G\u001a\u00020\u000b2\n\b\u0002\u0010H\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010J\u001a\n\u0012\u0004\u0012\u000206\u0018\u00010IH\u0002¢\u0006\u0004\bK\u0010LJ\u0017\u0010O\u001a\u00020\t2\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\bO\u0010PJ\u001f\u0010Q\u001a\u00020M2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010G\u001a\u00020\u000bH\u0003¢\u0006\u0004\bQ\u0010RJ?\u0010X\u001a\u00020M2\u0006\u0010\u0011\u001a\u00020\u000b2\b\u0010S\u001a\u0004\u0018\u00010\u000b2\b\u0010T\u001a\u0004\u0018\u00010\u000b2\b\u0010U\u001a\u0004\u0018\u00010\u000b2\b\u0010W\u001a\u0004\u0018\u00010VH\u0002¢\u0006\u0004\bX\u0010YJ\u0017\u0010Z\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\bZ\u0010EJ)\u0010^\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010[\u001a\u00020\u000b2\b\u0010]\u001a\u0004\u0018\u00010\\H\u0002¢\u0006\u0004\b^\u0010_J1\u0010a\u001a\u00020&2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u00100\u001a\u00020\u00122\u0006\u0010`\u001a\u0002062\b\u0010]\u001a\u0004\u0018\u00010\\H\u0002¢\u0006\u0004\ba\u0010bJ#\u0010g\u001a\u0004\u0018\u00010f2\b\u0010c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010e\u001a\u00020dH\u0002¢\u0006\u0004\bg\u0010hJ\u0017\u0010i\u001a\u00020&2\u0006\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\bi\u0010jJ/\u0010m\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010k*\u00020V2\b\u0010W\u001a\u0004\u0018\u00018\u00002\b\b\u0001\u0010l\u001a\u00020\u000bH\u0002¢\u0006\u0004\bm\u0010nJ\u0017\u0010q\u001a\u00020&2\u0006\u0010p\u001a\u00020oH\u0002¢\u0006\u0004\bq\u0010rJ\u0017\u0010s\u001a\u00020&2\u0006\u0010p\u001a\u00020oH\u0002¢\u0006\u0004\bs\u0010rJ\u001f\u0010v\u001a\u00020&2\u0006\u0010p\u001a\u00020o2\u0006\u0010u\u001a\u00020tH\u0002¢\u0006\u0004\bv\u0010wJ\u000f\u0010x\u001a\u00020&H\u0002¢\u0006\u0004\bx\u0010-J\u000f\u0010y\u001a\u00020&H\u0002¢\u0006\u0004\by\u0010-J\u001d\u0010{\u001a\u00020&2\f\u0010z\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b{\u0010|J(\u0010\u0080\u0001\u001a\u00020\t2\u0006\u0010}\u001a\u00020\u000b2\f\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020~0IH\u0002¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u001b\u0010\u0083\u0001\u001a\u00020&2\u0007\u0010\u0082\u0001\u001a\u00020~H\u0002¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J.\u0010\u0087\u0001\u001a\u00020&2\u0007\u0010\u0085\u0001\u001a\u00020\u000b2\u0006\u0010H\u001a\u00020\u000b2\t\u0010\u0086\u0001\u001a\u0004\u0018\u000106H\u0002¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J%\u0010\u008c\u0001\u001a\u00020&2\u0007\u0010\u0089\u0001\u001a\u00020\u001b2\b\u0010\u008b\u0001\u001a\u00030\u008a\u0001H\u0002¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u001a\u0010\u008e\u0001\u001a\u00020\u000b2\u0006\u0010}\u001a\u00020\u000bH\u0002¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J5\u0010\u0093\u0001\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u001b2\u0007\u0010\u0090\u0001\u001a\u00020\u000b2\u0007\u0010\u0091\u0001\u001a\u00020\t2\u0007\u0010\u0092\u0001\u001a\u00020\tH\u0002¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u001a\u0010\u0095\u0001\u001a\u00020&2\u0007\u0010\u0085\u0001\u001a\u00020\u000bH\u0002¢\u0006\u0005\b\u0095\u0001\u0010jJ5\u0010\u0099\u0001\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u001b2\u0007\u0010\u0096\u0001\u001a\u00020\u000b2\u0007\u0010\u0097\u0001\u001a\u00020\u000b2\u0007\u0010\u0098\u0001\u001a\u00020\tH\u0002¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J\u001a\u0010\u009b\u0001\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u001bH\u0002¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J\u001a\u0010\u009d\u0001\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u001bH\u0002¢\u0006\u0006\b\u009d\u0001\u0010\u009c\u0001J\u0019\u0010\u009e\u0001\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u001bH\u0002¢\u0006\u0005\b\u009e\u0001\u0010/J(\u0010 \u0001\u001a\u0005\u0018\u00010\u009f\u00012\b\u0010\u0015\u001a\u0004\u0018\u00010\u001b2\u0007\u0010\u0090\u0001\u001a\u00020\u000bH\u0002¢\u0006\u0006\b \u0001\u0010¡\u0001J\u001b\u0010k\u001a\u0004\u0018\u0001062\b\u0010\u0015\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\bk\u00108J\u0019\u0010£\u0001\u001a\u0004\u0018\u00010=*\u00030¢\u0001H\u0002¢\u0006\u0006\b£\u0001\u0010¤\u0001J-\u0010¥\u0001\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0000ø\u0001\u0000¢\u0006\u0006\b¥\u0001\u0010¦\u0001J\u001b\u0010¨\u0001\u001a\u00020\t2\u0007\u0010N\u001a\u00030§\u0001H\u0000¢\u0006\u0006\b¨\u0001\u0010©\u0001J$\u0010«\u0001\u001a\u00020\u000b2\u0007\u0010a\u001a\u00030ª\u00012\u0007\u0010\u0017\u001a\u00030ª\u0001H\u0001¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u001d\u0010°\u0001\u001a\u00030¯\u00012\b\u0010®\u0001\u001a\u00030\u00ad\u0001H\u0016¢\u0006\u0006\b°\u0001\u0010±\u0001J\u0011\u0010²\u0001\u001a\u00020&H\u0000¢\u0006\u0005\b²\u0001\u0010-J\u0013\u0010³\u0001\u001a\u00020&H\u0080@¢\u0006\u0006\b³\u0001\u0010´\u0001J\u0019\u0010µ\u0001\u001a\u00020&2\u0006\u0010p\u001a\u00020oH\u0000¢\u0006\u0005\bµ\u0001\u0010rR\u001b\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u0010\n\u0006\b¶\u0001\u0010·\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001R.\u0010¿\u0001\u001a\u00020\u000b8\u0000@\u0000X\u0081\u000e¢\u0006\u001d\n\u0005\bº\u0001\u0010'\u0012\u0005\b¾\u0001\u0010-\u001a\u0006\b»\u0001\u0010¼\u0001\"\u0005\b½\u0001\u0010jR=\u0010È\u0001\u001a\u000f\u0012\u0004\u0012\u00020M\u0012\u0004\u0012\u00020\t0À\u00018\u0000@\u0000X\u0081\u000e¢\u0006\u001f\n\u0006\bÁ\u0001\u0010Â\u0001\u0012\u0005\bÇ\u0001\u0010-\u001a\u0006\bÃ\u0001\u0010Ä\u0001\"\u0006\bÅ\u0001\u0010Æ\u0001R\u0018\u0010Ì\u0001\u001a\u00030É\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÊ\u0001\u0010Ë\u0001R2\u0010Ó\u0001\u001a\u00020\t2\u0007\u0010Í\u0001\u001a\u00020\t8\u0000@@X\u0080\u000e¢\u0006\u0018\n\u0006\bÎ\u0001\u0010\u009e\u0001\u001a\u0006\bÏ\u0001\u0010Ð\u0001\"\u0006\bÑ\u0001\u0010Ò\u0001R*\u0010Ú\u0001\u001a\u00030Ô\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bÕ\u0001\u0010\u009d\u0001\u001a\u0006\bÖ\u0001\u0010×\u0001\"\u0006\bØ\u0001\u0010Ù\u0001R\u0018\u0010Þ\u0001\u001a\u00030Û\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÜ\u0001\u0010Ý\u0001R\u0018\u0010â\u0001\u001a\u00030ß\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bà\u0001\u0010á\u0001RD\u0010ç\u0001\u001a-\u0012\u000f\u0012\r ä\u0001*\u0005\u0018\u00010ã\u00010ã\u0001 ä\u0001*\u0015\u0012\u000f\u0012\r ä\u0001*\u0005\u0018\u00010ã\u00010ã\u0001\u0018\u00010I0\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bå\u0001\u0010æ\u0001R\u0018\u0010ë\u0001\u001a\u00030è\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bé\u0001\u0010ê\u0001R\u001e\u0010ï\u0001\u001a\u00070ì\u0001R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bí\u0001\u0010î\u0001R\u0018\u0010ñ\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bð\u0001\u0010'R\u001b\u0010ô\u0001\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bò\u0001\u0010ó\u0001R\u0019\u0010ö\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bõ\u0001\u0010\u009e\u0001R\u001e\u0010ú\u0001\u001a\t\u0012\u0005\u0012\u00030÷\u00010\u001e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bø\u0001\u0010ù\u0001R\u001e\u0010ü\u0001\u001a\t\u0012\u0005\u0012\u00030÷\u00010\u001e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bû\u0001\u0010ù\u0001R'\u0010\u0080\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020V0ý\u00010ý\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bþ\u0001\u0010ÿ\u0001R'\u0010\u0083\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020V0\u0081\u00020ý\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0002\u0010ÿ\u0001R\u0018\u0010\u0085\u0002\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0084\u0002\u0010'R\u001b\u0010\u0088\u0002\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0002\u0010\u0087\u0002R\u001e\u0010\u008c\u0002\u001a\t\u0012\u0004\u0012\u00020o0\u0089\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0002\u0010\u008b\u0002R\u001e\u0010\u0090\u0002\u001a\t\u0012\u0004\u0012\u00020&0\u008d\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008e\u0002\u0010\u008f\u0002R\u0019\u0010\u0092\u0002\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0002\u0010\u009e\u0001R\u001b\u0010\u0095\u0002\u001a\u0005\u0018\u00010\u0093\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\ba\u0010\u0094\u0002R%\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068B@\u0002X\u0082\u000e¢\u0006\u000f\n\u0005\b\u0017\u0010\u0096\u0002\u001a\u0006\b\u0097\u0002\u0010\u0098\u0002R\u0019\u0010\u009a\u0002\u001a\u00020t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0001\u0010\u0099\u0002R*\u0010¡\u0002\u001a\u00030\u009b\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b¥\u0001\u0010\u009c\u0002\u001a\u0006\b\u009d\u0002\u0010\u009e\u0002\"\u0006\b\u009f\u0002\u0010 \u0002R)\u0010¤\u0002\u001a\u00030\u009b\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b\u000f\u0010\u009c\u0002\u001a\u0006\b¢\u0002\u0010\u009e\u0002\"\u0006\b£\u0002\u0010 \u0002R\u001e\u0010¨\u0002\u001a\u0002068\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bx\u0010¥\u0002\u001a\u0006\b¦\u0002\u0010§\u0002R\u001e\u0010ª\u0002\u001a\u0002068\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b\u0013\u0010¥\u0002\u001a\u0006\b©\u0002\u0010§\u0002R\u0017\u0010\u00ad\u0002\u001a\u00030«\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b9\u0010¬\u0002R\u001f\u0010®\u0002\u001a\t\u0012\u0005\u0012\u00030\u008a\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bX\u0010ù\u0001R\u001a\u0010°\u0002\u001a\u00030\u008a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010¯\u0002R\u0019\u0010²\u0002\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0002\u0010\u009e\u0001R\u0017\u0010µ\u0002\u001a\u00030³\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b'\u0010´\u0002R\u001d\u0010¶\u0002\u001a\b\u0012\u0004\u0012\u00020~0\u001f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010æ\u0001R$\u0010·\u0002\u001a\u000f\u0012\u0004\u0012\u00020~\u0012\u0004\u0012\u00020&0À\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010Â\u0001R\u0017\u0010¹\u0002\u001a\u00020\t8BX\u0082\u0004¢\u0006\b\u001a\u0006\b¸\u0002\u0010Ð\u0001R\u0017\u0010»\u0002\u001a\u00020\t8@X\u0080\u0004¢\u0006\b\u001a\u0006\bº\u0002\u0010Ð\u0001\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006¼\u0002"}, m122960d2 = {"Landroidx/compose/ui/platform/v;", "Lm3/a;", "Landroidx/compose/ui/platform/AndroidComposeView;", "view", "<init>", "(Landroidx/compose/ui/platform/AndroidComposeView;)V", "Landroidx/collection/o;", "Landroidx/compose/ui/platform/m2;", "currentSemanticsNodes", "", "vertical", "", LayoutFlexElement.JSON_PROPERTY_DIRECTION, "Ld1/g;", "position", "B", "(Landroidx/collection/o;ZIJ)Z", "virtualViewId", "Ln3/j;", "D", "(I)Ln3/j;", "node", "Landroid/graphics/Rect;", "y", "(Landroidx/compose/ui/platform/m2;)Landroid/graphics/Rect;", "layoutIsRtl", "Ljava/util/ArrayList;", "Lv1/n;", "Lkotlin/collections/ArrayList;", "parentListToSort", "Landroidx/collection/e0;", "", "containerChildrenMapping", "G0", "(ZLjava/util/ArrayList;Landroidx/collection/e0;)Ljava/util/List;", "currNode", "geometryList", "containerMapToChildren", "", "I", "(Lv1/n;Ljava/util/ArrayList;Landroidx/collection/e0;)V", "listToSort", "J0", "(ZLjava/util/List;)Ljava/util/List;", "F0", "()V", "b0", "(Lv1/n;)Z", "info", "semanticsNode", "j0", "(ILn3/j;Lv1/n;)V", "A0", "(Lv1/n;Ln3/j;)V", "", "R", "(Lv1/n;)Ljava/lang/String;", "E", "D0", "Q", "B0", "Lx1/d;", "S", "(Lv1/n;)Lx1/d;", "Landroid/text/SpannableString;", "L0", "(Lx1/d;)Landroid/text/SpannableString;", "E0", "Y", "(I)Z", "requestAccessibilityFocus", ProductTemplateFailureEventKeys.EVENT_TYPE, "contentChangeType", "", "contentDescription", "s0", "(IILjava/lang/Integer;Ljava/util/List;)Z", "Landroid/view/accessibility/AccessibilityEvent;", "event", "r0", "(Landroid/view/accessibility/AccessibilityEvent;)Z", "createEvent", "(II)Landroid/view/accessibility/AccessibilityEvent;", "fromIndex", "toIndex", "itemCount", "", TextNodeElement.JSON_PROPERTY_TEXT, "F", "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/CharSequence;)Landroid/view/accessibility/AccessibilityEvent;", "clearAccessibilityFocus", "action", "Landroid/os/Bundle;", Condition.JSON_PROPERTY_ARGUMENTS, "g0", "(IILandroid/os/Bundle;)Z", "extraDataKey", "x", "(ILn3/j;Ljava/lang/String;Landroid/os/Bundle;)V", "textNode", "Ld1/i;", "bounds", "Landroid/graphics/RectF;", "K0", "(Lv1/n;Ld1/i;)Landroid/graphics/RectF;", "updateHoveredVirtualView", "(I)V", "T", "size", "O0", "(Ljava/lang/CharSequence;I)Ljava/lang/CharSequence;", "Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "d0", "(Landroidx/compose/ui/node/LayoutNode;)V", "y0", "Landroidx/collection/f0;", "subtreeChangedSemanticsNodesIds", "x0", "(Landroidx/compose/ui/node/LayoutNode;Landroidx/collection/f0;)V", "C", "P0", "newSemanticsNodes", "w0", "(Landroidx/collection/o;)V", "id", "Landroidx/compose/ui/platform/k2;", "oldScrollObservationScopes", "m0", "(ILjava/util/List;)Z", "scrollObservationScope", "n0", "(Landroidx/compose/ui/platform/k2;)V", "semanticsNodeId", "title", "u0", "(IILjava/lang/String;)V", "newNode", "Landroidx/compose/ui/platform/l2;", "oldNode", "q0", "(Lv1/n;Landroidx/compose/ui/platform/l2;)V", "p0", "(I)I", "granularity", "forward", "extendSelection", "N0", "(Lv1/n;IZZ)Z", "v0", "start", "end", "traversalMode", "z0", "(Lv1/n;IIZ)Z", "K", "(Lv1/n;)I", "J", "Z", "Landroidx/compose/ui/platform/f;", "U", "(Lv1/n;I)Landroidx/compose/ui/platform/f;", "Lv1/k;", "V", "(Lv1/k;)Lx1/d;", "A", "(ZIJ)Z", "Landroid/view/MotionEvent;", "G", "(Landroid/view/MotionEvent;)Z", "", "X", "(FF)I", "Landroid/view/View;", "host", "Ln3/k;", "getAccessibilityNodeProvider", "(Landroid/view/View;)Ln3/k;", "f0", "z", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e0", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/ui/platform/AndroidComposeView;", "W", "()Landroidx/compose/ui/platform/AndroidComposeView;", "b", "getHoveredVirtualViewId$ui_release", "()I", "setHoveredVirtualViewId$ui_release", "getHoveredVirtualViewId$ui_release$annotations", "hoveredVirtualViewId", "Lkotlin/Function1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/jvm/functions/Function1;", "getOnSendAccessibilityEvent$ui_release", "()Lkotlin/jvm/functions/Function1;", "setOnSendAccessibilityEvent$ui_release", "(Lkotlin/jvm/functions/Function1;)V", "getOnSendAccessibilityEvent$ui_release$annotations", "onSendAccessibilityEvent", "Landroid/view/accessibility/AccessibilityManager;", "d", "Landroid/view/accessibility/AccessibilityManager;", "accessibilityManager", "value", "e", "getAccessibilityForceEnabledForTesting$ui_release", "()Z", "setAccessibilityForceEnabledForTesting$ui_release", "(Z)V", "accessibilityForceEnabledForTesting", "", PhoneLaunchActivity.TAG, "getSendRecurringAccessibilityEventsIntervalMillis$ui_release", "()J", "C0", "(J)V", "SendRecurringAccessibilityEventsIntervalMillis", "Landroid/view/accessibility/AccessibilityManager$AccessibilityStateChangeListener;", "g", "Landroid/view/accessibility/AccessibilityManager$AccessibilityStateChangeListener;", "enabledStateListener", "Landroid/view/accessibility/AccessibilityManager$TouchExplorationStateChangeListener;", "h", "Landroid/view/accessibility/AccessibilityManager$TouchExplorationStateChangeListener;", "touchExplorationStateListener", "Landroid/accessibilityservice/AccessibilityServiceInfo;", "kotlin.jvm.PlatformType", "i", "Ljava/util/List;", "enabledServices", "Landroid/os/Handler;", "j", "Landroid/os/Handler;", "handler", "Landroidx/compose/ui/platform/v$e;", "k", "Landroidx/compose/ui/platform/v$e;", "nodeProvider", "l", "focusedVirtualViewId", "m", "Ln3/j;", "currentlyFocusedANI", "n", "sendingFocusAffectingEvent", "Landroidx/compose/ui/semantics/ScrollAxisRange;", "o", "Landroidx/collection/e0;", "pendingHorizontalScrollEvents", "p", "pendingVerticalScrollEvents", "Landroidx/collection/b1;", "q", "Landroidx/collection/b1;", "actionIdToLabel", "Landroidx/collection/k0;", "r", "labelToActionId", "s", "accessibilityCursorPosition", "t", "Ljava/lang/Integer;", "previousTraversedNode", "Landroidx/collection/b;", "u", "Landroidx/collection/b;", "subtreeChangedLayoutNodes", "Lzv3/g;", Defaults.ABLY_VERSION_PARAM, "Lzv3/g;", "boundsUpdateChannel", "w", "currentSemanticsNodesInvalidated", "Landroidx/compose/ui/platform/v$g;", "Landroidx/compose/ui/platform/v$g;", "pendingTextTraversedEvent", "Landroidx/collection/o;", "L", "()Landroidx/collection/o;", "Landroidx/collection/f0;", "paneDisplayed", "Landroidx/collection/c0;", "Landroidx/collection/c0;", "P", "()Landroidx/collection/c0;", "setIdToBeforeMap$ui_release", "(Landroidx/collection/c0;)V", "idToBeforeMap", "O", "setIdToAfterMap$ui_release", "idToAfterMap", "Ljava/lang/String;", "N", "()Ljava/lang/String;", "ExtraDataTestTraversalBeforeVal", "M", "ExtraDataTestTraversalAfterVal", "Lf2/w;", "Lf2/w;", "urlSpanCache", "previousSemanticsNodes", "Landroidx/compose/ui/platform/l2;", "previousSemanticsRoot", "H", "checkingForSemanticsChanges", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "semanticsChangeChecker", "scrollObservationScopes", "scheduleScrollEventIfNeededLambda", "c0", "isTouchExplorationEnabled", "a0", "isEnabled", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.platform.v */
/* loaded from: classes.dex */
public final class C3537v extends C46013a {

    /* renamed from: M */
    public static final int f19753M = 8;

    /* renamed from: N */
    @NotNull
    public static final AbstractC1765m f19754N = C1767n.m6165a(C3067R.id.accessibility_custom_action_0, C3067R.id.accessibility_custom_action_1, C3067R.id.accessibility_custom_action_2, C3067R.id.accessibility_custom_action_3, C3067R.id.accessibility_custom_action_4, C3067R.id.accessibility_custom_action_5, C3067R.id.accessibility_custom_action_6, C3067R.id.accessibility_custom_action_7, C3067R.id.accessibility_custom_action_8, C3067R.id.accessibility_custom_action_9, C3067R.id.accessibility_custom_action_10, C3067R.id.accessibility_custom_action_11, C3067R.id.accessibility_custom_action_12, C3067R.id.accessibility_custom_action_13, C3067R.id.accessibility_custom_action_14, C3067R.id.accessibility_custom_action_15, C3067R.id.accessibility_custom_action_16, C3067R.id.accessibility_custom_action_17, C3067R.id.accessibility_custom_action_18, C3067R.id.accessibility_custom_action_19, C3067R.id.accessibility_custom_action_20, C3067R.id.accessibility_custom_action_21, C3067R.id.accessibility_custom_action_22, C3067R.id.accessibility_custom_action_23, C3067R.id.accessibility_custom_action_24, C3067R.id.accessibility_custom_action_25, C3067R.id.accessibility_custom_action_26, C3067R.id.accessibility_custom_action_27, C3067R.id.accessibility_custom_action_28, C3067R.id.accessibility_custom_action_29, C3067R.id.accessibility_custom_action_30, C3067R.id.accessibility_custom_action_31);

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public C1744c0 idToBeforeMap;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public C1744c0 idToAfterMap;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final String ExtraDataTestTraversalBeforeVal;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final String ExtraDataTestTraversalAfterVal;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final C26285w urlSpanCache;

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public C1750e0<C3494l2> previousSemanticsNodes;

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public C3494l2 previousSemanticsRoot;

    /* renamed from: H, reason: from kotlin metadata */
    public boolean checkingForSemanticsChanges;

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public final Runnable semanticsChangeChecker;

    /* renamed from: J, reason: from kotlin metadata */
    @NotNull
    public final List<C3489k2> scrollObservationScopes;

    /* renamed from: K, reason: from kotlin metadata */
    @NotNull
    public final Function1<C3489k2, Unit> scheduleScrollEventIfNeededLambda;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AndroidComposeView view;

    /* renamed from: b, reason: from kotlin metadata */
    public int hoveredVirtualViewId = Integer.MIN_VALUE;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public Function1<? super AccessibilityEvent, Boolean> onSendAccessibilityEvent = new m();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AccessibilityManager accessibilityManager;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean accessibilityForceEnabledForTesting;

    /* renamed from: f, reason: from kotlin metadata */
    public long SendRecurringAccessibilityEventsIntervalMillis;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final AccessibilityManager.AccessibilityStateChangeListener enabledStateListener;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateListener;

    /* renamed from: i, reason: from kotlin metadata */
    public List<AccessibilityServiceInfo> enabledServices;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Handler handler;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public e nodeProvider;

    /* renamed from: l, reason: from kotlin metadata */
    public int focusedVirtualViewId;

    /* renamed from: m, reason: from kotlin metadata */
    public C53645j currentlyFocusedANI;

    /* renamed from: n, reason: from kotlin metadata */
    public boolean sendingFocusAffectingEvent;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final C1750e0<ScrollAxisRange> pendingHorizontalScrollEvents;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final C1750e0<ScrollAxisRange> pendingVerticalScrollEvents;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public C1742b1<C1742b1<CharSequence>> actionIdToLabel;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public C1742b1<C1762k0<CharSequence>> labelToActionId;

    /* renamed from: s, reason: from kotlin metadata */
    public int accessibilityCursorPosition;

    /* renamed from: t, reason: from kotlin metadata */
    public Integer previousTraversedNode;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final C1740b<LayoutNode> subtreeChangedLayoutNodes;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC88748g<Unit> boundsUpdateChannel;

    /* renamed from: w, reason: from kotlin metadata */
    public boolean currentSemanticsNodesInvalidated;

    /* renamed from: x, reason: from kotlin metadata */
    public g pendingTextTraversedEvent;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public AbstractC1769o<C3499m2> currentSemanticsNodes;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public C1752f0 paneDisplayed;

    /* compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, m122960d2 = {"androidx/compose/ui/platform/v$a", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "view", "", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.v$a */
    public static final class a implements View.OnAttachStateChangeListener {
        public a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@NotNull View view) {
            AccessibilityManager accessibilityManager = C3537v.this.accessibilityManager;
            C3537v c3537v = C3537v.this;
            accessibilityManager.addAccessibilityStateChangeListener(c3537v.enabledStateListener);
            accessibilityManager.addTouchExplorationStateChangeListener(c3537v.touchExplorationStateListener);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@NotNull View view) {
            C3537v.this.handler.removeCallbacks(C3537v.this.semanticsChangeChecker);
            AccessibilityManager accessibilityManager = C3537v.this.accessibilityManager;
            C3537v c3537v = C3537v.this;
            accessibilityManager.removeAccessibilityStateChangeListener(c3537v.enabledStateListener);
            accessibilityManager.removeTouchExplorationStateChangeListener(c3537v.touchExplorationStateListener);
        }
    }

    /* compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/ui/platform/v$b;", "", "<init>", "()V", "Ln3/j;", "info", "Lv1/n;", "semanticsNode", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln3/j;Lv1/n;)V", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.v$b */
    public static final class b {

        /* renamed from: a */
        @NotNull
        public static final b f19793a = new b();

        @JvmStatic
        /* renamed from: a */
        public static final void m15321a(@NotNull C53645j info, @NotNull C77029n semanticsNode) {
            AccessibilityAction accessibilityAction;
            if (!C3549y.m15364h(semanticsNode) || (accessibilityAction = (AccessibilityAction) C77027l.m241492a(semanticsNode.getUnmergedConfig(), C77025j.f312832a.m241475w())) == null) {
                return;
            }
            info.m168175b(new C53645j.a(R.id.accessibilityActionSetProgress, accessibilityAction.getLabel()));
        }
    }

    /* compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/ui/platform/v$c;", "", "<init>", "()V", "Ln3/j;", "info", "Lv1/n;", "semanticsNode", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln3/j;Lv1/n;)V", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.v$c */
    public static final class c {

        /* renamed from: a */
        @NotNull
        public static final c f19794a = new c();

        @JvmStatic
        /* renamed from: a */
        public static final void m15322a(@NotNull C53645j info, @NotNull C77029n semanticsNode) {
            if (C3549y.m15364h(semanticsNode)) {
                C77026k unmergedConfig = semanticsNode.getUnmergedConfig();
                C77025j c77025j = C77025j.f312832a;
                AccessibilityAction accessibilityAction = (AccessibilityAction) C77027l.m241492a(unmergedConfig, c77025j.m241469q());
                if (accessibilityAction != null) {
                    info.m168175b(new C53645j.a(R.id.accessibilityActionPageUp, accessibilityAction.getLabel()));
                }
                AccessibilityAction accessibilityAction2 = (AccessibilityAction) C77027l.m241492a(semanticsNode.getUnmergedConfig(), c77025j.m241466n());
                if (accessibilityAction2 != null) {
                    info.m168175b(new C53645j.a(R.id.accessibilityActionPageDown, accessibilityAction2.getLabel()));
                }
                AccessibilityAction accessibilityAction3 = (AccessibilityAction) C77027l.m241492a(semanticsNode.getUnmergedConfig(), c77025j.m241467o());
                if (accessibilityAction3 != null) {
                    info.m168175b(new C53645j.a(R.id.accessibilityActionPageLeft, accessibilityAction3.getLabel()));
                }
                AccessibilityAction accessibilityAction4 = (AccessibilityAction) C77027l.m241492a(semanticsNode.getUnmergedConfig(), c77025j.m241468p());
                if (accessibilityAction4 != null) {
                    info.m168175b(new C53645j.a(R.id.accessibilityActionPageRight, accessibilityAction4.getLabel()));
                }
            }
        }
    }

    /* compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\b¨\u0006\u0017"}, m122960d2 = {"Landroidx/compose/ui/platform/v$e;", "Ln3/k;", "<init>", "(Landroidx/compose/ui/platform/v;)V", "", "virtualViewId", "Ln3/j;", "b", "(I)Ln3/j;", "action", "Landroid/os/Bundle;", Condition.JSON_PROPERTY_ARGUMENTS, "", PhoneLaunchActivity.TAG, "(IILandroid/os/Bundle;)Z", "info", "", "extraDataKey", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILn3/j;Ljava/lang/String;Landroid/os/Bundle;)V", "focus", "d", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.v$e */
    public final class e extends C53646k {
        public e() {
        }

        @Override // p438n3.C53646k
        /* renamed from: a */
        public void mo15323a(int virtualViewId, @NotNull C53645j info, @NotNull String extraDataKey, Bundle arguments) {
            C3537v.this.m15315x(virtualViewId, info, extraDataKey, arguments);
        }

        @Override // p438n3.C53646k
        /* renamed from: b */
        public C53645j mo15324b(int virtualViewId) {
            C53645j c53645jM15266D = C3537v.this.m15266D(virtualViewId);
            C3537v c3537v = C3537v.this;
            if (c3537v.sendingFocusAffectingEvent && virtualViewId == c3537v.focusedVirtualViewId) {
                c3537v.currentlyFocusedANI = c53645jM15266D;
            }
            return c53645jM15266D;
        }

        @Override // p438n3.C53646k
        /* renamed from: d */
        public C53645j mo15325d(int focus) {
            return mo15324b(C3537v.this.focusedVirtualViewId);
        }

        @Override // p438n3.C53646k
        /* renamed from: f */
        public boolean mo15326f(int virtualViewId, int action, Bundle arguments) {
            return C3537v.this.m15304g0(virtualViewId, action, arguments);
        }
    }

    /* compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u0006\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\t¨\u0006\n"}, m122960d2 = {"Landroidx/compose/ui/platform/v$f;", "Ljava/util/Comparator;", "Lv1/n;", "Lkotlin/Comparator;", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "", "(Lv1/n;Lv1/n;)I", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.v$f */
    public static final class f implements Comparator<C77029n> {

        /* renamed from: d */
        @NotNull
        public static final f f19796d = new f();

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(@NotNull C77029n a14, @NotNull C77029n b14) {
            C21063i c21063iM241513j = a14.m241513j();
            C21063i c21063iM241513j2 = b14.m241513j();
            int iCompare = Float.compare(c21063iM241513j.m61930o(), c21063iM241513j2.m61930o());
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompare2 = Float.compare(c21063iM241513j.m61933r(), c21063iM241513j2.m61933r());
            if (iCompare2 != 0) {
                return iCompare2;
            }
            int iCompare3 = Float.compare(c21063iM241513j.m61924i(), c21063iM241513j2.m61924i());
            return iCompare3 != 0 ? iCompare3 : Float.compare(c21063iM241513j.m61931p(), c21063iM241513j2.m61931p());
        }
    }

    /* compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\r\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Landroidx/compose/ui/platform/v$g;", "", "Lv1/n;", "node", "", "action", "granularity", "fromIndex", "toIndex", "", "traverseTime", "<init>", "(Lv1/n;IIIIJ)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lv1/n;", "d", "()Lv1/n;", "b", "I", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", PhoneLaunchActivity.TAG, "J", "()J", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.v$g */
    public static final class g {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final C77029n node;

        /* renamed from: b, reason: from kotlin metadata */
        public final int action;

        /* renamed from: c, reason: from kotlin metadata */
        public final int granularity;

        /* renamed from: d, reason: from kotlin metadata */
        public final int fromIndex;

        /* renamed from: e, reason: from kotlin metadata */
        public final int toIndex;

        /* renamed from: f, reason: from kotlin metadata */
        public final long traverseTime;

        public g(@NotNull C77029n c77029n, int i14, int i15, int i16, int i17, long j14) {
            this.node = c77029n;
            this.action = i14;
            this.granularity = i15;
            this.fromIndex = i16;
            this.toIndex = i17;
            this.traverseTime = j14;
        }

        /* renamed from: a, reason: from getter */
        public final int getAction() {
            return this.action;
        }

        /* renamed from: b, reason: from getter */
        public final int getFromIndex() {
            return this.fromIndex;
        }

        /* renamed from: c, reason: from getter */
        public final int getGranularity() {
            return this.granularity;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final C77029n getNode() {
            return this.node;
        }

        /* renamed from: e, reason: from getter */
        public final int getToIndex() {
            return this.toIndex;
        }

        /* renamed from: f, reason: from getter */
        public final long getTraverseTime() {
            return this.traverseTime;
        }
    }

    /* compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u0006\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\t¨\u0006\n"}, m122960d2 = {"Landroidx/compose/ui/platform/v$h;", "Ljava/util/Comparator;", "Lv1/n;", "Lkotlin/Comparator;", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "", "(Lv1/n;Lv1/n;)I", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.v$h */
    public static final class h implements Comparator<C77029n> {

        /* renamed from: d */
        @NotNull
        public static final h f19803d = new h();

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(@NotNull C77029n a14, @NotNull C77029n b14) {
            C21063i c21063iM241513j = a14.m241513j();
            C21063i c21063iM241513j2 = b14.m241513j();
            int iCompare = Float.compare(c21063iM241513j2.m61931p(), c21063iM241513j.m61931p());
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompare2 = Float.compare(c21063iM241513j.m61933r(), c21063iM241513j2.m61933r());
            if (iCompare2 != 0) {
                return iCompare2;
            }
            int iCompare3 = Float.compare(c21063iM241513j.m61924i(), c21063iM241513j2.m61924i());
            return iCompare3 != 0 ? iCompare3 : Float.compare(c21063iM241513j2.m61930o(), c21063iM241513j.m61930o());
        }
    }

    /* compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\bÂ\u0002\u0018\u000026\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00020\u0001j\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0002`\u0006B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJC\u0010\t\u001a\u00020\u000b2\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00022\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0002H\u0016¢\u0006\u0004\b\t\u0010\f¨\u0006\r"}, m122960d2 = {"Landroidx/compose/ui/platform/v$i;", "Ljava/util/Comparator;", "Lkotlin/Pair;", "Ld1/i;", "", "Lv1/n;", "Lkotlin/Comparator;", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "", "(Lkotlin/Pair;Lkotlin/Pair;)I", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.v$i */
    public static final class i implements Comparator<Pair<? extends C21063i, ? extends List<C77029n>>> {

        /* renamed from: d */
        @NotNull
        public static final i f19804d = new i();

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(@NotNull Pair<C21063i, ? extends List<C77029n>> a14, @NotNull Pair<C21063i, ? extends List<C77029n>> b14) {
            int iCompare = Float.compare(a14.m122970e().m61933r(), b14.m122970e().m61933r());
            return iCompare != 0 ? iCompare : Float.compare(a14.m122970e().m61924i(), b14.m122970e().m61924i());
        }
    }

    /* compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.v$j */
    public /* synthetic */ class j {

        /* renamed from: a */
        public static final /* synthetic */ int[] f19805a;

        static {
            int[] iArr = new int[EnumC78664a.values().length];
            try {
                iArr[EnumC78664a.On.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC78664a.Off.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC78664a.Indeterminate.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f19805a = iArr;
        }
    }

    /* compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat", m123675f = "AndroidComposeViewAccessibilityDelegateCompat.android.kt", m123676l = {2247, 2280}, m123677m = "boundsUpdatesEventLoop$ui_release")
    /* renamed from: androidx.compose.ui.platform.v$k */
    public static final class k extends ContinuationImpl {

        /* renamed from: d */
        public Object f19806d;

        /* renamed from: e */
        public Object f19807e;

        /* renamed from: f */
        public Object f19808f;

        /* renamed from: g */
        public /* synthetic */ Object f19809g;

        /* renamed from: i */
        public int f19811i;

        public k(Continuation<? super k> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f19809g = obj;
            this.f19811i |= Integer.MIN_VALUE;
            return C3537v.this.m15319z(this);
        }
    }

    /* compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.v$l */
    public static final class l extends Lambda implements Function0<Boolean> {

        /* renamed from: d */
        public static final l f19812d = new l();

        public l() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroid/view/accessibility/AccessibilityEvent;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/accessibility/AccessibilityEvent;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.v$m */
    public static final class m extends Lambda implements Function1<AccessibilityEvent, Boolean> {
        public m() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull AccessibilityEvent accessibilityEvent) {
            return Boolean.valueOf(C3537v.this.getView().getParent().requestSendAccessibilityEvent(C3537v.this.getView(), accessibilityEvent));
        }
    }

    /* compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.v$n */
    public static final class n extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3489k2 f19814d;

        /* renamed from: e */
        public final /* synthetic */ C3537v f19815e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(C3489k2 c3489k2, C3537v c3537v) {
            super(0);
            this.f19814d = c3489k2;
            this.f19815e = c3537v;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C77029n semanticsNode;
            LayoutNode layoutNode;
            ScrollAxisRange horizontalScrollAxisRange = this.f19814d.getHorizontalScrollAxisRange();
            ScrollAxisRange verticalScrollAxisRange = this.f19814d.getVerticalScrollAxisRange();
            Float oldXValue = this.f19814d.getOldXValue();
            Float oldYValue = this.f19814d.getOldYValue();
            float fFloatValue = (horizontalScrollAxisRange == null || oldXValue == null) ? 0.0f : horizontalScrollAxisRange.m15396c().invoke().floatValue() - oldXValue.floatValue();
            float fFloatValue2 = (verticalScrollAxisRange == null || oldYValue == null) ? 0.0f : verticalScrollAxisRange.m15396c().invoke().floatValue() - oldYValue.floatValue();
            if (fFloatValue != 0.0f || fFloatValue2 != 0.0f) {
                int iM15308p0 = this.f19815e.m15308p0(this.f19814d.getSemanticsNodeId());
                C3499m2 c3499m2 = (C3499m2) this.f19815e.m15279L().m6180c(this.f19815e.focusedVirtualViewId);
                if (c3499m2 != null) {
                    C3537v c3537v = this.f19815e;
                    try {
                        C53645j c53645j = c3537v.currentlyFocusedANI;
                        if (c53645j != null) {
                            c53645j.m168180d0(c3537v.m15317y(c3499m2));
                            Unit unit = Unit.f159932a;
                        }
                    } catch (IllegalStateException unused) {
                        Unit unit2 = Unit.f159932a;
                    }
                }
                this.f19815e.getView().invalidate();
                C3499m2 c3499m22 = (C3499m2) this.f19815e.m15279L().m6180c(iM15308p0);
                if (c3499m22 != null && (semanticsNode = c3499m22.getSemanticsNode()) != null && (layoutNode = semanticsNode.getLayoutNode()) != null) {
                    C3537v c3537v2 = this.f19815e;
                    if (horizontalScrollAxisRange != null) {
                        c3537v2.pendingHorizontalScrollEvents.m6050t(iM15308p0, horizontalScrollAxisRange);
                    }
                    if (verticalScrollAxisRange != null) {
                        c3537v2.pendingVerticalScrollEvents.m6050t(iM15308p0, verticalScrollAxisRange);
                    }
                    c3537v2.m15301d0(layoutNode);
                }
            }
            if (horizontalScrollAxisRange != null) {
                this.f19814d.m15117g(horizontalScrollAxisRange.m15396c().invoke());
            }
            if (verticalScrollAxisRange != null) {
                this.f19814d.m15118h(verticalScrollAxisRange.m15396c().invoke());
            }
        }
    }

    /* compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/platform/k2;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/platform/k2;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.v$o */
    public static final class o extends Lambda implements Function1<C3489k2, Unit> {
        public o() {
            super(1);
        }

        /* renamed from: a */
        public final void m15337a(@NotNull C3489k2 c3489k2) {
            C3537v.this.m15307n0(c3489k2);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3489k2 c3489k2) {
            m15337a(c3489k2);
            return Unit.f159932a;
        }
    }

    /* compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/node/LayoutNode;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/node/LayoutNode;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.v$p */
    public static final class p extends Lambda implements Function1<LayoutNode, Boolean> {

        /* renamed from: d */
        public static final p f19817d = new p();

        public p() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull LayoutNode layoutNode) {
            C77026k c77026kM14222I = layoutNode.m14222I();
            boolean z14 = false;
            if (c77026kM14222I != null && c77026kM14222I.getIsMergingSemanticsOfDescendants()) {
                z14 = true;
            }
            return Boolean.valueOf(z14);
        }
    }

    /* compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/node/LayoutNode;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/node/LayoutNode;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.ui.platform.v$q */
    public static final class q extends Lambda implements Function1<LayoutNode, Boolean> {

        /* renamed from: d */
        public static final q f19818d = new q();

        public q() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull LayoutNode layoutNode) {
            return Boolean.valueOf(layoutNode.getNodes().m185352r(C59293p0.m185387a(8)));
        }
    }

    /* compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\u0010\u0002\u001a\u00020\u00042\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0005"}, m122960d2 = {"Lv1/n;", "kotlin.jvm.PlatformType", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "", "(Lv1/n;Lv1/n;)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.v$r */
    public static final class r extends Lambda implements Function2<C77029n, C77029n, Integer> {

        /* renamed from: d */
        public static final r f19819d = new r();

        /* compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.ui.platform.v$r$a */
        public static final class a extends Lambda implements Function0<Float> {

            /* renamed from: d */
            public static final a f19820d = new a();

            public a() {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Float invoke() {
                return Float.valueOf(0.0f);
            }
        }

        /* compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.ui.platform.v$r$b */
        public static final class b extends Lambda implements Function0<Float> {

            /* renamed from: d */
            public static final b f19821d = new b();

            public b() {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Float invoke() {
                return Float.valueOf(0.0f);
            }
        }

        public r() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(C77029n c77029n, C77029n c77029n2) {
            C77026k unmergedConfig = c77029n.getUnmergedConfig();
            C77032q c77032q = C77032q.f312889a;
            return Integer.valueOf(Float.compare(((Number) unmergedConfig.m241485q(c77032q.m241549H(), a.f19820d)).floatValue(), ((Number) c77029n2.getUnmergedConfig().m241485q(c77032q.m241549H(), b.f19821d)).floatValue()));
        }
    }

    public C3537v(@NotNull AndroidComposeView androidComposeView) {
        this.view = androidComposeView;
        Object systemService = androidComposeView.getContext().getSystemService(Constants.HOTEL_FILTER_ACCESSIBILITY);
        Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        this.accessibilityManager = accessibilityManager;
        this.SendRecurringAccessibilityEventsIntervalMillis = 100L;
        this.enabledStateListener = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: androidx.compose.ui.platform.s
            @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
            public final void onAccessibilityStateChanged(boolean z14) {
                C3537v.m15227H(this.f19743a, z14);
            }
        };
        this.touchExplorationStateListener = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: androidx.compose.ui.platform.t
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z14) {
                C3537v.m15230M0(this.f19744a, z14);
            }
        };
        this.enabledServices = accessibilityManager.getEnabledAccessibilityServiceList(-1);
        this.handler = new Handler(Looper.getMainLooper());
        this.nodeProvider = new e();
        this.focusedVirtualViewId = Integer.MIN_VALUE;
        this.pendingHorizontalScrollEvents = new C1750e0<>(0, 1, null);
        this.pendingVerticalScrollEvents = new C1750e0<>(0, 1, null);
        this.actionIdToLabel = new C1742b1<>(0, 1, null);
        this.labelToActionId = new C1742b1<>(0, 1, null);
        this.accessibilityCursorPosition = -1;
        this.subtreeChangedLayoutNodes = new C1740b<>(0, 1, null);
        this.boundsUpdateChannel = C88751j.m278926b(1, null, null, 6, null);
        this.currentSemanticsNodesInvalidated = true;
        this.currentSemanticsNodes = C1771p.m6205a();
        this.paneDisplayed = new C1752f0(0, 1, null);
        this.idToBeforeMap = new C1744c0(0, 1, null);
        this.idToAfterMap = new C1744c0(0, 1, null);
        this.ExtraDataTestTraversalBeforeVal = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.ExtraDataTestTraversalAfterVal = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.urlSpanCache = new C26285w();
        this.previousSemanticsNodes = C1771p.m6206b();
        this.previousSemanticsRoot = new C3494l2(androidComposeView.getSemanticsOwner().m241541a(), C1771p.m6205a());
        androidComposeView.addOnAttachStateChangeListener(new a());
        this.semanticsChangeChecker = new Runnable() { // from class: androidx.compose.ui.platform.u
            @Override // java.lang.Runnable
            public final void run() {
                C3537v.m15250o0(this.f19747d);
            }
        };
        this.scrollObservationScopes = new ArrayList();
        this.scheduleScrollEventIfNeededLambda = new o();
    }

    /* renamed from: H */
    public static final void m15227H(C3537v c3537v, boolean z14) {
        c3537v.enabledServices = z14 ? c3537v.accessibilityManager.getEnabledAccessibilityServiceList(-1) : C41063f.m123527n();
    }

    /* renamed from: H0 */
    public static final int m15228H0(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    /* renamed from: I0 */
    public static final boolean m15229I0(ArrayList<Pair<C21063i, List<C77029n>>> arrayList, C77029n c77029n) {
        float fM61933r = c77029n.m241513j().m61933r();
        float fM61924i = c77029n.m241513j().m61924i();
        boolean z14 = fM61933r >= fM61924i;
        int iM123529p = C41063f.m123529p(arrayList);
        if (iM123529p >= 0) {
            int i14 = 0;
            while (true) {
                C21063i c21063iM122970e = arrayList.get(i14).m122970e();
                boolean z15 = c21063iM122970e.m61933r() >= c21063iM122970e.m61924i();
                if (!z14 && !z15 && Math.max(fM61933r, c21063iM122970e.m61933r()) < Math.min(fM61924i, c21063iM122970e.m61924i())) {
                    arrayList.set(i14, new Pair<>(c21063iM122970e.m61938w(0.0f, fM61933r, Float.POSITIVE_INFINITY, fM61924i), arrayList.get(i14).m122971f()));
                    arrayList.get(i14).m122971f().add(c77029n);
                    return true;
                }
                if (i14 == iM123529p) {
                    break;
                }
                i14++;
            }
        }
        return false;
    }

    /* renamed from: M0 */
    public static final void m15230M0(C3537v c3537v, boolean z14) {
        c3537v.enabledServices = c3537v.accessibilityManager.getEnabledAccessibilityServiceList(-1);
    }

    /* renamed from: h0 */
    public static final boolean m15239h0(ScrollAxisRange scrollAxisRange, float f14) {
        if (f14 >= 0.0f || scrollAxisRange.m15396c().invoke().floatValue() <= 0.0f) {
            return f14 > 0.0f && scrollAxisRange.m15396c().invoke().floatValue() < scrollAxisRange.m15394a().invoke().floatValue();
        }
        return true;
    }

    /* renamed from: i0 */
    public static final float m15241i0(float f14, float f15) {
        if (Math.signum(f14) == Math.signum(f15)) {
            return Math.abs(f14) < Math.abs(f15) ? f14 : f15;
        }
        return 0.0f;
    }

    /* renamed from: k0 */
    public static final boolean m15244k0(ScrollAxisRange scrollAxisRange) {
        if (scrollAxisRange.m15396c().invoke().floatValue() <= 0.0f || scrollAxisRange.getReverseScrolling()) {
            return scrollAxisRange.m15396c().invoke().floatValue() < scrollAxisRange.m15394a().invoke().floatValue() && scrollAxisRange.getReverseScrolling();
        }
        return true;
    }

    /* renamed from: l0 */
    public static final boolean m15246l0(ScrollAxisRange scrollAxisRange) {
        if (scrollAxisRange.m15396c().invoke().floatValue() >= scrollAxisRange.m15394a().invoke().floatValue() || scrollAxisRange.getReverseScrolling()) {
            return scrollAxisRange.m15396c().invoke().floatValue() > 0.0f && scrollAxisRange.getReverseScrolling();
        }
        return true;
    }

    /* renamed from: o0 */
    public static final void m15250o0(C3537v c3537v) {
        Trace.beginSection("measureAndLayout");
        try {
            InterfaceC3387m.m14693b(c3537v.view, false, 1, null);
            Unit unit = Unit.f159932a;
            Trace.endSection();
            Trace.beginSection("checkForSemanticsChanges");
            try {
                c3537v.m15264C();
                Trace.endSection();
                c3537v.checkingForSemanticsChanges = false;
            } finally {
            }
        } finally {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: t0 */
    public static /* synthetic */ boolean m15256t0(C3537v c3537v, int i14, int i15, Integer num, List list, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            num = null;
        }
        if ((i16 & 8) != 0) {
            list = null;
        }
        return c3537v.m15311s0(i14, i15, num, list);
    }

    /* renamed from: A */
    public final boolean m15260A(boolean vertical, int direction, long position) {
        if (Intrinsics.m123810e(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            return m15262B(m15279L(), vertical, direction, position);
        }
        return false;
    }

    /* renamed from: A0 */
    public final void m15261A0(C77029n node, C53645j info) {
        C77026k unmergedConfig = node.getUnmergedConfig();
        C77032q c77032q = C77032q.f312889a;
        if (unmergedConfig.m241481k(c77032q.m241558h())) {
            info.m168195l0(true);
            info.m168202p0((CharSequence) C77027l.m241492a(node.getUnmergedConfig(), c77032q.m241558h()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d7  */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m15262B(androidx.collection.AbstractC1769o<androidx.compose.p019ui.platform.C3499m2> r21, boolean r22, int r23, long r24) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.platform.C3537v.m15262B(androidx.collection.o, boolean, int, long):boolean");
    }

    /* renamed from: B0 */
    public final void m15263B0(C77029n node, C53645j info) {
        info.m168182e0(m15288Q(node));
    }

    /* renamed from: C */
    public final void m15264C() {
        Trace.beginSection("sendAccessibilitySemanticsStructureChangeEvents");
        try {
            if (m15298a0()) {
                m15309q0(this.view.getSemanticsOwner().m241541a(), this.previousSemanticsRoot);
            }
            Unit unit = Unit.f159932a;
            Trace.endSection();
            Trace.beginSection("sendSemanticsPropertyChangeEvents");
            try {
                m15314w0(m15279L());
                Trace.endSection();
                Trace.beginSection("updateSemanticsNodesCopyAndPanes");
                try {
                    m15287P0();
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    /* renamed from: C0 */
    public final void m15265C0(long j14) {
        this.SendRecurringAccessibilityEventsIntervalMillis = j14;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: D */
    public final C53645j m15266D(int virtualViewId) {
        InterfaceC4149x lifecycleOwner;
        AbstractC4126q lifecycle;
        AndroidComposeView.C3390b viewTreeOwners = this.view.getViewTreeOwners();
        if (((viewTreeOwners == null || (lifecycleOwner = viewTreeOwners.getLifecycleOwner()) == null || (lifecycle = lifecycleOwner.getLifecycle()) == null) ? null : lifecycle.getState()) == AbstractC4126q.b.DESTROYED) {
            return null;
        }
        C53645j c53645jM168121U = C53645j.m168121U();
        C3499m2 c3499m2M6180c = m15279L().m6180c(virtualViewId);
        if (c3499m2M6180c == null) {
            return null;
        }
        C77029n semanticsNode = c3499m2M6180c.getSemanticsNode();
        if (virtualViewId == -1) {
            ViewParent parentForAccessibility = this.view.getParentForAccessibility();
            c53645jM168121U.m168133C0(parentForAccessibility instanceof View ? (View) parentForAccessibility : null);
        } else {
            C77029n c77029nM241520r = semanticsNode.m241520r();
            Integer numValueOf = c77029nM241520r != null ? Integer.valueOf(c77029nM241520r.getId()) : null;
            if (numValueOf == null) {
                C56809a.m177184c("semanticsNode " + virtualViewId + " has null parent");
                throw new KotlinNothingValueException();
            }
            int iIntValue = numValueOf.intValue();
            c53645jM168121U.m168135D0(this.view, iIntValue != this.view.getSemanticsOwner().m241541a().getId() ? iIntValue : -1);
        }
        c53645jM168121U.m168151L0(this.view, virtualViewId);
        c53645jM168121U.m168180d0(m15317y(c3499m2M6180c));
        m15305j0(virtualViewId, c53645jM168121U, semanticsNode);
        return c53645jM168121U;
    }

    /* renamed from: D0 */
    public final void m15267D0(C77029n node, C53645j info) {
        info.m168153M0(m15289R(node));
    }

    /* renamed from: E */
    public final String m15268E(C77029n node) {
        C77026k c77026kM241516n = node.m241505a().m241516n();
        C77032q c77032q = C77032q.f312889a;
        Collection collection = (Collection) C77027l.m241492a(c77026kM241516n, c77032q.m241554d());
        if (collection != null && !collection.isEmpty()) {
            return null;
        }
        Collection collection2 = (Collection) C77027l.m241492a(c77026kM241516n, c77032q.m241545D());
        if (collection2 != null && !collection2.isEmpty()) {
            return null;
        }
        CharSequence charSequence = (CharSequence) C77027l.m241492a(c77026kM241516n, c77032q.m241557g());
        if (charSequence == null || charSequence.length() == 0) {
            return this.view.getContext().getResources().getString(C3067R.string.state_empty);
        }
        return null;
    }

    /* renamed from: E0 */
    public final void m15269E0(C77029n node, C53645j info) {
        C81400d c81400dM15290S = m15290S(node);
        info.m168155N0(c81400dM15290S != null ? m15280L0(c81400dM15290S) : null);
    }

    /* renamed from: F */
    public final AccessibilityEvent m15270F(int virtualViewId, Integer fromIndex, Integer toIndex, Integer itemCount, CharSequence text) {
        AccessibilityEvent accessibilityEventCreateEvent = createEvent(virtualViewId, Segment.SIZE);
        if (fromIndex != null) {
            accessibilityEventCreateEvent.setFromIndex(fromIndex.intValue());
        }
        if (toIndex != null) {
            accessibilityEventCreateEvent.setToIndex(toIndex.intValue());
        }
        if (itemCount != null) {
            accessibilityEventCreateEvent.setItemCount(itemCount.intValue());
        }
        if (text != null) {
            accessibilityEventCreateEvent.getText().add(text);
        }
        return accessibilityEventCreateEvent;
    }

    /* renamed from: F0 */
    public final void m15271F0() {
        this.idToBeforeMap.m6006i();
        this.idToAfterMap.m6006i();
        C3499m2 c3499m2M6180c = m15279L().m6180c(-1);
        C77029n semanticsNode = c3499m2M6180c != null ? c3499m2M6180c.getSemanticsNode() : null;
        Intrinsics.m123812g(semanticsNode);
        List<C77029n> listM15276J0 = m15276J0(C3549y.m15367k(semanticsNode), C41063f.m123533t(semanticsNode));
        int iM123529p = C41063f.m123529p(listM15276J0);
        int i14 = 1;
        if (1 > iM123529p) {
            return;
        }
        while (true) {
            int id4 = listM15276J0.get(i14 - 1).getId();
            int id5 = listM15276J0.get(i14).getId();
            this.idToBeforeMap.m6014q(id4, id5);
            this.idToAfterMap.m6014q(id5, id4);
            if (i14 == iM123529p) {
                return;
            } else {
                i14++;
            }
        }
    }

    /* renamed from: G */
    public final boolean m15272G(@NotNull MotionEvent event) {
        if (!m15300c0()) {
            return false;
        }
        int action = event.getAction();
        if (action == 7 || action == 9) {
            int iM15295X = m15295X(event.getX(), event.getY());
            boolean zDispatchGenericMotionEvent = this.view.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(event);
            updateHoveredVirtualView(iM15295X);
            if (iM15295X == Integer.MIN_VALUE) {
                return zDispatchGenericMotionEvent;
            }
            return true;
        }
        if (action != 10) {
            return false;
        }
        if (this.hoveredVirtualViewId == Integer.MIN_VALUE) {
            return this.view.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(event);
        }
        updateHoveredVirtualView(Integer.MIN_VALUE);
        return true;
    }

    /* renamed from: G0 */
    public final List<C77029n> m15273G0(boolean layoutIsRtl, ArrayList<C77029n> parentListToSort, C1750e0<List<C77029n>> containerChildrenMapping) {
        ArrayList arrayList = new ArrayList();
        int iM123529p = C41063f.m123529p(parentListToSort);
        int size = 0;
        if (iM123529p >= 0) {
            int i14 = 0;
            while (true) {
                C77029n c77029n = parentListToSort.get(i14);
                if (i14 == 0 || !m15229I0(arrayList, c77029n)) {
                    arrayList.add(new Pair(c77029n.m241513j(), C41063f.m123533t(c77029n)));
                }
                if (i14 == iM123529p) {
                    break;
                }
                i14++;
            }
        }
        C41067j.m123543D(arrayList, i.f19804d);
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        for (int i15 = 0; i15 < size2; i15++) {
            Pair pair = (Pair) arrayList.get(i15);
            C41067j.m123543D((List) pair.m122971f(), new C3545x(new C3541w(layoutIsRtl ? h.f19803d : f.f19796d, LayoutNode.INSTANCE.m14336b())));
            arrayList2.addAll((Collection) pair.m122971f());
        }
        final r rVar = r.f19819d;
        C41067j.m123543D(arrayList2, new Comparator() { // from class: androidx.compose.ui.platform.r
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C3537v.m15228H0(rVar, obj, obj2);
            }
        });
        while (size <= C41063f.m123529p(arrayList2)) {
            List<C77029n> listM6180c = containerChildrenMapping.m6180c(((C77029n) arrayList2.get(size)).getId());
            if (listM6180c != null) {
                if (m15299b0((C77029n) arrayList2.get(size))) {
                    size++;
                } else {
                    arrayList2.remove(size);
                }
                arrayList2.addAll(size, listM6180c);
                size += listM6180c.size();
            } else {
                size++;
            }
        }
        return arrayList2;
    }

    /* renamed from: I */
    public final void m15274I(C77029n currNode, ArrayList<C77029n> geometryList, C1750e0<List<C77029n>> containerMapToChildren) {
        boolean zM15367k = C3549y.m15367k(currNode);
        boolean zBooleanValue = ((Boolean) currNode.getUnmergedConfig().m241485q(C77032q.f312889a.m241569s(), l.f19812d)).booleanValue();
        if ((zBooleanValue || m15299b0(currNode)) && m15279L().m6179b(currNode.getId())) {
            geometryList.add(currNode);
        }
        if (zBooleanValue) {
            containerMapToChildren.m6050t(currNode.getId(), m15276J0(zM15367k, CollectionsKt.m123358t1(currNode.m241514k())));
            return;
        }
        List<C77029n> listM241514k = currNode.m241514k();
        int size = listM241514k.size();
        for (int i14 = 0; i14 < size; i14++) {
            m15274I(listM241514k.get(i14), geometryList, containerMapToChildren);
        }
    }

    /* renamed from: J */
    public final int m15275J(C77029n node) {
        C77026k unmergedConfig = node.getUnmergedConfig();
        C77032q c77032q = C77032q.f312889a;
        return (unmergedConfig.m241481k(c77032q.m241554d()) || !node.getUnmergedConfig().m241481k(c77032q.m241546E())) ? this.accessibilityCursorPosition : C81433t0.m257762i(((C81433t0) node.getUnmergedConfig().m241484p(c77032q.m241546E())).getPackedValue());
    }

    /* renamed from: J0 */
    public final List<C77029n> m15276J0(boolean layoutIsRtl, List<C77029n> listToSort) {
        C1750e0<List<C77029n>> c1750e0M6206b = C1771p.m6206b();
        ArrayList<C77029n> arrayList = new ArrayList<>();
        int size = listToSort.size();
        for (int i14 = 0; i14 < size; i14++) {
            m15274I(listToSort.get(i14), arrayList, c1750e0M6206b);
        }
        return m15273G0(layoutIsRtl, arrayList, c1750e0M6206b);
    }

    /* renamed from: K */
    public final int m15277K(C77029n node) {
        C77026k unmergedConfig = node.getUnmergedConfig();
        C77032q c77032q = C77032q.f312889a;
        return (unmergedConfig.m241481k(c77032q.m241554d()) || !node.getUnmergedConfig().m241481k(c77032q.m241546E())) ? this.accessibilityCursorPosition : C81433t0.m257767n(((C81433t0) node.getUnmergedConfig().m241484p(c77032q.m241546E())).getPackedValue());
    }

    /* renamed from: K0 */
    public final RectF m15278K0(C77029n textNode, C21063i bounds) {
        if (textNode == null) {
            return null;
        }
        C21063i c21063iM61917B = bounds.m61917B(textNode.m241521s());
        C21063i c21063iM241512i = textNode.m241512i();
        C21063i c21063iM61939x = c21063iM61917B.m61941z(c21063iM241512i) ? c21063iM61917B.m61939x(c21063iM241512i) : null;
        if (c21063iM61939x == null) {
            return null;
        }
        long jM14785w0 = this.view.m14785w0(C21062h.m61909a(c21063iM61939x.m61930o(), c21063iM61939x.m61933r()));
        long jM14785w02 = this.view.m14785w0(C21062h.m61909a(c21063iM61939x.m61931p(), c21063iM61939x.m61924i()));
        return new RectF(C21061g.m61896m(jM14785w0), C21061g.m61897n(jM14785w0), C21061g.m61896m(jM14785w02), C21061g.m61897n(jM14785w02));
    }

    /* renamed from: L */
    public final AbstractC1769o<C3499m2> m15279L() {
        if (this.currentSemanticsNodesInvalidated) {
            this.currentSemanticsNodesInvalidated = false;
            this.currentSemanticsNodes = C3504n2.m15167b(this.view.getSemanticsOwner());
            if (m15298a0()) {
                m15271F0();
            }
        }
        return this.currentSemanticsNodes;
    }

    /* renamed from: L0 */
    public final SpannableString m15280L0(C81400d c81400d) {
        return (SpannableString) m15285O0(C26263a.m77976b(c81400d, this.view.getDensity(), this.view.getFontFamilyResolver(), this.urlSpanCache), 100000);
    }

    @NotNull
    /* renamed from: M, reason: from getter */
    public final String getExtraDataTestTraversalAfterVal() {
        return this.ExtraDataTestTraversalAfterVal;
    }

    @NotNull
    /* renamed from: N, reason: from getter */
    public final String getExtraDataTestTraversalBeforeVal() {
        return this.ExtraDataTestTraversalBeforeVal;
    }

    /* renamed from: N0 */
    public final boolean m15283N0(C77029n node, int granularity, boolean forward, boolean extendSelection) {
        int iM15277K;
        int i14;
        int id4 = node.getId();
        Integer num = this.previousTraversedNode;
        if (num == null || id4 != num.intValue()) {
            this.accessibilityCursorPosition = -1;
            this.previousTraversedNode = Integer.valueOf(node.getId());
        }
        String strM15291T = m15291T(node);
        boolean z14 = false;
        if (strM15291T != null && strM15291T.length() != 0) {
            InterfaceC3461f interfaceC3461fM15292U = m15292U(node, granularity);
            if (interfaceC3461fM15292U == null) {
                return false;
            }
            int iM15275J = m15275J(node);
            if (iM15275J == -1) {
                iM15275J = forward ? 0 : strM15291T.length();
            }
            int[] iArrMo14904a = forward ? interfaceC3461fM15292U.mo14904a(iM15275J) : interfaceC3461fM15292U.mo14905b(iM15275J);
            if (iArrMo14904a == null) {
                return false;
            }
            int i15 = iArrMo14904a[0];
            z14 = true;
            int i16 = iArrMo14904a[1];
            if (extendSelection && m15297Z(node)) {
                iM15277K = m15277K(node);
                if (iM15277K == -1) {
                    iM15277K = forward ? i15 : i16;
                }
                i14 = forward ? i16 : i15;
            } else {
                iM15277K = forward ? i16 : i15;
                i14 = iM15277K;
            }
            this.pendingTextTraversedEvent = new g(node, forward ? 256 : 512, granularity, i15, i16, SystemClock.uptimeMillis());
            m15320z0(node, iM15277K, i14, true);
        }
        return z14;
    }

    @NotNull
    /* renamed from: O, reason: from getter */
    public final C1744c0 getIdToAfterMap() {
        return this.idToAfterMap;
    }

    /* renamed from: O0 */
    public final <T extends CharSequence> T m15285O0(T text, int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("size should be greater than 0");
        }
        if (text == null || text.length() == 0 || text.length() <= size) {
            return text;
        }
        int i14 = size - 1;
        if (Character.isHighSurrogate(text.charAt(i14)) && Character.isLowSurrogate(text.charAt(size))) {
            size = i14;
        }
        T t14 = (T) text.subSequence(0, size);
        Intrinsics.m123813h(t14, "null cannot be cast to non-null type T of androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.trimToSize");
        return t14;
    }

    @NotNull
    /* renamed from: P, reason: from getter */
    public final C1744c0 getIdToBeforeMap() {
        return this.idToBeforeMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x014e  */
    /* renamed from: P0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m15287P0() {
        /*
            Method dump skipped, instructions count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.platform.C3537v.m15287P0():void");
    }

    /* renamed from: Q */
    public final boolean m15288Q(C77029n node) {
        C77026k unmergedConfig = node.getUnmergedConfig();
        C77032q c77032q = C77032q.f312889a;
        EnumC78664a enumC78664a = (EnumC78664a) C77027l.m241492a(unmergedConfig, c77032q.m241548G());
        C77024i c77024i = (C77024i) C77027l.m241492a(node.getUnmergedConfig(), c77032q.m241575y());
        boolean z14 = enumC78664a != null;
        if (((Boolean) C77027l.m241492a(node.getUnmergedConfig(), c77032q.m241542A())) != null) {
            if (!(c77024i != null ? C77024i.m241441k(c77024i.getValue(), C77024i.INSTANCE.m241451g()) : false)) {
                return true;
            }
        }
        return z14;
    }

    /* renamed from: R */
    public final String m15289R(C77029n node) throws Resources.NotFoundException {
        C77026k unmergedConfig = node.getUnmergedConfig();
        C77032q c77032q = C77032q.f312889a;
        Object objM241492a = C77027l.m241492a(unmergedConfig, c77032q.m241543B());
        EnumC78664a enumC78664a = (EnumC78664a) C77027l.m241492a(node.getUnmergedConfig(), c77032q.m241548G());
        C77024i c77024i = (C77024i) C77027l.m241492a(node.getUnmergedConfig(), c77032q.m241575y());
        if (enumC78664a != null) {
            int i14 = j.f19805a[enumC78664a.ordinal()];
            if (i14 == 1) {
                if ((c77024i == null ? false : C77024i.m241441k(c77024i.getValue(), C77024i.INSTANCE.m241450f())) && objM241492a == null) {
                    objM241492a = this.view.getContext().getResources().getString(C3067R.string.state_on);
                }
            } else if (i14 == 2) {
                if ((c77024i == null ? false : C77024i.m241441k(c77024i.getValue(), C77024i.INSTANCE.m241450f())) && objM241492a == null) {
                    objM241492a = this.view.getContext().getResources().getString(C3067R.string.state_off);
                }
            } else if (i14 == 3 && objM241492a == null) {
                objM241492a = this.view.getContext().getResources().getString(C3067R.string.indeterminate);
            }
        }
        Boolean bool = (Boolean) C77027l.m241492a(node.getUnmergedConfig(), c77032q.m241542A());
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if (!(c77024i == null ? false : C77024i.m241441k(c77024i.getValue(), C77024i.INSTANCE.m241451g())) && objM241492a == null) {
                objM241492a = zBooleanValue ? this.view.getContext().getResources().getString(C3067R.string.selected) : this.view.getContext().getResources().getString(C3067R.string.not_selected);
            }
        }
        ProgressBarRangeInfo progressBarRangeInfo = (ProgressBarRangeInfo) C77027l.m241492a(node.getUnmergedConfig(), c77032q.m241574x());
        if (progressBarRangeInfo != null) {
            if (progressBarRangeInfo != ProgressBarRangeInfo.INSTANCE.m241430a()) {
                if (objM241492a == null) {
                    ClosedFloatingPointRange<Float> closedFloatingPointRangeM241428c = progressBarRangeInfo.m241428c();
                    float current = ((closedFloatingPointRangeM241428c.mo123923k().floatValue() - closedFloatingPointRangeM241428c.getStart().floatValue()) > 0.0f ? 1 : ((closedFloatingPointRangeM241428c.mo123923k().floatValue() - closedFloatingPointRangeM241428c.getStart().floatValue()) == 0.0f ? 0 : -1)) == 0 ? 0.0f : (progressBarRangeInfo.getCurrent() - closedFloatingPointRangeM241428c.getStart().floatValue()) / (closedFloatingPointRangeM241428c.mo123923k().floatValue() - closedFloatingPointRangeM241428c.getStart().floatValue());
                    if (current < 0.0f) {
                        current = 0.0f;
                    }
                    if (current > 1.0f) {
                        current = 1.0f;
                    }
                    if (!(current == 0.0f)) {
                        iM123979q = (current == 1.0f ? 1 : 0) != 0 ? 100 : C41123b.m123979q(Math.round(current * 100), 1, 99);
                    }
                    objM241492a = this.view.getContext().getResources().getString(C3067R.string.template_percent, Integer.valueOf(iM123979q));
                }
            } else if (objM241492a == null) {
                objM241492a = this.view.getContext().getResources().getString(C3067R.string.in_progress);
            }
        }
        if (node.getUnmergedConfig().m241481k(c77032q.m241557g())) {
            objM241492a = m15268E(node);
        }
        return (String) objM241492a;
    }

    /* renamed from: S */
    public final C81400d m15290S(C77029n node) {
        C81400d c81400dM15293V = m15293V(node.getUnmergedConfig());
        List list = (List) C77027l.m241492a(node.getUnmergedConfig(), C77032q.f312889a.m241545D());
        return c81400dM15293V == null ? list != null ? (C81400d) CollectionsKt.firstOrNull(list) : null : c81400dM15293V;
    }

    /* renamed from: T */
    public final String m15291T(C77029n node) {
        C81400d c81400d;
        if (node == null) {
            return null;
        }
        C77026k unmergedConfig = node.getUnmergedConfig();
        C77032q c77032q = C77032q.f312889a;
        if (unmergedConfig.m241481k(c77032q.m241554d())) {
            return C53611a.m168071e((List) node.getUnmergedConfig().m241484p(c77032q.m241554d()), ",", null, null, 0, null, null, 62, null);
        }
        if (node.getUnmergedConfig().m241481k(c77032q.m241557g())) {
            C81400d c81400dM15293V = m15293V(node.getUnmergedConfig());
            if (c81400dM15293V != null) {
                return c81400dM15293V.getCom.expediagroup.ui.platform.mojo.protocol.model.TextNodeElement.JSON_PROPERTY_TEXT java.lang.String();
            }
            return null;
        }
        List list = (List) C77027l.m241492a(node.getUnmergedConfig(), c77032q.m241545D());
        if (list == null || (c81400d = (C81400d) CollectionsKt.firstOrNull(list)) == null) {
            return null;
        }
        return c81400d.getCom.expediagroup.ui.platform.mojo.protocol.model.TextNodeElement.JSON_PROPERTY_TEXT java.lang.String();
    }

    /* renamed from: U */
    public final InterfaceC3461f m15292U(C77029n node, int granularity) {
        String strM15291T;
        TextLayoutResult textLayoutResultM15170e;
        if (node == null || (strM15291T = m15291T(node)) == null || strM15291T.length() == 0) {
            return null;
        }
        if (granularity == 1) {
            C3441b c3441bM14907a = C3441b.INSTANCE.m14907a(this.view.getContext().getResources().getConfiguration().locale);
            c3441bM14907a.mo14884e(strM15291T);
            return c3441bM14907a;
        }
        if (granularity == 2) {
            C3466g c3466gM15047a = C3466g.INSTANCE.m15047a(this.view.getContext().getResources().getConfiguration().locale);
            c3466gM15047a.mo14884e(strM15291T);
            return c3466gM15047a;
        }
        if (granularity != 4) {
            if (granularity == 8) {
                C3456e c3456eM14992a = C3456e.INSTANCE.m14992a();
                c3456eM14992a.mo14884e(strM15291T);
                return c3456eM14992a;
            }
            if (granularity != 16) {
                return null;
            }
        }
        if (!node.getUnmergedConfig().m241481k(C77025j.f312832a.m241461i()) || (textLayoutResultM15170e = C3504n2.m15170e(node.getUnmergedConfig())) == null) {
            return null;
        }
        if (granularity == 4) {
            C3446c c3446cM14918a = C3446c.INSTANCE.m14918a();
            c3446cM14918a.m14917j(strM15291T, textLayoutResultM15170e);
            return c3446cM14918a;
        }
        C3451d c3451dM14968a = C3451d.INSTANCE.m14968a();
        c3451dM14968a.m14967j(strM15291T, textLayoutResultM15170e, node);
        return c3451dM14968a;
    }

    /* renamed from: V */
    public final C81400d m15293V(C77026k c77026k) {
        return (C81400d) C77027l.m241492a(c77026k, C77032q.f312889a.m241557g());
    }

    @NotNull
    /* renamed from: W, reason: from getter */
    public final AndroidComposeView getView() {
        return this.view;
    }

    /* renamed from: X */
    public final int m15295X(float x14, float y14) {
        int iM15308p0;
        InterfaceC3387m.m14693b(this.view, false, 1, null);
        C59296r c59296r = new C59296r();
        LayoutNode.m14188C0(this.view.getRoot(), C21062h.m61909a(x14, y14), c59296r, false, false, 12, null);
        int iM123529p = C41063f.m123529p(c59296r);
        while (true) {
            iM15308p0 = Integer.MIN_VALUE;
            if (-1 >= iM123529p) {
                break;
            }
            LayoutNode layoutNodeM185271m = C59269h.m185271m(c59296r.get(iM123529p));
            if (this.view.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(layoutNodeM185271m) != null) {
                return Integer.MIN_VALUE;
            }
            if (layoutNodeM185271m.getNodes().m185352r(C59293p0.m185387a(8))) {
                iM15308p0 = m15308p0(layoutNodeM185271m.getSemanticsId());
                if (C3504n2.m15171f(C77030o.m241532a(layoutNodeM185271m, false))) {
                    break;
                }
            }
            iM123529p--;
        }
        return iM15308p0;
    }

    /* renamed from: Y */
    public final boolean m15296Y(int virtualViewId) {
        return this.focusedVirtualViewId == virtualViewId;
    }

    /* renamed from: Z */
    public final boolean m15297Z(C77029n node) {
        C77026k unmergedConfig = node.getUnmergedConfig();
        C77032q c77032q = C77032q.f312889a;
        return !unmergedConfig.m241481k(c77032q.m241554d()) && node.getUnmergedConfig().m241481k(c77032q.m241557g());
    }

    /* renamed from: a0 */
    public final boolean m15298a0() {
        if (this.accessibilityForceEnabledForTesting) {
            return true;
        }
        return this.accessibilityManager.isEnabled() && !this.enabledServices.isEmpty();
    }

    /* renamed from: b0 */
    public final boolean m15299b0(C77029n node) {
        List list = (List) C77027l.m241492a(node.getUnmergedConfig(), C77032q.f312889a.m241554d());
        return C3504n2.m15172g(node) && (node.getUnmergedConfig().getIsMergingSemanticsOfDescendants() || (node.m241502A() && ((list != null ? (String) CollectionsKt.firstOrNull(list) : null) != null || m15290S(node) != null || m15289R(node) != null || m15288Q(node))));
    }

    /* renamed from: c0 */
    public final boolean m15300c0() {
        if (this.accessibilityForceEnabledForTesting) {
            return true;
        }
        return this.accessibilityManager.isEnabled() && this.accessibilityManager.isTouchExplorationEnabled();
    }

    public final boolean clearAccessibilityFocus(int virtualViewId) {
        if (!m15296Y(virtualViewId)) {
            return false;
        }
        this.focusedVirtualViewId = Integer.MIN_VALUE;
        this.currentlyFocusedANI = null;
        this.view.invalidate();
        m15256t0(this, virtualViewId, 65536, null, null, 12, null);
        return true;
    }

    public final AccessibilityEvent createEvent(int virtualViewId, int eventType) {
        C3499m2 c3499m2M6180c;
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(eventType);
        accessibilityEventObtain.setEnabled(true);
        accessibilityEventObtain.setClassName("android.view.View");
        accessibilityEventObtain.setPackageName(this.view.getContext().getPackageName());
        accessibilityEventObtain.setSource(this.view, virtualViewId);
        if (m15298a0() && (c3499m2M6180c = m15279L().m6180c(virtualViewId)) != null) {
            accessibilityEventObtain.setPassword(c3499m2M6180c.getSemanticsNode().getUnmergedConfig().m241481k(C77032q.f312889a.m241573w()));
        }
        return accessibilityEventObtain;
    }

    /* renamed from: d0 */
    public final void m15301d0(LayoutNode layoutNode) {
        if (this.subtreeChangedLayoutNodes.add(layoutNode)) {
            this.boundsUpdateChannel.mo136338j(Unit.f159932a);
        }
    }

    /* renamed from: e0 */
    public final void m15302e0(@NotNull LayoutNode layoutNode) {
        this.currentSemanticsNodesInvalidated = true;
        if (m15298a0()) {
            m15301d0(layoutNode);
        }
    }

    /* renamed from: f0 */
    public final void m15303f0() {
        this.currentSemanticsNodesInvalidated = true;
        if (!m15298a0() || this.checkingForSemanticsChanges) {
            return;
        }
        this.checkingForSemanticsChanges = true;
        this.handler.post(this.semanticsChangeChecker);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:97:0x01b2
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:225)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:195)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:62)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:124)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.processFallThroughCases(SwitchRegionMaker.java:105)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:64)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:101)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:101)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:101)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v94 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:96:0x01b1 -> B:97:0x01b2). Please report as a decompilation issue!!! */
    /* renamed from: g0 */
    public final boolean m15304g0(int r19, int r20, android.os.Bundle r21) {
        /*
            Method dump skipped, instructions count: 1854
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.platform.C3537v.m15304g0(int, int, android.os.Bundle):boolean");
    }

    @Override // p423m3.C46013a
    @NotNull
    public C53646k getAccessibilityNodeProvider(@NotNull View host) {
        return this.nodeProvider;
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0327  */
    /* renamed from: j0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m15305j0(int r17, p438n3.C53645j r18, p659v1.C77029n r19) {
        /*
            Method dump skipped, instructions count: 2192
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.platform.C3537v.m15305j0(int, n3.j, v1.n):void");
    }

    /* renamed from: m0 */
    public final boolean m15306m0(int id4, List<C3489k2> oldScrollObservationScopes) {
        boolean z14;
        C3489k2 c3489k2M15166a = C3504n2.m15166a(oldScrollObservationScopes, id4);
        if (c3489k2M15166a != null) {
            z14 = false;
        } else {
            C3489k2 c3489k2 = new C3489k2(id4, this.scrollObservationScopes, null, null, null, null);
            z14 = true;
            c3489k2M15166a = c3489k2;
        }
        this.scrollObservationScopes.add(c3489k2M15166a);
        return z14;
    }

    /* renamed from: n0 */
    public final void m15307n0(C3489k2 scrollObservationScope) {
        if (scrollObservationScope.mo14271d0()) {
            this.view.getSnapshotObserver().m185483i(scrollObservationScope, this.scheduleScrollEventIfNeededLambda, new n(scrollObservationScope, this));
        }
    }

    /* renamed from: p0 */
    public final int m15308p0(int id4) {
        if (id4 == this.view.getSemanticsOwner().m241541a().getId()) {
            return -1;
        }
        return id4;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0092  */
    /* renamed from: q0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m15309q0(p659v1.C77029n r17, androidx.compose.p019ui.platform.C3494l2 r18) {
        /*
            r16 = this;
            r0 = r16
            androidx.collection.f0 r1 = androidx.collection.C1775r.m6229b()
            java.util.List r2 = r17.m241522t()
            int r3 = r2.size()
            r4 = 0
            r5 = r4
        L10:
            if (r5 >= r3) goto L46
            java.lang.Object r6 = r2.get(r5)
            v1.n r6 = (p659v1.C77029n) r6
            androidx.collection.o r7 = r0.m15279L()
            int r8 = r6.getId()
            boolean r7 = r7.m6178a(r8)
            if (r7 == 0) goto L43
            androidx.collection.f0 r7 = r18.getChildren()
            int r8 = r6.getId()
            boolean r7 = r7.m6216a(r8)
            if (r7 != 0) goto L3c
            androidx.compose.ui.node.LayoutNode r1 = r17.getLayoutNode()
            r0.m15301d0(r1)
            return
        L3c:
            int r6 = r6.getId()
            r1.m6051f(r6)
        L43:
            int r5 = r5 + 1
            goto L10
        L46:
            androidx.collection.f0 r2 = r18.getChildren()
            int[] r3 = r2.elements
            long[] r2 = r2.metadata
            int r5 = r2.length
            int r5 = r5 + (-2)
            if (r5 < 0) goto L97
            r6 = r4
        L54:
            r7 = r2[r6]
            long r9 = ~r7
            r11 = 7
            long r9 = r9 << r11
            long r9 = r9 & r7
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r11
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 == 0) goto L92
            int r9 = r6 - r5
            int r9 = ~r9
            int r9 = r9 >>> 31
            r10 = 8
            int r9 = 8 - r9
            r11 = r4
        L6e:
            if (r11 >= r9) goto L90
            r12 = 255(0xff, double:1.26E-321)
            long r12 = r12 & r7
            r14 = 128(0x80, double:6.32E-322)
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 >= 0) goto L8c
            int r12 = r6 << 3
            int r12 = r12 + r11
            r12 = r3[r12]
            boolean r12 = r1.m6216a(r12)
            if (r12 != 0) goto L8c
            androidx.compose.ui.node.LayoutNode r1 = r17.getLayoutNode()
            r0.m15301d0(r1)
            return
        L8c:
            long r7 = r7 >> r10
            int r11 = r11 + 1
            goto L6e
        L90:
            if (r9 != r10) goto L97
        L92:
            if (r6 == r5) goto L97
            int r6 = r6 + 1
            goto L54
        L97:
            java.util.List r1 = r17.m241522t()
            int r2 = r1.size()
        L9f:
            if (r4 >= r2) goto Lca
            java.lang.Object r3 = r1.get(r4)
            v1.n r3 = (p659v1.C77029n) r3
            androidx.collection.o r5 = r0.m15279L()
            int r6 = r3.getId()
            boolean r5 = r5.m6178a(r6)
            if (r5 == 0) goto Lc7
            androidx.collection.e0<androidx.compose.ui.platform.l2> r5 = r0.previousSemanticsNodes
            int r6 = r3.getId()
            java.lang.Object r5 = r5.m6180c(r6)
            kotlin.jvm.internal.Intrinsics.m123812g(r5)
            androidx.compose.ui.platform.l2 r5 = (androidx.compose.p019ui.platform.C3494l2) r5
            r0.m15309q0(r3, r5)
        Lc7:
            int r4 = r4 + 1
            goto L9f
        Lca:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.platform.C3537v.m15309q0(v1.n, androidx.compose.ui.platform.l2):void");
    }

    /* renamed from: r0 */
    public final boolean m15310r0(AccessibilityEvent event) {
        if (!m15298a0()) {
            return false;
        }
        if (event.getEventType() == 2048 || event.getEventType() == 32768) {
            this.sendingFocusAffectingEvent = true;
        }
        try {
            return this.onSendAccessibilityEvent.invoke(event).booleanValue();
        } finally {
            this.sendingFocusAffectingEvent = false;
        }
    }

    public final boolean requestAccessibilityFocus(int virtualViewId) {
        if (!m15300c0() || m15296Y(virtualViewId)) {
            return false;
        }
        int i14 = this.focusedVirtualViewId;
        if (i14 != Integer.MIN_VALUE) {
            m15256t0(this, i14, 65536, null, null, 12, null);
        }
        this.focusedVirtualViewId = virtualViewId;
        this.view.invalidate();
        m15256t0(this, virtualViewId, 32768, null, null, 12, null);
        return true;
    }

    /* renamed from: s0 */
    public final boolean m15311s0(int virtualViewId, int eventType, Integer contentChangeType, List<String> contentDescription) {
        if (virtualViewId == Integer.MIN_VALUE || !m15298a0()) {
            return false;
        }
        AccessibilityEvent accessibilityEventCreateEvent = createEvent(virtualViewId, eventType);
        if (contentChangeType != null) {
            accessibilityEventCreateEvent.setContentChangeTypes(contentChangeType.intValue());
        }
        if (contentDescription != null) {
            accessibilityEventCreateEvent.setContentDescription(C53611a.m168071e(contentDescription, ",", null, null, 0, null, null, 62, null));
        }
        Trace.beginSection("sendEvent");
        try {
            return m15310r0(accessibilityEventCreateEvent);
        } finally {
            Trace.endSection();
        }
    }

    /* renamed from: u0 */
    public final void m15312u0(int semanticsNodeId, int contentChangeType, String title) {
        AccessibilityEvent accessibilityEventCreateEvent = createEvent(m15308p0(semanticsNodeId), 32);
        accessibilityEventCreateEvent.setContentChangeTypes(contentChangeType);
        if (title != null) {
            accessibilityEventCreateEvent.getText().add(title);
        }
        m15310r0(accessibilityEventCreateEvent);
    }

    public final void updateHoveredVirtualView(int virtualViewId) {
        int i14 = this.hoveredVirtualViewId;
        if (i14 == virtualViewId) {
            return;
        }
        this.hoveredVirtualViewId = virtualViewId;
        m15256t0(this, virtualViewId, 128, null, null, 12, null);
        m15256t0(this, i14, 256, null, null, 12, null);
    }

    /* renamed from: v0 */
    public final void m15313v0(int semanticsNodeId) {
        g gVar = this.pendingTextTraversedEvent;
        if (gVar != null) {
            if (semanticsNodeId != gVar.getNode().getId()) {
                return;
            }
            if (SystemClock.uptimeMillis() - gVar.getTraverseTime() <= 1000) {
                AccessibilityEvent accessibilityEventCreateEvent = createEvent(m15308p0(gVar.getNode().getId()), 131072);
                accessibilityEventCreateEvent.setFromIndex(gVar.getFromIndex());
                accessibilityEventCreateEvent.setToIndex(gVar.getToIndex());
                accessibilityEventCreateEvent.setAction(gVar.getAction());
                accessibilityEventCreateEvent.setMovementGranularity(gVar.getGranularity());
                accessibilityEventCreateEvent.getText().add(m15291T(gVar.getNode()));
                m15310r0(accessibilityEventCreateEvent);
            }
        }
        this.pendingTextTraversedEvent = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0530  */
    /* renamed from: w0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m15314w0(androidx.collection.AbstractC1769o<androidx.compose.p019ui.platform.C3499m2> r39) {
        /*
            Method dump skipped, instructions count: 1530
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.platform.C3537v.m15314w0(androidx.collection.o):void");
    }

    /* renamed from: x */
    public final void m15315x(int virtualViewId, C53645j info, String extraDataKey, Bundle arguments) {
        C77029n semanticsNode;
        C3499m2 c3499m2M6180c = m15279L().m6180c(virtualViewId);
        if (c3499m2M6180c == null || (semanticsNode = c3499m2M6180c.getSemanticsNode()) == null) {
            return;
        }
        String strM15291T = m15291T(semanticsNode);
        if (Intrinsics.m123810e(extraDataKey, this.ExtraDataTestTraversalBeforeVal)) {
            int iM6121e = this.idToBeforeMap.m6121e(virtualViewId, -1);
            if (iM6121e != -1) {
                info.m168209t().putInt(extraDataKey, iM6121e);
                return;
            }
            return;
        }
        if (Intrinsics.m123810e(extraDataKey, this.ExtraDataTestTraversalAfterVal)) {
            int iM6121e2 = this.idToAfterMap.m6121e(virtualViewId, -1);
            if (iM6121e2 != -1) {
                info.m168209t().putInt(extraDataKey, iM6121e2);
                return;
            }
            return;
        }
        if (!semanticsNode.getUnmergedConfig().m241481k(C77025j.f312832a.m241461i()) || arguments == null || !Intrinsics.m123810e(extraDataKey, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            C77026k unmergedConfig = semanticsNode.getUnmergedConfig();
            C77032q c77032q = C77032q.f312889a;
            if (!unmergedConfig.m241481k(c77032q.m241544C()) || arguments == null || !Intrinsics.m123810e(extraDataKey, "androidx.compose.ui.semantics.testTag")) {
                if (Intrinsics.m123810e(extraDataKey, "androidx.compose.ui.semantics.id")) {
                    info.m168209t().putInt(extraDataKey, semanticsNode.getId());
                    return;
                }
                return;
            } else {
                String str = (String) C77027l.m241492a(semanticsNode.getUnmergedConfig(), c77032q.m241544C());
                if (str != null) {
                    info.m168209t().putCharSequence(extraDataKey, str);
                    return;
                }
                return;
            }
        }
        int i14 = arguments.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
        int i15 = arguments.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
        if (i15 > 0 && i14 >= 0) {
            if (i14 < (strM15291T != null ? strM15291T.length() : Integer.MAX_VALUE)) {
                TextLayoutResult textLayoutResultM15170e = C3504n2.m15170e(semanticsNode.getUnmergedConfig());
                if (textLayoutResultM15170e == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (int i16 = 0; i16 < i15; i16++) {
                    int i17 = i14 + i16;
                    if (i17 >= textLayoutResultM15170e.getLayoutInput().getText().length()) {
                        arrayList.add(null);
                    } else {
                        arrayList.add(m15278K0(semanticsNode, textLayoutResultM15170e.m257693d(i17)));
                    }
                }
                info.m168209t().putParcelableArray(extraDataKey, (Parcelable[]) arrayList.toArray(new RectF[0]));
                return;
            }
        }
        Log.e("AccessibilityDelegate", "Invalid arguments for accessibility character locations");
    }

    /* renamed from: x0 */
    public final void m15316x0(LayoutNode layoutNode, C1752f0 subtreeChangedSemanticsNodesIds) {
        C77026k c77026kM14222I;
        LayoutNode layoutNodeM15366j;
        if (layoutNode.m14235M0() && !this.view.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(layoutNode)) {
            if (!layoutNode.getNodes().m185352r(C59293p0.m185387a(8))) {
                layoutNode = C3549y.m15366j(layoutNode, q.f19818d);
            }
            if (layoutNode == null || (c77026kM14222I = layoutNode.m14222I()) == null) {
                return;
            }
            if (!c77026kM14222I.getIsMergingSemanticsOfDescendants() && (layoutNodeM15366j = C3549y.m15366j(layoutNode, p.f19817d)) != null) {
                layoutNode = layoutNodeM15366j;
            }
            int semanticsId = layoutNode.getSemanticsId();
            if (subtreeChangedSemanticsNodesIds.m6051f(semanticsId)) {
                m15256t0(this, m15308p0(semanticsId), 2048, 1, null, 8, null);
            }
        }
    }

    /* renamed from: y */
    public final Rect m15317y(C3499m2 node) {
        Rect adjustedBounds = node.getAdjustedBounds();
        long jM14785w0 = this.view.m14785w0(C21062h.m61909a(adjustedBounds.left, adjustedBounds.top));
        long jM14785w02 = this.view.m14785w0(C21062h.m61909a(adjustedBounds.right, adjustedBounds.bottom));
        return new Rect((int) Math.floor(C21061g.m61896m(jM14785w0)), (int) Math.floor(C21061g.m61897n(jM14785w0)), (int) Math.ceil(C21061g.m61896m(jM14785w02)), (int) Math.ceil(C21061g.m61897n(jM14785w02)));
    }

    /* renamed from: y0 */
    public final void m15318y0(LayoutNode layoutNode) {
        if (layoutNode.m14235M0() && !this.view.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(layoutNode)) {
            int semanticsId = layoutNode.getSemanticsId();
            ScrollAxisRange scrollAxisRangeM6180c = this.pendingHorizontalScrollEvents.m6180c(semanticsId);
            ScrollAxisRange scrollAxisRangeM6180c2 = this.pendingVerticalScrollEvents.m6180c(semanticsId);
            if (scrollAxisRangeM6180c == null && scrollAxisRangeM6180c2 == null) {
                return;
            }
            AccessibilityEvent accessibilityEventCreateEvent = createEvent(semanticsId, 4096);
            if (scrollAxisRangeM6180c != null) {
                accessibilityEventCreateEvent.setScrollX((int) scrollAxisRangeM6180c.m15396c().invoke().floatValue());
                accessibilityEventCreateEvent.setMaxScrollX((int) scrollAxisRangeM6180c.m15394a().invoke().floatValue());
            }
            if (scrollAxisRangeM6180c2 != null) {
                accessibilityEventCreateEvent.setScrollY((int) scrollAxisRangeM6180c2.m15396c().invoke().floatValue());
                accessibilityEventCreateEvent.setMaxScrollY((int) scrollAxisRangeM6180c2.m15394a().invoke().floatValue());
            }
            m15310r0(accessibilityEventCreateEvent);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0069, code lost:
    
        r11 = r2;
        r2 = r6;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0084 A[Catch: all -> 0x00a7, TryCatch #0 {all -> 0x00a7, blocks: (B:24:0x0069, B:28:0x007c, B:30:0x0084, B:32:0x008d, B:34:0x0096, B:37:0x00ab, B:39:0x00b2, B:40:0x00bb, B:23:0x005d), top: B:48:0x005d }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m15319z(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            Method dump skipped, instructions count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.platform.C3537v.m15319z(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: z0 */
    public final boolean m15320z0(C77029n node, int start, int end, boolean traversalMode) {
        String strM15291T;
        C77026k unmergedConfig = node.getUnmergedConfig();
        C77025j c77025j = C77025j.f312832a;
        if (unmergedConfig.m241481k(c77025j.m241476x()) && C3549y.m15364h(node)) {
            Function3 function3 = (Function3) ((AccessibilityAction) node.getUnmergedConfig().m241484p(c77025j.m241476x())).m241403a();
            if (function3 != null) {
                return ((Boolean) function3.invoke(Integer.valueOf(start), Integer.valueOf(end), Boolean.valueOf(traversalMode))).booleanValue();
            }
            return false;
        }
        if ((start == end && end == this.accessibilityCursorPosition) || (strM15291T = m15291T(node)) == null) {
            return false;
        }
        if (start < 0 || start != end || end > strM15291T.length()) {
            start = -1;
        }
        this.accessibilityCursorPosition = start;
        boolean z14 = strM15291T.length() > 0;
        m15310r0(m15270F(m15308p0(node.getId()), z14 ? Integer.valueOf(this.accessibilityCursorPosition) : null, z14 ? Integer.valueOf(this.accessibilityCursorPosition) : null, z14 ? Integer.valueOf(strM15291T.length()) : null, strM15291T));
        m15313v0(node.getId());
        return true;
    }
}
