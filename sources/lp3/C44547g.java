package lp3;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p199e4.InterfaceC23924e;
import p278h4.AbstractC31320d;
import p278h4.C31317a;
import p278h4.C31322f;
import xv3.C84082j;
import xv3.InterfaceC84103o0;

/* compiled from: SettingsCache.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 12\u00020\u0001:\u0001.B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0017\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\fH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001a\u001a\u00020\u00132\b\u0010\u0019\u001a\u0004\u0018\u00010\u000fH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001d\u001a\u00020\u00132\b\u0010\u001c\u001a\u0004\u0018\u00010\u000fH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001bJ\u001d\u0010 \u001a\u00020\u00132\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0086@ø\u0001\u0000¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\u0003H\u0002¢\u0006\u0004\b#\u0010$J1\u0010)\u001a\u00020\u0013\"\u0004\b\u0000\u0010%2\f\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000&2\b\u0010(\u001a\u0004\u0018\u00018\u0000H\u0082@ø\u0001\u0000¢\u0006\u0004\b)\u0010*R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/\u0082\u0002\u0004\n\u0002\b\u0019¨\u00062"}, m122960d2 = {"Llp3/g;", "", "Le4/e;", "Lh4/d;", "dataStore", "<init>", "(Le4/e;)V", "", "d", "()Z", "g", "()Ljava/lang/Boolean;", "", PhoneLaunchActivity.TAG, "()Ljava/lang/Double;", "", "e", "()Ljava/lang/Integer;", "enabled", "", "n", "(Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rate", "i", "(Ljava/lang/Double;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "timeoutInSeconds", "m", "(Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cacheDurationInSeconds", "j", "", "cacheUpdatedTime", "k", "(Ljava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "preferences", "l", "(Lh4/d;)V", "T", "Lh4/d$a;", Element.JSON_PROPERTY_KEY, "value", "h", "(Lh4/d$a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Le4/e;", "Llp3/e;", "b", "Llp3/e;", "sessionConfigs", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "com.google.firebase-firebase-sessions"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: lp3.g */
/* loaded from: classes10.dex */
public final class C44547g {

    /* renamed from: d */
    @NotNull
    public static final AbstractC31320d.a<Boolean> f178932d = C31322f.m93329a("firebase_sessions_enabled");

    /* renamed from: e */
    @NotNull
    public static final AbstractC31320d.a<Double> f178933e = C31322f.m93330b("firebase_sessions_sampling_rate");

    /* renamed from: f */
    @NotNull
    public static final AbstractC31320d.a<Integer> f178934f = C31322f.m93332d("firebase_sessions_restart_timeout");

    /* renamed from: g */
    @NotNull
    public static final AbstractC31320d.a<Integer> f178935g = C31322f.m93332d("firebase_sessions_cache_duration");

    /* renamed from: h */
    @NotNull
    public static final AbstractC31320d.a<Long> f178936h = C31322f.m93333e("firebase_sessions_cache_updated_time");

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC23924e<AbstractC31320d> dataStore;

    /* renamed from: b, reason: from kotlin metadata */
    public SessionConfigs sessionConfigs;

