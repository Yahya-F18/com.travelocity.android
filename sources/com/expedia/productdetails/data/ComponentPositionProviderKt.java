package com.expedia.productdetails.data;

import androidx.compose.p019ui.Modifier;
import kotlin.AbstractC53500u1;
import kotlin.C53482q;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ComponentPositionProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\"\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "", "componentIdentifier", "trackComponentPosition", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;)Landroidx/compose/ui/Modifier;", "Ln0/u1;", "Lcom/expedia/productdetails/data/ComponentPositionProvider;", "LocalComponentPositionProvider", "Ln0/u1;", "getLocalComponentPositionProvider", "()Ln0/u1;", "product-details_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ComponentPositionProviderKt {

    @NotNull
    private static final AbstractC53500u1<ComponentPositionProvider> LocalComponentPositionProvider = C53482q.m167588d(null, new Function0() { // from class: com.expedia.productdetails.data.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ComponentPositionProviderKt.LocalComponentPositionProvider$lambda$0();
        }
    }, 1, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final ComponentPositionProvider LocalComponentPositionProvider$lambda$0() {
        return new EmptyComponentPositionProvider();
    }

    @NotNull
    public static final AbstractC53500u1<ComponentPositionProvider> getLocalComponentPositionProvider() {
        return LocalComponentPositionProvider;
    }

    @NotNull
    public static final Modifier trackComponentPosition(@NotNull Modifier modifier, @NotNull String componentIdentifier) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(componentIdentifier, "componentIdentifier");
        return modifier.then(new CompositionPositionTrackerElement(componentIdentifier));
    }
}
