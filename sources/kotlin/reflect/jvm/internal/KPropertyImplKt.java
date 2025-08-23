package kotlin.reflect.jvm.internal;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.KPropertyImpl;
import kotlin.reflect.jvm.internal.calls.CallerImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import org.jetbrains.annotations.NotNull;

/* compiled from: KPropertyImpl.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a'\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u00020\u0001*\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\b\"\"\u0010\f\u001a\u0004\u0018\u00010\t*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"Lkotlin/reflect/jvm/internal/KPropertyImpl$Accessor;", "", "isGetter", "Lkotlin/reflect/jvm/internal/calls/Caller;", "b", "(Lkotlin/reflect/jvm/internal/KPropertyImpl$Accessor;Z)Lkotlin/reflect/jvm/internal/calls/Caller;", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "g", "(Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;)Z", "", PhoneLaunchActivity.TAG, "(Lkotlin/reflect/jvm/internal/KPropertyImpl$Accessor;)Ljava/lang/Object;", "boundReceiver", "kotlin-reflection"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class KPropertyImplKt {
    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0118  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.reflect.jvm.internal.calls.Caller<?> m124330b(kotlin.reflect.jvm.internal.KPropertyImpl.Accessor<?, ?> r6, boolean r7) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 587
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.KPropertyImplKt.m124330b(kotlin.reflect.jvm.internal.KPropertyImpl$Accessor, boolean):kotlin.reflect.jvm.internal.calls.Caller");
    }

    /* renamed from: c */
    public static final CallerImpl<Field> m124331c(KPropertyImpl.Accessor<?, ?> accessor, boolean z14, Field field) {
        return (m124335g(accessor.mo123994k().mo124318h0()) || !Modifier.isStatic(field.getModifiers())) ? z14 ? accessor.mo124134f0() ? new CallerImpl.FieldGetter.BoundInstance(field, m124334f(accessor)) : new CallerImpl.FieldGetter.Instance(field) : accessor.mo124134f0() ? new CallerImpl.FieldSetter.BoundInstance(field, m124333e(accessor), m124334f(accessor)) : new CallerImpl.FieldSetter.Instance(field, m124333e(accessor)) : m124332d(accessor) ? z14 ? accessor.mo124134f0() ? new CallerImpl.FieldGetter.BoundJvmStaticInObject(field) : new CallerImpl.FieldGetter.JvmStaticInObject(field) : accessor.mo124134f0() ? new CallerImpl.FieldSetter.BoundJvmStaticInObject(field, m124333e(accessor)) : new CallerImpl.FieldSetter.JvmStaticInObject(field, m124333e(accessor)) : z14 ? new CallerImpl.FieldGetter.Static(field) : new CallerImpl.FieldSetter.Static(field, m124333e(accessor));
    }

    /* renamed from: d */
    public static final boolean m124332d(KPropertyImpl.Accessor<?, ?> accessor) {
        return accessor.mo123994k().mo124318h0().getAnnotations().mo30117V0(UtilKt.m124395j());
    }

    /* renamed from: e */
    public static final boolean m124333e(KPropertyImpl.Accessor<?, ?> accessor) {
        return !TypeUtils.m129710l(accessor.mo123994k().mo124318h0().getType());
    }

    /* renamed from: f */
    public static final Object m124334f(@NotNull KPropertyImpl.Accessor<?, ?> accessor) {
        Intrinsics.checkNotNullParameter(accessor, "<this>");
        return accessor.mo123994k().m124313m0();
    }

    /* renamed from: g */
    public static final boolean m124335g(PropertyDescriptor propertyDescriptor) {
        DeclarationDescriptor declarationDescriptorMo124658b = propertyDescriptor.mo124658b();
        Intrinsics.checkNotNullExpressionValue(declarationDescriptorMo124658b, "getContainingDeclaration(...)");
        if (!DescriptorUtils.m128620x(declarationDescriptorMo124658b)) {
            return false;
        }
        DeclarationDescriptor declarationDescriptorMo124658b2 = declarationDescriptorMo124658b.mo124658b();
        if (DescriptorUtils.m128586C(declarationDescriptorMo124658b2) || DescriptorUtils.m128616t(declarationDescriptorMo124658b2)) {
            return (propertyDescriptor instanceof DeserializedPropertyDescriptor) && JvmProtoBufUtil.m127824f(((DeserializedPropertyDescriptor) propertyDescriptor).mo129196M());
        }
        return true;
    }
}
