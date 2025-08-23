package com.expedia.productdetails.data;

import com.expedia.productdetails.template.ProductDetailsComponentIdKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.C53493s2;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lu3.C45420c;
import org.jetbrains.annotations.NotNull;
import p760y0.SnapshotStateMap;

/* compiled from: ComponentPositionProvider.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R \u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R&\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u001b0\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lcom/expedia/productdetails/data/ComponentPositionProviderImpl;", "Lcom/expedia/productdetails/data/ComponentPositionProvider;", "", "screenHeightInPx", "", "", "trackedComponentIdentifiers", "<init>", "(FLjava/util/List;)V", "getNavigationBarOffset", "()F", "componentIdentifier", "Lcom/expedia/productdetails/data/ComponentLayoutPos;", "position", "", "updateComponentPosition", "(Ljava/lang/String;Lcom/expedia/productdetails/data/ComponentLayoutPos;)V", "getComponentPosition", "(Ljava/lang/String;)F", "F", "Ljava/util/List;", "getTrackedComponentIdentifiers", "()Ljava/util/List;", "Ly0/x;", "componentPositionMap", "Ly0/x;", "Ln0/d3;", "", "visibleComponents", "Ln0/d3;", "getVisibleComponents", "()Ln0/d3;", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ComponentPositionProviderImpl implements ComponentPositionProvider {
    public static final int $stable = 8;

    @NotNull
    private final SnapshotStateMap<String, ComponentLayoutPos> componentPositionMap;
    private final float screenHeightInPx;

    @NotNull
    private final List<String> trackedComponentIdentifiers;

    @NotNull
    private final InterfaceC53426d3<Set<String>> visibleComponents;

    public ComponentPositionProviderImpl(float f14, @NotNull List<String> trackedComponentIdentifiers) {
        Intrinsics.checkNotNullParameter(trackedComponentIdentifiers, "trackedComponentIdentifiers");
        this.screenHeightInPx = f14;
        this.trackedComponentIdentifiers = trackedComponentIdentifiers;
        this.componentPositionMap = C53493s2.m167621h();
        this.visibleComponents = C53493s2.m167617d(new Function0() { // from class: com.expedia.productdetails.data.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ComponentPositionProviderImpl.visibleComponents$lambda$1(this.f54174d);
            }
        });
    }

    private final float getNavigationBarOffset() {
        ComponentLayoutPos componentLayoutPos = this.componentPositionMap.get(ProductDetailsComponentIdKt.PRODUCT_DETAILS_NAVIGATION_BAR);
        if (componentLayoutPos != null) {
            return componentLayoutPos.getHeightInPx();
        }
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set visibleComponents$lambda$1(ComponentPositionProviderImpl componentPositionProviderImpl) {
        SnapshotStateMap<String, ComponentLayoutPos> snapshotStateMap = componentPositionProviderImpl.componentPositionMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ComponentLayoutPos> entry : snapshotStateMap.entrySet()) {
            ComponentLayoutPos value = entry.getValue();
            if (C45420c.m143230c(0.0f - value.getHeightInPx(), componentPositionProviderImpl.screenHeightInPx).mo123922b(Float.valueOf(value.getYPosition()))) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap.keySet();
    }

    @Override // com.expedia.productdetails.data.ComponentPositionProvider
    public float getComponentPosition(@NotNull String componentIdentifier) {
        Intrinsics.checkNotNullParameter(componentIdentifier, "componentIdentifier");
        float navigationBarOffset = getNavigationBarOffset();
        ComponentLayoutPos componentLayoutPos = this.componentPositionMap.get(componentIdentifier);
        return (componentLayoutPos != null ? componentLayoutPos.getYPosition() : 0.0f) - navigationBarOffset;
    }

    @Override // com.expedia.productdetails.data.ComponentPositionProvider
    @NotNull
    public List<String> getTrackedComponentIdentifiers() {
        return this.trackedComponentIdentifiers;
    }

    @Override // com.expedia.productdetails.data.ComponentPositionProvider
    @NotNull
    public InterfaceC53426d3<Set<String>> getVisibleComponents() {
        return this.visibleComponents;
    }

    @Override // com.expedia.productdetails.data.ComponentPositionProvider
    public void updateComponentPosition(@NotNull String componentIdentifier, @NotNull ComponentLayoutPos position) {
        Intrinsics.checkNotNullParameter(componentIdentifier, "componentIdentifier");
        Intrinsics.checkNotNullParameter(position, "position");
        if (getTrackedComponentIdentifiers().isEmpty() || getTrackedComponentIdentifiers().contains(componentIdentifier)) {
            this.componentPositionMap.put(componentIdentifier, position);
        }
    }

    public /* synthetic */ ComponentPositionProviderImpl(float f14, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(f14, (i14 & 2) != 0 ? C41063f.m123527n() : list);
    }
}
