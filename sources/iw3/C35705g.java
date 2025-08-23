package iw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cw3.C20875c0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: Mutex.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\"\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006\"\u0014\u0010\t\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\n"}, m122960d2 = {"", "locked", "Liw3/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Z)Liw3/a;", "Lcw3/c0;", "Lcw3/c0;", "NO_OWNER", "b", "ON_LOCK_ALREADY_LOCKED_BY_OWNER", "kotlinx-coroutines-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: iw3.g */
/* loaded from: classes11.dex */
public final class C35705g {

    /* renamed from: a */
    @NotNull
    public static final C20875c0 f136689a = new C20875c0("NO_OWNER");

    /* renamed from: b */
    @NotNull
    public static final C20875c0 f136690b = new C20875c0("ALREADY_LOCKED_BY_OWNER");

    @NotNull
    /* renamed from: a */
    public static final InterfaceC35699a m106816a(boolean z14) {
        return new C35704f(z14);
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC35699a m106817b(boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        return m106816a(z14);
    }
}
