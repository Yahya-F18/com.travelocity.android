package gh2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import gh2.C30104w;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.PropertySearchCriteriaInput;

/* compiled from: ReviewsListDialogLauncher.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001ar\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022#\b\u0002\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00042\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lmd0/u40;", "context", "", "propertyId", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "url", "", "launchUrl", "Lma/w0;", "Lmd0/w23;", "searchCriteria", "Lkotlin/Function0;", "onDismiss", "selectedId", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lmd0/u40;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lma/w0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gh2.w */
/* loaded from: classes19.dex */
public final class C30104w {

    /* compiled from: ReviewsListDialogLauncher.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: gh2.w$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC46506w0<PropertySearchCriteriaInput> f112317d;

        /* renamed from: e */
        public final /* synthetic */ ContextInput f112318e;

        /* renamed from: f */
        public final /* synthetic */ String f112319f;

        /* renamed from: g */
        public final /* synthetic */ Function1<String, Unit> f112320g;

        /* renamed from: h */
        public final /* synthetic */ String f112321h;

        /* JADX WARN: Multi-variable type inference failed */
        public a(AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0, ContextInput contextInput, String str, Function1<? super String, Unit> function1, String str2) {
            this.f112317d = abstractC46506w0;
            this.f112318e = contextInput;
            this.f112319f = str;
            this.f112320g = function1;
            this.f112321h = str2;
        }

        /* renamed from: h */
        public static final Unit m89690h(Function1 function1, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            function1.invoke(it);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m89691g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1533840875, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.LaunchReviewsOverlay.<anonymous> (ReviewsListDialogLauncher.kt:22)");
            }
            PropertySearchCriteriaInput propertySearchCriteriaInputM146515a = this.f112317d.m146515a();
            if (propertySearchCriteriaInputM146515a != null) {
                ContextInput contextInput = this.f112318e;
                String str = this.f112319f;
                final Function1<String, Unit> function1 = this.f112320g;
                String str2 = this.f112321h;
                Modifier modifierM7350m = C1998d1.m7350m(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), 0.0f, 2, null);
                interfaceC3048a.mo12271u(-467867615);
                boolean zMo12268t = interfaceC3048a.mo12268t(function1);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: gh2.v
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C30104w.a.m89690h(function1, (String) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C30108w3.m89780g0(contextInput, str, propertySearchCriteriaInputM146515a, modifierM7350m, (Function1) objMo12199O, null, null, str2, interfaceC3048a, 0, 96);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m89691g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0124  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m89686c(md0.ContextInput r14, @org.jetbrains.annotations.NotNull final java.lang.String r15, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r16, ma.AbstractC46506w0<md0.PropertySearchCriteriaInput> r17, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r18, java.lang.String r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gh2.C30104w.m89686c(md0.u40, java.lang.String, kotlin.jvm.functions.Function1, ma.w0, kotlin.jvm.functions.Function0, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m89687d(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m89688e(ContextInput contextInput, String str, Function1 function1, AbstractC46506w0 abstractC46506w0, Function0 function0, String str2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m89686c(contextInput, str, function1, abstractC46506w0, function0, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
