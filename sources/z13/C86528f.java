package z13;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import o03.ClickstreamAnalyticsData;
import o03.IdentityAnalyticsInteractionEvent;
import o03.IdentityAnalyticsOutcomeEvent;
import o03.IdentitySubmitAction;
import org.jetbrains.annotations.NotNull;

/* compiled from: IdentitySubmitActionExtension.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\"\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0003¨\u0006\u0007"}, m122960d2 = {"Lo03/s5;", "Lo03/p;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lo03/s5;)Lo03/p;", "interactionAnalyticsData", "b", "successAnalyticsData", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: z13.f */
/* loaded from: classes3.dex */
public final class C86528f {
    /* renamed from: a */
    public static final ClickstreamAnalyticsData m271549a(@NotNull IdentitySubmitAction identitySubmitAction) {
        IdentitySubmitAction.ClickStreamAnalytic clickStreamAnalytic;
        IdentityAnalyticsInteractionEvent identityAnalyticsInteractionEvent;
        Intrinsics.checkNotNullParameter(identitySubmitAction, "<this>");
        List<IdentitySubmitAction.ClickStreamAnalytic> listM176866d = identitySubmitAction.m176866d();
        if (listM176866d == null || (clickStreamAnalytic = (IdentitySubmitAction.ClickStreamAnalytic) CollectionsKt.firstOrNull(listM176866d)) == null || (identityAnalyticsInteractionEvent = clickStreamAnalytic.getIdentityAnalyticsInteractionEvent()) == null) {
            return null;
        }
        return new ClickstreamAnalyticsData(identityAnalyticsInteractionEvent.getEventName(), identityAnalyticsInteractionEvent.getEventVersion(), identityAnalyticsInteractionEvent.getPayload());
    }

    /* renamed from: b */
    public static final ClickstreamAnalyticsData m271550b(@NotNull IdentitySubmitAction identitySubmitAction) {
        IdentitySubmitAction.ClickStreamAnalytic clickStreamAnalytic;
        IdentityAnalyticsOutcomeEvent identityAnalyticsOutcomeEvent;
        Intrinsics.checkNotNullParameter(identitySubmitAction, "<this>");
        List<IdentitySubmitAction.ClickStreamAnalytic> listM176866d = identitySubmitAction.m176866d();
        if (listM176866d == null || (clickStreamAnalytic = (IdentitySubmitAction.ClickStreamAnalytic) CollectionsKt.m123365x0(listM176866d, 2)) == null || (identityAnalyticsOutcomeEvent = clickStreamAnalytic.getIdentityAnalyticsOutcomeEvent()) == null) {
            return null;
        }
        return new ClickstreamAnalyticsData(identityAnalyticsOutcomeEvent.getEventName(), identityAnalyticsOutcomeEvent.getEventVersion(), identityAnalyticsOutcomeEvent.getPayload());
    }
}
