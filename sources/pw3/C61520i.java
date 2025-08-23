package pw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import rw3.C66201c2;
import rw3.C66236j2;
import rw3.InterfaceC66253n;

/* compiled from: SerialDescriptors.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0014\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0010\u0018\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\t2\u0006\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0096\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0007H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0003H\u0016¢\u0006\u0004\b#\u0010$R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010$R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010,\u001a\u0004\b-\u0010\"R \u00101\u001a\b\u0012\u0004\u0012\u00020\u00150\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010.\u001a\u0004\b/\u00100R \u00105\u001a\b\u0012\u0004\u0012\u00020\u0003028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u00103\u001a\u0004\b%\u00104R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u0003068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u00107R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u0001068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u00109R \u0010<\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\t068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010;R\u0014\u0010?\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010>R \u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010AR\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u0001068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u00109R\u001b\u0010H\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010\"¨\u0006I"}, m122960d2 = {"Lpw3/i;", "Lpw3/f;", "Lrw3/n;", "", "serialName", "Lpw3/m;", "kind", "", "elementsCount", "", "typeParameters", "Lpw3/a;", "builder", "<init>", "(Ljava/lang/String;Lpw3/m;ILjava/util/List;Lpw3/a;)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, PhoneLaunchActivity.TAG, "(I)Ljava/lang/String;", "name", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)I", "", "g", "(I)Ljava/util/List;", "d", "(I)Lpw3/f;", "", "j", "(I)Z", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "i", "b", "Lpw3/m;", "h", "()Lpw3/m;", "I", "e", "Ljava/util/List;", "getAnnotations", "()Ljava/util/List;", "annotations", "", "Ljava/util/Set;", "()Ljava/util/Set;", "serialNames", "", "[Ljava/lang/String;", "elementNames", "[Lpw3/f;", "elementDescriptors", "[Ljava/util/List;", "elementAnnotations", "", "[Z", "elementOptionality", "", "Ljava/util/Map;", "name2Index", "k", "typeParametersDescriptors", "l", "Lkotlin/Lazy;", "n", "_hashCode", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pw3.i */
/* loaded from: classes11.dex */
public final class C61520i implements InterfaceC61517f, InterfaceC66253n {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String serialName;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC61524m kind;

    /* renamed from: c, reason: from kotlin metadata */
    public final int elementsCount;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<Annotation> annotations;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Set<String> serialNames;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final String[] elementNames;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC61517f[] elementDescriptors;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final List<Annotation>[] elementAnnotations;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final boolean[] elementOptionality;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Integer> name2Index;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC61517f[] typeParametersDescriptors;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy _hashCode;

    public C61520i(@NotNull String serialName, @NotNull AbstractC61524m kind, int i14, @NotNull List<? extends InterfaceC61517f> typeParameters, @NotNull C61512a builder) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(typeParameters, "typeParameters");
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.serialName = serialName;
        this.kind = kind;
        this.elementsCount = i14;
        this.annotations = builder.m192098c();
        this.serialNames = CollectionsKt.m123348o1(builder.m192101f());
        String[] strArr = (String[]) builder.m192101f().toArray(new String[0]);
        this.elementNames = strArr;
        this.elementDescriptors = C66201c2.m207649b(builder.m192100e());
        this.elementAnnotations = (List[]) builder.m192099d().toArray(new List[0]);
        this.elementOptionality = CollectionsKt.m123340k1(builder.m192102g());
        Iterable<IndexedValue> iterableM123276p1 = ArraysKt___ArraysKt.m123276p1(strArr);
        ArrayList arrayList = new ArrayList(C41064g.m123540y(iterableM123276p1, 10));
        for (IndexedValue indexedValue : iterableM123276p1) {
            arrayList.add(TuplesKt.m122991a(indexedValue.m123385d(), Integer.valueOf(indexedValue.m123384c())));
        }
        this.name2Index = C41077t.m123602v(arrayList);
        this.typeParametersDescriptors = C66201c2.m207649b(typeParameters);
        this._hashCode = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: pw3.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(C61520i.m192121m(this.f244593d));
            }
        });
    }

    /* renamed from: m */
    public static final int m192121m(C61520i c61520i) {
        return C66236j2.m207748a(c61520i, c61520i.typeParametersDescriptors);
    }

    /* renamed from: o */
    public static final CharSequence m192122o(C61520i c61520i, int i14) {
        return c61520i.mo192111f(i14) + ": " + c61520i.mo192109d(i14).getSerialName();
    }

    @Override // rw3.InterfaceC66253n
    @NotNull
    /* renamed from: a */
    public Set<String> mo192123a() {
        return this.serialNames;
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
        Integer num = this.name2Index.get(name);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // pw3.InterfaceC61517f
    @NotNull
    /* renamed from: d */
    public InterfaceC61517f mo192109d(int index) {
        return this.elementDescriptors[index];
    }

    @Override // pw3.InterfaceC61517f
    /* renamed from: e, reason: from getter */
    public int getElementsCount() {
        return this.elementsCount;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C61520i)) {
            return false;
        }
        InterfaceC61517f interfaceC61517f = (InterfaceC61517f) other;
        if (!Intrinsics.m123810e(getSerialName(), interfaceC61517f.getSerialName()) || !Arrays.equals(this.typeParametersDescriptors, ((C61520i) other).typeParametersDescriptors) || getElementsCount() != interfaceC61517f.getElementsCount()) {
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
        return this.elementNames[index];
    }

    @Override // pw3.InterfaceC61517f
    @NotNull
    /* renamed from: g */
    public List<Annotation> mo192112g(int index) {
        return this.elementAnnotations[index];
    }

    @Override // pw3.InterfaceC61517f
    @NotNull
    public List<Annotation> getAnnotations() {
        return this.annotations;
    }

    @Override // pw3.InterfaceC61517f
    @NotNull
    /* renamed from: h, reason: from getter */
    public AbstractC61524m getKind() {
        return this.kind;
    }

    public int hashCode() {
        return m192124n();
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
        return this.elementOptionality[index];
    }

    /* renamed from: n */
    public final int m192124n() {
        return ((Number) this._hashCode.getValue()).intValue();
    }

    @NotNull
    public String toString() {
        return CollectionsKt.m123302E0(C41123b.m123966D(0, getElementsCount()), ", ", getSerialName() + '(', ")", 0, null, new Function1() { // from class: pw3.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C61520i.m192122o(this.f244594d, ((Integer) obj).intValue());
            }
        }, 24, null);
    }
}
