package com.expedia.bookings.data.sdui.transformer;

import com.expedia.bookings.data.sdui.element.SDUIElement;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmSuppressWildcards;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import xt3.InterfaceC83974a;

/* compiled from: FragmentsToElementsResolver.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B+\b\u0007\u0012 \u0010\u0007\u001a\u001c\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rR.\u0010\u0007\u001a\u001c\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/transformer/FragmentsToElementsResolverImpl;", "Lcom/expedia/bookings/data/sdui/transformer/FragmentsToElementsResolver;", "", "Ljava/lang/Class;", "Lma/m0;", "Lxt3/a;", "Lcom/expedia/bookings/data/sdui/transformer/GQLFragmentTransformer;", "transformersMap", "<init>", "(Ljava/util/Map;)V", "fragment", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "transform", "(Lma/m0;)Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "Ljava/util/Map;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@JvmSuppressWildcards
/* loaded from: classes4.dex */
public final class FragmentsToElementsResolverImpl implements FragmentsToElementsResolver {

    @NotNull
    private final Map<Class<? extends InterfaceC46486m0>, InterfaceC83974a<GQLFragmentTransformer>> transformersMap;

    public FragmentsToElementsResolverImpl(@NotNull Map<Class<? extends InterfaceC46486m0>, InterfaceC83974a<GQLFragmentTransformer>> transformersMap) {
        Intrinsics.checkNotNullParameter(transformersMap, "transformersMap");
        this.transformersMap = transformersMap;
    }

    @Override // com.expedia.bookings.data.sdui.transformer.FragmentsToElementsResolver
    public SDUIElement transform(@NotNull InterfaceC46486m0 fragment) {
        GQLFragmentTransformer gQLFragmentTransformer;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        InterfaceC83974a<GQLFragmentTransformer> interfaceC83974a = this.transformersMap.get(fragment.getClass());
        if (interfaceC83974a == null || (gQLFragmentTransformer = interfaceC83974a.get()) == null) {
            return null;
        }
        return gQLFragmentTransformer.transform(fragment);
    }
}
