package ih0;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import bf0.InterfaceC6448a;
import bf0.InterfaceC6449b;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;
import qh0.C62359f;
import xh0.C82983m;
import xh0.C82989s;
import xh0.InterfaceC82974d;
import xh0.InterfaceC82981k;
import xh0.InterfaceC82988r;
import zg0.C87222a;
import zg0.EnumC87224c;
import zg0.InterfaceC87227f;

/* compiled from: GesturesListener.kt */
@Metadata(m122959d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u001b\b\u0000\u0018\u0000 d2\u00020\u0001:\u0001<Ba\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ\u0015\u0010 \u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0016¢\u0006\u0004\b \u0010\u001aJ1\u0010&\u001a\u00020\u001b2\b\u0010!\u001a\u0004\u0018\u00010\u00162\u0006\u0010\"\u001a\u00020\u00162\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#H\u0016¢\u0006\u0004\b&\u0010'J1\u0010+\u001a\u00020\u001b2\b\u0010!\u001a\u0004\u0018\u00010\u00162\u0006\u0010(\u001a\u00020\u00162\u0006\u0010)\u001a\u00020#2\u0006\u0010*\u001a\u00020#H\u0016¢\u0006\u0004\b+\u0010'J\u0017\u0010,\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b,\u0010\u001aJ3\u00103\u001a\u0004\u0018\u0001022\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020#2\u0006\u00100\u001a\u00020#2\b\b\u0002\u00101\u001a\u00020\u001bH\u0002¢\u0006\u0004\b3\u00104J)\u00106\u001a\u0004\u0018\u0001022\u0006\u00105\u001a\u00020-2\u0006\u0010/\u001a\u00020#2\u0006\u00100\u001a\u00020#H\u0002¢\u0006\u0004\b6\u00107J)\u00108\u001a\u0004\u0018\u0001022\u0006\u00105\u001a\u00020-2\u0006\u0010/\u001a\u00020#2\u0006\u00100\u001a\u00020#H\u0002¢\u0006\u0004\b8\u00107J!\u0010:\u001a\u00020\u00182\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00109\u001a\u00020\u0016H\u0002¢\u0006\u0004\b:\u0010;J!\u0010<\u001a\u00020\u00182\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00109\u001a\u00020\u0016H\u0002¢\u0006\u0004\b<\u0010;J)\u0010?\u001a\u00020\u00182\u0006\u0010>\u001a\u00020=2\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00109\u001a\u00020\u0016H\u0002¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u0018H\u0002¢\u0006\u0004\bA\u0010BJ!\u0010C\u001a\u00020\u00182\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\bC\u0010;J\u0017\u0010E\u001a\u00020\u00182\u0006\u0010D\u001a\u000202H\u0002¢\u0006\u0004\bE\u0010FJ/\u0010K\u001a\u0010\u0012\u0004\u0012\u00020I\u0012\u0006\u0012\u0004\u0018\u00010J0H2\u0006\u0010G\u001a\u0002022\b\u00109\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\bK\u0010LJ\u0017\u0010N\u001a\u00020I2\u0006\u0010M\u001a\u00020\u0016H\u0002¢\u0006\u0004\bN\u0010OJ\u0017\u0010P\u001a\u00020\u001b2\u0006\u00105\u001a\u00020-H\u0002¢\u0006\u0004\bP\u0010QR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010RR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010SR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010TR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010UR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010VR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010WR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010XR\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010XR\u0018\u0010Z\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010YR\u0016\u0010\\\u001a\u00020I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010[R\u0018\u0010^\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010]R\u0016\u0010a\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010c\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010`¨\u0006e"}, m122960d2 = {"Lih0/e;", "Lih0/c;", "Lbf0/b;", "sdkCore", "Ljava/lang/ref/WeakReference;", "Landroid/view/Window;", "windowReference", "", "Lxh0/r;", "attributesProviders", "Lxh0/k;", "interactionPredicate", "Ljava/lang/ref/Reference;", "Landroid/content/Context;", "contextRef", "Lbf0/a;", "internalLogger", "Lxh0/d;", "composeActionTrackingStrategy", "androidActionTrackingStrategy", "<init>", "(Lbf0/b;Ljava/lang/ref/WeakReference;[Lxh0/r;Lxh0/k;Ljava/lang/ref/Reference;Lbf0/a;Lxh0/d;Lxh0/d;)V", "Landroid/view/MotionEvent;", "e", "", "onShowPress", "(Landroid/view/MotionEvent;)V", "", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", "onDown", "event", "j", "startDownEvent", "endUpEvent", "", "velocityX", "velocityY", "onFling", "(Landroid/view/MotionEvent;Landroid/view/MotionEvent;FF)Z", "currentMoveEvent", "distanceX", "distanceY", "onScroll", "onLongPress", "Landroid/view/View;", "decorView", "x", "y", "isScroll", "Lxh0/s;", "d", "(Landroid/view/View;FFZ)Lxh0/s;", "view", PhoneLaunchActivity.TAG, "(Landroid/view/View;FF)Lxh0/s;", "g", "onUpEvent", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/view/View;Landroid/view/MotionEvent;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lzg0/c;", "type", "b", "(Lzg0/c;Landroid/view/View;Landroid/view/MotionEvent;)V", "k", "()V", "h", "target", "n", "(Lxh0/s;)V", "scrollTarget", "", "", "", "l", "(Lxh0/s;Landroid/view/MotionEvent;)Ljava/util/Map;", "endEvent", "m", "(Landroid/view/MotionEvent;)Ljava/lang/String;", "i", "(Landroid/view/View;)Z", "Lbf0/b;", "Ljava/lang/ref/WeakReference;", "[Lxh0/r;", "Lxh0/k;", "Ljava/lang/ref/Reference;", "Lbf0/a;", "Lxh0/d;", "Lzg0/c;", "scrollEventType", "Ljava/lang/String;", "gestureDirection", "Lxh0/s;", "scrollTargetReference", "o", "F", "onTouchDownXPos", "p", "onTouchDownYPos", "q", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ih0.e */
/* loaded from: classes17.dex */
public final class C34611e extends AbstractGestureDetectorOnGestureListenerC34609c {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6449b sdkCore;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final WeakReference<Window> windowReference;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC82988r[] attributesProviders;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC82981k interactionPredicate;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Reference<Context> contextRef;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC82974d composeActionTrackingStrategy;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC82974d androidActionTrackingStrategy;

    /* renamed from: l, reason: from kotlin metadata */
    public EnumC87224c scrollEventType;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public String gestureDirection;

    /* renamed from: n, reason: from kotlin metadata */
    public C82989s scrollTargetReference;

    /* renamed from: o, reason: from kotlin metadata */
    public float onTouchDownXPos;

    /* renamed from: p, reason: from kotlin metadata */
    public float onTouchDownYPos;

    /* compiled from: GesturesListener.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ih0.e$b */
    public static final class b extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ String f131690d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(0);
            this.f131690d = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return this.f131690d;
        }
    }

    public C34611e(@NotNull InterfaceC6449b sdkCore, @NotNull WeakReference<Window> windowReference, @NotNull InterfaceC82988r[] attributesProviders, @NotNull InterfaceC82981k interactionPredicate, @NotNull Reference<Context> contextRef, @NotNull InterfaceC6448a internalLogger, @NotNull InterfaceC82974d composeActionTrackingStrategy, @NotNull InterfaceC82974d androidActionTrackingStrategy) {
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        Intrinsics.checkNotNullParameter(windowReference, "windowReference");
        Intrinsics.checkNotNullParameter(attributesProviders, "attributesProviders");
        Intrinsics.checkNotNullParameter(interactionPredicate, "interactionPredicate");
        Intrinsics.checkNotNullParameter(contextRef, "contextRef");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        Intrinsics.checkNotNullParameter(composeActionTrackingStrategy, "composeActionTrackingStrategy");
        Intrinsics.checkNotNullParameter(androidActionTrackingStrategy, "androidActionTrackingStrategy");
        this.sdkCore = sdkCore;
        this.windowReference = windowReference;
        this.attributesProviders = attributesProviders;
        this.interactionPredicate = interactionPredicate;
        this.contextRef = contextRef;
        this.internalLogger = internalLogger;
        this.composeActionTrackingStrategy = composeActionTrackingStrategy;
        this.androidActionTrackingStrategy = androidActionTrackingStrategy;
        this.gestureDirection = "";
        Context context = contextRef.get();
        if (context != null) {
            composeActionTrackingStrategy.mo95029c(sdkCore, context);
            androidActionTrackingStrategy.mo95029c(sdkCore, context);
        }
    }

    /* renamed from: e */
    public static /* synthetic */ C82989s m103109e(C34611e c34611e, View view, float f14, float f15, boolean z14, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            z14 = false;
        }
        return c34611e.m103113d(view, f14, f15, z14);
    }

    /* renamed from: a */
    public final void m103110a(View decorView, MotionEvent onUpEvent) {
        if (decorView != null) {
            C82989s c82989sM103109e = m103109e(this, decorView, this.onTouchDownXPos, this.onTouchDownYPos, false, 8, null);
            C82989s c82989sM103109e2 = m103109e(this, decorView, onUpEvent.getX(), onUpEvent.getY(), false, 8, null);
            if (c82989sM103109e != null) {
                if (!Intrinsics.m123810e(c82989sM103109e, c82989sM103109e2)) {
                    c82989sM103109e = null;
                }
                if (c82989sM103109e != null) {
                    m103122n(c82989sM103109e);
                }
            }
        }
    }

    /* renamed from: b */
    public final void m103111b(EnumC87224c type, View decorView, MotionEvent onUpEvent) {
        InterfaceC87227f interfaceC87227fM274015a = C87222a.m274015a(this.sdkCore);
        C82989s c82989s = this.scrollTargetReference;
        if (decorView == null || c82989s == null) {
            return;
        }
        interfaceC87227fM274015a.mo171571v(type, C34613g.m103125c(this.interactionPredicate, c82989s), m103120l(c82989s, onUpEvent));
    }

    /* renamed from: c */
    public final void m103112c(View decorView, MotionEvent onUpEvent) {
        EnumC87224c enumC87224c = this.scrollEventType;
        if (enumC87224c == null) {
            m103110a(decorView, onUpEvent);
        } else {
            m103111b(enumC87224c, decorView, onUpEvent);
        }
    }

    /* renamed from: d */
    public final C82989s m103113d(View decorView, float x14, float y14, boolean isScroll) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(0, decorView);
        C82989s c82989s = null;
        boolean z14 = false;
        while (!linkedList.isEmpty()) {
            Object objRemove = linkedList.remove(0);
            Intrinsics.checkNotNullExpressionValue(objRemove, "queue.removeAt(0)");
            View view = (View) objRemove;
            z14 = z14 || m103117i(view);
            C82989s c82989sM103114f = isScroll ? m103114f(view, x14, y14) : m103115g(view, x14, y14);
            if (c82989sM103114f != null) {
                c82989s = c82989sM103114f;
            }
            if (view.getVisibility() == 0 && (view instanceof ViewGroup)) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i14 = 0; i14 < childCount; i14++) {
                    linkedList.add(viewGroup.getChildAt(i14));
                }
            }
        }
        if (c82989s == null) {
            InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.INFO, InterfaceC6448a.d.USER, new b(z14 ? "We could not find a valid target for the gesture event. Compose actions tracking not enabled, or the compose view is not tagged." : "We could not find a valid target for the gesture event. The DecorView was empty and either transparent or not clickable for this Activity."), null, false, null, 56, null);
        }
        return c82989s;
    }

    /* renamed from: f */
    public final C82989s m103114f(View view, float x14, float y14) {
        C82989s c82989sMo103099a = this.androidActionTrackingStrategy.mo103099a(view, x14, y14);
        if (c82989sMo103099a == null) {
            c82989sMo103099a = null;
        }
        C82989s c82989sMo103099a2 = this.composeActionTrackingStrategy.mo103099a(view, x14, y14);
        return c82989sMo103099a2 != null ? c82989sMo103099a2 : c82989sMo103099a;
    }

    /* renamed from: g */
    public final C82989s m103115g(View view, float x14, float y14) {
        C82989s c82989sMo103100b = this.androidActionTrackingStrategy.mo103100b(view, x14, y14);
        if (c82989sMo103100b == null) {
            c82989sMo103100b = null;
        }
        C82989s c82989sMo103100b2 = this.composeActionTrackingStrategy.mo103100b(view, x14, y14);
        return c82989sMo103100b2 != null ? c82989sMo103100b2 : c82989sMo103100b;
    }

    /* renamed from: h */
    public final void m103116h(View decorView, MotionEvent e14) {
        C82989s c82989sM103109e;
        if (decorView == null || (c82989sM103109e = m103109e(this, decorView, e14.getX(), e14.getY(), false, 8, null)) == null) {
            return;
        }
        m103122n(c82989sM103109e);
    }

    /* renamed from: i */
    public final boolean m103117i(View view) {
        String name = view.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "view::class.java.name");
        return C41405k.m130413P(name, "androidx.compose.ui.platform.ComposeView", false, 2, null);
    }

    /* renamed from: j */
    public final void m103118j(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Window window = this.windowReference.get();
        m103112c(window != null ? window.getDecorView() : null, event);
        m103119k();
    }

    /* renamed from: k */
    public final void m103119k() {
        this.scrollTargetReference = null;
        this.scrollEventType = null;
        this.gestureDirection = "";
        this.onTouchDownYPos = 0.0f;
        this.onTouchDownXPos = 0.0f;
    }

    /* renamed from: l */
    public final Map<String, Object> m103120l(C82989s scrollTarget, MotionEvent onUpEvent) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        View view = scrollTarget.m261967b().get();
        if (view != null) {
            String strM103126d = C34613g.m103126d(this.contextRef.get(), view.getId());
            linkedHashMap.put("action.target.classname", C34613g.m103127e(view));
            linkedHashMap.put("action.target.resource_id", strM103126d);
            for (InterfaceC82988r interfaceC82988r : this.attributesProviders) {
                interfaceC82988r.mo194390a(view, linkedHashMap);
            }
        }
        scrollTarget.m261966a();
        if (onUpEvent != null) {
            String strM103121m = m103121m(onUpEvent);
            this.gestureDirection = strM103121m;
            linkedHashMap.put("action.gesture.direction", strM103121m);
        }
        return linkedHashMap;
    }

    /* renamed from: m */
    public final String m103121m(MotionEvent endEvent) {
        float x14 = endEvent.getX() - this.onTouchDownXPos;
        float y14 = endEvent.getY() - this.onTouchDownYPos;
        return Math.abs(x14) > Math.abs(y14) ? x14 > 0.0f ? "right" : "left" : y14 > 0.0f ? "down" : "up";
    }

    /* renamed from: n */
    public final void m103122n(C82989s target) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        View view = target.m261967b().get();
        if (view != null) {
            String strM103126d = C34613g.m103126d(this.contextRef.get(), view.getId());
            linkedHashMap.put("action.target.classname", C34613g.m103127e(view));
            linkedHashMap.put("action.target.resource_id", strM103126d);
            for (InterfaceC82988r interfaceC82988r : this.attributesProviders) {
                interfaceC82988r.mo194390a(view, linkedHashMap);
            }
        }
        target.m261966a();
        C87222a.m274015a(this.sdkCore).mo171573y(EnumC87224c.TAP, C34613g.m103125c(this.interactionPredicate, target), linkedHashMap);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(@NotNull MotionEvent e14) {
        Intrinsics.checkNotNullParameter(e14, "e");
        m103119k();
        this.onTouchDownXPos = e14.getX();
        this.onTouchDownYPos = e14.getY();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent startDownEvent, @NotNull MotionEvent endUpEvent, float velocityX, float velocityY) {
        Intrinsics.checkNotNullParameter(endUpEvent, "endUpEvent");
        this.scrollEventType = EnumC87224c.SWIPE;
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(@NotNull MotionEvent e14) {
        Intrinsics.checkNotNullParameter(e14, "e");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent startDownEvent, @NotNull MotionEvent currentMoveEvent, float distanceX, float distanceY) {
        View decorView;
        Intrinsics.checkNotNullParameter(currentMoveEvent, "currentMoveEvent");
        InterfaceC87227f interfaceC87227fM274015a = C87222a.m274015a(this.sdkCore);
        Window window = this.windowReference.get();
        if (window != null && (decorView = window.getDecorView()) != null && this.scrollEventType == null) {
            C82989s c82989sM103113d = startDownEvent != null ? m103113d(decorView, startDownEvent.getX(), startDownEvent.getY(), true) : null;
            if (c82989sM103113d != null) {
                this.scrollTargetReference = c82989sM103113d;
                Map<String, ? extends Object> mapM103120l = m103120l(c82989sM103113d, null);
                EnumC87224c enumC87224c = EnumC87224c.SCROLL;
                interfaceC87227fM274015a.mo171568q(enumC87224c, C34613g.m103125c(this.interactionPredicate, c82989sM103113d), mapM103120l);
                this.scrollEventType = enumC87224c;
                Unit unit = Unit.f159932a;
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(@NotNull MotionEvent e14) {
        Intrinsics.checkNotNullParameter(e14, "e");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(@NotNull MotionEvent e14) {
        Intrinsics.checkNotNullParameter(e14, "e");
        Window window = this.windowReference.get();
        m103116h(window != null ? window.getDecorView() : null, e14);
        return true;
    }

    public /* synthetic */ C34611e(InterfaceC6449b interfaceC6449b, WeakReference weakReference, InterfaceC82988r[] interfaceC82988rArr, InterfaceC82981k interfaceC82981k, Reference reference, InterfaceC6448a interfaceC6448a, InterfaceC82974d interfaceC82974d, InterfaceC82974d interfaceC82974d2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC6449b, weakReference, (i14 & 4) != 0 ? new InterfaceC82988r[0] : interfaceC82988rArr, (i14 & 8) != 0 ? new C62359f() : interfaceC82981k, reference, interfaceC6448a, (i14 & 64) != 0 ? new C82983m() : interfaceC82974d, (i14 & 128) != 0 ? new C34607a() : interfaceC82974d2);
    }
}
