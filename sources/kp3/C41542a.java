package kp3;

import android.util.Log;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import iw3.C35705g;
import iw3.InterfaceC35699a;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kp3.InterfaceC41543b;
import org.jetbrains.annotations.NotNull;

/* compiled from: FirebaseSessionsDependencies.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\rH\u0080@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014RT\u0010\u0018\u001aB\u0012\f\u0012\n \u0016*\u0004\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u0016*\u0004\u0018\u00010\u00120\u0012 \u0016* \u0012\f\u0012\n \u0016*\u0004\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u0016*\u0004\u0018\u00010\u00120\u0012\u0018\u00010\r0\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0017\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0019"}, m122960d2 = {"Lkp3/a;", "", "<init>", "()V", "Lkp3/b$a;", "subscriberName", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkp3/b$a;)V", "Lkp3/b;", "subscriber", "e", "(Lkp3/b;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "(Lkp3/b$a;)Lkp3/b;", "Lkp3/a$a;", "b", "(Lkp3/b$a;)Lkp3/a$a;", "", "kotlin.jvm.PlatformType", "Ljava/util/Map;", "dependencies", "com.google.firebase-firebase-sessions"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kp3.a */
/* loaded from: classes10.dex */
public final class C41542a {

    /* renamed from: a */
    @NotNull
    public static final C41542a f165091a = new C41542a();

    /* renamed from: b, reason: from kotlin metadata */
    public static final Map<InterfaceC41543b.a, Dependency> dependencies = Collections.synchronizedMap(new LinkedHashMap());

    /* compiled from: FirebaseSessionsDependencies.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0082\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lkp3/a$a;", "", "Liw3/a;", "mutex", "Lkp3/b;", "subscriber", "<init>", "(Liw3/a;Lkp3/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Liw3/a;", "()Liw3/a;", "b", "Lkp3/b;", "()Lkp3/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkp3/b;)V", "com.google.firebase-firebase-sessions"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: kp3.a$a, reason: from toString */
    public static final /* data */ class Dependency {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC35699a mutex;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public InterfaceC41543b subscriber;

        public Dependency(@NotNull InterfaceC35699a mutex, InterfaceC41543b interfaceC41543b) {
            Intrinsics.checkNotNullParameter(mutex, "mutex");
            this.mutex = mutex;
            this.subscriber = interfaceC41543b;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InterfaceC35699a getMutex() {
            return this.mutex;
        }

        /* renamed from: b, reason: from getter */
        public final InterfaceC41543b getSubscriber() {
            return this.subscriber;
        }

        /* renamed from: c */
        public final void m130910c(InterfaceC41543b interfaceC41543b) {
            this.subscriber = interfaceC41543b;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Dependency)) {
                return false;
            }
            Dependency dependency = (Dependency) other;
            return Intrinsics.m123810e(this.mutex, dependency.mutex) && Intrinsics.m123810e(this.subscriber, dependency.subscriber);
        }

        public int hashCode() {
            int iHashCode = this.mutex.hashCode() * 31;
            InterfaceC41543b interfaceC41543b = this.subscriber;
            return iHashCode + (interfaceC41543b == null ? 0 : interfaceC41543b.hashCode());
        }

        @NotNull
        public String toString() {
            return "Dependency(mutex=" + this.mutex + ", subscriber=" + this.subscriber + ')';
        }

