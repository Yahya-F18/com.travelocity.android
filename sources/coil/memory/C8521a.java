package coil.memory;

import android.graphics.Bitmap;
import coil.memory.MemoryCache;
import com.expedia.bookings.utils.BranchConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p615t9.C71903a;

/* compiled from: StrongMemoryCache.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ3\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcoil/memory/a;", "Lcoil/memory/g;", "Lcoil/memory/h;", "weakMemoryCache", "<init>", "(Lcoil/memory/h;)V", "Lcoil/memory/MemoryCache$Key;", Element.JSON_PROPERTY_KEY, "Lcoil/memory/MemoryCache$b;", "b", "(Lcoil/memory/MemoryCache$Key;)Lcoil/memory/MemoryCache$b;", "Landroid/graphics/Bitmap;", "bitmap", "", "", "", "extras", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lcoil/memory/MemoryCache$Key;Landroid/graphics/Bitmap;Ljava/util/Map;)V", "", BranchConstants.BRANCH_EVENT_LEVEL, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)V", "Lcoil/memory/h;", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: coil.memory.a */
/* loaded from: classes12.dex */
public final class C8521a implements InterfaceC8527g {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC8528h weakMemoryCache;

    public C8521a(@NotNull InterfaceC8528h interfaceC8528h) {
        this.weakMemoryCache = interfaceC8528h;
    }

    @Override // coil.memory.InterfaceC8527g
    /* renamed from: b */
    public MemoryCache.Value mo34619b(@NotNull MemoryCache.Key key) {
        return null;
    }

    @Override // coil.memory.InterfaceC8527g
    /* renamed from: c */
    public void mo34620c(@NotNull MemoryCache.Key key, @NotNull Bitmap bitmap, @NotNull Map<String, ? extends Object> extras) {
        this.weakMemoryCache.mo34623c(key, bitmap, extras, C71903a.m224426a(bitmap));
    }

    @Override // coil.memory.InterfaceC8527g
    /* renamed from: a */
    public void mo34618a(int level) {
    }
}
