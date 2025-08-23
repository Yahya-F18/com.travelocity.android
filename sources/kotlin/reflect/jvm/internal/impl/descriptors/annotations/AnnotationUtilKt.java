package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.utils.BranchConstants;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AnnotationValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ArrayValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.StringValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;
import su3.C69836a;

/* compiled from: annotationUtil.kt */
/* loaded from: classes11.dex */
public final class AnnotationUtilKt {

    /* renamed from: a */
    @NotNull
    public static final Name f161065a;

    /* renamed from: b */
    @NotNull
    public static final Name f161066b;

    /* renamed from: c */
    @NotNull
    public static final Name f161067c;

    /* renamed from: d */
    @NotNull
    public static final Name f161068d;

    /* renamed from: e */
    @NotNull
    public static final Name f161069e;

    static {
        Name nameM127885m = Name.m127885m(GrowthMobileProviderImpl.MESSAGE);
        Intrinsics.checkNotNullExpressionValue(nameM127885m, "identifier(...)");
        f161065a = nameM127885m;
        Name nameM127885m2 = Name.m127885m("replaceWith");
        Intrinsics.checkNotNullExpressionValue(nameM127885m2, "identifier(...)");
        f161066b = nameM127885m2;
        Name nameM127885m3 = Name.m127885m(BranchConstants.BRANCH_EVENT_LEVEL);
        Intrinsics.checkNotNullExpressionValue(nameM127885m3, "identifier(...)");
        f161067c = nameM127885m3;
        Name nameM127885m4 = Name.m127885m("expression");
        Intrinsics.checkNotNullExpressionValue(nameM127885m4, "identifier(...)");
        f161068d = nameM127885m4;
        Name nameM127885m5 = Name.m127885m("imports");
        Intrinsics.checkNotNullExpressionValue(nameM127885m5, "identifier(...)");
        f161069e = nameM127885m5;
    }

    @NotNull
    /* renamed from: b */
    public static final AnnotationDescriptor m125008b(@NotNull KotlinBuiltIns kotlinBuiltIns, @NotNull String message, @NotNull String replaceWith, @NotNull String level, boolean z14) {
        Intrinsics.checkNotNullParameter(kotlinBuiltIns, "<this>");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(replaceWith, "replaceWith");
        Intrinsics.checkNotNullParameter(level, "level");
        BuiltInAnnotationDescriptor builtInAnnotationDescriptor = new BuiltInAnnotationDescriptor(kotlinBuiltIns, StandardNames.FqNames.f160737B, C41077t.m123594n(TuplesKt.m122991a(f161068d, new StringValue(replaceWith)), TuplesKt.m122991a(f161069e, new ArrayValue(C41063f.m123527n(), new C69836a(kotlinBuiltIns)))), false, 8, null);
        FqName fqName = StandardNames.FqNames.f160824y;
        Pair pairM122991a = TuplesKt.m122991a(f161065a, new StringValue(message));
        Pair pairM122991a2 = TuplesKt.m122991a(f161066b, new AnnotationValue(builtInAnnotationDescriptor));
        Name name = f161067c;
        ClassId classIdM127850c = ClassId.f162852d.m127850c(StandardNames.FqNames.f160735A);
        Name nameM127885m = Name.m127885m(level);
        Intrinsics.checkNotNullExpressionValue(nameM127885m, "identifier(...)");
        return new BuiltInAnnotationDescriptor(kotlinBuiltIns, fqName, C41077t.m123594n(pairM122991a, pairM122991a2, TuplesKt.m122991a(name, new EnumValue(classIdM127850c, nameM127885m))), z14);
    }

    /* renamed from: c */
    public static /* synthetic */ AnnotationDescriptor m125009c(KotlinBuiltIns kotlinBuiltIns, String str, String str2, String str3, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str2 = "";
        }
        if ((i14 & 4) != 0) {
            str3 = "WARNING";
        }
        if ((i14 & 8) != 0) {
            z14 = false;
        }
        return m125008b(kotlinBuiltIns, str, str2, str3, z14);
    }

    /* renamed from: d */
    public static final KotlinType m125010d(KotlinBuiltIns kotlinBuiltIns, ModuleDescriptor module) {
        Intrinsics.checkNotNullParameter(module, "module");
        SimpleType simpleTypeM124577l = module.mo124917q().m124577l(Variance.f163859h, kotlinBuiltIns.m124567W());
        Intrinsics.checkNotNullExpressionValue(simpleTypeM124577l, "getArrayType(...)");
        return simpleTypeM124577l;
    }
}
