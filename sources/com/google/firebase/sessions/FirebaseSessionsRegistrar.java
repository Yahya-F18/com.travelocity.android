package com.google.firebase.sessions;

import android.content.Context;
import androidx.annotation.Keep;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.firebase.FirebaseApp;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;
import dp3.C22895h;
import gn3.InterfaceC30411a;
import gn3.InterfaceC30412b;
import go3.InterfaceC30523b;
import hn3.C32499a0;
import hn3.C32502c;
import hn3.C32516q;
import hn3.InterfaceC32503d;
import hn3.InterfaceC32506g;
import ho3.InterfaceC32558g;
import java.util.List;
import jp3.C37763b0;
import jp3.C37771f0;
import jp3.C37772g;
import jp3.C37777i0;
import jp3.C37779k;
import jp3.C37792x;
import jp3.InterfaceC37769e0;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lp3.C44546f;
import mk3.InterfaceC52417j;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;

/* compiled from: FirebaseSessionsRegistrar.kt */
@Keep
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0001\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\b\u001a0\u0012,\u0012*\u0012\u000e\b\u0001\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006 \u0007*\u0014\u0012\u000e\b\u0001\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, m122960d2 = {"Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;", "Lcom/google/firebase/components/ComponentRegistrar;", "<init>", "()V", "", "Lhn3/c;", "", "kotlin.jvm.PlatformType", "getComponents", "()Ljava/util/List;", "Companion", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "com.google.firebase-firebase-sessions"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes10.dex */
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {

    @NotNull
    private static final C19416a Companion = new C19416a(null);

    @NotNull
    private static final String LIBRARY_NAME = "fire-sessions";

    @NotNull
    private static final C32499a0<AbstractC84087k0> backgroundDispatcher;

    @NotNull
    private static final C32499a0<AbstractC84087k0> blockingDispatcher;

    @NotNull
    private static final C32499a0<FirebaseApp> firebaseApp;

    @NotNull
    private static final C32499a0<InterfaceC32558g> firebaseInstallationsApi;

    @NotNull
    private static final C32499a0<InterfaceC37769e0> sessionLifecycleServiceBinder;

    @NotNull
    private static final C32499a0<C44546f> sessionsSettings;

    @NotNull
    private static final C32499a0<InterfaceC52417j> transportFactory;

    /* compiled from: FirebaseSessionsRegistrar.kt */
    @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\"\u0010\n\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\"\u0010\f\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\"\u0010\u000e\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\r0\r0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\"\u0010\u0010\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\u000f0\u000f0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000bR\"\u0010\u0012\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\u00110\u00110\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u000bR\"\u0010\u0014\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\u00130\u00130\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u000bR\"\u0010\u0016\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\u00150\u00150\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u000b¨\u0006\u0017"}, m122960d2 = {"Lcom/google/firebase/sessions/FirebaseSessionsRegistrar$a;", "", "<init>", "()V", "", "LIBRARY_NAME", "Ljava/lang/String;", "Lhn3/a0;", "Lxv3/k0;", "kotlin.jvm.PlatformType", "backgroundDispatcher", "Lhn3/a0;", "blockingDispatcher", "Lcom/google/firebase/FirebaseApp;", "firebaseApp", "Lho3/g;", "firebaseInstallationsApi", "Ljp3/e0;", "sessionLifecycleServiceBinder", "Llp3/f;", "sessionsSettings", "Lmk3/j;", "transportFactory", "com.google.firebase-firebase-sessions"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: com.google.firebase.sessions.FirebaseSessionsRegistrar$a */
    public static final class C19416a {
        public /* synthetic */ C19416a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C19416a() {
        }
    }

    static {
        C32499a0<FirebaseApp> c32499a0M96196b = C32499a0.m96196b(FirebaseApp.class);
        Intrinsics.checkNotNullExpressionValue(c32499a0M96196b, "unqualified(FirebaseApp::class.java)");
        firebaseApp = c32499a0M96196b;
        C32499a0<InterfaceC32558g> c32499a0M96196b2 = C32499a0.m96196b(InterfaceC32558g.class);
        Intrinsics.checkNotNullExpressionValue(c32499a0M96196b2, "unqualified(FirebaseInstallationsApi::class.java)");
        firebaseInstallationsApi = c32499a0M96196b2;
        C32499a0<AbstractC84087k0> c32499a0M96195a = C32499a0.m96195a(InterfaceC30411a.class, AbstractC84087k0.class);
        Intrinsics.checkNotNullExpressionValue(c32499a0M96195a, "qualified(Background::cl…neDispatcher::class.java)");
        backgroundDispatcher = c32499a0M96195a;
        C32499a0<AbstractC84087k0> c32499a0M96195a2 = C32499a0.m96195a(InterfaceC30412b.class, AbstractC84087k0.class);
        Intrinsics.checkNotNullExpressionValue(c32499a0M96195a2, "qualified(Blocking::clas…neDispatcher::class.java)");
        blockingDispatcher = c32499a0M96195a2;
        C32499a0<InterfaceC52417j> c32499a0M96196b3 = C32499a0.m96196b(InterfaceC52417j.class);
        Intrinsics.checkNotNullExpressionValue(c32499a0M96196b3, "unqualified(TransportFactory::class.java)");
        transportFactory = c32499a0M96196b3;
        C32499a0<C44546f> c32499a0M96196b4 = C32499a0.m96196b(C44546f.class);
        Intrinsics.checkNotNullExpressionValue(c32499a0M96196b4, "unqualified(SessionsSettings::class.java)");
        sessionsSettings = c32499a0M96196b4;
        C32499a0<InterfaceC37769e0> c32499a0M96196b5 = C32499a0.m96196b(InterfaceC37769e0.class);
        Intrinsics.checkNotNullExpressionValue(c32499a0M96196b5, "unqualified(SessionLifec…erviceBinder::class.java)");
        sessionLifecycleServiceBinder = c32499a0M96196b5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C37779k getComponents$lambda$0(InterfaceC32503d interfaceC32503d) {
        Object objMo96203h = interfaceC32503d.mo96203h(firebaseApp);
        Intrinsics.checkNotNullExpressionValue(objMo96203h, "container[firebaseApp]");
        Object objMo96203h2 = interfaceC32503d.mo96203h(sessionsSettings);
        Intrinsics.checkNotNullExpressionValue(objMo96203h2, "container[sessionsSettings]");
        Object objMo96203h3 = interfaceC32503d.mo96203h(backgroundDispatcher);
        Intrinsics.checkNotNullExpressionValue(objMo96203h3, "container[backgroundDispatcher]");
        Object objMo96203h4 = interfaceC32503d.mo96203h(sessionLifecycleServiceBinder);
        Intrinsics.checkNotNullExpressionValue(objMo96203h4, "container[sessionLifecycleServiceBinder]");
        return new C37779k((FirebaseApp) objMo96203h, (C44546f) objMo96203h2, (CoroutineContext) objMo96203h3, (InterfaceC37769e0) objMo96203h4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C19422c getComponents$lambda$1(InterfaceC32503d interfaceC32503d) {
        return new C19422c(C37777i0.f145122a, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC19421b getComponents$lambda$2(InterfaceC32503d interfaceC32503d) {
        Object objMo96203h = interfaceC32503d.mo96203h(firebaseApp);
        Intrinsics.checkNotNullExpressionValue(objMo96203h, "container[firebaseApp]");
        Object objMo96203h2 = interfaceC32503d.mo96203h(firebaseInstallationsApi);
        Intrinsics.checkNotNullExpressionValue(objMo96203h2, "container[firebaseInstallationsApi]");
        Object objMo96203h3 = interfaceC32503d.mo96203h(sessionsSettings);
        Intrinsics.checkNotNullExpressionValue(objMo96203h3, "container[sessionsSettings]");
        InterfaceC30523b interfaceC30523bMo96202g = interfaceC32503d.mo96202g(transportFactory);
        Intrinsics.checkNotNullExpressionValue(interfaceC30523bMo96202g, "container.getProvider(transportFactory)");
        C37772g c37772g = new C37772g(interfaceC30523bMo96202g);
        Object objMo96203h4 = interfaceC32503d.mo96203h(backgroundDispatcher);
        Intrinsics.checkNotNullExpressionValue(objMo96203h4, "container[backgroundDispatcher]");
        return new C37763b0((FirebaseApp) objMo96203h, (InterfaceC32558g) objMo96203h2, (C44546f) objMo96203h3, c37772g, (CoroutineContext) objMo96203h4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C44546f getComponents$lambda$3(InterfaceC32503d interfaceC32503d) {
        Object objMo96203h = interfaceC32503d.mo96203h(firebaseApp);
        Intrinsics.checkNotNullExpressionValue(objMo96203h, "container[firebaseApp]");
        Object objMo96203h2 = interfaceC32503d.mo96203h(blockingDispatcher);
        Intrinsics.checkNotNullExpressionValue(objMo96203h2, "container[blockingDispatcher]");
        Object objMo96203h3 = interfaceC32503d.mo96203h(backgroundDispatcher);
        Intrinsics.checkNotNullExpressionValue(objMo96203h3, "container[backgroundDispatcher]");
        Object objMo96203h4 = interfaceC32503d.mo96203h(firebaseInstallationsApi);
        Intrinsics.checkNotNullExpressionValue(objMo96203h4, "container[firebaseInstallationsApi]");
        return new C44546f((FirebaseApp) objMo96203h, (CoroutineContext) objMo96203h2, (CoroutineContext) objMo96203h3, (InterfaceC32558g) objMo96203h4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC19420a getComponents$lambda$4(InterfaceC32503d interfaceC32503d) {
        Context contextM53256k = ((FirebaseApp) interfaceC32503d.mo96203h(firebaseApp)).m53256k();
        Intrinsics.checkNotNullExpressionValue(contextM53256k, "container[firebaseApp].applicationContext");
        Object objMo96203h = interfaceC32503d.mo96203h(backgroundDispatcher);
        Intrinsics.checkNotNullExpressionValue(objMo96203h, "container[backgroundDispatcher]");
        return new C37792x(contextM53256k, (CoroutineContext) objMo96203h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC37769e0 getComponents$lambda$5(InterfaceC32503d interfaceC32503d) {
        Object objMo96203h = interfaceC32503d.mo96203h(firebaseApp);
        Intrinsics.checkNotNullExpressionValue(objMo96203h, "container[firebaseApp]");
        return new C37771f0((FirebaseApp) objMo96203h);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @NotNull
    public List<C32502c<? extends Object>> getComponents() {
        C32502c.b bVarM96230h = C32502c.m96209e(C37779k.class).m96230h(LIBRARY_NAME);
        C32499a0<FirebaseApp> c32499a0 = firebaseApp;
        C32502c.b bVarM96224b = bVarM96230h.m96224b(C32516q.m96276k(c32499a0));
        C32499a0<C44546f> c32499a02 = sessionsSettings;
        C32502c.b bVarM96224b2 = bVarM96224b.m96224b(C32516q.m96276k(c32499a02));
        C32499a0<AbstractC84087k0> c32499a03 = backgroundDispatcher;
        C32502c c32502cM96226d = bVarM96224b2.m96224b(C32516q.m96276k(c32499a03)).m96224b(C32516q.m96276k(sessionLifecycleServiceBinder)).m96228f(new InterfaceC32506g() { // from class: jp3.m
            @Override // hn3.InterfaceC32506g
            /* renamed from: a */
            public final Object mo34350a(InterfaceC32503d interfaceC32503d) {
                return FirebaseSessionsRegistrar.getComponents$lambda$0(interfaceC32503d);
            }
        }).m96227e().m96226d();
        C32502c c32502cM96226d2 = C32502c.m96209e(C19422c.class).m96230h("session-generator").m96228f(new InterfaceC32506g() { // from class: jp3.n
            @Override // hn3.InterfaceC32506g
            /* renamed from: a */
            public final Object mo34350a(InterfaceC32503d interfaceC32503d) {
                return FirebaseSessionsRegistrar.getComponents$lambda$1(interfaceC32503d);
            }
        }).m96226d();
        C32502c.b bVarM96224b3 = C32502c.m96209e(InterfaceC19421b.class).m96230h("session-publisher").m96224b(C32516q.m96276k(c32499a0));
        C32499a0<InterfaceC32558g> c32499a04 = firebaseInstallationsApi;
        return C41063f.m123530q(c32502cM96226d, c32502cM96226d2, bVarM96224b3.m96224b(C32516q.m96276k(c32499a04)).m96224b(C32516q.m96276k(c32499a02)).m96224b(C32516q.m96278m(transportFactory)).m96224b(C32516q.m96276k(c32499a03)).m96228f(new InterfaceC32506g() { // from class: jp3.o
            @Override // hn3.InterfaceC32506g
            /* renamed from: a */
            public final Object mo34350a(InterfaceC32503d interfaceC32503d) {
                return FirebaseSessionsRegistrar.getComponents$lambda$2(interfaceC32503d);
            }
        }).m96226d(), C32502c.m96209e(C44546f.class).m96230h("sessions-settings").m96224b(C32516q.m96276k(c32499a0)).m96224b(C32516q.m96276k(blockingDispatcher)).m96224b(C32516q.m96276k(c32499a03)).m96224b(C32516q.m96276k(c32499a04)).m96228f(new InterfaceC32506g() { // from class: jp3.p
            @Override // hn3.InterfaceC32506g
            /* renamed from: a */
            public final Object mo34350a(InterfaceC32503d interfaceC32503d) {
                return FirebaseSessionsRegistrar.getComponents$lambda$3(interfaceC32503d);
            }
        }).m96226d(), C32502c.m96209e(InterfaceC19420a.class).m96230h("sessions-datastore").m96224b(C32516q.m96276k(c32499a0)).m96224b(C32516q.m96276k(c32499a03)).m96228f(new InterfaceC32506g() { // from class: jp3.q
            @Override // hn3.InterfaceC32506g
            /* renamed from: a */
            public final Object mo34350a(InterfaceC32503d interfaceC32503d) {
                return FirebaseSessionsRegistrar.getComponents$lambda$4(interfaceC32503d);
            }
        }).m96226d(), C32502c.m96209e(InterfaceC37769e0.class).m96230h("sessions-service-binder").m96224b(C32516q.m96276k(c32499a0)).m96228f(new InterfaceC32506g() { // from class: jp3.r
            @Override // hn3.InterfaceC32506g
            /* renamed from: a */
            public final Object mo34350a(InterfaceC32503d interfaceC32503d) {
                return FirebaseSessionsRegistrar.getComponents$lambda$5(interfaceC32503d);
            }
        }).m96226d(), C22895h.m67060b(LIBRARY_NAME, "2.0.8"));
    }
}
