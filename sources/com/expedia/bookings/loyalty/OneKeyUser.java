package com.expedia.bookings.loyalty;

import aw3.InterfaceC5604i;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: OneKeyUser.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H¦@¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/loyalty/OneKeyUser;", "", "Lkotlin/Result;", "", "fetchOneKeyUserData-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchOneKeyUserData", "Law3/i;", "isUserOneKey", "()Law3/i;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface OneKeyUser {
    /* renamed from: fetchOneKeyUserData-IoAF18A, reason: not valid java name */
    Object mo279880fetchOneKeyUserDataIoAF18A(@NotNull Continuation<? super Result<Boolean>> continuation);

    @NotNull
    InterfaceC5604i<Boolean> isUserOneKey();
}
