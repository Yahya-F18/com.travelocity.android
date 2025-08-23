package tw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kotlin.text.C41407m;
import kotlinx.serialization.SerializationException;
import nw3.C56348i;
import nw3.InterfaceC56341c;
import org.jetbrains.annotations.NotNull;
import pw3.AbstractC61515d;
import pw3.AbstractC61516e;
import pw3.AbstractC61524m;
import pw3.AbstractC61525n;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63333c;
import qw3.InterfaceC63335e;
import rw3.AbstractC66193b;
import rw3.AbstractC66260o1;
import sw3.AbstractC70099b;
import sw3.AbstractC70110g0;
import sw3.AbstractC70113i;
import sw3.C70098a0;
import sw3.C70101c;
import sw3.C70104d0;
import sw3.C70116k;
import sw3.C70128w;
import sw3.InterfaceC70111h;
import sw3.JsonConfiguration;
import uw3.AbstractC76757e;

/* compiled from: TreeJsonDecoder.kt */
@Metadata(m122959d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u00012\u00020\u0002B%\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0013J#\u0010\u001b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020&2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0007H$¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020/2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010.\u001a\u00020!H\u0014¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020)2\u0006\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u0002042\u0006\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u0002072\u0006\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020/2\u0006\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u00020<2\u0006\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020?2\u0006\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020B2\u0006\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020E2\u0006\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\bF\u0010GJ\u0017\u0010H\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\bH\u0010\u0016J\u001f\u0010K\u001a\u00020J2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010I\u001a\u00020!H\u0014¢\u0006\u0004\bK\u0010LJ\u0017\u0010M\u001a\u00020J2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\bM\u0010NR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010O\u001a\u0004\bP\u0010QR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\bP\u0010R\u001a\u0004\bS\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0004X\u0084\u0004¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR\u0014\u0010[\u001a\u00020X8\u0004X\u0085\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010_\u001a\u00020\\8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b]\u0010^\u0082\u0001\u0003`ab¨\u0006c"}, m122960d2 = {"Ltw3/c;", "Lrw3/o1;", "Lsw3/h;", "Lsw3/b;", TypeaheadConstants.RESPONSE_FORMAT, "Lsw3/i;", "value", "", "polymorphicDiscriminator", "<init>", "(Lsw3/b;Lsw3/i;Ljava/lang/String;)V", "Lsw3/g0;", "literal", "primitive", "tag", "", "B0", "(Lsw3/g0;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Void;", "m0", "()Lsw3/i;", "currentTag", "A0", "(Ljava/lang/String;)Ljava/lang/String;", "x", "T", "Lnw3/c;", "deserializer", "o", "(Lnw3/c;)Ljava/lang/Object;", "parentName", "childName", "e0", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lpw3/f;", "descriptor", "Lqw3/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lpw3/f;)Lqw3/c;", "", "b", "(Lpw3/f;)V", "", "F", "()Z", "l0", "(Ljava/lang/String;)Lsw3/i;", "enumDescriptor", "", "r0", "(Ljava/lang/String;Lpw3/f;)I", "n0", "(Ljava/lang/String;)Z", "", "o0", "(Ljava/lang/String;)B", "", "w0", "(Ljava/lang/String;)S", "u0", "(Ljava/lang/String;)I", "", "v0", "(Ljava/lang/String;)J", "", "s0", "(Ljava/lang/String;)F", "", "q0", "(Ljava/lang/String;)D", "", "p0", "(Ljava/lang/String;)C", "x0", "inlineDescriptor", "Lqw3/e;", "t0", "(Ljava/lang/String;Lpw3/f;)Lqw3/e;", "D", "(Lpw3/f;)Lqw3/e;", "Lsw3/b;", "d", "()Lsw3/b;", "Lsw3/i;", "z0", "e", "Ljava/lang/String;", "y0", "()Ljava/lang/String;", "Lsw3/g;", PhoneLaunchActivity.TAG, "Lsw3/g;", "configuration", "Luw3/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Luw3/e;", "serializersModule", "Ltw3/x;", "Ltw3/b0;", "Ltw3/d0;", "kotlinx-serialization-json"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tw3.c */
/* loaded from: classes11.dex */
public abstract class AbstractC74323c extends AbstractC66260o1 implements InterfaceC70111h {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final AbstractC70099b json;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AbstractC70113i value;

    /* renamed from: e, reason: from kotlin metadata */
    public final String polymorphicDiscriminator;

    /* renamed from: f, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final JsonConfiguration configuration;

    public /* synthetic */ AbstractC74323c(AbstractC70099b abstractC70099b, AbstractC70113i abstractC70113i, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC70099b, abstractC70113i, str);
    }

    @NotNull
    /* renamed from: A0 */
    public final String m234171A0(@NotNull String currentTag) {
        Intrinsics.checkNotNullParameter(currentTag, "currentTag");
        return m207799i0() + '.' + currentTag;
    }

    /* renamed from: B0 */
    public final Void m234172B0(AbstractC70110g0 literal, String primitive, String tag) {
        StringBuilder sb4;
        String str;
        if (C41405k.m130413P(primitive, "i", false, 2, null)) {
            sb4 = new StringBuilder();
            str = "an ";
        } else {
            sb4 = new StringBuilder();
            str = "a ";
        }
        sb4.append(str);
        sb4.append(primitive);
        throw C74357t.m234294f(-1, "Failed to parse literal '" + literal + "' as " + sb4.toString() + " value at element: " + m234171A0(tag), m234173m0().toString());
    }

    @Override // rw3.AbstractC66192a3, qw3.InterfaceC63335e
    @NotNull
    /* renamed from: D */
    public InterfaceC63335e mo196926D(@NotNull InterfaceC61517f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return m207585Y() != null ? super.mo196926D(descriptor) : new C74364x(getJson(), mo234168z0(), this.polymorphicDiscriminator).mo196926D(descriptor);
    }

    @Override // qw3.InterfaceC63335e
    /* renamed from: F */
    public boolean mo196927F() {
        return !(m234173m0() instanceof C70098a0);
    }

    @Override // qw3.InterfaceC63335e, qw3.InterfaceC63333c
    @NotNull
    /* renamed from: a */
    public AbstractC76757e getSerializersModule() {
        return getJson().getSerializersModule();
    }

    /* renamed from: b */
    public void mo196932b(@NotNull InterfaceC61517f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
    }

    @Override // qw3.InterfaceC63335e
    @NotNull
    /* renamed from: c */
    public InterfaceC63333c mo196933c(@NotNull InterfaceC61517f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        AbstractC70113i abstractC70113iM234173m0 = m234173m0();
        AbstractC61524m kind = descriptor.getKind();
        if (Intrinsics.m123810e(kind, AbstractC61525n.b.f244616a) || (kind instanceof AbstractC61515d)) {
            AbstractC70099b json = getJson();
            String serialName = descriptor.getSerialName();
            if (abstractC70113iM234173m0 instanceof C70101c) {
                return new C74326d0(json, (C70101c) abstractC70113iM234173m0);
            }
            throw C74357t.m234294f(-1, "Expected " + Reflection.m123839c(C70101c.class).mo123794y() + ", but had " + Reflection.m123839c(abstractC70113iM234173m0.getClass()).mo123794y() + " as the serialized body of " + serialName + " at element: " + m207799i0(), abstractC70113iM234173m0.toString());
        }
        if (!Intrinsics.m123810e(kind, AbstractC61525n.c.f244617a)) {
            AbstractC70099b json2 = getJson();
            String serialName2 = descriptor.getSerialName();
            if (abstractC70113iM234173m0 instanceof C70104d0) {
                return new C74322b0(json2, (C70104d0) abstractC70113iM234173m0, this.polymorphicDiscriminator, null, 8, null);
            }
            throw C74357t.m234294f(-1, "Expected " + Reflection.m123839c(C70104d0.class).mo123794y() + ", but had " + Reflection.m123839c(abstractC70113iM234173m0.getClass()).mo123794y() + " as the serialized body of " + serialName2 + " at element: " + m207799i0(), abstractC70113iM234173m0.toString());
        }
        AbstractC70099b json3 = getJson();
        InterfaceC61517f interfaceC61517fM234322a = C74362v0.m234322a(descriptor.mo192109d(0), json3.getSerializersModule());
        AbstractC61524m kind2 = interfaceC61517fM234322a.getKind();
        if ((kind2 instanceof AbstractC61516e) || Intrinsics.m123810e(kind2, AbstractC61524m.b.f244614a)) {
            AbstractC70099b json4 = getJson();
            String serialName3 = descriptor.getSerialName();
            if (abstractC70113iM234173m0 instanceof C70104d0) {
                return new C74330f0(json4, (C70104d0) abstractC70113iM234173m0);
            }
            throw C74357t.m234294f(-1, "Expected " + Reflection.m123839c(C70104d0.class).mo123794y() + ", but had " + Reflection.m123839c(abstractC70113iM234173m0.getClass()).mo123794y() + " as the serialized body of " + serialName3 + " at element: " + m207799i0(), abstractC70113iM234173m0.toString());
        }
        if (!json3.getConfiguration().getAllowStructuredMapKeys()) {
            throw C74357t.m234292d(interfaceC61517fM234322a);
        }
        AbstractC70099b json5 = getJson();
        String serialName4 = descriptor.getSerialName();
        if (abstractC70113iM234173m0 instanceof C70101c) {
            return new C74326d0(json5, (C70101c) abstractC70113iM234173m0);
        }
        throw C74357t.m234294f(-1, "Expected " + Reflection.m123839c(C70101c.class).mo123794y() + ", but had " + Reflection.m123839c(abstractC70113iM234173m0.getClass()).mo123794y() + " as the serialized body of " + serialName4 + " at element: " + m207799i0(), abstractC70113iM234173m0.toString());
    }

    @Override // sw3.InterfaceC70111h
    @NotNull
    /* renamed from: d, reason: from getter */
    public AbstractC70099b getJson() {
        return this.json;
    }

    @Override // rw3.AbstractC66260o1
    @NotNull
    /* renamed from: e0 */
    public String mo207795e0(@NotNull String parentName, @NotNull String childName) {
        Intrinsics.checkNotNullParameter(parentName, "parentName");
        Intrinsics.checkNotNullParameter(childName, "childName");
        return childName;
    }

    @NotNull
    /* renamed from: l0 */
    public abstract AbstractC70113i mo234167l0(@NotNull String tag);

    @NotNull
    /* renamed from: m0 */
    public final AbstractC70113i m234173m0() {
        AbstractC70113i abstractC70113iMo234167l0;
        String strM207585Y = m207585Y();
        return (strM207585Y == null || (abstractC70113iMo234167l0 = mo234167l0(strM207585Y)) == null) ? mo234168z0() : abstractC70113iMo234167l0;
    }

    @Override // rw3.AbstractC66192a3
    /* renamed from: n0, reason: merged with bridge method [inline-methods] */
    public boolean mo207574N(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        AbstractC70113i abstractC70113iMo234167l0 = mo234167l0(tag);
        if (abstractC70113iMo234167l0 instanceof AbstractC70110g0) {
            AbstractC70110g0 abstractC70110g0 = (AbstractC70110g0) abstractC70113iMo234167l0;
            try {
                Boolean boolM218801e = C70116k.m218801e(abstractC70110g0);
                if (boolM218801e != null) {
                    return boolM218801e.booleanValue();
                }
                m234172B0(abstractC70110g0, "boolean", tag);
                throw new KotlinNothingValueException();
            } catch (IllegalArgumentException unused) {
                m234172B0(abstractC70110g0, "boolean", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw C74357t.m234294f(-1, "Expected " + Reflection.m123839c(AbstractC70110g0.class).mo123794y() + ", but had " + Reflection.m123839c(abstractC70113iMo234167l0.getClass()).mo123794y() + " as the serialized body of boolean at element: " + m234171A0(tag), abstractC70113iMo234167l0.toString());
    }

    @Override // rw3.AbstractC66192a3, qw3.InterfaceC63335e
    /* renamed from: o */
    public <T> T mo196944o(@NotNull InterfaceC56341c<? extends T> deserializer) {
        AbstractC70110g0 abstractC70110g0M218807k;
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        if (!(deserializer instanceof AbstractC66193b) || getJson().getConfiguration().getUseArrayPolymorphism()) {
            return deserializer.deserialize(this);
        }
        AbstractC66193b abstractC66193b = (AbstractC66193b) deserializer;
        String strM234232c = C74336i0.m234232c(abstractC66193b.getDescriptor(), getJson());
        AbstractC70113i abstractC70113iMo218791x = mo218791x();
        String serialName = abstractC66193b.getDescriptor().getSerialName();
        if (abstractC70113iMo218791x instanceof C70104d0) {
            C70104d0 c70104d0 = (C70104d0) abstractC70113iMo218791x;
            AbstractC70113i abstractC70113i = (AbstractC70113i) c70104d0.get(strM234232c);
            try {
                InterfaceC56341c interfaceC56341cM175555a = C56348i.m175555a((AbstractC66193b) deserializer, this, (abstractC70113i == null || (abstractC70110g0M218807k = C70116k.m218807k(abstractC70113i)) == null) ? null : C70116k.m218802f(abstractC70110g0M218807k));
                Intrinsics.m123813h(interfaceC56341cM175555a, "null cannot be cast to non-null type kotlinx.serialization.DeserializationStrategy<T of kotlinx.serialization.json.internal.PolymorphicKt.decodeSerializableValuePolymorphic>");
                return (T) C74354r0.m234282a(getJson(), strM234232c, c70104d0, interfaceC56341cM175555a);
            } catch (SerializationException e14) {
                String message = e14.getMessage();
                Intrinsics.m123812g(message);
                throw C74357t.m234294f(-1, message, c70104d0.toString());
            }
        }
        throw C74357t.m234294f(-1, "Expected " + Reflection.m123839c(C70104d0.class).mo123794y() + ", but had " + Reflection.m123839c(abstractC70113iMo218791x.getClass()).mo123794y() + " as the serialized body of " + serialName + " at element: " + m207799i0(), abstractC70113iMo218791x.toString());
    }

    @Override // rw3.AbstractC66192a3
    /* renamed from: o0, reason: merged with bridge method [inline-methods] */
    public byte mo207575O(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        AbstractC70113i abstractC70113iMo234167l0 = mo234167l0(tag);
        if (abstractC70113iMo234167l0 instanceof AbstractC70110g0) {
            AbstractC70110g0 abstractC70110g0 = (AbstractC70110g0) abstractC70113iMo234167l0;
            try {
                int iM218805i = C70116k.m218805i(abstractC70110g0);
                Byte bValueOf = (-128 > iM218805i || iM218805i > 127) ? null : Byte.valueOf((byte) iM218805i);
                if (bValueOf != null) {
                    return bValueOf.byteValue();
                }
                m234172B0(abstractC70110g0, "byte", tag);
                throw new KotlinNothingValueException();
            } catch (IllegalArgumentException unused) {
                m234172B0(abstractC70110g0, "byte", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw C74357t.m234294f(-1, "Expected " + Reflection.m123839c(AbstractC70110g0.class).mo123794y() + ", but had " + Reflection.m123839c(abstractC70113iMo234167l0.getClass()).mo123794y() + " as the serialized body of byte at element: " + m234171A0(tag), abstractC70113iMo234167l0.toString());
    }

    @Override // rw3.AbstractC66192a3
    /* renamed from: p0, reason: merged with bridge method [inline-methods] */
    public char mo207576P(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        AbstractC70113i abstractC70113iMo234167l0 = mo234167l0(tag);
        if (abstractC70113iMo234167l0 instanceof AbstractC70110g0) {
            AbstractC70110g0 abstractC70110g0 = (AbstractC70110g0) abstractC70113iMo234167l0;
            try {
                return C41407m.m130428G1(abstractC70110g0.getContent());
            } catch (IllegalArgumentException unused) {
                this.m234172B0(abstractC70110g0, "char", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw C74357t.m234294f(-1, "Expected " + Reflection.m123839c(AbstractC70110g0.class).mo123794y() + ", but had " + Reflection.m123839c(abstractC70113iMo234167l0.getClass()).mo123794y() + " as the serialized body of char at element: " + m234171A0(tag), abstractC70113iMo234167l0.toString());
    }

    @Override // rw3.AbstractC66192a3
    /* renamed from: q0, reason: merged with bridge method [inline-methods] */
    public double mo207577Q(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        AbstractC70113i abstractC70113iMo234167l0 = mo234167l0(tag);
        if (abstractC70113iMo234167l0 instanceof AbstractC70110g0) {
            AbstractC70110g0 abstractC70110g0 = (AbstractC70110g0) abstractC70113iMo234167l0;
            try {
                double dM218803g = C70116k.m218803g(abstractC70110g0);
                if (getJson().getConfiguration().getAllowSpecialFloatingPointValues()) {
                    return dM218803g;
                }
                if (Double.isInfinite(dM218803g) || Double.isNaN(dM218803g)) {
                    throw C74357t.m234289a(Double.valueOf(dM218803g), tag, m234173m0().toString());
                }
                return dM218803g;
            } catch (IllegalArgumentException unused) {
                m234172B0(abstractC70110g0, "double", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw C74357t.m234294f(-1, "Expected " + Reflection.m123839c(AbstractC70110g0.class).mo123794y() + ", but had " + Reflection.m123839c(abstractC70113iMo234167l0.getClass()).mo123794y() + " as the serialized body of double at element: " + m234171A0(tag), abstractC70113iMo234167l0.toString());
    }

    @Override // rw3.AbstractC66192a3
    /* renamed from: r0, reason: merged with bridge method [inline-methods] */
    public int mo207578R(@NotNull String tag, @NotNull InterfaceC61517f enumDescriptor) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        AbstractC70099b json = getJson();
        AbstractC70113i abstractC70113iMo234167l0 = mo234167l0(tag);
        String serialName = enumDescriptor.getSerialName();
        if (abstractC70113iMo234167l0 instanceof AbstractC70110g0) {
            return C74361v.m234319k(enumDescriptor, json, ((AbstractC70110g0) abstractC70113iMo234167l0).getContent(), null, 4, null);
        }
        throw C74357t.m234294f(-1, "Expected " + Reflection.m123839c(AbstractC70110g0.class).mo123794y() + ", but had " + Reflection.m123839c(abstractC70113iMo234167l0.getClass()).mo123794y() + " as the serialized body of " + serialName + " at element: " + m234171A0(tag), abstractC70113iMo234167l0.toString());
    }

    @Override // rw3.AbstractC66192a3
    /* renamed from: s0, reason: merged with bridge method [inline-methods] */
    public float mo207579S(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        AbstractC70113i abstractC70113iMo234167l0 = mo234167l0(tag);
        if (abstractC70113iMo234167l0 instanceof AbstractC70110g0) {
            AbstractC70110g0 abstractC70110g0 = (AbstractC70110g0) abstractC70113iMo234167l0;
            try {
                float fM218804h = C70116k.m218804h(abstractC70110g0);
                if (getJson().getConfiguration().getAllowSpecialFloatingPointValues()) {
                    return fM218804h;
                }
                if (Float.isInfinite(fM218804h) || Float.isNaN(fM218804h)) {
                    throw C74357t.m234289a(Float.valueOf(fM218804h), tag, m234173m0().toString());
                }
                return fM218804h;
            } catch (IllegalArgumentException unused) {
                m234172B0(abstractC70110g0, "float", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw C74357t.m234294f(-1, "Expected " + Reflection.m123839c(AbstractC70110g0.class).mo123794y() + ", but had " + Reflection.m123839c(abstractC70113iMo234167l0.getClass()).mo123794y() + " as the serialized body of float at element: " + m234171A0(tag), abstractC70113iMo234167l0.toString());
    }

    @Override // rw3.AbstractC66192a3
    @NotNull
    /* renamed from: t0, reason: merged with bridge method [inline-methods] */
    public InterfaceC63335e mo207580T(@NotNull String tag, @NotNull InterfaceC61517f inlineDescriptor) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(inlineDescriptor, "inlineDescriptor");
        if (!C74344m0.m234269b(inlineDescriptor)) {
            return super.mo207580T(tag, inlineDescriptor);
        }
        AbstractC70099b json = getJson();
        AbstractC70113i abstractC70113iMo234167l0 = mo234167l0(tag);
        String serialName = inlineDescriptor.getSerialName();
        if (abstractC70113iMo234167l0 instanceof AbstractC70110g0) {
            return new C74353r(C74348o0.m234273a(json, ((AbstractC70110g0) abstractC70113iMo234167l0).getContent()), getJson());
        }
        throw C74357t.m234294f(-1, "Expected " + Reflection.m123839c(AbstractC70110g0.class).mo123794y() + ", but had " + Reflection.m123839c(abstractC70113iMo234167l0.getClass()).mo123794y() + " as the serialized body of " + serialName + " at element: " + m234171A0(tag), abstractC70113iMo234167l0.toString());
    }

    @Override // rw3.AbstractC66192a3
    /* renamed from: u0, reason: merged with bridge method [inline-methods] */
    public int mo207581U(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        AbstractC70113i abstractC70113iMo234167l0 = mo234167l0(tag);
        if (abstractC70113iMo234167l0 instanceof AbstractC70110g0) {
            AbstractC70110g0 abstractC70110g0 = (AbstractC70110g0) abstractC70113iMo234167l0;
            try {
                return C70116k.m218805i(abstractC70110g0);
            } catch (IllegalArgumentException unused) {
                this.m234172B0(abstractC70110g0, "int", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw C74357t.m234294f(-1, "Expected " + Reflection.m123839c(AbstractC70110g0.class).mo123794y() + ", but had " + Reflection.m123839c(abstractC70113iMo234167l0.getClass()).mo123794y() + " as the serialized body of int at element: " + m234171A0(tag), abstractC70113iMo234167l0.toString());
    }

    @Override // rw3.AbstractC66192a3
    /* renamed from: v0, reason: merged with bridge method [inline-methods] */
    public long mo207582V(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        AbstractC70113i abstractC70113iMo234167l0 = mo234167l0(tag);
        if (abstractC70113iMo234167l0 instanceof AbstractC70110g0) {
            AbstractC70110g0 abstractC70110g0 = (AbstractC70110g0) abstractC70113iMo234167l0;
            try {
                return C70116k.m218809m(abstractC70110g0);
            } catch (IllegalArgumentException unused) {
                this.m234172B0(abstractC70110g0, "long", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw C74357t.m234294f(-1, "Expected " + Reflection.m123839c(AbstractC70110g0.class).mo123794y() + ", but had " + Reflection.m123839c(abstractC70113iMo234167l0.getClass()).mo123794y() + " as the serialized body of long at element: " + m234171A0(tag), abstractC70113iMo234167l0.toString());
    }

    @Override // rw3.AbstractC66192a3
    /* renamed from: w0, reason: merged with bridge method [inline-methods] */
    public short mo207583W(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        AbstractC70113i abstractC70113iMo234167l0 = mo234167l0(tag);
        if (abstractC70113iMo234167l0 instanceof AbstractC70110g0) {
            AbstractC70110g0 abstractC70110g0 = (AbstractC70110g0) abstractC70113iMo234167l0;
            try {
                int iM218805i = C70116k.m218805i(abstractC70110g0);
                Short shValueOf = (-32768 > iM218805i || iM218805i > 32767) ? null : Short.valueOf((short) iM218805i);
                if (shValueOf != null) {
                    return shValueOf.shortValue();
                }
                m234172B0(abstractC70110g0, "short", tag);
                throw new KotlinNothingValueException();
            } catch (IllegalArgumentException unused) {
                m234172B0(abstractC70110g0, "short", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw C74357t.m234294f(-1, "Expected " + Reflection.m123839c(AbstractC70110g0.class).mo123794y() + ", but had " + Reflection.m123839c(abstractC70113iMo234167l0.getClass()).mo123794y() + " as the serialized body of short at element: " + m234171A0(tag), abstractC70113iMo234167l0.toString());
    }

    @Override // sw3.InterfaceC70111h
    @NotNull
    /* renamed from: x */
    public AbstractC70113i mo218791x() {
        return m234173m0();
    }

    @Override // rw3.AbstractC66192a3
    @NotNull
    /* renamed from: x0, reason: merged with bridge method [inline-methods] */
    public String mo207584X(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        AbstractC70113i abstractC70113iMo234167l0 = mo234167l0(tag);
        if (!(abstractC70113iMo234167l0 instanceof AbstractC70110g0)) {
            throw C74357t.m234294f(-1, "Expected " + Reflection.m123839c(AbstractC70110g0.class).mo123794y() + ", but had " + Reflection.m123839c(abstractC70113iMo234167l0.getClass()).mo123794y() + " as the serialized body of string at element: " + m234171A0(tag), abstractC70113iMo234167l0.toString());
        }
        AbstractC70110g0 abstractC70110g0 = (AbstractC70110g0) abstractC70113iMo234167l0;
        if (!(abstractC70110g0 instanceof C70128w)) {
            throw C74357t.m234294f(-1, "Expected string value for a non-null key '" + tag + "', got null literal instead at element: " + m234171A0(tag), m234173m0().toString());
        }
        C70128w c70128w = (C70128w) abstractC70110g0;
        if (c70128w.getIsString() || getJson().getConfiguration().getIsLenient()) {
            return c70128w.getContent();
        }
        throw C74357t.m234294f(-1, "String literal for key '" + tag + "' should be quoted at element: " + m234171A0(tag) + ".\nUse 'isLenient = true' in 'Json {}' builder to accept non-compliant JSON.", m234173m0().toString());
    }

    /* renamed from: y0, reason: from getter */
    public final String getPolymorphicDiscriminator() {
        return this.polymorphicDiscriminator;
    }

    @NotNull
    /* renamed from: z0 */
    public abstract AbstractC70113i mo234168z0();

    public /* synthetic */ AbstractC74323c(AbstractC70099b abstractC70099b, AbstractC70113i abstractC70113i, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC70099b, abstractC70113i, (i14 & 4) != 0 ? null : str, null);
    }

    public AbstractC74323c(AbstractC70099b abstractC70099b, AbstractC70113i abstractC70113i, String str) {
        this.json = abstractC70099b;
        this.value = abstractC70113i;
        this.polymorphicDiscriminator = str;
        this.configuration = getJson().getConfiguration();
    }
}
