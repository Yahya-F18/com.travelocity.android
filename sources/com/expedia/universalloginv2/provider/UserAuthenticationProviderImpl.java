package com.expedia.universalloginv2.provider;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: UserAuthenticationProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/universalloginv2/provider/UserAuthenticationProviderImpl;", "Lcom/expedia/universalloginv2/provider/UserAuthenticationProvider;", "<init>", "()V", "Law3/s0;", "Lcom/expedia/universalloginv2/provider/UserAuthenticationState;", "authenticationState", "()Law3/s0;", "newState", "", "updateAuthenticationState", "(Lcom/expedia/universalloginv2/provider/UserAuthenticationState;)V", "Law3/e0;", "authenticationDataFlow", "Law3/e0;", "universalloginv2_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class UserAuthenticationProviderImpl implements UserAuthenticationProvider {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<UserAuthenticationState> authenticationDataFlow = C5629u0.m25784a(null);

    @Override // com.expedia.universalloginv2.provider.UserAuthenticationProvider
    @NotNull
    public InterfaceC5625s0<UserAuthenticationState> authenticationState() {
        return this.authenticationDataFlow;
    }

    @Override // com.expedia.universalloginv2.provider.UserAuthenticationProvider
    public void updateAuthenticationState(UserAuthenticationState newState) {
        this.authenticationDataFlow.setValue(newState);
    }
}
