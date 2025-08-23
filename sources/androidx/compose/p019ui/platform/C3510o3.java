package androidx.compose.p019ui.platform;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import android.view.ViewParent;
import androidx.compose.p019ui.C3067R;
import androidx.compose.p019ui.InterfaceC3250i;
import androidx.compose.runtime.AbstractC3050c;
import androidx.compose.runtime.Recomposer;
import androidx.view.AbstractC4126q;
import androidx.view.C90393j1;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import aw3.C5608k;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5617o0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.C53464l1;
import kotlin.InterfaceC53507w0;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p308i3.C33549g;
import p461o1.C56809a;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.EnumC84111q0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;
import zv3.C88751j;
import zv3.InterfaceC88748g;

/* compiled from: WindowRecomposer.android.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0011\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\t\u001a)\u0010\u000f\u001a\u00020\u000e*\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\"&\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013\",\u0010\u0019\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u00018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0003\"\u0004\b\u0017\u0010\u0018\"\u0018\u0010\u001c\u001a\u00020\u0000*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b\"\u001e\u0010!\u001a\u00020\u000e*\u00020\u00008@X\u0080\u0004¢\u0006\f\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001e¨\u0006\""}, m122960d2 = {"Landroid/view/View;", "Landroidx/compose/runtime/c;", "d", "(Landroid/view/View;)Landroidx/compose/runtime/c;", "Landroid/content/Context;", "applicationContext", "Law3/s0;", "", "e", "(Landroid/content/Context;)Law3/s0;", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Landroidx/lifecycle/q;", "lifecycle", "Landroidx/compose/runtime/Recomposer;", "b", "(Landroid/view/View;Lkotlin/coroutines/CoroutineContext;Landroidx/lifecycle/q;)Landroidx/compose/runtime/Recomposer;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/Map;", "animationScale", "value", PhoneLaunchActivity.TAG, "i", "(Landroid/view/View;Landroidx/compose/runtime/c;)V", "compositionContext", "g", "(Landroid/view/View;)Landroid/view/View;", "contentChild", "h", "(Landroid/view/View;)Landroidx/compose/runtime/Recomposer;", "getWindowRecomposer$annotations", "(Landroid/view/View;)V", "windowRecomposer", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.platform.o3 */
/* loaded from: classes.dex */
public final class C3510o3 {

    /* renamed from: a */
    @NotNull
    public static final Map<Context, InterfaceC5625s0<Float>> f19698a = new LinkedHashMap();

