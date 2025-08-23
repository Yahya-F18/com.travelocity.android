package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorImpl;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerValueTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypePreparator;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: KotlinTypePreparator.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public abstract class KotlinTypePreparator extends AbstractTypePreparator {

    /* compiled from: KotlinTypePreparator.kt */
    public static final class Default extends KotlinTypePreparator {

        /* renamed from: a */
        @NotNull
        public static final Default f163876a = new Default();

        private Default() {
        }
    }

    /* compiled from: KotlinTypePreparator.kt */
    /* renamed from: kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypePreparator$a */
    public /* synthetic */ class C41328a extends FunctionReference implements Function1<KotlinTypeMarker, UnwrappedType> {
        public C41328a(Object obj) {
            super(1, obj);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public final String getName() {
            return "prepareType";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m123839c(KotlinTypePreparator.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "prepareType(Lorg/jetbrains/kotlin/types/model/KotlinTypeMarker;)Lorg/jetbrains/kotlin/types/UnwrappedType;";
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final UnwrappedType invoke(KotlinTypeMarker p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            return ((KotlinTypePreparator) this.receiver).mo129470a(p04);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypePreparator
    @NotNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public UnwrappedType mo129470a(@NotNull KotlinTypeMarker type) {
        UnwrappedType unwrappedTypeM129536e;
        Intrinsics.checkNotNullParameter(type, "type");
        if (!(type instanceof KotlinType)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        UnwrappedType unwrappedTypeMo129532P0 = ((KotlinType) type).mo129532P0();
        if (unwrappedTypeMo129532P0 instanceof SimpleType) {
            unwrappedTypeM129536e = m129810c((SimpleType) unwrappedTypeMo129532P0);
        } else {
            if (!(unwrappedTypeMo129532P0 instanceof FlexibleType)) {
                throw new NoWhenBranchMatchedException();
            }
            FlexibleType flexibleType = (FlexibleType) unwrappedTypeMo129532P0;
            SimpleType simpleTypeM129810c = m129810c(flexibleType.m129505U0());
            SimpleType simpleTypeM129810c2 = m129810c(flexibleType.m129506V0());
            unwrappedTypeM129536e = (simpleTypeM129810c == flexibleType.m129505U0() && simpleTypeM129810c2 == flexibleType.m129506V0()) ? unwrappedTypeMo129532P0 : KotlinTypeFactory.m129536e(simpleTypeM129810c, simpleTypeM129810c2);
        }
        return TypeWithEnhancementKt.m129726c(unwrappedTypeM129536e, unwrappedTypeMo129532P0, new C41328a(this));
    }

    /* renamed from: c */
    public final SimpleType m129810c(SimpleType simpleType) {
        KotlinType type;
        TypeConstructor typeConstructorMo128792M0 = simpleType.mo128792M0();
        IntersectionTypeConstructor intersectionTypeConstructorM129530s = null;
        unwrappedTypeMo129532P0 = null;
        UnwrappedType unwrappedTypeMo129532P0 = null;
        if (typeConstructorMo128792M0 instanceof CapturedTypeConstructorImpl) {
            CapturedTypeConstructorImpl capturedTypeConstructorImpl = (CapturedTypeConstructorImpl) typeConstructorMo128792M0;
            TypeProjection projection = capturedTypeConstructorImpl.getProjection();
            if (projection.mo129576c() != Variance.f163860i) {
                projection = null;
            }
            if (projection != null && (type = projection.getType()) != null) {
                unwrappedTypeMo129532P0 = type.mo129532P0();
            }
            UnwrappedType unwrappedType = unwrappedTypeMo129532P0;
            if (capturedTypeConstructorImpl.m128797g() == null) {
                TypeProjection projection2 = capturedTypeConstructorImpl.getProjection();
                Collection<KotlinType> collectionMo125053f = capturedTypeConstructorImpl.mo125053f();
                ArrayList arrayList = new ArrayList(C41064g.m123540y(collectionMo125053f, 10));
                Iterator<T> it = collectionMo125053f.iterator();
                while (it.hasNext()) {
                    arrayList.add(((KotlinType) it.next()).mo129532P0());
                }
                capturedTypeConstructorImpl.m128799i(new NewCapturedTypeConstructor(projection2, arrayList, null, 4, null));
            }
            CaptureStatus captureStatus = CaptureStatus.f164048d;
            NewCapturedTypeConstructor newCapturedTypeConstructorM128797g = capturedTypeConstructorImpl.m128797g();
            Intrinsics.m123812g(newCapturedTypeConstructorM128797g);
            return new NewCapturedType(captureStatus, newCapturedTypeConstructorM128797g, unwrappedType, simpleType.mo128791L0(), simpleType.mo126119N0(), false, 32, null);
        }
        boolean z14 = false;
        if (typeConstructorMo128792M0 instanceof IntegerValueTypeConstructor) {
            Collection<KotlinType> collectionMo125053f2 = ((IntegerValueTypeConstructor) typeConstructorMo128792M0).mo125053f();
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(collectionMo125053f2, 10));
            Iterator<T> it4 = collectionMo125053f2.iterator();
            while (it4.hasNext()) {
                KotlinType kotlinTypeM129714p = TypeUtils.m129714p((KotlinType) it4.next(), simpleType.mo126119N0());
                Intrinsics.checkNotNullExpressionValue(kotlinTypeM129714p, "makeNullableAsSpecified(...)");
                arrayList2.add(kotlinTypeM129714p);
            }
            return KotlinTypeFactory.m129545o(simpleType.mo128791L0(), new IntersectionTypeConstructor(arrayList2), C41063f.m123527n(), false, simpleType.mo126073s());
        }
        if (!(typeConstructorMo128792M0 instanceof IntersectionTypeConstructor) || !simpleType.mo126119N0()) {
            return simpleType;
        }
        IntersectionTypeConstructor intersectionTypeConstructor = (IntersectionTypeConstructor) typeConstructorMo128792M0;
        Collection<KotlinType> collectionMo125053f3 = intersectionTypeConstructor.mo125053f();
        ArrayList arrayList3 = new ArrayList(C41064g.m123540y(collectionMo125053f3, 10));
        Iterator<T> it5 = collectionMo125053f3.iterator();
        while (it5.hasNext()) {
            arrayList3.add(TypeUtilsKt.m129923B((KotlinType) it5.next()));
            z14 = true;
        }
        if (z14) {
            KotlinType kotlinTypeM129527l = intersectionTypeConstructor.m129527l();
            intersectionTypeConstructorM129530s = new IntersectionTypeConstructor(arrayList3).m129530s(kotlinTypeM129527l != null ? TypeUtilsKt.m129923B(kotlinTypeM129527l) : null);
        }
        if (intersectionTypeConstructorM129530s != null) {
            intersectionTypeConstructor = intersectionTypeConstructorM129530s;
        }
        return intersectionTypeConstructor.m129526j();
    }
}
