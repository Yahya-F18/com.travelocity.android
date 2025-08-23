package com.expedia.bookings.deviceRegistry;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.firebase.messaging.FirebaseMessaging;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.C84106p;
import xv3.InterfaceC84098n;

/* compiled from: FirebasePushTokenService.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/deviceRegistry/FirebasePushTokenService;", "Lcom/expedia/bookings/deviceRegistry/PushTokenService;", "messaging", "Lcom/google/firebase/messaging/FirebaseMessaging;", "<init>", "(Lcom/google/firebase/messaging/FirebaseMessaging;)V", "fetchToken", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteToken", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class FirebasePushTokenService implements PushTokenService {
    public static final int $stable = 8;

    @NotNull
    private final FirebaseMessaging messaging;

    public FirebasePushTokenService(@NotNull FirebaseMessaging messaging) {
        Intrinsics.checkNotNullParameter(messaging, "messaging");
        this.messaging = messaging;
    }

    @Override // com.expedia.bookings.deviceRegistry.PushTokenService
    public Object deleteToken(@NotNull Continuation<? super Unit> continuation) {
        final C84106p c84106p = new C84106p(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation), 1);
        c84106p.m264689B();
        this.messaging.m53379n().addOnSuccessListener(new C11163x2b36e4d5(new Function1<Void, Unit>() { // from class: com.expedia.bookings.deviceRegistry.FirebasePushTokenService$deleteToken$2$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Void r14) {
                invoke2(r14);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Void r14) {
                InterfaceC84098n<Unit> interfaceC84098n = c84106p;
                Result.Companion companion = Result.INSTANCE;
                interfaceC84098n.resumeWith(Result.m122974b(Unit.f159932a));
            }
        })).addOnFailureListener(new OnFailureListener() { // from class: com.expedia.bookings.deviceRegistry.FirebasePushTokenService$deleteToken$2$2
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception it) {
                Intrinsics.checkNotNullParameter(it, "it");
                InterfaceC84098n<Unit> interfaceC84098n = c84106p;
                Result.Companion companion = Result.INSTANCE;
                interfaceC84098n.resumeWith(Result.m122974b(ResultKt.m122983a(it)));
            }
        });
        Object objM264711u = c84106p.m264711u();
        if (objM264711u == C23268a.m68194g()) {
            DebugProbesKt.c(continuation);
        }
        return objM264711u == C23268a.m68194g() ? objM264711u : Unit.f159932a;
    }

    @Override // com.expedia.bookings.deviceRegistry.PushTokenService
    public Object fetchToken(@NotNull Continuation<? super String> continuation) {
        final C84106p c84106p = new C84106p(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation), 1);
        c84106p.m264689B();
        this.messaging.m53383t().addOnSuccessListener(new C11163x2b36e4d5(new Function1<String, Unit>() { // from class: com.expedia.bookings.deviceRegistry.FirebasePushTokenService$fetchToken$2$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                c84106p.resumeWith(Result.m122974b(str));
            }
        })).addOnFailureListener(new OnFailureListener() { // from class: com.expedia.bookings.deviceRegistry.FirebasePushTokenService$fetchToken$2$2
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception it) {
                Intrinsics.checkNotNullParameter(it, "it");
                InterfaceC84098n<String> interfaceC84098n = c84106p;
                Result.Companion companion = Result.INSTANCE;
                interfaceC84098n.resumeWith(Result.m122974b(ResultKt.m122983a(it)));
            }
        });
        Object objM264711u = c84106p.m264711u();
        if (objM264711u == C23268a.m68194g()) {
            DebugProbesKt.c(continuation);
        }
        return objM264711u;
    }
}
