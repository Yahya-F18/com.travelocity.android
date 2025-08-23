package b22;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import b22.AbstractC5880b;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.ProductIdentifierInput;
import md0.PropertySearchCriteriaInput;
import md0.TravelSearchCriteriaInput;
import md0.ox2;
import md0.xh1;
import org.jetbrains.annotations.NotNull;

/* compiled from: FastTrackConsumerWrappers.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a=\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\u000e\u001a\u00020\r*\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "propertyId", "Lmd0/w23;", "searchCriteria", "Lkotlin/Function1;", "", "onScrollEvent", "b", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lmd0/w23;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lmd0/ox2;", "productLine", "Lmd0/jx2;", "d", "(Lmd0/w23;Ljava/lang/String;Lmd0/ox2;)Lmd0/jx2;", "fast-track_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b22.e */
/* loaded from: classes19.dex */
public final class C5883e {

    /* compiled from: FastTrackConsumerWrappers.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"b22/e$a", "Lb22/c;", "Lb22/b;", "action", "", "onAction", "(Lb22/b;)V", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: b22.e$a */
    public static final class a implements InterfaceC5881c {

        /* renamed from: a */
        public final /* synthetic */ Function1<String, Unit> f31056a;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super String, Unit> function1) {
            this.f31056a = function1;
        }

        @Override // b22.InterfaceC5881c
        public void onAction(AbstractC5880b action) {
            Intrinsics.checkNotNullParameter(action, "action");
            AbstractC5880b.OnNavigationIntent onNavigationIntent = action instanceof AbstractC5880b.OnNavigationIntent ? (AbstractC5880b.OnNavigationIntent) action : null;
            if (onNavigationIntent != null) {
                this.f31056a.invoke(onNavigationIntent.getTarget());
            }
        }
    }

    /* renamed from: b */
    public static final void m26533b(Modifier modifier, @NotNull final String propertyId, @NotNull final PropertySearchCriteriaInput searchCriteria, @NotNull final Function1<? super String, Unit> onScrollEvent, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        Intrinsics.checkNotNullParameter(searchCriteria, "searchCriteria");
        Intrinsics.checkNotNullParameter(onScrollEvent, "onScrollEvent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1865717608);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(propertyId) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(searchCriteria) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onScrollEvent) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1865717608, i16, -1, "com.eg.shareduicomponents.fastTrack.ui.LodgingNavigationBar (FastTrackConsumerWrappers.kt:18)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            Modifier modifier5 = modifier4;
            C5886h.m26539c(modifier5, null, C5886h.m26544h("navigation-bar", null, m26536e(searchCriteria, propertyId, null, 2, null), null, false, null, null, interfaceC3048a2, 6, 122), new a(onScrollEvent), interfaceC3048a2, i16 & 14, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier5;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: b22.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5883e.m26534c(modifier3, propertyId, searchCriteria, onScrollEvent, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m26534c(Modifier modifier, String str, PropertySearchCriteriaInput propertySearchCriteriaInput, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m26533b(modifier, str, propertySearchCriteriaInput, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: d */
    public static final ProductIdentifierInput m26535d(@NotNull PropertySearchCriteriaInput propertySearchCriteriaInput, @NotNull String propertyId, @NotNull ox2 productLine) {
        Intrinsics.checkNotNullParameter(propertySearchCriteriaInput, "<this>");
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        Intrinsics.checkNotNullParameter(productLine, "productLine");
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        TravelSearchCriteriaInput travelSearchCriteriaInput = new TravelSearchCriteriaInput(companion.m146517a(), null, null, companion.m146518b(propertySearchCriteriaInput), 6, null);
        return new ProductIdentifierInput(propertyId, companion.m146518b(productLine), null, null, companion.m146518b(travelSearchCriteriaInput), xh1.f206133o, 12, null);
    }

    /* renamed from: e */
    public static /* synthetic */ ProductIdentifierInput m26536e(PropertySearchCriteriaInput propertySearchCriteriaInput, String str, ox2 ox2Var, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            ox2Var = ox2.f197338m;
        }
        return m26535d(propertySearchCriteriaInput, str, ox2Var);
    }
}
