package com.expedia.profile.utils;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.profile.transformer.SDUIToComposableTransformer;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmSuppressWildcards;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xt3.InterfaceC83974a;

/* compiled from: SDUIComposableCreator.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B+\b\u0007\u0012 \u0010\u0007\u001a\u001c\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\f\u0010\rR.\u0010\u0007\u001a\u001c\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/profile/utils/SDUIComposableCreator;", "Lcom/expedia/profile/utils/ComposableCreator;", "", "Ljava/lang/Class;", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "Lxt3/a;", "Lcom/expedia/profile/transformer/SDUIToComposableTransformer;", "transformersMap", "<init>", "(Ljava/util/Map;)V", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "create", "(Lcom/expedia/bookings/data/sdui/element/SDUIElement;Landroidx/compose/runtime/a;I)V", "Ljava/util/Map;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@JvmSuppressWildcards
/* loaded from: classes6.dex */
public final class SDUIComposableCreator implements ComposableCreator {
    public static final int $stable = 8;

    @NotNull
    private final Map<Class<? extends SDUIElement>, InterfaceC83974a<SDUIToComposableTransformer>> transformersMap;

    public SDUIComposableCreator(@NotNull Map<Class<? extends SDUIElement>, InterfaceC83974a<SDUIToComposableTransformer>> transformersMap) {
        Intrinsics.checkNotNullParameter(transformersMap, "transformersMap");
        this.transformersMap = transformersMap;
    }

    @Override // com.expedia.profile.utils.ComposableCreator
    public void create(@NotNull SDUIElement element, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(element, "element");
        interfaceC3048a.mo12271u(-1184396066);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1184396066, i14, -1, "com.expedia.profile.utils.SDUIComposableCreator.create (SDUIComposableCreator.kt:14)");
        }
        InterfaceC83974a<SDUIToComposableTransformer> interfaceC83974a = this.transformersMap.get(element.getClass());
        SDUIToComposableTransformer sDUIToComposableTransformer = interfaceC83974a != null ? interfaceC83974a.get() : null;
        if (sDUIToComposableTransformer != null) {
            sDUIToComposableTransformer.Transform(element, interfaceC3048a, i14 & 14);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
