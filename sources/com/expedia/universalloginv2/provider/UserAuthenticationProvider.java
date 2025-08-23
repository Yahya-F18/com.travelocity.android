package com.expedia.universalloginv2.provider;

import aw3.InterfaceC5625s0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: UserAuthenticationProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/universalloginv2/provider/UserAuthenticationProvider;", "", "Law3/s0;", "Lcom/expedia/universalloginv2/provider/UserAuthenticationState;", "authenticationState", "()Law3/s0;", "newState", "", "updateAuthenticationState", "(Lcom/expedia/universalloginv2/provider/UserAuthenticationState;)V", "universalloginv2_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface UserAuthenticationProvider {
    @NotNull
    InterfaceC5625s0<UserAuthenticationState> authenticationState();

    void updateAuthenticationState(UserAuthenticationState newState);
}
