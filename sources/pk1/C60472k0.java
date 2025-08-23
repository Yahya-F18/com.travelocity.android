package pk1;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import fk1.C27387d0;
import fk1.C27431z0;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ok1.C57833a;
import org.jetbrains.annotations.NotNull;
import p317ic.AffiliateCollectionsPreviewQuery;
import p378kc.AffiliatesPreviewCollectionFailureResponse;
import p378kc.AffiliatesPreviewCollectionSuccessResponse;
import p658v0.C76975c;
import sj1.C68876u2;
import uz2.AbstractC76863d;

/* compiled from: CollectionPreview.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a1\u0010\u0007\u001a\u00020\u00052\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lic/c$c;", "state", "Lkotlin/Function0;", "", "onDismiss", "b", "(Ln0/d3;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pk1.k0 */
/* loaded from: classes18.dex */
public final class C60472k0 {

    /* compiled from: CollectionPreview.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pk1.k0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC76863d<AffiliateCollectionsPreviewQuery.Data> f240447d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f240448e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f240449f;

        public a(AbstractC76863d<AffiliateCollectionsPreviewQuery.Data> abstractC76863d, InterfaceC53449i1<Boolean> interfaceC53449i1, Function0<Unit> function0) {
            this.f240447d = abstractC76863d;
            this.f240448e = interfaceC53449i1;
            this.f240449f = function0;
        }

        /* renamed from: a */
        public final void m188915a(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1348184271, i14, -1, "com.eg.shareduicomponents.affiliate.managecollection.ui.CollectionPreview.<anonymous> (CollectionPreview.kt:31)");
            }
            AbstractC76863d<AffiliateCollectionsPreviewQuery.Data> abstractC76863d = this.f240447d;
            if (abstractC76863d instanceof AbstractC76863d.Success) {
                interfaceC3048a.mo12271u(-1852858760);
                this.f240448e.setValue(Boolean.FALSE);
                AffiliateCollectionsPreviewQuery.PreviewCollection previewCollection = ((AffiliateCollectionsPreviewQuery.Data) ((AbstractC76863d.Success) this.f240447d).mo240752a()).getAffiliatesCreatorTooling().getPreviewCollection();
                AffiliatesPreviewCollectionSuccessResponse affiliatesPreviewCollectionSuccessResponse = previewCollection.getAffiliatesPreviewCollectionSuccessResponse();
                interfaceC3048a.mo12271u(-613950884);
                if (affiliatesPreviewCollectionSuccessResponse != null) {
                    C68876u2.m215234c(C57833a.m180936m(affiliatesPreviewCollectionSuccessResponse), this.f240449f, interfaceC3048a, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
                AffiliatesPreviewCollectionFailureResponse affiliatesPreviewCollectionFailureResponse = previewCollection.getAffiliatesPreviewCollectionFailureResponse();
                if (affiliatesPreviewCollectionFailureResponse == null) {
                    interfaceC3048a2 = interfaceC3048a;
                } else {
                    interfaceC3048a2 = interfaceC3048a;
                    C27387d0.m81577c(affiliatesPreviewCollectionFailureResponse.getErrorView().getAffiliatesErrorView(), null, this.f240449f, interfaceC3048a2, 0, 2);
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048a2.mo12262r();
            } else if (abstractC76863d instanceof AbstractC76863d.Error) {
                interfaceC3048a.mo12271u(-1852032021);
                this.f240448e.setValue(Boolean.FALSE);
                C27387d0.m81577c(C57833a.m180926c(), null, this.f240449f, interfaceC3048a, 0, 2);
                interfaceC3048a.mo12262r();
            } else {
                if (!(abstractC76863d instanceof AbstractC76863d.Loading)) {
                    interfaceC3048a.mo12271u(-613960189);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(-1851780301);
                interfaceC3048a.mo12262r();
                this.f240448e.setValue(Boolean.TRUE);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m188915a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: b */
    public static final void m188913b(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<AffiliateCollectionsPreviewQuery.Data>> state, @NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1573656377);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1573656377, i15, -1, "com.eg.shareduicomponents.affiliate.managecollection.ui.CollectionPreview (CollectionPreview.kt:22)");
            }
            interfaceC3048aMo12172C.mo12271u(-373358809);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            C27431z0.m81672b(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), ((Boolean) interfaceC53449i1.getValue()).booleanValue(), C76975c.m241308e(-1348184271, true, new a(state.getValue(), interfaceC53449i1, onDismiss), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 390, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pk1.j0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60472k0.m188914c(state, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m188914c(InterfaceC53426d3 interfaceC53426d3, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m188913b(interfaceC53426d3, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
