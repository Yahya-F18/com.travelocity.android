package com.expedia.bookings.account;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import ws3.AbstractC80849q;

/* compiled from: UserLoginClosedNotifier.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/account/UserLoginClosedNotifierImpl;", "Lcom/expedia/bookings/account/UserLoginClosedNotifier;", "<init>", "()V", "", "notifyClosed", "Lvt3/b;", "_closed", "Lvt3/b;", "Lws3/q;", "closed", "Lws3/q;", "getClosed", "()Lws3/q;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UserLoginClosedNotifierImpl implements UserLoginClosedNotifier {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<Unit> _closed;

    @NotNull
    private final AbstractC80849q<Unit> closed;

    public UserLoginClosedNotifierImpl() {
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this._closed = c78332bM246056c;
        this.closed = c78332bM246056c;
    }

    @Override // com.expedia.bookings.platformfeatures.user.UserLoginClosedListener
    @NotNull
    public AbstractC80849q<Unit> getClosed() {
        return this.closed;
    }

    @Override // com.expedia.bookings.account.UserLoginClosedNotifier
    public void notifyClosed() {
        this._closed.onNext(Unit.f159932a);
    }
}
