package xv3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cw3.C20901r;
import gw3.C30982c;
import gw3.ExecutorC30981b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: Dispatchers.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR \u0010\u000e\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\f\u0010\bR\u001a\u0010\u0012\u001a\u00020\u000f8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0011\u0010\u0003\u001a\u0004\b\u000b\u0010\u0010R\u001a\u0010\u0014\u001a\u00020\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0013\u0010\u0003\u001a\u0004\b\u0005\u0010\b¨\u0006\u0015"}, m122960d2 = {"Lxv3/e1;", "", "<init>", "()V", "Lxv3/k0;", "b", "Lxv3/k0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lxv3/k0;", "getDefault$annotations", "Default", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "getUnconfined$annotations", "Unconfined", "Lxv3/k2;", "()Lxv3/k2;", "getMain$annotations", "Main", "getIO$annotations", "IO", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xv3.e1 */
/* loaded from: classes11.dex */
public final class C84060e1 {

    /* renamed from: a */
    @NotNull
    public static final C84060e1 f346727a = new C84060e1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final AbstractC84087k0 Default = C30982c.f115936k;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final AbstractC84087k0 Unconfined = C84052c3.f346715e;

    @NotNull
    /* renamed from: a */
    public static final AbstractC84087k0 m264494a() {
        return Default;
    }

    @NotNull
    /* renamed from: b */
    public static final AbstractC84087k0 m264495b() {
        return ExecutorC30981b.f115934f;
    }

    @NotNull
    /* renamed from: c */
    public static final AbstractC84089k2 m264496c() {
        return C20901r.dispatcher;
    }

    @NotNull
    /* renamed from: d */
    public static final AbstractC84087k0 m264497d() {
        return Unconfined;
    }
}
