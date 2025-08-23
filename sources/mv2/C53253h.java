package mv2;

import androidx.compose.material.C2749h3;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.AbstractC53500u1;
import kotlin.C53482q;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsTemplateStateProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\"\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m122960d2 = {"Landroidx/compose/material/h3;", "d", "(Landroidx/compose/runtime/a;I)Landroidx/compose/material/h3;", "Ln0/u1;", "Lmv2/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/u1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ln0/u1;", "LocalTripsTemplateStateProvider", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mv2.h */
/* loaded from: classes2.dex */
public final class C53253h {

    /* renamed from: a */
    @NotNull
    public static final AbstractC53500u1<TripsTemplateStateProvider> f213534a = C53482q.m167588d(null, new Function0() { // from class: mv2.g
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C53253h.m167046b();
        }
    }, 1, null);

    /* renamed from: b */
    public static final TripsTemplateStateProvider m167046b() {
        throw new IllegalStateException("No available");
    }

    @NotNull
    /* renamed from: c */
    public static final AbstractC53500u1<TripsTemplateStateProvider> m167047c() {
        return f213534a;
    }

    @NotNull
    /* renamed from: d */
    public static final C2749h3 m167048d(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-2083554592);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2083554592, i14, -1, "com.eg.shareduicomponents.trips.providers.useTripsSnackBar (TripsTemplateStateProvider.kt:14)");
        }
        C2749h3 snackbarHostState = ((TripsTemplateStateProvider) interfaceC3048a.mo12231e(f213534a)).getSnackbarHostState();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return snackbarHostState;
    }
}
