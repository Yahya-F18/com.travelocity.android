package br1;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRepository;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapCardState.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lkotlin/Lazy;", "Lcom/eg/shareduicomponents/common/typeahead/googleplacesservice/GooglePlacesRepository;", "googlePlacesRepository", "Lbr1/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/Lazy;Landroidx/compose/runtime/a;I)Lbr1/h;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: br1.i */
/* loaded from: classes18.dex */
public final class C6915i {
    @NotNull
    /* renamed from: a */
    public static final C6914h m29700a(@NotNull Lazy<GooglePlacesRepository> googlePlacesRepository, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(googlePlacesRepository, "googlePlacesRepository");
        interfaceC3048a.mo12271u(1924680093);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1924680093, i14, -1, "com.eg.shareduicomponents.common.map.mapcard.presentation.rememberMapCardState (MapCardState.kt:23)");
        }
        interfaceC3048a.mo12271u(-709337916);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new C6914h(googlePlacesRepository, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        C6914h c6914h = (C6914h) objMo12199O;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c6914h;
    }
}
