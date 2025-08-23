package rw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import io.ably.lib.transport.Defaults;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import nw3.InterfaceC56343d;
import org.jetbrains.annotations.NotNull;
import pw3.AbstractC61524m;
import pw3.AbstractC61525n;
import pw3.InterfaceC61517f;

/* compiled from: PluginGeneratedSerialDescriptor.kt */
@Metadata(m122959d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u001b\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\u0018\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0003\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00110\u001c2\u0006\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\f2\b\u0010$\u001a\u0004\u0018\u00010#H\u0096\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0007H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0003H\u0016¢\u0006\u0004\b)\u0010*J\u001b\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070+H\u0002¢\u0006\u0004\b,\u0010-R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010.\u001a\u0004\b/\u0010*R\u001a\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b!\u00102\u001a\u0004\b3\u0010(R\u0016\u00104\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u00102R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020\u0003058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00106R\"\u0010:\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u000108058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u00109R\u001e\u0010<\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010;R\u0014\u0010@\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\"\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010AR%\u0010G\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030C058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010D\u001a\u0004\bE\u0010FR!\u0010K\u001a\b\u0012\u0004\u0012\u00020\u0001058@X\u0080\u0084\u0002¢\u0006\f\n\u0004\bH\u0010D\u001a\u0004\bI\u0010JR\u001b\u0010N\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010D\u001a\u0004\bM\u0010(R\u0014\u0010Q\u001a\u00020O8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010PR\u001a\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00110\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bR\u0010SR\u001a\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00030U8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010V¨\u0006X"}, m122960d2 = {"Lrw3/i2;", "Lpw3/f;", "Lrw3/n;", "", "serialName", "Lrw3/n0;", "generatedSerializer", "", "elementsCount", "<init>", "(Ljava/lang/String;Lrw3/n0;I)V", "name", "", "isOptional", "", "p", "(Ljava/lang/String;Z)V", "", "annotation", "w", "(Ljava/lang/annotation/Annotation;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "x", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "d", "(I)Lpw3/f;", "j", "(I)Z", "", "g", "(I)Ljava/util/List;", PhoneLaunchActivity.TAG, "(I)Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)I", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "", "r", "()Ljava/util/Map;", "Ljava/lang/String;", "i", "b", "Lrw3/n0;", "I", "e", "added", "", "[Ljava/lang/String;", "names", "", "[Ljava/util/List;", "propertiesAnnotations", "Ljava/util/List;", "classAnnotations", "", "h", "[Z", "elementsOptionality", "Ljava/util/Map;", "indices", "Lnw3/d;", "Lkotlin/Lazy;", "t", "()[Lnw3/d;", "childSerializers", "k", "u", "()[Lpw3/f;", "typeParameterDescriptors", "l", Defaults.ABLY_VERSION_PARAM, "_hashCode", "Lpw3/m;", "()Lpw3/m;", "kind", "getAnnotations", "()Ljava/util/List;", "annotations", "", "()Ljava/util/Set;", "serialNames", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@PublishedApi
@SourceDebugExtension
/* renamed from: rw3.i2 */
/* loaded from: classes11.dex */
public class C66231i2 implements InterfaceC61517f, InterfaceC66253n {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String serialName;

    /* renamed from: b, reason: from kotlin metadata */
    public final InterfaceC66254n0<?> generatedSerializer;

    /* renamed from: c, reason: from kotlin metadata */
    public final int elementsCount;

    /* renamed from: d, reason: from kotlin metadata */
    public int added;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String[] names;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final List<Annotation>[] propertiesAnnotations;

    /* renamed from: g, reason: from kotlin metadata */
    public List<Annotation> classAnnotations;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final boolean[] elementsOptionality;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public Map<String, Integer> indices;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy childSerializers;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy typeParameterDescriptors;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy _hashCode;

    public C66231i2(@NotNull String serialName, InterfaceC66254n0<?> interfaceC66254n0, int i14) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        this.serialName = serialName;
        this.generatedSerializer = interfaceC66254n0;
        this.elementsCount = i14;
        this.added = -1;
        String[] strArr = new String[i14];
        for (int i15 = 0; i15 < i14; i15++) {
            strArr[i15] = "[UNINITIALIZED]";
        }
        this.names = strArr;
        int i16 = this.elementsCount;
        this.propertiesAnnotations = new List[i16];
        this.elementsOptionality = new boolean[i16];
        this.indices = C41077t.m123590j();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.f159890e;
        this.childSerializers = LazyKt__LazyJVMKt.m122955a(lazyThreadSafetyMode, new Function0() { // from class: rw3.f2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C66231i2.m207724s(this.f265725d);
            }
        });
        this.typeParameterDescriptors = LazyKt__LazyJVMKt.m122955a(lazyThreadSafetyMode, new Function0() { // from class: rw3.g2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C66231i2.m207727z(this.f265733d);
            }
        });
        this._hashCode = LazyKt__LazyJVMKt.m122955a(lazyThreadSafetyMode, new Function0() { // from class: rw3.h2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(C66231i2.m207722o(this.f265740d));
            }
        });
    }

    /* renamed from: o */
    public static final int m207722o(C66231i2 c66231i2) {
        return C66236j2.m207748a(c66231i2, c66231i2.m207731u());
    }

    /* renamed from: q */
    public static /* synthetic */ void m207723q(C66231i2 c66231i2, String str, boolean z14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addElement");
        }
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        c66231i2.m207728p(str, z14);
    }

    /* renamed from: s */
    public static final InterfaceC56343d[] m207724s(C66231i2 c66231i2) {
        InterfaceC56343d<?>[] interfaceC56343dArrChildSerializers;
        InterfaceC66254n0<?> interfaceC66254n0 = c66231i2.generatedSerializer;
        return (interfaceC66254n0 == null || (interfaceC56343dArrChildSerializers = interfaceC66254n0.childSerializers()) == null) ? C66241k2.f265777a : interfaceC56343dArrChildSerializers;
    }

    /* renamed from: v */
    private final int m207725v() {
        return ((Number) this._hashCode.getValue()).intValue();
    }

    /* renamed from: y */
    public static final CharSequence m207726y(C66231i2 c66231i2, int i14) {
        return c66231i2.mo192111f(i14) + ": " + c66231i2.mo192109d(i14).getSerialName();
    }

    /* renamed from: z */
    public static final InterfaceC61517f[] m207727z(C66231i2 c66231i2) {
        ArrayList arrayList;
        InterfaceC56343d<?>[] interfaceC56343dArrTypeParametersSerializers;
        InterfaceC66254n0<?> interfaceC66254n0 = c66231i2.generatedSerializer;
        if (interfaceC66254n0 == null || (interfaceC56343dArrTypeParametersSerializers = interfaceC66254n0.typeParametersSerializers()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(interfaceC56343dArrTypeParametersSerializers.length);
            for (InterfaceC56343d<?> interfaceC56343d : interfaceC56343dArrTypeParametersSerializers) {
                arrayList.add(interfaceC56343d.getDescriptor());
            }
        }
        return C66201c2.m207649b(arrayList);
    }

    @Override // rw3.InterfaceC66253n
    @NotNull
    /* renamed from: a */
    public Set<String> mo192123a() {
        return this.indices.keySet();
    }

    @Override // pw3.InterfaceC61517f
    /* renamed from: b */
    public boolean mo192107b() {
        return InterfaceC61517f.a.m192118c(this);
    }

    @Override // pw3.InterfaceC61517f
    /* renamed from: c */
    public int mo192108c(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Integer num = this.indices.get(name);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // pw3.InterfaceC61517f
    @NotNull
    /* renamed from: d */
    public InterfaceC61517f mo192109d(int index) {
        return m207730t()[index].getDescriptor();
    }

    @Override // pw3.InterfaceC61517f
    /* renamed from: e, reason: from getter */
    public final int getElementsCount() {
        return this.elementsCount;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C66231i2)) {
            return false;
        }
        InterfaceC61517f interfaceC61517f = (InterfaceC61517f) other;
        if (!Intrinsics.m123810e(getSerialName(), interfaceC61517f.getSerialName()) || !Arrays.equals(m207731u(), ((C66231i2) other).m207731u()) || getElementsCount() != interfaceC61517f.getElementsCount()) {
            return false;
        }
        int elementsCount = getElementsCount();
        for (int i14 = 0; i14 < elementsCount; i14++) {
            if (!Intrinsics.m123810e(mo192109d(i14).getSerialName(), interfaceC61517f.mo192109d(i14).getSerialName()) || !Intrinsics.m123810e(mo192109d(i14).getKind(), interfaceC61517f.mo192109d(i14).getKind())) {
                return false;
            }
        }
        return true;
    }

    @Override // pw3.InterfaceC61517f
    @NotNull
    /* renamed from: f */
    public String mo192111f(int index) {
        return this.names[index];
    }

    @Override // pw3.InterfaceC61517f
    @NotNull
    /* renamed from: g */
    public List<Annotation> mo192112g(int index) {
        List<Annotation> list = this.propertiesAnnotations[index];
        return list == null ? C41063f.m123527n() : list;
    }

    @Override // pw3.InterfaceC61517f
    @NotNull
    public List<Annotation> getAnnotations() {
        List<Annotation> list = this.classAnnotations;
        return list == null ? C41063f.m123527n() : list;
    }

    @Override // pw3.InterfaceC61517f
    @NotNull
    /* renamed from: h */
    public AbstractC61524m getKind() {
        return AbstractC61525n.a.f244615a;
    }

    public int hashCode() {
        return m207725v();
    }

    @Override // pw3.InterfaceC61517f
    @NotNull
    /* renamed from: i, reason: from getter */
    public String getSerialName() {
        return this.serialName;
    }

    @Override // pw3.InterfaceC61517f
    /* renamed from: isInline */
    public boolean getIsInline() {
        return InterfaceC61517f.a.m192117b(this);
    }

    @Override // pw3.InterfaceC61517f
    /* renamed from: j */
    public boolean mo192115j(int index) {
        return this.elementsOptionality[index];
    }

    /* renamed from: p */
    public final void m207728p(@NotNull String name, boolean isOptional) {
        Intrinsics.checkNotNullParameter(name, "name");
        String[] strArr = this.names;
        int i14 = this.added + 1;
        this.added = i14;
        strArr[i14] = name;
        this.elementsOptionality[i14] = isOptional;
        this.propertiesAnnotations[i14] = null;
        if (i14 == this.elementsCount - 1) {
            this.indices = m207729r();
        }
    }

    /* renamed from: r */
    public final Map<String, Integer> m207729r() {
        HashMap map = new HashMap();
        int length = this.names.length;
        for (int i14 = 0; i14 < length; i14++) {
            map.put(this.names[i14], Integer.valueOf(i14));
        }
        return map;
    }

    /* renamed from: t */
    public final InterfaceC56343d<?>[] m207730t() {
        return (InterfaceC56343d[]) this.childSerializers.getValue();
    }

    @NotNull
    public String toString() {
        return CollectionsKt.m123302E0(C41123b.m123966D(0, this.elementsCount), ", ", getSerialName() + '(', ")", 0, null, new Function1() { // from class: rw3.e2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C66231i2.m207726y(this.f265717d, ((Integer) obj).intValue());
            }
        }, 24, null);
    }

    @NotNull
    /* renamed from: u */
    public final InterfaceC61517f[] m207731u() {
        return (InterfaceC61517f[]) this.typeParameterDescriptors.getValue();
    }

    /* renamed from: w */
    public final void m207732w(@NotNull Annotation annotation) {
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        List<Annotation> arrayList = this.propertiesAnnotations[this.added];
        if (arrayList == null) {
            arrayList = new ArrayList<>(1);
            this.propertiesAnnotations[this.added] = arrayList;
        }
        arrayList.add(annotation);
    }

    /* renamed from: x */
    public final void m207733x(@NotNull Annotation a14) {
        Intrinsics.checkNotNullParameter(a14, "a");
        if (this.classAnnotations == null) {
            this.classAnnotations = new ArrayList(1);
        }
        List<Annotation> list = this.classAnnotations;
        Intrinsics.m123812g(list);
        list.add(a14);
    }

    public /* synthetic */ C66231i2(String str, InterfaceC66254n0 interfaceC66254n0, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i15 & 2) != 0 ? null : interfaceC66254n0, i14);
    }
}
