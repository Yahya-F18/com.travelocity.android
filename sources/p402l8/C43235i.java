package p402l8;

import android.app.Activity;
import android.content.Context;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p397l3.InterfaceC42819b;
import p402l8.C43235i;
import p428m8.InterfaceC46403a;
import p594s3.ExecutorC67140i;
import xv3.C84060e1;
import zv3.C88759r;
import zv3.InterfaceC88761t;

/* compiled from: WindowInfoTrackerImpl.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ll8/i;", "Ll8/f;", "Ll8/m;", "windowMetricsCalculator", "Lm8/a;", "windowBackend", "<init>", "(Ll8/m;Lm8/a;)V", "Landroid/content/Context;", "context", "Law3/i;", "Ll8/k;", "b", "(Landroid/content/Context;)Law3/i;", "Landroid/app/Activity;", "activity", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/app/Activity;)Law3/i;", "Ll8/m;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lm8/a;", "window_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: l8.i */
/* loaded from: classes12.dex */
public final class C43235i implements InterfaceC43232f {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC43239m windowMetricsCalculator;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC46403a windowBackend;

    /* compiled from: WindowInfoTrackerImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lzv3/t;", "Ll8/k;", "", "<anonymous>", "(Lzv3/t;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1", m123675f = "WindowInfoTrackerImpl.kt", m123676l = {50}, m123677m = "invokeSuspend")
    /* renamed from: l8.i$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC88761t<? super C43237k>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f172850d;

        /* renamed from: e */
        public /* synthetic */ Object f172851e;

        /* renamed from: g */
        public final /* synthetic */ Context f172853g;

        /* compiled from: WindowInfoTrackerImpl.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: l8.i$a$a, reason: collision with other inner class name */
        public static final class C89931a extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ C43235i f172854d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC42819b<C43237k> f172855e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89931a(C43235i c43235i, InterfaceC42819b<C43237k> interfaceC42819b) {
                super(0);
                this.f172854d = c43235i;
                this.f172855e = interfaceC42819b;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f172854d.windowBackend.mo23295b(this.f172855e);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f172853g = context;
        }

        /* renamed from: n */
        public static final void m136447n(InterfaceC88761t interfaceC88761t, C43237k c43237k) {
            interfaceC88761t.mo136338j(c43237k);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            a aVar = C43235i.this.new a(this.f172853g, continuation);
            aVar.f172851e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f172850d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                final InterfaceC88761t interfaceC88761t = (InterfaceC88761t) this.f172851e;
                InterfaceC42819b<C43237k> interfaceC42819b = new InterfaceC42819b() { // from class: l8.h
                    @Override // p397l3.InterfaceC42819b
                    public final void accept(Object obj2) {
                        C43235i.a.m136447n(interfaceC88761t, (C43237k) obj2);
                    }
                };
                C43235i.this.windowBackend.mo23294a(this.f172853g, new ExecutorC67140i(), interfaceC42819b);
                C89931a c89931a = new C89931a(C43235i.this, interfaceC42819b);
                this.f172850d = 1;
                if (C88759r.m278961a(interfaceC88761t, c89931a, this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC88761t<? super C43237k> interfaceC88761t, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC88761t, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: WindowInfoTrackerImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lzv3/t;", "Ll8/k;", "", "<anonymous>", "(Lzv3/t;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$2", m123675f = "WindowInfoTrackerImpl.kt", m123676l = {Constants.MERCH_WEB_VIEW_REQUEST_CODE}, m123677m = "invokeSuspend")
    /* renamed from: l8.i$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC88761t<? super C43237k>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f172856d;

        /* renamed from: e */
        public /* synthetic */ Object f172857e;

        /* renamed from: g */
        public final /* synthetic */ Activity f172859g;

        /* compiled from: WindowInfoTrackerImpl.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: l8.i$b$a */
        public static final class a extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ C43235i f172860d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC42819b<C43237k> f172861e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C43235i c43235i, InterfaceC42819b<C43237k> interfaceC42819b) {
                super(0);
                this.f172860d = c43235i;
                this.f172861e = interfaceC42819b;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f172860d.windowBackend.mo23295b(this.f172861e);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Activity activity, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f172859g = activity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: n */
        public static final void m136449n(InterfaceC88761t interfaceC88761t, C43237k c43237k) {
            interfaceC88761t.mo136338j(c43237k);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            b bVar = C43235i.this.new b(this.f172859g, continuation);
            bVar.f172857e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f172856d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                final InterfaceC88761t interfaceC88761t = (InterfaceC88761t) this.f172857e;
                InterfaceC42819b<C43237k> interfaceC42819b = new InterfaceC42819b() { // from class: l8.j
                    @Override // p397l3.InterfaceC42819b
                    public final void accept(Object obj2) {
                        C43235i.b.m136449n(interfaceC88761t, (C43237k) obj2);
                    }
                };
                C43235i.this.windowBackend.mo23294a(this.f172859g, new ExecutorC67140i(), interfaceC42819b);
                a aVar = new a(C43235i.this, interfaceC42819b);
                this.f172856d = 1;
                if (C88759r.m278961a(interfaceC88761t, aVar, this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC88761t<? super C43237k> interfaceC88761t, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC88761t, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C43235i(@NotNull InterfaceC43239m windowMetricsCalculator, @NotNull InterfaceC46403a windowBackend) {
        Intrinsics.checkNotNullParameter(windowMetricsCalculator, "windowMetricsCalculator");
        Intrinsics.checkNotNullParameter(windowBackend, "windowBackend");
        this.windowMetricsCalculator = windowMetricsCalculator;
        this.windowBackend = windowBackend;
    }

    @Override // p402l8.InterfaceC43232f
    @NotNull
    /* renamed from: a */
    public InterfaceC5604i<C43237k> mo136438a(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return C5608k.m25663N(C5608k.m25684e(new b(activity, null)), C84060e1.m264496c());
    }

    @Override // p402l8.InterfaceC43232f
    @NotNull
    /* renamed from: b */
    public InterfaceC5604i<C43237k> mo136439b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C5608k.m25663N(C5608k.m25684e(new a(context, null)), C84060e1.m264496c());
    }
}
