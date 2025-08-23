package kh0;

import bf0.InterfaceC6448a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import jh0.EnumC36631f;
import jh0.InterfaceC36626a;
import jh0.ViewInitializationMetricsState;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import th0.C72567d;
import th0.InterfaceC72564a;
import th0.PreviousViewLastInteractionContext;

/* compiled from: InteractionToNextViewMetricResolver.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \"2\u00020\u0001:\u0001\u0018B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010\u0016J!\u0010\"\u001a\u0004\u0018\u00010\u00112\u0006\u0010 \u001a\u00020\n2\u0006\u0010!\u001a\u00020\fH\u0002¢\u0006\u0004\b\"\u0010#J\u0019\u0010$\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010'R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010(R0\u0010,\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00110)j\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0011`*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010+R0\u0010-\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f0)j\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f`*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010+¨\u0006."}, m122960d2 = {"Lkh0/c;", "", "Lbf0/a;", "internalLogger", "Lkh0/b;", "ingestionValidator", "Lth0/a;", "lastInteractionIdentifier", "<init>", "(Lbf0/a;Lkh0/b;Lth0/a;)V", "", "viewId", "", "timestamp", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;J)V", "Lkh0/d;", "context", "b", "(Lkh0/d;)V", "g", "(Ljava/lang/String;)Ljava/lang/Long;", "Ljh0/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Ljh0/g;", "Ljh0/a$a;", "h", "(Ljava/lang/String;)Ljh0/a$a;", "d", "()V", "e", "previousViewId", "currentViewCreatedTimestamp", PhoneLaunchActivity.TAG, "(Ljava/lang/String;J)Lkh0/d;", "i", "(Ljava/lang/String;)Ljava/lang/String;", "Lbf0/a;", "Lkh0/b;", "Lth0/a;", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "Ljava/util/LinkedHashMap;", "lastInteractions", "lastViewCreatedTimestamps", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: kh0.c */
/* loaded from: classes17.dex */
public final class C40471c {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC40470b ingestionValidator;

    /* renamed from: c, reason: from kotlin metadata */
    public final InterfaceC72564a lastInteractionIdentifier;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final LinkedHashMap<String, InternalInteractionContext> lastInteractions;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final LinkedHashMap<String, Long> lastViewCreatedTimestamps;

    /* compiled from: InteractionToNextViewMetricResolver.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\f\u001a\u00020\u000b*\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lkh0/c$a;", "", "<init>", "()V", "Lth0/a;", "Ljh0/f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lth0/a;)Ljh0/f;", "Lkh0/d;", "", "currentViewCreatedTimestamp", "Lth0/c;", "d", "(Lkh0/d;J)Lth0/c;", "", "MAX_ENTRIES", "I", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: kh0.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: c */
        public final EnumC36631f m121511c(InterfaceC72564a interfaceC72564a) {
            return !(interfaceC72564a instanceof C72567d) ? EnumC36631f.CUSTOM : ((C72567d) interfaceC72564a).m228647b() ? EnumC36631f.TIME_BASED_DEFAULT : EnumC36631f.TIME_BASED_CUSTOM;
        }

        /* renamed from: d */
        public final PreviousViewLastInteractionContext m121512d(InternalInteractionContext internalInteractionContext, long j14) {
            return new PreviousViewLastInteractionContext(internalInteractionContext.getActionType(), internalInteractionContext.getEventCreatedAtNanos(), Long.valueOf(j14));
        }

