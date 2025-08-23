package ae2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.NumberValueInput;
import md0.PaginationInput;
import md0.ShoppingSearchCriteriaInput;
import md0.xx1;
import org.jetbrains.annotations.NotNull;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;
import rz2.C66903q;
import tz2.AbstractC74583o;
import tz2.InterfaceC74589u;

/* compiled from: PropertyMapListViewModel.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a5\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u0015\u0010\r\u001a\u0004\u0018\u00010\f*\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "", Element.JSON_PROPERTY_KEY, "Ltz2/o;", "experimentProvider", "Ltz2/u;", "telemetryProvider", "Lae2/j1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/xx1;Ljava/lang/String;Ltz2/o;Ltz2/u;Landroidx/compose/runtime/a;II)Lae2/j1;", "Lmd0/ge3;", "Lmd0/fm2;", "b", "(Lmd0/ge3;)Lmd0/fm2;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ae2.k1 */
/* loaded from: classes19.dex */
public final class C0712k1 {

    /* compiled from: PropertyMapListViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"ae2/k1$a", "Landroidx/lifecycle/g1$c;", "Landroidx/lifecycle/d1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/d1;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ae2.k1$a */
    public static final class a implements C4095g1.c {

        /* renamed from: b */
        public final /* synthetic */ xx1 f3450b;

        /* renamed from: c */
        public final /* synthetic */ AbstractC74583o f3451c;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC74589u f3452d;

        public a(xx1 xx1Var, AbstractC74583o abstractC74583o, InterfaceC74589u interfaceC74589u) {
            this.f3450b = xx1Var;
            this.f3451c = abstractC74583o;
            this.f3452d = interfaceC74589u;
        }

        @Override // androidx.view.C4095g1.c
        public <T extends AbstractC4086d1> T create(Class<T> modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            return new C0709j1(this.f3450b, this.f3451c, this.f3452d);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final C0709j1 m2290a(@NotNull xx1 lineOfBusiness, String str, AbstractC74583o abstractC74583o, InterfaceC74589u interfaceC74589u, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        interfaceC3048a.mo12271u(621891320);
        if ((i15 & 2) != 0) {
            str = "PropertyMapList";
        }
        String str2 = str;
        if ((i15 & 4) != 0) {
            abstractC74583o = (AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M());
        }
        if ((i15 & 8) != 0) {
            interfaceC74589u = (InterfaceC74589u) interfaceC3048a.mo12231e(C66903q.m209721T());
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(621891320, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.map.propertyMapListViewModel (PropertyMapListViewModel.kt:56)");
        }
        a aVar = new a(lineOfBusiness, abstractC74583o, interfaceC74589u);
        int i16 = i14 & 112;
        interfaceC3048a.mo12197N(1729797275);
        InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, 6);
        if (interfaceC4101i1M258235a == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C0709j1.class), interfaceC4101i1M258235a, str2, aVar, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, (i16 << 3) & 896, 0);
        interfaceC3048a.mo12221Z();
        C0709j1 c0709j1 = (C0709j1) abstractC4086d1M258242e;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c0709j1;
    }

    /* renamed from: b */
    public static final PaginationInput m2291b(@NotNull ShoppingSearchCriteriaInput shoppingSearchCriteriaInput) {
        Integer numValueOf;
        Integer numValueOf2;
        Intrinsics.checkNotNullParameter(shoppingSearchCriteriaInput, "<this>");
        List<NumberValueInput> listM146515a = shoppingSearchCriteriaInput.m150479d().m146515a();
        if (listM146515a != null) {
            numValueOf = null;
            numValueOf2 = null;
            for (NumberValueInput numberValueInput : listM146515a) {
                if (Intrinsics.m123810e(numberValueInput.getId(), Constants.HOTEL_RESULTS_SIZE_PARAM)) {
                    numValueOf = Integer.valueOf(numberValueInput.getValue());
                }
                if (Intrinsics.m123810e(numberValueInput.getId(), Constants.HOTEL_RESULTS_STARTING_INDEX_PARAM)) {
                    numValueOf2 = Integer.valueOf(numberValueInput.getValue());
                }
            }
        } else {
            numValueOf = null;
            numValueOf2 = null;
        }
        if (numValueOf == null || numValueOf2 == null) {
            return null;
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new PaginationInput(companion.m146519c(numValueOf), companion.m146519c(numValueOf2));
    }
}
