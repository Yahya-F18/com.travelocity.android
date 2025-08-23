package rg3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gg3.InterfaceC29957b;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DiscoverTabOfflineOrderProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lrg3/c;", "Lrg3/b;", "Lgg3/b;", "headingItem", "offlineErrorItem", "<init>", "(Lgg3/b;Lgg3/b;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "Lgg3/b;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "arrangement", "discover_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rg3.c */
/* loaded from: classes6.dex */
public final class C65415c implements InterfaceC65414b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC29957b headingItem;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC29957b offlineErrorItem;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceC29957b> arrangement;

    public C65415c(@NotNull InterfaceC29957b headingItem, @NotNull InterfaceC29957b offlineErrorItem) {
        Intrinsics.checkNotNullParameter(headingItem, "headingItem");
        Intrinsics.checkNotNullParameter(offlineErrorItem, "offlineErrorItem");
        this.headingItem = headingItem;
        this.offlineErrorItem = offlineErrorItem;
        this.arrangement = C41063f.m123530q(headingItem, offlineErrorItem);
    }

    @Override // rg3.InterfaceC65414b
    @NotNull
    /* renamed from: a */
    public List<InterfaceC29957b> mo204665a() {
        return this.arrangement;
    }
}
