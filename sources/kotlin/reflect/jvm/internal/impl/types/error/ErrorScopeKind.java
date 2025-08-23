package kotlin.reflect.jvm.internal.impl.types.error;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ErrorScopeKind.kt */
/* loaded from: classes11.dex */
public final class ErrorScopeKind {

    /* renamed from: e */
    public static final ErrorScopeKind f163929e = new ErrorScopeKind("CAPTURED_TYPE_SCOPE", 0, "No member resolution should be done on captured type, it used only during constraint system resolution");

    /* renamed from: f */
    public static final ErrorScopeKind f163930f = new ErrorScopeKind("INTEGER_LITERAL_TYPE_SCOPE", 1, "Scope for integer literal type (%s)");

    /* renamed from: g */
    public static final ErrorScopeKind f163931g = new ErrorScopeKind("ERASED_RECEIVER_TYPE_SCOPE", 2, "Error scope for erased receiver type");

    /* renamed from: h */
    public static final ErrorScopeKind f163932h = new ErrorScopeKind("SCOPE_FOR_ABBREVIATION_TYPE", 3, "Scope for abbreviation %s");

    /* renamed from: i */
    public static final ErrorScopeKind f163933i = new ErrorScopeKind("STUB_TYPE_SCOPE", 4, "Scope for stub type %s");

    /* renamed from: j */
    public static final ErrorScopeKind f163934j = new ErrorScopeKind("NON_CLASSIFIER_SUPER_TYPE_SCOPE", 5, "A scope for common supertype which is not a normal classifier");

    /* renamed from: k */
    public static final ErrorScopeKind f163935k = new ErrorScopeKind("ERROR_TYPE_SCOPE", 6, "Scope for error type %s");

    /* renamed from: l */
    public static final ErrorScopeKind f163936l = new ErrorScopeKind("UNSUPPORTED_TYPE_SCOPE", 7, "Scope for unsupported type %s");

    /* renamed from: m */
    public static final ErrorScopeKind f163937m = new ErrorScopeKind("SCOPE_FOR_ERROR_CLASS", 8, "Error scope for class %s with arguments: %s");

    /* renamed from: n */
    public static final ErrorScopeKind f163938n = new ErrorScopeKind("SCOPE_FOR_ERROR_RESOLUTION_CANDIDATE", 9, "Error resolution candidate for call %s");

    /* renamed from: o */
    public static final /* synthetic */ ErrorScopeKind[] f163939o;

    /* renamed from: p */
    public static final /* synthetic */ EnumEntries f163940p;

    /* renamed from: d */
    @NotNull
    public final String f163941d;

    static {
        ErrorScopeKind[] errorScopeKindArrM129886a = m129886a();
        f163939o = errorScopeKindArrM129886a;
        f163940p = EnumEntriesKt.m123683a(errorScopeKindArrM129886a);
    }

    public ErrorScopeKind(String str, int i14, String str2) {
        this.f163941d = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ ErrorScopeKind[] m129886a() {
        return new ErrorScopeKind[]{f163929e, f163930f, f163931g, f163932h, f163933i, f163934j, f163935k, f163936l, f163937m, f163938n};
    }

    public static ErrorScopeKind valueOf(String str) {
        return (ErrorScopeKind) Enum.valueOf(ErrorScopeKind.class, str);
    }

    public static ErrorScopeKind[] values() {
        return (ErrorScopeKind[]) f163939o.clone();
    }

    @NotNull
    /* renamed from: b */
    public final String m129887b() {
        return this.f163941d;
    }
}
