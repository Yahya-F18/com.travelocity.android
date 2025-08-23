package za2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import java.util.ArrayList;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import ke.UisPrimeClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vr0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClientSideAnalytics.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\t\u001a\u00020\b*\u00020\u0005¢\u0006\u0004\b\t\u0010\n\u001a\u0019\u0010\u000e\u001a\u00020\u0001*\u00020\u000b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0011\u0010\u0010\u001a\u00020\b*\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lza2/c;", "Lke/l;", "d", "(Lza2/c;)Lke/l;", "Lke/m4;", "Lza2/r;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lke/m4;)Lza2/r;", "Lza2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lza2/r;)Lza2/a;", "Lke/n;", "Lmd0/vr0;", ProductTemplateFailureEventKeys.EVENT_TYPE, "b", "(Lke/n;Lmd0/vr0;)Lke/l;", "e", "(Lke/n;)Lza2/a;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: za2.b */
/* loaded from: classes19.dex */
public final class C86982b {
    @NotNull
    /* renamed from: a */
    public static final UisPrimeClientSideAnalytics m272980a(@NotNull UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
        Intrinsics.checkNotNullParameter(uisPrimeClientSideAnalytics, "<this>");
        ArrayList arrayList = new ArrayList();
        for (UisPrimeClientSideAnalytics.UisPrimeMessage uisPrimeMessage : uisPrimeClientSideAnalytics.m120756c()) {
            arrayList.add(new EgUisMicroMessage(uisPrimeMessage.getMessageContent(), uisPrimeMessage.getSchemaName()));
        }
        return new UisPrimeClientSideAnalytics(uisPrimeClientSideAnalytics.getLinkName(), uisPrimeClientSideAnalytics.getReferrerId(), arrayList);
    }

    @NotNull
    /* renamed from: b */
    public static final ClientSideAnalytics m272981b(@NotNull ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics, @NotNull vr0 eventType) {
        Intrinsics.checkNotNullParameter(clientSideImpressionEventAnalytics, "<this>");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        String referrerId = clientSideImpressionEventAnalytics.getReferrerId();
        String linkName = clientSideImpressionEventAnalytics.getLinkName();
        if (linkName == null) {
            linkName = "";
        }
        return new ClientSideAnalytics(linkName, referrerId, eventType);
    }

    @NotNull
    /* renamed from: c */
    public static final ClientSideAnalytics m272982c(@NotNull UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
        Intrinsics.checkNotNullParameter(uisPrimeClientSideAnalytics, "<this>");
        return new ClientSideAnalytics(uisPrimeClientSideAnalytics.getLinkName(), uisPrimeClientSideAnalytics.getReferrerId());
    }

    @NotNull
    /* renamed from: d */
    public static final ClientSideAnalytics m272983d(@NotNull ClientSideImpressionAnalytics clientSideImpressionAnalytics) {
        Intrinsics.checkNotNullParameter(clientSideImpressionAnalytics, "<this>");
        return new ClientSideAnalytics(clientSideImpressionAnalytics.getUisPrimeClientSideAnalytics().getLinkName(), clientSideImpressionAnalytics.getUisPrimeClientSideAnalytics().getReferrerId(), clientSideImpressionAnalytics.getEventType());
    }

    @NotNull
    /* renamed from: e */
    public static final ClientSideAnalytics m272984e(@NotNull ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics) {
        Intrinsics.checkNotNullParameter(clientSideImpressionEventAnalytics, "<this>");
        String referrerId = clientSideImpressionEventAnalytics.getReferrerId();
        String linkName = clientSideImpressionEventAnalytics.getLinkName();
        if (linkName == null) {
            linkName = "";
        }
        return new ClientSideAnalytics(linkName, referrerId);
    }
}
