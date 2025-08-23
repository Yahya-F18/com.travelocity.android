package hp2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gp2.C30540b;
import hp2.C32708e;
import kotlin.Metadata;
import kotlin.TypeaheadData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.zl2;
import org.jetbrains.annotations.NotNull;
import p723x0.C81225c;
import rz2.C66903q;
import tj0.InterfaceC72640c0;
import tz2.AbstractC74583o;
import tz2.C74592x;
import tz2.InterfaceC74591w;

/* compiled from: SearchLocationViewModelFactory.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0001\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m122960d2 = {"Lhp2/e;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hp2.e */
/* loaded from: classes2.dex */
public final class C32708e {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: SearchLocationViewModelFactory.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lhp2/e$a;", "", "<init>", "()V", "Lfp2/m2;", "typeaheadData", "Lgp2/b;", "searchLocationContextWrapper", "Lmd0/zl2;", "pageLocation", "Lhp2/c;", "b", "(Lfp2/m2;Lgp2/b;Lmd0/zl2;Landroidx/compose/runtime/a;I)Lhp2/c;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hp2.e$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: c */
        public static final C32706c m96914c(TypeaheadData typeaheadData, AbstractC74583o abstractC74583o, InterfaceC74591w interfaceC74591w, InterfaceC72640c0 interfaceC72640c0, C30540b c30540b, zl2 zl2Var) {
            return new C32706c(typeaheadData, null, abstractC74583o, null, C74592x.m234673a(interfaceC74591w), interfaceC72640c0, c30540b, zl2Var, 10, null);
        }

        @NotNull
        /* renamed from: b */
        public final C32706c m96915b(@NotNull final TypeaheadData typeaheadData, @NotNull final C30540b searchLocationContextWrapper, @NotNull final zl2 pageLocation, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(typeaheadData, "typeaheadData");
            Intrinsics.checkNotNullParameter(searchLocationContextWrapper, "searchLocationContextWrapper");
            Intrinsics.checkNotNullParameter(pageLocation, "pageLocation");
            interfaceC3048a.mo12271u(-1406624887);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1406624887, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.location.state.SearchLocationViewModelFactory.Companion.createSaveableVM (SearchLocationViewModelFactory.kt:20)");
            }
            final AbstractC74583o abstractC74583o = (AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M());
            final InterfaceC74591w interfaceC74591w = (InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U());
            final InterfaceC72640c0 interfaceC72640c0 = (InterfaceC72640c0) interfaceC3048a.mo12231e(C66903q.m209718Q());
            Object[] objArr = {typeaheadData.getTypeaheadInfoFragment()};
            C32709f c32709f = new C32709f(typeaheadData, abstractC74583o, C74592x.m234673a(interfaceC74591w), interfaceC72640c0, searchLocationContextWrapper, pageLocation);
            interfaceC3048a.mo12271u(1158994835);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(typeaheadData) | interfaceC3048a.mo12203Q(abstractC74583o) | interfaceC3048a.mo12203Q(interfaceC74591w) | interfaceC3048a.mo12203Q(interfaceC72640c0) | interfaceC3048a.mo12203Q(searchLocationContextWrapper) | ((((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12268t(pageLocation)) || (i14 & 384) == 256);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Object obj = new Function0() { // from class: hp2.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C32708e.Companion.m96914c(typeaheadData, abstractC74583o, interfaceC74591w, interfaceC72640c0, searchLocationContextWrapper, pageLocation);
                    }
                };
                interfaceC3048a.mo12187I(obj);
                objMo12199O = obj;
            }
            interfaceC3048a.mo12262r();
            C32706c c32706c = (C32706c) C81225c.m256795d(objArr, c32709f, null, (Function0) objMo12199O, interfaceC3048a, 0, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return c32706c;
        }

        public Companion() {
        }
    }
}