        public Companion() {
        }
    }

    /* compiled from: InteractionToNextViewMetricResolver.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: kh0.c$b */
    public static final class b extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ String f157426d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(0);
            this.f157426d = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "[ViewNetworkSettledMetric] The view was not yet created for this viewId:" + this.f157426d;
        }
    }

    /* compiled from: InteractionToNextViewMetricResolver.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: kh0.c$c */
    public static final class c extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ String f157427d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(0);
            this.f157427d = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "[ViewNetworkSettledMetric] The difference between the last interaction and the current view is negative for viewId:" + this.f157427d;
        }
    }

    public C40471c(@NotNull InterfaceC6448a internalLogger, @NotNull InterfaceC40470b ingestionValidator, InterfaceC72564a interfaceC72564a) {
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        Intrinsics.checkNotNullParameter(ingestionValidator, "ingestionValidator");
        this.internalLogger = internalLogger;
        this.ingestionValidator = ingestionValidator;
        this.lastInteractionIdentifier = interfaceC72564a;
        this.lastInteractions = new LinkedHashMap<>();
        this.lastViewCreatedTimestamps = new LinkedHashMap<>();
    }

    @NotNull
    /* renamed from: a */
    public final ViewInitializationMetricsState m121500a(@NotNull String viewId) {
        EnumC36631f enumC36631fM121511c;
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        Long lM121506g = m121506g(viewId);
        InterfaceC72564a interfaceC72564a = this.lastInteractionIdentifier;
        if (interfaceC72564a == null || (enumC36631fM121511c = INSTANCE.m121511c(interfaceC72564a)) == null) {
            enumC36631fM121511c = EnumC36631f.DISABLED;
        }
        return new ViewInitializationMetricsState(lM121506g, enumC36631fM121511c, lM121506g == null ? m121507h(viewId) : null);
    }

    /* renamed from: b */
    public final void m121501b(@NotNull InternalInteractionContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.lastInteractionIdentifier == null) {
            return;
        }
        if (this.ingestionValidator.mo121499a(context)) {
            this.lastInteractions.put(context.getViewId(), context);
        }
        m121503d();
    }

    /* renamed from: c */
    public final void m121502c(@NotNull String viewId, long timestamp) {
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        if (this.lastInteractionIdentifier == null) {
            return;
        }
        this.lastViewCreatedTimestamps.put(viewId, Long.valueOf(timestamp));
        m121503d();
    }

    /* renamed from: d */
    public final void m121503d() {
        while (this.lastInteractions.entrySet().size() > 4) {
            Set<Map.Entry<String, InternalInteractionContext>> setEntrySet = this.lastInteractions.entrySet();
            Set<Map.Entry<String, InternalInteractionContext>> setEntrySet2 = this.lastInteractions.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet2, "lastInteractions.entries");
            setEntrySet.remove(CollectionsKt.m123359u0(setEntrySet2));
        }
        while (this.lastViewCreatedTimestamps.entrySet().size() > 4) {
            LinkedHashMap<String, Long> linkedHashMap = this.lastViewCreatedTimestamps;
            Set<String> setKeySet = linkedHashMap.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "lastViewCreatedTimestamps.keys");
            linkedHashMap.remove(CollectionsKt.m123359u0(setKeySet));
        }
    }

    /* renamed from: e */
    public final Long m121504e(String viewId) {
        Long l14 = this.lastViewCreatedTimestamps.get(viewId);
        if (l14 == null) {
            InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.WARN, InterfaceC6448a.d.MAINTAINER, new b(viewId), null, false, null, 56, null);
        }
        return l14;
    }

    /* renamed from: f */
    public final InternalInteractionContext m121505f(String previousViewId, long currentViewCreatedTimestamp) {
        InternalInteractionContext it;
        InterfaceC72564a interfaceC72564a = this.lastInteractionIdentifier;
        if (interfaceC72564a == null || (it = this.lastInteractions.get(previousViewId)) == null) {
            return null;
        }
        Companion companion = INSTANCE;
        Intrinsics.checkNotNullExpressionValue(it, "it");
        if (interfaceC72564a.mo228644a(companion.m121512d(it, currentViewCreatedTimestamp))) {
            return it;
        }
        return null;
    }

    /* renamed from: g */
    public final Long m121506g(@NotNull String viewId) {
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        m121503d();
        Long lM121504e = m121504e(viewId);
        if (lM121504e != null) {
            long jLongValue = lM121504e.longValue();
            String strM121508i = m121508i(viewId);
            InternalInteractionContext internalInteractionContextM121505f = strM121508i != null ? m121505f(strM121508i, jLongValue) : null;
            if (internalInteractionContextM121505f != null) {
                long eventCreatedAtNanos = jLongValue - internalInteractionContextM121505f.getEventCreatedAtNanos();
                if (eventCreatedAtNanos > 0) {
                    return Long.valueOf(eventCreatedAtNanos);
                }
                InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.WARN, InterfaceC6448a.d.MAINTAINER, new c(viewId), null, false, null, 56, null);
            }
        }
        return null;
    }

    /* renamed from: h */
    public final InterfaceC36626a.a m121507h(String viewId) {
        if (this.lastInteractionIdentifier == null) {
            return InterfaceC36626a.a.DISABLED;
        }
        Long lM121504e = m121504e(viewId);
        if (lM121504e == null) {
            return InterfaceC36626a.a.UNKNOWN;
        }
        long jLongValue = lM121504e.longValue();
        String strM121508i = m121508i(viewId);
        return strM121508i == null ? InterfaceC36626a.a.NO_PREVIOUS_VIEW : this.lastInteractions.get(strM121508i) == null ? InterfaceC36626a.a.NO_ACTION : m121505f(strM121508i, jLongValue) == null ? InterfaceC36626a.a.NO_ELIGIBLE_ACTION : InterfaceC36626a.a.UNKNOWN;
    }

    /* renamed from: i */
    public final String m121508i(String viewId) {
        Set<String> setKeySet = this.lastViewCreatedTimestamps.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "lastViewCreatedTimestamps.keys");
        int iY0 = CollectionsKt.m123367y0(setKeySet, viewId);
        Set<String> setKeySet2 = this.lastViewCreatedTimestamps.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet2, "lastViewCreatedTimestamps.keys");
        return (String) CollectionsKt.m123351q0(setKeySet2, iY0 - 1);
    }

    public /* synthetic */ C40471c(InterfaceC6448a interfaceC6448a, InterfaceC40470b interfaceC40470b, InterfaceC72564a interfaceC72564a, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC6448a, (i14 & 2) != 0 ? new C40469a() : interfaceC40470b, (i14 & 4) != 0 ? new C72567d(0L, 1, null) : interfaceC72564a);
    }
}
