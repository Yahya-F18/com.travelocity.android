package fz2;

import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.f50;
import org.jetbrains.annotations.NotNull;
import p699wb.ActiveConversationQuery;
import p699wb.VacChatHistoryQuery;
import re.VirtualAgentControlChatHistoryFragment;

/* compiled from: ViewModelUtility.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ#\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00042\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\tJ\u0015\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lfz2/w;", "", "<init>", "()V", "", "Lwb/b$c;", "data", "Lre/pg0$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Ljava/util/List;", "Lwb/k1$d;", "Lwb/b$e;", "b", "", "format", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)Ljava/lang/String;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fz2.w */
/* loaded from: classes2.dex */
public final class C28643w {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: ViewModelUtility.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lfz2/w$a;", "", "<init>", "()V", "", UrlParamsAndKeys.originKey, UrlParamsAndKeys.destinationKey, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;)Z", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fz2.w$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final boolean m85340a(@NotNull String from, @NotNull String to4) {
            Intrinsics.checkNotNullParameter(from, "from");
            Intrinsics.checkNotNullParameter(to4, "to");
            return (from.length() == 0 || to4.length() == 0 || from.compareTo(to4) < 0) ? false : true;
        }

        public Companion() {
        }
    }

    @NotNull
    /* renamed from: a */
    public final List<VirtualAgentControlChatHistoryFragment.Message> m85337a(List<ActiveConversationQuery.Message> data) {
        if (data == null) {
            return C41063f.m123527n();
        }
        List<ActiveConversationQuery.Message> list = data;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (ActiveConversationQuery.Message message : list) {
            arrayList.add(new VirtualAgentControlChatHistoryFragment.Message(message.get__typename(), message.getVirtualAgentControlMessageSeparatorFragment(), message.getVirtualAgentControlInboundMessageGroupFragment(), message.getVirtualAgentControlOutboundMessageElementGroupFragment(), message.getVirtualAgentControlMessageLoaderFragment()));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: b */
    public final List<ActiveConversationQuery.Participant> m85338b(List<VacChatHistoryQuery.Participant> data) {
        if (data == null) {
            return C41063f.m123527n();
        }
        List<VacChatHistoryQuery.Participant> list = data;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (VacChatHistoryQuery.Participant participant : list) {
            String str = participant.get__typename();
            f50 participantType = participant.getParticipantType();
            String cpUserId = participant.getCpUserId();
            VacChatHistoryQuery.User user = participant.getUser();
            arrayList.add(new ActiveConversationQuery.Participant(participant.getId(), participantType, cpUserId, user != null ? new ActiveConversationQuery.User(user.getAvatarUrl(), user.getPreferredName()) : null, participant.getParticipantState(), str));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: c */
    public final String m85339c(@NotNull String format) {
        Intrinsics.checkNotNullParameter(format, "format");
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern(format);
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        String str = ZonedDateTime.now(zoneIdSystemDefault).toLocalDate().atStartOfDay(zoneIdSystemDefault).format(dateTimeFormatterOfPattern);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
