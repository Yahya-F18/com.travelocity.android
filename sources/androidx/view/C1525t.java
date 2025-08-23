package androidx.view;

import android.os.Build;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.view.AbstractC4126q;
import androidx.view.C1525t;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p397l3.InterfaceC42819b;

/* compiled from: OnBackPressedDispatcher.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u000458\u0011\u0018B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bB\u0015\b\u0017\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\fH\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001f\u0010\u001bJ\u0017\u0010\"\u001a\u00020\f2\u0006\u0010!\u001a\u00020 H\u0003¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\f2\u0006\u0010!\u001a\u00020 H\u0003¢\u0006\u0004\b$\u0010#J\u000f\u0010%\u001a\u00020\fH\u0003¢\u0006\u0004\b%\u0010\u001bR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000f0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00100\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00107\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010:\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010;\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u00109¨\u0006<"}, m122960d2 = {"Landroidx/activity/t;", "", "Ljava/lang/Runnable;", "fallbackOnBackPressed", "Ll3/b;", "", "onHasEnabledCallbacksChanged", "<init>", "(Ljava/lang/Runnable;Ll3/b;)V", "(Ljava/lang/Runnable;)V", "Landroid/window/OnBackInvokedDispatcher;", "invoker", "", "o", "(Landroid/window/OnBackInvokedDispatcher;)V", "Landroidx/activity/s;", "onBackPressedCallback", "h", "(Landroidx/activity/s;)V", "Landroidx/activity/c;", "j", "(Landroidx/activity/s;)Landroidx/activity/c;", "Landroidx/lifecycle/x;", "owner", "i", "(Landroidx/lifecycle/x;Landroidx/activity/s;)V", "l", "()V", "shouldBeRegistered", "p", "(Z)V", "q", "Landroidx/activity/b;", "backEvent", "n", "(Landroidx/activity/b;)V", "m", "k", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Runnable;", "b", "Ll3/b;", "Lkotlin/collections/ArrayDeque;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/collections/ArrayDeque;", "onBackPressedCallbacks", "d", "Landroidx/activity/s;", "inProgressCallback", "Landroid/window/OnBackInvokedCallback;", "e", "Landroid/window/OnBackInvokedCallback;", "onBackInvokedCallback", PhoneLaunchActivity.TAG, "Landroid/window/OnBackInvokedDispatcher;", "invokedDispatcher", "g", "Z", "backInvokedCallbackRegistered", "hasEnabledCallbacks", "activity_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.activity.t */
/* loaded from: classes.dex */
public final class C1525t {

    /* renamed from: a, reason: from kotlin metadata */
    public final Runnable fallbackOnBackPressed;

    /* renamed from: b, reason: from kotlin metadata */
    public final InterfaceC42819b<Boolean> onHasEnabledCallbacksChanged;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final ArrayDeque<AbstractC1524s> onBackPressedCallbacks;

    /* renamed from: d, reason: from kotlin metadata */
    public AbstractC1524s inProgressCallback;

    /* renamed from: e, reason: from kotlin metadata */
    public OnBackInvokedCallback onBackInvokedCallback;

    /* renamed from: f, reason: from kotlin metadata */
    public OnBackInvokedDispatcher invokedDispatcher;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean backInvokedCallbackRegistered;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean hasEnabledCallbacks;

    /* compiled from: OnBackPressedDispatcher.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/activity/b;", "backEvent", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/activity/b;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.activity.t$a */
    public static final class a extends Lambda implements Function1<C1502b, Unit> {
        public a() {
            super(1);
        }

        /* renamed from: a */
        public final void m4814a(@NotNull C1502b backEvent) {
            Intrinsics.checkNotNullParameter(backEvent, "backEvent");
            C1525t.this.m4810n(backEvent);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C1502b c1502b) {
            m4814a(c1502b);
            return Unit.f159932a;
        }
    }

    /* compiled from: OnBackPressedDispatcher.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/activity/b;", "backEvent", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/activity/b;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.activity.t$b */
    public static final class b extends Lambda implements Function1<C1502b, Unit> {
        public b() {
            super(1);
        }

        /* renamed from: a */
        public final void m4815a(@NotNull C1502b backEvent) {
            Intrinsics.checkNotNullParameter(backEvent, "backEvent");
            C1525t.this.m4809m(backEvent);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C1502b c1502b) {
            m4815a(c1502b);
            return Unit.f159932a;
        }
    }

