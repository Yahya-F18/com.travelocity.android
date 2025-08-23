package kotlin.reflect.jvm.internal.impl.types.error;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ErrorTypeKind.kt */
/* loaded from: classes11.dex */
public final class ErrorTypeKind {

    /* renamed from: A */
    public static final ErrorTypeKind f163952A;

    /* renamed from: D0 */
    public static final ErrorTypeKind f163959D0;

    /* renamed from: I */
    public static final ErrorTypeKind f163968I;

    /* renamed from: L0 */
    public static final ErrorTypeKind f163975L0;

    /* renamed from: Q */
    public static final ErrorTypeKind f163984Q;

    /* renamed from: T0 */
    public static final ErrorTypeKind f163991T0;

    /* renamed from: Y */
    public static final ErrorTypeKind f164000Y;

    /* renamed from: b1 */
    public static final ErrorTypeKind f164005b1;

    /* renamed from: f1 */
    public static final /* synthetic */ ErrorTypeKind[] f164010f1;

    /* renamed from: g1 */
    public static final /* synthetic */ EnumEntries f164012g1;

    /* renamed from: s */
    public static final ErrorTypeKind f164024s;

    /* renamed from: d */
    @NotNull
    public final String f164038d;

    /* renamed from: e */
    public final boolean f164039e;

    /* renamed from: f */
    public static final ErrorTypeKind f164009f = new ErrorTypeKind("UNRESOLVED_TYPE", 0, "Unresolved type for %s", true);

    /* renamed from: g */
    public static final ErrorTypeKind f164011g = new ErrorTypeKind("UNRESOLVED_TYPE_PARAMETER_TYPE", 1, "Unresolved type parameter type", true);

    /* renamed from: h */
    public static final ErrorTypeKind f164013h = new ErrorTypeKind("UNRESOLVED_CLASS_TYPE", 2, "Unresolved class %s", true);

    /* renamed from: i */
    public static final ErrorTypeKind f164014i = new ErrorTypeKind("UNRESOLVED_JAVA_CLASS", 3, "Unresolved java class %s", true);

    /* renamed from: j */
    public static final ErrorTypeKind f164015j = new ErrorTypeKind("UNRESOLVED_DECLARATION", 4, "Unresolved declaration %s", true);

    /* renamed from: k */
    public static final ErrorTypeKind f164016k = new ErrorTypeKind("UNRESOLVED_KCLASS_CONSTANT_VALUE", 5, "Unresolved type for %s (arrayDimensions=%s)", true);

    /* renamed from: l */
    public static final ErrorTypeKind f164017l = new ErrorTypeKind("UNRESOLVED_TYPE_ALIAS", 6, "Unresolved type alias %s", false, 2, null);

    /* renamed from: m */
    public static final ErrorTypeKind f164018m = new ErrorTypeKind("RETURN_TYPE", 7, "Return type for %s cannot be resolved", false, 2, null);

    /* renamed from: n */
    public static final ErrorTypeKind f164019n = new ErrorTypeKind("RETURN_TYPE_FOR_FUNCTION", 8, "Return type for function cannot be resolved", false, 2, null);

    /* renamed from: o */
    public static final ErrorTypeKind f164020o = new ErrorTypeKind("RETURN_TYPE_FOR_PROPERTY", 9, "Return type for property %s cannot be resolved", false, 2, null);

    /* renamed from: p */
    public static final ErrorTypeKind f164021p = new ErrorTypeKind("RETURN_TYPE_FOR_CONSTRUCTOR", 10, "Return type for constructor %s cannot be resolved", false, 2, null);

    /* renamed from: q */
    public static final ErrorTypeKind f164022q = new ErrorTypeKind("IMPLICIT_RETURN_TYPE_FOR_FUNCTION", 11, "Implicit return type for function %s cannot be resolved", false, 2, null);

    /* renamed from: r */
    public static final ErrorTypeKind f164023r = new ErrorTypeKind("IMPLICIT_RETURN_TYPE_FOR_PROPERTY", 12, "Implicit return type for property %s cannot be resolved", false, 2, null);

    /* renamed from: t */
    public static final ErrorTypeKind f164025t = new ErrorTypeKind("ERROR_TYPE_FOR_DESTRUCTURING_COMPONENT", 14, "%s() return type", false, 2, null);

    /* renamed from: u */
    public static final ErrorTypeKind f164026u = new ErrorTypeKind("RECURSIVE_TYPE", 15, "Recursive type", false, 2, null);

