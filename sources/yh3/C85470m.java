package yh3;

import ai3.C1025d;
import ai3.C1028g;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.C18593b0;
import com.facebook.C18749v;
import com.facebook.EnumC18603e0;
import com.facebook.FacebookRequestError;
import com.facebook.GraphRequest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import oi3.C57549a0;
import oi3.C57578p;
import oi3.C57583t;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import p036b5.C6015a;
import ti3.C72602a;
import yh3.C85472o;

/* compiled from: AppEventQueue.kt */
@Metadata(m122959d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u0010H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0013\u0010\tJ!\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ1\u0010#\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u0016H\u0007¢\u0006\u0004\b#\u0010$J7\u0010(\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010%\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020&2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u0016H\u0007¢\u0006\u0004\b(\u0010)R\u001c\u0010.\u001a\n +*\u0004\u0018\u00010*0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00102\u001a\u00020/8\u0002X\u0082D¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u001c\u00108\u001a\n +*\u0004\u0018\u000105058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u001c\u0010<\u001a\b\u0012\u0002\b\u0003\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010?\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010>¨\u0006@"}, m122960d2 = {"Lyh3/m;", "", "<init>", "()V", "", "s", "Lyh3/z;", "reason", "l", "(Lyh3/z;)V", "Lyh3/a;", "accessTokenAppId", "Lyh3/d;", "appEvent", "g", "(Lyh3/a;Lyh3/d;)V", "", "p", "()Ljava/util/Set;", "n", "Lyh3/e;", "appEventCollection", "Lyh3/b0;", "u", "(Lyh3/z;Lyh3/e;)Lyh3/b0;", "flushResults", "", "Lcom/facebook/GraphRequest;", "k", "(Lyh3/e;Lyh3/b0;)Ljava/util/List;", "Lyh3/e0;", "appEvents", "", "limitEventUsage", "flushState", "i", "(Lyh3/a;Lyh3/e0;ZLyh3/b0;)Lcom/facebook/GraphRequest;", ReqResponseLog.KEY_REQUEST, "Lcom/facebook/b0;", ReqResponseLog.KEY_RESPONSE, "q", "(Lyh3/a;Lcom/facebook/GraphRequest;Lcom/facebook/b0;Lyh3/e0;Lyh3/b0;)V", "", "kotlin.jvm.PlatformType", "b", "Ljava/lang/String;", "TAG", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "NUM_LOG_EVENTS_TO_TRY_TO_FLUSH_AFTER", "d", "Lyh3/e;", "Ljava/util/concurrent/ScheduledExecutorService;", "e", "Ljava/util/concurrent/ScheduledExecutorService;", "singleThreadExecutor", "Ljava/util/concurrent/ScheduledFuture;", PhoneLaunchActivity.TAG, "Ljava/util/concurrent/ScheduledFuture;", "scheduledFuture", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "flushRunnable", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: yh3.m */
/* loaded from: classes7.dex */
public final class C85470m {

    /* renamed from: f, reason: from kotlin metadata */
    public static ScheduledFuture<?> scheduledFuture;

    /* renamed from: a */
    @NotNull
    public static final C85470m f352782a = new C85470m();

    /* renamed from: b, reason: from kotlin metadata */
    public static final String TAG = C85470m.class.getName();

    /* renamed from: c, reason: from kotlin metadata */
    public static final int NUM_LOG_EVENTS_TO_TRY_TO_FLUSH_AFTER = 100;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static volatile C85459e appEventCollection = new C85459e();

    /* renamed from: e, reason: from kotlin metadata */
    public static final ScheduledExecutorService singleThreadExecutor = Executors.newSingleThreadScheduledExecutor();

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Runnable flushRunnable = new Runnable() { // from class: yh3.h
        @Override // java.lang.Runnable
        public final void run() {
            C85470m.m268558o();
        }
    };

    @JvmStatic
    /* renamed from: g */
    public static final void m268550g(@NotNull final C85451a accessTokenAppId, @NotNull final C85457d appEvent) {
        if (C72602a.m228783d(C85470m.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(accessTokenAppId, "accessTokenAppId");
            Intrinsics.checkNotNullParameter(appEvent, "appEvent");
            singleThreadExecutor.execute(new Runnable() { // from class: yh3.i
                @Override // java.lang.Runnable
                public final void run() {
                    C85470m.m268551h(accessTokenAppId, appEvent);
                }
            });
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C85470m.class);
        }
    }

    /* renamed from: h */
    public static final void m268551h(C85451a accessTokenAppId, C85457d appEvent) {
        if (C72602a.m228783d(C85470m.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(accessTokenAppId, "$accessTokenAppId");
            Intrinsics.checkNotNullParameter(appEvent, "$appEvent");
            appEventCollection.m268521a(accessTokenAppId, appEvent);
            if (C85472o.INSTANCE.m268575d() != C85472o.b.EXPLICIT_ONLY && appEventCollection.m268524d() > NUM_LOG_EVENTS_TO_TRY_TO_FLUSH_AFTER) {
                m268557n(EnumC85483z.EVENT_THRESHOLD);
            } else if (scheduledFuture == null) {
                scheduledFuture = singleThreadExecutor.schedule(flushRunnable, 15L, TimeUnit.SECONDS);
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C85470m.class);
        }
    }

    @JvmStatic
    /* renamed from: i */
    public static final GraphRequest m268552i(@NotNull final C85451a accessTokenAppId, @NotNull final C85460e0 appEvents, boolean limitEventUsage, @NotNull final C85454b0 flushState) {
        if (C72602a.m228783d(C85470m.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(accessTokenAppId, "accessTokenAppId");
            Intrinsics.checkNotNullParameter(appEvents, "appEvents");
            Intrinsics.checkNotNullParameter(flushState, "flushState");
            String applicationId = accessTokenAppId.getApplicationId();
            C57578p c57578pM180042n = C57583t.m180042n(applicationId, false);
            GraphRequest.Companion companion = GraphRequest.INSTANCE;
            StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
            String str = String.format("%s/activities", Arrays.copyOf(new Object[]{applicationId}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
            final GraphRequest graphRequestM48755A = companion.m48755A(null, str, null, null);
            graphRequestM48755A.m48717E(true);
            Bundle parameters = graphRequestM48755A.getParameters();
            if (parameters == null) {
                parameters = new Bundle();
            }
            parameters.putString("access_token", accessTokenAppId.getAccessTokenString());
            String strM268504d = C85456c0.INSTANCE.m268504d();
            if (strM268504d != null) {
                parameters.putString("device_token", strM268504d);
            }
            String strM268613k = C85475r.INSTANCE.m268613k();
            if (strM268613k != null) {
                parameters.putString("install_referrer", strM268613k);
            }
            graphRequestM48755A.m48720H(parameters);
            int iM268531e = appEvents.m268531e(graphRequestM48755A, C18749v.m49442l(), c57578pM180042n != null ? c57578pM180042n.getSupportsImplicitLogging() : false, limitEventUsage);
            if (iM268531e == 0) {
                return null;
            }
            flushState.m268484c(flushState.getNumEvents() + iM268531e);
            graphRequestM48755A.m48716D(new GraphRequest.InterfaceC18579b() { // from class: yh3.k
                @Override // com.facebook.GraphRequest.InterfaceC18579b
                /* renamed from: a */
                public final void mo3336a(C18593b0 c18593b0) {
                    C85470m.m268553j(accessTokenAppId, graphRequestM48755A, appEvents, flushState, c18593b0);
                }
            });
            return graphRequestM48755A;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C85470m.class);
            return null;
        }
    }

    /* renamed from: j */
    public static final void m268553j(C85451a accessTokenAppId, GraphRequest postRequest, C85460e0 appEvents, C85454b0 flushState, C18593b0 response) {
        if (C72602a.m228783d(C85470m.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(accessTokenAppId, "$accessTokenAppId");
            Intrinsics.checkNotNullParameter(postRequest, "$postRequest");
            Intrinsics.checkNotNullParameter(appEvents, "$appEvents");
            Intrinsics.checkNotNullParameter(flushState, "$flushState");
            Intrinsics.checkNotNullParameter(response, "response");
            m268560q(accessTokenAppId, postRequest, response, appEvents, flushState);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C85470m.class);
        }
    }

    @JvmStatic
    @NotNull
    /* renamed from: k */
    public static final List<GraphRequest> m268554k(@NotNull C85459e appEventCollection2, @NotNull C85454b0 flushResults) {
        if (C72602a.m228783d(C85470m.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(appEventCollection2, "appEventCollection");
            Intrinsics.checkNotNullParameter(flushResults, "flushResults");
            boolean zM49456z = C18749v.m49456z(C18749v.m49442l());
            ArrayList arrayList = new ArrayList();
            for (C85451a c85451a : appEventCollection2.m268526f()) {
                C85460e0 c85460e0M268523c = appEventCollection2.m268523c(c85451a);
                if (c85460e0M268523c == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                GraphRequest graphRequestM268552i = m268552i(c85451a, c85460e0M268523c, zM49456z, flushResults);
                if (graphRequestM268552i != null) {
                    arrayList.add(graphRequestM268552i);
                    if (C1025d.f5427a.m3342f()) {
                        C1028g.m3368l(graphRequestM268552i);
                    }
                }
            }
            return arrayList;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C85470m.class);
            return null;
        }
    }

    @JvmStatic
    /* renamed from: l */
    public static final void m268555l(@NotNull final EnumC85483z reason) {
        if (C72602a.m228783d(C85470m.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(reason, "reason");
            singleThreadExecutor.execute(new Runnable() { // from class: yh3.g
                @Override // java.lang.Runnable
                public final void run() {
                    C85470m.m268556m(reason);
                }
            });
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C85470m.class);
        }
    }

    /* renamed from: m */
    public static final void m268556m(EnumC85483z reason) {
        if (C72602a.m228783d(C85470m.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(reason, "$reason");
            m268557n(reason);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C85470m.class);
        }
    }

    @JvmStatic
    /* renamed from: n */
    public static final void m268557n(@NotNull EnumC85483z reason) {
        if (C72602a.m228783d(C85470m.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(reason, "reason");
            appEventCollection.m268522b(C85461f.m268533a());
            try {
                C85454b0 c85454b0M268564u = m268564u(reason, appEventCollection);
                if (c85454b0M268564u != null) {
                    Intent intent = new Intent("com.facebook.sdk.APP_EVENTS_FLUSHED");
                    intent.putExtra("com.facebook.sdk.APP_EVENTS_NUM_EVENTS_FLUSHED", c85454b0M268564u.getNumEvents());
                    intent.putExtra("com.facebook.sdk.APP_EVENTS_FLUSH_RESULT", c85454b0M268564u.getResult());
                    C6015a.m26802b(C18749v.m49442l()).m26805d(intent);
                }
            } catch (Exception e14) {
                Log.w(TAG, "Caught unexpected exception while flushing app events: ", e14);
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C85470m.class);
        }
    }

    /* renamed from: o */
    public static final void m268558o() {
        if (C72602a.m228783d(C85470m.class)) {
            return;
        }
        try {
            scheduledFuture = null;
            if (C85472o.INSTANCE.m268575d() != C85472o.b.EXPLICIT_ONLY) {
                m268557n(EnumC85483z.TIMER);
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C85470m.class);
        }
    }

    @JvmStatic
    @NotNull
    /* renamed from: p */
    public static final Set<C85451a> m268559p() {
        if (C72602a.m228783d(C85470m.class)) {
            return null;
        }
        try {
            return appEventCollection.m268526f();
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C85470m.class);
            return null;
        }
    }

    @JvmStatic
    /* renamed from: q */
    public static final void m268560q(@NotNull final C85451a accessTokenAppId, @NotNull GraphRequest request, @NotNull C18593b0 response, @NotNull final C85460e0 appEvents, @NotNull C85454b0 flushState) {
        String string;
        if (C72602a.m228783d(C85470m.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(accessTokenAppId, "accessTokenAppId");
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(response, "response");
            Intrinsics.checkNotNullParameter(appEvents, "appEvents");
            Intrinsics.checkNotNullParameter(flushState, "flushState");
            FacebookRequestError error = response.getError();
            String str = "Success";
            EnumC85452a0 enumC85452a0 = EnumC85452a0.SUCCESS;
            if (error != null) {
                if (error.getErrorCode() == -1) {
                    str = "Failed: No Connectivity";
                    enumC85452a0 = EnumC85452a0.NO_CONNECTIVITY;
                } else {
                    StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
                    str = String.format("Failed:\n  Response: %s\n  Error %s", Arrays.copyOf(new Object[]{response.toString(), error.toString()}, 2));
                    Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
                    enumC85452a0 = EnumC85452a0.SERVER_ERROR;
                }
            }
            C18749v c18749v = C18749v.f61004a;
            if (C18749v.m49416H(EnumC18603e0.APP_EVENTS)) {
                try {
                    string = new JSONArray((String) request.getTag()).toString(2);
                    Intrinsics.checkNotNullExpressionValue(string, "{\n            val jsonArray = JSONArray(eventsJsonString)\n            jsonArray.toString(2)\n          }");
                } catch (JSONException unused) {
                    string = "<Can't encode events for debug logging>";
                }
                C57549a0.Companion companion = C57549a0.INSTANCE;
                EnumC18603e0 enumC18603e0 = EnumC18603e0.APP_EVENTS;
                String TAG2 = TAG;
                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                companion.m179791c(enumC18603e0, TAG2, "Flush completed\nParams: %s\n  Result: %s\n  Events JSON: %s", String.valueOf(request.getGraphObject()), str, string);
            }
            appEvents.m268528b(error != null);
            EnumC85452a0 enumC85452a02 = EnumC85452a0.NO_CONNECTIVITY;
            if (enumC85452a0 == enumC85452a02) {
                C18749v.m49450t().execute(new Runnable() { // from class: yh3.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        C85470m.m268561r(accessTokenAppId, appEvents);
                    }
                });
            }
            if (enumC85452a0 == EnumC85452a0.SUCCESS || flushState.getResult() == enumC85452a02) {
                return;
            }
            flushState.m268485d(enumC85452a0);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C85470m.class);
        }
    }

    /* renamed from: r */
    public static final void m268561r(C85451a accessTokenAppId, C85460e0 appEvents) {
        if (C72602a.m228783d(C85470m.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(accessTokenAppId, "$accessTokenAppId");
            Intrinsics.checkNotNullParameter(appEvents, "$appEvents");
            C85471n.m268565a(accessTokenAppId, appEvents);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C85470m.class);
        }
    }

    @JvmStatic
    /* renamed from: s */
    public static final void m268562s() {
        if (C72602a.m228783d(C85470m.class)) {
            return;
        }
        try {
            singleThreadExecutor.execute(new Runnable() { // from class: yh3.j
                @Override // java.lang.Runnable
                public final void run() {
                    C85470m.m268563t();
                }
            });
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C85470m.class);
        }
    }

    /* renamed from: t */
    public static final void m268563t() {
        if (C72602a.m228783d(C85470m.class)) {
            return;
        }
        try {
            C85471n c85471n = C85471n.f352789a;
            C85471n.m268566b(appEventCollection);
            appEventCollection = new C85459e();
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C85470m.class);
        }
    }

    @JvmStatic
    /* renamed from: u */
    public static final C85454b0 m268564u(@NotNull EnumC85483z reason, @NotNull C85459e appEventCollection2) {
        if (C72602a.m228783d(C85470m.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(reason, "reason");
            Intrinsics.checkNotNullParameter(appEventCollection2, "appEventCollection");
            C85454b0 c85454b0 = new C85454b0();
            List<GraphRequest> listM268554k = m268554k(appEventCollection2, c85454b0);
            if (listM268554k.isEmpty()) {
                return null;
            }
            C57549a0.Companion companion = C57549a0.INSTANCE;
            EnumC18603e0 enumC18603e0 = EnumC18603e0.APP_EVENTS;
            String TAG2 = TAG;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            companion.m179791c(enumC18603e0, TAG2, "Flushing %d events due to %s.", Integer.valueOf(c85454b0.getNumEvents()), reason.toString());
            Iterator<GraphRequest> it = listM268554k.iterator();
            while (it.hasNext()) {
                it.next().m48725k();
            }
            return c85454b0;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C85470m.class);
            return null;
        }
    }
}
