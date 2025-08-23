package p727x4;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import p692w4.AbstractC78835a;

/* compiled from: ViewModel.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aS\u0010\f\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001aM\u0010\u000e\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Landroidx/lifecycle/d1;", "VM", "Lkotlin/reflect/KClass;", "modelClass", "Landroidx/lifecycle/i1;", "viewModelStoreOwner", "", Element.JSON_PROPERTY_KEY, "Landroidx/lifecycle/g1$c;", "factory", "Lw4/a;", "extras", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkotlin/reflect/KClass;Landroidx/lifecycle/i1;Ljava/lang/String;Landroidx/lifecycle/g1$c;Lw4/a;Landroidx/compose/runtime/a;II)Landroidx/lifecycle/d1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/lifecycle/i1;Lkotlin/reflect/KClass;Ljava/lang/String;Landroidx/lifecycle/g1$c;Lw4/a;)Landroidx/lifecycle/d1;", "lifecycle-viewmodel-compose_release"}, m122961k = 5, m122962mv = {1, 8, 0}, m122964xi = 48, m122965xs = "androidx/lifecycle/viewmodel/compose/ViewModelKt")
@SourceDebugExtension
/* renamed from: x4.d */
/* loaded from: classes.dex */
public final /* synthetic */ class C81553d {
    @NotNull
    /* renamed from: a */
    public static final <VM extends AbstractC4086d1> VM m258243a(@NotNull InterfaceC4101i1 interfaceC4101i1, @NotNull KClass<VM> modelClass, String str, C4095g1.c cVar, @NotNull AbstractC78835a extras) {
        Intrinsics.checkNotNullParameter(interfaceC4101i1, "<this>");
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(extras, "extras");
        C4095g1 c4095g1M18696a = cVar != null ? C4095g1.INSTANCE.m18696a(interfaceC4101i1.getViewModelStore(), cVar, extras) : interfaceC4101i1 instanceof InterfaceC4121o ? C4095g1.INSTANCE.m18696a(interfaceC4101i1.getViewModelStore(), ((InterfaceC4121o) interfaceC4101i1).getDefaultViewModelProviderFactory(), extras) : C4095g1.Companion.m18695c(C4095g1.INSTANCE, interfaceC4101i1, null, null, 6, null);
        return str != null ? (VM) c4095g1M18696a.m18689c(str, modelClass) : (VM) c4095g1M18696a.m18690d(modelClass);
    }

    /* renamed from: b */
    public static /* synthetic */ AbstractC4086d1 m258244b(InterfaceC4101i1 interfaceC4101i1, KClass kClass, String str, C4095g1.c cVar, AbstractC78835a abstractC78835a, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str = null;
        }
        if ((i14 & 4) != 0) {
            cVar = null;
        }
        if ((i14 & 8) != 0) {
            abstractC78835a = interfaceC4101i1 instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b;
        }
        return C81552c.m258238a(interfaceC4101i1, kClass, str, cVar, abstractC78835a);
    }

    @NotNull
    /* renamed from: c */
    public static final <VM extends AbstractC4086d1> VM m258245c(@NotNull KClass<VM> modelClass, InterfaceC4101i1 interfaceC4101i1, String str, C4095g1.c cVar, AbstractC78835a abstractC78835a, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        interfaceC3048a.mo12197N(1673618944);
        if ((i15 & 2) != 0 && (interfaceC4101i1 = C81550a.f337110a.m258235a(interfaceC3048a, 6)) == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        if ((i15 & 4) != 0) {
            str = null;
        }
        if ((i15 & 8) != 0) {
            cVar = null;
        }
        if ((i15 & 16) != 0) {
            abstractC78835a = interfaceC4101i1 instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1673618944, i14, -1, "androidx.lifecycle.viewmodel.compose.viewModel (ViewModel.kt:102)");
        }
        VM vm4 = (VM) C81552c.m258238a(interfaceC4101i1, modelClass, str, cVar, abstractC78835a);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return vm4;
    }
}
