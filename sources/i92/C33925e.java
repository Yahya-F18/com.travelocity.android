package i92;

import com.expedia.bookings.utils.BranchConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74589u;
import uz2.EGError;
import yz2.EnumC86408b;
import yz2.SystemEvent;

/* compiled from: InsurtechLogging.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJU\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Li92/e;", "", "<init>", "()V", "Ltz2/u;", "logger", "Li92/d;", "logEvent", "", "d", "(Ltz2/u;Li92/d;)V", "", "throwable", "", "Luz2/b;", "errors", "", "", "additionalErrorData", "b", "(Ltz2/u;Li92/d;Ljava/lang/Throwable;Ljava/util/List;Ljava/util/Map;)V", "eventName", "Lyz2/b;", BranchConstants.BRANCH_EVENT_LEVEL, "Lyz2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lyz2/b;)Lyz2/a;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: i92.e */
/* loaded from: classes19.dex */
public final class C33925e {

    /* renamed from: a */
    @NotNull
    public static final C33925e f128563a = new C33925e();

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static /* synthetic */ void m100890c(C33925e c33925e, InterfaceC74589u interfaceC74589u, C33924d c33924d, Throwable th4, List list, Map map, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            th4 = null;
        }
        if ((i14 & 8) != 0) {
            list = null;
        }
        if ((i14 & 16) != 0) {
            map = null;
        }
        c33925e.m100892b(interfaceC74589u, c33924d, th4, list, map);
    }

    /* renamed from: a */
    public final SystemEvent m100891a(String eventName, EnumC86408b level) {
        return new SystemEvent(eventName, level);
    }

    /* renamed from: b */
    public final void m100892b(@NotNull InterfaceC74589u logger, @NotNull C33924d logEvent, Throwable throwable, List<EGError> errors, Map<String, String> additionalErrorData) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(logEvent, "logEvent");
        Map<String, String> mapM123595o = C41077t.m123595o(new Pair("featureName", logEvent.getFeatureName()), new Pair("featureLocation", logEvent.getFeatureLocation()));
        Map<String, String> mapMo100886a = logEvent.mo100886a();
        if (mapMo100886a != null) {
            mapM123595o.putAll(mapMo100886a);
        }
        if (errors != null) {
            Iterator<T> it = errors.iterator();
            while (it.hasNext()) {
                mapM123595o.put("Error", ((EGError) it.next()).getMessage());
            }
        }
        if (additionalErrorData != null) {
            mapM123595o.putAll(additionalErrorData);
        }
        SystemEvent systemEventM100891a = m100891a(logEvent.getMessage(), EnumC86408b.f356602g);
        String simpleName = logEvent.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        logger.log(systemEventM100891a, mapM123595o, simpleName, throwable);
    }

    /* renamed from: d */
    public final void m100893d(@NotNull InterfaceC74589u logger, @NotNull C33924d logEvent) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(logEvent, "logEvent");
        Map mapM123595o = C41077t.m123595o(new Pair("featureName", logEvent.getFeatureName()), new Pair("featureLocation", logEvent.getFeatureLocation()));
        Map<String, String> mapMo100886a = logEvent.mo100886a();
        if (mapMo100886a != null) {
            mapM123595o.putAll(mapMo100886a);
        }
        SystemEvent systemEventM100891a = m100891a(logEvent.getMessage(), EnumC86408b.f356600e);
        String simpleName = logEvent.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        InterfaceC74589u.a.m234666c(logger, systemEventM100891a, mapM123595o, simpleName, null, 8, null);
    }
}
