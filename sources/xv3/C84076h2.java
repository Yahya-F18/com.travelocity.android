package xv3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cw3.C20875c0;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;

/* compiled from: JobSupport.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0001\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0017\u0010\u0003\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0002\"\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006\"\u0014\u0010\t\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006\"\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0006\"\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0006\"\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006\"\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\"\u0014\u0010\u0014\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0012¨\u0006\u0015"}, m122960d2 = {"", "g", "(Ljava/lang/Object;)Ljava/lang/Object;", "h", "Lcw3/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcw3/c0;", "COMPLETING_ALREADY", "b", "COMPLETING_WAITING_CHILDREN", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "COMPLETING_RETRY", "d", "TOO_LATE_TO_CANCEL", "e", "SEALED", "Lxv3/j1;", PhoneLaunchActivity.TAG, "Lxv3/j1;", "EMPTY_NEW", "EMPTY_ACTIVE", "kotlinx-coroutines-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xv3.h2 */
/* loaded from: classes11.dex */
public final class C84076h2 {

    /* renamed from: a */
    @NotNull
    public static final C20875c0 f346762a = new C20875c0("COMPLETING_ALREADY");

    /* renamed from: b */
    @JvmField
    @NotNull
    public static final C20875c0 f346763b = new C20875c0("COMPLETING_WAITING_CHILDREN");

    /* renamed from: c */
    @NotNull
    public static final C20875c0 f346764c = new C20875c0("COMPLETING_RETRY");

    /* renamed from: d */
    @NotNull
    public static final C20875c0 f346765d = new C20875c0("TOO_LATE_TO_CANCEL");

    /* renamed from: e */
    @NotNull
    public static final C20875c0 f346766e = new C20875c0("SEALED");

    /* renamed from: f */
    @NotNull
    public static final C84084j1 f346767f = new C84084j1(false);

    /* renamed from: g */
    @NotNull
    public static final C84084j1 f346768g = new C84084j1(true);

    /* renamed from: g */
    public static final Object m264597g(Object obj) {
        return obj instanceof InterfaceC84136w1 ? new C84140x1((InterfaceC84136w1) obj) : obj;
    }

    /* renamed from: h */
    public static final Object m264598h(Object obj) {
        InterfaceC84136w1 interfaceC84136w1;
        C84140x1 c84140x1 = obj instanceof C84140x1 ? (C84140x1) obj : null;
        return (c84140x1 == null || (interfaceC84136w1 = c84140x1.state) == null) ? obj : interfaceC84136w1;
    }
}
