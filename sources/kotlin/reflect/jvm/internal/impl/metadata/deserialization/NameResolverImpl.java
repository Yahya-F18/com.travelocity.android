package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.LinkedList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import org.jetbrains.annotations.NotNull;

/* compiled from: NameResolverImpl.kt */
/* loaded from: classes11.dex */
public final class NameResolverImpl implements NameResolver {

    /* renamed from: a */
    @NotNull
    public final ProtoBuf.StringTable f162718a;

    /* renamed from: b */
    @NotNull
    public final ProtoBuf.QualifiedNameTable f162719b;

    /* compiled from: NameResolverImpl.kt */
    public /* synthetic */ class WhenMappings {

        /* renamed from: a */
        public static final /* synthetic */ int[] f162720a;

        static {
            int[] iArr = new int[ProtoBuf.QualifiedNameTable.QualifiedName.Kind.values().length];
            try {
                iArr[ProtoBuf.QualifiedNameTable.QualifiedName.Kind.CLASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProtoBuf.QualifiedNameTable.QualifiedName.Kind.PACKAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProtoBuf.QualifiedNameTable.QualifiedName.Kind.LOCAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f162720a = iArr;
        }
    }

    public NameResolverImpl(@NotNull ProtoBuf.StringTable strings, @NotNull ProtoBuf.QualifiedNameTable qualifiedNames) {
        Intrinsics.checkNotNullParameter(strings, "strings");
        Intrinsics.checkNotNullParameter(qualifiedNames, "qualifiedNames");
        this.f162718a = strings;
        this.f162719b = qualifiedNames;
    }

    @Override // kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver
    @NotNull
    /* renamed from: a */
    public String mo127608a(int i14) {
        Triple<List<String>, List<String>, Boolean> tripleM127610c = m127610c(i14);
        List<String> listM122985a = tripleM127610c.m122985a();
        String strE0 = CollectionsKt.m123302E0(tripleM127610c.m122986b(), TypeaheadConstants.DOT_VALUE, null, null, 0, null, null, 62, null);
        if (listM122985a.isEmpty()) {
            return strE0;
        }
        return CollectionsKt.m123302E0(listM122985a, AgentHeaderCreator.AGENT_DIVIDER, null, null, 0, null, null, 62, null) + '/' + strE0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver
    /* renamed from: b */
    public boolean mo127609b(int i14) {
        return m127610c(i14).m122990f().booleanValue();
    }

    /* renamed from: c */
    public final Triple<List<String>, List<String>, Boolean> m127610c(int i14) {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        boolean z14 = false;
        while (i14 != -1) {
            ProtoBuf.QualifiedNameTable.QualifiedName qualifiedNameM127169q = this.f162719b.m127169q(i14);
            String strM127221q = this.f162718a.m127221q(qualifiedNameM127169q.m127195v());
            ProtoBuf.QualifiedNameTable.QualifiedName.Kind kindM127193t = qualifiedNameM127169q.m127193t();
            Intrinsics.m123812g(kindM127193t);
            int i15 = WhenMappings.f162720a[kindM127193t.ordinal()];
            if (i15 == 1) {
                linkedList2.addFirst(strM127221q);
            } else if (i15 == 2) {
                linkedList.addFirst(strM127221q);
            } else {
                if (i15 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                linkedList2.addFirst(strM127221q);
                z14 = true;
            }
            i14 = qualifiedNameM127169q.m127194u();
        }
        return new Triple<>(linkedList, linkedList2, Boolean.valueOf(z14));
    }

    @Override // kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver
    @NotNull
    public String getString(int i14) {
        String strM127221q = this.f162718a.m127221q(i14);
        Intrinsics.checkNotNullExpressionValue(strM127221q, "getString(...)");
        return strM127221q;
    }
}
