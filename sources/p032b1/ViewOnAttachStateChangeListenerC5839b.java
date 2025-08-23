package p032b1;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.LongSparseArray;
import android.view.View;
import android.view.autofill.AutofillId;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import androidx.collection.AbstractC1769o;
import androidx.collection.C1740b;
import androidx.collection.C1750e0;
import androidx.collection.C1752f0;
import androidx.collection.C1771p;
import androidx.compose.p019ui.node.InterfaceC3387m;
import androidx.compose.p019ui.node.LayoutNode;
import androidx.compose.p019ui.platform.AndroidComposeView;
import androidx.compose.p019ui.platform.C3494l2;
import androidx.compose.p019ui.platform.C3499m2;
import androidx.compose.p019ui.platform.C3504n2;
import androidx.view.InterfaceC4096h;
import androidx.view.InterfaceC4149x;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.LongIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p032b1.ViewOnAttachStateChangeListenerC5839b;
import p165d1.C21063i;
import p396l2.C42773v;
import p397l3.C42820c;
import p437n2.C53611a;
import p461o1.C56809a;
import p592s1.C67012a;
import p592s1.C67013b;
import p592s1.C67014c;
import p592s1.C67015d;
import p659v1.AccessibilityAction;
import p659v1.C77024i;
import p659v1.C77025j;
import p659v1.C77026k;
import p659v1.C77027l;
import p659v1.C77029n;
import p659v1.C77032q;
import p659v1.C77037v;
import p724x1.C81400d;
import p724x1.TextLayoutInput;
import p724x1.TextLayoutResult;
import zv3.C88751j;
import zv3.InterfaceC88748g;