    /* renamed from: v */
    public static final ErrorTypeKind f164028v = new ErrorTypeKind("RECURSIVE_TYPE_ALIAS", 16, "Recursive type alias %s", false, 2, null);

    /* renamed from: w */
    public static final ErrorTypeKind f164030w = new ErrorTypeKind("RECURSIVE_ANNOTATION_TYPE", 17, "Recursive annotation's type", false, 2, null);

    /* renamed from: x */
    public static final ErrorTypeKind f164032x = new ErrorTypeKind("CYCLIC_UPPER_BOUNDS", 18, "Cyclic upper bounds", false, 2, null);

    /* renamed from: y */
    public static final ErrorTypeKind f164034y = new ErrorTypeKind("CYCLIC_SUPERTYPES", 19, "Cyclic supertypes", false, 2, null);

    /* renamed from: z */
    public static final ErrorTypeKind f164036z = new ErrorTypeKind("UNINFERRED_LAMBDA_CONTEXT_RECEIVER_TYPE", 20, "Cannot infer a lambda context receiver type", false, 2, null);

    /* renamed from: B */
    public static final ErrorTypeKind f163954B = new ErrorTypeKind("UNINFERRED_TYPE_VARIABLE", 22, "Cannot infer a type variable %s", false, 2, null);

    /* renamed from: C */
    public static final ErrorTypeKind f163956C = new ErrorTypeKind("RESOLUTION_ERROR_TYPE", 23, "Resolution error type (%s)", false, 2, null);

    /* renamed from: D */
    public static final ErrorTypeKind f163958D = new ErrorTypeKind("ERROR_EXPECTED_TYPE", 24, "Error expected type", false, 2, null);

    /* renamed from: E */
    public static final ErrorTypeKind f163960E = new ErrorTypeKind("ERROR_DATA_FLOW_TYPE", 25, "Error type for data flow", false, 2, null);

    /* renamed from: F */
    public static final ErrorTypeKind f163962F = new ErrorTypeKind("ERROR_WHILE_RECONSTRUCTING_BARE_TYPE", 26, "Failed to reconstruct type %s", false, 2, null);

    /* renamed from: G */
    public static final ErrorTypeKind f163964G = new ErrorTypeKind("UNABLE_TO_SUBSTITUTE_TYPE", 27, "Unable to substitute type (%s)", false, 2, null);

    /* renamed from: H */
    public static final ErrorTypeKind f163966H = new ErrorTypeKind("DONT_CARE", 28, "Special DONT_CARE type", false, 2, null);

    /* renamed from: J */
    public static final ErrorTypeKind f163970J = new ErrorTypeKind("FUNCTION_PLACEHOLDER_TYPE", 30, "Function placeholder type (arguments: %s)", false, 2, null);

    /* renamed from: K */
    public static final ErrorTypeKind f163972K = new ErrorTypeKind("TYPE_FOR_RESULT", 31, "Stubbed 'Result' type", false, 2, null);

    /* renamed from: L */
    public static final ErrorTypeKind f163974L = new ErrorTypeKind("TYPE_FOR_COMPILER_EXCEPTION", 32, "Error type for a compiler exception while analyzing %s", false, 2, null);

    /* renamed from: M */
    public static final ErrorTypeKind f163976M = new ErrorTypeKind("ERROR_FLEXIBLE_TYPE", 33, "Error java flexible type with id %s. (%s..%s)", false, 2, null);

    /* renamed from: N */
    public static final ErrorTypeKind f163978N = new ErrorTypeKind("ERROR_RAW_TYPE", 34, "Error raw type %s", false, 2, null);

    /* renamed from: O */
    public static final ErrorTypeKind f163980O = new ErrorTypeKind("TYPE_WITH_MISMATCHED_TYPE_ARGUMENTS_AND_PARAMETERS", 35, "Inconsistent type %s (parameters.size = %s, arguments.size = %s)", false, 2, null);

    /* renamed from: P */
    public static final ErrorTypeKind f163982P = new ErrorTypeKind("ILLEGAL_TYPE_RANGE_FOR_DYNAMIC", 36, "Illegal type range for dynamic type %s..%s", false, 2, null);

    /* renamed from: R */
    public static final ErrorTypeKind f163986R = new ErrorTypeKind("CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER_BY_NAME", 38, "Couldn't deserialize type parameter %s in %s", false, 2, null);