    /* compiled from: WindowRecomposer.android.kt */
    @Metadata(m122959d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"androidx/compose/ui/platform/o3$b", "Landroidx/lifecycle/u;", "Landroidx/lifecycle/x;", "source", "Landroidx/lifecycle/q$a;", "event", "", "onStateChanged", "(Landroidx/lifecycle/x;Landroidx/lifecycle/q$a;)V", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.o3$b */
    public static final class b implements InterfaceC4139u {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC84103o0 f19701d;

        /* renamed from: e */
        public final /* synthetic */ C53464l1 f19702e;

        /* renamed from: f */
        public final /* synthetic */ Recomposer f19703f;

        /* renamed from: g */
        public final /* synthetic */ Ref.ObjectRef<C3543w1> f19704g;

        /* renamed from: h */
        public final /* synthetic */ View f19705h;

        /* compiled from: WindowRecomposer.android.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.ui.platform.o3$b$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f19706a;

            static {
                int[] iArr = new int[AbstractC4126q.a.values().length];
                try {
                    iArr[AbstractC4126q.a.ON_CREATE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AbstractC4126q.a.ON_START.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AbstractC4126q.a.ON_STOP.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[AbstractC4126q.a.ON_DESTROY.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[AbstractC4126q.a.ON_PAUSE.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[AbstractC4126q.a.ON_RESUME.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[AbstractC4126q.a.ON_ANY.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                f19706a = iArr;
            }
        }

        /* compiled from: WindowRecomposer.android.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1", m123675f = "WindowRecomposer.android.kt", m123676l = {396}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.ui.platform.o3$b$b, reason: collision with other inner class name */
        public static final class C89232b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f19707d;

            /* renamed from: e */
            public /* synthetic */ Object f19708e;

            /* renamed from: f */
            public final /* synthetic */ Ref.ObjectRef<C3543w1> f19709f;

            /* renamed from: g */
            public final /* synthetic */ Recomposer f19710g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC4149x f19711h;

            /* renamed from: i */
            public final /* synthetic */ b f19712i;

            /* renamed from: j */
            public final /* synthetic */ View f19713j;

            /* compiled from: WindowRecomposer.android.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1$1$1", m123675f = "WindowRecomposer.android.kt", m123676l = {391}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.ui.platform.o3$b$b$a */
            public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f19714d;

                /* renamed from: e */
                public final /* synthetic */ InterfaceC5625s0<Float> f19715e;

                /* renamed from: f */
                public final /* synthetic */ C3543w1 f19716f;

                /* compiled from: WindowRecomposer.android.kt */
                @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "scaleFactor", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
                /* renamed from: androidx.compose.ui.platform.o3$b$b$a$a, reason: collision with other inner class name */
                public static final class C89233a<T> implements InterfaceC5606j {

                    /* renamed from: d */
                    public final /* synthetic */ C3543w1 f19717d;

                    public C89233a(C3543w1 c3543w1) {
                        this.f19717d = c3543w1;
                    }

                    /* renamed from: a */
                    public final Object m15200a(float f14, @NotNull Continuation<? super Unit> continuation) {
                        this.f19717d.m15345e(f14);
                        return Unit.f159932a;
                    }

                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                        return m15200a(((Number) obj).floatValue(), continuation);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(InterfaceC5625s0<Float> interfaceC5625s0, C3543w1 c3543w1, Continuation<? super a> continuation) {
                    super(2, continuation);
                    this.f19715e = interfaceC5625s0;
                    this.f19716f = c3543w1;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new a(this.f19715e, this.f19716f, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f19714d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        InterfaceC5625s0<Float> interfaceC5625s0 = this.f19715e;
                        C89233a c89233a = new C89233a(this.f19716f);
                        this.f19714d = 1;
                        if (interfaceC5625s0.collect(c89233a, this) == objM68194g) {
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
                public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89232b(Ref.ObjectRef<C3543w1> objectRef, Recomposer recomposer, InterfaceC4149x interfaceC4149x, b bVar, View view, Continuation<? super C89232b> continuation) {
                super(2, continuation);
                this.f19709f = objectRef;
                this.f19710g = recomposer;
                this.f19711h = interfaceC4149x;
                this.f19712i = bVar;
                this.f19713j = view;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                C89232b c89232b = new C89232b(this.f19709f, this.f19710g, this.f19711h, this.f19712i, this.f19713j, continuation);
                c89232b.f19708e = obj;
                return c89232b;
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [int] */
            /* JADX WARN: Type inference failed for: r1v1 */
            /* JADX WARN: Type inference failed for: r1v11, types: [xv3.b2] */
            /* JADX WARN: Type inference failed for: r1v14 */
            /* JADX WARN: Type inference failed for: r1v15 */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Throwable th4;
                InterfaceC84046b2 interfaceC84046b2;
                InterfaceC84046b2 interfaceC84046b2M264625d;
                Object objM68194g = C23268a.m68194g();
                ?? r14 = this.f19707d;
                try {
                    if (r14 == 0) {
                        ResultKt.m122984b(obj);
                        InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f19708e;
                        try {
                            C3543w1 c3543w1 = this.f19709f.f160328d;
                            if (c3543w1 != null) {
                                InterfaceC5625s0 interfaceC5625s0M15195e = C3510o3.m15195e(this.f19713j.getContext().getApplicationContext());
                                c3543w1.m15345e(((Number) interfaceC5625s0M15195e.getValue()).floatValue());
                                interfaceC84046b2M264625d = C84086k.m264625d(interfaceC84103o0, null, null, new a(interfaceC5625s0M15195e, c3543w1, null), 3, null);
                            } else {
                                interfaceC84046b2M264625d = null;
                            }
                            Recomposer recomposer = this.f19710g;
                            this.f19708e = interfaceC84046b2M264625d;
                            this.f19707d = 1;
                            r14 = interfaceC84046b2M264625d;
                            if (recomposer.m12408B0(this) == objM68194g) {
                                return objM68194g;
                            }
                        } catch (Throwable th5) {
                            th4 = th5;
                            interfaceC84046b2 = null;
                            if (interfaceC84046b2 != null) {
                                InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
                            }
                            this.f19711h.getLifecycle().mo18746d(this.f19712i);
                            throw th4;
                        }
                    } else {
                        if (r14 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        InterfaceC84046b2 interfaceC84046b22 = (InterfaceC84046b2) this.f19708e;
                        ResultKt.m122984b(obj);
                        r14 = interfaceC84046b22;
                    }
                    if (r14 != 0) {
                        InterfaceC84046b2.a.m264439a(r14, null, 1, null);
                    }
                    this.f19711h.getLifecycle().mo18746d(this.f19712i);
                    return Unit.f159932a;
                } catch (Throwable th6) {
                    th4 = th6;
                    interfaceC84046b2 = r14;
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C89232b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public b(InterfaceC84103o0 interfaceC84103o0, C53464l1 c53464l1, Recomposer recomposer, Ref.ObjectRef<C3543w1> objectRef, View view) {
            this.f19701d = interfaceC84103o0;
            this.f19702e = c53464l1;
            this.f19703f = recomposer;
            this.f19704g = objectRef;
            this.f19705h = view;
        }

        @Override // androidx.view.InterfaceC4139u
        public void onStateChanged(@NotNull InterfaceC4149x source, @NotNull AbstractC4126q.a event) {
            int i14 = a.f19706a[event.ordinal()];
            if (i14 == 1) {
                C84086k.m264625d(this.f19701d, null, EnumC84111q0.f346806g, new C89232b(this.f19704g, this.f19703f, source, this, this.f19705h, null), 1, null);
                return;
            }
            if (i14 == 2) {
                C53464l1 c53464l1 = this.f19702e;
                if (c53464l1 != null) {
                    c53464l1.m167488i();
                }
                this.f19703f.m12407A0();
                return;
            }
            if (i14 == 3) {
                this.f19703f.m12426n0();
            } else {
                if (i14 != 4) {
                    return;
                }
                this.f19703f.m12413a0();
            }
        }
    }

    /* compiled from: WindowRecomposer.android.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Law3/j;", "", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.ui.platform.WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1", m123675f = "WindowRecomposer.android.kt", m123676l = {117, 123}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.ui.platform.o3$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC5606j<? super Float>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f19718d;

        /* renamed from: e */
        public int f19719e;

        /* renamed from: f */
        public /* synthetic */ Object f19720f;

        /* renamed from: g */
        public final /* synthetic */ ContentResolver f19721g;

        /* renamed from: h */
        public final /* synthetic */ Uri f19722h;

        /* renamed from: i */
        public final /* synthetic */ d f19723i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC88748g<Unit> f19724j;

        /* renamed from: k */
        public final /* synthetic */ Context f19725k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ContentResolver contentResolver, Uri uri, d dVar, InterfaceC88748g<Unit> interfaceC88748g, Context context, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f19721g = contentResolver;
            this.f19722h = uri;
            this.f19723i = dVar;
            this.f19724j = interfaceC88748g;
            this.f19725k = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            c cVar = new c(this.f19721g, this.f19722h, this.f19723i, this.f19724j, this.f19725k, continuation);
            cVar.f19720f = obj;
            return cVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC5606j<? super Float> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x007f, code lost:
        
            if (r4.emit(r9, r8) == r0) goto L26;
         */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0054  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0060 A[Catch: all -> 0x001b, TRY_LEAVE, TryCatch #0 {all -> 0x001b, blocks: (B:7:0x0016, B:18:0x0048, B:22:0x0058, B:24:0x0060, B:14:0x002d, B:17:0x0042), top: B:31:0x0008 }] */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0082  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007f -> B:8:0x0019). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r8.f19719e
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L31
                if (r1 == r3) goto L25
                if (r1 != r2) goto L1d
                java.lang.Object r1 = r8.f19718d
                zv3.i r1 = (zv3.InterfaceC88750i) r1
                java.lang.Object r4 = r8.f19720f
                aw3.j r4 = (aw3.InterfaceC5606j) r4
                kotlin.ResultKt.m122984b(r9)     // Catch: java.lang.Throwable -> L1b
            L19:
                r9 = r4
                goto L48
            L1b:
                r9 = move-exception
                goto L8c
            L1d:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L25:
                java.lang.Object r1 = r8.f19718d
                zv3.i r1 = (zv3.InterfaceC88750i) r1
                java.lang.Object r4 = r8.f19720f
                aw3.j r4 = (aw3.InterfaceC5606j) r4
                kotlin.ResultKt.m122984b(r9)     // Catch: java.lang.Throwable -> L1b
                goto L58
            L31:
                kotlin.ResultKt.m122984b(r9)
                java.lang.Object r9 = r8.f19720f
                aw3.j r9 = (aw3.InterfaceC5606j) r9
                android.content.ContentResolver r1 = r8.f19721g
                android.net.Uri r4 = r8.f19722h
                r5 = 0
                androidx.compose.ui.platform.o3$d r6 = r8.f19723i
                r1.registerContentObserver(r4, r5, r6)
                zv3.g<kotlin.Unit> r1 = r8.f19724j     // Catch: java.lang.Throwable -> L1b
                zv3.i r1 = r1.iterator()     // Catch: java.lang.Throwable -> L1b
            L48:
                r8.f19720f = r9     // Catch: java.lang.Throwable -> L1b
                r8.f19718d = r1     // Catch: java.lang.Throwable -> L1b
                r8.f19719e = r3     // Catch: java.lang.Throwable -> L1b
                java.lang.Object r4 = r1.mo278881a(r8)     // Catch: java.lang.Throwable -> L1b
                if (r4 != r0) goto L55
                goto L81
            L55:
                r7 = r4
                r4 = r9
                r9 = r7
            L58:
                java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L1b
                boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L1b
                if (r9 == 0) goto L82
                r1.next()     // Catch: java.lang.Throwable -> L1b
                android.content.Context r9 = r8.f19725k     // Catch: java.lang.Throwable -> L1b
                android.content.ContentResolver r9 = r9.getContentResolver()     // Catch: java.lang.Throwable -> L1b
                java.lang.String r5 = "animator_duration_scale"
                r6 = 1065353216(0x3f800000, float:1.0)
                float r9 = android.provider.Settings.Global.getFloat(r9, r5, r6)     // Catch: java.lang.Throwable -> L1b
                java.lang.Float r9 = kotlin.coroutines.jvm.internal.Boxing.m123671c(r9)     // Catch: java.lang.Throwable -> L1b
                r8.f19720f = r4     // Catch: java.lang.Throwable -> L1b
                r8.f19718d = r1     // Catch: java.lang.Throwable -> L1b
                r8.f19719e = r2     // Catch: java.lang.Throwable -> L1b
                java.lang.Object r9 = r4.emit(r9, r8)     // Catch: java.lang.Throwable -> L1b
                if (r9 != r0) goto L19
            L81:
                return r0
            L82:
                android.content.ContentResolver r9 = r8.f19721g
                androidx.compose.ui.platform.o3$d r8 = r8.f19723i
                r9.unregisterContentObserver(r8)
                kotlin.Unit r8 = kotlin.Unit.f159932a
                return r8
            L8c:
                android.content.ContentResolver r0 = r8.f19721g
                androidx.compose.ui.platform.o3$d r8 = r8.f19723i
                r0.unregisterContentObserver(r8)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.platform.C3510o3.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: WindowRecomposer.android.kt */
    @Metadata(m122959d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"androidx/compose/ui/platform/o3$d", "Landroid/database/ContentObserver;", "", "selfChange", "Landroid/net/Uri;", "uri", "", "onChange", "(ZLandroid/net/Uri;)V", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.o3$d */
    public static final class d extends ContentObserver {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC88748g<Unit> f19726a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC88748g<Unit> interfaceC88748g, Handler handler) {
            super(handler);
            this.f19726a = interfaceC88748g;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean selfChange, Uri uri) {
            this.f19726a.mo136338j(Unit.f159932a);
        }
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [T, androidx.compose.ui.platform.w1] */
    @NotNull
    /* renamed from: b */
    public static final Recomposer m15192b(@NotNull View view, @NotNull CoroutineContext coroutineContext, AbstractC4126q abstractC4126q) {
        C53464l1 c53464l1;
        if (coroutineContext.get(ContinuationInterceptor.INSTANCE) == null || coroutineContext.get(InterfaceC53507w0.INSTANCE) == null) {
            coroutineContext = C3497m0.INSTANCE.m15155a().plus(coroutineContext);
        }
        InterfaceC53507w0 interfaceC53507w0 = (InterfaceC53507w0) coroutineContext.get(InterfaceC53507w0.INSTANCE);
        if (interfaceC53507w0 != null) {
            C53464l1 c53464l12 = new C53464l1(interfaceC53507w0);
            c53464l12.m167487e();
            c53464l1 = c53464l12;
        } else {
            c53464l1 = null;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        InterfaceC3250i interfaceC3250i = (InterfaceC3250i) coroutineContext.get(InterfaceC3250i.INSTANCE);
        InterfaceC3250i interfaceC3250i2 = interfaceC3250i;
        if (interfaceC3250i == null) {
            ?? c3543w1 = new C3543w1();
            objectRef.f160328d = c3543w1;
            interfaceC3250i2 = c3543w1;
        }
        CoroutineContext coroutineContextPlus = coroutineContext.plus(c53464l1 != null ? c53464l1 : EmptyCoroutineContext.f160155d).plus(interfaceC3250i2);
        Recomposer recomposer = new Recomposer(coroutineContextPlus);
        recomposer.m12426n0();
        InterfaceC84103o0 interfaceC84103o0M264714a = C84107p0.m264714a(coroutineContextPlus);
        if (abstractC4126q == null) {
            InterfaceC4149x interfaceC4149xM18707a = C90393j1.m18707a(view);
            abstractC4126q = interfaceC4149xM18707a != null ? interfaceC4149xM18707a.getLifecycle() : null;
        }
        if (abstractC4126q != null) {
            view.addOnAttachStateChangeListener(new a(view, recomposer));
            abstractC4126q.mo18743a(new b(interfaceC84103o0M264714a, c53464l1, recomposer, objectRef, view));
            return recomposer;
        }
        C56809a.m177184c("ViewTreeLifecycleOwner not found from " + view);
        throw new KotlinNothingValueException();
    }

    /* renamed from: c */
    public static /* synthetic */ Recomposer m15193c(View view, CoroutineContext coroutineContext, AbstractC4126q abstractC4126q, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f160155d;
        }
        if ((i14 & 2) != 0) {
            abstractC4126q = null;
        }
        return m15192b(view, coroutineContext, abstractC4126q);
    }

    /* renamed from: d */
    public static final AbstractC3050c m15194d(@NotNull View view) {
        AbstractC3050c abstractC3050cM15196f = m15196f(view);
        if (abstractC3050cM15196f != null) {
            return abstractC3050cM15196f;
        }
        for (ViewParent parent = view.getParent(); abstractC3050cM15196f == null && (parent instanceof View); parent = parent.getParent()) {
            abstractC3050cM15196f = m15196f((View) parent);
        }
        return abstractC3050cM15196f;
    }

    /* renamed from: e */
    public static final InterfaceC5625s0<Float> m15195e(Context context) {
        InterfaceC5625s0<Float> interfaceC5625s0;
        Map<Context, InterfaceC5625s0<Float>> map = f19698a;
        synchronized (map) {
            try {
                InterfaceC5625s0<Float> interfaceC5625s0M25683d0 = map.get(context);
                if (interfaceC5625s0M25683d0 == null) {
                    ContentResolver contentResolver = context.getContentResolver();
                    Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                    InterfaceC88748g interfaceC88748gM278926b = C88751j.m278926b(-1, null, null, 6, null);
                    interfaceC5625s0M25683d0 = C5608k.m25683d0(C5608k.m25659J(new c(contentResolver, uriFor, new d(interfaceC88748gM278926b, C33549g.m99656a(Looper.getMainLooper())), interfaceC88748gM278926b, context, null)), C84107p0.m264715b(), InterfaceC5617o0.Companion.m25746b(InterfaceC5617o0.INSTANCE, 0L, 0L, 3, null), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                    map.put(context, interfaceC5625s0M25683d0);
                }
                interfaceC5625s0 = interfaceC5625s0M25683d0;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return interfaceC5625s0;
    }

    /* renamed from: f */
    public static final AbstractC3050c m15196f(@NotNull View view) {
        Object tag = view.getTag(C3067R.id.androidx_compose_ui_view_composition_context);
        if (tag instanceof AbstractC3050c) {
            return (AbstractC3050c) tag;
        }
        return null;
    }

    /* renamed from: g */
    public static final View m15197g(View view) {
        Object parent = view.getParent();
        while (parent instanceof View) {
            View view2 = (View) parent;
            if (view2.getId() == 16908290) {
                break;
            }
            parent = view2.getParent();
            view = view2;
        }
        return view;
    }

    @NotNull
    /* renamed from: h */
    public static final Recomposer m15198h(@NotNull View view) {
        if (!view.isAttachedToWindow()) {
            C56809a.m177183b("Cannot locate windowRecomposer; View " + view + " is not attached to a window");
        }
        View viewM15197g = m15197g(view);
        AbstractC3050c abstractC3050cM15196f = m15196f(viewM15197g);
        if (abstractC3050cM15196f == null) {
            return C3505n3.f19675a.m15175a(viewM15197g);
        }
        if (abstractC3050cM15196f instanceof Recomposer) {
            return (Recomposer) abstractC3050cM15196f;
        }
        throw new IllegalStateException("root viewTreeParentCompositionContext is not a Recomposer");
    }

    /* renamed from: i */
    public static final void m15199i(@NotNull View view, AbstractC3050c abstractC3050c) {
        view.setTag(C3067R.id.androidx_compose_ui_view_composition_context, abstractC3050c);
    }

    /* compiled from: WindowRecomposer.android.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, m122960d2 = {"androidx/compose/ui/platform/o3$a", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", Defaults.ABLY_VERSION_PARAM, "", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.o3$a */
    public static final class a implements View.OnAttachStateChangeListener {

        /* renamed from: d */
        public final /* synthetic */ View f19699d;

        /* renamed from: e */
        public final /* synthetic */ Recomposer f19700e;

        public a(View view, Recomposer recomposer) {
            this.f19699d = view;
            this.f19700e = recomposer;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@NotNull View v14) {
            this.f19699d.removeOnAttachStateChangeListener(this);
            this.f19700e.m12413a0();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@NotNull View v14) {
        }
    }
}
