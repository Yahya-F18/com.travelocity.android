package lp3;

import android.content.Context;
import android.util.Log;
import androidx.datastore.core.CorruptionException;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.p125lx.common.MapConstants;
import com.google.firebase.C19306c;
import com.google.firebase.C19326k;
import com.google.firebase.FirebaseApp;
import ho3.InterfaceC32558g;
import jp3.ApplicationInfo;
import jp3.C37761a0;
import jp3.C37790v;
import jp3.C37791w;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference2Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import org.jetbrains.annotations.NotNull;
import p199e4.InterfaceC23924e;
import p229f4.C26335b;
import p260g4.C28857a;
import p278h4.AbstractC31320d;
import p278h4.C31321e;

/* compiled from: SessionsSettings.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u0000 '2\u00020\u0001:\u0001\"B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B1\b\u0012\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0005\u0010\u0010B)\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0005\u0010\u0013J\u0013\u0010\u0015\u001a\u00020\u0014H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001cH\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010!R\u0011\u0010%\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0011\u0010\u0018\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\"\u0010&R\u001a\u0010\u001d\u001a\u00020\u001c8Fø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0006\u001a\u0004\b'\u0010(\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006)"}, m122960d2 = {"Llp3/f;", "", "Llp3/h;", "localOverrideSettings", "remoteSettings", "<init>", "(Llp3/h;Llp3/h;)V", "Landroid/content/Context;", "context", "Lkotlin/coroutines/CoroutineContext;", "blockingDispatcher", "backgroundDispatcher", "Lho3/g;", "firebaseInstallationsApi", "Ljp3/b;", "appInfo", "(Landroid/content/Context;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Lho3/g;Ljp3/b;)V", "Lcom/google/firebase/FirebaseApp;", "firebaseApp", "(Lcom/google/firebase/FirebaseApp;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Lho3/g;)V", "", "g", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "samplingRate", "", "e", "(D)Z", "Lkotlin/time/Duration;", "sessionRestartTimeout", PhoneLaunchActivity.TAG, "(J)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Llp3/h;", "b", "d", "()Z", "sessionsEnabled", "()D", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()J", "com.google.firebase-firebase-sessions"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: lp3.f */
/* loaded from: classes10.dex */
public final class C44546f {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    @NotNull
    public static final ReadOnlyProperty<Context, InterfaceC23924e<AbstractC31320d>> f178922d = C28857a.m85935b(C37791w.f145149a.m113164b(), new C26335b(a.f178925d), null, null, 12, null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC44548h localOverrideSettings;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC44548h remoteSettings;

    /* compiled from: SessionsSettings.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/datastore/core/CorruptionException;", "ex", "Lh4/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/datastore/core/CorruptionException;)Lh4/d;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: lp3.f$a */
    public static final class a extends Lambda implements Function1<CorruptionException, AbstractC31320d> {

        /* renamed from: d */
        public static final a f178925d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC31320d invoke(@NotNull CorruptionException ex4) {
            Intrinsics.checkNotNullParameter(ex4, "ex");
            Log.w("SessionsSettings", "CorruptionException in settings DataStore in " + C37790v.f145148a.m113162e() + '.', ex4);
            return C31321e.m93327a();
        }
    }

    /* compiled from: SessionsSettings.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R%\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t*\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Llp3/f$b;", "", "<init>", "()V", "Llp3/f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Llp3/f;", "instance", "Landroid/content/Context;", "Le4/e;", "Lh4/d;", "dataStore$delegate", "Lkotlin/properties/ReadOnlyProperty;", "b", "(Landroid/content/Context;)Le4/e;", "dataStore", "", "TAG", "Ljava/lang/String;", "com.google.firebase-firebase-sessions"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: lp3.f$b, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ KProperty<Object>[] f178926a = {Reflection.m123849m(new PropertyReference2Impl(Companion.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0))};

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public final InterfaceC23924e<AbstractC31320d> m140170b(Context context) {
            return (InterfaceC23924e) C44546f.f178922d.getValue(context, f178926a[0]);
        }

        @NotNull
        /* renamed from: c */
        public final C44546f m140171c() {
            Object objM53255j = C19326k.m53344a(C19306c.f63828a).m53255j(C44546f.class);
            Intrinsics.checkNotNullExpressionValue(objM53255j, "Firebase.app[SessionsSettings::class.java]");
            return (C44546f) objM53255j;
        }

        public Companion() {
        }
    }

    /* compiled from: SessionsSettings.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.google.firebase.sessions.settings.SessionsSettings", m123675f = "SessionsSettings.kt", m123676l = {138, 139}, m123677m = "updateSettings")
    /* renamed from: lp3.f$c */
    public static final class c extends ContinuationImpl {

        /* renamed from: d */
        public Object f178927d;

        /* renamed from: e */
        public /* synthetic */ Object f178928e;

