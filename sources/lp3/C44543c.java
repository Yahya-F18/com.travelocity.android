package lp3;

import android.util.Log;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import du3.C23268a;
import ho3.InterfaceC32558g;
import io.ably.lib.util.AgentHeaderCreator;
import iw3.C35705g;
import iw3.InterfaceC35699a;
import jp3.ApplicationInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import p199e4.InterfaceC23924e;
import p278h4.AbstractC31320d;

/* compiled from: RemoteSettings.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0001\u0016B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u00020\u000fH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0014\u0010%\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010$R\u0016\u0010(\u001a\u0004\u0018\u00010&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010'R\u001f\u0010+\u001a\u0004\u0018\u00010)8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0006\u001a\u0004\b\u001b\u0010*R\u0016\u0010.\u001a\u0004\u0018\u00010,8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010-\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006/"}, m122960d2 = {"Llp3/c;", "Llp3/h;", "Lkotlin/coroutines/CoroutineContext;", "backgroundDispatcher", "Lho3/g;", "firebaseInstallationsApi", "Ljp3/b;", "appInfo", "Llp3/a;", "configsFetcher", "Le4/e;", "Lh4/d;", "dataStore", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lho3/g;Ljp3/b;Llp3/a;Le4/e;)V", "", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "s", "g", "(Ljava/lang/String;)Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/coroutines/CoroutineContext;", "Lho3/g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljp3/b;", "d", "Llp3/a;", "Llp3/g;", "e", "Lkotlin/Lazy;", PhoneLaunchActivity.TAG, "()Llp3/g;", "settingsCache", "Liw3/a;", "Liw3/a;", "fetchInProgress", "", "()Ljava/lang/Boolean;", "sessionEnabled", "Lkotlin/time/Duration;", "()Lkotlin/time/Duration;", "sessionRestartTimeout", "", "()Ljava/lang/Double;", "samplingRate", "com.google.firebase-firebase-sessions"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lp3.c */
/* loaded from: classes10.dex */
public final class C44543c implements InterfaceC44548h {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CoroutineContext backgroundDispatcher;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC32558g firebaseInstallationsApi;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final ApplicationInfo appInfo;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC44541a configsFetcher;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Lazy settingsCache;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC35699a fetchInProgress;

