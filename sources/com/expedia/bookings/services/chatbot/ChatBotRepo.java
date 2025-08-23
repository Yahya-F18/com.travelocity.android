package com.expedia.bookings.services.chatbot;

import aw3.InterfaceC5604i;
import com.expedia.bookings.data.sdui.SDUIIntentArgument;
import com.expedia.bookings.platformfeatures.result.EGResult;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ChatBotRepo.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J)\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/services/chatbot/ChatBotRepo;", "", "", "Lcom/expedia/bookings/data/sdui/SDUIIntentArgument;", "intentArguments", "Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "", "chatBotConfig", "(Ljava/util/List;)Law3/i;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface ChatBotRepo {
    @NotNull
    InterfaceC5604i<EGResult<String>> chatBotConfig(@NotNull List<SDUIIntentArgument> intentArguments);
}