        /* renamed from: g */
        public int f178930g;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f178928e = obj;
            this.f178930g |= Integer.MIN_VALUE;
            return C44546f.this.m140167g(this);
        }
    }

    public C44546f(@NotNull InterfaceC44548h localOverrideSettings, @NotNull InterfaceC44548h remoteSettings) {
        Intrinsics.checkNotNullParameter(localOverrideSettings, "localOverrideSettings");
        Intrinsics.checkNotNullParameter(remoteSettings, "remoteSettings");
        this.localOverrideSettings = localOverrideSettings;
        this.remoteSettings = remoteSettings;
    }

    /* renamed from: b */
    public final double m140162b() {
        Double dMo140145a = this.localOverrideSettings.mo140145a();
        if (dMo140145a != null) {
            double dDoubleValue = dMo140145a.doubleValue();
            if (m140165e(dDoubleValue)) {
                return dDoubleValue;
            }
        }
        Double dMo140145a2 = this.remoteSettings.mo140145a();
        if (dMo140145a2 == null) {
            return 1.0d;
        }
        double dDoubleValue2 = dMo140145a2.doubleValue();
        if (m140165e(dDoubleValue2)) {
            return dDoubleValue2;
        }
        return 1.0d;
    }

    /* renamed from: c */
    public final long m140163c() {
        Duration durationMo140148d = this.localOverrideSettings.mo140148d();
        if (durationMo140148d != null) {
            long rawValue = durationMo140148d.getRawValue();
            if (m140166f(rawValue)) {
                return rawValue;
            }
        }
        Duration durationMo140148d2 = this.remoteSettings.mo140148d();
        if (durationMo140148d2 != null) {
            long rawValue2 = durationMo140148d2.getRawValue();
            if (m140166f(rawValue2)) {
                return rawValue2;
            }
        }
        Duration.Companion companion = Duration.INSTANCE;
        return DurationKt.m130508s(30, DurationUnit.f164535i);
    }

    /* renamed from: d */
    public final boolean m140164d() {
        Boolean boolMo140147c = this.localOverrideSettings.mo140147c();
        if (boolMo140147c != null) {
            return boolMo140147c.booleanValue();
        }
        Boolean boolMo140147c2 = this.remoteSettings.mo140147c();
        if (boolMo140147c2 != null) {
            return boolMo140147c2.booleanValue();
        }
        return true;
    }

    /* renamed from: e */
    public final boolean m140165e(double samplingRate) {
        return MapConstants.DEFAULT_COORDINATE <= samplingRate && samplingRate <= 1.0d;
    }

    /* renamed from: f */
    public final boolean m140166f(long sessionRestartTimeout) {
        return Duration.m130457O(sessionRestartTimeout) && Duration.m130452J(sessionRestartTimeout);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0057, code lost:
    
        if (r5.mo140146b(r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m140167g(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof lp3.C44546f.c
            if (r0 == 0) goto L13
            r0 = r6
            lp3.f$c r0 = (lp3.C44546f.c) r0
            int r1 = r0.f178930g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f178930g = r1
            goto L18
        L13:
            lp3.f$c r0 = new lp3.f$c
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f178928e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f178930g
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.m122984b(r6)
            goto L5a
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            java.lang.Object r5 = r0.f178927d
            lp3.f r5 = (lp3.C44546f) r5
            kotlin.ResultKt.m122984b(r6)
            goto L4c
        L3c:
            kotlin.ResultKt.m122984b(r6)
            lp3.h r6 = r5.localOverrideSettings
            r0.f178927d = r5
            r0.f178930g = r4
            java.lang.Object r6 = r6.mo140146b(r0)
            if (r6 != r1) goto L4c
            goto L59
        L4c:
            lp3.h r5 = r5.remoteSettings
            r6 = 0
            r0.f178927d = r6
            r0.f178930g = r3
            java.lang.Object r5 = r5.mo140146b(r0)
            if (r5 != r1) goto L5a
        L59:
            return r1
        L5a:
            kotlin.Unit r5 = kotlin.Unit.f159932a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: lp3.C44546f.m140167g(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public C44546f(Context context, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, InterfaceC32558g interfaceC32558g, ApplicationInfo applicationInfo) {
        this(new C44542b(context), new C44543c(coroutineContext2, interfaceC32558g, applicationInfo, new C44544d(applicationInfo, coroutineContext, null, 4, null), INSTANCE.m140170b(context)));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C44546f(@NotNull FirebaseApp firebaseApp, @NotNull CoroutineContext blockingDispatcher, @NotNull CoroutineContext backgroundDispatcher, @NotNull InterfaceC32558g firebaseInstallationsApi) {
        Intrinsics.checkNotNullParameter(firebaseApp, "firebaseApp");
        Intrinsics.checkNotNullParameter(blockingDispatcher, "blockingDispatcher");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(firebaseInstallationsApi, "firebaseInstallationsApi");
        Context contextM53256k = firebaseApp.m53256k();
        Intrinsics.checkNotNullExpressionValue(contextM53256k, "firebaseApp.applicationContext");
        this(contextM53256k, blockingDispatcher, backgroundDispatcher, firebaseInstallationsApi, C37761a0.f145015a.m113088b(firebaseApp));
    }
}
