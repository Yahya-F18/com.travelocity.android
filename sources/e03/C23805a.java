package e03;

import b23.C5901h;
import c03.InterfaceC7326c;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import g03.C28687b;
import g03.C28688c;
import i03.C33463a;
import i03.C33464b;
import i03.C33465c;
import i03.C33466d;
import i03.EnumC33468f;
import i03.InterfaceC33469g;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import n03.C53529c;
import n03.C53530d;
import n03.C53531e;
import n03.InterfaceC53528b;
import o03.SessionAction;
import org.jetbrains.annotations.NotNull;
import r03.C63535h;
import t03.ULUserSession;
import v03.C77013s;
import v03.InterfaceC77012r;
import z03.InterfaceC86436a;

/* compiled from: EventsMediator.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0012J\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u000eR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0019R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u001eR#\u0010%\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!0 8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\"\u001a\u0004\b#\u0010$¨\u0006&"}, m122960d2 = {"Le03/a;", "Le03/c;", "Lv03/r;", "telemetryProvider", "Lz03/a;", "storageRepository", "Lc03/c;", "authenticationMonitor", "<init>", "(Lv03/r;Lz03/a;Lc03/c;)V", "Ln03/b;", "networkEvent", "", "b", "(Ln03/b;)V", "Li03/g;", "storageEvent", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Li03/g;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "()V", "d", "e", "Lv03/r;", "Lz03/a;", "Lc03/c;", "getAuthenticationMonitor$universal_login_release", "()Lc03/c;", "", "Z", "networkSucceeded", "", "", "Ljava/util/Map;", "getCookieOperations", "()Ljava/util/Map;", "cookieOperations", "universal-login_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: e03.a */
/* loaded from: classes17.dex */
public final class C23805a implements InterfaceC23807c {

    /* renamed from: a, reason: from kotlin metadata */
    public final InterfaceC77012r telemetryProvider;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC86436a storageRepository;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC7326c authenticationMonitor;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean networkSucceeded;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Map<String, String> cookieOperations;

    public C23805a(InterfaceC77012r interfaceC77012r, @NotNull InterfaceC86436a storageRepository, @NotNull InterfaceC7326c authenticationMonitor) {
        Intrinsics.checkNotNullParameter(storageRepository, "storageRepository");
        Intrinsics.checkNotNullParameter(authenticationMonitor, "authenticationMonitor");
        this.telemetryProvider = interfaceC77012r;
        this.storageRepository = storageRepository;
        this.authenticationMonitor = authenticationMonitor;
        this.cookieOperations = new LinkedHashMap();
        storageRepository.mo271219a(this);
        storageRepository.mo271222d();
    }

    @Override // i03.InterfaceC33467e
    /* renamed from: a */
    public void mo69935a(@NotNull InterfaceC33469g storageEvent) {
        Intrinsics.checkNotNullParameter(storageEvent, "storageEvent");
        m69938d(storageEvent);
    }

    @Override // n03.InterfaceC53527a
    /* renamed from: b */
    public void mo69936b(@NotNull InterfaceC53528b networkEvent) {
        Intrinsics.checkNotNullParameter(networkEvent, "networkEvent");
        m69939e(networkEvent);
        if (!(networkEvent instanceof C53530d)) {
            if (networkEvent instanceof C53529c) {
                this.storageRepository.mo271223e(((C53529c) networkEvent).getSession(), false);
                return;
            } else {
                if (networkEvent instanceof C53531e) {
                    this.networkSucceeded = true;
                    this.storageRepository.mo271220b();
                    return;
                }
                return;
            }
        }
        this.networkSucceeded = true;
        C28687b c28687b = C28687b.f106446a;
        C53530d c53530d = (C53530d) networkEvent;
        c28687b.m85445j(c53530d.getSuccessType());
        c28687b.m85442g(c53530d.getLoginScenarioType());
        c28687b.m85441f(c53530d.getDestinationUri());
        c28687b.m85444i(c53530d.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String());
        c28687b.m85443h(c53530d.getMembershipInfo());
        m69940f();
        this.authenticationMonitor.mo30883b(c28687b);
    }

    @Override // i03.InterfaceC33467e
    /* renamed from: c */
    public void mo69937c(@NotNull InterfaceC33469g storageEvent) {
        Intrinsics.checkNotNullParameter(storageEvent, "storageEvent");
        m69938d(storageEvent);
        if (storageEvent instanceof C33464b) {
            C28687b c28687b = C28687b.f106446a;
            c28687b.m85445j(((C33464b) storageEvent).m99205a());
            this.authenticationMonitor.mo30883b(c28687b);
            m69940f();
            return;
        }
        if (storageEvent == EnumC33468f.f126332e) {
            this.authenticationMonitor.mo30883b(C28688c.f106453a);
            return;
        }
        if (storageEvent instanceof C33465c) {
            this.authenticationMonitor.mo30883b(C28687b.f106446a);
            return;
        }
        if (storageEvent instanceof C33466d) {
            this.authenticationMonitor.mo30883b(C28688c.f106453a);
            return;
        }
        if (storageEvent instanceof C33463a) {
            this.authenticationMonitor.mo30883b(C28688c.f106453a);
        } else if (storageEvent == EnumC33468f.f126333f && this.networkSucceeded) {
            this.authenticationMonitor.mo30883b(C28688c.f106453a);
        }
    }

    /* renamed from: d */
    public final void m69938d(InterfaceC33469g storageEvent) {
        InterfaceC77012r interfaceC77012r;
        if (!(storageEvent instanceof EnumC33468f) || (interfaceC77012r = this.telemetryProvider) == null) {
            return;
        }
        C77013s.m241398a(interfaceC77012r, EnumC33468f.m99208i((EnumC33468f) storageEvent, null, 1, null));
    }

    /* renamed from: e */
    public final void m69939e(InterfaceC53528b networkEvent) {
        if (!(networkEvent instanceof C53529c)) {
            if (networkEvent instanceof C53531e) {
                Map<String, String> map = this.cookieOperations;
                map.put("Event " + map.size(), "Delete sessions");
                return;
            }
            return;
        }
        Map<String, String> map2 = this.cookieOperations;
        map2.put("Event " + map2.size(), "SaveSession " + C23806b.m69941a(((C53529c) networkEvent).getSession().m223036a()));
    }

    /* renamed from: f */
    public final void m69940f() {
        InterfaceC77012r interfaceC77012r;
        List<SessionAction.Session> listM223036a;
        ULUserSession uLUserSessionMo271221c = this.storageRepository.mo271221c();
        List listM197865f = null;
        if (uLUserSessionMo271221c != null && (listM223036a = uLUserSessionMo271221c.m223036a()) != null) {
            listM197865f = C63535h.m197865f(listM223036a, null, 1, null);
        }
        List list = listM197865f;
        if ((list == null || list.isEmpty()) && (interfaceC77012r = this.telemetryProvider) != null) {
            C77013s.m241398a(interfaceC77012r, new C5901h(C41077t.m123595o(TuplesKt.m122991a("cookieOperations", CollectionsKt.m123302E0(this.cookieOperations.entrySet(), " | ", null, null, 0, null, null, 62, null)))));
        }
    }
}
