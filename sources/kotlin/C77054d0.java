package kotlin;

import android.net.Uri;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;

/* compiled from: TravelStoryCarouselViewModel.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m122960d2 = {"Lv12/d0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v12.d0 */
/* loaded from: classes19.dex */
public final class C77054d0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: TravelStoryCarouselViewModel.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lv12/d0$a;", "", "<init>", "()V", "Ltz2/v;", "tracking", "Lke/l;", "clientSideAnalytics", "", "b", "(Ltz2/v;Lke/l;)V", "", "url", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Ljava/lang/String;", "PARAM_URL_VIDEO_ID", "Ljava/lang/String;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: v12.d0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m241744a(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            String queryParameter = Uri.parse(url).getQueryParameter("videoId");
            return queryParameter == null ? "0" : queryParameter;
        }

        /* renamed from: b */
        public final void m241745b(@NotNull InterfaceC74590v tracking, ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(tracking, "tracking");
            if (clientSideAnalytics != null) {
                String referrerId = clientSideAnalytics.getReferrerId();
                String str = referrerId == null ? "" : referrerId;
                vr0 eventType = clientSideAnalytics.getEventType();
                String strName = eventType != null ? eventType.name() : null;
                String str2 = strName == null ? "" : strName;
                String linkName = clientSideAnalytics.getLinkName();
                InterfaceC74590v.a.m234672f(tracking, str, linkName == null ? "" : linkName, str2, null, 8, null);
            }
        }

        public Companion() {
        }
    }
}
