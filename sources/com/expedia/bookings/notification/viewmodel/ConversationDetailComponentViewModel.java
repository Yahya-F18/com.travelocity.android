package com.expedia.bookings.notification.viewmodel;

import androidx.view.AbstractC4086d1;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConversationDetailComponentViewModel.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\f\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/notification/viewmodel/ConversationDetailComponentViewModel;", "Landroidx/lifecycle/d1;", "<init>", "()V", "", "author", "authorChannel", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "sentDateTime", "Lkotlin/Function0;", "", "onSuccess", "markAsSeen", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public abstract class ConversationDetailComponentViewModel extends AbstractC4086d1 {
    public static final int $stable = 0;

    public abstract void markAsSeen(String author, String authorChannel, @NotNull String conversationId, String sentDateTime, @NotNull Function0<Unit> onSuccess);
}
