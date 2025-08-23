package bi3;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import bi3.C6616l;
import ci3.C8255e;
import ci3.C8256f;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.AccessToken;
import com.facebook.C18593b0;
import com.facebook.C18749v;
import com.facebook.EnumC18603e0;
import com.facebook.GraphRequest;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import gi3.C30160g;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import oi3.C57549a0;
import oi3.C57569k0;
import oi3.C57587x;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ti3.C72602a;

/* compiled from: ViewIndexer.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0002\u0014\u0018B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ!\u0010\u000e\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006#"}, m122960d2 = {"Lbi3/l;", "", "Landroid/app/Activity;", "activity", "<init>", "(Landroid/app/Activity;)V", "", "h", "()V", "l", "Lcom/facebook/GraphRequest;", ReqResponseLog.KEY_REQUEST, "", "currentDigest", "g", "(Lcom/facebook/GraphRequest;Ljava/lang/String;)V", "tree", "j", "(Ljava/lang/String;)V", "Landroid/os/Handler;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/os/Handler;", "uiThreadHandler", "Ljava/lang/ref/WeakReference;", "b", "Ljava/lang/ref/WeakReference;", "activityReference", "Ljava/util/Timer;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/Timer;", "indexingTimer", "d", "Ljava/lang/String;", "previousDigest", "e", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: bi3.l */
/* loaded from: classes7.dex */
public final class C6616l {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    @NotNull
    public static final String f34763f;

    /* renamed from: g */
    public static C6616l f34764g;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Handler uiThreadHandler;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final WeakReference<Activity> activityReference;

    /* renamed from: c, reason: from kotlin metadata */
    public Timer indexingTimer;

    /* renamed from: d, reason: from kotlin metadata */
    public String previousDigest;

    /* compiled from: ViewIndexer.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000eR\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lbi3/l$a;", "", "<init>", "()V", "", "appIndex", "Lcom/facebook/AccessToken;", "accessToken", "appId", "requestType", "Lcom/facebook/GraphRequest;", "b", "(Ljava/lang/String;Lcom/facebook/AccessToken;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/GraphRequest;", "APP_VERSION_PARAM", "Ljava/lang/String;", "PLATFORM_PARAM", "REQUEST_TYPE", ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS, "TAG", "TREE_PARAM", "Lbi3/l;", "instance", "Lbi3/l;", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: bi3.l$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: c */
        public static final void m28752c(C18593b0 it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C57549a0.INSTANCE.m179790b(EnumC18603e0.APP_EVENTS, C6616l.m28742d(), "App index sent to FB!");
        }

        @JvmStatic
        /* renamed from: b */
        public final GraphRequest m28753b(String appIndex, AccessToken accessToken, String appId, @NotNull String requestType) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            if (appIndex == null) {
                return null;
            }
            GraphRequest.Companion companion = GraphRequest.INSTANCE;
            StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
            String str = String.format(Locale.US, "%s/app_indexing", Arrays.copyOf(new Object[]{appId}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(locale, format, *args)");
            GraphRequest graphRequestM48755A = companion.m48755A(accessToken, str, null, null);
            Bundle parameters = graphRequestM48755A.getParameters();
            if (parameters == null) {
                parameters = new Bundle();
            }
            parameters.putString("tree", appIndex);
            parameters.putString(C20314k.a.f69545q, C30160g.m90012d());
            parameters.putString(C20314k.a.f69530b, "android");
            parameters.putString("request_type", requestType);
            if (Intrinsics.m123810e(requestType, "app_indexing")) {
                parameters.putString("device_session_id", C6609e.m28705g());
            }
            graphRequestM48755A.m48720H(parameters);
            graphRequestM48755A.m48716D(new GraphRequest.InterfaceC18579b() { // from class: bi3.k
                @Override // com.facebook.GraphRequest.InterfaceC18579b
                /* renamed from: a */
                public final void mo3336a(C18593b0 c18593b0) {
                    C6616l.Companion.m28752c(c18593b0);
                }
            });
            return graphRequestM48755A;
        }

        public Companion() {
        }
    }

    /* compiled from: ViewIndexer.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lbi3/l$b;", "Ljava/util/concurrent/Callable;", "", "Landroid/view/View;", "rootView", "<init>", "(Landroid/view/View;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "Ljava/lang/ref/WeakReference;", "d", "Ljava/lang/ref/WeakReference;", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: bi3.l$b */
    public static final class b implements Callable<String> {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final WeakReference<View> rootView;

        public b(@NotNull View rootView) {
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            this.rootView = new WeakReference<>(rootView);
        }

