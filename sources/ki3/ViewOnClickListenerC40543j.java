package ki3;

import android.os.Bundle;
import android.view.View;
import ci3.C8256f;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.C18749v;
import com.facebook.GraphRequest;
import com.p063eg.clickstream.serde.Key;
import hi3.C32186f;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import ki3.ViewOnClickListenerC40543j;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.C41405k;
import oi3.C57569k0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import ti3.C72602a;
import yh3.C85456c0;

/* compiled from: ViewOnClickListener.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001 B!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0019R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006!"}, m122960d2 = {"Lki3/j;", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "hostView", "rootView", "", "activityName", "<init>", "(Landroid/view/View;Landroid/view/View;Ljava/lang/String;)V", "view", "", "onClick", "(Landroid/view/View;)V", "e", "()V", "pathID", MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, "Lorg/json/JSONObject;", "viewData", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V", "d", "Landroid/view/View$OnClickListener;", "baseListener", "Ljava/lang/ref/WeakReference;", "Ljava/lang/ref/WeakReference;", "rootViewWeakReference", PhoneLaunchActivity.TAG, "hostViewWeakReference", "g", "Ljava/lang/String;", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: ki3.j */
/* loaded from: classes7.dex */
public final class ViewOnClickListenerC40543j implements View.OnClickListener {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: i */
    @NotNull
    public static final Set<Integer> f157823i = new HashSet();

    /* renamed from: d, reason: from kotlin metadata */
    public final View.OnClickListener baseListener;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final WeakReference<View> rootViewWeakReference;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final WeakReference<View> hostViewWeakReference;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final String activityName;

    /* compiled from: ViewOnClickListener.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\b\n\u0002\u0010#\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lki3/j$a;", "", "<init>", "()V", "Landroid/view/View;", "hostView", "rootView", "", "activityName", "", "d", "(Landroid/view/View;Landroid/view/View;Ljava/lang/String;)V", "pathID", MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, "", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Ljava/lang/String;)Z", "predictedEvent", "", "dense", "e", "(Ljava/lang/String;Ljava/lang/String;[F)V", "eventToPost", "h", "API_ENDPOINT", "Ljava/lang/String;", "OTHER_EVENT", "", "", "viewsAttachedListener", "Ljava/util/Set;", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: ki3.j$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: g */
        public static final void m121792g(String queriedEvent, String buttonText) throws JSONException {
            Intrinsics.checkNotNullParameter(queriedEvent, "$queriedEvent");
            Intrinsics.checkNotNullParameter(buttonText, "$buttonText");
            ViewOnClickListenerC40543j.INSTANCE.m121794e(queriedEvent, buttonText, new float[0]);
        }

        @JvmStatic
        /* renamed from: d */
        public final void m121793d(@NotNull View hostView, @NotNull View rootView, @NotNull String activityName) {
            Intrinsics.checkNotNullParameter(hostView, "hostView");
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            Intrinsics.checkNotNullParameter(activityName, "activityName");
            int iHashCode = hostView.hashCode();
            if (ViewOnClickListenerC40543j.m121785b().contains(Integer.valueOf(iHashCode))) {
                return;
            }
            C8256f c8256f = C8256f.f42286a;
            C8256f.m33759r(hostView, new ViewOnClickListenerC40543j(hostView, rootView, activityName, null));
            ViewOnClickListenerC40543j.m121785b().add(Integer.valueOf(iHashCode));
        }

        /* renamed from: e */
        public final void m121794e(String predictedEvent, String buttonText, float[] dense) throws JSONException {
            if (C40538e.m121770f(predictedEvent)) {
                new C85456c0(C18749v.m49442l()).m268495e(predictedEvent, buttonText);
            } else if (C40538e.m121769e(predictedEvent)) {
                m121796h(predictedEvent, buttonText, dense);
            }
        }

