package com.expedia.productdetails.data;

import java.util.List;
import java.util.Set;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ComponentPositionProvider.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR \u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00110\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/productdetails/data/ComponentPositionProvider;", "", "", "componentIdentifier", "Lcom/expedia/productdetails/data/ComponentLayoutPos;", "position", "", "updateComponentPosition", "(Ljava/lang/String;Lcom/expedia/productdetails/data/ComponentLayoutPos;)V", "", "getComponentPosition", "(Ljava/lang/String;)F", "", "getTrackedComponentIdentifiers", "()Ljava/util/List;", "trackedComponentIdentifiers", "Ln0/d3;", "", "getVisibleComponents", "()Ln0/d3;", "visibleComponents", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface ComponentPositionProvider {
    float getComponentPosition(@NotNull String componentIdentifier);

    @NotNull
    List<String> getTrackedComponentIdentifiers();

    @NotNull
    InterfaceC53426d3<Set<String>> getVisibleComponents();

    void updateComponentPosition(@NotNull String componentIdentifier, @NotNull ComponentLayoutPos position);
}
