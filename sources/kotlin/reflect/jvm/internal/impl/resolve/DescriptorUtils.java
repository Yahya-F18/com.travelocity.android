package kotlin.reflect.jvm.internal.impl.resolve;

import com.appsflyer.attribution.RequestError;
import com.expedia.account.presenter.Presenter;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.GuestsPickerUtils;
import com.expedia.bookings.webview.WebViewConstants;
import com.expedia.bookingservicing.common.tracking.TrackingConstantsKt;
import com.expedia.cars.utils.TimeFormattersKt;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.google.android.gms.maps.model.PinConfig;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.UnsignedTypes;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceFile;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public class DescriptorUtils {

    /* renamed from: a */
    public static final FqName f163269a = new FqName("kotlin.jvm.JvmName");

    private DescriptorUtils() {
    }

    /* renamed from: A */
    public static boolean m128584A(DeclarationDescriptor declarationDescriptor) {
        return m128587D(declarationDescriptor, ClassKind.f160972g);
    }

    /* renamed from: B */
    public static boolean m128585B(@NotNull DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m128597a(36);
        }
        return m128587D(declarationDescriptor, ClassKind.f160973h);
    }

    /* renamed from: C */
    public static boolean m128586C(DeclarationDescriptor declarationDescriptor) {
        return m128587D(declarationDescriptor, ClassKind.f160971f);
    }

    /* renamed from: D */
    public static boolean m128587D(DeclarationDescriptor declarationDescriptor, @NotNull ClassKind classKind) {
        if (classKind == null) {
            m128597a(37);
        }
        return (declarationDescriptor instanceof ClassDescriptor) && ((ClassDescriptor) declarationDescriptor).mo124659h() == classKind;
    }

    /* renamed from: E */
    public static boolean m128588E(@NotNull DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m128597a(1);
        }
        while (declarationDescriptor != null) {
            if (m128617u(declarationDescriptor) || m128621y(declarationDescriptor)) {
                return true;
            }
            declarationDescriptor = declarationDescriptor.mo124658b();
        }
        return false;
    }

    /* renamed from: F */
    public static boolean m128589F(@NotNull KotlinType kotlinType, @NotNull DeclarationDescriptor declarationDescriptor) {
        if (kotlinType == null) {
            m128597a(30);
        }
        if (declarationDescriptor == null) {
            m128597a(31);
        }
        ClassifierDescriptor classifierDescriptorMo124677c = kotlinType.mo128792M0().mo124677c();
        if (classifierDescriptorMo124677c == null) {
            return false;
        }
        DeclarationDescriptor declarationDescriptorMo124810a = classifierDescriptorMo124677c.mo125214K0();
        return (declarationDescriptorMo124810a instanceof ClassifierDescriptor) && (declarationDescriptor instanceof ClassifierDescriptor) && ((ClassifierDescriptor) declarationDescriptor).mo124665o().equals(((ClassifierDescriptor) declarationDescriptorMo124810a).mo124665o());
    }

    /* renamed from: G */
    public static boolean m128590G(DeclarationDescriptor declarationDescriptor) {
        return (m128587D(declarationDescriptor, ClassKind.f160970e) || m128587D(declarationDescriptor, ClassKind.f160971f)) && ((ClassDescriptor) declarationDescriptor).mo124663l() == Modality.f161005f;
    }

    /* renamed from: H */
    public static boolean m128591H(@NotNull ClassDescriptor classDescriptor, @NotNull ClassDescriptor classDescriptor2) {
        if (classDescriptor == null) {
            m128597a(28);
        }
        if (classDescriptor2 == null) {
            m128597a(29);
        }
        return m128592I(classDescriptor.mo124825t(), classDescriptor2.mo125214K0());
    }

    /* renamed from: I */
    public static boolean m128592I(@NotNull KotlinType kotlinType, @NotNull DeclarationDescriptor declarationDescriptor) {
        if (kotlinType == null) {
            m128597a(32);
        }
        if (declarationDescriptor == null) {
            m128597a(33);
        }
        if (m128589F(kotlinType, declarationDescriptor)) {
            return true;
        }
        Iterator<KotlinType> it = kotlinType.mo128792M0().mo125053f().iterator();
        while (it.hasNext()) {
            if (m128592I(it.next(), declarationDescriptor)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: J */
    public static boolean m128593J(DeclarationDescriptor declarationDescriptor) {
        return declarationDescriptor != null && (declarationDescriptor.mo124658b() instanceof PackageFragmentDescriptor);
    }

    /* renamed from: K */
    public static boolean m128594K(@NotNull VariableDescriptor variableDescriptor, @NotNull KotlinType kotlinType) {
        if (variableDescriptor == null) {
            m128597a(66);
        }
        if (kotlinType == null) {
            m128597a(67);
        }
        if (variableDescriptor.mo124991D() || KotlinTypeKt.m129553a(kotlinType)) {
            return false;
        }
        if (TypeUtils.m129700b(kotlinType)) {
            return true;
        }
        KotlinBuiltIns kotlinBuiltInsM128883m = DescriptorUtilsKt.m128883m(variableDescriptor);
        if (!KotlinBuiltIns.m124540s0(kotlinType)) {
            KotlinTypeChecker kotlinTypeChecker = KotlinTypeChecker.f163875a;
            if (!kotlinTypeChecker.mo129807a(kotlinBuiltInsM128883m.m124567W(), kotlinType) && !kotlinTypeChecker.mo129807a(kotlinBuiltInsM128883m.m124558K().mo124825t(), kotlinType) && !kotlinTypeChecker.mo129807a(kotlinBuiltInsM128883m.m124574i(), kotlinType) && !UnsignedTypes.m124633d(kotlinType)) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    /* renamed from: L */
    public static <D extends CallableMemberDescriptor> D m128595L(@NotNull D d14) {
        if (d14 == null) {
            m128597a(59);
        }
        while (d14.mo124818h() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
            Collection<? extends CallableMemberDescriptor> collectionMo124812g = d14.mo124812g();
            if (collectionMo124812g.isEmpty()) {
                throw new IllegalStateException("Fake override should have at least one overridden descriptor: " + d14);
            }
            d14 = (D) collectionMo124812g.iterator().next();
        }
        return d14;
    }

    @NotNull
    /* renamed from: M */
    public static <D extends DeclarationDescriptorWithVisibility> D m128596M(@NotNull D d14) {
        if (d14 == null) {
            m128597a(64);
        }
        if (d14 instanceof CallableMemberDescriptor) {
            return m128595L((CallableMemberDescriptor) d14);
        }
        if (d14 == null) {
            m128597a(65);
        }
        return d14;
    }

    /* renamed from: a */
    public static /* synthetic */ void m128597a(int i14) {
        String str;
        int i15;
        switch (i14) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case GuestsPickerUtils.MAX_RAIL_SENIORS_AGE /* 62 */:
            case Constants.MERCH_WEB_VIEW_REQUEST_CODE /* 63 */:
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
            case 72:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case SuggestionResultType.FLIGHT /* 96 */:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i14) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case GuestsPickerUtils.MAX_RAIL_SENIORS_AGE /* 62 */:
            case Constants.MERCH_WEB_VIEW_REQUEST_CODE /* 63 */:
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
            case 72:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case SuggestionResultType.FLIGHT /* 96 */:
                i15 = 2;
                break;
            default:
                i15 = 3;
                break;
        }
        Object[] objArr = new Object[i15];
        switch (i14) {
            case 1:
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 11:
            case 13:
            case 14:
            case 15:
            case 21:
            case ConnectionResult.API_DISABLED /* 23 */:
            case 24:
            case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
            case PendingPointsDialogFragment.HOTEL_DAYS /* 35 */:
            case 36:
            case 57:
            case 58:
            case 59:
            case Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE /* 61 */:
            case 64:
            case 82:
            case TimeFormattersKt.CAR_MAX_TIME_INTERVAL_VALUE /* 95 */:
            case 97:
                objArr[0] = "descriptor";
                break;
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case GuestsPickerUtils.MAX_RAIL_SENIORS_AGE /* 62 */:
            case Constants.MERCH_WEB_VIEW_REQUEST_CODE /* 63 */:
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
            case 72:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case SuggestionResultType.FLIGHT /* 96 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
            case 16:
                objArr[0] = "first";
                break;
            case 17:
                objArr[0] = "second";
                break;
            case 18:
            case 19:
                objArr[0] = "aClass";
                break;
            case 20:
                objArr[0] = "kotlinType";
                break;
            case 25:
                objArr[0] = "declarationDescriptor";
                break;
            case PinConfig.BITMAP_WIDTH_DP /* 26 */:
            case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
                objArr[0] = "subClass";
                break;
            case 27:
            case 29:
            case WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT /* 33 */:
                objArr[0] = "superClass";
                break;
            case 30:
            case 32:
            case PendingPointsDialogFragment.CRUISE_DAYS /* 45 */:
            case 67:
                objArr[0] = "type";
                break;
            case 31:
                objArr[0] = "other";
                break;
            case PinConfig.BITMAP_LENGTH_DP /* 37 */:
                objArr[0] = "classKind";
                break;
            case 38:
            case 39:
            case RequestError.NO_DEV_KEY /* 41 */:
            case 44:
            case 48:
            case 54:
            case 68:
            case 69:
            case TrackingConstantsKt.BOOKING_SERVICING_CANCEL_SCREEN_CONFIRM_FUNNEL_LOC_FLIGHT /* 70 */:
            case 77:
            case 78:
                objArr[0] = "classDescriptor";
                break;
            case 46:
                objArr[0] = "typeConstructor";
                break;
            case 55:
                objArr[0] = "innerClassName";
                break;
            case 56:
                objArr[0] = "location";
                break;
            case 66:
                objArr[0] = "variable";
                break;
            case 71:
                objArr[0] = PhoneLaunchActivity.TAG;
                break;
            case 73:
                objArr[0] = "current";
                break;
            case 74:
                objArr[0] = "result";
                break;
            case 75:
                objArr[0] = "memberDescriptor";
                break;
            case 79:
            case 80:
            case 81:
                objArr[0] = "annotated";
                break;
            case 85:
            case 87:
            case 90:
            case 92:
                objArr[0] = "scope";
                break;
            case 88:
            case 91:
            case 93:
                objArr[0] = "name";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i14) {
            case 4:
                objArr[1] = "getFqNameSafe";
                break;
            case 7:
                objArr[1] = "getFqNameUnsafe";
                break;
            case 9:
            case 10:
                objArr[1] = "getFqNameFromTopLevelClass";
                break;
            case 12:
                objArr[1] = "getClassIdForNonLocalClass";
                break;
            case 22:
                objArr[1] = "getContainingModule";
                break;
            case 40:
                objArr[1] = "getSuperclassDescriptors";
                break;
            case 42:
            case 43:
                objArr[1] = "getSuperClassType";
                break;
            case 47:
                objArr[1] = "getClassDescriptorForTypeConstructor";
                break;
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
                objArr[1] = "getDefaultConstructorVisibility";
                break;
            case 60:
                objArr[1] = "unwrapFakeOverride";
                break;
            case GuestsPickerUtils.MAX_RAIL_SENIORS_AGE /* 62 */:
            case Constants.MERCH_WEB_VIEW_REQUEST_CODE /* 63 */:
                objArr[1] = "unwrapSubstitutionOverride";
                break;
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                objArr[1] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case 72:
                objArr[1] = "getAllOverriddenDescriptors";
                break;
            case 76:
                objArr[1] = "getAllOverriddenDeclarations";
                break;
            case 83:
            case 84:
                objArr[1] = "getContainingSourceFile";
                break;
            case 86:
                objArr[1] = "getAllDescriptors";
                break;
            case 89:
                objArr[1] = "getFunctionByName";
                break;
            case 94:
                objArr[1] = "getPropertyByName";
                break;
            case SuggestionResultType.FLIGHT /* 96 */:
                objArr[1] = "getDirectMember";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
        }
        switch (i14) {
            case 1:
                objArr[2] = "isLocal";
                break;
            case 2:
                objArr[2] = "getFqName";
                break;
            case 3:
                objArr[2] = "getFqNameSafe";
                break;
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case GuestsPickerUtils.MAX_RAIL_SENIORS_AGE /* 62 */:
            case Constants.MERCH_WEB_VIEW_REQUEST_CODE /* 63 */:
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
            case 72:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case SuggestionResultType.FLIGHT /* 96 */:
                break;
            case 5:
                objArr[2] = "getFqNameSafeIfPossible";
                break;
            case 6:
                objArr[2] = "getFqNameUnsafe";
                break;
            case 8:
                objArr[2] = "getFqNameFromTopLevelClass";
                break;
            case 11:
                objArr[2] = "getClassIdForNonLocalClass";
                break;
            case 13:
                objArr[2] = "isExtension";
                break;
            case 14:
                objArr[2] = "isOverride";
                break;
            case 15:
                objArr[2] = "isStaticDeclaration";
                break;
            case 16:
            case 17:
                objArr[2] = "areInSameModule";
                break;
            case 18:
            case 19:
                objArr[2] = "getParentOfType";
                break;
            case 20:
            case ConnectionResult.API_DISABLED /* 23 */:
                objArr[2] = "getContainingModuleOrNull";
                break;
            case 21:
                objArr[2] = "getContainingModule";
                break;
            case 24:
                objArr[2] = "getContainingClass";
                break;
            case 25:
                objArr[2] = "isAncestor";
                break;
            case PinConfig.BITMAP_WIDTH_DP /* 26 */:
            case 27:
                objArr[2] = "isDirectSubclass";
                break;
            case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
            case 29:
                objArr[2] = "isSubclass";
                break;
            case 30:
            case 31:
                objArr[2] = "isSameClass";
                break;
            case 32:
            case WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT /* 33 */:
                objArr[2] = "isSubtypeOfClass";
                break;
            case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
                objArr[2] = "isAnonymousObject";
                break;
            case PendingPointsDialogFragment.HOTEL_DAYS /* 35 */:
                objArr[2] = "isAnonymousFunction";
                break;
            case 36:
                objArr[2] = "isEnumEntry";
                break;
            case PinConfig.BITMAP_LENGTH_DP /* 37 */:
                objArr[2] = "isKindOf";
                break;
            case 38:
                objArr[2] = "hasAbstractMembers";
                break;
            case 39:
                objArr[2] = "getSuperclassDescriptors";
                break;
            case RequestError.NO_DEV_KEY /* 41 */:
                objArr[2] = "getSuperClassType";
                break;
            case 44:
                objArr[2] = "getSuperClassDescriptor";
                break;
            case PendingPointsDialogFragment.CRUISE_DAYS /* 45 */:
                objArr[2] = "getClassDescriptorForType";
                break;
            case 46:
                objArr[2] = "getClassDescriptorForTypeConstructor";
                break;
            case 48:
                objArr[2] = "getDefaultConstructorVisibility";
                break;
            case 54:
            case 55:
            case 56:
                objArr[2] = "getInnerClassByName";
                break;
            case 57:
                objArr[2] = "isStaticNestedClass";
                break;
            case 58:
                objArr[2] = "isTopLevelOrInnerClass";
                break;
            case 59:
                objArr[2] = "unwrapFakeOverride";
                break;
            case Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE /* 61 */:
                objArr[2] = "unwrapSubstitutionOverride";
                break;
            case 64:
                objArr[2] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case 66:
            case 67:
                objArr[2] = "shouldRecordInitializerForProperty";
                break;
            case 68:
                objArr[2] = "classCanHaveAbstractFakeOverride";
                break;
            case 69:
                objArr[2] = "classCanHaveAbstractDeclaration";
                break;
            case TrackingConstantsKt.BOOKING_SERVICING_CANCEL_SCREEN_CONFIRM_FUNNEL_LOC_FLIGHT /* 70 */:
                objArr[2] = "classCanHaveOpenMembers";
                break;
            case 71:
                objArr[2] = "getAllOverriddenDescriptors";
                break;
            case 73:
            case 74:
                objArr[2] = "collectAllOverriddenDescriptors";
                break;
            case 75:
                objArr[2] = "getAllOverriddenDeclarations";
                break;
            case 77:
                objArr[2] = "isSingletonOrAnonymousObject";
                break;
            case 78:
                objArr[2] = "canHaveDeclaredConstructors";
                break;
            case 79:
                objArr[2] = "getJvmName";
                break;
            case 80:
                objArr[2] = "findJvmNameAnnotation";
                break;
            case 81:
                objArr[2] = "hasJvmNameAnnotation";
                break;
            case 82:
                objArr[2] = "getContainingSourceFile";
                break;
            case 85:
                objArr[2] = "getAllDescriptors";
                break;
            case 87:
            case 88:
                objArr[2] = "getFunctionByName";
                break;
            case 90:
            case 91:
                objArr[2] = "getFunctionByNameOrNull";
                break;
            case 92:
            case 93:
                objArr[2] = "getPropertyByName";
                break;
            case TimeFormattersKt.CAR_MAX_TIME_INTERVAL_VALUE /* 95 */:
                objArr[2] = "getDirectMember";
                break;
            case 97:
                objArr[2] = "isMethodOfAny";
                break;
            default:
                objArr[2] = "getDispatchReceiverParameterIfNeeded";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i14) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case GuestsPickerUtils.MAX_RAIL_SENIORS_AGE /* 62 */:
            case Constants.MERCH_WEB_VIEW_REQUEST_CODE /* 63 */:
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
            case 72:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case SuggestionResultType.FLIGHT /* 96 */:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    /* renamed from: b */
    public static boolean m128598b(@NotNull DeclarationDescriptor declarationDescriptor, @NotNull DeclarationDescriptor declarationDescriptor2) {
        if (declarationDescriptor == null) {
            m128597a(16);
        }
        if (declarationDescriptor2 == null) {
            m128597a(17);
        }
        return m128603g(declarationDescriptor).equals(m128603g(declarationDescriptor2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static <D extends CallableDescriptor> void m128599c(@NotNull D d14, @NotNull Set<D> set) {
        if (d14 == null) {
            m128597a(73);
        }
        if (set == 0) {
            m128597a(74);
        }
        if (set.contains(d14)) {
            return;
        }
        Iterator<? extends CallableDescriptor> it = d14.mo125214K0().mo124812g().iterator();
        while (it.hasNext()) {
            CallableDescriptor callableDescriptorMo124810a = it.next().mo125214K0();
            m128599c(callableDescriptorMo124810a, set);
            set.add(callableDescriptorMo124810a);
        }
    }

    @NotNull
    /* renamed from: d */
    public static <D extends CallableDescriptor> Set<D> m128600d(@NotNull D d14) {
        if (d14 == null) {
            m128597a(71);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        m128599c(d14.mo125214K0(), linkedHashSet);
        return linkedHashSet;
    }

    @NotNull
    /* renamed from: e */
    public static ClassDescriptor m128601e(@NotNull KotlinType kotlinType) {
        if (kotlinType == null) {
            m128597a(45);
        }
        return m128602f(kotlinType.mo128792M0());
    }

    @NotNull
    /* renamed from: f */
    public static ClassDescriptor m128602f(@NotNull TypeConstructor typeConstructor) {
        if (typeConstructor == null) {
            m128597a(46);
        }
        ClassDescriptor classDescriptor = (ClassDescriptor) typeConstructor.mo124677c();
        if (classDescriptor == null) {
            m128597a(47);
        }
        return classDescriptor;
    }

    @NotNull
    /* renamed from: g */
    public static ModuleDescriptor m128603g(@NotNull DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m128597a(21);
        }
        ModuleDescriptor moduleDescriptorM128604h = m128604h(declarationDescriptor);
        if (moduleDescriptorM128604h == null) {
            m128597a(22);
        }
        return moduleDescriptorM128604h;
    }

    /* renamed from: h */
    public static ModuleDescriptor m128604h(@NotNull DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m128597a(23);
        }
        while (declarationDescriptor != null) {
            if (declarationDescriptor instanceof ModuleDescriptor) {
                return (ModuleDescriptor) declarationDescriptor;
            }
            if (declarationDescriptor instanceof PackageViewDescriptor) {
                return ((PackageViewDescriptor) declarationDescriptor).mo124944F0();
            }
            declarationDescriptor = declarationDescriptor.mo124658b();
        }
        return null;
    }

    /* renamed from: i */
    public static ModuleDescriptor m128605i(@NotNull KotlinType kotlinType) {
        if (kotlinType == null) {
            m128597a(20);
        }
        ClassifierDescriptor classifierDescriptorMo124677c = kotlinType.mo128792M0().mo124677c();
        if (classifierDescriptorMo124677c == null) {
            return null;
        }
        return m128604h(classifierDescriptorMo124677c);
    }

    @NotNull
    /* renamed from: j */
    public static SourceFile m128606j(@NotNull DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m128597a(82);
        }
        if (declarationDescriptor instanceof PropertySetterDescriptor) {
            declarationDescriptor = ((PropertySetterDescriptor) declarationDescriptor).mo124952j0();
        }
        if (declarationDescriptor instanceof DeclarationDescriptorWithSource) {
            SourceFile sourceFileMo124965b = ((DeclarationDescriptorWithSource) declarationDescriptor).mo124660i().mo124965b();
            if (sourceFileMo124965b == null) {
                m128597a(83);
            }
            return sourceFileMo124965b;
        }
        SourceFile sourceFile = SourceFile.f161033a;
        if (sourceFile == null) {
            m128597a(84);
        }
        return sourceFile;
    }

    @NotNull
    /* renamed from: k */
    public static DescriptorVisibility m128607k(@NotNull ClassDescriptor classDescriptor, boolean z14) {
        if (classDescriptor == null) {
            m128597a(48);
        }
        ClassKind classKindMo124659h = classDescriptor.mo124659h();
        if (classKindMo124659h == ClassKind.f160972g || classKindMo124659h.m124828b()) {
            DescriptorVisibility descriptorVisibility = DescriptorVisibilities.f160981a;
            if (descriptorVisibility == null) {
                m128597a(49);
            }
            return descriptorVisibility;
        }
        if (m128590G(classDescriptor)) {
            if (z14) {
                DescriptorVisibility descriptorVisibility2 = DescriptorVisibilities.f160983c;
                if (descriptorVisibility2 == null) {
                    m128597a(50);
                }
                return descriptorVisibility2;
            }
            DescriptorVisibility descriptorVisibility3 = DescriptorVisibilities.f160981a;
            if (descriptorVisibility3 == null) {
                m128597a(51);
            }
            return descriptorVisibility3;
        }
        if (m128617u(classDescriptor)) {
            DescriptorVisibility descriptorVisibility4 = DescriptorVisibilities.f160992l;
            if (descriptorVisibility4 == null) {
                m128597a(52);
            }
            return descriptorVisibility4;
        }
        DescriptorVisibility descriptorVisibility5 = DescriptorVisibilities.f160985e;
        if (descriptorVisibility5 == null) {
            m128597a(53);
        }
        return descriptorVisibility5;
    }

    /* renamed from: l */
    public static ReceiverParameterDescriptor m128608l(@NotNull DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m128597a(0);
        }
        if (declarationDescriptor instanceof ClassDescriptor) {
            return ((ClassDescriptor) declarationDescriptor).mo124823W();
        }
        return null;
    }

    @NotNull
    /* renamed from: m */
    public static FqNameUnsafe m128609m(@NotNull DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m128597a(2);
        }
        FqName fqNameM128611o = m128611o(declarationDescriptor);
        return fqNameM128611o != null ? fqNameM128611o.m127861j() : m128612p(declarationDescriptor);
    }

    @NotNull
    /* renamed from: n */
    public static FqName m128610n(@NotNull DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m128597a(3);
        }
        FqName fqNameM128611o = m128611o(declarationDescriptor);
        if (fqNameM128611o == null) {
            fqNameM128611o = m128612p(declarationDescriptor).m127874l();
        }
        if (fqNameM128611o == null) {
            m128597a(4);
        }
        return fqNameM128611o;
    }

    /* renamed from: o */
    public static FqName m128611o(@NotNull DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m128597a(5);
        }
        if ((declarationDescriptor instanceof ModuleDescriptor) || ErrorUtils.m129900m(declarationDescriptor)) {
            return FqName.f162856c;
        }
        if (declarationDescriptor instanceof PackageViewDescriptor) {
            return ((PackageViewDescriptor) declarationDescriptor).mo124946e();
        }
        if (declarationDescriptor instanceof PackageFragmentDescriptor) {
            return ((PackageFragmentDescriptor) declarationDescriptor).mo124932e();
        }
        return null;
    }

    @NotNull
    /* renamed from: p */
    public static FqNameUnsafe m128612p(@NotNull DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m128597a(6);
        }
        FqNameUnsafe fqNameUnsafeM127865c = m128609m(declarationDescriptor.mo124658b()).m127865c(declarationDescriptor.getName());
        if (fqNameUnsafeM127865c == null) {
            m128597a(7);
        }
        return fqNameUnsafeM127865c;
    }

    /* renamed from: q */
    public static <D extends DeclarationDescriptor> D m128613q(DeclarationDescriptor declarationDescriptor, @NotNull Class<D> cls) {
        if (cls == null) {
            m128597a(18);
        }
        return (D) m128614r(declarationDescriptor, cls, true);
    }

    /* renamed from: r */
    public static <D extends DeclarationDescriptor> D m128614r(DeclarationDescriptor declarationDescriptor, @NotNull Class<D> cls, boolean z14) {
        if (cls == null) {
            m128597a(19);
        }
        if (declarationDescriptor == null) {
            return null;
        }
        if (z14) {
            declarationDescriptor = (D) declarationDescriptor.mo124658b();
        }
        while (declarationDescriptor != null) {
            if (cls.isInstance(declarationDescriptor)) {
                return (D) declarationDescriptor;
            }
            declarationDescriptor = (D) declarationDescriptor.mo124658b();
        }
        return null;
    }

    /* renamed from: s */
    public static ClassDescriptor m128615s(@NotNull ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            m128597a(44);
        }
        Iterator<KotlinType> it = classDescriptor.mo124665o().mo125053f().iterator();
        while (it.hasNext()) {
            ClassDescriptor classDescriptorM128601e = m128601e(it.next());
            if (classDescriptorM128601e.mo124659h() != ClassKind.f160971f) {
                return classDescriptorM128601e;
            }
        }
        return null;
    }

    /* renamed from: t */
    public static boolean m128616t(DeclarationDescriptor declarationDescriptor) {
        return m128587D(declarationDescriptor, ClassKind.f160974i);
    }

    /* renamed from: u */
    public static boolean m128617u(@NotNull DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m128597a(34);
        }
        return m128618v(declarationDescriptor) && declarationDescriptor.getName().equals(SpecialNames.f162873b);
    }

    /* renamed from: v */
    public static boolean m128618v(DeclarationDescriptor declarationDescriptor) {
        return m128587D(declarationDescriptor, ClassKind.f160970e);
    }

    /* renamed from: w */
    public static boolean m128619w(DeclarationDescriptor declarationDescriptor) {
        return m128618v(declarationDescriptor) || m128584A(declarationDescriptor);
    }

    /* renamed from: x */
    public static boolean m128620x(DeclarationDescriptor declarationDescriptor) {
        return m128587D(declarationDescriptor, ClassKind.f160975j) && ((ClassDescriptor) declarationDescriptor).mo124664n0();
    }

    /* renamed from: y */
    public static boolean m128621y(DeclarationDescriptor declarationDescriptor) {
        return (declarationDescriptor instanceof DeclarationDescriptorWithVisibility) && ((DeclarationDescriptorWithVisibility) declarationDescriptor).getVisibility() == DescriptorVisibilities.f160986f;
    }

    /* renamed from: z */
    public static boolean m128622z(@NotNull ClassDescriptor classDescriptor, @NotNull ClassDescriptor classDescriptor2) {
        if (classDescriptor == null) {
            m128597a(26);
        }
        if (classDescriptor2 == null) {
            m128597a(27);
        }
        Iterator<KotlinType> it = classDescriptor.mo124665o().mo125053f().iterator();
        while (it.hasNext()) {
            if (m128589F(it.next(), classDescriptor2.mo125214K0())) {
                return true;
            }
        }
        return false;
    }
}
