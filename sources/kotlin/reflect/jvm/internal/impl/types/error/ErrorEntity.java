package kotlin.reflect.jvm.internal.impl.types.error;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ErrorEntity.kt */
/* loaded from: classes11.dex */
public final class ErrorEntity {

    /* renamed from: e */
    public static final ErrorEntity f163909e = new ErrorEntity("ERROR_CLASS", 0, "<Error class: %s>");

    /* renamed from: f */
    public static final ErrorEntity f163910f = new ErrorEntity("ERROR_FUNCTION", 1, "<Error function>");

    /* renamed from: g */
    public static final ErrorEntity f163911g = new ErrorEntity("ERROR_SCOPE", 2, "<Error scope>");

    /* renamed from: h */
    public static final ErrorEntity f163912h = new ErrorEntity("ERROR_MODULE", 3, "<Error module>");

    /* renamed from: i */
    public static final ErrorEntity f163913i = new ErrorEntity("ERROR_PROPERTY", 4, "<Error property>");

    /* renamed from: j */
    public static final ErrorEntity f163914j = new ErrorEntity("ERROR_TYPE", 5, "[Error type: %s]");

    /* renamed from: k */
    public static final ErrorEntity f163915k = new ErrorEntity("PARENT_OF_ERROR_SCOPE", 6, "<Fake parent for error lexical scope>");

    /* renamed from: l */
    public static final /* synthetic */ ErrorEntity[] f163916l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f163917m;

    /* renamed from: d */
    @NotNull
    public final String f163918d;

    static {
        ErrorEntity[] errorEntityArrM129877a = m129877a();
        f163916l = errorEntityArrM129877a;
        f163917m = EnumEntriesKt.m123683a(errorEntityArrM129877a);
    }

    public ErrorEntity(String str, int i14, String str2) {
        this.f163918d = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ ErrorEntity[] m129877a() {
        return new ErrorEntity[]{f163909e, f163910f, f163911g, f163912h, f163913i, f163914j, f163915k};
    }

    public static ErrorEntity valueOf(String str) {
        return (ErrorEntity) Enum.valueOf(ErrorEntity.class, str);
    }

    public static ErrorEntity[] values() {
        return (ErrorEntity[]) f163916l.clone();
    }

    @NotNull
    /* renamed from: b */
    public final String m129878b() {
        return this.f163918d;
    }
}
