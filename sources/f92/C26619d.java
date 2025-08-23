package f92;

import com.expedia.bookings.utils.BranchConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74589u;
import yz2.EnumC86408b;
import yz2.SystemEvent;

/* compiled from: InsuranceCheckoutLogging.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ+\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lf92/d;", "", "<init>", "()V", "Ltz2/u;", "logger", "Lf92/c;", "logEvent", "", "d", "(Ltz2/u;Lf92/c;)V", "", "throwable", "b", "(Ltz2/u;Lf92/c;Ljava/lang/Throwable;)V", "", "eventName", "Lyz2/b;", BranchConstants.BRANCH_EVENT_LEVEL, "Lyz2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lyz2/b;)Lyz2/a;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: f92.d */
/* loaded from: classes19.dex */
public final class C26619d {

    /* renamed from: a */
    @NotNull
    public static final C26619d f97075a = new C26619d();

    /* renamed from: c */
    public static /* synthetic */ void m78978c(C26619d c26619d, InterfaceC74589u interfaceC74589u, AbstractC26618c abstractC26618c, Throwable th4, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            th4 = null;
        }
        c26619d.m78980b(interfaceC74589u, abstractC26618c, th4);
    }

    /* renamed from: a */
    public final SystemEvent m78979a(String eventName, EnumC86408b level) {
        return new SystemEvent(eventName, level);
    }

    /* renamed from: b */
    public final void m78980b(@NotNull InterfaceC74589u logger, @NotNull AbstractC26618c logEvent, Throwable throwable) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(logEvent, "logEvent");
        SystemEvent systemEventM78979a = m78979a(logEvent.getMessage(), EnumC86408b.f356602g);
        String simpleName = logEvent.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        logger.log(systemEventM78979a, logEvent, simpleName, throwable);
    }

    /* renamed from: d */
    public final void m78981d(@NotNull InterfaceC74589u logger, @NotNull AbstractC26618c logEvent) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(logEvent, "logEvent");
        SystemEvent systemEventM78979a = m78979a(logEvent.getMessage(), EnumC86408b.f356600e);
        String simpleName = logEvent.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        InterfaceC74589u.a.m234665b(logger, systemEventM78979a, logEvent, simpleName, null, 8, null);
    }
}