/* compiled from: AndroidContentCaptureManager.android.kt */
@Metadata(m122959d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0003\u0091\u0001?B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u001d\u0010\u0016\u001a\u00020\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u0004\u0018\u00010$*\u00020\u000bH\u0002¢\u0006\u0004\b%\u0010&J!\u0010)\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u00182\b\u0010(\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u0018H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u000fH\u0002¢\u0006\u0004\b-\u0010\u001fJ\u0017\u0010/\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020\u000bH\u0002¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020\u000bH\u0002¢\u0006\u0004\b1\u00100J\u0017\u00102\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020\u000bH\u0002¢\u0006\u0004\b2\u00100J\u000f\u00103\u001a\u00020\u000fH\u0002¢\u0006\u0004\b3\u0010\u001fJ\u000f\u00104\u001a\u00020\u000fH\u0002¢\u0006\u0004\b4\u0010\u001fJ\u000f\u00105\u001a\u00020\u000fH\u0002¢\u0006\u0004\b5\u0010\u001fJ\u0017\u00107\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u000206H\u0016¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u000206H\u0016¢\u0006\u0004\b9\u00108J\u0017\u0010<\u001a\u00020\u000f2\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020\u000f2\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b>\u0010=J\u0010\u0010?\u001a\u00020\u000fH\u0080@¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u000fH\u0000¢\u0006\u0004\bA\u0010\u001fJ\u0017\u0010B\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020 H\u0000¢\u0006\u0004\bB\u0010#J\u000f\u0010C\u001a\u00020\u000fH\u0000¢\u0006\u0004\bC\u0010\u001fJ\u000f\u0010D\u001a\u00020\u000fH\u0000¢\u0006\u0004\bD\u0010\u001fJ\u000f\u0010E\u001a\u00020\u000fH\u0000¢\u0006\u0004\bE\u0010\u001fJ/\u0010M\u001a\u00020\u000f2\u0006\u0010G\u001a\u00020F2\u0006\u0010I\u001a\u00020H2\u000e\u0010L\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010K0JH\u0001¢\u0006\u0004\bM\u0010NJ'\u0010S\u001a\u00020\u000f2\u0006\u0010O\u001a\u00020\u00002\u000e\u0010R\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010Q0PH\u0001¢\u0006\u0004\bS\u0010TR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010U\u001a\u0004\bV\u0010WR*\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R*\u0010c\u001a\u0004\u0018\u00010\u00078\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b5\u0010]\u0012\u0004\bb\u0010\u001f\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\u001a\u0010g\u001a\b\u0012\u0004\u0012\u00020$0d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0014\u0010k\u001a\u00020h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010n\u001a\u00020l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010mR\u0016\u0010q\u001a\u00020o8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010pR\u0016\u0010u\u001a\u00020r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u001a\u0010x\u001a\b\u0012\u0004\u0012\u00020 0v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010wR\u001a\u0010|\u001a\b\u0012\u0004\u0012\u00020\u000f0y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010{R\u001c\u0010\u0081\u0001\u001a\u00020}8\u0000X\u0080\u0004¢\u0006\r\n\u0004\b\"\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001R,\u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138@@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\bE\u0010\u0082\u0001\u001a\u0005\bi\u0010\u0083\u0001\"\u0005\b\u0084\u0001\u0010\u0017R\u0017\u0010\u0086\u0001\u001a\u00020l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010mR\u001d\u0010\u0087\u0001\u001a\b\u0012\u0004\u0012\u00020\r0d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010fR\u0018\u0010\u0089\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bB\u0010\u0088\u0001R\u0017\u0010\u008a\u0001\u001a\u00020r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010tR\u0017\u0010\u008d\u0001\u001a\u00030\u008b\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bC\u0010\u008c\u0001R\u001d\u0010\u0090\u0001\u001a\u00020r8@X\u0080\u0004¢\u0006\u000e\u0012\u0005\b\u008f\u0001\u0010\u001f\u001a\u0005\bs\u0010\u008e\u0001¨\u0006\u0092\u0001"}, m122960d2 = {"Lb1/b;", "Lb1/l;", "Landroidx/lifecycle/h;", "Landroid/view/View$OnAttachStateChangeListener;", "Landroidx/compose/ui/platform/AndroidComposeView;", "view", "Lkotlin/Function0;", "Ls1/b;", "onContentCaptureSession", "<init>", "(Landroidx/compose/ui/platform/AndroidComposeView;Lkotlin/jvm/functions/Function0;)V", "Lv1/n;", "newNode", "Landroidx/compose/ui/platform/l2;", "oldNode", "", "x", "(Lv1/n;Landroidx/compose/ui/platform/l2;)V", Defaults.ABLY_VERSION_PARAM, "Landroidx/collection/o;", "Landroidx/compose/ui/platform/m2;", "newSemanticsNodes", "e", "(Landroidx/collection/o;)V", "", "id", "", "newText", "w", "(ILjava/lang/String;)V", "C", "()V", "Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "n", "(Landroidx/compose/ui/node/LayoutNode;)V", "Ls1/d;", "z", "(Lv1/n;)Ls1/d;", "virtualId", "viewStructure", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ILs1/d;)V", "d", "(I)V", "l", "node", "A", "(Lv1/n;)V", "B", "D", "y", "j", PhoneLaunchActivity.TAG, "Landroid/view/View;", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "Landroidx/lifecycle/x;", "owner", "onStart", "(Landroidx/lifecycle/x;)V", "onStop", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "s", "r", "t", "q", "o", "", "virtualIds", "", "supportedFormats", "Ljava/util/function/Consumer;", "Landroid/view/translation/ViewTranslationRequest;", "requestsCollector", "p", "([J[ILjava/util/function/Consumer;)V", "contentCaptureManager", "Landroid/util/LongSparseArray;", "Landroid/view/translation/ViewTranslationResponse;", ReqResponseLog.KEY_RESPONSE, "u", "(Lb1/b;Landroid/util/LongSparseArray;)V", "Landroidx/compose/ui/platform/AndroidComposeView;", "i", "()Landroidx/compose/ui/platform/AndroidComposeView;", "Lkotlin/jvm/functions/Function0;", "getOnContentCaptureSession", "()Lkotlin/jvm/functions/Function0;", "setOnContentCaptureSession", "(Lkotlin/jvm/functions/Function0;)V", "Ls1/b;", "getContentCaptureSession$ui_release", "()Ls1/b;", "setContentCaptureSession$ui_release", "(Ls1/b;)V", "getContentCaptureSession$ui_release$annotations", "contentCaptureSession", "Landroidx/collection/e0;", "g", "Landroidx/collection/e0;", "bufferedAppearedNodes", "Landroidx/collection/f0;", "h", "Landroidx/collection/f0;", "bufferedDisappearedNodes", "", "J", "SendRecurringContentCaptureEventsIntervalMillis", "Lb1/b$a;", "Lb1/b$a;", "translateStatus", "", "k", "Z", "currentSemanticsNodesInvalidated", "Landroidx/collection/b;", "Landroidx/collection/b;", "subtreeChangedLayoutNodes", "Lzv3/g;", "m", "Lzv3/g;", "boundsUpdateChannel", "Landroid/os/Handler;", "Landroid/os/Handler;", "getHandler$ui_release", "()Landroid/os/Handler;", "handler", "Landroidx/collection/o;", "()Landroidx/collection/o;", "setCurrentSemanticsNodes$ui_release", "currentSemanticsNodes", "currentSemanticsNodesSnapshotTimestampMillis", "previousSemanticsNodes", "Landroidx/compose/ui/platform/l2;", "previousSemanticsRoot", "checkingForSemanticsChanges", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "contentCaptureChangeChecker", "()Z", "isEnabled$ui_release$annotations", "isEnabled", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: b1.b */
/* loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC5839b implements InterfaceC5849l, InterfaceC4096h, View.OnAttachStateChangeListener {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AndroidComposeView view;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public Function0<? extends C67013b> onContentCaptureSession;

    /* renamed from: f, reason: from kotlin metadata */
    public C67013b contentCaptureSession;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C1750e0<C67015d> bufferedAppearedNodes;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C1752f0 bufferedDisappearedNodes;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final C1740b<LayoutNode> subtreeChangedLayoutNodes;

    /* renamed from: p, reason: from kotlin metadata */
    public long currentSemanticsNodesSnapshotTimestampMillis;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public C3494l2 previousSemanticsRoot;

    /* renamed from: s, reason: from kotlin metadata */
    public boolean checkingForSemanticsChanges;

    /* renamed from: i, reason: from kotlin metadata */
    public long SendRecurringContentCaptureEventsIntervalMillis = 100;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public a translateStatus = a.SHOW_ORIGINAL;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean currentSemanticsNodesInvalidated = true;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC88748g<Unit> boundsUpdateChannel = C88751j.m278926b(1, null, null, 6, null);

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Handler handler = new Handler(Looper.getMainLooper());

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public AbstractC1769o<C3499m2> currentSemanticsNodes = C1771p.m6205a();

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public C1750e0<C3494l2> previousSemanticsNodes = C1771p.m6206b();

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final Runnable contentCaptureChangeChecker = new Runnable() { // from class: b1.a
        @Override // java.lang.Runnable
        public final void run() {
            ViewOnAttachStateChangeListenerC5839b.m26418g(this.f30912d);
        }
    };

    /* compiled from: AndroidContentCaptureManager.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lb1/b$a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: b1.b$a */
    public enum a {
        SHOW_ORIGINAL,
        SHOW_TRANSLATED
    }

    /* compiled from: AndroidContentCaptureManager.android.kt */
    @Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Lb1/b$b;", "", "<init>", "()V", "Lb1/b;", "contentCaptureManager", "", "virtualIds", "", "supportedFormats", "Ljava/util/function/Consumer;", "Landroid/view/translation/ViewTranslationRequest;", "requestsCollector", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lb1/b;[J[ILjava/util/function/Consumer;)V", "Landroid/util/LongSparseArray;", "Landroid/view/translation/ViewTranslationResponse;", ReqResponseLog.KEY_RESPONSE, "d", "(Lb1/b;Landroid/util/LongSparseArray;)V", "b", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: b1.b$b */
    public static final class b {

        /* renamed from: a */
        @NotNull
        public static final b f30933a = new b();

        /* renamed from: e */
        public static final void m26448e(ViewOnAttachStateChangeListenerC5839b viewOnAttachStateChangeListenerC5839b, LongSparseArray longSparseArray) {
            f30933a.m26449b(viewOnAttachStateChangeListenerC5839b, longSparseArray);
        }

        /* renamed from: b */
        public final void m26449b(ViewOnAttachStateChangeListenerC5839b contentCaptureManager, LongSparseArray<ViewTranslationResponse> response) {
            TranslationResponseValue value;
            CharSequence text;
            C3499m2 c3499m2M6180c;
            C77029n c77029nM15159b;
            AccessibilityAction accessibilityAction;
            Function1 function1;
            LongIterator longIteratorM135044a = C42820c.m135044a(response);
            while (longIteratorM135044a.hasNext()) {
                long jNextLong = longIteratorM135044a.nextLong();
                ViewTranslationResponse viewTranslationResponseM26455a = C5843f.m26455a(response.get(jNextLong));
                if (viewTranslationResponseM26455a != null && (value = viewTranslationResponseM26455a.getValue("android:text")) != null && (text = value.getText()) != null && (c3499m2M6180c = contentCaptureManager.m26428h().m6180c((int) jNextLong)) != null && (c77029nM15159b = c3499m2M6180c.getSemanticsNode()) != null && (accessibilityAction = (AccessibilityAction) C77027l.m241492a(c77029nM15159b.getUnmergedConfig(), C77025j.f312832a.m241478z())) != null && (function1 = (Function1) accessibilityAction.m241403a()) != null) {
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0072  */
        /* renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void m26450c(@org.jetbrains.annotations.NotNull p032b1.ViewOnAttachStateChangeListenerC5839b r21, @org.jetbrains.annotations.NotNull long[] r22, @org.jetbrains.annotations.NotNull int[] r23, @org.jetbrains.annotations.NotNull java.util.function.Consumer<android.view.translation.ViewTranslationRequest> r24) {
            /*
                r20 = this;
                r0 = r22
                int r1 = r0.length
                r2 = 0
            L4:
                if (r2 >= r1) goto L77
                r3 = r0[r2]
                androidx.collection.o r5 = r21.m26428h()
                int r3 = (int) r3
                java.lang.Object r3 = r5.m6180c(r3)
                androidx.compose.ui.platform.m2 r3 = (androidx.compose.p019ui.platform.C3499m2) r3
                if (r3 == 0) goto L72
                v1.n r3 = r3.getSemanticsNode()
                if (r3 == 0) goto L72
                p032b1.C5847j.m26459a()
                androidx.compose.ui.platform.AndroidComposeView r4 = r21.getView()
                android.view.autofill.AutofillId r4 = r4.getAutofillId()
                int r5 = r3.getId()
                long r5 = (long) r5
                android.view.translation.ViewTranslationRequest$Builder r4 = p032b1.C5846i.m26458a(r4, r5)
                v1.k r3 = r3.getUnmergedConfig()
                v1.q r5 = p659v1.C77032q.f312889a
                v1.v r5 = r5.m241545D()
                java.lang.Object r3 = p659v1.C77027l.m241492a(r3, r5)
                r5 = r3
                java.util.List r5 = (java.util.List) r5
                if (r5 == 0) goto L72
                r12 = 62
                r13 = 0
                java.lang.String r6 = "\n"
                r7 = 0
                r8 = 0
                r9 = 0
                r10 = 0
                r11 = 0
                java.lang.String r15 = p437n2.C53611a.m168071e(r5, r6, r7, r8, r9, r10, r11, r12, r13)
                if (r15 == 0) goto L72
                x1.d r14 = new x1.d
                r16 = 0
                r17 = 0
                r18 = 6
                r19 = 0
                r14.<init>(r15, r16, r17, r18, r19)
                java.lang.String r3 = "android:text"
                android.view.translation.TranslationRequestValue r5 = p032b1.C5840c.m26452a(r14)
                p032b1.C5841d.m26453a(r4, r3, r5)
                android.view.translation.ViewTranslationRequest r3 = p032b1.C5842e.m26454a(r4)
                r4 = r24
                r4.accept(r3)
                goto L74
            L72:
                r4 = r24
            L74:
                int r2 = r2 + 1
                goto L4
            L77:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: p032b1.ViewOnAttachStateChangeListenerC5839b.b.m26450c(b1.b, long[], int[], java.util.function.Consumer):void");
        }

        /* renamed from: d */
        public final void m26451d(@NotNull final ViewOnAttachStateChangeListenerC5839b contentCaptureManager, @NotNull final LongSparseArray<ViewTranslationResponse> response) {
            if (Build.VERSION.SDK_INT < 31) {
                return;
            }
            if (Intrinsics.m123810e(Looper.getMainLooper().getThread(), Thread.currentThread())) {
                m26449b(contentCaptureManager, response);
            } else {
                contentCaptureManager.getView().post(new Runnable() { // from class: b1.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewOnAttachStateChangeListenerC5839b.b.m26448e(contentCaptureManager, response);
                    }
                });
            }
        }
    }

    /* compiled from: AndroidContentCaptureManager.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.ui.contentcapture.AndroidContentCaptureManager", m123675f = "AndroidContentCaptureManager.android.kt", m123676l = {186, 196}, m123677m = "boundsUpdatesEventLoop$ui_release")
    /* renamed from: b1.b$c */
    public static final class c extends ContinuationImpl {

        /* renamed from: d */
        public Object f30934d;

        /* renamed from: e */
        public Object f30935e;

        /* renamed from: f */
        public /* synthetic */ Object f30936f;

        /* renamed from: h */
        public int f30938h;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f30936f = obj;
            this.f30938h |= Integer.MIN_VALUE;
            return ViewOnAttachStateChangeListenerC5839b.this.m26423b(this);
        }
    }

    public ViewOnAttachStateChangeListenerC5839b(@NotNull AndroidComposeView androidComposeView, @NotNull Function0<? extends C67013b> function0) {
        this.view = androidComposeView;
        this.onContentCaptureSession = function0;
        int i14 = 0;
        int i15 = 1;
        DefaultConstructorMarker defaultConstructorMarker = null;
        this.bufferedAppearedNodes = new C1750e0<>(i14, i15, defaultConstructorMarker);
        this.bufferedDisappearedNodes = new C1752f0(i14, i15, defaultConstructorMarker);
        this.subtreeChangedLayoutNodes = new C1740b<>(i14, i15, defaultConstructorMarker);
        this.previousSemanticsRoot = new C3494l2(androidComposeView.getSemanticsOwner().m241541a(), C1771p.m6205a());
    }

    /* renamed from: g */
    public static final void m26418g(ViewOnAttachStateChangeListenerC5839b viewOnAttachStateChangeListenerC5839b) {
        if (viewOnAttachStateChangeListenerC5839b.m26431k()) {
            InterfaceC3387m.m14693b(viewOnAttachStateChangeListenerC5839b.view, false, 1, null);
            viewOnAttachStateChangeListenerC5839b.m26443x(viewOnAttachStateChangeListenerC5839b.view.getSemanticsOwner().m241541a(), viewOnAttachStateChangeListenerC5839b.previousSemanticsRoot);
            viewOnAttachStateChangeListenerC5839b.m26441v(viewOnAttachStateChangeListenerC5839b.view.getSemanticsOwner().m241541a(), viewOnAttachStateChangeListenerC5839b.previousSemanticsRoot);
            viewOnAttachStateChangeListenerC5839b.m26426e(viewOnAttachStateChangeListenerC5839b.m26428h());
            viewOnAttachStateChangeListenerC5839b.m26421C();
            viewOnAttachStateChangeListenerC5839b.checkingForSemanticsChanges = false;
        }
    }

    /* renamed from: A */
    public final void m26419A(C77029n node) {
        if (m26431k()) {
            m26422D(node);
            m26424c(node.getId(), m26445z(node));
            List<C77029n> listM241522t = node.m241522t();
            int size = listM241522t.size();
            for (int i14 = 0; i14 < size; i14++) {
                m26419A(listM241522t.get(i14));
            }
        }
    }

    /* renamed from: B */
    public final void m26420B(C77029n node) {
        if (m26431k()) {
            m26425d(node.getId());
            List<C77029n> listM241522t = node.m241522t();
            int size = listM241522t.size();
            for (int i14 = 0; i14 < size; i14++) {
                m26420B(listM241522t.get(i14));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005d  */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m26421C() {
        /*
            r16 = this;
            r0 = r16
            androidx.collection.e0<androidx.compose.ui.platform.l2> r1 = r0.previousSemanticsNodes
            r1.m6039i()
            androidx.collection.o r1 = r0.m26428h()
            int[] r2 = r1.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String
            java.lang.Object[] r3 = r1.values
            long[] r1 = r1.metadata
            int r4 = r1.length
            int r4 = r4 + (-2)
            if (r4 < 0) goto L62
            r6 = 0
        L17:
            r7 = r1[r6]
            long r9 = ~r7
            r11 = 7
            long r9 = r9 << r11
            long r9 = r9 & r7
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r11
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 == 0) goto L5d
            int r9 = r6 - r4
            int r9 = ~r9
            int r9 = r9 >>> 31
            r10 = 8
            int r9 = 8 - r9
            r11 = 0
        L31:
            if (r11 >= r9) goto L5b
            r12 = 255(0xff, double:1.26E-321)
            long r12 = r12 & r7
            r14 = 128(0x80, double:6.32E-322)
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 >= 0) goto L57
            int r12 = r6 << 3
            int r12 = r12 + r11
            r13 = r2[r12]
            r12 = r3[r12]
            androidx.compose.ui.platform.m2 r12 = (androidx.compose.p019ui.platform.C3499m2) r12
            androidx.collection.e0<androidx.compose.ui.platform.l2> r14 = r0.previousSemanticsNodes
            androidx.compose.ui.platform.l2 r15 = new androidx.compose.ui.platform.l2
            v1.n r12 = r12.getSemanticsNode()
            androidx.collection.o r5 = r0.m26428h()
            r15.<init>(r12, r5)
            r14.m6050t(r13, r15)
        L57:
            long r7 = r7 >> r10
            int r11 = r11 + 1
            goto L31
        L5b:
            if (r9 != r10) goto L62
        L5d:
            if (r6 == r4) goto L62
            int r6 = r6 + 1
            goto L17
        L62:
            androidx.compose.ui.platform.l2 r1 = new androidx.compose.ui.platform.l2
            androidx.compose.ui.platform.AndroidComposeView r2 = r0.view
            v1.p r2 = r2.getSemanticsOwner()
            v1.n r2 = r2.m241541a()
            androidx.collection.o r3 = r0.m26428h()
            r1.<init>(r2, r3)
            r0.previousSemanticsRoot = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p032b1.ViewOnAttachStateChangeListenerC5839b.m26421C():void");
    }

    /* renamed from: D */
    public final void m26422D(C77029n node) {
        AccessibilityAction accessibilityAction;
        Function1 function1;
        Function1 function12;
        C77026k c77026kM241525w = node.getUnmergedConfig();
        Boolean bool = (Boolean) C77027l.m241492a(c77026kM241525w, C77032q.f312889a.m241568r());
        if (this.translateStatus == a.SHOW_ORIGINAL && Intrinsics.m123810e(bool, Boolean.TRUE)) {
            AccessibilityAction accessibilityAction2 = (AccessibilityAction) C77027l.m241492a(c77026kM241525w, C77025j.f312832a.m241452A());
            if (accessibilityAction2 == null || (function12 = (Function1) accessibilityAction2.m241403a()) == null) {
                return;
            }
            return;
        }
        if (this.translateStatus != a.SHOW_TRANSLATED || !Intrinsics.m123810e(bool, Boolean.FALSE) || (accessibilityAction = (AccessibilityAction) C77027l.m241492a(c77026kM241525w, C77025j.f312832a.m241452A())) == null || (function1 = (Function1) accessibilityAction.m241403a()) == null) {
            return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006f A[Catch: all -> 0x007c, TryCatch #1 {all -> 0x007c, blocks: (B:24:0x005a, B:27:0x0067, B:29:0x006f, B:31:0x0078, B:34:0x0080, B:36:0x0084, B:37:0x008d, B:23:0x0054), top: B:45:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x009e -> B:24:0x005a). Please report as a decompilation issue!!! */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m26423b(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof p032b1.ViewOnAttachStateChangeListenerC5839b.c
            if (r0 == 0) goto L13
            r0 = r9
            b1.b$c r0 = (p032b1.ViewOnAttachStateChangeListenerC5839b.c) r0
            int r1 = r0.f30938h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f30938h = r1
            goto L18
        L13:
            b1.b$c r0 = new b1.b$c
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f30936f
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f30938h
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L51
            if (r2 == r4) goto L41
            if (r2 != r3) goto L39
            java.lang.Object r8 = r0.f30935e
            zv3.i r8 = (zv3.InterfaceC88750i) r8
            java.lang.Object r2 = r0.f30934d
            b1.b r2 = (p032b1.ViewOnAttachStateChangeListenerC5839b) r2
            kotlin.ResultKt.m122984b(r9)     // Catch: java.lang.Throwable -> L36
            r9 = r8
            r8 = r2
            goto L5a
        L36:
            r8 = move-exception
            goto La9
        L39:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L41:
            java.lang.Object r8 = r0.f30935e
            zv3.i r8 = (zv3.InterfaceC88750i) r8
            java.lang.Object r2 = r0.f30934d
            b1.b r2 = (p032b1.ViewOnAttachStateChangeListenerC5839b) r2
            kotlin.ResultKt.m122984b(r9)     // Catch: java.lang.Throwable -> L36
            r7 = r9
            r9 = r8
            r8 = r2
            r2 = r7
            goto L67
        L51:
            kotlin.ResultKt.m122984b(r9)
            zv3.g<kotlin.Unit> r9 = r8.boundsUpdateChannel     // Catch: java.lang.Throwable -> L7c
            zv3.i r9 = r9.iterator()     // Catch: java.lang.Throwable -> L7c
        L5a:
            r0.f30934d = r8     // Catch: java.lang.Throwable -> L7c
            r0.f30935e = r9     // Catch: java.lang.Throwable -> L7c
            r0.f30938h = r4     // Catch: java.lang.Throwable -> L7c
            java.lang.Object r2 = r9.mo278881a(r0)     // Catch: java.lang.Throwable -> L7c
            if (r2 != r1) goto L67
            goto La0
        L67:
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch: java.lang.Throwable -> L7c
            boolean r2 = r2.booleanValue()     // Catch: java.lang.Throwable -> L7c
            if (r2 == 0) goto La1
            r9.next()     // Catch: java.lang.Throwable -> L7c
            boolean r2 = r8.m26431k()     // Catch: java.lang.Throwable -> L7c
            if (r2 == 0) goto L80
            r8.m26432l()     // Catch: java.lang.Throwable -> L7c
            goto L80
        L7c:
            r9 = move-exception
            r2 = r8
            r8 = r9
            goto La9
        L80:
            boolean r2 = r8.checkingForSemanticsChanges     // Catch: java.lang.Throwable -> L7c
            if (r2 != 0) goto L8d
            r8.checkingForSemanticsChanges = r4     // Catch: java.lang.Throwable -> L7c
            android.os.Handler r2 = r8.handler     // Catch: java.lang.Throwable -> L7c
            java.lang.Runnable r5 = r8.contentCaptureChangeChecker     // Catch: java.lang.Throwable -> L7c
            r2.post(r5)     // Catch: java.lang.Throwable -> L7c
        L8d:
            androidx.collection.b<androidx.compose.ui.node.LayoutNode> r2 = r8.subtreeChangedLayoutNodes     // Catch: java.lang.Throwable -> L7c
            r2.clear()     // Catch: java.lang.Throwable -> L7c
            long r5 = r8.SendRecurringContentCaptureEventsIntervalMillis     // Catch: java.lang.Throwable -> L7c
            r0.f30934d = r8     // Catch: java.lang.Throwable -> L7c
            r0.f30935e = r9     // Catch: java.lang.Throwable -> L7c
            r0.f30938h = r3     // Catch: java.lang.Throwable -> L7c
            java.lang.Object r2 = xv3.C84143y0.m264760b(r5, r0)     // Catch: java.lang.Throwable -> L7c
            if (r2 != r1) goto L5a
        La0:
            return r1
        La1:
            androidx.collection.b<androidx.compose.ui.node.LayoutNode> r8 = r8.subtreeChangedLayoutNodes
            r8.clear()
            kotlin.Unit r8 = kotlin.Unit.f159932a
            return r8
        La9:
            androidx.collection.b<androidx.compose.ui.node.LayoutNode> r9 = r2.subtreeChangedLayoutNodes
            r9.clear()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p032b1.ViewOnAttachStateChangeListenerC5839b.m26423b(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: c */
    public final void m26424c(int virtualId, C67015d viewStructure) {
        if (viewStructure == null) {
            return;
        }
        if (this.bufferedDisappearedNodes.m6216a(virtualId)) {
            this.bufferedDisappearedNodes.m6062q(virtualId);
        } else {
            this.bufferedAppearedNodes.m6050t(virtualId, viewStructure);
        }
    }

    /* renamed from: d */
    public final void m26425d(int virtualId) {
        if (this.bufferedAppearedNodes.m6179b(virtualId)) {
            this.bufferedAppearedNodes.m6047q(virtualId);
        } else {
            this.bufferedDisappearedNodes.m6051f(virtualId);
        }
    }

    /* renamed from: e */
    public final void m26426e(AbstractC1769o<C3499m2> newSemanticsNodes) {
        int[] iArr = newSemanticsNodes.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String;
        long[] jArr = newSemanticsNodes.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i14 = 0;
        while (true) {
            long j14 = jArr[i14];
            if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i15 = 8;
                int i16 = 8 - ((~(i14 - length)) >>> 31);
                int i17 = 0;
                while (i17 < i16) {
                    if ((255 & j14) < 128) {
                        int i18 = iArr[(i14 << 3) + i17];
                        C3494l2 c3494l2M6180c = this.previousSemanticsNodes.m6180c(i18);
                        C3499m2 c3499m2M6180c = newSemanticsNodes.m6180c(i18);
                        C77029n c77029nM15159b = c3499m2M6180c != null ? c3499m2M6180c.getSemanticsNode() : null;
                        if (c77029nM15159b == null) {
                            C56809a.m177184c("no value for specified key");
                            throw new KotlinNothingValueException();
                        }
                        if (c3494l2M6180c == null) {
                            Iterator<Map.Entry<? extends C77037v<?>, ? extends Object>> it = c77029nM15159b.getUnmergedConfig().iterator();
                            while (it.hasNext()) {
                                C77037v<?> key = it.next().getKey();
                                C77032q c77032q = C77032q.f312889a;
                                if (Intrinsics.m123810e(key, c77032q.m241545D())) {
                                    List list = (List) C77027l.m241492a(c77029nM15159b.getUnmergedConfig(), c77032q.m241545D());
                                    m26442w(c77029nM15159b.getId(), String.valueOf(list != null ? (C81400d) CollectionsKt.firstOrNull(list) : null));
                                }
                            }
                        } else {
                            Iterator<Map.Entry<? extends C77037v<?>, ? extends Object>> it4 = c77029nM15159b.getUnmergedConfig().iterator();
                            while (it4.hasNext()) {
                                C77037v<?> key2 = it4.next().getKey();
                                C77032q c77032q2 = C77032q.f312889a;
                                if (Intrinsics.m123810e(key2, c77032q2.m241545D())) {
                                    List list2 = (List) C77027l.m241492a(c3494l2M6180c.getUnmergedConfig(), c77032q2.m241545D());
                                    C81400d c81400d = list2 != null ? (C81400d) CollectionsKt.firstOrNull(list2) : null;
                                    int i19 = i15;
                                    List list3 = (List) C77027l.m241492a(c77029nM15159b.getUnmergedConfig(), c77032q2.m241545D());
                                    C81400d c81400d2 = list3 != null ? (C81400d) CollectionsKt.firstOrNull(list3) : null;
                                    if (!Intrinsics.m123810e(c81400d, c81400d2)) {
                                        m26442w(c77029nM15159b.getId(), String.valueOf(c81400d2));
                                    }
                                    i15 = i19;
                                }
                            }
                        }
                    }
                    int i24 = i15;
                    j14 >>= i24;
                    i17++;
                    i15 = i24;
                }
                if (i16 != i15) {
                    return;
                }
            }
            if (i14 == length) {
                return;
            } else {
                i14++;
            }
        }
    }

    /* renamed from: f */
    public final void m26427f() {
        AccessibilityAction accessibilityAction;
        Function0 function0;
        AbstractC1769o<C3499m2> abstractC1769oM26428h = m26428h();
        Object[] objArr = abstractC1769oM26428h.values;
        long[] jArr = abstractC1769oM26428h.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i14 = 0;
        while (true) {
            long j14 = jArr[i14];
            if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i15 = 8 - ((~(i14 - length)) >>> 31);
                for (int i16 = 0; i16 < i15; i16++) {
                    if ((255 & j14) < 128) {
                        C77026k c77026kM241525w = ((C3499m2) objArr[(i14 << 3) + i16]).getSemanticsNode().getUnmergedConfig();
                        if (C77027l.m241492a(c77026kM241525w, C77032q.f312889a.m241568r()) != null && (accessibilityAction = (AccessibilityAction) C77027l.m241492a(c77026kM241525w, C77025j.f312832a.m241453a())) != null && (function0 = (Function0) accessibilityAction.m241403a()) != null) {
                        }
                    }
                    j14 >>= 8;
                }
                if (i15 != 8) {
                    return;
                }
            }
            if (i14 == length) {
                return;
            } else {
                i14++;
            }
        }
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC1769o<C3499m2> m26428h() {
        if (this.currentSemanticsNodesInvalidated) {
            this.currentSemanticsNodesInvalidated = false;
            this.currentSemanticsNodes = C3504n2.m15167b(this.view.getSemanticsOwner());
            this.currentSemanticsNodesSnapshotTimestampMillis = System.currentTimeMillis();
        }
        return this.currentSemanticsNodes;
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final AndroidComposeView getView() {
        return this.view;
    }

    /* renamed from: j */
    public final void m26430j() {
        AccessibilityAction accessibilityAction;
        Function1 function1;
        AbstractC1769o<C3499m2> abstractC1769oM26428h = m26428h();
        Object[] objArr = abstractC1769oM26428h.values;
        long[] jArr = abstractC1769oM26428h.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i14 = 0;
        while (true) {
            long j14 = jArr[i14];
            if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i15 = 8 - ((~(i14 - length)) >>> 31);
                for (int i16 = 0; i16 < i15; i16++) {
                    if ((255 & j14) < 128) {
                        C77026k c77026kM241525w = ((C3499m2) objArr[(i14 << 3) + i16]).getSemanticsNode().getUnmergedConfig();
                        if (Intrinsics.m123810e(C77027l.m241492a(c77026kM241525w, C77032q.f312889a.m241568r()), Boolean.TRUE) && (accessibilityAction = (AccessibilityAction) C77027l.m241492a(c77026kM241525w, C77025j.f312832a.m241452A())) != null && (function1 = (Function1) accessibilityAction.m241403a()) != null) {
                        }
                    }
                    j14 >>= 8;
                }
                if (i15 != 8) {
                    return;
                }
            }
            if (i14 == length) {
                return;
            } else {
                i14++;
            }
        }
    }

    /* renamed from: k */
    public final boolean m26431k() {
        return InterfaceC5849l.INSTANCE.m26460a() && this.contentCaptureSession != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00e9  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m26432l() {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p032b1.ViewOnAttachStateChangeListenerC5839b.m26432l():void");
    }

    /* renamed from: n */
    public final void m26433n(LayoutNode layoutNode) {
        if (this.subtreeChangedLayoutNodes.add(layoutNode)) {
            this.boundsUpdateChannel.mo136338j(Unit.f159932a);
        }
    }

    /* renamed from: o */
    public final void m26434o() {
        this.translateStatus = a.SHOW_ORIGINAL;
        m26427f();
    }

    @Override // androidx.view.InterfaceC4096h
    public void onStart(@NotNull InterfaceC4149x owner) {
        this.contentCaptureSession = this.onContentCaptureSession.invoke();
        m26419A(this.view.getSemanticsOwner().m241541a());
        m26432l();
    }

    @Override // androidx.view.InterfaceC4096h
    public void onStop(@NotNull InterfaceC4149x owner) {
        m26420B(this.view.getSemanticsOwner().m241541a());
        m26432l();
        this.contentCaptureSession = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(@NotNull View v14) {
        this.handler.removeCallbacks(this.contentCaptureChangeChecker);
        this.contentCaptureSession = null;
    }

    /* renamed from: p */
    public final void m26435p(@NotNull long[] virtualIds, @NotNull int[] supportedFormats, @NotNull Consumer<ViewTranslationRequest> requestsCollector) {
        b.f30933a.m26450c(this, virtualIds, supportedFormats, requestsCollector);
    }

    /* renamed from: q */
    public final void m26436q() {
        this.translateStatus = a.SHOW_ORIGINAL;
        m26430j();
    }

    /* renamed from: r */
    public final void m26437r(@NotNull LayoutNode layoutNode) {
        this.currentSemanticsNodesInvalidated = true;
        if (m26431k()) {
            m26433n(layoutNode);
        }
    }

    /* renamed from: s */
    public final void m26438s() {
        this.currentSemanticsNodesInvalidated = true;
        if (!m26431k() || this.checkingForSemanticsChanges) {
            return;
        }
        this.checkingForSemanticsChanges = true;
        this.handler.post(this.contentCaptureChangeChecker);
    }

    /* renamed from: t */
    public final void m26439t() {
        this.translateStatus = a.SHOW_TRANSLATED;
        m26444y();
    }

    /* renamed from: u */
    public final void m26440u(@NotNull ViewOnAttachStateChangeListenerC5839b contentCaptureManager, @NotNull LongSparseArray<ViewTranslationResponse> response) {
        b.f30933a.m26451d(contentCaptureManager, response);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007d  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m26441v(p659v1.C77029n r14, androidx.compose.p019ui.platform.C3494l2 r15) {
        /*
            r13 = this;
            java.util.List r0 = r14.m241522t()
            int r1 = r0.size()
            r2 = 0
            r3 = r2
        La:
            if (r3 >= r1) goto L34
            java.lang.Object r4 = r0.get(r3)
            v1.n r4 = (p659v1.C77029n) r4
            androidx.collection.o r5 = r13.m26428h()
            int r6 = r4.getId()
            boolean r5 = r5.m6178a(r6)
            if (r5 == 0) goto L31
            androidx.collection.f0 r5 = r15.getChildren()
            int r6 = r4.getId()
            boolean r5 = r5.m6216a(r6)
            if (r5 != 0) goto L31
            r13.m26419A(r4)
        L31:
            int r3 = r3 + 1
            goto La
        L34:
            androidx.collection.e0<androidx.compose.ui.platform.l2> r15 = r13.previousSemanticsNodes
            int[] r0 = r15.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String
            long[] r15 = r15.metadata
            int r1 = r15.length
            int r1 = r1 + (-2)
            if (r1 < 0) goto L82
            r3 = r2
        L40:
            r4 = r15[r3]
            long r6 = ~r4
            r8 = 7
            long r6 = r6 << r8
            long r6 = r6 & r4
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 == 0) goto L7d
            int r6 = r3 - r1
            int r6 = ~r6
            int r6 = r6 >>> 31
            r7 = 8
            int r6 = 8 - r6
            r8 = r2
        L5a:
            if (r8 >= r6) goto L7b
            r9 = 255(0xff, double:1.26E-321)
            long r9 = r9 & r4
            r11 = 128(0x80, double:6.32E-322)
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 >= 0) goto L77
            int r9 = r3 << 3
            int r9 = r9 + r8
            r9 = r0[r9]
            androidx.collection.o r10 = r13.m26428h()
            boolean r10 = r10.m6178a(r9)
            if (r10 != 0) goto L77
            r13.m26425d(r9)
        L77:
            long r4 = r4 >> r7
            int r8 = r8 + 1
            goto L5a
        L7b:
            if (r6 != r7) goto L82
        L7d:
            if (r3 == r1) goto L82
            int r3 = r3 + 1
            goto L40
        L82:
            java.util.List r14 = r14.m241522t()
            int r15 = r14.size()
        L8a:
            if (r2 >= r15) goto Lcc
            java.lang.Object r0 = r14.get(r2)
            v1.n r0 = (p659v1.C77029n) r0
            androidx.collection.o r1 = r13.m26428h()
            int r3 = r0.getId()
            boolean r1 = r1.m6178a(r3)
            if (r1 == 0) goto Lc9
            androidx.collection.e0<androidx.compose.ui.platform.l2> r1 = r13.previousSemanticsNodes
            int r3 = r0.getId()
            boolean r1 = r1.m6178a(r3)
            if (r1 == 0) goto Lc9
            androidx.collection.e0<androidx.compose.ui.platform.l2> r1 = r13.previousSemanticsNodes
            int r3 = r0.getId()
            java.lang.Object r1 = r1.m6180c(r3)
            if (r1 == 0) goto Lbe
            androidx.compose.ui.platform.l2 r1 = (androidx.compose.p019ui.platform.C3494l2) r1
            r13.m26441v(r0, r1)
            goto Lc9
        Lbe:
            java.lang.String r13 = "node not present in pruned tree before this change"
            p461o1.C56809a.m177184c(r13)
            kotlin.KotlinNothingValueException r13 = new kotlin.KotlinNothingValueException
            r13.<init>()
            throw r13
        Lc9:
            int r2 = r2 + 1
            goto L8a
        Lcc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p032b1.ViewOnAttachStateChangeListenerC5839b.m26441v(v1.n, androidx.compose.ui.platform.l2):void");
    }

    /* renamed from: w */
    public final void m26442w(int id4, String newText) {
        C67013b c67013b = this.contentCaptureSession;
        if (c67013b == null) {
            return;
        }
        AutofillId autofillIdM210075a = c67013b.m210075a(id4);
        if (autofillIdM210075a != null) {
            c67013b.m210077c(autofillIdM210075a, newText);
        } else {
            C56809a.m177184c("Invalid content capture ID");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0095  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m26443x(p659v1.C77029n r17, androidx.compose.p019ui.platform.C3494l2 r18) {
        /*
            r16 = this;
            r0 = r16
            androidx.collection.f0 r1 = new androidx.collection.f0
            r2 = 1
            r3 = 0
            r4 = 0
            r1.<init>(r4, r2, r3)
            java.util.List r2 = r17.m241522t()
            int r3 = r2.size()
            r5 = r4
        L13:
            if (r5 >= r3) goto L49
            java.lang.Object r6 = r2.get(r5)
            v1.n r6 = (p659v1.C77029n) r6
            androidx.collection.o r7 = r0.m26428h()
            int r8 = r6.getId()
            boolean r7 = r7.m6178a(r8)
            if (r7 == 0) goto L46
            androidx.collection.f0 r7 = r18.getChildren()
            int r8 = r6.getId()
            boolean r7 = r7.m6216a(r8)
            if (r7 != 0) goto L3f
            androidx.compose.ui.node.LayoutNode r1 = r17.getLayoutNode()
            r0.m26433n(r1)
            return
        L3f:
            int r6 = r6.getId()
            r1.m6051f(r6)
        L46:
            int r5 = r5 + 1
            goto L13
        L49:
            androidx.collection.f0 r2 = r18.getChildren()
            int[] r3 = r2.elements
            long[] r2 = r2.metadata
            int r5 = r2.length
            int r5 = r5 + (-2)
            if (r5 < 0) goto L9a
            r6 = r4
        L57:
            r7 = r2[r6]
            long r9 = ~r7
            r11 = 7
            long r9 = r9 << r11
            long r9 = r9 & r7
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r11
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 == 0) goto L95
            int r9 = r6 - r5
            int r9 = ~r9
            int r9 = r9 >>> 31
            r10 = 8
            int r9 = 8 - r9
            r11 = r4
        L71:
            if (r11 >= r9) goto L93
            r12 = 255(0xff, double:1.26E-321)
            long r12 = r12 & r7
            r14 = 128(0x80, double:6.32E-322)
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 >= 0) goto L8f
            int r12 = r6 << 3
            int r12 = r12 + r11
            r12 = r3[r12]
            boolean r12 = r1.m6216a(r12)
            if (r12 != 0) goto L8f
            androidx.compose.ui.node.LayoutNode r1 = r17.getLayoutNode()
            r0.m26433n(r1)
            return
        L8f:
            long r7 = r7 >> r10
            int r11 = r11 + 1
            goto L71
        L93:
            if (r9 != r10) goto L9a
        L95:
            if (r6 == r5) goto L9a
            int r6 = r6 + 1
            goto L57
        L9a:
            java.util.List r1 = r17.m241522t()
            int r2 = r1.size()
        La2:
            if (r4 >= r2) goto Ld8
            java.lang.Object r3 = r1.get(r4)
            v1.n r3 = (p659v1.C77029n) r3
            androidx.collection.o r5 = r0.m26428h()
            int r6 = r3.getId()
            boolean r5 = r5.m6178a(r6)
            if (r5 == 0) goto Ld5
            androidx.collection.e0<androidx.compose.ui.platform.l2> r5 = r0.previousSemanticsNodes
            int r6 = r3.getId()
            java.lang.Object r5 = r5.m6180c(r6)
            if (r5 == 0) goto Lca
            androidx.compose.ui.platform.l2 r5 = (androidx.compose.p019ui.platform.C3494l2) r5
            r0.m26443x(r3, r5)
            goto Ld5
        Lca:
            java.lang.String r0 = "node not present in pruned tree before this change"
            p461o1.C56809a.m177184c(r0)
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
            r0.<init>()
            throw r0
        Ld5:
            int r4 = r4 + 1
            goto La2
        Ld8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p032b1.ViewOnAttachStateChangeListenerC5839b.m26443x(v1.n, androidx.compose.ui.platform.l2):void");
    }

    /* renamed from: y */
    public final void m26444y() {
        AccessibilityAction accessibilityAction;
        Function1 function1;
        AbstractC1769o<C3499m2> abstractC1769oM26428h = m26428h();
        Object[] objArr = abstractC1769oM26428h.values;
        long[] jArr = abstractC1769oM26428h.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i14 = 0;
        while (true) {
            long j14 = jArr[i14];
            if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i15 = 8 - ((~(i14 - length)) >>> 31);
                for (int i16 = 0; i16 < i15; i16++) {
                    if ((255 & j14) < 128) {
                        C77026k c77026kM241525w = ((C3499m2) objArr[(i14 << 3) + i16]).getSemanticsNode().getUnmergedConfig();
                        if (Intrinsics.m123810e(C77027l.m241492a(c77026kM241525w, C77032q.f312889a.m241568r()), Boolean.FALSE) && (accessibilityAction = (AccessibilityAction) C77027l.m241492a(c77026kM241525w, C77025j.f312832a.m241452A())) != null && (function1 = (Function1) accessibilityAction.m241403a()) != null) {
                        }
                    }
                    j14 >>= 8;
                }
                if (i15 != 8) {
                    return;
                }
            }
            if (i14 == length) {
                return;
            } else {
                i14++;
            }
        }
    }

    /* renamed from: z */
    public final C67015d m26445z(C77029n c77029n) {
        C67012a c67012aM210088a;
        AutofillId autofillIdM210073a;
        String strM15174i;
        C67013b c67013b = this.contentCaptureSession;
        if (c67013b == null || (c67012aM210088a = C67014c.m210088a(this.view)) == null) {
            return null;
        }
        if (c77029n.m241520r() != null) {
            autofillIdM210073a = c67013b.m210075a(r4.getId());
            if (autofillIdM210073a == null) {
                return null;
            }
        } else {
            autofillIdM210073a = c67012aM210088a.m210073a();
        }
        C67015d c67015dM210076b = c67013b.m210076b(autofillIdM210073a, c77029n.getId());
        if (c67015dM210076b == null) {
            return null;
        }
        C77026k c77026kM241525w = c77029n.getUnmergedConfig();
        C77032q c77032q = C77032q.f312889a;
        if (c77026kM241525w.m241481k(c77032q.m241573w())) {
            return null;
        }
        Bundle bundleM210095a = c67015dM210076b.m210095a();
        if (bundleM210095a != null) {
            bundleM210095a.putLong("android.view.contentcapture.EventTimestamp", this.currentSemanticsNodesSnapshotTimestampMillis);
        }
        String str = (String) C77027l.m241492a(c77026kM241525w, c77032q.m241544C());
        if (str != null) {
            c67015dM210076b.m210099e(c77029n.getId(), null, null, str);
        }
        List list = (List) C77027l.m241492a(c77026kM241525w, c77032q.m241545D());
        if (list != null) {
            c67015dM210076b.m210096b("android.widget.TextView");
            c67015dM210076b.m210100f(C53611a.m168071e(list, "\n", null, null, 0, null, null, 62, null));
        }
        C81400d c81400d = (C81400d) C77027l.m241492a(c77026kM241525w, c77032q.m241557g());
        if (c81400d != null) {
            c67015dM210076b.m210096b("android.widget.EditText");
            c67015dM210076b.m210100f(c81400d);
        }
        List list2 = (List) C77027l.m241492a(c77026kM241525w, c77032q.m241554d());
        if (list2 != null) {
            c67015dM210076b.m210097c(C53611a.m168071e(list2, "\n", null, null, 0, null, null, 62, null));
        }
        C77024i c77024i = (C77024i) C77027l.m241492a(c77026kM241525w, c77032q.m241575y());
        if (c77024i != null && (strM15174i = C3504n2.m15174i(c77024i.getValue())) != null) {
            c67015dM210076b.m210096b(strM15174i);
        }
        TextLayoutResult textLayoutResultM15170e = C3504n2.m15170e(c77026kM241525w);
        if (textLayoutResultM15170e != null) {
            TextLayoutInput layoutInput = textLayoutResultM15170e.getLayoutInput();
            c67015dM210076b.m210101g(C42773v.m134866h(layoutInput.getStyle().m257820l()) * layoutInput.getDensity().getDensity() * layoutInput.getDensity().getFontScale(), 0, 0, 0);
        }
        C21063i c21063iM241511h = c77029n.m241511h();
        c67015dM210076b.m210098d((int) c21063iM241511h.m61930o(), (int) c21063iM241511h.m61933r(), 0, 0, (int) c21063iM241511h.m61937v(), (int) c21063iM241511h.m61929n());
        return c67015dM210076b;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(@NotNull View v14) {
    }
}
