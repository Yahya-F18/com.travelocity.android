package sw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.serialization.json.internal.JsonDecodingException;
import org.jetbrains.annotations.NotNull;
import ow3.C58471a;
import pw3.InterfaceC61517f;
import rw3.C66284t0;
import tw3.C74346n0;
import tw3.C74352q0;

/* compiled from: JsonElement.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\n\u001a\u0017\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\t\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\u000e\u001a\u00020\r*\u00020\u000b2\u0006\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\"\u001a\u0010\u0014\u001a\u00020\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0015\u0010\u0017\u001a\u00020\u0002*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016\"\u0015\u0010\u001b\u001a\u00020\u0018*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a\"\u0015\u0010\u001f\u001a\u00020\u001c*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e\"\u0015\u0010#\u001a\u00020 *\u00020\u00028F¢\u0006\u0006\u001a\u0004\b!\u0010\"\"\u0015\u0010'\u001a\u00020$*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b%\u0010&\"\u0015\u0010+\u001a\u00020(*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b)\u0010*\"\u0017\u0010.\u001a\u0004\u0018\u00010\u0000*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b,\u0010-\"\u0017\u00101\u001a\u0004\u0018\u00010\b*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00062"}, m122960d2 = {"", "value", "Lsw3/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Boolean;)Lsw3/g0;", "", "b", "(Ljava/lang/Number;)Lsw3/g0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)Lsw3/g0;", "Lsw3/i;", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "d", "(Lsw3/i;Ljava/lang/String;)Ljava/lang/Void;", "Lpw3/f;", "Lpw3/f;", "l", "()Lpw3/f;", "jsonUnquotedLiteralDescriptor", "k", "(Lsw3/i;)Lsw3/g0;", "jsonPrimitive", "Lsw3/d0;", "j", "(Lsw3/i;)Lsw3/d0;", "jsonObject", "", "i", "(Lsw3/g0;)I", "int", "", "m", "(Lsw3/g0;)J", "long", "", "g", "(Lsw3/g0;)D", "double", "", "h", "(Lsw3/g0;)F", "float", "e", "(Lsw3/g0;)Ljava/lang/Boolean;", "booleanOrNull", PhoneLaunchActivity.TAG, "(Lsw3/g0;)Ljava/lang/String;", "contentOrNull", "kotlinx-serialization-json"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sw3.k */
/* loaded from: classes11.dex */
public final class C70116k {

    /* renamed from: a */
    @NotNull
    public static final InterfaceC61517f f280719a = C66284t0.m207859a("kotlinx.serialization.json.JsonUnquotedLiteral", C58471a.m182785I(StringCompanionObject.f160334a));

    @NotNull
    /* renamed from: a */
    public static final AbstractC70110g0 m218797a(Boolean bool) {
        return bool == null ? C70098a0.INSTANCE : new C70128w(bool, false, null, 4, null);
    }

    @NotNull
    /* renamed from: b */
    public static final AbstractC70110g0 m218798b(Number number) {
        return number == null ? C70098a0.INSTANCE : new C70128w(number, false, null, 4, null);
    }

    @NotNull
    /* renamed from: c */
    public static final AbstractC70110g0 m218799c(String str) {
        return str == null ? C70098a0.INSTANCE : new C70128w(str, true, null, 4, null);
    }

    /* renamed from: d */
    public static final Void m218800d(AbstractC70113i abstractC70113i, String str) {
        throw new IllegalArgumentException("Element " + Reflection.m123839c(abstractC70113i.getClass()) + " is not a " + str);
    }

    /* renamed from: e */
    public static final Boolean m218801e(@NotNull AbstractC70110g0 abstractC70110g0) {
        Intrinsics.checkNotNullParameter(abstractC70110g0, "<this>");
        return C74352q0.m234280d(abstractC70110g0.getContent());
    }

    /* renamed from: f */
    public static final String m218802f(@NotNull AbstractC70110g0 abstractC70110g0) {
        Intrinsics.checkNotNullParameter(abstractC70110g0, "<this>");
        if (abstractC70110g0 instanceof C70098a0) {
            return null;
        }
        return abstractC70110g0.getContent();
    }

    /* renamed from: g */
    public static final double m218803g(@NotNull AbstractC70110g0 abstractC70110g0) {
        Intrinsics.checkNotNullParameter(abstractC70110g0, "<this>");
        return Double.parseDouble(abstractC70110g0.getContent());
    }

    /* renamed from: h */
    public static final float m218804h(@NotNull AbstractC70110g0 abstractC70110g0) {
        Intrinsics.checkNotNullParameter(abstractC70110g0, "<this>");
        return Float.parseFloat(abstractC70110g0.getContent());
    }

    /* renamed from: i */
    public static final int m218805i(@NotNull AbstractC70110g0 abstractC70110g0) {
        Intrinsics.checkNotNullParameter(abstractC70110g0, "<this>");
        try {
            long jM234143m = new C74346n0(abstractC70110g0.getContent()).m234143m();
            if (-2147483648L <= jM234143m && jM234143m <= 2147483647L) {
                return (int) jM234143m;
            }
            throw new NumberFormatException(abstractC70110g0.getContent() + " is not an Int");
        } catch (JsonDecodingException e14) {
            throw new NumberFormatException(e14.getMessage());
        }
    }

    @NotNull
    /* renamed from: j */
    public static final C70104d0 m218806j(@NotNull AbstractC70113i abstractC70113i) {
        Intrinsics.checkNotNullParameter(abstractC70113i, "<this>");
        C70104d0 c70104d0 = abstractC70113i instanceof C70104d0 ? (C70104d0) abstractC70113i : null;
        if (c70104d0 != null) {
            return c70104d0;
        }
        m218800d(abstractC70113i, "JsonObject");
        throw new KotlinNothingValueException();
    }

    @NotNull
    /* renamed from: k */
    public static final AbstractC70110g0 m218807k(@NotNull AbstractC70113i abstractC70113i) {
        Intrinsics.checkNotNullParameter(abstractC70113i, "<this>");
        AbstractC70110g0 abstractC70110g0 = abstractC70113i instanceof AbstractC70110g0 ? (AbstractC70110g0) abstractC70113i : null;
        if (abstractC70110g0 != null) {
            return abstractC70110g0;
        }
        m218800d(abstractC70113i, "JsonPrimitive");
        throw new KotlinNothingValueException();
    }

    @NotNull
    /* renamed from: l */
    public static final InterfaceC61517f m218808l() {
        return f280719a;
    }

    /* renamed from: m */
    public static final long m218809m(@NotNull AbstractC70110g0 abstractC70110g0) {
        Intrinsics.checkNotNullParameter(abstractC70110g0, "<this>");
        try {
            return new C74346n0(abstractC70110g0.getContent()).m234143m();
        } catch (JsonDecodingException e14) {
            throw new NumberFormatException(e14.getMessage());
        }
    }
}
