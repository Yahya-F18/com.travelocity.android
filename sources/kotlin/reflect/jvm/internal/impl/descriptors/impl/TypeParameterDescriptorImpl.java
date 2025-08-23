package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import com.expedia.bookings.utils.Constants;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.maps.model.PinConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public class TypeParameterDescriptorImpl extends AbstractTypeParameterDescriptor {

    /* renamed from: n */
    public final Function1<KotlinType, Void> f161371n;

    /* renamed from: o */
    public final List<KotlinType> f161372o;

    /* renamed from: p */
    public boolean f161373p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TypeParameterDescriptorImpl(@NotNull DeclarationDescriptor declarationDescriptor, @NotNull Annotations annotations, boolean z14, @NotNull Variance variance, @NotNull Name name, int i14, @NotNull SourceElement sourceElement, Function1<KotlinType, Void> function1, @NotNull SupertypeLoopChecker supertypeLoopChecker, @NotNull StorageManager storageManager) {
        super(storageManager, declarationDescriptor, annotations, name, variance, z14, i14, sourceElement, supertypeLoopChecker);
        if (declarationDescriptor == null) {
            m125293r0(19);
        }
        if (annotations == null) {
            m125293r0(20);
        }
        if (variance == null) {
            m125293r0(21);
        }
        if (name == null) {
            m125293r0(22);
        }
        if (sourceElement == null) {
            m125293r0(23);
        }
        if (supertypeLoopChecker == null) {
            m125293r0(24);
        }
        if (storageManager == null) {
            m125293r0(25);
        }
        this.f161372o = new ArrayList(1);
        this.f161373p = false;
        this.f161371n = function1;
    }

    /* renamed from: P0 */
    public static TypeParameterDescriptorImpl m125290P0(@NotNull DeclarationDescriptor declarationDescriptor, @NotNull Annotations annotations, boolean z14, @NotNull Variance variance, @NotNull Name name, int i14, @NotNull SourceElement sourceElement, Function1<KotlinType, Void> function1, @NotNull SupertypeLoopChecker supertypeLoopChecker, @NotNull StorageManager storageManager) {
        if (declarationDescriptor == null) {
            m125293r0(12);
        }
        if (annotations == null) {
            m125293r0(13);
        }
        if (variance == null) {
            m125293r0(14);
        }
        if (name == null) {
            m125293r0(15);
        }
        if (sourceElement == null) {
            m125293r0(16);
        }
        if (supertypeLoopChecker == null) {
            m125293r0(17);
        }
        if (storageManager == null) {
            m125293r0(18);
        }
        return new TypeParameterDescriptorImpl(declarationDescriptor, annotations, z14, variance, name, i14, sourceElement, function1, supertypeLoopChecker, storageManager);
    }

    /* renamed from: Q0 */
    public static TypeParameterDescriptorImpl m125291Q0(@NotNull DeclarationDescriptor declarationDescriptor, @NotNull Annotations annotations, boolean z14, @NotNull Variance variance, @NotNull Name name, int i14, @NotNull SourceElement sourceElement, @NotNull StorageManager storageManager) {
        if (declarationDescriptor == null) {
            m125293r0(6);
        }
        if (annotations == null) {
            m125293r0(7);
        }
        if (variance == null) {
            m125293r0(8);
        }
        if (name == null) {
            m125293r0(9);
        }
        if (sourceElement == null) {
            m125293r0(10);
        }
        if (storageManager == null) {
            m125293r0(11);
        }
        return m125290P0(declarationDescriptor, annotations, z14, variance, name, i14, sourceElement, null, SupertypeLoopChecker.EMPTY.f161034a, storageManager);
    }

    @NotNull
    /* renamed from: R0 */
    public static TypeParameterDescriptor m125292R0(@NotNull DeclarationDescriptor declarationDescriptor, @NotNull Annotations annotations, boolean z14, @NotNull Variance variance, @NotNull Name name, int i14, @NotNull StorageManager storageManager) {
        if (declarationDescriptor == null) {
            m125293r0(0);
        }
        if (annotations == null) {
            m125293r0(1);
        }
        if (variance == null) {
            m125293r0(2);
        }
        if (name == null) {
            m125293r0(3);
        }
        if (storageManager == null) {
            m125293r0(4);
        }
        TypeParameterDescriptorImpl typeParameterDescriptorImplM125291Q0 = m125291Q0(declarationDescriptor, annotations, z14, variance, name, i14, SourceElement.f161032a, storageManager);
        typeParameterDescriptorImplM125291Q0.m125294M0(DescriptorUtilsKt.m128883m(declarationDescriptor).m124590y());
        typeParameterDescriptorImplM125291Q0.m125300V0();
        return typeParameterDescriptorImplM125291Q0;
    }

    /* renamed from: r0 */
    private static /* synthetic */ void m125293r0(int i14) {
        String str = (i14 == 5 || i14 == 28) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i14 == 5 || i14 == 28) ? 2 : 3];
        switch (i14) {
            case 1:
            case 7:
            case 13:
            case 20:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 14:
            case 21:
                objArr[0] = "variance";
                break;
            case 3:
            case 9:
            case 15:
            case 22:
                objArr[0] = "name";
                break;
            case 4:
            case 11:
            case 18:
            case 25:
                objArr[0] = "storageManager";
                break;
            case 5:
            case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
                break;
            case 6:
            case 12:
            case 19:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 16:
            case ConnectionResult.API_DISABLED /* 23 */:
                objArr[0] = "source";
                break;
            case 17:
                objArr[0] = "supertypeLoopsResolver";
                break;
            case 24:
                objArr[0] = "supertypeLoopsChecker";
                break;
            case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                objArr[0] = "bound";
                break;
            case 27:
                objArr[0] = "type";
                break;
        }
        if (i14 == 5) {
            objArr[1] = "createWithDefaultBound";
        } else if (i14 != 28) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
        } else {
            objArr[1] = "resolveUpperBounds";
        }
        switch (i14) {
            case 5:
            case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
                break;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createForFurtherModification";
                break;
            case 19:
            case 20:
            case 21:
            case 22:
            case ConnectionResult.API_DISABLED /* 23 */:
            case 24:
            case 25:
                objArr[2] = "<init>";
                break;
            case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                objArr[2] = "addUpperBound";
                break;
            case 27:
                objArr[2] = "reportSupertypeLoopError";
                break;
            default:
                objArr[2] = "createWithDefaultBound";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i14 != 5 && i14 != 28) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeParameterDescriptor
    /* renamed from: K0 */
    public void mo125057K0(@NotNull KotlinType kotlinType) {
        if (kotlinType == null) {
            m125293r0(27);
        }
        Function1<KotlinType, Void> function1 = this.f161371n;
        if (function1 == null) {
            return;
        }
        function1.invoke(kotlinType);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeParameterDescriptor
    @NotNull
    /* renamed from: L0 */
    public List<KotlinType> mo125058L0() {
        m125295N0();
        List<KotlinType> list = this.f161372o;
        if (list == null) {
            m125293r0(28);
        }
        return list;
    }

    /* renamed from: M0 */
    public void m125294M0(@NotNull KotlinType kotlinType) {
        if (kotlinType == null) {
            m125293r0(26);
        }
        m125296O0();
        m125297S0(kotlinType);
    }

    /* renamed from: N0 */
    public final void m125295N0() {
        if (this.f161373p) {
            return;
        }
        throw new IllegalStateException("Type parameter descriptor is not initialized: " + m125299U0());
    }

    /* renamed from: O0 */
    public final void m125296O0() {
        if (this.f161373p) {
            throw new IllegalStateException("Type parameter descriptor is already initialized: " + m125299U0());
        }
    }

    /* renamed from: S0 */
    public final void m125297S0(KotlinType kotlinType) {
        if (KotlinTypeKt.m129553a(kotlinType)) {
            return;
        }
        this.f161372o.add(kotlinType);
    }

    /* renamed from: T0 */
    public boolean m125298T0() {
        return this.f161373p;
    }

    /* renamed from: U0 */
    public final String m125299U0() {
        return getName() + " declared in " + DescriptorUtils.m128609m(mo124658b());
    }

    /* renamed from: V0 */
    public void m125300V0() {
        m125296O0();
        this.f161373p = true;
    }
}
