package tw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import pw3.AbstractC61515d;
import pw3.AbstractC61516e;
import pw3.AbstractC61524m;
import pw3.AbstractC61525n;
import pw3.InterfaceC61517f;
import qw3.AbstractC63332b;
import qw3.InterfaceC63334d;
import qw3.InterfaceC63336f;
import rw3.AbstractC66265p1;
import sw3.AbstractC70099b;
import sw3.AbstractC70113i;
import sw3.C70098a0;
import sw3.C70116k;
import sw3.C70128w;
import sw3.InterfaceC70125t;
import sw3.JsonConfiguration;
import uw3.AbstractC76757e;

/* compiled from: TreeJsonEncoder.kt */
@Metadata(m122959d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0002\r\u0012\b3\u0018\u00002\u00020\u00012\u00020\u0002B%\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010#\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u0006H&¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0006H&¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0007H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0007H\u0016¢\u0006\u0004\b)\u0010(J\u0017\u0010*\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b*\u0010+J\u001f\u0010-\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\u0016H\u0014¢\u0006\u0004\b-\u0010.J\u001f\u00100\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020/H\u0014¢\u0006\u0004\b0\u00101J\u001f\u00103\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010,\u001a\u000202H\u0014¢\u0006\u0004\b3\u00104J\u001f\u00106\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010,\u001a\u000205H\u0014¢\u0006\u0004\b6\u00107J\u001f\u00109\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010,\u001a\u000208H\u0014¢\u0006\u0004\b9\u0010:J+\u0010>\u001a\u00020\u0007\"\u0004\b\u0000\u0010;2\f\u0010=\u001a\b\u0012\u0004\u0012\u00028\u00000<2\u0006\u0010,\u001a\u00028\u0000H\u0016¢\u0006\u0004\b>\u0010?J\u001f\u0010A\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020@H\u0014¢\u0006\u0004\bA\u0010BJ\u001f\u0010C\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\u001aH\u0014¢\u0006\u0004\bC\u0010DJ\u001f\u0010F\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020EH\u0014¢\u0006\u0004\bF\u0010GJ\u001f\u0010H\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\u000bH\u0014¢\u0006\u0004\bH\u0010IJ'\u0010L\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010J\u001a\u00020\u00102\u0006\u0010K\u001a\u00020\u0016H\u0014¢\u0006\u0004\bL\u0010MJ\u001f\u0010O\u001a\u00020N2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\bO\u0010PJ\u0017\u0010Q\u001a\u00020N2\u0006\u0010\u0015\u001a\u00020\u0010H\u0016¢\u0006\u0004\bQ\u0010RJ\u0017\u0010T\u001a\u00020S2\u0006\u0010\u0015\u001a\u00020\u0010H\u0016¢\u0006\u0004\bT\u0010UJ\u0017\u0010;\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0010H\u0014¢\u0006\u0004\b;\u0010VR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR&\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0004X\u0084\u0004¢\u0006\f\n\u0004\bT\u0010[\u001a\u0004\b\\\u0010]R\u0014\u0010`\u001a\u00020^8\u0004X\u0085\u0004¢\u0006\u0006\n\u0004\bY\u0010_R\u0018\u0010c\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010d\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010bR\u0011\u0010h\u001a\u00020e8F¢\u0006\u0006\u001a\u0004\bf\u0010g\u0082\u0001\u0003ijk¨\u0006l"}, m122960d2 = {"Ltw3/e;", "Lrw3/p1;", "Lsw3/t;", "Lsw3/b;", TypeaheadConstants.RESPONSE_FORMAT, "Lkotlin/Function1;", "Lsw3/i;", "", "nodeConsumer", "<init>", "(Lsw3/b;Lkotlin/jvm/functions/Function1;)V", "", "tag", "tw3/e$b", "u0", "(Ljava/lang/String;)Ltw3/e$b;", "Lpw3/f;", "inlineDescriptor", "tw3/e$a", "t0", "(Ljava/lang/String;Lpw3/f;)Ltw3/e$a;", "descriptor", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "a0", "(Lpw3/f;I)Ljava/lang/String;", "", "F", "(Lpw3/f;I)Z", "parentName", "childName", "Z", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", Element.JSON_PROPERTY_KEY, ModuleResponse.JSON_PROPERTY_ELEMENT, "v0", "(Ljava/lang/String;Lsw3/i;)V", "r0", "()Lsw3/i;", "D", "()V", "A", "o0", "(Ljava/lang/String;)V", "value", "m0", "(Ljava/lang/String;I)V", "", "g0", "(Ljava/lang/String;B)V", "", "p0", "(Ljava/lang/String;S)V", "", "n0", "(Ljava/lang/String;J)V", "", "k0", "(Ljava/lang/String;F)V", "T", "Lnw3/q;", "serializer", PhoneLaunchActivity.TAG, "(Lnw3/q;Ljava/lang/Object;)V", "", "i0", "(Ljava/lang/String;D)V", "f0", "(Ljava/lang/String;Z)V", "", "h0", "(Ljava/lang/String;C)V", "q0", "(Ljava/lang/String;Ljava/lang/String;)V", "enumDescriptor", "ordinal", "j0", "(Ljava/lang/String;Lpw3/f;I)V", "Lqw3/f;", "l0", "(Ljava/lang/String;Lpw3/f;)Lqw3/f;", "n", "(Lpw3/f;)Lqw3/f;", "Lqw3/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lpw3/f;)Lqw3/d;", "(Lpw3/f;)V", "b", "Lsw3/b;", "d", "()Lsw3/b;", "Lkotlin/jvm/functions/Function1;", "s0", "()Lkotlin/jvm/functions/Function1;", "Lsw3/g;", "Lsw3/g;", "configuration", "e", "Ljava/lang/String;", "polymorphicDiscriminator", "polymorphicSerialName", "Luw3/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Luw3/e;", "serializersModule", "Ltw3/y;", "Ltw3/c0;", "Ltw3/e0;", "kotlinx-serialization-json"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tw3.e */
/* loaded from: classes11.dex */
public abstract class AbstractC74327e extends AbstractC66265p1 implements InterfaceC70125t {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC70099b json;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function1<AbstractC70113i, Unit> nodeConsumer;

    /* renamed from: d, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final JsonConfiguration configuration;

    /* renamed from: e, reason: from kotlin metadata */
    public String polymorphicDiscriminator;

    /* renamed from: f, reason: from kotlin metadata */
    public String polymorphicSerialName;

    /* compiled from: TreeJsonEncoder.kt */
    @Metadata(m122959d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, m122960d2 = {"tw3/e$a", "Lqw3/b;", "", "value", "", "s", "(Ljava/lang/String;)V", "Luw3/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Luw3/e;", "serializersModule", "kotlinx-serialization-json"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tw3.e$a */
    public static final class a extends AbstractC63332b {

        /* renamed from: b */
        public final /* synthetic */ String f300283b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC61517f f300284c;

        public a(String str, InterfaceC61517f interfaceC61517f) {
            this.f300283b = str;
            this.f300284c = interfaceC61517f;
        }

        @Override // qw3.InterfaceC63336f
        /* renamed from: a */
        public AbstractC76757e getSerializersModule() {
            return AbstractC74327e.this.getCom.eg.shareduicomponents.common.typeahead.TypeaheadConstants.RESPONSE_FORMAT java.lang.String().getSerializersModule();
        }

        @Override // qw3.AbstractC63332b, qw3.InterfaceC63336f
        /* renamed from: s */
        public void mo196980s(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            AbstractC74327e.this.mo234187v0(this.f300283b, new C70128w(value, false, this.f300284c));
        }
    }

    /* compiled from: TreeJsonEncoder.kt */
    @Metadata(m122959d1 = {"\u0000?\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0018\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"tw3/e$b", "Lqw3/b;", "", "s", "", "J", "(Ljava/lang/String;)V", "", "value", "p", "(I)V", "", "y", "(J)V", "", "e", "(B)V", "", "g", "(S)V", "Luw3/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Luw3/e;", "()Luw3/e;", "serializersModule", "kotlinx-serialization-json"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tw3.e$b */
    public static final class b extends AbstractC63332b {

        /* renamed from: a, reason: from kotlin metadata */
        public final AbstractC76757e serializersModule;

        /* renamed from: c */
        public final /* synthetic */ String f300287c;

        public b(String str) {
            this.f300287c = str;
            this.serializersModule = AbstractC74327e.this.getCom.eg.shareduicomponents.common.typeahead.TypeaheadConstants.RESPONSE_FORMAT java.lang.String().getSerializersModule();
        }

        /* renamed from: J */
        public final void m234207J(String s14) {
            Intrinsics.checkNotNullParameter(s14, "s");
            AbstractC74327e.this.mo234187v0(this.f300287c, new C70128w(s14, false, null, 4, null));
        }

        @Override // qw3.InterfaceC63336f
        /* renamed from: a, reason: from getter */
        public AbstractC76757e getSerializersModule() {
            return this.serializersModule;
        }

        @Override // qw3.AbstractC63332b, qw3.InterfaceC63336f
        /* renamed from: e */
        public void mo196966e(byte value) {
            m234207J(UByte.m122996l(UByte.m122993b(value)));
        }

        @Override // qw3.AbstractC63332b, qw3.InterfaceC63336f
        /* renamed from: g */
        public void mo196968g(short value) {
            m234207J(UShort.m123066l(UShort.m123063b(value)));
        }

        @Override // qw3.AbstractC63332b, qw3.InterfaceC63336f
        /* renamed from: p */
        public void mo196977p(int value) {
            m234207J(Integer.toUnsignedString(UInt.m123016b(value)));
        }

        @Override // qw3.AbstractC63332b, qw3.InterfaceC63336f
        /* renamed from: y */
        public void mo196986y(long value) {
            m234207J(Long.toUnsignedString(ULong.m123039b(value)));
        }
    }

    public /* synthetic */ AbstractC74327e(AbstractC70099b abstractC70099b, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC70099b, function1);
    }

    /* renamed from: e0 */
    public static final Unit m234191e0(AbstractC74327e abstractC74327e, AbstractC70113i node) {
        Intrinsics.checkNotNullParameter(node, "node");
        abstractC74327e.mo234187v0(abstractC74327e.m207639U(), node);
        return Unit.f159932a;
    }

    @Override // qw3.InterfaceC63336f
    /* renamed from: A */
    public void mo196955A() {
        String strM207640V = m207640V();
        if (strM207640V == null) {
            this.nodeConsumer.invoke(C70098a0.INSTANCE);
        } else {
            m234201o0(strM207640V);
        }
    }

    @Override // qw3.InterfaceC63334d
    /* renamed from: F */
    public boolean mo196960F(@NotNull InterfaceC61517f descriptor, int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this.configuration.getEncodeDefaults();
    }

    @Override // rw3.AbstractC66197b3
    /* renamed from: T */
    public void mo207638T(@NotNull InterfaceC61517f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.nodeConsumer.invoke(mo234186r0());
    }

    @Override // rw3.AbstractC66265p1
    @NotNull
    /* renamed from: Z */
    public String mo207813Z(@NotNull String parentName, @NotNull String childName) {
        Intrinsics.checkNotNullParameter(parentName, "parentName");
        Intrinsics.checkNotNullParameter(childName, "childName");
        return childName;
    }

    @Override // qw3.InterfaceC63336f
    @NotNull
    /* renamed from: a */
    public final AbstractC76757e getSerializersModule() {
        return this.json.getSerializersModule();
    }

    @Override // rw3.AbstractC66265p1
    @NotNull
    /* renamed from: a0 */
    public String mo207814a0(@NotNull InterfaceC61517f descriptor, int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return C74361v.m234316h(descriptor, this.json, index);
    }

    @Override // qw3.InterfaceC63336f
    @NotNull
    /* renamed from: c */
    public InterfaceC63334d mo196965c(@NotNull InterfaceC61517f descriptor) {
        AbstractC74327e c74328e0;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Function1<AbstractC70113i, Unit> function1 = m207640V() == null ? this.nodeConsumer : new Function1() { // from class: tw3.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractC74327e.m234191e0(this.f300273d, (AbstractC70113i) obj);
            }
        };
        AbstractC61524m kind = descriptor.getKind();
        if (Intrinsics.m123810e(kind, AbstractC61525n.b.f244616a) || (kind instanceof AbstractC61515d)) {
            c74328e0 = new C74328e0(this.json, function1);
        } else if (Intrinsics.m123810e(kind, AbstractC61525n.c.f244617a)) {
            AbstractC70099b abstractC70099b = this.json;
            InterfaceC61517f interfaceC61517fM234322a = C74362v0.m234322a(descriptor.mo192109d(0), abstractC70099b.getSerializersModule());
            AbstractC61524m kind2 = interfaceC61517fM234322a.getKind();
            if ((kind2 instanceof AbstractC61516e) || Intrinsics.m123810e(kind2, AbstractC61524m.b.f244614a)) {
                c74328e0 = new C74332g0(this.json, function1);
            } else {
                if (!abstractC70099b.getConfiguration().getAllowStructuredMapKeys()) {
                    throw C74357t.m234292d(interfaceC61517fM234322a);
                }
                c74328e0 = new C74328e0(this.json, function1);
            }
        } else {
            c74328e0 = new C74324c0(this.json, function1);
        }
        String str = this.polymorphicDiscriminator;
        if (str != null) {
            if (c74328e0 instanceof C74332g0) {
                C74332g0 c74332g0 = (C74332g0) c74328e0;
                c74332g0.mo234187v0(Element.JSON_PROPERTY_KEY, C70116k.m218799c(str));
                String serialName = this.polymorphicSerialName;
                if (serialName == null) {
                    serialName = descriptor.getSerialName();
                }
                c74332g0.mo234187v0("value", C70116k.m218799c(serialName));
            } else {
                String serialName2 = this.polymorphicSerialName;
                if (serialName2 == null) {
                    serialName2 = descriptor.getSerialName();
                }
                c74328e0.mo234187v0(str, C70116k.m218799c(serialName2));
            }
            this.polymorphicDiscriminator = null;
            this.polymorphicSerialName = null;
        }
        return c74328e0;
    }

    @Override // sw3.InterfaceC70125t
    @NotNull
    /* renamed from: d, reason: from getter */
    public final AbstractC70099b getCom.eg.shareduicomponents.common.typeahead.TypeaheadConstants.RESPONSE_FORMAT java.lang.String() {
        return this.json;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0087  */
    @Override // rw3.AbstractC66197b3, qw3.InterfaceC63336f
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T> void mo196967f(@org.jetbrains.annotations.NotNull nw3.InterfaceC56356q<? super T> r4, T r5) {
        /*
            r3 = this;
            java.lang.String r0 = "serializer"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.Object r0 = r3.m207640V()
            if (r0 != 0) goto L2b
            pw3.f r0 = r4.getDescriptor()
            uw3.e r1 = r3.getSerializersModule()
            pw3.f r0 = tw3.C74362v0.m234322a(r0, r1)
            boolean r0 = tw3.C74358t0.m234303b(r0)
            if (r0 != 0) goto L1e
            goto L2b
        L1e:
            tw3.y r0 = new tw3.y
            sw3.b r1 = r3.json
            kotlin.jvm.functions.Function1<sw3.i, kotlin.Unit> r3 = r3.nodeConsumer
            r0.<init>(r1, r3)
            r0.mo196967f(r4, r5)
            return
        L2b:
            sw3.b r0 = r3.getCom.eg.shareduicomponents.common.typeahead.TypeaheadConstants.RESPONSE_FORMAT java.lang.String()
            sw3.g r0 = r0.getConfiguration()
            boolean r0 = r0.getUseArrayPolymorphism()
            if (r0 == 0) goto L3d
            r4.serialize(r3, r5)
            return
        L3d:
            boolean r0 = r4 instanceof rw3.AbstractC66193b
            if (r0 == 0) goto L52
            sw3.b r1 = r3.getCom.eg.shareduicomponents.common.typeahead.TypeaheadConstants.RESPONSE_FORMAT java.lang.String()
            sw3.g r1 = r1.getConfiguration()
            sw3.a r1 = r1.getClassDiscriminatorMode()
            sw3.a r2 = sw3.EnumC70097a.f280659d
            if (r1 == r2) goto L9a
            goto L87
        L52:
            sw3.b r1 = r3.getCom.eg.shareduicomponents.common.typeahead.TypeaheadConstants.RESPONSE_FORMAT java.lang.String()
            sw3.g r1 = r1.getConfiguration()
            sw3.a r1 = r1.getClassDiscriminatorMode()
            int[] r2 = tw3.C74336i0.a.f300316a
            int r1 = r1.ordinal()
            r1 = r2[r1]
            r2 = 1
            if (r1 == r2) goto L9a
            r2 = 2
            if (r1 == r2) goto L9a
            r2 = 3
            if (r1 != r2) goto L94
            pw3.f r1 = r4.getDescriptor()
            pw3.m r1 = r1.getKind()
            pw3.n$a r2 = pw3.AbstractC61525n.a.f244615a
            boolean r2 = kotlin.jvm.internal.Intrinsics.m123810e(r1, r2)
            if (r2 != 0) goto L87
            pw3.n$d r2 = pw3.AbstractC61525n.d.f244618a
            boolean r1 = kotlin.jvm.internal.Intrinsics.m123810e(r1, r2)
            if (r1 == 0) goto L9a
        L87:
            pw3.f r1 = r4.getDescriptor()
            sw3.b r2 = r3.getCom.eg.shareduicomponents.common.typeahead.TypeaheadConstants.RESPONSE_FORMAT java.lang.String()
            java.lang.String r1 = tw3.C74336i0.m234232c(r1, r2)
            goto L9b
        L94:
            kotlin.NoWhenBranchMatchedException r3 = new kotlin.NoWhenBranchMatchedException
            r3.<init>()
            throw r3
        L9a:
            r1 = 0
        L9b:
            if (r0 == 0) goto Le1
            r0 = r4
            rw3.b r0 = (rw3.AbstractC66193b) r0
            if (r5 == 0) goto Lbd
            nw3.q r0 = nw3.C56348i.m175556b(r0, r3, r5)
            if (r1 == 0) goto Lab
            tw3.C74336i0.m234230a(r4, r0, r1)
        Lab:
            pw3.f r4 = r0.getDescriptor()
            pw3.m r4 = r4.getKind()
            tw3.C74336i0.m234231b(r4)
            java.lang.String r4 = "null cannot be cast to non-null type kotlinx.serialization.SerializationStrategy<T of kotlinx.serialization.json.internal.PolymorphicKt.encodePolymorphically>"
            kotlin.jvm.internal.Intrinsics.m123813h(r0, r4)
            r4 = r0
            goto Le1
        Lbd:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Value for serializer "
            r3.append(r4)
            pw3.f r4 = r0.getDescriptor()
            r3.append(r4)
            java.lang.String r4 = " should always be non-null. Please report issue to the kotlinx.serialization tracker."
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
        Le1:
            if (r1 == 0) goto Lef
            pw3.f r0 = r4.getDescriptor()
            java.lang.String r0 = r0.getSerialName()
            r3.polymorphicDiscriminator = r1
            r3.polymorphicSerialName = r0
        Lef:
            r4.serialize(r3, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tw3.AbstractC74327e.mo196967f(nw3.q, java.lang.Object):void");
    }

    @Override // rw3.AbstractC66197b3
    /* renamed from: f0, reason: merged with bridge method [inline-methods] */
    public void mo207627I(@NotNull String tag, boolean value) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        mo234187v0(tag, C70116k.m218797a(Boolean.valueOf(value)));
    }

    @Override // rw3.AbstractC66197b3
    /* renamed from: g0, reason: merged with bridge method [inline-methods] */
    public void mo207628J(@NotNull String tag, byte value) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        mo234187v0(tag, C70116k.m218798b(Byte.valueOf(value)));
    }

    @Override // rw3.AbstractC66197b3
    /* renamed from: h0, reason: merged with bridge method [inline-methods] */
    public void mo207629K(@NotNull String tag, char value) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        mo234187v0(tag, C70116k.m218799c(String.valueOf(value)));
    }

    @Override // rw3.AbstractC66197b3
    /* renamed from: i0, reason: merged with bridge method [inline-methods] */
    public void mo207630L(@NotNull String tag, double value) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        mo234187v0(tag, C70116k.m218798b(Double.valueOf(value)));
        if (this.configuration.getAllowSpecialFloatingPointValues()) {
            return;
        }
        if (Double.isInfinite(value) || Double.isNaN(value)) {
            throw C74357t.m234291c(Double.valueOf(value), tag, mo234186r0().toString());
        }
    }

    @Override // rw3.AbstractC66197b3
    /* renamed from: j0, reason: merged with bridge method [inline-methods] */
    public void mo207631M(@NotNull String tag, @NotNull InterfaceC61517f enumDescriptor, int ordinal) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        mo234187v0(tag, C70116k.m218799c(enumDescriptor.mo192111f(ordinal)));
    }

    @Override // rw3.AbstractC66197b3
    /* renamed from: k0, reason: merged with bridge method [inline-methods] */
    public void mo207632N(@NotNull String tag, float value) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        mo234187v0(tag, C70116k.m218798b(Float.valueOf(value)));
        if (this.configuration.getAllowSpecialFloatingPointValues()) {
            return;
        }
        if (Float.isInfinite(value) || Float.isNaN(value)) {
            throw C74357t.m234291c(Float.valueOf(value), tag, mo234186r0().toString());
        }
    }

    @Override // rw3.AbstractC66197b3
    @NotNull
    /* renamed from: l0, reason: merged with bridge method [inline-methods] */
    public InterfaceC63336f mo207633O(@NotNull String tag, @NotNull InterfaceC61517f inlineDescriptor) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(inlineDescriptor, "inlineDescriptor");
        return C74344m0.m234269b(inlineDescriptor) ? m234206u0(tag) : C74344m0.m234268a(inlineDescriptor) ? m234205t0(tag, inlineDescriptor) : super.mo207633O(tag, inlineDescriptor);
    }

    @Override // rw3.AbstractC66197b3
    /* renamed from: m0, reason: merged with bridge method [inline-methods] */
    public void mo207634P(@NotNull String tag, int value) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        mo234187v0(tag, C70116k.m218798b(Integer.valueOf(value)));
    }

    @Override // rw3.AbstractC66197b3, qw3.InterfaceC63336f
    @NotNull
    /* renamed from: n */
    public InterfaceC63336f mo196975n(@NotNull InterfaceC61517f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (m207640V() == null) {
            return new C74365y(this.json, this.nodeConsumer).mo196975n(descriptor);
        }
        if (this.polymorphicDiscriminator != null) {
            this.polymorphicSerialName = descriptor.getSerialName();
        }
        return super.mo196975n(descriptor);
    }

    @Override // rw3.AbstractC66197b3
    /* renamed from: n0, reason: merged with bridge method [inline-methods] */
    public void mo207635Q(@NotNull String tag, long value) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        mo234187v0(tag, C70116k.m218798b(Long.valueOf(value)));
    }

    /* renamed from: o0 */
    public void m234201o0(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        mo234187v0(tag, C70098a0.INSTANCE);
    }

    @Override // rw3.AbstractC66197b3
    /* renamed from: p0, reason: merged with bridge method [inline-methods] */
    public void mo207636R(@NotNull String tag, short value) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        mo234187v0(tag, C70116k.m218798b(Short.valueOf(value)));
    }

    @Override // rw3.AbstractC66197b3
    /* renamed from: q0, reason: merged with bridge method [inline-methods] */
    public void mo207637S(@NotNull String tag, @NotNull String value) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(value, "value");
        mo234187v0(tag, C70116k.m218799c(value));
    }

    @NotNull
    /* renamed from: r0 */
    public abstract AbstractC70113i mo234186r0();

    @NotNull
    /* renamed from: s0 */
    public final Function1<AbstractC70113i, Unit> m234204s0() {
        return this.nodeConsumer;
    }

    /* renamed from: t0 */
    public final a m234205t0(String tag, InterfaceC61517f inlineDescriptor) {
        return new a(tag, inlineDescriptor);
    }

    /* renamed from: u0 */
    public final b m234206u0(String tag) {
        return new b(tag);
    }

    /* renamed from: v0 */
    public abstract void mo234187v0(@NotNull String key, @NotNull AbstractC70113i element);

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC74327e(AbstractC70099b abstractC70099b, Function1<? super AbstractC70113i, Unit> function1) {
        this.json = abstractC70099b;
        this.nodeConsumer = function1;
        this.configuration = abstractC70099b.getConfiguration();
    }

    @Override // qw3.InterfaceC63336f
    /* renamed from: D */
    public void mo196958D() {
    }
}
