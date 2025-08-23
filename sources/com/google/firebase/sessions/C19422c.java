package com.google.firebase.sessions;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.firebase.C19306c;
import com.google.firebase.C19326k;
import java.util.Locale;
import java.util.UUID;
import jp3.InterfaceC37775h0;
import jp3.SessionDetails;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;

/* compiled from: SessionGenerator.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\t\b\u0000\u0018\u0000 \u001c2\u00020\u0001:\u0001\rB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000fR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R$\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\t8\u0006@BX\u0086.¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0011\u0010\u000b¨\u0006\u001d"}, m122960d2 = {"Lcom/google/firebase/sessions/c;", "", "Ljp3/h0;", "timeProvider", "Lkotlin/Function0;", "Ljava/util/UUID;", "uuidGenerator", "<init>", "(Ljp3/h0;Lkotlin/jvm/functions/Function0;)V", "Ljp3/y;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljp3/y;", "", "b", "()Ljava/lang/String;", "Ljp3/h0;", "Lkotlin/jvm/functions/Function0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "firstSessionId", "", "d", "I", "sessionIndex", "<set-?>", "e", "Ljp3/y;", "currentSession", PhoneLaunchActivity.TAG, "com.google.firebase-firebase-sessions"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: com.google.firebase.sessions.c */
/* loaded from: classes10.dex */
public final class C19422c {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC37775h0 timeProvider;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function0<UUID> uuidGenerator;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String firstSessionId;

    /* renamed from: d, reason: from kotlin metadata */
    public int sessionIndex;

    /* renamed from: e, reason: from kotlin metadata */
    public SessionDetails currentSession;

    /* compiled from: SessionGenerator.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: com.google.firebase.sessions.c$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<UUID> {

        /* renamed from: d */
        public static final a f64226d = new a();

        public a() {
            super(0, UUID.class, "randomUUID", "randomUUID()Ljava/util/UUID;", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final UUID invoke() {
            return UUID.randomUUID();
        }
    }

    /* compiled from: SessionGenerator.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m122960d2 = {"Lcom/google/firebase/sessions/c$b;", "", "<init>", "()V", "Lcom/google/firebase/sessions/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/firebase/sessions/c;", "instance", "com.google.firebase-firebase-sessions"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: com.google.firebase.sessions.c$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C19422c m53883a() {
            Object objM53255j = C19326k.m53344a(C19306c.f63828a).m53255j(C19422c.class);
            Intrinsics.checkNotNullExpressionValue(objM53255j, "Firebase.app[SessionGenerator::class.java]");
            return (C19422c) objM53255j;
        }

        public Companion() {
        }
    }

    public C19422c(@NotNull InterfaceC37775h0 timeProvider, @NotNull Function0<UUID> uuidGenerator) {
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(uuidGenerator, "uuidGenerator");
        this.timeProvider = timeProvider;
        this.uuidGenerator = uuidGenerator;
        this.firstSessionId = m53880b();
        this.sessionIndex = -1;
    }

    @NotNull
    /* renamed from: a */
    public final SessionDetails m53879a() {
        int i14 = this.sessionIndex + 1;
        this.sessionIndex = i14;
        this.currentSession = new SessionDetails(i14 == 0 ? this.firstSessionId : m53880b(), this.firstSessionId, this.sessionIndex, this.timeProvider.mo113145a());
        return m53881c();
    }

    /* renamed from: b */
    public final String m53880b() {
        String string = this.uuidGenerator.invoke().toString();
        Intrinsics.checkNotNullExpressionValue(string, "uuidGenerator().toString()");
        String lowerCase = C41405k.m130407J(string, FlightsConstants.MINUS_OPERATOR, "", false, 4, null).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return lowerCase;
    }

    @NotNull
    /* renamed from: c */
    public final SessionDetails m53881c() {
        SessionDetails sessionDetails = this.currentSession;
        if (sessionDetails != null) {
            return sessionDetails;
        }
        Intrinsics.m123828w("currentSession");
        return null;
    }

    public /* synthetic */ C19422c(InterfaceC37775h0 interfaceC37775h0, Function0 function0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC37775h0, (i14 & 2) != 0 ? a.f64226d : function0);
    }
}
