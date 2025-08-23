package yh3;

import android.content.Context;
import android.os.Bundle;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.GraphRequest;
import com.p063eg.clickstream.serde.Key;
import di3.C22013a;
import gi3.C30161h;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import oi3.C57548a;
import oi3.C57569k0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ti3.C72602a;

/* compiled from: SessionEventsState.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0003\b\u0001\u0018\u0000 \u001d2\u00020\u0001:\u0001\u000bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\r¢\u0006\u0004\b\u0018\u0010\u0019J7\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010 R\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00020\b0!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\b0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010#R\u0016\u0010(\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010'R\u0011\u0010*\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\"\u0010)R\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020\b0+8F¢\u0006\u0006\u001a\u0004\b%\u0010,¨\u0006."}, m122960d2 = {"Lyh3/e0;", "", "Loi3/a;", "attributionIdentifiers", "", "anonymousAppDeviceGUID", "<init>", "(Loi3/a;Ljava/lang/String;)V", "Lyh3/d;", "event", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lyh3/d;)V", "", "moveToAccumulated", "b", "(Z)V", "Lcom/facebook/GraphRequest;", ReqResponseLog.KEY_REQUEST, "Landroid/content/Context;", "applicationContext", "includeImplicitEvents", "limitEventUsage", "", "e", "(Lcom/facebook/GraphRequest;Landroid/content/Context;ZZ)I", "numSkipped", "Lorg/json/JSONArray;", Key.EVENTS, PhoneLaunchActivity.TAG, "(Lcom/facebook/GraphRequest;Landroid/content/Context;ILorg/json/JSONArray;Z)V", "Loi3/a;", "Ljava/lang/String;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "accumulatedEvents", "d", "inFlightEvents", "I", "numSkippedEventsDueToFullBuffer", "()I", "accumulatedEventCount", "", "()Ljava/util/List;", "eventsToPersist", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: yh3.e0 */
/* loaded from: classes7.dex */
public final class C85460e0 {

    /* renamed from: g */
    public static final String f352755g = C85460e0.class.getSimpleName();

    /* renamed from: h */
    public static final int f352756h = 1000;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C57548a attributionIdentifiers;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String anonymousAppDeviceGUID;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public List<C85457d> accumulatedEvents;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<C85457d> inFlightEvents;

    /* renamed from: e, reason: from kotlin metadata */
    public int numSkippedEventsDueToFullBuffer;

    public C85460e0(@NotNull C57548a attributionIdentifiers, @NotNull String anonymousAppDeviceGUID) {
        Intrinsics.checkNotNullParameter(attributionIdentifiers, "attributionIdentifiers");
        Intrinsics.checkNotNullParameter(anonymousAppDeviceGUID, "anonymousAppDeviceGUID");
        this.attributionIdentifiers = attributionIdentifiers;
        this.anonymousAppDeviceGUID = anonymousAppDeviceGUID;
        this.accumulatedEvents = new ArrayList();
        this.inFlightEvents = new ArrayList();
    }

    /* renamed from: a */
    public final synchronized void m268527a(@NotNull C85457d event) {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(event, "event");
            if (this.accumulatedEvents.size() + this.inFlightEvents.size() >= f352756h) {
                this.numSkippedEventsDueToFullBuffer++;
            } else {
                this.accumulatedEvents.add(event);
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    /* renamed from: b */
    public final synchronized void m268528b(boolean moveToAccumulated) {
        if (C72602a.m228783d(this)) {
            return;
        }
        if (!moveToAccumulated) {
            this.inFlightEvents.clear();
            this.numSkippedEventsDueToFullBuffer = 0;
            return;
        }
        try {
            this.accumulatedEvents.addAll(this.inFlightEvents);
            this.inFlightEvents.clear();
            this.numSkippedEventsDueToFullBuffer = 0;
            return;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return;
        }
    }

    /* renamed from: c */
    public final synchronized int m268529c() {
        if (C72602a.m228783d(this)) {
            return 0;
        }
        try {
            return this.accumulatedEvents.size();
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return 0;
        }
    }

    @NotNull
    /* renamed from: d */
    public final synchronized List<C85457d> m268530d() {
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            List<C85457d> list = this.accumulatedEvents;
            this.accumulatedEvents = new ArrayList();
            return list;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return null;
        }
    }

    /* renamed from: e */
    public final int m268531e(@NotNull GraphRequest request, @NotNull Context applicationContext, boolean includeImplicitEvents, boolean limitEventUsage) {
        C85460e0 c85460e0;
        Throwable th4;
        C85460e0 c85460e02;
        Throwable th5;
        if (C72602a.m228783d(this)) {
            return 0;
        }
        try {
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
            try {
                synchronized (this) {
                    try {
                        int i14 = this.numSkippedEventsDueToFullBuffer;
                        C22013a c22013a = C22013a.f76118a;
                        C22013a.m64594d(this.accumulatedEvents);
                        this.inFlightEvents.addAll(this.accumulatedEvents);
                        this.accumulatedEvents.clear();
                        JSONArray jSONArray = new JSONArray();
                        for (C85457d c85457d : this.inFlightEvents) {
                            try {
                                if (!c85457d.m268512g()) {
                                    C57569k0 c57569k0 = C57569k0.f228819a;
                                    C57569k0.m179928e0(f352755g, Intrinsics.m123821p("Event with invalid checksum: ", c85457d));
                                } else if (includeImplicitEvents || !c85457d.m268513h()) {
                                    jSONArray.put(c85457d.getJsonObject());
                                }
                            } catch (Throwable th6) {
                                th5 = th6;
                                c85460e02 = this;
                                throw th5;
                            }
                        }
                        if (jSONArray.length() != 0) {
                            Unit unit = Unit.f159932a;
                            m268532f(request, applicationContext, i14, jSONArray, limitEventUsage);
                            return jSONArray.length();
                        }
                        try {
                            return 0;
                        } catch (Throwable th7) {
                            th4 = th7;
                            c85460e0 = this;
                            C72602a.m228781b(th4, c85460e0);
                            return 0;
                        }
                    } catch (Throwable th8) {
                        c85460e02 = this;
                        th5 = th8;
                    }
                }
            } catch (Throwable th9) {
                th = th9;
                th4 = th;
                C72602a.m228781b(th4, c85460e0);
                return 0;
            }
        } catch (Throwable th10) {
            th = th10;
            c85460e0 = this;
        }
    }

    /* renamed from: f */
    public final void m268532f(GraphRequest request, Context applicationContext, int numSkipped, JSONArray events, boolean limitEventUsage) {
        JSONObject jSONObject;
        try {
            if (C72602a.m228783d(this)) {
                return;
            }
            try {
                C30161h c30161h = C30161h.f112671a;
                jSONObject = C30161h.m90016a(C30161h.a.CUSTOM_APP_EVENTS, this.attributionIdentifiers, this.anonymousAppDeviceGUID, limitEventUsage, applicationContext);
                if (this.numSkippedEventsDueToFullBuffer > 0) {
                    jSONObject.put("num_skipped_events", numSkipped);
                }
            } catch (JSONException unused) {
                jSONObject = new JSONObject();
            }
            request.m48718F(jSONObject);
            Bundle parameters = request.getParameters();
            String string = events.toString();
            Intrinsics.checkNotNullExpressionValue(string, "events.toString()");
            parameters.putString("custom_events", string);
            request.m48721I(string);
            request.m48720H(parameters);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }
}