    /* renamed from: S */
    public static final ErrorTypeKind f163988S = new ErrorTypeKind("INCONSISTENT_SUSPEND_FUNCTION", 39, "Inconsistent suspend function type in metadata with constructor %s", false, 2, null);

    /* renamed from: T */
    public static final ErrorTypeKind f163990T = new ErrorTypeKind("UNEXPECTED_FLEXIBLE_TYPE_ID", 40, "Unexpected id of a flexible type %s. (%s..%s)", false, 2, null);

    /* renamed from: U */
    public static final ErrorTypeKind f163992U = new ErrorTypeKind("UNKNOWN_TYPE", 41, "Unknown type", false, 2, null);

    /* renamed from: V */
    public static final ErrorTypeKind f163994V = new ErrorTypeKind("NO_TYPE_SPECIFIED", 42, "No type specified for %s", false, 2, null);

    /* renamed from: W */
    public static final ErrorTypeKind f163996W = new ErrorTypeKind("NO_TYPE_FOR_LOOP_RANGE", 43, "Loop range has no type", false, 2, null);

    /* renamed from: X */
    public static final ErrorTypeKind f163998X = new ErrorTypeKind("NO_TYPE_FOR_LOOP_PARAMETER", 44, "Loop parameter has no type", false, 2, null);

    /* renamed from: Z */
    public static final ErrorTypeKind f164002Z = new ErrorTypeKind("MISSED_TYPE_ARGUMENT_FOR_TYPE_PARAMETER", 46, "Missed a type argument for a type parameter %s", false, 2, null);

    /* renamed from: u0 */
    public static final ErrorTypeKind f164027u0 = new ErrorTypeKind("PARSE_ERROR_ARGUMENT", 47, "Error type for parse error argument %s", false, 2, null);

    /* renamed from: v0 */
    public static final ErrorTypeKind f164029v0 = new ErrorTypeKind("STAR_PROJECTION_IN_CALL", 48, "Error type for star projection directly passing as a call type argument", false, 2, null);

    /* renamed from: w0 */
    public static final ErrorTypeKind f164031w0 = new ErrorTypeKind("PROHIBITED_DYNAMIC_TYPE", 49, "Dynamic type in a not allowed context", false, 2, null);

    /* renamed from: x0 */
    public static final ErrorTypeKind f164033x0 = new ErrorTypeKind("NOT_ANNOTATION_TYPE_IN_ANNOTATION_CONTEXT", 50, "Not an annotation type %s in the annotation context", false, 2, null);

    /* renamed from: y0 */
    public static final ErrorTypeKind f164035y0 = new ErrorTypeKind("UNIT_RETURN_TYPE_FOR_INC_DEC", 51, "Unit type returned by inc or dec", false, 2, null);

    /* renamed from: z0 */
    public static final ErrorTypeKind f164037z0 = new ErrorTypeKind("RETURN_NOT_ALLOWED", 52, "Return not allowed", false, 2, null);

    /* renamed from: A0 */
    public static final ErrorTypeKind f163953A0 = new ErrorTypeKind("UNRESOLVED_PARCEL_TYPE", 53, "Unresolved 'Parcel' type", true);

    /* renamed from: B0 */
    public static final ErrorTypeKind f163955B0 = new ErrorTypeKind("KAPT_ERROR_TYPE", 54, "Kapt error type", false, 2, null);

    /* renamed from: C0 */
    public static final ErrorTypeKind f163957C0 = new ErrorTypeKind("SYNTHETIC_ELEMENT_ERROR_TYPE", 55, "Error type for synthetic element", false, 2, null);

    /* renamed from: E0 */
    public static final ErrorTypeKind f163961E0 = new ErrorTypeKind("ERROR_EXPRESSION_TYPE", 57, "Error expression type", false, 2, null);

    /* renamed from: F0 */
    public static final ErrorTypeKind f163963F0 = new ErrorTypeKind("ERROR_RECEIVER_TYPE", 58, "Error receiver type for %s", false, 2, null);

    /* renamed from: G0 */
    public static final ErrorTypeKind f163965G0 = new ErrorTypeKind("ERROR_CONSTANT_VALUE", 59, "Error constant value %s", false, 2, null);

    /* renamed from: H0 */
    public static final ErrorTypeKind f163967H0 = new ErrorTypeKind("EMPTY_CALLABLE_REFERENCE", 60, "Empty callable reference", false, 2, null);

