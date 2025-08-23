package androidx.compose.material3;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.app.C1567i;
import androidx.compose.material3.ModalBottomSheetDialogLayout;
import androidx.compose.material3.internal.C2963n;
import androidx.compose.p019ui.platform.AbstractComposeView;
import androidx.compose.p019ui.window.InterfaceC3633g;
import androidx.compose.runtime.AbstractC3050c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import du3.C23268a;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C76878a;
import kotlin.C76926m;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: ModalBottomSheet.android.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0014\u0016BI\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0015J#\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\nH\u0017¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\nH\u0014¢\u0006\u0004\b\u001e\u0010\u0015J\u000f\u0010\u001f\u001a\u00020\nH\u0014¢\u0006\u0004\b\u001f\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R7\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\n0\t8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R$\u0010;\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u00078\u0014@RX\u0094\u000e¢\u0006\f\n\u0004\b9\u0010%\u001a\u0004\b:\u0010'¨\u0006<"}, m122960d2 = {"Landroidx/compose/material3/ModalBottomSheetDialogLayout;", "Landroidx/compose/ui/platform/AbstractComposeView;", "Landroidx/compose/ui/window/g;", "Landroid/content/Context;", "context", "Landroid/view/Window;", "window", "", "shouldDismissOnBackPress", "Lkotlin/Function0;", "", "onDismissRequest", "Lv/a;", "", "Lv/m;", "predictiveBackProgress", "Lxv3/o0;", "scope", "<init>", "(Landroid/content/Context;Landroid/view/Window;ZLkotlin/jvm/functions/Function0;Lv/a;Lxv3/o0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "b", "Landroidx/compose/runtime/c;", LocalState.JSON_PROPERTY_PARENT, "content", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/runtime/c;Lkotlin/jvm/functions/Function2;)V", "Content", "(Landroidx/compose/runtime/a;I)V", "onAttachedToWindow", "onDetachedFromWindow", "d", "Landroid/view/Window;", "getWindow", "()Landroid/view/Window;", "e", "Z", "getShouldDismissOnBackPress", "()Z", PhoneLaunchActivity.TAG, "Lkotlin/jvm/functions/Function0;", "g", "Lv/a;", "h", "Lxv3/o0;", "<set-?>", "i", "Ln0/i1;", "getContent", "()Lkotlin/jvm/functions/Function2;", "setContent", "(Lkotlin/jvm/functions/Function2;)V", "", "j", "Ljava/lang/Object;", "backCallback", "k", "getShouldCreateCompositionOnAttachedToWindow", "shouldCreateCompositionOnAttachedToWindow", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
final class ModalBottomSheetDialogLayout extends AbstractComposeView implements InterfaceC3633g {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Window window;

    /* renamed from: e, reason: from kotlin metadata */
    public final boolean shouldDismissOnBackPress;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onDismissRequest;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C76878a<Float, C76926m> predictiveBackProgress;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 scope;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 content;

    /* renamed from: j, reason: from kotlin metadata */
    public Object backCallback;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean shouldCreateCompositionOnAttachedToWindow;

    /* compiled from: ModalBottomSheet.android.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ!\u0010\r\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Landroidx/compose/material3/ModalBottomSheetDialogLayout$a;", "", "<init>", "()V", "Lkotlin/Function0;", "", "onDismissRequest", "Landroid/window/OnBackInvokedCallback;", "b", "(Lkotlin/jvm/functions/Function0;)Landroid/window/OnBackInvokedCallback;", "Landroid/view/View;", "view", "backCallback", "d", "(Landroid/view/View;Ljava/lang/Object;)V", "e", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.ModalBottomSheetDialogLayout$a */
    public static final class C2855a {

        /* renamed from: a */
        @NotNull
        public static final C2855a f16044a = new C2855a();

        @JvmStatic
        @NotNull
        /* renamed from: b */
        public static final OnBackInvokedCallback m11401b(@NotNull final Function0<Unit> onDismissRequest) {
            return new OnBackInvokedCallback() { // from class: androidx.compose.material3.y
                public final void onBackInvoked() {
                    ModalBottomSheetDialogLayout.C2855a.m11402c(onDismissRequest);
                }
            };
        }

        /* renamed from: c */
        public static final void m11402c(Function0 function0) {
            function0.invoke();
        }

        @JvmStatic
        /* renamed from: d */
        public static final void m11403d(@NotNull View view, Object backCallback) {
            OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
            if (!(backCallback instanceof OnBackInvokedCallback) || (onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher()) == null) {
                return;
            }
            onBackInvokedDispatcherFindOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, (OnBackInvokedCallback) backCallback);
        }

