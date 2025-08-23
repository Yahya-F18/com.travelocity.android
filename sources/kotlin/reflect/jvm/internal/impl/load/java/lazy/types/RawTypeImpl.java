package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import av3.C5468c;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.RawType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeParameterUpperBoundEraser;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: RawType.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class RawTypeImpl extends FlexibleType implements RawType {
    public RawTypeImpl(SimpleType simpleType, SimpleType simpleType2, boolean z14) {
        super(simpleType, simpleType2);
        if (z14) {
            return;
        }
        KotlinTypeChecker.f163875a.mo129808d(simpleType, simpleType2);
    }

    /* renamed from: a1 */
    public static final CharSequence m126060a1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "(raw) " + it;
    }

    /* renamed from: b1 */
    public static final boolean m126061b1(String str, String str2) {
        return Intrinsics.m123810e(str, StringsKt.m130280D0(str2, "out ")) || Intrinsics.m123810e(str2, "*");
    }

    /* renamed from: c1 */
    public static final List<String> m126062c1(DescriptorRenderer descriptorRenderer, KotlinType kotlinType) {
        List<TypeProjection> listMo128790K0 = kotlinType.mo128790K0();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listMo128790K0, 10));
        Iterator<T> it = listMo128790K0.iterator();
        while (it.hasNext()) {
            arrayList.add(descriptorRenderer.mo128295X((TypeProjection) it.next()));
        }
        return arrayList;
    }

    /* renamed from: d1 */
    public static final String m126063d1(String str, String str2) {
        if (!StringsKt.m130299T(str, '<', false, 2, null)) {
            return str;
        }
        return StringsKt.m130336l1(str, '<', null, 2, null) + '<' + str2 + '>' + StringsKt.m130328h1(str, '>', null, 2, null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.FlexibleType
    @NotNull
    /* renamed from: T0 */
    public SimpleType mo126068T0() {
        return m129505U0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.FlexibleType
    @NotNull
    /* renamed from: W0 */
    public String mo126069W0(@NotNull DescriptorRenderer renderer, @NotNull DescriptorRendererOptions options) {
        Intrinsics.checkNotNullParameter(renderer, "renderer");
        Intrinsics.checkNotNullParameter(options, "options");
        String strMo128294W = renderer.mo128294W(m129505U0());
        String strMo128294W2 = renderer.mo128294W(m129506V0());
        if (options.mo128397d()) {
            return "raw (" + strMo128294W + TypeaheadConstants.TWO_DOT_VALUE + strMo128294W2 + ')';
        }
        if (m129506V0().mo128790K0().isEmpty()) {
            return renderer.mo128291T(strMo128294W, strMo128294W2, TypeUtilsKt.m129941n(this));
        }
        List<String> listM126062c1 = m126062c1(renderer, m129505U0());
        List<String> listM126062c12 = m126062c1(renderer, m129506V0());
        List<String> list = listM126062c1;
        String strE0 = CollectionsKt.m123302E0(list, ", ", null, null, 0, null, C5468c.f29391d, 30, null);
        List<Pair> listB1 = CollectionsKt.m123299B1(list, listM126062c12);
        if ((listB1 instanceof Collection) && listB1.isEmpty()) {
            strMo128294W2 = m126063d1(strMo128294W2, strE0);
        } else {
            for (Pair pair : listB1) {
                if (!m126061b1((String) pair.m122970e(), (String) pair.m122971f())) {
                    break;
                }
            }
            strMo128294W2 = m126063d1(strMo128294W2, strE0);
        }
        String strM126063d1 = m126063d1(strMo128294W, strE0);
        return Intrinsics.m123810e(strM126063d1, strMo128294W2) ? strM126063d1 : renderer.mo128291T(strM126063d1, strMo128294W2, TypeUtilsKt.m129941n(this));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    @NotNull
    /* renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public RawTypeImpl mo126120T0(boolean z14) {
        return new RawTypeImpl(m129505U0().mo126120T0(z14), m129506V0().mo126120T0(z14));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    @NotNull
    /* renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public FlexibleType mo129399W0(@NotNull KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        KotlinType kotlinTypeMo129471a = kotlinTypeRefiner.mo129471a(m129505U0());
        Intrinsics.m123813h(kotlinTypeMo129471a, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        KotlinType kotlinTypeMo129471a2 = kotlinTypeRefiner.mo129471a(m129506V0());
        Intrinsics.m123813h(kotlinTypeMo129471a2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new RawTypeImpl((SimpleType) kotlinTypeMo129471a, (SimpleType) kotlinTypeMo129471a2, true);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    @NotNull
    /* renamed from: e1, reason: merged with bridge method [inline-methods] */
    public RawTypeImpl mo126067S0(@NotNull TypeAttributes newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return new RawTypeImpl(m129505U0().mo126067S0(newAttributes), m129506V0().mo126067S0(newAttributes));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.reflect.jvm.internal.impl.types.FlexibleType, kotlin.reflect.jvm.internal.impl.types.KotlinType
    @NotNull
    /* renamed from: s */
    public MemberScope mo126073s() {
        ClassifierDescriptor classifierDescriptorMo124677c = mo128792M0().mo124677c();
        TypeParameterUpperBoundEraser typeParameterUpperBoundEraser = null;
        Object[] objArr = 0;
        ClassDescriptor classDescriptor = classifierDescriptorMo124677c instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo124677c : null;
        if (classDescriptor != null) {
            MemberScope memberScopeMo124826y0 = classDescriptor.mo124826y0(new RawSubstitution(typeParameterUpperBoundEraser, 1, objArr == true ? 1 : 0));
            Intrinsics.checkNotNullExpressionValue(memberScopeMo124826y0, "getMemberScope(...)");
            return memberScopeMo124826y0;
        }
        throw new IllegalStateException(("Incorrect classifier: " + mo128792M0().mo124677c()).toString());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RawTypeImpl(@NotNull SimpleType lowerBound, @NotNull SimpleType upperBound) {
        this(lowerBound, upperBound, false);
        Intrinsics.checkNotNullParameter(lowerBound, "lowerBound");
        Intrinsics.checkNotNullParameter(upperBound, "upperBound");
    }
}
