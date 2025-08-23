package com.expedia.profile.transformer;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.bookings.data.sdui.profile.SDUIProfileElement;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import i33.EGDSBulletedListViewModel;
import j23.AbstractC36062d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import tc3.AbstractC72106j;
import uc3.EGDSListItem;
import uc3.EGDSListItemView;

/* compiled from: ProfileBulletedListToEGCTransformer.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\nJ!\u0010\u000f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e0\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/profile/transformer/ProfileBulletedListToEGCTransformer;", "Lcom/expedia/profile/transformer/SDUIElementTransformer;", "Lcom/expedia/profile/transformer/ElementsToEGCItemsResolver;", "elementsToItemsResolver", "<init>", "(Lcom/expedia/profile/transformer/ElementsToEGCItemsResolver;)V", "Lj23/d$m;", "link", "Lkotlin/Function0;", "", "(Lj23/d$m;)Lkotlin/jvm/functions/Function2;", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "Lj23/d;", "transform", "(Lcom/expedia/bookings/data/sdui/element/SDUIElement;)Ljava/util/List;", "Lcom/expedia/profile/transformer/ElementsToEGCItemsResolver;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ProfileBulletedListToEGCTransformer implements SDUIElementTransformer {
    public static final int $stable = 8;

    @NotNull
    private final ElementsToEGCItemsResolver elementsToItemsResolver;

    public ProfileBulletedListToEGCTransformer(@NotNull ElementsToEGCItemsResolver elementsToItemsResolver) {
        Intrinsics.checkNotNullParameter(elementsToItemsResolver, "elementsToItemsResolver");
        this.elementsToItemsResolver = elementsToItemsResolver;
    }

    private final Function2<InterfaceC3048a, Integer, Unit> link(final AbstractC36062d.EGLink link) {
        return C76975c.m241306c(502408947, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.transformer.ProfileBulletedListToEGCTransformer.link.1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(502408947, i14, -1, "com.expedia.profile.transformer.ProfileBulletedListToEGCTransformer.link.<anonymous> (ProfileBulletedListToEGCTransformer.kt:54)");
                }
                C18409b0.m45711a(link.mo107865b().getStyle(), C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "linkTag"), null, false, interfaceC3048a, AbstractC72106j.f289082j | 48, 12);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        });
    }

    @Override // com.expedia.profile.transformer.SDUIElementTransformer
    @NotNull
    public List<AbstractC36062d<?>> transform(@NotNull SDUIElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        SDUIProfileElement.SDUIProfileBulletedList sDUIProfileBulletedList = element instanceof SDUIProfileElement.SDUIProfileBulletedList ? (SDUIProfileElement.SDUIProfileBulletedList) element : null;
        if (sDUIProfileBulletedList != null) {
            List<AbstractC36062d<?>> items = this.elementsToItemsResolver.getItems(sDUIProfileBulletedList.getElements());
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                AbstractC36062d abstractC36062d = (AbstractC36062d) it.next();
                Boolean boolValueOf = abstractC36062d instanceof AbstractC36062d.EGLink ? Boolean.valueOf(arrayList.add(new EGDSListItemView(true, link((AbstractC36062d.EGLink) abstractC36062d)))) : abstractC36062d instanceof AbstractC36062d.EGPlainText ? Boolean.valueOf(arrayList.add(new EGDSListItem(((AbstractC36062d.EGPlainText) abstractC36062d).mo107865b().getText(), null, 2, null))) : null;
                if (boolValueOf != null) {
                    arrayList2.add(boolValueOf);
                }
            }
            List<AbstractC36062d<?>> listM123518e = C41062e.m123518e(new AbstractC36062d.EGBulletedList(new EGDSBulletedListViewModel(arrayList)));
            if (listM123518e != null) {
                return listM123518e;
            }
        }
        return C41063f.m123527n();
    }
}
