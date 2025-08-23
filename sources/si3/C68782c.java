package si3;

import android.util.Log;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.C18593b0;
import com.facebook.C18749v;
import com.facebook.GraphRequest;
import java.io.File;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.C41123b;
import oi3.C57569k0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import qi3.C62453b;
import qi3.C62454c;
import qi3.C62462k;
import si3.C68782c;

/* compiled from: CrashHandler.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0001\u000eB\u0013\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lsi3/c;", "Ljava/lang/Thread$UncaughtExceptionHandler;", "previousHandler", "<init>", "(Ljava/lang/Thread$UncaughtExceptionHandler;)V", "Ljava/lang/Thread;", "t", "", "e", "", "uncaughtException", "(Ljava/lang/Thread;Ljava/lang/Throwable;)V", "d", "Ljava/lang/Thread$UncaughtExceptionHandler;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: si3.c */
/* loaded from: classes8.dex */
public final class C68782c implements Thread.UncaughtExceptionHandler {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final String f275687f = C68782c.class.getCanonicalName();

    /* renamed from: g */
    public static C68782c f275688g;

    /* renamed from: d, reason: from kotlin metadata */
    public final Thread.UncaughtExceptionHandler previousHandler;

    /* compiled from: CrashHandler.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u001c\u0010\f\u001a\n \u000b*\u0004\u0018\u00010\n0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lsi3/c$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "", "MAX_CRASH_REPORT_NUM", "I", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "Lsi3/c;", "instance", "Lsi3/c;", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: si3.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: e */
        public static final int m214985e(C62454c c62454c, C62454c o24) {
            Intrinsics.checkNotNullExpressionValue(o24, "o2");
            return c62454c.m194546b(o24);
        }

        /* renamed from: f */
        public static final void m214986f(List validReports, C18593b0 response) {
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
        }

        @JvmStatic
        /* renamed from: c */
        public final synchronized void m214987c() {
            try {
                if (C18749v.m49446p()) {
                    m214988d();
                }
                if (C68782c.f275688g != null) {
                    Log.w(C68782c.f275687f, "Already enabled!");
                } else {
                    C68782c.f275688g = new C68782c(Thread.getDefaultUncaughtExceptionHandler(), null);
                    Thread.setDefaultUncaughtExceptionHandler(C68782c.f275688g);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }

        /* renamed from: d */
        public final void m214988d() {
            if (C57569k0.m179916U()) {
                return;
            }
            File[] fileArrM194581o = C62462k.m194581o();
            ArrayList arrayList = new ArrayList(fileArrM194581o.length);
            for (File file : fileArrM194581o) {
                arrayList.add(C62454c.a.m194555d(file));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((C62454c) obj).m194550f()) {
                    arrayList2.add(obj);
                }
            }
            final List listF1 = CollectionsKt.m123330f1(arrayList2, new Comparator() { // from class: si3.a
                @Override // java.util.Comparator
                public final int compare(Object obj2, Object obj3) {
                    return C68782c.Companion.m214985e((C62454c) obj2, (C62454c) obj3);
                }
            });
            JSONArray jSONArray = new JSONArray();
            Iterator<Integer> it = C41123b.m123966D(0, Math.min(listF1.size(), 5)).iterator();
            while (it.hasNext()) {
                jSONArray.put(listF1.get(((IntIterator) it).nextInt()));
            }
            C62462k c62462k = C62462k.f248855a;
            C62462k.m194584r("crash_reports", jSONArray, new GraphRequest.InterfaceC18579b() { // from class: si3.b
                @Override // com.facebook.GraphRequest.InterfaceC18579b
                /* renamed from: a */
                public final void mo3336a(C18593b0 c18593b0) {
                    C68782c.Companion.m214986f(listF1, c18593b0);
                }
            });
        }

        public Companion() {
        }
    }

    public /* synthetic */ C68782c(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, DefaultConstructorMarker defaultConstructorMarker) {
        this(uncaughtExceptionHandler);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(@NotNull Thread t14, @NotNull Throwable e14) {
        Intrinsics.checkNotNullParameter(t14, "t");
        Intrinsics.checkNotNullParameter(e14, "e");
        if (C62462k.m194575i(e14)) {
            C62453b.m194541c(e14);
            C62454c.a aVar = C62454c.a.f248844a;
            C62454c.a.m194553b(e14, C62454c.c.CrashReport).m194551g();
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.previousHandler;
        if (uncaughtExceptionHandler == null) {
            return;
        }
        uncaughtExceptionHandler.uncaughtException(t14, e14);
    }

    public C68782c(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.previousHandler = uncaughtExceptionHandler;
    }
}
