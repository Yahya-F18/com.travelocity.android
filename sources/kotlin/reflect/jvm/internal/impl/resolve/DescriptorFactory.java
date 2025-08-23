package kotlin.reflect.jvm.internal.impl.resolve;

import com.expedia.account.presenter.Presenter;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.webview.WebViewConstants;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.maps.model.PinConfig;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassConstructorDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyGetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertySetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ReceiverParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.SimpleFunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.NameUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ContextClassReceiver;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ContextReceiver;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ExtensionReceiver;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public class DescriptorFactory {

    /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory$a */
    public static class C41276a extends ClassConstructorDescriptorImpl {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C41276a(@NotNull ClassDescriptor classDescriptor, @NotNull SourceElement sourceElement, boolean z14) {
            super(classDescriptor, null, Annotations.f161070o0.m125012b(), true, CallableMemberDescriptor.Kind.DECLARATION, sourceElement);
            if (classDescriptor == null) {
                m128583r0(0);
            }
            if (sourceElement == null) {
                m128583r0(1);
            }
            m125075q1(Collections.EMPTY_LIST, DescriptorUtils.m128607k(classDescriptor, z14));
        }

        /* renamed from: r0 */
        private static /* synthetic */ void m128583r0(int i14) {
            Object[] objArr = new Object[3];
            if (i14 != 1) {
                objArr[0] = "containingClass";
            } else {
                objArr[0] = "source";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory$DefaultClassConstructorDescriptor";
            objArr[2] = "<init>";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m128566a(int i14) {
        String str = (i14 == 12 || i14 == 23 || i14 == 25) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i14 == 12 || i14 == 23 || i14 == 25) ? 2 : 3];
        switch (i14) {
            case 1:
            case 4:
            case 8:
            case 14:
            case 16:
            case 18:
            case 31:
            case WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT /* 33 */:
            case PendingPointsDialogFragment.HOTEL_DAYS /* 35 */:
                objArr[0] = "annotations";
                break;
            case 2:
            case 5:
            case 9:
                objArr[0] = "parameterAnnotations";
                break;
            case 3:
            case 7:
            case 13:
            case 15:
            case 17:
            default:
                objArr[0] = "propertyDescriptor";
                break;
            case 6:
            case 11:
            case 19:
                objArr[0] = "sourceElement";
                break;
            case 10:
                objArr[0] = "visibility";
                break;
            case 12:
            case ConnectionResult.API_DISABLED /* 23 */:
            case 25:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
                break;
            case 20:
                objArr[0] = "containingClass";
                break;
            case 21:
                objArr[0] = "source";
                break;
            case 22:
            case 24:
            case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                objArr[0] = "enumClass";
                break;
            case 27:
            case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
            case 29:
                objArr[0] = "descriptor";
                break;
            case 30:
            case 32:
            case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
                objArr[0] = "owner";
                break;
        }
        if (i14 == 12) {
            objArr[1] = "createSetter";
        } else if (i14 == 23) {
            objArr[1] = "createEnumValuesMethod";
        } else if (i14 != 25) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
        } else {
            objArr[1] = "createEnumValueOfMethod";
        }
        switch (i14) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "createSetter";
                break;
            case 12:
            case ConnectionResult.API_DISABLED /* 23 */:
            case 25:
                break;
            case 13:
            case 14:
                objArr[2] = "createDefaultGetter";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[2] = "createGetter";
                break;
            case 20:
            case 21:
                objArr[2] = "createPrimaryConstructorForObject";
                break;
            case 22:
                objArr[2] = "createEnumValuesMethod";
                break;
            case 24:
                objArr[2] = "createEnumValueOfMethod";
                break;
            case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                objArr[2] = "createEnumEntriesProperty";
                break;
            case 27:
                objArr[2] = "isEnumValuesMethod";
                break;
            case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
                objArr[2] = "isEnumValueOfMethod";
                break;
            case 29:
                objArr[2] = "isEnumSpecialMethod";
                break;
            case 30:
            case 31:
                objArr[2] = "createExtensionReceiverParameterForCallable";
                break;
            case 32:
            case WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT /* 33 */:
                objArr[2] = "createContextReceiverParameterForCallable";
                break;
            case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
            case PendingPointsDialogFragment.HOTEL_DAYS /* 35 */:
                objArr[2] = "createContextReceiverParameterForClass";
                break;
            default:
                objArr[2] = "createDefaultSetter";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i14 != 12 && i14 != 23 && i14 != 25) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* renamed from: b */
    public static ReceiverParameterDescriptor m128567b(@NotNull CallableDescriptor callableDescriptor, KotlinType kotlinType, Name name, @NotNull Annotations annotations, int i14) {
        if (callableDescriptor == null) {
            m128566a(32);
        }
        if (annotations == null) {
            m128566a(33);
        }
        if (kotlinType == null) {
            return null;
        }
        return new ReceiverParameterDescriptorImpl(callableDescriptor, new ContextReceiver(callableDescriptor, kotlinType, name, null), annotations, NameUtils.m127892a(i14));
    }

    /* renamed from: c */
    public static ReceiverParameterDescriptor m128568c(@NotNull ClassDescriptor classDescriptor, KotlinType kotlinType, Name name, @NotNull Annotations annotations, int i14) {
        if (classDescriptor == null) {
            m128566a(34);
        }
        if (annotations == null) {
            m128566a(35);
        }
        if (kotlinType == null) {
            return null;
        }
        return new ReceiverParameterDescriptorImpl(classDescriptor, new ContextClassReceiver(classDescriptor, kotlinType, name, null), annotations, NameUtils.m127892a(i14));
    }

    @NotNull
    /* renamed from: d */
    public static PropertyGetterDescriptorImpl m128569d(@NotNull PropertyDescriptor propertyDescriptor, @NotNull Annotations annotations) {
        if (propertyDescriptor == null) {
            m128566a(13);
        }
        if (annotations == null) {
            m128566a(14);
        }
        return m128575j(propertyDescriptor, annotations, true, false, false);
    }

    @NotNull
    /* renamed from: e */
    public static PropertySetterDescriptorImpl m128570e(@NotNull PropertyDescriptor propertyDescriptor, @NotNull Annotations annotations, @NotNull Annotations annotations2) {
        if (propertyDescriptor == null) {
            m128566a(0);
        }
        if (annotations == null) {
            m128566a(1);
        }
        if (annotations2 == null) {
            m128566a(2);
        }
        return m128579n(propertyDescriptor, annotations, annotations2, true, false, false, propertyDescriptor.mo124660i());
    }

    /* renamed from: f */
    public static PropertyDescriptor m128571f(@NotNull ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            m128566a(26);
        }
        ModuleDescriptor moduleDescriptorM128603g = DescriptorUtils.m128603g(classDescriptor);
        ClassDescriptor classDescriptorMo91873a = StdlibClassFinderKt.m128788a(moduleDescriptorM128603g).mo91873a(moduleDescriptorM128603g);
        if (classDescriptorMo91873a == null) {
            return null;
        }
        Annotations.Companion companion = Annotations.f161070o0;
        Annotations annotationsM125012b = companion.m125012b();
        Modality modality = Modality.f161004e;
        DescriptorVisibility descriptorVisibility = DescriptorVisibilities.f160985e;
        Name name = StandardNames.f160713e;
        CallableMemberDescriptor.Kind kind = CallableMemberDescriptor.Kind.SYNTHESIZED;
        PropertyDescriptorImpl propertyDescriptorImplM125220P0 = PropertyDescriptorImpl.m125220P0(classDescriptor, annotationsM125012b, modality, descriptorVisibility, false, name, kind, classDescriptor.mo124660i(), false, false, false, false, false, false);
        PropertyGetterDescriptorImpl propertyGetterDescriptorImpl = new PropertyGetterDescriptorImpl(propertyDescriptorImplM125220P0, companion.m125012b(), modality, descriptorVisibility, false, false, false, kind, null, classDescriptor.mo124660i());
        propertyDescriptorImplM125220P0.m125232V0(propertyGetterDescriptorImpl, null);
        SimpleType simpleTypeM129540j = KotlinTypeFactory.m129540j(TypeAttributes.f163804e.m129618j(), classDescriptorMo91873a.mo124665o(), Collections.singletonList(new TypeProjectionImpl(classDescriptor.mo124825t())), false);
        List<? extends TypeParameterDescriptor> list = Collections.EMPTY_LIST;
        propertyDescriptorImplM125220P0.m125238c1(simpleTypeM129540j, list, null, null, list);
        propertyGetterDescriptorImpl.m125265Q0(propertyDescriptorImplM125220P0.getReturnType());
        return propertyDescriptorImplM125220P0;
    }

    @NotNull
    /* renamed from: g */
    public static SimpleFunctionDescriptor m128572g(@NotNull ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            m128566a(24);
        }
        Annotations.Companion companion = Annotations.f161070o0;
        SimpleFunctionDescriptorImpl simpleFunctionDescriptorImplM125271l1 = SimpleFunctionDescriptorImpl.m125271l1(classDescriptor, companion.m125012b(), StandardNames.f160714f, CallableMemberDescriptor.Kind.SYNTHESIZED, classDescriptor.mo124660i());
        ValueParameterDescriptorImpl valueParameterDescriptorImpl = new ValueParameterDescriptorImpl(simpleFunctionDescriptorImplM125271l1, null, 0, companion.m125012b(), Name.m127885m("value"), DescriptorUtilsKt.m128883m(classDescriptor).m124567W(), false, false, false, null, classDescriptor.mo124660i());
        List<ReceiverParameterDescriptor> list = Collections.EMPTY_LIST;
        SimpleFunctionDescriptorImpl simpleFunctionDescriptorImplM125275n1 = simpleFunctionDescriptorImplM125271l1.mo125117R0(null, null, list, list, Collections.singletonList(valueParameterDescriptorImpl), classDescriptor.mo124825t(), Modality.f161004e, DescriptorVisibilities.f160985e);
        if (simpleFunctionDescriptorImplM125275n1 == null) {
            m128566a(25);
        }
        return simpleFunctionDescriptorImplM125275n1;
    }

    @NotNull
    /* renamed from: h */
    public static SimpleFunctionDescriptor m128573h(@NotNull ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            m128566a(22);
        }
        SimpleFunctionDescriptorImpl simpleFunctionDescriptorImplM125271l1 = SimpleFunctionDescriptorImpl.m125271l1(classDescriptor, Annotations.f161070o0.m125012b(), StandardNames.f160712d, CallableMemberDescriptor.Kind.SYNTHESIZED, classDescriptor.mo124660i());
        List<ReceiverParameterDescriptor> list = Collections.EMPTY_LIST;
        SimpleFunctionDescriptorImpl simpleFunctionDescriptorImplM125275n1 = simpleFunctionDescriptorImplM125271l1.mo125117R0(null, null, list, list, list, DescriptorUtilsKt.m128883m(classDescriptor).m124577l(Variance.f163859h, classDescriptor.mo124825t()), Modality.f161004e, DescriptorVisibilities.f160985e);
        if (simpleFunctionDescriptorImplM125275n1 == null) {
            m128566a(23);
        }
        return simpleFunctionDescriptorImplM125275n1;
    }

    /* renamed from: i */
    public static ReceiverParameterDescriptor m128574i(@NotNull CallableDescriptor callableDescriptor, KotlinType kotlinType, @NotNull Annotations annotations) {
        if (callableDescriptor == null) {
            m128566a(30);
        }
        if (annotations == null) {
            m128566a(31);
        }
        if (kotlinType == null) {
            return null;
        }
        return new ReceiverParameterDescriptorImpl(callableDescriptor, new ExtensionReceiver(callableDescriptor, kotlinType, null), annotations);
    }

    @NotNull
    /* renamed from: j */
    public static PropertyGetterDescriptorImpl m128575j(@NotNull PropertyDescriptor propertyDescriptor, @NotNull Annotations annotations, boolean z14, boolean z15, boolean z16) {
        if (propertyDescriptor == null) {
            m128566a(15);
        }
        if (annotations == null) {
            m128566a(16);
        }
        return m128576k(propertyDescriptor, annotations, z14, z15, z16, propertyDescriptor.mo124660i());
    }

    @NotNull
    /* renamed from: k */
    public static PropertyGetterDescriptorImpl m128576k(@NotNull PropertyDescriptor propertyDescriptor, @NotNull Annotations annotations, boolean z14, boolean z15, boolean z16, @NotNull SourceElement sourceElement) {
        if (propertyDescriptor == null) {
            m128566a(17);
        }
        if (annotations == null) {
            m128566a(18);
        }
        if (sourceElement == null) {
            m128566a(19);
        }
        return new PropertyGetterDescriptorImpl(propertyDescriptor, annotations, propertyDescriptor.mo124663l(), propertyDescriptor.getVisibility(), z14, z15, z16, CallableMemberDescriptor.Kind.DECLARATION, null, sourceElement);
    }

    @NotNull
    /* renamed from: l */
    public static ClassConstructorDescriptorImpl m128577l(@NotNull ClassDescriptor classDescriptor, @NotNull SourceElement sourceElement) {
        if (classDescriptor == null) {
            m128566a(20);
        }
        if (sourceElement == null) {
            m128566a(21);
        }
        return new C41276a(classDescriptor, sourceElement, false);
    }

    @NotNull
    /* renamed from: m */
    public static PropertySetterDescriptorImpl m128578m(@NotNull PropertyDescriptor propertyDescriptor, @NotNull Annotations annotations, @NotNull Annotations annotations2, boolean z14, boolean z15, boolean z16, @NotNull DescriptorVisibility descriptorVisibility, @NotNull SourceElement sourceElement) {
        if (propertyDescriptor == null) {
            m128566a(7);
        }
        if (annotations == null) {
            m128566a(8);
        }
        if (annotations2 == null) {
            m128566a(9);
        }
        if (descriptorVisibility == null) {
            m128566a(10);
        }
        if (sourceElement == null) {
            m128566a(11);
        }
        PropertySetterDescriptorImpl propertySetterDescriptorImpl = new PropertySetterDescriptorImpl(propertyDescriptor, annotations, propertyDescriptor.mo124663l(), descriptorVisibility, z14, z15, z16, CallableMemberDescriptor.Kind.DECLARATION, null, sourceElement);
        propertySetterDescriptorImpl.m125269R0(PropertySetterDescriptorImpl.m125266P0(propertySetterDescriptorImpl, propertyDescriptor.getType(), annotations2));
        return propertySetterDescriptorImpl;
    }

    @NotNull
    /* renamed from: n */
    public static PropertySetterDescriptorImpl m128579n(@NotNull PropertyDescriptor propertyDescriptor, @NotNull Annotations annotations, @NotNull Annotations annotations2, boolean z14, boolean z15, boolean z16, @NotNull SourceElement sourceElement) {
        if (propertyDescriptor == null) {
            m128566a(3);
        }
        if (annotations == null) {
            m128566a(4);
        }
        if (annotations2 == null) {
            m128566a(5);
        }
        if (sourceElement == null) {
            m128566a(6);
        }
        return m128578m(propertyDescriptor, annotations, annotations2, z14, z15, z16, propertyDescriptor.getVisibility(), sourceElement);
    }

    /* renamed from: o */
    public static boolean m128580o(@NotNull FunctionDescriptor functionDescriptor) {
        if (functionDescriptor == null) {
            m128566a(29);
        }
        return functionDescriptor.mo124818h() == CallableMemberDescriptor.Kind.SYNTHESIZED && DescriptorUtils.m128584A(functionDescriptor.mo124658b());
    }

    /* renamed from: p */
    public static boolean m128581p(@NotNull FunctionDescriptor functionDescriptor) {
        if (functionDescriptor == null) {
            m128566a(28);
        }
        return functionDescriptor.getName().equals(StandardNames.f160714f) && m128580o(functionDescriptor);
    }

    /* renamed from: q */
    public static boolean m128582q(@NotNull FunctionDescriptor functionDescriptor) {
        if (functionDescriptor == null) {
            m128566a(27);
        }
        return functionDescriptor.getName().equals(StandardNames.f160712d) && m128580o(functionDescriptor);
    }
}
