package com.expedia.trips.dagger;

import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p727x4.C81552c;

/* compiled from: DaggerViewModelExtension.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a0\u0010\u0006\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0087\b¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Landroidx/lifecycle/d1;", "T", "", Element.JSON_PROPERTY_KEY, "Landroidx/lifecycle/g1$c;", "viewModelFactory", "daggerViewModel", "(Ljava/lang/String;Landroidx/lifecycle/g1$c;Landroidx/compose/runtime/a;II)Landroidx/lifecycle/d1;", "trips_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class DaggerViewModelExtensionKt {
    public static final /* synthetic */ <T extends AbstractC4086d1> T daggerViewModel(String str, C4095g1.c viewModelFactory, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(viewModelFactory, "viewModelFactory");
        interfaceC3048a.mo12271u(1721884645);
        if ((i15 & 1) != 0) {
            str = null;
        }
        Intrinsics.m123818m(4, "T");
        T t14 = (T) C81552c.m258241d(AbstractC4086d1.class, null, str, viewModelFactory, null, interfaceC3048a, (i14 << 6) & 8064, 18);
        interfaceC3048a.mo12262r();
        return t14;
    }
}
