package com.expediagroup.egds.components.core.composables;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import jb3.C36377f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;

/* compiled from: EGDSMapPin.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\u0006R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\bR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\b¨\u0006\f"}, m122960d2 = {"Lcom/expediagroup/egds/components/core/composables/f1;", "", "<init>", "()V", "Lh1/c;", "b", "(Landroidx/compose/runtime/a;I)Lh1/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lh1/c;", "_savedIconPainter", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "_savedIconBorderPainter", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: com.expediagroup.egds.components.core.composables.f1 */
/* loaded from: classes7.dex */
public final class C18426f1 {

    /* renamed from: a */
    @NotNull
    public static final C18426f1 f56747a = new C18426f1();

    /* renamed from: b, reason: from kotlin metadata */
    public static AbstractC31158c _savedIconPainter;

    /* renamed from: c, reason: from kotlin metadata */
    public static AbstractC31158c _savedIconBorderPainter;

    @NotNull
    /* renamed from: a */
    public final AbstractC31158c m45901a(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(2040817845);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2040817845, i14, -1, "com.expediagroup.egds.components.core.composables.PainterResourceHolder.savedIconBorderPainter (EGDSMapPin.kt:433)");
        }
        if (_savedIconBorderPainter == null) {
            _savedIconBorderPainter = C36377f.m108772c(C18376R.drawable.egds_map_pin_icon_favorite_border, interfaceC3048a, 0);
        }
        AbstractC31158c abstractC31158c = _savedIconBorderPainter;
        Intrinsics.m123812g(abstractC31158c);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return abstractC31158c;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC31158c m45902b(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-864494591);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-864494591, i14, -1, "com.expediagroup.egds.components.core.composables.PainterResourceHolder.savedIconPainter (EGDSMapPin.kt:425)");
        }
        if (_savedIconPainter == null) {
            _savedIconPainter = C36377f.m108772c(C18376R.drawable.egds_map_pin_icon_favorite, interfaceC3048a, 0);
        }
        AbstractC31158c abstractC31158c = _savedIconPainter;
        Intrinsics.m123812g(abstractC31158c);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return abstractC31158c;
    }
}
