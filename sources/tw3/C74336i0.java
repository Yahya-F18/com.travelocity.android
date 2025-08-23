package tw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.lang.annotation.Annotation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nw3.C56352m;
import nw3.InterfaceC56356q;
import org.jetbrains.annotations.NotNull;
import pw3.AbstractC61515d;
import pw3.AbstractC61516e;
import pw3.AbstractC61524m;
import pw3.InterfaceC61517f;
import rw3.C66300x0;
import sw3.AbstractC70099b;
import sw3.EnumC70097a;
import sw3.InterfaceC70107f;

/* compiled from: Polymorphic.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a/\u0010\u0006\u001a\u00020\u00052\n\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u00002\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\u000f\u001a\u00020\u0003*\u00020\f2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lnw3/q;", "serializer", "actualSerializer", "", "classDiscriminator", "", "d", "(Lnw3/q;Lnw3/q;Ljava/lang/String;)V", "Lpw3/m;", "kind", "b", "(Lpw3/m;)V", "Lpw3/f;", "Lsw3/b;", TypeaheadConstants.RESPONSE_FORMAT, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lpw3/f;Lsw3/b;)Ljava/lang/String;", "kotlinx-serialization-json"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tw3.i0 */
/* loaded from: classes11.dex */
public final class C74336i0 {

    /* compiled from: Polymorphic.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 176)
    /* renamed from: tw3.i0$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f300316a;

        static {
            int[] iArr = new int[EnumC70097a.values().length];
            try {
                iArr[EnumC70097a.f280659d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC70097a.f280661f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC70097a.f280660e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f300316a = iArr;
        }
    }

    /* renamed from: b */
    public static final void m234231b(@NotNull AbstractC61524m kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        if (kind instanceof AbstractC61524m.b) {
            throw new IllegalStateException("Enums cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        }
        if (kind instanceof AbstractC61516e) {
            throw new IllegalStateException("Primitives cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        }
        if (kind instanceof AbstractC61515d) {
            throw new IllegalStateException("Actual serializer for polymorphic cannot be polymorphic itself");
        }
    }

    @NotNull
    /* renamed from: c */
    public static final String m234232c(@NotNull InterfaceC61517f interfaceC61517f, @NotNull AbstractC70099b json) {
        Intrinsics.checkNotNullParameter(interfaceC61517f, "<this>");
        Intrinsics.checkNotNullParameter(json, "json");
        for (Annotation annotation : interfaceC61517f.getAnnotations()) {
            if (annotation instanceof InterfaceC70107f) {
                return ((InterfaceC70107f) annotation).discriminator();
            }
        }
        return json.getConfiguration().getClassDiscriminator();
    }

    /* renamed from: d */
    public static final void m234233d(InterfaceC56356q<?> interfaceC56356q, InterfaceC56356q<?> interfaceC56356q2, String str) {
        if ((interfaceC56356q instanceof C56352m) && C66300x0.m207886a(interfaceC56356q2.getDescriptor()).contains(str)) {
            String serialName = ((C56352m) interfaceC56356q).getDescriptor().getSerialName();
            throw new IllegalStateException(("Sealed class '" + interfaceC56356q2.getDescriptor().getSerialName() + "' cannot be serialized as base class '" + serialName + "' because it has property name that conflicts with JSON class discriminator '" + str + "'. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism").toString());
        }
    }
}