        @Override // java.util.concurrent.Callable
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String call() {
            View view = this.rootView.get();
            if (view == null || view.getWidth() == 0 || view.getHeight() == 0) {
                return "";
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.RGB_565);
            view.draw(new Canvas(bitmapCreateBitmap));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 10, byteArrayOutputStream);
            String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
            Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(outputStream.toByteArray(), Base64.NO_WRAP)");
            return strEncodeToString;
        }
    }

    /* compiled from: ViewIndexer.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"bi3/l$c", "Ljava/util/TimerTask;", "", "run", "()V", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: bi3.l$c */
    public static final class c extends TimerTask {
        public c() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() throws JSONException {
            try {
                Activity activity = (Activity) C6616l.m28741c(C6616l.this).get();
                View viewM90013e = C30160g.m90013e(activity);
                if (activity != null && viewM90013e != null) {
                    String simpleName = activity.getClass().getSimpleName();
                    if (C6609e.m28706h()) {
                        if (C57587x.m180059b()) {
                            C8255e.m33745a();
                            return;
                        }
                        FutureTask futureTask = new FutureTask(new b(viewM90013e));
                        C6616l.m28743e(C6616l.this).post(futureTask);
                        String str = "";
                        try {
                            str = (String) futureTask.get(1L, TimeUnit.SECONDS);
                        } catch (Exception e14) {
                            Log.e(C6616l.m28742d(), "Failed to take screenshot.", e14);
                        }
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("screenname", simpleName);
                            jSONObject.put("screenshot", str);
                            JSONArray jSONArray = new JSONArray();
                            jSONArray.put(C8256f.m33752d(viewM90013e));
                            jSONObject.put("view", jSONArray);
                        } catch (JSONException unused) {
                            Log.e(C6616l.m28742d(), "Failed to create JSONObject");
                        }
                        String string = jSONObject.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "viewTree.toString()");
                        C6616l.m28744f(C6616l.this, string);
                    }
                }
            } catch (Exception e15) {
                Log.e(C6616l.m28742d(), "UI Component tree indexing failure!", e15);
            }
        }
    }

    static {
        String canonicalName = C6616l.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "";
        }
        f34763f = canonicalName;
    }

    public C6616l(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activityReference = new WeakReference<>(activity);
        this.previousDigest = null;
        this.uiThreadHandler = new Handler(Looper.getMainLooper());
        f34764g = this;
    }

    /* renamed from: c */
    public static final /* synthetic */ WeakReference m28741c(C6616l c6616l) {
        if (C72602a.m228783d(C6616l.class)) {
            return null;
        }
        try {
            return c6616l.activityReference;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C6616l.class);
            return null;
        }
    }

    /* renamed from: d */
    public static final /* synthetic */ String m28742d() {
        if (C72602a.m228783d(C6616l.class)) {
            return null;
        }
        try {
            return f34763f;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C6616l.class);
            return null;
        }
    }

    /* renamed from: e */
    public static final /* synthetic */ Handler m28743e(C6616l c6616l) {
        if (C72602a.m228783d(C6616l.class)) {
            return null;
        }
        try {
            return c6616l.uiThreadHandler;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C6616l.class);
            return null;
        }
    }

    /* renamed from: f */
    public static final /* synthetic */ void m28744f(C6616l c6616l, String str) {
        if (C72602a.m228783d(C6616l.class)) {
            return;
        }
        try {
            c6616l.m28749j(str);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C6616l.class);
        }
    }

    /* renamed from: i */
    public static final void m28745i(C6616l this$0, TimerTask indexingTask) {
        if (C72602a.m228783d(C6616l.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(indexingTask, "$indexingTask");
            try {
                Timer timer = this$0.indexingTimer;
                if (timer != null) {
                    timer.cancel();
                }
                this$0.previousDigest = null;
                Timer timer2 = new Timer();
                timer2.scheduleAtFixedRate(indexingTask, 0L, 1000L);
                this$0.indexingTimer = timer2;
            } catch (Exception e14) {
                Log.e(f34763f, "Error scheduling indexing job", e14);
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C6616l.class);
        }
    }

    /* renamed from: k */
    public static final void m28746k(String tree, C6616l this$0) {
        if (C72602a.m228783d(C6616l.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(tree, "$tree");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            String strM179933h0 = C57569k0.m179933h0(tree);
            AccessToken accessTokenM48650e = AccessToken.INSTANCE.m48650e();
            if (strM179933h0 == null || !Intrinsics.m123810e(strM179933h0, this$0.previousDigest)) {
                this$0.m28747g(INSTANCE.m28753b(tree, accessTokenM48650e, C18749v.m49443m(), "app_indexing"), strM179933h0);
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C6616l.class);
        }
    }

    /* renamed from: g */
    public final void m28747g(GraphRequest request, String currentDigest) {
        if (C72602a.m228783d(this) || request == null) {
            return;
        }
        try {
            C18593b0 c18593b0M48725k = request.m48725k();
            try {
                JSONObject graphObject = c18593b0M48725k.getGraphObject();
                if (graphObject == null) {
                    Log.e(f34763f, Intrinsics.m123821p("Error sending UI component tree to Facebook: ", c18593b0M48725k.getError()));
                    return;
                }
                if (Intrinsics.m123810e(InterfaceC20301b.a.f69438p, graphObject.optString("success"))) {
                    C57549a0.INSTANCE.m179790b(EnumC18603e0.APP_EVENTS, f34763f, "Successfully send UI component tree to server");
                    this.previousDigest = currentDigest;
                }
                if (graphObject.has("is_app_indexing_enabled")) {
                    C6609e.m28711n(graphObject.getBoolean("is_app_indexing_enabled"));
                }
            } catch (JSONException e14) {
                Log.e(f34763f, "Error decoding server response.", e14);
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    /* renamed from: h */
    public final void m28748h() {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            final c cVar = new c();
            try {
                C18749v.m49450t().execute(new Runnable() { // from class: bi3.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        C6616l.m28745i(this.f34758d, cVar);
                    }
                });
            } catch (RejectedExecutionException e14) {
                Log.e(f34763f, "Error scheduling indexing job", e14);
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    /* renamed from: j */
    public final void m28749j(final String tree) {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            C18749v.m49450t().execute(new Runnable() { // from class: bi3.j
                @Override // java.lang.Runnable
                public final void run() {
                    C6616l.m28746k(tree, this);
                }
            });
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    /* renamed from: l */
    public final void m28750l() {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            if (this.activityReference.get() == null) {
                return;
            }
            try {
                Timer timer = this.indexingTimer;
                if (timer != null) {
                    timer.cancel();
                }
                this.indexingTimer = null;
            } catch (Exception e14) {
                Log.e(f34763f, "Error unscheduling indexing job", e14);
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }
}
