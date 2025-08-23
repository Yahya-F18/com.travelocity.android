package com.expedia.bookings.dagger;

import com.expedia.profile.account.DebugActionHandler;
import com.expedia.profile.account.DebugActionHandlerNoOp;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41081x;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tm.UniversalProfileDashboardMessagingCard;

/* compiled from: AccountDebugModule.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/dagger/AccountDebugModule;", "", "<init>", "()V", "Lcom/expedia/profile/account/DebugActionHandlerNoOp;", "noOp", "Lcom/expedia/profile/account/DebugActionHandler;", "provideDebugActionHandler", "(Lcom/expedia/profile/account/DebugActionHandlerNoOp;)Lcom/expedia/profile/account/DebugActionHandler;", "", "Ltm/o5;", "provideSomeStrings", "()Ljava/util/Set;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class AccountDebugModule {
    public static final int $stable = 0;

    @NotNull
    public final DebugActionHandler provideDebugActionHandler(@NotNull DebugActionHandlerNoOp noOp) {
        Intrinsics.checkNotNullParameter(noOp, "noOp");
        return noOp;
    }

    @NotNull
    public final Set<UniversalProfileDashboardMessagingCard> provideSomeStrings() {
        return C41081x.m123629e();
    }
}
