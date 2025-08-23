package xx2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p708wl.ChatbotConfigQuery;

/* compiled from: ChatBotSummaryData.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lwl/a$b;", "Lxx2/a;", "b", "(Lwl/a$b;)Lxx2/a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lxx2/a;)Z", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xx2.b */
/* loaded from: classes2.dex */
public final class C84340b {
    /* renamed from: a */
    public static final boolean m265403a(@NotNull ChatBotLaunchData chatBotLaunchData) {
        Intrinsics.checkNotNullParameter(chatBotLaunchData, "<this>");
        return chatBotLaunchData.getUrl() != null;
    }

    @NotNull
    /* renamed from: b */
    public static final ChatBotLaunchData m265404b(@NotNull ChatbotConfigQuery.ChatbotConfig chatbotConfig) {
        Intrinsics.checkNotNullParameter(chatbotConfig, "<this>");
        ChatbotConfigQuery.WrapperUrl wrapperUrl = chatbotConfig.getVersion().getWrapperUrl();
        return new ChatBotLaunchData(wrapperUrl != null ? wrapperUrl.getValue() : null);
    }
}
