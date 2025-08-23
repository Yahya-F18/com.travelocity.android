package kotlin.reflect.jvm.internal.impl.builtins;

import com.appsflyer.attribution.RequestError;
import com.expedia.account.presenter.Presenter;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.GuestsPickerUtils;
import com.expedia.bookings.webview.WebViewConstants;
import com.expedia.bookingservicing.common.tracking.TrackingConstantsKt;
import com.expedia.cars.utils.TimeFormattersKt;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.google.android.gms.maps.model.PinConfig;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.quantummetric.instrument.BuildConfig;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.builtins.functions.BuiltInFictitiousFunctionClassFactory;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributesKt;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public abstract class KotlinBuiltIns {

    /* renamed from: g */
    public static final Name f160657g = Name.m127887r("<built-ins module>");

    /* renamed from: a */
    public ModuleDescriptorImpl f160658a;

    /* renamed from: b */
    public NotNullLazyValue<ModuleDescriptorImpl> f160659b;

    /* renamed from: c */
    public final NotNullLazyValue<C41139e> f160660c;

    /* renamed from: d */
    public final NotNullLazyValue<Collection<PackageViewDescriptor>> f160661d;

    /* renamed from: e */
    public final MemoizedFunctionToNotNull<Name, ClassDescriptor> f160662e;

    /* renamed from: f */
    public final StorageManager f160663f;

    /* renamed from: kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns$a */
    public class C41135a implements Function0<Collection<PackageViewDescriptor>> {
        public C41135a() {
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Collection<PackageViewDescriptor> invoke() {
            return Arrays.asList(KotlinBuiltIns.this.m124583r().mo124914O(StandardNames.f160701A), KotlinBuiltIns.this.m124583r().mo124914O(StandardNames.f160703C), KotlinBuiltIns.this.m124583r().mo124914O(StandardNames.f160704D), KotlinBuiltIns.this.m124583r().mo124914O(StandardNames.f160702B));
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns$b */
    public class C41136b implements Function0<C41139e> {
        public C41136b() {
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C41139e invoke() {
            EnumMap enumMap = new EnumMap(PrimitiveType.class);
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            for (PrimitiveType primitiveType : PrimitiveType.values()) {
                SimpleType simpleTypeM124582q = KotlinBuiltIns.this.m124582q(primitiveType.m124605r().m127888b());
                SimpleType simpleTypeM124582q2 = KotlinBuiltIns.this.m124582q(primitiveType.m124603p().m127888b());
                enumMap.put((EnumMap) primitiveType, (PrimitiveType) simpleTypeM124582q2);
                map.put(simpleTypeM124582q, simpleTypeM124582q2);
                map2.put(simpleTypeM124582q2, simpleTypeM124582q);
            }
            return new C41139e(enumMap, map, map2, null);
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns$c */
    public class C41137c implements Function1<Name, ClassDescriptor> {
        public C41137c() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ClassDescriptor invoke(Name name) {
            ClassifierDescriptor classifierDescriptorMo125812f = KotlinBuiltIns.this.m124584s().mo125812f(name, NoLookupLocation.f161468g);
            if (classifierDescriptorMo125812f == null) {
                throw new AssertionError("Built-in class " + StandardNames.f160701A.m127854c(name) + " is not found");
            }
            if (classifierDescriptorMo125812f instanceof ClassDescriptor) {
                return (ClassDescriptor) classifierDescriptorMo125812f;
            }
            throw new AssertionError("Must be a class descriptor " + name + ", but was " + classifierDescriptorMo125812f);
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns$d */
    public class C41138d implements Function0<Void> {

        /* renamed from: d */
        public final /* synthetic */ ModuleDescriptorImpl f160667d;

        public C41138d(ModuleDescriptorImpl moduleDescriptorImpl) {
            this.f160667d = moduleDescriptorImpl;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void invoke() {
            if (KotlinBuiltIns.this.f160658a == null) {
                KotlinBuiltIns.this.f160658a = this.f160667d;
                return null;
            }
            throw new AssertionError("Built-ins module is already set: " + KotlinBuiltIns.this.f160658a + " (attempting to reset to " + this.f160667d + ")");
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns$e */
    public static class C41139e {

        /* renamed from: a */
        public final Map<PrimitiveType, SimpleType> f160669a;

        /* renamed from: b */
        public final Map<KotlinType, SimpleType> f160670b;

        /* renamed from: c */
        public final Map<SimpleType, SimpleType> f160671c;

        public /* synthetic */ C41139e(Map map, Map map2, Map map3, C41135a c41135a) {
            this(map, map2, map3);
        }

        /* renamed from: a */
        public static /* synthetic */ void m124596a(int i14) {
            Object[] objArr = new Object[3];
            if (i14 == 1) {
                objArr[0] = "primitiveKotlinTypeToKotlinArrayType";
            } else if (i14 != 2) {
                objArr[0] = "primitiveTypeToArrayKotlinType";
            } else {
                objArr[0] = "kotlinArrayTypeToPrimitiveKotlinType";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$Primitives";
            objArr[2] = "<init>";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        public C41139e(@NotNull Map<PrimitiveType, SimpleType> map, @NotNull Map<KotlinType, SimpleType> map2, @NotNull Map<SimpleType, SimpleType> map3) {
            if (map == null) {
                m124596a(0);
            }
            if (map2 == null) {
                m124596a(1);
            }
            if (map3 == null) {
                m124596a(2);
            }
            this.f160669a = map;
            this.f160670b = map2;
            this.f160671c = map3;
        }
    }

    public KotlinBuiltIns(@NotNull StorageManager storageManager) {
        if (storageManager == null) {
            m124517a(0);
        }
        this.f160663f = storageManager;
        this.f160661d = storageManager.mo129359e(new C41135a());
        this.f160660c = storageManager.mo129359e(new C41136b());
        this.f160662e = storageManager.mo129363i(new C41137c());
    }

    /* renamed from: A */
    public static KotlinType m124509A(@NotNull KotlinType kotlinType, @NotNull ModuleDescriptor moduleDescriptor) {
        ClassId classIdM128884n;
        ClassId classIdM124634a;
        ClassDescriptor classDescriptorM124876b;
        if (kotlinType == null) {
            m124517a(72);
        }
        if (moduleDescriptor == null) {
            m124517a(73);
        }
        ClassifierDescriptor classifierDescriptorMo124677c = kotlinType.mo128792M0().mo124677c();
        if (classifierDescriptorMo124677c == null) {
            return null;
        }
        UnsignedTypes unsignedTypes = UnsignedTypes.f160846a;
        if (!unsignedTypes.m124635b(classifierDescriptorMo124677c.getName()) || (classIdM128884n = DescriptorUtilsKt.m128884n(classifierDescriptorMo124677c)) == null || (classIdM124634a = unsignedTypes.m124634a(classIdM128884n)) == null || (classDescriptorM124876b = FindClassInModuleKt.m124876b(moduleDescriptor, classIdM124634a)) == null) {
            return null;
        }
        return classDescriptorM124876b.mo124825t();
    }

    /* renamed from: A0 */
    public static boolean m124510A0(@NotNull KotlinType kotlinType) {
        if (kotlinType == null) {
            m124517a(130);
        }
        return m124530i0(kotlinType, StandardNames.FqNames.f160752I0.m127861j());
    }

    /* renamed from: B0 */
    public static boolean m124511B0(@NotNull DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m124517a(10);
        }
        while (declarationDescriptor != null) {
            if (declarationDescriptor instanceof PackageFragmentDescriptor) {
                return ((PackageFragmentDescriptor) declarationDescriptor).mo124932e().m127860i(StandardNames.f160734z);
            }
            declarationDescriptor = declarationDescriptor.mo124658b();
        }
        return false;
    }

    /* renamed from: C0 */
    public static boolean m124512C0(@NotNull KotlinType kotlinType) {
        if (kotlinType == null) {
            m124517a(143);
        }
        return m124534m0(kotlinType, StandardNames.FqNames.f160786f);
    }

    /* renamed from: D0 */
    public static boolean m124513D0(@NotNull KotlinType kotlinType) {
        if (kotlinType == null) {
            m124517a(133);
        }
        return m124545x0(kotlinType) || m124510A0(kotlinType) || m124546y0(kotlinType) || m124547z0(kotlinType);
    }

    /* renamed from: N */
    public static PrimitiveType m124514N(@NotNull KotlinType kotlinType) {
        if (kotlinType == null) {
            m124517a(93);
        }
        ClassifierDescriptor classifierDescriptorMo124677c = kotlinType.mo128792M0().mo124677c();
        if (classifierDescriptorMo124677c == null) {
            return null;
        }
        return m124515P(classifierDescriptorMo124677c);
    }

    /* renamed from: P */
    public static PrimitiveType m124515P(@NotNull DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m124517a(78);
        }
        if (StandardNames.FqNames.f160760M0.contains(declarationDescriptor.getName())) {
            return StandardNames.FqNames.f160764O0.get(DescriptorUtils.m128609m(declarationDescriptor));
        }
        return null;
    }

    /* renamed from: S */
    public static PrimitiveType m124516S(@NotNull DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m124517a(77);
        }
        if (StandardNames.FqNames.f160758L0.contains(declarationDescriptor.getName())) {
            return StandardNames.FqNames.f160762N0.get(DescriptorUtils.m128609m(declarationDescriptor));
        }
        return null;
    }

    /* renamed from: a */
    public static /* synthetic */ void m124517a(int i14) {
        String str;
        int i15;
        switch (i14) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case ConnectionResult.API_DISABLED /* 23 */:
            case 24:
            case 25:
            case PinConfig.BITMAP_WIDTH_DP /* 26 */:
            case 27:
            case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
            case 29:
            case 30:
            case 31:
            case 32:
            case WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT /* 33 */:
            case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
            case PendingPointsDialogFragment.HOTEL_DAYS /* 35 */:
            case 36:
            case PinConfig.BITMAP_LENGTH_DP /* 37 */:
            case 38:
            case 39:
            case 40:
            case RequestError.NO_DEV_KEY /* 41 */:
            case 42:
            case 43:
            case 44:
            case PendingPointsDialogFragment.CRUISE_DAYS /* 45 */:
            case 46:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE /* 61 */:
            case GuestsPickerUtils.MAX_RAIL_SENIORS_AGE /* 62 */:
            case Constants.MERCH_WEB_VIEW_REQUEST_CODE /* 63 */:
            case 64:
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
            case 66:
            case 67:
            case 69:
            case TrackingConstantsKt.BOOKING_SERVICING_CANCEL_SCREEN_CONFIRM_FUNNEL_LOC_FLIGHT /* 70 */:
            case 71:
            case 75:
            case 82:
            case 85:
            case 87:
            case 88:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 9:
            case 10:
            case 12:
            case 14:
            case 16:
            case 17:
            case 47:
            case 54:
            case 68:
            case 72:
            case 73:
            case 74:
            case 76:
            case 77:
            case 78:
            case 79:
            case 80:
            case 81:
            case 83:
            case 84:
            case 86:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i14) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case ConnectionResult.API_DISABLED /* 23 */:
            case 24:
            case 25:
            case PinConfig.BITMAP_WIDTH_DP /* 26 */:
            case 27:
            case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
            case 29:
            case 30:
            case 31:
            case 32:
            case WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT /* 33 */:
            case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
            case PendingPointsDialogFragment.HOTEL_DAYS /* 35 */:
            case 36:
            case PinConfig.BITMAP_LENGTH_DP /* 37 */:
            case 38:
            case 39:
            case 40:
            case RequestError.NO_DEV_KEY /* 41 */:
            case 42:
            case 43:
            case 44:
            case PendingPointsDialogFragment.CRUISE_DAYS /* 45 */:
            case 46:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE /* 61 */:
            case GuestsPickerUtils.MAX_RAIL_SENIORS_AGE /* 62 */:
            case Constants.MERCH_WEB_VIEW_REQUEST_CODE /* 63 */:
            case 64:
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
            case 66:
            case 67:
            case 69:
            case TrackingConstantsKt.BOOKING_SERVICING_CANCEL_SCREEN_CONFIRM_FUNNEL_LOC_FLIGHT /* 70 */:
            case 71:
            case 75:
            case 82:
            case 85:
            case 87:
            case 88:
                i15 = 2;
                break;
            case 9:
            case 10:
            case 12:
            case 14:
            case 16:
            case 17:
            case 47:
            case 54:
            case 68:
            case 72:
            case 73:
            case 74:
            case 76:
            case 77:
            case 78:
            case 79:
            case 80:
            case 81:
            case 83:
            case 84:
            case 86:
            default:
                i15 = 3;
                break;
        }
        Object[] objArr = new Object[i15];
        switch (i14) {
            case 1:
            case 73:
                objArr[0] = "module";
                break;
            case 2:
                objArr[0] = "computation";
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case ConnectionResult.API_DISABLED /* 23 */:
            case 24:
            case 25:
            case PinConfig.BITMAP_WIDTH_DP /* 26 */:
            case 27:
            case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
            case 29:
            case 30:
            case 31:
            case 32:
            case WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT /* 33 */:
            case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
            case PendingPointsDialogFragment.HOTEL_DAYS /* 35 */:
            case 36:
            case PinConfig.BITMAP_LENGTH_DP /* 37 */:
            case 38:
            case 39:
            case 40:
            case RequestError.NO_DEV_KEY /* 41 */:
            case 42:
            case 43:
            case 44:
            case PendingPointsDialogFragment.CRUISE_DAYS /* 45 */:
            case 46:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE /* 61 */:
            case GuestsPickerUtils.MAX_RAIL_SENIORS_AGE /* 62 */:
            case Constants.MERCH_WEB_VIEW_REQUEST_CODE /* 63 */:
            case 64:
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
            case 66:
            case 67:
            case 69:
            case TrackingConstantsKt.BOOKING_SERVICING_CANCEL_SCREEN_CONFIRM_FUNNEL_LOC_FLIGHT /* 70 */:
            case 71:
            case 75:
            case 82:
            case 85:
            case 87:
            case 88:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                break;
            case 9:
            case 10:
            case 77:
            case 78:
            case 90:
            case 97:
            case 104:
            case 108:
            case 109:
            case 144:
            case 147:
            case 148:
            case 150:
            case 158:
            case 159:
            case 160:
            case 161:
                objArr[0] = "descriptor";
                break;
            case 12:
            case 99:
            case 101:
            case 103:
            case 105:
            case 107:
            case com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor.MODULE_VERSION /* 136 */:
                objArr[0] = "fqName";
                break;
            case 14:
                objArr[0] = "simpleName";
                break;
            case 16:
            case 17:
            case 54:
            case 89:
            case 91:
            case 92:
            case 93:
            case 94:
            case TimeFormattersKt.CAR_MAX_TIME_INTERVAL_VALUE /* 95 */:
            case SuggestionResultType.FLIGHT /* 96 */:
            case 98:
            case 100:
            case 106:
            case 110:
            case OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED /* 111 */:
            case 112:
            case 114:
            case 115:
            case 116:
            case 117:
            case 118:
            case 119:
            case Constants.SWIPE_MIN_DISTANCE /* 120 */:
            case 121:
            case 122:
            case 123:
            case 124:
            case TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION /* 125 */:
            case WebSocketProtocol.PAYLOAD_SHORT /* 126 */:
            case 127:
            case 128:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case BuildConfig.VERSION_CODE /* 135 */:
            case 137:
            case 138:
            case 139:
            case 140:
            case 141:
            case 142:
            case 143:
            case 145:
            case 146:
            case 149:
            case 151:
            case 152:
            case 153:
            case 154:
            case 155:
            case 156:
            case 157:
            case 163:
                objArr[0] = "type";
                break;
            case 47:
                objArr[0] = "classSimpleName";
                break;
            case 68:
                objArr[0] = "arrayType";
                break;
            case 72:
                objArr[0] = "notNullArrayType";
                break;
            case 74:
                objArr[0] = "primitiveType";
                break;
            case 76:
                objArr[0] = "kotlinType";
                break;
            case 79:
            case 83:
                objArr[0] = "projectionType";
                break;
            case 80:
            case 84:
            case 86:
                objArr[0] = "argument";
                break;
            case 81:
                objArr[0] = "annotations";
                break;
            case 102:
                objArr[0] = "typeConstructor";
                break;
            case 113:
                objArr[0] = "classDescriptor";
                break;
            case 162:
                objArr[0] = "declarationDescriptor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        switch (i14) {
            case 3:
                objArr[1] = "getAdditionalClassPartsProvider";
                break;
            case 4:
                objArr[1] = "getPlatformDependentDeclarationFilter";
                break;
            case 5:
                objArr[1] = "getClassDescriptorFactories";
                break;
            case 6:
                objArr[1] = "getStorageManager";
                break;
            case 7:
                objArr[1] = "getBuiltInsModule";
                break;
            case 8:
                objArr[1] = "getBuiltInPackagesImportedByDefault";
                break;
            case 9:
            case 10:
            case 12:
            case 14:
            case 16:
            case 17:
            case 47:
            case 54:
            case 68:
            case 72:
            case 73:
            case 74:
            case 76:
            case 77:
            case 78:
            case 79:
            case 80:
            case 81:
            case 83:
            case 84:
            case 86:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                break;
            case 11:
                objArr[1] = "getBuiltInsPackageScope";
                break;
            case 13:
                objArr[1] = "getBuiltInClassByFqName";
                break;
            case 15:
                objArr[1] = "getBuiltInClassByName";
                break;
            case 18:
                objArr[1] = "getSuspendFunction";
                break;
            case 19:
                objArr[1] = "getKFunction";
                break;
            case 20:
                objArr[1] = "getKSuspendFunction";
                break;
            case 21:
                objArr[1] = "getKClass";
                break;
            case 22:
                objArr[1] = "getKType";
                break;
            case ConnectionResult.API_DISABLED /* 23 */:
                objArr[1] = "getKCallable";
                break;
            case 24:
                objArr[1] = "getKProperty";
                break;
            case 25:
                objArr[1] = "getKProperty0";
                break;
            case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                objArr[1] = "getKProperty1";
                break;
            case 27:
                objArr[1] = "getKProperty2";
                break;
            case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
                objArr[1] = "getKMutableProperty0";
                break;
            case 29:
                objArr[1] = "getKMutableProperty1";
                break;
            case 30:
                objArr[1] = "getKMutableProperty2";
                break;
            case 31:
                objArr[1] = "getIterator";
                break;
            case 32:
                objArr[1] = "getIterable";
                break;
            case WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT /* 33 */:
                objArr[1] = "getMutableIterable";
                break;
            case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
                objArr[1] = "getMutableIterator";
                break;
            case PendingPointsDialogFragment.HOTEL_DAYS /* 35 */:
                objArr[1] = "getCollection";
                break;
            case 36:
                objArr[1] = "getMutableCollection";
                break;
            case PinConfig.BITMAP_LENGTH_DP /* 37 */:
                objArr[1] = "getList";
                break;
            case 38:
                objArr[1] = "getMutableList";
                break;
            case 39:
                objArr[1] = "getSet";
                break;
            case 40:
                objArr[1] = "getMutableSet";
                break;
            case RequestError.NO_DEV_KEY /* 41 */:
                objArr[1] = "getMap";
                break;
            case 42:
                objArr[1] = "getMutableMap";
                break;
            case 43:
                objArr[1] = "getMapEntry";
                break;
            case 44:
                objArr[1] = "getMutableMapEntry";
                break;
            case PendingPointsDialogFragment.CRUISE_DAYS /* 45 */:
                objArr[1] = "getListIterator";
                break;
            case 46:
                objArr[1] = "getMutableListIterator";
                break;
            case 48:
                objArr[1] = "getBuiltInTypeByClassName";
                break;
            case 49:
                objArr[1] = "getNothingType";
                break;
            case 50:
                objArr[1] = "getNullableNothingType";
                break;
            case 51:
                objArr[1] = "getAnyType";
                break;
            case 52:
                objArr[1] = "getNullableAnyType";
                break;
            case 53:
                objArr[1] = "getDefaultBound";
                break;
            case 55:
                objArr[1] = "getPrimitiveKotlinType";
                break;
            case 56:
                objArr[1] = "getNumberType";
                break;
            case 57:
                objArr[1] = "getByteType";
                break;
            case 58:
                objArr[1] = "getShortType";
                break;
            case 59:
                objArr[1] = "getIntType";
                break;
            case 60:
                objArr[1] = "getLongType";
                break;
            case Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE /* 61 */:
                objArr[1] = "getFloatType";
                break;
            case GuestsPickerUtils.MAX_RAIL_SENIORS_AGE /* 62 */:
                objArr[1] = "getDoubleType";
                break;
            case Constants.MERCH_WEB_VIEW_REQUEST_CODE /* 63 */:
                objArr[1] = "getCharType";
                break;
            case 64:
                objArr[1] = "getBooleanType";
                break;
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                objArr[1] = "getUnitType";
                break;
            case 66:
                objArr[1] = "getStringType";
                break;
            case 67:
                objArr[1] = "getIterableType";
                break;
            case 69:
            case TrackingConstantsKt.BOOKING_SERVICING_CANCEL_SCREEN_CONFIRM_FUNNEL_LOC_FLIGHT /* 70 */:
            case 71:
                objArr[1] = "getArrayElementType";
                break;
            case 75:
                objArr[1] = "getPrimitiveArrayKotlinType";
                break;
            case 82:
            case 85:
                objArr[1] = "getArrayType";
                break;
            case 87:
                objArr[1] = "getEnumType";
                break;
            case 88:
                objArr[1] = "getAnnotationType";
                break;
        }
        switch (i14) {
            case 1:
                objArr[2] = "setBuiltInsModule";
                break;
            case 2:
                objArr[2] = "setPostponedBuiltinsModuleComputation";
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case ConnectionResult.API_DISABLED /* 23 */:
            case 24:
            case 25:
            case PinConfig.BITMAP_WIDTH_DP /* 26 */:
            case 27:
            case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
            case 29:
            case 30:
            case 31:
            case 32:
            case WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT /* 33 */:
            case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
            case PendingPointsDialogFragment.HOTEL_DAYS /* 35 */:
            case 36:
            case PinConfig.BITMAP_LENGTH_DP /* 37 */:
            case 38:
            case 39:
            case 40:
            case RequestError.NO_DEV_KEY /* 41 */:
            case 42:
            case 43:
            case 44:
            case PendingPointsDialogFragment.CRUISE_DAYS /* 45 */:
            case 46:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE /* 61 */:
            case GuestsPickerUtils.MAX_RAIL_SENIORS_AGE /* 62 */:
            case Constants.MERCH_WEB_VIEW_REQUEST_CODE /* 63 */:
            case 64:
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
            case 66:
            case 67:
            case 69:
            case TrackingConstantsKt.BOOKING_SERVICING_CANCEL_SCREEN_CONFIRM_FUNNEL_LOC_FLIGHT /* 70 */:
            case 71:
            case 75:
            case 82:
            case 85:
            case 87:
            case 88:
                break;
            case 9:
                objArr[2] = "isBuiltIn";
                break;
            case 10:
                objArr[2] = "isUnderKotlinPackage";
                break;
            case 12:
                objArr[2] = "getBuiltInClassByFqName";
                break;
            case 14:
                objArr[2] = "getBuiltInClassByName";
                break;
            case 16:
                objArr[2] = "getPrimitiveClassDescriptor";
                break;
            case 17:
                objArr[2] = "getPrimitiveArrayClassDescriptor";
                break;
            case 47:
                objArr[2] = "getBuiltInTypeByClassName";
                break;
            case 54:
                objArr[2] = "getPrimitiveKotlinType";
                break;
            case 68:
                objArr[2] = "getArrayElementType";
                break;
            case 72:
            case 73:
                objArr[2] = "getElementTypeForUnsignedArray";
                break;
            case 74:
                objArr[2] = "getPrimitiveArrayKotlinType";
                break;
            case 76:
                objArr[2] = "getPrimitiveArrayKotlinTypeByPrimitiveKotlinType";
                break;
            case 77:
            case 94:
                objArr[2] = "getPrimitiveType";
                break;
            case 78:
                objArr[2] = "getPrimitiveArrayType";
                break;
            case 79:
            case 80:
            case 81:
            case 83:
            case 84:
                objArr[2] = "getArrayType";
                break;
            case 86:
                objArr[2] = "getEnumType";
                break;
            case 89:
                objArr[2] = "isArray";
                break;
            case 90:
            case 91:
                objArr[2] = "isArrayOrPrimitiveArray";
                break;
            case 92:
                objArr[2] = "isPrimitiveArray";
                break;
            case 93:
                objArr[2] = "getPrimitiveArrayElementType";
                break;
            case TimeFormattersKt.CAR_MAX_TIME_INTERVAL_VALUE /* 95 */:
                objArr[2] = "isPrimitiveType";
                break;
            case SuggestionResultType.FLIGHT /* 96 */:
                objArr[2] = "isPrimitiveTypeOrNullablePrimitiveType";
                break;
            case 97:
                objArr[2] = "isPrimitiveClass";
                break;
            case 98:
            case 99:
            case 100:
            case 101:
                objArr[2] = "isConstructedFromGivenClass";
                break;
            case 102:
            case 103:
                objArr[2] = "isTypeConstructorForGivenClass";
                break;
            case 104:
            case 105:
                objArr[2] = "classFqNameEquals";
                break;
            case 106:
            case 107:
                objArr[2] = "isNotNullConstructedFromGivenClass";
                break;
            case 108:
                objArr[2] = "isSpecialClassWithNoSupertypes";
                break;
            case 109:
            case 110:
                objArr[2] = "isAny";
                break;
            case OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED /* 111 */:
            case 113:
                objArr[2] = "isBoolean";
                break;
            case 112:
                objArr[2] = "isBooleanOrNullableBoolean";
                break;
            case 114:
                objArr[2] = "isNumber";
                break;
            case 115:
                objArr[2] = "isChar";
                break;
            case 116:
                objArr[2] = "isCharOrNullableChar";
                break;
            case 117:
                objArr[2] = "isInt";
                break;
            case 118:
                objArr[2] = "isByte";
                break;
            case 119:
                objArr[2] = "isLong";
                break;
            case Constants.SWIPE_MIN_DISTANCE /* 120 */:
                objArr[2] = "isLongOrNullableLong";
                break;
            case 121:
                objArr[2] = "isShort";
                break;
            case 122:
                objArr[2] = "isFloat";
                break;
            case 123:
                objArr[2] = "isFloatOrNullableFloat";
                break;
            case 124:
                objArr[2] = "isDouble";
                break;
            case TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION /* 125 */:
                objArr[2] = "isUByte";
                break;
            case WebSocketProtocol.PAYLOAD_SHORT /* 126 */:
                objArr[2] = "isUShort";
                break;
            case 127:
                objArr[2] = "isUInt";
                break;
            case 128:
                objArr[2] = "isULong";
                break;
            case 129:
                objArr[2] = "isUByteArray";
                break;
            case 130:
                objArr[2] = "isUShortArray";
                break;
            case 131:
                objArr[2] = "isUIntArray";
                break;
            case 132:
                objArr[2] = "isULongArray";
                break;
            case 133:
                objArr[2] = "isUnsignedArrayType";
                break;
            case 134:
                objArr[2] = "isDoubleOrNullableDouble";
                break;
            case BuildConfig.VERSION_CODE /* 135 */:
            case com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor.MODULE_VERSION /* 136 */:
                objArr[2] = "isConstructedFromGivenClassAndNotNullable";
                break;
            case 137:
                objArr[2] = "isNothing";
                break;
            case 138:
                objArr[2] = "isNullableNothing";
                break;
            case 139:
                objArr[2] = "isNothingOrNullableNothing";
                break;
            case 140:
                objArr[2] = "isAnyOrNullableAny";
                break;
            case 141:
                objArr[2] = "isNullableAny";
                break;
            case 142:
                objArr[2] = "isDefaultBound";
                break;
            case 143:
                objArr[2] = "isUnit";
                break;
            case 144:
                objArr[2] = "mayReturnNonUnitValue";
                break;
            case 145:
                objArr[2] = "isUnitOrNullableUnit";
                break;
            case 146:
                objArr[2] = "isBooleanOrSubtype";
                break;
            case 147:
                objArr[2] = "isMemberOfAny";
                break;
            case 148:
            case 149:
                objArr[2] = "isEnum";
                break;
            case 150:
            case 151:
                objArr[2] = "isComparable";
                break;
            case 152:
                objArr[2] = "isCollectionOrNullableCollection";
                break;
            case 153:
                objArr[2] = "isListOrNullableList";
                break;
            case 154:
                objArr[2] = "isSetOrNullableSet";
                break;
            case 155:
                objArr[2] = "isMapOrNullableMap";
                break;
            case 156:
                objArr[2] = "isIterableOrNullableIterable";
                break;
            case 157:
                objArr[2] = "isThrowableOrNullableThrowable";
                break;
            case 158:
                objArr[2] = "isThrowable";
                break;
            case 159:
                objArr[2] = "isKClass";
                break;
            case 160:
                objArr[2] = "isNonPrimitiveArray";
                break;
            case 161:
                objArr[2] = "isCloneable";
                break;
            case 162:
                objArr[2] = "isDeprecated";
                break;
            case 163:
                objArr[2] = "isNotNullOrNullableFunctionSupertype";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i14) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case ConnectionResult.API_DISABLED /* 23 */:
            case 24:
            case 25:
            case PinConfig.BITMAP_WIDTH_DP /* 26 */:
            case 27:
            case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
            case 29:
            case 30:
            case 31:
            case 32:
            case WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT /* 33 */:
            case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
            case PendingPointsDialogFragment.HOTEL_DAYS /* 35 */:
            case 36:
            case PinConfig.BITMAP_LENGTH_DP /* 37 */:
            case 38:
            case 39:
            case 40:
            case RequestError.NO_DEV_KEY /* 41 */:
            case 42:
            case 43:
            case 44:
            case PendingPointsDialogFragment.CRUISE_DAYS /* 45 */:
            case 46:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE /* 61 */:
            case GuestsPickerUtils.MAX_RAIL_SENIORS_AGE /* 62 */:
            case Constants.MERCH_WEB_VIEW_REQUEST_CODE /* 63 */:
            case 64:
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
            case 66:
            case 67:
            case 69:
            case TrackingConstantsKt.BOOKING_SERVICING_CANCEL_SCREEN_CONFIRM_FUNNEL_LOC_FLIGHT /* 70 */:
            case 71:
            case 75:
            case 82:
            case 85:
            case 87:
            case 88:
                throw new IllegalStateException(str2);
            case 9:
            case 10:
            case 12:
            case 14:
            case 16:
            case 17:
            case 47:
            case 54:
            case 68:
            case 72:
            case 73:
            case 74:
            case 76:
            case 77:
            case 78:
            case 79:
            case 80:
            case 81:
            case 83:
            case 84:
            case 86:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    /* renamed from: a0 */
    public static boolean m124518a0(@NotNull ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            m124517a(109);
        }
        return m124525e(classDescriptor, StandardNames.FqNames.f160778b);
    }

    /* renamed from: b0 */
    public static boolean m124520b0(@NotNull KotlinType kotlinType) {
        if (kotlinType == null) {
            m124517a(140);
        }
        return m124529h0(kotlinType, StandardNames.FqNames.f160778b);
    }

    /* renamed from: c0 */
    public static boolean m124522c0(@NotNull KotlinType kotlinType) {
        if (kotlinType == null) {
            m124517a(89);
        }
        return m124529h0(kotlinType, StandardNames.FqNames.f160792i);
    }

    /* renamed from: d0 */
    public static boolean m124524d0(@NotNull ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            m124517a(90);
        }
        return m124525e(classDescriptor, StandardNames.FqNames.f160792i) || m124515P(classDescriptor) != null;
    }

    /* renamed from: e */
    public static boolean m124525e(@NotNull ClassifierDescriptor classifierDescriptor, @NotNull FqNameUnsafe fqNameUnsafe) {
        if (classifierDescriptor == null) {
            m124517a(104);
        }
        if (fqNameUnsafe == null) {
            m124517a(105);
        }
        return classifierDescriptor.getName().equals(fqNameUnsafe.m127871i()) && fqNameUnsafe.equals(DescriptorUtils.m128609m(classifierDescriptor));
    }

    /* renamed from: e0 */
    public static boolean m124526e0(@NotNull KotlinType kotlinType) {
        if (kotlinType == null) {
            m124517a(91);
        }
        return m124522c0(kotlinType) || m124538q0(kotlinType);
    }

    /* renamed from: f0 */
    public static boolean m124527f0(@NotNull KotlinType kotlinType) {
        if (kotlinType == null) {
            m124517a(OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED);
        }
        return m124530i0(kotlinType, StandardNames.FqNames.f160794j);
    }

    /* renamed from: g0 */
    public static boolean m124528g0(@NotNull DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m124517a(9);
        }
        return DescriptorUtils.m128614r(declarationDescriptor, BuiltInsPackageFragment.class, false) != null;
    }

    /* renamed from: h0 */
    public static boolean m124529h0(@NotNull KotlinType kotlinType, @NotNull FqNameUnsafe fqNameUnsafe) {
        if (kotlinType == null) {
            m124517a(98);
        }
        if (fqNameUnsafe == null) {
            m124517a(99);
        }
        return m124544w0(kotlinType.mo128792M0(), fqNameUnsafe);
    }

    /* renamed from: i0 */
    public static boolean m124530i0(@NotNull KotlinType kotlinType, @NotNull FqNameUnsafe fqNameUnsafe) {
        if (kotlinType == null) {
            m124517a(BuildConfig.VERSION_CODE);
        }
        if (fqNameUnsafe == null) {
            m124517a(com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor.MODULE_VERSION);
        }
        return m124529h0(kotlinType, fqNameUnsafe) && !kotlinType.mo126119N0();
    }

    /* renamed from: j0 */
    public static boolean m124531j0(@NotNull KotlinType kotlinType) {
        if (kotlinType == null) {
            m124517a(142);
        }
        return m124537p0(kotlinType);
    }

    /* renamed from: k0 */
    public static boolean m124532k0(@NotNull DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m124517a(162);
        }
        if (declarationDescriptor.mo125214K0().getAnnotations().mo30117V0(StandardNames.FqNames.f160824y)) {
            return true;
        }
        if (declarationDescriptor instanceof PropertyDescriptor) {
            PropertyDescriptor propertyDescriptor = (PropertyDescriptor) declarationDescriptor;
            boolean zMo124991D = propertyDescriptor.mo124991D();
            PropertyGetterDescriptor propertyGetterDescriptorMo124956f = propertyDescriptor.mo124956f();
            PropertySetterDescriptor propertySetterDescriptorMo124955d = propertyDescriptor.mo124955d();
            if (propertyGetterDescriptorMo124956f != null && m124532k0(propertyGetterDescriptorMo124956f) && (!zMo124991D || (propertySetterDescriptorMo124955d != null && m124532k0(propertySetterDescriptorMo124955d)))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: l0 */
    public static boolean m124533l0(@NotNull ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            m124517a(159);
        }
        return m124525e(classDescriptor, StandardNames.FqNames.f160799l0);
    }

    /* renamed from: m0 */
    public static boolean m124534m0(@NotNull KotlinType kotlinType, @NotNull FqNameUnsafe fqNameUnsafe) {
        if (kotlinType == null) {
            m124517a(106);
        }
        if (fqNameUnsafe == null) {
            m124517a(107);
        }
        return !kotlinType.mo126119N0() && m124529h0(kotlinType, fqNameUnsafe);
    }

    /* renamed from: n0 */
    public static boolean m124535n0(@NotNull KotlinType kotlinType) {
        if (kotlinType == null) {
            m124517a(137);
        }
        return m124536o0(kotlinType) && !TypeUtils.m129710l(kotlinType);
    }

    /* renamed from: o0 */
    public static boolean m124536o0(@NotNull KotlinType kotlinType) {
        if (kotlinType == null) {
            m124517a(139);
        }
        return m124529h0(kotlinType, StandardNames.FqNames.f160780c);
    }

    /* renamed from: p0 */
    public static boolean m124537p0(@NotNull KotlinType kotlinType) {
        if (kotlinType == null) {
            m124517a(141);
        }
        return m124520b0(kotlinType) && kotlinType.mo126119N0();
    }

    /* renamed from: q0 */
    public static boolean m124538q0(@NotNull KotlinType kotlinType) {
        if (kotlinType == null) {
            m124517a(92);
        }
        ClassifierDescriptor classifierDescriptorMo124677c = kotlinType.mo128792M0().mo124677c();
        return (classifierDescriptorMo124677c == null || m124515P(classifierDescriptorMo124677c) == null) ? false : true;
    }

    /* renamed from: r0 */
    public static boolean m124539r0(@NotNull ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            m124517a(97);
        }
        return m124516S(classDescriptor) != null;
    }

    /* renamed from: s0 */
    public static boolean m124540s0(@NotNull KotlinType kotlinType) {
        if (kotlinType == null) {
            m124517a(95);
        }
        return !kotlinType.mo126119N0() && m124541t0(kotlinType);
    }

    /* renamed from: t0 */
    public static boolean m124541t0(@NotNull KotlinType kotlinType) {
        if (kotlinType == null) {
            m124517a(96);
        }
        ClassifierDescriptor classifierDescriptorMo124677c = kotlinType.mo128792M0().mo124677c();
        return (classifierDescriptorMo124677c instanceof ClassDescriptor) && m124539r0((ClassDescriptor) classifierDescriptorMo124677c);
    }

    /* renamed from: u0 */
    public static boolean m124542u0(@NotNull ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            m124517a(108);
        }
        return m124525e(classDescriptor, StandardNames.FqNames.f160778b) || m124525e(classDescriptor, StandardNames.FqNames.f160780c);
    }

    /* renamed from: v0 */
    public static boolean m124543v0(KotlinType kotlinType) {
        return kotlinType != null && m124534m0(kotlinType, StandardNames.FqNames.f160790h);
    }

    /* renamed from: w0 */
    public static boolean m124544w0(@NotNull TypeConstructor typeConstructor, @NotNull FqNameUnsafe fqNameUnsafe) {
        if (typeConstructor == null) {
            m124517a(102);
        }
        if (fqNameUnsafe == null) {
            m124517a(103);
        }
        ClassifierDescriptor classifierDescriptorMo124677c = typeConstructor.mo124677c();
        return (classifierDescriptorMo124677c instanceof ClassDescriptor) && m124525e(classifierDescriptorMo124677c, fqNameUnsafe);
    }

    /* renamed from: x0 */
    public static boolean m124545x0(@NotNull KotlinType kotlinType) {
        if (kotlinType == null) {
            m124517a(129);
        }
        return m124530i0(kotlinType, StandardNames.FqNames.f160750H0.m127861j());
    }

    /* renamed from: y0 */
    public static boolean m124546y0(@NotNull KotlinType kotlinType) {
        if (kotlinType == null) {
            m124517a(131);
        }
        return m124530i0(kotlinType, StandardNames.FqNames.f160754J0.m127861j());
    }

    /* renamed from: z0 */
    public static boolean m124547z0(@NotNull KotlinType kotlinType) {
        if (kotlinType == null) {
            m124517a(132);
        }
        return m124530i0(kotlinType, StandardNames.FqNames.f160756K0.m127861j());
    }

    @NotNull
    /* renamed from: B */
    public SimpleType m124548B() {
        SimpleType simpleTypeM124563R = m124563R(PrimitiveType.f160679o);
        if (simpleTypeM124563R == null) {
            m124517a(61);
        }
        return simpleTypeM124563R;
    }

    @NotNull
    /* renamed from: C */
    public ClassDescriptor m124549C(int i14) {
        return m124581p(StandardNames.m124615b(i14));
    }

    @NotNull
    /* renamed from: D */
    public SimpleType m124550D() {
        SimpleType simpleTypeM124563R = m124563R(PrimitiveType.f160678n);
        if (simpleTypeM124563R == null) {
            m124517a(59);
        }
        return simpleTypeM124563R;
    }

    @NotNull
    /* renamed from: E */
    public ClassDescriptor m124551E() {
        ClassDescriptor classDescriptorM124580o = m124580o(StandardNames.FqNames.f160799l0.m127874l());
        if (classDescriptorM124580o == null) {
            m124517a(21);
        }
        return classDescriptorM124580o;
    }

    /* renamed from: E0 */
    public void m124552E0(@NotNull ModuleDescriptorImpl moduleDescriptorImpl) {
        if (moduleDescriptorImpl == null) {
            m124517a(1);
        }
        this.f160663f.mo129360f(new C41138d(moduleDescriptorImpl));
    }

    @NotNull
    /* renamed from: F */
    public SimpleType m124553F() {
        SimpleType simpleTypeM124563R = m124563R(PrimitiveType.f160680p);
        if (simpleTypeM124563R == null) {
            m124517a(60);
        }
        return simpleTypeM124563R;
    }

    @NotNull
    /* renamed from: G */
    public ClassDescriptor m124554G() {
        return m124581p("Nothing");
    }

    @NotNull
    /* renamed from: H */
    public SimpleType m124555H() {
        SimpleType simpleTypeMo124825t = m124554G().mo124825t();
        if (simpleTypeMo124825t == null) {
            m124517a(49);
        }
        return simpleTypeMo124825t;
    }

    @NotNull
    /* renamed from: I */
    public SimpleType m124556I() {
        SimpleType simpleTypeMo126120T0 = m124574i().mo126120T0(true);
        if (simpleTypeMo126120T0 == null) {
            m124517a(52);
        }
        return simpleTypeMo126120T0;
    }

    @NotNull
    /* renamed from: J */
    public SimpleType m124557J() {
        SimpleType simpleTypeMo126120T0 = m124555H().mo126120T0(true);
        if (simpleTypeMo126120T0 == null) {
            m124517a(50);
        }
        return simpleTypeMo126120T0;
    }

    @NotNull
    /* renamed from: K */
    public ClassDescriptor m124558K() {
        return m124581p("Number");
    }

    @NotNull
    /* renamed from: L */
    public SimpleType m124559L() {
        SimpleType simpleTypeMo124825t = m124558K().mo124825t();
        if (simpleTypeMo124825t == null) {
            m124517a(56);
        }
        return simpleTypeMo124825t;
    }

    @NotNull
    /* renamed from: M */
    public PlatformDependentDeclarationFilter mo124560M() {
        PlatformDependentDeclarationFilter.NoPlatformDependent noPlatformDependent = PlatformDependentDeclarationFilter.NoPlatformDependent.f161154a;
        if (noPlatformDependent == null) {
            m124517a(4);
        }
        return noPlatformDependent;
    }

    @NotNull
    /* renamed from: O */
    public SimpleType m124561O(@NotNull PrimitiveType primitiveType) {
        if (primitiveType == null) {
            m124517a(74);
        }
        SimpleType simpleType = this.f160660c.invoke().f160669a.get(primitiveType);
        if (simpleType == null) {
            m124517a(75);
        }
        return simpleType;
    }

    @NotNull
    /* renamed from: Q */
    public final ClassDescriptor m124562Q(@NotNull PrimitiveType primitiveType) {
        if (primitiveType == null) {
            m124517a(16);
        }
        return m124581p(primitiveType.m124605r().m127888b());
    }

    @NotNull
    /* renamed from: R */
    public SimpleType m124563R(@NotNull PrimitiveType primitiveType) {
        if (primitiveType == null) {
            m124517a(54);
        }
        SimpleType simpleTypeMo124825t = m124562Q(primitiveType).mo124825t();
        if (simpleTypeMo124825t == null) {
            m124517a(55);
        }
        return simpleTypeMo124825t;
    }

    @NotNull
    /* renamed from: T */
    public SimpleType m124564T() {
        SimpleType simpleTypeM124563R = m124563R(PrimitiveType.f160677m);
        if (simpleTypeM124563R == null) {
            m124517a(58);
        }
        return simpleTypeM124563R;
    }

    @NotNull
    /* renamed from: U */
    public StorageManager m124565U() {
        StorageManager storageManager = this.f160663f;
        if (storageManager == null) {
            m124517a(6);
        }
        return storageManager;
    }

    @NotNull
    /* renamed from: V */
    public ClassDescriptor m124566V() {
        return m124581p("String");
    }

    @NotNull
    /* renamed from: W */
    public SimpleType m124567W() {
        SimpleType simpleTypeMo124825t = m124566V().mo124825t();
        if (simpleTypeMo124825t == null) {
            m124517a(66);
        }
        return simpleTypeMo124825t;
    }

    @NotNull
    /* renamed from: X */
    public ClassDescriptor m124568X(int i14) {
        ClassDescriptor classDescriptorM124580o = m124580o(StandardNames.f160727s.m127854c(Name.m127885m(StandardNames.m124617d(i14))));
        if (classDescriptorM124580o == null) {
            m124517a(18);
        }
        return classDescriptorM124580o;
    }

    @NotNull
    /* renamed from: Y */
    public ClassDescriptor m124569Y() {
        return m124581p("Unit");
    }

    @NotNull
    /* renamed from: Z */
    public SimpleType m124570Z() {
        SimpleType simpleTypeMo124825t = m124569Y().mo124825t();
        if (simpleTypeMo124825t == null) {
            m124517a(65);
        }
        return simpleTypeMo124825t;
    }

    /* renamed from: f */
    public void m124571f(boolean z14) {
        ModuleDescriptorImpl moduleDescriptorImpl = new ModuleDescriptorImpl(f160657g, this.f160663f, this, null);
        this.f160658a = moduleDescriptorImpl;
        moduleDescriptorImpl.m125198O0(BuiltInsLoader.f160650a.m124480c().mo124477a(this.f160663f, this.f160658a, mo124587v(), mo124560M(), mo124572g(), z14));
        ModuleDescriptorImpl moduleDescriptorImpl2 = this.f160658a;
        moduleDescriptorImpl2.m125203W0(moduleDescriptorImpl2);
    }

    @NotNull
    /* renamed from: g */
    public AdditionalClassPartsProvider mo124572g() {
        AdditionalClassPartsProvider.None none = AdditionalClassPartsProvider.None.f161152a;
        if (none == null) {
            m124517a(3);
        }
        return none;
    }

    @NotNull
    /* renamed from: h */
    public ClassDescriptor m124573h() {
        return m124581p("Any");
    }

    @NotNull
    /* renamed from: i */
    public SimpleType m124574i() {
        SimpleType simpleTypeMo124825t = m124573h().mo124825t();
        if (simpleTypeMo124825t == null) {
            m124517a(51);
        }
        return simpleTypeMo124825t;
    }

    @NotNull
    /* renamed from: j */
    public ClassDescriptor m124575j() {
        return m124581p("Array");
    }

    @NotNull
    /* renamed from: k */
    public KotlinType m124576k(@NotNull KotlinType kotlinType) {
        KotlinType kotlinTypeM124509A;
        if (kotlinType == null) {
            m124517a(68);
        }
        if (m124522c0(kotlinType)) {
            if (kotlinType.mo128790K0().size() != 1) {
                throw new IllegalStateException();
            }
            KotlinType type = kotlinType.mo128790K0().get(0).getType();
            if (type == null) {
                m124517a(69);
            }
            return type;
        }
        KotlinType kotlinTypeM129712n = TypeUtils.m129712n(kotlinType);
        SimpleType simpleType = this.f160660c.invoke().f160671c.get(kotlinTypeM129712n);
        if (simpleType != null) {
            return simpleType;
        }
        ModuleDescriptor moduleDescriptorM128605i = DescriptorUtils.m128605i(kotlinTypeM129712n);
        if (moduleDescriptorM128605i != null && (kotlinTypeM124509A = m124509A(kotlinTypeM129712n, moduleDescriptorM128605i)) != null) {
            return kotlinTypeM124509A;
        }
        throw new IllegalStateException("not array: " + kotlinType);
    }

    @NotNull
    /* renamed from: l */
    public SimpleType m124577l(@NotNull Variance variance, @NotNull KotlinType kotlinType) {
        if (variance == null) {
            m124517a(83);
        }
        if (kotlinType == null) {
            m124517a(84);
        }
        SimpleType simpleTypeM124578m = m124578m(variance, kotlinType, Annotations.f161070o0.m125012b());
        if (simpleTypeM124578m == null) {
            m124517a(85);
        }
        return simpleTypeM124578m;
    }

    @NotNull
    /* renamed from: m */
    public SimpleType m124578m(@NotNull Variance variance, @NotNull KotlinType kotlinType, @NotNull Annotations annotations) {
        if (variance == null) {
            m124517a(79);
        }
        if (kotlinType == null) {
            m124517a(80);
        }
        if (annotations == null) {
            m124517a(81);
        }
        SimpleType simpleTypeM129538h = KotlinTypeFactory.m129538h(TypeAttributesKt.m129620b(annotations), m124575j(), Collections.singletonList(new TypeProjectionImpl(variance, kotlinType)));
        if (simpleTypeM129538h == null) {
            m124517a(82);
        }
        return simpleTypeM129538h;
    }

    @NotNull
    /* renamed from: n */
    public SimpleType m124579n() {
        SimpleType simpleTypeM124563R = m124563R(PrimitiveType.f160674j);
        if (simpleTypeM124563R == null) {
            m124517a(64);
        }
        return simpleTypeM124563R;
    }

    @NotNull
    /* renamed from: o */
    public ClassDescriptor m124580o(@NotNull FqName fqName) {
        if (fqName == null) {
            m124517a(12);
        }
        ClassDescriptor classDescriptorM124850d = DescriptorUtilKt.m124850d(m124583r(), fqName, NoLookupLocation.f161468g);
        if (classDescriptorM124850d == null) {
            m124517a(13);
        }
        return classDescriptorM124850d;
    }

    @NotNull
    /* renamed from: p */
    public final ClassDescriptor m124581p(@NotNull String str) {
        if (str == null) {
            m124517a(14);
        }
        ClassDescriptor classDescriptorInvoke = this.f160662e.invoke(Name.m127885m(str));
        if (classDescriptorInvoke == null) {
            m124517a(15);
        }
        return classDescriptorInvoke;
    }

    @NotNull
    /* renamed from: q */
    public final SimpleType m124582q(@NotNull String str) {
        if (str == null) {
            m124517a(47);
        }
        SimpleType simpleTypeMo124825t = m124581p(str).mo124825t();
        if (simpleTypeMo124825t == null) {
            m124517a(48);
        }
        return simpleTypeMo124825t;
    }

    @NotNull
    /* renamed from: r */
    public ModuleDescriptorImpl m124583r() {
        if (this.f160658a == null) {
            this.f160658a = this.f160659b.invoke();
        }
        ModuleDescriptorImpl moduleDescriptorImpl = this.f160658a;
        if (moduleDescriptorImpl == null) {
            m124517a(7);
        }
        return moduleDescriptorImpl;
    }

    @NotNull
    /* renamed from: s */
    public MemberScope m124584s() {
        MemberScope memberScopeMo124947s = m124583r().mo124914O(StandardNames.f160701A).mo124947s();
        if (memberScopeMo124947s == null) {
            m124517a(11);
        }
        return memberScopeMo124947s;
    }

    @NotNull
    /* renamed from: t */
    public SimpleType m124585t() {
        SimpleType simpleTypeM124563R = m124563R(PrimitiveType.f160676l);
        if (simpleTypeM124563R == null) {
            m124517a(57);
        }
        return simpleTypeM124563R;
    }

    @NotNull
    /* renamed from: u */
    public SimpleType m124586u() {
        SimpleType simpleTypeM124563R = m124563R(PrimitiveType.f160675k);
        if (simpleTypeM124563R == null) {
            m124517a(63);
        }
        return simpleTypeM124563R;
    }

    @NotNull
    /* renamed from: v */
    public Iterable<ClassDescriptorFactory> mo124587v() {
        List listSingletonList = Collections.singletonList(new BuiltInFictitiousFunctionClassFactory(this.f160663f, m124583r()));
        if (listSingletonList == null) {
            m124517a(5);
        }
        return listSingletonList;
    }

    @NotNull
    /* renamed from: w */
    public ClassDescriptor m124588w() {
        ClassDescriptor classDescriptorM124580o = m124580o(StandardNames.FqNames.f160773X);
        if (classDescriptorM124580o == null) {
            m124517a(35);
        }
        return classDescriptorM124580o;
    }

    @NotNull
    /* renamed from: x */
    public ClassDescriptor m124589x() {
        return m124581p("Comparable");
    }

    @NotNull
    /* renamed from: y */
    public SimpleType m124590y() {
        SimpleType simpleTypeM124556I = m124556I();
        if (simpleTypeM124556I == null) {
            m124517a(53);
        }
        return simpleTypeM124556I;
    }

    @NotNull
    /* renamed from: z */
    public SimpleType m124591z() {
        SimpleType simpleTypeM124563R = m124563R(PrimitiveType.f160681q);
        if (simpleTypeM124563R == null) {
            m124517a(62);
        }
        return simpleTypeM124563R;
    }
}
