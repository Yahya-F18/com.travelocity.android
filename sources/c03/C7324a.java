package c03;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import g03.C28688c;
import g03.InterfaceC28686a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AuthenticationMonitor.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\nR \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lc03/a;", "Lc03/b;", "<init>", "()V", "Lg03/a;", "state", "", "b", "(Lg03/a;)V", "Law3/e0;", "Law3/e0;", "_authStateFlow", "Law3/s0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Law3/s0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Law3/s0;", "authStateFlow", "universal-login_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: c03.a */
/* loaded from: classes13.dex */
public final class C7324a implements InterfaceC7325b {

    /* renamed from: a */
    @NotNull
    public static final C7324a f38014a = new C7324a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC5597e0<InterfaceC28686a> _authStateFlow;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC5625s0<InterfaceC28686a> authStateFlow;

    /* renamed from: d */
    public static final int f38017d;

    static {
        InterfaceC5597e0<InterfaceC28686a> interfaceC5597e0M25784a = C5629u0.m25784a(C28688c.f106453a);
        _authStateFlow = interfaceC5597e0M25784a;
        authStateFlow = interfaceC5597e0M25784a;
        f38017d = 8;
    }

    @Override // c03.InterfaceC7327d
    @NotNull
    /* renamed from: a */
    public InterfaceC5625s0<InterfaceC28686a> mo30882a() {
        return authStateFlow;
    }

    @Override // c03.InterfaceC7326c
    /* renamed from: b */
    public void mo30883b(@NotNull InterfaceC28686a state) {
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC5597e0<InterfaceC28686a> interfaceC5597e0 = _authStateFlow;
        if (Intrinsics.m123810e(interfaceC5597e0.getValue(), state)) {
            return;
        }
        interfaceC5597e0.setValue(state);
    }
}
