package ri3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.C18593b0;
import com.facebook.C18749v;
import com.facebook.GraphRequest;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.C41123b;
import oi3.C57569k0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import qi3.C62454c;
import qi3.C62462k;
import ti3.C72602a;

/* compiled from: ANRHandler.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0003R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lri3/e;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Ljava/util/concurrent/atomic/AtomicBoolean;", "b", "Ljava/util/concurrent/atomic/AtomicBoolean;", "enabled", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: ri3.e */
/* loaded from: classes8.dex */
public final class C65488e {

    /* renamed from: a */
    @NotNull
    public static final C65488e f262440a = new C65488e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final AtomicBoolean enabled = new AtomicBoolean(false);

    @JvmStatic
    /* renamed from: c */
    public static final synchronized void m204839c() {
        if (C72602a.m228783d(C65488e.class)) {
            return;
        }
        try {
            if (enabled.getAndSet(true)) {
                return;
            }
            if (C18749v.m49446p()) {
                m204840d();
            }
            C65485b.m204836d();
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C65488e.class);
        }
    }

    @JvmStatic
    /* renamed from: d */
    public static final void m204840d() {
        if (C72602a.m228783d(C65488e.class)) {
            return;
        }
        try {
            if (C57569k0.m179916U()) {
                return;
            }
            File[] fileArrM194577k = C62462k.m194577k();
            ArrayList arrayList = new ArrayList(fileArrM194577k.length);
            for (File file : fileArrM194577k) {
                arrayList.add(C62454c.a.m194555d(file));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((C62454c) obj).m194550f()) {
                    arrayList2.add(obj);
                }
            }
            final List listF1 = CollectionsKt.m123330f1(arrayList2, new Comparator() { // from class: ri3.c
                @Override // java.util.Comparator
                public final int compare(Object obj2, Object obj3) {
                    return C65488e.m204841e((C62454c) obj2, (C62454c) obj3);
                }
            });
            JSONArray jSONArray = new JSONArray();
            Iterator<Integer> it = C41123b.m123966D(0, Math.min(listF1.size(), 5)).iterator();
            while (it.hasNext()) {
                jSONArray.put(listF1.get(((IntIterator) it).nextInt()));
            }
            C62462k c62462k = C62462k.f248855a;
            C62462k.m194584r("anr_reports", jSONArray, new GraphRequest.InterfaceC18579b() { // from class: ri3.d
                @Override // com.facebook.GraphRequest.InterfaceC18579b
                /* renamed from: a */
                public final void mo3336a(C18593b0 c18593b0) {
                    C65488e.m204842f(listF1, c18593b0);
                }
            });
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C65488e.class);
        }
    }

    /* renamed from: e */
    public static final int m204841e(C62454c c62454c, C62454c o24) {
        if (C72602a.m228783d(C65488e.class)) {
            return 0;
        }
        try {
            Intrinsics.checkNotNullExpressionValue(o24, "o2");
            return c62454c.m194546b(o24);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C65488e.class);
            return 0;
        }
    }

    /* renamed from: f */
    public static final void m204842f(List validReports, C18593b0 response) {
        if (C72602a.m228783d(C65488e.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(validReports, "$validReports");
            Intrinsics.checkNotNullParameter(response, "response");
            try {
                if (response.getError() == null) {
                    JSONObject jsonObject = response.getJsonObject();
                    if (Intrinsics.m123810e(jsonObject == null ? null : Boolean.valueOf(jsonObject.getBoolean("success")), Boolean.TRUE)) {
                        Iterator it = validReports.iterator();
                        while (it.hasNext()) {
                            ((C62454c) it.next()).m194545a();
                        }
                    }
                }
            } catch (JSONException unused) {
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C65488e.class);
        }
    }
}
