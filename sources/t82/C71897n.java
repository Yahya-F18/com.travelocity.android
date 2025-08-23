package t82;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import com.appsflyer.attribution.RequestError;
import com.expedia.account.presenter.Presenter;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74589u;
import u82.C75074a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import yz2.EnumC86408b;
import yz2.SystemEvent;

/* compiled from: SocialViewModel.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0012J\r\u0010\u0016\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006."}, m122960d2 = {"Lt82/n;", "Landroidx/lifecycle/d1;", "Lt82/e;", "googleAuthProvider", "Lt82/c;", "facebookAuthProvider", "Lt82/g;", "odpsAuthProvider", "Lu82/a;", "naverAuthProvider", "Ltz2/u;", "telemetry", "<init>", "(Lt82/e;Lt82/c;Lt82/g;Lu82/a;Ltz2/u;)V", "Landroid/content/Context;", "context", "", "w3", "(Landroid/content/Context;)V", "x3", "u3", "t3", "v3", "()V", "Lt82/o;", "webViewResult", "y3", "(Lt82/o;)V", "d", "Lt82/e;", "q3", "()Lt82/e;", "e", "Lt82/c;", "p3", "()Lt82/c;", PhoneLaunchActivity.TAG, "Lt82/g;", "s3", "()Lt82/g;", "g", "Lu82/a;", "r3", "()Lu82/a;", "h", "Ltz2/u;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t82.n */
/* loaded from: classes19.dex */
public final class C71897n extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C71888e googleAuthProvider;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C71886c facebookAuthProvider;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C71890g odpsAuthProvider;

    /* renamed from: g, reason: from kotlin metadata */
    public final C75074a naverAuthProvider;

    /* renamed from: h, reason: from kotlin metadata */
    public final InterfaceC74589u telemetry;

    /* compiled from: SocialViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.social.socialauths.SocialViewModel$handleFacebookSignIn$1", m123675f = "SocialViewModel.kt", m123676l = {54}, m123677m = "invokeSuspend")
    /* renamed from: t82.n$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f288276d;

        /* renamed from: e */
        public final /* synthetic */ Context f288277e;

        /* renamed from: f */
        public final /* synthetic */ C71897n f288278f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, C71897n c71897n, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f288277e = context;
            this.f288278f = c71897n;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f288277e, this.f288278f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f288276d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                if (this.f288277e instanceof AppCompatActivity) {
                    C71886c facebookAuthProvider = this.f288278f.getFacebookAuthProvider();
                    AppCompatActivity appCompatActivity = (AppCompatActivity) this.f288277e;
                    this.f288276d = 1;
                    if (facebookAuthProvider.m224366m(appCompatActivity, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    InterfaceC74589u interfaceC74589u = this.f288278f.telemetry;
                    if (interfaceC74589u != null) {
                        InterfaceC74589u.a.m234666c(interfaceC74589u, new SystemEvent("facebook_event", EnumC86408b.f356602g), C41077t.m123590j(), null, null, 12, null);
                    }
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
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SocialViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.social.socialauths.SocialViewModel$handleGoogleSignIn$1", m123675f = "SocialViewModel.kt", m123676l = {47}, m123677m = "invokeSuspend")
    /* renamed from: t82.n$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f288279d;

        /* renamed from: f */
        public final /* synthetic */ Context f288281f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f288281f = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C71897n.this.new b(this.f288281f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f288279d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C71888e googleAuthProvider = C71897n.this.getGoogleAuthProvider();
                Context context = this.f288281f;
                this.f288279d = 1;
                if (googleAuthProvider.m224380d(context, this) == objM68194g) {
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
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SocialViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.social.socialauths.SocialViewModel$initSDKS$1", m123675f = "SocialViewModel.kt", m123676l = {24}, m123677m = "invokeSuspend")
    /* renamed from: t82.n$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f288282d;

        /* renamed from: f */
        public final /* synthetic */ Context f288284f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f288284f = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C71897n.this.new c(this.f288284f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f288282d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C71888e googleAuthProvider = C71897n.this.getGoogleAuthProvider();
                Context context = this.f288284f;
                this.f288282d = 1;
                if (googleAuthProvider.m224378b(context, this) == objM68194g) {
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
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SocialViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.social.socialauths.SocialViewModel$initSDKS$2", m123675f = "SocialViewModel.kt", m123676l = {27}, m123677m = "invokeSuspend")
    /* renamed from: t82.n$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f288285d;

        /* renamed from: f */
        public final /* synthetic */ Context f288287f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f288287f = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C71897n.this.new d(this.f288287f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f288285d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C71886c facebookAuthProvider = C71897n.this.getFacebookAuthProvider();
                Context context = this.f288287f;
                this.f288285d = 1;
                if (facebookAuthProvider.m224362i(context, this) == objM68194g) {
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
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SocialViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.social.socialauths.SocialViewModel$initSDKS$3", m123675f = "SocialViewModel.kt", m123676l = {30}, m123677m = "invokeSuspend")
    /* renamed from: t82.n$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f288288d;

        /* renamed from: f */
        public final /* synthetic */ Context f288290f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f288290f = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C71897n.this.new e(this.f288290f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f288288d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C71890g odpsAuthProvider = C71897n.this.getOdpsAuthProvider();
                Context context = this.f288290f;
                this.f288288d = 1;
                if (odpsAuthProvider.m224388b(context, this) == objM68194g) {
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
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SocialViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.social.socialauths.SocialViewModel$initSDKS$4$1", m123675f = "SocialViewModel.kt", m123676l = {Presenter.FLAG_SKIP_ANIMATION_TIME}, m123677m = "invokeSuspend")
    /* renamed from: t82.n$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f288291d;

        /* renamed from: e */
        public final /* synthetic */ C75074a f288292e;

        /* renamed from: f */
        public final /* synthetic */ Context f288293f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C75074a c75074a, Context context, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f288292e = c75074a;
            this.f288293f = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f288292e, this.f288293f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f288291d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C75074a c75074a = this.f288292e;
                Context context = this.f288293f;
                this.f288291d = 1;
                if (c75074a.m235327c(context, this) == objM68194g) {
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
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SocialViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.social.socialauths.SocialViewModel$initiateODPSSignIn$1", m123675f = "SocialViewModel.kt", m123676l = {RequestError.NO_DEV_KEY}, m123677m = "invokeSuspend")
    /* renamed from: t82.n$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f288294d;

        /* renamed from: f */
        public final /* synthetic */ Context f288296f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Context context, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f288296f = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C71897n.this.new g(this.f288296f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f288294d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C71890g odpsAuthProvider = C71897n.this.getOdpsAuthProvider();
                Context context = this.f288296f;
                this.f288294d = 1;
                if (odpsAuthProvider.m224390d(context, this) == objM68194g) {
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
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C71897n(@NotNull C71888e googleAuthProvider, @NotNull C71886c facebookAuthProvider, @NotNull C71890g odpsAuthProvider, C75074a c75074a, InterfaceC74589u interfaceC74589u) {
        Intrinsics.checkNotNullParameter(googleAuthProvider, "googleAuthProvider");
        Intrinsics.checkNotNullParameter(facebookAuthProvider, "facebookAuthProvider");
        Intrinsics.checkNotNullParameter(odpsAuthProvider, "odpsAuthProvider");
        this.googleAuthProvider = googleAuthProvider;
        this.facebookAuthProvider = facebookAuthProvider;
        this.odpsAuthProvider = odpsAuthProvider;
        this.naverAuthProvider = c75074a;
        this.telemetry = interfaceC74589u;
    }

    @NotNull
    /* renamed from: p3, reason: from getter */
    public final C71886c getFacebookAuthProvider() {
        return this.facebookAuthProvider;
    }

    @NotNull
    /* renamed from: q3, reason: from getter */
    public final C71888e getGoogleAuthProvider() {
        return this.googleAuthProvider;
    }

    /* renamed from: r3, reason: from getter */
    public final C75074a getNaverAuthProvider() {
        return this.naverAuthProvider;
    }

    @NotNull
    /* renamed from: s3, reason: from getter */
    public final C71890g getOdpsAuthProvider() {
        return this.odpsAuthProvider;
    }

    /* renamed from: t3 */
    public final void m224413t3(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(context, this, null), 3, null);
    }

    /* renamed from: u3 */
    public final void m224414u3(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(context, null), 3, null);
    }

    /* renamed from: v3 */
    public final void m224415v3() {
        C75074a c75074a = this.naverAuthProvider;
        if (c75074a != null) {
            c75074a.m235331g();
        }
    }

    /* renamed from: w3 */
    public final void m224416w3(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new c(context, null), 3, null);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new d(context, null), 3, null);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new e(context, null), 3, null);
        C75074a c75074a = this.naverAuthProvider;
        if (c75074a != null) {
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new f(c75074a, context, null), 3, null);
        }
    }

    /* renamed from: x3 */
    public final void m224417x3(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new g(context, null), 3, null);
    }

    /* renamed from: y3 */
    public final void m224418y3(@NotNull WebViewResult webViewResult) {
        C75074a c75074a;
        Intrinsics.checkNotNullParameter(webViewResult, "webViewResult");
        if (!Intrinsics.m123810e(webViewResult.getSource(), "naver_identifier") || (c75074a = this.naverAuthProvider) == null) {
            return;
        }
        c75074a.m235329e(webViewResult);
    }
}
