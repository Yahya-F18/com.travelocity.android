package nz2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53423d0;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import rz2.C66903q;
import tj0.InterfaceC72640c0;
import tj0.ViewInit;
import tj0.ViewUnload;

/* compiled from: ExperienceContainerDecorator.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lbk0/d;", "viewMetaData", "Lkotlin/Function0;", "", "content", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lbk0/d;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "shared-ui-core_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nz2.c */
/* loaded from: classes2.dex */
public final class C56437c {

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"nz2/c$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: nz2.c$a */
    public static final class a implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC72640c0 f223663a;

        /* renamed from: b */
        public final /* synthetic */ ViewMetadata f223664b;

        public a(InterfaceC72640c0 interfaceC72640c0, ViewMetadata viewMetadata) {
            this.f223663a = interfaceC72640c0;
            this.f223664b = viewMetadata;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            this.f223663a.trackEvent(new ViewUnload(this.f223664b.getViewID(), null, 2, null));
        }
    }

    /* renamed from: c */
    public static final void m175771c(@NotNull final ViewMetadata viewMetaData, @NotNull final Function2<? super InterfaceC3048a, ? super Integer, Unit> content, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(viewMetaData, "viewMetaData");
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2007600371);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(viewMetaData) : interfaceC3048aMo12172C.mo12203Q(viewMetaData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(content) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2007600371, i15, -1, "com.eg.shareduicore.container.ExperienceContainerDecorator (ExperienceContainerDecorator.kt:13)");
            }
            final InterfaceC72640c0 interfaceC72640c0 = (InterfaceC72640c0) interfaceC3048aMo12172C.mo12231e(C66903q.m209718Q());
            String pageName = viewMetaData.getViewInfo().getPageName();
            interfaceC3048aMo12172C.mo12271u(1590165616);
            boolean zMo12203Q = ((i15 & 14) == 4 || ((i15 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(viewMetaData))) | interfaceC3048aMo12172C.mo12203Q(interfaceC72640c0);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: nz2.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C56437c.m175772d(interfaceC72640c0, viewMetaData, (C53423d0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167423c(pageName, (Function1) objMo12199O, interfaceC3048aMo12172C, 0);
            content.invoke(interfaceC3048aMo12172C, Integer.valueOf((i15 >> 3) & 14));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nz2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56437c.m175773e(viewMetaData, content, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final InterfaceC53418c0 m175772d(InterfaceC72640c0 interfaceC72640c0, ViewMetadata viewMetadata, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        interfaceC72640c0.trackEvent(new ViewInit(viewMetadata.getViewID(), viewMetadata.getViewInfo().getPageName(), C41063f.m123527n(), null, 8, null));
        return new a(interfaceC72640c0, viewMetadata);
    }

    /* renamed from: e */
    public static final Unit m175773e(ViewMetadata viewMetadata, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m175771c(viewMetadata, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
