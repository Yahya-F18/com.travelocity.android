package as3;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import io.branch.referral.C35122c;
import io.branch.referral.C35134i;
import iw3.C35705g;
import iw3.InterfaceC35699a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import xv3.C84060e1;
import xv3.C84078i;
import xv3.InterfaceC84103o0;

/* compiled from: DeviceSignals.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0004\"\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m122960d2 = {"Landroid/content/Context;", "context", "", "b", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Liw3/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Liw3/a;", "()Liw3/a;", "mutex", "Branch-SDK_release"}, m122961k = 2, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: as3.b */
/* loaded from: classes11.dex */
public final class C5381b {

    /* renamed from: a */
    @NotNull
    public static final InterfaceC35699a f29069a = C35705g.m106817b(false, 1, null);

    /* compiled from: DeviceSignals.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)Ljava/lang/String;"}, m122961k = 3, m122962mv = {1, 6, 0})
    @DebugMetadata(m123674c = "io.branch.coroutines.DeviceSignalsKt$getUserAgentAsync$2", m123675f = "DeviceSignals.kt", m123676l = {90}, m123677m = "invokeSuspend")
    /* renamed from: as3.b$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super String>, Object> {

        /* renamed from: d */
        public Object f29070d;

        /* renamed from: e */
        public Object f29071e;

        /* renamed from: f */
        public int f29072f;

        /* renamed from: g */
        public final /* synthetic */ Context f29073g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f29073g = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new a(this.f29073g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            InterfaceC35699a interfaceC35699a;
            Context context;
            String defaultUserAgent;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f29072f;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC35699a interfaceC35699aM25060a = C5381b.m25060a();
                Context context2 = this.f29073g;
                this.f29070d = interfaceC35699aM25060a;
                this.f29071e = context2;
                this.f29072f = 1;
                if (interfaceC35699aM25060a.mo106785d(null, this) == objM68194g) {
                    return objM68194g;
                }
                interfaceC35699a = interfaceC35699aM25060a;
                context = context2;
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                context = (Context) this.f29071e;
                interfaceC35699a = (InterfaceC35699a) this.f29070d;
                ResultKt.m122984b(obj);
            }
            try {
                if (TextUtils.isEmpty(C35122c.f133691w)) {
                    try {
                        C35134i.m105076l("Begin getUserAgentAsync " + Thread.currentThread());
                        defaultUserAgent = WebSettings.getDefaultUserAgent(context);
                    } catch (Exception e14) {
                        e = e14;
                        defaultUserAgent = null;
                    }
                    try {
                        C35134i.m105076l("End getUserAgentAsync " + Thread.currentThread() + ' ' + defaultUserAgent);
                    } catch (Exception e15) {
                        e = e15;
                        C35134i.m105068b("Failed to retrieve userAgent string. " + e.getMessage());
                        return defaultUserAgent;
                    }
                } else {
                    C35134i.m105076l("UserAgent cached " + C35122c.f133691w);
                    defaultUserAgent = C35122c.f133691w;
                }
                return defaultUserAgent;
            } finally {
                interfaceC35699a.mo106786e(null);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super String> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DeviceSignals.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)Ljava/lang/String;"}, m122961k = 3, m122962mv = {1, 6, 0})
    @DebugMetadata(m123674c = "io.branch.coroutines.DeviceSignalsKt$getUserAgentSync$2", m123675f = "DeviceSignals.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: as3.b$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super String>, Object> {

        /* renamed from: d */
        public int f29074d;

        /* renamed from: e */
        public final /* synthetic */ Context f29075e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f29075e = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new b(this.f29075e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f29074d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (!TextUtils.isEmpty(C35122c.f133691w)) {
                C35134i.m105076l("UserAgent cached " + C35122c.f133691w);
                return C35122c.f133691w;
            }
            String userAgentString = null;
            try {
                C35134i.m105076l("Begin getUserAgentSync " + Thread.currentThread());
                WebView webView = new WebView(this.f29075e);
                userAgentString = webView.getSettings().getUserAgentString();
                webView.destroy();
                C35134i.m105076l("End getUserAgentSync " + Thread.currentThread() + ' ' + userAgentString);
                return userAgentString;
            } catch (Exception e14) {
                C35134i.m105068b("Failed to retrieve userAgent string. " + e14.getMessage());
                return userAgentString;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super String> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC35699a m25060a() {
        return f29069a;
    }

    /* renamed from: b */
    public static final Object m25061b(@NotNull Context context, @NotNull Continuation<? super String> continuation) {
        return C84078i.m264606g(C84060e1.m264494a(), new a(context, null), continuation);
    }

    /* renamed from: c */
    public static final Object m25062c(@NotNull Context context, @NotNull Continuation<? super String> continuation) {
        return C84078i.m264606g(C84060e1.m264496c(), new b(context, null), continuation);
    }
}