        @JvmStatic
        /* renamed from: e */
        public static final void m11404e(@NotNull View view, Object backCallback) {
            OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
            if (!(backCallback instanceof OnBackInvokedCallback) || (onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher()) == null) {
                return;
            }
            onBackInvokedDispatcherFindOnBackInvokedDispatcher.unregisterOnBackInvokedCallback((OnBackInvokedCallback) backCallback);
        }
    }

    /* compiled from: ModalBottomSheet.android.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Landroidx/compose/material3/ModalBottomSheetDialogLayout$b;", "", "<init>", "()V", "Lkotlin/Function0;", "", "onDismissRequest", "Lv/a;", "", "Lv/m;", "predictiveBackProgress", "Lxv3/o0;", "scope", "Landroid/window/OnBackAnimationCallback;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function0;Lv/a;Lxv3/o0;)Landroid/window/OnBackAnimationCallback;", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.ModalBottomSheetDialogLayout$b */
    public static final class C2856b {

        /* renamed from: a */
        @NotNull
        public static final C2856b f16045a = new C2856b();

        /* compiled from: ModalBottomSheet.android.kt */
        @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"androidx/compose/material3/ModalBottomSheetDialogLayout$b$a", "Landroid/window/OnBackAnimationCallback;", "Landroid/window/BackEvent;", "backEvent", "", "onBackStarted", "(Landroid/window/BackEvent;)V", "onBackProgressed", "onBackInvoked", "()V", "onBackCancelled", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.material3.ModalBottomSheetDialogLayout$b$a */
        public static final class a implements OnBackAnimationCallback {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC84103o0 f16046a;

            /* renamed from: b */
            public final /* synthetic */ C76878a<Float, C76926m> f16047b;

            /* renamed from: c */
            public final /* synthetic */ Function0<Unit> f16048c;

            /* compiled from: ModalBottomSheet.android.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.material3.ModalBottomSheetDialogLayout$Api34Impl$createBackCallback$1$onBackCancelled$1", m123675f = "ModalBottomSheet.android.kt", m123676l = {419}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.material3.ModalBottomSheetDialogLayout$b$a$a, reason: collision with other inner class name */
            public static final class C89200a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f16049d;

                /* renamed from: e */
                public final /* synthetic */ C76878a<Float, C76926m> f16050e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89200a(C76878a<Float, C76926m> c76878a, Continuation<? super C89200a> continuation) {
                    super(2, continuation);
                    this.f16050e = c76878a;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new C89200a(this.f16050e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f16049d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        C76878a<Float, C76926m> c76878a = this.f16050e;
                        Float fM123671c = Boxing.m123671c(0.0f);
                        this.f16049d = 1;
                        if (C76878a.m240813g(c76878a, fM123671c, null, null, null, this, 14, null) == objM68194g) {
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
                    return ((C89200a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* compiled from: ModalBottomSheet.android.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.material3.ModalBottomSheetDialogLayout$Api34Impl$createBackCallback$1$onBackProgressed$1", m123675f = "ModalBottomSheet.android.kt", m123676l = {410}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.material3.ModalBottomSheetDialogLayout$b$a$b */
            public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f16051d;

                /* renamed from: e */
                public final /* synthetic */ C76878a<Float, C76926m> f16052e;

                /* renamed from: f */
                public final /* synthetic */ BackEvent f16053f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(C76878a<Float, C76926m> c76878a, BackEvent backEvent, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f16052e = c76878a;
                    this.f16053f = backEvent;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new b(this.f16052e, this.f16053f, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f16051d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        C76878a<Float, C76926m> c76878a = this.f16052e;
                        Float fM123671c = Boxing.m123671c(C2963n.f17049a.m11875a(this.f16053f.getProgress()));
                        this.f16051d = 1;
                        if (c76878a.m240829u(fM123671c, this) == objM68194g) {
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
                    return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* compiled from: ModalBottomSheet.android.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.material3.ModalBottomSheetDialogLayout$Api34Impl$createBackCallback$1$onBackStarted$1", m123675f = "ModalBottomSheet.android.kt", m123676l = {404}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.material3.ModalBottomSheetDialogLayout$b$a$c */
            public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f16054d;

                /* renamed from: e */
                public final /* synthetic */ C76878a<Float, C76926m> f16055e;

                /* renamed from: f */
                public final /* synthetic */ BackEvent f16056f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(C76878a<Float, C76926m> c76878a, BackEvent backEvent, Continuation<? super c> continuation) {
                    super(2, continuation);
                    this.f16055e = c76878a;
                    this.f16056f = backEvent;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new c(this.f16055e, this.f16056f, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f16054d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        C76878a<Float, C76926m> c76878a = this.f16055e;
                        Float fM123671c = Boxing.m123671c(C2963n.f17049a.m11875a(this.f16056f.getProgress()));
                        this.f16054d = 1;
                        if (c76878a.m240829u(fM123671c, this) == objM68194g) {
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
                    return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            public a(InterfaceC84103o0 interfaceC84103o0, C76878a<Float, C76926m> c76878a, Function0<Unit> function0) {
                this.f16046a = interfaceC84103o0;
                this.f16047b = c76878a;
                this.f16048c = function0;
            }

            public void onBackCancelled() {
                C84086k.m264625d(this.f16046a, null, null, new C89200a(this.f16047b, null), 3, null);
            }

            public void onBackInvoked() {
                this.f16048c.invoke();
            }

            public void onBackProgressed(@NotNull BackEvent backEvent) {
                C84086k.m264625d(this.f16046a, null, null, new b(this.f16047b, backEvent, null), 3, null);
            }

            public void onBackStarted(@NotNull BackEvent backEvent) {
                C84086k.m264625d(this.f16046a, null, null, new c(this.f16047b, backEvent, null), 3, null);
            }
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public static final OnBackAnimationCallback m11405a(@NotNull Function0<Unit> onDismissRequest, @NotNull C76878a<Float, C76926m> predictiveBackProgress, @NotNull InterfaceC84103o0 scope) {
            return new a(scope, predictiveBackProgress, onDismissRequest);
        }
    }

    /* compiled from: ModalBottomSheet.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.ModalBottomSheetDialogLayout$c */
    public static final class C2857c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ int f16058e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2857c(int i14) {
            super(2);
            this.f16058e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            ModalBottomSheetDialogLayout.this.Content(interfaceC3048a, C53512x1.m167679a(this.f16058e | 1));
        }
    }

    public ModalBottomSheetDialogLayout(@NotNull Context context, @NotNull Window window, boolean z14, @NotNull Function0<Unit> function0, @NotNull C76878a<Float, C76926m> c76878a, @NotNull InterfaceC84103o0 interfaceC84103o0) {
        super(context, null, 0, 6, null);
        this.window = window;
        this.shouldDismissOnBackPress = z14;
        this.onDismissRequest = function0;
        this.predictiveBackProgress = c76878a;
        this.scope = interfaceC84103o0;
        this.content = C53513x2.m167685f(C2943h.f16882a.m11770a(), null, 2, null);
    }

    /* renamed from: a */
    private final void m11397a() {
        int i14;
        if (!this.shouldDismissOnBackPress || (i14 = Build.VERSION.SDK_INT) < 33) {
            return;
        }
        if (this.backCallback == null) {
            this.backCallback = i14 >= 34 ? C1567i.m5061a(C2856b.m11405a(this.onDismissRequest, this.predictiveBackProgress, this.scope)) : C2855a.m11401b(this.onDismissRequest);
        }
        C2855a.m11403d(this, this.backCallback);
    }

    /* renamed from: b */
    private final void m11398b() {
        if (Build.VERSION.SDK_INT >= 33) {
            C2855a.m11404e(this, this.backCallback);
        }
        this.backCallback = null;
    }

    private final void setContent(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
        this.content.setValue(function2);
    }

    @Override // androidx.compose.p019ui.platform.AbstractComposeView
    public void Content(InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(576708319);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(576708319, i15, -1, "androidx.compose.material3.ModalBottomSheetDialogLayout.Content (ModalBottomSheet.android.kt:352)");
            }
            getContent().invoke(interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new C2857c(i14));
        }
    }

    /* renamed from: c */
    public final void m11399c(@NotNull AbstractC3050c parent, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> content) {
        setParentCompositionContext(parent);
        setContent(content);
        this.shouldCreateCompositionOnAttachedToWindow = true;
        createComposition();
    }

    public final Function2<InterfaceC3048a, Integer, Unit> getContent() {
        return (Function2) this.content.getValue();
    }

    @Override // androidx.compose.p019ui.platform.AbstractComposeView
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.shouldCreateCompositionOnAttachedToWindow;
    }

    @Override // androidx.compose.p019ui.window.InterfaceC3633g
    @NotNull
    public Window getWindow() {
        return this.window;
    }

    @Override // androidx.compose.p019ui.platform.AbstractComposeView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m11397a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m11398b();
    }
}
