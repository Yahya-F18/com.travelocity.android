package coil.memory;

import coil.memory.MemoryCache;
import com.expedia.bookings.utils.BranchConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p615t9.C71905c;

/* compiled from: RealMemoryCache.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\nH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcoil/memory/d;", "Lcoil/memory/MemoryCache;", "Lcoil/memory/g;", "strongMemoryCache", "Lcoil/memory/h;", "weakMemoryCache", "<init>", "(Lcoil/memory/g;Lcoil/memory/h;)V", "Lcoil/memory/MemoryCache$Key;", Element.JSON_PROPERTY_KEY, "Lcoil/memory/MemoryCache$b;", "b", "(Lcoil/memory/MemoryCache$Key;)Lcoil/memory/MemoryCache$b;", "value", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lcoil/memory/MemoryCache$Key;Lcoil/memory/MemoryCache$b;)V", "", BranchConstants.BRANCH_EVENT_LEVEL, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)V", "Lcoil/memory/g;", "Lcoil/memory/h;", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: coil.memory.d */
/* loaded from: classes12.dex */
public final class C8524d implements MemoryCache {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC8527g strongMemoryCache;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC8528h weakMemoryCache;

    public C8524d(@NotNull InterfaceC8527g interfaceC8527g, @NotNull InterfaceC8528h interfaceC8528h) {
        this.strongMemoryCache = interfaceC8527g;
        this.weakMemoryCache = interfaceC8528h;
    }

    @Override // coil.memory.MemoryCache
    /* renamed from: a */
    public void mo34607a(int level) {
        this.strongMemoryCache.mo34618a(level);
        this.weakMemoryCache.mo34621a(level);
    }

    @Override // coil.memory.MemoryCache
    /* renamed from: b */
    public MemoryCache.Value mo34608b(@NotNull MemoryCache.Key key) {
        MemoryCache.Value valueMo34619b = this.strongMemoryCache.mo34619b(key);
        return valueMo34619b == null ? this.weakMemoryCache.mo34622b(key) : valueMo34619b;
    }

    @Override // coil.memory.MemoryCache
    /* renamed from: c */
    public void mo34609c(@NotNull MemoryCache.Key key, @NotNull MemoryCache.Value value) {
        this.strongMemoryCache.mo34620c(MemoryCache.Key.m34610b(key, null, C71905c.m224433b(key.m34612c()), 1, null), value.getBitmap(), C71905c.m224433b(value.m34617b()));
    }
}
