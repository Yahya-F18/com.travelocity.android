package com.expedia.profile.personalinfo;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: NativeActionHandler.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/profile/personalinfo/NativeActionHandler;", "", "handle", "", "action", "Lcom/expedia/profile/personalinfo/NativeAction;", "(Lcom/expedia/profile/personalinfo/NativeAction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface NativeActionHandler {
    Object handle(@NotNull NativeAction nativeAction, @NotNull Continuation<? super Unit> continuation);
}
