package rw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pw3.AbstractC61516e;
import pw3.InterfaceC61517f;

/* compiled from: Primitives.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u00122\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0096\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u000bH\u0016¢\u0006\u0004\b!\u0010\"R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b$\u0010\u001cR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0014\u0010*\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\"¨\u0006+"}, m122960d2 = {"Lrw3/o2;", "Lpw3/f;", "", "serialName", "Lpw3/e;", "kind", "<init>", "(Ljava/lang/String;Lpw3/e;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/Void;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, PhoneLaunchActivity.TAG, "(I)Ljava/lang/String;", "name", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)I", "", "j", "(I)Z", "d", "(I)Lpw3/f;", "", "", "g", "(I)Ljava/util/List;", "toString", "()Ljava/lang/String;", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Ljava/lang/String;", "i", "b", "Lpw3/e;", "k", "()Lpw3/e;", "e", "elementsCount", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rw3.o2, reason: from toString */
/* loaded from: classes11.dex */
public final class PrimitiveDescriptor implements InterfaceC61517f {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String serialName;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC61516e kind;

    public PrimitiveDescriptor(@NotNull String serialName, @NotNull AbstractC61516e kind) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(kind, "kind");
        this.serialName = serialName;
        this.kind = kind;
    }

    /* renamed from: a */
    private final Void m207800a() {
        throw new IllegalStateException("Primitive descriptor does not have elements");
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
        m207800a();
        throw new KotlinNothingValueException();
    }

    @Override // pw3.InterfaceC61517f
    @NotNull
    /* renamed from: d */
    public InterfaceC61517f mo192109d(int index) {
        m207800a();
        throw new KotlinNothingValueException();
    }

    @Override // pw3.InterfaceC61517f
    /* renamed from: e */
    public int getElementsCount() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrimitiveDescriptor)) {
            return false;
        }
        PrimitiveDescriptor primitiveDescriptor = (PrimitiveDescriptor) other;
        return Intrinsics.m123810e(getSerialName(), primitiveDescriptor.getSerialName()) && Intrinsics.m123810e(mo192113h(), primitiveDescriptor.mo192113h());
    }

    @Override // pw3.InterfaceC61517f
    @NotNull
    /* renamed from: f */
    public String mo192111f(int index) {
        m207800a();
        throw new KotlinNothingValueException();
    }

    @Override // pw3.InterfaceC61517f
    @NotNull
    /* renamed from: g */
    public List<Annotation> mo192112g(int index) {
        m207800a();
        throw new KotlinNothingValueException();
    }

    @Override // pw3.InterfaceC61517f
    @NotNull
    public List<Annotation> getAnnotations() {
        return InterfaceC61517f.a.m192116a(this);
    }

    public int hashCode() {
        return getSerialName().hashCode() + (mo192113h().hashCode() * 31);
    }

    @Override // pw3.InterfaceC61517f
    @NotNull
    /* renamed from: i, reason: from getter */
    public String getSerialName() {
        return this.serialName;
    }

    @Override // pw3.InterfaceC61517f
    public boolean isInline() {
        return InterfaceC61517f.a.m192117b(this);
    }

    @Override // pw3.InterfaceC61517f
    /* renamed from: j */
    public boolean mo192115j(int index) {
        m207800a();
        throw new KotlinNothingValueException();
    }

    @Override // pw3.InterfaceC61517f
    @NotNull
    /* renamed from: k, reason: from getter and merged with bridge method [inline-methods] */
    public AbstractC61516e mo192113h() {
        return this.kind;
    }

    @NotNull
    public String toString() {
        return "PrimitiveDescriptor(" + getSerialName() + ')';
    }
}