    /* renamed from: I0 */
    public static final ErrorTypeKind f163969I0 = new ErrorTypeKind("UNSUPPORTED_CALLABLE_REFERENCE_TYPE", 61, "Unsupported callable reference type %s", false, 2, null);

    /* renamed from: J0 */
    public static final ErrorTypeKind f163971J0 = new ErrorTypeKind("TYPE_FOR_DELEGATION", 62, "Error delegation type for %s", false, 2, null);

    /* renamed from: K0 */
    public static final ErrorTypeKind f163973K0 = new ErrorTypeKind("UNAVAILABLE_TYPE_FOR_DECLARATION", 63, "Type is unavailable for declaration %s", false, 2, null);

    /* renamed from: M0 */
    public static final ErrorTypeKind f163977M0 = new ErrorTypeKind("ERROR_TYPE_PROJECTION", 65, "Error type projection", false, 2, null);

    /* renamed from: N0 */
    public static final ErrorTypeKind f163979N0 = new ErrorTypeKind("ERROR_SUPER_TYPE", 66, "Error super type", false, 2, null);

    /* renamed from: O0 */
    public static final ErrorTypeKind f163981O0 = new ErrorTypeKind("SUPER_TYPE_FOR_ERROR_TYPE", 67, "Supertype of error type %s", false, 2, null);

    /* renamed from: P0 */
    public static final ErrorTypeKind f163983P0 = new ErrorTypeKind("ERROR_PROPERTY_TYPE", 68, "Error property type", false, 2, null);

    /* renamed from: Q0 */
    public static final ErrorTypeKind f163985Q0 = new ErrorTypeKind("ERROR_CLASS", 69, "Error class", false, 2, null);

    /* renamed from: R0 */
    public static final ErrorTypeKind f163987R0 = new ErrorTypeKind("TYPE_FOR_ERROR_TYPE_CONSTRUCTOR", 70, "Type for error type constructor (%s)", false, 2, null);

    /* renamed from: S0 */
    public static final ErrorTypeKind f163989S0 = new ErrorTypeKind("INTERSECTION_OF_ERROR_TYPES", 71, "Intersection of error types %s", false, 2, null);

    /* renamed from: U0 */
    public static final ErrorTypeKind f163993U0 = new ErrorTypeKind("NOT_FOUND_UNSIGNED_TYPE", 73, "Unsigned type %s not found", false, 2, null);

    /* renamed from: V0 */
    public static final ErrorTypeKind f163995V0 = new ErrorTypeKind("ERROR_ENUM_TYPE", 74, "Not found the corresponding enum class for given enum entry %s.%s", false, 2, null);

    /* renamed from: W0 */
    public static final ErrorTypeKind f163997W0 = new ErrorTypeKind("NO_RECORDED_TYPE", 75, "Not found recorded type for %s", false, 2, null);

    /* renamed from: X0 */
    public static final ErrorTypeKind f163999X0 = new ErrorTypeKind("NOT_FOUND_DESCRIPTOR_FOR_FUNCTION", 76, "Descriptor not found for function %s", false, 2, null);

    /* renamed from: Y0 */
    public static final ErrorTypeKind f164001Y0 = new ErrorTypeKind("NOT_FOUND_DESCRIPTOR_FOR_CLASS", 77, "Cannot build class type, descriptor not found for builder %s", false, 2, null);

    /* renamed from: Z0 */
    public static final ErrorTypeKind f164003Z0 = new ErrorTypeKind("NOT_FOUND_DESCRIPTOR_FOR_TYPE_PARAMETER", 78, "Cannot build type parameter type, descriptor not found for builder %s", false, 2, null);

    /* renamed from: a1 */
    public static final ErrorTypeKind f164004a1 = new ErrorTypeKind("UNMAPPED_ANNOTATION_TARGET_TYPE", 79, "Type for unmapped Java annotation target to Kotlin one", false, 2, null);

    /* renamed from: c1 */
    public static final ErrorTypeKind f164006c1 = new ErrorTypeKind("NOT_FOUND_FQNAME_FOR_JAVA_ANNOTATION", 81, "No fqName for annotation %s", false, 2, null);

    /* renamed from: d1 */
    public static final ErrorTypeKind f164007d1 = new ErrorTypeKind("NOT_FOUND_FQNAME", 82, "No fqName for %s", false, 2, null);

