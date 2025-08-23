package kotlin.jvm.internal;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Condition;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.SinceKotlin;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.KVariance;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeReference.kt */
@SinceKotlin
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 32\u00020\u0001:\u00014B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB'\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\n\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u0015*\u00020\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010!\u001a\u0004\b\"\u0010#R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00018\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b$\u0010%\u0012\u0004\b(\u0010)\u001a\u0004\b&\u0010'R \u0010\t\u001a\u00020\b8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010*\u0012\u0004\b,\u0010)\u001a\u0004\b+\u0010\u0014R\u0014\u0010\r\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u001c\u00102\u001a\u00020\u0015*\u0006\u0012\u0002\b\u00030/8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u00101¨\u00065"}, m122960d2 = {"Lkotlin/jvm/internal/TypeReference;", "Lkotlin/reflect/KType;", "Lkotlin/reflect/KClassifier;", "classifier", "", "Lkotlin/reflect/KTypeProjection;", Condition.JSON_PROPERTY_ARGUMENTS, "platformTypeUpperBound", "", "flags", "<init>", "(Lkotlin/reflect/KClassifier;Ljava/util/List;Lkotlin/reflect/KType;I)V", "", "isMarkedNullable", "(Lkotlin/reflect/KClassifier;Ljava/util/List;Z)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "convertPrimitiveToWrapper", "e", "(Z)Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkotlin/reflect/KTypeProjection;)Ljava/lang/String;", "d", "Lkotlin/reflect/KClassifier;", "g", "()Lkotlin/reflect/KClassifier;", "Ljava/util/List;", "getArguments", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Lkotlin/reflect/KType;", "l", "()Lkotlin/reflect/KType;", "getPlatformTypeUpperBound$kotlin_stdlib$annotations", "()V", "I", "k", "getFlags$kotlin_stdlib$annotations", "n", "()Z", "Ljava/lang/Class;", "j", "(Ljava/lang/Class;)Ljava/lang/String;", "arrayClassName", "h", "Companion", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final class TypeReference implements KType {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final KClassifier classifier;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final List<KTypeProjection> arguments;

    /* renamed from: f, reason: from kotlin metadata */
    public final KType platformTypeUpperBound;

    /* renamed from: g, reason: from kotlin metadata */
    public final int flags;

    /* compiled from: TypeReference.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {

        /* renamed from: a */
        public static final /* synthetic */ int[] f160346a;

        static {
            int[] iArr = new int[KVariance.values().length];
            try {
                iArr[KVariance.f160434d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KVariance.f160435e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KVariance.f160436f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f160346a = iArr;
        }
    }

    /* compiled from: TypeReference.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lkotlin/reflect/KTypeProjection;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/reflect/KTypeProjection;)Ljava/lang/CharSequence;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: kotlin.jvm.internal.TypeReference$a */
    public static final class C41110a extends Lambda implements Function1<KTypeProjection, CharSequence> {
        public C41110a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(KTypeProjection it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return TypeReference.this.m123896c(it);
        }
    }

    @SinceKotlin
    public TypeReference(@NotNull KClassifier classifier, @NotNull List<KTypeProjection> arguments, KType kType, int i14) {
        Intrinsics.checkNotNullParameter(classifier, "classifier");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        this.classifier = classifier;
        this.arguments = arguments;
        this.platformTypeUpperBound = kType;
        this.flags = i14;
    }

    /* renamed from: c */
    public final String m123896c(KTypeProjection kTypeProjection) {
        String strValueOf;
        if (kTypeProjection.m123998d() == null) {
            return "*";
        }
        KType kTypeM123997c = kTypeProjection.m123997c();
        TypeReference typeReference = kTypeM123997c instanceof TypeReference ? (TypeReference) kTypeM123997c : null;
        if (typeReference == null || (strValueOf = typeReference.m123897e(true)) == null) {
            strValueOf = String.valueOf(kTypeProjection.m123997c());
        }
        int i14 = WhenMappings.f160346a[kTypeProjection.m123998d().ordinal()];
        if (i14 == 1) {
            return strValueOf;
        }
        if (i14 == 2) {
            return "in " + strValueOf;
        }
        if (i14 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return "out " + strValueOf;
    }

    /* renamed from: e */
    public final String m123897e(boolean convertPrimitiveToWrapper) {
        String name;
        KClassifier classifier = getClassifier();
        KClass kClass = classifier instanceof KClass ? (KClass) classifier : null;
        Class<?> clsM123762b = kClass != null ? JvmClassMappingKt.m123762b(kClass) : null;
        if (clsM123762b == null) {
            name = getClassifier().toString();
        } else if ((this.flags & 4) != 0) {
            name = "kotlin.Nothing";
        } else if (clsM123762b.isArray()) {
            name = m123899j(clsM123762b);
        } else if (convertPrimitiveToWrapper && clsM123762b.isPrimitive()) {
            KClassifier classifier2 = getClassifier();
            Intrinsics.m123813h(classifier2, "null cannot be cast to non-null type kotlin.reflect.KClass<*>");
            name = JvmClassMappingKt.m123763c((KClass) classifier2).getName();
        } else {
            name = clsM123762b.getName();
        }
        String str = name + (getArguments().isEmpty() ? "" : CollectionsKt.m123302E0(getArguments(), ", ", "<", ">", 0, null, new C41110a(), 24, null)) + (mo123902n() ? "?" : "");
        KType kType = this.platformTypeUpperBound;
        if (kType instanceof TypeReference) {
            String strM123897e = ((TypeReference) kType).m123897e(true);
            if (!Intrinsics.m123810e(strM123897e, str)) {
                if (Intrinsics.m123810e(strM123897e, str + '?')) {
                    return str + '!';
                }
                return '(' + str + TypeaheadConstants.TWO_DOT_VALUE + strM123897e + ')';
            }
        }
        return str;
    }

    public boolean equals(Object other) {
        if (!(other instanceof TypeReference)) {
            return false;
        }
        TypeReference typeReference = (TypeReference) other;
        return Intrinsics.m123810e(getClassifier(), typeReference.getClassifier()) && Intrinsics.m123810e(getArguments(), typeReference.getArguments()) && Intrinsics.m123810e(this.platformTypeUpperBound, typeReference.platformTypeUpperBound) && this.flags == typeReference.flags;
    }

    @Override // kotlin.reflect.KType
    @NotNull
    /* renamed from: g, reason: from getter */
    public KClassifier getClassifier() {
        return this.classifier;
    }

    @Override // kotlin.reflect.KType
    @NotNull
    public List<KTypeProjection> getArguments() {
        return this.arguments;
    }

    public int hashCode() {
        return (((getClassifier().hashCode() * 31) + getArguments().hashCode()) * 31) + Integer.hashCode(this.flags);
    }

    /* renamed from: j */
    public final String m123899j(Class<?> cls) {
        return Intrinsics.m123810e(cls, boolean[].class) ? "kotlin.BooleanArray" : Intrinsics.m123810e(cls, char[].class) ? "kotlin.CharArray" : Intrinsics.m123810e(cls, byte[].class) ? "kotlin.ByteArray" : Intrinsics.m123810e(cls, short[].class) ? "kotlin.ShortArray" : Intrinsics.m123810e(cls, int[].class) ? "kotlin.IntArray" : Intrinsics.m123810e(cls, float[].class) ? "kotlin.FloatArray" : Intrinsics.m123810e(cls, long[].class) ? "kotlin.LongArray" : Intrinsics.m123810e(cls, double[].class) ? "kotlin.DoubleArray" : "kotlin.Array";
    }

    /* renamed from: k, reason: from getter */
    public final int getFlags() {
        return this.flags;
    }

    /* renamed from: l, reason: from getter */
    public final KType getPlatformTypeUpperBound() {
        return this.platformTypeUpperBound;
    }

    @Override // kotlin.reflect.KType
    /* renamed from: n */
    public boolean mo123902n() {
        return (this.flags & 1) != 0;
    }

    @NotNull
    public String toString() {
        return m123897e(false) + " (Kotlin reflection is not available)";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TypeReference(@NotNull KClassifier classifier, @NotNull List<KTypeProjection> arguments, boolean z14) {
        this(classifier, arguments, null, z14 ? 1 : 0);
        Intrinsics.checkNotNullParameter(classifier, "classifier");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
    }
}
