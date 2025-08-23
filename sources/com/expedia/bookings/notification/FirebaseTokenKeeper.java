package com.expedia.bookings.notification;

import com.expedia.bookings.server.ConnectivityListener;
import com.expedia.bookings.server.ConnectivityState;
import com.expedia.bookings.server.NetworkConnectivityDispatcher;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;

/* compiled from: FirebaseTokenKeeper.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R%\u0010\u0018\u001a\u0010\u0012\f\u0012\n \u0017*\u0004\u0018\u00010\u000b0\u000b0\u00168\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/notification/FirebaseTokenKeeper;", "Lcom/expedia/bookings/server/ConnectivityListener;", "Lcom/google/firebase/messaging/FirebaseMessaging;", "firebaseMessaging", "Lcom/expedia/bookings/server/NetworkConnectivityDispatcher;", "networkConnectivityDispatcher", "<init>", "(Lcom/google/firebase/messaging/FirebaseMessaging;Lcom/expedia/bookings/server/NetworkConnectivityDispatcher;)V", "", "refreshToken", "()V", "", "newToken", "setLatestToken", "(Ljava/lang/String;)V", "getTokenValue", "()Ljava/lang/String;", "Lcom/expedia/bookings/server/ConnectivityState;", "state", "networkConnectivityChange", "(Lcom/expedia/bookings/server/ConnectivityState;)V", "Lcom/google/firebase/messaging/FirebaseMessaging;", "Lvt3/a;", "kotlin.jvm.PlatformType", "token", "Lvt3/a;", "getToken", "()Lvt3/a;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class FirebaseTokenKeeper implements ConnectivityListener {
    public static final int $stable = 8;

    @NotNull
    private final FirebaseMessaging firebaseMessaging;

    @NotNull
    private final C78331a<String> token;

    public FirebaseTokenKeeper(@NotNull FirebaseMessaging firebaseMessaging, @NotNull NetworkConnectivityDispatcher networkConnectivityDispatcher) {
        Intrinsics.checkNotNullParameter(firebaseMessaging, "firebaseMessaging");
        Intrinsics.checkNotNullParameter(networkConnectivityDispatcher, "networkConnectivityDispatcher");
        this.firebaseMessaging = firebaseMessaging;
        C78331a<String> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.token = c78331aM246046c;
        networkConnectivityDispatcher.addListener(this);
    }

    private final void refreshToken() {
        Task<String> taskM53383t = this.firebaseMessaging.m53383t();
        final Function1 function1 = new Function1() { // from class: com.expedia.bookings.notification.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FirebaseTokenKeeper.refreshToken$lambda$0(this.f48930d, (String) obj);
            }
        };
        taskM53383t.addOnSuccessListener(new OnSuccessListener() { // from class: com.expedia.bookings.notification.m
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                function1.invoke(obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit refreshToken$lambda$0(FirebaseTokenKeeper firebaseTokenKeeper, String str) {
        firebaseTokenKeeper.token.onNext(str);
        return Unit.f159932a;
    }

    @NotNull
    public final C78331a<String> getToken() {
        return this.token;
    }

    public final String getTokenValue() {
        return this.token.m246049e();
    }

    @Override // com.expedia.bookings.server.ConnectivityListener
    public void networkConnectivityChange(@NotNull ConnectivityState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state == ConnectivityState.ONLINE) {
            refreshToken();
        } else {
            this.token.onNext("");
        }
    }

    public final void setLatestToken(@NotNull String newToken) {
        Intrinsics.checkNotNullParameter(newToken, "newToken");
        this.token.onNext(newToken);
    }
}