    /* compiled from: OnBackPressedDispatcher.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.activity.t$c */
    public static final class c extends Lambda implements Function0<Unit> {
        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C1525t.this.m4808l();
        }
    }

    /* compiled from: OnBackPressedDispatcher.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.activity.t$d */
    public static final class d extends Lambda implements Function0<Unit> {
        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C1525t.this.m4807k();
        }
    }

    /* compiled from: OnBackPressedDispatcher.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.activity.t$e */
    public static final class e extends Lambda implements Function0<Unit> {
        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C1525t.this.m4808l();
        }
    }

    /* compiled from: OnBackPressedDispatcher.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Landroidx/activity/t$f;", "", "<init>", "()V", "dispatcher", "", "priority", "callback", "", "d", "(Ljava/lang/Object;ILjava/lang/Object;)V", "e", "(Ljava/lang/Object;Ljava/lang/Object;)V", "Lkotlin/Function0;", "onBackInvoked", "Landroid/window/OnBackInvokedCallback;", "b", "(Lkotlin/jvm/functions/Function0;)Landroid/window/OnBackInvokedCallback;", "activity_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.activity.t$f */
    public static final class f {

        /* renamed from: a */
        @NotNull
        public static final f f7311a = new f();

        /* renamed from: c */
        public static final void m4817c(Function0 onBackInvoked) {
            Intrinsics.checkNotNullParameter(onBackInvoked, "$onBackInvoked");
            onBackInvoked.invoke();
        }

        @NotNull
        /* renamed from: b */
        public final OnBackInvokedCallback m4818b(@NotNull final Function0<Unit> onBackInvoked) {
            Intrinsics.checkNotNullParameter(onBackInvoked, "onBackInvoked");
            return new OnBackInvokedCallback() { // from class: androidx.activity.u
                public final void onBackInvoked() {
                    C1525t.f.m4817c(onBackInvoked);
                }
            };
        }

        /* renamed from: d */
        public final void m4819d(@NotNull Object dispatcher, int priority, @NotNull Object callback) {
            Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
            Intrinsics.checkNotNullParameter(callback, "callback");
            ((OnBackInvokedDispatcher) dispatcher).registerOnBackInvokedCallback(priority, (OnBackInvokedCallback) callback);
        }

        /* renamed from: e */
        public final void m4820e(@NotNull Object dispatcher, @NotNull Object callback) {
            Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
            Intrinsics.checkNotNullParameter(callback, "callback");
            ((OnBackInvokedDispatcher) dispatcher).unregisterOnBackInvokedCallback((OnBackInvokedCallback) callback);
        }
    }

    /* compiled from: OnBackPressedDispatcher.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jq\u0010\u0010\u001a\u00020\u000f2!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u00042!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Landroidx/activity/t$g;", "", "<init>", "()V", "Lkotlin/Function1;", "Landroidx/activity/b;", "Lkotlin/ParameterName;", "name", "backEvent", "", "onBackStarted", "onBackProgressed", "Lkotlin/Function0;", "onBackInvoked", "onBackCancelled", "Landroid/window/OnBackInvokedCallback;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Landroid/window/OnBackInvokedCallback;", "activity_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.activity.t$g */
    public static final class g {

        /* renamed from: a */
        @NotNull
        public static final g f7312a = new g();

        /* compiled from: OnBackPressedDispatcher.kt */
        @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"androidx/activity/t$g$a", "Landroid/window/OnBackAnimationCallback;", "Landroid/window/BackEvent;", "backEvent", "", "onBackStarted", "(Landroid/window/BackEvent;)V", "onBackProgressed", "onBackInvoked", "()V", "onBackCancelled", "activity_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.activity.t$g$a */
        public static final class a implements OnBackAnimationCallback {

            /* renamed from: a */
            public final /* synthetic */ Function1<C1502b, Unit> f7313a;

            /* renamed from: b */
            public final /* synthetic */ Function1<C1502b, Unit> f7314b;

            /* renamed from: c */
            public final /* synthetic */ Function0<Unit> f7315c;

            /* renamed from: d */
            public final /* synthetic */ Function0<Unit> f7316d;

            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super C1502b, Unit> function1, Function1<? super C1502b, Unit> function12, Function0<Unit> function0, Function0<Unit> function02) {
                this.f7313a = function1;
                this.f7314b = function12;
                this.f7315c = function0;
                this.f7316d = function02;
            }

            public void onBackCancelled() {
                this.f7316d.invoke();
            }

            public void onBackInvoked() {
                this.f7315c.invoke();
            }

            public void onBackProgressed(@NotNull BackEvent backEvent) {
                Intrinsics.checkNotNullParameter(backEvent, "backEvent");
                this.f7314b.invoke(new C1502b(backEvent));
            }

            public void onBackStarted(@NotNull BackEvent backEvent) {
                Intrinsics.checkNotNullParameter(backEvent, "backEvent");
                this.f7313a.invoke(new C1502b(backEvent));
            }
        }

        @NotNull
        /* renamed from: a */
        public final OnBackInvokedCallback m4821a(@NotNull Function1<? super C1502b, Unit> onBackStarted, @NotNull Function1<? super C1502b, Unit> onBackProgressed, @NotNull Function0<Unit> onBackInvoked, @NotNull Function0<Unit> onBackCancelled) {
            Intrinsics.checkNotNullParameter(onBackStarted, "onBackStarted");
            Intrinsics.checkNotNullParameter(onBackProgressed, "onBackProgressed");
            Intrinsics.checkNotNullParameter(onBackInvoked, "onBackInvoked");
            Intrinsics.checkNotNullParameter(onBackCancelled, "onBackCancelled");
            return new a(onBackStarted, onBackProgressed, onBackInvoked, onBackCancelled);
        }
    }

    /* compiled from: OnBackPressedDispatcher.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0082\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Landroidx/activity/t$h;", "Landroidx/lifecycle/u;", "Landroidx/activity/c;", "Landroidx/lifecycle/q;", "lifecycle", "Landroidx/activity/s;", "onBackPressedCallback", "<init>", "(Landroidx/activity/t;Landroidx/lifecycle/q;Landroidx/activity/s;)V", "Landroidx/lifecycle/x;", "source", "Landroidx/lifecycle/q$a;", "event", "", "onStateChanged", "(Landroidx/lifecycle/x;Landroidx/lifecycle/q$a;)V", "cancel", "()V", "d", "Landroidx/lifecycle/q;", "e", "Landroidx/activity/s;", PhoneLaunchActivity.TAG, "Landroidx/activity/c;", "currentCancellable", "activity_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.activity.t$h */
    public final class h implements InterfaceC4139u, InterfaceC1503c {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final AbstractC4126q lifecycle;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final AbstractC1524s onBackPressedCallback;

        /* renamed from: f, reason: from kotlin metadata */
        public InterfaceC1503c currentCancellable;

        /* renamed from: g */
        public final /* synthetic */ C1525t f7320g;

        public h(@NotNull C1525t c1525t, @NotNull AbstractC4126q lifecycle, AbstractC1524s onBackPressedCallback) {
            Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
            Intrinsics.checkNotNullParameter(onBackPressedCallback, "onBackPressedCallback");
            this.f7320g = c1525t;
            this.lifecycle = lifecycle;
            this.onBackPressedCallback = onBackPressedCallback;
            lifecycle.mo18743a(this);
        }

        @Override // androidx.view.InterfaceC1503c
        public void cancel() {
            this.lifecycle.mo18746d(this);
            this.onBackPressedCallback.removeCancellable(this);
            InterfaceC1503c interfaceC1503c = this.currentCancellable;
            if (interfaceC1503c != null) {
                interfaceC1503c.cancel();
            }
            this.currentCancellable = null;
        }

        @Override // androidx.view.InterfaceC4139u
        public void onStateChanged(@NotNull InterfaceC4149x source, @NotNull AbstractC4126q.a event) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(event, "event");
            if (event == AbstractC4126q.a.ON_START) {
                this.currentCancellable = this.f7320g.m4806j(this.onBackPressedCallback);
                return;
            }
            if (event != AbstractC4126q.a.ON_STOP) {
                if (event == AbstractC4126q.a.ON_DESTROY) {
                    cancel();
                }
            } else {
                InterfaceC1503c interfaceC1503c = this.currentCancellable;
                if (interfaceC1503c != null) {
                    interfaceC1503c.cancel();
                }
            }
        }
    }

    /* compiled from: OnBackPressedDispatcher.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Landroidx/activity/t$i;", "Landroidx/activity/c;", "Landroidx/activity/s;", "onBackPressedCallback", "<init>", "(Landroidx/activity/t;Landroidx/activity/s;)V", "", "cancel", "()V", "d", "Landroidx/activity/s;", "activity_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.activity.t$i */
    public final class i implements InterfaceC1503c {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final AbstractC1524s onBackPressedCallback;

        /* renamed from: e */
        public final /* synthetic */ C1525t f7322e;

        public i(@NotNull C1525t c1525t, AbstractC1524s onBackPressedCallback) {
            Intrinsics.checkNotNullParameter(onBackPressedCallback, "onBackPressedCallback");
            this.f7322e = c1525t;
            this.onBackPressedCallback = onBackPressedCallback;
        }

        @Override // androidx.view.InterfaceC1503c
        public void cancel() {
            this.f7322e.onBackPressedCallbacks.remove(this.onBackPressedCallback);
            if (Intrinsics.m123810e(this.f7322e.inProgressCallback, this.onBackPressedCallback)) {
                this.onBackPressedCallback.handleOnBackCancelled();
                this.f7322e.inProgressCallback = null;
            }
            this.onBackPressedCallback.removeCancellable(this);
            Function0<Unit> enabledChangedCallback$activity_release = this.onBackPressedCallback.getEnabledChangedCallback$activity_release();
            if (enabledChangedCallback$activity_release != null) {
                enabledChangedCallback$activity_release.invoke();
            }
            this.onBackPressedCallback.setEnabledChangedCallback$activity_release(null);
        }
    }

    /* compiled from: OnBackPressedDispatcher.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.activity.t$j */
    public /* synthetic */ class j extends FunctionReferenceImpl implements Function0<Unit> {
        public j(Object obj) {
            super(0, obj, C1525t.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((C1525t) this.receiver).m4813q();
        }
    }

    /* compiled from: OnBackPressedDispatcher.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.activity.t$k */
    public /* synthetic */ class k extends FunctionReferenceImpl implements Function0<Unit> {
        public k(Object obj) {
            super(0, obj, C1525t.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((C1525t) this.receiver).m4813q();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public C1525t() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* renamed from: h */
    public final void m4804h(@NotNull AbstractC1524s onBackPressedCallback) {
        Intrinsics.checkNotNullParameter(onBackPressedCallback, "onBackPressedCallback");
        m4806j(onBackPressedCallback);
    }

    /* renamed from: i */
    public final void m4805i(@NotNull InterfaceC4149x owner, @NotNull AbstractC1524s onBackPressedCallback) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(onBackPressedCallback, "onBackPressedCallback");
        AbstractC4126q lifecycle = owner.getLifecycle();
        if (lifecycle.getState() == AbstractC4126q.b.DESTROYED) {
            return;
        }
        onBackPressedCallback.addCancellable(new h(this, lifecycle, onBackPressedCallback));
        m4813q();
        onBackPressedCallback.setEnabledChangedCallback$activity_release(new j(this));
    }

    @NotNull
    /* renamed from: j */
    public final InterfaceC1503c m4806j(@NotNull AbstractC1524s onBackPressedCallback) {
        Intrinsics.checkNotNullParameter(onBackPressedCallback, "onBackPressedCallback");
        this.onBackPressedCallbacks.add(onBackPressedCallback);
        i iVar = new i(this, onBackPressedCallback);
        onBackPressedCallback.addCancellable(iVar);
        m4813q();
        onBackPressedCallback.setEnabledChangedCallback$activity_release(new k(this));
        return iVar;
    }

    /* renamed from: k */
    public final void m4807k() {
        AbstractC1524s abstractC1524sPrevious;
        AbstractC1524s abstractC1524s = this.inProgressCallback;
        if (abstractC1524s == null) {
            ArrayDeque<AbstractC1524s> arrayDeque = this.onBackPressedCallbacks;
            ListIterator<AbstractC1524s> listIterator = arrayDeque.listIterator(arrayDeque.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    abstractC1524sPrevious = null;
                    break;
                } else {
                    abstractC1524sPrevious = listIterator.previous();
                    if (abstractC1524sPrevious.getIsEnabled()) {
                        break;
                    }
                }
            }
            abstractC1524s = abstractC1524sPrevious;
        }
        this.inProgressCallback = null;
        if (abstractC1524s != null) {
            abstractC1524s.handleOnBackCancelled();
        }
    }

    /* renamed from: l */
    public final void m4808l() {
        AbstractC1524s abstractC1524sPrevious;
        AbstractC1524s abstractC1524s = this.inProgressCallback;
        if (abstractC1524s == null) {
            ArrayDeque<AbstractC1524s> arrayDeque = this.onBackPressedCallbacks;
            ListIterator<AbstractC1524s> listIterator = arrayDeque.listIterator(arrayDeque.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    abstractC1524sPrevious = null;
                    break;
                } else {
                    abstractC1524sPrevious = listIterator.previous();
                    if (abstractC1524sPrevious.getIsEnabled()) {
                        break;
                    }
                }
            }
            abstractC1524s = abstractC1524sPrevious;
        }
        this.inProgressCallback = null;
        if (abstractC1524s != null) {
            abstractC1524s.handleOnBackPressed();
            return;
        }
        Runnable runnable = this.fallbackOnBackPressed;
        if (runnable != null) {
            runnable.run();
        }
    }

    /* renamed from: m */
    public final void m4809m(C1502b backEvent) {
        AbstractC1524s abstractC1524sPrevious;
        AbstractC1524s abstractC1524s = this.inProgressCallback;
        if (abstractC1524s == null) {
            ArrayDeque<AbstractC1524s> arrayDeque = this.onBackPressedCallbacks;
            ListIterator<AbstractC1524s> listIterator = arrayDeque.listIterator(arrayDeque.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    abstractC1524sPrevious = null;
                    break;
                } else {
                    abstractC1524sPrevious = listIterator.previous();
                    if (abstractC1524sPrevious.getIsEnabled()) {
                        break;
                    }
                }
            }
            abstractC1524s = abstractC1524sPrevious;
        }
        if (abstractC1524s != null) {
            abstractC1524s.handleOnBackProgressed(backEvent);
        }
    }

    /* renamed from: n */
    public final void m4810n(C1502b backEvent) {
        AbstractC1524s abstractC1524sPrevious;
        ArrayDeque<AbstractC1524s> arrayDeque = this.onBackPressedCallbacks;
        ListIterator<AbstractC1524s> listIterator = arrayDeque.listIterator(arrayDeque.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                abstractC1524sPrevious = null;
                break;
            } else {
                abstractC1524sPrevious = listIterator.previous();
                if (abstractC1524sPrevious.getIsEnabled()) {
                    break;
                }
            }
        }
        AbstractC1524s abstractC1524s = abstractC1524sPrevious;
        this.inProgressCallback = abstractC1524s;
        if (abstractC1524s != null) {
            abstractC1524s.handleOnBackStarted(backEvent);
        }
    }

    /* renamed from: o */
    public final void m4811o(@NotNull OnBackInvokedDispatcher invoker) {
        Intrinsics.checkNotNullParameter(invoker, "invoker");
        this.invokedDispatcher = invoker;
        m4812p(this.hasEnabledCallbacks);
    }

    /* renamed from: p */
    public final void m4812p(boolean shouldBeRegistered) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.invokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback = this.onBackInvokedCallback;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        if (shouldBeRegistered && !this.backInvokedCallbackRegistered) {
            f.f7311a.m4819d(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.backInvokedCallbackRegistered = true;
        } else {
            if (shouldBeRegistered || !this.backInvokedCallbackRegistered) {
                return;
            }
            f.f7311a.m4820e(onBackInvokedDispatcher, onBackInvokedCallback);
            this.backInvokedCallbackRegistered = false;
        }
    }

    /* renamed from: q */
    public final void m4813q() {
        boolean z14 = this.hasEnabledCallbacks;
        ArrayDeque<AbstractC1524s> arrayDeque = this.onBackPressedCallbacks;
        boolean z15 = false;
        if (arrayDeque == null || !arrayDeque.isEmpty()) {
            Iterator<AbstractC1524s> it = arrayDeque.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (it.next().getIsEnabled()) {
                    z15 = true;
                    break;
                }
            }
        }
        this.hasEnabledCallbacks = z15;
        if (z15 != z14) {
            InterfaceC42819b<Boolean> interfaceC42819b = this.onHasEnabledCallbacksChanged;
            if (interfaceC42819b != null) {
                interfaceC42819b.accept(Boolean.valueOf(z15));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                m4812p(z15);
            }
        }
    }

    public C1525t(Runnable runnable, InterfaceC42819b<Boolean> interfaceC42819b) {
        this.fallbackOnBackPressed = runnable;
        this.onHasEnabledCallbacksChanged = interfaceC42819b;
        this.onBackPressedCallbacks = new ArrayDeque<>();
        int i14 = Build.VERSION.SDK_INT;
        if (i14 >= 33) {
            this.onBackInvokedCallback = i14 >= 34 ? g.f7312a.m4821a(new a(), new b(), new c(), new d()) : f.f7311a.m4818b(new e());
        }
    }

    public /* synthetic */ C1525t(Runnable runnable, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : runnable);
    }

    @JvmOverloads
    public C1525t(Runnable runnable) {
        this(runnable, null);
    }
}
