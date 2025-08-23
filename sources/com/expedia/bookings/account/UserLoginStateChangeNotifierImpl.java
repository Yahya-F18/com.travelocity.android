package com.expedia.bookings.account;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import ws3.AbstractC80849q;

/* compiled from: UserLoginStateChangeNotifier.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/account/UserLoginStateChangeNotifierImpl;", "Lcom/expedia/bookings/account/UserLoginStateChangeNotifier;", "<init>", "()V", "", "isLoggedIn", "", "notifyStateChange", "(Z)V", "Lvt3/b;", "_userLoginStateChanged", "Lvt3/b;", "Lws3/q;", "getUserLoginStateChanged", "()Lws3/q;", "userLoginStateChanged", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UserLoginStateChangeNotifierImpl implements UserLoginStateChangeNotifier {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<Boolean> _userLoginStateChanged;

    public UserLoginStateChangeNotifierImpl() {
        C78332b<Boolean> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this._userLoginStateChanged = c78332bM246056c;
    }

    @Override // com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener
    @NotNull
    public AbstractC80849q<Boolean> getUserLoginStateChanged() {
        AbstractC80849q<Boolean> abstractC80849qDistinctUntilChanged = this._userLoginStateChanged.distinctUntilChanged();
        Intrinsics.checkNotNullExpressionValue(abstractC80849qDistinctUntilChanged, "distinctUntilChanged(...)");
        return abstractC80849qDistinctUntilChanged;
    }

    @Override // com.expedia.bookings.account.UserLoginStateChangeNotifier
    public void notifyStateChange(boolean isLoggedIn) {
        this._userLoginStateChanged.onNext(Boolean.valueOf(isLoggedIn));
    }
}