        /* renamed from: f */
        public final boolean m121795f(String pathID, final String buttonText) {
            final String strM121759d = C40535b.m121759d(pathID);
            if (strM121759d == null) {
                return false;
            }
            if (Intrinsics.m123810e(strM121759d, "other")) {
                return true;
            }
            C57569k0 c57569k0 = C57569k0.f228819a;
            C57569k0.m179955w0(new Runnable() { // from class: ki3.i
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    ViewOnClickListenerC40543j.Companion.m121792g(strM121759d, buttonText);
                }
            });
            return true;
        }

        /* renamed from: h */
        public final void m121796h(String eventToPost, String buttonText, float[] dense) throws JSONException {
            Bundle bundle = new Bundle();
            try {
                bundle.putString(Key.EVENT_NAME, eventToPost);
                JSONObject jSONObject = new JSONObject();
                StringBuilder sb4 = new StringBuilder();
                int length = dense.length;
                int i14 = 0;
                while (i14 < length) {
                    float f14 = dense[i14];
                    i14++;
                    sb4.append(f14);
                    sb4.append(",");
                }
                jSONObject.put("dense", sb4.toString());
                jSONObject.put("button_text", buttonText);
                bundle.putString(Key.METADATA, jSONObject.toString());
                GraphRequest.Companion companion = GraphRequest.INSTANCE;
                StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
                String str = String.format(Locale.US, "%s/suggested_events", Arrays.copyOf(new Object[]{C18749v.m49443m()}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(locale, format, *args)");
                GraphRequest graphRequestM48755A = companion.m48755A(null, str, null, null);
                graphRequestM48755A.m48720H(bundle);
                graphRequestM48755A.m48725k();
            } catch (JSONException unused) {
            }
        }

        public Companion() {
        }
    }

    public /* synthetic */ ViewOnClickListenerC40543j(View view, View view2, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, view2, str);
    }

    /* renamed from: b */
    public static final /* synthetic */ Set m121785b() {
        if (C72602a.m228783d(ViewOnClickListenerC40543j.class)) {
            return null;
        }
        try {
            return f157823i;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, ViewOnClickListenerC40543j.class);
            return null;
        }
    }

    /* renamed from: d */
    public static final void m121786d(JSONObject viewData, String buttonText, ViewOnClickListenerC40543j this$0, String pathID) {
        if (C72602a.m228783d(ViewOnClickListenerC40543j.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(viewData, "$viewData");
            Intrinsics.checkNotNullParameter(buttonText, "$buttonText");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(pathID, "$pathID");
            try {
                C57569k0 c57569k0 = C57569k0.f228819a;
                String strM179952u = C57569k0.m179952u(C18749v.m49442l());
                if (strM179952u == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                String lowerCase = strM179952u.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
                float[] fArrM121743a = C40534a.m121743a(viewData, lowerCase);
                String strM121744c = C40534a.m121744c(buttonText, this$0.activityName, lowerCase);
                if (fArrM121743a == null) {
                    return;
                }
                C32186f c32186f = C32186f.f121000a;
                String[] strArrM95277q = C32186f.m95277q(C32186f.a.MTML_APP_EVENT_PREDICTION, new float[][]{fArrM121743a}, new String[]{strM121744c});
                if (strArrM95277q == null) {
                    return;
                }
                String str = strArrM95277q[0];
                C40535b.m121757a(pathID, str);
                if (Intrinsics.m123810e(str, "other")) {
                    return;
                }
                INSTANCE.m121794e(str, buttonText, fArrM121743a);
            } catch (Exception unused) {
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, ViewOnClickListenerC40543j.class);
        }
    }

    /* renamed from: c */
    public final void m121787c(final String pathID, final String buttonText, final JSONObject viewData) {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            C57569k0 c57569k0 = C57569k0.f228819a;
            C57569k0.m179955w0(new Runnable() { // from class: ki3.h
                @Override // java.lang.Runnable
                public final void run() {
                    ViewOnClickListenerC40543j.m121786d(viewData, buttonText, this, pathID);
                }
            });
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    /* renamed from: e */
    public final void m121788e() {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            View view = this.rootViewWeakReference.get();
            View view2 = this.hostViewWeakReference.get();
            if (view == null || view2 == null) {
                return;
            }
            try {
                String strM121763d = C40536c.m121763d(view2);
                String strM121758b = C40535b.m121758b(view2, strM121763d);
                if (strM121758b != null && !INSTANCE.m121795f(strM121758b, strM121763d)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("view", C40536c.m121762b(view, view2));
                    jSONObject.put("screenname", this.activityName);
                    m121787c(strM121758b, strM121763d, jSONObject);
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View view) {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            if (C72602a.m228783d(this)) {
                return;
            }
            try {
                Intrinsics.checkNotNullParameter(view, "view");
                View.OnClickListener onClickListener = this.baseListener;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                }
                m121788e();
            } catch (Throwable th4) {
                C72602a.m228781b(th4, this);
            }
        } catch (Throwable th5) {
            C72602a.m228781b(th5, this);
        }
    }

    public ViewOnClickListenerC40543j(View view, View view2, String str) {
        this.baseListener = C8256f.m33753g(view);
        this.rootViewWeakReference = new WeakReference<>(view2);
        this.hostViewWeakReference = new WeakReference<>(view);
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String lowerCase = str.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
        this.activityName = C41405k.m130407J(lowerCase, "activity", "", false, 4, null);
    }
}