    /* compiled from: SettingsCache.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "com.google.firebase.sessions.settings.SettingsCache$1", m123675f = "SettingsCache.kt", m123676l = {46}, m123677m = "invokeSuspend")
    /* renamed from: lp3.g$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f178939d;

        /* renamed from: e */
        public int f178940e;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C44547g.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C44547g c44547g;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f178940e;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C44547g c44547g2 = C44547g.this;
                InterfaceC5604i data = c44547g2.dataStore.getData();
                this.f178939d = c44547g2;
                this.f178940e = 1;
                Object objM25653D = C5608k.m25653D(data, this);
                if (objM25653D == objM68194g) {
                    return objM68194g;
                }
                obj = objM25653D;
                c44547g = c44547g2;
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c44547g = (C44547g) this.f178939d;
                ResultKt.m122984b(obj);
            }
            c44547g.m140183l(((AbstractC31320d) obj).m93323d());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SettingsCache.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.google.firebase.sessions.settings.SettingsCache", m123675f = "SettingsCache.kt", m123676l = {119}, m123677m = "updateConfigValue")
    /* renamed from: lp3.g$c */
    public static final class c<T> extends ContinuationImpl {

        /* renamed from: d */
        public /* synthetic */ Object f178942d;

        /* renamed from: f */
        public int f178944f;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f178942d = obj;
            this.f178944f |= Integer.MIN_VALUE;
            return C44547g.this.m140179h(null, null, this);
        }
    }

    /* compiled from: SettingsCache.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "Lh4/a;", "preferences", "", "<anonymous>", "(Lh4/a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "com.google.firebase.sessions.settings.SettingsCache$updateConfigValue$2", m123675f = "SettingsCache.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: lp3.g$d */
    public static final class d extends SuspendLambda implements Function2<C31317a, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f178945d;

        /* renamed from: e */
        public /* synthetic */ Object f178946e;

        /* renamed from: f */
        public final /* synthetic */ T f178947f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC31320d.a<T> f178948g;

        /* renamed from: h */
        public final /* synthetic */ C44547g f178949h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(T t14, AbstractC31320d.a<T> aVar, C44547g c44547g, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f178947f = t14;
            this.f178948g = aVar;
            this.f178949h = c44547g;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            d dVar = new d(this.f178947f, this.f178948g, this.f178949h, continuation);
            dVar.f178946e = obj;
            return dVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull C31317a c31317a, Continuation<? super Unit> continuation) {
            return ((d) create(c31317a, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f178945d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C31317a c31317a = (C31317a) this.f178946e;
            T t14 = this.f178947f;
            if (t14 != 0) {
                c31317a.m93317j(this.f178948g, t14);
            } else {
                c31317a.m93316i(this.f178948g);
            }
            this.f178949h.m140183l(c31317a);
            return Unit.f159932a;
        }
    }

    public C44547g(@NotNull InterfaceC23924e<AbstractC31320d> dataStore) throws InterruptedException {
        Intrinsics.checkNotNullParameter(dataStore, "dataStore");
        this.dataStore = dataStore;
        C84082j.m264621b(null, new a(null), 1, null);
    }

    /* renamed from: d */
    public final boolean m140175d() {
        SessionConfigs sessionConfigs = this.sessionConfigs;
        SessionConfigs sessionConfigs2 = null;
        if (sessionConfigs == null) {
            Intrinsics.m123828w("sessionConfigs");
            sessionConfigs = null;
        }
        Long cacheUpdatedTime = sessionConfigs.getCacheUpdatedTime();
        SessionConfigs sessionConfigs3 = this.sessionConfigs;
        if (sessionConfigs3 == null) {
            Intrinsics.m123828w("sessionConfigs");
        } else {
            sessionConfigs2 = sessionConfigs3;
        }
        Integer cacheDuration = sessionConfigs2.getCacheDuration();
        return cacheUpdatedTime == null || cacheDuration == null || (System.currentTimeMillis() - cacheUpdatedTime.longValue()) / ((long) 1000) >= ((long) cacheDuration.intValue());
    }

    /* renamed from: e */
    public final Integer m140176e() {
        SessionConfigs sessionConfigs = this.sessionConfigs;
        if (sessionConfigs == null) {
            Intrinsics.m123828w("sessionConfigs");
            sessionConfigs = null;
        }
        return sessionConfigs.getSessionRestartTimeout();
    }

    /* renamed from: f */
    public final Double m140177f() {
        SessionConfigs sessionConfigs = this.sessionConfigs;
        if (sessionConfigs == null) {
            Intrinsics.m123828w("sessionConfigs");
            sessionConfigs = null;
        }
        return sessionConfigs.getSessionSamplingRate();
    }

    /* renamed from: g */
    public final Boolean m140178g() {
        SessionConfigs sessionConfigs = this.sessionConfigs;
        if (sessionConfigs == null) {
            Intrinsics.m123828w("sessionConfigs");
            sessionConfigs = null;
        }
        return sessionConfigs.getSessionEnabled();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> java.lang.Object m140179h(p278h4.AbstractC31320d.a<T> r6, T r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof lp3.C44547g.c
            if (r0 == 0) goto L13
            r0 = r8
            lp3.g$c r0 = (lp3.C44547g.c) r0
            int r1 = r0.f178944f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f178944f = r1
            goto L18
        L13:
            lp3.g$c r0 = new lp3.g$c
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f178942d
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f178944f
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.m122984b(r8)     // Catch: java.io.IOException -> L45
            goto L5c
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.m122984b(r8)
            e4.e<h4.d> r8 = r5.dataStore     // Catch: java.io.IOException -> L45
            lp3.g$d r2 = new lp3.g$d     // Catch: java.io.IOException -> L45
            r4 = 0
            r2.<init>(r7, r6, r5, r4)     // Catch: java.io.IOException -> L45
            r0.f178944f = r3     // Catch: java.io.IOException -> L45
            java.lang.Object r5 = p278h4.C31323g.m93336a(r8, r2, r0)     // Catch: java.io.IOException -> L45
            if (r5 != r1) goto L5c
            return r1
        L45:
            r5 = move-exception
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "Failed to update cache config value: "
            r6.append(r7)
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            java.lang.String r6 = "SettingsCache"
            android.util.Log.w(r6, r5)
        L5c:
            kotlin.Unit r5 = kotlin.Unit.f159932a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: lp3.C44547g.m140179h(h4.d$a, java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: i */
    public final Object m140180i(Double d14, @NotNull Continuation<? super Unit> continuation) {
        Object objM140179h = m140179h(f178933e, d14, continuation);
        return objM140179h == C23268a.m68194g() ? objM140179h : Unit.f159932a;
    }

    /* renamed from: j */
    public final Object m140181j(Integer num, @NotNull Continuation<? super Unit> continuation) {
        Object objM140179h = m140179h(f178935g, num, continuation);
        return objM140179h == C23268a.m68194g() ? objM140179h : Unit.f159932a;
    }

    /* renamed from: k */
    public final Object m140182k(Long l14, @NotNull Continuation<? super Unit> continuation) {
        Object objM140179h = m140179h(f178936h, l14, continuation);
        return objM140179h == C23268a.m68194g() ? objM140179h : Unit.f159932a;
    }

    /* renamed from: l */
    public final void m140183l(AbstractC31320d preferences) {
        this.sessionConfigs = new SessionConfigs((Boolean) preferences.mo93311b(f178932d), (Double) preferences.mo93311b(f178933e), (Integer) preferences.mo93311b(f178934f), (Integer) preferences.mo93311b(f178935g), (Long) preferences.mo93311b(f178936h));
    }

    /* renamed from: m */
    public final Object m140184m(Integer num, @NotNull Continuation<? super Unit> continuation) {
        Object objM140179h = m140179h(f178934f, num, continuation);
        return objM140179h == C23268a.m68194g() ? objM140179h : Unit.f159932a;
    }

    /* renamed from: n */
    public final Object m140185n(Boolean bool, @NotNull Continuation<? super Unit> continuation) {
        Object objM140179h = m140179h(f178932d, bool, continuation);
        return objM140179h == C23268a.m68194g() ? objM140179h : Unit.f159932a;
    }
}