    /* renamed from: e1 */
    public static final ErrorTypeKind f164008e1 = new ErrorTypeKind("TYPE_FOR_GENERATED_ERROR_EXPRESSION", 83, "Type for generated error expression", false, 2, null);

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        f164024s = new ErrorTypeKind("IMPLICIT_RETURN_TYPE_FOR_PROPERTY_ACCESSOR", 13, "Implicit return type for property accessor %s cannot be resolved", false, 2, defaultConstructorMarker);
        f163952A = new ErrorTypeKind("UNINFERRED_LAMBDA_PARAMETER_TYPE", 21, "Cannot infer a lambda parameter type", false, 2, defaultConstructorMarker);
        f163968I = new ErrorTypeKind("STUB_TYPE", 29, "Stub type %s", false, 2, defaultConstructorMarker);
        f163984Q = new ErrorTypeKind("CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER", 37, "Unknown type parameter %s. Please try recompiling module containing \"%s\"", false, 2, defaultConstructorMarker);
        f164000Y = new ErrorTypeKind("MISSED_TYPE_FOR_PARAMETER", 45, "Missed a type for a value parameter %s", false, 2, defaultConstructorMarker);
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        f163959D0 = new ErrorTypeKind("AD_HOC_ERROR_TYPE_FOR_LIGHTER_CLASSES_RESOLVE", 56, "Error type in ad hoc resolve for lighter classes", false, 2, defaultConstructorMarker2);
        f163975L0 = new ErrorTypeKind("ERROR_TYPE_PARAMETER", 64, "Error type parameter", false, 2, defaultConstructorMarker2);
        f163991T0 = new ErrorTypeKind("CANNOT_COMPUTE_ERASED_BOUND", 72, "Cannot compute erased upper bound of a type parameter %s", false, 2, defaultConstructorMarker2);
        f164005b1 = new ErrorTypeKind("UNKNOWN_ARRAY_ELEMENT_TYPE_OF_ANNOTATION_ARGUMENT", 80, "Unknown type for an array element of a java annotation argument", false, 2, defaultConstructorMarker2);
        ErrorTypeKind[] errorTypeKindArrM129894a = m129894a();
        f164010f1 = errorTypeKindArrM129894a;
        f164012g1 = EnumEntriesKt.m123683a(errorTypeKindArrM129894a);
    }

    public ErrorTypeKind(String str, int i14, String str2, boolean z14) {
        this.f164038d = str2;
        this.f164039e = z14;
    }

    /* renamed from: a */
    public static final /* synthetic */ ErrorTypeKind[] m129894a() {
        return new ErrorTypeKind[]{f164009f, f164011g, f164013h, f164014i, f164015j, f164016k, f164017l, f164018m, f164019n, f164020o, f164021p, f164022q, f164023r, f164024s, f164025t, f164026u, f164028v, f164030w, f164032x, f164034y, f164036z, f163952A, f163954B, f163956C, f163958D, f163960E, f163962F, f163964G, f163966H, f163968I, f163970J, f163972K, f163974L, f163976M, f163978N, f163980O, f163982P, f163984Q, f163986R, f163988S, f163990T, f163992U, f163994V, f163996W, f163998X, f164000Y, f164002Z, f164027u0, f164029v0, f164031w0, f164033x0, f164035y0, f164037z0, f163953A0, f163955B0, f163957C0, f163959D0, f163961E0, f163963F0, f163965G0, f163967H0, f163969I0, f163971J0, f163973K0, f163975L0, f163977M0, f163979N0, f163981O0, f163983P0, f163985Q0, f163987R0, f163989S0, f163991T0, f163993U0, f163995V0, f163997W0, f163999X0, f164001Y0, f164003Z0, f164004a1, f164005b1, f164006c1, f164007d1, f164008e1};
    }

    public static ErrorTypeKind valueOf(String str) {
        return (ErrorTypeKind) Enum.valueOf(ErrorTypeKind.class, str);
    }

    public static ErrorTypeKind[] values() {
        return (ErrorTypeKind[]) f164010f1.clone();
    }

    @NotNull
    /* renamed from: b */
    public final String m129895b() {
        return this.f164038d;
    }

    /* renamed from: i */
    public final boolean m129896i() {
        return this.f164039e;
    }

    public /* synthetic */ ErrorTypeKind(String str, int i14, String str2, boolean z14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i14, str2, (i15 & 2) != 0 ? false : z14);
    }
}
