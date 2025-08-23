package kotlin.reflect.jvm.internal;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KParameter;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import nu3.C56259x1;
import nu3.C56262y1;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReflectionObjectRenderer.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000bJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u001b\u001a\u00020\u001a*\u00060\u0016j\u0002`\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u001a*\u00060\u0016j\u0002`\u00172\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u001dH\u0002¢\u0006\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, m122960d2 = {"Lkotlin/reflect/jvm/internal/ReflectionObjectRenderer;", "", "<init>", "()V", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "descriptor", "", "k", "(Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;)Ljava/lang/String;", "Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", PhoneLaunchActivity.TAG, "(Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;)Ljava/lang/String;", "invoke", "h", "Lkotlin/reflect/jvm/internal/KParameterImpl;", "parameter", "j", "(Lkotlin/reflect/jvm/internal/KParameterImpl;)Ljava/lang/String;", "Lkotlin/reflect/jvm/internal/impl/types/KotlinType;", "type", "l", "(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Ljava/lang/String;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "Lkotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;", "receiver", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/StringBuilder;Lkotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;)V", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;", "callable", "d", "(Ljava/lang/StringBuilder;Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;)V", "e", "(Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;)Ljava/lang/String;", "Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRenderer;", "b", "Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRenderer;", "renderer", "kotlin-reflection"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final class ReflectionObjectRenderer {

    /* renamed from: a */
    @NotNull
    public static final ReflectionObjectRenderer f160591a = new ReflectionObjectRenderer();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final DescriptorRenderer renderer = DescriptorRenderer.f163159h;

    /* compiled from: ReflectionObjectRenderer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {

        /* renamed from: a */
        public static final /* synthetic */ int[] f160593a;

        static {
            int[] iArr = new int[KParameter.Kind.values().length];
            try {
                iArr[KParameter.Kind.f160425e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KParameter.Kind.f160424d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KParameter.Kind.f160426f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f160593a = iArr;
        }
    }

    private ReflectionObjectRenderer() {
    }

    /* renamed from: g */
    public static final CharSequence m124363g(ValueParameterDescriptor valueParameterDescriptor) {
        ReflectionObjectRenderer reflectionObjectRenderer = f160591a;
        KotlinType type = valueParameterDescriptor.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return reflectionObjectRenderer.m124372l(type);
    }

    /* renamed from: i */
    public static final CharSequence m124364i(ValueParameterDescriptor valueParameterDescriptor) {
        ReflectionObjectRenderer reflectionObjectRenderer = f160591a;
        KotlinType type = valueParameterDescriptor.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return reflectionObjectRenderer.m124372l(type);
    }

    /* renamed from: c */
    public final void m124365c(StringBuilder sb4, ReceiverParameterDescriptor receiverParameterDescriptor) {
        if (receiverParameterDescriptor != null) {
            KotlinType type = receiverParameterDescriptor.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            sb4.append(m124372l(type));
            sb4.append(TypeaheadConstants.DOT_VALUE);
        }
    }

    /* renamed from: d */
    public final void m124366d(StringBuilder sb4, CallableDescriptor callableDescriptor) {
        ReceiverParameterDescriptor receiverParameterDescriptorM124394i = UtilKt.m124394i(callableDescriptor);
        ReceiverParameterDescriptor receiverParameterDescriptorMo124813h0 = callableDescriptor.mo124813h0();
        m124365c(sb4, receiverParameterDescriptorM124394i);
        boolean z14 = (receiverParameterDescriptorM124394i == null || receiverParameterDescriptorMo124813h0 == null) ? false : true;
        if (z14) {
            sb4.append("(");
        }
        m124365c(sb4, receiverParameterDescriptorMo124813h0);
        if (z14) {
            sb4.append(")");
        }
    }

    /* renamed from: e */
    public final String m124367e(CallableDescriptor descriptor) {
        if (descriptor instanceof PropertyDescriptor) {
            return m124371k((PropertyDescriptor) descriptor);
        }
        if (descriptor instanceof FunctionDescriptor) {
            return m124368f((FunctionDescriptor) descriptor);
        }
        throw new IllegalStateException(("Illegal callable: " + descriptor).toString());
    }

    @NotNull
    /* renamed from: f */
    public final String m124368f(@NotNull FunctionDescriptor descriptor) throws IOException {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        StringBuilder sb4 = new StringBuilder();
        sb4.append("fun ");
        ReflectionObjectRenderer reflectionObjectRenderer = f160591a;
        reflectionObjectRenderer.m124366d(sb4, descriptor);
        DescriptorRenderer descriptorRenderer = renderer;
        Name name = descriptor.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        sb4.append(descriptorRenderer.mo128293V(name, true));
        List<ValueParameterDescriptor> listMo124814j = descriptor.mo124814j();
        Intrinsics.checkNotNullExpressionValue(listMo124814j, "getValueParameters(...)");
        CollectionsKt___CollectionsKt.m123298B0(listMo124814j, sb4, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : "(", (124 & 8) == 0 ? ")" : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : C56259x1.f223137d);
        sb4.append(": ");
        KotlinType returnType = descriptor.getReturnType();
        Intrinsics.m123812g(returnType);
        sb4.append(reflectionObjectRenderer.m124372l(returnType));
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    /* renamed from: h */
    public final String m124369h(@NotNull FunctionDescriptor invoke) throws IOException {
        Intrinsics.checkNotNullParameter(invoke, "invoke");
        StringBuilder sb4 = new StringBuilder();
        ReflectionObjectRenderer reflectionObjectRenderer = f160591a;
        reflectionObjectRenderer.m124366d(sb4, invoke);
        List<ValueParameterDescriptor> listMo124814j = invoke.mo124814j();
        Intrinsics.checkNotNullExpressionValue(listMo124814j, "getValueParameters(...)");
        CollectionsKt___CollectionsKt.m123298B0(listMo124814j, sb4, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : "(", (124 & 8) == 0 ? ")" : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : C56262y1.f223140d);
        sb4.append(" -> ");
        KotlinType returnType = invoke.getReturnType();
        Intrinsics.m123812g(returnType);
        sb4.append(reflectionObjectRenderer.m124372l(returnType));
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    /* renamed from: j */
    public final String m124370j(@NotNull KParameterImpl parameter) {
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        StringBuilder sb4 = new StringBuilder();
        int i14 = WhenMappings.f160593a[parameter.getKind().ordinal()];
        if (i14 == 1) {
            sb4.append("extension receiver parameter");
        } else if (i14 == 2) {
            sb4.append("instance parameter");
        } else {
            if (i14 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            sb4.append("parameter #" + parameter.getIndex() + ' ' + parameter.getName());
        }
        sb4.append(" of ");
        sb4.append(f160591a.m124367e(parameter.m124287l().mo124318h0()));
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    /* renamed from: k */
    public final String m124371k(@NotNull PropertyDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        StringBuilder sb4 = new StringBuilder();
        sb4.append(descriptor.mo124991D() ? "var " : "val ");
        ReflectionObjectRenderer reflectionObjectRenderer = f160591a;
        reflectionObjectRenderer.m124366d(sb4, descriptor);
        DescriptorRenderer descriptorRenderer = renderer;
        Name name = descriptor.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        sb4.append(descriptorRenderer.mo128293V(name, true));
        sb4.append(": ");
        KotlinType type = descriptor.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        sb4.append(reflectionObjectRenderer.m124372l(type));
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    /* renamed from: l */
    public final String m124372l(@NotNull KotlinType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return renderer.mo128294W(type);
    }
}
