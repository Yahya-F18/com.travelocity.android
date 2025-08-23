package t72;

import androidx.appcompat.app.AppCompatActivity;
import com.appsflyer.attribution.RequestError;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.identity.atos.ATOError;
import du3.C23268a;
import iw3.C35705g;
import iw3.InterfaceC35699a;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.IdentityAccountTakeOverInput;
import org.jetbrains.annotations.NotNull;
import p251fw.IdentityCSRFAtoAction;
import p251fw.IdentityCaptchaArkoseMobileAppWidgetAction;
import p251fw.IdentityCaptchaSafetyNetAndroidWidgetAction;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: AtoProcessor.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ|\u0010\u0018\u001a\u00020\u00112\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\n2'\u0010\u0012\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\r0\n¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\f2'\u0010\u0015\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00130\n¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00110\f2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019JD\u0010!\u001a\u00020 2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\n2\u001c\u0010\u001d\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f2\u0006\u0010\u001f\u001a\u00020\u001eH\u0082@¢\u0006\u0004\b!\u0010\"J4\u0010%\u001a\u00020\u00112\u0006\u0010#\u001a\u00020 2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0$2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130$H\u0082@¢\u0006\u0004\b%\u0010&J&\u0010'\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u001e2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130$H\u0082@¢\u0006\u0004\b'\u0010(R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, m122960d2 = {"Lt72/l;", "", "Lt72/p;", "trustWidgetProvider", "Lt72/o;", "recaptchaService", "Lt72/k;", "arkoseService", "<init>", "(Lt72/p;Lt72/o;Lt72/k;)V", "", "atoActions", "Lkotlin/Function1;", "Lmd0/yh1;", "Lkotlin/ParameterName;", "name", "atos", "", "onSuccess", "Lcom/eg/shareduicomponents/identity/atos/ATOError;", "errors", "onFailure", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "h", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/appcompat/app/AppCompatActivity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "inputKeys", "Lkotlin/coroutines/Continuation;", "getValue", "Lmd0/zh1;", "type", "Lt72/b;", "g", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lmd0/zh1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "atoData", "", "i", "(Lt72/b;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j", "(Lmd0/zh1;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lt72/p;", "b", "Lt72/o;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lt72/k;", "Liw3/a;", "d", "Liw3/a;", "mutex", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: t72.l */
/* loaded from: classes19.dex */
public final class C71867l {

    /* renamed from: a, reason: from kotlin metadata */
    public final C71871p trustWidgetProvider;

    /* renamed from: b, reason: from kotlin metadata */
    public final C71870o recaptchaService;

    /* renamed from: c, reason: from kotlin metadata */
    public final C71866k arkoseService;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC35699a mutex = C35705g.m106817b(false, 1, null);

    /* compiled from: AtoProcessor.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.atos.AtoProcessor", m123675f = "AtoProcessor.kt", m123676l = {98}, m123677m = "getATOData")
    /* renamed from: t72.l$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f288089d;

        /* renamed from: e */
        public Object f288090e;

        /* renamed from: f */
        public Object f288091f;

        /* renamed from: g */
        public /* synthetic */ Object f288092g;

        /* renamed from: i */
        public int f288094i;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f288092g = obj;
            this.f288094i |= Integer.MIN_VALUE;
            return C71867l.this.m224280g(null, null, null, this);
        }
    }

    /* compiled from: AtoProcessor.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.atos.AtoProcessor$processATOs$2", m123675f = "AtoProcessor.kt", m123676l = {RequestError.NO_DEV_KEY, RequestError.NO_DEV_KEY, PendingPointsDialogFragment.CRUISE_DAYS, 49, 48, 60, 64, Constants.MERCH_WEB_VIEW_REQUEST_CODE, 74, 78, 77}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: t72.l$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f288095d;

        /* renamed from: e */
        public Object f288096e;

        /* renamed from: f */
        public Object f288097f;

        /* renamed from: g */
        public Object f288098g;

        /* renamed from: h */
        public Object f288099h;

        /* renamed from: i */
        public Object f288100i;

        /* renamed from: j */
        public int f288101j;

        /* renamed from: k */
        public /* synthetic */ Object f288102k;

        /* renamed from: l */
        public final /* synthetic */ List<Object> f288103l;

        /* renamed from: m */
        public final /* synthetic */ Function1<List<? extends ATOError>, Unit> f288104m;

        /* renamed from: n */
        public final /* synthetic */ Function1<List<IdentityAccountTakeOverInput>, Unit> f288105n;

        /* renamed from: o */
        public final /* synthetic */ C71867l f288106o;

        /* renamed from: p */
        public final /* synthetic */ AppCompatActivity f288107p;

        /* compiled from: AtoProcessor.kt */
        @Metadata(m122959d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\n"}, m122960d2 = {"<anonymous>", ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.atos.AtoProcessor$processATOs$2$1$1", m123675f = "AtoProcessor.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: t72.l$b$a */
        public static final class a extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

            /* renamed from: d */
            public int f288108d;

            /* renamed from: e */
            public final /* synthetic */ Object f288109e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Object obj, Continuation<? super a> continuation) {
                super(1, continuation);
                this.f288109e = obj;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new a(this.f288109e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f288108d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                return ((IdentityCSRFAtoAction) this.f288109e).getToken();
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super String> continuation) {
                return ((a) create(continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: AtoProcessor.kt */
        @Metadata(m122959d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\n"}, m122960d2 = {"<anonymous>", ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.atos.AtoProcessor$processATOs$2$1$2", m123675f = "AtoProcessor.kt", m123676l = {51}, m123677m = "invokeSuspend")
        /* renamed from: t72.l$b$b, reason: collision with other inner class name */
        public static final class C90151b extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

            /* renamed from: d */
            public int f288110d;

            /* renamed from: e */
            public final /* synthetic */ C71867l f288111e;

            /* renamed from: f */
            public final /* synthetic */ AppCompatActivity f288112f;

            /* renamed from: g */
            public final /* synthetic */ Object f288113g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90151b(C71867l c71867l, AppCompatActivity appCompatActivity, Object obj, Continuation<? super C90151b> continuation) {
                super(1, continuation);
                this.f288111e = c71867l;
                this.f288112f = appCompatActivity;
                this.f288113g = obj;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new C90151b(this.f288111e, this.f288112f, this.f288113g, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f288110d;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    return obj;
                }
                ResultKt.m122984b(obj);
                C71866k c71866k = this.f288111e.arkoseService;
                AppCompatActivity appCompatActivity = this.f288112f;
                String publicKey = ((IdentityCaptchaArkoseMobileAppWidgetAction) this.f288113g).getPublicKey();
                this.f288110d = 1;
                Object objM224273d = c71866k.m224273d(appCompatActivity, publicKey, this);
                return objM224273d == objM68194g ? objM68194g : objM224273d;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super String> continuation) {
                return ((C90151b) create(continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: AtoProcessor.kt */
        @Metadata(m122959d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\n"}, m122960d2 = {"<anonymous>", ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.atos.AtoProcessor$processATOs$2$1$4", m123675f = "AtoProcessor.kt", m123676l = {66}, m123677m = "invokeSuspend")
        /* renamed from: t72.l$b$c */
        public static final class c extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

            /* renamed from: d */
            public int f288114d;

            /* renamed from: e */
            public final /* synthetic */ C71867l f288115e;

            /* renamed from: f */
            public final /* synthetic */ Object f288116f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C71867l c71867l, Object obj, Continuation<? super c> continuation) {
                super(1, continuation);
                this.f288115e = c71867l;
                this.f288116f = obj;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new c(this.f288115e, this.f288116f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f288114d;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    return obj;
                }
                ResultKt.m122984b(obj);
                C71870o c71870o = this.f288115e.recaptchaService;
                String siteKey = ((IdentityCaptchaSafetyNetAndroidWidgetAction) this.f288116f).getSiteKey();
                this.f288114d = 1;
                Object objM224289b = c71870o.m224289b(siteKey, this);
                return objM224289b == objM68194g ? objM68194g : objM224289b;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super String> continuation) {
                return ((c) create(continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: AtoProcessor.kt */
        @Metadata(m122959d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\n"}, m122960d2 = {"<anonymous>", ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.atos.AtoProcessor$processATOs$2$1$6", m123675f = "AtoProcessor.kt", m123676l = {80}, m123677m = "invokeSuspend")
        /* renamed from: t72.l$b$d */
        public static final class d extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

            /* renamed from: d */
            public int f288117d;

            /* renamed from: e */
            public final /* synthetic */ C71867l f288118e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(C71867l c71867l, Continuation<? super d> continuation) {
                super(1, continuation);
                this.f288118e = c71867l;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new d(this.f288118e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f288117d;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    return obj;
                }
                ResultKt.m122984b(obj);
                C71871p c71871p = this.f288118e.trustWidgetProvider;
                this.f288117d = 1;
                Object objM224294d = c71871p.m224294d(this);
                return objM224294d == objM68194g ? objM68194g : objM224294d;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super String> continuation) {
                return ((d) create(continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(List<? extends Object> list, Function1<? super List<? extends ATOError>, Unit> function1, Function1<? super List<IdentityAccountTakeOverInput>, Unit> function12, C71867l c71867l, AppCompatActivity appCompatActivity, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f288103l = list;
            this.f288104m = function1;
            this.f288105n = function12;
            this.f288106o = c71867l;
            this.f288107p = appCompatActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f288103l, this.f288104m, this.f288105n, this.f288106o, this.f288107p, continuation);
            bVar.f288102k = obj;
            return bVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0127, code lost:
        
            if (r1.m224282i((t72.ATOData) r12, r7, r6, r11) != r0) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x012b, code lost:
        
            r1 = r3;
            r3 = r4;
            r4 = r5;
            r5 = r6;
            r6 = r7;
            r7 = r8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x0186, code lost:
        
            if (r1.m224282i((t72.ATOData) r12, r7, r6, r11) != r0) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x019f, code lost:
        
            if (r5.m224283j(r4, r12, r11) == r0) goto L69;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x01a3, code lost:
        
            r4 = r5;
            r5 = r12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x01c5, code lost:
        
            if (r5.m224283j(r4, r12, r11) == r0) goto L69;
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x020f, code lost:
        
            if (r1.m224282i((t72.ATOData) r12, r7, r6, r11) != r0) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:61:0x0233, code lost:
        
            if (r5.m224283j(r4, r12, r11) == r0) goto L69;
         */
        /* JADX WARN: Code restructure failed: missing block: B:68:0x027b, code lost:
        
            if (r1.m224282i((t72.ATOData) r12, r7, r6, r11) != r0) goto L23;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:14:0x00da  */
        /* JADX WARN: Removed duplicated region for block: B:72:0x0284  */
        /* JADX WARN: Removed duplicated region for block: B:73:0x028a  */
        /* JADX WARN: Type inference failed for: r5v4, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r6v10, types: [java.lang.Object, java.util.List] */
        /* JADX WARN: Type inference failed for: r6v11, types: [java.lang.Object, java.util.List] */
        /* JADX WARN: Type inference failed for: r6v12, types: [java.lang.Object, java.util.List] */
        /* JADX WARN: Type inference failed for: r6v14 */
        /* JADX WARN: Type inference failed for: r6v15 */
        /* JADX WARN: Type inference failed for: r6v16 */
        /* JADX WARN: Type inference failed for: r6v17 */
        /* JADX WARN: Type inference failed for: r6v19 */
        /* JADX WARN: Type inference failed for: r6v21, types: [java.lang.Object, java.util.List] */
        /* JADX WARN: Type inference failed for: r6v23, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r6v3, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r6v7, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r6v9, types: [java.util.List] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0127 -> B:23:0x012b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0186 -> B:23:0x012b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x01a3 -> B:24:0x0131). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x020f -> B:23:0x012b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x025c -> B:67:0x0263). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instructions count: 686
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: t72.C71867l.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AtoProcessor.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.atos.AtoProcessor", m123675f = "AtoProcessor.kt", m123676l = {148}, m123677m = "saveATOData")
    /* renamed from: t72.l$c */
    public static final class c extends ContinuationImpl {

        /* renamed from: d */
        public Object f288119d;

        /* renamed from: e */
        public Object f288120e;

        /* renamed from: f */
        public Object f288121f;

        /* renamed from: g */
        public Object f288122g;

        /* renamed from: h */
        public Object f288123h;

        /* renamed from: i */
        public /* synthetic */ Object f288124i;

        /* renamed from: k */
        public int f288126k;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f288124i = obj;
            this.f288126k |= Integer.MIN_VALUE;
            return C71867l.this.m224282i(null, null, null, this);
        }
    }

    /* compiled from: AtoProcessor.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.atos.AtoProcessor", m123675f = "AtoProcessor.kt", m123676l = {148}, m123677m = "saveATOError")
    /* renamed from: t72.l$d */
    public static final class d extends ContinuationImpl {

        /* renamed from: d */
        public Object f288127d;

        /* renamed from: e */
        public Object f288128e;

        /* renamed from: f */
        public Object f288129f;

        /* renamed from: g */
        public /* synthetic */ Object f288130g;

        /* renamed from: i */
        public int f288132i;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f288130g = obj;
            this.f288132i |= Integer.MIN_VALUE;
            return C71867l.this.m224283j(null, null, this);
        }
    }

    public C71867l(C71871p c71871p, C71870o c71870o, C71866k c71866k) {
        this.trustWidgetProvider = c71871p;
        this.recaptchaService = c71870o;
        this.arkoseService = c71866k;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m224280g(java.util.List<java.lang.String> r12, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super java.lang.String>, ? extends java.lang.Object> r13, md0.zh1 r14, kotlin.coroutines.Continuation<? super t72.ATOData> r15) {
        /*
            r11 = this;
            boolean r0 = r15 instanceof t72.C71867l.a
            if (r0 == 0) goto L13
            r0 = r15
            t72.l$a r0 = (t72.C71867l.a) r0
            int r1 = r0.f288094i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f288094i = r1
            goto L18
        L13:
            t72.l$a r0 = new t72.l$a
            r0.<init>(r15)
        L18:
            java.lang.Object r11 = r0.f288092g
            java.lang.Object r15 = du3.C23268a.m68194g()
            int r1 = r0.f288094i
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L49
            if (r1 != r3) goto L41
            java.lang.Object r12 = r0.f288091f
            java.util.List r12 = (java.util.List) r12
            java.lang.Object r13 = r0.f288090e
            r14 = r13
            md0.zh1 r14 = (md0.zh1) r14
            java.lang.Object r13 = r0.f288089d
            md0.zh1 r13 = (md0.zh1) r13
            kotlin.ResultKt.m122984b(r11)     // Catch: java.lang.Exception -> L38 java.util.concurrent.CancellationException -> L3a com.p063eg.shareduicomponents.identity.atos.CaptchaError -> L3e
            goto L5c
        L38:
            r14 = r13
            goto L6b
        L3a:
            r0 = move-exception
            r11 = r0
            r14 = r13
            goto L89
        L3e:
            r0 = move-exception
            r11 = r0
            goto La0
        L41:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L49:
            kotlin.ResultKt.m122984b(r11)
            r0.f288089d = r14     // Catch: com.p063eg.shareduicomponents.identity.atos.CaptchaError -> L3e java.util.concurrent.CancellationException -> L68 java.lang.Exception -> L6b
            r0.f288090e = r14     // Catch: com.p063eg.shareduicomponents.identity.atos.CaptchaError -> L3e java.util.concurrent.CancellationException -> L68 java.lang.Exception -> L6b
            r0.f288091f = r12     // Catch: com.p063eg.shareduicomponents.identity.atos.CaptchaError -> L3e java.util.concurrent.CancellationException -> L68 java.lang.Exception -> L6b
            r0.f288094i = r3     // Catch: com.p063eg.shareduicomponents.identity.atos.CaptchaError -> L3e java.util.concurrent.CancellationException -> L68 java.lang.Exception -> L6b
            java.lang.Object r11 = r13.invoke(r0)     // Catch: com.p063eg.shareduicomponents.identity.atos.CaptchaError -> L3e java.util.concurrent.CancellationException -> L68 java.lang.Exception -> L6b
            if (r11 != r15) goto L5b
            return r15
        L5b:
            r13 = r14
        L5c:
            java.lang.String r11 = (java.lang.String) r11     // Catch: java.lang.Exception -> L38 java.util.concurrent.CancellationException -> L3a com.p063eg.shareduicomponents.identity.atos.CaptchaError -> L3e
            md0.yh1 r11 = t72.C71868m.m224284a(r14, r12, r11)     // Catch: java.lang.Exception -> L38 java.util.concurrent.CancellationException -> L3a com.p063eg.shareduicomponents.identity.atos.CaptchaError -> L3e
            t72.b r12 = new t72.b     // Catch: java.lang.Exception -> L38 java.util.concurrent.CancellationException -> L3a com.p063eg.shareduicomponents.identity.atos.CaptchaError -> L3e
            r12.<init>(r11, r4, r2, r4)     // Catch: java.lang.Exception -> L38 java.util.concurrent.CancellationException -> L3a com.p063eg.shareduicomponents.identity.atos.CaptchaError -> L3e
            return r12
        L68:
            r0 = move-exception
            r11 = r0
            goto L89
        L6b:
            t72.b r11 = new t72.b
            com.eg.shareduicomponents.identity.atos.ATOError r12 = new com.eg.shareduicomponents.identity.atos.ATOError
            java.lang.Object[] r13 = new java.lang.Object[]{r14}
            java.lang.Object[] r13 = java.util.Arrays.copyOf(r13, r3)
            java.lang.String r14 = "Failed to create ato for %s"
            java.lang.String r13 = java.lang.String.format(r14, r13)
            java.lang.String r14 = "format(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, r14)
            r12.<init>(r13, r4, r2, r4)
            r11.<init>(r4, r12, r3, r4)
            goto La6
        L89:
            t72.b r12 = new t72.b
            com.eg.shareduicomponents.identity.atos.CancellationError r5 = new com.eg.shareduicomponents.identity.atos.CancellationError
            java.lang.String r6 = r14.getRawValue()
            java.lang.String r7 = r11.getMessage()
            r9 = 4
            r10 = 0
            r8 = 0
            r5.<init>(r6, r7, r8, r9, r10)
            r12.<init>(r4, r5, r3, r4)
        L9e:
            r11 = r12
            goto La6
        La0:
            t72.b r12 = new t72.b
            r12.<init>(r4, r11, r3, r4)
            goto L9e
        La6:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: t72.C71867l.m224280g(java.util.List, kotlin.jvm.functions.Function1, md0.zh1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: h */
    public final Object m224281h(@NotNull List<? extends Object> list, @NotNull Function1<? super List<IdentityAccountTakeOverInput>, Unit> function1, @NotNull Function1<? super List<? extends ATOError>, Unit> function12, AppCompatActivity appCompatActivity, @NotNull Continuation<? super Unit> continuation) {
        Object objM264718e = C84107p0.m264718e(new b(list, function12, function1, this, appCompatActivity, null), continuation);
        return objM264718e == C23268a.m68194g() ? objM264718e : Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m224282i(t72.ATOData r6, java.util.List<md0.IdentityAccountTakeOverInput> r7, java.util.List<com.p063eg.shareduicomponents.identity.atos.ATOError> r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof t72.C71867l.c
            if (r0 == 0) goto L13
            r0 = r9
            t72.l$c r0 = (t72.C71867l.c) r0
            int r1 = r0.f288126k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f288126k = r1
            goto L18
        L13:
            t72.l$c r0 = new t72.l$c
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f288124i
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f288126k
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L48
            if (r2 != r3) goto L40
            java.lang.Object r5 = r0.f288123h
            iw3.a r5 = (iw3.InterfaceC35699a) r5
            java.lang.Object r6 = r0.f288122g
            r8 = r6
            java.util.List r8 = (java.util.List) r8
            java.lang.Object r6 = r0.f288121f
            r7 = r6
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r6 = r0.f288120e
            t72.b r6 = (t72.ATOData) r6
            java.lang.Object r0 = r0.f288119d
            t72.l r0 = (t72.C71867l) r0
            kotlin.ResultKt.m122984b(r9)
            goto L61
        L40:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L48:
            kotlin.ResultKt.m122984b(r9)
            iw3.a r9 = r5.mutex
            r0.f288119d = r5
            r0.f288120e = r6
            r0.f288121f = r7
            r0.f288122g = r8
            r0.f288123h = r9
            r0.f288126k = r3
            java.lang.Object r5 = r9.mo106785d(r4, r0)
            if (r5 != r1) goto L60
            return r1
        L60:
            r5 = r9
        L61:
            md0.yh1 r9 = r6.getAtoInput()     // Catch: java.lang.Throwable -> L6f
            if (r9 == 0) goto L71
            boolean r6 = r7.add(r9)     // Catch: java.lang.Throwable -> L6f
        L6b:
            kotlin.coroutines.jvm.internal.Boxing.m123669a(r6)     // Catch: java.lang.Throwable -> L6f
            goto L7c
        L6f:
            r6 = move-exception
            goto L82
        L71:
            com.eg.shareduicomponents.identity.atos.ATOError r6 = r6.getError()     // Catch: java.lang.Throwable -> L6f
            if (r6 == 0) goto L7c
            boolean r6 = r8.add(r6)     // Catch: java.lang.Throwable -> L6f
            goto L6b
        L7c:
            r5.mo106786e(r4)
            kotlin.Unit r5 = kotlin.Unit.f159932a
            return r5
        L82:
            r5.mo106786e(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: t72.C71867l.m224282i(t72.b, java.util.List, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m224283j(md0.zh1 r6, java.util.List<com.p063eg.shareduicomponents.identity.atos.ATOError> r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof t72.C71867l.d
            if (r0 == 0) goto L13
            r0 = r8
            t72.l$d r0 = (t72.C71867l.d) r0
            int r1 = r0.f288132i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f288132i = r1
            goto L18
        L13:
            t72.l$d r0 = new t72.l$d
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f288130g
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f288132i
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            java.lang.Object r5 = r0.f288129f
            iw3.a r5 = (iw3.InterfaceC35699a) r5
            java.lang.Object r6 = r0.f288128e
            r7 = r6
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r6 = r0.f288127d
            md0.zh1 r6 = (md0.zh1) r6
            kotlin.ResultKt.m122984b(r8)
            goto L53
        L37:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3f:
            kotlin.ResultKt.m122984b(r8)
            iw3.a r5 = r5.mutex
            r0.f288127d = r6
            r0.f288128e = r7
            r0.f288129f = r5
            r0.f288132i = r3
            java.lang.Object r8 = r5.mo106785d(r4, r0)
            if (r8 != r1) goto L53
            return r1
        L53:
            com.eg.shareduicomponents.identity.atos.ATOError r8 = new com.eg.shareduicomponents.identity.atos.ATOError     // Catch: java.lang.Throwable -> L75
            java.lang.String r0 = "Failed to create ato for %s"
            java.lang.Object[] r6 = new java.lang.Object[]{r6}     // Catch: java.lang.Throwable -> L75
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r6, r3)     // Catch: java.lang.Throwable -> L75
            java.lang.String r6 = java.lang.String.format(r0, r6)     // Catch: java.lang.Throwable -> L75
            java.lang.String r0 = "format(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)     // Catch: java.lang.Throwable -> L75
            r0 = 2
            r8.<init>(r6, r4, r0, r4)     // Catch: java.lang.Throwable -> L75
            r7.add(r8)     // Catch: java.lang.Throwable -> L75
            r5.mo106786e(r4)
            kotlin.Unit r5 = kotlin.Unit.f159932a
            return r5
        L75:
            r6 = move-exception
            r5.mo106786e(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: t72.C71867l.m224283j(md0.zh1, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
