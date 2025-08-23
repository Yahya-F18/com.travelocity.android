package kotlin.reflect.jvm;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KFunction;
import kotlin.reflect.jvm.internal.EmptyContainerForLocal;
import kotlin.reflect.jvm.internal.KFunctionImpl;
import kotlin.reflect.jvm.internal.UtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmNameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer;
import org.jetbrains.annotations.NotNull;

/* compiled from: reflectLambda.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0003\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"R", "Lkotlin/Function;", "Lkotlin/reflect/KFunction;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/Function;)Lkotlin/reflect/KFunction;", "kotlin-reflection"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class ReflectLambdaKt {

    /* compiled from: reflectLambda.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kotlin.reflect.jvm.ReflectLambdaKt$a */
    public /* synthetic */ class C41126a extends FunctionReference implements Function2<MemberDeserializer, ProtoBuf.Function, SimpleFunctionDescriptor> {

        /* renamed from: d */
        public static final C41126a f160453d = new C41126a();

        public C41126a() {
            super(2);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public final String getName() {
            return "loadFunction";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m123839c(MemberDeserializer.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "loadFunction(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Function;)Lorg/jetbrains/kotlin/descriptors/SimpleFunctionDescriptor;";
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final SimpleFunctionDescriptor invoke(MemberDeserializer p04, ProtoBuf.Function p14) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            Intrinsics.checkNotNullParameter(p14, "p1");
            return p04.m129136s(p14);
        }
    }

    @ExperimentalReflectionOnLambdas
    /* renamed from: a */
    public static final <R> KFunction<R> m124033a(@NotNull Function<? extends R> function) {
        Intrinsics.checkNotNullParameter(function, "<this>");
        Metadata metadata = (Metadata) function.getClass().getAnnotation(Metadata.class);
        if (metadata == null) {
            return null;
        }
        String[] strArrM122959d1 = metadata.m122959d1();
        if (strArrM122959d1.length == 0) {
            strArrM122959d1 = null;
        }
        if (strArrM122959d1 == null) {
            return null;
        }
        Pair<JvmNameResolver, ProtoBuf.Function> pairM127827j = JvmProtoBufUtil.m127827j(strArrM122959d1, metadata.m122960d2());
        JvmNameResolver jvmNameResolverM122967a = pairM127827j.m122967a();
        ProtoBuf.Function functionM122968b = pairM127827j.m122968b();
        JvmMetadataVersion jvmMetadataVersion = new JvmMetadataVersion(metadata.m122962mv(), (metadata.m122964xi() & 8) != 0);
        Class<?> cls = function.getClass();
        ProtoBuf.TypeTable typeTableM126960i0 = functionM122968b.m126960i0();
        Intrinsics.checkNotNullExpressionValue(typeTableM126960i0, "getTypeTable(...)");
        return new KFunctionImpl(EmptyContainerForLocal.f160460g, (SimpleFunctionDescriptor) UtilKt.m124393h(cls, functionM122968b, jvmNameResolverM122967a, new TypeTable(typeTableM126960i0), jvmMetadataVersion, C41126a.f160453d));
    }
}
