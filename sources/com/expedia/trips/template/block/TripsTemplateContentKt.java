package com.expedia.trips.template.block;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.data.template.Template;
import com.expedia.bookings.data.template.TemplateComponent;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.trips.provider.TripsTemplateBlockProviderKt;
import com.expedia.trips.provider.TripsTemplateLoadingStateProvider;
import com.expedia.trips.provider.TripsTemplateLoadingStateProviderKt;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsTemplateContent.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\f\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a/\u0010\u000b\u001a\u00020\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a)\u0010\u000b\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u000b\u0010\u000e\u001a\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u000f\u0010\u0004\u001a\u001d\u0010\u0010\u001a\u00020\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0017\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0014\u0010\u0004¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/data/template/Template;", "template", "", "TripsTemplateContent", "(Lcom/expedia/bookings/data/template/Template;Landroidx/compose/runtime/a;I)V", "", "Lcom/expedia/bookings/data/template/TemplateComponent;", "components", "Lcom/expedia/trips/template/block/TripsTemplateContainerScope;", "", "scope", "TripsTemplateBlockContent", "(Ljava/util/List;Lcom/expedia/trips/template/block/TripsTemplateContainerScope;Landroidx/compose/runtime/a;II)V", CarsTestingTags.CHECKBOX_COMPONENT, "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/trips/template/block/TripsTemplateContainerScope;Landroidx/compose/runtime/a;II)V", "TripsTemplatePrefetch", "TripsTemplateBlocksPrefetch", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "TripsTemplateBlockPrefetch", "(Lcom/expedia/bookings/data/template/TemplateComponent;Landroidx/compose/runtime/a;I)V", "TrackScreenStart", "trips_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripsTemplateContentKt {
    private static final void TrackScreenStart(final Template template, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1793520488);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(template) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1793520488, i15, -1, "com.expedia.trips.template.block.TrackScreenStart (TripsTemplateContent.kt:60)");
            }
            String refreshKey = ((TripsTemplateLoadingStateProvider) interfaceC3048aMo12172C.mo12231e(TripsTemplateLoadingStateProviderKt.getLocalTripsTemplateLoadingStateProvider())).getRefreshKey();
            Function1<Template, Unit> trackScreenStart = ((TripsTemplateLoadingStateProvider) interfaceC3048aMo12172C.mo12231e(TripsTemplateLoadingStateProviderKt.getLocalTripsTemplateLoadingStateProvider())).getTrackScreenStart();
            interfaceC3048aMo12172C.mo12271u(-389560726);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(trackScreenStart) | interfaceC3048aMo12172C.mo12203Q(template);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new TripsTemplateContentKt$TrackScreenStart$1$1(trackScreenStart, template, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(refreshKey, (Function2) objMo12199O, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.trips.template.block.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TripsTemplateContentKt.TrackScreenStart$lambda$11(template, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TrackScreenStart$lambda$11(Template template, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        TrackScreenStart(template, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void TripsTemplateBlockContent(@NotNull final List<TemplateComponent> components, final TripsTemplateContainerScope<? extends Object> tripsTemplateContainerScope, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(components, "components");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1497314798);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(components) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(tripsTemplateContainerScope) : interfaceC3048aMo12172C.mo12203Q(tripsTemplateContainerScope) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                tripsTemplateContainerScope = NoScope.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1497314798, i16, -1, "com.expedia.trips.template.block.TripsTemplateBlockContent (TripsTemplateContent.kt:21)");
            }
            Iterator<T> it = components.iterator();
            while (it.hasNext()) {
                TripsTemplateBlockContent((TemplateComponent) it.next(), tripsTemplateContainerScope, interfaceC3048aMo12172C, i16 & 112, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.trips.template.block.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TripsTemplateContentKt.TripsTemplateBlockContent$lambda$2(components, tripsTemplateContainerScope, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TripsTemplateBlockContent$lambda$2(List list, TripsTemplateContainerScope tripsTemplateContainerScope, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        TripsTemplateBlockContent((List<TemplateComponent>) list, (TripsTemplateContainerScope<? extends Object>) tripsTemplateContainerScope, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TripsTemplateBlockContent$lambda$4(TemplateComponent templateComponent, TripsTemplateContainerScope tripsTemplateContainerScope, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        TripsTemplateBlockContent(templateComponent, (TripsTemplateContainerScope<? extends Object>) tripsTemplateContainerScope, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    public static final void TripsTemplateBlockPrefetch(@NotNull final TemplateComponent component, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(component, "component");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-614411716);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(component) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-614411716, i15, -1, "com.expedia.trips.template.block.TripsTemplateBlockPrefetch (TripsTemplateContent.kt:51)");
            }
            Map<TripsTemplateBlockType, TripsTemplateBlock> mapUseTripsTemplateBlocks = TripsTemplateBlockProviderKt.useTripsTemplateBlocks(interfaceC3048aMo12172C, 0);
            String type = component.getType();
            interfaceC3048aMo12172C.mo12271u(-1056713248);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(type);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                TripsTemplateBlock debugBlock = mapUseTripsTemplateBlocks.get(TripsTemplateBlockTypeKt.getTripsTemplateBlockType(component));
                if (debugBlock == null) {
                    debugBlock = TripsTemplateContent.INSTANCE.getDebugBlock();
                }
                objMo12199O = debugBlock;
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            ((TripsTemplateBlock) objMo12199O).prefetch(component, interfaceC3048aMo12172C, i15 & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.trips.template.block.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TripsTemplateContentKt.TripsTemplateBlockPrefetch$lambda$9(component, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TripsTemplateBlockPrefetch$lambda$9(TemplateComponent templateComponent, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        TripsTemplateBlockPrefetch(templateComponent, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void TripsTemplateBlocksPrefetch(@NotNull final List<TemplateComponent> components, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(components, "components");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1384572014);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(components) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1384572014, i15, -1, "com.expedia.trips.template.block.TripsTemplateBlocksPrefetch (TripsTemplateContent.kt:43)");
            }
            Iterator<T> it = components.iterator();
            while (it.hasNext()) {
                TripsTemplateBlockPrefetch((TemplateComponent) it.next(), interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.trips.template.block.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TripsTemplateContentKt.TripsTemplateBlocksPrefetch$lambda$7(components, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TripsTemplateBlocksPrefetch$lambda$7(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        TripsTemplateBlocksPrefetch(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void TripsTemplateContent(@NotNull final Template template, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(template, "template");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(747919454);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(template) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(747919454, i15, -1, "com.expedia.trips.template.block.TripsTemplateContent (TripsTemplateContent.kt:16)");
            }
            List<TemplateComponent> components = template.getComponents();
            if (components == null) {
                components = C41063f.m123527n();
            }
            TripsTemplateBlockContent(components, (TripsTemplateContainerScope<? extends Object>) null, interfaceC3048aMo12172C, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.trips.template.block.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TripsTemplateContentKt.TripsTemplateContent$lambda$0(template, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TripsTemplateContent$lambda$0(Template template, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        TripsTemplateContent(template, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void TripsTemplatePrefetch(@NotNull final Template template, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(template, "template");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-441838448);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(template) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-441838448, i15, -1, "com.expedia.trips.template.block.TripsTemplatePrefetch (TripsTemplateContent.kt:37)");
            }
            TrackScreenStart(template, interfaceC3048aMo12172C, i15 & 14);
            List<TemplateComponent> components = template.getComponents();
            if (components == null) {
                components = C41063f.m123527n();
            }
            TripsTemplateBlocksPrefetch(components, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.trips.template.block.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TripsTemplateContentKt.TripsTemplatePrefetch$lambda$5(template, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TripsTemplatePrefetch$lambda$5(Template template, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        TripsTemplatePrefetch(template, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void TripsTemplateBlockContent(@NotNull final TemplateComponent component, final TripsTemplateContainerScope<? extends Object> tripsTemplateContainerScope, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(component, "component");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(130757233);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(component) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(tripsTemplateContainerScope) : interfaceC3048aMo12172C.mo12203Q(tripsTemplateContainerScope) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                tripsTemplateContainerScope = NoScope.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(130757233, i16, -1, "com.expedia.trips.template.block.TripsTemplateBlockContent (TripsTemplateContent.kt:28)");
            }
            Map<TripsTemplateBlockType, TripsTemplateBlock> mapUseTripsTemplateBlocks = TripsTemplateBlockProviderKt.useTripsTemplateBlocks(interfaceC3048aMo12172C, 0);
            String type = component.getType();
            interfaceC3048aMo12172C.mo12271u(160058876);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(type);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                TripsTemplateBlock debugBlock = mapUseTripsTemplateBlocks.get(TripsTemplateBlockTypeKt.getTripsTemplateBlockType(component));
                if (debugBlock == null) {
                    debugBlock = TripsTemplateContent.INSTANCE.getDebugBlock();
                }
                objMo12199O = debugBlock;
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            ((TripsTemplateBlock) objMo12199O).compose(component, tripsTemplateContainerScope, interfaceC3048aMo12172C, i16 & WebSocketProtocol.PAYLOAD_SHORT);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.trips.template.block.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TripsTemplateContentKt.TripsTemplateBlockContent$lambda$4(component, tripsTemplateContainerScope, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
