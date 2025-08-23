package com.google.firebase.sessions;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.firebase.C19306c;
import com.google.firebase.C19326k;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SessionDatastore.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b`\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/google/firebase/sessions/a;", "", "", "sessionId", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)V", "b", "()Ljava/lang/String;", "com.google.firebase-firebase-sessions"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: com.google.firebase.sessions.a */
/* loaded from: classes10.dex */
public interface InterfaceC19420a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f64217a;

    /* compiled from: SessionDatastore.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m122960d2 = {"Lcom/google/firebase/sessions/a$a;", "", "<init>", "()V", "Lcom/google/firebase/sessions/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/firebase/sessions/a;", "instance", "com.google.firebase-firebase-sessions"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: com.google.firebase.sessions.a$a, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f64217a = new Companion();

        @NotNull
        /* renamed from: a */
        public final InterfaceC19420a m53876a() {
            Object objM53255j = C19326k.m53344a(C19306c.f63828a).m53255j(InterfaceC19420a.class);
            Intrinsics.checkNotNullExpressionValue(objM53255j, "Firebase.app[SessionDatastore::class.java]");
            return (InterfaceC19420a) objM53255j;
        }
    }

    /* renamed from: a */
    void mo53874a(@NotNull String sessionId);

    /* renamed from: b */
    String mo53875b();
}
