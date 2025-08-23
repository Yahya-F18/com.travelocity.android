package com.expedia.performance.rum;

import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tj0.ComponentReadyForInteraction;
import tj0.ComponentStart;
import tj0.EnumC72668w;
import tj0.FirstLayoutRendered;
import tj0.InterfaceC72669x;
import tj0.ViewInit;
import tj0.ViewUnload;

/* compiled from: RumPerformanceEventFactory.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JM\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00052\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJO\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00052\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00042\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/performance/rum/RumPerformanceEventFactory;", "", "<init>", "()V", "", "", "eventContext", "Ltj0/w;", ProductTemplateFailureEventKeys.EVENT_TYPE, "pageName", C20314k.a.f69536h, "Ltj0/x;", "createRumPerformanceEvent", "(Ljava/util/Map;Ltj0/w;Ljava/lang/String;Ljava/util/Map;)Ltj0/x;", "createEvent", "(Ltj0/w;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)Ltj0/x;", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class RumPerformanceEventFactory {

    @NotNull
    public static final RumPerformanceEventFactory INSTANCE = new RumPerformanceEventFactory();

    /* compiled from: RumPerformanceEventFactory.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EnumC72668w.values().length];
            try {
                iArr[EnumC72668w.f293456d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC72668w.f293457e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC72668w.f293458f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC72668w.f293459g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC72668w.f293461i.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC72668w.f293460h.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private RumPerformanceEventFactory() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InterfaceC72669x createEvent$default(RumPerformanceEventFactory rumPerformanceEventFactory, EnumC72668w enumC72668w, String str, Map map, Map map2, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            map = C41077t.m123590j();
        }
        if ((i14 & 8) != 0) {
            map2 = C41077t.m123590j();
        }
        return rumPerformanceEventFactory.createEvent(enumC72668w, str, map, map2);
    }

    private final InterfaceC72669x createRumPerformanceEvent(Map<String, ? extends Object> eventContext, EnumC72668w eventType, String pageName, Map<String, ? extends Object> attributes) {
        Object obj = eventContext.get("componentId");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = eventContext.get("viewPercentage");
        Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
        int iIntValue = num != null ? num.intValue() : 0;
        switch (WhenMappings.$EnumSwitchMapping$0[eventType.ordinal()]) {
            case 1:
                return new ViewInit(pageName, pageName, C41063f.m123527n(), C41076s.m123584f(TuplesKt.m122991a(InterfaceC72669x.a.f293465e, attributes)));
            case 2:
                return new FirstLayoutRendered(pageName, C41076s.m123584f(TuplesKt.m122991a(InterfaceC72669x.a.f293465e, attributes)));
            case 3:
                if (str == null) {
                    return null;
                }
                return new ComponentStart(pageName, str, C41076s.m123584f(TuplesKt.m122991a(InterfaceC72669x.a.f293465e, attributes)));
            case 4:
                if (str == null) {
                    return null;
                }
                return new ComponentReadyForInteraction(pageName, str, iIntValue, C41076s.m123584f(TuplesKt.m122991a(InterfaceC72669x.a.f293465e, attributes)));
            case 5:
                return new ViewUnload(pageName, C41076s.m123584f(TuplesKt.m122991a(InterfaceC72669x.a.f293465e, attributes)));
            case 6:
                return null;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final InterfaceC72669x createEvent(@NotNull EnumC72668w eventType, @NotNull String pageName, @NotNull Map<String, ? extends Object> eventContext, @NotNull Map<String, ? extends Object> attributes) {
        Object objM122974b;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(eventContext, "eventContext");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM122974b = Result.m122974b(createRumPerformanceEvent(eventContext, eventType, pageName, attributes));
        } catch (Throwable th4) {
            Result.Companion companion2 = Result.INSTANCE;
            objM122974b = Result.m122974b(ResultKt.m122983a(th4));
        }
        if (Result.m122979g(objM122974b)) {
            objM122974b = null;
        }
        return (InterfaceC72669x) objM122974b;
    }
}