    /* compiled from: RemoteSettings.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Llp3/g;", "g", "()Llp3/g;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: lp3.c$b */
    public static final class b extends Lambda implements Function0<C44547g> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC23924e<AbstractC31320d> f178894d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC23924e<AbstractC31320d> interfaceC23924e) {
            super(0);
            this.f178894d = interfaceC23924e;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C44547g invoke() {
            return new C44547g(this.f178894d);
        }
    }

    /* compiled from: RemoteSettings.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.google.firebase.sessions.settings.RemoteSettings", m123675f = "RemoteSettings.kt", m123676l = {170, 76, 94}, m123677m = "updateSettings")
    /* renamed from: lp3.c$c */
    public static final class c extends ContinuationImpl {

        /* renamed from: d */
        public Object f178895d;

        /* renamed from: e */
        public Object f178896e;

        /* renamed from: f */
        public /* synthetic */ Object f178897f;

        /* renamed from: h */
        public int f178899h;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f178897f = obj;
            this.f178899h |= Integer.MIN_VALUE;
            return C44543c.this.mo140146b(this);
        }
    }

    /* compiled from: RemoteSettings.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, m122960d2 = {"<anonymous>", "", "it", "Lorg/json/JSONObject;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.google.firebase.sessions.settings.RemoteSettings$updateSettings$2$1", m123675f = "RemoteSettings.kt", m123676l = {TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION, 128, 131, 133, 134, ModuleDescriptor.MODULE_VERSION}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: lp3.c$d */
    public static final class d extends SuspendLambda implements Function2<JSONObject, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f178900d;

        /* renamed from: e */
        public Object f178901e;

        /* renamed from: f */
        public int f178902f;

        /* renamed from: g */
        public /* synthetic */ Object f178903g;

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            d dVar = C44543c.this.new d(continuation);
            dVar.f178903g = obj;
            return dVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:56:0x0154, code lost:
        
            if (r13.m140181j(r0, r12) == r4) goto L66;
         */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x0195, code lost:
        
            if (r13.m140182k(r0, r12) == r4) goto L66;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:37:0x00d7  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x00f4  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x00fc  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x011d  */
        /* JADX WARN: Removed duplicated region for block: B:55:0x013d  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x015a  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x015d  */
        /* JADX WARN: Type inference failed for: r13v12, types: [T, java.lang.Integer] */
        /* JADX WARN: Type inference failed for: r1v5, types: [T, java.lang.Integer] */
        /* JADX WARN: Type inference failed for: r2v4, types: [T, java.lang.Double] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r13) throws org.json.JSONException {
            /*
                Method dump skipped, instructions count: 430
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: lp3.C44543c.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull JSONObject jSONObject, Continuation<? super Unit> continuation) {
            return ((d) create(jSONObject, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: RemoteSettings.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, m122960d2 = {"<anonymous>", "", "msg", ""}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.google.firebase.sessions.settings.RemoteSettings$updateSettings$2$2", m123675f = "RemoteSettings.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: lp3.c$e */
    public static final class e extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f178905d;

        /* renamed from: e */
        public /* synthetic */ Object f178906e;

        public e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            e eVar = new e(continuation);
            eVar.f178906e = obj;
            return eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f178905d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            Log.e("SessionConfigFetcher", "Error failing to fetch the remote configs: " + ((String) this.f178906e));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull String str, Continuation<? super Unit> continuation) {
            return ((e) create(str, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C44543c(@NotNull CoroutineContext backgroundDispatcher, @NotNull InterfaceC32558g firebaseInstallationsApi, @NotNull ApplicationInfo appInfo, @NotNull InterfaceC44541a configsFetcher, @NotNull InterfaceC23924e<AbstractC31320d> dataStore) {
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(firebaseInstallationsApi, "firebaseInstallationsApi");
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        Intrinsics.checkNotNullParameter(configsFetcher, "configsFetcher");
        Intrinsics.checkNotNullParameter(dataStore, "dataStore");
        this.backgroundDispatcher = backgroundDispatcher;
        this.firebaseInstallationsApi = firebaseInstallationsApi;
        this.appInfo = appInfo;
        this.configsFetcher = configsFetcher;
        this.settingsCache = LazyKt__LazyJVMKt.m122956b(new b(dataStore));
        this.fetchInProgress = C35705g.m106817b(false, 1, null);
    }

    @Override // lp3.InterfaceC44548h
    /* renamed from: a */
    public Double mo140145a() {
        return m140150f().m140177f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0149, code lost:
    
        if (r4.mo140144a(r13, r5, r2, r0) == r1) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c4 A[Catch: all -> 0x0037, TRY_LEAVE, TryCatch #0 {all -> 0x0037, blocks: (B:14:0x0032, B:52:0x014c, B:21:0x004a, B:44:0x00b6, B:46:0x00c4, B:49:0x00cf), top: B:57:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00cf A[Catch: all -> 0x0037, TRY_ENTER, TryCatch #0 {all -> 0x0037, blocks: (B:14:0x0032, B:52:0x014c, B:21:0x004a, B:44:0x00b6, B:46:0x00c4, B:49:0x00cf), top: B:57:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, lp3.c] */
    /* JADX WARN: Type inference failed for: r12v1, types: [iw3.a] */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.Object, lp3.c] */
    /* JADX WARN: Type inference failed for: r12v5 */
    @Override // lp3.InterfaceC44548h
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo140146b(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lp3.C44543c.mo140146b(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // lp3.InterfaceC44548h
    /* renamed from: c */
    public Boolean mo140147c() {
        return m140150f().m140178g();
    }

    @Override // lp3.InterfaceC44548h
    /* renamed from: d */
    public Duration mo140148d() {
        Integer numM140176e = m140150f().m140176e();
        if (numM140176e == null) {
            return null;
        }
        Duration.Companion companion = Duration.INSTANCE;
        return Duration.m130472m(DurationKt.m130508s(numM140176e.intValue(), DurationUnit.f164534h));
    }

    /* renamed from: f */
    public final C44547g m140150f() {
        return (C44547g) this.settingsCache.getValue();
    }

    /* renamed from: g */
    public final String m140151g(String s14) {
        return new Regex(AgentHeaderCreator.AGENT_DIVIDER).replace(s14, "");
    }
}