        public /* synthetic */ Dependency(InterfaceC35699a interfaceC35699a, InterfaceC41543b interfaceC41543b, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(interfaceC35699a, (i14 & 2) != 0 ? null : interfaceC41543b);
        }
    }

    /* compiled from: FirebaseSessionsDependencies.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.google.firebase.sessions.api.FirebaseSessionsDependencies", m123675f = "FirebaseSessionsDependencies.kt", m123676l = {124}, m123677m = "getRegisteredSubscribers$com_google_firebase_firebase_sessions")
    /* renamed from: kp3.a$b */
    public static final class b extends ContinuationImpl {

        /* renamed from: d */
        public Object f165095d;

        /* renamed from: e */
        public Object f165096e;

        /* renamed from: f */
        public Object f165097f;

        /* renamed from: g */
        public Object f165098g;

        /* renamed from: h */
        public Object f165099h;

        /* renamed from: i */
        public Object f165100i;

        /* renamed from: j */
        public /* synthetic */ Object f165101j;

        /* renamed from: l */
        public int f165103l;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f165101j = obj;
            this.f165103l |= Integer.MIN_VALUE;
            return C41542a.this.m130906c(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    /* renamed from: a */
    public static final void m130903a(@NotNull InterfaceC41543b.a subscriberName) {
        Intrinsics.checkNotNullParameter(subscriberName, "subscriberName");
        if (subscriberName == InterfaceC41543b.a.PERFORMANCE) {
            throw new IllegalArgumentException("Incompatible versions of Firebase Perf and Firebase Sessions.\nA safe combination would be:\n  firebase-sessions:1.1.0\n  firebase-crashlytics:18.5.0\n  firebase-perf:20.5.0\nFor more information contact Firebase Support.");
        }
        Map<InterfaceC41543b.a, Dependency> dependencies2 = dependencies;
        if (dependencies2.containsKey(subscriberName)) {
            Log.d("SessionsDependencies", "Dependency " + subscriberName + " already added.");
            return;
        }
        Intrinsics.checkNotNullExpressionValue(dependencies2, "dependencies");
        dependencies2.put(subscriberName, new Dependency(C35705g.m106816a(true), null, 2, 0 == true ? 1 : 0));
        Log.d("SessionsDependencies", "Dependency to " + subscriberName + " added.");
    }

    @JvmStatic
    /* renamed from: e */
    public static final void m130904e(@NotNull InterfaceC41543b subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        InterfaceC41543b.a aVarMo130912b = subscriber.mo130912b();
        Dependency dependencyM130905b = f165091a.m130905b(aVarMo130912b);
        if (dependencyM130905b.getSubscriber() != null) {
            Log.d("SessionsDependencies", "Subscriber " + aVarMo130912b + " already registered.");
            return;
        }
        dependencyM130905b.m130910c(subscriber);
        Log.d("SessionsDependencies", "Subscriber " + aVarMo130912b + " registered.");
        InterfaceC35699a.a.m106789c(dependencyM130905b.getMutex(), null, 1, null);
    }

    /* renamed from: b */
    public final Dependency m130905b(InterfaceC41543b.a subscriberName) {
        Map<InterfaceC41543b.a, Dependency> dependencies2 = dependencies;
        Intrinsics.checkNotNullExpressionValue(dependencies2, "dependencies");
        Dependency dependency = dependencies2.get(subscriberName);
        if (dependency != null) {
            Intrinsics.checkNotNullExpressionValue(dependency, "dependencies.getOrElse(s…load time.\"\n      )\n    }");
            return dependency;
        }
        throw new IllegalStateException("Cannot get dependency " + subscriberName + ". Dependencies should be added at class load time.");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00a1 -> B:27:0x00a2). Please report as a decompilation issue!!! */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m130906c(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.Map<kp3.InterfaceC41543b.a, ? extends kp3.InterfaceC41543b>> r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof kp3.C41542a.b
            if (r0 == 0) goto L13
            r0 = r10
            kp3.a$b r0 = (kp3.C41542a.b) r0
            int r1 = r0.f165103l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f165103l = r1
            goto L18
        L13:
            kp3.a$b r0 = new kp3.a$b
            r0.<init>(r10)
        L18:
            java.lang.Object r9 = r0.f165101j
            java.lang.Object r10 = du3.C23268a.m68194g()
            int r1 = r0.f165103l
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L48
            if (r1 != r2) goto L40
            java.lang.Object r1 = r0.f165100i
            java.lang.Object r4 = r0.f165099h
            java.util.Map r4 = (java.util.Map) r4
            java.lang.Object r5 = r0.f165098g
            iw3.a r5 = (iw3.InterfaceC35699a) r5
            java.lang.Object r6 = r0.f165097f
            kp3.b$a r6 = (kp3.InterfaceC41543b.a) r6
            java.lang.Object r7 = r0.f165096e
            java.util.Iterator r7 = (java.util.Iterator) r7
            java.lang.Object r8 = r0.f165095d
            java.util.Map r8 = (java.util.Map) r8
            kotlin.ResultKt.m122984b(r9)
            goto La2
        L40:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L48:
            kotlin.ResultKt.m122984b(r9)
            java.util.Map<kp3.b$a, kp3.a$a> r9 = kp3.C41542a.dependencies
            java.lang.String r1 = "dependencies"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r1)
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            int r4 = r9.size()
            int r4 = kotlin.collections.C41076s.m123583e(r4)
            r1.<init>(r4)
            java.util.Set r9 = r9.entrySet()
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.Iterator r9 = r9.iterator()
            r7 = r9
            r4 = r1
        L6b:
            boolean r9 = r7.hasNext()
            if (r9 == 0) goto Lb5
            java.lang.Object r9 = r7.next()
            java.util.Map$Entry r9 = (java.util.Map.Entry) r9
            java.lang.Object r1 = r9.getKey()
            java.lang.Object r5 = r9.getKey()
            r6 = r5
            kp3.b$a r6 = (kp3.InterfaceC41543b.a) r6
            java.lang.Object r9 = r9.getValue()
            kp3.a$a r9 = (kp3.C41542a.Dependency) r9
            iw3.a r5 = r9.getMutex()
            r0.f165095d = r4
            r0.f165096e = r7
            r0.f165097f = r6
            r0.f165098g = r5
            r0.f165099h = r4
            r0.f165100i = r1
            r0.f165103l = r2
            java.lang.Object r9 = r5.mo106785d(r3, r0)
            if (r9 != r10) goto La1
            return r10
        La1:
            r8 = r4
        La2:
            kp3.a r9 = kp3.C41542a.f165091a     // Catch: java.lang.Throwable -> Lb0
            kp3.b r9 = r9.m130907d(r6)     // Catch: java.lang.Throwable -> Lb0
            r5.mo106786e(r3)
            r4.put(r1, r9)
            r4 = r8
            goto L6b
        Lb0:
            r9 = move-exception
            r5.mo106786e(r3)
            throw r9
        Lb5:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kp3.C41542a.m130906c(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    /* renamed from: d */
    public final InterfaceC41543b m130907d(@NotNull InterfaceC41543b.a subscriberName) {
        Intrinsics.checkNotNullParameter(subscriberName, "subscriberName");
        InterfaceC41543b subscriber = m130905b(subscriberName).getSubscriber();
        if (subscriber != null) {
            return subscriber;
        }
        throw new IllegalStateException("Subscriber " + subscriberName + " has not been registered.");
    }
}
