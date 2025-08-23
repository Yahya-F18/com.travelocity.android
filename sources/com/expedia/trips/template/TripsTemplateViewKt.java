package com.expedia.trips.template;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.data.template.Template;
import com.expedia.trips.provider.TripsTemplateErrorBoundaryProvider;
import com.expedia.trips.provider.TripsTemplateErrorBoundaryProviderKt;
import com.expedia.trips.provider.TripsTemplateProviderKt;
import com.expedia.trips.template.block.TripsTemplateContentKt;
import hb2.C31711f;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import uz2.AbstractC76863d;

/* compiled from: TripsTemplateView.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m122960d2 = {"", "TripsTemplateView", "(Landroidx/compose/runtime/a;I)V", "trips_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripsTemplateViewKt {
    public static final void TripsTemplateView(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1216042201);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1216042201, i14, -1, "com.expedia.trips.template.TripsTemplateView (TripsTemplateView.kt:11)");
            }
            AbstractC76863d<Template> abstractC76863dUseTripsTemplate = TripsTemplateProviderKt.useTripsTemplate(interfaceC3048aMo12172C, 0);
            Template templateMo240752a = abstractC76863dUseTripsTemplate.mo240752a();
            TripsTemplateErrorBoundaryProvider tripsTemplateErrorBoundaryProvider = (TripsTemplateErrorBoundaryProvider) interfaceC3048aMo12172C.mo12231e(TripsTemplateErrorBoundaryProviderKt.getLocalTripsTemplateErrorBoundaryProvider());
            C31711f.m94151e(interfaceC3048aMo12172C, 0);
            if (templateMo240752a == null) {
                interfaceC3048aMo12172C.mo12271u(1560623961);
                if (abstractC76863dUseTripsTemplate instanceof AbstractC76863d.Loading) {
                    TripsLoadingSkeletonKt.TripLoadingSkeleton(8, interfaceC3048aMo12172C, 6, 0);
                } else {
                    tripsTemplateErrorBoundaryProvider.getOnError().invoke(Boolean.TRUE, "", null);
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1560794988);
                TripsTemplateContentKt.TripsTemplatePrefetch(templateMo240752a, interfaceC3048aMo12172C, 0);
                TripsTemplateContentKt.TripsTemplateContent(templateMo240752a, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.trips.template.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TripsTemplateViewKt.TripsTemplateView$lambda$0(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TripsTemplateView$lambda$0(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        TripsTemplateView(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
