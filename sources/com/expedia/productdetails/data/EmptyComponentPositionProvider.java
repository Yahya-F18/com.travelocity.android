package com.expedia.productdetails.data;

import java.util.List;
import java.util.Set;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41081x;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ComponentPositionProvider.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R \u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00130\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/productdetails/data/EmptyComponentPositionProvider;", "Lcom/expedia/productdetails/data/ComponentPositionProvider;", "<init>", "()V", "", "componentIdentifier", "Lcom/expedia/productdetails/data/ComponentLayoutPos;", "position", "", "updateComponentPosition", "(Ljava/lang/String;Lcom/expedia/productdetails/data/ComponentLayoutPos;)V", "", "getComponentPosition", "(Ljava/lang/String;)F", "", "getTrackedComponentIdentifiers", "()Ljava/util/List;", "trackedComponentIdentifiers", "Ln0/d3;", "", "getVisibleComponents", "()Ln0/d3;", "visibleComponents", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class EmptyComponentPositionProvider implements ComponentPositionProvider {
    public static final int $stable = 0;

    @Override // com.expedia.productdetails.data.ComponentPositionProvider
    public float getComponentPosition(@NotNull String componentIdentifier) {
        Intrinsics.checkNotNullParameter(componentIdentifier, "componentIdentifier");
        return 0.0f;
    }

    @Override // com.expedia.productdetails.data.ComponentPositionProvider
    @NotNull
    public List<String> getTrackedComponentIdentifiers() {
        return C41063f.m123527n();
    }

    @Override // com.expedia.productdetails.data.ComponentPositionProvider
    @NotNull
    public InterfaceC53426d3<Set<String>> getVisibleComponents() {
        return C53513x2.m167685f(C41081x.m123629e(), null, 2, null);
    }

    @Override // com.expedia.productdetails.data.ComponentPositionProvider
    public void updateComponentPosition(@NotNull String componentIdentifier, @NotNull ComponentLayoutPos position) {
        Intrinsics.checkNotNullParameter(componentIdentifier, "componentIdentifier");
        Intrinsics.checkNotNullParameter(position, "position");
    }
}
