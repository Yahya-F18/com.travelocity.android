package com.expedia.p125lx.infosite.redemption.viewmodel;

import com.expedia.p125lx.infosite.data.DistanceIconObject;
import com.expedia.p125lx.infosite.redemption.data.LXRedemptionAddress;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: LXRedemptionLocationPopUpViewModel.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R1\u0010\b\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0006 \u0007*\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u00050\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR1\u0010\r\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\f \u0007*\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00050\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\t\u001a\u0004\b\u000e\u0010\u000bR%\u0010\u0010\u001a\u0010\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u000f0\u000f0\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\t\u001a\u0004\b\u0011\u0010\u000b¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/lx/infosite/redemption/viewmodel/LXRedemptionLocationPopUpViewModel;", "", "<init>", "()V", "Lvt3/b;", "", "Lcom/expedia/lx/infosite/redemption/data/LXRedemptionAddress;", "kotlin.jvm.PlatformType", "redemptionLocationStream", "Lvt3/b;", "getRedemptionLocationStream", "()Lvt3/b;", "", "addressStream", "getAddressStream", "Lcom/expedia/lx/infosite/data/DistanceIconObject;", "distanceDataStream", "getDistanceDataStream", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LXRedemptionLocationPopUpViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<List<String>> addressStream;

    @NotNull
    private final C78332b<DistanceIconObject> distanceDataStream;

    @NotNull
    private final C78332b<List<LXRedemptionAddress>> redemptionLocationStream;

    public LXRedemptionLocationPopUpViewModel() {
        C78332b<List<LXRedemptionAddress>> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.redemptionLocationStream = c78332bM246056c;
        C78332b<List<String>> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.addressStream = c78332bM246056c2;
        C78332b<DistanceIconObject> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.distanceDataStream = c78332bM246056c3;
        c78332bM246056c.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.redemption.viewmodel.LXRedemptionLocationPopUpViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(List<LXRedemptionAddress> list) {
                ArrayList arrayList = new ArrayList();
                Iterator<LXRedemptionAddress> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().getAddress());
                }
                LXRedemptionLocationPopUpViewModel.this.getAddressStream().onNext(arrayList);
                Intrinsics.m123812g(list);
                DistanceIconObject distanceIcon = ((LXRedemptionAddress) CollectionsKt.m123361v0(list)).getDistanceIcon();
                if (distanceIcon != null) {
                    LXRedemptionLocationPopUpViewModel.this.getDistanceDataStream().onNext(distanceIcon);
                }
            }
        });
    }

    @NotNull
    public final C78332b<List<String>> getAddressStream() {
        return this.addressStream;
    }

    @NotNull
    public final C78332b<DistanceIconObject> getDistanceDataStream() {
        return this.distanceDataStream;
    }

    @NotNull
    public final C78332b<List<LXRedemptionAddress>> getRedemptionLocationStream() {
        return this.redemptionLocationStream;
    }
}
